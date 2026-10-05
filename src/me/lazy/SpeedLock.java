package me.lazy;

import android.app.Activity;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.view.MotionEvent;
import de.robv.android.xposed.XC_MethodHook;
import de.robv.android.xposed.XposedBridge;
import de.robv.android.xposed.XposedHelpers;
import java.lang.Comparable;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.Locale;

final class SpeedLock<A, B extends A & Comparable<B>> {
    static volatile long downAt;
    static volatile float downX;
    static volatile float downY;
    static volatile boolean edgeDown;
    static volatile long fastAt;
    static Method getter;
    static volatile boolean internal;
    static volatile boolean locked;
    static volatile Object proxy;
    static Method setter;
    static volatile boolean toggled;
    static volatile float lockSpeed = 2.0f;
    static volatile float fastSpeed = 2.0f;

    static final class PlayReapply<A, B extends A & Comparable<B>> extends XC_MethodHook {
        PlayReapply() {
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

        protected void afterHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) {
            if (SpeedLock.locked && SpeedLock.on()) {
                try {
                    Handler handler = new Handler(Looper.getMainLooper());
                    handler.postDelayed(new Reapply(), 120L);
                    handler.postDelayed(new Reapply(), 600L);
                } catch (Throwable th) {
                }
            }
        }
    }

    static final class Reapply implements Runnable {
        Reapply() {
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
            if (SpeedLock.locked && SpeedLock.on()) {
                SpeedLock.apply(SpeedLock.lockSpeed);
            }
        }
    }

    static final class SpeedSet extends XC_MethodHook<SpeedSet[][][]> {
        SpeedSet() {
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

        protected void beforeHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) {
            try {
                SpeedLock.proxy = methodHookParam.thisObject;
                if (!SpeedLock.internal && methodHookParam.args != null && (methodHookParam.args[0] instanceof Float)) {
                    float fFloatValue = ((Float) methodHookParam.args[0]).floatValue();
                    if (fFloatValue > 1.01f) {
                        SpeedLock.fastSpeed = fFloatValue;
                        SpeedLock.fastAt = SystemClock.uptimeMillis();
                    }
                    if (SpeedLock.locked && SpeedLock.on() && Math.abs(fFloatValue - 1.0f) < 0.01f) {
                        methodHookParam.args[0] = Float.valueOf(SpeedLock.lockSpeed);
                    }
                }
            } catch (Throwable th) {
            }
        }
    }

    static final class Touch<T extends Touch<T>> extends XC_MethodHook<Touch<T>> {
        Touch() {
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

        protected void beforeHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) {
            boolean z = false;
            try {
                MotionEvent motionEvent = (MotionEvent) methodHookParam.args[0];
                int actionMasked = motionEvent.getActionMasked();
                if (actionMasked == 0) {
                    SpeedLock.downX = motionEvent.getRawX();
                    SpeedLock.downY = motionEvent.getRawY();
                    SpeedLock.downAt = SystemClock.uptimeMillis();
                    SpeedLock.toggled = false;
                    int width = ((Activity) methodHookParam.thisObject).getWindow().getDecorView().getWidth();
                    if (width > 0) {
                        float f = width;
                        if (SpeedLock.downX < 0.3f * f || SpeedLock.downX > f * 0.7f) {
                            z = true;
                        }
                    }
                    SpeedLock.edgeDown = z;
                    return;
                }
                if (actionMasked == 2 && !SpeedLock.toggled && SpeedLock.edgeDown && SpeedLock.fastAt > SpeedLock.downAt && motionEvent.getPointerCount() == 1) {
                    Activity activity = (Activity) methodHookParam.thisObject;
                    if (motionEvent.getRawY() - SpeedLock.downY >= activity.getResources().getDisplayMetrics().density * 70.0f && SpeedLock.on()) {
                        SpeedLock.toggled = true;
                        SpeedLock.locked = !SpeedLock.locked ? 1 : 0;
                        if (SpeedLock.locked) {
                            float fPrefSpeed = SpeedLock.prefSpeed();
                            if (fPrefSpeed <= 0.0f) {
                                fPrefSpeed = SpeedLock.fastSpeed;
                            }
                            SpeedLock.lockSpeed = fPrefSpeed;
                        }
                        try {
                            activity.getWindow().getDecorView().performHapticFeedback(0);
                        } catch (Throwable th) {
                        }
                        ToastOverlay.show(activity, SpeedLock.locked ? String.format(Locale.US, "%s %.1f×", MadnessXEngine.L("Скорость закреплена", "Speed locked", "Швидкість закріплено"), Float.valueOf(SpeedLock.lockSpeed)) : MadnessXEngine.L("Скорость откреплена", "Speed unlocked", "Швидкість відкріплено"), 2000L);
                        MadnessXEngine.MDbg("MadnessXEngine: speed lock " + (SpeedLock.locked ? "ON " + SpeedLock.lockSpeed : "OFF"));
                    }
                }
            } catch (Throwable th2) {
            }
        }
    }

