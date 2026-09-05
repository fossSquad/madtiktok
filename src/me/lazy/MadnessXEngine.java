package me.lazy;

import android.R;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.app.Application;
import android.app.Dialog;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorMatrixColorFilter;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.RenderEffect;
import android.graphics.Shader;
import android.graphics.Typeface;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.RippleDrawable;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.util.Log;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import android.view.Window;
import android.view.WindowManager;
import android.view.animation.PathInterpolator;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;
import de.robv.android.xposed.IXposedHookLoadPackage;
import de.robv.android.xposed.XC_MethodHook;
import de.robv.android.xposed.XposedBridge;
import de.robv.android.xposed.XposedHelpers;
import de.robv.android.xposed.callbacks.XC_LoadPackage;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.lang.ref.WeakReference;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Member;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.WeakHashMap;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class MadnessXEngine implements IXposedHookLoadPackage {
    static final int NY_RED = -715733;
    static final int NY_SANDY = -1382185;
    static final int TICK_SANDY = -1717384;
    static final int VTAG = 2136604673;
    static boolean blockOnline;
    static boolean blockProfile;
    static boolean blockRead;
    static WeakReference<View> blurContentRef;
    static volatile String captUid;
    static boolean ctOn;
    static volatile String curNick;
    static volatile String curUniq;
    static volatile String lastCleanUrl;
    static volatile String lastMp3;
    static volatile WeakReference<Object> lastVideoRef;
    static Class<?> mtkClass;
    static boolean nyOn;
    static volatile long pickAt;
    static volatile WeakReference<Object> pickVideoRef;
    static volatile String pickedUrl;
    static boolean pubDateOn;
    static boolean secondsOnV;
    static volatile Object[] toastArgs;
    static volatile Member toastMethod;
    static volatile Object toastThis;
    static final String ADMIN_UID = "1234";
    static final String ACT_STATUS_IFACE = "com.ss.android.ugc.aweme.im.activity.status.sdk.api.ActivityStatusService";
    static final String[] PKGS = {"com.zhiliaoapp.musically", "com.ss.android.ugc.trill", "com.ss.android.ugc.aweme"};
    static final String[] VIDEO_CLASSES = {"com.ss.android.ugc.aweme.feed.model.Video", "com.bytedance.ies.ugc.aweme.rich.model.feed.model.Video"};
    static final boolean DEBUG = false;
    static volatile boolean verifyProbed = DEBUG;
    static volatile boolean toastProbed = DEBUG;
    static volatile long lastAdminHit = 0;
    static volatile boolean deferredDone = DEBUG;
    static volatile int mLog = 0;
    static volatile boolean uidSet = DEBUG;
    static volatile int netCfg = -1;
    static final HashSet<String> netLogged = new HashSet<>();
    static volatile boolean ghostHooked = DEBUG;
    static final WeakHashMap<Object, Boolean> animDone = new WeakHashMap<>();
    static final HashSet<String> diagLogged = new HashSet<>();
    static volatile int xlLog = 0;
    static volatile int dlLog = 0;
    static volatile int nyCfg = -1;
    static long nyLast = 0;
    static volatile int ctCfg = -1;
    static long ctLast = 0;
    static final ThreadLocal<Long> pendingCmt = new ThreadLocal<>();
    static volatile int nwmLog = 0;
    static final Object pickLock = new Object();
    static volatile int dlcLog = 0;
    static volatile int pmLog = 0;
    static volatile int pmLog2 = 0;
    static volatile int pmLog3 = 0;
    static volatile int bmpLog = 0;
    static volatile int saveLog = 0;
    static volatile int insLog = 0;
    static volatile int dlgLog = 0;
    static final WeakHashMap<Dialog, Object> blurDlgs = new WeakHashMap<>();
    static int blurCount = 0;
    static volatile boolean lobbyHooked = DEBUG;
    static volatile boolean otHooked = DEBUG;
    static final WeakHashMap<Object, View> slotViews = new WeakHashMap<>();
    static final WeakHashMap<Object, ArrayList<View>> cmtBlur = new WeakHashMap<>();
    static volatile boolean cmtTreeDumped = DEBUG;
    static volatile boolean cmtOpen = DEBUG;
    static volatile int wmLog = 0;
    static volatile int wmpLog = 0;
    static volatile int offCfg = -1;
    static long offMs = 0;
    static volatile int greenLog = 0;
    static final HashSet<String> vlogged = new HashSet<>();
    static volatile int ljiLog = 0;
    static volatile int pbLog = 0;
    static final HashSet<String> tlogged = new HashSet<>();
    static volatile int toastLog = 0;
    static volatile boolean vtypeLogged = DEBUG;
    static volatile boolean toastShowLogged = DEBUG;
    static volatile boolean liveLogged = DEBUG;
    static volatile boolean wmLogged = DEBUG;
    static volatile boolean toast2Probed = DEBUG;
    static final HashSet<String> fragLogged = new HashSet<>();
    static final Pattern DATEPAT = Pattern.compile("^·\\s*\\d+\\s*(с|сек|мин|ч|дн|д|нед|мес|г)\\.?\\s*назад$|^·\\s*(сегодня|вчера)(\\s+.*)?$", 2);
    static volatile int bannerLog = 0;
    static volatile int secCfg = -1;
    static volatile int pubCfg = -1;
    static volatile int feedLog = 0;

    static final class ActiveCapture extends XC_MethodHook<? extends ActiveCapture> {
        final ClassLoader cl;

        ActiveCapture(ClassLoader classLoader) {
            this.cl = classLoader;
        }

        protected void afterHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) {
            try {
                Object result = methodHookParam.getResult();
                if (result == null) {
                    return;
                }
                XposedHelpers.callStaticMethod(XposedHelpers.findClass("mod.MadnessTikTok", this.cl), "captureActiveStatus", new Object[]{result});
            } catch (Throwable th) {
            }
        }
    }

    static final class AddBtnOnCreate<Z> extends XC_MethodHook<Map<List<Map<Z, List<Z>>>, Set<Map<Z, Z[]>>>> {
        final ClassLoader cl;

        AddBtnOnCreate(ClassLoader classLoader) {
            this.cl = classLoader;
        }

        protected void afterHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) {
            try {
                Object result = methodHookParam.getResult();
                if (result instanceof View) {
                    int[] iArr = {0, 120, 300, 700, 1300};
                    for (int i = 0; i < 5; i++) {
                        ((View) result).postDelayed(new Insert((View) result, this.cl), iArr[i]);
                    }
                }
            } catch (Throwable th) {
            }
        }
    }

    static final class AddDownloadBtn extends XC_MethodHook<? extends AddDownloadBtn> {
        final ClassLoader cl;

        AddDownloadBtn(ClassLoader classLoader) {
            this.cl = classLoader;
        }

        protected void afterHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) {
            try {
                Object obj = (methodHookParam.args == null || methodHookParam.args.length <= 0) ? null : methodHookParam.args[0];
                if (obj instanceof View) {
                    int[] iArr = {0, 150, 400, 900, 1600};
                    for (int i = 0; i < 5; i++) {
                        ((View) obj).postDelayed(new Insert((View) obj, this.cl), iArr[i]);
                    }
                }
            } catch (Throwable th) {
            }
        }
    }

    static final class AndroidToast<A, B extends A & Comparable<B>> implements Runnable {
        final Context c;
        final String m;

        AndroidToast(Context context, String str) {
            this.c = context;
            this.m = str;
        }

        @Override
        public void run() {
            try {
                Toast.makeText(this.c, this.m, 0).show();
            } catch (Throwable th) {
            }
        }
    }

    static final class AnimActivity<T extends AnimActivity<T>> extends XC_MethodHook<AnimActivity<T>> {
        AnimActivity() {
        }

        protected void afterHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) {
            try {
                if (MadnessXEngine.animTuneOn()) {
                    Object obj = methodHookParam.thisObject;
                    synchronized (MadnessXEngine.animDone) {
                        if (MadnessXEngine.animDone.containsKey(obj)) {
                            return;
                        }
                        MadnessXEngine.animDone.put(obj, Boolean.TRUE);
                        MadnessXEngine.postEnter(((Activity) obj).findViewById(R.id.content));
                    }
                }
            } catch (Throwable th) {
            }
        }
    }

    static final class AnimDialog extends XC_MethodHook<? extends AnimDialog> {
        AnimDialog() {
        }

        protected void afterHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) {
            Window window;
            try {
                if (MadnessXEngine.animTuneOn() && (window = (Window) XposedHelpers.callMethod(methodHookParam.thisObject, "getWindow", new Object[0])) != null) {
                    MadnessXEngine.postEnter(window.getDecorView());
                }
            } catch (Throwable th) {
            }
        }
    }

    static final class AnimFragment extends XC_MethodHook<AnimFragment[][][]> {
        AnimFragment() {
        }

        protected void afterHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) {
            try {
                if (MadnessXEngine.animTuneOn()) {
                    Object obj = methodHookParam.thisObject;
                    synchronized (MadnessXEngine.animDone) {
                        if (MadnessXEngine.animDone.containsKey(obj)) {
                            return;
                        }
                        MadnessXEngine.animDone.put(obj, Boolean.TRUE);
                        Object objCallMethod = XposedHelpers.callMethod(obj, "getView", new Object[0]);
                        if (objCallMethod instanceof View) {
                            MadnessXEngine.postEnter((View) objCallMethod);
                        }
                    }
                }
            } catch (Throwable th) {
            }
        }
    }

    static final class AutoScrollBtnGrab<A, B extends A & Comparable<B>> extends XC_MethodHook {
        static volatile boolean logged = MadnessXEngine.DEBUG;
        final ClassLoader cl;

        AutoScrollBtnGrab(ClassLoader classLoader) {
            this.cl = classLoader;
        }

        protected void afterHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) {
            try {
                if (methodHookParam.thisObject == null) {
                    return;
                }
                XposedHelpers.setStaticObjectField(XposedHelpers.findClass("mod.MadnessTikTok", this.cl), "autoScrollBtn", methodHookParam.thisObject);
                if (logged) {
                    return;
                }
                logged = true;
                MadnessXEngine.MDbg("MadnessXEngine: autoscroll button captured " + methodHookParam.thisObject.getClass().getSimpleName());
            } catch (Throwable th) {
            }
        }
    }

    static final class AutoScrollGrab extends XC_MethodHook<AutoScrollGrab[][][]> {
        static volatile boolean logged = MadnessXEngine.DEBUG;
        final ClassLoader cl;

        AutoScrollGrab(ClassLoader classLoader) {
            this.cl = classLoader;
        }

        protected void afterHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) {
            try {
                if (methodHookParam.thisObject == null) {
                    return;
                }
                XposedHelpers.setStaticObjectField(XposedHelpers.findClass("mod.MadnessTikTok", this.cl), "autoScrollComp", methodHookParam.thisObject);
                if (logged) {
                    return;
                }
                logged = true;
                MadnessXEngine.MDbg("MadnessXEngine: AutoScroll instance captured via " + methodHookParam.method.getName());
            } catch (Throwable th) {
                if (logged) {
                    return;
                }
                logged = true;
                MadnessXEngine.MDbg("MadnessXEngine: AutoScroll capture FAILED " + th);
            }
        }
    }

    static final class AutoScrollSvcGrab extends XC_MethodHook<? extends AutoScrollSvcGrab> {
        static volatile boolean logged = MadnessXEngine.DEBUG;
        final ClassLoader cl;

        AutoScrollSvcGrab(ClassLoader classLoader) {
            this.cl = classLoader;
        }

        protected void beforeHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) {
            try {
                if (methodHookParam.thisObject != null) {
                    XposedHelpers.setStaticObjectField(XposedHelpers.findClass("mod.MadnessTikTok", this.cl), "autoScrollSvc", methodHookParam.thisObject);
                    if (logged) {
                        return;
                    }
                    logged = true;
                    MadnessXEngine.MDbg("MadnessXEngine: AutoScroll SERVICE captured " + methodHookParam.thisObject.getClass().getName());
                }
            } catch (Throwable th) {
            }
        }
    }

    static final class BadgeApply implements Runnable {
        final TextView tv;

        BadgeApply(TextView textView) {
            this.tv = textView;
        }

        @Override
        public void run() {
            try {
                int lineHeight = this.tv.getLineHeight();
                if (lineHeight <= 0) {
                    lineHeight = (int) this.tv.getTextSize();
                }
                if (lineHeight <= 0) {
                    lineHeight = 40;
                }
                Drawable drawableRedVerify = MadnessXEngine.redVerify(lineHeight);
                this.tv.setCompoundDrawablePadding(Math.max(6, lineHeight / 6));
                this.tv.setCompoundDrawablesRelativeWithIntrinsicBounds((Drawable) null, (Drawable) null, drawableRedVerify, (Drawable) null);
            } catch (Throwable th) {
            }
        }
    }

    static final class BannerProbe extends XC_MethodHook<BannerProbe[][][]> {
        BannerProbe() {
        }

        protected void beforeHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) {
            try {
                if (methodHookParam.args == null || methodHookParam.args.length <= 0 || !(methodHookParam.args[0] instanceof CharSequence)) {
                    return;
                }
                MadnessXEngine.bannerProbe(methodHookParam.args[0].toString().trim(), methodHookParam.thisObject);
            } catch (Throwable th) {
            }
        }
    }

    static final class BmpDiag<A, B extends A & Comparable<B>> extends XC_MethodHook {
        BmpDiag() {
        }

        protected void beforeHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) {
            try {
                if (MadnessXEngine.bmpLog >= 12) {
                    return;
                }
                if (((methodHookParam.args == null || methodHookParam.args.length <= 2) ? null : methodHookParam.args[2]) instanceof FileOutputStream) {
                    MadnessXEngine.bmpLog++;
                    StringBuilder sb = new StringBuilder("MadnessXEngine BMP compress->file:");
                    StackTraceElement[] stackTrace = Thread.currentThread().getStackTrace();
                    for (int i = 3; i < Math.min(stackTrace.length, 24); i++) {
                        sb.append("\n    ").append(stackTrace[i]);
                    }
                    MadnessXEngine.MDbg(sb.toString());
                }
            } catch (Throwable th) {
            }
        }
    }

    static final class CaptureUid<Z> extends XC_MethodHook<Map<List<Map<Z, List<Z>>>, Set<Map<Z, Z[]>>>> {
        final ClassLoader cl;

        CaptureUid(ClassLoader classLoader) {
            this.cl = classLoader;
        }

        protected void afterHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) {
            Object result;
            Object objCallMethod;
            try {
                if (MadnessXEngine.uidSet || (result = methodHookParam.getResult()) == null) {
                    return;
                }
                String string = result.toString();
                if (string.length() > 1 && !"0".equals(string) && !"null".equals(string)) {
                    MadnessXEngine.uidSet = true;
                    MadnessXEngine.captUid = string;
                    XposedHelpers.setStaticObjectField(XposedHelpers.findClass("mod.MadnessTikTok", this.cl), "captUid", string);
                    try {
                        Object objCallMethod2 = XposedHelpers.callMethod(methodHookParam.thisObject, "getCurrentUser", new Object[0]);
                        if (objCallMethod2 != null && (objCallMethod = XposedHelpers.callMethod(objCallMethod2, "getNickname", new Object[0])) != null) {
                            MadnessXEngine.curNick = objCallMethod.toString();
                        }
                    } catch (Throwable th) {
                    }
                    MadnessXEngine.MDbg("MadnessXEngine: captured current uid " + string + " nick=" + MadnessXEngine.curNick);
                }
            } catch (Throwable th2) {
            }
        }
    }

    static final class ClearBlur implements Runnable {
        final View v;

        ClearBlur(View view) {
            this.v = view;
        }

        @Override
        public void run() {
            try {
                if (Build.VERSION.SDK_INT >= 31) {
                    this.v.setRenderEffect(null);
                }
            } catch (Throwable th) {
            }
        }
    }

    static final class ColorArgRemap extends XC_MethodHook<? extends ColorArgRemap> {
        ColorArgRemap() {
        }

        protected void beforeHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) {
            try {
                MadnessXEngine.loadNy();
                if (MadnessXEngine.nyOn && methodHookParam.args != null && methodHookParam.args.length != 0 && (methodHookParam.args[0] instanceof Integer) && ((Integer) methodHookParam.args[0]).intValue() == MadnessXEngine.NY_SANDY) {
                    methodHookParam.args[0] = Integer.valueOf(MadnessXEngine.NY_RED);
                }
            } catch (Throwable th) {
            }
        }
    }

    static final class ColorRemap extends XC_MethodHook<ColorRemap[][][]> {
        ColorRemap() {
        }

        protected void afterHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) {
            try {
                MadnessXEngine.loadNy();
                if (MadnessXEngine.nyOn) {
                    Object result = methodHookParam.getResult();
                    if ((result instanceof Integer) && ((Integer) result).intValue() == MadnessXEngine.NY_SANDY) {
                        methodHookParam.setResult(Integer.valueOf(MadnessXEngine.NY_RED));
                    }
                }
            } catch (Throwable th) {
            }
        }
    }

    static final class CommentBlurApply<Z> extends Object<Map<List<Map<Z, List<Z>>>, Set<Map<Z, Z[]>>>> implements Runnable {
        final Object frag;
        final View fv;

        CommentBlurApply(Object obj, View view) {
            this.frag = obj;
            this.fv = view;
        }

        @Override
        public void run() {
            try {
                View rootView = this.fv.getRootView();
                int width = rootView.getWidth();
                int height = rootView.getHeight();
                if (width > 0 && height > 0) {
                    MadnessXEngine.frostPanelTree(this.fv, width, height, 0);
                    Object parent = this.fv.getParent();
                    for (int i = 0; i < 16 && (parent instanceof View); i++) {
                        View view = (View) parent;
                        MadnessXEngine.frostBg(view, width, height);
                        if (view.getId() == 16908290) {
                            return;
                        }
                        parent = view.getParent();
                    }
                }
            } catch (Throwable th) {
            }
        }
    }

    static final class CommentBlurClear extends XC_MethodHook<? extends CommentBlurClear> {
        CommentBlurClear() {
        }

        protected void afterHookedMethod(de.robv.android.xposed.XC_MethodHook.MethodHookParam r12) {

            throw new UnsupportedOperationException("Method not decompiled: me.lazy.MadnessXEngine.CommentBlurClear.afterHookedMethod(de.robv.android.xposed.XC_MethodHook$MethodHookParam):void");
        }
    }

    static final class CommentBlurRes<A, B extends A & Comparable<B>> extends XC_MethodHook {
        CommentBlurRes() {
        }

        protected void afterHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) {
            try {
                if (Build.VERSION.SDK_INT >= 31 && MadnessXEngine.prefEq("iface_blur", "1")) {
                    Object obj = methodHookParam.thisObject;
                    if (MadnessXEngine.isCommentContainer(obj)) {
                        MadnessXEngine.cmtOpen = true;
                        Object objCallMethod = XposedHelpers.callMethod(obj, "getView", new Object[0]);
                        if (objCallMethod instanceof View) {
                            View view = (View) objCallMethod;
                            view.post(new CommentBlurApply(obj, view));
                            view.postDelayed(new CommentBlurApply(obj, view), 250L);
                            view.postDelayed(new CommentBlurApply(obj, view), 550L);
                        }
                    }
                }
            } catch (Throwable th) {
            }
        }
    }

    static final class CommentTextRewrite<A, B extends A & Comparable<B>> extends XC_MethodHook {
        CommentTextRewrite() {
        }

        protected void beforeHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) {
            try {
                Long l = MadnessXEngine.pendingCmt.get();
                if (l == null || methodHookParam.args == null || methodHookParam.args.length == 0 || !(methodHookParam.args[0] instanceof CharSequence) || !MadnessXEngine.cmtTimeish((CharSequence) methodHookParam.args[0])) {
                    return;
                }
                MadnessXEngine.pendingCmt.remove();
                methodHookParam.args[0] = MadnessXEngine.fmtCommentTime(l.longValue() * 1000);
            } catch (Throwable th) {
            }
        }
    }

    static final class CommentTimeCapture<A, B extends A & Comparable<B>> extends XC_MethodHook {
        CommentTimeCapture() {
        }

        protected void afterHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) {
            try {
                MadnessXEngine.loadCt();
                if (MadnessXEngine.ctOn) {
                    Object result = methodHookParam.getResult();
                    if (result instanceof Number) {
                        long jLongValue = ((Number) result).longValue();
                        if (jLongValue > 1000000000) {
                            MadnessXEngine.pendingCmt.set(Long.valueOf(jLongValue));
                        }
                    }
                }
            } catch (Throwable th) {
            }
        }
    }

    static final class CredLazy extends XC_MethodHook<CredLazy[][][]> {
        CredLazy() {
        }

        protected void afterHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) {
            try {
                ClassLoader classLoader = methodHookParam.thisObject.getClass().getClassLoader();
                MadnessXEngine.armLobby(classLoader);
                MadnessXEngine.armOneTap(classLoader);
            } catch (Throwable th) {
            }
        }
    }

    static final class CslArgRemap extends XC_MethodHook<? extends CslArgRemap> {
        CslArgRemap() {
        }

        protected void beforeHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) {
            try {
                MadnessXEngine.loadNy();
                if (MadnessXEngine.nyOn && methodHookParam.args != null && methodHookParam.args.length != 0 && (methodHookParam.args[0] instanceof ColorStateList) && ((ColorStateList) methodHookParam.args[0]).getDefaultColor() == MadnessXEngine.NY_SANDY) {
                    methodHookParam.args[0] = ColorStateList.valueOf(MadnessXEngine.NY_RED);
                }
            } catch (Throwable th) {
            }
        }
    }

    static final class CslRemap<Z> extends XC_MethodHook<Map<List<Map<Z, List<Z>>>, Set<Map<Z, Z[]>>>> {
        CslRemap() {
        }

        protected void afterHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) {
            try {
                MadnessXEngine.loadNy();
                if (MadnessXEngine.nyOn) {
                    Object result = methodHookParam.getResult();
                    if ((result instanceof ColorStateList) && ((ColorStateList) result).getDefaultColor() == MadnessXEngine.NY_SANDY) {
                        methodHookParam.setResult(ColorStateList.valueOf(MadnessXEngine.NY_RED));
                    }
                }
            } catch (Throwable th) {
            }
        }
    }

    static final class DateRewriter extends XC_MethodHook<? extends DateRewriter> {
        final ClassLoader cl;

        DateRewriter(ClassLoader classLoader) {
            this.cl = classLoader;
        }

        protected void beforeHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) {
            try {
                if (methodHookParam.args != null && methodHookParam.args.length != 0 && (methodHookParam.args[0] instanceof CharSequence)) {
                    String strTrim = methodHookParam.args[0].toString().trim();
                    MadnessXEngine.bannerProbe(strTrim, methodHookParam.thisObject);
                    if (MadnessXEngine.DATEPAT.matcher(strTrim).matches()) {
                        if (methodHookParam.thisObject instanceof View) {
                            View view = (View) methodHookParam.thisObject;
                            if (MadnessXEngine.inChatOrStory(view)) {
                                return;
                            }
                            try {
                                if (!"1".equals(view.getContext().getSharedPreferences("ttmod", 0).getString("pub_date", "0"))) {
                                    return;
                                }
                            } catch (Throwable th) {
                            }
                        }
                        long jCreateTimeMs = createTimeMs();
                        if (jCreateTimeMs <= 0) {
                            return;
                        }
                        methodHookParam.args[0] = (strTrim.startsWith("·") ? "· " : "") + fmtDate(jCreateTimeMs);
                        if (methodHookParam.thisObject instanceof View) {
                            ((View) methodHookParam.thisObject).post(new MakeVisible((View) methodHookParam.thisObject));
                        }
                    }
                }
            } catch (Throwable th2) {
            }
        }

        long createTimeMs() {
            try {
                Object staticObjectField = XposedHelpers.getStaticObjectField(XposedHelpers.findClass("mod.MadnessTikTok", this.cl), "currentAweme");
                if (staticObjectField == null) {
                    return 0L;
                }
                Object objCallMethod = XposedHelpers.callMethod(staticObjectField, "getCreateTime", new Object[0]);
                long jLongValue = objCallMethod instanceof Number ? ((Number) objCallMethod).longValue() : 0L;
                if (jLongValue > 0) {
                    return (jLongValue * 1000);
                }
                return 0L;
            } catch (Throwable th) {
                return 0L;
            }
        }

        String fmtDate(long j) {
            return MadnessXEngine.fmtVideoDate(j);
        }
    }

    static final class DiagHook extends XC_MethodHook<? extends DiagHook> {
        final String tag;

        DiagHook(String str) {
            this.tag = str;
        }

        protected void beforeHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) {
            int length = 0;
            try {
                StringBuilder sbAppend = new StringBuilder().append(this.tag).append(".").append(methodHookParam.method.getName()).append("/");
                if (methodHookParam.args != null) {
                    length = methodHookParam.args.length;
                }
                String string = sbAppend.append(length).toString();
                if (MadnessXEngine.diagLogged.size() >= 150 || !MadnessXEngine.diagLogged.add(string)) {
                    return;
                }
                MadnessXEngine.MDbg("MadnessXEngine DIAG " + string);
            } catch (Throwable th) {
            }
        }
    }

    static final class DlDiag<T extends DlDiag<T>> extends XC_MethodHook<DlDiag<T>> {
        DlDiag() {
        }

        protected void beforeHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) {
            Object objectField;
            try {
                if (MadnessXEngine.dlLog >= 10 || methodHookParam.args == null || methodHookParam.args.length <= 0) {
                    return;
                }
                MadnessXEngine.dlLog++;
                try {
                    objectField = XposedHelpers.getObjectField(methodHookParam.args[0], "mUri");
                } catch (Throwable th) {
                    objectField = null;
                }
                MadnessXEngine.MDbg("MadnessXEngine DLREQ uri=" + objectField);
            } catch (Throwable th2) {
            }
        }
    }

    static final class DlUrlClean<Z> extends XC_MethodHook<Map<List<Map<Z, List<Z>>>, Set<Map<Z, Z[]>>>> {
        DlUrlClean() {
        }

        protected void beforeHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) {
            String strPickForDownload;
            boolean z = true;
            try {
                if (methodHookParam.args == null) {
                    return;
                }
                for (int i = 0; i < methodHookParam.args.length; i++) {
                    if (methodHookParam.args[i] instanceof String) {
                        String str = (String) methodHookParam.args[i];
                        if (str == null || !str.startsWith("http")) {
                            return;
                        }
                        if (!str.contains("/video/") && !str.contains("mime_type=video")) {
                            z = MadnessXEngine.DEBUG;
                        }
                        if (z && MadnessXEngine.dlMode() == 2 && Looper.myLooper() != Looper.getMainLooper() && (strPickForDownload = MadnessXEngine.pickForDownload()) != null && strPickForDownload.startsWith("http")) {
                            methodHookParam.args[i] = strPickForDownload;
                            MadnessXEngine.lastCleanUrl = strPickForDownload;
                            return;
                        }
                        if (MadnessXEngine.photoWm(str)) {
                            String strCleanPhoto = MadnessXEngine.cleanPhoto(str);
                            if (strCleanPhoto == null || strCleanPhoto.equals(str)) {
                                return;
                            }
                            methodHookParam.args[i] = strCleanPhoto;
                            return;
                        }
                        if ((MadnessXEngine.wmUrl(str) || z) && MadnessXEngine.lastCleanUrl != null && MadnessXEngine.lastCleanUrl.startsWith("http") && !MadnessXEngine.lastCleanUrl.equals(str)) {
                            methodHookParam.args[i] = MadnessXEngine.lastCleanUrl;
                            return;
                        }
                        return;
                    }
                }
            } catch (Throwable th) {
            }
        }
    }

    static final class DlgDiag extends XC_MethodHook<? extends DlgDiag> {
        DlgDiag() {
        }

        protected void afterHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) {
            try {
                Dialog dialog = (Dialog) methodHookParam.thisObject;
                View decorView = dialog.getWindow() != null ? dialog.getWindow().getDecorView() : null;
                if (decorView != null) {
                    decorView.postDelayed(new DlgDump(decorView), 900L);
                    decorView.postDelayed(new DlgDump(decorView), 2600L);
                }
            } catch (Throwable th) {
            }
        }
    }

    static final class DlgDump implements Runnable {
        final View decor;

        DlgDump(View view) {
            this.decor = view;
        }

        @Override
        public void run() {
            try {
                if (MadnessXEngine.sheetHasAction(this.decor) && MadnessXEngine.dlgLog < 6) {
                    MadnessXEngine.dlgLog++;
                    MadnessXEngine.MDbg("===== DIALOG SHEET (window) =====");
                    MadnessXEngine.dumpV(this.decor, 0, new int[]{220});
                }
            } catch (Throwable th) {
            }
        }
    }

    static final class EnsureBoot<T extends EnsureBoot<T>> extends XC_MethodHook<EnsureBoot<T>> {
        final ClassLoader cl;

        EnsureBoot(ClassLoader classLoader) {
            this.cl = classLoader;
        }

        protected void afterHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) {
            try {
                XposedHelpers.callStaticMethod(XposedHelpers.findClass("mod.MadnessTikTok", this.cl), "ensureUI", new Object[0]);
                MadnessXEngine.MDbg("MadnessXEngine: ensureUI() bootstrapped");
            } catch (Throwable th) {
                MadnessXEngine.MDbg("MadnessXEngine: ensureUI boot failed " + th);
            }
            try {
                MadnessXEngine.registerDeferredHooks(this.cl);
            } catch (Throwable th2) {
                MadnessXEngine.MDbg("MadnessXEngine: deferred hooks failed " + th2);
            }
        }
    }

    static final class EnterRun implements Runnable {
        final View v;

        EnterRun(View view) {
            this.v = view;
        }

        @Override
        public void run() {
            MadnessXEngine.playEnter(this.v);
        }
    }

    static final class FeedDateBind extends XC_MethodHook<FeedDateBind[][][]> {
        final ClassLoader cl;

        FeedDateBind(ClassLoader classLoader) {
            this.cl = classLoader;
        }

        protected void afterHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) {
            String str;
            String string;
            try {
                if (MadnessXEngine.pubDateOn()) {
                    Object obj = (methodHookParam.args == null || methodHookParam.args.length <= 0) ? null : methodHookParam.args[0];
                    if (obj == null) {
                        return;
                    }
                    Object objTryCall = MadnessXEngine.tryCall(obj, "getCreateTime");
                    long jLongValue = objTryCall instanceof Number ? ((Number) objTryCall).longValue() : 0L;
                    if (jLongValue <= 0) {
                        return;
                    }
                    long j = jLongValue * 1000;
                    Object objTryCall2 = MadnessXEngine.tryCall(obj, "getAuthor");
                    if (objTryCall2 != null) {
                        Object objTryCall3 = MadnessXEngine.tryCall(objTryCall2, "getNickname");
                        String string2 = objTryCall3 != null ? objTryCall3.toString() : null;
                        Object objTryCall4 = MadnessXEngine.tryCall(objTryCall2, "getUniqueId");
                        string = objTryCall4 != null ? objTryCall4.toString() : null;
                        str = string2;
                    } else {
                        str = null;
                        string = null;
                    }
                    List<View> listCellViews = cellViews(methodHookParam.thisObject);
                    if (listCellViews.isEmpty()) {
                        return;
                    }
                    listCellViews.get(0).post(new FeedDateRun2(listCellViews, str, string, j));
                }
            } catch (Throwable th) {
            }
        }

        List<View> cellViews(Object obj) {
            ArrayList arrayList = new ArrayList();
            try {
                int i = 0;
                for (Class<?> superclass = obj.getClass(); i < 6 && superclass != null; superclass = superclass.getSuperclass()) {
                    for (Field field : superclass.getDeclaredFields()) {
                        if (View.class.isAssignableFrom(field.getType())) {
                            try {
                                field.setAccessible(true);
                                Object obj2 = field.get(obj);
                                if ((obj2 instanceof View) && !arrayList.contains(obj2)) {
                                    arrayList.add((View) obj2);
                                }
                            } catch (Throwable th) {
                            }
                        }
                    }
                    i++;
                }
            } catch (Throwable th2) {
            }
            return arrayList;
        }
    }

    static final class FeedDateRun2 implements Runnable {
        final String nick;
        final List<View> roots;
        final long t;
        int tries = 0;
        final String uniq;

        FeedDateRun2(List<View> list, String str, String str2, long j) {
            this.roots = list;
            this.nick = str;
            this.uniq = str2;
            this.t = j;
        }

        TextView findAuthor(View view, String str, String str2) {
            CharSequence text;
            try {
                if ((view instanceof TextView) && ((TextView) view).getVisibility() == 0 && (text = ((TextView) view).getText()) != null) {
                    String strTrim = text.toString().trim();
                    if (strTrim.length() > 0 && strTrim.length() < 80) {
                        if (str != null && str.length() > 1 && (strTrim.equals(str) || strTrim.contains(str) || str.contains(strTrim))) {
                            return (TextView) view;
                        }
                        if (str2 != null && str2.length() > 1 && (strTrim.equals(str2) || strTrim.equals("@" + str2) || strTrim.contains(str2))) {
                            return (TextView) view;
                        }
                    }
                }
                if (!(view instanceof ViewGroup)) {
                    return null;
                }
                ViewGroup viewGroup = (ViewGroup) view;
                for (int i = 0; i < viewGroup.getChildCount(); i++) {
                    TextView textViewFindAuthor = findAuthor(viewGroup.getChildAt(i), str, str2);
                    if (textViewFindAuthor != null) {
                        return textViewFindAuthor;
                    }
                }
                return null;
            } catch (Throwable th) {
                return null;
            }
        }

        TextView findNativeDate(View view) {
            CharSequence text;
            try {
                if ((view instanceof TextView) && !"mds_feeddate".equals(view.getTag()) && ((TextView) view).getVisibility() == 0 && (text = ((TextView) view).getText()) != null) {
                    String strTrim = text.toString().trim();
                    if (strTrim.length() > 0 && strTrim.length() < 40) {
                        String lowerCase = strTrim.toLowerCase();
                        if (lowerCase.contains("назад") || lowerCase.contains(" ago") || lowerCase.contains("сегодня") || lowerCase.contains("вчера") || strTrim.matches("·?\\s*(\\d{1,2}[-.]\\d{1,2}([-.]\\d{2,4})?|\\d{4}[-.]\\d{1,2}[-.]\\d{1,2})(\\s+\\d{1,2}:\\d{2}(:\\d{2})?)?")) {
                            return (TextView) view;
                        }
                    }
                }
                if (!(view instanceof ViewGroup)) {
                    return null;
                }
                ViewGroup viewGroup = (ViewGroup) view;
                for (int i = 0; i < viewGroup.getChildCount(); i++) {
                    TextView textViewFindNativeDate = findNativeDate(viewGroup.getChildAt(i));
                    if (textViewFindNativeDate != null) {
                        return textViewFindNativeDate;
                    }
                }
                return null;
            } catch (Throwable th) {
                return null;
            }
        }

        TextView findUser(View view) {
            CharSequence text;
            try {
                if ((view instanceof TextView) && (text = ((TextView) view).getText()) != null) {
                    String strTrim = text.toString().trim();
                    if (strTrim.startsWith("@") && strTrim.length() > 1 && strTrim.length() < 40) {
                        return (TextView) view;
                    }
                }
                if (!(view instanceof ViewGroup)) {
                    return null;
                }
                ViewGroup viewGroup = (ViewGroup) view;
                for (int i = 0; i < viewGroup.getChildCount(); i++) {
                    TextView textViewFindUser = findUser(viewGroup.getChildAt(i));
                    if (textViewFindUser != null) {
                        return textViewFindUser;
                    }
                }
                return null;
            } catch (Throwable th) {
                return null;
            }
        }

        @Override
        public void run() {
            boolean z = MadnessXEngine.DEBUG;
            try {
                String str = "· " + MadnessXEngine.fmtVideoDate(this.t);
                Iterator<View> it = this.roots.iterator();
                while (it.hasNext()) {
                    View viewFindViewWithTag = it.next().findViewWithTag("mds_feeddate");
                    if (viewFindViewWithTag instanceof TextView) {
                        ((TextView) viewFindViewWithTag).setText(str);
                        return;
                    }
                }
                Iterator<View> it2 = this.roots.iterator();
                while (it2.hasNext()) {
                    TextView textViewFindNativeDate = findNativeDate(it2.next());
                    if (textViewFindNativeDate != null) {
                        if (textViewFindNativeDate.getText() != null && textViewFindNativeDate.getText().toString().trim().startsWith("·")) {
                            z = true;
                        }
                        textViewFindNativeDate.setText((z ? "· " : "") + MadnessXEngine.fmtVideoDate(this.t));
                        return;
                    }
                }
                Iterator<View> it3 = this.roots.iterator();
                TextView textViewFindUser = null;
                while (it3.hasNext() && (textViewFindUser = findAuthor(it3.next(), this.nick, this.uniq)) == null) {
                }
                if (textViewFindUser == null) {
                    Iterator<View> it4 = this.roots.iterator();
                    while (it4.hasNext() && (textViewFindUser = findUser(it4.next())) == null) {
                    }
                }
                if (textViewFindUser == null) {
                    int i = this.tries;
                    this.tries = i + 1;
                    if (i < 3 && !this.roots.isEmpty()) {
                        this.roots.get(0).postDelayed(this, 250L);
                        return;
                    } else {
                        if (MadnessXEngine.feedLog < 8) {
                            MadnessXEngine.feedLog++;
                            MadnessXEngine.MDbg("MadnessXEngine FEEDDATE nick=" + this.nick + " userFound=false");
                            return;
                        }
                        return;
                    }
                }
                if (textViewFindUser.getParent() instanceof ViewGroup) {
                    ViewGroup viewGroup = (ViewGroup) textViewFindUser.getParent();
                    Context context = textViewFindUser.getContext();
                    TextView textView = new TextView(context);
                    textView.setText(str);
                    textView.setTag("mds_feeddate");
                    textView.setMaxLines(1);
                    try {
                        textView.setTextSize(0, textViewFindUser.getTextSize() * 0.92f);
                    } catch (Throwable th) {
                    }
                    try {
                        textView.setTypeface(textViewFindUser.getTypeface());
                    } catch (Throwable th2) {
                    }
                    try {
                        textView.setTextColor((textViewFindUser.getCurrentTextColor() & 16777215) | (-1728053248));
                    } catch (Throwable th3) {
                    }
                    float f = context.getResources().getDisplayMetrics().density;
                    if (textViewFindUser.getLayoutParams() instanceof ViewGroup.MarginLayoutParams) {
                        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
                        layoutParams.leftMargin = (int) (f * 5.0f);
                        textView.setLayoutParams(layoutParams);
                    } else {
                        textView.setPadding((int) (f * 5.0f), 0, 0, 0);
                    }
                    viewGroup.addView(textView, viewGroup.indexOfChild(textViewFindUser) + 1);
                    if (MadnessXEngine.feedLog < 8) {
                        MadnessXEngine.feedLog++;
                        MadnessXEngine.MDbg("MadnessXEngine FEEDDATE applied nick=" + this.nick);
                    }
                }
            } catch (Throwable th4) {
            }
        }
    }

    static final class FeedFilter<T extends FeedFilter<T>> extends XC_MethodHook<FeedFilter<T>> {
        FeedFilter() {
        }

        protected void afterHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) {
            List list;
            int size;
            try {
                boolean zPrefEq = MadnessXEngine.prefEq("cf_ads", "1");
                boolean zPrefEq2 = MadnessXEngine.prefEq("cf_live", "1");
                if (zPrefEq || zPrefEq2) {
                    Object result = methodHookParam.getResult();
                    if ((result instanceof List) && (size = (list = (List) result).size()) != 0) {
                        ArrayList arrayList = null;
                        for (int i = 0; i < size; i++) {
                            Object obj = list.get(i);
                            if ((obj == null || !((zPrefEq && MadnessXEngine.isAdAweme(obj)) || (zPrefEq2 && MadnessXEngine.isLiveAweme(obj)))) ? MadnessXEngine.DEBUG : true) {
                                if (arrayList == null) {
                                    arrayList = new ArrayList(size);
                                    for (int i2 = 0; i2 < i; i2++) {
                                        arrayList.add(list.get(i2));
                                    }
                                }
                            } else if (arrayList != null) {
                                arrayList.add(obj);
                            }
                        }
                        if (arrayList != null) {
                            methodHookParam.setResult(arrayList);
                        }
                    }
                }
            } catch (Throwable th) {
            }
        }
    }

    static final class ForceBool<A, B extends A & Comparable<B>> extends XC_MethodHook {
        final boolean val;

        ForceBool(boolean z) {
            this.val = z;
        }

        protected void beforeHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) {
            try {
                methodHookParam.setResult(Boolean.valueOf(this.val));
            } catch (Throwable th) {
            }
        }
    }

    static final class ForceVerify<A, B extends A & Comparable<B>> extends XC_MethodHook {
        final String label;

        ForceVerify(String str) {
            this.label = str;
        }

        protected void afterHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) {
            try {
                if ("1234".equals(MadnessXEngine.tryCall(methodHookParam.thisObject, "getUid"))) {
                    methodHookParam.setResult("Madness");
                    if (MadnessXEngine.vlogged.add(this.label)) {
                        MadnessXEngine.MDbg("MadnessXEngine VERIFY-CALLER[" + this.label + "]:\n" + Log.getStackTraceString(new Throwable()));
                    }
                }
            } catch (Throwable th) {
            }
        }
    }

    static final class ForceVerifyFields<A, B extends A & Comparable<B>> extends XC_MethodHook {
        ForceVerifyFields() {
        }

        protected void afterHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) {
            Object objectField;
            try {
                if ("1234".equals(methodHookParam.getResult())) {
                    MadnessXEngine.lastAdminHit = SystemClock.uptimeMillis();
                    try {
                        objectField = XposedHelpers.getObjectField(methodHookParam.thisObject, "customVerify");
                    } catch (Throwable th) {
                        objectField = null;
                    }
                    if ("Madness".equals(objectField)) {
                        return;
                    }
                    try {
                        XposedHelpers.setObjectField(methodHookParam.thisObject, "customVerify", "Madness");
                    } catch (Throwable th2) {
                    }
                    try {
                        XposedHelpers.setObjectField(methodHookParam.thisObject, "enterpriseVerifyReason", "Madness");
                    } catch (Throwable th3) {
                    }
                    XposedHelpers.setIntField(methodHookParam.thisObject, "verificationType", 2);
                }
            } catch (Throwable th4) {
            }
        }
    }

    static final class ForceVerifyType extends XC_MethodHook<ForceVerifyType[][][]> {
        ForceVerifyType() {
        }

        protected void afterHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) {
            try {
                if ("1234".equals(MadnessXEngine.tryCall(methodHookParam.thisObject, "getUid"))) {
                    methodHookParam.setResult(2);
                }
            } catch (Throwable th) {
            }
        }
    }

    static final class FragmentSaveProbe<Z> extends XC_MethodHook<Map<List<Map<Z, List<Z>>>, Set<Map<Z, Z[]>>>> {
        FragmentSaveProbe() {
        }

        protected void afterHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) {
            try {
                Object obj = (methodHookParam.args == null || methodHookParam.args.length <= 0) ? null : methodHookParam.args[0];
                if (obj instanceof View) {
                    StringBuilder sb = new StringBuilder();
                    collectText((View) obj, sb);
                    String lowerCase = sb.toString().toLowerCase();
                    if (lowerCase.contains("скачать") || lowerCase.contains("сохран") || lowerCase.contains("download") || lowerCase.contains("save")) {
                        if (lowerCase.contains("видео") || lowerCase.contains("фото") || lowerCase.contains("картин") || lowerCase.contains("изображ") || lowerCase.contains("video") || lowerCase.contains("photo")) {
                            String name = methodHookParam.thisObject.getClass().getName();
                            if (MadnessXEngine.fragLogged.add(name)) {
                                MadnessXEngine.MDbg("MadnessXEngine SAVE-WINDOW fragment=" + name + " texts=[" + ((Object) sb) + "]");
                            }
                        }
                    }
                }
            } catch (Throwable th) {
            }
        }

        void collectText(View view, StringBuilder sb) {
            CharSequence text;
            try {
                if ((view instanceof TextView) && (text = ((TextView) view).getText()) != null && text.length() > 0 && text.length() < 40) {
                    sb.append("|").append(text);
                }
                if (view instanceof ViewGroup) {
                    ViewGroup viewGroup = (ViewGroup) view;
                    for (int i = 0; i < viewGroup.getChildCount(); i++) {
                        collectText(viewGroup.getChildAt(i), sb);
                    }
                }
            } catch (Throwable th) {
            }
        }
    }

    static final class GateTrue<A, B extends A & Comparable<B>> extends XC_MethodHook {
        static volatile boolean logged = MadnessXEngine.DEBUG;

        GateTrue() {
        }

        protected void beforeHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) {
            methodHookParam.setResult(Boolean.TRUE);
        }
    }

    static final class GhostReport extends XC_MethodHook<GhostReport[][][]> {
        final Object fetch;

        GhostReport(Object obj) {
            this.fetch = obj;
        }

        protected void beforeHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) {
            try {
                if (!MadnessXEngine.ghostOnPref() || methodHookParam.args == null || methodHookParam.args.length < 2 || methodHookParam.args[1] == null || methodHookParam.args[1].equals(this.fetch)) {
                    return;
                }
                methodHookParam.args[1] = this.fetch;
            } catch (Throwable th) {
            }
        }
    }

    static final class GhostServiceGrab extends XC_MethodHook<GhostServiceGrab[][][]> {
        final ClassLoader cl;

        GhostServiceGrab(ClassLoader classLoader) {
            this.cl = classLoader;
        }

        protected void afterHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) {
            Object result;
            Method method;
            Enum enumValueOf;
            if (MadnessXEngine.ghostHooked || (result = methodHookParam.getResult()) == null) {
                return;
            }
            try {
                Class clsFindClass = XposedHelpers.findClass("com.ss.android.ugc.aweme.im.activity.status.sdk.api.ActivityStatusService", this.cl);
                if (clsFindClass.isInstance(result)) {
                    Method[] methods = clsFindClass.getMethods();
                    int length = methods.length;
                    int i = 0;
                    while (true) {
                        method = null;
                        Enum enumValueOf2 = null;
                        if (i >= length) {
                            enumValueOf = null;
                            break;
                        }
                        Method method2 = methods[i];
                        Class<?>[] parameterTypes = method2.getParameterTypes();
                        if (parameterTypes.length == 2 && parameterTypes[0] == String.class && parameterTypes[1].isEnum() && method2.getReturnType() == Void.TYPE) {
                            try {
                                enumValueOf = Enum.valueOf(parameterTypes[1], "FETCH");
                            } catch (Throwable th) {
                                enumValueOf = null;
                            }
                            try {
                                enumValueOf2 = Enum.valueOf(parameterTypes[1], "REPORT");
                            } catch (Throwable th2) {
                            }
                            if (enumValueOf != null && enumValueOf2 != null) {
                                method = method2;
                                break;
                            }
                        }
                        i++;
                    }
                    if (method == null) {
                        MadnessXEngine.MDbg("MadnessXEngine: ghost - no report(String,enum) on " + result.getClass().getName());
                        return;
                    }
                    XposedBridge.hookMethod(result.getClass().getMethod(method.getName(), method.getParameterTypes()), new GhostReport(enumValueOf));
                    MadnessXEngine.ghostHooked = true;
                    MadnessXEngine.MDbg("MadnessXEngine: ghost report hook -> " + result.getClass().getName() + "." + method.getName() + " (force FETCH)");
                }
            } catch (Throwable th3) {
                MadnessXEngine.MDbg("MadnessXEngine: ghost grab err " + th3);
            }
        }
    }

    static final class GreenDot extends XC_MethodHook<GreenDot[][][]> {
        GreenDot() {
        }

        protected void afterHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) {
            try {
                long jOfflineMs2 = MadnessXEngine.offlineMs2();
                Object result = methodHookParam.getResult();
                if (result == null) {
                    return;
                }
                try {
                    Field declaredField = result.getClass().getDeclaredField("LIZIZ");
                    declaredField.setAccessible(true);
                    Object obj = declaredField.get(result);
                    if (obj != null) {
                        result = obj;
                    }
                } catch (Throwable th) {
                }
                long jCurrentTimeMillis = System.currentTimeMillis();
                Field[] declaredFields = result.getClass().getDeclaredFields();
                long j = -1;
                boolean z = MadnessXEngine.DEBUG;
                for (Field field : declaredFields) {
                    if (field.getType() == Long.TYPE) {
                        field.setAccessible(true);
                        long j2 = field.getLong(result);
                        if (j2 > 0) {
                            boolean z2 = (j2 <= 1000000000 || j2 >= 100000000000L) ? MadnessXEngine.DEBUG : true;
                            if (z2) {
                                j2 *= 1000;
                            }
                            if (j2 > jCurrentTimeMillis - 94608000000L && j2 <= jCurrentTimeMillis + 120000) {
                                long j3 = jCurrentTimeMillis - j2;
                                long j4 = j3 / 1000;
                                if (jOfflineMs2 > 0 && jOfflineMs2 < 900000 && j3 > jOfflineMs2 && j3 < 960000) {
                                    long j5 = jCurrentTimeMillis - 960000;
                                    if (z2) {
                                        j5 /= 1000;
                                    }
                                    field.setLong(result, j5);
                                    z = true;
                                }
                                j = j4;
                            }
                        }
                    }
                }
                if (MadnessXEngine.greenLog < 8) {
                    MadnessXEngine.greenLog++;
                    MadnessXEngine.MDbg("MadnessXEngine GREENDOT om=" + (jOfflineMs2 / 60000) + "min ageSec=" + j + " aged=" + z);
                }
            } catch (Throwable th2) {
            }
        }
    }

    static final class HideLive<A, B extends A & Comparable<B>> extends XC_MethodHook {
        HideLive() {
        }

        protected void afterHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) {
            try {
                Object obj = (methodHookParam.args == null || methodHookParam.args.length <= 0) ? null : methodHookParam.args[0];
                if (obj instanceof View) {
                    ((View) obj).setVisibility(8);
                }
            } catch (Throwable th) {
            }
        }
    }

    static final class Insert implements Runnable {
        final ClassLoader cl;
        final View root;

        Insert(View view, ClassLoader classLoader) {
            this.root = view;
            this.cl = classLoader;
        }

        View clickableRow(View view) {
            View view2 = view.getParent() instanceof View ? (View) view.getParent() : view;
            while (true) {
                try {
                    Object parent = view.getParent();
                    if (!(parent instanceof View)) {
                        break;
                    }
                    View view3 = (View) parent;
                    if (!view3.isClickable() && !view3.hasOnClickListeners()) {
                        if (view3 == this.root) {
                            break;
                        }
                        view = (View) parent;
                    }
                    return view3;
                } catch (Throwable th) {
                }
            }
            return view2;
        }

        View divider(ViewGroup viewGroup) {
            Context context = viewGroup.getContext();
            float f = context.getResources().getDisplayMetrics().density;
            View view = new View(context);
            view.setTag("mdsx_nwm");
            view.setBackgroundColor(445155464);
            ViewGroup.LayoutParams layoutParamsMatchLP = matchLP(viewGroup.getChildCount() > 0 ? viewGroup.getChildAt(0) : null, 0);
            layoutParamsMatchLP.width = -1;
            layoutParamsMatchLP.height = Math.max(1, (int) (f * 0.6f));
            view.setLayoutParams(layoutParamsMatchLP);
            return view;
        }

        android.widget.TextView find(android.view.View r14, boolean r15) {

            throw new UnsupportedOperationException("Method not decompiled: me.lazy.MadnessXEngine.Insert.find(android.view.View, boolean):android.widget.TextView");
        }

        View mBadge(Context context, int i) {
            try {
                Constructor declaredConstructor = XposedHelpers.findClass("mod.MadnessTikTok$EBadge", this.cl).getDeclaredConstructor(Integer.TYPE, Typeface.class, Integer.TYPE);
                declaredConstructor.setAccessible(true);
                Object objNewInstance = declaredConstructor.newInstance(Integer.valueOf(MadnessXEngine.NY_SANDY), null, Integer.valueOf(i));
                ImageView imageView = new ImageView(context);
                imageView.setImageDrawable((Drawable) objNewInstance);
                if (MadnessXEngine.mLog < 3) {
                    MadnessXEngine.mLog++;
                    MadnessXEngine.MDbg("MadnessXEngine MBADGE ebadge ok sz=" + i);
                }
                return imageView;
            } catch (Throwable th) {
                if (MadnessXEngine.mLog < 3) {
                    MadnessXEngine.mLog++;
                    MadnessXEngine.MDbg("MadnessXEngine MBADGE fallback (" + th + ")");
                }
                TextView textView = new TextView(context);
                textView.setText("M");
                textView.setTextColor(-15329245);
                textView.setGravity(17);
                float f = i;
                textView.setTextSize(0, 0.62f * f);
                GradientDrawable gradientDrawable = new GradientDrawable();
                gradientDrawable.setColor(MadnessXEngine.NY_SANDY);
                gradientDrawable.setCornerRadius(f * 0.26f);
                textView.setBackground(gradientDrawable);
                return textView;
            }
        }

        ViewGroup.LayoutParams matchLP(View view, int i) {
            ViewGroup.LayoutParams layoutParams = view != null ? view.getLayoutParams() : null;
            if (layoutParams != null) {
                try {
                    return (ViewGroup.LayoutParams) layoutParams.getClass().getConstructor(Integer.TYPE, Integer.TYPE).newInstance(-1, -2);
                } catch (Throwable th) {
                    try {
                        ViewGroup.LayoutParams layoutParams2 = (ViewGroup.LayoutParams) layoutParams.getClass().getConstructor(layoutParams.getClass()).newInstance(layoutParams);
                        layoutParams2.width = -1;
                        return layoutParams2;
                    } catch (Throwable th2) {
                    }
                }
            }
            return new ViewGroup.MarginLayoutParams(-1, -2);
        }

        View mkRow(TextView textView, String str, boolean z, View view, View view2) {
            ViewGroup viewGroup;
            Object parent = view;
            Context context = textView.getContext();
            float f = context.getResources().getDisplayMetrics().density;
            if (parent instanceof ViewGroup) {
                viewGroup = (ViewGroup) parent;
            } else if (textView.getParent() instanceof ViewGroup) {
                parent = textView.getParent();
                viewGroup = (ViewGroup) parent;
            } else {
                viewGroup = null;
            }
            ViewGroup viewGroup2 = viewGroup;
            LinearLayout linearLayout = new LinearLayout(context);
            linearLayout.setOrientation(0);
            linearLayout.setGravity(16);
            linearLayout.setClickable(true);
            linearLayout.setFocusable(true);
            linearLayout.setTag("mdsx_nwm");
            int paddingLeft = (viewGroup2 == null || viewGroup2.getPaddingLeft() <= 0) ? (int) (20.0f * f) : viewGroup2.getPaddingLeft();
            int i = (int) (15.0f * f);
            linearLayout.setPadding(paddingLeft, i, paddingLeft, i);
            if (viewGroup2 != null && viewGroup2.getHeight() > 0) {
                linearLayout.setMinimumHeight(viewGroup2.getHeight());
            }
            linearLayout.setBackground(nativeRipple(context, viewGroup2));
            float textSize = textView.getTextSize();
            int i2 = (int) (textSize > 0.0f ? 1.25f * textSize : 22.0f * f);
            TextView textView2 = new TextView(context);
            textView2.setText(str);
            if (textSize > 0.0f) {
                try {
                    textView2.setTextSize(0, textSize);
                } catch (Throwable th) {
                }
            }
            try {
                textView2.setTypeface(textView.getTypeface());
            } catch (Throwable th2) {
            }
            textView2.setTextColor(textView.getCurrentTextColor());
            textView2.setMaxLines(1);
            textView2.setEllipsize(TextUtils.TruncateAt.END);
            linearLayout.addView(textView2, new LinearLayout.LayoutParams(0, -2, 1.0f));
            View viewMBadge = mBadge(context, i2);
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(i2, i2);
            layoutParams.leftMargin = (int) (f * 12.0f);
            layoutParams.gravity = 16;
            linearLayout.addView(viewMBadge, layoutParams);
            linearLayout.setOnClickListener(new SaveClickX(context, this.cl, view2, z));
            linearLayout.setLayoutParams(matchLP(viewGroup2, 0));
            return linearLayout;
        }

        Drawable nativeRipple(Context context, ViewGroup viewGroup) {
            if (viewGroup != null) {
                try {
                    if (viewGroup.getBackground() != null && viewGroup.getBackground().getConstantState() != null) {
                        return viewGroup.getBackground().getConstantState().newDrawable().mutate();
                    }
                } catch (Throwable th) {
                }
            }
            if (Build.VERSION.SDK_INT >= 23 && viewGroup != null) {
                if (viewGroup.getForeground() != null && viewGroup.getForeground().getConstantState() != null) {
                    return viewGroup.getForeground().getConstantState().newDrawable().mutate();
                }
            }
            try {
                TypedValue typedValue = new TypedValue();
                if (!context.getTheme().resolveAttribute(R.attr.selectableItemBackground, typedValue, true) || typedValue.resourceId == 0) {
                    return null;
                }
                return context.getResources().getDrawable(typedValue.resourceId, context.getTheme());
            } catch (Throwable th2) {
                return null;
            }
        }

        @Override
        public void run() {
            View viewMkRow;
            boolean z = MadnessXEngine.DEBUG;
            try {
                View view = this.root;
                if ((view instanceof ViewGroup) && view.findViewWithTag("mdsx_nwm") == null) {
                    TextView textViewFind = find(this.root, true);
                    TextView textViewFind2 = find(this.root, MadnessXEngine.DEBUG);
                    TextView textView = textViewFind != null ? textViewFind : textViewFind2;
                    if (textView == null) {
                        return;
                    }
                    View viewClickableRow = clickableRow(textView);
                    if (viewClickableRow.getParent() instanceof ViewGroup) {
                        ViewGroup viewGroup = (ViewGroup) viewClickableRow.getParent();
                        int iIndexOfChild = viewGroup.indexOfChild(viewClickableRow) + 1;
                        if (iIndexOfChild <= 0) {
                            iIndexOfChild = viewGroup.getChildCount();
                        }
                        View viewClickableRow2 = textViewFind != null ? clickableRow(textViewFind) : null;
                        View viewClickableRow3 = textViewFind2 != null ? clickableRow(textViewFind2) : null;
                        int i = iIndexOfChild + 1;
                        viewGroup.addView(divider(viewGroup), iIndexOfChild);
                        if (textViewFind == null || textViewFind2 == null) {
                            viewMkRow = mkRow(textView, "Скачать видео без водяных знаков", true, viewClickableRow, viewClickableRow);
                        } else {
                            int i2 = i + 1;
                            viewGroup.addView(mkRow(textViewFind, "Скачать как видео без водяных знаков", true, viewClickableRow, viewClickableRow2), i);
                            i = i2 + 1;
                            viewGroup.addView(divider(viewGroup), i2);
                            viewMkRow = mkRow(textViewFind2, "Скачать как фото без водяных знаков", MadnessXEngine.DEBUG, viewClickableRow, viewClickableRow3);
                        }
                        viewGroup.addView(viewMkRow, i);
                        StringBuilder sbAppend = new StringBuilder().append("MadnessXEngine: added download rows (vid=").append(textViewFind != null ? true : MadnessXEngine.DEBUG).append(" pho=");
                        if (textViewFind2 != null) {
                            z = true;
                        }
                        MadnessXEngine.MDbg(sbAppend.append(z).append(", parent=").append(viewGroup.getClass().getSimpleName()).append(", row=").append(viewClickableRow.getClass().getSimpleName()).append(")").toString());
                    }
                }
            } catch (Throwable th) {
            }
        }
    }

    static final class InsertDiag extends XC_MethodHook<InsertDiag[][][]> {
        InsertDiag() {
        }

        protected void beforeHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) {
            try {
                if (MadnessXEngine.insLog >= 8) {
                    return;
                }
                Object obj = (methodHookParam.args == null || methodHookParam.args.length <= 0) ? null : methodHookParam.args[0];
                String lowerCase = obj != null ? obj.toString().toLowerCase() : "";
                if (lowerCase.contains("images") || lowerCase.contains("media") || lowerCase.contains("video") || lowerCase.contains("external")) {
                    MadnessXEngine.insLog++;
                    StringBuilder sb = new StringBuilder("MadnessXEngine INSERT " + obj + " :");
                    StackTraceElement[] stackTrace = Thread.currentThread().getStackTrace();
                    for (int i = 3; i < Math.min(stackTrace.length, 22); i++) {
                        sb.append("\n    ").append(stackTrace[i]);
                    }
                    MadnessXEngine.MDbg(sb.toString());
                }
            } catch (Throwable th) {
            }
        }
    }

    static final class LazyArmCreate extends XC_MethodHook<? extends LazyArmCreate> {
        LazyArmCreate() {
        }

        protected void beforeHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) {
            try {
                ClassLoader classLoader = methodHookParam.thisObject.getClass().getClassLoader();
                MadnessXEngine.armLobby(classLoader);
                MadnessXEngine.armOneTap(classLoader);
            } catch (Throwable th) {
            }
        }
    }

    static final class LiveLaunchProbe<Z> extends XC_MethodHook<Map<List<Map<Z, List<Z>>>, Set<Map<Z, Z[]>>>> {
        LiveLaunchProbe() {
        }

        protected void beforeHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) {
            try {
                if (methodHookParam.args == null) {
                    return;
                }
                for (Object obj : methodHookParam.args) {
                    if (obj instanceof Intent) {
                        Intent intent = (Intent) obj;
                        String className = intent.getComponent() != null ? intent.getComponent().getClassName() : String.valueOf(intent.getAction());
                        if (className != null && className.toLowerCase().contains("live") && !MadnessXEngine.liveLogged) {
                            MadnessXEngine.liveLogged = true;
                            MadnessXEngine.MDbg("MadnessXEngine LIVE-LAUNCH " + className + ":\n" + Log.getStackTraceString(new Throwable()));
                        }
                    }
                }
            } catch (Throwable th) {
            }
        }
    }

    static final class MakeVisible implements Runnable {
        final View v;

        MakeVisible(View view) {
            this.v = view;
        }

        @Override
        public void run() {
            try {
                if (this.v.getVisibility() != 0) {
                    this.v.setVisibility(0);
                }
            } catch (Throwable th) {
            }
        }
    }

    static final class MiscClean<A, B extends A & Comparable<B>> extends XC_MethodHook {
        MiscClean() {
        }

        protected void afterHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) {
            try {
                Object result = methodHookParam.getResult();
                if (result instanceof List) {
                    try {
                        MadnessXEngine.lastVideoRef = new WeakReference<>(methodHookParam.thisObject);
                    } catch (Throwable th) {
                    }
                    Object objBitRateBest = MadnessXEngine.dlMode() == 1 ? MadnessXEngine.bitRateBest(methodHookParam.thisObject) : null;
                    if (!MadnessXEngine.hasUrls(objBitRateBest)) {
                        objBitRateBest = MadnessXEngine.tryCall(methodHookParam.thisObject, "getPlayAddrH264");
                    }
                    if (!MadnessXEngine.hasUrls(objBitRateBest)) {
                        objBitRateBest = MadnessXEngine.tryCall(methodHookParam.thisObject, "getPlayAddr");
                    }
                    if (!MadnessXEngine.hasUrls(objBitRateBest)) {
                        objBitRateBest = MadnessXEngine.bitRateClean(methodHookParam.thisObject);
                    }
                    if (MadnessXEngine.hasUrls(objBitRateBest)) {
                        for (Object obj : (List) result) {
                            if (obj != null) {
                                MadnessXEngine.copyUrls(objBitRateBest, obj);
                            }
                        }
                    }
                }
            } catch (Throwable th2) {
            }
        }
    }

    static final class MotionBlurUpd<Z> extends Object<Map<List<Map<Z, List<Z>>>, Set<Map<Z, Z[]>>>> implements ValueAnimator.AnimatorUpdateListener {
        final View v;

        MotionBlurUpd(View view) {
            this.v = view;
        }

        @Override
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            try {
                if (Build.VERSION.SDK_INT < 31) {
                    return;
                }
                float animatedFraction = (1.0f - valueAnimator.getAnimatedFraction()) * 40.0f;
                if (animatedFraction < 0.8f) {
                    this.v.setRenderEffect(null);
                } else {
                    this.v.setRenderEffect(RenderEffect.createBlurEffect(2.5f, animatedFraction, Shader.TileMode.CLAMP));
                }
            } catch (Throwable th) {
            }
        }
    }

    static final class NativeBlurDismiss<A, B extends A & Comparable<B>> extends XC_MethodHook {
        NativeBlurDismiss() {
        }

        protected void afterHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) {
            try {
                Dialog dialog = (Dialog) methodHookParam.thisObject;
                synchronized (MadnessXEngine.blurDlgs) {
                    if (MadnessXEngine.blurDlgs.remove(dialog) == null) {
                        return;
                    }
                    MadnessXEngine.blurCount--;
                    if (MadnessXEngine.blurCount < 0) {
                        MadnessXEngine.blurCount = 0;
                    }
                    if (MadnessXEngine.blurCount == 0 && MadnessXEngine.blurContentRef != null) {
                        View view = MadnessXEngine.blurContentRef.get();
                        if (view != null) {
                            try {
                                view.setRenderEffect(null);
                            } catch (Throwable th) {
                            }
                        }
                        MadnessXEngine.blurContentRef = null;
                    }
                }
            } catch (Throwable th2) {
            }
        }
    }

    static final class NativeBlurShow<A, B extends A & Comparable<B>> extends XC_MethodHook {
        NativeBlurShow() {
        }

        protected void afterHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) {
            boolean z;
            boolean z2;
            View viewFindViewById;
            boolean z3 = MadnessXEngine.DEBUG;
            try {
                if (Build.VERSION.SDK_INT >= 31 && MadnessXEngine.prefEq("iface_blur", "1")) {
                    Dialog dialog = (Dialog) methodHookParam.thisObject;
                    Activity activityActFromCtx = MadnessXEngine.actFromCtx(dialog.getContext());
                    if (activityActFromCtx == null) {
                        return;
                    }
                    float f = activityActFromCtx.getResources().getDisplayMetrics().density;
                    Window window = dialog.getWindow();
                    if (window != null) {
                        try {
                            window.clearFlags(2);
                        } catch (Throwable th) {
                        }
                        try {
                            window.setDimAmount(0.0f);
                        } catch (Throwable th2) {
                        }
                        try {
                            Object systemService = activityActFromCtx.getSystemService("window");
                            Object objInvoke = systemService.getClass().getMethod("isCrossWindowBlurEnabled", new Class[0]).invoke(systemService, new Object[0]);
                            z = ((objInvoke instanceof Boolean) && ((Boolean) objInvoke).booleanValue()) ? true : MadnessXEngine.DEBUG;
                        } catch (Throwable th3) {
                        }
                        if (z) {
                            try {
                                WindowManager.LayoutParams attributes = window.getAttributes();
                                attributes.flags = 4 | attributes.flags;
                                try {
                                    attributes.getClass().getMethod("setBlurBehindRadius", Integer.TYPE).invoke(attributes, Integer.valueOf((int) (26.0f * f)));
                                } catch (Throwable th4) {
                                }
                                window.setAttributes(attributes);
                                try {
                                    window.setBackgroundDrawable(new ColorDrawable(570425344));
                                } catch (Throwable th5) {
                                }
                                z2 = true;
                            } catch (Throwable th6) {
                                z2 = MadnessXEngine.DEBUG;
                            }
                        } else {
                            z2 = MadnessXEngine.DEBUG;
                        }
                        if (!z2) {
                            try {
                                window.setBackgroundDrawable(new ColorDrawable(0));
                            } catch (Throwable th7) {
                            }
                        }
                        View decorView = window.getDecorView();
                        if (decorView != null) {
                            decorView.post(new ScrimClear(decorView));
                            decorView.postDelayed(new ScrimClear(decorView), 150L);
                            decorView.postDelayed(new ScrimClear(decorView), 400L);
                            decorView.postDelayed(new ScrimClear(decorView), 800L);
                        }
                        z3 = z2;
                    }
                    if (z3 || (viewFindViewById = activityActFromCtx.findViewById(R.id.content)) == null) {
                        return;
                    }
                    synchronized (MadnessXEngine.blurDlgs) {
                        if (MadnessXEngine.blurDlgs.containsKey(dialog)) {
                            return;
                        }
                        MadnessXEngine.blurDlgs.put(dialog, Boolean.TRUE);
                        if (MadnessXEngine.blurCount == 0) {
                            float f2 = f * 34.0f;
                            viewFindViewById.setRenderEffect(RenderEffect.createBlurEffect(f2, f2, Shader.TileMode.CLAMP));
                            MadnessXEngine.blurContentRef = new WeakReference<>(viewFindViewById);
                        }
                        MadnessXEngine.blurCount++;
                    }
                }
            } catch (Throwable th8) {
            }
        }
    }

    static final class NetBlock extends XC_MethodHook<NetBlock[][][]> {
        final boolean enqueue;

        NetBlock(boolean z) {
            this.enqueue = z;
        }

        protected void beforeHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) {
            Object objCallMethod;
            boolean z = MadnessXEngine.DEBUG;
            try {
                MadnessXEngine.loadNetCfg();
                Object objCallMethod2 = XposedHelpers.callMethod(methodHookParam.thisObject, "request", new Object[0]);
                if (objCallMethod2 == null || (objCallMethod = XposedHelpers.callMethod(objCallMethod2, "getUrl", new Object[0])) == null) {
                    return;
                }
                String string = objCallMethod.toString();
                string.toLowerCase();
                if (MadnessXEngine.blockProfile || MadnessXEngine.blockOnline || MadnessXEngine.blockRead) {
                    if ((MadnessXEngine.blockProfile && string.contains("/user/profile/view_record/add")) || ((MadnessXEngine.blockOnline && string.contains("/activity_status/report")) || (MadnessXEngine.blockRead && string.contains("/conversation/mark_read")))) {
                        z = true;
                    }
                    if (z) {
                        MadnessXEngine.MDbg("MadnessXEngine: BLOCKED view-report " + string);
                        if (this.enqueue) {
                            methodHookParam.setResult((Object) null);
                        } else {
                            methodHookParam.setThrowable(new IOException("blocked by Madness"));
                        }
                    }
                }
            } catch (Throwable th) {
            }
        }
    }

    static final class NoShrink<Z> extends XC_MethodHook<Map<List<Map<Z, List<Z>>>, Set<Map<Z, Z[]>>>> {
        NoShrink() {
        }

        protected void beforeHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) {
            try {
                if (MadnessXEngine.cmtOpen && methodHookParam.args != null && methodHookParam.args.length != 0 && (methodHookParam.args[0] instanceof Number) && ((Number) methodHookParam.args[0]).floatValue() < 0.999f && (methodHookParam.thisObject instanceof View)) {
                    View view = (View) methodHookParam.thisObject;
                    int width = view.getWidth();
                    int height = view.getHeight();
                    DisplayMetrics displayMetrics = view.getResources().getDisplayMetrics();
                    if (width >= displayMetrics.widthPixels * 0.8f && height >= displayMetrics.heightPixels * 0.8f) {
                        methodHookParam.args[0] = Float.valueOf(1.0f);
                    }
                }
            } catch (Throwable th) {
            }
        }
    }

    static final class NoWatermark<Z> extends XC_MethodHook<Map<List<Map<Z, List<Z>>>, Set<Map<Z, Z[]>>>> {
        final String tag;

        NoWatermark() {
            this.tag = "getDownloadAddr";
        }

        NoWatermark(String str) {
            this.tag = str;
        }

        protected void afterHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) {
            try {
                Object result = methodHookParam.getResult();
                String strFirstUrl = MadnessXEngine.firstUrl(result);
                Object objBitRateBest = MadnessXEngine.dlMode() == 1 ? MadnessXEngine.bitRateBest(methodHookParam.thisObject) : null;
                if (!MadnessXEngine.hasUrls(objBitRateBest)) {
                    objBitRateBest = MadnessXEngine.tryCall(methodHookParam.thisObject, "getPlayAddrH264");
                }
                if (!MadnessXEngine.hasUrls(objBitRateBest)) {
                    objBitRateBest = MadnessXEngine.tryCall(methodHookParam.thisObject, "getPlayAddr");
                }
                if (!MadnessXEngine.hasUrls(objBitRateBest)) {
                    objBitRateBest = MadnessXEngine.tryCall(methodHookParam.thisObject, "getPlayAddrBytevc1");
                }
                if (!MadnessXEngine.hasUrls(objBitRateBest)) {
                    objBitRateBest = MadnessXEngine.bitRateClean(methodHookParam.thisObject);
                }
                String strFirstUrl2 = MadnessXEngine.firstUrl(objBitRateBest);
                if (strFirstUrl2 != null) {
                    MadnessXEngine.lastCleanUrl = strFirstUrl2;
                }
                try {
                    MadnessXEngine.lastVideoRef = new WeakReference<>(methodHookParam.thisObject);
                } catch (Throwable th) {
                }
                if (strFirstUrl2 != null) {
                    try {
                        if (strFirstUrl2.contains(".mp3")) {
                            MadnessXEngine.lastMp3 = strFirstUrl2;
                        } else if (strFirstUrl != null && strFirstUrl.contains(".mp3")) {
                            MadnessXEngine.lastMp3 = strFirstUrl;
                        }
                    } catch (Throwable th2) {
                    }
                } else if (strFirstUrl != null) {
                    MadnessXEngine.lastMp3 = strFirstUrl;
                }
                if (strFirstUrl2 == null || strFirstUrl2.equals(strFirstUrl)) {
                    return;
                }
                methodHookParam.setResult(objBitRateBest);
                if (result == null || result == objBitRateBest) {
                    return;
                }
                MadnessXEngine.swapField(methodHookParam.thisObject, result, objBitRateBest);
                MadnessXEngine.copyUrls(objBitRateBest, result);
            } catch (Throwable th3) {
            }
        }
    }

    static final class OneTapKill<Z> extends XC_MethodHook<Map<List<Map<Z, List<Z>>>, Set<Map<Z, Z[]>>>> {
        final boolean isBool;

        OneTapKill(boolean z) {
            this.isBool = z;
        }

        protected void beforeHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) {
            try {
                if (this.isBool) {
                    methodHookParam.setResult(Boolean.FALSE);
                } else {
                    methodHookParam.setResult((Object) null);
                }
            } catch (Throwable th) {
            }
        }
    }

    static final class PhotoCtorClean extends XC_MethodHook<PhotoCtorClean[][][]> {
        PhotoCtorClean() {
        }

        protected void afterHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) {
            try {
                MadnessXEngine.scrubFields(methodHookParam.thisObject);
            } catch (Throwable th) {
            }
        }

        protected void beforeHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) {
            try {
                if (methodHookParam.args != null) {
                    for (int i = 0; i < methodHookParam.args.length; i++) {
                        if (methodHookParam.args[i] instanceof String) {
                            String str = (String) methodHookParam.args[i];
                            if (MadnessXEngine.isWmPhoto(str)) {
                                methodHookParam.args[i] = MadnessXEngine.cleanPhoto(str);
                            } else {
                                continue;
                            }
                        }
                    }
                }
            } catch (Throwable th) {
            }
        }
    }

    static final class PhotoModeClean extends XC_MethodHook<? extends PhotoModeClean> {
        PhotoModeClean() {
        }

        protected void afterHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) {
            Object objectField;
            try {
                Object result = methodHookParam.getResult();
                if (result == null || (objectField = XposedHelpers.getObjectField(result, "display_image")) == null) {
                    return;
                }
                String[] strArr = {"owner_watermark_image", "user_watermark_image", "dynamic_image", "translated_image", "thumbnail"};
                for (int i = 0; i < 5; i++) {
                    String str = strArr[i];
                    try {
                        if (XposedHelpers.getObjectField(result, str) != objectField) {
                            XposedHelpers.setObjectField(result, str, objectField);
                        }
                    } catch (Throwable th) {
                    }
                }
                Object objectField2 = XposedHelpers.getObjectField(result, "bitrate_images");
                if (objectField2 instanceof List) {
                    Class<?> cls = objectField.getClass();
                    for (Object obj : (List) objectField2) {
                        if (obj != null) {
                            for (Field field : obj.getClass().getDeclaredFields()) {
                                try {
                                    if ((field.getModifiers() & 8) == 0 && field.getType().isAssignableFrom(cls)) {
                                        field.setAccessible(true);
                                        if (field.get(obj) != null) {
                                            field.set(obj, objectField);
                                        }
                                    }
                                } catch (Throwable th2) {
                                }
                            }
                        }
                    }
                }
            } catch (Throwable th3) {
            }
        }
    }

    static final class PhotoReqClean<Z> extends XC_MethodHook<Map<List<Map<Z, List<Z>>>, Set<Map<Z, Z[]>>>> {
        PhotoReqClean() {
        }

        protected void afterHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) {
            String strCleanPhoto;
            try {
                Object result = methodHookParam.getResult();
                if (result instanceof String) {
                    String str = (String) result;
                    if (!MadnessXEngine.isWmPhoto(str) || (strCleanPhoto = MadnessXEngine.cleanPhoto(str)) == null || strCleanPhoto.equals(str)) {
                        return;
                    }
                    methodHookParam.setResult(strCleanPhoto);
                }
            } catch (Throwable th) {
            }
        }

        protected void beforeHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) {
            try {
                MadnessXEngine.scrubFields(methodHookParam.thisObject);
            } catch (Throwable th) {
            }
        }
    }

    static final class PlatformIdSwap<T extends PlatformIdSwap<T>> extends XC_MethodHook<PlatformIdSwap<T>> {
        PlatformIdSwap() {
        }

        protected void beforeHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) {
            try {
                if (methodHookParam.args != null && methodHookParam.args.length >= 1 && (methodHookParam.args[0] instanceof String)) {
                    String str = (String) methodHookParam.args[0];
                    if (str.equals("google") || str.equals("google_auth") || str.equals("google_onetap")) {
                        methodHookParam.setResult("google_web");
                    }
                }
            } catch (Throwable th) {
            }
        }
    }

    static final class ProfileBadge2<T extends ProfileBadge2<T>> extends XC_MethodHook<ProfileBadge2<T>> {
        final ClassLoader cl;

        ProfileBadge2(ClassLoader classLoader) {
            this.cl = classLoader;
        }

        protected void afterHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) {
            View viewFindComponentView;
            boolean z = MadnessXEngine.DEBUG;
            try {
                MadnessXEngine.resolveSelf(this.cl);
                if ("1234".equals(MadnessXEngine.captUid) && (viewFindComponentView = findComponentView(methodHookParam.thisObject)) != null) {
                    TextView textViewFindByText = (MadnessXEngine.curNick == null || MadnessXEngine.curNick.length() <= 0) ? null : findByText(viewFindComponentView, MadnessXEngine.curNick);
                    if (textViewFindByText == null && MadnessXEngine.curUniq != null && MadnessXEngine.curUniq.length() > 0) {
                        textViewFindByText = findByText(viewFindComponentView, MadnessXEngine.curUniq);
                    }
                    if (textViewFindByText == null && MadnessXEngine.curUniq != null) {
                        textViewFindByText = findByText(viewFindComponentView, "@" + MadnessXEngine.curUniq);
                    }
                    if (MadnessXEngine.pbLog < 6) {
                        MadnessXEngine.pbLog++;
                        StringBuilder sbAppend = new StringBuilder().append("MadnessXEngine PROFILEBADGE nick=").append(MadnessXEngine.curNick).append(" uniq=").append(MadnessXEngine.curUniq).append(" found=");
                        if (textViewFindByText != null) {
                            z = true;
                        }
                        MadnessXEngine.MDbg(sbAppend.append(z).toString());
                    }
                    if (textViewFindByText == null) {
                        return;
                    }
                    Integer num = 1;
                    if (num.equals(textViewFindByText.getTag(MadnessXEngine.VTAG))) {
                        return;
                    }
                    textViewFindByText.setTag(MadnessXEngine.VTAG, 1);
                    textViewFindByText.post(new BadgeApply(textViewFindByText));
                }
            } catch (Throwable th) {
            }
        }

        TextView findByText(View view, String str) {
            CharSequence text;
            try {
                if ((view instanceof TextView) && ((TextView) view).getVisibility() == 0 && (text = ((TextView) view).getText()) != null) {
                    String strTrim = text.toString().trim();
                    if (strTrim.length() > 1 && (strTrim.equals(str) || strTrim.contains(str) || (str.length() > 2 && str.contains(strTrim)))) {
                        return (TextView) view;
                    }
                }
                if (!(view instanceof ViewGroup)) {
                    return null;
                }
                ViewGroup viewGroup = (ViewGroup) view;
                for (int i = 0; i < viewGroup.getChildCount(); i++) {
                    TextView textViewFindByText = findByText(viewGroup.getChildAt(i), str);
                    if (textViewFindByText != null) {
                        return textViewFindByText;
                    }
                }
                return null;
            } catch (Throwable th) {
                return null;
            }
        }

        View findComponentView(Object obj) {
            try {
                int i = 0;
                for (Class<?> superclass = obj.getClass(); i < 6 && superclass != null; superclass = superclass.getSuperclass()) {
                    for (Field field : superclass.getDeclaredFields()) {
                        if (View.class.isAssignableFrom(field.getType())) {
                            field.setAccessible(true);
                            Object obj2 = field.get(obj);
                            if (obj2 instanceof ViewGroup) {
                                return (View) obj2;
                            }
                        }
                    }
                    i++;
                }
                return null;
            } catch (Throwable th) {
                return null;
            }
        }
    }

    static final class ProfileNameBadge extends XC_MethodHook<ProfileNameBadge[][][]> {
        ProfileNameBadge() {
        }

        protected void afterHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) {
            try {
                if (SystemClock.uptimeMillis() - MadnessXEngine.lastAdminHit <= 2500 && methodHookParam.args != null && methodHookParam.args.length != 0 && (methodHookParam.args[0] instanceof TextView)) {
                    TextView textView = (TextView) methodHookParam.args[0];
                    Integer num = 1;
                    if (num.equals(textView.getTag(MadnessXEngine.VTAG))) {
                        return;
                    }
                    textView.setTag(MadnessXEngine.VTAG, 1);
                    textView.post(new BadgeApply(textView));
                }
            } catch (Throwable th) {
            }
        }
    }

    static final class ProviderSwap<Z> extends XC_MethodHook<Map<List<Map<Z, List<Z>>>, Set<Map<Z, Z[]>>>> {
        ProviderSwap() {
        }

        protected void beforeHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) {
            try {
                if (methodHookParam.args != null && methodHookParam.args.length >= 1 && (methodHookParam.args[0] instanceof String)) {
                    String str = (String) methodHookParam.args[0];
                    if (!str.startsWith("google") || str.equals("google_web")) {
                        return;
                    }
                    methodHookParam.args[0] = "google_web";
                }
            } catch (Throwable th) {
            }
        }
    }

    static final class RecolorVerify<T extends RecolorVerify<T>> extends XC_MethodHook<RecolorVerify<T>> {
        RecolorVerify() {
        }

        protected void afterHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) {
            try {
                Object obj = null;
                Object obj2 = (methodHookParam.args == null || methodHookParam.args.length <= 1) ? null : methodHookParam.args[1];
                Object obj3 = (methodHookParam.args == null || methodHookParam.args.length <= 2) ? null : methodHookParam.args[2];
                if (MadnessXEngine.ljiLog < 6) {
                    MadnessXEngine.ljiLog++;
                    MadnessXEngine.MDbg("MadnessXEngine LJI cv=" + obj2 + " ev=" + obj3);
                }
                if ("Madness".equals(obj2) || "Madness".equals(obj3)) {
                    if (methodHookParam.args != null && methodHookParam.args.length > 3) {
                        obj = methodHookParam.args[3];
                    }
                    if (obj instanceof TextView) {
                        Drawable[] compoundDrawablesRelative = ((TextView) obj).getCompoundDrawablesRelative();
                        boolean z = MadnessXEngine.DEBUG;
                        for (Drawable drawable : compoundDrawablesRelative) {
                            if (drawable != null) {
                                drawable.mutate().setColorFilter(MadnessXEngine.hueRotate(160.0f));
                                z = true;
                            }
                        }
                        if (z) {
                            MadnessXEngine.MDbg("MadnessXEngine: recolored verify (hue) ");
                        }
                    }
                }
            } catch (Throwable th) {
            }
        }
    }

    static final class RerouteToast<T extends RerouteToast<T>> extends XC_MethodHook<RerouteToast<T>> {
        RerouteToast() {
        }

        protected void beforeHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) {
            try {
                String string = (methodHookParam.args == null || methodHookParam.args.length <= 1 || methodHookParam.args[1] == null) ? "" : methodHookParam.args[1].toString();
                Context context = (methodHookParam.args == null || methodHookParam.args.length <= 0 || !(methodHookParam.args[0] instanceof Context)) ? null : (Context) methodHookParam.args[0];
                if (MadnessXEngine.toastThis != null && MadnessXEngine.toastArgs != null && MadnessXEngine.toastMethod != null) {
                    Object[] objArr = (Object[]) MadnessXEngine.toastArgs.clone();
                    objArr[1] = string;
                    if (objArr.length > 3) {
                        objArr[3] = null;
                    }
                    if (objArr.length > 7) {
                        objArr[7] = "mds_" + System.nanoTime();
                    }
                    Method method = (Method) MadnessXEngine.toastMethod;
                    method.setAccessible(true);
                    method.invoke(MadnessXEngine.toastThis, objArr);
                } else if (context != null) {
                    new Handler(Looper.getMainLooper()).post(new AndroidToast(context.getApplicationContext(), string));
                }
                methodHookParam.setResult((Object) null);
            } catch (Throwable th) {
            }
        }
    }

    static final class SaveClickX implements View.OnClickListener {
        final ClassLoader cl;
        final Context ctx;
        final View target;
        final boolean video;

        SaveClickX(Context context, ClassLoader classLoader, View view, boolean z) {
            this.ctx = context;
            this.cl = classLoader;
            this.target = view;
            this.video = z;
        }

        @Override
        public void onClick(View view) {
            Class clsFindClass;
            try {
                clsFindClass = XposedHelpers.findClass("mod.MadnessTikTok", this.cl);
            } catch (Throwable th) {
                clsFindClass = null;
            }
            MadnessXEngine.MDbg("MadnessXEngine SAVECLICK video=" + this.video + " target=" + (this.target == null ? MadnessXEngine.DEBUG : true));
            if (clsFindClass != null) {
                try {
                    XposedHelpers.callStaticMethod(clsFindClass, this.video ? "saveNoWatermark" : "saveNoWatermarkPhoto", new Object[]{this.ctx});
                    MadnessXEngine.MDbg("MadnessXEngine SAVECLICK -> " + (this.video ? "video" : "photo") + " static (clean)");
                    return;
                } catch (Throwable th2) {
                    MadnessXEngine.MDbg("MadnessXEngine SAVECLICK static FAIL " + th2);
                }
            }
            try {
                View view2 = this.target;
                if (view2 != null) {
                    view2.performClick();
                }
            } catch (Throwable th3) {
            }
        }
    }

    static final class SaveDiag<A, B extends A & Comparable<B>> extends XC_MethodHook {
        final String tag;

        SaveDiag(String str) {
            this.tag = str;
        }

        protected void beforeHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) {
            try {
                if (methodHookParam.args == null) {
                    return;
                }
                for (int i = 0; i < methodHookParam.args.length; i++) {
                    Object obj = methodHookParam.args[i];
                    if (obj instanceof String) {
                        String str = (String) obj;
                        if (MadnessXEngine.isWmPhoto(str)) {
                            methodHookParam.args[i] = MadnessXEngine.cleanPhoto(str);
                        } else {
                            continue;
                        }
                    } else if (obj != null) {
                        try {
                            Object objCallMethod = XposedHelpers.callMethod(obj, "getUrlList", new Object[0]);
                            if (objCallMethod instanceof List) {
                                List list = (List) objCallMethod;
                                for (int i2 = 0; i2 < list.size(); i2++) {
                                    Object obj2 = list.get(i2);
                                    if ((obj2 instanceof String) && MadnessXEngine.isWmPhoto((String) obj2)) {
                                        list.set(i2, MadnessXEngine.cleanPhoto((String) obj2));
                                    }
                                }
                            }
                        } catch (Throwable th) {
                        }
                    }
                }
            } catch (Throwable th2) {
            }
        }
    }

    static final class ScrimClear<T extends ScrimClear<T>> extends Object<ScrimClear<T>> implements Runnable {
        final View decor;

        ScrimClear(View view) {
            this.decor = view;
        }

        @Override
        public void run() {
            try {
                View view = this.decor;
                MadnessXEngine.clearScrims(view, view.getWidth(), this.decor.getHeight(), 0);
            } catch (Throwable th) {
            }
        }
    }

    static final class SkipImageWatermark<T extends SkipImageWatermark<T>> extends XC_MethodHook<SkipImageWatermark<T>> {
        SkipImageWatermark() {
        }

        protected void beforeHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) {
            String str;
            try {
                if (methodHookParam.args != null && methodHookParam.args.length >= 3 && (methodHookParam.args[1] instanceof String) && (methodHookParam.args[2] instanceof String)) {
                    String str2 = (String) methodHookParam.args[1];
                    String str3 = (String) methodHookParam.args[2];
                    if (str2 == null || !new File(str2).exists()) {
                        str = (str3 == null || !new File(str3).exists()) ? null : str3;
                    } else {
                        str = str2;
                    }
                    if (str == null) {
                        return;
                    }
                    if (str.equals(str2)) {
                        str2 = str3;
                    }
                    if (str2 != null && !str2.equals(str)) {
                        try {
                            MadnessXEngine.copyFile(str, str2);
                        } catch (Throwable th) {
                        }
                    }
                    MadnessXEngine.MDbg("MadnessXEngine WM-SKIP image in=" + str + " -> out=" + str2);
                    methodHookParam.setResult((Object) null);
                }
            } catch (Throwable th2) {
            }
        }
    }

    static final class SkipImg2<Z> extends XC_MethodHook<Map<List<Map<Z, List<Z>>>, Set<Map<Z, Z[]>>>> {
        SkipImg2() {
        }

        protected void beforeHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) {
            String str;
            try {
                if (methodHookParam.args != null && methodHookParam.args.length >= 2 && (methodHookParam.args[0] instanceof String) && (methodHookParam.args[1] instanceof String)) {
                    String str2 = (String) methodHookParam.args[0];
                    String str3 = (String) methodHookParam.args[1];
                    if (str2 == null || !new File(str2).exists()) {
                        str = (str3 == null || !new File(str3).exists()) ? null : str3;
                    } else {
                        str = str2;
                    }
                    if (str == null) {
                        return;
                    }
                    if (str.equals(str2)) {
                        str2 = str3;
                    }
                    if (str2 != null && !str2.equals(str)) {
                        try {
                            MadnessXEngine.copyFile(str, str2);
                        } catch (Throwable th) {
                        }
                    }
                    methodHookParam.setResult((Object) null);
                }
            } catch (Throwable th2) {
            }
        }
    }

    static final class SkipVideoWatermark<T extends SkipVideoWatermark<T>> extends XC_MethodHook<SkipVideoWatermark<T>> {
        SkipVideoWatermark() {
        }

        protected void beforeHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) {
            String str;
            Object obj;
            try {
                Object obj2 = (methodHookParam.args == null || methodHookParam.args.length <= 0) ? null : methodHookParam.args[0];
                if (obj2 == null) {
                    return;
                }
                String str2 = (String) MadnessXEngine.rf(obj2, "inputPath");
                String str3 = (String) MadnessXEngine.rf(obj2, "outPath");
                Object objRf = MadnessXEngine.rf(obj2, "listener");
                if (str2 == null || str3 == null || objRf == null) {
                    Object obj3 = objRf;
                    String str4 = null;
                    String str5 = null;
                    String str6 = str2;
                    for (Field field : obj2.getClass().getDeclaredFields()) {
                        try {
                            field.setAccessible(true);
                            if (field.getType() == String.class) {
                                Object obj4 = field.get(obj2);
                                if (obj4 instanceof String) {
                                    String str7 = (String) obj4;
                                    if (new File(str7).exists()) {
                                        if (str6 == null) {
                                            str6 = str7;
                                        }
                                    } else if (str7.startsWith("/") && str5 == null) {
                                        str5 = str7;
                                    }
                                    if (str4 == null) {
                                        str4 = str7;
                                    }
                                }
                            } else if (obj3 == null && field.getType().getName().endsWith("WaterMarkListener") && (obj = field.get(obj2)) != null) {
                                obj3 = obj;
                            }
                        } catch (Throwable th) {
                        }
                    }
                    String str8 = str6 == null ? str4 : str6;
                    if (str3 == null) {
                        str3 = (str5 == null || str5.equals(str8)) ? str8 : str5;
                    }
                    str = str8;
                    objRf = obj3;
                } else {
                    str = str2;
                }
                if (str == null) {
                    return;
                }
                if (str3 == null) {
                    str3 = str;
                }
                if (!str3.equals(str)) {
                    try {
                        MadnessXEngine.copyFile(str, str3);
                    } catch (Throwable th2) {
                        str3 = str;
                    }
                }
                MadnessXEngine.MDbg("MadnessXEngine WM-SKIP video in=" + str + " -> out=" + str3);
                if (objRf != null) {
                    try {
                        XposedHelpers.callMethod(objRf, "onStart", new Object[0]);
                    } catch (Throwable th3) {
                    }
                    try {
                        XposedHelpers.callMethod(objRf, "onSuccess", new Object[]{str3});
                    } catch (Throwable th4) {
                        try {
                            XposedHelpers.callMethod(objRf, "onSuccess", new Object[]{str});
                        } catch (Throwable th5) {
                        }
                    }
                }
                methodHookParam.setResult((Object) null);
            } catch (Throwable th6) {
            }
        }
    }

    static final class SlotBind extends XC_MethodHook<SlotBind[][][]> {
        SlotBind() {
        }

        protected void afterHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) {
            boolean z;
            int intValue;
            try {
                if (MadnessXEngine.prefEq("read_ticks", "1")) {
                    Object obj = (methodHookParam.args == null || methodHookParam.args.length <= 0) ? null : methodHookParam.args[0];
                    if (obj == null) {
                        return;
                    }
                    View view = MadnessXEngine.slotViews.get(methodHookParam.thisObject);
                    if (view instanceof ViewGroup) {
                        ViewGroup viewGroup = (ViewGroup) view;
                        try {
                            Object objCallMethod = XposedHelpers.callMethod(obj, "isSuccessStatus", new Object[0]);
                            z = ((objCallMethod instanceof Boolean) && ((Boolean) objCallMethod).booleanValue()) ? true : MadnessXEngine.DEBUG;
                        } catch (Throwable th) {
                        }
                        try {
                            Object objCallMethod2 = XposedHelpers.callMethod(obj, "getReadStatus", new Object[0]);
                            intValue = objCallMethod2 instanceof Number ? ((Number) objCallMethod2).intValue() : 0;
                        } catch (Throwable th2) {
                        }
                        TextView textView = (TextView) viewGroup.findViewWithTag("mds_tick");
                        if (z && intValue <= 0) {
                            if (textView == null) {
                                textView = new TextView(viewGroup.getContext());
                                textView.setTag("mds_tick");
                                textView.setTextSize(2, 12.0f);
                                try {
                                    textView.setIncludeFontPadding(MadnessXEngine.DEBUG);
                                } catch (Throwable th3) {
                                }
                                try {
                                    viewGroup.setVisibility(0);
                                } catch (Throwable th4) {
                                }
                                viewGroup.addView(textView);
                            }
                            textView.setVisibility(0);
                            textView.setText("✓");
                            textView.setTextColor(-2136298838);
                            return;
                        }
                        if (textView != null) {
                            textView.setVisibility(8);
                        }
                    }
                }
            } catch (Throwable th5) {
            }
        }
    }

    static final class SlotViewGrab<A, B extends A & Comparable<B>> extends XC_MethodHook {
        SlotViewGrab() {
        }

        protected void afterHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) {
            try {
                if (methodHookParam.args == null || methodHookParam.args.length <= 0 || !(methodHookParam.args[0] instanceof View)) {
                    return;
                }
                MadnessXEngine.slotViews.put(methodHookParam.thisObject, (View) methodHookParam.args[0]);
            } catch (Throwable th) {
            }
        }
    }

    static final class StatusText<A, B extends A & Comparable<B>> extends XC_MethodHook {
        StatusText() {
        }

        protected void beforeHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) {
            String string;
            int length;
            Object objCallStaticMethod;
            try {
                if (MadnessXEngine.mtkClass != null && methodHookParam.args != null && methodHookParam.args.length != 0 && (methodHookParam.args[0] instanceof CharSequence) && (length = (string = methodHookParam.args[0].toString()).length()) != 0 && length <= 48) {
                    if (((string.indexOf("сети") >= 0 || string.indexOf("назад") >= 0 || string.indexOf(" ago") >= 0 || string.startsWith("Был") || string.startsWith("был") || string.startsWith("Просмотр") || string.startsWith("Прочитано") || string.startsWith("Достав") || string.startsWith("Отправл") || string.startsWith("Seen") || string.startsWith("Delivered") || string.startsWith("Sent") || string.startsWith("Онлайн") || string.startsWith("онлайн") || string.startsWith("Active")) ? true : MadnessXEngine.DEBUG) && (objCallStaticMethod = XposedHelpers.callStaticMethod(MadnessXEngine.mtkClass, "interceptStatus", new Object[]{methodHookParam.thisObject, string})) != null) {
                        methodHookParam.args[0] = objCallStaticMethod;
                    }
                }
            } catch (Throwable th) {
            }
        }
    }

    static final class TeleSpoof extends XC_MethodHook<TeleSpoof[][][]> {
        final String def;
        final String key;

        TeleSpoof(String str, String str2) {
            this.key = str;
            this.def = str2;
        }

        protected void afterHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) {
            try {
                String string = ((Context) XposedHelpers.callStaticMethod(Class.forName("android.app.ActivityThread"), "currentApplication", new Object[0])).getSharedPreferences("ttmod", 0).getString(this.key, this.def);
                if (string != null) {
                    methodHookParam.setResult(string);
                }
            } catch (Throwable th) {
                methodHookParam.setResult(this.def);
            }
        }
    }

    static final class ToastMakeProbe<A, B extends A & Comparable<B>> extends XC_MethodHook {
        ToastMakeProbe() {
        }

        protected void beforeHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) {
            try {
                CharSequence charSequence = (methodHookParam.args == null || methodHookParam.args.length <= 1 || !(methodHookParam.args[1] instanceof CharSequence)) ? null : (CharSequence) methodHookParam.args[1];
                if (MadnessXEngine.toast2Probed) {
                    return;
                }
                MadnessXEngine.toast2Probed = true;
                MadnessXEngine.MDbg("MadnessXEngine TOAST-MAKE text=\"" + ((Object) charSequence) + "\"\n" + Log.getStackTraceString(new Throwable()));
            } catch (Throwable th) {
            }
        }
    }

    static final class ToastProbe<A, B extends A & Comparable<B>> extends XC_MethodHook {
        final String label;

        ToastProbe(String str) {
            this.label = str;
        }

        protected void beforeHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) {
            try {
                if ("LIZ".equals(this.label) && methodHookParam.args != null) {
                    if (MadnessXEngine.toastLog < 6) {
                        MadnessXEngine.toastLog++;
                        MadnessXEngine.MDbg("MadnessXEngine TOASTHELPER args=" + methodHookParam.args.length + " msg=" + (methodHookParam.args.length > 1 ? methodHookParam.args[1] : null));
                    }
                    if (MadnessXEngine.toastArgs == null && methodHookParam.args.length >= 9 && (methodHookParam.args[1] instanceof String)) {
                        MadnessXEngine.toastThis = methodHookParam.thisObject;
                        MadnessXEngine.toastArgs = (Object[]) methodHookParam.args.clone();
                        MadnessXEngine.toastMethod = methodHookParam.method;
                        MadnessXEngine.MDbg("MadnessXEngine: captured native toast machinery");
                    }
                }
            } catch (Throwable th) {
            }
        }
    }

    static final class ToastShowProbe<T extends ToastShowProbe<T>> extends XC_MethodHook<ToastShowProbe<T>> {
        ToastShowProbe() {
        }

        protected void beforeHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) {
            try {
                if (MadnessXEngine.toastShowLogged) {
                    return;
                }
                MadnessXEngine.toastShowLogged = true;
                MadnessXEngine.MDbg("MadnessXEngine TOAST-SHOW:\n" + Log.getStackTraceString(new Throwable()));
            } catch (Throwable th) {
            }
        }
    }

    static final class TreeDump implements Runnable {
        final View root;

        TreeDump(View view) {
            this.root = view;
        }

        @Override
        public void run() {
            try {
                MadnessXEngine.MLog("MadnessXEngine: === sheet tree ===");
                MadnessXEngine.dumpTree(this.root, 0);
            } catch (Throwable th) {
            }
        }
    }

    static final class TypingBlock extends XC_MethodHook<TypingBlock[][][]> {
        TypingBlock() {
        }

        protected void beforeHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) {
            try {
                if (MadnessXEngine.typingOffPref()) {
                    methodHookParam.setResult((Object) null);
                }
            } catch (Throwable th) {
            }
        }
    }

    static final class UrlListClean extends XC_MethodHook<? extends UrlListClean> {
        UrlListClean() {
        }

        protected void afterHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) {
            try {
                Object result = methodHookParam.getResult();
                if (result instanceof List) {
                    List list = (List) result;
                    int size = list.size();
                    ArrayList arrayList = null;
                    for (int i = 0; i < size; i++) {
                        Object obj = list.get(i);
                        String string = obj instanceof String ? (String) obj : obj != null ? obj.toString() : null;
                        if (MadnessXEngine.isWmPhoto(string)) {
                            if (arrayList == null) {
                                arrayList = new ArrayList(size);
                                for (int i2 = 0; i2 < i; i2++) {
                                    Object obj2 = list.get(i2);
                                    arrayList.add(obj2 != null ? obj2.toString() : null);
                                }
                            }
                            string = MadnessXEngine.cleanPhoto(string);
                        } else {
                            if (arrayList != null) {
                            }
                        }
                        arrayList.add(string);
                    }
                    if (arrayList != null) {
                        methodHookParam.setResult(arrayList);
                    }
                }
            } catch (Throwable th) {
            }
        }
    }

    static final class VerifTypeProbe<A, B extends A & Comparable<B>> extends XC_MethodHook {
        VerifTypeProbe() {
        }

        protected void afterHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) {
            try {
                if (!"1234".equals(MadnessXEngine.tryCall(methodHookParam.thisObject, "getUid")) || MadnessXEngine.vtypeLogged) {
                    return;
                }
                MadnessXEngine.vtypeLogged = true;
                MadnessXEngine.MDbg("MadnessXEngine VTYPE=" + methodHookParam.getResult() + " CALLER:\n" + Log.getStackTraceString(new Throwable()));
            } catch (Throwable th) {
            }
        }
    }

    static final class WmAddProbe extends XC_MethodHook<? extends WmAddProbe> {
        WmAddProbe() {
        }

        protected void beforeHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) {
            try {
                if (!MadnessXEngine.wmLogged && methodHookParam.args != null && methodHookParam.args.length != 0 && (methodHookParam.args[0] instanceof View)) {
                    StringBuilder sb = new StringBuilder();
                    grab((View) methodHookParam.args[0], sb);
                    String lowerCase = sb.toString().toLowerCase();
                    if (lowerCase.contains("удал") || lowerCase.contains("delet") || lowerCase.contains("коммент")) {
                        MadnessXEngine.wmLogged = true;
                        MadnessXEngine.MDbg("MadnessXEngine WM-TOAST view=" + methodHookParam.args[0].getClass().getName() + " text=[" + ((Object) sb) + "]\n" + Log.getStackTraceString(new Throwable()));
                    }
                }
            } catch (Throwable th) {
            }
        }

        void grab(View view, StringBuilder sb) {
            CharSequence text;
            try {
                if ((view instanceof TextView) && (text = ((TextView) view).getText()) != null && text.length() > 0 && text.length() < 60) {
                    sb.append("|").append(text);
                }
                if (view instanceof ViewGroup) {
                    ViewGroup viewGroup = (ViewGroup) view;
                    for (int i = 0; i < viewGroup.getChildCount(); i++) {
                        grab(viewGroup.getChildAt(i), sb);
                    }
                }
            } catch (Throwable th) {
            }
        }
    }

    static final class WmSkipPaths extends XC_MethodHook<? extends WmSkipPaths> {
        WmSkipPaths() {
        }

        protected void beforeHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) {
            String str;
            String str2;
            int i = 0;
            try {
                if (methodHookParam.args == null) {
                    return;
                }
                String str3 = null;
                while (true) {
                    if (i >= methodHookParam.args.length) {
                        str = null;
                        break;
                    }
                    if (methodHookParam.args[i] instanceof String) {
                        str = (String) methodHookParam.args[i];
                        if (str.length() != 0 && !str.startsWith("http")) {
                            if (str3 != null) {
                                break;
                            } else {
                                str3 = str;
                            }
                        }
                    }
                    i++;
                }
                if (str3 != null && str != null) {
                    if (new File(str3).exists()) {
                        str2 = str3;
                    } else {
                        str2 = new File(str).exists() ? str : null;
                    }
                    if (str2 == null) {
                        return;
                    }
                    if (str2.equals(str3)) {
                        str3 = str;
                    }
                    if (str3 != null && !str3.equals(str2)) {
                        try {
                            MadnessXEngine.copyFile(str2, str3);
                        } catch (Throwable th) {
                        }
                    }
                    methodHookParam.setResult((Object) null);
                }
            } catch (Throwable th2) {
            }
        }
    }

    static final class WmSkipRun extends XC_MethodHook<WmSkipRun[][][]> {
        WmSkipRun() {
        }

        protected void beforeHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) {
            try {
                Object obj = (methodHookParam.args == null || methodHookParam.args.length <= 0) ? null : methodHookParam.args[0];
                if (obj != null) {
                    try {
                        XposedHelpers.callMethod(obj, "onSuccess", new Object[0]);
                    } catch (Throwable th) {
                        try {
                            XposedHelpers.callMethod(obj, "onProgress", new Object[]{100});
                            XposedHelpers.callMethod(obj, "onSuccess", new Object[0]);
                        } catch (Throwable th2) {
                        }
                    }
                    methodHookParam.setResult((Object) null);
                }
            } catch (Throwable th3) {
            }
        }
    }

    static final class XlateActive<A, B extends A & Comparable<B>> extends XC_MethodHook {
        static volatile boolean logged = MadnessXEngine.DEBUG;

        XlateActive() {
        }

        protected void beforeHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) {
            try {
                if (MadnessXEngine.prefBool("comment_translate")) {
                    methodHookParam.setResult(Boolean.TRUE);
                }
            } catch (Throwable th) {
            }
        }
    }

    static final class XlateGate extends XC_MethodHook<? extends XlateGate> {
        XlateGate() {
        }

        protected void beforeHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) {
            Object objectField;
            try {
                if (!MadnessXEngine.prefBool("comment_translate") || methodHookParam.args == null || methodHookParam.args.length == 0 || methodHookParam.args[0] == null || (objectField = XposedHelpers.getObjectField(methodHookParam.args[0], "claCombineSettings")) == null) {
                    return;
                }
                XposedHelpers.setObjectField(objectField, "enableCommentAutoTranslation", 1);
                XposedHelpers.setObjectField(objectField, "enableMasterTranslation", 1);
            } catch (Throwable th) {
            }
        }
    }

    static void MDbg(String str) {
    }

    static void MLog(String str) {
    }

    static Activity actFromCtx(Context context) {
        for (int i = 0; i < 6 && context != null; i++) {
            if (context instanceof Activity) {
                return (Activity) context;
            }
            if (!(context instanceof ContextWrapper)) {
                return null;
            }
            context = ((ContextWrapper) context).getBaseContext();
        }
        return null;
    }

    static int animStylePref() {
        try {
            int i = Integer.parseInt(((Context) XposedHelpers.callStaticMethod(Class.forName("android.app.ActivityThread"), "currentApplication", new Object[0])).getSharedPreferences("ttmod", 0).getString("anim_style", "1"));
            return i;
        } catch (Throwable th) {
            return 1;
        }
    }

    static boolean animTuneOn() {
        int i2 = animStylePref() == 0 ? 0 : 1;
        return i2;
    }

    static void armLobby(ClassLoader classLoader) {
        if (classLoader == null || lobbyHooked) {
            return;
        }
        try {
            XposedBridge.hookAllMethods(XposedHelpers.findClass("X.1DhZ", classLoader), "LIZ", new ProviderSwap());
            lobbyHooked = true;
            MLog("MadnessXEngine: Google web-login armed");
            try {
                XposedBridge.hookAllMethods(XposedHelpers.findClass("X.1Dha", classLoader), "LJFF", new PlatformIdSwap());
            } catch (Throwable th) {
            }
            try {
                XposedBridge.hookAllMethods(XposedHelpers.findClass("com.bytedance.lobby.google.GoogleAuth", classLoader), "isAvailable", new ForceBool(DEBUG));
            } catch (Throwable th2) {
            }
            XposedBridge.hookAllMethods(XposedHelpers.findClass("com.bytedance.lobby.google.GoogleWebAuth", classLoader), "isAvailable", new ForceBool(true));
        } catch (Throwable th3) {
        }
    }

    static void armOneTap(ClassLoader classLoader) {
        if (classLoader == null || otHooked) {
            return;
        }
        try {
            Class clsFindClass = XposedHelpers.findClass("com.ss.android.ugc.aweme.account.login.googleonetap.GoogleOneTapService", classLoader);
            XposedBridge.hookAllMethods(clsFindClass, "LIZJ", new OneTapKill(true));
            XposedBridge.hookAllMethods(clsFindClass, "LIZ", new OneTapKill(DEBUG));
            otHooked = true;
            MLog("MadnessXEngine: hooked GoogleOneTapService (disable one-tap when google_web)");
        } catch (Throwable th) {
        }
    }

    static long awemeCreateMs(ClassLoader classLoader) {
        try {
            Object staticObjectField = XposedHelpers.getStaticObjectField(XposedHelpers.findClass("mod.MadnessTikTok", classLoader), "currentAweme");
            if (staticObjectField == null) {
                return 0L;
            }
            Object objCallMethod = XposedHelpers.callMethod(staticObjectField, "getCreateTime", new Object[0]);
            long jLongValue = objCallMethod instanceof Number ? ((Number) objCallMethod).longValue() : 0L;
            if (jLongValue > 0) {
                return (jLongValue * 1000);
            }
            return 0L;
        } catch (Throwable th) {
            return 0L;
        }
    }

    static void bannerProbe(String str, Object obj) {
        try {
            if (bannerLog < 6 && str != null) {
                String lowerCase = str.toLowerCase();
                if ((lowerCase.contains("соедин") || lowerCase.contains("нтернет") || lowerCase.contains("восстанов") || lowerCase.contains("no internet") || lowerCase.contains("connection") || lowerCase.startsWith("сменить на") || lowerCase.startsWith("switch to") || lowerCase.contains("аккаунт")) && (obj instanceof View)) {
                    bannerLog++;
                    StringBuilder sb = new StringBuilder();
                    View view = (View) obj;
                    for (int i = 0; i < 8 && view != null; i++) {
                        sb.append(view.getClass().getName()).append(" < ");
                        Object parent = view.getParent();
                        view = parent instanceof View ? (View) parent : null;
                    }
                    MDbg("MadnessXEngine BANNER text=\"" + str + "\" chain: " + ((Object) sb));
                }
            }
        } catch (Throwable th) {
        }
    }

    static Object bitRateBest(Object obj) {
        try {
            Object objTryCall = tryCall(obj, "getBitRate");
            if (!(objTryCall instanceof List)) {
                return null;
            }
            long j = -1;
            Object obj2 = null;
            for (Object obj3 : (List) objTryCall) {
                Object objTryCall2 = tryCall(obj3, "getPlayAddr");
                if (hasUrls(objTryCall2)) {
                    long jLongValue = 0;
                    try {
                        Object objTryCall3 = tryCall(obj3, "getBitRate");
                        if (objTryCall3 instanceof Number) {
                            jLongValue = ((Number) objTryCall3).longValue();
                        }
                    } catch (Throwable th) {
                    }
                    if (jLongValue > j) {
                        obj2 = objTryCall2;
                        j = jLongValue;
                    }
                }
            }
            return obj2;
        } catch (Throwable th2) {
            return null;
        }
    }

    static Object bitRateClean(Object obj) {
        try {
            Object objTryCall = tryCall(obj, "getBitRate");
            if (!(objTryCall instanceof List)) {
                return null;
            }
            Iterator it = ((List) objTryCall).iterator();
            while (it.hasNext()) {
                Object objTryCall2 = tryCall(it.next(), "getPlayAddr");
                if (hasUrls(objTryCall2)) {
                    return objTryCall2;
                }
            }
            return null;
        } catch (Throwable th) {
            return null;
        }
    }

    static long brBps(Object obj) {
        try {
            Object objTryCall = tryCall(obj, "getBitRate");
            if (objTryCall instanceof Number) {
                return ((Number) objTryCall).longValue();
            }
            return 0L;
        } catch (Throwable th) {
            return 0L;
        }
    }

    static int brFps(Object obj) {
        int intValue;
        String[] strArr = {"getFps", "getFPS", "getVideoFps"};
        for (int i = 0; i < 3; i++) {
            try {
                Object objTryCall = tryCall(obj, strArr[i]);
                if ((objTryCall instanceof Number) && (intValue = ((Number) objTryCall).intValue()) > 0 && intValue <= 240) {
                    return intValue;
                }
            } catch (Throwable th) {
            }
        }
        return 0;
    }

    static String brLabel(Object obj) {
        try {
            Object objTryCall = tryCall(obj, "getGearName");
            Matcher matcher = Pattern.compile("(2160|1440|1080|720|540|480|360|240)").matcher(objTryCall != null ? objTryCall.toString() : "");
            if (matcher.find()) {
                return matcher.group(1) + "p";
            }
        } catch (Throwable th) {
        }
        long jBrBps = brBps(obj) / 1000;
        return jBrBps > 0 ? jBrBps + " kbps" : "Видео";
    }

    static String captUidStr(ClassLoader classLoader) {
        if (captUid == null) {
            resolveSelf(classLoader);
        }
        return captUid;
    }

    static String cleanPhoto(String str) {
        try {
            int iIndexOf = str.indexOf("~tplv-photomode");
            if (iIndexOf < 0) {
                return str;
            }
            int iIndexOf2 = str.indexOf(46, iIndexOf);
            String strSubstring = iIndexOf2 > 0 ? str.substring(iIndexOf2) : ".webp";
            if (strSubstring.indexOf(63) >= 0) {
                strSubstring = strSubstring.substring(0, strSubstring.indexOf(63));
            }
            int iIndexOf3 = str.indexOf(63, iIndexOf);
            return str.substring(0, iIndexOf) + "~tplv-obj" + strSubstring + (iIndexOf3 > 0 ? str.substring(iIndexOf3) : "");
        } catch (Throwable th) {
            return str;
        }
    }

    static void clearScrims(View view, int i, int i2, int i3) {
        if (view == null || i <= 0 || i2 <= 0 || i3 > 12) {
            return;
        }
        try {
            Drawable background = view.getBackground();
            int width = view.getWidth();
            int height = view.getHeight();
            float f = width;
            float f2 = i;
            boolean z = (f < 0.5f * f2 || ((float) height) < ((float) i2) * 0.22f) ? DEBUG : true;
            boolean z2 = (f < f2 * 0.6f || ((float) height) < ((float) i2) * 0.6f) ? DEBUG : true;
            if (background instanceof ColorDrawable) {
                int color = ((ColorDrawable) background).getColor();
                int i4 = color >>> 24;
                if (i4 > 4 && i4 < 245 && z2) {
                    view.setBackgroundColor(0);
                } else if (i4 >= 224 && z) {
                    view.setBackgroundColor((color & 16777215) | (-1342177280));
                }
            } else if (background != null && z && !(background instanceof RippleDrawable)) {
                Drawable drawableMutate = background.mutate();
                drawableMutate.setAlpha(176);
                view.setBackground(drawableMutate);
            }
        } catch (Throwable th) {
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i5 = 0; i5 < viewGroup.getChildCount(); i5++) {
                clearScrims(viewGroup.getChildAt(i5), i, i2, i3 + 1);
            }
        }
    }

    static boolean cmtTimeish(CharSequence charSequence) {
        boolean z;
        if (charSequence == null) {
            return DEBUG;
        }
        String string = charSequence.toString();
        int length = string.length();
        if (length == 0 || length > 24) {
            return DEBUG;
        }
        int i = 0;
        while (true) {
            if (i >= length) {
                z = DEBUG;
                break;
            }
            if (Character.isDigit(string.charAt(i))) {
                z = true;
                break;
            }
            i++;
        }
        if (!z) {
            return DEBUG;
        }
        String lowerCase = string.toLowerCase();
        int i2 = (string.matches(".*\\d{1,2}-\\d{1,2}.*") || string.matches(".*\\d+\\s*[a-zA-Zа-яА-Я].*") || string.contains(":") || lowerCase.contains("назад") || lowerCase.contains("сейчас") || lowerCase.contains("now") || lowerCase.contains("ago")) ? 1 : 0;
        return i2;
    }

    static void copyFile(String str, String str2) throws Exception {
        FileInputStream fileInputStream = new FileInputStream(str);
        FileOutputStream fileOutputStream = new FileOutputStream(str2);
        byte[] bArr = new byte[131072];
        while (true) {
            int i = fileInputStream.read(bArr);
            if (i <= 0) {
                fileOutputStream.flush();
                fileOutputStream.close();
                fileInputStream.close();
                return;
            }
            fileOutputStream.write(bArr, 0, i);
        }
    }

    static void copyUrls(Object obj, Object obj2) {
        try {
            Object objTryCall = tryCall(obj, "getUrlList");
            if (objTryCall != null) {
                XposedHelpers.callMethod(obj2, "setUrlList", new Object[]{objTryCall});
            }
        } catch (Throwable th) {
        }
        try {
            Object objTryCall2 = tryCall(obj, "getUri");
            if (objTryCall2 != null) {
                XposedHelpers.callMethod(obj2, "setUri", new Object[]{objTryCall2});
            }
        } catch (Throwable th2) {
        }
        try {
            Object objTryCall3 = tryCall(obj, "getDataSize");
            if (objTryCall3 != null) {
                XposedHelpers.callMethod(obj2, "setDataSize", new Object[]{Long.valueOf(((Number) objTryCall3).longValue())});
            }
        } catch (Throwable th3) {
        }
        try {
            Object objTryCall4 = tryCall(obj, "getFileHash");
            if (objTryCall4 != null) {
                XposedHelpers.callMethod(obj2, "setFileHash", new Object[]{objTryCall4});
            }
        } catch (Throwable th4) {
        }
    }

    static int dlMode() {
        try {
            int i = Integer.parseInt(((Context) XposedHelpers.callStaticMethod(Class.forName("android.app.ActivityThread"), "currentApplication", new Object[0])).getSharedPreferences("ttmod", 0).getString("dl_mode", "1"));
            return i;
        } catch (Throwable th) {
            return 1;
        }
    }

    static void dumpTree(View view, int i) {
        ViewGroup viewGroup;
        StringBuilder sbAppend;
        String simpleName;
        if (view == null || i > 14) {
            return;
        }
        StringBuilder sb = new StringBuilder();
        for (int i2 = 0; i2 < i; i2++) {
            sb.append("  ");
        }
        sb.append(view.getClass().getName()).append(' ').append(view.getWidth()).append('x').append(view.getHeight());
        try {
            Drawable background = view.getBackground();
            try {
                if (!(background instanceof ColorDrawable)) {
                    if (background != null) {
                        sbAppend = sb.append(" bg=");
                        simpleName = background.getClass().getSimpleName();
                    }
                    if (view.getAlpha() != 1.0f) {
                        sb.append(" a=").append(view.getAlpha());
                    }
                    MLog(sb.toString());
                    if (view instanceof ViewGroup) {
                        viewGroup = (ViewGroup) view;
                        for (int i3 = 0; i3 < viewGroup.getChildCount(); i3++) {
                            dumpTree(viewGroup.getChildAt(i3), i + 1);
                        }
                    }
                }
                sbAppend = sb.append(" CD#");
                simpleName = Integer.toHexString(((ColorDrawable) background).getColor());
                if (view.getAlpha() != 1.0f) {
                    sb.append(" a=").append(view.getAlpha());
                }
            } catch (Throwable th) {
            }
            sbAppend.append(simpleName);
        } catch (Throwable th2) {
        }
        MLog(sb.toString());
        if (view instanceof ViewGroup) {
            viewGroup = (ViewGroup) view;
            while (i3 < viewGroup.getChildCount()) {
                dumpTree(viewGroup.getChildAt(i3), i + 1);
            }
        }
    }

    static void dumpV(View view, int i, int[] iArr) {
        int i2;
        CharSequence text;
        String resourceEntryName;
        if (view == null || i > 9 || (i2 = iArr[0]) <= 0) {
            return;
        }
        iArr[0] = i2 - 1;
        StringBuilder sb = new StringBuilder();
        for (int i3 = 0; i3 < i; i3++) {
            sb.append("  ");
        }
        sb.append(view.getClass().getName());
        try {
            int id = view.getId();
            if (id != -1) {
                try {
                    resourceEntryName = view.getResources().getResourceEntryName(id);
                } catch (Throwable th) {
                    resourceEntryName = null;
                }
                if (resourceEntryName != null) {
                    sb.append(" #").append(resourceEntryName);
                }
            }
        } catch (Throwable th2) {
        }
        if (view.isClickable()) {
            sb.append(" [click]");
        }
        if (view.getVisibility() != 0) {
            sb.append(" [gone]");
        }
        if ((view instanceof TextView) && (text = ((TextView) view).getText()) != null && text.length() > 0 && text.length() < 48) {
            sb.append(" \"").append(text).append("\"");
        }
        MDbg(sb.toString());
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i4 = 0; i4 < viewGroup.getChildCount(); i4++) {
                dumpV(viewGroup.getChildAt(i4), i + 1, iArr);
            }
        }
    }

    static String firstUrl(Object obj) {
        try {
            Object objCallMethod = XposedHelpers.callMethod(obj, "getUrlList", new Object[0]);
            if (!(objCallMethod instanceof List)) {
                return null;
            }
            Iterator it = ((List) objCallMethod).iterator();
            while (it.hasNext()) {
                String strValueOf = String.valueOf(it.next());
                if (strValueOf.startsWith("http")) {
                    return strValueOf;
                }
            }
            return null;
        } catch (Throwable th) {
            return null;
        }
    }

    static String fmtCommentTime(long j) {
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(j);
        Calendar calendar2 = Calendar.getInstance();
        String str = new SimpleDateFormat("HH:mm").format(new Date(j));
        if (((((long) calendar2.get(1)) * 366) + ((long) calendar2.get(6))) - ((((long) calendar.get(1)) * 366) + ((long) calendar.get(6))) <= 0) {
            return str;
        }
        return calendar.get(1) == calendar2.get(1) ? new SimpleDateFormat("dd.MM").format(new Date(j)) + " " + str : new SimpleDateFormat("dd.MM.yy").format(new Date(j));
    }

    static String fmtVideoDate(long j) {
        StringBuilder sbAppend;
        String str;
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(j);
        Calendar calendar2 = Calendar.getInstance();
        String str2 = new SimpleDateFormat(hmFmt()).format(new Date(j));
        long j2 = ((((long) calendar2.get(1)) * 366) + ((long) calendar2.get(6))) - ((((long) calendar.get(1)) * 366) + ((long) calendar.get(6)));
        if (j2 > 0) {
            if (j2 == 1) {
                sbAppend = new StringBuilder();
                str = "Вчера в ";
            } else {
                sbAppend = new StringBuilder().append(new SimpleDateFormat("dd.MM").format(new Date(j)));
                str = " ";
            }
            return sbAppend.append(str).append(str2).toString();
        }
        sbAppend = new StringBuilder();
        str = "Сегодня в ";
        return sbAppend.append(str).append(str2).toString();
    }

    static void frostBg(View view, int i, int i2) {
        boolean z = DEBUG;
        try {
            Drawable background = view.getBackground();
            int width = view.getWidth();
            int height = view.getHeight();
            float f = width;
            float f2 = i;
            boolean z2 = (f < 0.5f * f2 || ((float) height) < ((float) i2) * 0.2f) ? DEBUG : true;
            if (f >= f2 * 0.6f && height >= i2 * 0.85f) {
                z = true;
            }
            if (background instanceof ColorDrawable) {
                int color = ((ColorDrawable) background).getColor();
                if ((color >>> 24) < 208 || !z2 || z) {
                    return;
                }
                view.setBackgroundColor((color & 16777215) | (-1342177280));
                return;
            }
            if (background == null || !z2 || z || (background instanceof RippleDrawable)) {
                return;
            }
            Drawable drawableMutate = background.mutate();
            drawableMutate.setAlpha(176);
            view.setBackground(drawableMutate);
        } catch (Throwable th) {
        }
    }

    static void frostPanelTree(View view, int i, int i2, int i3) {
        if (view == null || i3 > 12) {
            return;
        }
        frostBg(view, i, i2);
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i4 = 0; i4 < viewGroup.getChildCount(); i4++) {
                frostPanelTree(viewGroup.getChildAt(i4), i, i2, i3 + 1);
            }
        }
    }

    static boolean ghostOnPref() {
        try {
            boolean zEquals = "1".equals(((Context) XposedHelpers.callStaticMethod(Class.forName("android.app.ActivityThread"), "currentApplication", new Object[0])).getSharedPreferences("ttmod", 0).getString("ghost", "0"));
            return zEquals;
        } catch (Throwable th) {
            return DEBUG;
        }
    }

    static boolean hasUrls(Object obj) {
        if (obj == null) {
            return DEBUG;
        }
        try {
            Object objCallMethod = XposedHelpers.callMethod(obj, "getUrlList", new Object[0]);
            if (objCallMethod instanceof List) {
                int i = !((List) objCallMethod).isEmpty() ? 1 : 0;
                return i;
            }
        } catch (Throwable th) {
        }
        return DEBUG;
    }

    static String hmFmt() {
        return secondsOn() ? "HH:mm:ss" : "HH:mm";
    }

    static ColorMatrixColorFilter hueRotate(float f) {
        double radians = Math.toRadians(f);
        float[] fArr = new float[20];
        double dCos = (float) Math.cos(radians);
        double dSin = (float) Math.sin(radians);
        fArr[0] = (float) (((dCos * 0.787d) + 0.213d) - (dSin * 0.213d));
        double d = 0.715d - (dCos * 0.715d);
        double d2 = dSin * 0.715d;
        fArr[1] = (float) (d - d2);
        double d3 = 0.072d - (dCos * 0.072d);
        fArr[2] = (float) (d3 + (dSin * 0.928d));
        fArr[3] = 0.0f;
        fArr[4] = 0.0f;
        double d4 = 0.213d - (dCos * 0.213d);
        fArr[5] = (float) ((0.143d * dSin) + d4);
        fArr[6] = (float) ((0.285d * dCos) + 0.715d + (0.14d * dSin));
        fArr[7] = (float) (d3 - (0.283d * dSin));
        fArr[8] = 0.0f;
        fArr[9] = 0.0f;
        fArr[10] = (float) (d4 - (0.787d * dSin));
        fArr[11] = (float) (d + d2);
        fArr[12] = (float) ((dCos * 0.928d) + 0.072d + (dSin * 0.072d));
        fArr[13] = 0.0f;
        fArr[14] = 0.0f;
        fArr[15] = 0.0f;
        fArr[16] = 0.0f;
        fArr[17] = 0.0f;
        fArr[18] = 1.0f;
        fArr[19] = 0.0f;
        return new ColorMatrixColorFilter(fArr);
    }

    static boolean inChatOrStory(View view) {
        try {
            for (Object parent = view.getParent(); parent instanceof View; parent = ((View) parent).getParent()) {
                String lowerCase = parent.getClass().getName().toLowerCase();
                if (!lowerCase.contains("chat") && !lowerCase.contains("message") && !lowerCase.contains("conversation") && !lowerCase.contains("story") && !lowerCase.contains("inbox") && !lowerCase.contains("im/")) {
                }
                return true;
            }
        } catch (Throwable th) {
        }
        return DEBUG;
    }

    static boolean isAdAweme(Object obj) {
        try {
            if (tryCall(obj, "getAwemeRawAd") != null) {
                return true;
            }
        } catch (Throwable th) {
        }
        try {
            Object objTryCall = tryCall(obj, "isAd");
            if ((objTryCall instanceof Boolean) && ((Boolean) objTryCall).booleanValue()) {
                return true;
            }
        } catch (Throwable th2) {
        }
        return DEBUG;
    }

    static boolean isCommentContainer(Object obj) {
        try {
            int i = obj.getClass().getName().indexOf("CommentPageContainer") >= 0 ? 1 : 0;
            return i;
        } catch (Throwable th) {
            return DEBUG;
        }
    }

    static boolean isLiveAweme(Object obj) {
        try {
            if (tryCall(obj, "getRoom") != null) {
                return true;
            }
        } catch (Throwable th) {
        }
        try {
            Object objTryCall = tryCall(obj, "getLiveId");
            if ((objTryCall instanceof Number) && ((Number) objTryCall).longValue() > 0) {
                return true;
            }
        } catch (Throwable th2) {
        }
        return DEBUG;
    }

    static boolean isWmPhoto(String str) {
        int i = 0;
        if (str != null && str.contains("~tplv-photomode") && !str.contains("~tplv-photomode-image") && (str.contains("-uw") || str.contains("watermark"))) {
            i = 1;
        }
        return i;
    }

    static void loadCt() {
        long jUptimeMillis = SystemClock.uptimeMillis();
        if (ctCfg == -1 || jUptimeMillis - ctLast >= 800) {
            try {
                boolean zEquals = "1".equals(((Context) XposedHelpers.callStaticMethod(Class.forName("android.app.ActivityThread"), "currentApplication", new Object[0])).getSharedPreferences("ttmod", 0).getString("comment_time", "0"));
                ctOn = zEquals;
                ctCfg = zEquals ? 1 : 0;
                ctLast = jUptimeMillis;
            } catch (Throwable th) {
            }
        }
    }

    static void loadNetCfg() {
        int i = 4;
        if (netCfg != -1) {
            return;
        }
        synchronized (MadnessXEngine.class) {
            if (netCfg != -1) {
                return;
            }
            try {
                SharedPreferences sharedPreferences = ((Context) XposedHelpers.callStaticMethod(Class.forName("android.app.ActivityThread"), "currentApplication", new Object[0])).getSharedPreferences("ttmod", 0);
                blockProfile = "1".equals(sharedPreferences.getString("ghost_profile", "0"));
                blockOnline = "1".equals(sharedPreferences.getString("ghost", "0"));
                boolean zEquals = "1".equals(sharedPreferences.getString("ghost_read", "0"));
                blockRead = zEquals;
                int i2 = blockProfile ? 2 : 0;
                if (!blockOnline) {
                    i = 0;
                }
                netCfg = (zEquals ? 8 : 0) | i2 | i;
                MDbg("MadnessXEngine: netCfg profile=" + blockProfile + " online=" + blockOnline + " read=" + blockRead);
            } catch (Throwable th) {
            }
        }
    }

    static void loadNy() {
        long jUptimeMillis = SystemClock.uptimeMillis();
        if (nyCfg == -1 || jUptimeMillis - nyLast >= 800) {
            try {
                boolean zEquals = "1".equals(((Context) XposedHelpers.callStaticMethod(Class.forName("android.app.ActivityThread"), "currentApplication", new Object[0])).getSharedPreferences("ttmod", 0).getString("newyear", "0"));
                nyOn = zEquals;
                nyCfg = zEquals ? 1 : 0;
                nyLast = jUptimeMillis;
            } catch (Throwable th) {
            }
        }
    }

    static long offlineMs2() {
        if (offCfg == -1) {
            try {
                offMs = ((long) Integer.parseInt(((Context) XposedHelpers.callStaticMethod(Class.forName("android.app.ActivityThread"), "currentApplication", new Object[0])).getSharedPreferences("ttmod", 0).getString("offline_min", "15"))) * 60000;
                offCfg = 1;
            } catch (Throwable th) {
                return 0L;
            }
        }
        return offMs;
    }

    static boolean photoWm(String str) {
        int i2 = 0;
        if (str != null && str.startsWith("http") && str.contains("~tplv-photomode") && !str.contains("~tplv-photomode-image.")) {
            i2 = 1;
        }
        return i2;
    }

    static String pickForDownload() {
        String str;
        synchronized (pickLock) {
            try {
                long jCurrentTimeMillis = System.currentTimeMillis();
                Object obj = lastVideoRef != null ? lastVideoRef.get() : null;
                Object obj2 = pickVideoRef != null ? pickVideoRef.get() : null;
                if ((obj != null && obj == obj2) || (obj == null && jCurrentTimeMillis - pickAt < 1500)) {
                    return pickedUrl;
                }
                if (obj == null) {
                    return null;
                }
                String[][] strArrQualityOptions = qualityOptions(obj);
                if (strArrQualityOptions.length < 2) {
                    return null;
                }
                String[] strArr = new String[strArrQualityOptions.length];
                String[] strArr2 = new String[strArrQualityOptions.length];
                for (int i = 0; i < strArrQualityOptions.length; i++) {
                    strArr[i] = strArrQualityOptions[i][0];
                    strArr2[i] = strArrQualityOptions[i][1];
                }
                try {
                    str = (String) XposedHelpers.callStaticMethod(mtkClass, "pickQuality", new Object[]{strArr, strArr2});
                } catch (Throwable th) {
                    str = null;
                }
                pickAt = System.currentTimeMillis();
                pickedUrl = str;
                pickVideoRef = new WeakReference<>(obj);
                return str;
            } catch (Throwable th2) {
                return null;
            }
        }
    }

    static void playEnter(View view) {
        if (view == null) {
            return;
        }
        Class<?> cls = mtkClass;
        if (cls != null) {
            XposedHelpers.callStaticMethod(cls, "applyEnterAnim", new Object[]{view, Integer.valueOf(animStylePref())});
            return;
        }
        try {
            float f = view.getResources().getDisplayMetrics().density * 44.0f;
            view.animate().cancel();
            view.setAlpha(0.0f);
            view.setScaleX(0.94f);
            view.setScaleY(0.94f);
            view.setTranslationY(f);
            ViewPropertyAnimator viewPropertyAnimatorWithEndAction = view.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).translationY(0.0f).setDuration(480L).setInterpolator(new PathInterpolator(0.16f, 1.0f, 0.3f, 1.0f)).withEndAction(new ClearBlur(view));
            if (Build.VERSION.SDK_INT >= 31) {
                viewPropertyAnimatorWithEndAction.setUpdateListener(new MotionBlurUpd(view));
            }
            viewPropertyAnimatorWithEndAction.start();
        } catch (Throwable th) {
        }
    }

    static void postEnter(View view) {
        if (view != null) {
            try {
                view.post(new EnterRun(view));
            } catch (Throwable th) {
            }
        }
    }

    static boolean prefBool(String str) {
        try {
            boolean zEquals = "1".equals(((Context) XposedHelpers.callStaticMethod(Class.forName("android.app.ActivityThread"), "currentApplication", new Object[0])).getSharedPreferences("ttmod", 0).getString(str, "0"));
            return zEquals;
        } catch (Throwable th) {
            return DEBUG;
        }
    }

    static boolean prefEq(String str, String str2) {
        try {
            boolean zEquals = str2.equals(((Context) XposedHelpers.callStaticMethod(Class.forName("android.app.ActivityThread"), "currentApplication", new Object[0])).getSharedPreferences("ttmod", 0).getString(str, "0"));
            return zEquals;
        } catch (Throwable th) {
            return DEBUG;
        }
    }

    static boolean prefOnDefault(String str, boolean z) {
        try {
            int i = !(z ? "0" : "1").equals(((Context) XposedHelpers.callStaticMethod(Class.forName("android.app.ActivityThread"), "currentApplication", new Object[0])).getSharedPreferences("ttmod", 0).getString(str, z ? "1" : "0")) ? 1 : 0;
            return i;
        } catch (Throwable th) {
            return z;
        }
    }

    static boolean pubDateOn() {
        if (pubCfg == -1) {
            try {
                boolean zEquals = "1".equals(((Context) XposedHelpers.callStaticMethod(Class.forName("android.app.ActivityThread"), "currentApplication", new Object[0])).getSharedPreferences("ttmod", 0).getString("pub_date", "0"));
                pubDateOn = zEquals;
                pubCfg = zEquals ? 1 : 0;
            } catch (Throwable th) {
                return DEBUG;
            }
        }
        boolean z = pubDateOn;
        return z;
    }

    static String[][] qualityOptions(Object obj) {
        String str;
        StringBuilder sbAppend;
        ArrayList arrayList = new ArrayList();
        try {
            Object objTryCall = tryCall(obj, "getBitRate");
            if (objTryCall instanceof List) {
                for (Object obj2 : (List) objTryCall) {
                    if (obj2 != null) {
                        arrayList.add(obj2);
                    }
                }
            }
        } catch (Throwable th) {
        }
        for (int i = 0; i < arrayList.size(); i++) {
            for (int i2 = i + 1; i2 < arrayList.size(); i2++) {
                if (brBps(arrayList.get(i2)) > brBps(arrayList.get(i))) {
                    Object obj3 = arrayList.get(i);
                    arrayList.set(i, arrayList.get(i2));
                    arrayList.set(i2, obj3);
                }
            }
        }
        ArrayList arrayList2 = new ArrayList();
        HashSet hashSet = new HashSet();
        for (Object obj4 : arrayList) {
            String strFirstUrl = firstUrl(tryCall(obj4, "getPlayAddr"));
            if (strFirstUrl != null) {
                String strBrLabel = brLabel(obj4);
                int iBrFps = brFps(obj4);
                if (iBrFps > 0) {
                    sbAppend = new StringBuilder().append(iBrFps);
                    str = " FPS";
                } else {
                    str = " kbps";
                    sbAppend = new StringBuilder().append(brBps(obj4) / 1000);
                }
                String string = sbAppend.append(str).toString();
                if (hashSet.add(strBrLabel + "|" + string)) {
                    arrayList2.add(new String[]{strBrLabel + "\n" + string, strFirstUrl});
                }
            }
        }
        if (lastMp3 != null && lastMp3.startsWith("http")) {
            arrayList2.add(new String[]{"MP3\nаудио", lastMp3});
        }
        return (String[][]) arrayList2.toArray(new String[0][]);
    }

    static Drawable redVerify(int i) {
        int iMax = Math.max(24, i);
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(iMax, iMax, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        Paint paint = new Paint(1);
        paint.setColor(NY_RED);
        float f = iMax;
        float f2 = f / 2.0f;
        canvas.drawCircle(f2, f2, f2, paint);
        paint.setColor(-1);
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(Math.max(2.0f, 0.11f * f));
        paint.setStrokeCap(Paint.Cap.ROUND);
        paint.setStrokeJoin(Paint.Join.ROUND);
        Path path = new Path();
        path.moveTo(0.28f * f, 0.52f * f);
        path.lineTo(0.44f * f, 0.68f * f);
        path.lineTo(0.73f * f, f * 0.34f);
        canvas.drawPath(path, paint);
        BitmapDrawable bitmapDrawable = new BitmapDrawable(tv0res(), bitmapCreateBitmap);
        bitmapDrawable.setBounds(0, 0, iMax, iMax);
        return bitmapDrawable;
    }

    static void registerDeferredHooks(ClassLoader classLoader) {
        SharedPreferences sharedPreferences;
        int i = 0;
        if (deferredDone) {
            return;
        }
        deferredDone = true;
        try {
            sharedPreferences = ((Context) XposedHelpers.callStaticMethod(Class.forName("android.app.ActivityThread"), "currentApplication", new Object[0])).getSharedPreferences("ttmod", 0);
        } catch (Throwable th) {
            sharedPreferences = null;
        }
        boolean z = (sharedPreferences == null || !"1".equals(sharedPreferences.getString("newyear", "0"))) ? DEBUG : true;
        boolean z2 = (sharedPreferences == null || !"1".equals(sharedPreferences.getString("comment_time", "0"))) ? DEBUG : true;
        boolean z3 = (sharedPreferences == null || !"1".equals(sharedPreferences.getString("pub_date", "0"))) ? DEBUG : true;
        boolean z4 = (sharedPreferences == null || !"1".equals(sharedPreferences.getString("net_time", "0"))) ? DEBUG : true;
        MDbg("MadnessXEngine: deferred hooks ny=" + z + " cmt=" + z2 + " pub=" + z3 + " net=" + z4 + " anim=" + ((sharedPreferences == null || !"1".equals(sharedPreferences.getString("anim_tune", "0"))) ? DEBUG : true));
        if (z) {
            try {
                XposedHelpers.findAndHookMethod("android.content.res.Resources", classLoader, "getColor", new Object[]{Integer.TYPE, Resources.Theme.class, new ColorRemap()});
            } catch (Throwable th2) {
            }
            try {
                XposedHelpers.findAndHookMethod("android.content.res.Resources", classLoader, "getColor", new Object[]{Integer.TYPE, new ColorRemap()});
            } catch (Throwable th3) {
            }
            try {
                XposedHelpers.findAndHookMethod("android.content.res.Resources", classLoader, "getColorStateList", new Object[]{Integer.TYPE, Resources.Theme.class, new CslRemap()});
            } catch (Throwable th4) {
            }
            try {
                XposedHelpers.findAndHookMethod("android.content.res.Resources", classLoader, "getColorStateList", new Object[]{Integer.TYPE, new CslRemap()});
            } catch (Throwable th5) {
            }
            try {
                XposedHelpers.findAndHookMethod("android.widget.TextView", classLoader, "setTextColor", new Object[]{Integer.TYPE, new ColorArgRemap()});
            } catch (Throwable th6) {
            }
            try {
                XposedHelpers.findAndHookMethod("android.view.View", classLoader, "setBackgroundColor", new Object[]{Integer.TYPE, new ColorArgRemap()});
            } catch (Throwable th7) {
            }
            try {
                XposedHelpers.findAndHookMethod("android.content.res.TypedArray", classLoader, "getColor", new Object[]{Integer.TYPE, Integer.TYPE, new ColorRemap()});
            } catch (Throwable th8) {
            }
            try {
                XposedHelpers.findAndHookMethod("android.graphics.drawable.GradientDrawable", classLoader, "setColor", new Object[]{Integer.TYPE, new ColorArgRemap()});
            } catch (Throwable th9) {
            }
            try {
                XposedHelpers.findAndHookMethod("android.graphics.drawable.Drawable", classLoader, "setTint", new Object[]{Integer.TYPE, new ColorArgRemap()});
            } catch (Throwable th10) {
            }
            try {
                XposedHelpers.findAndHookMethod("android.widget.ImageView", classLoader, "setColorFilter", new Object[]{Integer.TYPE, new ColorArgRemap()});
            } catch (Throwable th11) {
            }
            try {
                XposedHelpers.findAndHookMethod("android.widget.ImageView", classLoader, "setColorFilter", new Object[]{Integer.TYPE, PorterDuff.Mode.class, new ColorArgRemap()});
            } catch (Throwable th12) {
            }
            try {
                XposedHelpers.findAndHookMethod("android.view.View", classLoader, "setBackgroundTintList", new Object[]{ColorStateList.class, new CslArgRemap()});
            } catch (Throwable th13) {
            }
            try {
                XposedHelpers.findAndHookMethod("android.widget.ImageView", classLoader, "setImageTintList", new Object[]{ColorStateList.class, new CslArgRemap()});
            } catch (Throwable th14) {
            }
            try {
                XposedHelpers.findAndHookMethod("android.graphics.drawable.Drawable", classLoader, "setTintList", new Object[]{ColorStateList.class, new CslArgRemap()});
            } catch (Throwable th15) {
            }
        }
        if (z2) {
            try {
                XposedBridge.hookAllMethods(XposedHelpers.findClass("com.ss.android.ugc.aweme.comment.model.Comment", classLoader), "getCreateTime", new CommentTimeCapture());
                XposedHelpers.findAndHookMethod("android.widget.TextView", classLoader, "setText", new Object[]{CharSequence.class, TextView.BufferType.class, new CommentTextRewrite()});
            } catch (Throwable th16) {
                MDbg("MadnessXEngine: no comment time (" + th16 + ")");
            }
        }
        if (z3) {
            try {
                XposedBridge.hookAllMethods(XposedHelpers.findClass("com.bytedance.tux.input.TuxTextView", classLoader), "setText", new DateRewriter(classLoader));
            } catch (Throwable th17) {
            }
            sigHook(classLoader, "com.ss.android.ugc.aweme.feed.adapter.VideoViewCell", new FeedDateBind(classLoader), null, new String[]{".Aweme"}, "void");
        }
        if (z4) {
            try {
                Class clsFindClass = XposedHelpers.findClass("com.ss.android.ugc.aweme.im.activestatus.impl.IMActiveStatusImpl", classLoader);
                ActiveCapture activeCapture = new ActiveCapture(classLoader);
                for (Method method : clsFindClass.getDeclaredMethods()) {
                    Class<?> returnType = method.getReturnType();
                    if (returnType != Void.TYPE && !returnType.isPrimitive() && returnType != String.class) {
                        try {
                            XposedBridge.hookMethod(method, activeCapture);
                            i++;
                        } catch (Throwable th18) {
                        }
                    }
                }
                MDbg("MadnessXEngine: active-status capture (" + i + " methods)");
            } catch (Throwable th19) {
                MDbg("MadnessXEngine: no IMActiveStatusImpl (" + th19 + ")");
            }
        }
    }

    static void resolveSelf(ClassLoader classLoader) {
        if (captUid == null || curNick == null) {
            try {
                Class clsFindClass = XposedHelpers.findClass("com.ss.android.ugc.aweme.framework.services.ServiceManager", classLoader);
                String[] strArr = {"get", "getInstance"};
                Object objCallMethod = null;
                Object objCallStaticMethod = null;
                for (int i = 0; i < 2; i++) {
                    try {
                        objCallStaticMethod = XposedHelpers.callStaticMethod(clsFindClass, strArr[i], new Object[0]);
                        if (objCallStaticMethod != null) {
                            break;
                        }
                    } catch (Throwable th) {
                    }
                }
                if (objCallStaticMethod == null) {
                    return;
                }
                Class clsFindClass2 = XposedHelpers.findClass("com.ss.android.ugc.aweme.IAccountUserService", classLoader);
                String[] strArr2 = {"getService", "bind"};
                Object objCallMethod2 = null;
                for (int i2 = 0; i2 < 2; i2++) {
                    try {
                        objCallMethod2 = XposedHelpers.callMethod(objCallStaticMethod, strArr2[i2], new Object[]{clsFindClass2});
                        if (objCallMethod2 != null) {
                            break;
                        }
                    } catch (Throwable th2) {
                    }
                }
                if (objCallMethod2 == null) {
                    return;
                }
                if (captUid == null) {
                    String[] strArr3 = {"getCurrentUserID", "getCurUserId", "getCurrentUserId"};
                    for (int i3 = 0; i3 < 3; i3++) {
                        try {
                            Object objCallMethod3 = XposedHelpers.callMethod(objCallMethod2, strArr3[i3], new Object[0]);
                            if (objCallMethod3 != null) {
                                String string = objCallMethod3.toString();
                                if (string.length() > 1 && !"0".equals(string)) {
                                    captUid = string;
                                    break;
                                }
                            } else {
                                continue;
                            }
                        } catch (Throwable th3) {
                        }
                    }
                }
                if (curNick == null) {
                    String[] strArr4 = {"getCurrentUser", "getCurUser"};
                    for (int i4 = 0; i4 < 2; i4++) {
                        try {
                            objCallMethod = XposedHelpers.callMethod(objCallMethod2, strArr4[i4], new Object[0]);
                            if (objCallMethod != null) {
                                break;
                            }
                        } catch (Throwable th4) {
                        }
                    }
                    if (objCallMethod != null) {
                        String[] strArr5 = {"getNickname", "getNickName", "getUniqueId", "getSecUid"};
                        for (int i5 = 0; i5 < 4; i5++) {
                            String str = strArr5[i5];
                            try {
                                Object objCallMethod4 = XposedHelpers.callMethod(objCallMethod, str, new Object[0]);
                                if (objCallMethod4 != null && objCallMethod4.toString().length() > 0) {
                                    if (str.startsWith("getNick")) {
                                        curNick = objCallMethod4.toString();
                                    } else if (curUniq == null) {
                                        curUniq = objCallMethod4.toString();
                                    }
                                }
                            } catch (Throwable th5) {
                            }
                        }
                    }
                    MDbg("MadnessXEngine resolveSelf uid=" + captUid + " nick=" + curNick + " uniq=" + curUniq);
                }
            } catch (Throwable th6) {
            }
        }
    }

    static Object rf(Object obj, String str) {
        for (Class<?> superclass = obj.getClass(); superclass != null && superclass != Object.class; superclass = superclass.getSuperclass()) {
            try {
                Field declaredField = superclass.getDeclaredField(str);
                declaredField.setAccessible(true);
                return declaredField.get(obj);
            } catch (NoSuchFieldException e) {
            } catch (Throwable th) {
                return null;
            }
        }
        return null;
    }

    static void scrubFields(Object obj) {
        if (obj == null) {
            return;
        }
        int i = 0;
        for (Class<?> superclass = obj.getClass(); superclass != null && superclass != Object.class && i < 4; superclass = superclass.getSuperclass()) {
            try {
                for (Field field : superclass.getDeclaredFields()) {
                    if (field.getType() == String.class) {
                        try {
                            field.setAccessible(true);
                            Object obj2 = field.get(obj);
                            if ((obj2 instanceof String) && isWmPhoto((String) obj2)) {
                                field.set(obj, cleanPhoto((String) obj2));
                            }
                        } catch (Throwable th) {
                        }
                    }
                }
            } catch (Throwable th2) {
            }
            i++;
        }
    }

    static boolean secondsOn() {
        if (secCfg == -1) {
            try {
                boolean zEquals = "1".equals(((Context) XposedHelpers.callStaticMethod(Class.forName("android.app.ActivityThread"), "currentApplication", new Object[0])).getSharedPreferences("ttmod", 0).getString("seconds", "0"));
                secondsOnV = zEquals;
                secCfg = zEquals ? 1 : 0;
            } catch (Throwable th) {
                return DEBUG;
            }
        }
        boolean z = secondsOnV;
        return z;
    }

    static boolean sheetHasAction(View view) {
        CharSequence text;
        try {
            if ((view instanceof TextView) && (text = ((TextView) view).getText()) != null) {
                String lowerCase = text.toString().trim().toLowerCase();
                if (lowerCase.length() > 0 && lowerCase.length() < 26 && !lowerCase.contains("сохранен") && !lowerCase.contains("%") && !lowerCase.contains("скачивание") && (lowerCase.startsWith("скачать") || lowerCase.startsWith("сохранить") || lowerCase.equals("поделиться") || lowerCase.contains("копировать ссылк") || lowerCase.startsWith("download") || lowerCase.equals("share"))) {
                    return true;
                }
            }
            if (view instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup) view;
                for (int i = 0; i < viewGroup.getChildCount(); i++) {
                    if (sheetHasAction(viewGroup.getChildAt(i))) {
                        return true;
                    }
                }
            }
        } catch (Throwable th) {
        }
        return DEBUG;
    }

    static String shortU(String str) {
        if (str == null) {
            return "(null)";
        }
        return str.length() > 90 ? str.substring(0, 90) : str;
    }

    static int sigHook(ClassLoader classLoader, String str, XC_MethodHook xC_MethodHook, String[] strArr, String[] strArr2, String str2) {
        int i;
        int i3;
        try {
            Class clsFindClass = XposedHelpers.findClass(str, classLoader);
            if (strArr != null) {
                i3 = 0;
                for (String str3 : strArr) {
                    try {
                        try {
                            for (Method method : clsFindClass.getDeclaredMethods()) {
                                if (method.getName().equals(str3) && sigMatches(method, strArr2, str2)) {
                                    XposedBridge.hookMethod(method, xC_MethodHook);
                                    i3++;
                                }
                            }
                        } catch (Throwable th) {
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        i = i3;
                        MDbg("MadnessXEngine: sigHook no " + str + " (" + th + ")");
                        return i;
                    }
                }
            } else {
                i3 = 0;
            }
            if (i3 == 0 && strArr2 != null) {
                for (Method method2 : clsFindClass.getDeclaredMethods()) {
                    if (sigMatches(method2, strArr2, str2)) {
                        XposedBridge.hookMethod(method2, xC_MethodHook);
                        i3++;
                    }
                }
            }
            i = i3;
            try {
                MDbg("MadnessXEngine: sigHook " + str + " -> " + i);
            } catch (Throwable th3) {
                th = th3;
                MDbg("MadnessXEngine: sigHook no " + str + " (" + th + ")");
            }
        } catch (Throwable th4) {
            th = th4;
            i = 0;
        }
        return i;
    }

    static boolean sigMatches(Method method, String[] strArr, String str) {
        if (strArr != null) {
            Class<?>[] parameterTypes = method.getParameterTypes();
            if (parameterTypes.length != strArr.length) {
                return DEBUG;
            }
            for (int i = 0; i < parameterTypes.length; i++) {
                if (!parameterTypes[i].getName().endsWith(strArr[i])) {
                    return DEBUG;
                }
            }
        }
        if (str == null || method.getReturnType().getName().endsWith(str)) {
            return true;
        }
        return DEBUG;
    }

    static void swapField(Object obj, Object obj2, Object obj3) {
        try {
            for (Class<?> superclass = obj.getClass(); superclass != null && superclass != Object.class; superclass = superclass.getSuperclass()) {
                for (Field field : superclass.getDeclaredFields()) {
                    try {
                        if ((field.getModifiers() & 8) == 0) {
                            field.setAccessible(true);
                            if (field.get(obj) == obj2) {
                                field.set(obj, obj3);
                            }
                        }
                    } catch (Throwable th) {
                    }
                }
            }
        } catch (Throwable th2) {
        }
    }

    static Object tryCall(Object obj, String str) {
        try {
            return XposedHelpers.callMethod(obj, str, new Object[0]);
        } catch (Throwable th) {
            return null;
        }
    }

    static Resources tv0res() {
        return Resources.getSystem();
    }

    static boolean typingOffPref() {
        try {
            try {
                boolean zEquals = "1".equals(((Context) XposedHelpers.callStaticMethod(Class.forName("android.app.ActivityThread"), "currentApplication", new Object[0])).getSharedPreferences("ttmod", 0).getString("ghost_typing", "0"));
                return zEquals;
            } catch (Throwable th) {
                return DEBUG;
            }
        } catch (Throwable th2) {
        }
    }

    static boolean wmUrl(String str) {
        int i = 0;
        if (str != null && str.startsWith("http") && (str.contains("eid=") || str.contains("/mps/logo/") || str.contains("logo_type=") || str.contains("user_text="))) {
            i = 1;
        }
        return i;
    }

    public void handleLoadPackage(XC_LoadPackage.LoadPackageParam loadPackageParam) throws Throwable {
        int i = 8;
        char c = 4;
        char c2 = 2;
        char c3 = 3;
        String[] strArr = PKGS;
        boolean z = DEBUG;
        for (String str : strArr) {
            if (str.equals(loadPackageParam.packageName)) {
                z = true;
            }
        }
        if (z) {
            ClassLoader classLoader = loadPackageParam.classLoader;
            MDbg("MadnessXEngine: loaded in " + loadPackageParam.packageName);
            try {
                XposedHelpers.findAndHookMethod("android.app.Instrumentation", classLoader, "callApplicationOnCreate", new Object[]{Application.class, new EnsureBoot(classLoader)});
                MDbg("MadnessXEngine: hooked callApplicationOnCreate (ensureUI bootstrap)");
            } catch (Throwable th) {
                MDbg("MadnessXEngine: no Instrumentation bootstrap (" + th + ")");
            }
            try {
                XposedHelpers.callStaticMethod(XposedHelpers.findClass("mod.MadnessTikTok", classLoader), "ensureUI", new Object[0]);
            } catch (Throwable th2) {
            }
            String[] strArr2 = VIDEO_CLASSES;
            int length = strArr2.length;
            int i2 = 0;
            while (i2 < length) {
                String str2 = strArr2[i2];
                String[] strArr3 = new String[i];
                strArr3[0] = "getDownloadAddr";
                strArr3[1] = "getNewDownloadAddr";
                strArr3[c2] = "getUIAlikeDownloadAddr";
                strArr3[c3] = "getDownloadNoWatermarkAddr";
                strArr3[c] = "getCaptionDownloadAddr";
                strArr3[5] = "getDownloadSuffixLogoAddr";
                strArr3[6] = "getSuffixLogoAddr";
                strArr3[7] = "getDownloadAddrWithoutWatermark";
                int i3 = 0;
                while (i3 < i) {
                    String str3 = strArr3[i3];
                    try {
                        XposedHelpers.findAndHookMethod(str2, classLoader, str3, new Object[]{new NoWatermark(str3)});
                        MDbg("MadnessXEngine: hooked " + str2 + "." + str3);
                    } catch (Throwable th3) {
                    }
                    i3++;
                    i = 8;
                }
                try {
                    XposedHelpers.findAndHookMethod(str2, classLoader, "getMiscDownloadAddrs", new Object[]{new MiscClean()});
                    MDbg("MadnessXEngine: hooked " + str2 + ".getMiscDownloadAddrs");
                } catch (Throwable th4) {
                }
                i2++;
                i = 8;
                c = 4;
                c2 = 2;
                c3 = 3;
            }
            try {
                Class clsFindClass = XposedHelpers.findClass("com.ss.android.ugc.aweme.share.download.protocol.DefaultWaterMarkAbilityProtocol", classLoader);
                XposedBridge.hookAllMethods(clsFindClass, "LJIIJ", new WmSkipRun());
                XposedBridge.hookAllMethods(clsFindClass, "LIZJ", new WmSkipPaths());
                XposedBridge.hookAllMethods(clsFindClass, "LJIIJJI", new WmSkipPaths());
                MDbg("MadnessXEngine: hooked watermark run LJIIJ + path stamps LIZJ/LJIIJJI (skip stamp)");
            } catch (Throwable th5) {
                MDbg("MadnessXEngine: no watermark run (" + th5 + ")");
            }
            try {
                Class clsFindClass2 = XposedHelpers.findClass("com.ss.android.ugc.aweme.share.download.protocol.DefaultDownloadAbilityProtocol", classLoader);
                XposedBridge.hookAllMethods(clsFindClass2, "LIZJ", new DlUrlClean());
                XposedBridge.hookAllMethods(clsFindClass2, "LJIIIIZZ", new DlUrlClean());
                MDbg("MadnessXEngine: hooked downloader URL (force clean)");
            } catch (Throwable th6) {
                MDbg("MadnessXEngine: no downloader hook (" + th6 + ")");
            }
            try {
                XposedBridge.hookAllMethods(XposedHelpers.findClass("X.025i", classLoader), "decode", new PhotoModeClean());
                MDbg("MadnessXEngine: hooked PhotoModeImage decode (photo no-watermark)");
            } catch (Throwable th7) {
                MDbg("MadnessXEngine: no PhotoModeImage adapter (" + th7 + ")");
            }
            try {
                XposedBridge.hookAllMethods(XposedHelpers.findClass("X.02rT", classLoader), "getUrlList", new UrlListClean());
                MDbg("MadnessXEngine: hooked UrlModel.getUrlList (photo no-watermark)");
            } catch (Throwable th8) {
                MDbg("MadnessXEngine: no UrlModel (" + th8 + ")");
            }
            try {
                Class clsFindClass3 = XposedHelpers.findClass("com.bytedance.retrofit2.client.Request", classLoader);
                XposedBridge.hookAllMethods(clsFindClass3, "getUrl", new PhotoReqClean());
                XposedBridge.hookAllConstructors(clsFindClass3, new PhotoCtorClean());
                MDbg("MadnessXEngine: hooked Request.getUrl+ctor (photo no-watermark)");
            } catch (Throwable th9) {
                MDbg("MadnessXEngine: no Request.getUrl (" + th9 + ")");
            }
            try {
                Class clsFindClass4 = XposedHelpers.findClass("com.ss.android.socialbase.downloader.model.DownloadInfo", classLoader);
                XposedBridge.hookAllMethods(clsFindClass4, "getUrl", new PhotoReqClean());
                XposedBridge.hookAllConstructors(clsFindClass4, new PhotoCtorClean());
                try {
                    XposedBridge.hookAllMethods(clsFindClass4, "setUrl", new PhotoCtorClean());
                } catch (Throwable th10) {
                }
                MDbg("MadnessXEngine: hooked DownloadInfo.getUrl+ctor (photo no-watermark)");
            } catch (Throwable th11) {
                MDbg("MadnessXEngine: no DownloadInfo (" + th11 + ")");
            }
            try {
                mtkClass = XposedHelpers.findClass("mod.MadnessTikTok", classLoader);
                XposedHelpers.findAndHookMethod("android.widget.TextView", classLoader, "setText", new Object[]{CharSequence.class, TextView.BufferType.class, new StatusText()});
                MDbg("MadnessXEngine: hooked TextView.setText (source rewrite)");
            } catch (Throwable th12) {
                MDbg("MadnessXEngine: no setText hook (" + th12 + ")");
            }
            try {
                Class clsFindClass5 = XposedHelpers.findClass("com.ss.android.ugc.aweme.watermark.WaterMarkServiceImpl", classLoader);
                XposedBridge.hookAllMethods(clsFindClass5, "waterMark", new SkipVideoWatermark());
                XposedBridge.hookAllMethods(clsFindClass5, "watermarkForTikTokNow", new SkipVideoWatermark());
                XposedBridge.hookAllMethods(clsFindClass5, "addWaterMarkToImage", new SkipImageWatermark());
                String[] strArr4 = {"addAIPortraitWatermarkToImage", "addAITextImageWaterMarkToImage", "addAiChatWaterMarkToImage"};
                for (int i4 = 0; i4 < 3; i4++) {
                    try {
                        XposedBridge.hookAllMethods(clsFindClass5, strArr4[i4], new SkipImg2());
                    } catch (Throwable th13) {
                    }
                }
                MDbg("MadnessXEngine: hooked WaterMarkServiceImpl (skip watermark)");
            } catch (Throwable th14) {
                MDbg("MadnessXEngine: no WaterMarkServiceImpl (" + th14 + ")");
            }
            try {
                XposedBridge.hookAllMethods(TelephonyManager.class, "getSimCountryIso", new TeleSpoof("sim_country", "ar"));
                XposedBridge.hookAllMethods(TelephonyManager.class, "getNetworkCountryIso", new TeleSpoof("net_country", "ar"));
                XposedBridge.hookAllMethods(TelephonyManager.class, "getSimOperator", new TeleSpoof("sim_op", "722310"));
                XposedBridge.hookAllMethods(TelephonyManager.class, "getNetworkOperator", new TeleSpoof("net_op", "722310"));
                XposedBridge.hookAllMethods(TelephonyManager.class, "getSimOperatorName", new TeleSpoof("sim_op_name", "Claro AR"));
                XposedBridge.hookAllMethods(TelephonyManager.class, "getNetworkOperatorName", new TeleSpoof("net_op_name", "Claro AR"));
                MDbg("MadnessXEngine: hooked TelephonyManager (region spoof)");
            } catch (Throwable th15) {
                MDbg("MadnessXEngine: no TelephonyManager (" + th15 + ")");
            }
            try {
                XposedHelpers.findAndHookMethod("com.ss.android.ugc.aweme.profile.model.User", classLoader, "getUid", new Object[]{new ForceVerifyFields()});
            } catch (Throwable th16) {
                MDbg("MadnessXEngine: no getUid");
            }
            try {
                XposedHelpers.findAndHookMethod("com.ss.android.ugc.aweme.profile.model.User", classLoader, "getCustomVerify", new Object[]{new ForceVerify("customVerify")});
            } catch (Throwable th17) {
            }
            try {
                XposedHelpers.findAndHookMethod("com.ss.android.ugc.aweme.profile.model.User", classLoader, "getEnterpriseVerifyReason", new Object[]{new ForceVerify("enterprise")});
            } catch (Throwable th18) {
            }
            try {
                MDbg("MadnessXEngine: hooked verify renderer X.0rc5.1.LJI n=" + sigHook(classLoader, "X.0rc5.1", new RecolorVerify(), new String[]{"LJI"}, new String[]{".Context", ".String", ".String", ".TextView"}, "void"));
            } catch (Throwable th19) {
                MDbg("MadnessXEngine: no verify renderer (" + th19 + ")");
            }
            try {
                XposedHelpers.findAndHookMethod("com.ss.android.ugc.aweme.profile.model.User", classLoader, "getVerificationType", new Object[]{new ForceVerifyType()});
            } catch (Throwable th20) {
            }
            try {
                Class clsFindClass6 = XposedHelpers.findClass("com.ss.android.ugc.aweme.AccountUserService", classLoader);
                XposedBridge.hookAllMethods(clsFindClass6, "getCurrentUserID", new CaptureUid(classLoader));
                XposedBridge.hookAllMethods(clsFindClass6, "getCurUserId", new CaptureUid(classLoader));
                MDbg("MadnessXEngine: hooked AccountUserService.getCurrentUserID");
            } catch (Throwable th21) {
                MDbg("MadnessXEngine: no AccountUserService (" + th21 + ")");
            }
            try {
                XposedBridge.hookAllMethods(XposedHelpers.findClass("com.ss.android.ugc.profile.platform.business.header.business.info.business.userinfo.base.ProfileUserAccountNameInfoBaseComponent", classLoader), "ks", new ProfileBadge2(classLoader));
                MDbg("MadnessXEngine: hooked profile name component ks");
            } catch (Throwable th22) {
                MDbg("MadnessXEngine: no ProfileNameInfo ks (" + th22 + ")");
            }
            try {
                Class clsFindClass7 = XposedHelpers.findClass("com.bytedance.retrofit2.SsHttpCall", classLoader);
                XposedBridge.hookAllMethods(clsFindClass7, "execute", new NetBlock(DEBUG));
                XposedBridge.hookAllMethods(clsFindClass7, "enqueue", new NetBlock(true));
                MDbg("MadnessXEngine: hooked SsHttpCall for view-report blocking");
            } catch (Throwable th23) {
                MDbg("MadnessXEngine: no SsHttpCall (" + th23 + ")");
            }
            try {
                Class clsFindClass8 = XposedHelpers.findClass("com.ss.android.ugc.aweme.framework.services.ServiceManager", classLoader);
                GhostServiceGrab ghostServiceGrab = new GhostServiceGrab(classLoader);
                String[] strArr5 = {"getService", "bind"};
                for (int i5 = 0; i5 < 2; i5++) {
                    try {
                        XposedBridge.hookAllMethods(clsFindClass8, strArr5[i5], ghostServiceGrab);
                    } catch (Throwable th24) {
                    }
                }
                MDbg("MadnessXEngine: hooked ServiceManager for ghost-online");
            } catch (Throwable th25) {
                MDbg("MadnessXEngine: no ServiceManager for ghost (" + th25 + ")");
            }
            try {
                Class clsFindClass9 = XposedHelpers.findClass("com.ss.android.ugc.aweme.im.typingindicator.timer.TypingStatusSenderTimer", classLoader);
                TypingBlock typingBlock = new TypingBlock();
                int i6 = 0;
                for (Method method : clsFindClass9.getDeclaredMethods()) {
                    if (!Modifier.isStatic(method.getModifiers()) && method.getReturnType() == Void.TYPE) {
                        try {
                            XposedBridge.hookMethod(method, typingBlock);
                            i6++;
                        } catch (Throwable th26) {
                        }
                    }
                }
                MDbg("MadnessXEngine: hooked TypingStatusSenderTimer (" + i6 + " methods)");
            } catch (Throwable th27) {
                MDbg("MadnessXEngine: no TypingStatusSenderTimer (" + th27 + ")");
            }
            try {
                XposedHelpers.findAndHookMethod("com.ss.android.ugc.aweme.service.CaptionKevaServiceImpl", classLoader, "LJJJJLI", new Object[]{"com.ss.android.ugc.aweme.setting.serverpush.model.PushSettings", new XlateGate()});
                MDbg("MadnessXEngine: hooked CaptionKevaServiceImpl.LJJJJLI (force native comment auto-translate)");
            } catch (Throwable th28) {
                MDbg("MadnessXEngine: no caption keva (" + th28 + ")");
            }
            try {
                XposedHelpers.findAndHookMethod("com.ss.android.ugc.aweme.translation.service.TranslationKevaServiceImpl", classLoader, "LIZIZ", new Object[]{new XlateActive()});
                MDbg("MadnessXEngine: hooked TranslationKevaServiceImpl.LIZIZ (force one-click-translation active)");
            } catch (Throwable th29) {
                MDbg("MadnessXEngine: no translation keva (" + th29 + ")");
            }
            try {
                XposedHelpers.findAndHookMethod("androidx.fragment.app.Fragment", classLoader, "onResume", new Object[]{new AnimFragment()});
            } catch (Throwable th30) {
                MDbg("MadnessXEngine: no androidx Fragment (" + th30 + ")");
            }
            try {
                XposedHelpers.findAndHookMethod(Activity.class, "onResume", new Object[]{new AnimActivity()});
            } catch (Throwable th31) {
            }
            try {
                XposedHelpers.findAndHookMethod(Dialog.class, "show", new Object[]{new AnimDialog()});
            } catch (Throwable th32) {
            }
            try {
                XposedHelpers.findAndHookMethod("android.app.Dialog", classLoader, "show", new Object[]{new NativeBlurShow()});
                XposedHelpers.findAndHookMethod("android.app.Dialog", classLoader, "dismiss", new Object[]{new NativeBlurDismiss()});
                try {
                    XposedHelpers.findAndHookMethod("android.app.Dialog", classLoader, "hide", new Object[]{new NativeBlurDismiss()});
                } catch (Throwable th33) {
                }
                MDbg("MadnessXEngine: hooked Dialog show/dismiss (native backdrop blur)");
            } catch (Throwable th34) {
                MDbg("MadnessXEngine: no native-blur hook (" + th34 + ")");
            }
            try {
                XposedHelpers.findAndHookMethod("androidx.fragment.app.Fragment", classLoader, "onResume", new Object[]{new CommentBlurRes()});
                XposedHelpers.findAndHookMethod("androidx.fragment.app.Fragment", classLoader, "onPause", new Object[]{new CommentBlurClear()});
                MDbg("MadnessXEngine: hooked comment-fragment blur");
            } catch (Throwable th35) {
                MDbg("MadnessXEngine: no comment-blur hook (" + th35 + ")");
            }
            try {
                NoShrink noShrink = new NoShrink();
                XposedHelpers.findAndHookMethod(View.class, "setScaleX", new Object[]{Float.TYPE, noShrink});
                XposedHelpers.findAndHookMethod(View.class, "setScaleY", new Object[]{Float.TYPE, noShrink});
                MDbg("MadnessXEngine: hooked View.setScale (no comment shrink)");
            } catch (Throwable th36) {
                MDbg("MadnessXEngine: no no-shrink hook (" + th36 + ")");
            }
            try {
                Class clsFindClass10 = XposedHelpers.findClass("com.ss.android.ugc.aweme.feed.model.FeedItemList", classLoader);
                XposedBridge.hookAllMethods(clsFindClass10, "getItems", new FeedFilter());
                XposedBridge.hookAllMethods(clsFindClass10, "getAwemeList", new FeedFilter());
                MDbg("MadnessXEngine: hooked FeedItemList (content filter)");
            } catch (Throwable th37) {
                MDbg("MadnessXEngine: no FeedItemList (" + th37 + ")");
            }
            try {
                Class clsFindClass11 = XposedHelpers.findClass("com.ss.android.ugc.tools.chat.message.cell.reusableslot.SendMessageStatusSlotAssem", classLoader);
                XposedBridge.hookAllMethods(clsFindClass11, "fq", new SlotViewGrab());
                XposedBridge.hookAllMethods(clsFindClass11, "iq", new SlotBind());
                MDbg("MadnessXEngine: hooked SendMessageStatusSlotAssem (per-message tick)");
            } catch (Throwable th38) {
                MDbg("MadnessXEngine: no SendMessageStatusSlotAssem (" + th38 + ")");
            }
            try {
                XposedHelpers.findAndHookMethod(Activity.class, "onCreate", new Object[]{Bundle.class, new LazyArmCreate()});
                XposedHelpers.findAndHookMethod(Activity.class, "onResume", new Object[]{new CredLazy()});
                MLog("MadnessXEngine: armed Google web-login switch");
            } catch (Throwable th39) {
                MLog("MadnessXEngine: no Activity hooks for google-web (" + th39 + ")");
            }
            try {
                XposedBridge.hookAllMethods(XposedHelpers.findClass("X.0LnE", classLoader), "LIZJ", new SaveDiag("0LnE.LIZJ"));
            } catch (Throwable th40) {
            }
            try {
                XposedBridge.hookAllMethods(XposedHelpers.findClass("X.0Ln6", classLoader), "LJJIJIIJIL", new SaveDiag("0Ln6"));
            } catch (Throwable th41) {
            }
            try {
                XposedBridge.hookAllMethods(XposedHelpers.findClass("X.1FuP", classLoader), "LJJIIJZLJL", new SaveDiag("1FuP"));
            } catch (Throwable th42) {
            }
            MDbg("MadnessXEngine: hooked photo-save chain (0LnE/0Ln6/1FuP)");
        }
    }
}
