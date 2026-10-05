package me.lazy;

import de.robv.android.xposed.XC_MethodHook;
import de.robv.android.xposed.XposedBridge;
import de.robv.android.xposed.XposedHelpers;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.math.BigInteger;
import java.text.NumberFormat;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;

final class ExactCounters<Z> extends Object<Map<List<Map<Z, List<Z>>>, Set<Map<Z, Z[]>>>> {
    private static final ThreadLocal<NumberFormat> FORMAT = new CounterFormat(null);

    static  class Anon1 {
        public static String DONT_DEOBFUSCATE_THIS_WATERMARK_1() {
            return "DONT DEOBFUSCATE THIS. THIS IS GOVERNMENT CODE.";
        }

        public static String DONT_DEOBFUSCATE_THIS_WATERMARK_2() {
            return "DONT DEOBFUSCATE THIS. THIS IS GOVERNMENT CODE.";
        }

        public static String DONT_DEOBFUSCATE_THIS_WATERMARK_3() {
            return "DONT DEOBFUSCATE THIS. THIS IS GOVERNMENT CODE.";
        }
    }

    private static final class CompactCounter<Z> extends XC_MethodHook<Map<List<Map<Z, List<Z>>>, Set<Map<Z, Z[]>>>> {
        final Field category;
        final Field notation;

