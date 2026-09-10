package me.lazy;

import android.R;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.app.AlarmManager;
import android.app.Application;
import android.app.Dialog;
import android.app.PendingIntent;
import android.content.BroadcastReceiver;
import android.content.ComponentName;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.SharedPreferences;
import android.content.pm.PackageManager;
import android.content.res.ColorStateList;
import android.content.res.Configuration;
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
import android.location.LocationManager;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.SystemClock;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import android.util.Base64;
import android.util.DisplayMetrics;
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
import java.lang.ref.WeakReference;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Member;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.lang.reflect.Proxy;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import java.util.WeakHashMap;
import java.util.concurrent.ConcurrentHashMap;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.json.JSONObject;

public class MadnessXEngine implements IXposedHookLoadPackage {
    static final long BATCH_COOLDOWN_MS = 300000;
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
    static volatile String curSecUid;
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
    static final String ALARM_ACTION = "me.lazy.STREAK_FIRE";
    static final String ACT_STATUS_IFACE = "com.ss.android.ugc.aweme.im.activity.status.sdk.api.ActivityStatusService";
    static final String[] PKGS = {"com.zhiliaoapp.musically", "com.ss.android.ugc.trill", "com.ss.android.ugc.aweme"};
    static final String[] VIDEO_CLASSES = {"com.ss.android.ugc.aweme.feed.model.Video", "com.bytedance.ies.ugc.aweme.rich.model.feed.model.Video"};
    static final boolean DEBUG = false;
    static volatile boolean verifyProbed = DEBUG;
    static volatile boolean toastProbed = DEBUG;
    static volatile long lastAdminHit = 0;
    public static final ConcurrentHashMap<String, String[]> STREAKS = new ConcurrentHashMap<>();
    public static final ConcurrentHashMap<String, String[]> USERS = new ConcurrentHashMap<>();
    static volatile ClassLoader APP_CL = null;
    static volatile long lastPersist = 0;
    static volatile long lastBatchMs = 0;
    static volatile boolean tickStarted = DEBUG;
    static volatile boolean alarmReceiverSet = DEBUG;
    static volatile boolean schedulerStarted = DEBUG;
    static volatile Object SEND_MGR = null;
    static volatile Object MSG_OPERATOR = null;
    static volatile Object CONV_STORE = null;
    static volatile Object STREAK_TEMPLATE_OBJ = null;
    static volatile boolean CAPTURE_ARMED = DEBUG;
    static volatile boolean STK_FIELDS_DUMPED = DEBUG;
    static final ConcurrentHashMap<String, long[]> CONV_META = new ConcurrentHashMap<>();
    static final Object STREAK_SENT_LOCK = new Object();
    static volatile boolean deferredDone = DEBUG;
    static volatile int mLog = 0;
    static volatile boolean uidSet = DEBUG;
    static volatile int netCfg = -1;
    static volatile long netCfgAt = 0;
    static final HashSet<String> netLogged = new HashSet<>();
    static volatile boolean ghostHooked = DEBUG;
    static volatile boolean reqStackDumped = DEBUG;
    static volatile int reqFullN = 0;
    static final WeakHashMap<Object, Boolean> animDone = new WeakHashMap<>();
    static final HashSet<String> diagLogged = new HashSet<>();
    static volatile int xlLog = 0;
    static final WeakHashMap<Object, Object> nativeXlateListeners = new WeakHashMap<>();
    static final WeakHashMap<Object, String> nativeXlateDone = new WeakHashMap<>();
    static volatile int dlLog = 0;
    static volatile int nyCfg = -1;
    static final int UI_SANDY = -2961215;
    static int themeColor = UI_SANDY;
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

    class Anon1<Z> extends Object<Map<List<Map<Z, List<Z>>>, Set<Map<Z, Z[]>>>> implements Runnable {
        final  int captured_attempt;
        final  String captured_why;

        Anon1(String str, int i) {
            this.captured_why = str;
            this.captured_attempt = i;
        }

        @Override
        public void run() {
            String strValueOf;
            try {
                MadnessXEngine.loadStreaks();
                MadnessXEngine.loadUsers();
                MadnessXEngine.loadConvMeta();
                strValueOf = MadnessXEngine.streakMaybeSend(this.captured_why);
                MadnessXEngine.scheduleAlarm();
            } catch (Throwable th) {
                strValueOf = String.valueOf(th);
            }
            if (this.captured_attempt < 6) {
                if (strValueOf.contains("send-manager") || strValueOf.contains("classloader") || strValueOf.contains("no streaks") || strValueOf.contains("чат не найден")) {
                    MadnessXEngine.streakWakeTry(this.captured_why, this.captured_attempt + 1);
                }
            }
        }
    }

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

    static final class ActiveModelCapture<Z> extends XC_MethodHook<Map<List<Map<Z, List<Z>>>, Set<Map<Z, Z[]>>>> {
        final ClassLoader cl;

        ActiveModelCapture(ClassLoader classLoader) {
            this.cl = classLoader;
        }

        protected void afterHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) {
            try {
                Object obj = methodHookParam.thisObject;
                if (obj == null) {
                    return;
                }
                XposedHelpers.callStaticMethod(XposedHelpers.findClass("mod.MadnessTikTok", this.cl), "captureActiveStatus", new Object[]{obj});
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

    static final class AlwaysFalseCheck<A, B extends A & Comparable<B>> extends XC_MethodHook {
        AlwaysFalseCheck() {
        }

        protected void beforeHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) {
            if (MadnessXEngine.blockChecksOn()) {
                methodHookParam.setResult(Boolean.FALSE);
            }
        }
    }

    static final class AlwaysNullCheck<A, B extends A & Comparable<B>> extends XC_MethodHook {
        AlwaysNullCheck() {
        }

        protected void beforeHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) {
            if (MadnessXEngine.blockChecksOn()) {
                methodHookParam.setResult((Object) null);
            }
        }
    }

    static final class AnchorAlarm<A, B extends A & Comparable<B>> extends XC_MethodHook {
        AnchorAlarm() {
        }

