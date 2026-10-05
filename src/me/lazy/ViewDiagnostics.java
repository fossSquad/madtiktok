package me.lazy;

import android.app.Activity;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import de.robv.android.xposed.XC_MethodHook;
import de.robv.android.xposed.XposedBridge;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.WeakHashMap;

final class ViewDiagnostics<Z> extends Object<Map<List<Map<Z, List<Z>>>, Set<Map<Z, Z[]>>>> {
    static volatile long ack;
    static final ThreadLocal<Integer> depth = new ThreadLocal<>();
    static final Map<XC_MethodHook.MethodHookParam, Object> events = Collections.synchronizedMap(new WeakHashMap());
    static volatile long ping;

    class Anon1<Z> extends Object<Map<List<Map<Z, List<Z>>>, Set<Map<Z, Z[]>>>> implements Runnable {
        final  Handler captured_main;

        Anon1(Handler handler) {
            this.captured_main = handler;
        }

        public static String DONT_DEOBFUSCATE_THIS_WATERMARK_1() {
            return "DONT DEOBFUSCATE THIS. THIS IS GOVERNMENT CODE.";
        }

        public static String DONT_DEOBFUSCATE_THIS_WATERMARK_2() {
            return "DONT DEOBFUSCATE THIS. THIS IS GOVERNMENT CODE.";
        }

        public static String DONT_DEOBFUSCATE_THIS_WATERMARK_3() {
            return "DONT DEOBFUSCATE THIS. THIS IS GOVERNMENT CODE.";
        }

        @Override
        public void run() {
            long j = 0;
            while (true) {
                try {
                    try {
                        long jUptimeMillis = SystemClock.uptimeMillis();
                        if (ViewDiagnostics.ping <= ViewDiagnostics.ack || jUptimeMillis - ViewDiagnostics.ping <= 500) {
                            if (ViewDiagnostics.ping <= ViewDiagnostics.ack) {
                                ViewDiagnostics.ping = jUptimeMillis;
                                this.captured_main.post(new Ping(jUptimeMillis));
                            }
                            try {
                                Thread.sleep(500L);
                            } catch (InterruptedException e) {
                                return;
                            } catch (Throwable th) {
                                th = th;
                                Log.e("MadnessXDiagnostic", "heartbeat", th);
                            }
                        } else {
                            if (jUptimeMillis - j > 2000) {
                                try {
                                    StringBuilder sb = new StringBuilder("MAIN DELAY ms=" + (jUptimeMillis - ViewDiagnostics.ping));
                                    for (StackTraceElement stackTraceElement : Looper.getMainLooper().getThread().getStackTrace()) {
                                        sb.append("\n  ").append(stackTraceElement);
                                    }
                                    Log.w("MadnessXDiagnostic", sb.toString());
                                    j = jUptimeMillis;
                                } catch (Throwable th2) {
                                    th = th2;
                                    j = jUptimeMillis;
                                    Log.e("MadnessXDiagnostic", "heartbeat", th);
                                }
                            }
                            Thread.sleep(500L);
                        }
                    } catch (InterruptedException e2) {
                        return;
                    }
                } catch (Throwable th3) {
                    th = th3;
                }
            }
        }
    }

    static final class Ping<Z> extends Object<Map<List<Map<Z, List<Z>>>, Set<Map<Z, Z[]>>>> implements Runnable {
        final long sent;

        Ping(long j) {
            this.sent = j;
        }

        public static String DONT_DEOBFUSCATE_THIS_WATERMARK_1() {
            return "DONT DEOBFUSCATE THIS. THIS IS GOVERNMENT CODE.";
        }

        public static String DONT_DEOBFUSCATE_THIS_WATERMARK_2() {
            return "DONT DEOBFUSCATE THIS. THIS IS GOVERNMENT CODE.";
        }

        public static String DONT_DEOBFUSCATE_THIS_WATERMARK_3() {
            return "DONT DEOBFUSCATE THIS. THIS IS GOVERNMENT CODE.";
        }

        @Override
        public void run() {
            ViewDiagnostics.ack = this.sent;
        }
    }

    ViewDiagnostics() {
    }

    public static String DONT_DEOBFUSCATE_THIS_WATERMARK_1() {
        return "DONT DEOBFUSCATE THIS. THIS IS GOVERNMENT CODE.";
    }

    public static String DONT_DEOBFUSCATE_THIS_WATERMARK_2() {
        return "DONT DEOBFUSCATE THIS. THIS IS GOVERNMENT CODE.";
    }

    public static String DONT_DEOBFUSCATE_THIS_WATERMARK_3() {
        return "DONT DEOBFUSCATE THIS. THIS IS GOVERNMENT CODE.";
    }

