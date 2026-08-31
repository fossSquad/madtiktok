package me.lazy;

import android.R;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.app.Application;
import android.app.Dialog;
import android.content.Context;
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
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import android.util.Log;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import android.view.Window;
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
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Member;
import java.lang.reflect.Method;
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
import java.util.regex.Pattern;

public class MadnessXEngine implements IXposedHookLoadPackage {
    static final boolean DEBUG = true;
    static final int NY_RED = -715733;
    static final int NY_SANDY = -1382185;
    static final int VTAG = 2136604673;
    static boolean blockOnline;
    static boolean blockProfile;
    static boolean blockStory;
    static volatile String captUid;
    static boolean ctOn;
    static volatile String curNick;
    static volatile String curUniq;
    static volatile String lastCleanUrl;
    static boolean nyOn;
    static boolean pubDateOn;
    static boolean secondsOnV;
    static volatile Object[] toastArgs;
    static volatile Member toastMethod;
    static volatile Object toastThis;
    static final String ADMIN_UID = "1234";
    static final String ACT_STATUS_IFACE = "com.ss.android.ugc.aweme.im.activity.status.sdk.api.ActivityStatusService";
    static final String[] PKGS = {"com.zhiliaoapp.musically", "com.ss.android.ugc.trill", "com.ss.android.ugc.aweme"};
    static final String[] VIDEO_CLASSES = {"com.ss.android.ugc.aweme.feed.model.Video", "com.bytedance.ies.ugc.aweme.rich.model.feed.model.Video"};
    static volatile boolean verifyProbed = false;
    static volatile boolean toastProbed = false;
    static volatile long lastAdminHit = 0;
    static volatile boolean deferredDone = false;
    static volatile int mLog = 0;
    static volatile boolean uidSet = false;
    static volatile int netCfg = -1;
    static final HashSet<String> netLogged = new HashSet<>();
    static volatile boolean ghostHooked = false;
    static final WeakHashMap<Object, Boolean> animDone = new WeakHashMap<>();
    static volatile int dlLog = 0;
    static volatile int nyCfg = -1;
    static long nyLast = 0;
    static volatile int ctCfg = -1;
    static long ctLast = 0;
    static final ThreadLocal<Long> pendingCmt = new ThreadLocal<>();
    static volatile int nwmLog = 0;
    static volatile int offCfg = -1;
    static long offMs = 0;
    static volatile int greenLog = 0;
    static final HashSet<String> vlogged = new HashSet<>();
    static volatile int ljiLog = 0;
    static volatile int pbLog = 0;
    static final HashSet<String> tlogged = new HashSet<>();
    static volatile int toastLog = 0;
    static volatile boolean vtypeLogged = false;
    static volatile boolean toastShowLogged = false;
    static volatile boolean liveLogged = false;
    static volatile boolean wmLogged = false;
    static volatile boolean toast2Probed = false;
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
            int i = 0;
            try {
                Object result = methodHookParam.getResult();
                if (result instanceof View) {
                    int[] iArr = {0, 120, 300, 700, 1300};
                    while (i < 5) {
                        ((View) result).postDelayed(new Insert((View) result, this.cl), iArr[i]);
                        i++;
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
            int i = 0;
            try {
                Object obj = (methodHookParam.args == null || methodHookParam.args.length <= 0) ? null : methodHookParam.args[0];
                if (obj instanceof View) {
                    int[] iArr = {0, 150, 400, 900, 1600};
                    while (i < 5) {
                        ((View) obj).postDelayed(new Insert((View) obj, this.cl), iArr[i]);
                        i++;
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
            char c = 0;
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
                    MadnessXEngine.uidSet = MadnessXEngine.DEBUG;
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
                                field.setAccessible(MadnessXEngine.DEBUG);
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
            boolean z = false;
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
                            z = MadnessXEngine.DEBUG;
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
                MadnessXEngine.MDbg("MadnessXEngine: GHOST report forced -> FETCH");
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
                    MadnessXEngine.ghostHooked = MadnessXEngine.DEBUG;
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
                    declaredField.setAccessible(MadnessXEngine.DEBUG);
                    Object obj = declaredField.get(result);
                    if (obj != null) {
                        result = obj;
                    }
                } catch (Throwable th) {
                }
                long jCurrentTimeMillis = System.currentTimeMillis();
                long j = -1;
                boolean z = false;
                for (Field field : result.getClass().getDeclaredFields()) {
                    if (field.getType() == Long.TYPE) {
                        field.setAccessible(MadnessXEngine.DEBUG);
                        long j2 = field.getLong(result);
                        if (j2 > 0) {
                            boolean z2 = (j2 <= 1000000000 || j2 >= 100000000000L) ? false : MadnessXEngine.DEBUG;
                            if (z2) {
                                j2 *= 1000;
                            }
                            if (j2 > jCurrentTimeMillis - 94608000000L && j2 <= jCurrentTimeMillis + 120000) {
                                long j3 = jCurrentTimeMillis - j2;
                                long j4 = j3 / 1000;
                                if (jOfflineMs2 <= 0 || jOfflineMs2 >= 900000 || j3 <= jOfflineMs2 || j3 >= 960000) {
                                    j = j4;
                                } else {
                                    long j5 = jCurrentTimeMillis - 960000;
                                    if (z2) {
                                        j5 /= 1000;
                                    }
                                    field.setLong(result, j5);
                                    j = j4;
                                    z = MadnessXEngine.DEBUG;
                                }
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
                    if (parent instanceof View) {
                        View view3 = (View) parent;
                        if (!view3.isClickable() && !view3.hasOnClickListeners()) {
                            if (view3 != this.root) {
                                view = (View) parent;
                            }
                        }
                        return view3;
                    }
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

        android.widget.TextView find(android.view.View r13, boolean r14) {

            throw new UnsupportedOperationException("Method not decompiled: me.lazy.MadnessXEngine.Insert.find(android.view.View, boolean):android.widget.TextView");
        }

        View mBadge(Context context, int i) {
            try {
                Constructor declaredConstructor = XposedHelpers.findClass("mod.MadnessTikTok$EBadge", this.cl).getDeclaredConstructor(Integer.TYPE, Typeface.class, Integer.TYPE);
                declaredConstructor.setAccessible(MadnessXEngine.DEBUG);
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
            linearLayout.setClickable(MadnessXEngine.DEBUG);
            linearLayout.setFocusable(MadnessXEngine.DEBUG);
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
                if (!context.getTheme().resolveAttribute(R.attr.selectableItemBackground, typedValue, MadnessXEngine.DEBUG) || typedValue.resourceId == 0) {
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
            try {
                View view = this.root;
                if ((view instanceof ViewGroup) && view.findViewWithTag("mdsx_nwm") == null) {
                    TextView textViewFind = find(this.root, MadnessXEngine.DEBUG);
                    TextView textViewFind2 = find(this.root, false);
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
                            viewMkRow = mkRow(textView, "Скачать видео без водяных знаков", MadnessXEngine.DEBUG, viewClickableRow, viewClickableRow);
                        } else {
                            int i2 = i + 1;
                            viewGroup.addView(mkRow(textViewFind, "Скачать как видео без водяных знаков", MadnessXEngine.DEBUG, viewClickableRow, viewClickableRow2), i);
                            i = i2 + 1;
                            viewGroup.addView(divider(viewGroup), i2);
                            viewMkRow = mkRow(textViewFind2, "Скачать как фото без водяных знаков", false, viewClickableRow, viewClickableRow3);
                        }
                        viewGroup.addView(viewMkRow, i);
                        MadnessXEngine.MDbg("MadnessXEngine: added download rows (vid=" + (textViewFind != null ? MadnessXEngine.DEBUG : false) + " pho=" + (textViewFind2 != null ? MadnessXEngine.DEBUG : false) + ", parent=" + viewGroup.getClass().getSimpleName() + ", row=" + viewClickableRow.getClass().getSimpleName() + ")");
                    }
                }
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
                            MadnessXEngine.liveLogged = MadnessXEngine.DEBUG;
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

    static final class NetBlock extends XC_MethodHook<NetBlock[][][]> {
        final boolean enqueue;

        NetBlock(boolean z) {
            this.enqueue = z;
        }

        protected void beforeHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) {
            Object objCallMethod;
            boolean z = false;
            try {
                MadnessXEngine.loadNetCfg();
                Object objCallMethod2 = XposedHelpers.callMethod(methodHookParam.thisObject, "request", new Object[0]);
                if (objCallMethod2 == null || (objCallMethod = XposedHelpers.callMethod(objCallMethod2, "getUrl", new Object[0])) == null) {
                    return;
                }
                String string = objCallMethod.toString();
                string.toLowerCase();
                if (MadnessXEngine.netLogged.size() < 200) {
                    String strSubstring = string.contains("?") ? string.substring(0, string.indexOf(63)) : string;
                    if (MadnessXEngine.netLogged.add(strSubstring)) {
                        MadnessXEngine.MDbg("MadnessXEngine NET " + strSubstring);
                    }
                }
                if (MadnessXEngine.blockStory || MadnessXEngine.blockProfile || MadnessXEngine.blockOnline) {
                    if ((MadnessXEngine.blockStory && string.contains("/story/view/report")) || ((MadnessXEngine.blockProfile && string.contains("/user/profile/view_record/add")) || (MadnessXEngine.blockOnline && string.contains("/activity_status/report")))) {
                        z = MadnessXEngine.DEBUG;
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
                Object objTryCall = MadnessXEngine.tryCall(methodHookParam.thisObject, "getDownloadNoWatermarkAddr");
                if (!MadnessXEngine.hasUrls(objTryCall)) {
                    objTryCall = MadnessXEngine.bitRateClean(methodHookParam.thisObject);
                }
                if (!MadnessXEngine.hasUrls(objTryCall)) {
                    objTryCall = MadnessXEngine.tryCall(methodHookParam.thisObject, "getPlayAddrH264");
                }
                if (!MadnessXEngine.hasUrls(objTryCall)) {
                    objTryCall = MadnessXEngine.tryCall(methodHookParam.thisObject, "getPlayAddr");
                }
                if (!MadnessXEngine.hasUrls(objTryCall)) {
                    objTryCall = MadnessXEngine.tryCall(methodHookParam.thisObject, "getPlayAddrBytevc1");
                }
                if (MadnessXEngine.hasUrls(objTryCall)) {
                    methodHookParam.setResult(objTryCall);
                    String strFirstUrl = MadnessXEngine.firstUrl(objTryCall);
                    if (strFirstUrl != null) {
                        MadnessXEngine.lastCleanUrl = strFirstUrl;
                    }
                    if (result != null && result != objTryCall) {
                        MadnessXEngine.swapField(methodHookParam.thisObject, result, objTryCall);
                        MadnessXEngine.copyUrls(objTryCall, result);
                    }
                }
                if (MadnessXEngine.nwmLog < 6) {
                    MadnessXEngine.nwmLog++;
                    MadnessXEngine.MDbg("MadnessXEngine NWM " + this.tag + " origUrl=" + MadnessXEngine.firstUrl(result) + " cleanUrl=" + MadnessXEngine.lastCleanUrl + "\n" + Log.getStackTraceString(new Throwable()));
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
                        MadnessXEngine.MDbg("MadnessXEngine PROFILEBADGE nick=" + MadnessXEngine.curNick + " uniq=" + MadnessXEngine.curUniq + " found=" + (textViewFindByText != null ? MadnessXEngine.DEBUG : false));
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
            int i = 0;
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
                while (i < viewGroup.getChildCount()) {
                    TextView textViewFindByText = findByText(viewGroup.getChildAt(i), str);
                    if (textViewFindByText != null) {
                        return textViewFindByText;
                    }
                    i++;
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
                            field.setAccessible(MadnessXEngine.DEBUG);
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
                        boolean z = false;
                        for (Drawable drawable : compoundDrawablesRelative) {
                            if (drawable != null) {
                                drawable.mutate().setColorFilter(MadnessXEngine.hueRotate(160.0f));
                                z = MadnessXEngine.DEBUG;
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
                    method.setAccessible(MadnessXEngine.DEBUG);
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
            MadnessXEngine.MDbg("MadnessXEngine SAVECLICK video=" + this.video + " target=" + (this.target != null ? MadnessXEngine.DEBUG : false));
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
                    String str4 = null;
                    String str5 = null;
                    Object obj3 = objRf;
                    String str6 = str2;
                    for (Field field : obj2.getClass().getDeclaredFields()) {
                        try {
                            field.setAccessible(MadnessXEngine.DEBUG);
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
                MadnessXEngine.toast2Probed = MadnessXEngine.DEBUG;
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
                MadnessXEngine.toastShowLogged = MadnessXEngine.DEBUG;
                MadnessXEngine.MDbg("MadnessXEngine TOAST-SHOW:\n" + Log.getStackTraceString(new Throwable()));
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
                MadnessXEngine.vtypeLogged = MadnessXEngine.DEBUG;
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
                        MadnessXEngine.wmLogged = MadnessXEngine.DEBUG;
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

    static void MDbg(String str) {
        XposedBridge.log(str);
        try {
            Log.i("MadnessXEngine", str);
        } catch (Throwable th) {
        }
    }

    static boolean animTuneOn() {
        try {
            return "1".equals(((Context) XposedHelpers.callStaticMethod(Class.forName("android.app.ActivityThread"), "currentApplication", new Object[0])).getSharedPreferences("ttmod", 0).getString("anim_tune", "0"));
        } catch (Throwable th) {
            return false;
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

    static String captUidStr(ClassLoader classLoader) {
        if (captUid == null) {
            resolveSelf(classLoader);
        }
        return captUid;
    }

    static boolean cmtTimeish(CharSequence charSequence) {
        String string;
        int length;
        boolean z;
        if (charSequence == null || (length = (string = charSequence.toString()).length()) == 0 || length > 24) {
            return false;
        }
        int i = 0;
        while (true) {
            if (i >= length) {
                z = false;
                break;
            }
            if (Character.isDigit(string.charAt(i))) {
                z = DEBUG;
                break;
            }
            i++;
        }
        if (!z) {
            return false;
        }
        String lowerCase = string.toLowerCase();
        if (string.matches(".*\\d{1,2}-\\d{1,2}.*") || string.matches(".*\\d+\\s*[a-zA-Zа-яА-Я].*") || string.contains(":") || lowerCase.contains("назад") || lowerCase.contains("сейчас") || lowerCase.contains("now") || lowerCase.contains("ago")) {
            return DEBUG;
        }
        return false;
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

    static boolean ghostOnPref() {
        try {
            return "1".equals(((Context) XposedHelpers.callStaticMethod(Class.forName("android.app.ActivityThread"), "currentApplication", new Object[0])).getSharedPreferences("ttmod", 0).getString("ghost", "0"));
        } catch (Throwable th) {
            return false;
        }
    }

    static boolean hasUrls(Object obj) {
        if (obj == null) {
            return false;
        }
        try {
            Object objCallMethod = XposedHelpers.callMethod(obj, "getUrlList", new Object[0]);
            if (objCallMethod instanceof List) {
                return ((List) objCallMethod).isEmpty() ^ DEBUG;
            }
        } catch (Throwable th) {
        }
        return false;
    }

    static String hmFmt() {
        return secondsOn() ? "HH:mm:ss" : "HH:mm";
    }

    static ColorMatrixColorFilter hueRotate(float f) {
        double radians = Math.toRadians(f);
        double dCos = (float) Math.cos(radians);
        double dSin = (float) Math.sin(radians);
        double d = 0.715d - (dCos * 0.715d);
        double d2 = dSin * 0.715d;
        double d3 = 0.072d - (dCos * 0.072d);
        double d4 = 0.213d - (dCos * 0.213d);
        return new ColorMatrixColorFilter(new float[]{(float) (((dCos * 0.787d) + 0.213d) - (dSin * 0.213d)), (float) (d - d2), (float) (d3 + (dSin * 0.928d)), 0.0f, 0.0f, (float) (d4 + (0.143d * dSin)), (float) ((0.285d * dCos) + 0.715d + (0.14d * dSin)), (float) (d3 - (0.283d * dSin)), 0.0f, 0.0f, (float) (d4 - (dSin * 0.787d)), (float) (d + d2), (float) ((dCos * 0.928d) + 0.072d + (dSin * 0.072d)), 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f});
    }

    static boolean inChatOrStory(View view) {
        while (true) {
            try {
                Object parent = view.getParent();
                if (!(parent instanceof View)) {
                    break;
                }
                String lowerCase = parent.getClass().getName().toLowerCase();
                if (!lowerCase.contains("chat") && !lowerCase.contains("message") && !lowerCase.contains("conversation") && !lowerCase.contains("story") && !lowerCase.contains("inbox") && !lowerCase.contains("im/")) {
                    view = (View) parent;
                }
                return DEBUG;
            } catch (Throwable th) {
            }
        }
        return false;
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
        if (netCfg != -1) {
            return;
        }
        synchronized (MadnessXEngine.class) {
            if (netCfg != -1) {
                return;
            }
            try {
                SharedPreferences sharedPreferences = ((Context) XposedHelpers.callStaticMethod(Class.forName("android.app.ActivityThread"), "currentApplication", new Object[0])).getSharedPreferences("ttmod", 0);
                blockStory = "1".equals(sharedPreferences.getString("ghost_story", "0"));
                blockProfile = "1".equals(sharedPreferences.getString("ghost_profile", "0"));
                boolean zEquals = "1".equals(sharedPreferences.getString("ghost", "0"));
                blockOnline = zEquals;
                netCfg = (zEquals ? 4 : 0) | (blockStory ? 1 : 0) | (blockProfile ? 2 : 0);
                MDbg("MadnessXEngine: netCfg story=" + blockStory + " profile=" + blockProfile + " online=" + blockOnline);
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

    static void playEnter(View view) {
        if (view == null) {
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

    static boolean pubDateOn() {
        if (pubCfg == -1) {
            try {
                boolean zEquals = "1".equals(((Context) XposedHelpers.callStaticMethod(Class.forName("android.app.ActivityThread"), "currentApplication", new Object[0])).getSharedPreferences("ttmod", 0).getString("pub_date", "0"));
                pubDateOn = zEquals;
                pubCfg = zEquals ? 1 : 0;
            } catch (Throwable th) {
                return false;
            }
        }
        return pubDateOn;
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
        if (deferredDone) {
            return;
        }
        deferredDone = DEBUG;
        try {
            sharedPreferences = ((Context) XposedHelpers.callStaticMethod(Class.forName("android.app.ActivityThread"), "currentApplication", new Object[0])).getSharedPreferences("ttmod", 0);
        } catch (Throwable th) {
            sharedPreferences = null;
        }
        boolean z = (sharedPreferences == null || !"1".equals(sharedPreferences.getString("newyear", "0"))) ? false : DEBUG;
        boolean z2 = (sharedPreferences == null || !"1".equals(sharedPreferences.getString("comment_time", "0"))) ? false : DEBUG;
        boolean z3 = (sharedPreferences == null || !"1".equals(sharedPreferences.getString("pub_date", "0"))) ? false : DEBUG;
        boolean z4 = (sharedPreferences == null || !"1".equals(sharedPreferences.getString("net_time", "0"))) ? false : DEBUG;
        MDbg("MadnessXEngine: deferred hooks ny=" + z + " cmt=" + z2 + " pub=" + z3 + " net=" + z4 + " anim=" + ((sharedPreferences == null || !"1".equals(sharedPreferences.getString("anim_tune", "0"))) ? false : DEBUG));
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
                int i = 0;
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
                declaredField.setAccessible(DEBUG);
                return declaredField.get(obj);
            } catch (NoSuchFieldException e) {
            } catch (Throwable th) {
                return null;
            }
        }
        return null;
    }

    static boolean secondsOn() {
        if (secCfg == -1) {
            try {
                boolean zEquals = "1".equals(((Context) XposedHelpers.callStaticMethod(Class.forName("android.app.ActivityThread"), "currentApplication", new Object[0])).getSharedPreferences("ttmod", 0).getString("seconds", "0"));
                secondsOnV = zEquals;
                secCfg = zEquals ? 1 : 0;
            } catch (Throwable th) {
                return false;
            }
        }
        return secondsOnV;
    }

    static int sigHook(ClassLoader classLoader, String str, XC_MethodHook xC_MethodHook, String[] strArr, String[] strArr2, String str2) {
        int i;
        int i2 = 0;
        try {
            Class clsFindClass = XposedHelpers.findClass(str, classLoader);
            if (strArr != null) {
                i = 0;
                for (String str3 : strArr) {
                    try {
                        try {
                            for (Method method : clsFindClass.getDeclaredMethods()) {
                                if (method.getName().equals(str3) && sigMatches(method, strArr2, str2)) {
                                    XposedBridge.hookMethod(method, xC_MethodHook);
                                    i++;
                                }
                            }
                        } catch (Throwable th) {
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        i2 = i;
                        MDbg("MadnessXEngine: sigHook no " + str + " (" + th + ")");
                        return i2;
                    }
                }
            } else {
                i = 0;
            }
            if (i == 0 && strArr2 != null) {
                Method[] declaredMethods = clsFindClass.getDeclaredMethods();
                int length = declaredMethods.length;
                while (i2 < length) {
                    Method method2 = declaredMethods[i2];
                    if (sigMatches(method2, strArr2, str2)) {
                        XposedBridge.hookMethod(method2, xC_MethodHook);
                        i++;
                    }
                    i2++;
                }
            }
            i2 = i;
            MDbg("MadnessXEngine: sigHook " + str + " -> " + i2);
        } catch (Throwable th3) {
            th = th3;
        }
        return i2;
    }

    static boolean sigMatches(Method method, String[] strArr, String str) {
        if (strArr != null) {
            Class<?>[] parameterTypes = method.getParameterTypes();
            if (parameterTypes.length != strArr.length) {
                return false;
            }
            for (int i = 0; i < parameterTypes.length; i++) {
                if (!parameterTypes[i].getName().endsWith(strArr[i])) {
                    return false;
                }
            }
        }
        if (str == null || method.getReturnType().getName().endsWith(str)) {
            return DEBUG;
        }
        return false;
    }

    static void swapField(Object obj, Object obj2, Object obj3) {
        try {
            for (Class<?> superclass = obj.getClass(); superclass != null && superclass != Object.class; superclass = superclass.getSuperclass()) {
                for (Field field : superclass.getDeclaredFields()) {
                    try {
                        if ((field.getModifiers() & 8) == 0) {
                            field.setAccessible(DEBUG);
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

    public void handleLoadPackage(XC_LoadPackage.LoadPackageParam loadPackageParam) throws Throwable {
        boolean z = false;
        for (String str : PKGS) {
            if (str.equals(loadPackageParam.packageName)) {
                z = DEBUG;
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
            for (String str2 : VIDEO_CLASSES) {
                String[] strArr = {"getDownloadAddr", "getDownloadSuffixLogoAddr", "getSuffixLogoAddr", "getDownloadAddrWithoutWatermark"};
                for (int i = 0; i < 4; i++) {
                    String str3 = strArr[i];
                    try {
                        XposedHelpers.findAndHookMethod(str2, classLoader, str3, new Object[]{new NoWatermark(str3)});
                        MDbg("MadnessXEngine: hooked " + str2 + "." + str3);
                    } catch (Throwable th3) {
                    }
                }
            }
            try {
                Class clsFindClass = XposedHelpers.findClass("com.ss.android.ugc.aweme.watermark.WaterMarkServiceImpl", classLoader);
                XposedBridge.hookAllMethods(clsFindClass, "waterMark", new SkipVideoWatermark());
                XposedBridge.hookAllMethods(clsFindClass, "watermarkForTikTokNow", new SkipVideoWatermark());
                XposedBridge.hookAllMethods(clsFindClass, "addWaterMarkToImage", new SkipImageWatermark());
                MDbg("MadnessXEngine: hooked WaterMarkServiceImpl (skip watermark)");
            } catch (Throwable th4) {
                MDbg("MadnessXEngine: no WaterMarkServiceImpl (" + th4 + ")");
            }
            try {
                XposedBridge.hookAllMethods(TelephonyManager.class, "getSimCountryIso", new TeleSpoof("sim_country", "ar"));
                XposedBridge.hookAllMethods(TelephonyManager.class, "getNetworkCountryIso", new TeleSpoof("net_country", "ar"));
                XposedBridge.hookAllMethods(TelephonyManager.class, "getSimOperator", new TeleSpoof("sim_op", "722310"));
                XposedBridge.hookAllMethods(TelephonyManager.class, "getNetworkOperator", new TeleSpoof("net_op", "722310"));
                XposedBridge.hookAllMethods(TelephonyManager.class, "getSimOperatorName", new TeleSpoof("sim_op_name", "Claro AR"));
                XposedBridge.hookAllMethods(TelephonyManager.class, "getNetworkOperatorName", new TeleSpoof("net_op_name", "Claro AR"));
                MDbg("MadnessXEngine: hooked TelephonyManager (region spoof)");
            } catch (Throwable th5) {
                MDbg("MadnessXEngine: no TelephonyManager (" + th5 + ")");
            }
            try {
                XposedHelpers.findAndHookMethod("com.ss.android.ugc.aweme.profile.model.User", classLoader, "getUid", new Object[]{new ForceVerifyFields()});
            } catch (Throwable th6) {
                MDbg("MadnessXEngine: no getUid");
            }
            try {
                XposedHelpers.findAndHookMethod("com.ss.android.ugc.aweme.profile.model.User", classLoader, "getCustomVerify", new Object[]{new ForceVerify("customVerify")});
            } catch (Throwable th7) {
            }
            try {
                XposedHelpers.findAndHookMethod("com.ss.android.ugc.aweme.profile.model.User", classLoader, "getEnterpriseVerifyReason", new Object[]{new ForceVerify("enterprise")});
            } catch (Throwable th8) {
            }
            try {
                MDbg("MadnessXEngine: hooked verify renderer X.0rc5.1.LJI n=" + sigHook(classLoader, "X.0rc5.1", new RecolorVerify(), new String[]{"LJI"}, new String[]{".Context", ".String", ".String", ".TextView"}, "void"));
            } catch (Throwable th9) {
                MDbg("MadnessXEngine: no verify renderer (" + th9 + ")");
            }
            try {
                XposedHelpers.findAndHookMethod("com.ss.android.ugc.aweme.profile.model.User", classLoader, "getVerificationType", new Object[]{new ForceVerifyType()});
            } catch (Throwable th10) {
            }
            try {
                Class clsFindClass2 = XposedHelpers.findClass("com.ss.android.ugc.aweme.AccountUserService", classLoader);
                XposedBridge.hookAllMethods(clsFindClass2, "getCurrentUserID", new CaptureUid(classLoader));
                XposedBridge.hookAllMethods(clsFindClass2, "getCurUserId", new CaptureUid(classLoader));
                MDbg("MadnessXEngine: hooked AccountUserService.getCurrentUserID");
            } catch (Throwable th11) {
                MDbg("MadnessXEngine: no AccountUserService (" + th11 + ")");
            }
            try {
                XposedBridge.hookAllMethods(XposedHelpers.findClass("com.ss.android.ugc.profile.platform.business.header.business.info.business.userinfo.base.ProfileUserAccountNameInfoBaseComponent", classLoader), "ks", new ProfileBadge2(classLoader));
                MDbg("MadnessXEngine: hooked profile name component ks");
            } catch (Throwable th12) {
                MDbg("MadnessXEngine: no ProfileNameInfo ks (" + th12 + ")");
            }
            try {
                Class clsFindClass3 = XposedHelpers.findClass("com.bytedance.retrofit2.SsHttpCall", classLoader);
                XposedBridge.hookAllMethods(clsFindClass3, "execute", new NetBlock(false));
                XposedBridge.hookAllMethods(clsFindClass3, "enqueue", new NetBlock(DEBUG));
                MDbg("MadnessXEngine: hooked SsHttpCall for view-report blocking");
            } catch (Throwable th13) {
                MDbg("MadnessXEngine: no SsHttpCall (" + th13 + ")");
            }
            try {
                Class clsFindClass4 = XposedHelpers.findClass("com.ss.android.ugc.aweme.framework.services.ServiceManager", classLoader);
                GhostServiceGrab ghostServiceGrab = new GhostServiceGrab(classLoader);
                String[] strArr2 = {"getService", "bind"};
                for (int i2 = 0; i2 < 2; i2++) {
                    try {
                        XposedBridge.hookAllMethods(clsFindClass4, strArr2[i2], ghostServiceGrab);
                    } catch (Throwable th14) {
                    }
                }
                MDbg("MadnessXEngine: hooked ServiceManager for ghost-online");
            } catch (Throwable th15) {
                MDbg("MadnessXEngine: no ServiceManager for ghost (" + th15 + ")");
            }
            try {
                XposedHelpers.findAndHookMethod("androidx.fragment.app.Fragment", classLoader, "onResume", new Object[]{new AnimFragment()});
            } catch (Throwable th16) {
                MDbg("MadnessXEngine: no androidx Fragment (" + th16 + ")");
            }
            try {
                XposedHelpers.findAndHookMethod(Activity.class, "onResume", new Object[]{new AnimActivity()});
            } catch (Throwable th17) {
            }
            try {
                XposedHelpers.findAndHookMethod(Dialog.class, "show", new Object[]{new AnimDialog()});
            } catch (Throwable th18) {
            }
            try {
                XposedHelpers.findAndHookMethod("android.app.DownloadManager", classLoader, "enqueue", new Object[]{"android.app.DownloadManager$Request", new DlDiag()});
                MDbg("MadnessXEngine: hooked DownloadManager.enqueue (diag)");
            } catch (Throwable th19) {
                MDbg("MadnessXEngine: no DownloadManager (" + th19 + ")");
            }
        }
    }
}
