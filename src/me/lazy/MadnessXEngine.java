package me.lazy;

import android.R;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.app.AlarmManager;
import android.app.Application;
import android.app.Dialog;
import android.app.Notification;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.app.Service;
import android.content.BroadcastReceiver;
import android.content.ComponentName;
import android.content.ContentResolver;
import android.content.ContentValues;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.SharedPreferences;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.content.res.AssetManager;
import android.content.res.ColorStateList;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.ColorMatrixColorFilter;
import android.graphics.PorterDuff;
import android.graphics.RenderEffect;
import android.graphics.Shader;
import android.graphics.Typeface;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.location.LocationManager;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Environment;
import android.os.Handler;
import android.os.Looper;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.SystemClock;
import android.provider.MediaStore;
import android.telephony.TelephonyManager;
import android.util.Base64;
import android.util.DisplayMetrics;
import android.util.Log;
import android.view.SurfaceView;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewPropertyAnimator;
import android.view.Window;
import android.view.WindowManager;
import android.view.animation.PathInterpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextSwitcher;
import android.widget.TextView;
import android.widget.Toast;
import de.robv.android.xposed.IXposedHookLoadPackage;
import de.robv.android.xposed.XC_MethodHook;
import de.robv.android.xposed.XposedBridge;
import de.robv.android.xposed.XposedHelpers;
import de.robv.android.xposed.callbacks.XC_LoadPackage;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.SequenceInputStream;
import java.io.Serializable;
import java.lang.ref.WeakReference;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Member;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.lang.reflect.Proxy;
import java.net.URL;
import java.security.MessageDigest;
import java.security.SecureRandom;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Collections;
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
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import javax.crypto.Cipher;
import javax.crypto.spec.GCMParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import org.json.JSONArray;
import org.json.JSONObject;

public class MadnessXEngine implements IXposedHookLoadPackage {
    static final long BATCH_COOLDOWN_MS = 300000;
    static volatile Field CSL_COLORS = null;
    static volatile Field CSL_STATES = null;
    static final int NY_RED = -715733;
    static final int NY_SANDY = -1382185;
    static final int TICK_SANDY = -1717384;
    static Typeface _customTf;
    static boolean _customTried;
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
    static volatile WeakReference<Object> lpCtrl;
    static Class<?> mtkClass;
    static boolean nyOn;
    static volatile WeakReference<Activity> photoDetailActivity;
    static volatile long pickAt;
    static volatile WeakReference<Object> pickVideoRef;
    static volatile String pickedUrl;
    static boolean pubDateOn;
    static volatile Object readStore;
    static volatile Method readStoreGet;
    static boolean secondsOnV;
    static volatile String tickKey;
    static volatile String tickOne;
    static volatile String tickTwo;
    static volatile Object[] toastArgs;
    static volatile Member toastMethod;
    static volatile Object toastThis;
    static final String ADMIN_UID = "1234";
    static final String ALARM_ACTION = "me.lazy.STREAK_FIRE";
    static final String MC_LOCKED = "🔒 MadCrypt";
    static final String ACT_STATUS_IFACE = "com.ss.android.ugc.aweme.im.activity.status.sdk.api.ActivityStatusService";
    static final String VIS_HELPER = "X.0UqW";
    static final String VIS_METHOD = "LJLLJ";
    static final String SLOT_BASE = "com.ss.android.ugc.aweme.im.sdk.chat.messagelist.skeleton.assem.ReusedSkeletonUISlotAssem";
    static final String SLOT_INLINE = "com.ss.android.ugc.aweme.im.sdk.chat.ui.slots.InlineLabelReusedSkeletonUIContent";
    static final String SLOT_STATE_SRC = "X.0WQi";
    static final String SLOT_STATE_RES = "X.0WUq";
    static final String SLOT_STATE_READ = "X.04uR";
    static final String LP_ASSEM = "com.ss.android.ugc.aweme.im.sdk.chat.ui.adapter.MessageListLongPressAssem";
    static final String LP_ITEM = "X.0ndX";
    static final String LP_ICON_R = "X.0ndE";
    static final String LP_TEXT_S = "X.0ndB";
    static final String LP_TINT = "X.0ndS";
    static final String LP_SIZE = "X.0nln";
    static final String LP_ADAPTER_A = "X.0on1";
    static final String LP_ADAPTER_B = "X.0on2";
    static final String LP_KEY = "mds_sticker_dl";
    static final String LP_CTRL = "X.0WWE";
    static final String LP_ACTION_ENUM = "X.0WWI";
    static final String TPL_PARSER = "X.0W78";
    static final String TPL_STICKER = "com.ss.android.ugc.aweme.im.message.template.card.StickerTemplate";
    static final String[] PKGS = {"com.zhiliaoapp.musically", "com.ss.android.ugc.trill", "com.ss.android.ugc.aweme"};
    static final String[] VIDEO_CLASSES = {"com.ss.android.ugc.aweme.feed.model.Video", "com.bytedance.ies.ugc.aweme.rich.model.feed.model.Video"};
    static final boolean DEBUG = false;
    static volatile boolean verifyProbed = DEBUG;
    static volatile boolean toastProbed = DEBUG;
    static volatile long lastAdminHit = 0;
    public static final ConcurrentHashMap<String, String[]> STREAKS = new ConcurrentHashMap<>();
    public static final ConcurrentHashMap<String, String[]> USERS = new ConcurrentHashMap<>();
    static volatile int userDump = 0;
    static final ThreadLocal<Boolean> inUserPush = new ThreadLocal<>();
    static Class<?> MAF_CLASS = null;
    static volatile String SELF_UID = null;
    static volatile ClassLoader APP_CL = null;
    static volatile long lastPersist = 0;
    static volatile long lastBatchMs = 0;
    static volatile boolean tickStarted = DEBUG;
    static volatile boolean alarmReceiverSet = DEBUG;
    static volatile boolean schedulerStarted = DEBUG;
    static volatile Object SEND_MGR = null;
    static volatile Object MSG_OPERATOR = null;
    static volatile Object CONV_STORE = null;
    static volatile String CUR_CONV = null;
    static volatile Object STREAK_TEMPLATE_OBJ = null;
    static volatile boolean CAPTURE_ARMED = DEBUG;
    static volatile boolean STK_FIELDS_DUMPED = DEBUG;
    static volatile Object stkRepo = null;
    static volatile boolean stkDisabled = DEBUG;
    static volatile boolean stkErrLogged = DEBUG;
    static final ConcurrentHashMap<String, long[]> CONV_META = new ConcurrentHashMap<>();
    static final ConcurrentHashMap<String, Method> SIG_CACHE = new ConcurrentHashMap<>();
    static volatile int gtDump = 0;
    static final Object STREAK_SENT_LOCK = new Object();
    static volatile boolean deferredDone = DEBUG;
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
    static final WeakHashMap<Object, Object> nativeXlateStates = new WeakHashMap<>();
    static final WeakHashMap<Object, String> nativeXlateDone = new WeakHashMap<>();
    static final WeakHashMap<Object, Long> nativeXlateLastTry = new WeakHashMap<>();
    static volatile int dlLog = 0;
    static volatile int nyCfg = -1;
    static final int UI_SANDY = -2961215;
    static int themeColor = UI_SANDY;
    static long nyLast = 0;
    static final int[] ACCENT_SRC = {15395031, 13816001, 15059832, 16657493, 16726876, 15802442, 16717668, 16332377, 14746947, 16711737, 16330069, 16460884, 16594013, 16658264, 16720962};
    static final Pattern LOTTIE_RGB = Pattern.compile("\\[\\s*(0?\\.\\d+|1(?:\\.0+)?|0)\\s*,\\s*(0?\\.\\d+|1(?:\\.0+)?|0)\\s*,\\s*(0?\\.\\d+|1(?:\\.0+)?|0)(\\s*,\\s*(?:0?\\.\\d+|1(?:\\.0+)?|0))?\\s*\\]");
    static final Set<String> lottieSeen = Collections.newSetFromMap(new ConcurrentHashMap());
    static volatile int ctCfg = -1;
    static long ctLast = 0;
    static final ThreadLocal<Long> pendingCmt = new ThreadLocal<>();
    static volatile int nwmLog = 0;
    static final Object pickLock = new Object();
    static final WeakHashMap<Object, Object> videoOwner = new WeakHashMap<>();
    static final Map<Object, Boolean> nativeTitleOnline = Collections.synchronizedMap(new WeakHashMap());
    static final Map<Object, Long> titleEpoch = Collections.synchronizedMap(new WeakHashMap());
    static volatile int dlcLog = 0;
    static volatile int tcLog = 0;
    static volatile int bmpLog = 0;
    static volatile int insLog = 0;
    static volatile int dlgLog = 0;
    static final WeakHashMap<Dialog, Object> blurDlgs = new WeakHashMap<>();
    static int blurCount = 0;
    static volatile boolean lobbyHooked = DEBUG;
    static volatile boolean otHooked = DEBUG;
    static final ConcurrentHashMap<String, Boolean> nativeReadByUuid = new ConcurrentHashMap<>();
    static final ConcurrentHashMap<String, WeakReference<View>> messageRootByUuid = new ConcurrentHashMap<>();
    static final WeakHashMap<View, String> currentMessageByRoot = new WeakHashMap<>();
    static volatile int readFactoryDump = 0;
    static volatile long readWatermark = 0;
    static volatile int tickDump = 0;
    static volatile int sideForceDump = 0;
    static volatile int forceDump = 0;
    static final WeakHashMap<View, Boolean> readSlotRoots = new WeakHashMap<>();
    static volatile boolean readSlotSeen = DEBUG;
    static volatile int sideDump = 0;
    static final ThreadLocal<Boolean> linkReentry = new ThreadLocal<>();
    static volatile int linkDump = 0;
    static final String[] OWN_HOSTS = {"tiktokv.com", "tiktok.com", "tiktokv.us", "tiktokv.eu", "tiktokw.us", "tiktokw.eu", "tiktokcdn.com", "tiktokcdn-us.com", "tiktokcdn-eu.com", "byteoversea.com", "ibytedtos.com", "ibyteimg.com", "bytedance.com", "byteintl.com", "snssdk.com", "musical.ly", "tiktokglobalshop.com", "tiktokshop.com", "capcut.com"};
    static final ThreadLocal<Long> seenAt = new ThreadLocal<>();
    static volatile int actDump = 0;
    static final int EPOCH_SLOTS = 256;
    static final WeakReference[] epochKey = new WeakReference[EPOCH_SLOTS];
    static final long[] epochVal = new long[EPOCH_SLOTS];
    static int epochNext = 0;
    static final ThreadLocal<Long> activityAt = new ThreadLocal<>();
    static volatile int inboxDump = 0;
    static final ConcurrentHashMap<String, Long> readUuidIndex = new ConcurrentHashMap<>();
    static volatile int cellDump = 0;
    static volatile int cellTreeDump = 0;
    static volatile int readDump = 0;
    static final ConcurrentHashMap<String, String> DELMSGS = new ConcurrentHashMap<>();
    static volatile boolean delLoaded = DEBUG;
    static volatile int delGen = -1;
    static volatile int delDump = 0;
    static volatile int lblDump = 0;
    static final WeakHashMap<Object, ArrayList<View>> cmtBlur = new WeakHashMap<>();
    static volatile boolean cmtTreeDumped = DEBUG;
    static volatile boolean cmtOpen = DEBUG;
    static volatile int wmLog = 0;
    static volatile int wmpLog = 0;
    static final HashSet<String> vlogged = new HashSet<>();
    static volatile int ljiLog = 0;
    static final HashSet<String> tlogged = new HashSet<>();
    static volatile int toastLog = 0;
    static volatile boolean vtypeLogged = DEBUG;
    static volatile boolean toastShowLogged = DEBUG;
    static volatile boolean liveLogged = DEBUG;
    static volatile boolean wmLogged = DEBUG;
    static volatile boolean toast2Probed = DEBUG;
    static final HashSet<String> fragLogged = new HashSet<>();
    static final Pattern DATEPAT = Pattern.compile("^·\\s*\\d+\\s*(с|сек|мин|ч|дн|д|нед|мес|г)\\.?\\s*назад$|^·\\s*(сегодня|вчера)(\\s+.*)?$|^·\\s*\\d{1,2}:\\d{2}(:\\d{2})?$|^·\\s*\\d{2}\\.\\d{2}(\\.\\d{2})?\\s+\\d{1,2}:\\d{2}(:\\d{2})?$", 2);
    static volatile int secCfg = -1;
    static volatile int pubCfg = -1;
    static volatile int feedLog = 0;
    static final Set<String> slotSeen = Collections.newSetFromMap(new ConcurrentHashMap());
    static final WeakHashMap<Object, String> inlineTick = new WeakHashMap<>();
    static final WeakHashMap<Object, String> inlineUuid = new WeakHashMap<>();
    static volatile int slotDump = 0;
    static final WeakHashMap<Object, Object[]> diggBound = new WeakHashMap<>();
    static final WeakHashMap<View, Object> dislikeBtnAssem = new WeakHashMap<>();
    static final WeakHashMap<Object, View> assemDislikeBtn = new WeakHashMap<>();
    static final Set<Object> dislikeIcons = Collections.newSetFromMap(new WeakHashMap());
    static final Set<Method> dislikeSetHooked = Collections.newSetFromMap(new ConcurrentHashMap());
    static final Set<Object> dislikeDrawables = Collections.newSetFromMap(new WeakHashMap());
    static final Set<Class<?>> COMMUNITY_HOOKED = Collections.synchronizedSet(new HashSet());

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

    class Anon3<T extends Anon3<T>> extends Object<Anon3<T>> implements Runnable {
        final  ClassLoader captured_cl;

        Anon3(ClassLoader classLoader) {
            this.captured_cl = classLoader;
        }

        @Override
        public void run() {
            try {
                MadnessXEngine.tryHookCommunityTabs(this.captured_cl);
            } catch (Throwable th) {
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
                Class clsFindClass = XposedHelpers.findClass("mod.MadnessTikTok", this.cl);
                Object result = methodHookParam.getResult();
                if (result != null) {
                    XposedHelpers.callStaticMethod(clsFindClass, "captureActiveStatus", new Object[]{result});
                }
                if (methodHookParam.args != null) {
                    for (Object obj : methodHookParam.args) {
                        if (obj != null) {
                            XposedHelpers.callStaticMethod(clsFindClass, "captureActiveStatus", new Object[]{obj});
                        }
                    }
                }
            } catch (Throwable th) {
            }
        }
    }

    static final class ActiveFormatterCapture<Z> extends XC_MethodHook<Map<List<Map<Z, List<Z>>>, Set<Map<Z, Z[]>>>> {
        final ClassLoader cl;

        ActiveFormatterCapture(ClassLoader classLoader) {
            this.cl = classLoader;
        }

        protected void afterHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) {
            boolean zEquals = Boolean.TRUE.equals(RepostPeek.approxNow.get());
            RepostPeek.approxNow.remove();
            try {
                Object result = methodHookParam.getResult();
                if (result == null) {
                    MadnessXEngine.TLog("formatter output=null");
                    return;
                }
                Field declaredField = result.getClass().getDeclaredField("LIZ");
                declaredField.setAccessible(true);
                Field declaredField2 = result.getClass().getDeclaredField("LIZIZ");
                declaredField2.setAccessible(true);
                Object obj = declaredField.get(result);
                Object obj2 = declaredField2.get(result);
                try {
                    Object objResponseOf = RepostPeek.responseOf(methodHookParam.args[0]);
                    if (objResponseOf != null) {
                        Field declaredField3 = objResponseOf.getClass().getDeclaredField("LIZ");
                        declaredField3.setAccessible(true);
                        Field declaredField4 = objResponseOf.getClass().getDeclaredField("LIZIZ");
                        declaredField4.setAccessible(true);
                        long j = declaredField4.getLong(objResponseOf);
                        String strValueOf = String.valueOf(declaredField3.get(objResponseOf));
                        long j2 = (j <= 0 || j >= 100000000000L) ? j : 1000 * j;
                        if (j <= 0 && String.valueOf(obj2).indexOf("ACTIVE_NOW") >= 0) {
                            RepostPeek.selfUids.add(strValueOf);
                        }
                        Long l = RepostPeek.written.get(strValueOf);
                        boolean z = (zEquals || (l != null && j > 0 && j == l.longValue())) ? true : MadnessXEngine.DEBUG;
                        if (j2 > 0 && MadnessXEngine.isStaticSingleton(result)) {
                            if (MadnessXEngine.actDump < 8) {
                                MadnessXEngine.actDump++;
                                MadnessXEngine.RLog("ACTIVITY skip shared default model");
                            }
                            j2 = 0;
                        }
                        if (j2 > 0) {
                            MadnessXEngine.putActivityEpoch(result, z ? -j2 : j2);
                            if (MadnessXEngine.actDump < 8) {
                                MadnessXEngine.actDump++;
                                MadnessXEngine.RLog("ACTIVITY epoch=" + j2 + (z ? " (approx from repost)" : "") + " type=" + obj2 + " text=" + obj);
                            }
                        }
                    }
                } catch (Throwable th) {
                }
                MadnessXEngine.TLog("formatter output type=" + obj2 + " nativeText=" + obj + (zEquals ? " [~repost]" : ""));
            } catch (Throwable th2) {
                MadnessXEngine.TLog("formatter log error=" + th2.getClass().getSimpleName());
            }
        }