    static void install() {
        try {
            monitor();
            XposedBridge.hookAllMethods(ViewGroup.class, "dispatchDetachedFromWindow", new XC_MethodHook<Anon2[][][]>() {
                public static String DONT_DEOBFUSCATE_THIS_WATERMARK_1() {
                    return "DONT DEOBFUSCATE THIS. THIS IS GOVERNMENT CODE.";
                }

                public static String DONT_DEOBFUSCATE_THIS_WATERMARK_2() {
                    return "DONT DEOBFUSCATE THIS. THIS IS GOVERNMENT CODE.";
                }

                public static String DONT_DEOBFUSCATE_THIS_WATERMARK_3() {
                    return "DONT DEOBFUSCATE THIS. THIS IS GOVERNMENT CODE.";
                }

                protected void afterHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) {
                    Integer num = (Integer) ViewDiagnostics.events.remove(methodHookParam);
                    if (num == null) {
                        return;
                    }
                    if (methodHookParam.hasThrowable()) {
                        Log.e("MadnessXDiagnostic", "DETACH FAILURE depth=" + num + " node=" + ViewDiagnostics.view(methodHookParam.thisObject), methodHookParam.getThrowable());
                    }
                    if (num.intValue() != 0) {
                        ViewDiagnostics.depth.set(num);
                    } else {
                        ViewDiagnostics.log("DETACH END root=" + ViewDiagnostics.view(methodHookParam.thisObject) + " failed=" + methodHookParam.hasThrowable());
                        ViewDiagnostics.depth.remove();
                    }
                }

                protected void beforeHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) {
                    Integer num = ViewDiagnostics.depth.get();
                    int intValue = num != null ? num.intValue() : 0;
                    ViewDiagnostics.depth.set(Integer.valueOf(intValue + 1));
                    ViewDiagnostics.events.put(methodHookParam, Integer.valueOf(intValue));
                    if (intValue == 0) {
                        ViewDiagnostics.log("DETACH BEGIN root=" + ViewDiagnostics.view(methodHookParam.thisObject) + " thread=" + Thread.currentThread().getName());
                    }
                }
            });
            XC_MethodHook xC_MethodHook = new XC_MethodHook() {
                public static String DONT_DEOBFUSCATE_THIS_WATERMARK_1() {
                    return "DONT DEOBFUSCATE THIS. THIS IS GOVERNMENT CODE.";
                }

                public static String DONT_DEOBFUSCATE_THIS_WATERMARK_2() {
                    return "DONT DEOBFUSCATE THIS. THIS IS GOVERNMENT CODE.";
                }

                public static String DONT_DEOBFUSCATE_THIS_WATERMARK_3() {
                    return "DONT DEOBFUSCATE THIS. THIS IS GOVERNMENT CODE.";
                }

                protected void afterHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) {
                    if (ViewDiagnostics.events.remove(methodHookParam) != null) {
                        ViewDiagnostics.log("MUTATE AFTER method=" + methodHookParam.method.getName() + " parent=" + ViewDiagnostics.view(methodHookParam.thisObject) + " error=" + methodHookParam.getThrowable());
                    }
                }

                protected void beforeHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) {
                    Integer num = ViewDiagnostics.depth.get();
                    boolean z = num != null && num.intValue() > 0;
                    StackTraceElement[] stackTrace = Thread.currentThread().getStackTrace();
                    StringBuilder sb = new StringBuilder();
                    boolean z2 = false;
                    for (StackTraceElement stackTraceElement : stackTrace) {
                        String className = stackTraceElement.getClassName();
                        if (className.startsWith("mod.") && !className.startsWith("me.lazy.ViewDiagnostics")) {
                            z2 = true;
                        }
                        if (!className.startsWith("java.lang.Thread") && !className.startsWith("me.lazy.ViewDiagnostics") && sb.length() < 6000) {
                            sb.append("\n  ").append(stackTraceElement);
                        }
                    }
                    if (z2 || z) {
                        ViewDiagnostics.events.put(methodHookParam, Boolean.TRUE);
                        ViewDiagnostics.log("MUTATE BEFORE method=" + methodHookParam.method.getName() + " duringDetach=" + z + " depth=" + num + " parent=" + ViewDiagnostics.view(methodHookParam.thisObject) + " child=" + (methodHookParam.args.length > 0 ? ViewDiagnostics.view(methodHookParam.args[0]) : "all") + ((Object) sb));
                    }
                }
            };
            String[] strArr = {"addView", "removeView", "removeViewAt", "removeViews", "removeAllViews", "removeViewInLayout", "removeAllViewsInLayout"};
            for (int i = 0; i < 7; i++) {
                XposedBridge.hookAllMethods(ViewGroup.class, strArr[i], xC_MethodHook);
            }
            XposedBridge.hookAllMethods(Activity.class, "onDestroy", new XC_MethodHook<Anon4<T>>() {
                public static String DONT_DEOBFUSCATE_THIS_WATERMARK_1() {
                    return "DONT DEOBFUSCATE THIS. THIS IS GOVERNMENT CODE.";
                }

                public static String DONT_DEOBFUSCATE_THIS_WATERMARK_2() {
                    return "DONT DEOBFUSCATE THIS. THIS IS GOVERNMENT CODE.";
                }

                public static String DONT_DEOBFUSCATE_THIS_WATERMARK_3() {
                    return "DONT DEOBFUSCATE THIS. THIS IS GOVERNMENT CODE.";
                }

                protected void beforeHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) {
                    ViewDiagnostics.log("ACTIVITY DESTROY " + methodHookParam.thisObject.getClass().getName() + "@" + Integer.toHexString(System.identityHashCode(methodHookParam.thisObject)));
                }
            });
            log("ViewGroup diagnostic hooks installed");
        } catch (Throwable th) {
            Log.e("MadnessXDiagnostic", "diagnostic install failed", th);
        }
    }

    static void log(String str) {
        Log.i("MadnessXDiagnostic", str);
    }

    static void monitor() {
        Thread thread = new Thread(new Anon1(new Handler(Looper.getMainLooper())), "MadnessMainWatch");
        thread.setDaemon(true);
        thread.start();
    }

    static String view(Object obj) {
        if (!(obj instanceof View)) {
            return String.valueOf(obj);
        }
        View view = (View) obj;
        return view.getClass().getName() + "@" + Integer.toHexString(System.identityHashCode(view)) + " id=" + view.getId() + " attached=" + view.isAttachedToWindow() + (view instanceof ViewGroup ? " children=" + ((ViewGroup) view).getChildCount() : "");
    }
}
