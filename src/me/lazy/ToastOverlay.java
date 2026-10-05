package me.lazy;

import android.app.Activity;
import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;

final class ToastOverlay {
    static Constructor<?> ctor;
    static Method dur;
    static volatile boolean resolved;
    static Method show;
    static Method text;

    ToastOverlay() {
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

    static void resolve(ClassLoader classLoader) {
        if (resolved) {
            return;
        }
        resolved = true;
        try {
            Class<?> clsFind = HookUtils.find(classLoader, "X.0pWN");
            if (clsFind == null) {
                return;
            }
            Constructor<?> declaredConstructor = clsFind.getDeclaredConstructor(Activity.class);
            ctor = declaredConstructor;
            declaredConstructor.setAccessible(true);
            for (Method method : clsFind.getDeclaredMethods()) {
                Class<?>[] parameterTypes = method.getParameterTypes();
                if (method.getReturnType() == Void.TYPE && !Modifier.isStatic(method.getModifiers())) {
                    if (parameterTypes.length == 1 && parameterTypes[0] == CharSequence.class) {
                        text = method;
                    } else if (parameterTypes.length == 1 && parameterTypes[0] == Long.TYPE) {
                        dur = method;
                    } else if (parameterTypes.length == 0 && "LJIIL".equals(method.getName())) {
                        show = method;
                    }
                }
            }
            Method[] methodArr = {text, dur, show};
            for (int i = 0; i < 3; i++) {
                Method method2 = methodArr[i];
                if (method2 != null) {
                    method2.setAccessible(true);
                }
            }
            if (text == null || show == null) {
                ctor = null;
                MadnessXEngine.MDbg("MadnessXEngine: TUX toast incomplete text=" + text + " show=" + show);
            }
        } catch (Throwable th) {
            ctor = null;
            MadnessXEngine.MDbg("MadnessXEngine: TUX toast resolve failed " + th);
        }
    }

    static void show(Activity activity, CharSequence charSequence, long j) {
        try {
            resolve(activity.getClassLoader());
            Constructor<?> constructor = ctor;
            if (constructor != null) {
                Object objNewInstance = constructor.newInstance(activity);
                text.invoke(objNewInstance, charSequence);
                Method method = dur;
                if (method != null) {
                    method.invoke(objNewInstance, Long.valueOf(j));
                }
                show.invoke(objNewInstance, new Object[0]);
                return;
            }
        } catch (Throwable th) {
            MadnessXEngine.MDbg("MadnessXEngine: TUX toast failed " + th);
        }
        MadnessXEngine.MDbg("MadnessXEngine: native TUX toast unavailable");
    }
}