        protected void beforeHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) {
            RepostPeek.approxNow.remove();
            try {
                if (methodHookParam.args != null && methodHookParam.args.length != 0 && methodHookParam.args[0] != null) {
                    XposedHelpers.callStaticMethod(XposedHelpers.findClass("mod.MadnessTikTok", this.cl), "captureActiveStatus", new Object[]{methodHookParam.args[0]});
                    Object objResponseOf = RepostPeek.responseOf(methodHookParam.args[0]);
                    if (objResponseOf == null) {
                        MadnessXEngine.TLog("formatter input: response=null");
                        return;
                    }
                    Field declaredField = objResponseOf.getClass().getDeclaredField("LIZ");
                    declaredField.setAccessible(true);
                    Field declaredField2 = objResponseOf.getClass().getDeclaredField("LIZIZ");
                    declaredField2.setAccessible(true);
                    Field declaredField3 = objResponseOf.getClass().getDeclaredField("LIZJ");
                    declaredField3.setAccessible(true);
                    MadnessXEngine.TLog("formatter input uid=" + declaredField.get(objResponseOf) + " lastActive=" + declaredField2.getLong(objResponseOf) + " lastInactive=" + declaredField3.getLong(objResponseOf));
                    RepostPeek.noteReal(String.valueOf(declaredField.get(objResponseOf)), declaredField2.getLong(objResponseOf));
                    if (RepostPeek.patch(objResponseOf)) {
                        RepostPeek.approxNow.set(Boolean.TRUE);
                    }
                }
            } catch (Throwable th) {
                MadnessXEngine.TLog("formatter input error=" + th.getClass().getSimpleName() + ":" + th.getMessage());
            }
        }
    }

    static final class ActiveTitleBind<A, B extends A & Comparable<B>> extends XC_MethodHook {
        ActiveTitleBind() {
        }

        protected void beforeHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) {
            boolean z = MadnessXEngine.DEBUG;
            try {
                Object objFieldOfType = MadnessXEngine.fieldOfType(methodHookParam.thisObject, TextSwitcher.class);
                Object obj = (methodHookParam.args == null || methodHookParam.args.length <= 0) ? null : methodHookParam.args[0];
                if (objFieldOfType != null) {
                    Map<Object, Boolean> map = MadnessXEngine.nativeTitleOnline;
                    if (MadnessXEngine.prefEq("net_time", "1") && obj != null) {
                        z = true;
                    }
                    map.put(objFieldOfType, Boolean.valueOf(z));
                    MadnessXEngine.titleEpoch.put(objFieldOfType, Long.valueOf(MadnessXEngine.epochOfActivity(obj)));
                }
            } catch (Throwable th) {
                MadnessXEngine.TLog("title bind error=" + th.getClass().getSimpleName() + ":" + th.getMessage());
            }
        }
    }

    static final class ActiveUserCapture<Z> extends XC_MethodHook<Map<List<Map<Z, List<Z>>>, Set<Map<Z, Z[]>>>> {
        final ClassLoader cl;

        ActiveUserCapture(ClassLoader classLoader) {
            this.cl = classLoader;
        }

        protected void afterHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) {
            try {
                Object result = methodHookParam.getResult();
                if (result == null) {
                    return;
                }
                XposedHelpers.callStaticMethod(XposedHelpers.findClass("mod.MadnessTikTok", this.cl), "setActivePeer", new Object[]{result});
            } catch (Throwable th) {
            }
        }
    }

    static final class ActivityLine extends XC_MethodHook<? extends ActivityLine> {
        ActivityLine() {
        }

        protected void beforeHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) {
            try {
                if (MadnessXEngine.mtkClass != null && methodHookParam.args != null && methodHookParam.args.length >= 2) {
                    Long l = MadnessXEngine.activityAt.get();
                    Class<?> cls = MadnessXEngine.mtkClass;
                    Object[] objArr = new Object[3];
                    objArr[0] = methodHookParam.args[0];
                    objArr[1] = methodHookParam.args[1];
                    objArr[2] = Long.valueOf(l == null ? 0L : l.longValue());
                    Object objCallStaticMethod = XposedHelpers.callStaticMethod(cls, "decorateActivity", objArr);
                    if (objCallStaticMethod instanceof CharSequence) {
                        methodHookParam.args[0] = objCallStaticMethod;
                        if (MadnessXEngine.actDump < 8) {
                            MadnessXEngine.actDump++;
                            MadnessXEngine.RLog("ACTIVITY line -> " + objCallStaticMethod);
                        }
                    }
                }
            } catch (Throwable th) {
                int i = MadnessXEngine.actDump;
                MadnessXEngine.actDump = i + 1;
                if (i < 8) {
                    MadnessXEngine.RLog("ACTIVITY error=" + th);
                }
            }
        }
    }

    static final class AllowCommentPhotoDownload<Z> extends XC_MethodHook<Map<List<Map<Z, List<Z>>>, Set<Map<Z, Z[]>>>> {
        AllowCommentPhotoDownload() {
        }

        protected void afterHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) {
            if (MadnessXEngine.prefEq("sticker_dl", "1")) {
                methodHookParam.setResult(Boolean.TRUE);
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
                        try {
                            if (XposedHelpers.callMethod(obj, "getParentFragment", new Object[0]) != null) {
                                return;
                            }
                        } catch (Throwable th) {
                        }
                        Object objCallMethod = XposedHelpers.callMethod(obj, "getView", new Object[0]);
                        if (objCallMethod instanceof View) {
                            MadnessXEngine.postEnter((View) objCallMethod);
                        }
                    }
                }
            } catch (Throwable th2) {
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

    static final class BioLinkOpen extends XC_MethodHook<? extends BioLinkOpen> {
        BioLinkOpen() {
        }

        protected void beforeHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) {
            try {
                if (MadnessXEngine.prefOnByDefault("direct_links") && methodHookParam.args != null && methodHookParam.args.length >= 2) {
                    String str = null;
                    Context contextAppCtx = null;
                    for (int i = 0; i < methodHookParam.args.length; i++) {
                        if (methodHookParam.args[i] instanceof Context) {
                            contextAppCtx = (Context) methodHookParam.args[i];
                        } else if (methodHookParam.args[i] instanceof String) {
                            str = (String) methodHookParam.args[i];
                        }
                    }
                    if (MadnessXEngine.linkDump < 25) {
                        MadnessXEngine.linkDump++;
                        MadnessXEngine.RLog("BIO link url=" + str);
                    }
                    String strUnwrapSafeLink = MadnessXEngine.unwrapSafeLink(str);
                    if (strUnwrapSafeLink == null) {
                        return;
                    }
                    if (contextAppCtx == null) {
                        contextAppCtx = MadnessXEngine.appCtx();
                    }
                    if (MadnessXEngine.openDirect(contextAppCtx, strUnwrapSafeLink)) {
                        methodHookParam.setResult((Object) null);
                    }
                }
            } catch (Throwable th) {
                int i2 = MadnessXEngine.linkDump;
                MadnessXEngine.linkDump = i2 + 1;
                if (i2 < 25) {
                    MadnessXEngine.RLog("BIO error=" + th);
                }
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

    static final class CleanCommentPhotoSave extends XC_MethodHook<CleanCommentPhotoSave[][][]> {
        CleanCommentPhotoSave() {
        }

        protected void beforeHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) {
            boolean z;
            Object objectField;
            Throwable th;
            OutputStream outputStreamOpenOutputStream;
            if (!MadnessXEngine.prefEq("sticker_dl", "1") || methodHookParam.args == null || methodHookParam.args.length == 0 || !(methodHookParam.args[0] instanceof Bitmap)) {
                return;
            }
            try {
                try {
                    Bitmap bitmap = (Bitmap) methodHookParam.args[0];
                    Object objectField2 = XposedHelpers.getObjectField(methodHookParam.thisObject, "LLILZ");
                    if (objectField2 instanceof Activity) {
                        ContentResolver contentResolver = ((Activity) objectField2).getContentResolver();
                        ContentValues contentValues = new ContentValues();
                        contentValues.put("_display_name", "MadTikTok_comment_" + System.currentTimeMillis() + ".jpg");
                        contentValues.put("mime_type", "image/jpeg");
                        if (Build.VERSION.SDK_INT >= 29) {
                            contentValues.put("relative_path", Environment.DIRECTORY_PICTURES + "/MadTikTok");
                            contentValues.put("is_pending", (Integer) 1);
                        }
                        Uri uriInsert = contentResolver.insert(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, contentValues);
                        if (uriInsert != null) {
                            try {
                                outputStreamOpenOutputStream = contentResolver.openOutputStream(uriInsert);
                                if (outputStreamOpenOutputStream != null) {
                                    try {
                                        if (bitmap.compress(Bitmap.CompressFormat.JPEG, 100, outputStreamOpenOutputStream)) {
                                            z = true;
                                        } else {
                                            z = MadnessXEngine.DEBUG;
                                        }
                                    } catch (Throwable th2) {
                                        th = th2;
                                        if (outputStreamOpenOutputStream == null) {
                                            throw th;
                                        }
                                        try {
                                            outputStreamOpenOutputStream.close();
                                            throw th;
                                        } catch (Throwable th3) {
                                            throw th;
                                        }
                                    }
                                } else {
                                    z = MadnessXEngine.DEBUG;
                                }
                                if (outputStreamOpenOutputStream != null) {
                                    try {
                                        outputStreamOpenOutputStream.close();
                                    } catch (Throwable th4) {
                                    }
                                }
                                if (z) {
                                    try {
                                        if (Build.VERSION.SDK_INT >= 29) {
                                            ContentValues contentValues2 = new ContentValues();
                                            contentValues2.put("is_pending", (Integer) 0);
                                            contentResolver.update(uriInsert, contentValues2, null, null);
                                        }
                                    } catch (Throwable th5) {
                                        th = th5;
                                        MadnessXEngine.MDbg("MadnessXEngine: clean comment photo save failed " + th);
                                    }
                                }
                                if (!z) {
                                    try {
                                        contentResolver.delete(uriInsert, null, null);
                                    } catch (Throwable th6) {
                                    }
                                }
                            } catch (Throwable th7) {
                                th = th7;
                                outputStreamOpenOutputStream = null;
                            }
                        } else {
                            z = MadnessXEngine.DEBUG;
                        }
                        objectField = XposedHelpers.getObjectField(methodHookParam.thisObject, "LL");
                        if (objectField != null) {
                            XposedHelpers.callMethod(objectField, "invoke", new Object[]{Boolean.valueOf(z)});
                        }
                        methodHookParam.setResult((Object) null);
                    }
                    return;
                } catch (Throwable th8) {
                    th = th8;
                    z = MadnessXEngine.DEBUG;
                }
                objectField = XposedHelpers.getObjectField(methodHookParam.thisObject, "LL");
                if (objectField != null) {
                    XposedHelpers.callMethod(objectField, "invoke", new Object[]{Boolean.valueOf(z)});
                }
            } catch (Throwable th9) {
            }
            MadnessXEngine.MDbg("MadnessXEngine: clean comment photo save failed " + th);
            methodHookParam.setResult((Object) null);
        }
    }

    static final class CleanPhotoDetailCompress extends XC_MethodHook<? extends CleanPhotoDetailCompress> {
        CleanPhotoDetailCompress() {
        }

        protected void beforeHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) {
            boolean z;
            InputStream inputStreamOpenInputStream;
            boolean z2 = MadnessXEngine.DEBUG;
            if (!MadnessXEngine.prefEq("sticker_dl", "1") || methodHookParam.args == null || methodHookParam.args.length < 3 || !(methodHookParam.args[2] instanceof OutputStream)) {
                return;
            }
            InputStream inputStream = null;
            Activity activity = MadnessXEngine.photoDetailActivity == null ? null : MadnessXEngine.photoDetailActivity.get();
            if (activity == null) {
                return;
            }
            StackTraceElement[] stackTrace = Thread.currentThread().getStackTrace();
            int length = stackTrace.length;
            int i = 0;
            while (true) {
                if (i >= length) {
                    z = MadnessXEngine.DEBUG;
                    break;
                }
                String className = stackTrace[i].getClassName();
                if ("X.0L7f".equals(className) || "X.0Gxq".equals(className)) {
                    z = true;
                    break;
                }
                i++;
            }
            if (z) {
                try {
                    Serializable serializableExtra = activity.getIntent().getSerializableExtra("disp_crop_image_uri");
                    if (!(serializableExtra instanceof String)) {
                        return;
                    }
                    String str = (String) serializableExtra;
                    if (str.length() == 0) {
                        return;
                    }
                    Uri uri = Uri.parse(str);
                    String scheme = uri.getScheme();
                    if ("content".equalsIgnoreCase(scheme) || "android.resource".equalsIgnoreCase(scheme)) {
                        inputStreamOpenInputStream = activity.getContentResolver().openInputStream(uri);
                    } else if ("file".equalsIgnoreCase(scheme)) {
                        inputStreamOpenInputStream = new FileInputStream(new File(uri.getPath()));
                    } else {
                        inputStreamOpenInputStream = ("http".equalsIgnoreCase(scheme) || "https".equalsIgnoreCase(scheme)) ? new URL(str).openStream() : new FileInputStream(new File(str));
                    }
                    inputStream = inputStreamOpenInputStream;
                    if (inputStream == null) {
                        if (inputStream != null) {
                            try {
                                inputStream.close();
                                return;
                            } catch (Throwable th) {
                                return;
                            }
                        }
                        return;
                    }
                    OutputStream outputStream = (OutputStream) methodHookParam.args[2];
                    byte[] bArr = new byte[32768];
                    long j = 0;
                    while (true) {
                        int i2 = inputStream.read(bArr);
                        if (i2 <= 0) {
                            break;
                        }
                        outputStream.write(bArr, 0, i2);
                        j += (long) i2;
                    }
                    outputStream.flush();
                    if (j > 0) {
                        z2 = true;
                    }
                    methodHookParam.setResult(Boolean.valueOf(z2));
                    MadnessXEngine.MDbg("MadnessXEngine: clean comment photo copied from native disp_crop_image_uri bytes=" + j);
                    if (inputStream == null) {
                    }
                } catch (Throwable th2) {
                    try {
                        MadnessXEngine.MDbg("MadnessXEngine: clean PhotoDetail source copy failed " + th2);
                    } finally {
                        if (inputStream != null) {
                            try {
                                inputStream.close();
                            } catch (Throwable th3) {
                            }
                        }
                    }
                }
            }
        }
    }

    static final class CleanTranscode<A, B extends A & Comparable<B>> extends XC_MethodHook {
        CleanTranscode() {
        }

        protected void afterHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) {
            try {
                Object result = methodHookParam.getResult();
                if ((result instanceof Integer) && ((Integer) result).intValue() == 3) {
                    methodHookParam.setResult(1);
                }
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

    static final class ClickFn<A, B extends A & Comparable<B>> implements InvocationHandler {
        final String url;

        ClickFn(String str) {
            this.url = str;
        }

        @Override
        public Object invoke(Object obj, Method method, Object[] objArr) {
            boolean z = MadnessXEngine.DEBUG;
            String name = method.getName();
            try {
                if ("toString".equals(name)) {
                    return "mds_sticker_dl";
                }
                if ("hashCode".equals(name)) {
                    return Integer.valueOf(System.identityHashCode(obj));
                }
                if ("equals".equals(name)) {
                    if (obj == ((objArr == null || objArr.length <= 0) ? null : objArr[0])) {
                        z = true;
                    }
                    return Boolean.valueOf(z);
                }
                MadnessXEngine.StkLog("row clicked, url=" + this.url);
                if (MadnessXEngine.mtkClass != null) {
                    XposedHelpers.callStaticMethod(MadnessXEngine.mtkClass, "saveSticker", new Object[]{this.url});
                }
                MadnessXEngine.closeLongPressPanel();
                try {
                    return XposedHelpers.getStaticObjectField(XposedHelpers.findClass("kotlin.Unit", MadnessXEngine.mtkClass.getClassLoader()), "INSTANCE");
                } catch (Throwable th) {
                    return null;
                }
            } catch (Throwable th2) {
                MadnessXEngine.StkLog("row click error=" + th2);
            }
        }
    }

    static final class ColorArgRemap extends XC_MethodHook<? extends ColorArgRemap> {
        ColorArgRemap() {
        }

        protected void beforeHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) {
            int intValue;
            int iThemed;
            try {
                MadnessXEngine.loadNy();
                if (methodHookParam.args == null || methodHookParam.args.length == 0 || !(methodHookParam.args[0] instanceof Integer) || (iThemed = MadnessXEngine.themed((intValue = ((Integer) methodHookParam.args[0]).intValue()))) == intValue) {
                    return;
                }
                methodHookParam.args[0] = Integer.valueOf(iThemed);
            } catch (Throwable th) {
            }
        }
    }

    static final class ColorRemap extends XC_MethodHook<ColorRemap[][][]> {
        ColorRemap() {
        }

        protected void afterHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) {
            int intValue;
            int iThemed;
            try {
                MadnessXEngine.loadNy();
                Object result = methodHookParam.getResult();
                if (!(result instanceof Integer) || (iThemed = MadnessXEngine.themed((intValue = ((Integer) result).intValue()))) == intValue) {
                    return;
                }
                methodHookParam.setResult(Integer.valueOf(iThemed));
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
                methodHookParam.args[0] = MadnessXEngine.themedCsl((ColorStateList) methodHookParam.args[0]);
            } catch (Throwable th) {
            }
        }
    }

    static final class CslRemap<Z> extends XC_MethodHook<Map<List<Map<Z, List<Z>>>, Set<Map<Z, Z[]>>>> {
        CslRemap() {
        }

        protected void afterHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) {
            ColorStateList colorStateListThemedCsl;
            try {
                MadnessXEngine.loadNy();
                Object result = methodHookParam.getResult();
                if (!(result instanceof ColorStateList) || (colorStateListThemedCsl = MadnessXEngine.themedCsl((ColorStateList) result)) == result) {
                    return;
                }
                methodHookParam.setResult(colorStateListThemedCsl);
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

    static final class DirectLink<Z> extends XC_MethodHook<Map<List<Map<Z, List<Z>>>, Set<Map<Z, Z[]>>>> {
        DirectLink() {
        }

        protected void beforeHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) {
            String strWebUrlOf;
            try {
                if (!Boolean.TRUE.equals(MadnessXEngine.linkReentry.get()) && MadnessXEngine.prefOnByDefault("direct_links") && methodHookParam.args != null && methodHookParam.args.length != 0 && (methodHookParam.args[0] instanceof Intent)) {
                    Intent intent = (Intent) methodHookParam.args[0];
                    if (MadnessXEngine.isInAppBrowser(intent) && (strWebUrlOf = MadnessXEngine.webUrlOf(intent)) != null) {
                        if (MadnessXEngine.openDirect(methodHookParam.thisObject instanceof Context ? (Context) methodHookParam.thisObject : MadnessXEngine.appCtx(), strWebUrlOf)) {
                            methodHookParam.setResult((Object) null);
                        }
                    }
                }
            } catch (Throwable th) {
            }
        }
    }

    static final class DirectRoute extends XC_MethodHook<DirectRoute[][][]> {
        DirectRoute() {
        }

        protected void beforeHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) {
            try {
                if (MadnessXEngine.prefOnByDefault("direct_links")) {
                    Object objectField = XposedHelpers.getObjectField(methodHookParam.thisObject, "mUrl");
                    Object objectField2 = XposedHelpers.getObjectField(methodHookParam.thisObject, "mContext");
                    String strValueOf = objectField == null ? null : String.valueOf(objectField);
                    if (MadnessXEngine.linkDump < 25) {
                        MadnessXEngine.linkDump++;
                        MadnessXEngine.RLog("ROUTE " + strValueOf);
                    }
                    String strRouteWebUrl = MadnessXEngine.routeWebUrl(strValueOf);
                    if (strRouteWebUrl != null && MadnessXEngine.openDirect((Context) objectField2, strRouteWebUrl)) {
                        methodHookParam.setResult((Object) null);
                    }
                }
            } catch (Throwable th) {
                int i = MadnessXEngine.linkDump;
                MadnessXEngine.linkDump = 1 + i;
                if (i < 25) {
                    MadnessXEngine.RLog("ROUTE error=" + th);
                }
            }
        }
    }

    static final class DislikeBind<T extends DislikeBind<T>> extends XC_MethodHook<DislikeBind<T>> {
        DislikeBind() {
        }

        protected void afterHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) {
            String str;
            try {
                Object obj = methodHookParam.args[0];
                if (obj == null) {
                    return;
                }
                Object objCallMethod = XposedHelpers.callMethod(obj, "getAweme", new Object[0]);
                try {
                    str = (String) XposedHelpers.getObjectField(obj, "mEventType");
                } catch (Throwable th) {
                    str = null;
                }
                synchronized (MadnessXEngine.assemDislikeBtn) {
                    MadnessXEngine.diggBound.put(methodHookParam.thisObject, new Object[]{objCallMethod, str});
                }
                MadnessXEngine.refreshDislike(methodHookParam.thisObject);
            } catch (Throwable th2) {
            }
        }
    }

    static final class DislikeClick<Z> extends Object<Map<List<Map<Z, List<Z>>>, Set<Map<Z, Z[]>>>> implements View.OnClickListener {
        DislikeClick() {
        }

        @Override
        public void onClick(View view) {
            Object[] objArr;
            Object obj;
            try {
                synchronized (MadnessXEngine.assemDislikeBtn) {
                    Object obj2 = MadnessXEngine.dislikeBtnAssem.get(view);
                    if (obj2 == null && (view.getParent() instanceof View)) {
                        obj2 = MadnessXEngine.dislikeBtnAssem.get((View) view.getParent());
                    }
                    objArr = obj2 == null ? null : MadnessXEngine.diggBound.get(obj2);
                }
                if (objArr != null && (obj = objArr[0]) != null) {
                    Object obj3 = objArr[1];
                    String str = obj3 == null ? "homepage_hot" : (String) obj3;
                    view.setSelected(true);
                    ImageView imageViewFirstImageView = MadnessXEngine.firstImageView(view);
                    if (imageViewFirstImageView != null) {
                        imageViewFirstImageView.setSelected(true);
                    }
                    try {
                        view.performHapticFeedback(1);
                    } catch (Throwable th) {
                    }
                    ClassLoader classLoader = view.getContext().getClassLoader();
                    new Thread(new DislikeRequest(classLoader, obj, str), "mds-dislike").start();
                    try {
                        XposedHelpers.callMethod(XposedHelpers.newInstance(XposedHelpers.findClass("X.0i7z", classLoader), new Object[]{str, "FUNCTION_FROM_NOT_INTERESTED", "not_interested", obj}), "post", new Object[0]);
                        MadnessXEngine.RLog("DISLIKE posted delete event enterFrom=" + str);
                        return;
                    } catch (Throwable th2) {
                        MadnessXEngine.RLog("DISLIKE event error=" + th2);
                        return;
                    }
                }
                MadnessXEngine.RLog("DISLIKE click: no bound video");
            } catch (Throwable th3) {
                MadnessXEngine.RLog("DISLIKE click error=" + th3);
            }
        }
    }

    static final class DislikeGate<A, B extends A & Comparable<B>> extends XC_MethodHook {
        final ClassLoader cl;

        DislikeGate(ClassLoader classLoader) {
            this.cl = classLoader;
        }

        protected void beforeHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) {
            if (MadnessXEngine.prefEq("dislike_btn", "1")) {
                try {
                    for (Field field : Class.forName("X.0Qrp", true, this.cl).getDeclaredFields()) {
                        if (Modifier.isStatic(field.getModifiers()) && field.getType() == Boolean.TYPE) {
                            field.setAccessible(true);
                            if (field.getBoolean(null)) {
                                return;
                            }
                            field.setBoolean(null, true);
                            MadnessXEngine.RLog("DISLIKE right-area flag forced on");
                            return;
                        }
                    }
                } catch (Throwable th) {
                    MadnessXEngine.RLog("DISLIKE gate error=" + th);
                }
            }
        }
    }

    static final class DislikeIconMount extends XC_MethodHook<DislikeIconMount[][][]> {
        DislikeIconMount() {
        }

        protected void afterHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) {
            Object objCallMethod;
            if (!MadnessXEngine.prefEq("dislike_btn", "1") || MadnessXEngine.mtkClass == null) {
                return;
            }
            try {
                objCallMethod = XposedHelpers.callMethod(methodHookParam.thisObject, "getContentView", new Object[0]);
            } catch (Throwable th) {
                objCallMethod = null;
            }
            try {
                if (!(objCallMethod instanceof View) && methodHookParam.args != null && methodHookParam.args.length > 0) {
                    objCallMethod = methodHookParam.args[0];
                }
                ImageView imageViewFirstImageView = MadnessXEngine.firstImageView((View) objCallMethod);
                if (imageViewFirstImageView == null) {
                    return;
                }
                synchronized (MadnessXEngine.dislikeIcons) {
                    MadnessXEngine.dislikeIcons.add(imageViewFirstImageView);
                }
                for (Class<?> superclass = imageViewFirstImageView.getClass(); superclass != null && superclass != Object.class; superclass = superclass.getSuperclass()) {
                    try {
                        Method declaredMethod = superclass.getDeclaredMethod("setImageDrawable", Drawable.class);
                        if (!MadnessXEngine.dislikeSetHooked.add(declaredMethod)) {
                            break;
                        }
                        XposedBridge.hookMethod(declaredMethod, new DislikeIconSwap());
                        break;
                    } catch (NoSuchMethodException e) {
                    }
                }
                Object objCallStaticMethod = XposedHelpers.callStaticMethod(MadnessXEngine.mtkClass, "dislikeButtonDrawable", new Object[]{imageViewFirstImageView.getContext()});
                if (objCallStaticMethod instanceof Drawable) {
                    synchronized (MadnessXEngine.dislikeDrawables) {
                        MadnessXEngine.dislikeDrawables.add(objCallStaticMethod);
                    }
                    imageViewFirstImageView.setImageDrawable((Drawable) objCallStaticMethod);
                }
            } catch (Throwable th2) {
                MadnessXEngine.RLog("DISLIKE icon error=" + th2);
            }
        }
    }

    static final class DislikeIconSwap extends XC_MethodHook<? extends DislikeIconSwap> {
        DislikeIconSwap() {
        }

        protected void beforeHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) {
            boolean zContains;
            try {
                synchronized (MadnessXEngine.dislikeIcons) {
                    zContains = MadnessXEngine.dislikeIcons.contains(methodHookParam.thisObject);
                }
                if (zContains && MadnessXEngine.mtkClass != null && MadnessXEngine.prefEq("dislike_btn", "1")) {
                    synchronized (MadnessXEngine.dislikeDrawables) {
                        if (methodHookParam.args[0] == null || !MadnessXEngine.dislikeDrawables.contains(methodHookParam.args[0])) {
                            Object objCallStaticMethod = XposedHelpers.callStaticMethod(MadnessXEngine.mtkClass, "dislikeButtonDrawable", new Object[]{((View) methodHookParam.thisObject).getContext()});
                            if (objCallStaticMethod instanceof Drawable) {
                                synchronized (MadnessXEngine.dislikeDrawables) {
                                    MadnessXEngine.dislikeDrawables.add(objCallStaticMethod);
                                }
                                methodHookParam.args[0] = objCallStaticMethod;
                            }
                        }
                    }
                }
            } catch (Throwable th) {
            }
        }
    }

    static final class DislikeInsert<Z> extends Object<Map<List<Map<Z, List<Z>>>, Set<Map<Z, Z[]>>>> implements Runnable {
        final Object assem;
        final View like;
        final int tries;

        DislikeInsert(Object obj, View view) {
            this(obj, view, 0);
        }

        DislikeInsert(Object obj, View view, int i) {
            this.assem = obj;
            this.like = view;
            this.tries = i;
        }

        @Override
        public void run() {
            View view;
            LinearLayout.LayoutParams layoutParams;
            LinearLayout.LayoutParams layoutParams2;
            int width;
            try {
                if (!(this.like.getParent() instanceof ViewGroup)) {
                    MadnessXEngine.RLog("DISLIKE like has no parent");
                    return;
                }
                View view2 = this.like;
                ViewParent parent = view2.getParent();
                StringBuilder sb = new StringBuilder();
                View view3 = view2;
                ViewParent parent2 = parent;
                for (int i = 0; i < 8 && (parent2 instanceof ViewGroup); i++) {
                    sb.append(parent2.getClass().getName()).append(" < ");
                    if ((parent2 instanceof LinearLayout) && ((LinearLayout) parent2).getOrientation() == 1) {
                        break;
                    }
                    view3 = parent2;
                    parent2 = parent2.getParent();
                }
                if (!(parent2 instanceof LinearLayout)) {
                    MadnessXEngine.RLog("DISLIKE no vertical rail, chain=" + ((Object) sb));
                    return;
                }
                ViewGroup viewGroup = (ViewGroup) parent2;
                synchronized (MadnessXEngine.assemDislikeBtn) {
                    view = MadnessXEngine.assemDislikeBtn.get(this.assem);
                }
                if (view == null || view.getParent() != viewGroup) {
                    if (view != null && (view.getParent() instanceof ViewGroup)) {
                        ((ViewGroup) view.getParent()).removeView(view);
                    }
                    Context context = this.like.getContext();
                    float f = context.getResources().getDisplayMetrics().density;
                    ImageView imageViewFirstImageView = MadnessXEngine.firstImageView(this.like);
                    if (view3.getWidth() > 0 && imageViewFirstImageView != null && imageViewFirstImageView.getWidth() > 0) {
                        int width2 = (int) (40.0f * f);
                        if (imageViewFirstImageView != null) {
                            ViewGroup.LayoutParams layoutParams3 = imageViewFirstImageView.getLayoutParams();
                            if (layoutParams3 != null && layoutParams3.width > 0) {
                                width2 = layoutParams3.width;
                            } else if (imageViewFirstImageView.getWidth() > 0) {
                                width2 = imageViewFirstImageView.getWidth();
                            }
                        }
                        int iMax = Math.max((int) (30.0f * f), Math.min((int) (44.0f * f), width2));
                        FrameLayout frameLayout = new FrameLayout(context);
                        frameLayout.setTag("mds_dislike");
                        frameLayout.setClickable(MadnessXEngine.DEBUG);
                        ImageView imageView = new ImageView(context);
                        Object objCallStaticMethod = XposedHelpers.callStaticMethod(MadnessXEngine.mtkClass, "dislikeButtonDrawable", new Object[]{context});
                        if (objCallStaticMethod instanceof Drawable) {
                            imageView.setImageDrawable((Drawable) objCallStaticMethod);
                        }
                        frameLayout.addView(imageView, new FrameLayout.LayoutParams(iMax, iMax, 17));
                        if (imageViewFirstImageView != null) {
                            float alpha = 1.0f;
                            View view4 = imageViewFirstImageView;
                            for (int i2 = 0; i2 < 10 && view4 != null && view4 != viewGroup; i2++) {
                                try {
                                    alpha *= view4.getAlpha();
                                    view4 = view4.getParent() instanceof View ? (View) view4.getParent() : null;
                                } catch (Throwable th) {
                                }
                            }
                            float imageAlpha = alpha * (imageViewFirstImageView.getImageAlpha() / 255.0f);
                            if (imageAlpha > 0.99f) {
                                imageAlpha = 0.9f;
                            }
                            imageView.setAlpha(Math.max(0.3f, imageAlpha));
                        }
                        imageView.setOnClickListener(new DislikeClick());
                        int width3 = view3.getWidth() > 0 ? view3.getWidth() : -2;
                        int i3 = ((int) (f * 14.0f)) + iMax;
                        ViewGroup.LayoutParams layoutParams4 = view3.getLayoutParams();
                        if (!(layoutParams4 instanceof LinearLayout.LayoutParams)) {
                            if (layoutParams4 instanceof ViewGroup.MarginLayoutParams) {
                                layoutParams2 = new LinearLayout.LayoutParams((ViewGroup.MarginLayoutParams) layoutParams4);
                            } else {
                                layoutParams = new LinearLayout.LayoutParams(width3, i3);
                                layoutParams.gravity = 8388613;
                            }
                            layoutParams.width = view3.getWidth();
                            layoutParams.height = i3;
                            if (imageViewFirstImageView != null) {
                                try {
                                    if (imageViewFirstImageView.getWidth() > 0) {
                                        int[] iArr = new int[2];
                                        int[] iArr2 = new int[2];
                                        imageViewFirstImageView.getLocationInWindow(iArr);
                                        view3.getLocationInWindow(iArr2);
                                        int width4 = (iArr[0] - iArr2[0]) + (imageViewFirstImageView.getWidth() / 2);
                                        FrameLayout.LayoutParams layoutParams5 = (FrameLayout.LayoutParams) imageView.getLayoutParams();
                                        layoutParams5.gravity = 8388627;
                                        layoutParams5.leftMargin = Math.max(0, Math.min(view3.getWidth() - iMax, width4 - (iMax / 2)));
                                        imageView.setLayoutParams(layoutParams5);
                                        if (layoutParams.width <= 0) {
                                            if (view3.getWidth() > 0) {
                                                width = view3.getWidth();
                                            } else {
                                                width = -1;
                                            }
                                            layoutParams.width = width;
                                        }
                                    }
                                } catch (Throwable th2) {
                                }
                            }
                            int iIndexOfChild = viewGroup.indexOfChild(view3) + 1;
                            viewGroup.addView(frameLayout, iIndexOfChild, layoutParams);
                            synchronized (MadnessXEngine.assemDislikeBtn) {
                                MadnessXEngine.assemDislikeBtn.put(this.assem, frameLayout);
                                MadnessXEngine.dislikeBtnAssem.put(frameLayout, this.assem);
                            }
                            MadnessXEngine.refreshDislike(this.assem);
                            MadnessXEngine.RLog("DISLIKE button mounted rail=" + viewGroup.getClass().getName() + " idx=" + iIndexOfChild + " sz=" + iMax + " chain=" + ((Object) sb));
                            return;
                        }
                        layoutParams2 = new LinearLayout.LayoutParams((LinearLayout.LayoutParams) layoutParams4);
                        layoutParams = layoutParams2;
                        layoutParams.width = view3.getWidth();
                        layoutParams.height = i3;
                        if (imageViewFirstImageView != null) {
                            if (imageViewFirstImageView.getWidth() > 0) {
                                int[] iArr3 = new int[2];
                                int[] iArr4 = new int[2];
                                imageViewFirstImageView.getLocationInWindow(iArr3);
                                view3.getLocationInWindow(iArr4);
                                int width5 = (iArr3[0] - iArr4[0]) + (imageViewFirstImageView.getWidth() / 2);
                                FrameLayout.LayoutParams layoutParams6 = (FrameLayout.LayoutParams) imageView.getLayoutParams();
                                layoutParams6.gravity = 8388627;
                                layoutParams6.leftMargin = Math.max(0, Math.min(view3.getWidth() - iMax, width5 - (iMax / 2)));
                                imageView.setLayoutParams(layoutParams6);
                                if (layoutParams.width <= 0) {
                                    if (view3.getWidth() > 0) {
                                        width = view3.getWidth();
                                    } else {
                                        width = -1;
                                    }
                                    layoutParams.width = width;
                                }
                            }
                        }
                        int iIndexOfChild2 = viewGroup.indexOfChild(view3) + 1;
                        viewGroup.addView(frameLayout, iIndexOfChild2, layoutParams);
                        synchronized (MadnessXEngine.assemDislikeBtn) {
                            MadnessXEngine.assemDislikeBtn.put(this.assem, frameLayout);
                            MadnessXEngine.dislikeBtnAssem.put(frameLayout, this.assem);
                            MadnessXEngine.refreshDislike(this.assem);
                            MadnessXEngine.RLog("DISLIKE button mounted rail=" + viewGroup.getClass().getName() + " idx=" + iIndexOfChild2 + " sz=" + iMax + " chain=" + ((Object) sb));
                            return;
                        }
                    }
                    int i4 = this.tries;
                    if (i4 < 20) {
                        View view5 = this.like;
                        view5.postDelayed(new DislikeInsert(this.assem, view5, i4 + 1), 120L);
                    }
                }
            } catch (Throwable th3) {
                MadnessXEngine.RLog("DISLIKE insert error=" + th3);
            }
        }
    }

    static final class DislikeMount<A, B extends A & Comparable<B>> extends XC_MethodHook {
        DislikeMount() {
        }

        protected void afterHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) {
            Object objCallMethod;
            if (!MadnessXEngine.prefEq("dislike_btn", "1") || MadnessXEngine.mtkClass == null) {
                return;
            }
            try {
                objCallMethod = XposedHelpers.callMethod(methodHookParam.thisObject, "getContentView", new Object[0]);
            } catch (Throwable th) {
                objCallMethod = null;
            }
            try {
                if (!(objCallMethod instanceof View) && methodHookParam.args != null && methodHookParam.args.length > 0) {
                    objCallMethod = methodHookParam.args[0];
                }
                if (objCallMethod instanceof View) {
                    View view = (View) objCallMethod;
                    view.post(new DislikeInsert(methodHookParam.thisObject, view));
                }
            } catch (Throwable th2) {
                MadnessXEngine.RLog("DISLIKE mount error=" + th2);
            }
        }
    }

    static final class DislikeRequest<A, B extends A & Comparable<B>> implements Runnable {
        final Object aweme;
        final ClassLoader cl;
        final String ef;

        DislikeRequest(ClassLoader classLoader, Object obj, String str) {
            this.cl = classLoader;
            this.aweme = obj;
            this.ef = str;
        }

        @Override
        public void run() {
            try {
                Class clsFindClass = XposedHelpers.findClass("com.ss.android.ugc.aweme.share.ShareDependServiceImpl", this.cl);
                Class clsFindClass2 = XposedHelpers.findClass("com.ss.android.ugc.aweme.share.ShareDependService", this.cl);
                Class clsFindClass3 = XposedHelpers.findClass("com.ss.android.ugc.aweme.feed.model.Aweme", this.cl);
                Object objInvoke = null;
                for (Method method : clsFindClass.getDeclaredMethods()) {
                    if (Modifier.isStatic(method.getModifiers()) && method.getParameterTypes().length == 0 && clsFindClass2.isAssignableFrom(method.getReturnType())) {
                        method.setAccessible(true);
                        objInvoke = method.invoke(null, new Object[0]);
                        if (objInvoke != null) {
                            break;
                        }
                    }
                }
                if (objInvoke == null) {
                    MadnessXEngine.RLog("DISLIKE no ShareDependService");
                    return;
                }
                Method methodMethodBySig = MadnessXEngine.methodBySig(clsFindClass2, String.class, Integer.TYPE, clsFindClass3, String.class);
                if (methodMethodBySig == null) {
                    MadnessXEngine.RLog("DISLIKE no (int,Aweme,String) request method");
                } else {
                    MadnessXEngine.RLog("DISLIKE request sent scene=" + MadnessXEngine.dislikeScene(this.ef) + " -> " + methodMethodBySig.invoke(objInvoke, Integer.valueOf(MadnessXEngine.dislikeScene(this.ef)), this.aweme, ""));
                }
            } catch (Throwable th) {
                MadnessXEngine.RLog("DISLIKE request error=" + th);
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
                        } else {
                            if (MadnessXEngine.photoWm(str)) {
                                return;
                            }
                            if ((MadnessXEngine.wmUrl(str) || z) && MadnessXEngine.lastCleanUrl != null && MadnessXEngine.lastCleanUrl.startsWith("http") && !MadnessXEngine.lastCleanUrl.equals(str)) {
                                methodHookParam.args[i] = MadnessXEngine.lastCleanUrl;
                                return;
                            }
                            return;
                        }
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
                MadnessXEngine.retryCommunityTabs(this.cl);
            } catch (Throwable th3) {
                MadnessXEngine.MDbg("MadnessXEngine: community retry failed " + th3);
            }
            try {
                MadnessXEngine.schedulerBootstrap();
            } catch (Throwable th4) {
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
            try {
                if (!this.v.isShown() || this.v.getWidth() <= 0 || this.v.getHeight() <= 0 || MadnessXEngine.fullWindowRoot(this.v)) {
                    return;
                }
                MadnessXEngine.playEnter(this.v);
            } catch (Throwable th) {
            }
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
            List<Object> listFilteredFeed;
            try {
                Object result = methodHookParam.getResult();
                if ((result instanceof List) && (listFilteredFeed = MadnessXEngine.filteredFeed((list = (List) result))) != null) {
                    try {
                        list.clear();
                        list.addAll(listFilteredFeed);
                        methodHookParam.setResult(list);
                    } catch (Throwable th) {
                        methodHookParam.setResult(listFilteredFeed);
                    }
                }
            } catch (Throwable th2) {
            }
        }
    }

    static final class FeedFilterArg<T extends FeedFilterArg<T>> extends XC_MethodHook<FeedFilterArg<T>> {
        FeedFilterArg() {
        }

        protected void beforeHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) {
            List<Object> listFilteredFeed;
            try {
                if (methodHookParam.args == null || methodHookParam.args.length == 0 || !(methodHookParam.args[0] instanceof List) || (listFilteredFeed = MadnessXEngine.filteredFeed((List) methodHookParam.args[0])) == null) {
                    return;
                }
                methodHookParam.args[0] = listFilteredFeed;
            } catch (Throwable th) {
            }
        }
    }

    static final class FilterPreloadedCommunityTabs extends XC_MethodHook<? extends FilterPreloadedCommunityTabs> {
        FilterPreloadedCommunityTabs() {
        }

        protected void beforeHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) {
            try {
                if (MadnessXEngine.prefEq("hide_community", "1")) {
                    int i = 0;
                    for (int i2 = 2; i2 <= 3 && i2 < methodHookParam.args.length; i2++) {
                        if (methodHookParam.args[i2] instanceof List) {
                            int[] iArr = {0};
                            ArrayList<Object> arrayListWithoutCommunity = MadnessXEngine.withoutCommunity((List) methodHookParam.args[i2], iArr);
                            if (iArr[0] != 0) {
                                methodHookParam.args[i2] = arrayListWithoutCommunity;
                                i += iArr[0];
                            }
                        }
                    }
                    MadnessXEngine.RLog("XTAB preload commit removed Activity count=" + i);
                }
            } catch (Throwable th) {
                MadnessXEngine.RLog("XTAB preload commit filter failed: " + th);
            }
        }
    }

    static final class FontAssetSwap<A, B extends A & Comparable<B>> extends XC_MethodHook {
        FontAssetSwap() {
        }

        protected void afterHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) {
            String str;
            Typeface typefaceCustomFont;
            try {
                if (methodHookParam.args == null || methodHookParam.args.length < 2 || !(methodHookParam.args[1] instanceof String) || (str = (String) methodHookParam.args[1]) == null || !str.startsWith("font/TikTok") || (typefaceCustomFont = MadnessXEngine.customFont()) == null) {
                    return;
                }
                methodHookParam.setResult(typefaceCustomFont);
            } catch (Throwable th) {
            }
        }
    }

    static final class FontPickResult extends XC_MethodHook<FontPickResult[][][]> {
        FontPickResult() {
        }

        protected void afterHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) {
            Intent intent;
            Uri data;
            try {
                if (methodHookParam.args != null && methodHookParam.args.length >= 3) {
                    int intValue = ((Integer) methodHookParam.args[0]).intValue();
                    if (((Integer) methodHookParam.args[1]).intValue() != -1) {
                        return;
                    }
                    if ((intValue != 19782 && intValue != 19780) || (intent = (Intent) methodHookParam.args[2]) == null || (data = intent.getData()) == null || MadnessXEngine.mtkClass == null) {
                        return;
                    }
                    if (intValue == 19782) {
                        XposedHelpers.callStaticMethod(MadnessXEngine.mtkClass, "onFontPicked", new Object[]{methodHookParam.thisObject, data});
                    } else {
                        XposedHelpers.callStaticMethod(MadnessXEngine.mtkClass, "onDeletedImportPicked", new Object[]{methodHookParam.thisObject, data});
                    }
                }
            } catch (Throwable th) {
            }
        }
    }

    static final class FontResolveSwap<Z> extends XC_MethodHook<Map<List<Map<Z, List<Z>>>, Set<Map<Z, Z[]>>>> {
        FontResolveSwap() {
        }

        protected void afterHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) {
            Typeface typefaceCustomFont;
            try {
                if ((methodHookParam.getResult() instanceof Typeface) && (typefaceCustomFont = MadnessXEngine.customFont()) != null) {
                    methodHookParam.setResult(typefaceCustomFont);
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

    static final class HiddenStatusPatch<A, B extends A & Comparable<B>> extends XC_MethodHook {
        HiddenStatusPatch() {
        }

        protected void beforeHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) {
            try {
                if (methodHookParam.args == null || methodHookParam.args.length <= 0) {
                    return;
                }
                RepostPeek.patch(RepostPeek.responseOf(methodHookParam.args[0]));
            } catch (Throwable th) {
            }
        }
    }

    static final class HideCommunityTab<A, B extends A & Comparable<B>> extends XC_MethodHook {
        HideCommunityTab() {
        }

        protected void afterHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) {
            try {
                if (MadnessXEngine.prefEq("hide_community", "1")) {
                    methodHookParam.setResult(Boolean.FALSE);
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

    static final class InChatStamp<Z> extends XC_MethodHook<Map<List<Map<Z, List<Z>>>, Set<Map<Z, Z[]>>>> {
        final ClassLoader cl;

        InChatStamp(ClassLoader classLoader) {
            this.cl = classLoader;
        }

        protected void afterHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) {
            int i;
            String str;
            try {
                if (methodHookParam.args != null && methodHookParam.args.length > 0 && methodHookParam.args[0] != null && (str = (String) XposedHelpers.callMethod(XposedHelpers.getObjectField(XposedHelpers.getObjectField(XposedHelpers.callMethod(methodHookParam.args[0], "LLJIJIL", new Object[0]), "LIZ"), "LIZ"), "getConversationId", new Object[0])) != null && str.length() > 0) {
                    MadnessXEngine.CUR_CONV = str;
                }
            } catch (Throwable th) {
            }
            try {
                if (MadnessXEngine.cellTreeDump < 4) {
                    MadnessXEngine.cellTreeDump++;
                    try {
                        Object objCallMethod = XposedHelpers.callMethod(methodHookParam.thisObject, "LJJJ", new Object[0]);
                        MadnessXEngine.RLog("CELL bind read_ticks=" + MadnessXEngine.prefEq("read_ticks", "1") + " root=" + (objCallMethod == null ? "null" : objCallMethod.getClass().getSimpleName()));
                        if (objCallMethod instanceof View) {
                            MadnessXEngine.RTree("CELL tree", (View) objCallMethod);
                        }
                    } catch (Throwable th2) {
                        MadnessXEngine.RLog("CELL root error=" + th2);
                    }
                }
                if (MadnessXEngine.mtkClass != null && MadnessXEngine.prefEq("read_ticks", "1")) {
                    XposedHelpers.callStaticMethod(MadnessXEngine.mtkClass, "markInChat", new Object[0]);
                    if (methodHookParam.args != null && methodHookParam.args.length != 0 && methodHookParam.args[0] != null) {
                        Object objectField = XposedHelpers.getObjectField(XposedHelpers.getObjectField(XposedHelpers.callMethod(methodHookParam.args[0], "LLJIJIL", new Object[0]), "LIZ"), "LIZ");
                        try {
                            boolean zBooleanValue = ((Boolean) XposedHelpers.callStaticMethod(XposedHelpers.findClass("X.0WgQ", this.cl), "LJI", new Object[]{objectField})).booleanValue();
                            int intValue = ((Number) XposedHelpers.callMethod(objectField, "getReadStatus", new Object[0])).intValue();
                            int iIntValue2 = ((Number) XposedHelpers.callMethod(objectField, "getMsgStatus", new Object[0])).intValue();
                            String strValueOf = String.valueOf(XposedHelpers.callMethod(objectField, "getUuid", new Object[0]));
                            Object objCallMethod2 = XposedHelpers.callMethod(methodHookParam.thisObject, "LJJJ", new Object[0]);
                            Boolean bool = MadnessXEngine.nativeReadByUuid.get(strValueOf);
                            int i2 = MadnessXEngine.cellDump;
                            MadnessXEngine.cellDump = i2 + 1;
                            if (i2 < 40) {
                                MadnessXEngine.TLog("message cell uuid=" + strValueOf + " self=" + zBooleanValue + " nativeRead=" + bool + " legacyRead=" + intValue + " msgStatus=" + iIntValue2 + " root=" + (objCallMethod2 == null ? "null" : objCallMethod2.getClass().getSimpleName()));
                            }
                            if (objCallMethod2 instanceof View) {
                                View view = (View) objCallMethod2;
                                synchronized (MadnessXEngine.currentMessageByRoot) {
                                    MadnessXEngine.currentMessageByRoot.put(view, strValueOf);
                                }
                                if (zBooleanValue) {
                                    MadnessXEngine.messageRootByUuid.put(strValueOf, new WeakReference<>(view));
                                } else {
                                    MadnessXEngine.messageRootByUuid.remove(strValueOf);
                                }
                                boolean zEquals = true;
                                try {
                                    zEquals = Boolean.TRUE.equals(XposedHelpers.callMethod(objectField, "isSuccessStatus", new Object[0]));
                                } catch (Throwable th3) {
                                }
                                XposedHelpers.callStaticMethod(MadnessXEngine.mtkClass, "drawCellTick", new Object[]{view, Boolean.valueOf(zBooleanValue), Boolean.valueOf(MadnessXEngine.isReadByPeer(objectField, strValueOf)), Boolean.valueOf(zEquals)});
                                if (zBooleanValue) {
                                    view.postDelayed(new ReadCellRefresh(strValueOf, objectField, view, zEquals), 150L);
                                    view.postDelayed(new ReadCellRefresh(strValueOf, objectField, view, zEquals), 600L);
                                }
                            }
                        } catch (Throwable th4) {
                            th = th4;
                            i = MadnessXEngine.cellDump;
                            MadnessXEngine.cellDump = i + 1;
                            if (i < 30) {
                                MadnessXEngine.TLog("message cell error=" + th.getClass().getSimpleName() + ":" + th.getMessage());
                            }
                        }
                    }
                }
            } catch (Throwable th5) {
                th = th5;
                i = MadnessXEngine.cellDump;
                MadnessXEngine.cellDump = i + 1;
                if (i < 30) {
                    MadnessXEngine.TLog("message cell error=" + th.getClass().getSimpleName() + ":" + th.getMessage());
                }
            }
        }
    }

    static final class InboxActivityScope<A, B extends A & Comparable<B>> extends XC_MethodHook {
        InboxActivityScope() {
        }

        protected void afterHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) {
            MadnessXEngine.activityAt.remove();
        }

        protected void beforeHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) {
            MadnessXEngine.activityAt.remove();
            try {
                if (methodHookParam.args == null) {
                    return;
                }
                for (int i = 0; i < methodHookParam.args.length; i++) {
                    Object obj = methodHookParam.args[i];
                    if (obj != null) {
                        long jEpochOfActivity = MadnessXEngine.epochOfActivity(obj);
                        if (jEpochOfActivity != 0) {
                            MadnessXEngine.activityAt.set(Long.valueOf(jEpochOfActivity));
                            return;
                        }
                    }
                }
            } catch (Throwable th) {
                int i2 = MadnessXEngine.inboxDump;
                MadnessXEngine.inboxDump = i2 + 1;
                if (i2 < 20) {
                    MadnessXEngine.RLog("INBOX act error=" + th.getClass().getSimpleName());
                }
            }
        }
    }

    static final class InboxReadTime extends XC_MethodHook<? extends InboxReadTime> {
        final ClassLoader cl;

        InboxReadTime(ClassLoader classLoader) {
            this.cl = classLoader;
        }

        protected void afterHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) {
            Object objCallMethod;
            Object objCallMethod2;
            Object objCallMethod3;
            try {
                if (methodHookParam.args != null && methodHookParam.args.length != 0 && methodHookParam.args[0] != null) {
                    Object obj = methodHookParam.args[0];
                    String strActivityText = null;
                    try {
                        objCallMethod = XposedHelpers.callMethod(obj, "getShowReadStatus", new Object[0]);
                    } catch (Throwable th) {
                        objCallMethod = null;
                    }
                    try {
                        objCallMethod2 = XposedHelpers.callMethod(obj, "getReadText", new Object[0]);
                    } catch (Throwable th2) {
                        objCallMethod2 = null;
                    }
                    try {
                        objCallMethod3 = XposedHelpers.callMethod(obj, "getReadStatus", new Object[0]);
                    } catch (Throwable th3) {
                        objCallMethod3 = null;
                    }
                    try {
                        Object objCallMethod4 = XposedHelpers.callMethod(obj, "getActivityStatusTextWithType", new Object[0]);
                        if (objCallMethod4 != null) {
                            strActivityText = MadnessXEngine.activityText(objCallMethod4);
                        }
                    } catch (Throwable th4) {
                    }
                    try {
                        XposedHelpers.getObjectField(methodHookParam.thisObject, "itemView");
                    } catch (Throwable th5) {
                    }
                    int i = MadnessXEngine.inboxDump;
                    MadnessXEngine.inboxDump = i + 1;
                    if (i < 50) {
                        MadnessXEngine.TLog("inbox bind readPref=" + MadnessXEngine.prefEq("read_time", "1") + " ticksPref=" + MadnessXEngine.prefEq("read_ticks", "1") + " show=" + objCallMethod + " state=" + objCallMethod3 + " readText=" + objCallMethod2 + " activity=" + ((Object) strActivityText));
                    }
                }
            } catch (Throwable th6) {
                MadnessXEngine.TLog("read time error=" + th6.getClass().getSimpleName() + ":" + th6.getMessage());
            }
        }

        protected void beforeHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) {
        }
    }

    static final class InboxReadTimeMiddle extends XC_MethodHook<? extends InboxReadTimeMiddle> {
        final ClassLoader cl;

        InboxReadTimeMiddle(ClassLoader classLoader) {
            this.cl = classLoader;
        }

        protected void afterHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) {
            Object objectField;
            try {
                if (!MadnessXEngine.prefEq("read_time", "1") || MadnessXEngine.mtkClass == null || (objectField = XposedHelpers.getObjectField(methodHookParam.thisObject, "LLL")) == null) {
                    return;
                }
                String strValueOf = String.valueOf(XposedHelpers.callMethod(objectField, "getReadStatus", new Object[0]));
                if (strValueOf.indexOf("SEEN") < 0) {
                    return;
                }
                long jNativeLastRead = MadnessXEngine.nativeLastRead(objectField, this.cl);
                if (jNativeLastRead <= 0) {
                    MadnessXEngine.TLog("read middle no native epoch state=" + strValueOf);
                    return;
                }
                Object objCallMethod = XposedHelpers.callMethod(methodHookParam.thisObject, "l6", new Object[0]);
                String strValueOf2 = "";
                try {
                    strValueOf2 = String.valueOf(XposedHelpers.callMethod(objCallMethod, "getText", new Object[0]));
                } catch (Throwable th) {
                }
                XposedHelpers.callStaticMethod(MadnessXEngine.mtkClass, "rewriteNativeReadTimeText", new Object[]{objCallMethod, Long.valueOf(jNativeLastRead)});
                MadnessXEngine.TLog("read middle state=" + strValueOf + " epoch=" + jNativeLastRead + " nativeText=" + strValueOf2);
            } catch (Throwable th2) {
                MadnessXEngine.TLog("read middle error=" + th2.getClass().getSimpleName() + ":" + th2.getMessage());
            }
        }
    }

    static final class InboxSeenScope<T extends InboxSeenScope<T>> extends XC_MethodHook<InboxSeenScope<T>> {
        final ClassLoader cl;

        InboxSeenScope(ClassLoader classLoader) {
            this.cl = classLoader;
        }

        protected void afterHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) {
            MadnessXEngine.seenAt.remove();
            MadnessXEngine.activityAt.remove();
        }

        protected void beforeHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) {
            Object obj;
            Object objCallMethod;
            MadnessXEngine.seenAt.remove();
            try {
                if (MadnessXEngine.prefEq("read_time", "1") && methodHookParam.args != null) {
                    int i = 0;
                    while (true) {
                        if (i >= methodHookParam.args.length) {
                            obj = null;
                            objCallMethod = null;
                            break;
                        } else {
                            obj = methodHookParam.args[i];
                            if (obj != null) {
                                try {
                                    objCallMethod = XposedHelpers.callMethod(obj, "getReadStatus", new Object[0]);
                                    break;
                                } catch (Throwable th) {
                                }
                            }
                            i++;
                        }
                    }
                    if (obj == null) {
                        int i2 = MadnessXEngine.inboxDump;
                        MadnessXEngine.inboxDump = i2 + 1;
                        if (i2 < 20) {
                            MadnessXEngine.RLog("INBOX no VO among args");
                            return;
                        }
                        return;
                    }
                    if (objCallMethod != null && String.valueOf(objCallMethod).indexOf("SEEN") >= 0) {
                        String strValueOf = String.valueOf(XposedHelpers.callMethod(XposedHelpers.callMethod(obj, "getExtra", new Object[0]), "getSessionId", new Object[0]));
                        long jLastReadOf = MadnessXEngine.lastReadOf(strValueOf, this.cl);
                        int i3 = MadnessXEngine.inboxDump;
                        MadnessXEngine.inboxDump = i3 + 1;
                        if (i3 < 20) {
                            MadnessXEngine.RLog("INBOX seen sid=" + strValueOf + " status=" + objCallMethod + " epoch=" + jLastReadOf);
                        }
                        if (jLastReadOf <= 0) {
                            return;
                        }
                        MadnessXEngine.seenAt.set(Long.valueOf(jLastReadOf));
                        return;
                    }
                    int i4 = MadnessXEngine.inboxDump;
                    MadnessXEngine.inboxDump = i4 + 1;
                    if (i4 < 20) {
                        MadnessXEngine.RLog("INBOX status=" + objCallMethod + " (not seen) vo=" + obj.getClass().getName());
                    }
                }
            } catch (Throwable th2) {
                int i5 = MadnessXEngine.inboxDump;
                MadnessXEngine.inboxDump = i5 + 1;
                if (i5 < 20) {
                    MadnessXEngine.RLog("INBOX error=" + th2.getClass().getSimpleName() + ":" + th2.getMessage());
                }
            }
        }
    }

    static final class InboxSeenText<Z> extends XC_MethodHook<Map<List<Map<Z, List<Z>>>, Set<Map<Z, Z[]>>>> {
        InboxSeenText() {
        }

        protected void beforeHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) {
            try {
                Long l = MadnessXEngine.seenAt.get();
                if (l != null && MadnessXEngine.mtkClass != null && methodHookParam.args != null) {
                    int i = 0;
                    while (true) {
                        if (i >= methodHookParam.args.length) {
                            i = -1;
                            break;
                        }
                        Object obj = methodHookParam.args[i];
                        if (obj != null && obj.getClass().isEnum() && String.valueOf(obj).indexOf("SEEN") >= 0) {
                            break;
                        } else {
                            i++;
                        }
                    }
                    if (i >= 0 && i + 1 < methodHookParam.args.length) {
                        Object obj2 = methodHookParam.args[i + 1];
                        if (obj2 instanceof CharSequence) {
                            Object objCallStaticMethod = XposedHelpers.callStaticMethod(MadnessXEngine.mtkClass, "withReadTime", new Object[]{obj2, l});
                            if (objCallStaticMethod instanceof CharSequence) {
                                methodHookParam.args[i + 1] = objCallStaticMethod;
                                int i2 = MadnessXEngine.inboxDump;
                                MadnessXEngine.inboxDump = i2 + 1;
                                if (i2 < 20) {
                                    MadnessXEngine.RLog("INBOX readText -> " + objCallStaticMethod);
                                }
                            }
                        }
                    }
                }
            } catch (Throwable th) {
                int i3 = MadnessXEngine.inboxDump;
                MadnessXEngine.inboxDump = i3 + 1;
                if (i3 < 20) {
                    MadnessXEngine.RLog("INBOX text error=" + th);
                }
            }
        }
    }

    static final class InlineLabelText extends XC_MethodHook<? extends InlineLabelText> {
        InlineLabelText() {
        }

        protected void beforeHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) {
            String str;
            try {
                synchronized (MadnessXEngine.inlineTick) {
                    str = MadnessXEngine.inlineTick.get(methodHookParam.thisObject);
                }
                if (str == null || methodHookParam.args == null || methodHookParam.args.length <= 0) {
                    return;
                }
                methodHookParam.args[0] = str;
            } catch (Throwable th) {
            }
        }
    }

    static final class InlineSlotAttach<A, B extends A & Comparable<B>> extends XC_MethodHook {
        final ClassLoader cl;

        InlineSlotAttach(ClassLoader classLoader) {
            this.cl = classLoader;
        }

        protected void afterHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) {
            Object result;
            Object obj;
            boolean zEquals;
            try {
                if (methodHookParam.args == null || methodHookParam.args.length < 2 || (result = methodHookParam.getResult()) == null || Boolean.TRUE.equals(XposedHelpers.getObjectField(result, "LIZIZ")) || (obj = methodHookParam.args[1]) == null) {
                    return;
                }
                if ((MadnessXEngine.prefEq("read_ticks", "1") || MadnessXEngine.mcIsEncMsg(obj)) && Boolean.TRUE.equals(XposedHelpers.callStaticMethod(XposedHelpers.findClass("X.0WgQ", this.cl), "LJI", new Object[]{obj}))) {
                    try {
                        zEquals = Boolean.TRUE.equals(XposedHelpers.callMethod(obj, "isSuccessStatus", new Object[0]));
                    } catch (Throwable th) {
                        zEquals = true;
                    }
                    if (zEquals) {
                        methodHookParam.setResult(XposedHelpers.newInstance(XposedHelpers.findClass("X.0WUq", this.cl), new Object[]{XposedHelpers.newInstance(XposedHelpers.findClass("X.04uR", this.cl), new Object[]{Collections.emptySet()}), Boolean.TRUE}));
                        if (MadnessXEngine.slotDump < 12) {
                            MadnessXEngine.RLog("SLOTATTACH forced for " + XposedHelpers.callMethod(obj, "getUuid", new Object[0]));
                        }
                    }
                }
            } catch (Throwable th2) {
                int i = MadnessXEngine.slotDump;
                MadnessXEngine.slotDump = 1 + i;
                if (i < 12) {
                    MadnessXEngine.RLog("SLOTATTACH error=" + th2);
                }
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

    static final class IntroHold<T extends IntroHold<T>> extends XC_MethodHook<IntroHold<T>> {
        static final Set<Object> playing = Collections.newSetFromMap(new WeakHashMap());
        static final Set<Object> held = Collections.newSetFromMap(new WeakHashMap());
        static volatile boolean ours = MadnessXEngine.DEBUG;
        static volatile boolean wasActive = MadnessXEngine.DEBUG;

        IntroHold() {
        }

        static boolean introOn() {
            int i = 0;
            try {
                if (MadnessXEngine.mtkClass != null && Boolean.TRUE.equals(XposedHelpers.getStaticObjectField(MadnessXEngine.mtkClass, "introActive"))) {
                    i = 1;
                }
                return i;
            } catch (Throwable th) {
                return MadnessXEngine.DEBUG;
            }
        }

        static void onTick() {
            ArrayList arrayList;
            String str;
            StringBuilder sbAppend;
            ArrayList arrayList2;
            boolean zIntroOn = introOn();
            if (!zIntroOn || wasActive) {
                if (!zIntroOn && wasActive) {
                    Set<Object> set = held;
                    synchronized (set) {
                        arrayList = new ArrayList(set);
                        set.clear();
                    }
                    ours = true;
                    try {
                        for (Object obj : arrayList) {
                            XposedHelpers.callMethod(obj, "play", new Object[0]);
                            Set<Object> set2 = playing;
                            synchronized (set2) {
                                try {
                                    set2.add(obj);
                                } catch (Throwable th) {
                                    throw th;
                                }
                            }
                        }
                        str = " feed player(s)";
                        ours = MadnessXEngine.DEBUG;
                        sbAppend = new StringBuilder().append("INTRO hold: resumed ").append(arrayList.size());
                    } catch (Throwable th2) {
                        ours = MadnessXEngine.DEBUG;
                        throw th2;
                    }
                }
                wasActive = zIntroOn;
            }
            Set<Object> set3 = playing;
            synchronized (set3) {
                arrayList2 = new ArrayList(set3);
            }
            ours = true;
            try {
                for (Object obj2 : arrayList2) {
                    XposedHelpers.callMethod(obj2, "pause", new Object[0]);
                    Set<Object> set4 = held;
                    synchronized (set4) {
                        try {
                            set4.add(obj2);
                        } catch (Throwable th3) {
                            throw th3;
                        }
                    }
                }
                str = " feed player(s)";
                ours = MadnessXEngine.DEBUG;
                sbAppend = new StringBuilder().append("INTRO hold: paused ").append(arrayList2.size());
            } catch (Throwable th4) {
                ours = MadnessXEngine.DEBUG;
                throw th4;
            }
            MadnessXEngine.RLog(sbAppend.append(str).toString());
            wasActive = zIntroOn;
        }

        static void startWatch() {
            try {
                Handler handler = new Handler(Looper.getMainLooper());
                handler.postDelayed(new IntroWatch(handler, SystemClock.uptimeMillis()), 150L);
            } catch (Throwable th) {
            }
        }

        protected void afterHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) {
            boolean zContains;
            boolean z = MadnessXEngine.DEBUG;
            if (ours || methodHookParam.getThrowable() != null) {
                return;
            }
            try {
                String name = methodHookParam.method.getName();
                if ("play".equals(name) || "start".equals(name)) {
                    z = true;
                }
                Set<Object> set = held;
                synchronized (set) {
                    zContains = set.contains(methodHookParam.thisObject);
                }
                Set<Object> set2 = playing;
                synchronized (set2) {
                    try {
                        if (z && !zContains) {
                            set2.add(methodHookParam.thisObject);
                        } else if (!z) {
                            set2.remove(methodHookParam.thisObject);
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            } catch (Throwable th2) {
            }
        }

        protected void beforeHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) {
            if (ours) {
                return;
            }
            try {
                String name = methodHookParam.method.getName();
                if (!"play".equals(name) && !"start".equals(name)) {
                    Set<Object> set = held;
                    synchronized (set) {
                        set.remove(methodHookParam.thisObject);
                    }
                } else if (introOn()) {
                    Set<Object> set2 = held;
                    synchronized (set2) {
                        set2.add(methodHookParam.thisObject);
                    }
                    methodHookParam.setResult((Object) null);
                }
            } catch (Throwable th) {
            }
        }
    }

    static final class IntroWatch implements Runnable {
        final Handler h;
        final long t0;

        IntroWatch(Handler handler, long j) {
            this.h = handler;
            this.t0 = j;
        }

        @Override
        public void run() {
            try {
                IntroHold.onTick();
            } catch (Throwable th) {
            }
            if (IntroHold.wasActive || SystemClock.uptimeMillis() - this.t0 < 40000) {
                this.h.postDelayed(this, 150L);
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

    static final class LottieAssetRecolor extends XC_MethodHook<? extends LottieAssetRecolor> {
        LottieAssetRecolor() {
        }

        protected void afterHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) {
            try {
                if (methodHookParam.args != null && (methodHookParam.args[0] instanceof String) && ((String) methodHookParam.args[0]).endsWith(".json")) {
                    Object result = methodHookParam.getResult();
                    if (result instanceof InputStream) {
                        InputStream inputStream = (InputStream) result;
                        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                        byte[] bArr = new byte[16384];
                        long j = 0;
                        do {
                            int i = inputStream.read(bArr);
                            if (i <= 0) {
                                break;
                            }
                            byteArrayOutputStream.write(bArr, 0, i);
                            j += (long) i;
                        } while (j <= 4194304);
                        byte[] byteArray = byteArrayOutputStream.toByteArray();
                        if (j > 4194304) {
                            methodHookParam.setResult(new SequenceInputStream(new ByteArrayInputStream(byteArray), inputStream));
                            return;
                        }
                        try {
                            inputStream.close();
                        } catch (Throwable th) {
                        }
                        String strRecolorLottie = MadnessXEngine.recolorLottie(new String(byteArray, "UTF-8"));
                        if (strRecolorLottie != null) {
                            byteArray = strRecolorLottie.getBytes("UTF-8");
                        }
                        methodHookParam.setResult(new ByteArrayInputStream(byteArray));
                    }
                }
            } catch (Throwable th2) {
            }
        }
    }

    static final class MadCrypt<A, B extends A & Comparable<B>> {
        static final String MARK = "\u2060\u200b\u2060";

        MadCrypt() {
        }

        static List<SecretKeySpec> allKeys() {
            String string;
            SecretKeySpec secretKeySpecKeySpec;
            ArrayList arrayList = new ArrayList();
            try {
                SharedPreferences sharedPreferencesKeyPrefs = keyPrefs();
                if (sharedPreferencesKeyPrefs == null) {
                    return arrayList;
                }
                for (String str : sharedPreferencesKeyPrefs.getAll().keySet()) {
                    if (str != null && str.startsWith("mc_key:") && (string = sharedPreferencesKeyPrefs.getString(str, "")) != null && string.length() > 0 && (secretKeySpecKeySpec = keySpec(string)) != null) {
                        arrayList.add(secretKeySpecKeySpec);
                    }
                }
            } catch (Throwable th) {
            }
            return arrayList;
        }

        static java.lang.String decrypt(java.lang.String r13) {

            throw new UnsupportedOperationException("Method not decompiled: me.lazy.MadnessXEngine.MadCrypt.decrypt(java.lang.String):java.lang.String");
        }

        static String displayForm(String str) {
            return !marked(str) ? str : "\u2060\u200b\u2060" + spaced(str.substring("\u2060\u200b\u2060".length()));
        }

        static String encrypt(String str, String str2) {
            try {
                SecretKeySpec secretKeySpecKeySpec = keySpec(str2);
                if (secretKeySpecKeySpec == null) {
                    return null;
                }
                byte[] bArr = new byte[12];
                new SecureRandom().nextBytes(bArr);
                Cipher cipher = Cipher.getInstance("AES/GCM/NoPadding");
                cipher.init(1, secretKeySpecKeySpec, new GCMParameterSpec(96, bArr));
                byte[] bArrDoFinal = cipher.doFinal(str.getBytes("UTF-8"));
                byte[] bArr2 = new byte[bArrDoFinal.length + 12];
                System.arraycopy(bArr, 0, bArr2, 0, 12);
                System.arraycopy(bArrDoFinal, 0, bArr2, 12, bArrDoFinal.length);
                return "\u2060\u200b\u2060" + spaced(Base64.encodeToString(bArr2, 11));
            } catch (Throwable th) {
                return null;
            }
        }

        static SharedPreferences keyPrefs() {
            try {
                return ((Context) XposedHelpers.callStaticMethod(Class.forName("android.app.ActivityThread"), "currentApplication", new Object[0])).getSharedPreferences("ttmod", 4);
            } catch (Throwable th) {
                return MadnessXEngine.sp();
            }
        }

        static SecretKeySpec keySpec(String str) {
            try {
                return new SecretKeySpec(MessageDigest.getInstance("SHA-256").digest(str.getBytes("UTF-8")), "AES");
            } catch (Throwable th) {
                return null;
            }
        }

        static boolean marked(String str) {
            int i = 0;
            if (str != null && str.startsWith("\u2060\u200b\u2060")) {
                i = 1;
            }
            return i;
        }

        static boolean on() {
            boolean zPrefEq = MadnessXEngine.prefEq("madcrypt", "1");
            return zPrefEq;
        }

        static String rawKey(String str) {
            String string;
            try {
                SharedPreferences sharedPreferencesSp = MadnessXEngine.sp();
                if (sharedPreferencesSp == null || str == null || (string = sharedPreferencesSp.getString("mc_key:" + str, "")) == null || string.length() <= 0) {
                    return null;
                }
                return string;
            } catch (Throwable th) {
                return null;
            }
        }

        static String spaced(String str) {
            StringBuilder sb = new StringBuilder(str.length() + (str.length() / 12) + 1);
            for (int i = 0; i < str.length(); i++) {
                char cCharAt = str.charAt(i);
                if (cCharAt != 8203) {
                    if (sb.length() > 0 && (sb.length() + 1) % 13 == 0) {
                        sb.append((char) 8203);
                    }
                    sb.append(cCharAt);
                }
            }
            return sb.toString();
        }
    }

    static final class MadCryptBuild<T extends MadCryptBuild<T>> extends XC_MethodHook<MadCryptBuild<T>> {
        MadCryptBuild() {
        }

        protected void afterHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) {
            try {
                MadnessXEngine.mcEncryptMessage(methodHookParam.getResult());
            } catch (Throwable th) {
            }
        }
    }

    static final class MadCryptComposeCtor<Z> extends XC_MethodHook<Map<List<Map<Z, List<Z>>>, Set<Map<Z, Z[]>>>> {
        MadCryptComposeCtor() {
        }

        protected void afterHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) {
            try {
                MadnessXEngine.mcEncTextContent(methodHookParam.thisObject);
            } catch (Throwable th) {
            }
        }
    }

    static final class MadCryptGetText extends XC_MethodHook<MadCryptGetText[][][]> {
        MadCryptGetText() {
        }

        protected void afterHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) {
            try {
                Object result = methodHookParam.getResult();
                if ((result instanceof String) && MadCrypt.marked((String) result)) {
                    String strDecrypt = MadCrypt.decrypt((String) result);
                    if (strDecrypt != null) {
                        methodHookParam.setResult(strDecrypt);
                    } else {
                        methodHookParam.setResult(MadCrypt.displayForm((String) result));
                    }
                }
            } catch (Throwable th) {
            }
        }
    }

    static final class MadCryptSend<Z> extends XC_MethodHook<Map<List<Map<Z, List<Z>>>, Set<Map<Z, Z[]>>>> {
        MadCryptSend() {
        }

        protected void beforeHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) {
            try {
                if (methodHookParam.args == null || methodHookParam.args.length <= 0) {
                    return;
                }
                MadnessXEngine.mcEncryptMessage(methodHookParam.args[0]);
            } catch (Throwable th) {
            }
        }
    }

    static final class MafAdd extends XC_MethodHook<MafAdd[][][]> {
        MafAdd() {
        }

        protected void beforeHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) {
            try {
                if (methodHookParam.args == null || methodHookParam.args.length != 1 || methodHookParam.args[0] == null) {
                    return;
                }
                String name = methodHookParam.args[0].getClass().getName();
                if (name.indexOf("IMUser") >= 0 || name.indexOf("MAFIMUser") >= 0 || name.indexOf("Contact") >= 0) {
                    MadnessXEngine.friendPush(methodHookParam.args[0]);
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
            int iBlurRadiusPx;
            boolean zIsCrossWindowBlurEnabled = MadnessXEngine.DEBUG;
            try {
                if (MadnessXEngine.prefEq("iface_blur", "1")) {
                    Dialog dialog = (Dialog) methodHookParam.thisObject;
                    Activity activityActFromCtx = MadnessXEngine.actFromCtx(dialog.getContext());
                    if (activityActFromCtx == null || (window = dialog.getWindow()) == null) {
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
                    try {
                        if (Build.VERSION.SDK_INT >= 31) {
                            try {
                                zIsCrossWindowBlurEnabled = activityActFromCtx.getWindowManager().isCrossWindowBlurEnabled();
                            } catch (Throwable th4) {
                            }
                            if (zIsCrossWindowBlurEnabled && (iBlurRadiusPx = MadnessXEngine.blurRadiusPx()) > 0) {
                                window.addFlags(4);
                                WindowManager.LayoutParams attributes = window.getAttributes();
                                try {
                                    attributes.setBlurBehindRadius(iBlurRadiusPx);
                                } catch (Throwable th5) {
                                }
                                window.setAttributes(attributes);
                            }
                        }
                    } catch (Throwable th6) {
                    }
                    View decorView = window.getDecorView();
                    if (decorView != null) {
                        decorView.post(new ScrimClear(decorView));
                        decorView.postDelayed(new ScrimClear(decorView), 150L);
                        decorView.postDelayed(new ScrimClear(decorView), 400L);
                        decorView.postDelayed(new ScrimClear(decorView), 800L);
                    }
                }
            } catch (Throwable th7) {
            }
        }
    }

    static final class NativeBottomNodeView<Z> extends XC_MethodHook<Map<List<Map<Z, List<Z>>>, Set<Map<Z, Z[]>>>> {
        NativeBottomNodeView() {
        }

        protected void afterHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) {
            try {
                Object result = methodHookParam.getResult();
                if (result instanceof View) {
                    View view = (View) result;
                    view.addOnAttachStateChangeListener(new NativeTabAttachListener());
                    if (view.isAttachedToWindow()) {
                        MadnessXEngine.dispatchNativeBottomParent(view);
                    }
                }
            } catch (Throwable th) {
            }
        }
    }

    static final class NativeBottomTabs extends XC_MethodHook<? extends NativeBottomTabs> {
        NativeBottomTabs() {
        }

        protected void afterHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) {
            try {
                Object result = methodHookParam.getResult();
                if (result == null || MadnessXEngine.mtkClass == null) {
                    return;
                }
                XposedHelpers.callStaticMethod(MadnessXEngine.mtkClass, "applyLiquidBarNative", new Object[]{result});
            } catch (Throwable th) {
            }
        }
    }

    static final class NativeReadFactory<Z> extends XC_MethodHook<Map<List<Map<Z, List<Z>>>, Set<Map<Z, Z[]>>>> {
        NativeReadFactory() {
        }

        protected void afterHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) {
            String str;
            try {
                if (methodHookParam.args != null && methodHookParam.args.length >= 2 && methodHookParam.args[1] != null && methodHookParam.getResult() != null) {
                    Object obj = methodHookParam.args[1];
                    Object result = methodHookParam.getResult();
                    Object objFieldValueOfType = MadnessXEngine.fieldValueOfType(result, "X.04ty");
                    if (objFieldValueOfType == null) {
                        return;
                    }
                    boolean zFirstBooleanField = MadnessXEngine.firstBooleanField(objFieldValueOfType);
                    String strValueOf = String.valueOf(XposedHelpers.callMethod(obj, "getUuid", new Object[0]));
                    if (strValueOf.length() != 0 && !"null".equals(strValueOf)) {
                        if (!MadnessXEngine.firstBooleanField(result)) {
                            MadnessXEngine.nativeReadByUuid.remove(strValueOf);
                            return;
                        }
                        MadnessXEngine.nativeReadByUuid.put(strValueOf, Boolean.valueOf(zFirstBooleanField));
                        int i = MadnessXEngine.readFactoryDump;
                        MadnessXEngine.readFactoryDump = i + 1;
                        if (i < 40) {
                            MadnessXEngine.TLog("native receipt uuid=" + strValueOf + " read=" + zFirstBooleanField + " assemble=true");
                        }
                        WeakReference<View> weakReference = MadnessXEngine.messageRootByUuid.get(strValueOf);
                        String str2 = null;
                        View view = weakReference == null ? null : weakReference.get();
                        if (view != null) {
                            synchronized (MadnessXEngine.currentMessageByRoot) {
                                str = MadnessXEngine.currentMessageByRoot.get(view);
                            }
                            str2 = str;
                        }
                        if (view == null || !strValueOf.equals(str2) || MadnessXEngine.mtkClass == null) {
                            return;
                        }
                        XposedHelpers.callStaticMethod(MadnessXEngine.mtkClass, "drawNativeMessageCheck", new Object[]{view, Boolean.TRUE, Boolean.valueOf(zFirstBooleanField), 2});
                    }
                }
            } catch (Throwable th) {
                int i2 = MadnessXEngine.readFactoryDump;
                MadnessXEngine.readFactoryDump = i2 + 1;
                if (i2 < 40) {
                    MadnessXEngine.TLog("native receipt factory error=" + th.getClass().getSimpleName() + ":" + th.getMessage());
                }
            }
        }
    }

    static final class NativeReadStatus extends XC_MethodHook<NativeReadStatus[][][]> {
        NativeReadStatus() {
        }

        protected void afterHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) {
            Object obj;
            View viewSlotView;
            try {
                if (MadnessXEngine.readDump < 10) {
                    MadnessXEngine.readDump++;
                    MadnessXEngine.RLog("SEENSLOT fired, read_ticks=" + MadnessXEngine.prefEq("read_ticks", "1") + " args=" + (methodHookParam.args == null ? 0 : methodHookParam.args.length));
                }
                if (!MadnessXEngine.prefEq("read_ticks", "1") || methodHookParam.args == null || methodHookParam.args.length < 2 || (obj = methodHookParam.args[1]) == null) {
                    return;
                }
                try {
                    viewSlotView = MadnessXEngine.slotView(methodHookParam.thisObject);
                } catch (Throwable th) {
                    viewSlotView = null;
                }
                if (viewSlotView instanceof View) {
                    View view = viewSlotView;
                    boolean zFirstBooleanField = MadnessXEngine.firstBooleanField(obj);
                    if (MadnessXEngine.readDump < 10) {
                        MadnessXEngine.readDump++;
                        MadnessXEngine.RLog("SEENSLOT read=" + zFirstBooleanField + " " + MadnessXEngine.viewPath(viewSlotView));
                        MadnessXEngine.RTree("SEENSLOT row", viewSlotView);
                    }
                    synchronized (MadnessXEngine.readSlotRoots) {
                        MadnessXEngine.readSlotRoots.put(viewSlotView, Boolean.TRUE);
                    }
                    MadnessXEngine.readSlotSeen = true;
                    viewSlotView.setVisibility(0);
                    if (MadnessXEngine.mtkClass != null) {
                        XposedHelpers.callStaticMethod(MadnessXEngine.mtkClass, "drawReadTickInRow", new Object[]{viewSlotView, Boolean.valueOf(zFirstBooleanField)});
                    }
                }
            } catch (Throwable th2) {
            }
        }
    }

    static final class NativeTabAttachListener<Z> extends Object<Map<List<Map<Z, List<Z>>>, Set<Map<Z, Z[]>>>> implements View.OnAttachStateChangeListener {
        NativeTabAttachListener() {
        }

        @Override
        public void onViewAttachedToWindow(View view) {
            MadnessXEngine.dispatchNativeBottomParent(view);
        }

        @Override
        public void onViewDetachedFromWindow(View view) {
        }
    }

    static final class NativeTitleText<Z> extends XC_MethodHook<Map<List<Map<Z, List<Z>>>, Set<Map<Z, Z[]>>>> {
        NativeTitleText() {
        }

        protected void beforeHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) {
            try {
                if (MadnessXEngine.mtkClass == null || methodHookParam.args == null || methodHookParam.args.length == 0 || !(methodHookParam.args[0] instanceof CharSequence) || !Boolean.TRUE.equals(MadnessXEngine.nativeTitleOnline.get(methodHookParam.thisObject))) {
                    return;
                }
                Long l = MadnessXEngine.titleEpoch.get(methodHookParam.thisObject);
                Class<?> cls = MadnessXEngine.mtkClass;
                Object[] objArr = new Object[3];
                objArr[0] = methodHookParam.thisObject;
                objArr[1] = methodHookParam.args[0];
                objArr[2] = Long.valueOf(l == null ? 0L : l.longValue());
                Object objCallStaticMethod = XposedHelpers.callStaticMethod(cls, "nativeOnlineCapsule", objArr);
                if (!(objCallStaticMethod instanceof CharSequence)) {
                    objCallStaticMethod = methodHookParam.args[0];
                }
                CharSequence charSequence = (CharSequence) objCallStaticMethod;
                try {
                    String strPeerOf = MadnessXEngine.CUR_CONV == null ? null : MadnessXEngine.peerOf(MadnessXEngine.CUR_CONV);
                    if (strPeerOf != null && MadCrypt.on() && MadCrypt.rawKey(strPeerOf) != null) {
                        Object objCallStaticMethod2 = XposedHelpers.callStaticMethod(MadnessXEngine.mtkClass, "appendTitleKey", new Object[]{methodHookParam.thisObject, charSequence});
                        if (objCallStaticMethod2 instanceof CharSequence) {
                            charSequence = (CharSequence) objCallStaticMethod2;
                        }
                    }
                } catch (Throwable th) {
                }
                methodHookParam.args[0] = charSequence;
            } catch (Throwable th2) {
                MadnessXEngine.TLog("native title text error=" + th2.getClass().getSimpleName() + ":" + th2.getMessage());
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
                    MadnessXEngine.nativeXlateListeners.put(methodHookParam.thisObject, obj);
                }
                MadnessXEngine.scheduleNativeTranslate(methodHookParam.thisObject, 0L);
                MadnessXEngine.scheduleNativeTranslate(methodHookParam.thisObject, 180L);
                MadnessXEngine.scheduleNativeTranslate(methodHookParam.thisObject, 600L);
                MadnessXEngine.scheduleNativeTranslate(methodHookParam.thisObject, 1400L);
                MadnessXEngine.scheduleNativeTranslate(methodHookParam.thisObject, 2800L);
            } catch (Throwable th) {
            }
        }
    }

    static final class NativeTranslateProbe<Z> extends Object<Map<List<Map<Z, List<Z>>>, Set<Map<Z, Z[]>>>> implements Runnable {
        final Object owner;

        NativeTranslateProbe(Object obj) {
            this.owner = obj;
        }

        @Override
        public void run() {
            Object obj;
            Object obj2;
            try {
                if (MadnessXEngine.prefBool("comment_translate")) {
                    synchronized (MadnessXEngine.nativeXlateStates) {
                        obj = MadnessXEngine.nativeXlateStates.get(this.owner);
                    }
                    if (MadnessXEngine.nativeTranslateEligible(obj)) {
                        synchronized (MadnessXEngine.nativeXlateListeners) {
                            obj2 = MadnessXEngine.nativeXlateListeners.get(this.owner);
                        }
                        if (obj2 == null) {
                            return;
                        }
                        String strValueOf = String.valueOf(System.identityHashCode(obj2));
                        try {
                            Object objCallMethod = XposedHelpers.callMethod(XposedHelpers.getObjectField(this.owner, "LLLF"), "getCid", new Object[0]);
                            if (objCallMethod != null) {
                                strValueOf = objCallMethod.toString();
                            }
                        } catch (Throwable th) {
                        }
                        new NativeTranslateRun(this.owner, obj2, strValueOf).run();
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
                                    long jUptimeMillis = SystemClock.uptimeMillis();
                                    synchronized (MadnessXEngine.nativeXlateLastTry) {
                                        Long l = MadnessXEngine.nativeXlateLastTry.get(this.owner);
                                        if (l == null || jUptimeMillis - l.longValue() >= 900) {
                                            MadnessXEngine.nativeXlateLastTry.put(this.owner, Long.valueOf(jUptimeMillis));
                                            XposedHelpers.callMethod(this.listener, "LIZ", new Object[]{Boolean.TRUE});
                                        }
                                    }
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
            try {
                if (MadnessXEngine.prefBool("comment_translate") && methodHookParam.args != null && methodHookParam.args.length != 0 && methodHookParam.args[0] != null) {
                    synchronized (MadnessXEngine.nativeXlateStates) {
                        MadnessXEngine.nativeXlateStates.put(methodHookParam.thisObject, methodHookParam.args[0]);
                    }
                    MadnessXEngine.scheduleNativeTranslate(methodHookParam.thisObject, 120L);
                    MadnessXEngine.scheduleNativeTranslate(methodHookParam.thisObject, 500L);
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

    static final class NoSecureFlag<Z> extends XC_MethodHook<Map<List<Map<Z, List<Z>>>, Set<Map<Z, Z[]>>>> {
        NoSecureFlag() {
        }

        protected void beforeHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) {
            try {
                if (MadnessXEngine.prefEq("allow_screenshot", "1") && methodHookParam.args != null && methodHookParam.args.length != 0) {
                    if (methodHookParam.args.length == 2) {
                        methodHookParam.args[0] = Integer.valueOf(((Integer) methodHookParam.args[0]).intValue() & (-8193));
                    } else if ((((Integer) methodHookParam.args[0]).intValue() & 8192) != 0) {
                        methodHookParam.setResult((Object) null);
                    }
                }
            } catch (Throwable th) {
            }
        }
    }

    static final class NoSecureSurface<Z> extends XC_MethodHook<Map<List<Map<Z, List<Z>>>, Set<Map<Z, Z[]>>>> {
        NoSecureSurface() {
        }

        protected void beforeHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) {
            try {
                if (!MadnessXEngine.prefEq("allow_screenshot", "1") || methodHookParam.args == null || methodHookParam.args.length <= 0) {
                    return;
                }
                methodHookParam.args[0] = Boolean.FALSE;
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

    static final class NotifDecrypt extends XC_MethodHook<NotifDecrypt[][][]> {
        NotifDecrypt() {
        }

        protected void beforeHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) {
            try {
                if (methodHookParam.args != null) {
                    for (Object obj : methodHookParam.args) {
                        if (obj instanceof Notification) {
                            MadnessXEngine.mcFixNotification((Notification) obj, 0);
                        }
                    }
                }
            } catch (Throwable th) {
            }
        }
    }

    static final class ObserverBox<A, B extends A & Comparable<B>> implements InvocationHandler {
        volatile Throwable error;
        final CountDownLatch latch = new CountDownLatch(1);
        volatile Object value;

        ObserverBox() {
        }

        @Override
        public Object invoke(Object obj, Method method, Object[] objArr) {
            boolean z = MadnessXEngine.DEBUG;
            try {
                if (method.getDeclaringClass() == Object.class) {
                    String name = method.getName();
                    if ("hashCode".equals(name)) {
                        return Integer.valueOf(System.identityHashCode(obj));
                    }
                    if (!"equals".equals(name)) {
                        return "MadnessObserver";
                    }
                    if (obj == objArr[0]) {
                        z = true;
                    }
                    return Boolean.valueOf(z);
                }
                Class<?>[] parameterTypes = method.getParameterTypes();
                if (parameterTypes.length == 0) {
                    this.latch.countDown();
                    return null;
                }
                Object obj2 = (objArr == null || objArr.length <= 0) ? null : objArr[0];
                if (Throwable.class.isAssignableFrom(parameterTypes[0])) {
                    this.error = (Throwable) obj2;
                    this.latch.countDown();
                    return null;
                }
                if (parameterTypes[0] == Object.class) {
                    if (this.value == null) {
                        this.value = obj2;
                    }
                    this.latch.countDown();
                }
                return null;
            } catch (Throwable th) {
                this.latch.countDown();
                return null;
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

    static final class PanelShow extends XC_MethodHook<PanelShow[][][]> {
        PanelShow() {
        }

        protected void afterHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) {
            MadnessXEngine.lpCtrl = new WeakReference<>(methodHookParam.thisObject);
        }
    }

    static final class PeekTask implements Runnable {
        final String uid;

        PeekTask(String str) {
            this.uid = str;
        }

        @Override
        public void run() {
            long jNewestRepostTime = 0;
            try {
                jNewestRepostTime = MadnessXEngine.newestRepostTime(RepostPeek.cl, this.uid);
                if (jNewestRepostTime > 100000000000L) {
                    jNewestRepostTime /= 1000;
                }
                MadnessXEngine.RLog("PEEK uid=" + this.uid + " -> " + jNewestRepostTime);
                RepostPeek.cache.put(this.uid, new long[]{jNewestRepostTime, System.currentTimeMillis()});
            } catch (Throwable th) {
                try {
                    MadnessXEngine.RLog("PEEK uid=" + this.uid + " failed=" + th);
                    RepostPeek.cache.put(this.uid, new long[]{jNewestRepostTime, System.currentTimeMillis()});
                } finally {
                    RepostPeek.cache.put(this.uid, new long[]{jNewestRepostTime, System.currentTimeMillis()});
                    RepostPeek.inFlight.remove(this.uid);
                }
            }
        }
    }

    static final class PhotoDetailLife<A, B extends A & Comparable<B>> extends XC_MethodHook {
        final boolean enter;

        PhotoDetailLife(boolean z) {
            this.enter = z;
        }

        protected void afterHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) {
            if (this.enter && (methodHookParam.thisObject instanceof Activity)) {
                MadnessXEngine.photoDetailActivity = new WeakReference<>((Activity) methodHookParam.thisObject);
            } else {
                MadnessXEngine.photoDetailActivity = null;
            }
        }
    }

    static final class PhotoListClean<T extends PhotoListClean<T>> extends XC_MethodHook<PhotoListClean<T>> {
        PhotoListClean() {
        }

        protected void afterHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) {
            try {
                Object result = methodHookParam.getResult();
                if (result == null) {
                    return;
                }
                if (!(result instanceof List)) {
                    MadnessXEngine.cleanPhotoModel(result);
                    return;
                }
                Iterator it = ((List) result).iterator();
                while (it.hasNext()) {
                    MadnessXEngine.cleanPhotoModel(it.next());
                }
            } catch (Throwable th) {
            }
        }
    }

    static final class PrefBanner<Z> extends Object<Map<List<Map<Z, List<Z>>>, Set<Map<Z, Z[]>>>> implements Runnable {
        PrefBanner() {
        }

        @Override
        public void run() {
            try {
                MadnessXEngine.RLog("PREFS read_ticks=" + MadnessXEngine.prefEq("read_ticks", "1") + " read_time=" + MadnessXEngine.prefEq("read_time", "1") + " net_time=" + MadnessXEngine.prefEq("net_time", "1") + " direct_links=" + MadnessXEngine.prefOnByDefault("direct_links") + " allow_screenshot=" + MadnessXEngine.prefEq("allow_screenshot", "1"));
            } catch (Throwable th) {
                MadnessXEngine.RLog("PREFS error=" + th);
            }
        }
    }

    static final class ReadCellRefresh implements Runnable {
        final Object msg;
        final boolean ok;
        final View root;
        final String uuid;

        ReadCellRefresh(String str, Object obj, View view, boolean z) {
            this.uuid = str;
            this.msg = obj;
            this.root = view;
            this.ok = z;
        }

        @Override
        public void run() {
            String str;
            try {
                if (MadnessXEngine.mtkClass == null) {
                    return;
                }
                synchronized (MadnessXEngine.currentMessageByRoot) {
                    str = MadnessXEngine.currentMessageByRoot.get(this.root);
                }
                if (str == null || str.equals(this.uuid)) {
                    XposedHelpers.callStaticMethod(MadnessXEngine.mtkClass, "drawCellTick", new Object[]{this.root, Boolean.TRUE, Boolean.valueOf(MadnessXEngine.isReadByPeer(this.msg, this.uuid)), Boolean.valueOf(this.ok)});
                }
            } catch (Throwable th) {
            }
        }
    }

    static final class ReadSlotEverywhere<Z> extends XC_MethodHook<Map<List<Map<Z, List<Z>>>, Set<Map<Z, Z[]>>>> {
        final ClassLoader cl;

        ReadSlotEverywhere(ClassLoader classLoader) {
            this.cl = classLoader;
        }

        protected void afterHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) {
            Object result;
            boolean zEquals;
            try {
                if ((!MadnessXEngine.prefEq("read_ticks", "1") && (methodHookParam.args == null || methodHookParam.args.length <= 1 || !MadnessXEngine.mcIsEncMsg(methodHookParam.args[1]))) || (result = methodHookParam.getResult()) == null || methodHookParam.args == null || methodHookParam.args.length < 2 || methodHookParam.args[1] == null || MadnessXEngine.firstBooleanField(result)) {
                    return;
                }
                Object obj = methodHookParam.args[1];
                if (Boolean.TRUE.equals(XposedHelpers.callStaticMethod(XposedHelpers.findClass("X.0WgQ", this.cl), "LJI", new Object[]{obj}))) {
                    try {
                        zEquals = Boolean.TRUE.equals(XposedHelpers.callMethod(obj, "isSuccessStatus", new Object[0]));
                    } catch (Throwable th) {
                        zEquals = MadnessXEngine.DEBUG;
                    }
                    if (zEquals) {
                        String strValueOf = String.valueOf(XposedHelpers.callMethod(obj, "getUuid", new Object[0]));
                        boolean zIsReadByPeer = MadnessXEngine.isReadByPeer(obj, strValueOf);
                        Object objFieldValueOfType = MadnessXEngine.fieldValueOfType(result, "X.04ty");
                        if (objFieldValueOfType != null) {
                            MadnessXEngine.setFirstBooleanField(objFieldValueOfType, zIsReadByPeer);
                        }
                        MadnessXEngine.setFirstBooleanField(result, true);
                        if (MadnessXEngine.forceDump < 12) {
                            MadnessXEngine.forceDump++;
                            MadnessXEngine.RLog("FORCE slot uuid=" + strValueOf + " read=" + zIsReadByPeer);
                        }
                    }
                }
            } catch (Throwable th2) {
                int i = MadnessXEngine.forceDump;
                MadnessXEngine.forceDump = i + 1;
                if (i < 12) {
                    MadnessXEngine.RLog("FORCE error=" + th2.getClass().getSimpleName() + ":" + th2.getMessage());
                }
            }
        }
    }

    static final class ReadStoreCapture extends XC_MethodHook<? extends ReadStoreCapture> {
        ReadStoreCapture() {
        }

        protected void beforeHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) {
            try {
                if (methodHookParam.args == null || methodHookParam.args.length < 3 || methodHookParam.args[2] == null) {
                    return;
                }
                MadnessXEngine.readStore = methodHookParam.args[2];
            } catch (Throwable th) {
            }
        }
    }

    static final class ReadWatermark extends XC_MethodHook<ReadWatermark[][][]> {
        ReadWatermark() {
        }

        protected void beforeHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) {
            try {
                if (methodHookParam.args == null || methodHookParam.args.length <= 0 || !(methodHookParam.args[0] instanceof Long)) {
                    return;
                }
                MadnessXEngine.readWatermark = ((Long) methodHookParam.args[0]).longValue();
            } catch (Throwable th) {
            }
        }
    }

    static final class RecallCapture extends XC_MethodHook<? extends RecallCapture> {
        RecallCapture() {
        }

        protected void beforeHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) {
            try {
                MadnessXEngine.DLog("recall entry " + methodHookParam.thisObject.getClass().getSimpleName() + ".LLJILJIL args=" + (methodHookParam.args == null ? 0 : methodHookParam.args.length));
                if (MadnessXEngine.saveDeletedOn() && methodHookParam.args != null && methodHookParam.args.length >= 1) {
                    MadnessXEngine.captureDeleted(methodHookParam.args[0]);
                }
            } catch (Throwable th) {
                MadnessXEngine.DLog("RecallCapture err " + th);
            }
        }
    }

    static final class RecallCellStyle<T extends RecallCellStyle<T>> extends XC_MethodHook<RecallCellStyle<T>> {
        RecallCellStyle() {
        }

        protected void afterHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) {
            View viewSlotView;
            boolean z;
            try {
                boolean zSaveDeletedOn = MadnessXEngine.saveDeletedOn();
                boolean zOn = MadCrypt.on();
                if ((zSaveDeletedOn || zOn) && methodHookParam.args != null && methodHookParam.args.length >= 1 && MadnessXEngine.mtkClass != null) {
                    if (zSaveDeletedOn) {
                        MadnessXEngine.loadDeleted();
                    }
                    try {
                        viewSlotView = MadnessXEngine.slotView(methodHookParam.thisObject);
                    } catch (Throwable th) {
                        viewSlotView = null;
                    }
                    if (viewSlotView instanceof View) {
                        View view = viewSlotView;
                        View viewCellRootOf = MadnessXEngine.cellRootOf(viewSlotView);
                        if (viewCellRootOf == null) {
                            return;
                        }
                        if (zSaveDeletedOn && !MadnessXEngine.DELMSGS.isEmpty()) {
                            String strDelRec = MadnessXEngine.delRec(methodHookParam.args[0]);
                            boolean z2 = strDelRec != null ? true : MadnessXEngine.DEBUG;
                            String strDelDisplayText = z2 ? MadnessXEngine.delDisplayText(strDelRec) : "";
                            long jOptLong = 0;
                            if (z2) {
                                try {
                                    jOptLong = new JSONObject(strDelRec).optLong("t", 0L);
                                } catch (Throwable th2) {
                                }
                                try {
                                    SharedPreferences sharedPreferencesSp = MadnessXEngine.sp();
                                    if (sharedPreferencesSp == null || !"1".equals(sharedPreferencesSp.getString("seconds", "0"))) {
                                        z = MadnessXEngine.DEBUG;
                                    } else {
                                        z = true;
                                    }
                                } catch (Throwable th3) {
                                }
                            } else {
                                z = MadnessXEngine.DEBUG;
                            }
                            Object objCallStaticMethod = XposedHelpers.callStaticMethod(MadnessXEngine.mtkClass, "styleDeletedCell", new Object[]{viewCellRootOf, Boolean.valueOf(z2), strDelDisplayText, Long.valueOf(jOptLong), Boolean.valueOf(z)});
                            if (z2) {
                                int i = MadnessXEngine.delDump;
                                MadnessXEngine.delDump = i + 1;
                                if (i < 3) {
                                    MadnessXEngine.DLog("style uuid=" + MadnessXEngine.svc(methodHookParam.args[0], "getUuid") + " txt='" + strDelDisplayText + "' -> " + objCallStaticMethod);
                                }
                            }
                        }
                        if (zOn) {
                            XposedHelpers.callStaticMethod(MadnessXEngine.mtkClass, "styleEncryptedCell", new Object[]{viewCellRootOf, Boolean.valueOf(MadnessXEngine.mcIsEncMsg(methodHookParam.args[0]))});
                        }
                    }
                }
            } catch (Throwable th4) {
            }
        }
    }

    static final class RecallContent extends XC_MethodHook<RecallContent[][][]> {
        RecallContent() {
        }

        protected void afterHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) {
            String strDelRec;
            try {
                if (MadnessXEngine.saveDeletedOn()) {
                    MadnessXEngine.loadDeleted();
                    if (MadnessXEngine.DELMSGS.isEmpty() || (strDelRec = MadnessXEngine.delRec(methodHookParam.thisObject)) == null) {
                        return;
                    }
                    Object result = methodHookParam.getResult();
                    String strOptString = new JSONObject(strDelRec).optString("c", "");
                    if (strOptString.length() == 0) {
                        return;
                    }
                    if (result == null || String.valueOf(result).length() == 0) {
                        methodHookParam.setResult(strOptString);
                    }
                }
            } catch (Throwable th) {
            }
        }
    }

    static final class RecallContentPB<Z> extends XC_MethodHook<Map<List<Map<Z, List<Z>>>, Set<Map<Z, Z[]>>>> {
        RecallContentPB() {
        }

        protected void afterHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) {
            String strDelRec;
            try {
                if (MadnessXEngine.saveDeletedOn()) {
                    MadnessXEngine.loadDeleted();
                    if (MadnessXEngine.DELMSGS.isEmpty() || (strDelRec = MadnessXEngine.delRec(methodHookParam.thisObject)) == null) {
                        return;
                    }
                    Object result = methodHookParam.getResult();
                    if (result != null) {
                        try {
                            if (((Number) XposedHelpers.callMethod(result, "size", new Object[0])).intValue() > 0) {
                                return;
                            }
                        } catch (Throwable th) {
                        }
                    }
                    String strOptString = new JSONObject(strDelRec).optString("pb", "");
                    if (strOptString.length() == 0) {
                        return;
                    }
                    methodHookParam.setResult(XposedHelpers.callStaticMethod(XposedHelpers.findClass("okio.ByteString", MadnessXEngine.appCl()), "of", new Object[]{Base64.decode(strOptString, 2)}));
                }
            } catch (Throwable th2) {
            }
        }
    }

    static final class RecallHide<T extends RecallHide<T>> extends XC_MethodHook<RecallHide<T>> {
        RecallHide() {
        }

        protected void afterHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) {
            try {
                if (MadnessXEngine.saveDeletedOn()) {
                    MadnessXEngine.loadDeleted();
                    if (MadnessXEngine.DELMSGS.isEmpty()) {
                        return;
                    }
                    Object result = methodHookParam.getResult();
                    if ((result instanceof Boolean) && ((Boolean) result).booleanValue() && MadnessXEngine.delRec(methodHookParam.thisObject) != null) {
                        methodHookParam.setResult(Boolean.FALSE);
                    }
                }
            } catch (Throwable th) {
            }
        }
    }

    static final class RecallInlineLabel<A, B extends A & Comparable<B>> extends XC_MethodHook {
        RecallInlineLabel() {
        }

        protected void afterHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) {
            View viewSlotView;
            boolean z;
            try {
                if (MadnessXEngine.saveDeletedOn()) {
                    MadnessXEngine.loadDeleted();
                    if (MadnessXEngine.DELMSGS.isEmpty() || methodHookParam.args == null || methodHookParam.args.length < 1 || MadnessXEngine.mtkClass == null) {
                        return;
                    }
                    try {
                        viewSlotView = MadnessXEngine.slotView(methodHookParam.thisObject);
                    } catch (Throwable th) {
                        viewSlotView = null;
                    }
                    View view = viewSlotView;
                    if (view instanceof View) {
                        String strDelRec = MadnessXEngine.delRec(methodHookParam.args[0]);
                        boolean z2 = strDelRec != null ? true : MadnessXEngine.DEBUG;
                        long jOptLong = 0;
                        if (z2) {
                            try {
                                jOptLong = new JSONObject(strDelRec).optLong("t", 0L);
                            } catch (Throwable th2) {
                            }
                            try {
                                SharedPreferences sharedPreferencesSp = MadnessXEngine.sp();
                                if (sharedPreferencesSp == null || !"1".equals(sharedPreferencesSp.getString("seconds", "0"))) {
                                    z = MadnessXEngine.DEBUG;
                                } else {
                                    z = true;
                                }
                            } catch (Throwable th3) {
                            }
                        } else {
                            z = MadnessXEngine.DEBUG;
                        }
                        Object objCallStaticMethod = XposedHelpers.callStaticMethod(MadnessXEngine.mtkClass, "setDeletedLabel", new Object[]{view, Boolean.valueOf(z2), Long.valueOf(jOptLong), Boolean.valueOf(z)});
                        if (z2) {
                            int i = MadnessXEngine.lblDump;
                            MadnessXEngine.lblDump = i + 1;
                            if (i < 3) {
                                MadnessXEngine.DLog("label uuid=" + MadnessXEngine.svc(methodHookParam.args[0], "getUuid") + " -> " + objCallStaticMethod);
                            }
                        }
                    }
                }
            } catch (Throwable th4) {
            }
        }
    }

    static final class RecallUpdaterLog extends XC_MethodHook<? extends RecallUpdaterLog> {
        RecallUpdaterLog() {
        }

        protected void beforeHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) {
            try {
                StringBuilder sb = new StringBuilder();
                if (methodHookParam.args != null) {
                    Object[] objArr = methodHookParam.args;
                    int length = objArr.length;
                    for (int i = 0; i < length; i++) {
                        Object obj = objArr[i];
                        sb.append(obj == null ? "null" : obj.getClass().getSimpleName()).append(' ');
                    }
                }
                MadnessXEngine.DLog("updater 0fw7." + methodHookParam.method.getName() + "(" + ((Object) sb) + ")");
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

    static final class RepostPeek {
        static final long FAIL_TTL_MS = 180000;
        static final long TTL_MS = 600000;
        static volatile ClassLoader cl;
        static volatile ExecutorService pool;
        static volatile String selfUid;
        static final ConcurrentHashMap<String, long[]> cache = new ConcurrentHashMap<>();
        static final Set<String> inFlight = Collections.newSetFromMap(new ConcurrentHashMap());
        static final Set<String> selfUids = Collections.newSetFromMap(new ConcurrentHashMap());
        static final ThreadLocal<Boolean> approxNow = new ThreadLocal<>();
        static volatile int dump = 0;
        static volatile boolean dumped = MadnessXEngine.DEBUG;
        static final ConcurrentHashMap<String, Long> written = new ConcurrentHashMap<>();
        static final Set<String> realUids = Collections.newSetFromMap(new ConcurrentHashMap());

        RepostPeek() {
        }

        static boolean carries(Class<?> cls, Class<?> cls2) {
            try {
                for (Field field : cls.getDeclaredFields()) {
                    if (field.getType() == cls2) {
                        return true;
                    }
                }
            } catch (Throwable th) {
            }
            return MadnessXEngine.DEBUG;
        }

        static void noteReal(String str, long j) {
            if (str == null || str.length() == 0 || "null".equals(str) || j <= 0) {
                return;
            }
            ConcurrentHashMap<String, Long> concurrentHashMap = written;
            Long l = concurrentHashMap.get(str);
            if ((l == null || j != l.longValue()) && realUids.add(str)) {
                concurrentHashMap.remove(str);
                cache.remove(str);
            }
        }

        static boolean patch(Object obj) {
            if (obj != null) {
                try {
                    if (MadnessXEngine.prefEq("online_track", "1")) {
                        Field declaredField = obj.getClass().getDeclaredField("LIZ");
                        declaredField.setAccessible(true);
                        Field declaredField2 = obj.getClass().getDeclaredField("LIZIZ");
                        declaredField2.setAccessible(true);
                        String strValueOf = String.valueOf(declaredField.get(obj));
                        long j = declaredField2.getLong(obj);
                        if (strValueOf.length() != 0 && !"null".equals(strValueOf) && !selfUids.contains(strValueOf) && !strValueOf.equals(selfUid())) {
                            if (realUids.contains(strValueOf)) {
                                return MadnessXEngine.DEBUG;
                            }
                            ConcurrentHashMap<String, Long> concurrentHashMap = written;
                            Long l = concurrentHashMap.get(strValueOf);
                            if (j > 0 && (l == null || j != l.longValue())) {
                                return MadnessXEngine.DEBUG;
                            }
                            long[] jArr = cache.get(strValueOf);
                            long jCurrentTimeMillis = System.currentTimeMillis();
                            if (jArr != null) {
                                if (jCurrentTimeMillis - jArr[1] > (jArr[0] > 0 ? TTL_MS : FAIL_TTL_MS)) {
                                    if (inFlight.add(strValueOf)) {
                                        pool().execute(new PeekTask(strValueOf));
                                    }
                                }
                            } else if (inFlight.add(strValueOf)) {
                                pool().execute(new PeekTask(strValueOf));
                            }
                            if (jArr != null) {
                                long j2 = jArr[0];
                                if (j2 > 0) {
                                    if (j != j2) {
                                        declaredField2.setLong(obj, j2);
                                        concurrentHashMap.put(strValueOf, Long.valueOf(jArr[0]));
                                    }
                                    return true;
                                }
                            }
                            int i = j > 0 ? 1 : 0;
                            return i;
                        }
                        return MadnessXEngine.DEBUG;
                    }
                } catch (Throwable th) {
                    int i2 = dump;
                    dump = i2 + 1;
                    if (i2 < 10) {
                        MadnessXEngine.RLog("PEEK patch error=" + th);
                    }
                    return MadnessXEngine.DEBUG;
                }
            }
            return MadnessXEngine.DEBUG;
        }

        static ExecutorService pool() {
            ExecutorService executorService = pool;
            if (executorService == null) {
                synchronized (RepostPeek.class) {
                    if (pool == null) {
                        pool = Executors.newSingleThreadExecutor();
                    }
                    executorService = pool;
                }
            }
            return executorService;
        }

        static Object responseOf(Object obj) {
            if (obj == null) {
                return null;
            }
            try {
                Object objFieldValueOfType = MadnessXEngine.fieldValueOfType(obj, "X.0Wl2");
                if (objFieldValueOfType != null) {
                    return objFieldValueOfType;
                }
            } catch (Throwable th) {
            }
            try {
                Field declaredField = obj.getClass().getDeclaredField("LIZIZ");
                declaredField.setAccessible(true);
                return declaredField.get(obj);
            } catch (Throwable th2) {
                return null;
            }
        }

        static String selfUid() {
            String str = selfUid;
            if (str != null) {
                return str;
            }
            try {
                Object objCallMethod = XposedHelpers.callMethod(XposedHelpers.callMethod(XposedHelpers.callStaticMethod(XposedHelpers.findClass("com.ss.android.ugc.aweme.framework.services.ServiceManager", cl), "get", new Object[0]), "getService", new Object[]{XposedHelpers.findClass("com.ss.android.ugc.aweme.IAccountUserService", cl)}), "getCurUserId", new Object[0]);
                if (objCallMethod != null && String.valueOf(objCallMethod).length() > 0 && !"0".equals(String.valueOf(objCallMethod))) {
                    selfUid = String.valueOf(objCallMethod);
                    selfUids.add(selfUid);
                    MadnessXEngine.RLog("PEEK self uid resolved");
                }
            } catch (Throwable th) {
                int i = dump;
                dump = 1 + i;
                if (i < 10) {
                    MadnessXEngine.RLog("PEEK self uid error=" + th);
                }
            }
            return selfUid;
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

    static final class SaveActionOpen<Z> extends XC_MethodHook<Map<List<Map<Z, List<Z>>>, Set<Map<Z, Z[]>>>> {
        static volatile int log = 0;

        SaveActionOpen() {
        }

        protected void afterHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) {
            Object obj;
            if (MadnessXEngine.unlockDownloadOn()) {
                try {
                    Method method = (Method) methodHookParam.method;
                    methodHookParam.getResult();
                    if ("enable".equals(method.getName())) {
                        obj = Boolean.TRUE;
                    } else {
                        obj = method.getReturnType() == Integer.TYPE ? 0 : Boolean.FALSE;
                    }
                    methodHookParam.setResult(obj);
                } catch (Throwable th) {
                }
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

    static final class SeenSlotBind<T extends SeenSlotBind<T>> extends XC_MethodHook<SeenSlotBind<T>> {
        final ClassLoader cl;

        SeenSlotBind(ClassLoader classLoader) {
            this.cl = classLoader;
        }

        protected void afterHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) {
            boolean zEquals;
            try {
                if (MadnessXEngine.mtkClass != null && methodHookParam.args != null && methodHookParam.args.length >= 1 && methodHookParam.args[0] != null) {
                    String name = methodHookParam.thisObject.getClass().getName();
                    boolean z = name.indexOf("InlineLabel") >= 0 ? true : MadnessXEngine.DEBUG;
                    boolean z2 = (name.indexOf("MessageStatus") < 0 || name.indexOf("Side") >= 0) ? MadnessXEngine.DEBUG : true;
                    if (!z && !z2) {
                        return;
                    }
                    Object obj = methodHookParam.args[0];
                    boolean zMcIsEncMsg = MadnessXEngine.mcIsEncMsg(obj);
                    boolean z3 = (MadnessXEngine.prefEq("read_ticks", "1") || zMcIsEncMsg) ? true : MadnessXEngine.DEBUG;
                    try {
                        boolean zEquals2 = Boolean.TRUE.equals(XposedHelpers.callStaticMethod(XposedHelpers.findClass("X.0WgQ", this.cl), "LJI", new Object[]{obj}));
                        try {
                            zEquals = Boolean.TRUE.equals(XposedHelpers.callMethod(obj, "isSuccessStatus", new Object[0]));
                        } catch (Throwable th) {
                            zEquals = true;
                        }
                        synchronized (MadnessXEngine.inlineTick) {
                            MadnessXEngine.inlineUuid.put(methodHookParam.thisObject, String.valueOf(XposedHelpers.callMethod(obj, "getUuid", new Object[0])));
                        }
                        if (!z3 || !zEquals2 || !zEquals) {
                            synchronized (MadnessXEngine.inlineTick) {
                                MadnessXEngine.inlineTick.remove(methodHookParam.thisObject);
                            }
                            Object objCallMethod = XposedHelpers.callMethod(methodHookParam.thisObject, "LJJJ", new Object[0]);
                            if (objCallMethod instanceof View) {
                                Object tag = ((View) objCallMethod).getTag();
                                if ((tag instanceof String) && MadnessXEngine.isTickGlyph((String) tag)) {
                                    ((View) objCallMethod).setTag(null);
                                    return;
                                }
                                return;
                            }
                            return;
                        }
                        String strValueOf = String.valueOf(XposedHelpers.callMethod(obj, "getUuid", new Object[0]));
                        boolean zIsReadByPeer = MadnessXEngine.isReadByPeer(obj, strValueOf);
                        if (MadnessXEngine.slotDump < 12) {
                            MadnessXEngine.slotDump++;
                            MadnessXEngine.RLog("SLOTTICK " + (z ? "inline" : "status") + " uuid=" + strValueOf + " read=" + zIsReadByPeer + " enc=" + zMcIsEncMsg);
                        }
                        if (z) {
                            MadnessXEngine.applyInlineTick(methodHookParam.thisObject, zIsReadByPeer, zMcIsEncMsg);
                        } else {
                            Object objCallMethod2 = XposedHelpers.callMethod(methodHookParam.thisObject, "LJJJ", new Object[0]);
                            if (objCallMethod2 instanceof View) {
                                XposedHelpers.callStaticMethod(MadnessXEngine.mtkClass, "drawSlotTick", new Object[]{objCallMethod2, Boolean.valueOf(zIsReadByPeer), Boolean.TRUE, Boolean.valueOf(zMcIsEncMsg)});
                            }
                        }
                        SlotRefresh slotRefresh = new SlotRefresh(methodHookParam.thisObject, z, obj, strValueOf, zMcIsEncMsg);
                        Object objCallMethod3 = XposedHelpers.callMethod(methodHookParam.thisObject, "LJJJ", new Object[0]);
                        if (objCallMethod3 instanceof View) {
                            ((View) objCallMethod3).postDelayed(slotRefresh, 150L);
                            ((View) objCallMethod3).postDelayed(slotRefresh, 700L);
                            return;
                        }
                        return;
                    } catch (Throwable th2) {
                        th = th2;
                    }
                    int i = MadnessXEngine.slotDump;
                    MadnessXEngine.slotDump = i + 1;
                    if (i < 12) {
                        MadnessXEngine.RLog("SLOTTICK error=" + th);
                    }
                }
            } catch (Throwable th3) {
                th = th3;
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

    static final class SideSlotForce extends XC_MethodHook<? extends SideSlotForce> {
        final ClassLoader cl;

        SideSlotForce(ClassLoader classLoader) {
            this.cl = classLoader;
        }

        protected void afterHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) {
            Object result;
            boolean zEquals = MadnessXEngine.DEBUG;
            try {
                if (MadnessXEngine.prefEq("read_ticks", "1") && (result = methodHookParam.getResult()) != null && !MadnessXEngine.firstBooleanField(result) && methodHookParam.args != null && methodHookParam.args.length >= 2 && methodHookParam.args[1] != null) {
                    Object obj = methodHookParam.args[1];
                    if (Boolean.TRUE.equals(XposedHelpers.callStaticMethod(XposedHelpers.findClass("X.0WgQ", this.cl), "LJI", new Object[]{obj}))) {
                        try {
                            zEquals = Boolean.TRUE.equals(XposedHelpers.callMethod(obj, "isSuccessStatus", new Object[0]));
                        } catch (Throwable th) {
                        }
                        if (zEquals) {
                            MadnessXEngine.setFirstBooleanField(result, true);
                            if (MadnessXEngine.sideForceDump < 10) {
                                MadnessXEngine.sideForceDump++;
                                MadnessXEngine.RLog("SIDE force assemble");
                            }
                        }
                    }
                }
            } catch (Throwable th2) {
                int i = MadnessXEngine.sideForceDump;
                MadnessXEngine.sideForceDump = i + 1;
                if (i < 10) {
                    MadnessXEngine.RLog("SIDE force error=" + th2);
                }
            }
        }
    }

    static final class SideStatusTick<T extends SideStatusTick<T>> extends XC_MethodHook<SideStatusTick<T>> {
        final ClassLoader cl;

        SideStatusTick(ClassLoader classLoader) {
            this.cl = classLoader;
        }

        protected void afterHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) {
            boolean zEquals;
            try {
                if (MadnessXEngine.sideDump < 10) {
                    MadnessXEngine.sideDump++;
                    MadnessXEngine.RLog("SIDE fired, read_ticks=" + MadnessXEngine.prefEq("read_ticks", "1") + " mtk=" + (MadnessXEngine.mtkClass != null ? true : MadnessXEngine.DEBUG) + " args=" + (methodHookParam.args == null ? 0 : methodHookParam.args.length));
                }
                if (MadnessXEngine.mtkClass != null && MadnessXEngine.prefEq("read_ticks", "1") && methodHookParam.args != null && methodHookParam.args.length != 0 && methodHookParam.args[0] != null) {
                    Object obj = methodHookParam.args[0];
                    try {
                        if (Boolean.TRUE.equals(XposedHelpers.callStaticMethod(XposedHelpers.findClass("X.0WgQ", this.cl), "LJI", new Object[]{obj}))) {
                            Object objCallMethod = XposedHelpers.callMethod(methodHookParam.thisObject, "ls", new Object[0]);
                            if (objCallMethod instanceof ViewGroup) {
                                String strValueOf = String.valueOf(XposedHelpers.callMethod(obj, "getUuid", new Object[0]));
                                boolean zIsReadByPeer = MadnessXEngine.isReadByPeer(obj, strValueOf);
                                try {
                                    zEquals = Boolean.TRUE.equals(XposedHelpers.callMethod(obj, "isSuccessStatus", new Object[0]));
                                } catch (Throwable th) {
                                    zEquals = true;
                                }
                                View view = (View) objCallMethod;
                                if (MadnessXEngine.sideDump < 14) {
                                    MadnessXEngine.sideDump++;
                                    MadnessXEngine.RLog("SIDE bind uuid=" + strValueOf + " read=" + zIsReadByPeer + " watermark=" + MadnessXEngine.readWatermark + " ok=" + zEquals + " box=" + view.getClass().getSimpleName() + " vis=" + view.getVisibility() + " " + view.getWidth() + "x" + view.getHeight() + " children=" + ((ViewGroup) objCallMethod).getChildCount());
                                    MadnessXEngine.RTree("SIDE box", view);
                                }
                                Class<?> cls = MadnessXEngine.mtkClass;
                                Object[] objArr = new Object[3];
                                objArr[0] = objCallMethod;
                                objArr[1] = Boolean.valueOf(zEquals);
                                objArr[2] = Integer.valueOf(zIsReadByPeer ? 1 : 0);
                                XposedHelpers.callStaticMethod(cls, "drawSendCheck", objArr);
                                view.postDelayed(new SideTickRetry(view, strValueOf, zEquals), 150L);
                                view.postDelayed(new SideTickRetry(view, strValueOf, zEquals), 600L);
                            }
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        int i = MadnessXEngine.sideDump;
                        MadnessXEngine.sideDump = i + 1;
                        if (i < 30) {
                            MadnessXEngine.RLog("SIDE error=" + th.getClass().getSimpleName() + ":" + th.getMessage());
                        }
                    }
                }
            } catch (Throwable th3) {
                th = th3;
            }
        }
    }

    static final class SideTickRetry implements Runnable {
        final View box;
        final boolean ok;
        final String uuid;

        SideTickRetry(View view, String str, boolean z) {
            this.box = view;
            this.uuid = str;
            this.ok = z;
        }

        @Override
        public void run() {
            try {
                if (MadnessXEngine.mtkClass != null && MadnessXEngine.prefEq("read_ticks", "1")) {
                    Boolean bool = MadnessXEngine.nativeReadByUuid.get(this.uuid);
                    Class<?> cls = MadnessXEngine.mtkClass;
                    Object[] objArr = new Object[3];
                    objArr[0] = this.box;
                    objArr[1] = Boolean.valueOf(this.ok);
                    objArr[2] = Integer.valueOf(Boolean.TRUE.equals(bool) ? 1 : 0);
                    XposedHelpers.callStaticMethod(cls, "drawSendCheck", objArr);
                }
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

    static final class SlotRefresh<A, B extends A & Comparable<B>> implements Runnable {
        final Object assem;
        final boolean enc;
        final boolean inline;
        final Object msg;
        final String uuid;

        SlotRefresh(Object obj, boolean z, Object obj2, String str, boolean z2) {
            this.assem = obj;
            this.inline = z;
            this.msg = obj2;
            this.uuid = str;
            this.enc = z2;
        }

        @Override
        public void run() {
            String str;
            try {
                if (MadnessXEngine.mtkClass == null) {
                    return;
                }
                synchronized (MadnessXEngine.inlineTick) {
                    str = MadnessXEngine.inlineUuid.get(this.assem);
                }
                if (str == null || str.equals(this.uuid)) {
                    boolean zIsReadByPeer = MadnessXEngine.isReadByPeer(this.msg, this.uuid);
                    if (this.inline) {
                        MadnessXEngine.applyInlineTick(this.assem, zIsReadByPeer, this.enc);
                        return;
                    }
                    Object objCallMethod = XposedHelpers.callMethod(this.assem, "LJJJ", new Object[0]);
                    if (objCallMethod instanceof View) {
                        XposedHelpers.callStaticMethod(MadnessXEngine.mtkClass, "drawSlotTick", new Object[]{objCallMethod, Boolean.valueOf(zIsReadByPeer), Boolean.TRUE, Boolean.valueOf(this.enc)});
                    }
                }
            } catch (Throwable th) {
            }
        }
    }

    static final class SlotVisibility extends XC_MethodHook<SlotVisibility[][][]> {
        SlotVisibility() {
        }

        protected void beforeHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) {
            boolean zContainsKey;
            try {
                if (MadnessXEngine.readSlotSeen && methodHookParam.args != null && methodHookParam.args.length >= 2) {
                    Object obj = methodHookParam.args[0];
                    Object obj2 = methodHookParam.args[1];
                    if ((obj2 instanceof View) && (obj instanceof Integer) && ((Integer) obj).intValue() != 0) {
                        synchronized (MadnessXEngine.readSlotRoots) {
                            zContainsKey = MadnessXEngine.readSlotRoots.containsKey(obj2);
                        }
                        if (zContainsKey && MadnessXEngine.prefEq("read_ticks", "1")) {
                            methodHookParam.args[0] = 0;
                        }
                    }
                }
            } catch (Throwable th) {
            }
        }
    }

    static final class SparkThirdOpen<T extends SparkThirdOpen<T>> extends XC_MethodHook<SparkThirdOpen<T>> {
        SparkThirdOpen() {
        }

        protected void beforeHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) {
            try {
                if (MadnessXEngine.prefOnByDefault("direct_links") && methodHookParam.args != null && methodHookParam.args.length >= 2) {
                    Object objectField = XposedHelpers.getObjectField(methodHookParam.args[methodHookParam.args.length - 1], "url");
                    String strValueOf = objectField == null ? null : String.valueOf(objectField);
                    if (MadnessXEngine.linkDump < 25) {
                        MadnessXEngine.linkDump++;
                        MadnessXEngine.RLog("SPARK open url=" + strValueOf);
                    }
                    String strUnwrapSafeLink = MadnessXEngine.unwrapSafeLink(strValueOf);
                    if (strUnwrapSafeLink == null) {
                        return;
                    }
                    Context contextAppCtx = methodHookParam.args[0] instanceof Context ? (Context) methodHookParam.args[0] : MadnessXEngine.appCtx();
                    if (contextAppCtx == null) {
                        contextAppCtx = MadnessXEngine.appCtx();
                    }
                    if (MadnessXEngine.openDirect(contextAppCtx, strUnwrapSafeLink)) {
                        methodHookParam.setResult((Object) null);
                    }
                }
            } catch (Throwable th) {
                int i = MadnessXEngine.linkDump;
                MadnessXEngine.linkDump = i + 1;
                if (i < 25) {
                    MadnessXEngine.RLog("SPARK error=" + th);
                }
            }
        }
    }

    static final class StatusText<A, B extends A & Comparable<B>> extends XC_MethodHook {
        StatusText() {
        }

        protected void beforeHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) {
            Object objCallStaticMethod;
            try {
                if (MadnessXEngine.mtkClass != null && methodHookParam.args != null && methodHookParam.args.length != 0 && (methodHookParam.args[0] instanceof CharSequence)) {
                    if (methodHookParam.thisObject instanceof View) {
                        Object tag = ((View) methodHookParam.thisObject).getTag();
                        if ((tag instanceof String) && MadnessXEngine.isTickGlyph((String) tag)) {
                            methodHookParam.args[0] = tag;
                            return;
                        }
                    }
                    CharSequence charSequence = (CharSequence) methodHookParam.args[0];
                    if (charSequence.length() <= 0 || charSequence.length() >= 8192 || charSequence.toString().indexOf(8291) < 0 || (objCallStaticMethod = XposedHelpers.callStaticMethod(MadnessXEngine.mtkClass, "decorateDecrypted", new Object[]{methodHookParam.thisObject, charSequence})) == null) {
                        return;
                    }
                    methodHookParam.args[0] = objCallStaticMethod;
                }
            } catch (Throwable th) {
            }
        }
    }

    static final class StickerDlAction extends XC_MethodHook<? extends StickerDlAction> {
        final ClassLoader cl;

        StickerDlAction(ClassLoader classLoader) {
            this.cl = classLoader;
        }

        protected void beforeHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) {
            Object objMakeMenuItem;
            boolean z = MadnessXEngine.DEBUG;
            try {
                if (MadnessXEngine.prefEq("sticker_dl", "1") && methodHookParam.args != null && methodHookParam.args.length >= 1 && methodHookParam.args[0] != null) {
                    Object obj = methodHookParam.args[0];
                    Object objectField = XposedHelpers.getObjectField(obj, "LIZJ");
                    if (objectField instanceof List) {
                        List list = (List) objectField;
                        if (list.isEmpty()) {
                            return;
                        }
                        Iterator it = list.iterator();
                        while (it.hasNext()) {
                            if ("mds_sticker_dl".equals(MadnessXEngine.strField(it.next(), "LIZ"))) {
                                return;
                            }
                        }
                        Object objectField2 = null;
                        int intField = 0;
                        for (Object obj2 : list) {
                            Object objectField3 = XposedHelpers.getObjectField(obj2, "LIZIZ");
                            if (objectField3 instanceof Enum) {
                                String strName = ((Enum) objectField3).name();
                                if ("FAV_STICKER".equals(strName) || "STICKER_STORE".equals(strName) || "VIDEO_STICKER".equals(strName)) {
                                    z = true;
                                }
                                if (strName.indexOf("PIN") >= 0 || strName.indexOf("DISMISS") >= 0 || strName.indexOf("DEBUG") >= 0) {
                                    objectField3 = objectField2;
                                }
                            } else {
                                objectField3 = objectField2;
                            }
                            Object objectField4 = XposedHelpers.getObjectField(obj2, "LIZJ");
                            if (intField == 0 && objectField4 != null && "X.0ndE".equals(objectField4.getClass().getName())) {
                                try {
                                    intField = XposedHelpers.getIntField(objectField4, "LIZ");
                                } catch (Throwable th) {
                                }
                            }
                            objectField2 = objectField3;
                        }
                        if (z) {
                            if (objectField2 == null) {
                                objectField2 = XposedHelpers.getObjectField(list.get(list.size() - 1), "LIZIZ");
                            }
                            if (objectField2 == null) {
                                return;
                            }
                            String strStickerUrlOf = MadnessXEngine.stickerUrlOf(this.cl, XposedHelpers.getObjectField(obj, "LIZIZ"));
                            MadnessXEngine.StkLog("panel rows=" + list.size() + " icon=" + intField + " url=" + strStickerUrlOf);
                            if (strStickerUrlOf == null || (objMakeMenuItem = MadnessXEngine.makeMenuItem(this.cl, objectField2, intField, "Скачать", strStickerUrlOf)) == null) {
                                return;
                            }
                            ArrayList arrayList = new ArrayList(list);
                            arrayList.add(objMakeMenuItem);
                            XposedHelpers.setObjectField(obj, "LIZJ", arrayList);
                        }
                    }
                }
            } catch (Throwable th2) {
                MadnessXEngine.StkLog("panel error=" + th2);
            }
        }
    }

    static final class StickerDlIcon extends XC_MethodHook<StickerDlIcon[][][]> {
        StickerDlIcon() {
        }

        protected void afterHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) {
            try {
                if (methodHookParam.args != null && methodHookParam.args.length >= 2 && MadnessXEngine.mtkClass != null) {
                    Object objFieldOfType = MadnessXEngine.fieldOfType(methodHookParam.thisObject, List.class);
                    if (objFieldOfType instanceof List) {
                        List list = (List) objFieldOfType;
                        int intValue = ((Integer) methodHookParam.args[1]).intValue();
                        if (intValue < 0 || intValue >= list.size() || !"mds_sticker_dl".equals(MadnessXEngine.strField(list.get(intValue), "LIZ"))) {
                            return;
                        }
                        Object objectField = XposedHelpers.getObjectField(methodHookParam.args[0], "itemView");
                        if (objectField instanceof View) {
                            XposedHelpers.callStaticMethod(MadnessXEngine.mtkClass, "paintStickerDlIcon", new Object[]{objectField});
                        }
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

    static final class UnlockDownloadAcl<A, B extends A & Comparable<B>> extends XC_MethodHook {
        UnlockDownloadAcl() {
        }

        protected void afterHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) {
            Object obj;
            if (MadnessXEngine.unlockDownloadOn()) {
                if ("getShowType".equals(methodHookParam.method.getName())) {
                    obj = 1;
                } else if (!"getMute".equals(methodHookParam.method.getName())) {
                    return;
                } else {
                    obj = Boolean.FALSE;
                }
                methodHookParam.setResult(obj);
            }
        }
    }

    static final class UnlockDownloadAclFix extends XC_MethodHook<? extends UnlockDownloadAclFix> {
        static volatile int aclLog = 0;

        UnlockDownloadAclFix() {
        }

        static void openAcl(Object obj) {
            if (obj == null) {
                return;
            }
            try {
                if (XposedHelpers.getIntField(obj, "code") != 0) {
                    XposedHelpers.setIntField(obj, "code", 0);
                }
            } catch (Throwable th) {
            }
            try {
                int intField = XposedHelpers.getIntField(obj, "showType");
                if (intField == 0 || intField == 1) {
                    XposedHelpers.setIntField(obj, "showType", 2);
                }
            } catch (Throwable th2) {
            }
            try {
                XposedHelpers.setObjectField(obj, "toastMsg", (Object) null);
            } catch (Throwable th3) {
            }
            try {
                XposedHelpers.setObjectField(obj, "popupMsg", (Object) null);
            } catch (Throwable th4) {
            }
        }

        protected void afterHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) {
            if (MadnessXEngine.unlockDownloadOn()) {
                try {
                    Object result = methodHookParam.getResult();
                    if (result == null) {
                        return;
                    }
                    String name = methodHookParam.method.getName();
                    if ("getVideoControl".equals(name)) {
                        try {
                            XposedHelpers.setObjectField(result, "allowDownload", Boolean.TRUE);
                        } catch (Throwable th) {
                        }
                        try {
                            XposedHelpers.setIntField(result, "preventDownloadType", 0);
                        } catch (Throwable th2) {
                        }
                    } else {
                        if (!"getAwemeACLShareInfo".equals(name)) {
                            openAcl(result);
                            return;
                        }
                        for (Field field : result.getClass().getDeclaredFields()) {
                            if (field.getName().toLowerCase(Locale.US).indexOf("download") >= 0) {
                                try {
                                    field.setAccessible(true);
                                    openAcl(field.get(result));
                                } catch (Throwable th3) {
                                }
                            }
                        }
                    }
                } catch (Throwable th4) {
                }
            }
        }
    }

    static final class UnlockDownloadModel<A, B extends A & Comparable<B>> extends XC_MethodHook {
        UnlockDownloadModel() {
        }

        protected void afterHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) {
            if (MadnessXEngine.unlockDownloadOn()) {
                try {
                    if ("isPreventDownload".equals(methodHookParam.method.getName())) {
                        methodHookParam.setResult(Boolean.FALSE);
                    }
                } catch (Throwable th) {
                }
            }
        }

        protected void beforeHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) {
            if (MadnessXEngine.unlockDownloadOn()) {
                try {
                    if (!"setPreventDownload".equals(methodHookParam.method.getName()) || methodHookParam.args.length <= 0) {
                        return;
                    }
                    methodHookParam.args[0] = Boolean.FALSE;
                } catch (Throwable th) {
                }
            }
        }
    }

    static final class UserGrab<Z> extends XC_MethodHook<Map<List<Map<Z, List<Z>>>, Set<Map<Z, Z[]>>>> {
        UserGrab() {
        }

        protected void afterHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) {
            try {
                if (methodHookParam.thisObject != null) {
                    MadnessXEngine.userPush(methodHookParam.thisObject);
                    MadnessXEngine.persistSoon();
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

    static final class VideoOwnerCapture extends XC_MethodHook<VideoOwnerCapture[][][]> {
        VideoOwnerCapture() {
        }

        protected void afterHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) {
            try {
                Object result = methodHookParam.getResult();
                if (result != null) {
                    synchronized (MadnessXEngine.videoOwner) {
                        try {
                            if (MadnessXEngine.videoOwner.get(result) != methodHookParam.thisObject) {
                                MadnessXEngine.videoOwner.put(result, methodHookParam.thisObject);
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                }
            } catch (Throwable th2) {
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

    static void DLog(String str) {
    }

    static void MDbg(String str) {
    }

    static void MLog(String str) {
    }

    static void RLog(String str) {
    }

    static void RTree(String str, View view) {
        try {
            RLog(str + " ---");
            rtree(view, 0);
        } catch (Throwable th) {
        }
    }

    static void SLog(String str) {
    }

    static void StkLog(String str) {
    }

    static void TLog(String str) {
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

    static Object activityKind(Object obj) {
        if (obj == null) {
            return null;
        }
        try {
            for (Field field : obj.getClass().getDeclaredFields()) {
                if (field.getType().isEnum()) {
                    field.setAccessible(true);
                    Object obj2 = field.get(obj);
                    if (obj2 != null) {
                        return obj2;
                    }
                }
            }
        } catch (Throwable th) {
        }
        return null;
    }

    static String activityText(Object obj) {
        if (obj == null) {
            return null;
        }
        try {
            for (Field field : obj.getClass().getDeclaredFields()) {
                if (field.getType() == String.class || CharSequence.class.isAssignableFrom(field.getType())) {
                    field.setAccessible(true);
                    Object obj2 = field.get(obj);
                    if (obj2 != null) {
                        return String.valueOf(obj2);
                    }
                }
            }
        } catch (Throwable th) {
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
            int i2 = Integer.parseInt(((Context) XposedHelpers.callStaticMethod(Class.forName("android.app.ActivityThread"), "currentApplication", new Object[0])).getSharedPreferences("ttmod", 0).getString("anim_style", "1"));
            return i2;
        } catch (Throwable th) {
            return 1;
        }
    }

    static boolean animTuneOn() {
        int i = animStylePref() != 0 ? 1 : 0;
        return i;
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

    static void applyCustomFont() {
        String string;
        Typeface typefaceCreateFromFile;
        try {
            SharedPreferences sharedPreferencesSp = sp();
            if (sharedPreferencesSp != null && (string = sharedPreferencesSp.getString("font_path", "")) != null && string.length() != 0) {
                File file = new File(string);
                if (file.exists() && (typefaceCreateFromFile = Typeface.createFromFile(file)) != null) {
                    try {
                        Field declaredField = Typeface.class.getDeclaredField("sSystemFontMap");
                        declaredField.setAccessible(true);
                        Object obj = declaredField.get(null);
                        if (obj instanceof Map) {
                            Map map = (Map) obj;
                            String[] strArr = {"sans-serif", "sans-serif-medium", "sans-serif-light", "sans-serif-thin", "sans-serif-black", "sans-serif-condensed", "serif", "monospace", "default", "normal"};
                            for (int i = 0; i < 10; i++) {
                                map.put(strArr[i], typefaceCreateFromFile);
                            }
                        }
                    } catch (Throwable th) {
                    }
                    String[] strArr2 = {"DEFAULT", "DEFAULT_BOLD", "SANS_SERIF", "SERIF", "MONOSPACE"};
                    for (int i2 = 0; i2 < 5; i2++) {
                        try {
                            Field declaredField2 = Typeface.class.getDeclaredField(strArr2[i2]);
                            declaredField2.setAccessible(true);
                            declaredField2.set(null, typefaceCreateFromFile);
                        } catch (Throwable th2) {
                        }
                    }
                    MDbg("MadnessXEngine: custom font applied " + string);
                }
            }
        } catch (Throwable th3) {
        }
    }

    static void applyInlineTick(Object obj, boolean z, boolean z2) {
        try {
            String strTickGlyph = tickGlyph(z);
            if (strTickGlyph == null) {
                return;
            }
            if (z2) {
                isTickGlyph("");
                if (tickKey != null) {
                    strTickGlyph = strTickGlyph + "\u2009" + tickKey;
                }
            }
            WeakHashMap<Object, String> weakHashMap = inlineTick;
            synchronized (weakHashMap) {
                weakHashMap.put(obj, strTickGlyph);
            }
            Object objFieldOfType = fieldOfType(obj, TextView.class);
            if (objFieldOfType != null) {
                XposedHelpers.callStaticMethod(mtkClass, "drawSlotTick", new Object[]{objFieldOfType, Boolean.valueOf(z), Boolean.TRUE, Boolean.valueOf(z2)});
            }
            Method methodMethodBySig = methodBySig(obj.getClass(), Void.TYPE, CharSequence.class);
            if (methodMethodBySig != null) {
                methodMethodBySig.invoke(obj, strTickGlyph);
            }
        } catch (Throwable th) {
            int i = slotDump;
            slotDump = i + 1;
            if (i < 12) {
                RLog("SLOTTICK apply error=" + th);
            }
        }
    }

    static void armLobby(ClassLoader classLoader) {
        if (classLoader == null || lobbyHooked) {
            return;
        }
        boolean z = DEBUG;
        XposedBridge.hookAllMethods(XposedHelpers.findClass("com.bytedance.lobby.google.GoogleAuth", classLoader), "isAvailable", new ForceBool(DEBUG));
        z = true;
        try {
            XposedBridge.hookAllMethods(XposedHelpers.findClass("com.bytedance.lobby.google.GoogleWebAuth", classLoader), "isAvailable", new ForceBool(true));
            z = true;
        } catch (Throwable th) {
        }
        if (z) {
            try {
                lobbyHooked = true;
                MLog("MadnessXEngine: Google web-login armed (isAvailable swap)");
            } catch (Throwable th2) {
            }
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

    static String avatarFromStr(String str) {
        if (str == null) {
            return null;
        }
        String strTrim = str.trim();
        if (strTrim.startsWith("http")) {
            return strTrim;
        }
        if (!strTrim.startsWith("{")) {
            return null;
        }
        try {
            JSONArray jSONArrayOptJSONArray = new JSONObject(strTrim).optJSONArray("url_list");
            if (jSONArrayOptJSONArray == null) {
                return null;
            }
            int i = 0;
            while (true) {
                if (i >= jSONArrayOptJSONArray.length()) {
                    String strOptString = jSONArrayOptJSONArray.length() > 0 ? jSONArrayOptJSONArray.optString(0, "") : "";
                    if (strOptString.startsWith("http")) {
                        return strOptString;
                    }
                    return null;
                }
                String strOptString2 = jSONArrayOptJSONArray.optString(i, "");
                if (strOptString2.startsWith("http") && strOptString2.indexOf(".jpeg") > 0) {
                    return strOptString2;
                }
                i++;
            }
        } catch (Throwable th) {
            return null;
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
                String strAvatarFromStr = avatarFromStr((String) XposedHelpers.callMethod(obj, strArr2[i2], new Object[0]));
                if (strAvatarFromStr != null && strAvatarFromStr.length() > 4) {
                    return strAvatarFromStr;
                }
            } catch (Throwable th2) {
            }
        }
        String[] strArr3 = {"avatarThumb", "avatarMedium", "avatarLarger"};
        for (int i3 = 0; i3 < 3; i3++) {
            try {
                String strUrlFrom2 = urlFrom(XposedHelpers.getObjectField(obj, strArr3[i3]));
                if (strUrlFrom2 != null && strUrlFrom2.length() > 4) {
                    return strUrlFrom2;
                }
            } catch (Throwable th3) {
            }
        }
        String[] strArr4 = {"avatarMediumStr", "avatarThumbStr", "avatarLargerStr"};
        for (int i4 = 0; i4 < 3; i4++) {
            try {
                Object objectField = XposedHelpers.getObjectField(obj, strArr4[i4]);
                String strAvatarFromStr2 = objectField instanceof String ? avatarFromStr((String) objectField) : null;
                if (strAvatarFromStr2 != null && strAvatarFromStr2.length() > 4) {
                    return strAvatarFromStr2;
                }
            } catch (Throwable th4) {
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

    static int blurRadiusPx() {
        float f;
        int i2 = 50;
        try {
            SharedPreferences sharedPreferencesSp = sp();
            if (sharedPreferencesSp != null) {
                i2 = Integer.parseInt(sharedPreferencesSp.getString("blur_alpha", "50"));
            }
        } catch (Throwable th) {
        }
        if (i2 < 0) {
            i2 = 0;
        }
        if (i2 > 100) {
            i2 = 100;
        }
        try {
            f = ((Context) XposedHelpers.callStaticMethod(Class.forName("android.app.ActivityThread"), "currentApplication", new Object[0])).getResources().getDisplayMetrics().density;
        } catch (Throwable th2) {
            f = 3.0f;
        }
        int i3 = (int) (i2 * 0.6f * f);
        if (i3 > 120) {
            i3 = 120;
        }
        return i3;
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

    static void captureDeleted(Object obj) {
        byte[] bArr;
        if (obj == null) {
            return;
        }
        try {
            loadDeleted();
            String strSvc = svc(obj, "getUuid");
            if (strSvc == null || strSvc.length() == 0 || DELMSGS.containsKey(strSvc)) {
                return;
            }
            JSONObject jSONObject = new JSONObject();
            String strSvc2 = svc(obj, "getContent");
            jSONObject.put("sid", svc(obj, "getMsgId"));
            jSONObject.put("snd", svc(obj, "getSender"));
            jSONObject.put("cid", svc(obj, "getConversationId"));
            jSONObject.put("mt", svc(obj, "getMsgType"));
            jSONObject.put("c", strSvc2 == null ? "" : strSvc2);
            try {
                Object objCallMethod = XposedHelpers.callMethod(obj, "getContentPB", new Object[0]);
                if (objCallMethod != null && (bArr = (byte[]) XposedHelpers.callMethod(objCallMethod, "toByteArray", new Object[0])) != null && bArr.length > 0) {
                    jSONObject.put("pb", Base64.encodeToString(bArr, 2));
                }
            } catch (Throwable th) {
            }
            jSONObject.put("t", System.currentTimeMillis());
            String string = jSONObject.toString();
            DELMSGS.put(strSvc, string);
            try {
                SharedPreferences sharedPreferencesDelSp = delSp();
                if (sharedPreferencesDelSp != null) {
                    sharedPreferencesDelSp.edit().putString("d:" + strSvc, string).apply();
                }
            } catch (Throwable th2) {
            }
            StringBuilder sbAppend = new StringBuilder().append("CAPTURED uuid=").append(strSvc).append(" sender=").append(svc(obj, "getSender")).append(" type=").append(svc(obj, "getMsgType")).append(" contentLen=").append(strSvc2 == null ? 0 : strSvc2.length()).append(" isRecalled=").append(svc(obj, "isRecalled")).append(" content=");
            if (strSvc2 == null) {
                strSvc2 = "";
            } else if (strSvc2.length() > 200) {
                strSvc2 = strSvc2.substring(0, 200);
            }
            DLog(sbAppend.append(strSvc2).toString());
        } catch (Throwable th3) {
            DLog("captureDeleted err " + th3);
        }
    }

    static View cellRootOf(View view) {
        for (int i = 0; i < 16; i++) {
            Object parent = view.getParent();
            if (!(parent instanceof View)) {
                break;
            }
            String name = parent.getClass().getName();
            if (name.contains("RecyclerView") || name.contains("DecorView") || name.contains("FragmentTabHost") || name.contains("ContentFrameLayout")) {
                break;
            }
            view = (View) parent;
        }
        return view;
    }

    static void cleanPhotoModel(Object obj) {
        if (obj == null) {
            return;
        }
        try {
            Object objectField = XposedHelpers.getObjectField(obj, "displayImageNoWatermark");
            if (objectField == null) {
                return;
            }
            String[] strArr = {"userWatermarkImage", "ownerWatermarkImage"};
            for (int i = 0; i < 2; i++) {
                String str = strArr[i];
                try {
                    if (XposedHelpers.getObjectField(obj, str) != objectField) {
                        XposedHelpers.setObjectField(obj, str, objectField);
                    }
                } catch (Throwable th) {
                }
            }
        } catch (Throwable th2) {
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
                    view.setBackgroundColor((16777215 & color) | (frostAlpha() << 24));
                }
            } else if (background != null && z && !(background instanceof RippleDrawable)) {
                Drawable drawableMutate = background.mutate();
                drawableMutate.setAlpha(frostAlpha());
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

    static void closeLongPressPanel() {
        try {
            Object obj = lpCtrl == null ? null : lpCtrl.get();
            if (obj == null) {
                return;
            }
            XposedHelpers.callMethod(obj, "LIZIZ", new Object[]{XposedHelpers.getStaticObjectField(XposedHelpers.findClass("X.0WWI", obj.getClass().getClassLoader()), "DISMISS")});
            StkLog("panel dismissed");
        } catch (Throwable th) {
            StkLog("panel dismiss error=" + th);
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

    static Typeface customFont() {
        String string;
        try {
            SharedPreferences sharedPreferencesSp = sp();
            if (sharedPreferencesSp != null && (string = sharedPreferencesSp.getString("font_path", "")) != null && string.length() != 0) {
                if (_customTried) {
                    return _customTf;
                }
                _customTried = true;
                File file = new File(string);
                if (!file.exists()) {
                    return null;
                }
                Typeface typefaceCreateFromFile = Typeface.createFromFile(file);
                _customTf = typefaceCreateFromFile;
                return typefaceCreateFromFile;
            }
            return null;
        } catch (Throwable th) {
            return null;
        }
    }

    static boolean declaresFetch(Class<?> cls) {
        int i;
        try {
            boolean z = DEBUG;
            Method[] methods = cls.getMethods();
            int length = methods.length;
            int i2 = 0;
            boolean z2 = DEBUG;
            while (true) {
                i = 1;
                if (i2 >= length) {
                    break;
                }
                Method method = methods[i2];
                if ("fetch".equals(method.getName()) && method.getParameterTypes().length == 3) {
                    z2 = true;
                }
                if ("clear".equals(method.getName()) && method.getParameterTypes().length == 0) {
                    z = true;
                }
                i2++;
            }
            if (!z2 || !z) {
                i = 0;
            }
            return i;
        } catch (Throwable th) {
            return DEBUG;
        }
    }

    static String delDisplayText(String str) {
        try {
            String strOptString = new JSONObject(str).optString("c", "");
            if (strOptString.length() == 0) {
                return "";
            }
            try {
                String strOptString2 = new JSONObject(strOptString).optString("text", "");
                return strOptString2.length() > 0 ? strOptString2 : "";
            } catch (Throwable th) {
            }
        } catch (Throwable th2) {
            return "";
        }
    }

    static String delRec(Object obj) {
        String strSvc;
        try {
            ConcurrentHashMap<String, String> concurrentHashMap = DELMSGS;
            if (!concurrentHashMap.isEmpty() && (strSvc = svc(obj, "getUuid")) != null) {
                return concurrentHashMap.get(strSvc);
            }
            return null;
        } catch (Throwable th) {
            return null;
        }
    }

    static SharedPreferences delSp() {
        try {
            Context contextAppCtx = appCtx();
            if (contextAppCtx == null) {
                return null;
            }
            return contextAppCtx.getSharedPreferences("ttmod_deleted", 0);
        } catch (Throwable th) {
            return null;
        }
    }

    static int dislikeScene(String str) {
        if (str == null) {
            return 0;
        }
        if ("homepage_follow".equals(str)) {
            return 1;
        }
        if ("homepage_friends".equals(str)) {
            return 199;
        }
        if ("homepage_explore".equals(str)) {
            return 233;
        }
        return "homepage_popular".equals(str) ? 200 : 0;
    }

    static void dispatchNativeBottomParent(View view) {
        try {
            if (mtkClass != null && view != null) {
                ViewParent parent = view.getParent();
                if (parent instanceof ViewGroup) {
                    XposedHelpers.callStaticMethod(mtkClass, "applyLiquidBarNative", new Object[]{parent});
                }
            }
        } catch (Throwable th) {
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
            try {
                Drawable background = view.getBackground();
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
                sbAppend.append(simpleName);
            } catch (Throwable th) {
            }
            if (view.getAlpha() != 1.0f) {
                sb.append(" a=").append(view.getAlpha());
            }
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

    static long epochOfActivity(Object obj) {
        if (obj == null) {
            return 0L;
        }
        try {
            synchronized (epochVal) {
                for (int i = 0; i < EPOCH_SLOTS; i++) {
                    WeakReference[] weakReferenceArr = epochKey;
                    WeakReference weakReference = weakReferenceArr[i];
                    if (weakReference != null) {
                        Object obj2 = weakReference.get();
                        if (obj2 == null) {
                            weakReferenceArr[i] = null;
                        } else if (obj2 == obj) {
                            return epochVal[i];
                        }
                    }
                }
                return 0L;
            }
        } catch (Throwable th) {
        }
    }

    static String f4(float f) {
        return String.format(Locale.US, "%.4f", Float.valueOf(f));
    }

    static Object fieldByClassName(Object obj, String str) {
        if (obj == null) {
            return null;
        }
        try {
            for (Field field : obj.getClass().getDeclaredFields()) {
                if (field.getType().getName().equals(str)) {
                    field.setAccessible(true);
                    return field.get(obj);
                }
            }
        } catch (Throwable th) {
        }
        return null;
    }

    static Object fieldOfType(Object obj, Class<?> cls) {
        if (obj == null) {
            return null;
        }
        try {
            for (Class<?> superclass = obj.getClass(); superclass != null && superclass != Object.class; superclass = superclass.getSuperclass()) {
                for (Field field : superclass.getDeclaredFields()) {
                    if (!Modifier.isStatic(field.getModifiers()) && cls.isAssignableFrom(field.getType())) {
                        field.setAccessible(true);
                        Object obj2 = field.get(obj);
                        if (obj2 != null) {
                            return obj2;
                        }
                    }
                }
            }
        } catch (Throwable th) {
        }
        return null;
    }

    static Object fieldValueOfType(Object obj, String str) {
        if (obj == null) {
            return null;
        }
        try {
            for (Field field : obj.getClass().getDeclaredFields()) {
                if (!field.getType().isPrimitive()) {
                    field.setAccessible(true);
                    Object obj2 = field.get(obj);
                    if (obj2 != null && obj2.getClass().getName().equals(str)) {
                        return obj2;
                    }
                }
            }
        } catch (Throwable th) {
        }
        return null;
    }

    static List<Object> filteredFeed(List<?> list) {
        boolean zPrefEq = prefEq("cf_ads", "1");
        boolean zPrefEq2 = prefEq("cf_live", "1");
        if (!zPrefEq && !zPrefEq2) {
            return null;
        }
        ArrayList arrayList = new ArrayList(list.size());
        Iterator<?> it = list.iterator();
        boolean z = DEBUG;
        while (it.hasNext()) {
            Object next = it.next();
            if ((next == null || !((zPrefEq && isAdAweme(next)) || (zPrefEq2 && isLiveAweme(next)))) ? DEBUG : true) {
                z = true;
            } else {
                arrayList.add(next);
            }
        }
        if (z) {
            return arrayList;
        }
        return null;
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
            Object objCallMethod2 = XposedHelpers.callMethod(CONV_STORE, "LJJIJ", new Object[0]);
            if (!(objCallMethod2 instanceof Map) || (obj = ((Map) objCallMethod2).get(str)) == null) {
                return null;
            }
            return obj;
        } catch (Throwable th2) {
            return null;
        }
    }

    static Method findFP(Class<?> cls, Class<?> cls2, int i, Class<?>... clsArr) {
        int i2;
        boolean z;
        if (cls == null) {
            return null;
        }
        for (Method method : cls.getDeclaredMethods()) {
            Class<?>[] parameterTypes = method.getParameterTypes();
            int length = parameterTypes.length;
            if (i >= 0) {
                if (length != i) {
                    continue;
                } else if (cls2 != null || cls2.isAssignableFrom(method.getReturnType())) {
                    i2 = 0;
                    while (true) {
                        if (i2 >= clsArr.length) {
                            z = true;
                            break;
                        }
                        if (parameterTypes[i2] != clsArr[i2]) {
                            z = DEBUG;
                            break;
                        }
                        i2++;
                    }
                    if (z) {
                        try {
                            method.setAccessible(true);
                        } catch (Throwable th) {
                        }
                        return method;
                    }
                }
            } else if (length < clsArr.length) {
                continue;
            } else if (cls2 != null) {
                i2 = 0;
                while (true) {
                    if (i2 >= clsArr.length) {
                        z = true;
                        break;
                    }
                    if (parameterTypes[i2] != clsArr[i2]) {
                        z = DEBUG;
                        break;
                    }
                    i2++;
                }
                if (z) {
                    method.setAccessible(true);
                    return method;
                }
            } else {
                i2 = 0;
                while (true) {
                    if (i2 >= clsArr.length) {
                        z = true;
                        break;
                    }
                    if (parameterTypes[i2] != clsArr[i2]) {
                        z = DEBUG;
                        break;
                    }
                    i2++;
                }
                if (z) {
                    method.setAccessible(true);
                    return method;
                }
            }
        }
        return null;
    }

    static Class<?> findMsgClass(ClassLoader classLoader) {
        try {
            return XposedHelpers.findClass("X.0drk", classLoader);
        } catch (Throwable th) {
            return Object.class;
        }
    }

    static boolean firstBooleanField(Object obj) {
        if (obj == null) {
            return DEBUG;
        }
        try {
            for (Field field : obj.getClass().getDeclaredFields()) {
                if (field.getType() == Boolean.TYPE || field.getType() == Boolean.class) {
                    field.setAccessible(true);
                    boolean zEquals = Boolean.TRUE.equals(field.get(obj));
                    return zEquals;
                }
            }
        } catch (Throwable th) {
        }
        return DEBUG;
    }

    static ImageView firstImageView(View view) {
        if (view instanceof ImageView) {
            return (ImageView) view;
        }
        if (!(view instanceof ViewGroup)) {
            return null;
        }
        ViewGroup viewGroup = (ViewGroup) view;
        for (int i = 0; i < viewGroup.getChildCount(); i++) {
            ImageView imageViewFirstImageView = firstImageView(viewGroup.getChildAt(i));
            if (imageViewFirstImageView != null) {
                return imageViewFirstImageView;
            }
        }
        return null;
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

    static String firstUrlOfComponent(Object obj) {
        if (obj == null) {
            return null;
        }
        try {
            Object objectField = XposedHelpers.getObjectField(obj, "urls");
            if (!(objectField instanceof List)) {
                return null;
            }
            Iterator it = ((List) objectField).iterator();
            while (it.hasNext()) {
                Object next = it.next();
                String strValueOf = next == null ? null : String.valueOf(next);
                if (strValueOf != null && strValueOf.startsWith("http")) {
                    return strValueOf;
                }
            }
        } catch (Throwable th) {
        }
        return null;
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
        boolean z = DEBUG;
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(j);
        Calendar calendar2 = Calendar.getInstance();
        String str = new SimpleDateFormat(hmFmt()).format(new Date(j));
        if (((((long) calendar2.get(1)) * 366) + ((long) calendar2.get(6))) - ((((long) calendar.get(1)) * 366) + ((long) calendar.get(6))) <= 0) {
            return str;
        }
        if (calendar.get(1) == calendar2.get(1)) {
            z = true;
        }
        return new SimpleDateFormat(z ? "dd.MM" : "dd.MM.yy").format(new Date(j)) + " " + str;
    }

    static void friendPush(Object obj) {
        String strValueOf;
        String str;
        String str2 = "";
        if (obj == null) {
            return;
        }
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
                    try {
                        str = (String) XposedHelpers.callMethod(obj, "getNickName", new Object[0]);
                    } catch (Throwable th3) {
                    }
                }
                String strAvatarUrl = avatarUrl(obj);
                ConcurrentHashMap<String, String[]> concurrentHashMap = USERS;
                String[] strArr = concurrentHashMap.get(strValueOf);
                if (str == null || str.length() <= 0) {
                    str = strArr != null ? strArr[0] : "";
                }
                if (strAvatarUrl == null || strAvatarUrl.length() <= 0) {
                    strAvatarUrl = (strArr == null || strArr.length <= 1) ? "" : strArr[1];
                }
                String[] strArr2 = new String[3];
                if (str == null) {
                    str = "";
                }
                strArr2[0] = str;
                if (strAvatarUrl != null) {
                    str2 = strAvatarUrl;
                }
                strArr2[1] = str2;
                strArr2[2] = "1";
                concurrentHashMap.put(strValueOf, strArr2);
                persistSoon();
            } catch (Throwable th4) {
            }
        }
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

    static int frostAlpha() {
        int i2 = 50;
        try {
            SharedPreferences sharedPreferencesSp = sp();
            if (sharedPreferencesSp != null) {
                i2 = Integer.parseInt(sharedPreferencesSp.getString("blur_alpha", "50"));
            }
        } catch (Throwable th) {
        }
        int i3 = i2 >= 0 ? i2 : 0;
        if (i3 > 100) {
            i3 = 100;
        }
        int i4 = (int) (((100 - i3) * 255) / 100.0f);
        if (i4 < 10) {
            i4 = 10;
        }
        if (i4 > 255) {
            i4 = 255;
        }
        return i4;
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
                view.setBackgroundColor((color & 16777215) | (frostAlpha() << 24));
                return;
            }
            if (background == null || !z2 || z || (background instanceof RippleDrawable)) {
                return;
            }
            Drawable drawableMutate = background.mutate();
            drawableMutate.setAlpha(frostAlpha());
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
            Object objCallMethod = XposedHelpers.callMethod(CONV_STORE, "LJJIJ", new Object[0]);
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

    static void harvestMAF() {
        int i = 0;
        try {
            ClassLoader classLoader = APP_CL;
            if (classLoader == null) {
                classLoader = MadnessXEngine.class.getClassLoader();
            }
            if (MAF_CLASS == null) {
                MAF_CLASS = XposedHelpers.findClass("com.ss.android.ugc.aweme.im.sharepanel.impl.relations.data.manager.MAFListManager", classLoader);
            }
            Object staticObjectField = XposedHelpers.getStaticObjectField(MAF_CLASS, "LJ");
            if (staticObjectField instanceof List) {
                for (Object obj : (List) staticObjectField) {
                    if (obj != null) {
                        friendPush(obj);
                        i++;
                    }
                }
                if (i > 0) {
                    MDbg("MadnessXEngine: harvested " + i + " mutual friends (MAF)");
                }
            }
        } catch (Throwable th) {
        }
    }

    static boolean hasClockTail(String str) {
        if (str == null) {
            return DEBUG;
        }
        String strTrim = str.trim();
        int iLastIndexOf = strTrim.lastIndexOf(32);
        if (iLastIndexOf >= 0) {
            strTrim = strTrim.substring(iLastIndexOf + 1);
        }
        int iIndexOf = strTrim.indexOf(58);
        if (iIndexOf < 1 || iIndexOf >= strTrim.length() - 1) {
            return DEBUG;
        }
        for (int i = 0; i < strTrim.length(); i++) {
            char cCharAt = strTrim.charAt(i);
            if (cCharAt != ':' && !Character.isDigit(cCharAt)) {
                return DEBUG;
            }
        }
        return true;
    }

    static boolean hasMethodNamed(Class<?> cls, String str) {
        while (cls != null && cls != Object.class) {
            for (Method method : cls.getDeclaredMethods()) {
                if (method.getName().equals(str)) {
                    return true;
                }
            }
            cls = cls.getSuperclass();
        }
        return DEBUG;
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
            Class clsFindClass2 = XposedHelpers.findClass("X.0zOk", classLoader);
            AlwaysFalseCheck alwaysFalseCheck = new AlwaysFalseCheck();
            SanitizeReport sanitizeReport = new SanitizeReport();
            HashSet hashSet = new HashSet();
            HashSet hashSet2 = new HashSet();
            for (Method method : clsFindClass2.getDeclaredMethods()) {
                Class<?> returnType = method.getReturnType();
                if (returnType == Boolean.TYPE) {
                    if (hashSet.add(method.getName())) {
                        XposedBridge.hookAllMethods(clsFindClass2, method.getName(), alwaysFalseCheck);
                    }
                } else if (Map.class.isAssignableFrom(returnType) && hashSet2.add(method.getName())) {
                    XposedBridge.hookAllMethods(clsFindClass2, method.getName(), sanitizeReport);
                }
            }
            MDbg("MadnessXEngine: 0X9X behavioural block (" + hashSet.size() + " bool -> false, " + hashSet2.size() + " report -> sanitised)");
        } catch (Throwable th4) {
            MDbg("MadnessXEngine: no detect stub HookTargets.DETECT_STUB (" + th4 + ")");
        }
        String[] strArr = {"X.12qy", "X.12nc"};
        for (int i = 0; i < 2; i++) {
            try {
                Class clsFindClass3 = XposedHelpers.findClass(strArr[i], classLoader);
                AlwaysFalseCheck alwaysFalseCheck2 = new AlwaysFalseCheck();
                HashSet hashSet3 = new HashSet();
                for (Method method2 : clsFindClass3.getDeclaredMethods()) {
                    if (method2.getReturnType() == Boolean.TYPE && hashSet3.add(method2.getName())) {
                        XposedBridge.hookAllMethods(clsFindClass3, method2.getName(), alwaysFalseCheck2);
                    }
                }
            } catch (Throwable th5) {
            }
        }
        MDbg("MadnessXEngine: TikTok environment checks blocked behaviourally (root/emulator/proxy/adb/accessibility/hook-report)");
    }

    static int hookFP(Class<?> cls, XC_MethodHook xC_MethodHook, Class<?> cls2, int i, Class<?>... clsArr) {
        boolean z;
        if (cls == null) {
            return 0;
        }
        int i2 = 0;
        for (Method method : cls.getDeclaredMethods()) {
            Class<?>[] parameterTypes = method.getParameterTypes();
            int length = parameterTypes.length;
            if (i < 0 ? length >= clsArr.length : length == i) {
                if (cls2 == null || method.getReturnType() == cls2) {
                    int i3 = 0;
                    while (true) {
                        if (i3 >= clsArr.length) {
                            z = true;
                            break;
                        }
                        if (parameterTypes[i3] != clsArr[i3]) {
                            z = DEBUG;
                            break;
                        }
                        i3++;
                    }
                    if (z) {
                        try {
                            XposedBridge.hookMethod(method, xC_MethodHook);
                            i2++;
                        } catch (Throwable th) {
                        }
                    }
                }
            }
        }
        return 0;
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
        double dCos = (float) Math.cos(radians);
        double dSin = (float) Math.sin(radians);
        double d = 0.715d - (dCos * 0.715d);
        double d2 = dSin * 0.715d;
        double d3 = 0.072d - (dCos * 0.072d);
        double d4 = 0.213d - (dCos * 0.213d);
        return new ColorMatrixColorFilter(new float[]{(float) (((dCos * 0.787d) + 0.213d) - (dSin * 0.213d)), (float) (d - d2), (float) (d3 + (dSin * 0.928d)), 0.0f, 0.0f, (float) ((0.143d * dSin) + d4), (float) ((0.285d * dCos) + 0.715d + (0.14d * dSin)), (float) (d3 - (0.283d * dSin)), 0.0f, 0.0f, (float) (d4 - (dSin * 0.787d)), (float) (d + d2), (float) ((dCos * 0.928d) + 0.072d + (dSin * 0.072d)), 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f});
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

    static boolean isAccentSrc(int i) {
        int i2 = i & 16777215;
        for (int i3 : ACCENT_SRC) {
            if (i3 == i2) {
                return true;
            }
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
        try {
            Object objTryCall2 = tryCall(obj, "isSoftAd");
            if ((objTryCall2 instanceof Boolean) && ((Boolean) objTryCall2).booleanValue()) {
                return true;
            }
        } catch (Throwable th3) {
        }
        try {
            Object objTryCall3 = tryCall(obj, "getAdAwemeSource");
            if ((objTryCall3 instanceof Number) && ((Number) objTryCall3).intValue() != 0) {
                return true;
            }
        } catch (Throwable th4) {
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

    static boolean isCommunityProtocol(Object obj) {
        Object objCallMethod;
        if (obj == null) {
            return DEBUG;
        }
        String name = obj.getClass().getName();
        if ("com.ss.android.ugc.aweme.homepage.ui.view.tab.top.protocol.ActivityTabProtocol".equals(name) || "com.ss.android.ugc.aweme.explore.entrance.ExploreXTabProtocol".equals(name)) {
            return true;
        }
        try {
            objCallMethod = XposedHelpers.callMethod(obj, "tag", new Object[0]);
        } catch (Throwable th) {
            objCallMethod = null;
        }
        Object objCallMethod2 = objCallMethod;
        if (objCallMethod2 == null) {
            try {
                objCallMethod2 = XposedHelpers.callMethod(obj, "getTag", new Object[0]);
            } catch (Throwable th2) {
            }
        }
        String strValueOf = objCallMethod2 == null ? "" : String.valueOf(objCallMethod2);
        int i = ("activity".equalsIgnoreCase(strValueOf) || "homepage_explore".equalsIgnoreCase(strValueOf)) ? 1 : 0;
        return i;
    }

    static boolean isInAppBrowser(Intent intent) {
        String host;
        try {
            ComponentName component = intent.getComponent();
            String className = component != null ? component.getClassName() : null;
            if (className != null) {
                String lowerCase = className.toLowerCase(Locale.US);
                if (lowerCase.indexOf("crossplatform") >= 0 || lowerCase.indexOf("sparkactivity") >= 0 || lowerCase.indexOf("bulletcontainer") >= 0) {
                    return true;
                }
            }
            Uri data = intent.getData();
            if (data != null && (host = data.getHost()) != null && (host.equals("webview") || host.equals("lynxview") || host.equals("spark"))) {
                return true;
            }
        } catch (Throwable th) {
        }
        return DEBUG;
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
        try {
            if (tryCall(obj, "getStreamUrlModel") != null) {
                return true;
            }
        } catch (Throwable th3) {
        }
        try {
            if (tryCall(obj, "getRoomFeedCellStruct") != null) {
                return true;
            }
        } catch (Throwable th4) {
        }
        try {
            Object objTryCall2 = tryCall(obj, "getAwemeType");
            if ((objTryCall2 instanceof Number) && ((Number) objTryCall2).intValue() == 101) {
                return true;
            }
        } catch (Throwable th5) {
        }
        return DEBUG;
    }

    static boolean isReadByPeer(Object obj, String str) {
        try {
            Object objCallMethod = XposedHelpers.callMethod(obj, "getIndex", new Object[0]);
            if (objCallMethod instanceof Number) {
                long jLongValue = ((Number) objCallMethod).longValue();
                if (str != null) {
                    readUuidIndex.put(str, Long.valueOf(jLongValue));
                }
                Long lPeerReadIndexFor = peerReadIndexFor(obj);
                if (lPeerReadIndexFor != null) {
                    if (tickDump < 40) {
                        tickDump++;
                        RLog("TICK uuid=" + str + " index=" + jLongValue + " peerRead=" + lPeerReadIndexFor + " -> " + (jLongValue <= lPeerReadIndexFor.longValue() ? true : DEBUG));
                    }
                    int i = jLongValue <= lPeerReadIndexFor.longValue() ? 1 : 0;
                    return i;
                }
                long j = readWatermark;
                if (j > 0) {
                    int i2 = jLongValue <= j ? 1 : 0;
                    return i2;
                }
            }
        } catch (Throwable th) {
            int i3 = tickDump;
            tickDump = i3 + 1;
            if (i3 < 40) {
                RLog("TICK error=" + th);
            }
        }
        Boolean bool = nativeReadByUuid.get(str);
        int i4 = (bool == null || !bool.booleanValue()) ? 0 : 1;
        return i4;
    }

    static boolean isStaticSingleton(Object obj) {
        if (obj == null) {
            return DEBUG;
        }
        try {
            for (Field field : obj.getClass().getDeclaredFields()) {
                if (Modifier.isStatic(field.getModifiers()) && field.getType() == obj.getClass()) {
                    field.setAccessible(true);
                    if (field.get(null) == obj) {
                        return true;
                    }
                }
            }
        } catch (Throwable th) {
        }
        return DEBUG;
    }

    static boolean isTickGlyph(String str) {
        Class<?> cls;
        int i = 0;
        try {
            if (tickOne == null && (cls = mtkClass) != null) {
                tickOne = (String) XposedHelpers.getStaticObjectField(cls, "TI_CHECK");
                tickTwo = (String) XposedHelpers.getStaticObjectField(mtkClass, "TI_CHECKS");
                tickKey = (String) XposedHelpers.getStaticObjectField(mtkClass, "TI_KEY");
            }
        } catch (Throwable th) {
        }
        if (str == null) {
            return DEBUG;
        }
        if ((tickTwo != null && str.startsWith(tickTwo)) || (tickOne != null && str.startsWith(tickOne))) {
            i = 1;
        }
        return i;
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

    static long lastReadOf(String str, ClassLoader classLoader) {
        Object obj;
        if (str != null) {
            try {
                if (str.length() != 0 && !"null".equals(str)) {
                    Object objFindConv = findConv(str);
                    if (objFindConv == null) {
                        objFindConv = XposedHelpers.callStaticMethod(XposedHelpers.findClass("X.0fR8", classLoader), "LJIL", new Object[]{str});
                    }
                    if (objFindConv == null) {
                        return 0L;
                    }
                    Object objCallMethod = XposedHelpers.callMethod(objFindConv, "getLocalExt", new Object[0]);
                    if (!(objCallMethod instanceof Map) || (obj = ((Map) objCallMethod).get("key_local_ext_last_read_time_millis")) == null) {
                        return 0L;
                    }
                    long j = Long.parseLong(String.valueOf(obj));
                    return j < 100000000000L ? j * 1000 : j;
                }
            } catch (Throwable th) {
            }
        }
        return 0L;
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

    static void loadDeleted() {
        int i = 0;
        SharedPreferences sharedPreferencesDelSp = delSp();
        if (sharedPreferencesDelSp == null) {
            return;
        }
        try {
            i = sharedPreferencesDelSp.getInt("gen", 0);
        } catch (Throwable th) {
        }
        if (delLoaded && i == delGen) {
            return;
        }
        if (delLoaded) {
            DELMSGS.clear();
            DLog("store generation " + delGen + " -> " + i + ", reloading");
        }
        delGen = i;
        delLoaded = true;
        try {
            for (Map.Entry<String, ?> entry : sharedPreferencesDelSp.getAll().entrySet()) {
                String key = entry.getKey();
                Object value = entry.getValue();
                if (key != null && key.startsWith("d:") && (value instanceof String)) {
                    DELMSGS.put(key.substring(2), (String) value);
                }
            }
            DLog("loaded " + DELMSGS.size() + " saved deleted messages");
        } catch (Throwable th2) {
        }
    }

    static void loadNetCfg() {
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
                        int i = 4;
                        int i2 = blockProfile ? 2 : 0;
                        if (!blockOnline) {
                            i = 0;
                        }
                        netCfg = (blockRead ? 8 : 0) | i2 | i;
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
                        String[] strArr = new String[3];
                        strArr[0] = strArrSplit[1];
                        strArr[1] = strArrSplit.length > 2 ? strArrSplit[2] : "";
                        strArr[2] = strArrSplit.length > 3 ? strArrSplit[3] : "0";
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

    static boolean lottieRed(float f, float f2, float f3) {
        int i = 0;
        if (f >= 0.85f && f2 <= 0.3f && f3 >= 0.15f && f3 <= 0.45f) {
            i = 1;
        }
        return i;
    }

    static Object makeMenuItem(ClassLoader classLoader, Object obj, int i, String str, String str2) {
        Object staticObjectField;
        Constructor<?>[] declaredConstructors;
        int length;
        int i2;
        Constructor<?> constructor;
        try {
            Class clsFindClass = XposedHelpers.findClass("X.0ndX", classLoader);
            Class clsFindClass2 = XposedHelpers.findClass("X.0ndE", classLoader);
            Class clsFindClass3 = XposedHelpers.findClass("X.0ndB", classLoader);
            Class clsFindClass4 = XposedHelpers.findClass("X.0ndS", classLoader);
            Class clsFindClass5 = XposedHelpers.findClass("X.0nln", classLoader);
            Class clsFindClass6 = XposedHelpers.findClass("kotlin.jvm.functions.Function1", classLoader);
            try {
                staticObjectField = XposedHelpers.getStaticObjectField(clsFindClass4, "PRIMARY");
                while (true) {
                    if (i2 >= length) {
                        constructor = null;
                        break;
                    }
                    constructor = declaredConstructors[i2];
                    if (constructor.getParameterTypes().length == 8) {
                        break;
                    }
                    i2++;
                }
            } catch (Throwable th) {
                staticObjectField = null;
            }
            if (staticObjectField == null) {
                staticObjectField = clsFindClass4.getEnumConstants()[0];
            }
            Object objNewProxyInstance = Proxy.newProxyInstance(classLoader, new Class[]{clsFindClass6}, new ClickFn(str2));
            declaredConstructors = clsFindClass.getDeclaredConstructors();
            length = declaredConstructors.length;
            i2 = 0;
            if (constructor == null) {
                return null;
            }
            constructor.setAccessible(true);
            return constructor.newInstance("mds_sticker_dl", obj, XposedHelpers.newInstance(clsFindClass2, new Object[]{Integer.valueOf(i)}), XposedHelpers.newInstance(clsFindClass3, new Object[]{str}), staticObjectField, XposedHelpers.newInstance(clsFindClass5, new Object[0]), Boolean.FALSE, objNewProxyInstance);
        } catch (Throwable th2) {
            StkLog("row build error=" + th2);
            return null;
        }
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

    static CharSequence mcDecryptEmbedded(CharSequence charSequence) {
        String string;
        int iIndexOf;
        char cCharAt;
        int length = 0;
        if (charSequence == null || (iIndexOf = (string = charSequence.toString()).indexOf("\u2060\u200b\u2060")) < 0) {
            return null;
        }
        StringBuilder sb = new StringBuilder();
        for (iIndexOf = (string = charSequence.toString()).indexOf("\u2060\u200b\u2060"); iIndexOf >= 0; iIndexOf = string.indexOf("\u2060\u200b\u2060", length)) {
            sb.append((CharSequence) string, length, iIndexOf);
            length = "\u2060\u200b\u2060".length() + iIndexOf;
            while (length < string.length() && (((cCharAt = string.charAt(length)) >= 'A' && cCharAt <= 'Z') || ((cCharAt >= 'a' && cCharAt <= 'z') || ((cCharAt >= '0' && cCharAt <= '9') || cCharAt == '-' || cCharAt == '_' || cCharAt == 8203)))) {
                length++;
            }
            String strDecrypt = MadCrypt.decrypt(string.substring(iIndexOf, length));
            if (strDecrypt == null) {
                strDecrypt = "🔒 MadCrypt";
            }
            sb.append(strDecrypt);
        }
        sb.append(string.substring(length));
        return sb.toString();
    }

    static void mcEncTextContent(Object obj) {
        String strRawKey;
        String strEncrypt;
        if (obj != null) {
            try {
                if (MadCrypt.on()) {
                    String str = null;
                    String strPeerOf = CUR_CONV == null ? null : peerOf(CUR_CONV);
                    if (strPeerOf == null || (strRawKey = MadCrypt.rawKey(strPeerOf)) == null) {
                        return;
                    }
                    try {
                        str = (String) XposedHelpers.getObjectField(obj, "text");
                    } catch (Throwable th) {
                    }
                    if (str == null || str.length() == 0 || MadCrypt.marked(str) || (strEncrypt = MadCrypt.encrypt(str, strRawKey)) == null) {
                        return;
                    }
                    XposedHelpers.setObjectField(obj, "text", strEncrypt);
                }
            } catch (Throwable th2) {
            }
        }
    }

    static void mcEncryptMessage(Object obj) {
        String str;
        String strPeerOf;
        String strRawKey;
        String str2;
        String strEncrypt;
        if (obj != null) {
            try {
                if (MadCrypt.on()) {
                    try {
                        str = (String) XposedHelpers.callMethod(obj, "getConversationId", new Object[0]);
                    } catch (Throwable th) {
                        str = null;
                    }
                    if (str == null || (strPeerOf = peerOf(str)) == null || (strRawKey = MadCrypt.rawKey(strPeerOf)) == null) {
                        return;
                    }
                    try {
                        str2 = (String) XposedHelpers.callMethod(obj, "getContent", new Object[0]);
                    } catch (Throwable th2) {
                        str2 = null;
                    }
                    if (str2 == null || str2.indexOf("\"text\"") < 0) {
                        return;
                    }
                    try {
                        JSONObject jSONObject = new JSONObject(str2);
                        String strOptString = jSONObject.optString("text", null);
                        if (strOptString == null || strOptString.length() == 0 || MadCrypt.marked(strOptString) || (strEncrypt = MadCrypt.encrypt(strOptString, strRawKey)) == null) {
                            return;
                        }
                        jSONObject.put("text", strEncrypt);
                        boolean z = DEBUG;
                        try {
                            XposedHelpers.callMethod(obj, "setContent", new Object[]{jSONObject.toString()});
                            z = true;
                        } catch (Throwable th3) {
                        }
                        if (z) {
                            return;
                        }
                        XposedHelpers.setObjectField(obj, "content", jSONObject.toString());
                    } catch (Throwable th4) {
                    }
                }
            } catch (Throwable th5) {
            }
        }
    }

    static void mcFixNotification(Notification notification, int i) {
        if (notification == null || i > 2) {
            return;
        }
        try {
            CharSequence charSequenceMcDecryptEmbedded = mcDecryptEmbedded(notification.tickerText);
            if (charSequenceMcDecryptEmbedded != null) {
                notification.tickerText = charSequenceMcDecryptEmbedded;
            }
        } catch (Throwable th) {
        }
        try {
            Bundle bundle = notification.extras;
            if (bundle != null) {
                for (String str : new ArrayList(bundle.keySet())) {
                    Object obj = bundle.get(str);
                    if (obj instanceof CharSequence) {
                        CharSequence charSequenceMcDecryptEmbedded2 = mcDecryptEmbedded((CharSequence) obj);
                        if (charSequenceMcDecryptEmbedded2 != null) {
                            bundle.putCharSequence(str, charSequenceMcDecryptEmbedded2);
                        }
                    } else if (obj instanceof CharSequence[]) {
                        CharSequence[] charSequenceArr = (CharSequence[]) obj;
                        boolean z = DEBUG;
                        for (int i2 = 0; i2 < charSequenceArr.length; i2++) {
                            CharSequence charSequenceMcDecryptEmbedded3 = mcDecryptEmbedded(charSequenceArr[i2]);
                            if (charSequenceMcDecryptEmbedded3 != null) {
                                charSequenceArr[i2] = charSequenceMcDecryptEmbedded3;
                                z = true;
                            }
                        }
                        if (z) {
                            bundle.putCharSequenceArray(str, charSequenceArr);
                        }
                    } else if (obj instanceof Parcelable[]) {
                        for (Parcelable parcelable : (Parcelable[]) obj) {
                            if (parcelable instanceof Bundle) {
                                Bundle bundle2 = (Bundle) parcelable;
                                CharSequence charSequenceMcDecryptEmbedded4 = mcDecryptEmbedded(bundle2.getCharSequence("text"));
                                if (charSequenceMcDecryptEmbedded4 != null) {
                                    bundle2.putCharSequence("text", charSequenceMcDecryptEmbedded4);
                                }
                            }
                        }
                    }
                }
            }
        } catch (Throwable th2) {
        }
        try {
            mcFixNotification(notification.publicVersion, i + 1);
        } catch (Throwable th3) {
        }
    }

    public static void mcFriendsPing() {
        try {
            harvestConvs();
            harvestMAF();
        } catch (Throwable th) {
        }
    }

    static boolean mcIsEncMsg(Object obj) {
        int i = 0;
        try {
            String str = (String) XposedHelpers.callMethod(obj, "getContent", new Object[0]);
            if (str != null && str.indexOf("\"text\"") >= 0) {
                String strOptString = new JSONObject(str).optString("text", null);
                if (strOptString != null && MadCrypt.marked(strOptString)) {
                    i = 1;
                }
                return i;
            }
            return DEBUG;
        } catch (Throwable th) {
            return DEBUG;
        }
    }

    static Method methodBySig(Class<?> cls, Class<?> cls2, Class<?>... clsArr) {
        String str = cls.getName() + "|" + cls2.getName() + "|" + Arrays.toString(clsArr);
        Method method = SIG_CACHE.get(str);
        if (method != null) {
            return method;
        }
        while (cls != null && cls != Object.class) {
            for (Method method2 : cls.getDeclaredMethods()) {
                if (method2.getReturnType() == cls2 && Arrays.equals(method2.getParameterTypes(), clsArr)) {
                    method2.setAccessible(true);
                    SIG_CACHE.put(str, method2);
                    return method2;
                }
            }
            cls = cls.getSuperclass();
        }
        return null;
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

    static long nativeLastRead(Object obj, ClassLoader classLoader) throws Throwable {
        Object obj2;
        String strValueOf = null;
        try {
            Object objCallMethod = XposedHelpers.callMethod(obj, "getLastMsg", new Object[0]);
            if (objCallMethod != null) {
                strValueOf = String.valueOf(XposedHelpers.callMethod(objCallMethod, "getConversationId", new Object[0]));
            }
        } catch (Throwable th) {
        }
        if (strValueOf == null || strValueOf.length() == 0 || "null".equals(strValueOf)) {
            strValueOf = String.valueOf(XposedHelpers.callMethod(obj, "getSessionId", new Object[0]));
        }
        Object objFindConv = findConv(strValueOf);
        if (objFindConv == null) {
            objFindConv = XposedHelpers.callStaticMethod(XposedHelpers.findClass("X.0fR8", classLoader), "LJIL", new Object[]{strValueOf});
        }
        if (objFindConv == null) {
            return 0L;
        }
        Object objCallMethod2 = XposedHelpers.callMethod(objFindConv, "getLocalExt", new Object[0]);
        if (!(objCallMethod2 instanceof Map) || (obj2 = ((Map) objCallMethod2).get("key_local_ext_last_read_time_millis")) == null) {
            return 0L;
        }
        long j = Long.parseLong(String.valueOf(obj2));
        return j < 100000000000L ? j * 1000 : j;
    }

    static boolean nativeTranslateEligible(Object obj) {
        if (obj == null) {
            return DEBUG;
        }
        try {
            String strValueOf = String.valueOf(XposedHelpers.getObjectField(obj, "LIZ"));
            if (!"INITIALIZED".equals(strValueOf) && !"ORIGINAL".equals(strValueOf)) {
                if ("TRANSLATING".equals(strValueOf) || "TRANSLATED".equals(strValueOf)) {
                    return DEBUG;
                }
                try {
                    if (obj.getClass().getName().endsWith(".0la6")) {
                        boolean zEquals = Boolean.TRUE.equals(XposedHelpers.getObjectField(obj, "LIZIZ"));
                        return zEquals;
                    }
                } catch (Throwable th) {
                }
                return DEBUG;
            }
            return true;
        } catch (Throwable th2) {
        }
    }

    static long newestRepostTime(ClassLoader classLoader, String str) {
        Object obj;
        Method method;
        String str2;
        String str3;
        long j;
        int i;
        long j2;
        Object objectField;
        int i2 = 0;
        long j3 = 0;
        try {
            Class<?> clsFindClass = XposedHelpers.findClass("com.ss.android.ugc.aweme.upvote.api.UpvoteApi", classLoader);
            Field[] declaredFields = clsFindClass.getDeclaredFields();
            int length = declaredFields.length;
            int i3 = 0;
            while (true) {
                if (i3 >= length) {
                    obj = null;
                    break;
                }
                Field field = declaredFields[i3];
                if (Modifier.isStatic(field.getModifiers()) && field.getType() == clsFindClass) {
                    field.setAccessible(true);
                    obj = field.get(null);
                    break;
                }
                i3++;
            }
            if (obj == null) {
                RLog("PEEK no UpvoteApi singleton");
                return 0L;
            }
            Method[] methods = clsFindClass.getMethods();
            int length2 = methods.length;
            int i4 = 0;
            while (true) {
                if (i4 >= length2) {
                    method = null;
                    break;
                }
                method = methods[i4];
                if ("getRepostVideoListMerged".equals(method.getName()) && method.getParameterTypes().length == 10) {
                    break;
                }
                i4++;
            }
            if (method == null) {
                RLog("PEEK no getRepostVideoListMerged(10)");
                return 0L;
            }
            try {
                Class clsFindClass2 = XposedHelpers.findClass("X.0qXw", classLoader);
                ArrayList arrayList = new ArrayList();
                for (Method method2 : clsFindClass2.getDeclaredMethods()) {
                    if (Modifier.isStatic(method2.getModifiers()) && method2.getParameterTypes().length == 0 && method2.getReturnType() == String.class) {
                        arrayList.add(method2);
                    }
                }
                if (arrayList.size() > 0) {
                    ((Method) arrayList.get(0)).setAccessible(true);
                    str2 = (String) ((Method) arrayList.get(0)).invoke(null, new Object[0]);
                } else {
                    str2 = null;
                }
                try {
                    if (arrayList.size() > 1) {
                        ((Method) arrayList.get(1)).setAccessible(true);
                        str3 = (String) ((Method) arrayList.get(1)).invoke(null, new Object[0]);
                    } else {
                        str3 = null;
                    }
                } catch (Throwable th) {
                    th = th;
                    RLog("PEEK ab params failed=" + th);
                }
            } catch (Throwable th2) {
                th = th2;
                str2 = null;
            }
            Object objInvoke = method.invoke(obj, str, 0L, 12, 0, str2, null, null, 301, Boolean.FALSE, str3);
            if (objInvoke == null) {
                RLog("PEEK null observable");
                return 0L;
            }
            Class<?> cls = null;
            for (Class<?> superclass = objInvoke.getClass(); superclass != null && cls == null; superclass = superclass.getSuperclass()) {
                for (Class<?> cls2 : superclass.getInterfaces()) {
                    if (cls2.getMethods().length == 1) {
                        cls = cls2;
                        break;
                    }
                }
            }
            if (cls == null) {
                RLog("PEEK no ObservableSource");
                return 0L;
            }
            Method method3 = cls.getMethods()[0];
            ObserverBox observerBox = new ObserverBox();
            method3.invoke(objInvoke, Proxy.newProxyInstance(method3.getParameterTypes()[0].getClassLoader(), new Class[]{method3.getParameterTypes()[0]}, observerBox));
            observerBox.latch.await(20L, TimeUnit.SECONDS);
            if (observerBox.error != null) {
                RLog("PEEK uid=" + str + " error=" + observerBox.error);
            }
            Object obj2 = observerBox.value;
            if (obj2 == null) {
                return 0L;
            }
            Object objectField2 = XposedHelpers.getObjectField(obj2, "upvoteLists");
            if (objectField2 instanceof List) {
                j = 0;
                i = 0;
                for (Object obj3 : (List) objectField2) {
                    try {
                        if (obj3 != null) {
                            try {
                                objectField = XposedHelpers.getObjectField(obj3, "upvotes");
                            } catch (Throwable th3) {
                                objectField = null;
                            }
                            if (objectField instanceof List) {
                                for (Object obj4 : (List) objectField) {
                                    if (obj4 != null) {
                                        i++;
                                        long longField = XposedHelpers.getLongField(obj4, "createTime");
                                        if (longField > j) {
                                            j = longField;
                                        }
                                    }
                                }
                            }
                        }
                    } catch (Throwable th4) {
                        th = th4;
                        j3 = j;
                        RLog("PEEK fetch uid=" + str + " failed=" + th);
                        return j3;
                    }
                }
            } else {
                j = 0;
                i = 0;
            }
            Object objectField3 = XposedHelpers.getObjectField(obj2, "repostList");
            if (objectField3 instanceof List) {
                j2 = 0;
                int i5 = 0;
                for (Object obj5 : (List) objectField3) {
                    if (obj5 != null) {
                        int i6 = i5 + 1;
                        try {
                            long jLongValue = ((Number) XposedHelpers.callMethod(obj5, "getCreateTime", new Object[0])).longValue();
                            if (jLongValue > j2) {
                                j2 = jLongValue;
                            }
                        } catch (Throwable th5) {
                        }
                        i5 = i6;
                    }
                }
                i2 = i5;
            } else {
                j2 = 0;
            }
            RLog("PEEK uid=" + str + " upvotes=" + i + " repostRecord=" + j + " reposts=" + i2 + " videoTime=" + j2);
            return j <= 0 ? j2 : j;
        } catch (Throwable th6) {
            th = th6;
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

    static boolean openDirect(Context context, String str) {
        String str2;
        if (context == null || str == null) {
            return DEBUG;
        }
        try {
            if (ownHost(str)) {
                if (linkDump < 25) {
                    linkDump++;
                    RLog("LINK own TikTok page kept in-app: " + str);
                }
                return DEBUG;
            }
            Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(str));
            intent.addCategory("android.intent.category.BROWSABLE");
            intent.addFlags(268435456);
            String packageName = context.getPackageName();
            try {
                List<ResolveInfo> listQueryIntentActivities = context.getPackageManager().queryIntentActivities(intent, 0);
                int i = 0;
                while (true) {
                    if (listQueryIntentActivities != null && i < listQueryIntentActivities.size()) {
                        String str3 = listQueryIntentActivities.get(i).activityInfo.packageName;
                        if (str3 != null && !str3.equals(packageName)) {
                            str2 = str3;
                            break;
                        }
                        i++;
                    } else {
                        str2 = null;
                        break;
                    }
                }
            } catch (Throwable th) {
            }
            if (str2 == null) {
                return DEBUG;
            }
            intent.setPackage(str2);
            ThreadLocal<Boolean> threadLocal = linkReentry;
            threadLocal.set(Boolean.TRUE);
            try {
                context.startActivity(intent);
                threadLocal.remove();
                int i2 = linkDump;
                linkDump = i2 + 1;
                if (i2 < 20) {
                    RLog("LINK direct -> " + str2 + " " + str);
                }
                return true;
            } catch (Throwable th2) {
                linkReentry.remove();
                throw th2;
            }
        } catch (Throwable th3) {
            int i3 = linkDump;
            linkDump = i3 + 1;
            if (i3 < 20) {
                RLog("LINK error=" + th3);
            }
            return DEBUG;
        }
    }

    static boolean ownHost(String str) {
        try {
            String host = Uri.parse(str).getHost();
            if (host == null) {
                return DEBUG;
            }
            String lowerCase = host.toLowerCase(Locale.US);
            for (String str2 : OWN_HOSTS) {
                if (lowerCase.equals(str2) || lowerCase.endsWith("." + str2)) {
                    return true;
                }
            }
        } catch (Throwable th) {
        }
        return DEBUG;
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

    static String peerOf(String str) {
        if (str == null) {
            return null;
        }
        try {
            String[] strArrSplit = str.split(":");
            if (strArrSplit.length != 4) {
                return null;
            }
            String strSelfUid = selfUid();
            if (strSelfUid != null) {
                if (strSelfUid.equals(strArrSplit[2])) {
                    return strArrSplit[3];
                }
                if (strSelfUid.equals(strArrSplit[3])) {
                    return strArrSplit[2];
                }
            }
            String strMyUid = myUid();
            if (strMyUid != null) {
                if (strMyUid.equals(strArrSplit[2])) {
                    return strArrSplit[3];
                }
                if (strMyUid.equals(strArrSplit[3])) {
                    return strArrSplit[2];
                }
            }
            return strArrSplit[3];
        } catch (Throwable th) {
            return null;
        }
    }

    static Long peerReadIndexFor(Object obj) {
        long j;
        try {
            Object objResolveReadStore = resolveReadStore(obj.getClass().getClassLoader());
            if (objResolveReadStore == null) {
                return null;
            }
            Method method = readStoreGet;
            if (method == null) {
                for (Method method2 : objResolveReadStore.getClass().getMethods()) {
                    Class<?>[] parameterTypes = method2.getParameterTypes();
                    if (parameterTypes.length == 2 && parameterTypes[0] == Long.TYPE && parameterTypes[1] == String.class && method2.getReturnType() == Long.class) {
                        method = method2;
                        break;
                    }
                }
                if (method == null) {
                    return null;
                }
                method.setAccessible(true);
                readStoreGet = method;
            }
            String strValueOf = String.valueOf(XposedHelpers.callMethod(obj, "getConversationId", new Object[0]));
            long jLongValue = ((Number) XposedHelpers.callMethod(obj, "getSender", new Object[0])).longValue();
            String[] strArrSplit = strValueOf.split(":");
            int length = strArrSplit.length - 1;
            while (true) {
                if (length < 2) {
                    j = 0;
                    break;
                }
                try {
                    j = Long.parseLong(strArrSplit[length]);
                    if (j != jLongValue) {
                        break;
                    }
                    length--;
                } catch (Throwable th) {
                }
            }
            if (j <= 0) {
                return null;
            }
            Object objInvoke = method.invoke(objResolveReadStore, Long.valueOf(j), strValueOf);
            if (objInvoke instanceof Long) {
                return (Long) objInvoke;
            }
            return null;
        } catch (Throwable th2) {
            int i = tickDump;
            tickDump = i + 1;
            if (i < 40) {
                RLog("TICK store error=" + th2);
            }
            return null;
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

    static String plainOnlineText(String str) {
        int i;
        if (str == null) {
            return null;
        }
        int iLastIndexOf = str.lastIndexOf(40);
        boolean z = true;
        int length = str.endsWith(")") ? str.length() - 1 : -1;
        if (iLastIndexOf <= 0 || length <= (i = iLastIndexOf + 1)) {
            return null;
        }
        String strSubstring = str.substring(i, length);
        for (int i2 = 0; i2 < strSubstring.length(); i2++) {
            if (Character.isDigit(strSubstring.charAt(i2))) {
                if (z) {
                    return (str.substring(0, iLastIndexOf).trim() + " " + strSubstring.trim()).trim();
                }
                return null;
            }
        }
        z = DEBUG;
        if (z) {
            return (str.substring(0, iLastIndexOf).trim() + " " + strSubstring.trim()).trim();
        }
        return null;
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

    static boolean prefOnByDefault(String str) {
        try {
            boolean zEquals = "1".equals(((Context) XposedHelpers.callStaticMethod(Class.forName("android.app.ActivityThread"), "currentApplication", new Object[0])).getSharedPreferences("ttmod", 0).getString(str, "1"));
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

    static void putActivityEpoch(Object obj, long j) {
        if (obj == null) {
            return;
        }
        synchronized (epochVal) {
            int i = -1;
            for (int i2 = 0; i2 < EPOCH_SLOTS; i2++) {
                try {
                    WeakReference[] weakReferenceArr = epochKey;
                    WeakReference weakReference = weakReferenceArr[i2];
                    if (weakReference != null) {
                        Object obj2 = weakReference.get();
                        if (obj2 == null) {
                            weakReferenceArr[i2] = null;
                            if (i < 0) {
                                i = i2;
                            }
                        } else if (obj2 == obj) {
                            epochVal[i2] = j;
                            return;
                        }
                    } else if (i < 0) {
                        i = i2;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            if (i < 0) {
                i = (epochNext + 1) % EPOCH_SLOTS;
                epochNext = i;
            }
            epochKey[i] = new WeakReference(obj);
            epochVal[i] = j;
        }
    }

    static String[][] qualityOptions(Object obj) {
        Object obj2;
        Object objTryCall;
        String str;
        StringBuilder sbAppend;
        ArrayList arrayList = new ArrayList();
        try {
            Object objTryCall2 = tryCall(obj, "getBitRate");
            if (objTryCall2 instanceof List) {
                for (Object obj3 : (List) objTryCall2) {
                    if (obj3 != null) {
                        arrayList.add(obj3);
                    }
                }
            }
        } catch (Throwable th) {
        }
        for (int i = 0; i < arrayList.size(); i++) {
            for (int i2 = 1 + i; i2 < arrayList.size(); i2++) {
                if (brBps(arrayList.get(i2)) > brBps(arrayList.get(i))) {
                    Object obj4 = arrayList.get(i);
                    arrayList.set(i, arrayList.get(i2));
                    arrayList.set(i2, obj4);
                }
            }
        }
        ArrayList arrayList2 = new ArrayList();
        HashSet hashSet = new HashSet();
        for (Object obj5 : arrayList) {
            String strFirstUrl = firstUrl(tryCall(obj5, "getPlayAddr"));
            if (strFirstUrl != null) {
                String strBrLabel = brLabel(obj5);
                int iBrFps = brFps(obj5);
                if (iBrFps > 0) {
                    str = " FPS";
                    sbAppend = new StringBuilder().append(iBrFps);
                } else {
                    str = " kbps";
                    sbAppend = new StringBuilder().append(brBps(obj5) / 1000);
                }
                String string = sbAppend.append(str).toString();
                if (hashSet.add(strBrLabel + "|" + string)) {
                    arrayList2.add(new String[]{strBrLabel + "\n" + string, strFirstUrl});
                }
            }
        }
        String strFirstUrl2 = null;
        try {
            WeakHashMap<Object, Object> weakHashMap = videoOwner;
            synchronized (weakHashMap) {
                obj2 = weakHashMap.get(obj);
            }
            if (obj2 != null && (objTryCall = tryCall(obj2, "getMusic")) != null) {
                strFirstUrl2 = firstUrl(tryCall(objTryCall, "getPlayUrl"));
            }
        } catch (Throwable th2) {
        }
        if (strFirstUrl2 == null && lastMp3 != null && lastMp3.startsWith("http")) {
            strFirstUrl2 = lastMp3;
        }
        if (strFirstUrl2 != null && strFirstUrl2.startsWith("http")) {
            arrayList2.add(new String[]{"MP3\nаудио", strFirstUrl2});
        }
        return (String[][]) arrayList2.toArray(new String[0][]);
    }

    static String recolorLottie(String str) {
        loadNy();
        Matcher matcher = LOTTIE_RGB.matcher(str);
        String strF4 = f4(((themeColor >> 16) & 255) / 255.0f);
        String strF5 = f4(((themeColor >> 8) & 255) / 255.0f);
        String strF6 = f4((themeColor & 255) / 255.0f);
        StringBuffer stringBuffer = null;
        while (matcher.find()) {
            if (lottieRed(Float.parseFloat(matcher.group(1)), Float.parseFloat(matcher.group(2)), Float.parseFloat(matcher.group(3)))) {
                if (stringBuffer == null) {
                    stringBuffer = new StringBuffer(str.length());
                }
                matcher.appendReplacement(stringBuffer, "[" + strF4 + "," + strF5 + "," + strF6 + (matcher.group(4) != null ? matcher.group(4) : "") + "]");
            }
        }
        if (stringBuffer == null) {
            return null;
        }
        matcher.appendTail(stringBuffer);
        return stringBuffer.toString();
    }

    static void refreshDislike(Object obj) {
        View view;
        Object[] objArr;
        boolean zEquals = DEBUG;
        try {
            WeakHashMap<Object, View> weakHashMap = assemDislikeBtn;
            synchronized (weakHashMap) {
                view = weakHashMap.get(obj);
                objArr = diggBound.get(obj);
            }
            if (view == null) {
                return;
            }
            view.setVisibility(prefEq("dislike_btn", "1") ? 0 : 8);
            if (objArr != null && objArr[0] != null) {
                try {
                    zEquals = Boolean.TRUE.equals(XposedHelpers.callStaticMethod(XposedHelpers.findClass("com.ss.android.ugc.aweme.feed.model.AwemeBizExtKt", view.getContext().getClassLoader()), "isUserDislike", new Object[]{objArr[0]}));
                } catch (Throwable th) {
                }
            }
            view.setSelected(zEquals);
            ImageView imageViewFirstImageView = firstImageView(view);
            if (imageViewFirstImageView != null) {
                imageViewFirstImageView.setSelected(zEquals);
            }
        } catch (Throwable th2) {
        }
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
        if (z) {
            if (z2) {
                return zContains ? "net_op_name" : "sim_op_name";
            }
            return zContains ? "net_op" : "sim_op";
        }
        if (!z2) {
            if (zContains) {
                str2 = "net_country";
            } else {
                str2 = "sim_country";
            }
            return str2;
        }
        str2 = zContains ? "net_op_name" : "sim_op_name";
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
        try {
            XposedHelpers.findAndHookMethod("android.content.res.TypedArray", classLoader, "getColorStateList", new Object[]{Integer.TYPE, new CslRemap()});
        } catch (Throwable th16) {
        }
        try {
            XposedBridge.hookAllMethods(TypedArray.class, "getComplexColor", new CslRemap());
        } catch (Throwable th17) {
        }
        MDbg("MadnessXEngine: accent remap incl. TypedArray complex colours");
        if (z2) {
            try {
                XposedBridge.hookAllMethods(XposedHelpers.findClass("com.ss.android.ugc.aweme.comment.model.Comment", classLoader), "getCreateTime", new CommentTimeCapture());
                XposedHelpers.findAndHookMethod("android.widget.TextView", classLoader, "setText", new Object[]{CharSequence.class, TextView.BufferType.class, new CommentTextRewrite()});
            } catch (Throwable th18) {
                MDbg("MadnessXEngine: no comment time (" + th18 + ")");
            }
        }
        if (z3) {
            try {
                XposedBridge.hookAllMethods(XposedHelpers.findClass("com.bytedance.tux.input.TuxTextView", classLoader), "setText", new DateRewriter(classLoader));
            } catch (Throwable th19) {
            }
            sigHook(classLoader, "com.ss.android.ugc.aweme.feed.adapter.VideoViewCell", new FeedDateBind(classLoader), null, new String[]{".Aweme"}, "void");
        }
        if (z4) {
            MDbg("MadnessXEngine: net-time uses always-on ActivityStatus ctor capture (no batch/list hook)");
        }
    }

    static Object resolveReadStore(ClassLoader classLoader) {
        Object obj = readStore;
        if (obj != null) {
            return obj;
        }
        try {
            Class clsFindClass = XposedHelpers.findClass("com.bytedance.ies.im.core.api.proxy.IIMCoreProxyService", classLoader);
            Object obj2 = null;
            for (Field field : clsFindClass.getDeclaredFields()) {
                if (Modifier.isStatic(field.getModifiers()) && !clsFindClass.isAssignableFrom(field.getType())) {
                    field.setAccessible(true);
                    obj2 = field.get(null);
                    if (obj2 != null) {
                        break;
                    }
                }
            }
            if (obj2 == null) {
                RLog("READSTORE no companion");
                return null;
            }
            Object objInvoke = null;
            for (Method method : obj2.getClass().getDeclaredMethods()) {
                if (method.getParameterTypes().length == 0 && clsFindClass.isAssignableFrom(method.getReturnType())) {
                    method.setAccessible(true);
                    objInvoke = method.invoke(Modifier.isStatic(method.getModifiers()) ? null : obj2, new Object[0]);
                    if (objInvoke != null) {
                        break;
                    }
                }
            }
            if (objInvoke == null) {
                RLog("READSTORE no service");
                return null;
            }
            Method method2 = null;
            Object obj3 = null;
            for (Method method3 : clsFindClass.getMethods()) {
                Class<?>[] parameterTypes = method3.getParameterTypes();
                if (parameterTypes.length == 1 && parameterTypes[0].isEnum() && method3.getReturnType().isInterface()) {
                    for (Object obj4 : parameterTypes[0].getEnumConstants()) {
                        if ("TIKTOK_SOCIAL_IM".equals(((Enum) obj4).name())) {
                            method2 = method3;
                            obj3 = obj4;
                        }
                    }
                    if (method2 != null) {
                        break;
                    }
                }
            }
            if (method2 == null) {
                RLog("READSTORE no biz getter");
                return null;
            }
            Object objInvoke2 = method2.invoke(objInvoke, obj3);
            if (objInvoke2 == null) {
                RLog("READSTORE null ctx");
                return null;
            }
            for (Method method4 : objInvoke2.getClass().getMethods()) {
                if (method4.getParameterTypes().length == 0 && declaresFetch(method4.getReturnType())) {
                    method4.setAccessible(true);
                    Object objInvoke3 = method4.invoke(objInvoke2, new Object[0]);
                    if (objInvoke3 != null) {
                        readStore = objInvoke3;
                        RLog("READSTORE resolved " + objInvoke3.getClass().getName() + " via " + method4.getName());
                        return objInvoke3;
                    }
                }
            }
            RLog("READSTORE ctx has no store getter: " + objInvoke2.getClass().getName());
            return null;
        } catch (Throwable th) {
            RLog("READSTORE error=" + th);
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

    static Object resolveStickerRepo(ClassLoader classLoader) {
        Object obj;
        try {
            Class clsFindClass = XposedHelpers.findClass("X.1L5G", classLoader);
            Field[] declaredFields = clsFindClass.getDeclaredFields();
            int length = declaredFields.length;
            Object obj2 = null;
            int i = 0;
            while (true) {
                if (i >= length) {
                    obj = null;
                    break;
                }
                Field field = declaredFields[i];
                if (Modifier.isStatic(field.getModifiers()) && !field.getType().isPrimitive()) {
                    try {
                        field.setAccessible(true);
                        obj = field.get(null);
                        if (obj != null) {
                            if (obj2 == null) {
                                obj2 = obj;
                            }
                            if (clsFindClass.isInstance(obj)) {
                                break;
                            }
                        }
                    } catch (Throwable th) {
                    }
                }
                i++;
            }
            if (obj != null) {
                obj2 = obj;
            }
            if (obj2 == null) {
                return null;
            }
            for (Method method : obj2.getClass().getDeclaredMethods()) {
                if (method.getParameterTypes().length == 0) {
                    Class<?> returnType = method.getReturnType();
                    if (!returnType.isPrimitive() && returnType != Void.TYPE && returnType != String.class) {
                        try {
                            method.setAccessible(true);
                            Object objInvoke = method.invoke(obj2, new Object[0]);
                            if (objInvoke != null && hasMethodNamed(objInvoke.getClass(), "refreshFavouriteStickers")) {
                                return objInvoke;
                            }
                        } catch (Throwable th2) {
                        }
                    }
                }
            }
        } catch (Throwable th3) {
        }
        return null;
    }

    static void retryCommunityTabs(ClassLoader classLoader) {
        try {
            Handler handler = new Handler(Looper.getMainLooper());
            long[] jArr = {0, 1000, 3000, 8000};
            for (int i = 0; i < 4; i++) {
                handler.postDelayed(new Anon3(classLoader), jArr[i]);
            }
        } catch (Throwable th) {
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

    static String routeWebUrl(String str) {
        String queryParameter;
        if (str == null) {
            return null;
        }
        try {
            if (!str.startsWith("http://") && !str.startsWith("https://")) {
                Uri uri = Uri.parse(str);
                String host = uri.getHost();
                if (host == null) {
                    return null;
                }
                if ((host.equals("webview") || host.equals("lynxview") || host.equals("spark") || host.equals("openurl")) && (queryParameter = uri.getQueryParameter("url")) != null && (queryParameter.startsWith("http://") || queryParameter.startsWith("https://"))) {
                    return unwrapSafeLink(queryParameter);
                }
                return null;
            }
            return unwrapSafeLink(str);
        } catch (Throwable th) {
        }
    }

    static void rtree(View view, int i) {
        Object tag;
        if (view == null || i > 6) {
            return;
        }
        try {
            StringBuilder sb = new StringBuilder();
            for (int i2 = 0; i2 < i; i2++) {
                sb.append("  ");
            }
            sb.append(view.getClass().getSimpleName()).append(" vis=").append(view.getVisibility()).append(' ').append(view.getWidth()).append('x').append(view.getHeight());
            try {
                ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                if (layoutParams != null) {
                    sb.append(" lp=").append(layoutParams.width).append('/').append(layoutParams.height);
                }
            } catch (Throwable th) {
            }
            try {
                if (view.getId() != -1) {
                    sb.append(" id=").append(view.getResources().getResourceEntryName(view.getId()));
                }
            } catch (Throwable th2) {
            }
            if (view instanceof TextView) {
                CharSequence text = ((TextView) view).getText();
                StringBuilder sbAppend = sb.append(" text=\"");
                if (text == null) {
                    text = "";
                }
                sbAppend.append(text).append('\"');
            }
            try {
                tag = view.getTag();
            } catch (Throwable th3) {
                tag = null;
            }
            if (tag != null) {
                sb.append(" tag=").append(tag);
            }
            RLog(sb.toString());
            if (view instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup) view;
                for (int i3 = 0; i3 < viewGroup.getChildCount(); i3++) {
                    rtree(viewGroup.getChildAt(i3), 1 + i);
                }
            }
        } catch (Throwable th4) {
        }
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

    static boolean saveDeletedOn() {
        int i = 0;
        try {
            SharedPreferences sharedPreferencesSp = sp();
            if (sharedPreferencesSp != null && "1".equals(sharedPreferencesSp.getString("save_deleted", "0"))) {
                i = 1;
            }
            return i;
        } catch (Throwable th) {
            return DEBUG;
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
                String[] value = entry.getValue();
                sb.append(entry.getKey()).append('\t').append(san(value[0])).append('\t').append(value.length > 1 ? san(value[1]) : "").append('\t').append((value.length <= 2 || !"1".equals(value[2])) ? "0" : "1");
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

    static void scheduleNativeTranslate(Object obj, long j) {
        try {
            if (obj instanceof View) {
                ((View) obj).postDelayed(new NativeTranslateProbe(obj), j);
            } else if (j == 0) {
                new NativeTranslateProbe(obj).run();
            }
        } catch (Throwable th) {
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

    static String selfUid() {
        if (SELF_UID != null) {
            return SELF_UID;
        }
        try {
            ClassLoader classLoader = APP_CL;
            if (classLoader == null) {
                classLoader = MadnessXEngine.class.getClassLoader();
            }
            resolveSelf(classLoader);
            if (captUid != null && captUid.trim().length() > 0) {
                SELF_UID = captUid.trim();
            }
        } catch (Throwable th) {
        }
        return SELF_UID;
    }

    static String sendViaContentPb(ClassLoader classLoader, SharedPreferences sharedPreferences, String str, String str2, String str3, int i, boolean z) {
        long jLongValue;
        long jIntValue;
        boolean z2;
        long j;
        boolean z3;
        String str4;
        Object objCallMethod;
        Object objCallMethod2;
        Class cls;
        Object objMakeSendCallback;
        Object obj;
        String str5;
        String string;
        Object objCallStaticMethod;
        try {
            Object obj2 = SEND_MGR;
            if (obj2 == null) {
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
                obj2 = obj2;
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
                String strSelfUid = selfUid();
                j = strSelfUid != null ? Long.parseLong(strSelfUid.trim()) : 0L;
            } catch (Throwable th3) {
            }
            Object objNewInstance = XposedHelpers.newInstance(XposedHelpers.findClass("X.0drx", classLoader), new Class[]{Long.TYPE, String.class}, new Object[]{Long.valueOf(j), ""});
            if (objFindConv != null) {
                XposedHelpers.callMethod(objNewInstance, "conversation", new Object[]{objFindConv});
            }
            if (z4) {
                Object objCallStaticMethod2 = XposedHelpers.callStaticMethod(XposedHelpers.findClass("okio.ByteString", classLoader), "decodeBase64", new Object[]{str3});
                if (objCallStaticMethod2 == null) {
                    return "битый content_pb";
                }
                XposedHelpers.callMethod(objNewInstance, "contentPB", new Class[]{XposedHelpers.findClass("okio.ByteString", classLoader)}, new Object[]{objCallStaticMethod2});
            } else {
                XposedHelpers.callMethod(objNewInstance, "content", new Object[]{str2});
            }
            XposedHelpers.callMethod(objNewInstance, "msgType", new Object[]{Integer.valueOf(i)});
            try {
                String string2 = sharedPreferences.getString("streak_tpl_scene", "");
                String string3 = sharedPreferences.getString("streak_tpl_source", "");
                if (string2 == null || string2.length() <= 0) {
                    string2 = "sticker";
                }
                str4 = string2;
                try {
                    XposedHelpers.callMethod(objNewInstance, "scene", new Object[]{str4});
                } catch (Throwable th4) {
                }
                if (string3 != null) {
                    try {
                        if (string3.length() > 0) {
                            XposedHelpers.callMethod(objNewInstance, "source", new Object[]{string3});
                        }
                    } catch (Throwable th5) {
                        th = th5;
                        z3 = z4;
                        SLog("apply captured ext failed: " + th);
                        objCallMethod = XposedHelpers.callMethod(objNewInstance, "build", new Object[0]);
                        if (objCallMethod != null) {
                            try {
                                objCallMethod2 = XposedHelpers.callMethod(objCallMethod, "getScene", new Object[0]);
                            } catch (Throwable th6) {
                                objCallMethod2 = null;
                            }
                            if (objCallMethod2 == null) {
                                try {
                                    if (String.valueOf(objCallMethod2).length() == 0) {
                                        XposedHelpers.callMethod(objCallMethod, "setScene", new Object[]{str4});
                                    }
                                } catch (Throwable th7) {
                                }
                            } else {
                                XposedHelpers.callMethod(objCallMethod, "setScene", new Object[]{str4});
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
                        Class clsFindClass = XposedHelpers.findClass("X.0VUx", classLoader);
                        objMakeSendCallback = makeSendCallback(classLoader, clsFindClass, str, z);
                        cls = clsFindClass;
                        obj = obj2;
                        try {
                            XposedHelpers.callMethod(obj, "LJJIZ", new Class[]{findMsgClass(classLoader), Boolean.TYPE, cls}, new Object[]{objCallMethod, Boolean.FALSE, objMakeSendCallback});
                        } catch (Throwable th12) {
                            th = th12;
                            Method methodFindFP = findFP(obj.getClass(), null, 3, findMsgClass(classLoader), Boolean.TYPE, cls);
                            if (methodFindFP == null) {
                                return "send-метод не найден: " + th;
                            }
                            methodFindFP.invoke(obj, objCallMethod, Boolean.FALSE, objMakeSendCallback);
                        }
                        SLog("content_pb send convId=" + str + " type=" + i + " pb=" + z3);
                        return null;
                    }
                }
                try {
                    try {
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
                            String string4 = sharedPreferences.getString("streak_tpl_transient", "");
                            if (string4 != null && string4.length() > 0) {
                                str5 = str4;
                                try {
                                    Object objCallStaticMethod3 = XposedHelpers.callStaticMethod(clsFindClass2, "decodeBase64", new Object[]{string4});
                                    if (objCallStaticMethod3 != null) {
                                        z3 = z4;
                                        try {
                                            XposedHelpers.callMethod(objNewInstance, "transientExt", new Class[]{clsFindClass2}, new Object[]{objCallStaticMethod3});
                                        } catch (Throwable th13) {
                                            th = th13;
                                            str4 = str5;
                                            SLog("apply captured ext failed: " + th);
                                        }
                                    }
                                    string = sharedPreferences.getString("streak_tpl_persistent", "");
                                    if (string != null && string.length() > 0 && (objCallStaticMethod = XposedHelpers.callStaticMethod(clsFindClass2, "decodeBase64", new Object[]{string})) != null) {
                                        XposedHelpers.callMethod(objNewInstance, "persistentExt", new Class[]{clsFindClass2}, new Object[]{objCallStaticMethod});
                                    }
                                    str4 = str5;
                                } catch (Throwable th14) {
                                    th = th14;
                                    z3 = z4;
                                    str4 = str5;
                                    SLog("apply captured ext failed: " + th);
                                }
                                objCallMethod = XposedHelpers.callMethod(objNewInstance, "build", new Object[0]);
                                if (objCallMethod != null) {
                                    objCallMethod2 = XposedHelpers.callMethod(objCallMethod, "getScene", new Object[0]);
                                    if (objCallMethod2 == null) {
                                        XposedHelpers.callMethod(objCallMethod, "setScene", new Object[]{str4});
                                    } else if (String.valueOf(objCallMethod2).length() == 0) {
                                        XposedHelpers.callMethod(objCallMethod, "setScene", new Object[]{str4});
                                    }
                                }
                                if (objFindConv == null) {
                                    XposedHelpers.callMethod(objCallMethod, "setConversationId", new Object[]{str});
                                    XposedHelpers.callMethod(objCallMethod, "setConversationShortId", new Object[]{Long.valueOf(jLongValue)});
                                    XposedHelpers.callMethod(objCallMethod, "setConversationType", new Object[]{Integer.valueOf((int) jIntValue)});
                                    XposedHelpers.callMethod(objCallMethod, "setIndexInConversationV2", new Object[]{0L});
                                }
                                Class clsFindClass3 = XposedHelpers.findClass("X.0VUx", classLoader);
                                objMakeSendCallback = makeSendCallback(classLoader, clsFindClass3, str, z);
                                cls = clsFindClass3;
                                obj = obj2;
                                XposedHelpers.callMethod(obj, "LJJIZ", new Class[]{findMsgClass(classLoader), Boolean.TYPE, cls}, new Object[]{objCallMethod, Boolean.FALSE, objMakeSendCallback});
                                SLog("content_pb send convId=" + str + " type=" + i + " pb=" + z3);
                                return null;
                            }
                            str5 = str4;
                            z3 = z4;
                            string = sharedPreferences.getString("streak_tpl_persistent", "");
                            if (string != null) {
                                XposedHelpers.callMethod(objNewInstance, "persistentExt", new Class[]{clsFindClass2}, new Object[]{objCallStaticMethod});
                            }
                            str4 = str5;
                        } catch (Throwable th15) {
                            th = th15;
                            z3 = z4;
                            SLog("apply captured ext failed: " + th);
                            objCallMethod = XposedHelpers.callMethod(objNewInstance, "build", new Object[0]);
                            if (objCallMethod != null) {
                                objCallMethod2 = XposedHelpers.callMethod(objCallMethod, "getScene", new Object[0]);
                                if (objCallMethod2 == null) {
                                    XposedHelpers.callMethod(objCallMethod, "setScene", new Object[]{str4});
                                } else if (String.valueOf(objCallMethod2).length() == 0) {
                                    XposedHelpers.callMethod(objCallMethod, "setScene", new Object[]{str4});
                                }
                            }
                            if (objFindConv == null) {
                                XposedHelpers.callMethod(objCallMethod, "setConversationId", new Object[]{str});
                                XposedHelpers.callMethod(objCallMethod, "setConversationShortId", new Object[]{Long.valueOf(jLongValue)});
                                XposedHelpers.callMethod(objCallMethod, "setConversationType", new Object[]{Integer.valueOf((int) jIntValue)});
                                XposedHelpers.callMethod(objCallMethod, "setIndexInConversationV2", new Object[]{0L});
                            }
                            Class clsFindClass4 = XposedHelpers.findClass("X.0VUx", classLoader);
                            objMakeSendCallback = makeSendCallback(classLoader, clsFindClass4, str, z);
                            cls = clsFindClass4;
                            obj = obj2;
                            XposedHelpers.callMethod(obj, "LJJIZ", new Class[]{findMsgClass(classLoader), Boolean.TYPE, cls}, new Object[]{objCallMethod, Boolean.FALSE, objMakeSendCallback});
                            SLog("content_pb send convId=" + str + " type=" + i + " pb=" + z3);
                            return null;
                        }
                        obj = obj2;
                        XposedHelpers.callMethod(obj, "LJJIZ", new Class[]{findMsgClass(classLoader), Boolean.TYPE, cls}, new Object[]{objCallMethod, Boolean.FALSE, objMakeSendCallback});
                    } catch (Throwable th16) {
                        th = th16;
                        obj = obj2;
                    }
                    Class clsFindClass5 = XposedHelpers.findClass("X.0VUx", classLoader);
                    objMakeSendCallback = makeSendCallback(classLoader, clsFindClass5, str, z);
                    cls = clsFindClass5;
                } catch (Throwable th17) {
                    cls = Object.class;
                    objMakeSendCallback = null;
                }
            } catch (Throwable th18) {
                th = th18;
                z3 = z4;
                str4 = "sticker";
            }
            objCallMethod = XposedHelpers.callMethod(objNewInstance, "build", new Object[0]);
            if (objCallMethod != null) {
                objCallMethod2 = XposedHelpers.callMethod(objCallMethod, "getScene", new Object[0]);
                if (objCallMethod2 == null) {
                    XposedHelpers.callMethod(objCallMethod, "setScene", new Object[]{str4});
                } else if (String.valueOf(objCallMethod2).length() == 0) {
                    XposedHelpers.callMethod(objCallMethod, "setScene", new Object[]{str4});
                }
            }
            if (objFindConv == null) {
                XposedHelpers.callMethod(objCallMethod, "setConversationId", new Object[]{str});
                XposedHelpers.callMethod(objCallMethod, "setConversationShortId", new Object[]{Long.valueOf(jLongValue)});
                XposedHelpers.callMethod(objCallMethod, "setConversationType", new Object[]{Integer.valueOf((int) jIntValue)});
                XposedHelpers.callMethod(objCallMethod, "setIndexInConversationV2", new Object[]{0L});
            }
            SLog("content_pb send convId=" + str + " type=" + i + " pb=" + z3);
            return null;
        } catch (Throwable th19) {
            return "ошибка(pb): " + th19;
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

    static void setActivityText(Object obj, String str) {
        if (obj == null || str == null) {
            return;
        }
        try {
            for (Field field : obj.getClass().getDeclaredFields()) {
                if (field.getType() == String.class || CharSequence.class.isAssignableFrom(field.getType())) {
                    field.setAccessible(true);
                    field.set(obj, str);
                    return;
                }
            }
        } catch (Throwable th) {
        }
    }

    static void setFirstBooleanField(Object obj, boolean z) {
        if (obj == null) {
            return;
        }
        try {
            for (Field field : obj.getClass().getDeclaredFields()) {
                if (field.getType() == Boolean.TYPE) {
                    field.setAccessible(true);
                    field.setBoolean(obj, z);
                    return;
                }
            }
        } catch (Throwable th) {
        }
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

    static View slotView(Object obj) {
        if (obj == null) {
            return null;
        }
        Object objCallMethod = XposedHelpers.callMethod(obj, "LJJJ", new Object[0]);
        if (objCallMethod instanceof View) {
            return (View) objCallMethod;
        }
        Object objectField = XposedHelpers.getObjectField(obj, "LLJLLIL");
        if (objectField instanceof View) {
            return (View) objectField;
        }
        try {
            for (Class<?> superclass = obj.getClass(); superclass != null && superclass != Object.class; superclass = superclass.getSuperclass()) {
                for (Method method : superclass.getDeclaredMethods()) {
                    if (method.getParameterTypes().length == 0 && View.class.isAssignableFrom(method.getReturnType())) {
                        try {
                            method.setAccessible(true);
                            Object objInvoke = method.invoke(obj, new Object[0]);
                            if (objInvoke instanceof View) {
                                return (View) objInvoke;
                            }
                            continue;
                        } catch (Throwable th) {
                        }
                    }
                }
            }
        } catch (Throwable th2) {
        }
        return null;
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
        if (stkDisabled) {
            return arrayList;
        }
        try {
            ClassLoader classLoaderAppCl = appCl();
            Object objResolveStickerRepo = stkRepo;
            if (objResolveStickerRepo == null) {
                objResolveStickerRepo = resolveStickerRepo(classLoaderAppCl);
                stkRepo = objResolveStickerRepo;
            }
            if (objResolveStickerRepo == null) {
                stkDisabled = true;
                if (!stkErrLogged) {
                    stkErrLogged = true;
                    SLog("stickerCatalog: repo unavailable (disabled)");
                }
                return arrayList;
            }
            Object[][] objArr = {new Object[]{Boolean.TRUE, Boolean.TRUE, ""}, new Object[]{Boolean.FALSE, Boolean.TRUE, ""}};
            for (int i = 0; i < 2; i++) {
                try {
                    XposedHelpers.callMethod(objResolveStickerRepo, "refreshFavouriteStickers", objArr[i]);
                } catch (Throwable th) {
                }
            }
            try {
                XposedHelpers.callMethod(objResolveStickerRepo, "refreshAddedStickerSets", new Object[]{Boolean.TRUE, Boolean.TRUE, ""});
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
                    Object objCallMethod = XposedHelpers.callMethod(XposedHelpers.callMethod(objResolveStickerRepo, str, new Object[0]), "getValue", new Object[0]);
                    if (objCallMethod instanceof List) {
                        Iterator it = ((List) objCallMethod).iterator();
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
                Object objCallMethod2 = XposedHelpers.callMethod(XposedHelpers.callMethod(objResolveStickerRepo, "getAddedStickerSetsFlow", new Object[0]), "getValue", new Object[0]);
                if (objCallMethod2 instanceof List) {
                    ArrayList arrayList2 = new ArrayList();
                    Iterator it2 = ((List) objCallMethod2).iterator();
                    while (it2.hasNext()) {
                        Object objRfObj = rfObj(it2.next(), "setId");
                        if (objRfObj instanceof Long) {
                            arrayList2.add((Long) objRfObj);
                        }
                    }
                    try {
                        XposedHelpers.callMethod(objResolveStickerRepo, "refreshSetStickers", new Object[]{arrayList2, ""});
                    } catch (Throwable th4) {
                    }
                    Iterator it3 = arrayList2.iterator();
                    while (it3.hasNext()) {
                        Object objCallMethod3 = XposedHelpers.callMethod(XposedHelpers.callMethod(objResolveStickerRepo, "getSetStickersFlow", new Object[]{Long.valueOf(((Long) it3.next()).longValue())}), "getValue", new Object[0]);
                        if (objCallMethod3 instanceof List) {
                            Iterator it4 = ((List) objCallMethod3).iterator();
                            while (it4.hasNext()) {
                                addStkSet(it4.next(), arrayList, hashSet);
                            }
                        }
                    }
                    size = arrayList2.size();
                }
            } catch (Throwable th5) {
            }
            SLog("stickerCatalog -> " + arrayList.size() + " (recent=" + size2 + " fav=" + size3 + " sets=" + size + ")");
            return arrayList;
        } catch (Throwable th6) {
            if (!stkErrLogged) {
                stkErrLogged = true;
                SLog("stickerCatalog err " + th6);
            }
        }
    }

    static String stickerUrlOf(ClassLoader classLoader, Object obj) {
        Object objectField;
        if (obj == null) {
            return null;
        }
        try {
            Object objCallStaticMethod = XposedHelpers.callStaticMethod(XposedHelpers.findClass("X.0W78", classLoader), "LIZ", new Object[]{obj, XposedHelpers.findClass("com.ss.android.ugc.aweme.im.message.template.card.StickerTemplate", classLoader)});
            if (objCallStaticMethod == null) {
                StkLog("no StickerTemplate on this message");
                return null;
            }
            String strFirstUrlOfComponent = firstUrlOfComponent(XposedHelpers.getObjectField(objCallStaticMethod, "imageComponent"));
            if (strFirstUrlOfComponent == null && (objectField = XposedHelpers.getObjectField(objCallStaticMethod, "fallbackInfo")) != null) {
                strFirstUrlOfComponent = firstUrlOfComponent(XposedHelpers.getObjectField(objectField, "placeholder"));
            }
            StkLog("template variant=" + XposedHelpers.getIntField(objCallStaticMethod, "stickerVariant") + " url=" + strFirstUrlOfComponent);
            return strFirstUrlOfComponent;
        } catch (Throwable th) {
            StkLog("template error=" + th);
            return null;
        }
    }

    static String strField(Object obj, String str) {
        try {
            Object objectField = XposedHelpers.getObjectField(obj, str);
            if (objectField instanceof String) {
                return (String) objectField;
            }
            return null;
        } catch (Throwable th) {
            return null;
        }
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

    static String svc(Object obj, String str) {
        try {
            Object objCallMethod = XposedHelpers.callMethod(obj, str, new Object[0]);
            if (objCallMethod == null) {
                return null;
            }
            return String.valueOf(objCallMethod);
        } catch (Throwable th) {
            return null;
        }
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

    static int themed(int i) {
        if (isAccentSrc(i)) {
            i = (i & (-16777216)) | (themeColor & 16777215);
        }
        return i;
    }

    static ColorStateList themedCsl(ColorStateList colorStateList) {
        if (colorStateList == null) {
            return null;
        }
        try {
            if (CSL_STATES == null) {
                Field declaredField = ColorStateList.class.getDeclaredField("mStateSpecs");
                Field declaredField2 = ColorStateList.class.getDeclaredField("mColors");
                declaredField.setAccessible(true);
                declaredField2.setAccessible(true);
                CSL_COLORS = declaredField2;
                CSL_STATES = declaredField;
            }
            int[][] iArr = (int[][]) CSL_STATES.get(colorStateList);
            int[] iArr2 = (int[]) CSL_COLORS.get(colorStateList);
            if (iArr == null || iArr2 == null) {
                throw new IllegalStateException();
            }
            int[] iArr3 = (int[]) iArr2.clone();
            boolean z = DEBUG;
            for (int i = 0; i < iArr3.length; i++) {
                int iThemed = themed(iArr3[i]);
                if (iThemed != iArr3[i]) {
                    iArr3[i] = iThemed;
                    z = true;
                }
            }
            return z ? new ColorStateList(iArr, iArr3) : colorStateList;
        } catch (Throwable th) {
            int defaultColor = colorStateList.getDefaultColor();
            return isAccentSrc(defaultColor) ? ColorStateList.valueOf(themed(defaultColor)) : colorStateList;
        }
    }

    static String tickGlyph(boolean z) {
        isTickGlyph("");
        return z ? tickTwo : tickOne;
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

    static void tryHookCommunityTabs(ClassLoader classLoader) {
        String[] strArr = {"com.ss.android.ugc.aweme.friendstab.tab.FriendTopTabProtocol", "com.ss.android.ugc.aweme.explore.entrance.ExploreXTabProtocol", "com.ss.android.ugc.aweme.homepage.ui.view.tab.top.protocol.ActivityTabProtocol"};
        int i = 0;
        for (int i2 = 0; i2 < 3; i2++) {
            try {
                Class<?> clsFindClass = XposedHelpers.findClass(strArr[i2], classLoader);
                if (COMMUNITY_HOOKED.add(clsFindClass)) {
                    XposedBridge.hookAllMethods(clsFindClass, "enable", new HideCommunityTab());
                    i++;
                }
            } catch (Throwable th) {
            }
        }
        MDbg("MadnessXEngine: community top-tab protocols newly hooked=" + i + " total=" + COMMUNITY_HOOKED.size());
    }

    static boolean typingOffPref() {
        try {
            boolean zEquals = "1".equals(((Context) XposedHelpers.callStaticMethod(Class.forName("android.app.ActivityThread"), "currentApplication", new Object[0])).getSharedPreferences("ttmod", 0).getString("ghost_typing", "0"));
            return zEquals;
        } catch (Throwable th) {
            return DEBUG;
        }
    }

    static boolean unlockDownloadOn() {
        boolean zPrefEq = prefEq("unlock_download", "1");
        return zPrefEq;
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

    static String unwrapSafeLink(String str) {
        String queryParameter;
        if (str == null) {
            return null;
        }
        try {
            if (!str.startsWith("http://") && !str.startsWith("https://")) {
                return null;
            }
            Uri uri = Uri.parse(str);
            String host = uri.getHost();
            if (host == null || host.indexOf("linksafety") < 0 || (queryParameter = uri.getQueryParameter("target")) == null || !(queryParameter.startsWith("http://") || queryParameter.startsWith("https://"))) {
                if (ownHost(str)) {
                    return null;
                }
                return str;
            }
            if (ownHost(queryParameter)) {
                return null;
            }
            return queryParameter;
        } catch (Throwable th) {
            return null;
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
        String str2;
        List list;
        boolean zEquals;
        String str3 = "";
        Boolean bool = Boolean.TRUE;
        ThreadLocal<Boolean> threadLocal = inUserPush;
        if (bool.equals(threadLocal.get())) {
            return;
        }
        threadLocal.set(Boolean.TRUE);
        try {
            strValueOf = String.valueOf(XposedHelpers.callMethod(obj, "getUid", new Object[0]));
        } catch (Throwable th) {
            strValueOf = null;
        }
        String str4 = strValueOf;
        if (str4 != null) {
            try {
                if (str4.length() != 0 && !"0".equals(str4) && !"null".equals(str4)) {
                    try {
                        str = (String) XposedHelpers.callMethod(obj, "getDisplayName", new Object[0]);
                    } catch (Throwable th2) {
                        str = "";
                    }
                    if (str == null || str.length() == 0) {
                        str = (String) XposedHelpers.callMethod(obj, "getNickName", new Object[0]);
                    }
                    try {
                        str2 = (String) XposedHelpers.callMethod(obj, "getAvatarMediumStr", new Object[0]);
                    } catch (Throwable th3) {
                        str2 = "";
                    }
                    String strAvatarFromStr = avatarFromStr(str2);
                    if (strAvatarFromStr == null || strAvatarFromStr.length() == 0) {
                        strAvatarFromStr = urlFrom(tryCall(obj, "getAvatarMedium"));
                    }
                    String strValueOf2 = strAvatarFromStr;
                    if (strValueOf2 == null || strValueOf2.length() == 0) {
                        try {
                            Object objCallMethod = XposedHelpers.callMethod(obj, "getAvatarThumb", new Object[0]);
                            if (objCallMethod != null && (list = (List) XposedHelpers.callMethod(objCallMethod, "getUrlList", new Object[0])) != null && !list.isEmpty()) {
                                strValueOf2 = String.valueOf(list.get(0));
                            }
                        } catch (Throwable th4) {
                        }
                    }
                    int intValue = -1;
                    try {
                        zEquals = Boolean.TRUE.equals(XposedHelpers.callMethod(obj, "isMAF", new Object[0]));
                    } catch (Throwable th5) {
                        zEquals = DEBUG;
                    }
                    try {
                        Object objCallMethod2 = XposedHelpers.callMethod(obj, "getFollowStatus", new Object[0]);
                        if (objCallMethod2 instanceof Number) {
                            intValue = ((Number) objCallMethod2).intValue();
                        }
                    } catch (Throwable th6) {
                    }
                    if (intValue == 2) {
                        zEquals = true;
                    }
                    ConcurrentHashMap<String, String[]> concurrentHashMap = USERS;
                    String[] strArr = concurrentHashMap.get(str4);
                    String str5 = strArr != null ? strArr[0] : "";
                    String str6 = (strArr == null || strArr.length <= 1) ? "" : strArr[1];
                    boolean z = (strArr == null || strArr.length <= 2 || !"1".equals(strArr[2])) ? DEBUG : true;
                    if (str == null || str.length() <= 0) {
                        str = str5;
                    }
                    if (strValueOf2 == null || strValueOf2.length() <= 0) {
                        strValueOf2 = str6;
                    }
                    if ((str != null && str.length() > 0) || ((strValueOf2 != null && strValueOf2.length() > 0) || zEquals || z)) {
                        String[] strArr2 = new String[3];
                        if (str == null) {
                            str = "";
                        }
                        strArr2[0] = str;
                        if (strValueOf2 != null) {
                            str3 = strValueOf2;
                        }
                        strArr2[1] = str3;
                        strArr2[2] = (zEquals || z) ? "1" : "0";
                        concurrentHashMap.put(str4, strArr2);
                    }
                    inUserPush.remove();
                    return;
                }
            } catch (Throwable th7) {
            }
        }
        inUserPush.remove();
    }

    static String viewPath(View view) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < 4 && view != null; i++) {
            try {
                ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                if (i > 0) {
                    sb.append(" <- ");
                }
                sb.append(view.getClass().getSimpleName()).append('[').append(view.getVisibility()).append(',').append(view.getWidth()).append('x').append(view.getHeight()).append(",lp=").append(layoutParams == null ? "null" : layoutParams.width + "/" + layoutParams.height).append(']');
                Object parent = view.getParent();
                view = parent instanceof View ? (View) parent : null;
            } catch (Throwable th) {
            }
        }
        return sb.toString();
    }

    static boolean vpnInterface(String str) {
        int i = 1;
        if (str == null) {
            return DEBUG;
        }
        String lowerCase = str.toLowerCase(Locale.US);
        if (!lowerCase.startsWith("tun") && !lowerCase.startsWith("tap") && !lowerCase.startsWith("ppp") && !lowerCase.startsWith("wg") && !lowerCase.contains("wireguard") && !lowerCase.contains("vpn")) {
            i = 0;
        }
        return i;
    }

    static String webUrlOf(Intent intent) {
        String queryParameter;
        try {
            Uri data = intent.getData();
            if (data != null) {
                try {
                    queryParameter = data.getQueryParameter("url");
                } catch (Throwable th) {
                    queryParameter = null;
                }
                if (queryParameter != null && (queryParameter.startsWith("http://") || queryParameter.startsWith("https://"))) {
                    return queryParameter;
                }
                String string = data.toString();
                if (string.startsWith("http://") || string.startsWith("https://")) {
                    return string;
                }
            }
            String stringExtra = intent.getStringExtra("url");
            if (stringExtra == null || !(stringExtra.startsWith("http://") || stringExtra.startsWith("https://"))) {
                return null;
            }
            return stringExtra;
        } catch (Throwable th2) {
        }
    }

    static ArrayList<Object> withoutCommunity(List<?> list, int[] iArr) {
        ArrayList<Object> arrayList = new ArrayList<>(list.size());
        for (Object obj : list) {
            if (isCommunityProtocol(obj)) {
                iArr[0] = iArr[0] + 1;
            } else {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    static boolean wmUrl(String str) {
        int i2 = (str != null && str.startsWith("http") && (str.contains("eid=") || str.contains("/mps/logo/") || str.contains("logo_type=") || str.contains("user_text="))) ? 1 : 0;
        return i2;
    }

    public void handleLoadPackage(XC_LoadPackage.LoadPackageParam loadPackageParam) throws Throwable {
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
            RLog("=== MadnessXEngine alive in " + loadPackageParam.packageName + " ===");
            try {
                new Handler(Looper.getMainLooper()).postDelayed(new PrefBanner(), 6000L);
            } catch (Throwable th) {
            }
            try {
                XposedHelpers.findAndHookMethod("android.app.Instrumentation", classLoader, "callApplicationOnCreate", new Object[]{Application.class, new EnsureBoot(classLoader)});
                MDbg("MadnessXEngine: hooked callApplicationOnCreate (ensureUI bootstrap)");
            } catch (Throwable th2) {
                MDbg("MadnessXEngine: no Instrumentation bootstrap (" + th2 + ")");
            }
            try {
                XposedHelpers.callStaticMethod(XposedHelpers.findClass("mod.MadnessTikTok", classLoader), "ensureUI", new Object[0]);
            } catch (Throwable th3) {
            }
            hookEnvironmentChecks(classLoader);
            hookLocation(classLoader);
            tryHookCommunityTabs(classLoader);
            try {
                schedulerBootstrap();
            } catch (Throwable th4) {
            }
            try {
                XposedBridge.hookAllMethods(XposedHelpers.findClass("com.ss.android.push.DefaultReceiver", classLoader), "onReceive", new AnchorAlarm());
                MDbg("MadnessXEngine: hooked host alarm anchor");
            } catch (Throwable th5) {
                MDbg("MadnessXEngine: no host alarm anchor (" + th5 + ")");
            }
            for (String str2 : VIDEO_CLASSES) {
                String[] strArr2 = {"getDownloadAddr", "getNewDownloadAddr", "getUIAlikeDownloadAddr", "getDownloadNoWatermarkAddr", "getCaptionDownloadAddr", "getDownloadSuffixLogoAddr", "getSuffixLogoAddr", "getDownloadAddrWithoutWatermark"};
                for (int i = 0; i < 8; i++) {
                    String str3 = strArr2[i];
                    try {
                        XposedHelpers.findAndHookMethod(str2, classLoader, str3, new Object[]{new NoWatermark(str3)});
                        MDbg("MadnessXEngine: hooked " + str2 + "." + str3);
                    } catch (Throwable th6) {
                    }
                }
                try {
                    XposedHelpers.findAndHookMethod(str2, classLoader, "getMiscDownloadAddrs", new Object[]{new MiscClean()});
                    MDbg("MadnessXEngine: hooked " + str2 + ".getMiscDownloadAddrs");
                } catch (Throwable th7) {
                }
            }
            try {
                Class clsFindClass = XposedHelpers.findClass("com.ss.android.ugc.aweme.share.download.protocol.DefaultWaterMarkAbilityProtocol", classLoader);
                XposedBridge.hookAllMethods(clsFindClass, "LJIIJJI", new WmSkipRun());
                XposedBridge.hookAllMethods(clsFindClass, "LIZLLL", new WmSkipPaths());
                XposedBridge.hookAllMethods(clsFindClass, "LJIIL", new WmSkipPaths());
                MDbg("MadnessXEngine: hooked watermark run LJIIJ + path stamps LIZJ/LJIIJJI (skip stamp)");
            } catch (Throwable th8) {
                MDbg("MadnessXEngine: no watermark run (" + th8 + ")");
            }
            try {
                Class clsFindClass2 = XposedHelpers.findClass("com.ss.android.ugc.aweme.share.download.protocol.DefaultDownloadAbilityProtocol", classLoader);
                XposedBridge.hookAllMethods(clsFindClass2, "LIZJ", new DlUrlClean());
                XposedBridge.hookAllMethods(clsFindClass2, "LJIIIIZZ", new DlUrlClean());
                MDbg("MadnessXEngine: hooked downloader URL (force clean)");
            } catch (Throwable th9) {
                MDbg("MadnessXEngine: no downloader hook (" + th9 + ")");
            }
            try {
                XposedBridge.hookAllMethods(XposedHelpers.findClass("com.ss.android.ugc.aweme.feed.model.ACLCommonShare", classLoader), "getTranscode", new CleanTranscode());
                Class clsFindClass3 = XposedHelpers.findClass("com.ss.android.ugc.aweme.feed.model.PhotoModeImageInfo", classLoader);
                XposedBridge.hookAllMethods(clsFindClass3, "getImageList", new PhotoListClean());
                XposedBridge.hookAllMethods(clsFindClass3, "getImagePostCover", new PhotoListClean());
                MDbg("MadnessXEngine: hooked photo transcode + PhotoModeImageUrlModel (native no-watermark)");
            } catch (Throwable th10) {
                MDbg("MadnessXEngine: no native photo no-watermark (" + th10 + ")");
            }
            try {
                applyCustomFont();
            } catch (Throwable th11) {
                MDbg("MadnessXEngine: font override failed (" + th11 + ")");
            }
            try {
                XposedBridge.hookAllMethods(Typeface.class, "createFromAsset", new FontAssetSwap());
                MDbg("MadnessXEngine: hooked Typeface.createFromAsset (custom UI font)");
            } catch (Throwable th12) {
                MDbg("MadnessXEngine: no createFromAsset hook (" + th12 + ")");
            }
            try {
                String[][] strArr3 = {new String[]{"X.15O1", "LIZ"}, new String[]{"X.15O2", "LIZIZ"}};
                int i2 = 0;
                for (int i3 = 0; i3 < 2; i3++) {
                    String[] strArr4 = strArr3[i3];
                    try {
                        XposedBridge.hookAllMethods(XposedHelpers.findClass(strArr4[0], classLoader), strArr4[1], new FontResolveSwap());
                        i2++;
                    } catch (Throwable th13) {
                    }
                }
                MDbg("MadnessXEngine: hooked TikTok font resolver x" + i2 + " (custom UI font)");
            } catch (Throwable th14) {
                MDbg("MadnessXEngine: no font resolver hook (" + th14 + ")");
            }
            try {
                XposedHelpers.findAndHookMethod("android.app.Activity", classLoader, "onActivityResult", new Object[]{Integer.TYPE, Integer.TYPE, Intent.class, new FontPickResult()});
                MDbg("MadnessXEngine: hooked onActivityResult (font pick)");
            } catch (Throwable th15) {
                MDbg("MadnessXEngine: no onActivityResult hook (" + th15 + ")");
            }
            try {
                mtkClass = XposedHelpers.findClass("mod.MadnessTikTok", classLoader);
                XposedBridge.hookAllMethods(TextView.class, "setText", new StatusText());
                MDbg("MadnessXEngine: hooked all TextView.setText overloads (source rewrite)");
            } catch (Throwable th16) {
                MDbg("MadnessXEngine: no setText hook (" + th16 + ")");
            }
            try {
                XposedBridge.hookAllMethods(AssetManager.class, "open", new LottieAssetRecolor());
                MDbg("MadnessXEngine: lottie asset recolour hooked (startup)");
            } catch (Throwable th17) {
            }
            try {
                Class clsFindClass4 = XposedHelpers.findClass("com.ss.ttvideoengine.TTVideoEngine", classLoader);
                IntroHold introHold = new IntroHold();
                XposedBridge.hookAllMethods(clsFindClass4, "play", introHold);
                XposedBridge.hookAllMethods(clsFindClass4, "start", introHold);
                String[] strArr5 = {"pause", "stop", "release"};
                for (int i4 = 0; i4 < 3; i4++) {
                    XposedBridge.hookAllMethods(clsFindClass4, strArr5[i4], introHold);
                }
                IntroHold.startWatch();
                MDbg("MadnessXEngine: hooked TTVideoEngine (intro hold)");
            } catch (Throwable th18) {
                MDbg("MadnessXEngine: no TTVideoEngine intro hold (" + th18 + ")");
            }
            try {
                int i5 = 0;
                for (Method method : XposedHelpers.findClass("com.ss.android.ugc.aweme.main.assems.mainfragment.BottomTabAssemBase", classLoader).getDeclaredMethods()) {
                    if (method.getParameterTypes().length == 0 && method.getReturnType() == ViewGroup.class) {
                        XposedBridge.hookMethod(method, new NativeBottomTabs());
                        i5++;
                        MDbg("MadnessXEngine: hooked native BottomTabAssemBase." + method.getName() + " (Modern Bar)");
                    }
                }
                if (i5 == 0) {
                    MDbg("MadnessXEngine: BottomTabAssemBase has no ViewGroup getter (Modern Bar)");
                }
            } catch (Throwable th19) {
                MDbg("MadnessXEngine: no native bottom tabs (" + th19 + ")");
            }
            try {
                XposedBridge.hookAllMethods(XposedHelpers.findClass("com.ss.android.ugc.aweme.main.assems.tabs.TabAbilityAssem", classLoader), "bp", new FilterPreloadedCommunityTabs());
                MDbg("MadnessXEngine: hooked TabAbilityAssem.bp preload commit (Community)");
            } catch (Throwable th20) {
                MDbg("MadnessXEngine: no tab preload commit (" + th20 + ")");
            }
            try {
                int iHookFP = hookFP(XposedHelpers.findClass("com.ss.android.ugc.aweme.im.sdk.chat.messagelist.skeleton.assem.ReusedSkeletonUISlotAssem", classLoader), new SeenSlotBind(classLoader), Void.TYPE, 3, XposedHelpers.findClass("X.0drk", classLoader), Object.class, Boolean.TYPE);
                int iHookFP2 = hookFP(XposedHelpers.findClass("com.ss.android.ugc.aweme.im.sdk.chat.ui.slots.InlineLabelReusedSkeletonUIContent", classLoader), new InlineLabelText(), Void.TYPE, 1, CharSequence.class);
                XposedBridge.hookAllMethods(XposedHelpers.findClass("X.0WQi", classLoader), "LIZIZ", new InlineSlotAttach(classLoader));
                RLog("hooked message status slot bind (read ticks) base=" + iHookFP + " label=" + iHookFP2);
            } catch (Throwable th21) {
                MDbg("MadnessXEngine: no status slot (" + th21 + ")");
            }
            try {
                XposedBridge.hookAllMethods(XposedHelpers.findClass("com.ss.android.ugc.aweme.im.sdk.chat.ui.adapter.MessageListLongPressAssem", classLoader), "ZW0", new StickerDlAction(classLoader));
                String[] strArr6 = {"X.0on1", "X.0on2"};
                for (int i6 = 0; i6 < 2; i6++) {
                    try {
                        XposedBridge.hookAllMethods(XposedHelpers.findClass(strArr6[i6], classLoader), "onBindViewHolder", new StickerDlIcon());
                    } catch (Throwable th22) {
                    }
                }
                Class clsFindClass5 = XposedHelpers.findClass("X.0WWE", classLoader);
                XposedBridge.hookAllMethods(clsFindClass5, "LIZJ", new PanelShow());
                XposedBridge.hookAllMethods(clsFindClass5, "LIZLLL", new PanelShow());
                MDbg("MadnessXEngine: hooked long-press panel (sticker download)");
            } catch (Throwable th23) {
                MDbg("MadnessXEngine: no long-press panel (" + th23 + ")");
            }
            try {
                Class clsFindClass6 = XposedHelpers.findClass("com.ss.android.ugc.aweme.feed.model.Aweme", classLoader);
                UnlockDownloadModel unlockDownloadModel = new UnlockDownloadModel();
                String[] strArr7 = {"isPreventDownload", "setPreventDownload"};
                for (int i7 = 0; i7 < 2; i7++) {
                    try {
                        XposedBridge.hookAllMethods(clsFindClass6, strArr7[i7], unlockDownloadModel);
                    } catch (Throwable th24) {
                    }
                }
                try {
                    XposedBridge.hookAllMethods(clsFindClass6, "getVideo", new VideoOwnerCapture());
                } catch (Throwable th25) {
                }
                UnlockDownloadAclFix unlockDownloadAclFix = new UnlockDownloadAclFix();
                String[] strArr8 = {"getDownloadGeneral", "getDownloadSharePanel", "getDownloadMaskPanel", "getVideoControl", "getAwemeACLShareInfo"};
                for (int i8 = 0; i8 < 5; i8++) {
                    try {
                        XposedBridge.hookAllMethods(clsFindClass6, strArr8[i8], unlockDownloadAclFix);
                    } catch (Throwable th26) {
                    }
                }
                try {
                    Class clsFindClass7 = XposedHelpers.findClass("X.0qq4", classLoader);
                    SaveActionOpen saveActionOpen = new SaveActionOpen();
                    int i9 = 0;
                    for (Method method2 : clsFindClass7.getDeclaredMethods()) {
                        if (method2.getParameterTypes().length == 0 && (method2.getReturnType() == Boolean.TYPE || method2.getReturnType() == Integer.TYPE)) {
                            XposedBridge.hookMethod(method2, saveActionOpen);
                            i9++;
                        }
                    }
                    MDbg("MadnessXEngine: save action X.0qq4 overridden x" + i9);
                } catch (Throwable th27) {
                    MDbg("MadnessXEngine: no save action (" + th27 + ")");
                }
                try {
                    Class clsFindClass8 = XposedHelpers.findClass("com.ss.android.ugc.aweme.feed.model.AwemeACLShare", classLoader);
                    String[] strArr9 = {"getDownloadGeneral", "getDownloadSharePanel", "getDownloadMaskPanel"};
                    for (int i10 = 0; i10 < 3; i10++) {
                        try {
                            XposedBridge.hookAllMethods(clsFindClass8, strArr9[i10], unlockDownloadAclFix);
                        } catch (Throwable th28) {
                        }
                    }
                } catch (Throwable th29) {
                }
                MDbg("MadnessXEngine: hooked native video download gate (preventDownload + download ACL + VideoControl)");
            } catch (Throwable th30) {
                MDbg("MadnessXEngine: no download permission model (" + th30 + ")");
            }
            try {
                Class clsFindClass9 = XposedHelpers.findClass("com.ss.android.ugc.aweme.feed.assem.digg.VideoDiggAssem", classLoader);
                Class<?> clsFindClass10 = XposedHelpers.findClass("com.ss.android.ugc.aweme.feed.model.VideoItemParams", classLoader);
                XposedBridge.hookAllMethods(clsFindClass9, "onViewCreated", new DislikeMount());
                int i11 = 0;
                for (Method method3 : clsFindClass9.getDeclaredMethods()) {
                    Class<?>[] parameterTypes = method3.getParameterTypes();
                    if (parameterTypes.length == 1 && parameterTypes[0] == clsFindClass10 && !Modifier.isAbstract(method3.getModifiers())) {
                        try {
                            XposedBridge.hookMethod(method3, new DislikeBind());
                            i11++;
                        } catch (Throwable th31) {
                        }
                    }
                }
                MDbg("MadnessXEngine: hooked feed dislike button (under VideoDiggAssem, binds=" + i11 + ")");
            } catch (Throwable th32) {
                MDbg("MadnessXEngine: no feed dislike button (" + th32 + ")");
            }
            try {
                XposedBridge.hookAllMethods(XposedHelpers.findClass("com.ss.android.ugc.aweme.comment.model.Comment", classLoader), "getAllowDownloadPhoto", new AllowCommentPhotoDownload());
                Class clsFindClass11 = XposedHelpers.findClass("com.ss.android.ugc.aweme.comment.photocomment.PhotoDetailActivityV2", classLoader);
                XposedBridge.hookAllMethods(clsFindClass11, "onCreate", new PhotoDetailLife(true));
                try {
                    XposedBridge.hookAllMethods(clsFindClass11, "onDestroy", new PhotoDetailLife(DEBUG));
                } catch (Throwable th33) {
                }
                XposedBridge.hookAllMethods(Bitmap.class, "compress", new CleanPhotoDetailCompress());
                MDbg("MadnessXEngine: hooked comment save_photo permission gate");
            } catch (Throwable th34) {
                MDbg("MadnessXEngine: no comment save_photo gate (" + th34 + ")");
            }
            tryHookCommunityTabs(classLoader);
            try {
                Class clsFindClass12 = XposedHelpers.findClass("com.ss.android.ugc.aweme.im.chatroom.common.titlebar.BaseSingleChatTitleBarCenterAssem", classLoader);
                Class<?> returnType = null;
                try {
                    for (Method method4 : XposedHelpers.findClass("X.0f6n", classLoader).getDeclaredMethods()) {
                        Class<?>[] parameterTypes2 = method4.getParameterTypes();
                        if (parameterTypes2.length == 3 && parameterTypes2[1] == Context.class && parameterTypes2[2] == Integer.TYPE) {
                            returnType = method4.getReturnType();
                            break;
                        }
                    }
                } catch (Throwable th35) {
                }
                TLog("title activity bind hooks=" + (returnType == null ? 0 : hookFP(clsFindClass12, new ActiveTitleBind(), Void.TYPE, 2, returnType, Boolean.TYPE)) + " model=" + (returnType == null ? "null" : returnType.getName()));
                XposedBridge.hookAllMethods(TextSwitcher.class, "setText", new NativeTitleText());
                XposedBridge.hookAllMethods(TextSwitcher.class, "setCurrentText", new NativeTitleText());
                TLog("hooked BaseSingleChatTitleBarCenterAssem.qt");
            } catch (Throwable th36) {
                TLog("title-status hook error=" + th36.getClass().getSimpleName());
            }
            try {
                Class clsFindClass13 = XposedHelpers.findClass("com.ss.android.ugc.aweme.watermark.WaterMarkServiceImpl", classLoader);
                XposedBridge.hookAllMethods(clsFindClass13, "waterMark", new SkipVideoWatermark());
                XposedBridge.hookAllMethods(clsFindClass13, "watermarkForTikTokNow", new SkipVideoWatermark());
                XposedBridge.hookAllMethods(clsFindClass13, "addWaterMarkToImage", new SkipImageWatermark());
                String[] strArr10 = {"addAIPortraitWatermarkToImage", "addAITextImageWaterMarkToImage", "addAiChatWaterMarkToImage"};
                for (int i12 = 0; i12 < 3; i12++) {
                    try {
                        XposedBridge.hookAllMethods(clsFindClass13, strArr10[i12], new SkipImg2());
                    } catch (Throwable th37) {
                    }
                }
                MDbg("MadnessXEngine: hooked WaterMarkServiceImpl (skip watermark)");
            } catch (Throwable th38) {
                MDbg("MadnessXEngine: no WaterMarkServiceImpl (" + th38 + ")");
            }
            try {
                String[] strArr11 = {"getSimCountryIso", "getSimCountryIsoForPhone", "getNetworkCountryIso", "getNetworkCountryIsoForPhone", "getSimOperator", "getSimOperatorNumeric", "getSimOperatorNumericForPhone", "getNetworkOperator", "getNetworkOperatorNumeric", "getNetworkOperatorForPhone", "getIccOperatorNumeric", "getSimOperatorName", "getSimOperatorNameForPhone", "getNetworkOperatorName", "getNetworkOperatorNameForPhone", "getSimCarrierIdName", "getSimSpecificCarrierIdName"};
                for (int i13 = 0; i13 < 17; i13++) {
                    String str4 = strArr11[i13];
                    try {
                        XposedBridge.hookAllMethods(TelephonyManager.class, str4, new TeleSpoof(regionKey(str4), regionDefault(str4)));
                    } catch (Throwable th39) {
                    }
                }
                try {
                    XposedBridge.hookAllMethods(TelephonyManager.class, "getSimState", new SimStateSpoof());
                } catch (Throwable th40) {
                }
                try {
                    Class clsFindClass14 = XposedHelpers.findClass("android.telephony.ServiceState", classLoader);
                    String[] strArr12 = {"getOperatorNumeric", "getOperatorAlphaLong", "getOperatorAlphaShort"};
                    for (int i14 = 0; i14 < 3; i14++) {
                        try {
                            XposedBridge.hookAllMethods(clsFindClass14, strArr12[i14], new ServiceStateRegion());
                        } catch (Throwable th41) {
                        }
                    }
                } catch (Throwable th42) {
                }
                hookSubscriptionRegion(classLoader);
                hookSystemRegion();
                hookConfigurationRegion(classLoader);
                MDbg("MadnessXEngine: hooked TelephonyManager + ServiceState + SimState (region spoof)");
            } catch (Throwable th43) {
                MDbg("MadnessXEngine: no TelephonyManager (" + th43 + ")");
            }
            try {
                Class clsFindClass15 = XposedHelpers.findClass("com.ss.android.ugc.aweme.AccountUserService", classLoader);
                XposedBridge.hookAllMethods(clsFindClass15, "getCurrentUserID", new CaptureUid(classLoader));
                XposedBridge.hookAllMethods(clsFindClass15, "getCurUserId", new CaptureUid(classLoader));
                MDbg("MadnessXEngine: hooked AccountUserService.getCurrentUserID");
            } catch (Throwable th44) {
                MDbg("MadnessXEngine: no AccountUserService (" + th44 + ")");
            }
            try {
                Class clsFindClass16 = XposedHelpers.findClass("com.bytedance.retrofit2.SsHttpCall", classLoader);
                XposedBridge.hookAllMethods(clsFindClass16, "execute", new NetBlock(DEBUG));
                XposedBridge.hookAllMethods(clsFindClass16, "enqueue", new NetBlock(true));
                MDbg("MadnessXEngine: hooked SsHttpCall for view-report blocking");
            } catch (Throwable th45) {
                MDbg("MadnessXEngine: no SsHttpCall (" + th45 + ")");
            }
            try {
                XposedBridge.hookAllConstructors(XposedHelpers.findClass("com.bytedance.im.core.proto.SendMessageResponseBody", classLoader), new SendRespLog());
                SLog("hooked SendMessageResponseBody (send verdict log)");
            } catch (Throwable th46) {
                SLog("no SendMessageResponseBody (" + th46 + ")");
            }
            try {
                XposedHelpers.findAndHookMethod("X.0ds1", classLoader, "LIZ", new Object[]{"X.0drk", String.class, Object.class, new SendCheckLog()});
                SLog("hooked 0g54.LIZ (send check verdict)");
            } catch (Throwable th47) {
                SLog("no 0g54.LIZ (" + th47 + ")");
            }
            try {
                Class clsFindClass17 = XposedHelpers.findClass("com.ss.android.ugc.aweme.framework.services.ServiceManager", classLoader);
                GhostServiceGrab ghostServiceGrab = new GhostServiceGrab(classLoader);
                String[] strArr13 = {"getService", "bind"};
                for (int i15 = 0; i15 < 2; i15++) {
                    try {
                        XposedBridge.hookAllMethods(clsFindClass17, strArr13[i15], ghostServiceGrab);
                    } catch (Throwable th48) {
                    }
                }
                MDbg("MadnessXEngine: hooked ServiceManager for ghost-online");
            } catch (Throwable th49) {
                MDbg("MadnessXEngine: no ServiceManager for ghost (" + th49 + ")");
            }
            try {
                Class clsFindClass18 = XposedHelpers.findClass("com.ss.android.ugc.aweme.im.typingindicator.timer.TypingStatusSenderTimer", classLoader);
                TypingBlock typingBlock = new TypingBlock();
                int i16 = 0;
                for (Method method5 : clsFindClass18.getDeclaredMethods()) {
                    if (!Modifier.isStatic(method5.getModifiers()) && method5.getReturnType() == Void.TYPE) {
                        try {
                            XposedBridge.hookMethod(method5, typingBlock);
                            i16++;
                        } catch (Throwable th50) {
                        }
                    }
                }
                MDbg("MadnessXEngine: hooked TypingStatusSenderTimer (" + i16 + " methods)");
            } catch (Throwable th51) {
                MDbg("MadnessXEngine: no TypingStatusSenderTimer (" + th51 + ")");
            }
            try {
                Class clsFindClass19 = XposedHelpers.findClass("X.0Vin", classLoader);
                StreakGrab streakGrab = new StreakGrab();
                try {
                    XposedHelpers.findAndHookMethod(clsFindClass19, "LJFF", new Object[]{List.class, streakGrab});
                } catch (Throwable th52) {
                    MDbg("MadnessXEngine: no streak list (" + th52 + ")");
                }
                try {
                    XposedHelpers.findAndHookMethod(clsFindClass19, "LJIIIZ", new Object[]{"com.ss.android.ugc.aweme.im.streak.api.StreakData", String.class, streakGrab});
                } catch (Throwable th53) {
                    MDbg("MadnessXEngine: no streak update (" + th53 + ")");
                }
                SLog("hooked StreakDataManager X.0OCt (streak capture)");
            } catch (Throwable th54) {
                SLog("no StreakDataManager X.0OCt (" + th54 + ")");
            }
            try {
                XposedHelpers.callStaticMethod(XposedHelpers.findClass("mod.MadnessTikTok", classLoader), "mxBind", new Object[]{MadnessXEngine.class});
                SLog("mxBind -> UI ok");
            } catch (Throwable th55) {
                SLog("mxBind fail (" + th55 + ")");
            }
            schedulerBootstrap();
            try {
                Class clsFindClass20 = XposedHelpers.findClass("X.0dci", classLoader);
                XposedBridge.hookAllConstructors(clsFindClass20, new HandlerGrab());
                try {
                    XposedHelpers.findAndHookMethod(clsFindClass20, "LJJIZ", new Object[]{"X.0drk", Boolean.TYPE, "X.0VUx", new SendLog()});
                } catch (Throwable th56) {
                    SLog("no send-log hook (" + th56 + ")");
                }
                try {
                    XposedHelpers.findAndHookMethod(clsFindClass20, "LJJIZ", new Object[]{"X.0drk", Boolean.TYPE, "X.0VUx", new MadCryptSend()});
                } catch (Throwable th57) {
                    MDbg("MadCrypt: no send hook (" + th57 + ")");
                }
                SLog("hooked SendMsgManager X.0foC.LJJJI (send log + mgr grab)");
            } catch (Throwable th58) {
                SLog("no SendMsgManager X.0foC (" + th58 + ")");
            }
            try {
                XposedBridge.hookAllMethods(XposedHelpers.findClass("com.ss.android.ugc.aweme.im.message.content.TextContent", classLoader), "getText", new MadCryptGetText());
                MDbg("MadCrypt: hooked TextContent.getText");
            } catch (Throwable th59) {
                MDbg("MadCrypt: no TextContent.getText (" + th59 + ")");
            }
            try {
                NotifDecrypt notifDecrypt = new NotifDecrypt();
                XposedBridge.hookAllMethods(NotificationManager.class, "notify", notifDecrypt);
                try {
                    XposedBridge.hookAllMethods(NotificationManager.class, "notifyAsUser", notifDecrypt);
                } catch (Throwable th60) {
                }
                try {
                    XposedBridge.hookAllMethods(Service.class, "startForeground", notifDecrypt);
                } catch (Throwable th61) {
                }
                MDbg("MadCrypt: hooked NotificationManager.notify (push decrypt)");
            } catch (Throwable th62) {
                MDbg("MadCrypt: no notify hook (" + th62 + ")");
            }
            try {
                XposedBridge.hookAllMethods(XposedHelpers.findClass("X.0drx", classLoader), "build", new MadCryptBuild());
                MDbg("MadCrypt: hooked MessageBuilder.build");
            } catch (Throwable th63) {
                MDbg("MadCrypt: no MessageBuilder.build (" + th63 + ")");
            }
            try {
                XposedBridge.hookAllConstructors(XposedHelpers.findClass("com.ss.android.ugc.aweme.im.message.content.TextContent", classLoader), new MadCryptComposeCtor());
                MDbg("MadCrypt: hooked TextContent ctor (compose)");
            } catch (Throwable th64) {
                MDbg("MadCrypt: no TextContent ctor (" + th64 + ")");
            }
            try {
                Class clsFindClass21 = XposedHelpers.findClass("X.0dxu", classLoader);
                MessageOperatorGrab messageOperatorGrab = new MessageOperatorGrab();
                XposedBridge.hookAllConstructors(clsFindClass21, messageOperatorGrab);
                XposedBridge.hookAllMethods(clsFindClass21, "LJIIJ", messageOperatorGrab);
                SLog("hooked native MessageOperator X.0g7R");
            } catch (Throwable th65) {
                SLog("no MessageOperator X.0g7R (" + th65 + ")");
            }
            try {
                XposedBridge.hookAllConstructors(XposedHelpers.findClass("com.bytedance.im.core.proto.SendMessageRequestBody", classLoader), new ReqLog());
                SLog("hooked SendMessageRequestBody (wire send log)");
            } catch (Throwable th66) {
                SLog("no SendMessageRequestBody (" + th66 + ")");
            }
            try {
                XposedBridge.hookAllConstructors(XposedHelpers.findClass("com.bytedance.im.core.proto.SendMessageP2PRequestBody", classLoader), new ReqLog());
                SLog("hooked SendMessageP2PRequestBody (wire send log)");
            } catch (Throwable th67) {
                SLog("no SendMessageP2PRequestBody (" + th67 + ")");
            }
            try {
                XposedBridge.hookAllConstructors(XposedHelpers.findClass("X.0dma", classLoader), new ConvStoreGrab());
                SLog("hooked conv store X.0g1Q");
            } catch (Throwable th68) {
                SLog("no conv store X.0g1Q (" + th68 + ")");
            }
            try {
                Class clsFindClass22 = XposedHelpers.findClass("com.ss.android.ugc.aweme.im.contacts.api.model.IMUser", classLoader);
                UserGrab userGrab = new UserGrab();
                String[] strArr14 = {"getDisplayName", "getNickName", "getUid", "getSecUid", "getFollowStatus", "isMAF"};
                int i17 = 0;
                for (int i18 = 0; i18 < 6; i18++) {
                    try {
                        XposedHelpers.findAndHookMethod(clsFindClass22, strArr14[i18], new Object[]{userGrab});
                        i17++;
                    } catch (Throwable th69) {
                    }
                }
                try {
                    XposedBridge.hookAllConstructors(clsFindClass22, userGrab);
                } catch (Throwable th70) {
                }
                SLog("hooked IMUser (user cache) getters=" + i17);
            } catch (Throwable th71) {
                SLog("no IMUser (" + th71 + ")");
            }
            try {
                Class<?> clsFindClass23 = XposedHelpers.findClass("com.ss.android.ugc.aweme.im.sharepanel.impl.relations.data.manager.MAFListManager", classLoader);
                MAF_CLASS = clsFindClass23;
                XposedBridge.hookAllMethods(clsFindClass23, "LIZ", new MafAdd());
                MDbg("MadnessXEngine: hooked MAFListManager.LIZ (mutual friends)");
            } catch (Throwable th72) {
                MDbg("MadnessXEngine: no MAFListManager (" + th72 + ")");
            }
            try {
                XposedHelpers.findAndHookMethod("com.ss.android.ugc.aweme.service.CaptionKevaServiceImpl", classLoader, "LJJJJLI", new Object[]{"com.ss.android.ugc.aweme.setting.serverpush.model.PushSettings", new XlateGate()});
                MDbg("MadnessXEngine: hooked CaptionKevaServiceImpl.LJJJJLI (force native comment auto-translate)");
            } catch (Throwable th73) {
                MDbg("MadnessXEngine: no caption keva (" + th73 + ")");
            }
            try {
                XposedHelpers.findAndHookMethod("com.ss.android.ugc.aweme.translation.service.TranslationKevaServiceImpl", classLoader, "LIZIZ", new Object[]{new XlateActive()});
                MDbg("MadnessXEngine: hooked TranslationKevaServiceImpl.LIZIZ (force one-click-translation active)");
            } catch (Throwable th74) {
                MDbg("MadnessXEngine: no translation keva (" + th74 + ")");
            }
            try {
                XposedBridge.hookAllMethods(XposedHelpers.findClass("X.09Oa", classLoader), "LIZJ", new XlateActive());
                MDbg("MadnessXEngine: hooked X.09My.LIZJ (comment translation gate)");
            } catch (Throwable th75) {
                MDbg("MadnessXEngine: no X.09My.LIZJ (" + th75 + ")");
            }
            try {
                XposedBridge.hookAllMethods(XposedHelpers.findClass("X.1JIA", classLoader), "LIZLLL", new XlateActive());
                MDbg("MadnessXEngine: hooked X.1Kl9.LIZLLL (one-click translation getter)");
            } catch (Throwable th76) {
                MDbg("MadnessXEngine: no X.1Kl9.LIZLLL (" + th76 + ")");
            }
            String[] strArr15 = {"X.0pa8", "X.0pa6", "X.0pxo", "X.0DKN"};
            for (int i19 = 0; i19 < 4; i19++) {
                String str5 = strArr15[i19];
                Class<?> clsFind = HookUtils.find(classLoader, str5);
                if (clsFind != null) {
                    if (HookUtils.all(clsFind, "setTranslateClickListener", new NativeTranslateListener()) > 0) {
                        MDbg("MadnessXEngine: hooked native translate listener " + str5);
                    }
                    if (HookUtils.all(clsFind, "setTranslationState", new NativeTranslateState()) > 0) {
                        MDbg("MadnessXEngine: hooked native translate state " + str5);
                    }
                }
            }
            try {
                XposedHelpers.findAndHookMethod("androidx.fragment.app.Fragment", classLoader, "onResume", new Object[]{new AnimFragment()});
            } catch (Throwable th77) {
                MDbg("MadnessXEngine: no androidx Fragment (" + th77 + ")");
            }
            try {
                XposedHelpers.findAndHookMethod(Dialog.class, "show", new Object[]{new AnimDialog()});
            } catch (Throwable th78) {
            }
            try {
                XposedHelpers.findAndHookMethod("android.app.Dialog", classLoader, "show", new Object[]{new NativeBlurShow()});
                XposedHelpers.findAndHookMethod("android.app.Dialog", classLoader, "dismiss", new Object[]{new NativeBlurDismiss()});
                try {
                    XposedHelpers.findAndHookMethod("android.app.Dialog", classLoader, "hide", new Object[]{new NativeBlurDismiss()});
                } catch (Throwable th79) {
                }
                MDbg("MadnessXEngine: hooked Dialog show/dismiss (native backdrop blur)");
            } catch (Throwable th80) {
                MDbg("MadnessXEngine: no native-blur hook (" + th80 + ")");
            }
            try {
                XposedHelpers.findAndHookMethod("androidx.fragment.app.Fragment", classLoader, "onResume", new Object[]{new CommentBlurRes()});
                XposedHelpers.findAndHookMethod("androidx.fragment.app.Fragment", classLoader, "onPause", new Object[]{new CommentBlurClear()});
                MDbg("MadnessXEngine: hooked comment-fragment blur");
            } catch (Throwable th81) {
                MDbg("MadnessXEngine: no comment-blur hook (" + th81 + ")");
            }
            try {
                XposedHelpers.findAndHookMethod("androidx.fragment.app.Fragment", classLoader, "onResume", new Object[]{new SidebarFragRes()});
                MDbg("MadnessXEngine: hooked sidebar-fragment inject");
            } catch (Throwable th82) {
                MDbg("MadnessXEngine: no sidebar-frag hook (" + th82 + ")");
            }
            String[] strArr16 = {"com.ss.android.ugc.aweme.sidebar.SidebarPageFragment", "com.ss.android.ugc.aweme.sidebar.profile.ProfileSidebarPageFragment", "com.ss.android.ugc.profile.business.profile.menu.ProfilePageMenuFragment"};
            for (int i20 = 0; i20 < 3; i20++) {
                String str6 = strArr16[i20];
                try {
                    Class clsFindClass24 = XposedHelpers.findClass(str6, classLoader);
                    SidebarFragRes sidebarFragRes = new SidebarFragRes();
                    for (Method method6 : clsFindClass24.getDeclaredMethods()) {
                        String name = method6.getName();
                        if (name.equals("onResume") || name.equals("onViewCreated") || name.equals("onNodeShow") || name.equals("onStart") || name.equals("RS")) {
                            try {
                                XposedBridge.hookMethod(method6, sidebarFragRes);
                            } catch (Throwable th83) {
                            }
                        }
                    }
                    MDbg("MadnessXEngine: hooked drawer fragment " + str6);
                } catch (Throwable th84) {
                    MDbg("MadnessXEngine: no " + str6 + " (" + th84 + ")");
                }
            }
            try {
                NoShrink noShrink = new NoShrink();
                XposedHelpers.findAndHookMethod(View.class, "setScaleX", new Object[]{Float.TYPE, noShrink});
                XposedHelpers.findAndHookMethod(View.class, "setScaleY", new Object[]{Float.TYPE, noShrink});
                MDbg("MadnessXEngine: hooked View.setScale (no comment shrink)");
            } catch (Throwable th85) {
                MDbg("MadnessXEngine: no no-shrink hook (" + th85 + ")");
            }
            try {
                Class clsFindClass25 = XposedHelpers.findClass("com.ss.android.ugc.aweme.feed.model.FeedItemList", classLoader);
                XposedBridge.hookAllMethods(clsFindClass25, "getItems", new FeedFilter());
                XposedBridge.hookAllMethods(clsFindClass25, "getAwemeList", new FeedFilter());
                XposedBridge.hookAllMethods(clsFindClass25, "setItems", new FeedFilterArg());
                MDbg("MadnessXEngine: hooked FeedItemList (content filter)");
            } catch (Throwable th86) {
                MDbg("MadnessXEngine: no FeedItemList (" + th86 + ")");
            }
            try {
                XposedHelpers.findClass("com.ss.android.ugc.aweme.im.sdk.chat.ui.slots.SingleChatMessageStatusReusedSkeletonUIContent", classLoader);
                RLog("read-status slot bind LEFT to drawCellTick (no NativeReadStatus)");
            } catch (Throwable th87) {
                RLog("read-status slot MISSING: " + th87);
            }
            try {
                XposedHelpers.findAndHookMethod(XposedHelpers.findClass("X.0UqW", classLoader), "LJLLJ", new Object[]{Integer.TYPE, View.class, new SlotVisibility()});
                MDbg("MadnessXEngine: hooked X.0UqW.LJLLJ (keep read-status row visible)");
            } catch (Throwable th88) {
                MDbg("MadnessXEngine: no visibility helper hook (" + th88 + ")");
            }
            String[] strArr17 = {"X.0WQT", "X.0WQU"};
            for (int i21 = 0; i21 < 2; i21++) {
                String str7 = strArr17[i21];
                try {
                    Class clsFindClass26 = XposedHelpers.findClass(str7, classLoader);
                    XposedBridge.hookAllMethods(clsFindClass26, "LIZIZ", new NativeReadFactory());
                    XposedBridge.hookAllMethods(clsFindClass26, "LIZIZ", new ReadSlotEverywhere(classLoader));
                    RLog("hooked read factory " + str7 + ".LIZIZ (+force slot)");
                } catch (Throwable th89) {
                    RLog("read factory MISSING " + str7 + ":" + th89.getClass().getSimpleName());
                }
            }
            try {
                XposedBridge.hookAllMethods(XposedHelpers.findClass("com.ss.android.ugc.aweme.im.sdk.chat.data.model.MessageStatusDataKt", classLoader), "findMaxLessOrEqualsThan", new ReadWatermark());
                RLog("hooked MessageStatusDataKt.findMaxLessOrEqualsThan (read watermark)");
            } catch (Throwable th90) {
                RLog("read watermark MISSING: " + th90);
            }
            try {
                XposedBridge.hookAllMethods(XposedHelpers.findClass("com.ss.android.ugc.aweme.im.sdk.chat.data.model.MessageStatusDataKt", classLoader), "binarySearchReadMessage", new ReadStoreCapture());
                RLog("hooked MessageStatusDataKt.binarySearchReadMessage (read store capture)");
            } catch (Throwable th91) {
                RLog("read store capture MISSING: " + th91);
            }
            try {
                XposedBridge.hookAllMethods(XposedHelpers.findClass("com.ss.android.ugc.aweme.im.chatlist.impl.ui.viewholder.chatlistvo.ChatListSingleChatVH", classLoader), "M7", new InboxReadTime(classLoader));
                TLog("hooked ChatListSingleChatVH.M7 inbox status");
            } catch (Throwable th92) {
                TLog("read-time hook error=" + th92.getClass().getSimpleName());
            }
            try {
                Class clsFindClass27 = XposedHelpers.findClass("X.0ey6", classLoader);
                XposedBridge.hookAllMethods(clsFindClass27, "LIZ", new InboxSeenScope(classLoader));
                XposedBridge.hookAllMethods(clsFindClass27, "LJII", new InboxActivityScope());
                XposedBridge.hookAllMethods(clsFindClass27, "LJII", new InboxSeenText());
                RLog("hooked inbox seen scope .LIZ/.LJII (inbox seen time)");
                XposedBridge.hookAllConstructors(XposedHelpers.findClass("X.04rb", classLoader), new ActivityLine());
                RLog("hooked activity-line ctor (inbox activity line)");
            } catch (Throwable th93) {
                RLog("inbox seen hook MISSING: " + th93);
            }
            try {
                XposedHelpers.findAndHookMethod(Window.class, "setFlags", new Object[]{Integer.TYPE, Integer.TYPE, new NoSecureFlag()});
                XposedHelpers.findAndHookMethod(Window.class, "addFlags", new Object[]{Integer.TYPE, new NoSecureFlag()});
                XposedHelpers.findAndHookMethod(SurfaceView.class, "setSecure", new Object[]{Boolean.TYPE, new NoSecureSurface()});
                MDbg("MadnessXEngine: hooked FLAG_SECURE (screenshot unblock)");
            } catch (Throwable th94) {
                MDbg("MadnessXEngine: no FLAG_SECURE hook (" + th94 + ")");
            }
            try {
                DirectLink directLink = new DirectLink();
                XposedHelpers.findAndHookMethod(Activity.class, "startActivityForResult", new Object[]{Intent.class, Integer.TYPE, Bundle.class, directLink});
                XposedHelpers.findAndHookMethod(ContextWrapper.class, "startActivity", new Object[]{Intent.class, directLink});
                XposedHelpers.findAndHookMethod(ContextWrapper.class, "startActivity", new Object[]{Intent.class, Bundle.class, directLink});
                RLog("hooked startActivity (direct links), pref=" + prefOnByDefault("direct_links"));
            } catch (Throwable th95) {
                RLog("direct-link hook MISSING: " + th95);
            }
            try {
                XposedBridge.hookAllMethods(XposedHelpers.findClass("com.bytedance.router.SmartRoute", classLoader), "open", new DirectRoute());
                RLog("hooked SmartRoute.open (direct links)");
            } catch (Throwable th96) {
                RLog("SmartRoute hook MISSING: " + th96);
            }
            try {
                Class clsFindClass28 = XposedHelpers.findClass("X.0lMP", classLoader);
                SparkThirdOpen sparkThirdOpen = new SparkThirdOpen();
                Class<?> clsFindClass29 = XposedHelpers.findClass("com.bytedance.hybrid.spark.third.router.SparkThirdContext", classLoader);
                int i22 = 0;
                for (Method method7 : clsFindClass28.getDeclaredMethods()) {
                    for (Class<?> cls : method7.getParameterTypes()) {
                        if (cls == clsFindClass29) {
                            try {
                                XposedBridge.hookMethod(method7, sparkThirdOpen);
                                i22++;
                                break;
                            } catch (Throwable th97) {
                            }
                        }
                    }
                }
                RLog("hooked spark third-party link opener x" + i22);
            } catch (Throwable th98) {
                RLog("spark opener hook MISSING: " + th98);
            }
            try {
                RLog("hooked BioProfileLinkComponent (Context,String) openers x" + hookFP(XposedHelpers.findClass("com.ss.android.ugc.profile.business.profile.BioProfileLinkComponent", classLoader), new BioLinkOpen(), Void.TYPE, 2, Context.class, String.class));
            } catch (Throwable th99) {
                RLog("bio link hook MISSING: " + th99);
            }
            try {
                XposedBridge.hookAllMethods(XposedHelpers.findClass("com.ss.android.ugc.aweme.im.sdk.chat.messagelist.skeleton.cell.IMSkeletonLayoutPowerCell", classLoader), "onBindItemView", new InChatStamp(classLoader));
                MDbg("MadnessXEngine: hooked IMSkeletonLayoutPowerCell.onBindItemView (in-chat stamp)");
            } catch (Throwable th100) {
                MDbg("MadnessXEngine: no chat-cell hook (" + th100 + ")");
            }
            try {
                loadDeleted();
                int i23 = 0;
                Class<?> clsFindMsgClass = findMsgClass(classLoader);
                String[] strArr18 = {"X.0dmx", "X.0dci"};
                for (int i24 = 0; i24 < 2; i24++) {
                    String str8 = strArr18[i24];
                    try {
                        Class clsFindClass30 = XposedHelpers.findClass(str8, classLoader);
                        int iAll = HookUtils.all(clsFindClass30, "LJJJLZIJ", new RecallCapture());
                        if (iAll == 0) {
                            try {
                                iAll = hookFP(clsFindClass30, new RecallCapture(), Void.TYPE, 3, clsFindMsgClass, String.class);
                            } catch (Throwable th101) {
                            }
                        }
                        if (iAll > 0) {
                            i23++;
                            MDbg("MadnessXEngine: recall capture hooked " + iAll + " on " + str8);
                        }
                    } catch (Throwable th102) {
                    }
                }
                try {
                    Class clsFindClass31 = XposedHelpers.findClass("X.0dgs", classLoader);
                    XposedBridge.hookAllMethods(clsFindClass31, "LIZ", new RecallUpdaterLog());
                    XposedBridge.hookAllMethods(clsFindClass31, "LIZIZ", new RecallUpdaterLog());
                    XposedBridge.hookAllMethods(clsFindClass31, "LIZJ", new RecallUpdaterLog());
                } catch (Throwable th103) {
                }
                try {
                    Class clsFindClass32 = XposedHelpers.findClass("X.0drk", classLoader);
                    XposedBridge.hookAllMethods(clsFindClass32, "isRecalled", new RecallHide());
                    XposedBridge.hookAllMethods(clsFindClass32, "getContent", new RecallContent());
                    XposedBridge.hookAllMethods(clsFindClass32, "getContentPB", new RecallContentPB());
                } catch (Throwable th104) {
                }
                try {
                    XposedBridge.hookAllMethods(XposedHelpers.findClass("com.ss.android.ugc.aweme.im.sdk.chat.ui.slots.AvatarReusedSkeletonUIContent", classLoader), "Cr", new RecallCellStyle());
                } catch (Throwable th105) {
                }
                MDbg("MadnessXEngine: recall/deleted-message hooks armed (capture on " + i23 + " classes)");
            } catch (Throwable th106) {
                MDbg("MadnessXEngine: no recall hooks (" + th106 + ")");
            }
            try {
                XposedHelpers.findAndHookMethod(Activity.class, "onCreate", new Object[]{Bundle.class, new LazyArmCreate()});
                XposedHelpers.findAndHookMethod(Activity.class, "onResume", new Object[]{new CredLazy()});
                MLog("MadnessXEngine: armed Google web-login switch");
            } catch (Throwable th107) {
                MLog("MadnessXEngine: no Activity hooks for google-web (" + th107 + ")");
            }
            try {
                Class<?> clsFind2 = HookUtils.find(classLoader, "X.0f6n");
                if (clsFind2 != null) {
                    XposedBridge.hookAllMethods(clsFind2, "LIZ", new ActiveFormatterCapture(classLoader));
                    TLog("hooked X.0f6n.LIZ");
                }
                MDbg("MadnessXEngine: native active-status formatter capture X.0f6n.LIZ");
                if (clsFind2 != null) {
                    RepostPeek.cl = classLoader;
                    Class<?> clsFind3 = HookUtils.find(classLoader, "X.0Wl2");
                    int i25 = 0;
                    for (Method method8 : clsFind2.getDeclaredMethods()) {
                        Class<?>[] parameterTypes3 = method8.getParameterTypes();
                        if (parameterTypes3.length != 0 && clsFind3 != null && RepostPeek.carries(parameterTypes3[0], clsFind3) && !"LIZ".equals(method8.getName())) {
                            XposedBridge.hookMethod(method8, new HiddenStatusPatch());
                            i25++;
                        }
                    }
                    TLog("hidden-status patch on " + i25 + " extra formatter entry points");
                }
            } catch (Throwable th108) {
                MDbg("MadnessXEngine: no native active-status formatter (" + th108 + ")");
            }
            try {
                XposedBridge.hookAllMethods(XposedHelpers.findClass("com.ss.android.ugc.aweme.im.chatroom.common.titlebar.BaseSingleChatTitleBarCenterAssem", classLoader), "getUser", new ActiveUserCapture(classLoader));
                MDbg("MadnessXEngine: active-status peer binding via title bar getUser()");
            } catch (Throwable th109) {
                MDbg("MadnessXEngine: no title-bar peer binding (" + th109 + ")");
            }
        }
    }
}
