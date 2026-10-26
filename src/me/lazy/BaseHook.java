package me.lazy;

import de.robv.android.xposed.XC_MethodHook;

public abstract class BaseHook<T extends BaseHook<T>> extends XC_MethodHook<BaseHook<T>> {
    private final String na;
    private final String nb;

    public BaseHook() {
        String name = getClass().getName();
        int iLastIndexOf = name.lastIndexOf(46);
        name = iLastIndexOf >= 0 ? name.substring(iLastIndexOf + 1) : name;
        this.nb = "hook " + name + ".before";
        this.na = "hook " + name + ".after";
    }

    protected final void afterHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) throws Throwable {
        long jBegin = MadnessXEngine.TraceLoad.begin();
        try {
            hAfter(methodHookParam);
        } finally {
            MadnessXEngine.TraceLoad.end(this.na, jBegin);
        }
    }

    protected final void beforeHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) throws Throwable {
        long jBegin = MadnessXEngine.TraceLoad.begin();
        try {
            hBefore(methodHookParam);
        } finally {
            MadnessXEngine.TraceLoad.end(this.nb, jBegin);
        }
    }

    protected void hAfter(XC_MethodHook.MethodHookParam methodHookParam) throws Throwable {
    }

    protected void hBefore(XC_MethodHook.MethodHookParam methodHookParam) throws Throwable {
    }
}