        CompactCounter(Field field, Field field2) {
            this.notation = field;
            this.category = field2;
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
                if (MadnessXEngine.prefEq("seconds", "1") && methodHookParam.args[1] != null && (((Integer) methodHookParam.args[4]).intValue() & 2) == 0) {
                    Object obj = methodHookParam.args[0];
                    if ((obj instanceof Byte) || (obj instanceof Short) || (obj instanceof Integer) || (obj instanceof Long) || (obj instanceof BigInteger)) {
                        if (obj instanceof BigInteger) {
                            if (((BigInteger) obj).signum() < 0) {
                                return;
                            }
                        } else if (((Number) obj).longValue() < 0) {
                            return;
                        }
                        Object obj2 = this.notation.get(methodHookParam.args[1]);
                        Object obj3 = this.category.get(methodHookParam.args[1]);
                        if ((obj2 instanceof Enum) && (obj3 instanceof Enum) && "COMPACT".equals(((Enum) obj2).name()) && "DECIMAL".equals(((Enum) obj3).name())) {
                            methodHookParam.setResult(((NumberFormat) ExactCounters.FORMAT.get()).format(obj));
                        }
                    }
                }
            } catch (Throwable th) {
                MadnessXEngine.TraceLoad.error("MadnessXEngine:ExactCompactCounter", th);
            }
        }
    }

    private static final class CounterFormat<A, B extends A & Comparable<B>> extends ThreadLocal {
        private CounterFormat() {
        }

         CounterFormat(Anon1 anonymousClass1) {
            this();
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
        public NumberFormat initialValue() {
            return NumberFormat.getIntegerInstance(Locale.US);
        }
    }

    private static final class IntegralCounter<Z> extends XC_MethodHook<Map<List<Map<Z, List<Z>>>, Set<Map<Z, Z[]>>>> {
        private IntegralCounter() {
        }

         IntegralCounter(Anon1 anonymousClass1) {
            this();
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
            if (MadnessXEngine.prefEq("seconds", "1")) {
                methodHookParam.setResult(((NumberFormat) ExactCounters.FORMAT.get()).format(Math.max(0L, ((Long) methodHookParam.args[0]).longValue())));
            }
        }
    }

    ExactCounters() {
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

    static void install(ClassLoader classLoader) {
        Field field = null;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        try {
            Class clsFindClass = XposedHelpers.findClass("X.178I", classLoader);
            ArrayList arrayList = new ArrayList();
            for (Method method : clsFindClass.getDeclaredMethods()) {
                if (isLongCounter(method)) {
                    arrayList.add(method);
                }
            }
            if (arrayList.size() != 2) {
                throw new IllegalStateException("legacy counter contract");
            }
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                XposedBridge.hookMethod((Method) it.next(), new IntegralCounter(objArr2 == true ? 1 : 0));
            }
            MadnessXEngine.MDbg("MadnessXEngine: exact legacy counters " + clsFindClass.getName() + " x" + arrayList.size());
            try {
                Class clsFindClass2 = XposedHelpers.findClass("X.0fYf", classLoader);
                Method method2 = null;
                for (Method method3 : clsFindClass2.getDeclaredMethods()) {
                    if (isLongCounter(method3)) {
                        if (method2 != null) {
                            throw new IllegalStateException("ambiguous feed counter");
                        }
                        method2 = method3;
                    }
                }
                if (method2 == null) {
                    throw new IllegalStateException("native feed counter contract");
                }
                XposedBridge.hookMethod(method2, new IntegralCounter(objArr == true ? 1 : 0));
                MadnessXEngine.MDbg("MadnessXEngine: exact feed counter " + clsFindClass2.getName() + "." + method2.getName());
                try {
                    Class clsFindClass3 = XposedHelpers.findClass("X.17GB", classLoader);
                    Class<?> clsFindClass4 = XposedHelpers.findClass("X.17CR", classLoader);
                    Class<?> clsFindClass5 = XposedHelpers.findClass("X.17G7", classLoader);
                    if (!clsFindClass5.isEnum()) {
                        throw new IllegalStateException("number notation enum");
                    }
                    Field field2 = null;
                    for (Field field3 : clsFindClass4.getDeclaredFields()) {
                        if (!Modifier.isStatic(field3.getModifiers())) {
                            if (field3.getType() == clsFindClass5) {
                                if (field != null) {
                                    throw new IllegalStateException("ambiguous notation");
                                }
                                field = field3;
                            } else if (field3.getType().isEnum()) {
                                try {
                                    field3.getType().getDeclaredField("DECIMAL");
                                    if (field2 != null) {
                                        throw new IllegalStateException("ambiguous number category");
                                    }
                                    field2 = field3;
                                } catch (NoSuchFieldException e) {
                                }
                            } else {
                                continue;
                            }
                        }
                    }
                    if (field == null || field2 == null) {
                        throw new IllegalStateException("number config contract");
                    }
                    field.setAccessible(true);
                    field2.setAccessible(true);
                    Method declaredMethod = clsFindClass3.getDeclaredMethod("LIZ", Number.class, clsFindClass4, Integer.TYPE, Boolean.class, Integer.TYPE);
                    if (!Modifier.isStatic(declaredMethod.getModifiers()) || declaredMethod.getReturnType() != CharSequence.class) {
                        throw new IllegalStateException("number renderer contract");
                    }
                    XposedBridge.hookMethod(declaredMethod, new CompactCounter(field, field2));
                    MadnessXEngine.MDbg("MadnessXEngine: exact decimal counters " + clsFindClass3.getName() + "." + declaredMethod.getName() + " notation=" + field.getName() + " category=" + field2.getName());
                } catch (Throwable th) {
                    MadnessXEngine.TraceLoad.error("MadnessXEngine:installExactCompactCounters", th);
                }
            } catch (Throwable th2) {
                MadnessXEngine.TraceLoad.error("MadnessXEngine:installExactFeedCounter", th2);
            }
        } catch (Throwable th3) {
            MadnessXEngine.TraceLoad.error("MadnessXEngine:installExactLegacyCounters", th3);
        }
    }

    private static boolean isLongCounter(Method method) {
        int i = 0;
        Class<?>[] parameterTypes = method.getParameterTypes();
        if (Modifier.isStatic(method.getModifiers()) && method.getReturnType() == String.class && parameterTypes.length == 1 && parameterTypes[0] == Long.TYPE) {
            i = 1;
        }
        return i;
    }
}
