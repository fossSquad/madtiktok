package me.lazy;

import android.os.Debug;
import android.os.Looper;
import android.os.Process;
import android.os.SystemClock;
import android.util.Log;
import java.io.File;
import java.lang.ref.WeakReference;
import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import java.nio.file.Files;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public final class LoadMonitor {
    long cpuAt;
    private final boolean debug;
    private final boolean diag;
    private final Host host;
    long leakGcAt;
    final ConcurrentHashMap<String, Long> errors = new ConcurrentHashMap<>();
    final HashMap<String, Integer> lastSize = new HashMap<>();
    final HashMap<String, Integer> growRuns = new HashMap<>();
    final ConcurrentHashMap<String, Stat> stats = new ConcurrentHashMap<>();
    final ArrayList<Object[]> destroyed = new ArrayList<>();
    final HashMap<String, Long> cpuLast = new HashMap<>();

    public interface Host {
        void cacheReport();

        Class<?>[] roots();
    }

    final class Stat {
        long count;
        long lastSlow;
        long max;
        long total;

        Stat() {
        }

        synchronized void add(long j, String str) {
            this.count++;
            this.total += j;
            this.max = Math.max(this.max, j);
            long jUptimeMillis = SystemClock.uptimeMillis();
            if (j > 16000000 && jUptimeMillis - this.lastSlow > 2000) {
                this.lastSlow = jUptimeMillis;
                if (LoadMonitor.this.diag) {
                    Log.i("MadnessXDiagnostic", "SLOW " + str + " wallMs=" + (j / 1000000.0d) + " main=" + (Looper.myLooper() == Looper.getMainLooper()));
                }
            }
        }

        synchronized String drain() {
            String str;
            str = "calls=" + this.count + " totalWallMs=" + (this.total / 1000000.0d) + " maxWallMs=" + (this.max / 1000000.0d);
            this.max = 0L;
            this.total = 0L;
            this.count = 0L;
            return str;
        }
    }

    public LoadMonitor(boolean z, boolean z2, Host host) {
        this.debug = z;
        this.diag = z2;
        this.host = host;
    }

    public void activityDestroyed(Object obj) {
        synchronized (this.destroyed) {
            this.destroyed.add(new Object[]{new WeakReference(obj), obj.getClass().getName(), Long.valueOf(SystemClock.uptimeMillis())});
        }
    }

    void activityLeaks() throws Exception {
        if (this.diag) {
            long jUptimeMillis = SystemClock.uptimeMillis();
            synchronized (this.destroyed) {
                if (this.destroyed.isEmpty()) {
                    return;
                }
                if (jUptimeMillis - this.leakGcAt < 60000) {
                    return;
                }
                this.leakGcAt = jUptimeMillis;
                Runtime.getRuntime().gc();
                Thread.sleep(300L);
                Runtime.getRuntime().gc();
                int i = 0;
                StringBuilder sb = new StringBuilder();
                synchronized (this.destroyed) {
                    Iterator<Object[]> it = this.destroyed.iterator();
                    while (it.hasNext()) {
                        Object[] next = it.next();
                        if (((WeakReference) next[0]).get() == null) {
                            it.remove();
                        } else {
                            long jLongValue = (jUptimeMillis - ((Long) next[2]).longValue()) / 1000;
                            if (jLongValue >= 30) {
                                i++;
                                sb.append(' ').append(next[1]).append('(').append(jLongValue).append("s)");
                            }
                        }
                    }
                }
                if (i > 0) {
                    Log.w("MadnessXDiagnostic", "LEAK ACTIVITY alive=" + i + ((Object) sb));
                }
            }
        }
    }

    public long begin() {
        if (this.debug) {
            return SystemClock.elapsedRealtimeNanos();
        }
        return 0L;
    }

    void collectStatics(Class<?> cls, ArrayList<Object[]> arrayList, int i) {
        int size;
        if (cls == null || i > 2) {
            return;
        }
        try {
            for (Field field : cls.getDeclaredFields()) {
                if (Modifier.isStatic(field.getModifiers())) {
                    Class<?> type = field.getType();
                    if (Map.class.isAssignableFrom(type) || Collection.class.isAssignableFrom(type) || type == WeakValMap.class) {
                        field.setAccessible(true);
                        Object obj = field.get(null);
                        if (obj != null) {
                            synchronized (obj) {
                                try {
                                    size = obj instanceof WeakValMap ? ((WeakValMap) obj).size() : obj instanceof Map ? ((Map) obj).size() : ((Collection) obj).size();
                                } catch (Throwable th) {
                                    throw th;
                                }
                            }
                            arrayList.add(new Object[]{cls.getSimpleName() + "." + field.getName(), Integer.valueOf(size)});
                        }
                    }
                }
            }
        } catch (Throwable th2) {
        }
        for (Class<?> cls2 : cls.getDeclaredClasses()) {
            try {
                collectStatics(cls2, arrayList, i + 1);
            } catch (Throwable th3) {
                return;
            }
        }
    }

    void cpuReport() throws Exception {
        float f;
        if (this.diag) {
            long jUptimeMillis = SystemClock.uptimeMillis();
            long j = 0;
            float f2 = this.cpuAt == 0 ? 0.0f : (jUptimeMillis - this.cpuAt) / 1000.0f;
            this.cpuAt = jUptimeMillis;
            String strValueOf = String.valueOf(Process.myPid());
            File[] fileArrListFiles = new File("/proc/self/task").listFiles();
            if (fileArrListFiles == null) {
                return;
            }
            ArrayList arrayList = new ArrayList();
            HashSet hashSet = new HashSet();
            int length = fileArrListFiles.length;
            long j2 = 0;
            int i = 0;
            while (i < length) {
                File file = fileArrListFiles[i];
                hashSet.add(file.getName());
                try {
                    String str = new String(Files.readAllBytes(new File(file, "stat").toPath()), "UTF-8");
                    int iIndexOf = str.indexOf(40);
                    int iLastIndexOf = str.lastIndexOf(41);
                    if (iIndexOf < 0 || iLastIndexOf < 0) {
                        f = f2;
                    } else {
                        String[] strArrSplit = str.substring(iLastIndexOf + 2).trim().split(" ");
                        long j3 = Long.parseLong(strArrSplit[11]) + Long.parseLong(strArrSplit[12]);
                        f = f2;
                        Long lPut = this.cpuLast.put(file.getName(), Long.valueOf(j3));
                        long jLongValue = lPut == null ? 0L : j3 - lPut.longValue();
                        j2 += jLongValue;
                        if (file.getName().equals(strValueOf)) {
                            j = jLongValue;
                        }
                        if (jLongValue > 0) {
                            arrayList.add(new Object[]{Long.valueOf(jLongValue), str.substring(iIndexOf + 1, iLastIndexOf) + "#" + file.getName()});
                        }
                    }
                } catch (Throwable th) {
                }
                i++;
                f2 = f;
            }
            float f3 = f2;
            this.cpuLast.keySet().retainAll(hashSet);
            if (f3 <= 0.0f) {
                return;
            }
            for (int i2 = 1; i2 < arrayList.size(); i2++) {
                for (int i3 = i2; i3 > 0 && ((Long) ((Object[]) arrayList.get(i3))[0]).longValue() > ((Long) ((Object[]) arrayList.get(i3 - 1))[0]).longValue(); i3--) {
                    Collections.swap(arrayList, i3, i3 - 1);
                }
            }
            float f4 = j / f3;
            StringBuilder sb = new StringBuilder("HEAT cpu=" + Math.round(j2 / f3) + "% main=" + Math.round(f4) + "% threads=" + fileArrListFiles.length + " top:");
            for (int i4 = 0; i4 < arrayList.size() && i4 < 8; i4++) {
                sb.append(' ').append(((Object[]) arrayList.get(i4))[1]).append('=').append(Math.round(((Long) ((Object[]) arrayList.get(i4))[0]).longValue() / f3)).append('%');
            }
            Log.i("MadnessXDiagnostic", sb.toString());
            if (f4 < 30.0f) {
                return;
            }
            Thread thread = Looper.getMainLooper().getThread();
            for (int i5 = 0; i5 < 3; i5++) {
                StringBuilder sb2 = new StringBuilder("HEAT main#" + i5 + ":");
                StackTraceElement[] stackTrace = thread.getStackTrace();
                for (int i6 = 0; i6 < stackTrace.length && i6 < 18; i6++) {
                    sb2.append(" < ").append(stackTrace[i6].getClassName()).append('.').append(stackTrace[i6].getMethodName());
                }
                Log.i("MadnessXDiagnostic", sb2.toString());
                Thread.sleep(170L);
            }
        }
    }

    public void end(String str, long j) {
        Stat statPutIfAbsent;
        if (j == 0) {
            return;
        }
        Stat stat = this.stats.get(str);
        if (stat == null && (statPutIfAbsent = this.stats.putIfAbsent(str, (stat = new Stat()))) != null) {
            stat = statPutIfAbsent;
        }
        stat.add(SystemClock.elapsedRealtimeNanos() - j, str);
    }

    public void error(String str, Throwable th) {
        if (this.debug) {
            if ((th instanceof NullPointerException) || (th instanceof ClassCastException) || (th instanceof IllegalStateException) || (th instanceof OutOfMemoryError) || (th instanceof LinkageError)) {
                long jUptimeMillis = SystemClock.uptimeMillis();
                Long l = this.errors.get(str);
                if (l == null || jUptimeMillis - l.longValue() >= 10000) {
                    this.errors.put(str, Long.valueOf(jUptimeMillis));
                    if (this.diag) {
                        Log.w("MadnessXDiagnostic", "CAUGHT site=" + str + " main=" + (Looper.myLooper() == Looper.getMainLooper()), th);
                    }
                }
            }
        }
    }

    public void leakReport() {
        ArrayList<Object[]> arrayList = new ArrayList<>();
        for (Class<?> cls : this.host.roots()) {
            collectStatics(cls, arrayList, 0);
        }
        for (int i = 0; i < arrayList.size(); i++) {
            for (int i2 = i + 1; i2 < arrayList.size(); i2++) {
                if (((Integer) arrayList.get(i2)[1]).intValue() > ((Integer) arrayList.get(i)[1]).intValue()) {
                    Object[] objArr = arrayList.get(i);
                    arrayList.set(i, arrayList.get(i2));
                    arrayList.set(i2, objArr);
                }
            }
        }
        StringBuilder sb = new StringBuilder("STATICS top:");
        for (int i3 = 0; i3 < arrayList.size() && i3 < 15; i3++) {
            sb.append(' ').append(arrayList.get(i3)[0]).append('=').append(arrayList.get(i3)[1]);
        }
        Log.i("MadnessXDiagnostic", sb.toString());
        for (Object[] objArr2 : arrayList) {
            String str = (String) objArr2[0];
            int intValue = ((Integer) objArr2[1]).intValue();
            Integer numPut = this.lastSize.put(str, Integer.valueOf(intValue));
            int iIntValue2 = (numPut == null || intValue <= numPut.intValue()) ? 0 : (this.growRuns.containsKey(str) ? this.growRuns.get(str).intValue() : 0) + 1;
            this.growRuns.put(str, Integer.valueOf(iIntValue2));
            if (iIntValue2 >= 3) {
                Log.w("MadnessXDiagnostic", "LEAK? " + str + " size=" + intValue + " (grew " + iIntValue2 + " reports in a row, +" + (intValue - (numPut == null ? 0 : numPut.intValue())) + ")");
            }
        }
    }

    public void start() {
        if (this.debug) {
            Thread thread = new Thread(new Runnable() {
                @Override
                public void run() {
                    while (true) {
                        try {
                            Thread.sleep(10000L);
                            for (Map.Entry<String, Stat> entry : LoadMonitor.this.stats.entrySet()) {
                                Stat value = entry.getValue();
                                synchronized (value) {
                                    try {
                                        if (value.count > 0 && LoadMonitor.this.diag) {
                                            Log.i("MadnessXDiagnostic", entry.getKey() + " " + value.drain());
                                        }
                                    } catch (Throwable th) {
                                        throw th;
                                    }
                                }
                            }
                            LoadMonitor.this.host.cacheReport();
                            LoadMonitor.this.cpuReport();
                            LoadMonitor.this.activityLeaks();
                            if (LoadMonitor.this.diag) {
                                Log.i("MadnessXDiagnostic", "MEM javaUsed=" + (Runtime.getRuntime().totalMemory() - Runtime.getRuntime().freeMemory()) + " javaMax=" + Runtime.getRuntime().maxMemory() + " nativeAllocated=" + Debug.getNativeHeapAllocatedSize());
                            }
                        } catch (InterruptedException e) {
                            return;
                        } catch (Throwable th2) {
                            if (LoadMonitor.this.diag) {
                                Log.e("MadnessXDiagnostic", "report", th2);
                            }
                        }
                    }
                }
            }, "MadnessLoadReport");
            thread.setDaemon(true);
            thread.start();
        }
    }
}