    SpeedLock() {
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

    static void apply(float f) {
        try {
            Object objProxy = proxy();
            if (objProxy == null) {
                internal = false;
                return;
            } else {
                internal = true;
                setter.invoke(objProxy, Float.valueOf(f));
            }
        } catch (Throwable th) {
        }
        internal = false;
    }

    static void install(ClassLoader classLoader, Class<?> cls) {
        try {
            Class<?> clsFind = HookUtils.find(classLoader, "X.0qWW");
            if (clsFind == null) {
                MadnessXEngine.MDbg("MadnessXEngine: speed lock: no player proxy X.0qWW");
                return;
            }
            for (Method method : clsFind.getDeclaredMethods()) {
                Class<?>[] parameterTypes = method.getParameterTypes();
                boolean zIsStatic = Modifier.isStatic(method.getModifiers());
                if (!zIsStatic && method.getReturnType() == Void.TYPE && parameterTypes.length == 1 && parameterTypes[0] == Float.TYPE && !"seek".equals(method.getName())) {
                    if (setter != null) {
                        MadnessXEngine.MDbg("MadnessXEngine: speed lock: setter not unique");
                        return;
                    }
                    setter = method;
                }
                if (zIsStatic && parameterTypes.length == 0 && method.getReturnType().isAssignableFrom(clsFind) && method.getReturnType() != Object.class) {
                    getter = method;
                }
            }
            Method method2 = setter;
            if (method2 == null) {
                MadnessXEngine.MDbg("MadnessXEngine: speed lock: no (F)V setter");
                return;
            }
            method2.setAccessible(true);
            Method method3 = getter;
            if (method3 != null) {
                method3.setAccessible(true);
            }
            XposedBridge.hookMethod(setter, new SpeedSet());
            XposedHelpers.findAndHookMethod(Activity.class, "dispatchTouchEvent", new Object[]{MotionEvent.class, new Touch()});
            if (cls != null) {
                XposedBridge.hookAllMethods(cls, "play", new PlayReapply());
            }
            MadnessXEngine.MDbg("MadnessXEngine: speed lock hooked " + clsFind.getName() + "." + setter.getName() + "(F)");
        } catch (Throwable th) {
            MadnessXEngine.MDbg("MadnessXEngine: speed lock failed " + th);
        }
    }

    static boolean on() throws ClassNotFoundException {
        boolean zPrefEq = MadnessXEngine.prefEq("speed_lock", "1");
        return zPrefEq;
    }

    static float prefSpeed() {
        try {
            String strPrefStr = MadnessXEngine.prefStr("speed_lock_val", "");
            if (strPrefStr != null && strPrefStr.length() != 0) {
                float f = Float.parseFloat(strPrefStr);
                if (f < 1.1f) {
                    return 1.1f;
                }
                if (f > 3.0f) {
                    return 3.0f;
                }
                return f;
            }
            return 2.0f;
        } catch (Throwable th) {
            return -1.0f;
        }
    }

    static Object proxy() {
        Method method;
        Object objInvoke = proxy;
        if (objInvoke != null || (method = getter) == null) {
            return objInvoke;
        }
        try {
            objInvoke = method.invoke(null, new Object[0]);
            proxy = objInvoke;
            return objInvoke;
        } catch (Throwable th) {
            return objInvoke;
        }
    }
}
