package me.lazy;

import de.robv.android.xposed.XC_MethodHook;
import de.robv.android.xposed.XposedBridge;
import de.robv.android.xposed.XposedHelpers;
import java.util.Set;

public final class HookUtils {
    private HookUtils() {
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

    public static int all(Class<?> cls, String str, XC_MethodHook xC_MethodHook) {
        int size = 0;
        try {
            Set setHookAllMethods = XposedBridge.hookAllMethods(cls, str, xC_MethodHook);
            if (setHookAllMethods != null) {
                size = setHookAllMethods.size();
            }
            return size;
        } catch (Throwable th) {
            return 0;
        }
    }

    public static Class<?> find(ClassLoader classLoader, String str) {
        try {
            return XposedHelpers.findClass(str, classLoader);
        } catch (Throwable th) {
            return null;
        }
    }

    public static boolean hook(ClassLoader classLoader, String str, String str2, Object... objArr) {
        try {
            XposedHelpers.findAndHookMethod(str, classLoader, str2, objArr);
            return true;
        } catch (Throwable th) {
            return false;
        }
    }
}