        protected void afterHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) throws Throwable {
            try {
                if (methodHookParam.args == null || methodHookParam.args.length < 2 || !(methodHookParam.args[1] instanceof Intent) || !"me.lazy.STREAK_FIRE".equals(((Intent) methodHookParam.args[1]).getAction())) {
                    return;
                }
                MadnessXEngine.streakWake("alarm");
            } catch (Throwable th) {
                MadnessXEngine.MDbg("alarm anchor failed: " + th);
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
                        Object objCallMethod = XposedHelpers.callMethod(methodHookParam.thisObject, "getCurrentUser", new Object[0]);
                        if (objCallMethod != null) {
                            Object objCallMethod2 = XposedHelpers.callMethod(objCallMethod, "getNickname", new Object[0]);
                            if (objCallMethod2 != null) {
                                MadnessXEngine.curNick = objCallMethod2.toString();
                            }
                            Object objCallMethod3 = XposedHelpers.callMethod(objCallMethod, "getSecUid", new Object[0]);
                            if (objCallMethod3 != null) {
                                MadnessXEngine.curSecUid = objCallMethod3.toString();
                            }
                        }
                    } catch (Throwable th) {
                    }
                    MadnessXEngine.MDbg("MadnessXEngine: captured current uid " + string + " nick=" + MadnessXEngine.curNick);
                }
            } catch (Throwable th2) {
            }
        }
    }

    static final class CatchUp<Z> extends Object<Map<List<Map<Z, List<Z>>>, Set<Map<Z, Z[]>>>> implements Runnable {
        CatchUp() {
        }

        @Override
        public void run() {
            try {
                MadnessXEngine.streakMaybeSend("startup");
            } catch (Throwable th) {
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
                if (methodHookParam.args == null || methodHookParam.args.length == 0 || !(methodHookParam.args[0] instanceof Integer)) {
                    return;
                }
                int intValue = ((Integer) methodHookParam.args[0]).intValue();
                if (intValue == MadnessXEngine.NY_SANDY || intValue == MadnessXEngine.UI_SANDY) {
                    methodHookParam.args[0] = Integer.valueOf(MadnessXEngine.themeColor);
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
                Object result = methodHookParam.getResult();
                if (result instanceof Integer) {
                    int intValue = ((Integer) result).intValue();
                    if (intValue == MadnessXEngine.NY_SANDY || intValue == MadnessXEngine.UI_SANDY) {
                        methodHookParam.setResult(Integer.valueOf(MadnessXEngine.themeColor));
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

        protected void afterHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) {
            try {
                Object obj = methodHookParam.thisObject;
                if (MadnessXEngine.isCommentContainer(obj)) {
                    MadnessXEngine.cmtOpen = MadnessXEngine.DEBUG;
                    synchronized (MadnessXEngine.cmtBlur) {
                        try {
                            MadnessXEngine.cmtBlur.remove(obj);
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                }
            } catch (Throwable th2) {
            }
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

    static final class ConfigurationRegion extends XC_MethodHook<ConfigurationRegion[][][]> {
        ConfigurationRegion() {
        }

        protected void afterHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) {
            Configuration configuration;
            try {
                if (methodHookParam.method != null && "getConfiguration".equals(methodHookParam.method.getName())) {
                    configuration = (Configuration) methodHookParam.getResult();
                } else if (!(methodHookParam.thisObject instanceof Configuration)) {
                    return;
                } else {
                    configuration = (Configuration) methodHookParam.thisObject;
                }
                MadnessXEngine.applyConfigurationRegion(configuration);
            } catch (Throwable th) {
            }
        }
    }

    static final class ConvStoreGrab<Z> extends XC_MethodHook<Map<List<Map<Z, List<Z>>>, Set<Map<Z, Z[]>>>> {
        ConvStoreGrab() {
        }

        protected void afterHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) {
            try {
                MadnessXEngine.CONV_STORE = methodHookParam.thisObject;
                MadnessXEngine.SLog("CONV_STORE grabbed");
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
                if (methodHookParam.args == null || methodHookParam.args.length == 0 || !(methodHookParam.args[0] instanceof ColorStateList)) {
                    return;
                }
                int defaultColor = ((ColorStateList) methodHookParam.args[0]).getDefaultColor();
                if (defaultColor == MadnessXEngine.NY_SANDY || defaultColor == MadnessXEngine.UI_SANDY) {
                    methodHookParam.args[0] = ColorStateList.valueOf(MadnessXEngine.themeColor);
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
                Object result = methodHookParam.getResult();
                if (result instanceof ColorStateList) {
                    int defaultColor = ((ColorStateList) result).getDefaultColor();
                    if (defaultColor == MadnessXEngine.NY_SANDY || defaultColor == MadnessXEngine.UI_SANDY) {
                        methodHookParam.setResult(ColorStateList.valueOf(MadnessXEngine.themeColor));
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
            try {
                MadnessXEngine.schedulerBootstrap();
            } catch (Throwable th3) {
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
                                if (jOfflineMs2 <= 0 || jOfflineMs2 >= 900000 || j3 <= jOfflineMs2 || j3 >= 960000) {
                                    j = j4;
                                } else {
                                    long j5 = jCurrentTimeMillis - 960000;
                                    if (z2) {
                                        j5 /= 1000;
                                    }
                                    field.setLong(result, j5);
                                    j = j4;
                                    z = true;
                                }
                            }
                        }
                    }
                }
                if (MadnessXEngine.greenLog < 8) {
                    MadnessXEngine.greenLog += 1;
                    MadnessXEngine.MDbg("MadnessXEngine GREENDOT om=" + (jOfflineMs2 / 60000) + "min ageSec=" + j + " aged=" + z);
                }
            } catch (Throwable th2) {
            }
        }
    }

    static final class HandlerGrab<Z> extends XC_MethodHook<Map<List<Map<Z, List<Z>>>, Set<Map<Z, Z[]>>>> {
        HandlerGrab() {
        }

        protected void afterHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) {
            try {
                MadnessXEngine.SEND_MGR = methodHookParam.thisObject;
                MadnessXEngine.SLog("SEND_MGR grabbed");
            } catch (Throwable th) {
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

    static final class HidePrivateDns<A, B extends A & Comparable<B>> extends XC_MethodHook {
        HidePrivateDns() {
        }

        protected void beforeHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) {
            if (MadnessXEngine.blockChecksOn()) {
                methodHookParam.setResult("isPrivateDnsActive".equals(methodHookParam.method.getName()) ? Boolean.FALSE : null);
            }
        }
    }

    static final class HideRootExec<A, B extends A & Comparable<B>> extends XC_MethodHook {
        HideRootExec() {
        }

        protected void beforeHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) {
            if (MadnessXEngine.blockChecksOn() && MadnessXEngine.rootCommand(methodHookParam.args)) {
                methodHookParam.setThrowable(new IOException("command unavailable"));
            }
        }
    }

    static final class HideRootFile<A, B extends A & Comparable<B>> extends XC_MethodHook {
        HideRootFile() {
        }

        protected void beforeHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) {
            if (MadnessXEngine.blockChecksOn() && MadnessXEngine.rootPath(String.valueOf(methodHookParam.thisObject))) {
                methodHookParam.setResult(Boolean.FALSE);
            }
        }
    }

    static final class HideRootPackage extends XC_MethodHook<? extends HideRootPackage> {
        HideRootPackage() {
        }

        protected void beforeHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) {
            if (!MadnessXEngine.blockChecksOn() || methodHookParam.args == null || methodHookParam.args.length <= 0 || !MadnessXEngine.rootPackage(String.valueOf(methodHookParam.args[0]))) {
                return;
            }
            methodHookParam.setThrowable(new PackageManager.NameNotFoundException(String.valueOf(methodHookParam.args[0])));
        }
    }

    static final class HideRootProcess extends XC_MethodHook<? extends HideRootProcess> {
        HideRootProcess() {
        }

        protected void beforeHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) {
            try {
                if (MadnessXEngine.blockChecksOn() && MadnessXEngine.rootCommand(new Object[]{((ProcessBuilder) methodHookParam.thisObject).command().toArray(new String[0])})) {
                    methodHookParam.setThrowable(new IOException("command unavailable"));
                }
            } catch (Throwable th) {
            }
        }
    }

    static final class HideSettingsSignal<A, B extends A & Comparable<B>> extends XC_MethodHook {
        HideSettingsSignal() {
        }

        protected void afterHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) {
            if (!MadnessXEngine.blockChecksOn() || methodHookParam.args == null || methodHookParam.args.length < 2) {
                return;
            }
            String lowerCase = String.valueOf(methodHookParam.args[1]).toLowerCase(Locale.US);
            if (lowerCase.contains("private_dns")) {
                methodHookParam.setResult(lowerCase.endsWith("mode") ? "off" : "");
            }
        }
    }

    static final class HideVpnCapability<T extends HideVpnCapability<T>> extends XC_MethodHook<HideVpnCapability<T>> {
        HideVpnCapability() {
        }

        protected void beforeHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) {
            if (MadnessXEngine.blockChecksOn() && methodHookParam.args != null && methodHookParam.args.length > 0 && (methodHookParam.args[0] instanceof Integer) && ((Integer) methodHookParam.args[0]).intValue() == 15) {
                methodHookParam.setResult(Boolean.TRUE);
            }
        }
    }

    static final class HideVpnInterface<Z> extends XC_MethodHook<Map<List<Map<Z, List<Z>>>, Set<Map<Z, Z[]>>>> {
        HideVpnInterface() {
        }

        protected void afterHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) {
            if (MadnessXEngine.blockChecksOn() && MadnessXEngine.vpnInterface((String) methodHookParam.getResult())) {
                methodHookParam.setResult("wlan0");
            }
        }
    }

    static final class HideVpnNetworkInfo extends XC_MethodHook<? extends HideVpnNetworkInfo> {
        HideVpnNetworkInfo() {
        }

        protected void beforeHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) {
            if (MadnessXEngine.blockChecksOn() && methodHookParam.args != null && methodHookParam.args.length > 0 && (methodHookParam.args[0] instanceof Integer) && ((Integer) methodHookParam.args[0]).intValue() == 17) {
                methodHookParam.setResult((Object) null);
            }
        }
    }

    static final class HideVpnTransport<T extends HideVpnTransport<T>> extends XC_MethodHook<HideVpnTransport<T>> {
        HideVpnTransport() {
        }

        protected void beforeHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) {
            if (MadnessXEngine.blockChecksOn() && methodHookParam.args != null && methodHookParam.args.length > 0 && (methodHookParam.args[0] instanceof Integer) && ((Integer) methodHookParam.args[0]).intValue() == 4) {
                methodHookParam.setResult(Boolean.FALSE);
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

        android.widget.TextView find(android.view.View r13, boolean r14) {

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

    static final class LocNoop<Z> extends XC_MethodHook<Map<List<Map<Z, List<Z>>>, Set<Map<Z, Z[]>>>> {
        LocNoop() {
        }

        protected void beforeHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) {
            try {
                if (MadnessXEngine.blockChecksOn()) {
                    methodHookParam.setResult((Object) null);
                }
            } catch (Throwable th) {
            }
        }
    }

    static final class LocNull extends XC_MethodHook<LocNull[][][]> {
        LocNull() {
        }

        protected void afterHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) {
            try {
                if (MadnessXEngine.blockChecksOn()) {
                    methodHookParam.setResult((Object) null);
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

    static final class MessageOperatorGrab<A, B extends A & Comparable<B>> extends XC_MethodHook {
        MessageOperatorGrab() {
        }

        protected void afterHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) {
            try {
                MadnessXEngine.MSG_OPERATOR = methodHookParam.thisObject;
                MadnessXEngine.SLog("MSG_OPERATOR grabbed");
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
            Window window;
            try {
                if (MadnessXEngine.prefEq("iface_blur", "1")) {
                    Dialog dialog = (Dialog) methodHookParam.thisObject;
                    if (MadnessXEngine.actFromCtx(dialog.getContext()) == null || (window = dialog.getWindow()) == null) {
                        return;
                    }
                    try {
                        window.clearFlags(2);
                    } catch (Throwable th) {
                    }
                    try {
                        window.setDimAmount(0.0f);
                    } catch (Throwable th2) {
                    }
                    try {
                        window.setBackgroundDrawable(new ColorDrawable(1006632960));
                    } catch (Throwable th3) {
                    }
                    View decorView = window.getDecorView();
                    if (decorView != null) {
                        decorView.post(new ScrimClear(decorView));
                        decorView.postDelayed(new ScrimClear(decorView), 150L);
                        decorView.postDelayed(new ScrimClear(decorView), 400L);
                        decorView.postDelayed(new ScrimClear(decorView), 800L);
                    }
                }
            } catch (Throwable th4) {
            }
        }
    }

    static final class NativeReadStatus extends XC_MethodHook<NativeReadStatus[][][]> {
        NativeReadStatus() {
        }

        protected void afterHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) {
            Object obj;
            Object objCallMethod;
            Object objectField;
            boolean z = true;
            try {
                if (!MadnessXEngine.prefEq("read_ticks", "1") || methodHookParam.args == null || methodHookParam.args.length < 2 || (obj = methodHookParam.args[1]) == null) {
                    return;
                }
                ViewGroup viewGroup = null;
                try {
                    objCallMethod = XposedHelpers.callMethod(methodHookParam.thisObject, "LJJJIL", new Object[0]);
                } catch (Throwable th) {
                    objCallMethod = null;
                }
                if (objCallMethod instanceof View) {
                    View view = (View) objCallMethod;
                    try {
                        objectField = XposedHelpers.getObjectField(obj, "LIZ");
                    } catch (Throwable th2) {
                        objectField = null;
                    }
                    if (!(objectField instanceof Boolean) || !((Boolean) objectField).booleanValue()) {
                        z = MadnessXEngine.DEBUG;
                    }
                    if (view instanceof ViewGroup) {
                        viewGroup = (ViewGroup) view;
                    } else if (view.getParent() instanceof ViewGroup) {
                        viewGroup = (ViewGroup) view.getParent();
                    }
                    if (viewGroup == null) {
                        return;
                    }
                    TextView textView = (TextView) viewGroup.findViewWithTag("mds_native_unread_tick");
                    if (z) {
                        if (textView != null) {
                            textView.setVisibility(8);
                            return;
                        }
                        return;
                    }
                    view.setVisibility(0);
                    if (textView == null) {
                        textView = new TextView(viewGroup.getContext());
                        textView.setTag("mds_native_unread_tick");
                        textView.setText("✓");
                        textView.setTextSize(2, 12.0f);
                        textView.setTextColor(-2003199591);
                        try {
                            textView.setIncludeFontPadding(MadnessXEngine.DEBUG);
                        } catch (Throwable th3) {
                        }
                        try {
                            textView.setGravity(21);
                        } catch (Throwable th4) {
                        }
                        viewGroup.addView(textView, new ViewGroup.LayoutParams(-2, -2));
                    }
                    textView.setVisibility(0);
                }
            } catch (Throwable th5) {
            }
        }
    }

    static final class NativeTranslateListener<Z> extends XC_MethodHook<Map<List<Map<Z, List<Z>>>, Set<Map<Z, Z[]>>>> {
        NativeTranslateListener() {
        }

        protected void afterHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) {
            Object obj;
            try {
                if (!MadnessXEngine.prefBool("comment_translate") || methodHookParam.args == null || methodHookParam.args.length == 0 || (obj = methodHookParam.args[0]) == null) {
                    return;
                }
                synchronized (MadnessXEngine.nativeXlateListeners) {
                    try {
                        MadnessXEngine.nativeXlateListeners.put(methodHookParam.thisObject, obj);
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            } catch (Throwable th2) {
            }
        }
    }

    static final class NativeTranslateRun implements Runnable {
        final Object listener;
        final Object owner;
        final String token;

        NativeTranslateRun(Object obj, Object obj2, String str) {
            this.owner = obj;
            this.listener = obj2;
            this.token = str;
        }

        @Override
        public void run() {
            try {
                if (MadnessXEngine.prefBool("comment_translate")) {
                    Object obj = this.owner;
                    if (!(obj instanceof View) || ((View) obj).isShown()) {
                        synchronized (MadnessXEngine.nativeXlateListeners) {
                            Object obj2 = MadnessXEngine.nativeXlateListeners.get(this.owner);
                            if (obj2 == null || obj2 == this.listener) {
                                synchronized (MadnessXEngine.nativeXlateDone) {
                                    if (this.token.equals(MadnessXEngine.nativeXlateDone.get(this.owner))) {
                                        return;
                                    }
                                    MadnessXEngine.nativeXlateDone.put(this.owner, this.token);
                                    XposedHelpers.callMethod(this.listener, "LIZ", new Object[]{Boolean.TRUE});
                                }
                            }
                        }
                    }
                }
            } catch (Throwable th) {
            }
        }
    }

    static final class NativeTranslateState<T extends NativeTranslateState<T>> extends XC_MethodHook<NativeTranslateState<T>> {
        NativeTranslateState() {
        }

        protected void afterHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) {
            Object objectField;
            boolean zEquals = true;
            try {
                if (MadnessXEngine.prefBool("comment_translate") && methodHookParam.args != null && methodHookParam.args.length != 0 && methodHookParam.args[0] != null) {
                    Object obj = methodHookParam.args[0];
                    String name = obj.getClass().getName();
                    if (name.endsWith(".0la6")) {
                        try {
                            zEquals = Boolean.TRUE.equals(XposedHelpers.getObjectField(obj, "LIZIZ"));
                        } catch (Throwable th) {
                            zEquals = MadnessXEngine.DEBUG;
                        }
                    } else if (name.endsWith(".0la9")) {
                        try {
                            zEquals = Boolean.TRUE.equals(XposedHelpers.getObjectField(methodHookParam.thisObject, "LLLFF"));
                        } catch (Throwable th2) {
                        }
                    } else {
                        zEquals = MadnessXEngine.DEBUG;
                    }
                    if (zEquals) {
                        synchronized (MadnessXEngine.nativeXlateListeners) {
                            objectField = MadnessXEngine.nativeXlateListeners.get(methodHookParam.thisObject);
                        }
                        if (objectField == null) {
                            try {
                                objectField = XposedHelpers.getObjectField(methodHookParam.thisObject, "LLJZIJLIL");
                            } catch (Throwable th3) {
                            }
                        }
                        if (objectField == null) {
                            return;
                        }
                        String strValueOf = String.valueOf(System.identityHashCode(objectField));
                        try {
                            Object objCallMethod = XposedHelpers.callMethod(XposedHelpers.getObjectField(methodHookParam.thisObject, "LLLF"), "getCid", new Object[0]);
                            if (objCallMethod != null) {
                                strValueOf = objCallMethod.toString();
                            }
                        } catch (Throwable th4) {
                        }
                        synchronized (MadnessXEngine.nativeXlateDone) {
                            if (strValueOf.equals(MadnessXEngine.nativeXlateDone.get(methodHookParam.thisObject))) {
                                return;
                            }
                            if (methodHookParam.thisObject instanceof View) {
                                ((View) methodHookParam.thisObject).postDelayed(new NativeTranslateRun(methodHookParam.thisObject, objectField, strValueOf), 120L);
                            } else {
                                new NativeTranslateRun(methodHookParam.thisObject, objectField, strValueOf).run();
                            }
                        }
                    }
                }
            } catch (Throwable th5) {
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

    static final class NotDetectedCheck<T extends NotDetectedCheck<T>> extends XC_MethodHook<NotDetectedCheck<T>> {
        NotDetectedCheck() {
        }

        protected void beforeHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) {
            if (MadnessXEngine.blockChecksOn()) {
                methodHookParam.setResult("not_detected");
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

    static final class ReqLog<T extends ReqLog<T>> extends XC_MethodHook<ReqLog<T>> {
        ReqLog() {
        }

        protected void afterHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) {
            String str;
            Object objectField;
            Object objectField2;
            Object objectField3;
            Object objectField4;
            Object objectField5;
            Object objectField6;
            try {
                Object obj = methodHookParam.thisObject;
                try {
                    Object objectField7 = XposedHelpers.getObjectField(obj, "message_type");
                    if (objectField7 != null && String.valueOf(objectField7).equals("1805") && MadnessXEngine.reqFullN < 12) {
                        MadnessXEngine.reqFullN++;
                        MadnessXEngine.dumpFieldsSL("REQ-FULL#" + MadnessXEngine.reqFullN, obj);
                    }
                } catch (Throwable th) {
                }
                try {
                } catch (Throwable th2) {
                }
                Object objectField8 = null;
                try {
                    str = (String) XposedHelpers.getObjectField(obj, "conversation_id");
                } catch (Throwable th3) {
                    str = null;
                }
                try {
                    objectField = XposedHelpers.getObjectField(obj, "message_type");
                } catch (Throwable th4) {
                    objectField = null;
                }
                try {
                    objectField2 = XposedHelpers.getObjectField(obj, "content_pb");
                } catch (Throwable th5) {
                    objectField2 = null;
                }
                try {
                    objectField3 = XposedHelpers.getObjectField(obj, "ticket");
                } catch (Throwable th6) {
                    objectField3 = null;
                }
                try {
                    objectField4 = XposedHelpers.getObjectField(obj, "client_message_id");
                } catch (Throwable th7) {
                    objectField4 = null;
                }
                try {
                    objectField5 = XposedHelpers.getObjectField(obj, "ext");
                } catch (Throwable th8) {
                    objectField5 = null;
                }
                try {
                    objectField6 = XposedHelpers.getObjectField(obj, "conversation_short_id");
                } catch (Throwable th9) {
                    objectField6 = null;
                }
                try {
                    objectField8 = XposedHelpers.getObjectField(obj, "conversation_type");
                } catch (Throwable th10) {
                }
                MadnessXEngine.SLog("REQ " + obj.getClass().getSimpleName() + " mt=" + objectField + " conv=" + str + " shortId=" + objectField6 + " type=" + objectField8 + " ticket=" + objectField3 + " cmid=" + objectField4 + " ext=" + objectField5 + " pb=" + (MadnessXEngine.b64(objectField2) == null ? "null" : "len" + MadnessXEngine.b64(objectField2).length()));
                if (MadnessXEngine.reqStackDumped) {
                    return;
                }
                MadnessXEngine.reqStackDumped = true;
                StackTraceElement[] stackTrace = new Throwable().getStackTrace();
                MadnessXEngine.SLog("REQ stack (find the real send method):");
                for (int i = 0; i < stackTrace.length && i < 22; i++) {
                    MadnessXEngine.SLog("  at " + stackTrace[i]);
                }
            } catch (Throwable th11) {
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

    static final class SanitizeReport extends XC_MethodHook<? extends SanitizeReport> {
        SanitizeReport() {
        }

        protected void afterHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) {
            if (MadnessXEngine.blockChecksOn()) {
                try {
                    MadnessXEngine.sanitizeReport(methodHookParam.getResult(), 0);
                } catch (Throwable th) {
                }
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
            MadnessXEngine.MDbg("MadnessXEngine SAVECLICK video=" + this.video + " target=" + (this.target != null ? true : MadnessXEngine.DEBUG));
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

    static final class SendCbHandler<Z> extends Object<Map<List<Map<Z, List<Z>>>, Set<Map<Z, Z[]>>>> implements InvocationHandler {
        final String convId;
        final boolean trackDaily;

        SendCbHandler(String str, boolean z) {
            this.convId = str;
            this.trackDaily = z;
        }

        @Override
        public Object invoke(Object obj, Method method, Object[] objArr) {
            Object obj2;
            String str;
            boolean z = MadnessXEngine.DEBUG;
            String name = method.getName();
            if ("hashCode".equals(name)) {
                return Integer.valueOf(System.identityHashCode(obj));
            }
            if ("equals".equals(name)) {
                if (obj == (objArr != null ? objArr[0] : null)) {
                    z = true;
                }
                return Boolean.valueOf(z);
            }
            if ("toString".equals(name)) {
                return "MadnessSendCb";
            }
            if (objArr != null) {
                try {
                    if (objArr.length > 0) {
                        obj2 = objArr[0];
                    } else {
                        obj2 = null;
                    }
                    if ("onSuccess".equals(name)) {
                        MadnessXEngine.SLog("SEND-CB onSuccess: " + obj2);
                        if (this.trackDaily && (str = this.convId) != null) {
                            MadnessXEngine.markStreakSent(str);
                        }
                    } else {
                        MadnessXEngine.SLog("SEND-CB " + name + " (error?): " + obj2);
                    }
                } catch (Throwable th) {
                }
            } else {
                obj2 = null;
                if ("onSuccess".equals(name)) {
                    MadnessXEngine.SLog("SEND-CB onSuccess: " + obj2);
                    if (this.trackDaily) {
                        MadnessXEngine.markStreakSent(str);
                    }
                } else {
                    MadnessXEngine.SLog("SEND-CB " + name + " (error?): " + obj2);
                }
            }
            return null;
        }
    }

    static final class SendCheckLog<Z> extends XC_MethodHook<Map<List<Map<Z, List<Z>>>, Set<Map<Z, Z[]>>>> {
        SendCheckLog() {
        }

        protected void beforeHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) {
            String str;
            try {
                if (methodHookParam.args != null && methodHookParam.args.length >= 3) {
                    String strValueOf = String.valueOf(methodHookParam.args[1]);
                    if (strValueOf != null && strValueOf.startsWith("s:send_response")) {
                        str = "SEND-CHECK " + strValueOf + " = " + methodHookParam.args[2];
                    } else if (!"s:log_id".equals(strValueOf)) {
                        return;
                    } else {
                        str = "SEND-CHECK log_id = " + methodHookParam.args[2];
                    }
                    MadnessXEngine.SLog(str);
                }
            } catch (Throwable th) {
            }
        }
    }

    static final class SendLog<Z> extends XC_MethodHook<Map<List<Map<Z, List<Z>>>, Set<Map<Z, Z[]>>>> {
        SendLog() {
        }

        protected void afterHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) {
            String str;
            int intValue;
            String str2;
            Object objCallMethod;
            long jLongValue;
            long jLongValue2;
            try {
                MadnessXEngine.SEND_MGR = methodHookParam.thisObject;
                String str3 = null;
                Object obj = (methodHookParam.args == null || methodHookParam.args.length <= 0) ? null : methodHookParam.args[0];
                if (obj == null) {
                    return;
                }
                try {
                    str = (String) XposedHelpers.callMethod(obj, "getContent", new Object[0]);
                } catch (Throwable th) {
                    str = null;
                }
                try {
                    intValue = ((Integer) XposedHelpers.callMethod(obj, "getMsgType", new Object[0])).intValue();
                } catch (Throwable th2) {
                    intValue = -1;
                }
                try {
                    str2 = (String) XposedHelpers.callMethod(obj, "getConversationId", new Object[0]);
                } catch (Throwable th3) {
                    str2 = null;
                }
                try {
                    objCallMethod = XposedHelpers.callMethod(obj, "getContentPB", new Object[0]);
                } catch (Throwable th4) {
                    objCallMethod = null;
                }
                String strB64 = MadnessXEngine.b64(objCallMethod);
                long jLongValue3 = -1;
                try {
                    jLongValue = ((Long) XposedHelpers.callMethod(obj, "getSender", new Object[0])).longValue();
                } catch (Throwable th5) {
                    jLongValue = -1;
                }
                str3 = (String) XposedHelpers.callMethod(obj, "getSecSender", new Object[0]);
                try {
                    jLongValue2 = ((Long) XposedHelpers.callMethod(obj, "getConversationShortId", new Object[0])).longValue();
                } catch (Throwable th6) {
                    jLongValue2 = -1;
                }
                try {
                    jLongValue3 = ((Long) XposedHelpers.callMethod(obj, "getMsgId", new Object[0])).longValue();
                } catch (Throwable th7) {
                }
                MadnessXEngine.SLog("SEND msgType=" + intValue + " convId=" + str2 + " sender=" + jLongValue + " secSender=" + str3 + " shortId=" + jLongValue2 + " msgId=" + jLongValue3 + " content=" + str + " content_pb=" + (strB64 == null ? "null" : "len" + strB64.length()));
                if (intValue != 1805 || strB64 == null || strB64.length() <= 0) {
                    return;
                }
                MadnessXEngine.SLog("PB-B64 conv=" + str2 + " len=" + strB64.length() + " b64=" + strB64);
            } catch (Throwable th8) {
            }
        }

        protected void beforeHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) {
            String str;
            String str2;
            String str3;
            int intValue;
            Object objCallMethod;
            Object objCallMethod2;
            String strValueOf;
            String strValueOf2;
            String str4;
            String str5;
            String strMapJson;
            String strMapJson2;
            String strUrlFromBytes;
            boolean z = MadnessXEngine.DEBUG;
            try {
                Object obj = (methodHookParam.args == null || methodHookParam.args.length <= 0) ? null : methodHookParam.args[0];
                if (obj != null) {
                    try {
                        str = (String) XposedHelpers.callMethod(obj, "getContent", new Object[0]);
                    } catch (Throwable th) {
                        str = null;
                    }
                    if (str != null && str.contains("\"text\":\"!s")) {
                        try {
                            str2 = (String) XposedHelpers.callMethod(obj, "getConversationId", new Object[0]);
                        } catch (Throwable th2) {
                            str2 = null;
                        }
                        MadnessXEngine.handleCmd(str, str2);
                        methodHookParam.setResult((Object) null);
                        return;
                    }
                }
                if (MadnessXEngine.CAPTURE_ARMED && obj != null) {
                    try {
                        str3 = (String) XposedHelpers.callMethod(obj, "getContent", new Object[0]);
                    } catch (Throwable th3) {
                        str3 = null;
                    }
                    try {
                        intValue = ((Integer) XposedHelpers.callMethod(obj, "getMsgType", new Object[0])).intValue();
                    } catch (Throwable th4) {
                        intValue = -1;
                    }
                    try {
                        objCallMethod = XposedHelpers.callMethod(obj, "getContentPB", new Object[0]);
                    } catch (Throwable th5) {
                        objCallMethod = null;
                    }
                    if (str3 == null || !str3.contains("\"text\":\"!s")) {
                        String strB64 = MadnessXEngine.b64(objCallMethod);
                        if ((str3 != null && str3.length() != 0) || (strB64 != null && strB64.length() != 0)) {
                            SharedPreferences sharedPreferencesSp = MadnessXEngine.sp();
                            if (sharedPreferencesSp != null) {
                                try {
                                    objCallMethod2 = XposedHelpers.callMethod(obj, "getLocalCache", new Object[]{2004});
                                } catch (Throwable th6) {
                                    objCallMethod2 = null;
                                }
                                try {
                                    Object objCallMethod3 = XposedHelpers.callMethod(obj, "getScene", new Object[0]);
                                    strValueOf = objCallMethod3 != null ? String.valueOf(objCallMethod3) : "";
                                } catch (Throwable th7) {
                                    strValueOf = "";
                                }
                                try {
                                    Object objCallMethod4 = XposedHelpers.callMethod(obj, "getSource", new Object[0]);
                                    strValueOf2 = objCallMethod4 != null ? String.valueOf(objCallMethod4) : "";
                                } catch (Throwable th8) {
                                    strValueOf2 = "";
                                }
                                try {
                                    String strB65 = MadnessXEngine.b64(XposedHelpers.callMethod(obj, "getTransientExt", new Object[0]));
                                    if (strB65 == null) {
                                        strB65 = "";
                                    }
                                    str4 = strB65;
                                } catch (Throwable th9) {
                                    str4 = "";
                                }
                                try {
                                    String strB66 = MadnessXEngine.b64(XposedHelpers.callMethod(obj, "getPersistentExtra", new Object[0]));
                                    if (strB66 == null) {
                                        strB66 = "";
                                    }
                                    str5 = strB66;
                                } catch (Throwable th10) {
                                    str5 = "";
                                }
                                try {
                                    strMapJson = MadnessXEngine.mapJson(XposedHelpers.callMethod(obj, "getExt", new Object[0]));
                                } catch (Throwable th11) {
                                    strMapJson = "";
                                }
                                try {
                                    strMapJson2 = MadnessXEngine.mapJson(XposedHelpers.callMethod(obj, "getLocalExt", new Object[0]));
                                } catch (Throwable th12) {
                                    strMapJson2 = "";
                                }
                                MadnessXEngine.STREAK_TEMPLATE_OBJ = objCallMethod2;
                                if (objCallMethod != null) {
                                    try {
                                        strUrlFromBytes = MadnessXEngine.urlFromBytes((byte[]) XposedHelpers.callMethod(objCallMethod, "toByteArray", new Object[0]));
                                    } catch (Throwable th13) {
                                        strUrlFromBytes = "";
                                    }
                                } else {
                                    strUrlFromBytes = "";
                                }
                                SharedPreferences.Editor editorEdit = sharedPreferencesSp.edit();
                                if (str3 == null) {
                                    str3 = "";
                                }
                                SharedPreferences.Editor editorPutString = editorEdit.putString("streak_tpl_content", str3).putString("streak_tpl_pb", strB64 == null ? "" : strB64).putString("streak_tpl_type", String.valueOf(intValue)).putString("streak_tpl_scene", strValueOf).putString("streak_tpl_source", strValueOf2).putString("streak_tpl_transient", str4).putString("streak_tpl_persistent", str5).putString("streak_tpl_ext", strMapJson).putString("streak_tpl_local_ext", strMapJson2).putString("streak_tpl_class", objCallMethod2 == null ? "" : objCallMethod2.getClass().getName()).putString("streak_tpl_parcel", MadnessXEngine.parcel64(objCallMethod2));
                                if (strUrlFromBytes == null) {
                                    strUrlFromBytes = "";
                                }
                                editorPutString.putString("streak_custom_url", strUrlFromBytes).apply();
                            }
                            MadnessXEngine.CAPTURE_ARMED = MadnessXEngine.DEBUG;
                            MadnessXEngine.toast("Стикер выбран ✓ (ничего не отправлено)");
                            StringBuilder sbAppend = new StringBuilder().append("CAPTURE (no-send) type=").append(intValue).append(" pb=");
                            if (strB64 != null) {
                                z = true;
                            }
                            MadnessXEngine.SLog(sbAppend.append(z).toString());
                            methodHookParam.setResult((Object) null);
                        }
                    }
                }
            } catch (Throwable th14) {
            }
        }
    }

    static final class SendRespLog extends XC_MethodHook<? extends SendRespLog> {
        SendRespLog() {
        }

        protected void afterHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) {
            boolean z = MadnessXEngine.DEBUG;
            try {
                Object obj = methodHookParam.thisObject;
                StringBuilder sbAppend = new StringBuilder().append("SEND-RESP status=").append(XposedHelpers.getObjectField(obj, "status")).append(" check_code=").append(XposedHelpers.getObjectField(obj, "check_code")).append(" check_message=").append(XposedHelpers.getObjectField(obj, "check_message")).append(" filter_reason=").append(XposedHelpers.getObjectField(obj, "filter_reason")).append(" filtered_content=").append(XposedHelpers.getObjectField(obj, "filtered_content")).append(" extra_info=").append(XposedHelpers.getObjectField(obj, "extra_info")).append(" serverMsgId=").append(XposedHelpers.getObjectField(obj, "server_message_id")).append(" clientMsgId=").append(XposedHelpers.getObjectField(obj, "client_message_id")).append(" newTicket=");
                if (XposedHelpers.getObjectField(obj, "new_ticket") != null) {
                    z = true;
                }
                MadnessXEngine.SLog(sbAppend.append(z).toString());
            } catch (Throwable th) {
            }
        }
    }

    static final class ServiceStateRegion extends XC_MethodHook<? extends ServiceStateRegion> {
        ServiceStateRegion() {
        }

        protected void afterHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) {
            try {
                methodHookParam.setResult("getOperatorNumeric".equals(methodHookParam.method == null ? "" : methodHookParam.method.getName()) ? MadnessXEngine.regionPref("net_op", "722310") : MadnessXEngine.regionPref("net_op_name", "Claro AR"));
            } catch (Throwable th) {
            }
        }
    }

    static final class SidebarFragRes<T extends SidebarFragRes<T>> extends XC_MethodHook<SidebarFragRes<T>> {
        SidebarFragRes() {
        }

        protected void afterHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) {
            Object objCallMethod;
            try {
                Object obj = methodHookParam.thisObject;
                String lowerCase = obj.getClass().getName().toLowerCase();
                if (lowerCase.contains("sidebar") || lowerCase.contains("pagemenu")) {
                    if (methodHookParam.args == null) {
                        objCallMethod = null;
                        break;
                    }
                    int length = methodHookParam.args.length - 1;
                    while (true) {
                        if (length < 0) {
                            objCallMethod = null;
                            break;
                        } else {
                            if (methodHookParam.args[length] instanceof View) {
                                objCallMethod = methodHookParam.args[length];
                                break;
                            }
                            length--;
                        }
                    }
                    if (objCallMethod == null) {
                        objCallMethod = XposedHelpers.callMethod(obj, "getView", new Object[0]);
                    }
                    if (objCallMethod == null || MadnessXEngine.mtkClass == null) {
                        return;
                    }
                    XposedHelpers.callStaticMethod(MadnessXEngine.mtkClass, "onSidebarView", new Object[]{objCallMethod});
                }
            } catch (Throwable th) {
            }
        }
    }

    static final class SimStateSpoof<A, B extends A & Comparable<B>> extends XC_MethodHook {
        SimStateSpoof() {
        }

        protected void afterHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) {
            try {
                Object result = methodHookParam.getResult();
                int intValue = result instanceof Integer ? ((Integer) result).intValue() : 0;
                if (intValue == 0 || intValue == 1) {
                    methodHookParam.setResult(5);
                }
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

    static final class StopLocation extends XC_MethodHook<? extends StopLocation> {
        StopLocation() {
        }

        protected void beforeHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) {
            if (MadnessXEngine.blockChecksOn()) {
                methodHookParam.setResult((Object) null);
            }
        }
    }

    static final class StreakAlarm<T extends StreakAlarm<T>> extends BroadcastReceiver<StreakAlarm<T>> {
        StreakAlarm() {
        }

        @Override
        public void onReceive(Context context, Intent intent) {
            MadnessXEngine.streakMaybeSend("alarm");
            MadnessXEngine.scheduleAlarm();
        }
    }

    static final class StreakGrab extends XC_MethodHook<StreakGrab[][][]> {
        StreakGrab() {
        }

        protected void afterHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) {
            try {
                Object obj = (methodHookParam.args == null || methodHookParam.args.length <= 0) ? null : methodHookParam.args[0];
                if (obj instanceof List) {
                    List list = (List) obj;
                    MadnessXEngine.SLog("streak list received: size=" + list.size());
                    for (Object obj2 : list) {
                        MadnessXEngine.streakPush(obj2);
                        String[] strArrStreakRow = MadnessXEngine.streakRow(obj2);
                        if (strArrStreakRow != null) {
                            MadnessXEngine.SLog("  streak convId=" + strArrStreakRow[0] + " days=" + strArrStreakRow[1] + " endAt=" + strArrStreakRow[2] + " uid=" + strArrStreakRow[3]);
                        }
                    }
                } else if (obj != null) {
                    MadnessXEngine.streakPush(obj);
                    String[] strArrStreakRow2 = MadnessXEngine.streakRow(obj);
                    if (strArrStreakRow2 != null) {
                        MadnessXEngine.SLog("streak update convId=" + strArrStreakRow2[0] + " days=" + strArrStreakRow2[1] + " endAt=" + strArrStreakRow2[2] + " uid=" + strArrStreakRow2[3]);
                    }
                }
                try {
                    MadnessXEngine.saveStreaks();
                } catch (Throwable th) {
                }
                MadnessXEngine.persistSoon();
            } catch (Throwable th2) {
            }
        }
    }

    static final class StreakTick implements Runnable {
        StreakTick() {
        }

        @Override
        public void run() {
            try {
                MadnessXEngine.streakMaybeSend("tick");
            } catch (Throwable th) {
            }
            try {
                new Handler(Looper.getMainLooper()).postDelayed(this, 60000L);
            } catch (Throwable th2) {
            }
        }
    }

    static final class SubscriptionRegion<T extends SubscriptionRegion<T>> extends XC_MethodHook<SubscriptionRegion<T>> {
        SubscriptionRegion() {
        }

        protected void afterHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) {
            Object objValueOf;
            try {
                String name = methodHookParam.method == null ? "" : methodHookParam.method.getName();
                String strRegionPref = MadnessXEngine.regionPref("sim_op", "722310");
                String strSubstring = strRegionPref.length() >= 3 ? strRegionPref.substring(0, 3) : "722";
                String strSubstring2 = strRegionPref.length() > 3 ? strRegionPref.substring(3) : "310";
                if ("getCountryIso".equals(name)) {
                    objValueOf = MadnessXEngine.regionPref("sim_country", "ar");
                } else if ("getCarrierName".equals(name)) {
                    objValueOf = MadnessXEngine.regionPref("sim_op_name", "Claro AR");
                } else if ("getMccString".equals(name)) {
                    objValueOf = strSubstring;
                } else if ("getMncString".equals(name)) {
                    methodHookParam.setResult(strSubstring2);
                    return;
                } else if ("getMcc".equals(name)) {
                    objValueOf = Integer.valueOf(Integer.parseInt(strSubstring));
                } else if (!"getMnc".equals(name)) {
                    return;
                } else {
                    objValueOf = Integer.valueOf(Integer.parseInt(strSubstring2));
                }
                methodHookParam.setResult(objValueOf);
            } catch (Throwable th) {
            }
        }
    }

    static final class SystemPropRegion<T extends SystemPropRegion<T>> extends XC_MethodHook<SystemPropRegion<T>> {
        SystemPropRegion() {
        }

        protected void afterHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) {
            String str;
            try {
                if (methodHookParam.args != null && methodHookParam.args.length != 0 && (methodHookParam.args[0] instanceof String)) {
                    String str2 = (String) methodHookParam.args[0];
                    String lowerCase = str2.toLowerCase(Locale.US);
                    if (MadnessXEngine.blockChecksOn()) {
                        if (!lowerCase.startsWith("net.dns") && !lowerCase.contains("private_dns")) {
                            if (lowerCase.equals("ro.debuggable")) {
                                methodHookParam.setResult("0");
                                return;
                            }
                            if (lowerCase.equals("ro.secure")) {
                                methodHookParam.setResult("1");
                                return;
                            }
                            if (lowerCase.equals("ro.build.tags")) {
                                methodHookParam.setResult("release-keys");
                                return;
                            } else if (lowerCase.equals("ro.boot.flash.locked")) {
                                methodHookParam.setResult("1");
                                return;
                            } else if (lowerCase.equals("ro.boot.verifiedbootstate")) {
                                methodHookParam.setResult("green");
                                return;
                            }
                        }
                        methodHookParam.setResult("");
                        return;
                    }
                    String strSystemRegionKey = MadnessXEngine.systemRegionKey(str2);
                    if (strSystemRegionKey == null) {
                        return;
                    }
                    if (strSystemRegionKey.contains("country")) {
                        str = "ar";
                    } else {
                        str = strSystemRegionKey.contains("name") ? "Claro AR" : "722310";
                    }
                    methodHookParam.setResult(MadnessXEngine.regionPref(strSystemRegionKey, str));
                }
            } catch (Throwable th) {
            }
        }
    }

    static final class TaskSendCbHandler implements InvocationHandler {
        final String convId;
        final boolean trackDaily;

        TaskSendCbHandler(String str, boolean z) {
            this.convId = str;
            this.trackDaily = z;
        }

        @Override
        public Object invoke(Object obj, Method method, Object[] objArr) {
            List list;
            Map map;
            boolean z = MadnessXEngine.DEBUG;
            boolean z2 = true;
            String name = method.getName();
            if ("hashCode".equals(name)) {
                return Integer.valueOf(System.identityHashCode(obj));
            }
            Object obj2 = null;
            if ("equals".equals(name)) {
                if (objArr != null && objArr.length > 0) {
                    obj2 = objArr[0];
                }
                if (obj == obj2) {
                    z = true;
                }
                return Boolean.valueOf(z);
            }
            if ("toString".equals(name)) {
                return "MadnessNativeTaskCb(" + this.convId + ")";
            }
            try {
                if ("LIZIZ".equals(name)) {
                    if (objArr == null || objArr.length <= 1) {
                        list = null;
                    } else {
                        Object obj3 = objArr[1];
                        if (obj3 instanceof List) {
                            list = (List) obj3;
                        } else {
                            list = null;
                        }
                    }
                    if (objArr == null || objArr.length <= 2) {
                        map = null;
                    } else {
                        Object obj4 = objArr[2];
                        if (obj4 instanceof Map) {
                            map = (Map) obj4;
                        } else {
                            map = null;
                        }
                    }
                    if (list == null || list.isEmpty() || (map != null && !map.isEmpty())) {
                        z2 = MadnessXEngine.DEBUG;
                    }
                    MadnessXEngine.SLog("TASK-CB complete convId=" + this.convId + " success=" + z2 + " ok=" + (list == null ? 0 : list.size()) + " bad=" + (map == null ? 0 : map.size()));
                    if (z2 && this.trackDaily) {
                        MadnessXEngine.markStreakSent(this.convId);
                    }
                } else if ("LIZ".equals(name)) {
                    MadnessXEngine.SLog("TASK-CB error convId=" + this.convId + " err=" + ((objArr == null || objArr.length <= 2) ? null : objArr[2]));
                }
            } catch (Throwable th) {
            }
            return null;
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
                methodHookParam.setResult(MadnessXEngine.regionPref(this.key, this.def));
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

    static final class ToastRun<Z> extends Object<Map<List<Map<Z, List<Z>>>, Set<Map<Z, Z[]>>>> implements Runnable {
        final Context c;
        final String m;

        ToastRun(Context context, String str) {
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

    static final class UserGrab<Z> extends XC_MethodHook<Map<List<Map<Z, List<Z>>>, Set<Map<Z, Z[]>>>> {
        UserGrab() {
        }

        protected void afterHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) {
            String strValueOf;
            try {
                Object obj = methodHookParam.thisObject;
                if (obj == null) {
                    return;
                }
                String strValueOf2 = null;
                try {
                    strValueOf = String.valueOf(XposedHelpers.callMethod(obj, "getUid", new Object[0]));
                } catch (Throwable th) {
                    strValueOf = null;
                }
                if (strValueOf == null || strValueOf.length() == 0 || "0".equals(strValueOf) || "null".equals(strValueOf)) {
                    return;
                }
                try {
                    Object result = methodHookParam.getResult();
                    if (result != null) {
                        strValueOf2 = String.valueOf(result);
                    }
                } catch (Throwable th2) {
                }
                if (strValueOf2 == null || strValueOf2.length() == 0) {
                    try {
                        strValueOf2 = (String) XposedHelpers.callMethod(obj, "getNickName", new Object[0]);
                    } catch (Throwable th3) {
                    }
                }
                String strAvatarUrl = MadnessXEngine.avatarUrl(obj);
                if ((strValueOf2 == null || strValueOf2.length() <= 0) && (strAvatarUrl == null || strAvatarUrl.length() <= 0)) {
                    return;
                }
                ConcurrentHashMap<String, String[]> concurrentHashMap = MadnessXEngine.USERS;
                String[] strArr = new String[2];
                if (strValueOf2 == null) {
                    strValueOf2 = "";
                }
                strArr[0] = strValueOf2;
                if (strAvatarUrl == null) {
                    strAvatarUrl = "";
                }
                strArr[1] = strAvatarUrl;
                concurrentHashMap.put(strValueOf, strArr);
                MadnessXEngine.persistSoon();
            } catch (Throwable th4) {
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
            try {
                if (MadnessXEngine.prefBool("comment_translate") && methodHookParam.args != null && methodHookParam.args.length != 0 && methodHookParam.args[0] != null) {
                    Object objectField = XposedHelpers.getObjectField(methodHookParam.args[0], "claCombineSettings");
                    if (objectField == null) {
                        try {
                            XposedHelpers.setObjectField(methodHookParam.args[0], "claCombineSettings", XposedHelpers.newInstance(XposedHelpers.findClass("com.ss.android.ugc.aweme.setting.serverpush.model.ClaCombineSettings", MadnessXEngine.appCl()), new Class[]{Integer.class, Integer.class, Integer.class, Integer.class, Integer.class, Integer.class, Integer.class}, new Object[]{1, 1, 1, 1, 1, 1, 1}));
                        } catch (Throwable th) {
                        }
                    } else {
                        XposedHelpers.setObjectField(objectField, "enableCommentAutoTranslation", 1);
                        XposedHelpers.setObjectField(objectField, "enableMasterTranslation", 1);
                    }
                }
            } catch (Throwable th2) {
            }
        }
    }

    static final class ZeroLocation extends XC_MethodHook<? extends ZeroLocation> {
        ZeroLocation() {
        }

        protected void beforeHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) {
            if (MadnessXEngine.blockChecksOn()) {
                methodHookParam.setResult(Double.valueOf(0.0d));
            }
        }
    }

    static void MDbg(String str) {
    }

    static void MLog(String str) {
    }

    static void SLog(String str) {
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

    static void addStkItem(Object obj, ArrayList<String[]> arrayList, HashSet<String> hashSet) {
        String strRfStr;
        Object objRfObj;
        try {
            Object objRfObj2 = rfObj(obj, "stickerBase");
            if (objRfObj2 != null && (strRfStr = rfStr(objRfObj2, "id")) != null && strRfStr.length() != 0 && !"0".equals(strRfStr) && !hashSet.contains(strRfStr)) {
                String strRfStr2 = rfStr(objRfObj2, "stickerType");
                Object objRfObj3 = rfObj(objRfObj2, "image");
                String strRfStr3 = objRfObj3 == null ? null : rfStr(objRfObj3, "uri");
                String strFirstUrlField = firstUrlField(objRfObj3);
                String strRfStr4 = rfStr(obj, "setId");
                if (strRfStr4 == null) {
                    strRfStr4 = "0";
                }
                if ((strRfStr3 != null && strRfStr3.length() != 0) || (strFirstUrlField != null && strFirstUrlField.length() != 0)) {
                    String strFirstStr = firstStr(objRfObj2, "authorUid", "creatorUid", "authorId", "creatorId", "userId", "ownerId", "authorUserId", "stickerAuthorId", "uid");
                    if (strFirstStr == null) {
                        strFirstStr = firstStr(obj, "authorUid", "creatorUid", "authorId", "creatorId");
                    }
                    if (strFirstStr == null && (objRfObj = rfObj(obj, "userInfo")) != null) {
                        strFirstStr = firstStr(objRfObj, "creatorUid", "authorUid", "uid", "userId");
                    }
                    if (strFirstStr == null) {
                        strFirstStr = "0";
                    }
                    hashSet.add(strRfStr);
                    String[] strArr = new String[6];
                    strArr[0] = strRfStr;
                    strArr[1] = strRfStr4;
                    if (strRfStr2 == null) {
                        strRfStr2 = "2";
                    }
                    strArr[2] = strRfStr2;
                    if (strRfStr3 == null) {
                        strRfStr3 = "";
                    }
                    strArr[3] = strRfStr3;
                    if (strFirstUrlField == null) {
                        strFirstUrlField = "";
                    }
                    strArr[4] = strFirstUrlField;
                    strArr[5] = strFirstStr;
                    arrayList.add(strArr);
                }
            }
        } catch (Throwable th) {
        }
    }

    static void addStkSet(Object obj, ArrayList<String[]> arrayList, HashSet<String> hashSet) {
        try {
            String strRfStr = rfStr(obj, "stickerId");
            if (strRfStr != null && strRfStr.length() != 0 && !"0".equals(strRfStr) && !hashSet.contains(strRfStr)) {
                String strRfStr2 = rfStr(obj, "setId");
                if (strRfStr2 == null) {
                    strRfStr2 = "0";
                }
                String strRfStr3 = rfStr(obj, "stickerType");
                Object objRfObj = rfObj(obj, "animateUrl");
                if (objRfObj == null) {
                    objRfObj = rfObj(obj, "staticUrl");
                }
                String str = null;
                String strRfStr4 = objRfObj == null ? null : rfStr(objRfObj, "uri");
                if (objRfObj != null) {
                    String[] strArr = {"midResolutionUrl", "lowResolutionUrl", "highResolutionUrl"};
                    for (int i = 0; i < 3; i++) {
                        String strFirstUrlField = firstUrlField(rfObj(objRfObj, strArr[i]));
                        if (strFirstUrlField != null) {
                            str = strFirstUrlField;
                            break;
                        }
                    }
                }
                String strRfStr5 = rfStr(obj, "authorUid");
                if (strRfStr5 == null) {
                    strRfStr5 = "0";
                }
                if ((strRfStr4 != null && strRfStr4.length() != 0) || (str != null && str.length() != 0)) {
                    hashSet.add(strRfStr);
                    String[] strArr2 = new String[6];
                    strArr2[0] = strRfStr;
                    strArr2[1] = strRfStr2;
                    if (strRfStr3 == null) {
                        strRfStr3 = "2";
                    }
                    strArr2[2] = strRfStr3;
                    if (strRfStr4 == null) {
                        strRfStr4 = "";
                    }
                    strArr2[3] = strRfStr4;
                    if (str == null) {
                        str = "";
                    }
                    strArr2[4] = str;
                    strArr2[5] = strRfStr5;
                    arrayList.add(strArr2);
                }
            }
        } catch (Throwable th) {
        }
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
        int i2 = animStylePref() != 0 ? 1 : 0;
        return i2;
    }

    static ClassLoader appCl() {
        if (APP_CL != null) {
            return APP_CL;
        }
        try {
            Context contextAppCtx = appCtx();
            if (contextAppCtx != null) {
                return contextAppCtx.getClassLoader();
            }
        } catch (Throwable th) {
        }
        return MadnessXEngine.class.getClassLoader();
    }

    static Context appCtx() {
        try {
            return (Context) XposedHelpers.callStaticMethod(Class.forName("android.app.ActivityThread"), "currentApplication", new Object[0]);
        } catch (Throwable th) {
            return null;
        }
    }

    static void applyConfigurationRegion(Configuration configuration) {
        if (configuration == null) {
            return;
        }
        try {
            String strRegionPref = regionPref("sim_op", "722310");
            int i = strRegionPref.length() >= 3 ? Integer.parseInt(strRegionPref.substring(0, 3)) : 722;
            int i2 = strRegionPref.length() > 3 ? Integer.parseInt(strRegionPref.substring(3)) : 310;
            configuration.mcc = i;
            configuration.mnc = i2;
        } catch (Throwable th) {
        }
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

    static boolean autoEnabled() {
        int i = 0;
        try {
            SharedPreferences sharedPreferencesSp = sp();
            if (sharedPreferencesSp != null && ("1".equals(sharedPreferencesSp.getString("streak_auto", "0")) || "1".equals(sharedPreferencesSp.getString("auto_nudge", "0")))) {
                i = 1;
            }
            return i;
        } catch (Throwable th) {
            return DEBUG;
        }
    }

    static String avatarUrl(Object obj) {
        String[] strArr = {"getAvatarThumb", "getAvatarMedium", "getAvatarLarger", "getAvatar168x168", "getAvatar300x300"};
        for (int i = 0; i < 5; i++) {
            try {
                String strUrlFrom = urlFrom(XposedHelpers.callMethod(obj, strArr[i], new Object[0]));
                if (strUrlFrom != null && strUrlFrom.length() > 4) {
                    return strUrlFrom;
                }
            } catch (Throwable th) {
            }
        }
        String[] strArr2 = {"getAvatarThumbStr", "getAvatarMediumStr", "getAvatarLargerStr"};
        for (int i2 = 0; i2 < 3; i2++) {
            try {
                String str = (String) XposedHelpers.callMethod(obj, strArr2[i2], new Object[0]);
                if (str != null && str.length() > 4) {
                    return str;
                }
            } catch (Throwable th2) {
            }
        }
        return "";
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

    static String b64(Object obj) {
        if (obj == null) {
            return null;
        }
        try {
            return (String) XposedHelpers.callMethod(obj, "base64", new Object[0]);
        } catch (Throwable th) {
            return "<pb?>";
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

    static boolean blockChecksOn() {
        try {
            SharedPreferences sharedPreferencesSp = sp();
            int i = (sharedPreferencesSp == null || "1".equals(sharedPreferencesSp.getString("block_checks", "1"))) ? 1 : 0;
            return i;
        } catch (Throwable th) {
            return true;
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

    static void cacheConvMeta(Object obj) {
        long jLongValue;
        try {
            String str = (String) XposedHelpers.callMethod(obj, "getConversationId", new Object[0]);
            if (str == null || str.length() == 0) {
                return;
            }
            long jIntValue = 0;
            try {
                jLongValue = ((Long) XposedHelpers.callMethod(obj, "getConversationShortId", new Object[0])).longValue();
            } catch (Throwable th) {
                jLongValue = 0;
            }
            try {
                jIntValue = ((Integer) XposedHelpers.callMethod(obj, "getConversationType", new Object[0])).intValue();
            } catch (Throwable th2) {
            }
            ConcurrentHashMap<String, long[]> concurrentHashMap = CONV_META;
            long[] jArr = concurrentHashMap.get(str);
            if (jArr != null && jArr[0] == jLongValue && jArr[1] == jIntValue) {
                return;
            }
            concurrentHashMap.put(str, new long[]{jLongValue, jIntValue});
            saveConvMeta();
        } catch (Throwable th3) {
        }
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
                    view.setBackgroundColor((16777215 & color) | (-1342177280));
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

    static ArrayList<String> configuredStreakTargets(SharedPreferences sharedPreferences) {
        ArrayList<String> arrayList = new ArrayList<>();
        if ("0".equals(sharedPreferences.getString("streak_target", "0"))) {
            arrayList.addAll(STREAKS.keySet());
        } else {
            for (String str : sharedPreferences.getString("streak_sel", "").split("[\n,]")) {
                String strTrim = str.trim();
                if (strTrim.length() > 0 && !arrayList.contains(strTrim)) {
                    arrayList.add(strTrim);
                }
            }
        }
        return arrayList;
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

    static int countCsv(String str) {
        if (str == null) {
            return 0;
        }
        int i = 0;
        for (String str2 : str.split("[\n,]")) {
            if (str2.trim().length() > 0) {
                i++;
            }
        }
        return 0;
    }

    static int dlMode() {
        try {
            int i = Integer.parseInt(((Context) XposedHelpers.callStaticMethod(Class.forName("android.app.ActivityThread"), "currentApplication", new Object[0])).getSharedPreferences("ttmod", 0).getString("dl_mode", "1"));
            return i;
        } catch (Throwable th) {
            return 1;
        }
    }

    static void dumpFieldsSL(String str, Object obj) {
        try {
            if (obj == null) {
                SLog("FIELDS " + str + "=null");
                return;
            }
            StringBuilder sb = new StringBuilder("FIELDS " + str + " [" + obj.getClass().getName() + "]:");
            Class<?> superclass = obj.getClass();
            for (int i = 0; superclass != null && superclass != Object.class && i < 5; i++) {
                for (Field field : superclass.getDeclaredFields()) {
                    if (!Modifier.isStatic(field.getModifiers())) {
                        try {
                            field.setAccessible(true);
                            Object obj2 = field.get(obj);
                            String strValueOf = obj2 == null ? "null" : obj2 instanceof byte[] ? "bytes[" + ((byte[]) obj2).length + "]" : String.valueOf(obj2);
                            if (strValueOf.length() > 90) {
                                strValueOf = strValueOf.substring(0, 90) + "…";
                            }
                            sb.append("\n  ").append(field.getType().getSimpleName()).append(' ').append(field.getName()).append('=').append(strValueOf);
                        } catch (Throwable th) {
                        }
                    }
                }
                superclass = superclass.getSuperclass();
            }
            SLog(sb.toString());
        } catch (Throwable th2) {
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

    static Object findConv(String str) {
        Object obj;
        try {
            if (CONV_STORE == null) {
                return null;
            }
            String[] strArr = {"LIZ", "LJIJJLI"};
            for (int i = 0; i < 2; i++) {
                try {
                    Object objCallMethod = XposedHelpers.callMethod(CONV_STORE, strArr[i], new Object[]{str});
                    if (objCallMethod != null) {
                        return objCallMethod;
                    }
                } catch (Throwable th) {
                }
            }
            Object objCallMethod2 = XposedHelpers.callMethod(CONV_STORE, "LJJIIJ", new Object[0]);
            if (!(objCallMethod2 instanceof Map) || (obj = ((Map) objCallMethod2).get(str)) == null) {
                return null;
            }
            return obj;
        } catch (Throwable th2) {
            return null;
        }
    }

    static Class<?> findMsgClass(ClassLoader classLoader) {
        try {
            return XposedHelpers.findClass("X.0g2j", classLoader);
        } catch (Throwable th) {
            return Object.class;
        }
    }

    static String firstStr(Object obj, String... strArr) {
        for (String str : strArr) {
            String strRfStr = rfStr(obj, str);
            if (strRfStr != null && strRfStr.length() > 0 && !"0".equals(strRfStr) && !"null".equals(strRfStr)) {
                return strRfStr;
            }
        }
        return null;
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

    static String firstUrlField(Object obj) {
        if (obj == null) {
            return null;
        }
        Object objRfObj = rfObj(obj, "urlList");
        if ((objRfObj instanceof List) && !((List) objRfObj).isEmpty()) {
            return String.valueOf(((List) objRfObj).get(0));
        }
        try {
            String strFirstUrl = firstUrl(obj);
            if (strFirstUrl != null) {
                return strFirstUrl;
            }
            return null;
        } catch (Throwable th) {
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

    static String friendUid(String str) {
        try {
            String[] strArrSplit = str.split(":");
            if (strArrSplit.length < 4) {
                return "";
            }
            String strMyUid = myUid();
            if (strMyUid != null && !strMyUid.equals(strArrSplit[2])) {
                return strArrSplit[2];
            }
            return strArrSplit[3];
        } catch (Throwable th) {
            return "";
        }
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
                frostPanelTree(viewGroup.getChildAt(i4), i, i2, 1 + i3);
            }
        }
    }

    static boolean fullWindowRoot(View view) {
        int i = 0;
        try {
            View rootView = view.getRootView();
            int width = rootView.getWidth();
            int height = rootView.getHeight();
            if (width > 0 && height > 0) {
                if (view.getWidth() >= width * 0.92f && view.getHeight() >= height * 0.92f) {
                    i = 1;
                }
                return i;
            }
            return DEBUG;
        } catch (Throwable th) {
            return DEBUG;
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

    static void handleCmd(String str, String str2) {
        try {
            if (str.contains("!scap")) {
                CAPTURE_ARMED = true;
                toast("Лови: отправь стикер — запомню его");
                SLog("cmd !scap: capture armed");
                return;
            }
            if (str.contains("!sreset")) {
                SharedPreferences sharedPreferencesSp = sp();
                if (sharedPreferencesSp != null) {
                    sharedPreferencesSp.edit().remove("streak_last_day").apply();
                }
                toast("streak_last_day сброшен — можно слать снова сегодня");
                SLog("cmd !sreset: cleared streak_last_day");
                return;
            }
            if (str.contains("!sall")) {
                SLog("cmd !sall -> streakSendAll() (ignores day guard)");
                String strStreakSendAll = streakSendAll();
                toast("!sall: " + strStreakSendAll);
                SLog("cmd !sall result: " + strStreakSendAll);
                return;
            }
            if (!str.contains("!ssend")) {
                if (str.contains("!sinfo")) {
                    toast(streakStatus());
                    SLog("cmd !sinfo: " + streakStatus());
                    return;
                }
                return;
            }
            SLog("cmd !ssend -> " + str2);
            String strStreakSendOne = streakSendOne(str2);
            toast(strStreakSendOne == null ? "стикер отправлен ✓" : "send: " + strStreakSendOne);
            StringBuilder sbAppend = new StringBuilder().append("cmd !ssend result: ");
            if (strStreakSendOne == null) {
                strStreakSendOne = "OK";
            }
            SLog(sbAppend.append(strStreakSendOne).toString());
        } catch (Throwable th) {
            SLog("cmd err: " + th);
        }
    }

    static void harvestConvs() {
        try {
            if (CONV_STORE == null) {
                return;
            }
            Object objCallMethod = XposedHelpers.callMethod(CONV_STORE, "LJJIIJ", new Object[0]);
            if (!(objCallMethod instanceof Map) || ((Map) objCallMethod).isEmpty()) {
                return;
            }
            for (Object obj : ((Map) objCallMethod).values()) {
                if (obj != null) {
                    cacheConvMeta(obj);
                }
            }
        } catch (Throwable th) {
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

    static void hookConfigurationRegion(ClassLoader classLoader) {
        try {
            XposedBridge.hookAllConstructors(Configuration.class, new ConfigurationRegion());
        } catch (Throwable th) {
            MDbg("MadnessXEngine: Configuration constructors unavailable (" + th + ")");
        }
        try {
            XposedHelpers.findAndHookMethod("android.content.res.Resources", classLoader, "getConfiguration", new Object[]{new ConfigurationRegion()});
        } catch (Throwable th2) {
            MDbg("MadnessXEngine: Resources.getConfiguration unavailable (" + th2 + ")");
        }
    }

    static void hookEnvironmentChecks(ClassLoader classLoader) {
        try {
            XposedBridge.hookAllMethods(XposedHelpers.findClass("com.ttnet.org.chromium.net.AndroidNetworkLibrary", classLoader), "checkIsVpnOn", new AlwaysFalseCheck());
        } catch (Throwable th) {
        }
        try {
            Class clsFindClass = XposedHelpers.findClass("com.ttnet.org.chromium.net.DnsStatus", classLoader);
            XposedBridge.hookAllMethods(clsFindClass, "getPrivateDnsActive", new AlwaysFalseCheck());
            XposedBridge.hookAllMethods(clsFindClass, "getPrivateDnsServerName", new AlwaysNullCheck());
        } catch (Throwable th2) {
        }
        try {
            XposedBridge.hookAllMethods(XposedHelpers.findClass("cs.bd.o.y0", classLoader), "LIZ", new AlwaysFalseCheck());
        } catch (Throwable th3) {
        }
        try {
            XposedBridge.hookAllMethods(XposedHelpers.findClass("X.0VpT", classLoader), "LJJ", new AlwaysFalseCheck());
        } catch (Throwable th4) {
        }
        try {
            XposedBridge.hookAllMethods(XposedHelpers.findClass("X.0X9Y", classLoader), "LJI", new AlwaysFalseCheck());
        } catch (Throwable th5) {
        }
        try {
            Class clsFindClass2 = XposedHelpers.findClass("X.0X9X", classLoader);
            String[] strArr = {"LJIILLIIL", "LJJIIZI", "LJIIZILJ", "LJJII", "LJJIII", "LJIJJLI"};
            for (int i = 0; i < 6; i++) {
                XposedBridge.hookAllMethods(clsFindClass2, strArr[i], new AlwaysFalseCheck());
            }
            XposedBridge.hookAllMethods(clsFindClass2, "LJJIFFI", new AlwaysFalseCheck());
            XposedBridge.hookAllMethods(clsFindClass2, "LJJIJIIJIL", new NotDetectedCheck());
            XposedBridge.hookAllMethods(clsFindClass2, "LJIJJ", new AlwaysFalseCheck());
            XposedBridge.hookAllMethods(clsFindClass2, "LJJIIZ", new AlwaysFalseCheck());
            XposedBridge.hookAllMethods(clsFindClass2, "LJJIIJZLJL", new AlwaysFalseCheck());
            XposedBridge.hookAllMethods(clsFindClass2, "LJIJ", new AlwaysFalseCheck());
            XposedBridge.hookAllMethods(clsFindClass2, "LJIJI", new AlwaysFalseCheck());
            XposedBridge.hookAllMethods(clsFindClass2, "LJJI", new AlwaysFalseCheck());
            XposedBridge.hookAllMethods(clsFindClass2, "LJIILL", new AlwaysFalseCheck());
        } catch (Throwable th6) {
        }
        try {
            XposedBridge.hookAllMethods(XposedHelpers.findClass("X.0X9X", classLoader), "LIZJ", new SanitizeReport());
        } catch (Throwable th7) {
        }
        MDbg("MadnessXEngine: exact TikTok environment checks blocked (VPN/DNS/root/emulator/proxy/hook-report)");
    }

    static void hookLocation(ClassLoader classLoader) {
        try {
            String[] strArr = {"getLastKnownLocation", "getCurrentLocation"};
            for (int i = 0; i < 2; i++) {
                try {
                    XposedBridge.hookAllMethods(LocationManager.class, strArr[i], new LocNull());
                } catch (Throwable th) {
                }
            }
            String[] strArr2 = {"requestLocationUpdates", "requestSingleUpdate"};
            for (int i2 = 0; i2 < 2; i2++) {
                try {
                    XposedBridge.hookAllMethods(LocationManager.class, strArr2[i2], new LocNoop());
                } catch (Throwable th2) {
                }
            }
            MDbg("MadnessXEngine: hooked LocationManager (geolocation block)");
        } catch (Throwable th3) {
            MDbg("MadnessXEngine: no LocationManager (" + th3 + ")");
        }
    }

    static void hookSubscriptionRegion(ClassLoader classLoader) {
        try {
            Class clsFindClass = XposedHelpers.findClass("android.telephony.SubscriptionInfo", classLoader);
            String[] strArr = {"getCountryIso", "getMcc", "getMnc", "getMccString", "getMncString", "getCarrierName"};
            for (int i = 0; i < 6; i++) {
                try {
                    XposedBridge.hookAllMethods(clsFindClass, strArr[i], new SubscriptionRegion());
                } catch (Throwable th) {
                }
            }
        } catch (Throwable th2) {
        }
    }

    static void hookSystemRegion() {
        try {
            XposedBridge.hookAllMethods(Class.forName("android.os.SystemProperties"), "get", new SystemPropRegion());
        } catch (Throwable th) {
        }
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
        int i2 = 0;
        if (str != null && str.contains("~tplv-photomode") && !str.contains("~tplv-photomode-image") && (str.contains("-uw") || str.contains("watermark"))) {
            i2 = 1;
        }
        return i2;
    }

    static Map<String, String> jsonMap(String str) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (str != null) {
            try {
                if (str.length() != 0) {
                    JSONObject jSONObject = new JSONObject(str);
                    Iterator<String> itKeys = jSONObject.keys();
                    while (itKeys.hasNext()) {
                        String next = itKeys.next();
                        Object objOpt = jSONObject.opt(next);
                        if (objOpt != null && objOpt != JSONObject.NULL) {
                            linkedHashMap.put(next, String.valueOf(objOpt));
                        }
                    }
                }
            } catch (Throwable th) {
            }
        }
        return linkedHashMap;
    }

    static void loadConvMeta() {
        String string;
        try {
            SharedPreferences sharedPreferencesSp = sp();
            if (sharedPreferencesSp != null && (string = sharedPreferencesSp.getString("conv_meta", "")) != null && string.length() != 0) {
                for (String str : string.split("\n")) {
                    String[] strArrSplit = str.split(";", -1);
                    if (strArrSplit.length >= 3 && strArrSplit[0].length() > 0) {
                        try {
                            CONV_META.put(strArrSplit[0], new long[]{Long.parseLong(strArrSplit[1]), Long.parseLong(strArrSplit[2])});
                        } catch (Throwable th) {
                        }
                    }
                }
                SLog("loadConvMeta -> " + CONV_META.size() + " cached conversations");
            }
        } catch (Throwable th2) {
        }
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
        long jUptimeMillis = SystemClock.uptimeMillis();
        if (netCfg == -1 || jUptimeMillis - netCfgAt >= 1000) {
            synchronized (MadnessXEngine.class) {
                long jUptimeMillis2 = SystemClock.uptimeMillis();
                if (netCfg == -1 || jUptimeMillis2 - netCfgAt >= 1000) {
                    try {
                        SharedPreferences sharedPreferences = ((Context) XposedHelpers.callStaticMethod(Class.forName("android.app.ActivityThread"), "currentApplication", new Object[0])).getSharedPreferences("ttmod", 0);
                        blockProfile = "1".equals(sharedPreferences.getString("ghost_profile", "0"));
                        blockOnline = "1".equals(sharedPreferences.getString("ghost", "0"));
                        blockRead = "1".equals(sharedPreferences.getString("ghost_read", "0"));
                        int rotatedRight = blockProfile ? 2 : 0;
                        if (!blockOnline) {
                            i = 0;
                        }
                        netCfg = (blockRead ? 8 : 0) | rotatedRight | i;
                        netCfgAt = jUptimeMillis2;
                        MDbg("MadnessXEngine: netCfg profile=" + blockProfile + " online=" + blockOnline + " read=" + blockRead);
                    } catch (Throwable th) {
                    }
                }
            }
        }
    }

    static void loadNy() {
        long jUptimeMillis = SystemClock.uptimeMillis();
        if (nyCfg == -1 || jUptimeMillis - nyLast >= 800) {
            try {
                SharedPreferences sharedPreferences = ((Context) XposedHelpers.callStaticMethod(Class.forName("android.app.ActivityThread"), "currentApplication", new Object[0])).getSharedPreferences("ttmod", 0);
                boolean zEquals = "1".equals(sharedPreferences.getString("newyear", "0"));
                nyOn = zEquals;
                themeColor = zEquals ? NY_RED : (int) sharedPreferences.getLong("accent", 4292006081L);
                nyCfg = nyOn ? 1 : 0;
                nyLast = jUptimeMillis;
            } catch (Throwable th) {
            }
        }
    }

    static void loadStreaks() {
        String string;
        try {
            SharedPreferences sharedPreferencesSp = sp();
            if (sharedPreferencesSp != null && (string = sharedPreferencesSp.getString("streak_cache", "")) != null && string.length() != 0) {
                for (String str : string.split("\n")) {
                    String[] strArrSplit = str.split(";", -1);
                    if (strArrSplit.length >= 3 && strArrSplit[0].length() > 0) {
                        ConcurrentHashMap<String, String[]> concurrentHashMap = STREAKS;
                        String str2 = strArrSplit[0];
                        String[] strArr = new String[4];
                        strArr[0] = str2;
                        strArr[1] = strArrSplit[1];
                        strArr[2] = strArrSplit[2];
                        strArr[3] = strArrSplit.length > 3 ? strArrSplit[3] : "";
                        concurrentHashMap.put(str2, strArr);
                    }
                }
            }
        } catch (Throwable th) {
        }
    }

    static void loadUsers() {
        String string;
        try {
            SharedPreferences sharedPreferencesSp = sp();
            if (sharedPreferencesSp != null && (string = sharedPreferencesSp.getString("user_cache", "")) != null && string.length() != 0) {
                for (String str : string.split("\n")) {
                    String[] strArrSplit = str.split("\t", -1);
                    if (strArrSplit.length >= 2 && strArrSplit[0].length() > 0) {
                        ConcurrentHashMap<String, String[]> concurrentHashMap = USERS;
                        String str2 = strArrSplit[0];
                        String[] strArr = new String[2];
                        strArr[0] = strArrSplit[1];
                        strArr[1] = strArrSplit.length > 2 ? strArrSplit[2] : "";
                        concurrentHashMap.put(str2, strArr);
                    }
                }
            }
        } catch (Throwable th) {
        }
    }

    static long localDay() {
        Calendar calendar = Calendar.getInstance();
        return (((long) calendar.get(1)) * 1000) + ((long) calendar.get(6));
    }

    static Object makeSendCallback(ClassLoader classLoader, Class<?> cls, String str, boolean z) {
        try {
            return Proxy.newProxyInstance(classLoader, new Class[]{cls}, new SendCbHandler(str, z));
        } catch (Throwable th) {
            return null;
        }
    }

    static Object makeTaskCallback(ClassLoader classLoader, Class<?> cls, String str, boolean z) {
        try {
            return Proxy.newProxyInstance(classLoader, new Class[]{cls}, new TaskSendCbHandler(str, z));
        } catch (Throwable th) {
            SLog("task callback create failed: " + th);
            return null;
        }
    }

    static String mapJson(Object obj) {
        try {
            return !(obj instanceof Map) ? "" : new JSONObject((Map) obj).toString();
        } catch (Throwable th) {
            return "";
        }
    }

    static void markStreakSent(String str) {
        synchronized (STREAK_SENT_LOCK) {
            try {
                SharedPreferences sharedPreferencesSp = sp();
                if (sharedPreferencesSp == null) {
                    return;
                }
                long jLocalDay = localDay();
                HashSet<String> hashSetSentToday = sentToday(sharedPreferencesSp, jLocalDay);
                hashSetSentToday.add(str);
                StringBuilder sb = new StringBuilder();
                for (String str2 : hashSetSentToday) {
                    if (sb.length() > 0) {
                        sb.append(',');
                    }
                    sb.append(str2);
                }
                SharedPreferences.Editor editorPutString = sharedPreferencesSp.edit().putString("streak_sent_day", String.valueOf(jLocalDay)).putString("streak_sent_convs", sb.toString());
                ArrayList<String> arrayListConfiguredStreakTargets = configuredStreakTargets(sharedPreferencesSp);
                if (!arrayListConfiguredStreakTargets.isEmpty() && hashSetSentToday.containsAll(arrayListConfiguredStreakTargets)) {
                    editorPutString.putString("streak_last_day", String.valueOf(jLocalDay));
                    SLog("AUTO-SEND native success for all " + arrayListConfiguredStreakTargets.size() + " chats [done]");
                }
                editorPutString.apply();
            } catch (Throwable th) {
                SLog("markStreakSent failed: " + th);
            }
        }
    }

    static String myUid() {
        try {
            HashMap map = new HashMap();
            Iterator<String[]> it = STREAKS.values().iterator();
            int i = 0;
            while (it.hasNext()) {
                i++;
                String[] strArrSplit = it.next()[0].split(":");
                if (strArrSplit.length >= 4) {
                    for (int i2 = 2; i2 <= 3; i2++) {
                        Integer num = (Integer) map.get(strArrSplit[i2]);
                        map.put(strArrSplit[i2], Integer.valueOf(num == null ? 1 : num.intValue() + 1));
                    }
                }
            }
            for (Map.Entry entry : map.entrySet()) {
                if (((Integer) entry.getValue()).intValue() == i && i > 0) {
                    return (String) entry.getKey();
                }
            }
            return null;
        } catch (Throwable th) {
            return null;
        }
    }

    static long nextTriggerMillis(int i) {
        Calendar calendar = Calendar.getInstance();
        calendar.set(11, i / 60);
        calendar.set(12, i % 60);
        calendar.set(13, 5);
        calendar.set(14, 0);
        if (calendar.getTimeInMillis() <= System.currentTimeMillis()) {
            calendar.add(5, 1);
        }
        return calendar.getTimeInMillis();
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

    static String parcel64(Object obj) {
        if (!(obj instanceof Parcelable)) {
            return "";
        }
        Parcel parcelObtain = Parcel.obtain();
        try {
            ((Parcelable) obj).writeToParcel(parcelObtain, 0);
            String strEncodeToString = Base64.encodeToString(parcelObtain.marshall(), 2);
            parcelObtain.recycle();
            return strEncodeToString;
        } catch (Throwable th) {
            parcelObtain.recycle();
            return "";
        }
    }

    static int parseOk(String str) {
        if (str == null) {
            return 0;
        }
        try {
            int iIndexOf = str.indexOf("ok ");
            if (iIndexOf < 0) {
                return 0;
            }
            int i = iIndexOf + 3;
            int i2 = i;
            while (i2 < str.length() && Character.isDigit(str.charAt(i2))) {
                i2++;
            }
            int i3 = Integer.parseInt(str.substring(i, i2));
            return i3;
        } catch (Throwable th) {
            return 0;
        }
    }

    static void persistSoon() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - lastPersist < 1200) {
            return;
        }
        lastPersist = jCurrentTimeMillis;
        saveStreaks();
        saveUsers();
    }

    static boolean photoWm(String str) {
        int i = 0;
        if (str != null && str.startsWith("http") && str.contains("~tplv-photomode") && !str.contains("~tplv-photomode-image.")) {
            i = 1;
        }
        return i;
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
        if (view == null || fullWindowRoot(view)) {
            return;
        }
        try {
            view.post(new EnterRun(view));
        } catch (Throwable th) {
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
            for (int i2 = 1 + i; i2 < arrayList.size(); i2++) {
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

    static String regionDefault(String str) {
        if (str != null && !str.contains("Country")) {
            return str.contains("Name") ? "Claro AR" : "722310";
        }
        return "ar";
    }

    static String regionKey(String str) {
        String str2;
        boolean z = DEBUG;
        if (str == null) {
            return "sim_country";
        }
        boolean zContains = str.contains("Network");
        boolean z2 = (str.contains("Name") || str.contains("CarrierIdName")) ? true : DEBUG;
        boolean zContains2 = str.contains("Country");
        if (str.contains("Operator") || str.contains("IccOperator")) {
            z = true;
        }
        if (zContains2) {
            return zContains ? "net_country" : "sim_country";
        }
        if (!z) {
            if (z2) {
                if (zContains) {
                    str2 = "net_op_name";
                } else {
                    str2 = "sim_op_name";
                }
                return str2;
            }
            if (zContains) {
                str2 = "net_country";
            }
            return str2;
        }
        if (z2) {
            if (zContains) {
                return "net_op_name";
            }
        } else if (zContains) {
            return "net_op";
        }
        str2 = "sim_country";
        return str2;
    }

    static String regionPref(String str, String str2) {
        String string;
        try {
            Object objCallStaticMethod = XposedHelpers.callStaticMethod(Class.forName("android.app.ActivityThread"), "currentApplication", new Object[0]);
            return (!(objCallStaticMethod instanceof Context) || (string = ((Context) objCallStaticMethod).getSharedPreferences("ttmod", 0).getString(str, str2)) == null || string.length() <= 0) ? str2 : string;
        } catch (Throwable th) {
        }
    }

    static void registerDeferredHooks(ClassLoader classLoader) {
        SharedPreferences sharedPreferences;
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
            try {
                XposedBridge.hookAllConstructors(XposedHelpers.findClass("com.ss.android.ugc.aweme.im.activestatus.api.model.ActivityStatus", classLoader), new ActiveModelCapture(classLoader));
                MDbg("MadnessXEngine: hooked ActivityStatus model (per-user timestamp)");
            } catch (Throwable th20) {
                MDbg("MadnessXEngine: no ActivityStatus model (" + th20 + ")");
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
                if (curNick == null || curSecUid == null) {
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
                                    } else if ("getSecUid".equals(str)) {
                                        curSecUid = objCallMethod4.toString();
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

    static Object rfObj(Object obj, String str) {
        try {
            return XposedHelpers.getObjectField(obj, str);
        } catch (Throwable th) {
            return null;
        }
    }

    static String rfStr(Object obj, String str) {
        try {
            Object objectField = XposedHelpers.getObjectField(obj, str);
            if (objectField == null) {
                return null;
            }
            return String.valueOf(objectField);
        } catch (Throwable th) {
            return null;
        }
    }

    static boolean rootCommand(Object[] objArr) {
        Object obj;
        if (objArr == null || objArr.length == 0 || (obj = objArr[0]) == null) {
            return DEBUG;
        }
        boolean zMatches = (obj instanceof String[] ? Arrays.toString((String[]) obj) : String.valueOf(obj)).toLowerCase(Locale.US).matches(".*(^|[^a-z])(su|which su|busybox|magisk|resetprop)([^a-z]|$).*");
        return zMatches;
    }

    static boolean rootPackage(String str) {
        if (str == null) {
            return DEBUG;
        }
        String lowerCase = str.toLowerCase(Locale.US);
        int i = (lowerCase.contains("magisk") || lowerCase.contains("supersu") || lowerCase.contains("superuser") || lowerCase.contains("kingroot") || lowerCase.contains("kernelsu") || lowerCase.contains("apatch") || lowerCase.contains("xposed") || lowerCase.contains("lsposed") || lowerCase.contains("edxposed") || lowerCase.contains("substrate")) ? 1 : 0;
        return i;
    }

    static boolean rootPath(String str) {
        if (str == null) {
            return DEBUG;
        }
        String lowerCase = str.toLowerCase(Locale.US);
        int i = (lowerCase.equals("/system/bin/su") || lowerCase.equals("/system/xbin/su") || lowerCase.equals("/sbin/su") || lowerCase.equals("/su/bin/su") || lowerCase.contains("/magisk") || lowerCase.contains("supersu") || lowerCase.contains("superuser") || lowerCase.contains("kingroot") || lowerCase.contains("easyroot") || lowerCase.contains("user2root") || lowerCase.contains("/busybox") || lowerCase.endsWith("/daemonsu") || lowerCase.contains("xposed") || lowerCase.contains("lsposed") || lowerCase.contains("frida-server")) ? 1 : 0;
        return i;
    }

    static String san(String str) {
        return str == null ? "" : str.replace('\n', ' ').replace('\t', ' ');
    }

    static void sanitizeReport(Object obj, int i) {
        Object arrayList;
        if (obj == null || i > 5 || !(obj instanceof Map)) {
            return;
        }
        Map map = (Map) obj;
        for (Object obj2 : new ArrayList(map.keySet())) {
            String lowerCase = String.valueOf(obj2).toLowerCase(Locale.US);
            Object obj3 = map.get(obj2);
            if (obj3 instanceof Boolean) {
                if (lowerCase.equals("hit") || lowerCase.contains("root") || lowerCase.contains("hook") || lowerCase.contains("detect")) {
                    arrayList = Boolean.FALSE;
                    map.put(obj2, arrayList);
                }
            } else if (obj3 instanceof String) {
                if (((String) obj3).equalsIgnoreCase("detected")) {
                    arrayList = "not_detected";
                    map.put(obj2, arrayList);
                }
            } else if (lowerCase.equals("items") && (obj3 instanceof List)) {
                arrayList = new ArrayList();
                map.put(obj2, arrayList);
            } else {
                sanitizeReport(obj3, i + 1);
            }
        }
    }

    static void saveConvMeta() {
        try {
            SharedPreferences sharedPreferencesSp = sp();
            if (sharedPreferencesSp == null) {
                return;
            }
            StringBuilder sb = new StringBuilder();
            for (Map.Entry<String, long[]> entry : CONV_META.entrySet()) {
                if (sb.length() > 0) {
                    sb.append('\n');
                }
                sb.append(entry.getKey()).append(';').append(entry.getValue()[0]).append(';').append(entry.getValue()[1]);
            }
            sharedPreferencesSp.edit().putString("conv_meta", sb.toString()).apply();
        } catch (Throwable th) {
        }
    }

    static void saveStreaks() {
        try {
            SharedPreferences sharedPreferencesSp = sp();
            if (sharedPreferencesSp == null) {
                return;
            }
            StringBuilder sb = new StringBuilder();
            for (String[] strArr : STREAKS.values()) {
                if (sb.length() > 0) {
                    sb.append('\n');
                }
                sb.append(strArr[0]).append(';').append(strArr[1]).append(';').append(strArr[2]).append(';').append(strArr.length > 3 ? strArr[3] : "");
            }
            sharedPreferencesSp.edit().putString("streak_cache", sb.toString()).apply();
        } catch (Throwable th) {
        }
    }

    static void saveUsers() {
        try {
            SharedPreferences sharedPreferencesSp = sp();
            if (sharedPreferencesSp == null) {
                return;
            }
            StringBuilder sb = new StringBuilder();
            int i = 0;
            for (Map.Entry<String, String[]> entry : USERS.entrySet()) {
                int i2 = i + 1;
                if (i > 4000) {
                    break;
                }
                if (sb.length() > 0) {
                    sb.append('\n');
                }
                sb.append(entry.getKey()).append('\t').append(san(entry.getValue()[0])).append('\t').append(entry.getValue().length > 1 ? san(entry.getValue()[1]) : "");
                i = i2;
            }
            sharedPreferencesSp.edit().putString("user_cache", sb.toString()).apply();
        } catch (Throwable th) {
        }
    }

    public static void scheduleAlarm() {
        int i;
        try {
            Context contextAppCtx = appCtx();
            if (contextAppCtx == null) {
                return;
            }
            if (!alarmReceiverSet) {
                alarmReceiverSet = true;
                IntentFilter intentFilter = new IntentFilter("me.lazy.STREAK_FIRE");
                try {
                    contextAppCtx.registerReceiver(new StreakAlarm(), intentFilter, 4);
                } catch (Throwable th) {
                    try {
                        contextAppCtx.registerReceiver(new StreakAlarm(), intentFilter);
                    } catch (Throwable th2) {
                    }
                }
            }
            SharedPreferences sharedPreferencesSp = sp();
            if (sharedPreferencesSp == null) {
                return;
            }
            try {
                String string = sharedPreferencesSp.getString("streak_time", "");
                if (string == null || string.length() == 0) {
                    i = sharedPreferencesSp.getInt("nudge_m", 0) + (sharedPreferencesSp.getInt("nudge_h", 20) * 60);
                } else {
                    i = Integer.parseInt(string);
                }
            } catch (Throwable th3) {
                i = 720;
            }
            AlarmManager alarmManager = (AlarmManager) contextAppCtx.getSystemService("alarm");
            Intent intent = new Intent("me.lazy.STREAK_FIRE");
            intent.setComponent(new ComponentName(contextAppCtx, "com.ss.android.push.DefaultReceiver"));
            intent.setPackage(contextAppCtx.getPackageName());
            PendingIntent broadcast = PendingIntent.getBroadcast(contextAppCtx, 4711, intent, 201326592);
            long jNextTriggerMillis = nextTriggerMillis(i);
            try {
                if (Build.VERSION.SDK_INT >= 31 && !alarmManager.canScheduleExactAlarms()) {
                    throw new SecurityException("exact alarm permission unavailable");
                }
                alarmManager.setExactAndAllowWhileIdle(0, jNextTriggerMillis, broadcast);
            } catch (Throwable th4) {
                try {
                    alarmManager.setAndAllowWhileIdle(0, jNextTriggerMillis, broadcast);
                } catch (Throwable th5) {
                    alarmManager.set(0, jNextTriggerMillis, broadcast);
                }
            }
            SLog("alarm scheduled for " + (i / 60) + ":" + (i % 60));
        } catch (Throwable th6) {
            SLog("scheduleAlarm fail: " + th6);
        }
    }

    static void schedulerBootstrap() {
        if (schedulerStarted) {
            return;
        }
        schedulerStarted = true;
        try {
            new Handler(Looper.getMainLooper()).postDelayed(new Runnable() {
                @Override
                public void run() {
                    if (MadnessXEngine.appCtx() == null) {
                        MadnessXEngine.schedulerStarted = MadnessXEngine.DEBUG;
                        MadnessXEngine.schedulerBootstrap();
                    } else {
                        if (!MadnessXEngine.autoEnabled()) {
                            MadnessXEngine.schedulerStarted = MadnessXEngine.DEBUG;
                            return;
                        }
                        try {
                            MadnessXEngine.loadStreaks();
                            MadnessXEngine.loadUsers();
                            MadnessXEngine.loadConvMeta();
                        } catch (Throwable th) {
                        }
                        try {
                            MadnessXEngine.scheduleAlarm();
                        } catch (Throwable th2) {
                        }
                        try {
                            new Handler(Looper.getMainLooper()).postDelayed(new CatchUp(), 25000L);
                        } catch (Throwable th3) {
                        }
                        try {
                            MadnessXEngine.startAutoTick();
                        } catch (Throwable th4) {
                        }
                        MadnessXEngine.SLog("scheduler bootstrapped (auto on)");
                    }
                }
            }, 1800L);
        } catch (Throwable th) {
            schedulerStarted = DEBUG;
        }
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

    static String sendViaContentPb(ClassLoader classLoader, SharedPreferences sharedPreferences, String str, String str2, String str3, int i, boolean z) {
        long jLongValue;
        long jIntValue;
        boolean z2;
        long j;
        boolean z3;
        String str4;
        String str5;
        Object objCallMethod;
        Object objCallMethod2;
        Class<Object> clsFindClass;
        Object objMakeSendCallback;
        String str6;
        Object objCallStaticMethod;
        Object objCallStaticMethod2;
        try {
            Object obj = SEND_MGR;
            if (obj == null) {
                return "нет send-manager (открой любой чат)";
            }
            boolean z4 = (str3 == null || str3.length() <= 0) ? DEBUG : true;
            if (z4) {
                SLog("OUR-PB (reconstructed, before send) conv=" + str + " type=" + i + " len=" + str3.length() + " b64=" + str3);
            }
            Object objFindConv = findConv(str);
            if (objFindConv != null) {
                cacheConvMeta(objFindConv);
            }
            if (objFindConv != null) {
                try {
                    jLongValue = ((Long) XposedHelpers.callMethod(objFindConv, "getConversationShortId", new Object[0])).longValue();
                } catch (Throwable th) {
                    jLongValue = 0;
                }
                try {
                    jIntValue = ((Integer) XposedHelpers.callMethod(objFindConv, "getConversationType", new Object[0])).intValue();
                } catch (Throwable th2) {
                    jIntValue = 0;
                }
                z2 = true;
            } else {
                obj = obj;
                long[] jArr = CONV_META.get(str);
                if (jArr != null) {
                    jLongValue = jArr[0];
                    jIntValue = jArr[1];
                    z2 = true;
                } else {
                    jIntValue = 0;
                    jLongValue = 0;
                    z2 = DEBUG;
                }
            }
            if (!z2) {
                return "чат не найден (открой Сообщения 1 раз)";
            }
            try {
                String str7 = (String) XposedHelpers.callStaticMethod(XposedHelpers.findClass("X.06Y2", classLoader), "LIZIZ", new Object[0]);
                j = str7 != null ? Long.parseLong(str7.trim()) : 0L;
            } catch (Throwable th3) {
            }
            Object objNewInstance = XposedHelpers.newInstance(XposedHelpers.findClass("X.0g2y", classLoader), new Class[]{Long.TYPE, String.class}, new Object[]{Long.valueOf(j), ""});
            if (objFindConv != null) {
                XposedHelpers.callMethod(objNewInstance, "conversation", new Object[]{objFindConv});
            }
            if (z4) {
                Object objCallStaticMethod3 = XposedHelpers.callStaticMethod(XposedHelpers.findClass("okio.ByteString", classLoader), "decodeBase64", new Object[]{str3});
                if (objCallStaticMethod3 == null) {
                    return "битый content_pb";
                }
                XposedHelpers.callMethod(objNewInstance, "contentPB", new Class[]{XposedHelpers.findClass("okio.ByteString", classLoader)}, new Object[]{objCallStaticMethod3});
            } else {
                XposedHelpers.callMethod(objNewInstance, "content", new Object[]{str2});
            }
            XposedHelpers.callMethod(objNewInstance, "msgType", new Object[]{Integer.valueOf(i)});
            try {
                String string = sharedPreferences.getString("streak_tpl_scene", "");
                String string2 = sharedPreferences.getString("streak_tpl_source", "");
                if (string == null || string.length() <= 0) {
                    string = "sticker";
                }
                String str8 = string;
                z3 = z4;
                try {
                    XposedHelpers.callMethod(objNewInstance, "scene", new Object[]{str8});
                } catch (Throwable th4) {
                }
                if (string2 != null) {
                    try {
                        if (string2.length() > 0) {
                            XposedHelpers.callMethod(objNewInstance, "source", new Object[]{string2});
                        }
                    } catch (Throwable th5) {
                        th = th5;
                        str4 = str8;
                        SLog("apply captured ext failed: " + th);
                        str5 = str4;
                        objCallMethod = XposedHelpers.callMethod(objNewInstance, "build", new Object[0]);
                        if (objCallMethod != null) {
                            try {
                                objCallMethod2 = XposedHelpers.callMethod(objCallMethod, "getScene", new Object[0]);
                            } catch (Throwable th6) {
                                objCallMethod2 = null;
                            }
                            if (objCallMethod2 != null) {
                                try {
                                    if (String.valueOf(objCallMethod2).length() == 0) {
                                        XposedHelpers.callMethod(objCallMethod, "setScene", new Object[]{str5});
                                    }
                                } catch (Throwable th7) {
                                }
                            } else {
                                XposedHelpers.callMethod(objCallMethod, "setScene", new Object[]{str5});
                            }
                        }
                        if (objFindConv == null) {
                            try {
                                XposedHelpers.callMethod(objCallMethod, "setConversationId", new Object[]{str});
                            } catch (Throwable th8) {
                            }
                            try {
                                XposedHelpers.callMethod(objCallMethod, "setConversationShortId", new Object[]{Long.valueOf(jLongValue)});
                            } catch (Throwable th9) {
                            }
                            try {
                                XposedHelpers.callMethod(objCallMethod, "setConversationType", new Object[]{Integer.valueOf((int) jIntValue)});
                            } catch (Throwable th10) {
                            }
                            try {
                                XposedHelpers.callMethod(objCallMethod, "setIndexInConversationV2", new Object[]{0L});
                            } catch (Throwable th11) {
                            }
                        }
                        clsFindClass = XposedHelpers.findClass("X.06ZU", classLoader);
                        objMakeSendCallback = makeSendCallback(classLoader, clsFindClass, str, z);
                        XposedHelpers.callMethod(obj, "LJJJI", new Class[]{findMsgClass(classLoader), Boolean.TYPE, clsFindClass}, new Object[]{objCallMethod, Boolean.FALSE, objMakeSendCallback});
                        SLog("content_pb send convId=" + str + " type=" + i + " pb=" + z3);
                        return null;
                    }
                }
                try {
                    Map mapJsonMap = jsonMap(sharedPreferences.getString("streak_tpl_ext", ""));
                    if (mapJsonMap == null) {
                        mapJsonMap = new HashMap();
                    }
                    if (!mapJsonMap.containsKey("a:entrance_type")) {
                        mapJsonMap.put("a:entrance_type", "1");
                    }
                    if (!mapJsonMap.containsKey("a:process_id")) {
                        mapJsonMap.put("a:process_id", UUID.randomUUID().toString());
                    }
                    Map<String, String> mapJsonMap2 = jsonMap(sharedPreferences.getString("streak_tpl_local_ext", ""));
                    XposedHelpers.callMethod(objNewInstance, "ext", new Object[]{mapJsonMap});
                    if (mapJsonMap2 != null && !mapJsonMap2.isEmpty()) {
                        XposedHelpers.callMethod(objNewInstance, "localExt", new Object[]{mapJsonMap2});
                    }
                    Class clsFindClass2 = XposedHelpers.findClass("okio.ByteString", classLoader);
                    String string3 = sharedPreferences.getString("streak_tpl_transient", "");
                    if (string3 == null || string3.length() <= 0 || (objCallStaticMethod2 = XposedHelpers.callStaticMethod(clsFindClass2, "decodeBase64", new Object[]{string3})) == null) {
                        str6 = str8;
                    } else {
                        str6 = str8;
                        try {
                            XposedHelpers.callMethod(objNewInstance, "transientExt", new Class[]{clsFindClass2}, new Object[]{objCallStaticMethod2});
                        } catch (Throwable th12) {
                            th = th12;
                            str4 = str6;
                            SLog("apply captured ext failed: " + th);
                            str5 = str4;
                        }
                    }
                    String string4 = sharedPreferences.getString("streak_tpl_persistent", "");
                    if (string4 != null && string4.length() > 0 && (objCallStaticMethod = XposedHelpers.callStaticMethod(clsFindClass2, "decodeBase64", new Object[]{string4})) != null) {
                        XposedHelpers.callMethod(objNewInstance, "persistentExt", new Class[]{clsFindClass2}, new Object[]{objCallStaticMethod});
                    }
                    str5 = str6;
                } catch (Throwable th13) {
                    th = th13;
                    str6 = str8;
                    str4 = str6;
                    SLog("apply captured ext failed: " + th);
                    str5 = str4;
                    objCallMethod = XposedHelpers.callMethod(objNewInstance, "build", new Object[0]);
                    if (objCallMethod != null) {
                        objCallMethod2 = XposedHelpers.callMethod(objCallMethod, "getScene", new Object[0]);
                        if (objCallMethod2 != null) {
                            XposedHelpers.callMethod(objCallMethod, "setScene", new Object[]{str5});
                        } else if (String.valueOf(objCallMethod2).length() == 0) {
                            XposedHelpers.callMethod(objCallMethod, "setScene", new Object[]{str5});
                        }
                    }
                    if (objFindConv == null) {
                        XposedHelpers.callMethod(objCallMethod, "setConversationId", new Object[]{str});
                        XposedHelpers.callMethod(objCallMethod, "setConversationShortId", new Object[]{Long.valueOf(jLongValue)});
                        XposedHelpers.callMethod(objCallMethod, "setConversationType", new Object[]{Integer.valueOf((int) jIntValue)});
                        XposedHelpers.callMethod(objCallMethod, "setIndexInConversationV2", new Object[]{0L});
                    }
                    clsFindClass = XposedHelpers.findClass("X.06ZU", classLoader);
                    objMakeSendCallback = makeSendCallback(classLoader, clsFindClass, str, z);
                    XposedHelpers.callMethod(obj, "LJJJI", new Class[]{findMsgClass(classLoader), Boolean.TYPE, clsFindClass}, new Object[]{objCallMethod, Boolean.FALSE, objMakeSendCallback});
                    SLog("content_pb send convId=" + str + " type=" + i + " pb=" + z3);
                    return null;
                }
            } catch (Throwable th14) {
                th = th14;
                z3 = z4;
                str4 = "sticker";
            }
            objCallMethod = XposedHelpers.callMethod(objNewInstance, "build", new Object[0]);
            if (objCallMethod != null) {
                objCallMethod2 = XposedHelpers.callMethod(objCallMethod, "getScene", new Object[0]);
                if (objCallMethod2 != null) {
                    XposedHelpers.callMethod(objCallMethod, "setScene", new Object[]{str5});
                } else if (String.valueOf(objCallMethod2).length() == 0) {
                    XposedHelpers.callMethod(objCallMethod, "setScene", new Object[]{str5});
                }
            }
            if (objFindConv == null) {
                XposedHelpers.callMethod(objCallMethod, "setConversationId", new Object[]{str});
                XposedHelpers.callMethod(objCallMethod, "setConversationShortId", new Object[]{Long.valueOf(jLongValue)});
                XposedHelpers.callMethod(objCallMethod, "setConversationType", new Object[]{Integer.valueOf((int) jIntValue)});
                XposedHelpers.callMethod(objCallMethod, "setIndexInConversationV2", new Object[]{0L});
            }
            try {
                clsFindClass = XposedHelpers.findClass("X.06ZU", classLoader);
                objMakeSendCallback = makeSendCallback(classLoader, clsFindClass, str, z);
            } catch (Throwable th15) {
                clsFindClass = Object.class;
                objMakeSendCallback = null;
            }
            XposedHelpers.callMethod(obj, "LJJJI", new Class[]{findMsgClass(classLoader), Boolean.TYPE, clsFindClass}, new Object[]{objCallMethod, Boolean.FALSE, objMakeSendCallback});
            SLog("content_pb send convId=" + str + " type=" + i + " pb=" + z3);
            return null;
        } catch (Throwable th16) {
            return "ошибка(pb): " + th16;
        }
    }

    static HashSet<String> sentToday(SharedPreferences sharedPreferences, long j) {
        HashSet<String> hashSet = new HashSet<>();
        try {
            if (!String.valueOf(j).equals(sharedPreferences.getString("streak_sent_day", ""))) {
                return hashSet;
            }
            for (String str : sharedPreferences.getString("streak_sent_convs", "").split("[\n,]")) {
                if (str.trim().length() > 0) {
                    hashSet.add(str.trim());
                }
            }
        } catch (Throwable th) {
        }
        return hashSet;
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
        int i4 = 0;
        try {
            Class clsFindClass = XposedHelpers.findClass(str, classLoader);
            if (strArr != null) {
                int length = strArr.length;
                int i5 = 0;
                i3 = 0;
                while (i5 < length) {
                    try {
                        String str3 = strArr[i5];
                        try {
                            Method[] declaredMethods = clsFindClass.getDeclaredMethods();
                            int length2 = declaredMethods.length;
                            while (i4 < length2) {
                                Method method = declaredMethods[i4];
                                if (method.getName().equals(str3) && sigMatches(method, strArr2, str2)) {
                                    XposedBridge.hookMethod(method, xC_MethodHook);
                                    i3++;
                                }
                                i4++;
                            }
                        } catch (Throwable th) {
                        }
                        i5++;
                        i4 = 0;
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

    static SharedPreferences sp() {
        try {
            return ((Context) XposedHelpers.callStaticMethod(Class.forName("android.app.ActivityThread"), "currentApplication", new Object[0])).getSharedPreferences("ttmod", 0);
        } catch (Throwable th) {
            return null;
        }
    }

    static void startAutoTick() {
        if (tickStarted) {
            return;
        }
        tickStarted = true;
        SLog("auto-tick started (60s heartbeat)");
        try {
            new Handler(Looper.getMainLooper()).postDelayed(new StreakTick(), 60000L);
        } catch (Throwable th) {
        }
    }

    public static ArrayList<String[]> stickerCatalog() {
        int size = 0;
        ArrayList<String[]> arrayList = new ArrayList<>();
        try {
            Object objCallMethod = XposedHelpers.callMethod(XposedHelpers.getStaticObjectField(XposedHelpers.findClass("X.16g6", appCl()), "LIZ"), "LJI", new Object[0]);
            if (objCallMethod == null) {
                return arrayList;
            }
            Object[][] objArr = {new Object[]{Boolean.TRUE, Boolean.TRUE, ""}, new Object[]{Boolean.FALSE, Boolean.TRUE, ""}};
            for (int i = 0; i < 2; i++) {
                try {
                    XposedHelpers.callMethod(objCallMethod, "refreshFavouriteStickers", objArr[i]);
                } catch (Throwable th) {
                }
            }
            try {
                XposedHelpers.callMethod(objCallMethod, "refreshAddedStickerSets", new Object[]{Boolean.TRUE, Boolean.TRUE, ""});
            } catch (Throwable th2) {
            }
            HashSet hashSet = new HashSet();
            String[] strArr = {"getRecentStickersFlow", "getFavouriteStickersFlow"};
            int size2 = 0;
            int size3 = 0;
            for (int i2 = 0; i2 < 2; i2++) {
                String str = strArr[i2];
                int size4 = arrayList.size();
                try {
                    Object objCallMethod2 = XposedHelpers.callMethod(XposedHelpers.callMethod(objCallMethod, str, new Object[0]), "getValue", new Object[0]);
                    if (objCallMethod2 instanceof List) {
                        Iterator it = ((List) objCallMethod2).iterator();
                        while (it.hasNext()) {
                            addStkItem(it.next(), arrayList, hashSet);
                        }
                    }
                } catch (Throwable th3) {
                }
                if (str.startsWith("getRecent")) {
                    size2 = arrayList.size() - size4;
                } else {
                    size3 = arrayList.size() - size4;
                }
            }
            try {
                Object objCallMethod3 = XposedHelpers.callMethod(XposedHelpers.callMethod(objCallMethod, "getAddedStickerSetsFlow", new Object[0]), "getValue", new Object[0]);
                if (objCallMethod3 instanceof List) {
                    ArrayList arrayList2 = new ArrayList();
                    Iterator it2 = ((List) objCallMethod3).iterator();
                    while (it2.hasNext()) {
                        Object objRfObj = rfObj(it2.next(), "setId");
                        if (objRfObj instanceof Long) {
                            arrayList2.add((Long) objRfObj);
                        }
                    }
                    try {
                        XposedHelpers.callMethod(objCallMethod, "refreshSetStickers", new Object[]{arrayList2, ""});
                    } catch (Throwable th4) {
                    }
                    Iterator it3 = arrayList2.iterator();
                    while (it3.hasNext()) {
                        try {
                            Object objCallMethod4 = XposedHelpers.callMethod(XposedHelpers.callMethod(objCallMethod, "getSetStickersFlow", new Object[]{Long.valueOf(((Long) it3.next()).longValue())}), "getValue", new Object[0]);
                            if (objCallMethod4 instanceof List) {
                                Iterator it4 = ((List) objCallMethod4).iterator();
                                while (it4.hasNext()) {
                                    addStkSet(it4.next(), arrayList, hashSet);
                                }
                            }
                        } catch (Throwable th5) {
                        }
                    }
                    size = arrayList2.size();
                }
            } catch (Throwable th6) {
            }
            SLog("stickerCatalog -> " + arrayList.size() + " (recent=" + size2 + " fav=" + size3 + " sets=" + size + ")");
        } catch (Throwable th7) {
            SLog("stickerCatalog err " + th7);
        }
        return arrayList;
    }

    public static void streakArmCapture() {
        CAPTURE_ARMED = true;
        toast("Открой любой чат → нативную клавиатуру стикеров ТикТока → нажми стикер. Он НЕ отправится, а сохранится для продления.");
    }

    public static boolean streakHasTemplate() {
        int i = 0;
        try {
            SharedPreferences sharedPreferencesSp = sp();
            if (sharedPreferencesSp == null) {
                return DEBUG;
            }
            String string = sharedPreferencesSp.getString("streak_tpl_content", "");
            String string2 = sharedPreferencesSp.getString("streak_tpl_pb", "");
            if ((string != null && string.length() > 0) || (string2 != null && string2.length() > 0)) {
                i = 1;
            }
            return i;
        } catch (Throwable th) {
            return DEBUG;
        }
    }

    public static ArrayList<String[]> streakList() {
        String str;
        String str2;
        ArrayList<String[]> arrayList = new ArrayList<>();
        try {
            for (String[] strArr : STREAKS.values()) {
                String str3 = strArr[0];
                String strFriendUid = friendUid(str3);
                String[] strArr2 = strFriendUid == null ? null : USERS.get(strFriendUid);
                if (strArr2 != null) {
                    str2 = strArr2[0];
                    str = strArr2[1];
                } else {
                    str = "";
                    str2 = str;
                }
                String[] strArr3 = new String[6];
                strArr3[0] = str3;
                strArr3[1] = strArr[1];
                strArr3[2] = strArr[2];
                if (strFriendUid == null) {
                    strFriendUid = "";
                }
                strArr3[3] = strFriendUid;
                strArr3[4] = str2;
                strArr3[5] = str;
                arrayList.add(strArr3);
            }
        } catch (Throwable th) {
        }
        return arrayList;
    }

    public static String streakMaybeSend(String str) {
        int i;
        long j;
        try {
            SharedPreferences sharedPreferencesSp = sp();
            if (sharedPreferencesSp == null) {
                SLog("maybeSend(" + str + "): NO PREFS");
                return "no prefs";
            }
            if (!(("1".equals(sharedPreferencesSp.getString("streak_auto", "0")) || "1".equals(sharedPreferencesSp.getString("auto_nudge", "0"))) ? true : DEBUG)) {
                SLog("maybeSend(" + str + "): OFF (streak_auto=" + sharedPreferencesSp.getString("streak_auto", "0") + " auto_nudge=" + sharedPreferencesSp.getString("auto_nudge", "0") + ")");
                return "off";
            }
            harvestConvs();
            try {
                String string = sharedPreferencesSp.getString("streak_time", "");
                i = (string == null || string.length() == 0) ? (sharedPreferencesSp.getInt("nudge_h", 20) * 60) + sharedPreferencesSp.getInt("nudge_m", 0) : Integer.parseInt(string);
            } catch (Throwable th) {
                i = 720;
                SLog("maybeSend(" + str + "): time-read err " + th + " -> 12:00");
            }
            Calendar calendar = Calendar.getInstance();
            int i2 = (calendar.get(11) * 60) + calendar.get(12);
            long jLocalDay = localDay();
            try {
                j = Long.parseLong(sharedPreferencesSp.getString("streak_last_day", "0"));
            } catch (Throwable th2) {
                j = 0;
            }
            boolean zEquals = "0".equals(sharedPreferencesSp.getString("streak_target", "0"));
            String string2 = sharedPreferencesSp.getString("streak_sel", "");
            int size = zEquals ? STREAKS.size() : countCsv(string2);
            boolean zStreakHasTemplate = streakHasTemplate();
            SLog("maybeSend(" + str + "): now=" + (i2 / 60) + ":" + String.format(Locale.US, "%02d", Integer.valueOf(i2 % 60)) + " set=" + (i / 60) + ":" + String.format(Locale.US, "%02d", Integer.valueOf(i % 60)) + " lastDay=" + j + " today=" + jLocalDay + " target=" + (zEquals ? "all" : "sel") + " streaks=" + size + " tpl=" + zStreakHasTemplate + " mgr=" + (SEND_MGR != null ? true : DEBUG) + " convStore=" + (CONV_STORE != null ? true : DEBUG));
            if (i2 < i) {
                return "not time yet";
            }
            if (j == jLocalDay) {
                return "already sent today";
            }
            if (!zStreakHasTemplate) {
                SLog("maybeSend(" + str + "): NO TEMPLATE — сначала выбери стикер в 'Автоматизации'");
                return "no template";
            }
            if (size == 0) {
                return "no streaks yet";
            }
            long jCurrentTimeMillis = System.currentTimeMillis();
            long j2 = jCurrentTimeMillis - lastBatchMs;
            if (lastBatchMs != 0 && j2 < BATCH_COOLDOWN_MS) {
                SLog("maybeSend(" + str + "): cooldown (" + (j2 / 1000) + "s<300s) — skip");
                return "cooldown";
            }
            lastBatchMs = jCurrentTimeMillis;
            String strStreakSendAuto = streakSendAuto(zEquals, string2);
            SLog("AUTO-SEND (" + str + ") target=" + (zEquals ? "all" : "selected") + " have=" + size + " -> " + strStreakSendAuto + " [waiting native result]");
            return strStreakSendAuto;
        } catch (Throwable th3) {
            SLog("maybeSend(" + str + "): EXCEPTION " + th3);
            return "err " + th3;
        }
    }

    static void streakPush(Object obj) {
        String[] strArrStreakRow = streakRow(obj);
        if (strArrStreakRow == null) {
            return;
        }
        try {
            STREAKS.put(strArrStreakRow[0], strArrStreakRow);
        } catch (Throwable th) {
        }
    }

    static String[] streakRow(Object obj) {
        int intField;
        long longField;
        try {
            String strValueOf = String.valueOf(XposedHelpers.getObjectField(obj, "convId"));
            if (strValueOf == null || strValueOf.length() == 0 || "null".equals(strValueOf)) {
                return null;
            }
            try {
                intField = XposedHelpers.getIntField(obj, "streak");
            } catch (Throwable th) {
                intField = 0;
            }
            try {
                longField = XposedHelpers.getLongField(obj, "endAt");
            } catch (Throwable th2) {
                longField = 0;
            }
            String strValueOf2 = "";
            try {
                List list = (List) XposedHelpers.getObjectField(obj, "userStreak");
                if (list != null && !list.isEmpty()) {
                    strValueOf2 = String.valueOf(XposedHelpers.getLongField(list.get(0), "uid"));
                }
            } catch (Throwable th3) {
            }
            return new String[]{strValueOf, String.valueOf(intField), String.valueOf(longField), strValueOf2};
        } catch (Throwable th4) {
            return null;
        }
    }

    public static void streakSchedule() {
        schedulerBootstrap();
        scheduleAlarm();
    }

    public static String streakSendAll() {
        int i = 0;
        int i2 = 0;
        for (String[] strArr : STREAKS.values()) {
            i++;
            String strStreakSendOne = streakSendOne(strArr[0]);
            if (strStreakSendOne == null) {
                i2++;
            } else {
                SLog("sendAll fail " + strArr[0] + ": " + strStreakSendOne);
            }
        }
        return "ok " + i2 + " / " + i;
    }

    static String streakSendAuto(boolean z, String str) {
        int i = 0;
        SharedPreferences sharedPreferencesSp = sp();
        if (sharedPreferencesSp == null) {
            return "no prefs";
        }
        long jLocalDay = localDay();
        HashSet<String> hashSetSentToday = sentToday(sharedPreferencesSp, jLocalDay);
        ArrayList<String> arrayListConfiguredStreakTargets = configuredStreakTargets(sharedPreferencesSp);
        int i2 = 0;
        int i3 = 0;
        for (String str2 : arrayListConfiguredStreakTargets) {
            if (hashSetSentToday.contains(str2)) {
                i++;
            } else {
                String strStreakSendOneInternal = streakSendOneInternal(str2, true);
                if (strStreakSendOneInternal == null) {
                    i2++;
                } else {
                    i3++;
                    SLog("auto queue fail " + str2 + ": " + strStreakSendOneInternal);
                }
            }
        }
        if (!arrayListConfiguredStreakTargets.isEmpty() && i == arrayListConfiguredStreakTargets.size()) {
            sharedPreferencesSp.edit().putString("streak_last_day", String.valueOf(jLocalDay)).apply();
        }
        return "queued " + i2 + " / " + arrayListConfiguredStreakTargets.size() + " already=" + i + " failed=" + i3;
    }

    public static String streakSendMany(String str) {
        if (str == null) {
            return "ok 0 / 0";
        }
        int i = 0;
        int i2 = 0;
        for (String str2 : str.split("[\n,]")) {
            String strTrim = str2.trim();
            if (strTrim.length() != 0) {
                i2++;
                String strStreakSendOne = streakSendOne(strTrim);
                if (strStreakSendOne == null) {
                    i++;
                } else {
                    SLog("send fail " + strTrim + ": " + strStreakSendOne);
                }
            }
        }
        return "ok " + i + " / " + i2;
    }

    public static String streakSendOne(String str) {
        return streakSendOneInternal(str, DEBUG);
    }

    static String streakSendOneInternal(String str, boolean z) {
        int i;
        boolean z2 = true;
        if (str != null) {
            try {
                if (str.length() != 0) {
                    CAPTURE_ARMED = DEBUG;
                    SharedPreferences sharedPreferencesSp = sp();
                    if (sharedPreferencesSp == null) {
                        return "нет prefs";
                    }
                    String string = sharedPreferencesSp.getString("streak_tpl_content", null);
                    String string2 = sharedPreferencesSp.getString("streak_tpl_pb", null);
                    sharedPreferencesSp.getString("streak_tpl_scene", "");
                    sharedPreferencesSp.getString("streak_tpl_source", "");
                    sharedPreferencesSp.getString("streak_tpl_transient", "");
                    try {
                        i = Integer.parseInt(sharedPreferencesSp.getString("streak_tpl_type", "0"));
                    } catch (Throwable th) {
                        i = 0;
                    }
                    boolean z3 = (string == null || string.length() <= 0) ? DEBUG : true;
                    if (string2 == null || string2.length() <= 0) {
                        z2 = DEBUG;
                    }
                    if (!z3 && !z2) {
                        return "нет шаблона (сначала запомни стикер)";
                    }
                    ClassLoader classLoader = APP_CL;
                    return classLoader == null ? "нет classloader" : sendViaContentPb(classLoader, sharedPreferencesSp, str, string, string2, i, z);
                }
            } catch (Throwable th2) {
                return "ошибка: " + th2;
            }
        }
        return "нет convId";
    }

    public static String streakStatus() {
        boolean z = DEBUG;
        int size = STREAKS.size();
        boolean zStreakHasTemplate = streakHasTemplate();
        if (SEND_MGR != null) {
            z = true;
        }
        return "streaks=" + size + " tpl=" + zStreakHasTemplate + " handler=" + z;
    }

    public static void streakWake(String str) {
        schedulerBootstrap();
        if (str == null) {
            str = "alarm";
        }
        streakWakeTry(str, 0);
    }

    static void streakWakeTry(String str, int i) {
        long jMin;
        if (i == 0) {
            jMin = 900;
        } else {
            try {
                jMin = Math.min(30000L, 2500 * ((long) i));
            } catch (Throwable th) {
                return;
            }
        }
        new Handler(Looper.getMainLooper()).postDelayed(new Anon1(str, i), jMin);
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

    static String systemRegionKey(String str) {
        if (str == null) {
            return null;
        }
        String lowerCase = str.toLowerCase();
        if (lowerCase.equals("gsm.sim.operator.numeric") || lowerCase.equals("gsm.sim.operator.numeric.2")) {
            return "sim_op";
        }
        if (lowerCase.equals("gsm.operator.numeric") || lowerCase.equals("gsm.operator.numeric.2")) {
            return "net_op";
        }
        if (lowerCase.equals("gsm.sim.operator.iso-country") || lowerCase.equals("gsm.sim.operator.iso-country.2")) {
            return "sim_country";
        }
        if (lowerCase.equals("gsm.operator.iso-country") || lowerCase.equals("gsm.operator.iso-country.2")) {
            return "net_country";
        }
        if (lowerCase.equals("gsm.sim.operator.alpha") || lowerCase.equals("gsm.sim.operator.alpha.2")) {
            return "sim_op_name";
        }
        if (lowerCase.equals("gsm.operator.alpha") || lowerCase.equals("gsm.operator.alpha.2")) {
            return "net_op_name";
        }
        return null;
    }

    static void toast(String str) {
        try {
            new Handler(Looper.getMainLooper()).post(new ToastRun((Context) XposedHelpers.callStaticMethod(Class.forName("android.app.ActivityThread"), "currentApplication", new Object[0]), str));
        } catch (Throwable th) {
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
            boolean zEquals = "1".equals(((Context) XposedHelpers.callStaticMethod(Class.forName("android.app.ActivityThread"), "currentApplication", new Object[0])).getSharedPreferences("ttmod", 0).getString("ghost_typing", "0"));
            return zEquals;
        } catch (Throwable th) {
            return DEBUG;
        }
    }

    static Object unparcel64(ClassLoader classLoader, String str, String str2) {
        if (str == null || str.length() == 0 || str2 == null || str2.length() == 0) {
            return null;
        }
        Parcel parcelObtain = Parcel.obtain();
        try {
            byte[] bArrDecode = Base64.decode(str2, 0);
            parcelObtain.unmarshall(bArrDecode, 0, bArrDecode.length);
            parcelObtain.setDataPosition(0);
            Object objCallMethod = XposedHelpers.callMethod(XposedHelpers.getStaticObjectField(XposedHelpers.findClass(str, classLoader), "CREATOR"), "createFromParcel", new Object[]{parcelObtain});
            parcelObtain.recycle();
            return objCallMethod;
        } catch (Throwable th) {
            try {
                SLog("template unparcel failed: " + th);
                return null;
            } finally {
                parcelObtain.recycle();
            }
        }
    }

    static String urlFrom(Object obj) {
        if (obj == null) {
            return null;
        }
        try {
            List list = (List) XposedHelpers.callMethod(obj, "getUrlList", new Object[0]);
            if (list != null && !list.isEmpty()) {
                return String.valueOf(list.get(0));
            }
        } catch (Throwable th) {
        }
        return null;
    }

    static String urlFromBytes(byte[] bArr) {
        char cCharAt;
        if (bArr == null) {
            return "";
        }
        try {
            String str = new String(bArr, "ISO-8859-1");
            int iIndexOf = str.indexOf("https://");
            if (iIndexOf < 0) {
                return "";
            }
            int i = iIndexOf;
            while (i < str.length() && (cCharAt = str.charAt(i)) >= ' ' && cCharAt <= '~') {
                i++;
            }
            return str.substring(iIndexOf, i);
        } catch (Throwable th) {
            return "";
        }
    }

    static void userPush(Object obj) {
        String strValueOf;
        String str;
        String strValueOf2;
        List list;
        String str2 = "";
        try {
            strValueOf = String.valueOf(XposedHelpers.callMethod(obj, "getUid", new Object[0]));
        } catch (Throwable th) {
            strValueOf = null;
        }
        if (strValueOf != null) {
            try {
                if (strValueOf.length() == 0 || "0".equals(strValueOf) || "null".equals(strValueOf)) {
                    return;
                }
                try {
                    str = (String) XposedHelpers.callMethod(obj, "getDisplayName", new Object[0]);
                } catch (Throwable th2) {
                    str = "";
                }
                if (str == null || str.length() == 0) {
                    str = (String) XposedHelpers.callMethod(obj, "getNickName", new Object[0]);
                }
                try {
                    strValueOf2 = (String) XposedHelpers.callMethod(obj, "getAvatarMediumStr", new Object[0]);
                } catch (Throwable th3) {
                    strValueOf2 = "";
                }
                if (strValueOf2 == null || strValueOf2.length() == 0) {
                    try {
                        Object objCallMethod = XposedHelpers.callMethod(obj, "getAvatarThumb", new Object[0]);
                        if (objCallMethod != null && (list = (List) XposedHelpers.callMethod(objCallMethod, "getUrlList", new Object[0])) != null && !list.isEmpty()) {
                            strValueOf2 = String.valueOf(list.get(0));
                        }
                    } catch (Throwable th4) {
                    }
                }
                if ((str == null || str.length() <= 0) && (strValueOf2 == null || strValueOf2.length() <= 0)) {
                    return;
                }
                ConcurrentHashMap<String, String[]> concurrentHashMap = USERS;
                String[] strArr = new String[2];
                if (str == null) {
                    str = "";
                }
                strArr[0] = str;
                if (strValueOf2 != null) {
                    str2 = strValueOf2;
                }
                strArr[1] = str2;
                concurrentHashMap.put(strValueOf, strArr);
            } catch (Throwable th5) {
            }
        }
    }

    static boolean vpnInterface(String str) {
        if (str == null) {
            return DEBUG;
        }
        String lowerCase = str.toLowerCase(Locale.US);
        int i = (lowerCase.startsWith("tun") || lowerCase.startsWith("tap") || lowerCase.startsWith("ppp") || lowerCase.startsWith("wg") || lowerCase.contains("wireguard") || lowerCase.contains("vpn")) ? 1 : 0;
        return i;
    }

    static boolean wmUrl(String str) {
        int i2 = 1;
        if (str == null || !str.startsWith("http") || (!str.contains("eid=") && !str.contains("/mps/logo/") && !str.contains("logo_type=") && !str.contains("user_text="))) {
            i2 = 0;
        }
        return i2;
    }

    public void handleLoadPackage(XC_LoadPackage.LoadPackageParam loadPackageParam) throws Throwable {
        char c = 6;
        char c2 = 5;
        char c3 = 4;
        String[] strArr = PKGS;
        boolean z = DEBUG;
        for (String str : strArr) {
            if (str.equals(loadPackageParam.packageName)) {
                z = true;
            }
        }
        if (z) {
            ClassLoader classLoader = loadPackageParam.classLoader;
            APP_CL = classLoader;
            MDbg("MadnessXEngine: loaded in " + loadPackageParam.packageName);
            char c4 = 2;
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
            hookEnvironmentChecks(classLoader);
            hookLocation(classLoader);
            try {
                schedulerBootstrap();
            } catch (Throwable th3) {
            }
            try {
                XposedBridge.hookAllMethods(XposedHelpers.findClass("com.ss.android.push.DefaultReceiver", classLoader), "onReceive", new AnchorAlarm());
                MDbg("MadnessXEngine: hooked host alarm anchor");
            } catch (Throwable th4) {
                MDbg("MadnessXEngine: no host alarm anchor (" + th4 + ")");
            }
            String[] strArr2 = VIDEO_CLASSES;
            int length = strArr2.length;
            int i = 0;
            while (i < length) {
                String str2 = strArr2[i];
                String[] strArr3 = new String[8];
                strArr3[0] = "getDownloadAddr";
                strArr3[1] = "getNewDownloadAddr";
                strArr3[c4] = "getUIAlikeDownloadAddr";
                strArr3[3] = "getDownloadNoWatermarkAddr";
                strArr3[c3] = "getCaptionDownloadAddr";
                strArr3[c2] = "getDownloadSuffixLogoAddr";
                strArr3[c] = "getSuffixLogoAddr";
                strArr3[7] = "getDownloadAddrWithoutWatermark";
                for (int i2 = 0; i2 < 8; i2++) {
                    String str3 = strArr3[i2];
                    try {
                        XposedHelpers.findAndHookMethod(str2, classLoader, str3, new Object[]{new NoWatermark(str3)});
                        MDbg("MadnessXEngine: hooked " + str2 + "." + str3);
                    } catch (Throwable th5) {
                    }
                }
                try {
                    XposedHelpers.findAndHookMethod(str2, classLoader, "getMiscDownloadAddrs", new Object[]{new MiscClean()});
                    MDbg("MadnessXEngine: hooked " + str2 + ".getMiscDownloadAddrs");
                } catch (Throwable th6) {
                }
                i++;
                c4 = 2;
                c = 6;
                c2 = 5;
                c3 = 4;
            }
            try {
                Class clsFindClass = XposedHelpers.findClass("com.ss.android.ugc.aweme.share.download.protocol.DefaultWaterMarkAbilityProtocol", classLoader);
                XposedBridge.hookAllMethods(clsFindClass, "LJIIJ", new WmSkipRun());
                XposedBridge.hookAllMethods(clsFindClass, "LIZJ", new WmSkipPaths());
                XposedBridge.hookAllMethods(clsFindClass, "LJIIJJI", new WmSkipPaths());
                MDbg("MadnessXEngine: hooked watermark run LJIIJ + path stamps LIZJ/LJIIJJI (skip stamp)");
            } catch (Throwable th7) {
                MDbg("MadnessXEngine: no watermark run (" + th7 + ")");
            }
            try {
                Class clsFindClass2 = XposedHelpers.findClass("com.ss.android.ugc.aweme.share.download.protocol.DefaultDownloadAbilityProtocol", classLoader);
                XposedBridge.hookAllMethods(clsFindClass2, "LIZJ", new DlUrlClean());
                XposedBridge.hookAllMethods(clsFindClass2, "LJIIIIZZ", new DlUrlClean());
                MDbg("MadnessXEngine: hooked downloader URL (force clean)");
            } catch (Throwable th8) {
                MDbg("MadnessXEngine: no downloader hook (" + th8 + ")");
            }
            try {
                XposedBridge.hookAllMethods(XposedHelpers.findClass("X.025i", classLoader), "decode", new PhotoModeClean());
                MDbg("MadnessXEngine: hooked PhotoModeImage decode (photo no-watermark)");
            } catch (Throwable th9) {
                MDbg("MadnessXEngine: no PhotoModeImage adapter (" + th9 + ")");
            }
            try {
                XposedBridge.hookAllMethods(XposedHelpers.findClass("X.02rT", classLoader), "getUrlList", new UrlListClean());
                MDbg("MadnessXEngine: hooked UrlModel.getUrlList (photo no-watermark)");
            } catch (Throwable th10) {
                MDbg("MadnessXEngine: no UrlModel (" + th10 + ")");
            }
            try {
                Class clsFindClass3 = XposedHelpers.findClass("com.bytedance.retrofit2.client.Request", classLoader);
                XposedBridge.hookAllMethods(clsFindClass3, "getUrl", new PhotoReqClean());
                XposedBridge.hookAllConstructors(clsFindClass3, new PhotoCtorClean());
                MDbg("MadnessXEngine: hooked Request.getUrl+ctor (photo no-watermark)");
            } catch (Throwable th11) {
                MDbg("MadnessXEngine: no Request.getUrl (" + th11 + ")");
            }
            try {
                Class clsFindClass4 = XposedHelpers.findClass("com.ss.android.socialbase.downloader.model.DownloadInfo", classLoader);
                XposedBridge.hookAllMethods(clsFindClass4, "getUrl", new PhotoReqClean());
                XposedBridge.hookAllConstructors(clsFindClass4, new PhotoCtorClean());
                try {
                    XposedBridge.hookAllMethods(clsFindClass4, "setUrl", new PhotoCtorClean());
                } catch (Throwable th12) {
                }
                MDbg("MadnessXEngine: hooked DownloadInfo.getUrl+ctor (photo no-watermark)");
            } catch (Throwable th13) {
                MDbg("MadnessXEngine: no DownloadInfo (" + th13 + ")");
            }
            try {
                mtkClass = XposedHelpers.findClass("mod.MadnessTikTok", classLoader);
                XposedHelpers.findAndHookMethod("android.widget.TextView", classLoader, "setText", new Object[]{CharSequence.class, TextView.BufferType.class, new StatusText()});
                MDbg("MadnessXEngine: hooked TextView.setText (source rewrite)");
            } catch (Throwable th14) {
                MDbg("MadnessXEngine: no setText hook (" + th14 + ")");
            }
            try {
                Class clsFindClass5 = XposedHelpers.findClass("com.ss.android.ugc.aweme.watermark.WaterMarkServiceImpl", classLoader);
                XposedBridge.hookAllMethods(clsFindClass5, "waterMark", new SkipVideoWatermark());
                XposedBridge.hookAllMethods(clsFindClass5, "watermarkForTikTokNow", new SkipVideoWatermark());
                XposedBridge.hookAllMethods(clsFindClass5, "addWaterMarkToImage", new SkipImageWatermark());
                String[] strArr4 = {"addAIPortraitWatermarkToImage", "addAITextImageWaterMarkToImage", "addAiChatWaterMarkToImage"};
                for (int i3 = 0; i3 < 3; i3++) {
                    try {
                        XposedBridge.hookAllMethods(clsFindClass5, strArr4[i3], new SkipImg2());
                    } catch (Throwable th15) {
                    }
                }
                MDbg("MadnessXEngine: hooked WaterMarkServiceImpl (skip watermark)");
            } catch (Throwable th16) {
                MDbg("MadnessXEngine: no WaterMarkServiceImpl (" + th16 + ")");
            }
            try {
                String[] strArr5 = {"getSimCountryIso", "getSimCountryIsoForPhone", "getNetworkCountryIso", "getNetworkCountryIsoForPhone", "getSimOperator", "getSimOperatorNumeric", "getSimOperatorNumericForPhone", "getNetworkOperator", "getNetworkOperatorNumeric", "getNetworkOperatorForPhone", "getIccOperatorNumeric", "getSimOperatorName", "getSimOperatorNameForPhone", "getNetworkOperatorName", "getNetworkOperatorNameForPhone", "getSimCarrierIdName", "getSimSpecificCarrierIdName"};
                int i4 = 0;
                for (int i5 = 17; i4 < i5; i5 = 17) {
                    String str4 = strArr5[i4];
                    try {
                        XposedBridge.hookAllMethods(TelephonyManager.class, str4, new TeleSpoof(regionKey(str4), regionDefault(str4)));
                    } catch (Throwable th17) {
                    }
                    i4++;
                }
                try {
                    XposedBridge.hookAllMethods(TelephonyManager.class, "getSimState", new SimStateSpoof());
                } catch (Throwable th18) {
                }
                try {
                    Class clsFindClass6 = XposedHelpers.findClass("android.telephony.ServiceState", classLoader);
                    String[] strArr6 = {"getOperatorNumeric", "getOperatorAlphaLong", "getOperatorAlphaShort"};
                    for (int i6 = 0; i6 < 3; i6++) {
                        try {
                            XposedBridge.hookAllMethods(clsFindClass6, strArr6[i6], new ServiceStateRegion());
                        } catch (Throwable th19) {
                        }
                    }
                } catch (Throwable th20) {
                }
                hookSubscriptionRegion(classLoader);
                hookSystemRegion();
                hookConfigurationRegion(classLoader);
                MDbg("MadnessXEngine: hooked TelephonyManager + ServiceState + SimState (region spoof)");
            } catch (Throwable th21) {
                MDbg("MadnessXEngine: no TelephonyManager (" + th21 + ")");
            }
            try {
                XposedHelpers.findAndHookMethod("com.ss.android.ugc.aweme.profile.model.User", classLoader, "getUid", new Object[]{new ForceVerifyFields()});
            } catch (Throwable th22) {
                MDbg("MadnessXEngine: no getUid");
            }
            try {
                XposedHelpers.findAndHookMethod("com.ss.android.ugc.aweme.profile.model.User", classLoader, "getCustomVerify", new Object[]{new ForceVerify("customVerify")});
            } catch (Throwable th23) {
            }
            try {
                XposedHelpers.findAndHookMethod("com.ss.android.ugc.aweme.profile.model.User", classLoader, "getEnterpriseVerifyReason", new Object[]{new ForceVerify("enterprise")});
            } catch (Throwable th24) {
            }
            try {
                try {
                    MDbg("MadnessXEngine: hooked verify renderer X.0rc5.1.LJI n=" + sigHook(classLoader, "X.0rc5.1", new RecolorVerify(), new String[]{"LJI"}, new String[]{".Context", ".String", ".String", ".TextView"}, "void"));
                } catch (Throwable th25) {
                    th = th25;
                    MDbg("MadnessXEngine: no verify renderer (" + th + ")");
                }
            } catch (Throwable th26) {
                th = th26;
            }
            try {
                XposedHelpers.findAndHookMethod("com.ss.android.ugc.aweme.profile.model.User", classLoader, "getVerificationType", new Object[]{new ForceVerifyType()});
            } catch (Throwable th27) {
            }
            try {
                Class clsFindClass7 = XposedHelpers.findClass("com.ss.android.ugc.aweme.AccountUserService", classLoader);
                XposedBridge.hookAllMethods(clsFindClass7, "getCurrentUserID", new CaptureUid(classLoader));
                XposedBridge.hookAllMethods(clsFindClass7, "getCurUserId", new CaptureUid(classLoader));
                MDbg("MadnessXEngine: hooked AccountUserService.getCurrentUserID");
            } catch (Throwable th28) {
                MDbg("MadnessXEngine: no AccountUserService (" + th28 + ")");
            }
            try {
                XposedBridge.hookAllMethods(XposedHelpers.findClass("com.ss.android.ugc.profile.platform.business.header.business.info.business.userinfo.base.ProfileUserAccountNameInfoBaseComponent", classLoader), "ks", new ProfileBadge2(classLoader));
                MDbg("MadnessXEngine: hooked profile name component ks");
            } catch (Throwable th29) {
                MDbg("MadnessXEngine: no ProfileNameInfo ks (" + th29 + ")");
            }
            try {
                Class clsFindClass8 = XposedHelpers.findClass("com.bytedance.retrofit2.SsHttpCall", classLoader);
                XposedBridge.hookAllMethods(clsFindClass8, "execute", new NetBlock(DEBUG));
                XposedBridge.hookAllMethods(clsFindClass8, "enqueue", new NetBlock(true));
                MDbg("MadnessXEngine: hooked SsHttpCall for view-report blocking");
            } catch (Throwable th30) {
                MDbg("MadnessXEngine: no SsHttpCall (" + th30 + ")");
            }
            try {
                XposedBridge.hookAllConstructors(XposedHelpers.findClass("com.bytedance.im.core.proto.SendMessageResponseBody", classLoader), new SendRespLog());
                SLog("hooked SendMessageResponseBody (send verdict log)");
            } catch (Throwable th31) {
                SLog("no SendMessageResponseBody (" + th31 + ")");
            }
            try {
                XposedHelpers.findAndHookMethod("X.0g54", classLoader, "LIZ", new Object[]{"X.0g2j", String.class, Object.class, new SendCheckLog()});
                SLog("hooked 0g54.LIZ (send check verdict)");
            } catch (Throwable th32) {
                SLog("no 0g54.LIZ (" + th32 + ")");
            }
            try {
                Class clsFindClass9 = XposedHelpers.findClass("com.ss.android.ugc.aweme.framework.services.ServiceManager", classLoader);
                GhostServiceGrab ghostServiceGrab = new GhostServiceGrab(classLoader);
                String[] strArr7 = {"getService", "bind"};
                for (int i7 = 0; i7 < 2; i7++) {
                    try {
                        XposedBridge.hookAllMethods(clsFindClass9, strArr7[i7], ghostServiceGrab);
                    } catch (Throwable th33) {
                    }
                }
                MDbg("MadnessXEngine: hooked ServiceManager for ghost-online");
            } catch (Throwable th34) {
                MDbg("MadnessXEngine: no ServiceManager for ghost (" + th34 + ")");
            }
            try {
                Class clsFindClass10 = XposedHelpers.findClass("com.ss.android.ugc.aweme.im.typingindicator.timer.TypingStatusSenderTimer", classLoader);
                TypingBlock typingBlock = new TypingBlock();
                int i8 = 0;
                for (Method method : clsFindClass10.getDeclaredMethods()) {
                    if (!Modifier.isStatic(method.getModifiers()) && method.getReturnType() == Void.TYPE) {
                        try {
                            XposedBridge.hookMethod(method, typingBlock);
                            i8++;
                        } catch (Throwable th35) {
                        }
                    }
                }
                MDbg("MadnessXEngine: hooked TypingStatusSenderTimer (" + i8 + " methods)");
            } catch (Throwable th36) {
                MDbg("MadnessXEngine: no TypingStatusSenderTimer (" + th36 + ")");
            }
            try {
                Class clsFindClass11 = XposedHelpers.findClass("X.0OCt", classLoader);
                StreakGrab streakGrab = new StreakGrab();
                try {
                    XposedHelpers.findAndHookMethod(clsFindClass11, "LIZJ", new Object[]{List.class, streakGrab});
                } catch (Throwable th37) {
                    MDbg("MadnessXEngine: no 0OCt.LIZJ (" + th37 + ")");
                }
                try {
                    XposedHelpers.findAndHookMethod(clsFindClass11, "LJIIIIZZ", new Object[]{"com.ss.android.ugc.aweme.im.streak.api.StreakData", String.class, streakGrab});
                } catch (Throwable th38) {
                    MDbg("MadnessXEngine: no 0OCt.LJIIIIZZ (" + th38 + ")");
                }
                SLog("hooked StreakDataManager X.0OCt (streak capture)");
            } catch (Throwable th39) {
                SLog("no StreakDataManager X.0OCt (" + th39 + ")");
            }
            try {
                XposedHelpers.callStaticMethod(XposedHelpers.findClass("mod.MadnessTikTok", classLoader), "mxBind", new Object[]{MadnessXEngine.class});
                SLog("mxBind -> UI ok");
            } catch (Throwable th40) {
                SLog("mxBind fail (" + th40 + ")");
            }
            schedulerBootstrap();
            try {
                Class clsFindClass12 = XposedHelpers.findClass("X.0foC", classLoader);
                XposedBridge.hookAllConstructors(clsFindClass12, new HandlerGrab());
                try {
                    XposedHelpers.findAndHookMethod(clsFindClass12, "LJJJI", new Object[]{"X.0g2j", Boolean.TYPE, "X.06ZU", new SendLog()});
                } catch (Throwable th41) {
                    SLog("no 0foC.LJJJI (" + th41 + ")");
                }
                SLog("hooked SendMsgManager X.0foC.LJJJI (send log + mgr grab)");
            } catch (Throwable th42) {
                SLog("no SendMsgManager X.0foC (" + th42 + ")");
            }
            try {
                Class clsFindClass13 = XposedHelpers.findClass("X.0g7R", classLoader);
                MessageOperatorGrab messageOperatorGrab = new MessageOperatorGrab();
                XposedBridge.hookAllConstructors(clsFindClass13, messageOperatorGrab);
                XposedBridge.hookAllMethods(clsFindClass13, "LJIIJ", messageOperatorGrab);
                SLog("hooked native MessageOperator X.0g7R");
            } catch (Throwable th43) {
                SLog("no MessageOperator X.0g7R (" + th43 + ")");
            }
            try {
                XposedBridge.hookAllConstructors(XposedHelpers.findClass("com.bytedance.im.core.proto.SendMessageRequestBody", classLoader), new ReqLog());
                SLog("hooked SendMessageRequestBody (wire send log)");
            } catch (Throwable th44) {
                SLog("no SendMessageRequestBody (" + th44 + ")");
            }
            try {
                XposedBridge.hookAllConstructors(XposedHelpers.findClass("com.bytedance.im.core.proto.SendMessageP2PRequestBody", classLoader), new ReqLog());
                SLog("hooked SendMessageP2PRequestBody (wire send log)");
            } catch (Throwable th45) {
                SLog("no SendMessageP2PRequestBody (" + th45 + ")");
            }
            try {
                XposedBridge.hookAllConstructors(XposedHelpers.findClass("X.0g1Q", classLoader), new ConvStoreGrab());
                SLog("hooked conv store X.0g1Q");
            } catch (Throwable th46) {
                SLog("no conv store X.0g1Q (" + th46 + ")");
            }
            try {
                Class clsFindClass14 = XposedHelpers.findClass("com.ss.android.ugc.aweme.im.contacts.api.model.IMUser", classLoader);
                UserGrab userGrab = new UserGrab();
                try {
                    XposedHelpers.findAndHookMethod(clsFindClass14, "getDisplayName", new Object[]{userGrab});
                } catch (Throwable th47) {
                    SLog("no IMUser.getDisplayName (" + th47 + ")");
                }
                try {
                    XposedBridge.hookAllConstructors(clsFindClass14, userGrab);
                } catch (Throwable th48) {
                }
                SLog("hooked IMUser (user cache)");
            } catch (Throwable th49) {
                SLog("no IMUser (" + th49 + ")");
            }
            try {
                XposedHelpers.findAndHookMethod("com.ss.android.ugc.aweme.service.CaptionKevaServiceImpl", classLoader, "LJJJJLI", new Object[]{"com.ss.android.ugc.aweme.setting.serverpush.model.PushSettings", new XlateGate()});
                MDbg("MadnessXEngine: hooked CaptionKevaServiceImpl.LJJJJLI (force native comment auto-translate)");
            } catch (Throwable th50) {
                MDbg("MadnessXEngine: no caption keva (" + th50 + ")");
            }
            try {
                XposedHelpers.findAndHookMethod("com.ss.android.ugc.aweme.translation.service.TranslationKevaServiceImpl", classLoader, "LIZIZ", new Object[]{new XlateActive()});
                MDbg("MadnessXEngine: hooked TranslationKevaServiceImpl.LIZIZ (force one-click-translation active)");
            } catch (Throwable th51) {
                MDbg("MadnessXEngine: no translation keva (" + th51 + ")");
            }
            try {
                XposedHelpers.findAndHookMethod("X.09A4", classLoader, "LIZJ", new Object[]{new XlateActive()});
                MDbg("MadnessXEngine: hooked X.09A4.LIZJ (force comment-translate gate)");
            } catch (Throwable th52) {
                MDbg("MadnessXEngine: no 09A4.LIZJ (" + th52 + ")");
            }
            String[] strArr8 = {"X.0lbJ", "X.0lbH", "X.0lyv", "X.0GsD"};
            for (int i9 = 0; i9 < 4; i9++) {
                String str5 = strArr8[i9];
                if (HookUtils.hook(classLoader, str5, "setTranslateClickListener", "X.0lbI", new NativeTranslateListener())) {
                    MDbg("MadnessXEngine: hooked native translate listener " + str5);
                }
                if (HookUtils.hook(classLoader, str5, "setTranslationState", "X.0la7", new NativeTranslateState())) {
                    MDbg("MadnessXEngine: hooked native translate state " + str5);
                }
            }
            try {
                XposedHelpers.findAndHookMethod("androidx.fragment.app.Fragment", classLoader, "onResume", new Object[]{new AnimFragment()});
            } catch (Throwable th53) {
                MDbg("MadnessXEngine: no androidx Fragment (" + th53 + ")");
            }
            try {
                XposedHelpers.findAndHookMethod(Dialog.class, "show", new Object[]{new AnimDialog()});
            } catch (Throwable th54) {
            }
            try {
                XposedHelpers.findAndHookMethod("android.app.Dialog", classLoader, "show", new Object[]{new NativeBlurShow()});
                XposedHelpers.findAndHookMethod("android.app.Dialog", classLoader, "dismiss", new Object[]{new NativeBlurDismiss()});
                try {
                    XposedHelpers.findAndHookMethod("android.app.Dialog", classLoader, "hide", new Object[]{new NativeBlurDismiss()});
                } catch (Throwable th55) {
                }
                MDbg("MadnessXEngine: hooked Dialog show/dismiss (native backdrop blur)");
            } catch (Throwable th56) {
                MDbg("MadnessXEngine: no native-blur hook (" + th56 + ")");
            }
            try {
                XposedHelpers.findAndHookMethod("androidx.fragment.app.Fragment", classLoader, "onResume", new Object[]{new CommentBlurRes()});
                XposedHelpers.findAndHookMethod("androidx.fragment.app.Fragment", classLoader, "onPause", new Object[]{new CommentBlurClear()});
                MDbg("MadnessXEngine: hooked comment-fragment blur");
            } catch (Throwable th57) {
                MDbg("MadnessXEngine: no comment-blur hook (" + th57 + ")");
            }
            try {
                XposedHelpers.findAndHookMethod("androidx.fragment.app.Fragment", classLoader, "onResume", new Object[]{new SidebarFragRes()});
                MDbg("MadnessXEngine: hooked sidebar-fragment inject");
            } catch (Throwable th58) {
                MDbg("MadnessXEngine: no sidebar-frag hook (" + th58 + ")");
            }
            try {
                Class clsFindClass15 = XposedHelpers.findClass("com.ss.android.ugc.profile.business.profile.menu.ProfilePageMenuFragment", classLoader);
                SidebarFragRes sidebarFragRes = new SidebarFragRes();
                try {
                    XposedHelpers.findAndHookMethod(clsFindClass15, "onNodeShow", new Object[]{Bundle.class, sidebarFragRes});
                } catch (Throwable th59) {
                }
                try {
                    XposedHelpers.findAndHookMethod(clsFindClass15, "onViewCreated", new Object[]{View.class, Bundle.class, sidebarFragRes});
                } catch (Throwable th60) {
                }
                try {
                    XposedHelpers.findAndHookMethod(clsFindClass15, "RS", new Object[]{List.class, View.class, sidebarFragRes});
                } catch (Throwable th61) {
                }
                MDbg("MadnessXEngine: hooked ProfilePageMenuFragment lifecycle");
            } catch (Throwable th62) {
                MDbg("MadnessXEngine: no ProfilePageMenuFragment (" + th62 + ")");
            }
            try {
                NoShrink noShrink = new NoShrink();
                XposedHelpers.findAndHookMethod(View.class, "setScaleX", new Object[]{Float.TYPE, noShrink});
                XposedHelpers.findAndHookMethod(View.class, "setScaleY", new Object[]{Float.TYPE, noShrink});
                MDbg("MadnessXEngine: hooked View.setScale (no comment shrink)");
            } catch (Throwable th63) {
                MDbg("MadnessXEngine: no no-shrink hook (" + th63 + ")");
            }
            try {
                Class clsFindClass16 = XposedHelpers.findClass("com.ss.android.ugc.aweme.feed.model.FeedItemList", classLoader);
                XposedBridge.hookAllMethods(clsFindClass16, "getItems", new FeedFilter());
                XposedBridge.hookAllMethods(clsFindClass16, "getAwemeList", new FeedFilter());
                MDbg("MadnessXEngine: hooked FeedItemList (content filter)");
            } catch (Throwable th64) {
                MDbg("MadnessXEngine: no FeedItemList (" + th64 + ")");
            }
            try {
                XposedHelpers.findAndHookMethod(XposedHelpers.findClass("com.ss.android.ugc.aweme.im.sdk.chat.ui.slots.SingleChatMessageStatusReusedSkeletonUIContent", classLoader), "Ir", new Object[]{"X.0g2j", Object.class, new NativeReadStatus()});
                MDbg("MadnessXEngine: hooked native SingleChatMessageStatus...Ir (per-message read status)");
            } catch (Throwable th65) {
                MDbg("MadnessXEngine: no native message read-status hook (" + th65 + ")");
            }
            try {
                XposedHelpers.findAndHookMethod(Activity.class, "onCreate", new Object[]{Bundle.class, new LazyArmCreate()});
                XposedHelpers.findAndHookMethod(Activity.class, "onResume", new Object[]{new CredLazy()});
                MLog("MadnessXEngine: armed Google web-login switch");
            } catch (Throwable th66) {
                MLog("MadnessXEngine: no Activity hooks for google-web (" + th66 + ")");
            }
            try {
                XposedBridge.hookAllMethods(XposedHelpers.findClass("X.0LnE", classLoader), "LIZJ", new SaveDiag("0LnE.LIZJ"));
            } catch (Throwable th67) {
            }
            try {
                XposedBridge.hookAllMethods(XposedHelpers.findClass("X.0Ln6", classLoader), "LJJIJIIJIL", new SaveDiag("0Ln6"));
            } catch (Throwable th68) {
            }
            try {
                XposedBridge.hookAllMethods(XposedHelpers.findClass("X.1FuP", classLoader), "LJJIIJZLJL", new SaveDiag("1FuP"));
            } catch (Throwable th69) {
            }
            MDbg("MadnessXEngine: hooked photo-save chain (0LnE/0Ln6/1FuP)");
        }
    }
}
