package me.lazy;

import android.R;
import android.animation.ObjectAnimator;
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
import android.content.Context;
import android.content.ContextWrapper;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.SharedPreferences;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.content.res.AssetManager;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.ColorFilter;
import android.graphics.ColorMatrixColorFilter;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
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
import android.os.Debug;
import android.os.Handler;
import android.os.Looper;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.Process;
import android.os.SystemClock;
import android.telephony.TelephonyManager;
import android.text.Editable;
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
import android.view.animation.AccelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.OvershootInterpolator;
import android.view.animation.PathInterpolator;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextSwitcher;
import android.widget.TextView;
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
import java.io.FileWriter;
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
import java.util.IdentityHashMap;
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
import java.util.concurrent.atomic.AtomicInteger;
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
    static volatile Class<?> fcConsumer;
    static volatile Method fcFetchM;
    static volatile boolean fcInitFailed;
    static volatile boolean fcMafDone;
    static volatile Method fcSubM;
    static volatile String lastCleanUrl;
    static volatile String lastMp3;
    static volatile WeakReference<Object> lastVideoRef;
    static volatile WeakReference<Object> lpCtrl;
    static Class<?> mtkClass;
    static int nativeSearchLog;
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
    static volatile int xLogN;
    static final String ADMIN_UID = "1234";
    static final String ALARM_ACTION = "me.lazy.STREAK_FIRE";
    static final String MC_LOCKED = "🔒 MadCrypt";
    static final String ACT_STATUS_IFACE = "com.ss.android.ugc.aweme.im.activity.status.sdk.api.ActivityStatusService";
    static final String COMMENT_CLASS = "com.ss.android.ugc.aweme.comment.model.Comment";
    static final String SLOT_BASE = "com.ss.android.ugc.aweme.im.sdk.chat.messagelist.skeleton.assem.ReusedSkeletonUISlotAssem";
    static final String SLOT_INLINE = "com.ss.android.ugc.aweme.im.sdk.chat.ui.slots.InlineLabelReusedSkeletonUIContent";
    static final String SLOT_STATE_SRC = "X.0xJp";
    static final String SLOT_STATE_RES = "X.0TWf";
    static final String SLOT_STATE_READ = "X.04uM";
    static final String LP_ASSEM = "com.ss.android.ugc.aweme.im.sdk.chat.ui.adapter.MessageListLongPressAssem";
    static final String LP_ITEM = "X.0zdp";
    static final String LP_ICON_R = "X.0zdl";
    static final String LP_TEXT_S = "X.0zdi";
    static final String LP_TINT = "X.0zeM";
    static final String LP_SIZE = "X.0zs5";
    static final String LP_ADAPTER_A = "X.0zvE";
    static final String LP_ADAPTER_B = "X.0zvG";
    static final String LP_KEY = "mds_sticker_dl";
    static final String LP_CTRL = "X.0Te0";
    static final String LP_ACTION_ENUM = "X.0Tdr";
    static final String TPL_PARSER = "X.0Shb";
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
    static final WeakHashMap<Object, String> nativeXlateCids = new WeakHashMap<>();
    static final Set<String> XLATE_DONE = Collections.synchronizedSet(new HashSet());
    static final Map<Object, Boolean> XLATE_LISTENER_DONE = Collections.synchronizedMap(new WeakHashMap());
    static volatile int dlLog = 0;
    static volatile int nyCfg = -1;
    static final int UI_SANDY = -2434874;
    static int themeColor = UI_SANDY;
    static long nyLast = 0;
    static final int[] ACCENT_SRC = {15395031, 14342342, 13816001, 15059832, 16657493, 16726876, 15802442, 16717668, 16332377, 14746947, 16711737, 16330069, 16460884, 16594013, 16658264, 16720962};
    static final Pattern LOTTIE_RGB = Pattern.compile("\\[\\s*(0?\\.\\d+|1(?:\\.0+)?|0)\\s*,\\s*(0?\\.\\d+|1(?:\\.0+)?|0)\\s*,\\s*(0?\\.\\d+|1(?:\\.0+)?|0)(\\s*,\\s*(?:0?\\.\\d+|1(?:\\.0+)?|0))?\\s*\\]");
    static final Set<String> lottieSeen = Collections.newSetFromMap(new ConcurrentHashMap());
    static volatile int ctCfg = -1;
    static long ctLast = 0;
    static final ThreadLocal<Long> pendingCmt = new ThreadLocal<>();
    static final String[] READ_BODIES = {"mark_conversation_read_body", "batch_mark_read_body", "mark_stranger_conversation_read_body", "mark_multi_stranger_conversation_read_body", "mark_stranger_all_conversation_read_body"};
    static volatile int readStripLog = 0;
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
    static volatile int sideDump = 0;
    static final ThreadLocal<Boolean> linkReentry = new ThreadLocal<>();
    static volatile int linkDump = 0;
    static final String[] OWN_HOSTS = {"tiktokv.com", "tiktok.com", "tiktokv.us", "tiktokv.eu", "tiktokw.us", "tiktokw.eu", "tiktokcdn.com", "tiktokcdn-us.com", "tiktokcdn-eu.com", "byteoversea.com", "ibytedtos.com", "ibyteimg.com", "bytedance.com", "byteintl.com", "snssdk.com", "musical.ly", "tiktokglobalshop.com", "tiktokshop.com", "capcut.com"};
    static final ThreadLocal<Long> seenAt = new ThreadLocal<>();
    static volatile int actDump = 0;
    static final ConcurrentHashMap<String, Long> activityUidEpoch = new ConcurrentHashMap<>();
    static final int EPOCH_SLOTS = 256;
    static final WeakReference[] epochKey = new WeakReference[EPOCH_SLOTS];
    static final long[] epochVal = new long[EPOCH_SLOTS];
    static int epochNext = 0;
    static final ThreadLocal<Long> activityAt = new ThreadLocal<>();
    static volatile int inboxDump = 0;
    static final ThreadLocal<Object[]> actPending = new ThreadLocal<>();
    static volatile int actLineDump = 0;
    static final ConcurrentHashMap<Class<?>, Method> CELL_DATA_GETTER = new ConcurrentHashMap<>();
    static final ConcurrentHashMap<String, Long> readUuidIndex = new ConcurrentHashMap<>();
    static volatile int cellDump = 0;
    static volatile int cellTreeDump = 0;
    static volatile int readDump = 0;
    static final ConcurrentHashMap<String, String> DELMSGS = new ConcurrentHashMap<>();
    static volatile boolean delLoaded = DEBUG;
    static volatile int delGen = -1;
    static volatile int delDump = 0;
    static volatile int mcKeyLog = 0;
    static volatile int lblDump = 0;
    static final WeakHashMap<View, Boolean> frosted = new WeakHashMap<>();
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
    static final WeakHashMap<View, Long> nativeDateViews = new WeakHashMap<>();
    static final Set<String> slotSeen = Collections.newSetFromMap(new ConcurrentHashMap());
    static final WeakHashMap<Object, String> inlineTick = new WeakHashMap<>();
    static final WeakHashMap<Object, String> inlineUuid = new WeakHashMap<>();
    static volatile int slotDump = 0;
    static volatile int plusLog = 0;
    static volatile int camLog = 0;
    static final FcLru fcState = new FcLru();
    static final WeakHashMap<Object, String> fcBound = new WeakHashMap<>();
    static final WeakHashMap<Object, String> fcPlayed = new WeakHashMap<>();
    static final ExecutorService FC_EXEC = Executors.newSingleThreadExecutor();
    static final AtomicInteger fcPending = new AtomicInteger();
    static volatile int fcLog = 0;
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
            long jBegin = TraceLoad.begin();
            try {
                try {
                    MadnessXEngine.loadStreaks();
                    MadnessXEngine.loadUsers();
                    MadnessXEngine.loadConvMeta();
                    strValueOf = MadnessXEngine.streakMaybeSend(this.captured_why);
                    MadnessXEngine.scheduleAlarm();
                } catch (Throwable th) {
                    TraceLoad.error("MadnessXEngine:447", th);
                    strValueOf = String.valueOf(th);
                }
                if (this.captured_attempt < 6 && (strValueOf.contains("send-manager") || strValueOf.contains("classloader") || strValueOf.contains("no streaks") || strValueOf.contains("чат не найден"))) {
                    MadnessXEngine.streakWakeTry(this.captured_why, this.captured_attempt + 1);
                }
            } finally {
                TraceLoad.end("MadnessXEngine.AnchorAlarm.run", jBegin);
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
            long jBegin = TraceLoad.begin();
            try {
                MadnessXEngine.tryHookCommunityTabs(this.captured_cl);
            } catch (Throwable th) {
                try {
                    TraceLoad.error("MadnessXEngine:8315", th);
                } finally {
                    TraceLoad.end("MadnessXEngine.NativeBottomNodeView.run", jBegin);
                }
            }
        }
    }

    static final class ActiveFormatterCapture<Z> extends XC_MethodHook<Map<List<Map<Z, List<Z>>>, Set<Map<Z, Z[]>>>> {
        final ClassLoader cl;

        ActiveFormatterCapture(ClassLoader classLoader) {
            this.cl = classLoader;
        }

        protected void afterHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) {
            long j;
            long jBegin = TraceLoad.begin();
            try {
                boolean zEquals = Boolean.TRUE.equals(RepostPeek.approxNow.get());
                RepostPeek.approxNow.remove();
                try {
                    Object result = methodHookParam.getResult();
                    if (result == null) {
                        MadnessXEngine.TLog("formatter output=null");
                        TraceLoad.end("MadnessXEngine.ActiveFormatterCapture.afterHookedMethod", jBegin);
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
                            long j2 = declaredField4.getLong(objResponseOf);
                            String strValueOf = String.valueOf(declaredField3.get(objResponseOf));
                            long j3 = (j2 <= 0 || j2 >= 100000000000L) ? j2 : 1000 * j2;
                            if (j2 <= 0 && String.valueOf(obj2).indexOf("ACTIVE_NOW") >= 0) {
                                RepostPeek.selfUids.add(strValueOf);
                            }
                            Long l = RepostPeek.written.get(strValueOf);
                            boolean z = (zEquals || (l != null && j2 > 0 && j2 == l.longValue())) ? true : MadnessXEngine.DEBUG;
                            if (j3 <= 0 || !MadnessXEngine.isStaticSingleton(result)) {
                                j = j3;
                            } else {
                                if (MadnessXEngine.actDump < 8) {
                                    MadnessXEngine.actDump++;
                                    MadnessXEngine.RLog("ACTIVITY skip shared default model");
                                }
                                j = 0;
                            }
                            if (j > 0) {
                                long j4 = z ? -j : j;
                                MadnessXEngine.putActivityEpoch(result, j4);
                                MadnessXEngine.activityUidEpoch.put(strValueOf, Long.valueOf(j4));
                                if (MadnessXEngine.actDump < 8) {
                                    MadnessXEngine.actDump++;
                                    MadnessXEngine.RLog("ACTIVITY epoch=" + j + (z ? " (approx from repost)" : "") + " type=" + obj2 + " text=" + obj);
                                }
                            }
                        }
                    } catch (Throwable th) {
                        TraceLoad.error("MadnessXEngine:3421", th);
                    }
                    MadnessXEngine.TLog("formatter output type=" + obj2 + " nativeText=" + obj + (zEquals ? " [~repost]" : ""));
                } catch (Throwable th2) {
                    TraceLoad.error("MadnessXEngine:3423", th2);
                    MadnessXEngine.TLog("formatter log error=" + th2.getClass().getSimpleName());
                }
                TraceLoad.end("MadnessXEngine.ActiveFormatterCapture.afterHookedMethod", jBegin);
            } catch (Throwable th3) {
                TraceLoad.end("MadnessXEngine.ActiveFormatterCapture.afterHookedMethod", jBegin);
                throw th3;
            }
        }

        protected void beforeHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) throws Throwable {
            String str;
            long jBegin = TraceLoad.begin();
            try {
                RepostPeek.approxNow.remove();
                try {
                    if (methodHookParam.args == null || methodHookParam.args.length == 0 || methodHookParam.args[0] == null) {
                        str = "MadnessXEngine.ActiveFormatterCapture.beforeHookedMethod";
                    } else {
                        Object objResponseOf = RepostPeek.responseOf(methodHookParam.args[0]);
                        if (objResponseOf != null) {
                            Field declaredField = objResponseOf.getClass().getDeclaredField("LIZ");
                            declaredField.setAccessible(true);
                            Field declaredField2 = objResponseOf.getClass().getDeclaredField("LIZIZ");
                            declaredField2.setAccessible(true);
                            Field declaredField3 = objResponseOf.getClass().getDeclaredField("LIZJ");
                            declaredField3.setAccessible(true);
                            MadnessXEngine.TLog("formatter input uid=" + declaredField.get(objResponseOf) + " lastActive=" + declaredField2.getLong(objResponseOf) + " lastInactive=" + declaredField3.getLong(objResponseOf));
                            try {
                                XposedHelpers.callStaticMethod(XposedHelpers.findClass("mod.MadnessTikTok", this.cl), "captureActiveResponse", new Object[]{String.valueOf(declaredField.get(objResponseOf)), Long.valueOf(declaredField2.getLong(objResponseOf)), Long.valueOf(declaredField3.getLong(objResponseOf))});
                            } catch (Throwable th) {
                                try {
                                    TraceLoad.error("MadnessXEngine:3376", th);
                                } catch (Throwable th2) {
                                    th = th2;
                                    try {
                                        TraceLoad.error("MadnessXEngine:3381", th);
                                        MadnessXEngine.TLog("formatter input error=" + th.getClass().getSimpleName() + ":" + th.getMessage());
                                    } catch (Throwable th3) {
                                        th = th3;
                                        TraceLoad.end("MadnessXEngine.ActiveFormatterCapture.beforeHookedMethod", jBegin);
                                        throw th;
                                    }
                                }
                            }
                            RepostPeek.noteReal(String.valueOf(declaredField.get(objResponseOf)), declaredField2.getLong(objResponseOf));
                            if (RepostPeek.patch(objResponseOf)) {
                                RepostPeek.approxNow.set(Boolean.TRUE);
                            }
                            TraceLoad.end("MadnessXEngine.ActiveFormatterCapture.beforeHookedMethod", jBegin);
                            return;
                        }
                        MadnessXEngine.TLog("formatter input: response=null");
                        str = "MadnessXEngine.ActiveFormatterCapture.beforeHookedMethod";
                    }
                    TraceLoad.end(str, jBegin);
                } catch (Throwable th4) {
                    th = th4;
                }
            } catch (Throwable th5) {
                th = th5;
            }
        }
    }

    static final class ActiveTitleBind<A, B extends A & Comparable<B>> extends XC_MethodHook {
        ActiveTitleBind() {
        }

        protected void beforeHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) {
            boolean z = MadnessXEngine.DEBUG;
            long jBegin = TraceLoad.begin();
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
                try {
                    TraceLoad.error("MadnessXEngine:5430", th);
                    MadnessXEngine.TLog("title bind error=" + th.getClass().getSimpleName() + ":" + th.getMessage());
                } finally {
                    TraceLoad.end("MadnessXEngine.ActiveTitleBind.beforeHookedMethod", jBegin);
                }
            }
        }
    }

    static final class ActiveUserCapture<Z> extends XC_MethodHook<Map<List<Map<Z, List<Z>>>, Set<Map<Z, Z[]>>>> {
        final ClassLoader cl;

        ActiveUserCapture(ClassLoader classLoader) {
            this.cl = classLoader;
        }

        protected void afterHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) {
            long jBegin = TraceLoad.begin();
            try {
                Object result = methodHookParam.getResult();
                if (result == null) {
                    TraceLoad.end("MadnessXEngine.ActiveUserCapture.afterHookedMethod", jBegin);
                    return;
                }
                XposedHelpers.callStaticMethod(XposedHelpers.findClass("mod.MadnessTikTok", this.cl), "setActivePeer", new Object[]{result});
            } catch (Throwable th) {
                try {
                    TraceLoad.error("MadnessXEngine:3703", th);
                } finally {
                    TraceLoad.end("MadnessXEngine.ActiveUserCapture.afterHookedMethod", jBegin);
                }
            }
        }
    }

    static final class ActivityLine extends XC_MethodHook<? extends ActivityLine> {
        ActivityLine() {
        }

        protected void beforeHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) {
            String str;
            long jBegin = TraceLoad.begin();
            try {
                if (MadnessXEngine.mtkClass != null && methodHookParam.args != null && methodHookParam.args.length >= 2) {
                    Long l = MadnessXEngine.activityAt.get();
                    if (l == null || l.longValue() == 0) {
                        str = "MadnessXEngine.ActivityLine.beforeHookedMethod";
                    } else {
                        Object objCallStaticMethod = XposedHelpers.callStaticMethod(MadnessXEngine.mtkClass, "decorateActivity", new Object[]{methodHookParam.args[0], methodHookParam.args[1], l});
                        if (objCallStaticMethod instanceof CharSequence) {
                            methodHookParam.args[0] = objCallStaticMethod;
                            if (MadnessXEngine.actDump < 8) {
                                MadnessXEngine.actDump++;
                                MadnessXEngine.RLog("ACTIVITY line -> " + objCallStaticMethod);
                            }
                        }
                    }
                    return;
                }
                str = "MadnessXEngine.ActivityLine.beforeHookedMethod";
                TraceLoad.end(str, jBegin);
            } catch (Throwable th) {
                try {
                    TraceLoad.error("MadnessXEngine:5671", th);
                    int i = MadnessXEngine.actDump;
                    MadnessXEngine.actDump = i + 1;
                    if (i < 8) {
                        MadnessXEngine.RLog("ACTIVITY error=" + th);
                    }
                } finally {
                    TraceLoad.end("MadnessXEngine.ActivityLine.beforeHookedMethod", jBegin);
                }
            }
        }
    }

    static final class AllowCommentPhotoDownload<Z> extends XC_MethodHook<Map<List<Map<Z, List<Z>>>, Set<Map<Z, Z[]>>>> {
        AllowCommentPhotoDownload() {
        }

        protected void afterHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) {
            long jBegin = TraceLoad.begin();
            try {
                if (MadnessXEngine.prefEq("sticker_dl", "1")) {
                    methodHookParam.setResult(Boolean.TRUE);
                }
            } finally {
                TraceLoad.end("MadnessXEngine.AllowCommentPhotoDownload.afterHookedMethod", jBegin);
            }
        }
    }

    static final class AlwaysFalseCheck<A, B extends A & Comparable<B>> extends XC_MethodHook {
        AlwaysFalseCheck() {
        }

        protected void beforeHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) {
            long jBegin = TraceLoad.begin();
            try {
                if (MadnessXEngine.blockChecksOn()) {
                    methodHookParam.setResult(Boolean.FALSE);
                }
            } finally {
                TraceLoad.end("MadnessXEngine.AlwaysFalseCheck.beforeHookedMethod", jBegin);
            }
        }
    }

    static final class AlwaysNullCheck<A, B extends A & Comparable<B>> extends XC_MethodHook {
        AlwaysNullCheck() {
        }

        protected void beforeHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) {
            long jBegin = TraceLoad.begin();
            try {
                if (MadnessXEngine.blockChecksOn()) {
                    methodHookParam.setResult((Object) null);
                }
            } finally {
                TraceLoad.end("MadnessXEngine.AlwaysNullCheck.beforeHookedMethod", jBegin);
            }
        }
    }

    static final class AnchorAlarm<A, B extends A & Comparable<B>> extends XC_MethodHook {
        AnchorAlarm() {
        }

        protected void afterHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) throws Throwable {
            long jBegin = TraceLoad.begin();
            try {
                if (methodHookParam.args != null && methodHookParam.args.length >= 2 && (methodHookParam.args[1] instanceof Intent)) {
                    if ("me.lazy.STREAK_FIRE".equals(((Intent) methodHookParam.args[1]).getAction())) {
                        MadnessXEngine.streakWake("alarm");
                    }
                    return;
                }
                TraceLoad.end("MadnessXEngine.AnchorAlarm.afterHookedMethod", jBegin);
            } catch (Throwable th) {
                try {
                    TraceLoad.error("MadnessXEngine:426", th);
                    MadnessXEngine.MDbg("alarm anchor failed: " + th);
                } finally {
                    TraceLoad.end("MadnessXEngine.AnchorAlarm.afterHookedMethod", jBegin);
                }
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
            long jBegin = TraceLoad.begin();
            try {
                MadnessXEngine.nativeToast(this.c, this.m);
            } finally {
                TraceLoad.end("MadnessXEngine.AndroidToast.run", jBegin);
            }
        }
    }

    static final class AnimActivity<T extends AnimActivity<T>> extends XC_MethodHook<AnimActivity<T>> {
        AnimActivity() {
        }

        protected void afterHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) {
            String str;
            long jBegin = TraceLoad.begin();
            try {
                if (MadnessXEngine.animTuneOn()) {
                    Object obj = methodHookParam.thisObject;
                    synchronized (MadnessXEngine.animDone) {
                        if (!MadnessXEngine.animDone.containsKey(obj)) {
                            MadnessXEngine.animDone.put(obj, Boolean.TRUE);
                            MadnessXEngine.postEnter(((Activity) obj).findViewById(R.id.content));
                            return;
                        }
                        str = "MadnessXEngine.AnimActivity.afterHookedMethod";
                    }
                } else {
                    str = "MadnessXEngine.AnimActivity.afterHookedMethod";
                }
                TraceLoad.end(str, jBegin);
            } catch (Throwable th) {
                try {
                    TraceLoad.error("MadnessXEngine:2853", th);
                } finally {
                    TraceLoad.end("MadnessXEngine.AnimActivity.afterHookedMethod", jBegin);
                }
            }
        }
    }

    static final class AnimDialog extends XC_MethodHook<? extends AnimDialog> {
        AnimDialog() {
        }

        protected void afterHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) {
            long jBegin = TraceLoad.begin();
            try {
                if (!MadnessXEngine.animTuneOn()) {
                    TraceLoad.end("MadnessXEngine.AnimDialog.afterHookedMethod", jBegin);
                    return;
                } else {
                    Window window = (Window) XposedHelpers.callMethod(methodHookParam.thisObject, "getWindow", new Object[0]);
                    if (window != null) {
                        MadnessXEngine.postEnter(window.getDecorView());
                    }
                }
            } catch (Throwable th) {
                try {
                    TraceLoad.error("MadnessXEngine:2866", th);
                } finally {
                    TraceLoad.end("MadnessXEngine.AnimDialog.afterHookedMethod", jBegin);
                }
            }
        }
    }

    static final class AnimFragment extends XC_MethodHook<AnimFragment[][][]> {
        AnimFragment() {
        }

        protected void afterHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) {
            String str;
            String str2;
            long jBegin = TraceLoad.begin();
            try {
                if (MadnessXEngine.animTuneOn()) {
                    Object obj = methodHookParam.thisObject;
                    synchronized (MadnessXEngine.animDone) {
                        if (!MadnessXEngine.animDone.containsKey(obj)) {
                            MadnessXEngine.animDone.put(obj, Boolean.TRUE);
                            try {
                                str2 = XposedHelpers.callMethod(obj, "getParentFragment", new Object[0]) != null ? "MadnessXEngine.AnimFragment.afterHookedMethod" : "MadnessXEngine.AnimFragment.afterHookedMethod";
                            } catch (Throwable th) {
                                TraceLoad.error("MadnessXEngine:2836", th);
                            }
                            Object objCallMethod = XposedHelpers.callMethod(obj, "getView", new Object[0]);
                            if (objCallMethod instanceof View) {
                                MadnessXEngine.postEnter((View) objCallMethod);
                            }
                            return;
                        }
                        str = "MadnessXEngine.AnimFragment.afterHookedMethod";
                    }
                    TraceLoad.end(str, jBegin);
                }
                str = str2;
                TraceLoad.end(str, jBegin);
            } catch (Throwable th2) {
                try {
                    TraceLoad.error("MadnessXEngine:2839", th2);
                } finally {
                    TraceLoad.end("MadnessXEngine.AnimFragment.afterHookedMethod", jBegin);
                }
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
            long jBegin = TraceLoad.begin();
            try {
                if (methodHookParam.thisObject == null) {
                    TraceLoad.end("MadnessXEngine.AutoScrollBtnGrab.afterHookedMethod", jBegin);
                    return;
                }
                XposedHelpers.setStaticObjectField(XposedHelpers.findClass("mod.MadnessTikTok", this.cl), "autoScrollBtn", methodHookParam.thisObject);
                if (!logged) {
                    logged = true;
                    MadnessXEngine.MDbg("MadnessXEngine: autoscroll button captured " + methodHookParam.thisObject.getClass().getSimpleName());
                }
            } catch (Throwable th) {
                try {
                    TraceLoad.error("MadnessXEngine:3295", th);
                } finally {
                    TraceLoad.end("MadnessXEngine.AutoScrollBtnGrab.afterHookedMethod", jBegin);
                }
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
            long jBegin = TraceLoad.begin();
            try {
                if (methodHookParam.thisObject == null) {
                    TraceLoad.end("MadnessXEngine.AutoScrollGrab.afterHookedMethod", jBegin);
                    return;
                }
                XposedHelpers.setStaticObjectField(XposedHelpers.findClass("mod.MadnessTikTok", this.cl), "autoScrollComp", methodHookParam.thisObject);
                if (!logged) {
                    logged = true;
                    MadnessXEngine.MDbg("MadnessXEngine: AutoScroll instance captured via " + methodHookParam.method.getName());
                }
            } catch (Throwable th) {
                try {
                    TraceLoad.error("MadnessXEngine:3329", th);
                    if (!logged) {
                        logged = true;
                        MadnessXEngine.MDbg("MadnessXEngine: AutoScroll capture FAILED " + th);
                    }
                } finally {
                    TraceLoad.end("MadnessXEngine.AutoScrollGrab.afterHookedMethod", jBegin);
                }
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
            long jBegin = TraceLoad.begin();
            try {
                if (methodHookParam.thisObject != null) {
                    XposedHelpers.setStaticObjectField(XposedHelpers.findClass("mod.MadnessTikTok", this.cl), "autoScrollSvc", methodHookParam.thisObject);
                    if (!logged) {
                        logged = true;
                        MadnessXEngine.MDbg("MadnessXEngine: AutoScroll SERVICE captured " + methodHookParam.thisObject.getClass().getName());
                    }
                }
            } catch (Throwable th) {
                try {
                    TraceLoad.error("MadnessXEngine:3314", th);
                } finally {
                    TraceLoad.end("MadnessXEngine.AutoScrollSvcGrab.beforeHookedMethod", jBegin);
                }
            }
        }
    }

    static final class BannerGate<A, B extends A & Comparable<B>> extends XC_MethodHook {
        BannerGate() {
        }

        protected void beforeHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) {
            long jBegin = TraceLoad.begin();
            try {
                if (MadnessXEngine.prefOnDefault("banner_unlock", true)) {
                    methodHookParam.setResult(Boolean.TRUE);
                }
            } finally {
                TraceLoad.end("MadnessXEngine.BannerGate.beforeHookedMethod", jBegin);
            }
        }
    }

    static final class BannerSnap extends XC_MethodHook<? extends BannerSnap> {
        BannerSnap() {
        }

        protected void afterHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) {
            long jBegin = TraceLoad.begin();
            try {
                Object result = methodHookParam.getResult();
                if (result != null && MadnessXEngine.prefOnDefault("banner_unlock", true)) {
                    for (Field field : result.getClass().getDeclaredFields()) {
                        if (field.getType() == Integer.TYPE && !Modifier.isStatic(field.getModifiers())) {
                            field.setAccessible(true);
                            if (field.getInt(result) != 1) {
                                field.setInt(result, 1);
                            } else {
                                continue;
                            }
                        }
                    }
                    return;
                }
                TraceLoad.end("MadnessXEngine.BannerSnap.afterHookedMethod", jBegin);
            } catch (Throwable th) {
                try {
                    TraceLoad.error("MadnessXEngine:7424", th);
                } finally {
                    TraceLoad.end("MadnessXEngine.BannerSnap.afterHookedMethod", jBegin);
                }
            }
        }
    }

    static final class BioLinkOpen extends XC_MethodHook<? extends BioLinkOpen> {
        BioLinkOpen() {
        }

        protected void beforeHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) {
            String str;
            long jBegin = TraceLoad.begin();
            try {
                if (MadnessXEngine.prefOnByDefault("direct_links") && methodHookParam.args != null && methodHookParam.args.length >= 2) {
                    String str2 = null;
                    Context contextAppCtx = null;
                    for (int i = 0; i < methodHookParam.args.length; i++) {
                        if (methodHookParam.args[i] instanceof Context) {
                            contextAppCtx = (Context) methodHookParam.args[i];
                        } else if (methodHookParam.args[i] instanceof String) {
                            str2 = (String) methodHookParam.args[i];
                        }
                    }
                    if (MadnessXEngine.linkDump < 25) {
                        MadnessXEngine.linkDump++;
                        MadnessXEngine.RLog("BIO link url=" + str2);
                    }
                    String strUnwrapSafeLink = MadnessXEngine.unwrapSafeLink(str2);
                    if (strUnwrapSafeLink == null) {
                        str = "MadnessXEngine.BioLinkOpen.beforeHookedMethod";
                    } else {
                        if (contextAppCtx == null) {
                            contextAppCtx = MadnessXEngine.appCtx();
                        }
                        if (MadnessXEngine.openDirect(contextAppCtx, strUnwrapSafeLink)) {
                            methodHookParam.setResult((Object) null);
                        }
                    }
                    return;
                }
                str = "MadnessXEngine.BioLinkOpen.beforeHookedMethod";
                TraceLoad.end(str, jBegin);
            } catch (Throwable th) {
                try {
                    TraceLoad.error("MadnessXEngine:5309", th);
                    int i2 = MadnessXEngine.linkDump;
                    MadnessXEngine.linkDump = i2 + 1;
                    if (i2 < 25) {
                        MadnessXEngine.RLog("BIO error=" + th);
                    }
                } finally {
                    TraceLoad.end("MadnessXEngine.BioLinkOpen.beforeHookedMethod", jBegin);
                }
            }
        }
    }

    static final class BmpDiag<A, B extends A & Comparable<B>> extends XC_MethodHook {
        BmpDiag() {
        }

        protected void beforeHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) {
            String str;
            long jBegin = TraceLoad.begin();
            try {
                if (MadnessXEngine.bmpLog < 12) {
                    if (((methodHookParam.args == null || methodHookParam.args.length <= 2) ? null : methodHookParam.args[2]) instanceof FileOutputStream) {
                        MadnessXEngine.bmpLog++;
                        StringBuilder sb = new StringBuilder("MadnessXEngine BMP compress->file:");
                        StackTraceElement[] stackTrace = Thread.currentThread().getStackTrace();
                        for (int i = 3; i < Math.min(stackTrace.length, 24); i++) {
                            sb.append("\n    ").append(stackTrace[i]);
                        }
                        MadnessXEngine.MDbg(sb.toString());
                    } else {
                        str = "MadnessXEngine.BmpDiag.beforeHookedMethod";
                    }
                    return;
                }
                str = "MadnessXEngine.BmpDiag.beforeHookedMethod";
                TraceLoad.end(str, jBegin);
            } catch (Throwable th) {
                try {
                    TraceLoad.error("MadnessXEngine:4637", th);
                } finally {
                    TraceLoad.end("MadnessXEngine.BmpDiag.beforeHookedMethod", jBegin);
                }
            }
        }
    }

    static final class CameraShow<Z> extends XC_MethodHook<Map<List<Map<Z, List<Z>>>, Set<Map<Z, Z[]>>>> {
        CameraShow() {
        }

        protected void afterHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) {
            String str;
            long jBegin = TraceLoad.begin();
            try {
                try {
                    Field declaredField = methodHookParam.thisObject.getClass().getDeclaredField("camera_message_display_status");
                    declaredField.setAccessible(true);
                    Object obj = declaredField.get(methodHookParam.thisObject);
                    String strName = obj == null ? "" : ((Enum) obj).name();
                    if ("FEATURE_STATUS_HIDE".equals(strName) || "FEATURE_STATUS_DISABLED".equals(strName)) {
                        declaredField.set(methodHookParam.thisObject, XposedHelpers.getStaticObjectField(declaredField.getType(), "FEATURE_STATUS_SHOW"));
                    }
                } catch (Throwable th) {
                    try {
                        TraceLoad.error("MadnessXEngine:7354", th);
                    } finally {
                        TraceLoad.end("MadnessXEngine.CameraShow.afterHookedMethod", jBegin);
                    }
                }
            } catch (Throwable th2) {
                TraceLoad.error("MadnessXEngine:7345", th2);
            }
            Field declaredField2 = methodHookParam.thisObject.getClass().getDeclaredField("camera_status");
            declaredField2.setAccessible(true);
            Object obj2 = declaredField2.get(methodHookParam.thisObject);
            if (obj2 != null) {
                String strName2 = ((Enum) obj2).name();
                if ("FEATURE_STATUS_HIDE".equals(strName2) || "FEATURE_STATUS_DISABLED".equals(strName2)) {
                    declaredField2.set(methodHookParam.thisObject, XposedHelpers.getStaticObjectField(declaredField2.getType(), "FEATURE_STATUS_SHOW"));
                } else {
                    str = "MadnessXEngine.CameraShow.afterHookedMethod";
                }
                return;
            }
            str = "MadnessXEngine.CameraShow.afterHookedMethod";
            TraceLoad.end(str, jBegin);
        }
    }

    static final class CameraVmUnhide<Z> extends XC_MethodHook<Map<List<Map<Z, List<Z>>>, Set<Map<Z, Z[]>>>> {
        CameraVmUnhide() {
        }

        protected void beforeHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) {
            long jBegin = TraceLoad.begin();
            try {
                for (Field field : methodHookParam.thisObject.getClass().getDeclaredFields()) {
                    if (field.getType() == Boolean.TYPE && !Modifier.isStatic(field.getModifiers())) {
                        field.setAccessible(true);
                        field.setBoolean(methodHookParam.thisObject, MadnessXEngine.DEBUG);
                    }
                }
            } catch (Throwable th) {
                try {
                    TraceLoad.error("MadnessXEngine:7366", th);
                } finally {
                    TraceLoad.end("MadnessXEngine.CameraVmUnhide.beforeHookedMethod", jBegin);
                }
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
            String str;
            long jBegin = TraceLoad.begin();
            try {
                if (MadnessXEngine.uidSet || (result = methodHookParam.getResult()) == null) {
                    String str2 = "MadnessXEngine.CaptureUid.afterHookedMethod";
                    str = str2;
                } else {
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
                                try {
                                    Object objCallMethod3 = XposedHelpers.callMethod(objCallMethod, "getSecUid", new Object[0]);
                                    if (objCallMethod3 != null) {
                                        MadnessXEngine.curSecUid = objCallMethod3.toString();
                                    }
                                } catch (Throwable th) {
                                    TraceLoad.error("MadnessXEngine:2425", th);
                                }
                            }
                        } catch (Throwable th2) {
                            TraceLoad.error("MadnessXEngine:2426", th2);
                        }
                        MadnessXEngine.MDbg("MadnessXEngine: captured current uid " + string + " nick=" + MadnessXEngine.curNick);
                        return;
                    }
                    str = "MadnessXEngine.CaptureUid.afterHookedMethod";
                }
                TraceLoad.end(str, jBegin);
            } catch (Throwable th3) {
                try {
                    TraceLoad.error("MadnessXEngine:2428", th3);
                } finally {
                    TraceLoad.end("MadnessXEngine.CaptureUid.afterHookedMethod", jBegin);
                }
            }
        }
    }

    static final class CarrierRegion<T extends CarrierRegion<T>> extends XC_MethodHook<CarrierRegion<T>> {
        CarrierRegion() {
        }

        protected void beforeHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) {
            long jBegin = TraceLoad.begin();
            try {
                String strRegionPref = MadnessXEngine.regionPref("sim_op", "722310");
                methodHookParam.setResult((strRegionPref == null || strRegionPref.length() < 3) ? "722" : strRegionPref.substring(0, 3));
            } catch (Throwable th) {
                try {
                    TraceLoad.error("MadnessXEngine:3810", th);
                } finally {
                    TraceLoad.end("MadnessXEngine.CarrierRegion.beforeHookedMethod", jBegin);
                }
            }
        }
    }

    static final class CatchUp<Z> extends Object<Map<List<Map<Z, List<Z>>>, Set<Map<Z, Z[]>>>> implements Runnable {
        CatchUp() {
        }

        @Override
        public void run() {
            long jBegin = TraceLoad.begin();
            try {
                MadnessXEngine.streakMaybeSend("startup");
            } catch (Throwable th) {
                try {
                    TraceLoad.error("MadnessXEngine:490", th);
                } finally {
                    TraceLoad.end("MadnessXEngine.CatchUp.run", jBegin);
                }
            }
        }
    }

    static final class CleanPhotoDetailCompress extends XC_MethodHook<? extends CleanPhotoDetailCompress> {
        CleanPhotoDetailCompress() {
        }

        protected void beforeHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) {
            String str;
            String str2;
            boolean z;
            Throwable th;
            String str3;
            InputStream inputStreamOpenInputStream;
            String str4;
            boolean z2 = MadnessXEngine.DEBUG;
            long jBegin = TraceLoad.begin();
            try {
                if (!MadnessXEngine.prefEq("sticker_dl", "1") || methodHookParam.args == null || methodHookParam.args.length < 3 || !(methodHookParam.args[2] instanceof OutputStream)) {
                    str = "MadnessXEngine.CleanPhotoDetailCompress.beforeHookedMethod";
                    str2 = str;
                } else {
                    InputStream inputStream = null;
                    Activity activity = MadnessXEngine.photoDetailActivity == null ? null : MadnessXEngine.photoDetailActivity.get();
                    if (activity == null) {
                        str2 = "MadnessXEngine.CleanPhotoDetailCompress.beforeHookedMethod";
                    } else {
                        StackTraceElement[] stackTrace = Thread.currentThread().getStackTrace();
                        int length = stackTrace.length;
                        int i = 0;
                        while (true) {
                            if (i >= length) {
                                z = MadnessXEngine.DEBUG;
                                break;
                            }
                            String className = stackTrace[i].getClassName();
                            if ("X.0DVG".equals(className) || "X.0H1J".equals(className)) {
                                z = true;
                                break;
                            }
                            i++;
                        }
                        if (z) {
                            try {
                                Serializable serializableExtra = activity.getIntent().getSerializableExtra("disp_crop_image_uri");
                                if (serializableExtra instanceof String) {
                                    String str5 = (String) serializableExtra;
                                    if (str5.length() != 0) {
                                        Uri uri = Uri.parse(str5);
                                        String scheme = uri.getScheme();
                                        if ("content".equalsIgnoreCase(scheme) || "android.resource".equalsIgnoreCase(scheme)) {
                                            inputStreamOpenInputStream = activity.getContentResolver().openInputStream(uri);
                                        } else if ("file".equalsIgnoreCase(scheme)) {
                                            inputStreamOpenInputStream = new FileInputStream(new File(uri.getPath()));
                                        } else {
                                            inputStreamOpenInputStream = ("http".equalsIgnoreCase(scheme) || "https".equalsIgnoreCase(scheme)) ? new URL(str5).openStream() : new FileInputStream(new File(str5));
                                        }
                                        inputStream = inputStreamOpenInputStream;
                                        if (inputStream == null) {
                                            if (inputStream != null) {
                                                str = "MadnessXEngine.CleanPhotoDetailCompress.beforeHookedMethod";
                                                try {
                                                    inputStream.close();
                                                } catch (Throwable th2) {
                                                    TraceLoad.error("MadnessXEngine:8115", th2);
                                                }
                                            } else {
                                                str = "MadnessXEngine.CleanPhotoDetailCompress.beforeHookedMethod";
                                            }
                                            str2 = str;
                                        } else {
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
                                            if (inputStream != null) {
                                                try {
                                                    inputStream.close();
                                                } catch (Throwable th3) {
                                                    th = th3;
                                                    str3 = "MadnessXEngine:8115";
                                                    TraceLoad.error(str3, th);
                                                }
                                            }
                                        }
                                        TraceLoad.end("MadnessXEngine.CleanPhotoDetailCompress.beforeHookedMethod", jBegin);
                                        throw th;
                                    }
                                    str4 = "MadnessXEngine.CleanPhotoDetailCompress.beforeHookedMethod";
                                    TraceLoad.end("MadnessXEngine.CleanPhotoDetailCompress.beforeHookedMethod", jBegin);
                                    return;
                                }
                                str4 = "MadnessXEngine.CleanPhotoDetailCompress.beforeHookedMethod";
                                str2 = str4;
                            } catch (Throwable th4) {
                                try {
                                    TraceLoad.error("MadnessXEngine:8114", th4);
                                    MadnessXEngine.MDbg("MadnessXEngine: clean PhotoDetail source copy failed " + th4);
                                    if (inputStream != null) {
                                        try {
                                            inputStream.close();
                                        } catch (Throwable th5) {
                                            th = th5;
                                            str3 = "MadnessXEngine:8115";
                                            TraceLoad.error(str3, th);
                                        }
                                    }
                                } catch (Throwable th6) {
                                    if (inputStream == null) {
                                        throw th6;
                                    }
                                    try {
                                        inputStream.close();
                                        throw th6;
                                    } catch (Throwable th7) {
                                        TraceLoad.error("MadnessXEngine:8115", th7);
                                        throw th6;
                                    }
                                }
                            }
                        } else {
                            str2 = "MadnessXEngine.CleanPhotoDetailCompress.beforeHookedMethod";
                        }
                    }
                }
                TraceLoad.end(str2, jBegin);
            } catch (Throwable th8) {
                TraceLoad.end("MadnessXEngine.CleanPhotoDetailCompress.beforeHookedMethod", jBegin);
                throw th8;
            }
        }
    }

    static final class CleanTranscode<A, B extends A & Comparable<B>> extends XC_MethodHook {
        CleanTranscode() {
        }

        protected void afterHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) {
            long jBegin = TraceLoad.begin();
            try {
                Object result = methodHookParam.getResult();
                if ((result instanceof Integer) && ((Integer) result).intValue() == 3) {
                    methodHookParam.setResult(1);
                }
            } catch (Throwable th) {
                try {
                    TraceLoad.error("MadnessXEngine:4593", th);
                } finally {
                    TraceLoad.end("MadnessXEngine.CleanTranscode.afterHookedMethod", jBegin);
                }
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
            long jBegin = TraceLoad.begin();
            try {
                if (Build.VERSION.SDK_INT >= 31) {
                    this.v.setRenderEffect(null);
                }
            } catch (Throwable th) {
                try {
                    TraceLoad.error("MadnessXEngine:2822", th);
                } finally {
                    TraceLoad.end("MadnessXEngine.ClearBlur.run", jBegin);
                }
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
                    TraceLoad.error("MadnessXEngine:8380", th);
                    return null;
                }
            } catch (Throwable th2) {
                TraceLoad.error("MadnessXEngine:8378", th2);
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
            long jBegin = TraceLoad.begin();
            try {
                MadnessXEngine.loadNy();
                if (methodHookParam.args != null && methodHookParam.args.length != 0) {
                    if ((methodHookParam.args[0] instanceof Integer) && (iThemed = MadnessXEngine.themed((intValue = ((Integer) methodHookParam.args[0]).intValue()))) != intValue) {
                        methodHookParam.args[0] = Integer.valueOf(iThemed);
                    }
                    return;
                }
                TraceLoad.end("MadnessXEngine.ColorArgRemap.beforeHookedMethod", jBegin);
            } catch (Throwable th) {
                try {
                    TraceLoad.error("MadnessXEngine:3979", th);
                } finally {
                    TraceLoad.end("MadnessXEngine.ColorArgRemap.beforeHookedMethod", jBegin);
                }
            }
        }
    }

    static final class ColorRemap extends XC_MethodHook<ColorRemap[][][]> {
        ColorRemap() {
        }

        protected void afterHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) {
            int intValue;
            int iThemed;
            long jBegin = TraceLoad.begin();
            try {
                MadnessXEngine.loadNy();
                Object result = methodHookParam.getResult();
                if ((result instanceof Integer) && (iThemed = MadnessXEngine.themed((intValue = ((Integer) result).intValue()))) != intValue) {
                    methodHookParam.setResult(Integer.valueOf(iThemed));
                }
            } catch (Throwable th) {
                try {
                    TraceLoad.error("MadnessXEngine:3959", th);
                } finally {
                    TraceLoad.end("MadnessXEngine.ColorRemap.afterHookedMethod", jBegin);
                }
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
            long jBegin = TraceLoad.begin();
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
                            break;
                        }
                        parent = view.getParent();
                    }
                    return;
                }
                TraceLoad.end("MadnessXEngine.CommentBlurApply.run", jBegin);
            } catch (Throwable th) {
                try {
                    TraceLoad.error("MadnessXEngine:6286", th);
                } finally {
                    TraceLoad.end("MadnessXEngine.CommentBlurApply.run", jBegin);
                }
            }
        }
    }

    static final class CommentBlurClear extends XC_MethodHook<? extends CommentBlurClear> {
        CommentBlurClear() {
        }

        protected void afterHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) {
            long jBegin = TraceLoad.begin();
            try {
                Object obj = methodHookParam.thisObject;
                if (!MadnessXEngine.isCommentContainer(obj)) {
                    TraceLoad.end("MadnessXEngine.CommentBlurClear.afterHookedMethod", jBegin);
                    return;
                }
                MadnessXEngine.cmtOpen = MadnessXEngine.DEBUG;
                synchronized (MadnessXEngine.cmtBlur) {
                    MadnessXEngine.cmtBlur.remove(obj);
                }
            } catch (Throwable th) {
                try {
                    TraceLoad.error("MadnessXEngine:6322", th);
                } finally {
                    TraceLoad.end("MadnessXEngine.CommentBlurClear.afterHookedMethod", jBegin);
                }
            }
        }
    }

    static final class CommentBlurRes<A, B extends A & Comparable<B>> extends XC_MethodHook {
        CommentBlurRes() {
        }

        protected void afterHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) {
            String str;
            String str2;
            long jBegin = TraceLoad.begin();
            try {
                if (Build.VERSION.SDK_INT < 31 || !MadnessXEngine.prefEq("iface_blur", "1")) {
                    str = "MadnessXEngine.CommentBlurRes.afterHookedMethod";
                } else {
                    Object obj = methodHookParam.thisObject;
                    if (MadnessXEngine.isCommentContainer(obj)) {
                        MadnessXEngine.cmtOpen = true;
                        Object objCallMethod = XposedHelpers.callMethod(obj, "getView", new Object[0]);
                        if (objCallMethod instanceof View) {
                            View view = (View) objCallMethod;
                            view.post(new CommentBlurApply(obj, view));
                            view.postDelayed(new CommentBlurApply(obj, view), 250L);
                            view.postDelayed(new CommentBlurApply(obj, view), 550L);
                        } else {
                            str2 = "MadnessXEngine.CommentBlurRes.afterHookedMethod";
                        }
                        return;
                    }
                    str2 = "MadnessXEngine.CommentBlurRes.afterHookedMethod";
                    str = str2;
                }
                TraceLoad.end(str, jBegin);
            } catch (Throwable th) {
                try {
                    TraceLoad.error("MadnessXEngine:6258", th);
                } finally {
                    TraceLoad.end("MadnessXEngine.CommentBlurRes.afterHookedMethod", jBegin);
                }
            }
        }
    }

    static final class CommentRepostGate extends XC_MethodHook<CommentRepostGate[][][]> {
        CommentRepostGate() {
        }

        protected void beforeHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) {
            long jBegin = TraceLoad.begin();
            try {
                if (MadnessXEngine.mtkClass != null && Boolean.TRUE.equals(XposedHelpers.getStaticObjectField(MadnessXEngine.mtkClass, "PLUS"))) {
                    if (MadnessXEngine.prefOnByDefault("comment_repost")) {
                        methodHookParam.setResult(Boolean.TRUE);
                    }
                    return;
                }
                TraceLoad.end("MadnessXEngine.CommentRepostGate.beforeHookedMethod", jBegin);
            } catch (Throwable th) {
                try {
                    TraceLoad.error("MadnessXEngine:7285", th);
                    MadnessXEngine.MDbg("MadnessXEngine: comment repost option failed " + th);
                } finally {
                    TraceLoad.end("MadnessXEngine.CommentRepostGate.beforeHookedMethod", jBegin);
                }
            }
        }
    }

    static final class CommentTextRewrite<A, B extends A & Comparable<B>> extends XC_MethodHook {
        CommentTextRewrite() {
        }

        protected void beforeHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) {
            String str;
            long jBegin = TraceLoad.begin();
            try {
                Long l = MadnessXEngine.pendingCmt.get();
                if (l != null) {
                    if (methodHookParam.args != null && methodHookParam.args.length != 0 && (methodHookParam.args[0] instanceof CharSequence)) {
                        if (MadnessXEngine.cmtTimeish((CharSequence) methodHookParam.args[0])) {
                            MadnessXEngine.pendingCmt.remove();
                            methodHookParam.args[0] = MadnessXEngine.fmtCommentTime(l.longValue() * 1000);
                        } else {
                            str = "MadnessXEngine.CommentTextRewrite.beforeHookedMethod";
                        }
                        return;
                    }
                    str = "MadnessXEngine.CommentTextRewrite.beforeHookedMethod";
                    TraceLoad.end(str, jBegin);
                }
                str = "MadnessXEngine.CommentTextRewrite.beforeHookedMethod";
                TraceLoad.end(str, jBegin);
            } catch (Throwable th) {
                try {
                    TraceLoad.error("MadnessXEngine:4082", th);
                } finally {
                    TraceLoad.end("MadnessXEngine.CommentTextRewrite.beforeHookedMethod", jBegin);
                }
            }
        }
    }

    static final class CommentTimeCapture<A, B extends A & Comparable<B>> extends XC_MethodHook {
        CommentTimeCapture() {
        }

        protected void afterHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) {
            long jBegin = TraceLoad.begin();
            try {
                MadnessXEngine.loadCt();
                if (!MadnessXEngine.ctOn) {
                    TraceLoad.end("MadnessXEngine.CommentTimeCapture.afterHookedMethod", jBegin);
                    return;
                }
                Object result = methodHookParam.getResult();
                if (result instanceof Number) {
                    long jLongValue = ((Number) result).longValue();
                    if (jLongValue > 1000000000) {
                        MadnessXEngine.pendingCmt.set(Long.valueOf(jLongValue));
                    }
                }
            } catch (Throwable th) {
                try {
                    TraceLoad.error("MadnessXEngine:4063", th);
                } finally {
                    TraceLoad.end("MadnessXEngine.CommentTimeCapture.afterHookedMethod", jBegin);
                }
            }
        }
    }

    static final class ConvStoreGrab<Z> extends XC_MethodHook<Map<List<Map<Z, List<Z>>>, Set<Map<Z, Z[]>>>> {
        ConvStoreGrab() {
        }

        protected void afterHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) {
            long jBegin = TraceLoad.begin();
            try {
                MadnessXEngine.CONV_STORE = methodHookParam.thisObject;
                MadnessXEngine.SLog("CONV_STORE grabbed");
            } catch (Throwable th) {
                try {
                    TraceLoad.error("MadnessXEngine:2521", th);
                } finally {
                    TraceLoad.end("MadnessXEngine.ConvStoreGrab.afterHookedMethod", jBegin);
                }
            }
        }
    }

    static final class CrashLog<T extends CrashLog<T>> extends Object<CrashLog<T>> implements Thread.UncaughtExceptionHandler {
        final File out;
        final Thread.UncaughtExceptionHandler prev;

        CrashLog(Thread.UncaughtExceptionHandler uncaughtExceptionHandler, File file) {
            this.prev = uncaughtExceptionHandler;
            this.out = file;
        }

        static void install(Application application) {
            Thread.UncaughtExceptionHandler defaultUncaughtExceptionHandler = Thread.getDefaultUncaughtExceptionHandler();
            if (defaultUncaughtExceptionHandler instanceof CrashLog) {
                return;
            }
            File externalFilesDir = application.getExternalFilesDir(null);
            if (externalFilesDir == null) {
                externalFilesDir = application.getFilesDir();
            }
            Thread.setDefaultUncaughtExceptionHandler(new CrashLog(defaultUncaughtExceptionHandler, new File(externalFilesDir, "madness_crash.txt")));
            MadnessXEngine.MDbg("MadnessXEngine: crash log -> " + new File(externalFilesDir, "madness_crash.txt"));
        }

        @Override
        public void uncaughtException(Thread thread, Throwable th) {
            try {
                if (this.out.length() > 400000) {
                    this.out.delete();
                }
                FileWriter fileWriter = new FileWriter(this.out, true);
                fileWriter.write("==== " + new Date() + " thread=" + thread.getName() + " pid=" + Process.myPid() + "\n");
                fileWriter.write(Log.getStackTraceString(th));
                fileWriter.write("\n");
                fileWriter.close();
                Log.e("MadnessXDiagnostic", "FATAL in " + thread.getName(), th);
            } catch (Throwable th2) {
                TraceLoad.error("MadnessXEngine:3745", th2);
            }
            Thread.UncaughtExceptionHandler uncaughtExceptionHandler = this.prev;
            if (uncaughtExceptionHandler != null) {
                uncaughtExceptionHandler.uncaughtException(thread, th);
            }
        }
    }

    static final class CredLazy extends XC_MethodHook<CredLazy[][][]> {
        CredLazy() {
        }

        protected void afterHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) {
            long jBegin = TraceLoad.begin();
            try {
                ClassLoader classLoader = methodHookParam.thisObject.getClass().getClassLoader();
                MadnessXEngine.armLobby(classLoader);
                MadnessXEngine.armOneTap(classLoader);
            } catch (Throwable th) {
                try {
                    TraceLoad.error("MadnessXEngine:4800", th);
                } finally {
                    TraceLoad.end("MadnessXEngine.CredLazy.afterHookedMethod", jBegin);
                }
            }
        }
    }

    static final class CslArgRemap extends XC_MethodHook<? extends CslArgRemap> {
        CslArgRemap() {
        }

        protected void beforeHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) {
            long jBegin = TraceLoad.begin();
            try {
                MadnessXEngine.loadNy();
                if (methodHookParam.args != null && methodHookParam.args.length != 0) {
                    if (methodHookParam.args[0] instanceof ColorStateList) {
                        methodHookParam.args[0] = MadnessXEngine.themedCsl((ColorStateList) methodHookParam.args[0]);
                    }
                    return;
                }
                TraceLoad.end("MadnessXEngine.CslArgRemap.beforeHookedMethod", jBegin);
            } catch (Throwable th) {
                try {
                    TraceLoad.error("MadnessXEngine:3989", th);
                } finally {
                    TraceLoad.end("MadnessXEngine.CslArgRemap.beforeHookedMethod", jBegin);
                }
            }
        }
    }

    static final class CslRemap<Z> extends XC_MethodHook<Map<List<Map<Z, List<Z>>>, Set<Map<Z, Z[]>>>> {
        CslRemap() {
        }

        protected void afterHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) {
            ColorStateList colorStateListThemedCsl;
            long jBegin = TraceLoad.begin();
            try {
                MadnessXEngine.loadNy();
                Object result = methodHookParam.getResult();
                if ((result instanceof ColorStateList) && (colorStateListThemedCsl = MadnessXEngine.themedCsl((ColorStateList) result)) != result) {
                    methodHookParam.setResult(colorStateListThemedCsl);
                }
            } catch (Throwable th) {
                try {
                    TraceLoad.error("MadnessXEngine:3969", th);
                } finally {
                    TraceLoad.end("MadnessXEngine.CslRemap.afterHookedMethod", jBegin);
                }
            }
        }
    }

    static final class DateRewriter extends XC_MethodHook<? extends DateRewriter> {
        final ClassLoader cl;

        DateRewriter(ClassLoader classLoader) {
            this.cl = classLoader;
        }

        protected void beforeHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) {
            String str;
            String str2;
            long jBegin = TraceLoad.begin();
            try {
                if (methodHookParam.args == null || methodHookParam.args.length == 0 || !(methodHookParam.args[0] instanceof CharSequence)) {
                    str = "MadnessXEngine.DateRewriter.beforeHookedMethod";
                    str2 = str;
                } else {
                    String strTrim = methodHookParam.args[0].toString().trim();
                    if (MadnessXEngine.DATEPAT.matcher(strTrim).matches()) {
                        if (methodHookParam.thisObject instanceof View) {
                            View view = (View) methodHookParam.thisObject;
                            if (MadnessXEngine.inChatOrStory(view)) {
                                str2 = "MadnessXEngine.DateRewriter.beforeHookedMethod";
                            } else {
                                try {
                                    if (!"1".equals(view.getContext().getSharedPreferences("ttmod", 0).getString("pub_date", "0"))) {
                                        str = "MadnessXEngine.DateRewriter.beforeHookedMethod";
                                    }
                                } catch (Throwable th) {
                                    TraceLoad.error("MadnessXEngine:6794", th);
                                }
                            }
                        }
                        long jCreateTimeMs = createTimeMs();
                        if (jCreateTimeMs <= 0) {
                            str2 = "MadnessXEngine.DateRewriter.beforeHookedMethod";
                        } else {
                            methodHookParam.args[0] = (strTrim.startsWith("·") ? "· " : "") + fmtDate(jCreateTimeMs);
                            if (methodHookParam.thisObject instanceof View) {
                                ((View) methodHookParam.thisObject).post(new MakeVisible((View) methodHookParam.thisObject));
                            }
                        }
                        return;
                    }
                    str = "MadnessXEngine.DateRewriter.beforeHookedMethod";
                    str2 = str;
                }
                TraceLoad.end(str2, jBegin);
            } catch (Throwable th2) {
                try {
                    TraceLoad.error("MadnessXEngine:6802", th2);
                } finally {
                    TraceLoad.end("MadnessXEngine.DateRewriter.beforeHookedMethod", jBegin);
                }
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
                TraceLoad.error("MadnessXEngine:6813", th);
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
            long jBegin = TraceLoad.begin();
            try {
                StringBuilder sbAppend = new StringBuilder().append(this.tag).append(".").append(methodHookParam.method.getName()).append("/");
                if (methodHookParam.args != null) {
                    length = methodHookParam.args.length;
                }
                String string = sbAppend.append(length).toString();
                if (MadnessXEngine.diagLogged.size() < 150 && MadnessXEngine.diagLogged.add(string)) {
                    MadnessXEngine.MDbg("MadnessXEngine DIAG " + string);
                }
            } catch (Throwable th) {
                try {
                    TraceLoad.error("MadnessXEngine:2879", th);
                } finally {
                    TraceLoad.end("MadnessXEngine.DiagHook.beforeHookedMethod", jBegin);
                }
            }
        }
    }

    static final class DirectLink<Z> extends XC_MethodHook<Map<List<Map<Z, List<Z>>>, Set<Map<Z, Z[]>>>> {
        DirectLink() {
        }

        protected void beforeHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) {
            String str;
            long jBegin = TraceLoad.begin();
            try {
                if (!Boolean.TRUE.equals(MadnessXEngine.linkReentry.get())) {
                    if (!MadnessXEngine.prefOnByDefault("direct_links")) {
                        str = "MadnessXEngine.DirectLink.beforeHookedMethod";
                    } else if (methodHookParam.args == null || methodHookParam.args.length == 0 || !(methodHookParam.args[0] instanceof Intent)) {
                        str = "MadnessXEngine.DirectLink.beforeHookedMethod";
                    } else {
                        Intent intent = (Intent) methodHookParam.args[0];
                        if (MadnessXEngine.isInAppBrowser(intent)) {
                            String strWebUrlOf = MadnessXEngine.webUrlOf(intent);
                            if (strWebUrlOf == null) {
                                str = "MadnessXEngine.DirectLink.beforeHookedMethod";
                            } else {
                                if (MadnessXEngine.openDirect(methodHookParam.thisObject instanceof Context ? (Context) methodHookParam.thisObject : MadnessXEngine.appCtx(), strWebUrlOf)) {
                                    methodHookParam.setResult((Object) null);
                                }
                            }
                            return;
                        }
                        str = "MadnessXEngine.DirectLink.beforeHookedMethod";
                    }
                    TraceLoad.end(str, jBegin);
                }
                str = "MadnessXEngine.DirectLink.beforeHookedMethod";
                TraceLoad.end(str, jBegin);
            } catch (Throwable th) {
                try {
                    TraceLoad.error("MadnessXEngine:5384", th);
                } finally {
                    TraceLoad.end("MadnessXEngine.DirectLink.beforeHookedMethod", jBegin);
                }
            }
        }
    }

    static final class DirectRoute extends XC_MethodHook<DirectRoute[][][]> {
        DirectRoute() {
        }

        protected void beforeHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) {
            String str;
            long jBegin = TraceLoad.begin();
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
                    if (strRouteWebUrl == null) {
                        str = "MadnessXEngine.DirectRoute.beforeHookedMethod";
                    } else if (MadnessXEngine.openDirect((Context) objectField2, strRouteWebUrl)) {
                        methodHookParam.setResult((Object) null);
                    }
                    return;
                }
                str = "MadnessXEngine.DirectRoute.beforeHookedMethod";
                TraceLoad.end(str, jBegin);
            } catch (Throwable th) {
                try {
                    TraceLoad.error("MadnessXEngine:5365", th);
                    int i = MadnessXEngine.linkDump;
                    MadnessXEngine.linkDump = 1 + i;
                    if (i < 25) {
                        MadnessXEngine.RLog("ROUTE error=" + th);
                    }
                } finally {
                    TraceLoad.end("MadnessXEngine.DirectRoute.beforeHookedMethod", jBegin);
                }
            }
        }
    }

    static final class DislikeAction<A, B extends A & Comparable<B>> implements Runnable {
        final Object aweme;
        final ClassLoader cl;
        final String ef;

        DislikeAction(ClassLoader classLoader, Object obj, String str) {
            this.cl = classLoader;
            this.aweme = obj;
            this.ef = str;
        }

        @Override
        public void run() {
            long jBegin = TraceLoad.begin();
            try {
                try {
                    new Thread(new DislikeRequest(this.cl, this.aweme, this.ef), "mds-dislike").start();
                    XposedHelpers.callMethod(XposedHelpers.newInstance(XposedHelpers.findClass("X.0kUl", this.cl), new Object[]{this.ef, "FUNCTION_FROM_NOT_INTERESTED", "not_interested", this.aweme}), "post", new Object[0]);
                    MadnessXEngine.RLog("DISLIKE posted delete event enterFrom=" + this.ef);
                } catch (Throwable th) {
                    TraceLoad.error("MadnessXEngine:7887", th);
                    MadnessXEngine.RLog("DISLIKE event error=" + th);
                }
                try {
                    MadnessXEngine.nativeToast((Context) XposedHelpers.callStaticMethod(Class.forName("android.app.ActivityThread"), "currentApplication", new Object[0]), MadnessXEngine.L("Будем показывать меньше таких видео", "We'll show fewer videos like this", "Показуватимемо менше таких відео"));
                } catch (Throwable th2) {
                    TraceLoad.error("MadnessXEngine:7889", th2);
                }
                TraceLoad.end("MadnessXEngine.DislikeAction.run", jBegin);
            } catch (Throwable th3) {
                TraceLoad.end("MadnessXEngine.DislikeAction.run", jBegin);
                throw th3;
            }
        }
    }

    static final class DislikeBind<T extends DislikeBind<T>> extends XC_MethodHook<DislikeBind<T>> {
        DislikeBind() {
        }

        protected void afterHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) {
            String str;
            long jBegin = TraceLoad.begin();
            try {
                Object obj = methodHookParam.args[0];
                if (obj == null) {
                    TraceLoad.end("MadnessXEngine.DislikeBind.afterHookedMethod", jBegin);
                    return;
                }
                Object objCallMethod = XposedHelpers.callMethod(obj, "getAweme", new Object[0]);
                try {
                    str = (String) XposedHelpers.getObjectField(obj, "mEventType");
                } catch (Throwable th) {
                    TraceLoad.error("MadnessXEngine:7798", th);
                    str = null;
                }
                synchronized (MadnessXEngine.assemDislikeBtn) {
                    MadnessXEngine.diggBound.put(methodHookParam.thisObject, new Object[]{objCallMethod, str});
                }
                MadnessXEngine.refreshDislike(methodHookParam.thisObject);
            } catch (Throwable th2) {
                try {
                    TraceLoad.error("MadnessXEngine:7801", th2);
                } finally {
                    TraceLoad.end("MadnessXEngine.DislikeBind.afterHookedMethod", jBegin);
                }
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
                    if (imageViewFirstImageView == null) {
                        imageViewFirstImageView = view instanceof ImageView ? (ImageView) view : null;
                    }
                    try {
                        view.performHapticFeedback(1);
                    } catch (Throwable th) {
                        TraceLoad.error("MadnessXEngine:7843", th);
                    }
                    DislikeAction dislikeAction = new DislikeAction(view.getContext().getClassLoader(), obj, str);
                    if (imageViewFirstImageView == null) {
                        dislikeAction.run();
                        return;
                    }
                    imageViewFirstImageView.setSelected(true);
                    try {
                        imageViewFirstImageView.setColorFilter(new PorterDuffColorFilter(-119723, PorterDuff.Mode.SRC_IN));
                    } catch (Throwable th2) {
                        TraceLoad.error("MadnessXEngine:7847", th2);
                    }
                    imageViewFirstImageView.animate().cancel();
                    imageViewFirstImageView.setScaleX(1.0f);
                    imageViewFirstImageView.setScaleY(1.0f);
                    imageViewFirstImageView.setRotation(0.0f);
                    imageViewFirstImageView.animate().scaleX(0.5f).scaleY(0.5f).setDuration(110L).setInterpolator(new AccelerateInterpolator()).withEndAction(new DlSpringBack(imageViewFirstImageView, dislikeAction)).start();
                    return;
                }
                MadnessXEngine.RLog("DISLIKE click: no bound video");
            } catch (Throwable th3) {
                TraceLoad.error("MadnessXEngine:7856", th3);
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
            long jBegin = TraceLoad.begin();
            try {
                if (!MadnessXEngine.prefEq("dislike_btn", "1")) {
                    TraceLoad.end("MadnessXEngine.DislikeGate.beforeHookedMethod", jBegin);
                    return;
                }
                try {
                    for (Field field : Class.forName("X.0cdu", true, this.cl).getDeclaredFields()) {
                        if (Modifier.isStatic(field.getModifiers()) && field.getType() == Boolean.TYPE) {
                            field.setAccessible(true);
                            if (!field.getBoolean(null)) {
                                field.setBoolean(null, true);
                                MadnessXEngine.RLog("DISLIKE right-area flag forced on");
                                break;
                            }
                            break;
                        }
                    }
                } catch (Throwable th) {
                    TraceLoad.error("MadnessXEngine:7933", th);
                    MadnessXEngine.RLog("DISLIKE gate error=" + th);
                }
                TraceLoad.end("MadnessXEngine.DislikeGate.beforeHookedMethod", jBegin);
            } catch (Throwable th2) {
                TraceLoad.end("MadnessXEngine.DislikeGate.beforeHookedMethod", jBegin);
                throw th2;
            }
        }
    }

    static final class DislikeIconMount extends XC_MethodHook<DislikeIconMount[][][]> {
        DislikeIconMount() {
        }

        protected void afterHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) {
            String str;
            Object objCallMethod;
            long jBegin = TraceLoad.begin();
            try {
                if (!MadnessXEngine.prefEq("dislike_btn", "1") || MadnessXEngine.mtkClass == null) {
                    str = "MadnessXEngine.DislikeIconMount.afterHookedMethod";
                } else {
                    try {
                        objCallMethod = XposedHelpers.callMethod(methodHookParam.thisObject, "getContentView", new Object[0]);
                    } catch (Throwable th) {
                        try {
                            TraceLoad.error("MadnessXEngine:7946", th);
                            objCallMethod = null;
                        } catch (Throwable th2) {
                            TraceLoad.error("MadnessXEngine:7961", th2);
                            MadnessXEngine.RLog("DISLIKE icon error=" + th2);
                        }
                    }
                    if (!(objCallMethod instanceof View) && methodHookParam.args != null && methodHookParam.args.length > 0) {
                        objCallMethod = methodHookParam.args[0];
                    }
                    ImageView imageViewFirstImageView = MadnessXEngine.firstImageView((View) objCallMethod);
                    if (imageViewFirstImageView != null) {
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
                        TraceLoad.end("MadnessXEngine.DislikeIconMount.afterHookedMethod", jBegin);
                        return;
                    }
                    str = "MadnessXEngine.DislikeIconMount.afterHookedMethod";
                }
                TraceLoad.end(str, jBegin);
            } catch (Throwable th3) {
                TraceLoad.end("MadnessXEngine.DislikeIconMount.afterHookedMethod", jBegin);
                throw th3;
            }
        }
    }

    static final class DislikeIconSwap extends XC_MethodHook<? extends DislikeIconSwap> {
        DislikeIconSwap() {
        }

        protected void beforeHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) {
            boolean zContains;
            String str;
            long jBegin = TraceLoad.begin();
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
                        } else {
                            str = "MadnessXEngine.DislikeIconSwap.beforeHookedMethod";
                        }
                        return;
                    }
                }
                str = "MadnessXEngine.DislikeIconSwap.beforeHookedMethod";
                TraceLoad.end(str, jBegin);
            } catch (Throwable th) {
                try {
                    TraceLoad.error("MadnessXEngine:7983", th);
                } finally {
                    TraceLoad.end("MadnessXEngine.DislikeIconSwap.beforeHookedMethod", jBegin);
                }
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

            throw new UnsupportedOperationException("Method not decompiled: me.lazy.MadnessXEngine.DislikeInsert.run():void");
        }
    }

    static final class DislikeMount<A, B extends A & Comparable<B>> extends XC_MethodHook {
        DislikeMount() {
        }

        protected void afterHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) {
            String str;
            Object objCallMethod;
            long jBegin = TraceLoad.begin();
            try {
                Object objCallMethod2 = null;
                if (MadnessXEngine.mtkClass != null && MadnessXEngine.prefEq("color_deep", "1")) {
                    try {
                        objCallMethod = XposedHelpers.callMethod(methodHookParam.thisObject, "getContentView", new Object[0]);
                    } catch (Throwable th) {
                        try {
                            TraceLoad.error("MadnessXEngine:7651", th);
                            objCallMethod = null;
                        } catch (Throwable th2) {
                            TraceLoad.error("MadnessXEngine:7654", th2);
                        }
                    }
                    if (!(objCallMethod instanceof View) && methodHookParam.args != null && methodHookParam.args.length > 0) {
                        objCallMethod = methodHookParam.args[0];
                    }
                    if (objCallMethod instanceof View) {
                        XposedHelpers.callStaticMethod(MadnessXEngine.mtkClass, "applyDeepColor", new Object[]{objCallMethod});
                    }
                }
                if (!MadnessXEngine.prefEq("dislike_btn", "1") || MadnessXEngine.mtkClass == null) {
                    str = "MadnessXEngine.DislikeMount.afterHookedMethod";
                } else {
                    try {
                        objCallMethod2 = XposedHelpers.callMethod(methodHookParam.thisObject, "getContentView", new Object[0]);
                    } catch (Throwable th3) {
                        try {
                            TraceLoad.error("MadnessXEngine:7657", th3);
                        } catch (Throwable th4) {
                            TraceLoad.error("MadnessXEngine:7662", th4);
                            MadnessXEngine.RLog("DISLIKE mount error=" + th4);
                        }
                    }
                    if (!(objCallMethod2 instanceof View) && methodHookParam.args != null && methodHookParam.args.length > 0) {
                        objCallMethod2 = methodHookParam.args[0];
                    }
                    if (objCallMethod2 instanceof View) {
                        View view = (View) objCallMethod2;
                        view.post(new DislikeInsert(methodHookParam.thisObject, view));
                        TraceLoad.end("MadnessXEngine.DislikeMount.afterHookedMethod", jBegin);
                        return;
                    }
                    str = "MadnessXEngine.DislikeMount.afterHookedMethod";
                }
                TraceLoad.end(str, jBegin);
            } catch (Throwable th5) {
                TraceLoad.end("MadnessXEngine.DislikeMount.afterHookedMethod", jBegin);
                throw th5;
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
            long jBegin = TraceLoad.begin();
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
                } else {
                    Method methodMethodBySig = MadnessXEngine.methodBySig(clsFindClass2, String.class, Integer.TYPE, clsFindClass3, String.class);
                    if (methodMethodBySig != null) {
                        MadnessXEngine.RLog("DISLIKE request sent scene=" + MadnessXEngine.dislikeScene(this.ef) + " -> " + methodMethodBySig.invoke(objInvoke, Integer.valueOf(MadnessXEngine.dislikeScene(this.ef)), this.aweme, ""));
                        return;
                    }
                    MadnessXEngine.RLog("DISLIKE no (int,Aweme,String) request method");
                }
                TraceLoad.end("MadnessX.DislikeRequest.run", jBegin);
            } catch (Throwable th) {
                try {
                    TraceLoad.error("MadnessXEngine:7913", th);
                    MadnessXEngine.RLog("DISLIKE request error=" + th);
                } finally {
                    TraceLoad.end("MadnessXEngine.DislikeRequest.run", jBegin);
                }
            }
        }
    }

    static final class DislikeSync<Z> extends Object<Map<List<Map<Z, List<Z>>>, Set<Map<Z, Z[]>>>> implements View.OnLayoutChangeListener {
        final WeakReference<View> boxRef;
        final WeakReference<ImageView> ivRef;
        final View like;
        final View slot;
        final int sz;

        DislikeSync(View view, ImageView imageView, View view2, View view3, int i) {
            this.boxRef = new WeakReference<>(view);
            this.ivRef = new WeakReference<>(imageView);
            this.slot = view2;
            this.like = view3;
            this.sz = i;
        }

        @Override
        public void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
            String str;
            byte b;
            char c;
            char c2;
            char c3;
            String str2;
            boolean z = MadnessXEngine.DEBUG;
            long jBegin = TraceLoad.begin();
            try {
                View view2 = this.boxRef.get();
                ImageView imageView = this.ivRef.get();
                if (view2 == null || imageView == null || view2.getParent() == null) {
                    str = "MadnessXEngine.DislikeSync.onLayoutChange";
                    this.slot.removeOnLayoutChangeListener(this);
                    str2 = "眠㓭橣찥昻傻姮㊥玥㻚⾓၂퐹层擯\ue5cc喳\ue45f\ue063讓\u2437ￕ䖮傦ﴍ閕⦙\uf0d5樰䏹阐ꪢ篒Ț\uddaf";
                    c3 = 37536;
                    c2 = 41204;
                    c = 61353;
                    b = -1799888381;
                } else {
                    int width = this.slot.getWidth();
                    if (width <= 0 || this.like.getWidth() <= 0) {
                        str = "MadnessXEngine.DislikeSync.onLayoutChange";
                        str2 = "㘠\uf5ec篲狱\uf09b뿄偐ݟ\ueb7e朗ꅟ潬郓ᗝ䨲⋺몖醄⦷\ue945쐱斩\uf040ཨ㙟疀朜蘵溩윹졓伜믡觊氃";
                        c3 = 37504;
                        c2 = 41204;
                        c = 59305;
                        b = -1799888381;
                    } else {
                        View view3 = this.like;
                        int left = 0;
                        for (int i9 = 0; i9 < 12 && view3 != null && view3 != this.slot; i9++) {
                            left += view3.getLeft();
                            view3 = view3.getParent() instanceof View ? (View) view3.getParent() : null;
                        }
                        if (view3 == this.slot) {
                            int iMax = Math.max(0, Math.min(width - this.sz, (left + (this.like.getWidth() / 2)) - (this.sz / 2)));
                            ViewGroup.LayoutParams layoutParams = view2.getLayoutParams();
                            FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) imageView.getLayoutParams();
                            if (layoutParams != null && layoutParams.width != width) {
                                layoutParams.width = width;
                                z = true;
                            }
                            if (layoutParams2.leftMargin != iMax) {
                                layoutParams2.leftMargin = iMax;
                                imageView.setLayoutParams(layoutParams2);
                            }
                            if (z) {
                                view2.post(new ReLayout(view2));
                            }
                            return;
                        }
                        str = "MadnessXEngine.DislikeSync.onLayoutChange";
                        str2 = "弄듕肏頀ⱺ\ue17e\uf67bᰘ\u07fc뚼꾽⭀놁귝噜ꖅ䅙\uf05c\uf05b꩞\uf0e2彨㮓ꦤ蒃ᛯ뷑\uf445ᙡ弦痊กⶦ멍摦";
                        c3 = 37728;
                        c2 = 41204;
                        c = 40873;
                        b = 347595266;
                    }
                }
                TraceLoad.end(str, jBegin);
            } catch (Throwable th) {
                try {
                    TraceLoad.error("MadnessXEngine:7781", th);
                } finally {
                    TraceLoad.end("MadnessXEngine.DislikeSync.onLayoutChange", jBegin);
                }
            }
        }
    }

    static final class DlDiag<T extends DlDiag<T>> extends XC_MethodHook<DlDiag<T>> {
        DlDiag() {
        }

        protected void beforeHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) {
            Object objectField;
            long jBegin = TraceLoad.begin();
            try {
                if (MadnessXEngine.dlLog < 10 && methodHookParam.args != null && methodHookParam.args.length > 0) {
                    MadnessXEngine.dlLog++;
                    try {
                        objectField = XposedHelpers.getObjectField(methodHookParam.args[0], "mUri");
                    } catch (Throwable th) {
                        TraceLoad.error("MadnessXEngine:3908", th);
                        objectField = null;
                    }
                    MadnessXEngine.MDbg("MadnessXEngine DLREQ uri=" + objectField);
                }
            } catch (Throwable th2) {
                try {
                    TraceLoad.error("MadnessXEngine:3909", th2);
                } finally {
                    TraceLoad.end("MadnessXEngine.DlDiag.beforeHookedMethod", jBegin);
                }
            }
        }
    }

    static final class DlSpringBack implements Runnable {
        final Runnable after;
        final ImageView iv;

        DlSpringBack(ImageView imageView, Runnable runnable) {
            this.iv = imageView;
            this.after = runnable;
        }

        @Override
        public void run() {
            long jBegin = TraceLoad.begin();
            try {
                ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.iv, "rotation", 0.0f, -20.0f, 16.0f, -11.0f, 7.0f, -3.0f, 0.0f);
                objectAnimatorOfFloat.setDuration(360L);
                objectAnimatorOfFloat.start();
                this.iv.animate().scaleX(1.0f).scaleY(1.0f).setDuration(340L).setInterpolator(new OvershootInterpolator(5.0f)).withEndAction(this.after).start();
            } catch (Throwable th) {
                try {
                    TraceLoad.error("MadnessXEngine:7870", th);
                    Runnable runnable = this.after;
                    if (runnable != null) {
                        runnable.run();
                    }
                } finally {
                    TraceLoad.end("MadnessXEngine.DlSpringBack.run", jBegin);
                }
            }
        }
    }

    static final class DlUrlClean<Z> extends XC_MethodHook<Map<List<Map<Z, List<Z>>>, Set<Map<Z, Z[]>>>> {
        DlUrlClean() {
        }

        protected void beforeHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) {
            String strPickForDownload;
            boolean z = true;
            long jBegin = TraceLoad.begin();
            try {
                if (methodHookParam.args == null) {
                    TraceLoad.end("MadnessXEngine.DlUrlClean.beforeHookedMethod", jBegin);
                    return;
                }
                for (int i = 0; i < methodHookParam.args.length; i++) {
                    if (methodHookParam.args[i] instanceof String) {
                        String str = (String) methodHookParam.args[i];
                        if (str == null || !str.startsWith("http")) {
                            break;
                            break;
                        }
                        if (!str.contains("/video/") && !str.contains("mime_type=video")) {
                            z = MadnessXEngine.DEBUG;
                        }
                        if (!z || MadnessXEngine.dlMode() != 2 || Looper.myLooper() == Looper.getMainLooper() || (strPickForDownload = MadnessXEngine.pickForDownload()) == null || !strPickForDownload.startsWith("http")) {
                            if (MadnessXEngine.photoWm(str) || ((!MadnessXEngine.wmUrl(str) && !z) || MadnessXEngine.lastCleanUrl == null || !MadnessXEngine.lastCleanUrl.startsWith("http") || MadnessXEngine.lastCleanUrl.equals(str))) {
                                break;
                                break;
                                break;
                                break;
                                break;
                            }
                            methodHookParam.args[i] = MadnessXEngine.lastCleanUrl;
                            break;
                        }
                        methodHookParam.args[i] = strPickForDownload;
                        MadnessXEngine.lastCleanUrl = strPickForDownload;
                        break;
                    }
                }
            } catch (Throwable th) {
                try {
                    TraceLoad.error("MadnessXEngine:4580", th);
                } finally {
                    TraceLoad.end("MadnessXEngine.DlUrlClean.beforeHookedMethod", jBegin);
                }
            }
        }
    }

    static final class DlgDiag extends XC_MethodHook<? extends DlgDiag> {
        DlgDiag() {
        }

        protected void afterHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) {
            long jBegin = TraceLoad.begin();
            try {
                Dialog dialog = (Dialog) methodHookParam.thisObject;
                View decorView = dialog.getWindow() != null ? dialog.getWindow().getDecorView() : null;
                if (decorView != null) {
                    decorView.postDelayed(new DlgDump(decorView), 900L);
                    decorView.postDelayed(new DlgDump(decorView), 2600L);
                }
            } catch (Throwable th) {
                try {
                    TraceLoad.error("MadnessXEngine:4673", th);
                } finally {
                    TraceLoad.end("MadnessXEngine.DlgDiag.afterHookedMethod", jBegin);
                }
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
            long jBegin = TraceLoad.begin();
            try {
                if (MadnessXEngine.sheetHasAction(this.decor) && MadnessXEngine.dlgLog < 6) {
                    MadnessXEngine.dlgLog++;
                    MadnessXEngine.MDbg("===== DIALOG SHEET (window) =====");
                    MadnessXEngine.dumpV(this.decor, 0, new int[]{220});
                    return;
                }
                TraceLoad.end("MadnessXEngine.DlgDump.run", jBegin);
            } catch (Throwable th) {
                try {
                    TraceLoad.error("MadnessXEngine:4687", th);
                } finally {
                    TraceLoad.end("MadnessXEngine.DlgDump.run", jBegin);
                }
            }
        }
    }

    static final class EnsureBoot<T extends EnsureBoot<T>> extends XC_MethodHook<EnsureBoot<T>> {
        final ClassLoader cl;

        EnsureBoot(ClassLoader classLoader) {
            this.cl = classLoader;
        }

        protected void afterHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) {
            long jBegin = TraceLoad.begin();
            try {
                try {
                    XposedHelpers.callStaticMethod(XposedHelpers.findClass("mod.MadnessTikTok", this.cl), "ensureUI", new Object[0]);
                    MadnessXEngine.MDbg("MadnessXEngine: ensureUI() bootstrapped");
                } catch (Throwable th) {
                    TraceLoad.error("MadnessXEngine:3717", th);
                    MadnessXEngine.MDbg("MadnessXEngine: ensureUI boot failed " + th);
                }
                try {
                    MadnessXEngine.registerDeferredHooks(this.cl);
                } catch (Throwable th2) {
                    TraceLoad.error("MadnessXEngine:3718", th2);
                    MadnessXEngine.MDbg("MadnessXEngine: deferred hooks failed " + th2);
                }
                try {
                    MadnessXEngine.retryCommunityTabs(this.cl);
                } catch (Throwable th3) {
                    TraceLoad.error("MadnessXEngine:3719", th3);
                    MadnessXEngine.MDbg("MadnessXEngine: community retry failed " + th3);
                }
                try {
                    MadnessXEngine.schedulerBootstrap();
                } catch (Throwable th4) {
                    TraceLoad.error("MadnessXEngine:3720", th4);
                }
                TraceLoad.end("MadnessXEngine.EnsureBoot.afterHookedMethod", jBegin);
            } catch (Throwable th5) {
                TraceLoad.end("MadnessXEngine.EnsureBoot.afterHookedMethod", jBegin);
                throw th5;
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
            String str;
            long jBegin = TraceLoad.begin();
            try {
                try {
                    if (!this.v.isShown() || this.v.getWidth() <= 0 || this.v.getHeight() <= 0 || MadnessXEngine.fullWindowRoot(this.v)) {
                        str = "MadnessXEngine.EnterRun.run";
                        TraceLoad.end(str, jBegin);
                    } else {
                        MadnessXEngine.playEnter(this.v);
                        TraceLoad.end("MadnessXEngine.EnterRun.run", jBegin);
                    }
                } catch (Throwable th) {
                    TraceLoad.error("MadnessXEngine:2779", th);
                    str = "MadnessXEngine.EnterRun.run";
                }
            } catch (Throwable th2) {
                TraceLoad.end("MadnessXEngine.EnterRun.run", jBegin);
                throw th2;
            }
        }
    }

    static final class FcAlert<Z> extends Object<Map<List<Map<Z, List<Z>>>, Set<Map<Z, Z[]>>>> implements Runnable {
        final String aid;
        final Object assem;
        final int tries;

        FcAlert(Object obj, String str, int i) {
            this.assem = obj;
            this.aid = str;
            this.tries = i;
        }

        @Override
        public void run() {
            String str;
            ColorFilter colorFilter;
            String str2;
            long jBegin = TraceLoad.begin();
            try {
                synchronized (MadnessXEngine.fcState) {
                    if (!this.aid.equals(MadnessXEngine.fcBound.get(this.assem)) || this.aid.equals(MadnessXEngine.fcPlayed.get(this.assem))) {
                        str = "MadnessXEngine.FcAlert.run";
                    } else {
                        if (MadnessXEngine.prefEq("friend_cmt", "1")) {
                            Object objCallMethod = XposedHelpers.callMethod(this.assem, "getContentView", new Object[0]);
                            if (objCallMethod instanceof View) {
                                View view = (View) objCallMethod;
                                Rect rect = new Rect();
                                if ((view.isShown() && view.getGlobalVisibleRect(rect) && rect.width() > 0 && rect.height() > 0 && view.hasWindowFocus()) ? true : MadnessXEngine.DEBUG) {
                                    ImageView imageViewFirstImageView = MadnessXEngine.firstImageView(view);
                                    if (imageViewFirstImageView == null) {
                                        str = "MadnessXEngine.FcAlert.run";
                                    } else {
                                        synchronized (MadnessXEngine.fcState) {
                                            MadnessXEngine.fcPlayed.put(this.assem, this.aid);
                                        }
                                        try {
                                            colorFilter = imageViewFirstImageView.getColorFilter();
                                        } catch (Throwable th) {
                                            TraceLoad.error("MadnessXEngine:7601", th);
                                            colorFilter = null;
                                        }
                                        ColorFilter colorFilter2 = colorFilter;
                                        imageViewFirstImageView.setColorFilter(new PorterDuffColorFilter(-119723, PorterDuff.Mode.SRC_IN));
                                        try {
                                            imageViewFirstImageView.performHapticFeedback(3);
                                        } catch (Throwable th2) {
                                            TraceLoad.error("MadnessXEngine:7603", th2);
                                        }
                                        imageViewFirstImageView.animate().cancel();
                                        imageViewFirstImageView.setRotation(0.0f);
                                        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(imageViewFirstImageView, "rotation", 0.0f, -18.0f, 16.0f, -14.0f, 12.0f, -9.0f, 7.0f, -4.0f, 0.0f);
                                        objectAnimatorOfFloat.setDuration(720L);
                                        objectAnimatorOfFloat.start();
                                        imageViewFirstImageView.animate().scaleX(1.18f).scaleY(1.18f).setDuration(180L).setInterpolator(new DecelerateInterpolator()).withEndAction(new FcRelease(imageViewFirstImageView)).start();
                                        imageViewFirstImageView.postDelayed(new FcUntint(imageViewFirstImageView, colorFilter2), 1500L);
                                        MadnessXEngine.MDbg("FRIENDCMT alert " + this.aid);
                                    }
                                    return;
                                }
                                int i = this.tries;
                                if (i < 80) {
                                    str2 = "MadnessXEngine.FcAlert.run";
                                    view.postDelayed(new FcAlert(this.assem, this.aid, i + 1), 300L);
                                } else {
                                    str2 = "MadnessXEngine.FcAlert.run";
                                }
                            } else {
                                str = "MadnessXEngine.FcAlert.run";
                            }
                        } else {
                            str2 = "MadnessXEngine.FcAlert.run";
                        }
                        str = str2;
                    }
                }
                TraceLoad.end(str, jBegin);
            } catch (Throwable th3) {
                try {
                    TraceLoad.error("MadnessXEngine:7611", th3);
                } finally {
                    TraceLoad.end("MadnessXEngine.FcAlert.run", jBegin);
                }
            }
        }
    }

    static final class FcBind<T extends FcBind<T>> extends XC_MethodHook<FcBind<T>> {
        FcBind() {
        }

        protected void afterHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) {
            String str;
            String str2;
            Integer num;
            String str3;
            String str4;
            long jBegin = TraceLoad.begin();
            try {
                if (methodHookParam.args == null || methodHookParam.args.length != 1 || methodHookParam.args[0] == null) {
                    str = "MadnessXEngine.FcBind.afterHookedMethod";
                } else {
                    Object obj = methodHookParam.args[0];
                    if (!obj.getClass().getName().endsWith("VideoItemParams")) {
                        str4 = "MadnessXEngine.FcBind.afterHookedMethod";
                    } else if (MadnessXEngine.prefEq("friend_cmt", "1")) {
                        Object objCallMethod = XposedHelpers.callMethod(obj, "getAweme", new Object[0]);
                        if (objCallMethod == null) {
                            str4 = "MadnessXEngine.FcBind.afterHookedMethod";
                        } else {
                            try {
                                str2 = (String) XposedHelpers.callMethod(objCallMethod, "getAid", new Object[0]);
                            } catch (Throwable th) {
                                TraceLoad.error("MadnessXEngine:7483", th);
                                str2 = null;
                            }
                            String str5 = str2;
                            if (str5 == null || str5.length() == 0) {
                                str = "MadnessXEngine.FcBind.afterHookedMethod";
                            } else {
                                Object obj2 = methodHookParam.thisObject;
                                synchronized (MadnessXEngine.fcState) {
                                    if (!str5.equals(MadnessXEngine.fcBound.put(obj2, str5))) {
                                        MadnessXEngine.fcPlayed.remove(obj2);
                                    }
                                }
                                try {
                                    if (XposedHelpers.callMethod(objCallMethod, "getAwemeRawAd", new Object[0]) != null) {
                                        str3 = "MadnessXEngine.FcBind.afterHookedMethod";
                                    } else {
                                        long jLongValue = -1;
                                        try {
                                            Object objCallMethod2 = XposedHelpers.callMethod(objCallMethod, "getStatistics", new Object[0]);
                                            if (objCallMethod2 != null) {
                                                jLongValue = ((Number) XposedHelpers.callMethod(objCallMethod2, "getCommentCount", new Object[0])).longValue();
                                            }
                                        } catch (Throwable th2) {
                                            TraceLoad.error("MadnessXEngine:7488", th2);
                                        }
                                        if (jLongValue != 0) {
                                            synchronized (MadnessXEngine.fcState) {
                                                num = (Integer) MadnessXEngine.fcState.get(str5);
                                            }
                                            if (num == null) {
                                                if (!MadnessXEngine.fcMafDone) {
                                                    MadnessXEngine.fcMafDone = true;
                                                    try {
                                                        MadnessXEngine.harvestMAF();
                                                    } catch (Throwable th3) {
                                                        TraceLoad.error("MadnessXEngine:7492", th3);
                                                    }
                                                }
                                                if (!MadnessXEngine.anyFriendKnown()) {
                                                    str3 = "MadnessXEngine.FcBind.afterHookedMethod";
                                                } else if (MadnessXEngine.fcPending.get() < 4 && MadnessXEngine.fcInit(objCallMethod.getClass().getClassLoader())) {
                                                    synchronized (MadnessXEngine.fcState) {
                                                        MadnessXEngine.fcState.put(str5, 0);
                                                    }
                                                    MadnessXEngine.fcPending.incrementAndGet();
                                                    MadnessXEngine.FC_EXEC.execute(new FcFetch(str5, objCallMethod));
                                                } else {
                                                    str3 = "MadnessXEngine.FcBind.afterHookedMethod";
                                                }
                                            } else if (num.intValue() == 2) {
                                                MadnessXEngine.fcAlertSoon(obj2, str5);
                                            }
                                            return;
                                        }
                                        str3 = "MadnessXEngine.FcBind.afterHookedMethod";
                                    }
                                } catch (Throwable th4) {
                                    TraceLoad.error("MadnessXEngine:7487", th4);
                                }
                                str = str3;
                            }
                        }
                    } else {
                        str4 = "MadnessXEngine.FcBind.afterHookedMethod";
                        str = str4;
                    }
                    str = str4;
                }
                TraceLoad.end(str, jBegin);
            } catch (Throwable th5) {
                try {
                    TraceLoad.error("MadnessXEngine:7502", th5);
                } finally {
                    TraceLoad.end("MadnessXEngine.FcBind.afterHookedMethod", jBegin);
                }
            }
        }
    }

    static final class FcConsumer implements InvocationHandler {
        final String aid;
        boolean done;
        final boolean next;

        FcConsumer(String str, boolean z) {
            this.aid = str;
            this.next = z;
        }

        @Override
        public Object invoke(Object obj, Method method, Object[] objArr) {
            List list;
            String strValueOf;
            int i;
            String str;
            boolean z = MadnessXEngine.DEBUG;
            boolean z2 = true;
            String name = method.getName();
            if ("hashCode".equals(name)) {
                return Integer.valueOf(System.identityHashCode(obj));
            }
            if ("equals".equals(name)) {
                if (objArr != null && objArr.length == 1 && objArr[0] == obj) {
                    z = true;
                }
                return Boolean.valueOf(z);
            }
            if ("toString".equals(name)) {
                return "MadnessFriendCmt";
            }
            try {
                if (this.done) {
                    return null;
                }
                this.done = true;
                if (!this.next) {
                    int i2 = MadnessXEngine.fcLog;
                    MadnessXEngine.fcLog = i2 + 1;
                    if (i2 < 5) {
                        MadnessXEngine.MDbg("FRIENDCMT onError " + this.aid + " " + ((objArr == null || objArr.length <= 0) ? null : objArr[0]));
                    }
                    MadnessXEngine.fcFinish(this.aid, MadnessXEngine.DEBUG, null);
                    return null;
                }
                try {
                    Object objCallMethod = XposedHelpers.callMethod((objArr == null || objArr.length <= 0) ? null : objArr[0], "getItems", new Object[0]);
                    list = objCallMethod instanceof List ? (List) objCallMethod : null;
                } catch (Throwable th) {
                    TraceLoad.error("MadnessXEngine:7542", th);
                }
                if (list != null) {
                    Iterator it = list.iterator();
                    i = 0;
                    while (true) {
                        if (!it.hasNext()) {
                            strValueOf = null;
                            break;
                        }
                        Object next = it.next();
                        if (next != null) {
                            i++;
                            try {
                                Object objCallMethod2 = XposedHelpers.callMethod(next, "getUser", new Object[0]);
                                if (objCallMethod2 != null) {
                                    strValueOf = String.valueOf(XposedHelpers.callMethod(objCallMethod2, "getUid", new Object[0]));
                                    if (MadnessXEngine.isFriendUid(strValueOf)) {
                                        String[] strArr = MadnessXEngine.USERS.get(strValueOf);
                                        if (strArr != null && (str = strArr[0]) != null && str.length() > 0) {
                                            strValueOf = strArr[0];
                                            break;
                                        }
                                        break;
                                    }
                                    continue;
                                }
                            } catch (Throwable th2) {
                                TraceLoad.error("MadnessXEngine:7549", th2);
                            }
                        }
                    }
                } else {
                    strValueOf = null;
                    i = 0;
                }
                int i3 = MadnessXEngine.fcLog;
                MadnessXEngine.fcLog = i3 + 1;
                if (i3 < 12) {
                    MadnessXEngine.MDbg("FRIENDCMT " + this.aid + " comments=" + i + " friend=" + strValueOf);
                }
                String str2 = this.aid;
                if (strValueOf == null) {
                    z2 = MadnessXEngine.DEBUG;
                }
                MadnessXEngine.fcFinish(str2, z2, strValueOf);
            } catch (Throwable th3) {
                TraceLoad.error("MadnessXEngine:7553", th3);
                MadnessXEngine.fcFinish(this.aid, MadnessXEngine.DEBUG, null);
            }
            return null;
        }
    }

    static final class FcFetch<Z> extends Object<Map<List<Map<Z, List<Z>>>, Set<Map<Z, Z[]>>>> implements Runnable {
        final String aid;
        final Object aweme;

        FcFetch(String str, Object obj) {
            this.aid = str;
            this.aweme = obj;
        }

        @Override
        public void run() {
            long jBegin = TraceLoad.begin();
            try {
                Object objInvoke = MadnessXEngine.fcFetchM.invoke(null, this.aid, 0L, 20, "", 0, 0, this.aweme, "homepage_hot", new ArrayList(), "", null, null, null, Boolean.FALSE, null, Boolean.FALSE, null, null);
                if (objInvoke == null) {
                    MadnessXEngine.fcFinish(this.aid, MadnessXEngine.DEBUG, null);
                    TraceLoad.end("MadnessXEngine.FcFetch.run", jBegin);
                    return;
                }
                ClassLoader classLoader = MadnessXEngine.fcConsumer.getClassLoader();
                MadnessXEngine.fcSubM.invoke(objInvoke, Proxy.newProxyInstance(classLoader, new Class[]{MadnessXEngine.fcConsumer}, new FcConsumer(this.aid, true)), Proxy.newProxyInstance(classLoader, new Class[]{MadnessXEngine.fcConsumer}, new FcConsumer(this.aid, MadnessXEngine.DEBUG)));
                new Handler(Looper.getMainLooper()).postDelayed(new FcTimeout(this.aid), 15000L);
            } catch (Throwable th) {
                th = th;
                try {
                    TraceLoad.error("MadnessXEngine:7522", th);
                    int i = MadnessXEngine.fcLog;
                    MadnessXEngine.fcLog = i + 1;
                    if (i < 5) {
                        StringBuilder sbAppend = new StringBuilder().append("FRIENDCMT fetch error ").append(this.aid).append(" ");
                        if (th.getCause() != null) {
                            th = th.getCause();
                        }
                        MadnessXEngine.MDbg(sbAppend.append(th).toString());
                    }
                    MadnessXEngine.fcFinish(this.aid, MadnessXEngine.DEBUG, null);
                } finally {
                    TraceLoad.end("MadnessXEngine.FcFetch.run", jBegin);
                }
            }
        }
    }

    static final class FcLru<T extends FcLru<T>> extends LinkedHashMap<FcLru<T>> {
        FcLru() {
            super(MadnessXEngine.EPOCH_SLOTS, 0.75f, true);
        }

        @Override
        protected boolean removeEldestEntry(Map.Entry<String, Integer> entry) {
            int i = size() > 400 ? 1 : 0;
            return i;
        }
    }

    static final class FcNotify implements Runnable {
        final String aid;

        FcNotify(String str) {
            this.aid = str;
        }

        @Override
        public void run() {
            long jBegin = TraceLoad.begin();
            try {
                ArrayList arrayList = new ArrayList();
                synchronized (MadnessXEngine.fcState) {
                    for (Map.Entry<Object, String> entry : MadnessXEngine.fcBound.entrySet()) {
                        if (this.aid.equals(entry.getValue())) {
                            arrayList.add(entry.getKey());
                        }
                    }
                }
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    MadnessXEngine.fcAlertSoon(it.next(), this.aid);
                }
            } catch (Throwable th) {
                try {
                    TraceLoad.error("MadnessXEngine:7574", th);
                } finally {
                    TraceLoad.end("MadnessXEngine.FcNotify.run", jBegin);
                }
            }
        }
    }

    static final class FcRelease implements Runnable {
        final ImageView iv;

        FcRelease(ImageView imageView) {
            this.iv = imageView;
        }

        @Override
        public void run() {
            long jBegin = TraceLoad.begin();
            try {
                this.iv.animate().scaleX(1.0f).scaleY(1.0f).setDuration(420L).setInterpolator(new OvershootInterpolator(3.0f)).start();
            } catch (Throwable th) {
                try {
                    TraceLoad.error("MadnessXEngine:7620", th);
                } finally {
                    TraceLoad.end("MadnessXEngine.FcRelease.run", jBegin);
                }
            }
        }
    }

    static final class FcTimeout implements Runnable {
        final String aid;

        FcTimeout(String str) {
            this.aid = str;
        }

        @Override
        public void run() {
            long jBegin = TraceLoad.begin();
            try {
                synchronized (MadnessXEngine.fcState) {
                    Integer num = (Integer) MadnessXEngine.fcState.get(this.aid);
                    if (num != null && num.intValue() == 0) {
                        MadnessXEngine.fcPending.decrementAndGet();
                        MadnessXEngine.fcState.remove(this.aid);
                    }
                }
                TraceLoad.end("MadnessXEngine.FcTimeout.run", jBegin);
            } catch (Throwable th) {
                TraceLoad.end("MadnessXEngine.FcTimeout.run", jBegin);
                throw th;
            }
        }
    }

    static final class FcUntint<A, B extends A & Comparable<B>> implements Runnable {
        final ImageView iv;
        final ColorFilter old;

        FcUntint(ImageView imageView, ColorFilter colorFilter) {
            this.iv = imageView;
            this.old = colorFilter;
        }

        @Override
        public void run() {
            long jBegin = TraceLoad.begin();
            try {
                ColorFilter colorFilter = this.old;
                if (colorFilter != null) {
                    this.iv.setColorFilter(colorFilter);
                } else {
                    this.iv.clearColorFilter();
                }
            } catch (Throwable th) {
                try {
                    TraceLoad.error("MadnessXEngine:7628", th);
                } finally {
                    TraceLoad.end("MadnessXEngine.FcUntint.run", jBegin);
                }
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
            String str2;
            String str3;
            long jBegin = TraceLoad.begin();
            try {
                if (MadnessXEngine.pubDateOn()) {
                    Object obj = (methodHookParam.args == null || methodHookParam.args.length <= 0) ? null : methodHookParam.args[0];
                    if (obj == null) {
                        str3 = "MadnessXEngine.FeedDateBind.afterHookedMethod";
                    } else {
                        Object objTryCall = MadnessXEngine.tryCall(obj, "getCreateTime");
                        long jLongValue = objTryCall instanceof Number ? ((Number) objTryCall).longValue() : 0L;
                        if (jLongValue > 0) {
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
                            try {
                                List<View> listCellViews = cellViews(methodHookParam.thisObject);
                                if (listCellViews.isEmpty()) {
                                    str2 = "MadnessXEngine.FeedDateBind.afterHookedMethod";
                                } else {
                                    listCellViews.get(0).post(new FeedDateRun2(listCellViews, str, string, j));
                                }
                            } catch (Throwable th) {
                                th = th;
                                try {
                                    TraceLoad.error("MadnessXEngine:6895", th);
                                } finally {
                                    TraceLoad.end("MadnessXEngine.FeedDateBind.afterHookedMethod", jBegin);
                                }
                            }
                            return;
                        }
                        str3 = "MadnessXEngine.FeedDateBind.afterHookedMethod";
                    }
                    TraceLoad.end(str3, jBegin);
                }
                str2 = "MadnessXEngine.FeedDateBind.afterHookedMethod";
                str3 = str2;
                TraceLoad.end(str3, jBegin);
            } catch (Throwable th2) {
                th = th2;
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
                                try {
                                    Object obj2 = field.get(obj);
                                    if ((obj2 instanceof View) && !arrayList.contains(obj2)) {
                                        arrayList.add((View) obj2);
                                    }
                                } catch (Throwable th) {
                                    th = th;
                                    TraceLoad.error("MadnessXEngine:6906", th);
                                }
                            } catch (Throwable th2) {
                                th = th2;
                                TraceLoad.error("MadnessXEngine:6906", th);
                            }
                        }
                    }
                    i++;
                }
            } catch (Throwable th3) {
                TraceLoad.error("MadnessXEngine:6909", th3);
            }
            return arrayList;
        }
    }

    static final class FeedDateRun2 implements Runnable {
        final String nick;
        boolean recheck;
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
                TraceLoad.error("MadnessXEngine:7030", th);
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
                TraceLoad.error("MadnessXEngine:7015", th);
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
                TraceLoad.error("MadnessXEngine:7042", th);
                return null;
            }
        }

        @Override
        public void run() {
            String str;
            String str2;
            String str3;
            String str4;
            boolean z = MadnessXEngine.DEBUG;
            long jBegin = TraceLoad.begin();
            try {
                String str5 = "· " + MadnessXEngine.fmtVideoDate(this.t);
                Iterator<View> it = this.roots.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        Iterator<View> it2 = this.roots.iterator();
                        while (true) {
                            if (it2.hasNext()) {
                                TextView textViewFindNativeDate = findNativeDate(it2.next());
                                if (textViewFindNativeDate != null) {
                                    if (textViewFindNativeDate.getText() != null && textViewFindNativeDate.getText().toString().trim().startsWith("·")) {
                                        z = true;
                                    }
                                    synchronized (MadnessXEngine.nativeDateViews) {
                                        MadnessXEngine.nativeDateViews.put(textViewFindNativeDate, Long.valueOf(this.t));
                                    }
                                    StringBuilder sb = new StringBuilder();
                                    if (z) {
                                        str2 = "MadnessXEngine.FeedDateRun2.run";
                                        str3 = "· ";
                                    } else {
                                        str2 = "MadnessXEngine.FeedDateRun2.run";
                                        str3 = "";
                                    }
                                    textViewFindNativeDate.setText(sb.append(str3).append(MadnessXEngine.fmtVideoDate(this.t)).toString());
                                    MadnessXEngine.dropInjectedDates(this.roots);
                                }
                                return;
                            }
                            Iterator<View> it3 = this.roots.iterator();
                            while (it3.hasNext()) {
                                View viewFindViewWithTag = it3.next().findViewWithTag("mds_feeddate");
                                if (viewFindViewWithTag instanceof TextView) {
                                    ((TextView) viewFindViewWithTag).setText(str5);
                                    str = "MadnessXEngine.FeedDateRun2.run";
                                    TraceLoad.end(str, jBegin);
                                }
                            }
                            Iterator<View> it4 = this.roots.iterator();
                            TextView textViewFindUser = null;
                            while (it4.hasNext() && (textViewFindUser = findAuthor(it4.next(), this.nick, this.uniq)) == null) {
                            }
                            if (textViewFindUser == null) {
                                Iterator<View> it5 = this.roots.iterator();
                                while (it5.hasNext() && (textViewFindUser = findUser(it5.next())) == null) {
                                }
                            }
                            if (textViewFindUser != null) {
                                if (textViewFindUser.getParent() instanceof ViewGroup) {
                                    ViewGroup viewGroup = (ViewGroup) textViewFindUser.getParent();
                                    Context context = textViewFindUser.getContext();
                                    TextView textView = new TextView(context);
                                    textView.setText(str5);
                                    textView.setTag("mds_feeddate");
                                    textView.setMaxLines(1);
                                    try {
                                        textView.setTextSize(0, textViewFindUser.getTextSize() * 0.92f);
                                    } catch (Throwable th) {
                                        TraceLoad.error("MadnessXEngine:6982", th);
                                    }
                                    try {
                                        textView.setTypeface(textViewFindUser.getTypeface());
                                    } catch (Throwable th2) {
                                        TraceLoad.error("MadnessXEngine:6983", th2);
                                    }
                                    try {
                                        textView.setTextColor((textViewFindUser.getCurrentTextColor() & 16777215) | (-1728053248));
                                    } catch (Throwable th3) {
                                        TraceLoad.error("MadnessXEngine:6984", th3);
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
                                    if (!this.recheck && !this.roots.isEmpty()) {
                                        FeedDateRun2 feedDateRun2 = new FeedDateRun2(this.roots, this.nick, this.uniq, this.t);
                                        feedDateRun2.recheck = true;
                                        feedDateRun2.tries = 99;
                                        this.roots.get(0).postDelayed(feedDateRun2, 700L);
                                    }
                                    if (MadnessXEngine.feedLog < 8) {
                                        MadnessXEngine.feedLog++;
                                        MadnessXEngine.MDbg("MadnessXEngine FEEDDATE applied nick=" + this.nick);
                                    }
                                } else {
                                    str = "MadnessXEngine.FeedDateRun2.run";
                                }
                                return;
                            }
                            int i = this.tries;
                            this.tries = 1 + i;
                            if (i < 3 && !this.roots.isEmpty()) {
                                str2 = "MadnessXEngine.FeedDateRun2.run";
                                this.roots.get(0).postDelayed(this, 250L);
                                break;
                            } else if (MadnessXEngine.feedLog < 8) {
                                str2 = "MadnessXEngine.FeedDateRun2.run";
                                MadnessXEngine.feedLog++;
                                MadnessXEngine.MDbg("MadnessXEngine FEEDDATE nick=" + this.nick + " userFound=false");
                            } else {
                                str2 = "MadnessXEngine.FeedDateRun2.run";
                            }
                            TraceLoad.end(str, jBegin);
                            break;
                        }
                    }
                    TextView textViewMappedDate = MadnessXEngine.mappedDate(it.next());
                    if (textViewMappedDate != null) {
                        synchronized (MadnessXEngine.nativeDateViews) {
                            MadnessXEngine.nativeDateViews.put(textViewMappedDate, Long.valueOf(this.t));
                        }
                        CharSequence text = textViewMappedDate.getText();
                        if (text != null && text.toString().trim().startsWith("·")) {
                            z = true;
                        }
                        StringBuilder sb2 = new StringBuilder();
                        if (z) {
                            str2 = "MadnessXEngine.FeedDateRun2.run";
                            str4 = "· ";
                        } else {
                            str2 = "MadnessXEngine.FeedDateRun2.run";
                            str4 = "";
                        }
                        textViewMappedDate.setText(sb2.append(str4).append(MadnessXEngine.fmtVideoDate(this.t)).toString());
                        MadnessXEngine.dropInjectedDates(this.roots);
                        break;
                    }
                    return;
                }
                str = str2;
                TraceLoad.end(str, jBegin);
            } catch (Throwable th4) {
                try {
                    TraceLoad.error("MadnessXEngine:6997", th4);
                } finally {
                    TraceLoad.end("MadnessXEngine.FeedDateRun2.run", jBegin);
                }
            }
        }
    }

    static final class FeedFilter<T extends FeedFilter<T>> extends XC_MethodHook<FeedFilter<T>> {
        FeedFilter() {
        }

        protected void afterHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) {
            List list;
            List<Object> listFilteredFeed;
            long jBegin = TraceLoad.begin();
            try {
                Object result = methodHookParam.getResult();
                if (!(result instanceof List) || (listFilteredFeed = MadnessXEngine.filteredFeed((list = (List) result))) == null) {
                    String str = "MadnessXEngine.FeedFilter.afterHookedMethod";
                    TraceLoad.end(str, jBegin);
                    return;
                }
                try {
                    list.clear();
                    list.addAll(listFilteredFeed);
                    methodHookParam.setResult(list);
                } catch (Throwable th) {
                    TraceLoad.error("MadnessXEngine:4836", th);
                    methodHookParam.setResult(listFilteredFeed);
                }
            } catch (Throwable th2) {
                try {
                    TraceLoad.error("MadnessXEngine:4837", th2);
                } finally {
                    TraceLoad.end("MadnessXEngine.FeedFilter.afterHookedMethod", jBegin);
                }
            }
        }
    }

    static final class FeedFilterArg<T extends FeedFilterArg<T>> extends XC_MethodHook<FeedFilterArg<T>> {
        FeedFilterArg() {
        }

        protected void beforeHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) {
            long jBegin = TraceLoad.begin();
            try {
                if (methodHookParam.args != null && methodHookParam.args.length != 0 && (methodHookParam.args[0] instanceof List)) {
                    List<Object> listFilteredFeed = MadnessXEngine.filteredFeed((List) methodHookParam.args[0]);
                    if (listFilteredFeed != null) {
                        methodHookParam.args[0] = listFilteredFeed;
                    }
                    return;
                }
                TraceLoad.end("MadnessXEngine.FeedFilterArg.beforeHookedMethod", jBegin);
            } catch (Throwable th) {
                try {
                    TraceLoad.error("MadnessXEngine:4848", th);
                } finally {
                    TraceLoad.end("MadnessXEngine.FeedFilterArg.beforeHookedMethod", jBegin);
                }
            }
        }
    }

    static final class FilterPreloadedCommunityTabs extends XC_MethodHook<? extends FilterPreloadedCommunityTabs> {
        FilterPreloadedCommunityTabs() {
        }

        protected void beforeHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) {
            long jBegin = TraceLoad.begin();
            try {
                if (!MadnessXEngine.prefEq("hide_community", "1")) {
                    TraceLoad.end("MadnessXEngine.FilterPreloadedCommunityTabs.beforeHookedMethod", jBegin);
                    return;
                }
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
            } catch (Throwable th) {
                try {
                    TraceLoad.error("MadnessXEngine:8287", th);
                    MadnessXEngine.RLog("XTAB preload commit filter failed: " + th);
                } finally {
                    TraceLoad.end("MadnessXEngine.FilterPreloadedCommunityTabs.beforeHookedMethod", jBegin);
                }
            }
        }
    }

    static final class FontAssetSwap<A, B extends A & Comparable<B>> extends XC_MethodHook {
        FontAssetSwap() {
        }

        protected void afterHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) {
            String str;
            long jBegin = TraceLoad.begin();
            try {
                if (methodHookParam.args != null && methodHookParam.args.length >= 2 && (methodHookParam.args[1] instanceof String)) {
                    String str2 = (String) methodHookParam.args[1];
                    if (str2 == null || !str2.startsWith("font/TikTok")) {
                        str = "MadnessXEngine.FontAssetSwap.afterHookedMethod";
                    } else {
                        Typeface typefaceCustomFont = MadnessXEngine.customFont();
                        if (typefaceCustomFont != null) {
                            methodHookParam.setResult(typefaceCustomFont);
                        }
                    }
                    return;
                }
                str = "MadnessXEngine.FontAssetSwap.afterHookedMethod";
                TraceLoad.end(str, jBegin);
            } catch (Throwable th) {
                try {
                    TraceLoad.error("MadnessXEngine:579", th);
                } finally {
                    TraceLoad.end("MadnessXEngine.FontAssetSwap.afterHookedMethod", jBegin);
                }
            }
        }
    }

    static final class FontPickResult extends XC_MethodHook<FontPickResult[][][]> {
        FontPickResult() {
        }

        protected void afterHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) {
            String str;
            String str2;
            Uri data;
            long jBegin = TraceLoad.begin();
            try {
                if (methodHookParam.args == null || methodHookParam.args.length < 3) {
                    str = "MadnessXEngine.FontPickResult.afterHookedMethod";
                    str2 = str;
                } else {
                    int intValue = ((Integer) methodHookParam.args[0]).intValue();
                    if (((Integer) methodHookParam.args[1]).intValue() != -1) {
                        str = "MadnessXEngine.FontPickResult.afterHookedMethod";
                    } else if (intValue == 19782 || intValue == 19780 || intValue == 19788) {
                        Intent intent = (Intent) methodHookParam.args[2];
                        if (intent != null && (data = intent.getData()) != null) {
                            if (MadnessXEngine.mtkClass == null) {
                                str2 = "MadnessXEngine.FontPickResult.afterHookedMethod";
                            } else if (intValue == 19782) {
                                XposedHelpers.callStaticMethod(MadnessXEngine.mtkClass, "onFontPicked", new Object[]{methodHookParam.thisObject, data});
                            } else if (intValue == 19780) {
                                XposedHelpers.callStaticMethod(MadnessXEngine.mtkClass, "onDeletedImportPicked", new Object[]{methodHookParam.thisObject, data});
                            } else {
                                XposedHelpers.callStaticMethod(MadnessXEngine.mtkClass, "onLogsExportPicked", new Object[]{methodHookParam.thisObject, data});
                            }
                            return;
                        }
                        String str3 = "MadnessXEngine.FontPickResult.afterHookedMethod";
                        str2 = str3;
                    } else {
                        str = "MadnessXEngine.FontPickResult.afterHookedMethod";
                    }
                    str2 = str;
                }
                TraceLoad.end(str2, jBegin);
            } catch (Throwable th) {
                try {
                    TraceLoad.error("MadnessXEngine:532", th);
                } finally {
                    TraceLoad.end("MadnessXEngine.FontPickResult.afterHookedMethod", jBegin);
                }
            }
        }
    }

    static final class FontResolveSwap<Z> extends XC_MethodHook<Map<List<Map<Z, List<Z>>>, Set<Map<Z, Z[]>>>> {
        FontResolveSwap() {
        }

        protected void afterHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) {
            long jBegin = TraceLoad.begin();
            try {
                if (!(methodHookParam.getResult() instanceof Typeface)) {
                    TraceLoad.end("MadnessXEngine.FontResolveSwap.afterHookedMethod", jBegin);
                    return;
                } else {
                    Typeface typefaceCustomFont = MadnessXEngine.customFont();
                    if (typefaceCustomFont != null) {
                        methodHookParam.setResult(typefaceCustomFont);
                    }
                }
            } catch (Throwable th) {
                try {
                    TraceLoad.error("MadnessXEngine:593", th);
                } finally {
                    TraceLoad.end("MadnessXEngine.FontResolveSwap.afterHookedMethod", jBegin);
                }
            }
        }
    }

    static final class ForceBool<A, B extends A & Comparable<B>> extends XC_MethodHook {
        final boolean val;

        ForceBool(boolean z) {
            this.val = z;
        }

        protected void beforeHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) {
            long jBegin = TraceLoad.begin();
            try {
                methodHookParam.setResult(Boolean.valueOf(this.val));
            } catch (Throwable th) {
                try {
                    TraceLoad.error("MadnessXEngine:4747", th);
                } finally {
                    TraceLoad.end("MadnessXEngine.ForceBool.beforeHookedMethod", jBegin);
                }
            }
        }
    }

    static final class ForceTrue<A, B extends A & Comparable<B>> extends XC_MethodHook {
        ForceTrue() {
        }

        protected void beforeHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) {
            long jBegin = TraceLoad.begin();
            try {
                methodHookParam.setResult(Boolean.TRUE);
            } finally {
                TraceLoad.end("MadnessXEngine.ForceTrue.beforeHookedMethod", jBegin);
            }
        }
    }

    static final class ForceVerify<A, B extends A & Comparable<B>> extends XC_MethodHook {
        final String label;

        ForceVerify(String str) {
            this.label = str;
        }

        protected void afterHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) {
            long jBegin = TraceLoad.begin();
            try {
                if ("1234".equals(MadnessXEngine.tryCall(methodHookParam.thisObject, "getUid"))) {
                    methodHookParam.setResult("Madness");
                    if (MadnessXEngine.vlogged.add(this.label)) {
                        MadnessXEngine.MDbg("MadnessXEngine VERIFY-CALLER[" + this.label + "]:\n" + Log.getStackTraceString(new Throwable()));
                    }
                }
            } catch (Throwable th) {
                try {
                    TraceLoad.error("MadnessXEngine:6481", th);
                } finally {
                    TraceLoad.end("MadnessXEngine.ForceVerify.afterHookedMethod", jBegin);
                }
            }
        }
    }

    static final class ForceVerifyFields<A, B extends A & Comparable<B>> extends XC_MethodHook {
        ForceVerifyFields() {
        }

        protected void afterHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) {
            Object objectField;
            long jBegin = TraceLoad.begin();
            try {
                if (!"1234".equals(methodHookParam.getResult())) {
                    TraceLoad.end("MadnessXEngine.ForceVerifyFields.afterHookedMethod", jBegin);
                    return;
                }
                MadnessXEngine.lastAdminHit = SystemClock.uptimeMillis();
                try {
                    objectField = XposedHelpers.getObjectField(methodHookParam.thisObject, "customVerify");
                } catch (Throwable th) {
                    TraceLoad.error("MadnessXEngine:6524", th);
                    objectField = null;
                }
                if (!"Madness".equals(objectField)) {
                    try {
                        XposedHelpers.setObjectField(methodHookParam.thisObject, "customVerify", "Madness");
                    } catch (Throwable th2) {
                        TraceLoad.error("MadnessXEngine:6526", th2);
                    }
                    try {
                        XposedHelpers.setObjectField(methodHookParam.thisObject, "enterpriseVerifyReason", "Madness");
                    } catch (Throwable th3) {
                        TraceLoad.error("MadnessXEngine:6527", th3);
                    }
                    try {
                        XposedHelpers.setIntField(methodHookParam.thisObject, "verificationType", 2);
                    } catch (Throwable th4) {
                        TraceLoad.error("MadnessXEngine:6528", th4);
                    }
                }
            } catch (Throwable th5) {
                try {
                    TraceLoad.error("MadnessXEngine:6530", th5);
                } finally {
                    TraceLoad.end("MadnessXEngine.ForceVerifyFields.afterHookedMethod", jBegin);
                }
            }
        }
    }

    static final class ForceVerifyType extends XC_MethodHook<ForceVerifyType[][][]> {
        ForceVerifyType() {
        }

        protected void afterHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) {
            long jBegin = TraceLoad.begin();
            try {
                if ("1234".equals(MadnessXEngine.tryCall(methodHookParam.thisObject, "getUid"))) {
                    methodHookParam.setResult(2);
                }
            } catch (Throwable th) {
                try {
                    TraceLoad.error("MadnessXEngine:2398", th);
                } finally {
                    TraceLoad.end("MadnessXEngine.ForceVerifyType.afterHookedMethod", jBegin);
                }
            }
        }
    }

    static final class FragmentSaveProbe<Z> extends XC_MethodHook<Map<List<Map<Z, List<Z>>>, Set<Map<Z, Z[]>>>> {
        FragmentSaveProbe() {
        }

        protected void afterHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) {
            long jBegin = TraceLoad.begin();
            try {
                Object obj = (methodHookParam.args == null || methodHookParam.args.length <= 0) ? null : methodHookParam.args[0];
                if (!(obj instanceof View)) {
                    TraceLoad.end("MadnessXEngine.FragmentSaveProbe.afterHookedMethod", jBegin);
                    return;
                }
                StringBuilder sb = new StringBuilder();
                collectText((View) obj, sb);
                String lowerCase = sb.toString().toLowerCase();
                if ((lowerCase.contains("скачать") || lowerCase.contains("сохран") || lowerCase.contains("download") || lowerCase.contains("save")) && (lowerCase.contains("видео") || lowerCase.contains("фото") || lowerCase.contains("картин") || lowerCase.contains("изображ") || lowerCase.contains("video") || lowerCase.contains("photo"))) {
                    String name = methodHookParam.thisObject.getClass().getName();
                    if (MadnessXEngine.fragLogged.add(name)) {
                        MadnessXEngine.MDbg("MadnessXEngine SAVE-WINDOW fragment=" + name + " texts=[" + ((Object) sb) + "]");
                    }
                }
            } catch (Throwable th) {
                try {
                    TraceLoad.error("MadnessXEngine:6742", th);
                } finally {
                    TraceLoad.end("MadnessXEngine.FragmentSaveProbe.afterHookedMethod", jBegin);
                }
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
                TraceLoad.error("MadnessXEngine:6750", th);
            }
        }
    }

    static final class GateTrue<A, B extends A & Comparable<B>> extends XC_MethodHook {
        static volatile boolean logged = MadnessXEngine.DEBUG;

        GateTrue() {
        }

        protected void beforeHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) {
            long jBegin = TraceLoad.begin();
            try {
                methodHookParam.setResult(Boolean.TRUE);
            } finally {
                TraceLoad.end("MadnessXEngine.GateTrue.beforeHookedMethod", jBegin);
            }
        }
    }

    static final class GhostReport extends XC_MethodHook<GhostReport[][][]> {
        final Object fetch;

        GhostReport(Object obj) {
            this.fetch = obj;
        }

        protected void beforeHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) {
            long jBegin = TraceLoad.begin();
            try {
                if (!MadnessXEngine.ghostOnPref()) {
                    TraceLoad.end("MadnessXEngine.GhostReport.beforeHookedMethod", jBegin);
                    return;
                } else if (methodHookParam.args != null && methodHookParam.args.length >= 2 && methodHookParam.args[1] != null && !methodHookParam.args[1].equals(this.fetch)) {
                    methodHookParam.args[1] = this.fetch;
                }
            } catch (Throwable th) {
                try {
                    TraceLoad.error("MadnessXEngine:2746", th);
                } finally {
                    TraceLoad.end("MadnessXEngine.GhostReport.beforeHookedMethod", jBegin);
                }
            }
        }
    }

    static final class GhostServiceGrab extends XC_MethodHook<GhostServiceGrab[][][]> {
        final ClassLoader cl;

        GhostServiceGrab(ClassLoader classLoader) {
            this.cl = classLoader;
        }

        protected void afterHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) throws Throwable {
            Object result;
            Method method;
            Enum enumValueOf;
            String str;
            String str2;
            long jBegin = TraceLoad.begin();
            try {
                if (MadnessXEngine.ghostHooked || (result = methodHookParam.getResult()) == null) {
                    str = "MadnessXEngine.GhostServiceGrab.afterHookedMethod";
                } else {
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
                                        TraceLoad.error("MadnessXEngine:2720", th);
                                        enumValueOf = null;
                                    }
                                    try {
                                        enumValueOf2 = Enum.valueOf(parameterTypes[1], "REPORT");
                                    } catch (Throwable th2) {
                                        TraceLoad.error("MadnessXEngine:2721", th2);
                                    }
                                    if (enumValueOf != null && enumValueOf2 != null) {
                                        method = method2;
                                        break;
                                    }
                                }
                                i++;
                            }
                            if (method != null) {
                                XposedBridge.hookMethod(result.getClass().getMethod(method.getName(), method.getParameterTypes()), new GhostReport(enumValueOf));
                                MadnessXEngine.ghostHooked = true;
                                MadnessXEngine.MDbg("MadnessXEngine: ghost report hook -> " + result.getClass().getName() + "." + method.getName() + " (force FETCH)");
                                TraceLoad.end("MadnessXEngine.GhostServiceGrab.afterHookedMethod", jBegin);
                                return;
                            }
                            str = "MadnessXEngine.GhostServiceGrab.afterHookedMethod";
                            MadnessXEngine.MDbg("MadnessXEngine: ghost - no report(String,enum) on " + result.getClass().getName());
                        } else {
                            str2 = "MadnessXEngine.GhostServiceGrab.afterHookedMethod";
                        }
                        TraceLoad.end(str2, jBegin);
                    } catch (Throwable th3) {
                        try {
                            TraceLoad.error("MadnessXEngine:2730", th3);
                            MadnessXEngine.MDbg("MadnessXEngine: ghost grab err " + th3);
                        } catch (Throwable th4) {
                            th = th4;
                            TraceLoad.end("MadnessXEngine.GhostServiceGrab.afterHookedMethod", jBegin);
                            throw th;
                        }
                    }
                }
                str2 = str;
                TraceLoad.end(str2, jBegin);
            } catch (Throwable th5) {
                th = th5;
            }
        }
    }

    static final class HandlerGrab<Z> extends XC_MethodHook<Map<List<Map<Z, List<Z>>>, Set<Map<Z, Z[]>>>> {
        HandlerGrab() {
        }

        protected void afterHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) {
            long jBegin = TraceLoad.begin();
            try {
                MadnessXEngine.SEND_MGR = methodHookParam.thisObject;
                MadnessXEngine.SLog("SEND_MGR grabbed");
            } catch (Throwable th) {
                try {
                    TraceLoad.error("MadnessXEngine:2507", th);
                } finally {
                    TraceLoad.end("MadnessXEngine.HandlerGrab.afterHookedMethod", jBegin);
                }
            }
        }
    }

    static final class HiddenStatusPatch<A, B extends A & Comparable<B>> extends XC_MethodHook {
        HiddenStatusPatch() {
        }

        protected void beforeHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) {
            long jBegin = TraceLoad.begin();
            try {
                if (methodHookParam.args != null && methodHookParam.args.length > 0) {
                    RepostPeek.patch(RepostPeek.responseOf(methodHookParam.args[0]));
                }
            } catch (Throwable th) {
                try {
                    TraceLoad.error("MadnessXEngine:3514", th);
                } finally {
                    TraceLoad.end("MadnessXEngine.HiddenStatusPatch.beforeHookedMethod", jBegin);
                }
            }
        }
    }

    static final class HideCommunityTab<A, B extends A & Comparable<B>> extends XC_MethodHook {
        HideCommunityTab() {
        }

        protected void afterHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) {
            long jBegin = TraceLoad.begin();
            try {
                if (MadnessXEngine.prefEq("hide_community", "1")) {
                    methodHookParam.setResult(Boolean.FALSE);
                }
            } catch (Throwable th) {
                try {
                    TraceLoad.error("MadnessXEngine:8164", th);
                } finally {
                    TraceLoad.end("MadnessXEngine.HideCommunityTab.afterHookedMethod", jBegin);
                }
            }
        }
    }

    static final class HidePrivateDns<A, B extends A & Comparable<B>> extends XC_MethodHook {
        HidePrivateDns() {
        }

        protected void beforeHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) {
            long jBegin = TraceLoad.begin();
            try {
                if (!MadnessXEngine.blockChecksOn()) {
                    TraceLoad.end("MadnessXEngine.HidePrivateDns.beforeHookedMethod", jBegin);
                    return;
                }
                if ("isPrivateDnsActive".equals(methodHookParam.method.getName())) {
                    methodHookParam.setResult(Boolean.FALSE);
                } else {
                    methodHookParam.setResult((Object) null);
                }
                TraceLoad.end("MadnessXEngine.HidePrivateDns.beforeHookedMethod", jBegin);
            } catch (Throwable th) {
                TraceLoad.end("MadnessXEngine.HidePrivateDns.beforeHookedMethod", jBegin);
                throw th;
            }
        }
    }

    static final class HideRootExec<A, B extends A & Comparable<B>> extends XC_MethodHook {
        HideRootExec() {
        }

        protected void beforeHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) {
            long jBegin = TraceLoad.begin();
            try {
                if (MadnessXEngine.blockChecksOn() && MadnessXEngine.rootCommand(methodHookParam.args)) {
                    methodHookParam.setThrowable(new IOException("command unavailable"));
                }
            } finally {
                TraceLoad.end("MadnessXEngine.HideRootExec.beforeHookedMethod", jBegin);
            }
        }
    }

    static final class HideRootFile<A, B extends A & Comparable<B>> extends XC_MethodHook {
        HideRootFile() {
        }

        protected void beforeHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) {
            long jBegin = TraceLoad.begin();
            try {
                if (MadnessXEngine.blockChecksOn() && MadnessXEngine.rootPath(String.valueOf(methodHookParam.thisObject))) {
                    methodHookParam.setResult(Boolean.FALSE);
                }
            } finally {
                TraceLoad.end("MadnessXEngine.HideRootFile.beforeHookedMethod", jBegin);
            }
        }
    }

    static final class HideRootPackage extends XC_MethodHook<? extends HideRootPackage> {
        HideRootPackage() {
        }

        protected void beforeHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) {
            long jBegin = TraceLoad.begin();
            try {
                if (MadnessXEngine.blockChecksOn() && methodHookParam.args != null && methodHookParam.args.length > 0 && MadnessXEngine.rootPackage(String.valueOf(methodHookParam.args[0]))) {
                    methodHookParam.setThrowable(new PackageManager.NameNotFoundException(String.valueOf(methodHookParam.args[0])));
                }
            } finally {
                TraceLoad.end("MadnessXEngine.HideRootPackage.beforeHookedMethod", jBegin);
            }
        }
    }

    static final class HideRootProcess extends XC_MethodHook<? extends HideRootProcess> {
        HideRootProcess() {
        }

        protected void beforeHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) {
            long jBegin = TraceLoad.begin();
            try {
                if (MadnessXEngine.blockChecksOn() && MadnessXEngine.rootCommand(new Object[]{((ProcessBuilder) methodHookParam.thisObject).command().toArray(new String[0])})) {
                    methodHookParam.setThrowable(new IOException("command unavailable"));
                }
            } catch (Throwable th) {
                try {
                    TraceLoad.error("MadnessXEngine:3039", th);
                } finally {
                    TraceLoad.end("MadnessXEngine.HideRootProcess.beforeHookedMethod", jBegin);
                }
            }
        }
    }

    static final class HideSettingsSignal<A, B extends A & Comparable<B>> extends XC_MethodHook {
        HideSettingsSignal() {
        }

        protected void afterHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) {
            long jBegin = TraceLoad.begin();
            try {
                if (MadnessXEngine.blockChecksOn() && methodHookParam.args != null && methodHookParam.args.length >= 2) {
                    String lowerCase = String.valueOf(methodHookParam.args[1]).toLowerCase(Locale.US);
                    if (lowerCase.contains("private_dns")) {
                        methodHookParam.setResult(lowerCase.endsWith("mode") ? "off" : "");
                    }
                    return;
                }
            } finally {
                TraceLoad.end("MadnessXEngine.HideSettingsSignal.afterHookedMethod", jBegin);
            }
        }
    }

    static final class HideVpnCapability<T extends HideVpnCapability<T>> extends XC_MethodHook<HideVpnCapability<T>> {
        HideVpnCapability() {
        }

        protected void beforeHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) {
            long jBegin = TraceLoad.begin();
            try {
                if (MadnessXEngine.blockChecksOn() && methodHookParam.args != null && methodHookParam.args.length > 0 && (methodHookParam.args[0] instanceof Integer) && ((Integer) methodHookParam.args[0]).intValue() == 15) {
                    methodHookParam.setResult(Boolean.TRUE);
                }
            } finally {
                TraceLoad.end("MadnessXEngine.HideVpnCapability.beforeHookedMethod", jBegin);
            }
        }
    }

    static final class HideVpnInterface<Z> extends XC_MethodHook<Map<List<Map<Z, List<Z>>>, Set<Map<Z, Z[]>>>> {
        HideVpnInterface() {
        }

        protected void afterHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) {
            long jBegin = TraceLoad.begin();
            try {
                if (MadnessXEngine.blockChecksOn() && MadnessXEngine.vpnInterface((String) methodHookParam.getResult())) {
                    methodHookParam.setResult("wlan0");
                }
            } finally {
                TraceLoad.end("MadnessXEngine.HideVpnInterface.afterHookedMethod", jBegin);
            }
        }
    }

    static final class HideVpnNetworkInfo extends XC_MethodHook<? extends HideVpnNetworkInfo> {
        HideVpnNetworkInfo() {
        }

        protected void beforeHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) {
            long jBegin = TraceLoad.begin();
            try {
                if (MadnessXEngine.blockChecksOn() && methodHookParam.args != null && methodHookParam.args.length > 0 && (methodHookParam.args[0] instanceof Integer) && ((Integer) methodHookParam.args[0]).intValue() == 17) {
                    methodHookParam.setResult((Object) null);
                }
            } finally {
                TraceLoad.end("MadnessXEngine.HideVpnNetworkInfo.beforeHookedMethod", jBegin);
            }
        }
    }

    static final class HideVpnTransport<T extends HideVpnTransport<T>> extends XC_MethodHook<HideVpnTransport<T>> {
        HideVpnTransport() {
        }

        protected void beforeHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) {
            long jBegin = TraceLoad.begin();
            try {
                if (MadnessXEngine.blockChecksOn() && methodHookParam.args != null && methodHookParam.args.length > 0 && (methodHookParam.args[0] instanceof Integer) && ((Integer) methodHookParam.args[0]).intValue() == 4) {
                    methodHookParam.setResult(Boolean.FALSE);
                }
            } finally {
                TraceLoad.end("MadnessXEngine.HideVpnTransport.beforeHookedMethod", jBegin);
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
            Object objCellMessage;
            boolean zEquals;
            Object objCallMethod;
            String simpleName;
            String str2;
            long jBegin = TraceLoad.begin();
            try {
                try {
                    if (methodHookParam.args != null && methodHookParam.args.length > 0 && methodHookParam.args[0] != null && (str2 = (String) XposedHelpers.callMethod(MadnessXEngine.cellMessage(methodHookParam.args[0]), "getConversationId", new Object[0])) != null && str2.length() > 0) {
                        MadnessXEngine.CUR_CONV = str2;
                        if (MadnessXEngine.cellTreeDump < 4) {
                            str = "MadnessXEngine.InChatStamp.afterHookedMethod";
                            TraceLoad.end(str, jBegin);
                            return;
                        }
                        MadnessXEngine.cellTreeDump++;
                        objCallMethod = XposedHelpers.callMethod(methodHookParam.thisObject, "LJJIZ", new Object[0]);
                        StringBuilder sbAppend = new StringBuilder().append("CELL bind read_ticks=").append(MadnessXEngine.prefEq("read_ticks", "1")).append(" root=");
                        if (objCallMethod == null) {
                            simpleName = "null";
                        } else {
                            simpleName = objCallMethod.getClass().getSimpleName();
                        }
                        MadnessXEngine.RLog(sbAppend.append(simpleName).toString());
                        if (objCallMethod instanceof View) {
                            str = "MadnessXEngine.InChatStamp.afterHookedMethod";
                            TraceLoad.end(str, jBegin);
                            return;
                        }
                        MadnessXEngine.RTree("CELL tree", (View) objCallMethod);
                        str = "MadnessXEngine.InChatStamp.afterHookedMethod";
                        TraceLoad.end(str, jBegin);
                        return;
                    }
                    if (MadnessXEngine.cellTreeDump < 4) {
                        str = "MadnessXEngine.InChatStamp.afterHookedMethod";
                        TraceLoad.end(str, jBegin);
                        return;
                    }
                    MadnessXEngine.cellTreeDump++;
                    try {
                        objCallMethod = XposedHelpers.callMethod(methodHookParam.thisObject, "LJJIZ", new Object[0]);
                        StringBuilder sbAppend2 = new StringBuilder().append("CELL bind read_ticks=").append(MadnessXEngine.prefEq("read_ticks", "1")).append(" root=");
                        if (objCallMethod == null) {
                            simpleName = "null";
                        } else {
                            simpleName = objCallMethod.getClass().getSimpleName();
                        }
                        MadnessXEngine.RLog(sbAppend2.append(simpleName).toString());
                        if (objCallMethod instanceof View) {
                            str = "MadnessXEngine.InChatStamp.afterHookedMethod";
                            TraceLoad.end(str, jBegin);
                            return;
                        }
                        MadnessXEngine.RTree("CELL tree", (View) objCallMethod);
                        if (MadnessXEngine.mtkClass == null && MadnessXEngine.prefEq("read_ticks", "1")) {
                            XposedHelpers.callStaticMethod(MadnessXEngine.mtkClass, "markInChat", new Object[0]);
                            if (methodHookParam.args == null || methodHookParam.args.length == 0 || methodHookParam.args[0] == null || (objCellMessage = MadnessXEngine.cellMessage(methodHookParam.args[0])) == null) {
                                str = "MadnessXEngine.InChatStamp.afterHookedMethod";
                            } else {
                                try {
                                    boolean zBooleanValue = ((Boolean) XposedHelpers.callStaticMethod(XposedHelpers.findClass("X.0TNH", this.cl), "LJI", new Object[]{objCellMessage})).booleanValue();
                                    int intValue = ((Number) XposedHelpers.callMethod(objCellMessage, "getReadStatus", new Object[0])).intValue();
                                    int iIntValue2 = ((Number) XposedHelpers.callMethod(objCellMessage, "getMsgStatus", new Object[0])).intValue();
                                    String strValueOf = String.valueOf(XposedHelpers.callMethod(objCellMessage, "getUuid", new Object[0]));
                                    Object objCallMethod2 = XposedHelpers.callMethod(methodHookParam.thisObject, "LJJIZ", new Object[0]);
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
                                        try {
                                            zEquals = Boolean.TRUE.equals(XposedHelpers.callMethod(objCellMessage, "isSuccessStatus", new Object[0]));
                                        } catch (Throwable th) {
                                            TraceLoad.error("MadnessXEngine:5830", th);
                                            zEquals = true;
                                        }
                                        XposedHelpers.callStaticMethod(MadnessXEngine.mtkClass, "drawCellTick", new Object[]{view, Boolean.valueOf(zBooleanValue), Boolean.valueOf(MadnessXEngine.isReadByPeer(objCellMessage, strValueOf)), Boolean.valueOf(zEquals)});
                                        if (zBooleanValue) {
                                            view.postDelayed(new ReadCellRefresh(strValueOf, objCellMessage, view, zEquals), 150L);
                                            view.postDelayed(new ReadCellRefresh(strValueOf, objCellMessage, view, zEquals), 600L);
                                        }
                                    }
                                } catch (Throwable th2) {
                                    th = th2;
                                    try {
                                        TraceLoad.error("MadnessXEngine:5836", th);
                                        i = MadnessXEngine.cellDump;
                                        MadnessXEngine.cellDump = i + 1;
                                        if (i < 30) {
                                            MadnessXEngine.TLog("message cell error=" + th.getClass().getSimpleName() + ":" + th.getMessage());
                                        }
                                    } finally {
                                        TraceLoad.end("MadnessXEngine.InChatStamp.afterHookedMethod", jBegin);
                                    }
                                }
                            }
                        } else {
                            str = "MadnessXEngine.InChatStamp.afterHookedMethod";
                        }
                        TraceLoad.end(str, jBegin);
                        return;
                    } catch (Throwable th3) {
                        TraceLoad.error("MadnessXEngine:5810", th3);
                        MadnessXEngine.RLog("CELL root error=" + th3);
                    }
                } catch (Throwable th4) {
                    th = th4;
                    TraceLoad.error("MadnessXEngine:5836", th);
                    i = MadnessXEngine.cellDump;
                    MadnessXEngine.cellDump = i + 1;
                    if (i < 30) {
                        MadnessXEngine.TLog("message cell error=" + th.getClass().getSimpleName() + ":" + th.getMessage());
                    }
                }
            } catch (Throwable th5) {
                TraceLoad.error("MadnessXEngine:5801", th5);
            }
        }
    }

    static final class InboxActivityScope<A, B extends A & Comparable<B>> extends XC_MethodHook {
        InboxActivityScope() {
        }

        protected void afterHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) {
            long jBegin = TraceLoad.begin();
            try {
                MadnessXEngine.activityAt.remove();
            } finally {
                TraceLoad.end("MadnessXEngine.InboxActivityScope.afterHookedMethod", jBegin);
            }
        }

        protected void beforeHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) {
            String str;
            long jBegin = TraceLoad.begin();
            try {
                MadnessXEngine.activityAt.remove();
                try {
                    if (methodHookParam.args != null) {
                        for (int i = 0; i < methodHookParam.args.length; i++) {
                            Object obj = methodHookParam.args[i];
                            if (obj != null) {
                                long jEpochOfActivity = MadnessXEngine.epochOfActivity(obj);
                                if (jEpochOfActivity != 0) {
                                    MadnessXEngine.activityAt.set(Long.valueOf(jEpochOfActivity));
                                    str = "MadnessXEngine.InboxActivityScope.beforeHookedMethod";
                                }
                            }
                        }
                        TraceLoad.end("MadnessXEngine.InboxActivityScope.beforeHookedMethod", jBegin);
                        return;
                    }
                    str = "MadnessXEngine.InboxActivityScope.beforeHookedMethod";
                    TraceLoad.end(str, jBegin);
                } catch (Throwable th) {
                    TraceLoad.error("MadnessXEngine:5619", th);
                    int i2 = MadnessXEngine.inboxDump;
                    MadnessXEngine.inboxDump = i2 + 1;
                    if (i2 < 20) {
                        MadnessXEngine.RLog("INBOX act error=" + th.getClass().getSimpleName());
                    }
                }
            } catch (Throwable th2) {
                TraceLoad.end("MadnessXEngine.InboxActivityScope.beforeHookedMethod", jBegin);
                throw th2;
            }
        }
    }

    static final class InboxReadTime extends XC_MethodHook<? extends InboxReadTime> {
        final ClassLoader cl;

        InboxReadTime(ClassLoader classLoader) {
            this.cl = classLoader;
        }

        protected void afterHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) {
            Object objectField;
            Object objCallMethod;
            Object objCallMethod2;
            Object objCallMethod3;
            int i;
            Object[] objArr;
            long jBegin = TraceLoad.begin();
            try {
                if (methodHookParam.args != null && methodHookParam.args.length != 0 && methodHookParam.args[0] != null) {
                    Object obj = methodHookParam.args[0];
                    Object objCallMethod4 = null;
                    try {
                        objectField = XposedHelpers.getObjectField(methodHookParam.thisObject, "itemView");
                    } catch (Throwable th) {
                        TraceLoad.error("MadnessXEngine:5551", th);
                        objectField = null;
                    }
                    try {
                        objCallMethod = XposedHelpers.callMethod(obj, "getShowReadStatus", new Object[0]);
                    } catch (Throwable th2) {
                        TraceLoad.error("MadnessXEngine:5552", th2);
                        objCallMethod = null;
                    }
                    try {
                        objCallMethod2 = XposedHelpers.callMethod(obj, "getReadText", new Object[0]);
                    } catch (Throwable th3) {
                        TraceLoad.error("MadnessXEngine:5553", th3);
                        objCallMethod2 = null;
                    }
                    try {
                        objCallMethod3 = XposedHelpers.callMethod(obj, "getReadStatus", new Object[0]);
                    } catch (Throwable th4) {
                        TraceLoad.error("MadnessXEngine:5554", th4);
                        objCallMethod3 = null;
                    }
                    try {
                        Object objCallMethod5 = XposedHelpers.callMethod(obj, "getVoContentType", new Object[0]);
                        if (objCallMethod5 != null) {
                            objCallMethod4 = XposedHelpers.callMethod(objCallMethod5, "getContent", new Object[0]);
                            try {
                                objArr = MadnessXEngine.actPending.get();
                                MadnessXEngine.actPending.remove();
                                if (objArr != null || objectField == null) {
                                    i = MadnessXEngine.inboxDump;
                                    MadnessXEngine.inboxDump = i + 1;
                                    if (i < 50) {
                                        MadnessXEngine.TLog("inbox bind readPref=" + MadnessXEngine.prefEq("read_time", "1") + " ticksPref=" + MadnessXEngine.prefEq("read_ticks", "1") + " show=" + objCallMethod + " state=" + objCallMethod3 + " readText=" + objCallMethod2 + " activity=" + objCallMethod4);
                                    }
                                } else {
                                    XposedHelpers.callStaticMethod(MadnessXEngine.mtkClass, "replaceInboxActivity", new Object[]{objectField, objArr[0], objArr[1]});
                                    i = MadnessXEngine.inboxDump;
                                    MadnessXEngine.inboxDump = i + 1;
                                    if (i < 50) {
                                        MadnessXEngine.TLog("inbox bind readPref=" + MadnessXEngine.prefEq("read_time", "1") + " ticksPref=" + MadnessXEngine.prefEq("read_ticks", "1") + " show=" + objCallMethod + " state=" + objCallMethod3 + " readText=" + objCallMethod2 + " activity=" + objCallMethod4);
                                    }
                                }
                            } catch (Throwable th5) {
                                TraceLoad.error("MadnessXEngine:5560", th5);
                                MadnessXEngine.alog("postbind: " + th5);
                            }
                        } else {
                            objArr = MadnessXEngine.actPending.get();
                            MadnessXEngine.actPending.remove();
                            if (objArr != null) {
                                i = MadnessXEngine.inboxDump;
                                MadnessXEngine.inboxDump = i + 1;
                                if (i < 50) {
                                    MadnessXEngine.TLog("inbox bind readPref=" + MadnessXEngine.prefEq("read_time", "1") + " ticksPref=" + MadnessXEngine.prefEq("read_ticks", "1") + " show=" + objCallMethod + " state=" + objCallMethod3 + " readText=" + objCallMethod2 + " activity=" + objCallMethod4);
                                }
                            } else {
                                i = MadnessXEngine.inboxDump;
                                MadnessXEngine.inboxDump = i + 1;
                                if (i < 50) {
                                    MadnessXEngine.TLog("inbox bind readPref=" + MadnessXEngine.prefEq("read_time", "1") + " ticksPref=" + MadnessXEngine.prefEq("read_ticks", "1") + " show=" + objCallMethod + " state=" + objCallMethod3 + " readText=" + objCallMethod2 + " activity=" + objCallMethod4);
                                }
                            }
                        }
                    } catch (Throwable th6) {
                        TraceLoad.error("MadnessXEngine:5556", th6);
                    }
                    return;
                }
                TraceLoad.end("MadnessXEngine.InboxReadTime.afterHookedMethod", jBegin);
            } catch (Throwable th7) {
                try {
                    TraceLoad.error("MadnessXEngine:5566", th7);
                    MadnessXEngine.TLog("read time error=" + th7.getClass().getSimpleName() + ":" + th7.getMessage());
                } finally {
                    TraceLoad.end("MadnessXEngine.InboxReadTime.afterHookedMethod", jBegin);
                }
            }
        }

        protected void beforeHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) {
            String str;
            String str2;
            boolean z;
            Object objCallMethod;
            long jBegin = TraceLoad.begin();
            try {
                MadnessXEngine.actPending.remove();
                if (methodHookParam.args == null || methodHookParam.args.length == 0 || methodHookParam.args[0] == null) {
                    str = "MadnessXEngine.InboxReadTime.beforeHookedMethod";
                    MadnessXEngine.alog("prebind: no row arg");
                    str2 = str;
                } else {
                    if (MadnessXEngine.mtkClass == null) {
                        str = "MadnessXEngine.InboxReadTime.beforeHookedMethod";
                        MadnessXEngine.alog("prebind: mtkClass null");
                    } else if (MadnessXEngine.prefEq("net_time", "1")) {
                        Object obj = methodHookParam.args[0];
                        try {
                            Object objCallMethod2 = XposedHelpers.callMethod(obj, "getVoContentType", new Object[0]);
                            if (objCallMethod2 == null) {
                                str = "MadnessXEngine.InboxReadTime.beforeHookedMethod";
                                MadnessXEngine.alog("prebind: line null");
                            } else {
                                try {
                                    Object objCallMethod3 = XposedHelpers.callMethod(objCallMethod2, "getContent", new Object[0]);
                                    if (!(objCallMethod3 instanceof CharSequence) || ((CharSequence) objCallMethod3).length() == 0) {
                                        str = "MadnessXEngine.InboxReadTime.beforeHookedMethod";
                                        str2 = str;
                                    } else {
                                        Method[] methods = objCallMethod2.getClass().getMethods();
                                        int length = methods.length;
                                        int i = 0;
                                        while (true) {
                                            if (i >= length) {
                                                z = MadnessXEngine.DEBUG;
                                                break;
                                            } else {
                                                if ("getActivityStatusLevel".equals(methods[i].getName())) {
                                                    z = true;
                                                    break;
                                                }
                                                i++;
                                            }
                                        }
                                        if (z) {
                                            Object objActivityTypeOf = null;
                                            try {
                                                objCallMethod = XposedHelpers.callMethod(obj, "getInboxUid", new Object[0]);
                                            } catch (Throwable th) {
                                                TraceLoad.error("MadnessXEngine:5531", th);
                                                objCallMethod = null;
                                            }
                                            Long l = objCallMethod == null ? null : MadnessXEngine.activityUidEpoch.get(String.valueOf(objCallMethod));
                                            if (l != null && l.longValue() != 0) {
                                                try {
                                                    objActivityTypeOf = MadnessXEngine.activityTypeOf(XposedHelpers.callMethod(obj, "getActivityStatusTextWithType", new Object[0]));
                                                } catch (Throwable th2) {
                                                    TraceLoad.error("MadnessXEngine:5534", th2);
                                                }
                                                Object objCallStaticMethod = XposedHelpers.callStaticMethod(MadnessXEngine.mtkClass, "decorateActivity", new Object[]{objCallMethod3, objActivityTypeOf, l});
                                                if (objCallStaticMethod instanceof CharSequence) {
                                                    if (objCallStaticMethod != objCallMethod3) {
                                                        try {
                                                            XposedHelpers.callMethod(objCallMethod2, "setContent", new Object[]{objCallStaticMethod});
                                                        } catch (Throwable th3) {
                                                            TraceLoad.error("MadnessXEngine:5537", th3);
                                                            MadnessXEngine.alog("prebind: setContent " + th3);
                                                        }
                                                    }
                                                    MadnessXEngine.actPending.set(new Object[]{objCallMethod3.toString(), objCallStaticMethod});
                                                    MadnessXEngine.alog("prebind: uid=" + objCallMethod + " epoch=" + l + " kind=" + objActivityTypeOf + " -> " + objCallStaticMethod);
                                                } else {
                                                    str = "MadnessXEngine.InboxReadTime.beforeHookedMethod";
                                                    MadnessXEngine.alog("prebind: decorate returned " + objCallStaticMethod + " for " + objCallMethod3);
                                                }
                                                return;
                                            }
                                            str = "MadnessXEngine.InboxReadTime.beforeHookedMethod";
                                            MadnessXEngine.alog("prebind: uid=" + objCallMethod + " no epoch (known=" + MadnessXEngine.activityUidEpoch.size() + ") text=" + objCallMethod3);
                                            str2 = str;
                                        } else {
                                            str2 = "MadnessXEngine.InboxReadTime.beforeHookedMethod";
                                        }
                                    }
                                } catch (Throwable th4) {
                                    TraceLoad.error("MadnessXEngine:5525", th4);
                                    MadnessXEngine.alog("prebind: getContent " + th4);
                                }
                            }
                        } catch (Throwable th5) {
                            TraceLoad.error("MadnessXEngine:5523", th5);
                            MadnessXEngine.alog("prebind: getVoContentType " + th5);
                        }
                    } else {
                        str = "MadnessXEngine.InboxReadTime.beforeHookedMethod";
                        MadnessXEngine.alog("prebind: net_time off");
                    }
                    str2 = str;
                }
                TraceLoad.end(str2, jBegin);
            } catch (Throwable th6) {
                try {
                    TraceLoad.error("MadnessXEngine:5540", th6);
                    int i2 = MadnessXEngine.inboxDump;
                    MadnessXEngine.inboxDump = i2 + 1;
                    if (i2 < 50) {
                        MadnessXEngine.TLog("inbox prebind error=" + th6.getClass().getSimpleName() + ":" + th6.getMessage());
                    }
                } finally {
                    TraceLoad.end("MadnessXEngine.InboxReadTime.beforeHookedMethod", jBegin);
                }
            }
        }
    }

    static final class InboxSeenScope<T extends InboxSeenScope<T>> extends XC_MethodHook<InboxSeenScope<T>> {
        final ClassLoader cl;

        InboxSeenScope(ClassLoader classLoader) {
            this.cl = classLoader;
        }

        protected void afterHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) {
            long jBegin = TraceLoad.begin();
            try {
                MadnessXEngine.seenAt.remove();
                MadnessXEngine.activityAt.remove();
            } finally {
                TraceLoad.end("MadnessXEngine.InboxSeenScope.afterHookedMethod", jBegin);
            }
        }

        protected void beforeHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) {
            String str;
            String str2;
            Object obj;
            Object objCallMethod;
            long jBegin = TraceLoad.begin();
            try {
                MadnessXEngine.seenAt.remove();
                try {
                    if (!MadnessXEngine.prefEq("read_time", "1") || methodHookParam.args == null) {
                        str = "MadnessXEngine.InboxSeenScope.beforeHookedMethod";
                        str2 = str;
                    } else {
                        int i = 0;
                        while (true) {
                            if (i >= methodHookParam.args.length) {
                                obj = null;
                                objCallMethod = null;
                                break;
                            }
                            obj = methodHookParam.args[i];
                            if (obj != null) {
                                try {
                                    objCallMethod = XposedHelpers.callMethod(obj, "getReadStatus", new Object[0]);
                                    break;
                                } catch (Throwable th) {
                                    TraceLoad.error("MadnessXEngine:5588", th);
                                    i++;
                                }
                            }
                            i++;
                        }
                        if (obj == null) {
                            int i2 = MadnessXEngine.inboxDump;
                            MadnessXEngine.inboxDump = i2 + 1;
                            if (i2 < 20) {
                                str = "MadnessXEngine.InboxSeenScope.beforeHookedMethod";
                                MadnessXEngine.RLog("INBOX no VO among args");
                            } else {
                                str = "MadnessXEngine.InboxSeenScope.beforeHookedMethod";
                            }
                            str2 = str;
                        } else if (objCallMethod == null || String.valueOf(objCallMethod).indexOf("SEEN") < 0) {
                            int i3 = MadnessXEngine.inboxDump;
                            MadnessXEngine.inboxDump = i3 + 1;
                            if (i3 < 20) {
                                str = "MadnessXEngine.InboxSeenScope.beforeHookedMethod";
                                MadnessXEngine.RLog("INBOX status=" + objCallMethod + " (not seen) vo=" + obj.getClass().getName());
                            } else {
                                str = "MadnessXEngine.InboxSeenScope.beforeHookedMethod";
                            }
                            str2 = str;
                        } else {
                            String strValueOf = String.valueOf(XposedHelpers.callMethod(XposedHelpers.callMethod(obj, "getExtra", new Object[0]), "getSessionId", new Object[0]));
                            long jLastReadOf = MadnessXEngine.lastReadOf(strValueOf, this.cl);
                            int i4 = MadnessXEngine.inboxDump;
                            MadnessXEngine.inboxDump = i4 + 1;
                            if (i4 < 20) {
                                MadnessXEngine.RLog("INBOX seen sid=" + strValueOf + " status=" + objCallMethod + " epoch=" + jLastReadOf);
                            }
                            if (jLastReadOf > 0) {
                                MadnessXEngine.seenAt.set(Long.valueOf(jLastReadOf));
                                TraceLoad.end("MadnessXEngine.InboxSeenScope.beforeHookedMethod", jBegin);
                                return;
                            }
                            str2 = "MadnessXEngine.InboxSeenScope.beforeHookedMethod";
                        }
                    }
                    TraceLoad.end(str2, jBegin);
                } catch (Throwable th2) {
                    TraceLoad.error("MadnessXEngine:5598", th2);
                    int i5 = MadnessXEngine.inboxDump;
                    MadnessXEngine.inboxDump = i5 + 1;
                    if (i5 < 20) {
                        MadnessXEngine.RLog("INBOX error=" + th2.getClass().getSimpleName() + ":" + th2.getMessage());
                    }
                }
            } catch (Throwable th3) {
                TraceLoad.end("MadnessXEngine.InboxSeenScope.beforeHookedMethod", jBegin);
                throw th3;
            }
        }
    }

    static final class InboxSeenText<Z> extends XC_MethodHook<Map<List<Map<Z, List<Z>>>, Set<Map<Z, Z[]>>>> {
        InboxSeenText() {
        }

        protected void beforeHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) {
            String str;
            long jBegin = TraceLoad.begin();
            try {
                Long l = MadnessXEngine.seenAt.get();
                if (l == null || MadnessXEngine.mtkClass == null || methodHookParam.args == null) {
                    str = "MadnessXEngine.InboxSeenText.beforeHookedMethod";
                } else {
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
                        } else {
                            str = "MadnessXEngine.InboxSeenText.beforeHookedMethod";
                        }
                        return;
                    }
                    str = "MadnessXEngine.InboxSeenText.beforeHookedMethod";
                }
                TraceLoad.end(str, jBegin);
            } catch (Throwable th) {
                try {
                    TraceLoad.error("MadnessXEngine:5649", th);
                    int i3 = MadnessXEngine.inboxDump;
                    MadnessXEngine.inboxDump = i3 + 1;
                    if (i3 < 20) {
                        MadnessXEngine.RLog("INBOX text error=" + th);
                    }
                } finally {
                    TraceLoad.end("MadnessXEngine.InboxSeenText.beforeHookedMethod", jBegin);
                }
            }
        }
    }

    static final class InlineLabelText extends XC_MethodHook<? extends InlineLabelText> {
        InlineLabelText() {
        }

        protected void beforeHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) {
            String str;
            long jBegin = TraceLoad.begin();
            try {
                synchronized (MadnessXEngine.inlineTick) {
                    str = MadnessXEngine.inlineTick.get(methodHookParam.thisObject);
                }
                if (str != null && methodHookParam.args != null && methodHookParam.args.length > 0) {
                    methodHookParam.args[0] = str;
                }
            } catch (Throwable th) {
                try {
                    TraceLoad.error("MadnessXEngine:7164", th);
                } finally {
                    TraceLoad.end("MadnessXEngine.InlineLabelText.beforeHookedMethod", jBegin);
                }
            }
        }
    }

    static final class InlineSlotAttach<A, B extends A & Comparable<B>> extends XC_MethodHook {
        final ClassLoader cl;

        InlineSlotAttach(ClassLoader classLoader) {
            this.cl = classLoader;
        }

        protected void afterHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) {
            String str;
            String str2;
            boolean zEquals;
            long jBegin = TraceLoad.begin();
            try {
                if (methodHookParam.args == null || methodHookParam.args.length < 2) {
                    str = "MadnessXEngine.InlineSlotAttach.afterHookedMethod";
                } else {
                    Object result = methodHookParam.getResult();
                    if (result == null || Boolean.TRUE.equals(XposedHelpers.getObjectField(result, "LIZIZ"))) {
                        String str3 = "MadnessXEngine.InlineSlotAttach.afterHookedMethod";
                        str = str3;
                    } else {
                        Object obj = methodHookParam.args[1];
                        if (obj == null) {
                            str2 = "MadnessXEngine.InlineSlotAttach.afterHookedMethod";
                        } else {
                            if (((MadnessXEngine.prefEq("read_ticks", "1") && MadnessXEngine.prefEq("read_ticks_all", "1")) || MadnessXEngine.mcIsEncMsg(obj)) && Boolean.TRUE.equals(XposedHelpers.callStaticMethod(XposedHelpers.findClass("X.0TNH", this.cl), "LJI", new Object[]{obj}))) {
                                try {
                                    zEquals = Boolean.TRUE.equals(XposedHelpers.callMethod(obj, "isSuccessStatus", new Object[0]));
                                } catch (Throwable th) {
                                    TraceLoad.error("MadnessXEngine:7081", th);
                                    zEquals = true;
                                }
                                if (zEquals) {
                                    methodHookParam.setResult(XposedHelpers.newInstance(XposedHelpers.findClass("X.0TWf", this.cl), new Object[]{XposedHelpers.newInstance(XposedHelpers.findClass("X.04uM", this.cl), new Object[]{Collections.emptySet()}), Boolean.TRUE}));
                                    if (MadnessXEngine.slotDump < 12) {
                                        MadnessXEngine.RLog("SLOTATTACH forced for " + XposedHelpers.callMethod(obj, "getUuid", new Object[0]));
                                    }
                                } else {
                                    str2 = "MadnessXEngine.InlineSlotAttach.afterHookedMethod";
                                }
                                return;
                            }
                            str2 = "MadnessXEngine.InlineSlotAttach.afterHookedMethod";
                        }
                        str = str2;
                    }
                }
                TraceLoad.end(str, jBegin);
            } catch (Throwable th2) {
                try {
                    TraceLoad.error("MadnessXEngine:7087", th2);
                    int i = MadnessXEngine.slotDump;
                    MadnessXEngine.slotDump = 1 + i;
                    if (i < 12) {
                        MadnessXEngine.RLog("SLOTATTACH error=" + th2);
                    }
                } finally {
                    TraceLoad.end("MadnessXEngine.InlineSlotAttach.afterHookedMethod", jBegin);
                }
            }
        }
    }

    static final class InsertDiag extends XC_MethodHook<InsertDiag[][][]> {
        InsertDiag() {
        }

        protected void beforeHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) {
            String str;
            long jBegin = TraceLoad.begin();
            try {
                if (MadnessXEngine.insLog < 8) {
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
                    } else {
                        str = "MadnessXEngine.InsertDiag.beforeHookedMethod";
                    }
                    return;
                }
                str = "MadnessXEngine.InsertDiag.beforeHookedMethod";
                TraceLoad.end(str, jBegin);
            } catch (Throwable th) {
                try {
                    TraceLoad.error("MadnessXEngine:4658", th);
                } finally {
                    TraceLoad.end("MadnessXEngine.InsertDiag.beforeHookedMethod", jBegin);
                }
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
                TraceLoad.error("MadnessXEngine:3435", th);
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
                            try {
                                XposedHelpers.callMethod(obj, "play", new Object[0]);
                                Set<Object> set2 = playing;
                                synchronized (set2) {
                                    try {
                                        set2.add(obj);
                                    } catch (Throwable th) {
                                        throw th;
                                    }
                                }
                            } catch (Throwable th2) {
                                TraceLoad.error("MadnessXEngine:3482", th2);
                            }
                        }
                        str = " feed player(s)";
                        ours = MadnessXEngine.DEBUG;
                        sbAppend = new StringBuilder().append("INTRO hold: resumed ").append(arrayList.size());
                    } catch (Throwable th3) {
                        ours = MadnessXEngine.DEBUG;
                        throw th3;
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
                    try {
                        XposedHelpers.callMethod(obj2, "pause", new Object[0]);
                        Set<Object> set4 = held;
                        synchronized (set4) {
                            try {
                                set4.add(obj2);
                            } catch (Throwable th4) {
                                throw th4;
                            }
                        }
                    } catch (Throwable th5) {
                        TraceLoad.error("MadnessXEngine:3476", th5);
                    }
                }
                str = " feed player(s)";
                ours = MadnessXEngine.DEBUG;
                sbAppend = new StringBuilder().append("INTRO hold: paused ").append(arrayList2.size());
            } catch (Throwable th6) {
                ours = MadnessXEngine.DEBUG;
                throw th6;
            }
            MadnessXEngine.RLog(sbAppend.append(str).toString());
            wasActive = zIntroOn;
        }

        static void startWatch() {
            try {
                Handler handler = new Handler(Looper.getMainLooper());
                handler.postDelayed(new IntroWatch(handler, SystemClock.uptimeMillis()), 150L);
            } catch (Throwable th) {
                TraceLoad.error("MadnessXEngine:3469", th);
            }
        }

        protected void afterHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) {
            boolean zContains;
            boolean z = MadnessXEngine.DEBUG;
            long jBegin = TraceLoad.begin();
            try {
                if (ours || methodHookParam.getThrowable() != null) {
                    TraceLoad.end("MadnessXEngine.IntroHold.afterHookedMethod", jBegin);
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
                    TraceLoad.error("MadnessXEngine:3462", th2);
                }
                TraceLoad.end("MadnessXEngine.IntroHold.afterHookedMethod", jBegin);
            } catch (Throwable th3) {
                TraceLoad.end("MadnessXEngine.IntroHold.afterHookedMethod", jBegin);
                throw th3;
            }
        }

        protected void beforeHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) {
            long jBegin = TraceLoad.begin();
            try {
                if (ours) {
                    TraceLoad.end("MadnessXEngine.IntroHold.beforeHookedMethod", jBegin);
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
                    TraceLoad.error("MadnessXEngine:3446", th);
                }
                TraceLoad.end("MadnessXEngine.IntroHold.beforeHookedMethod", jBegin);
            } catch (Throwable th2) {
                TraceLoad.end("MadnessXEngine.IntroHold.beforeHookedMethod", jBegin);
                throw th2;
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
            long jBegin = TraceLoad.begin();
            try {
                try {
                    IntroHold.onTick();
                } catch (Throwable th) {
                    TraceLoad.error("MadnessXEngine:3494", th);
                }
                if (IntroHold.wasActive || SystemClock.uptimeMillis() - this.t0 < 40000) {
                    this.h.postDelayed(this, 150L);
                }
            } finally {
                TraceLoad.end("MadnessXEngine.IntroWatch.run", jBegin);
            }
        }
    }

    static final class LazyArmCreate extends XC_MethodHook<? extends LazyArmCreate> {
        LazyArmCreate() {
        }

        protected void beforeHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) {
            long jBegin = TraceLoad.begin();
            try {
                ClassLoader classLoader = methodHookParam.thisObject.getClass().getClassLoader();
                MadnessXEngine.armLobby(classLoader);
                MadnessXEngine.armOneTap(classLoader);
            } catch (Throwable th) {
                try {
                    TraceLoad.error("MadnessXEngine:4772", th);
                } finally {
                    TraceLoad.end("MadnessXEngine.LazyArmCreate.beforeHookedMethod", jBegin);
                }
            }
        }
    }

    static final class LiveLaunchProbe<Z> extends XC_MethodHook<Map<List<Map<Z, List<Z>>>, Set<Map<Z, Z[]>>>> {
        LiveLaunchProbe() {
        }

        protected void beforeHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) {
            long jBegin = TraceLoad.begin();
            try {
                if (methodHookParam.args == null) {
                    TraceLoad.end("MadnessXEngine.LiveLaunchProbe.beforeHookedMethod", jBegin);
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
                try {
                    TraceLoad.error("MadnessXEngine:6683", th);
                } finally {
                    TraceLoad.end("MadnessXEngine.LiveLaunchProbe.beforeHookedMethod", jBegin);
                }
            }
        }
    }

    static final class LocNoop<Z> extends XC_MethodHook<Map<List<Map<Z, List<Z>>>, Set<Map<Z, Z[]>>>> {
        LocNoop() {
        }

        protected void beforeHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) {
            long jBegin = TraceLoad.begin();
            try {
                if (MadnessXEngine.blockChecksOn()) {
                    methodHookParam.setResult((Object) null);
                }
            } catch (Throwable th) {
                try {
                    TraceLoad.error("MadnessXEngine:2947", th);
                } finally {
                    TraceLoad.end("MadnessXEngine.LocNoop.beforeHookedMethod", jBegin);
                }
            }
        }
    }

    static final class LocNull extends XC_MethodHook<LocNull[][][]> {
        LocNull() {
        }

        protected void afterHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) {
            long jBegin = TraceLoad.begin();
            try {
                if (MadnessXEngine.blockChecksOn()) {
                    methodHookParam.setResult((Object) null);
                }
            } catch (Throwable th) {
                try {
                    TraceLoad.error("MadnessXEngine:2940", th);
                } finally {
                    TraceLoad.end("MadnessXEngine.LocNull.afterHookedMethod", jBegin);
                }
            }
        }
    }

    static final class LottieAssetRecolor extends XC_MethodHook<? extends LottieAssetRecolor> {
        LottieAssetRecolor() {
        }

        protected void afterHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) {
            String str;
            String str2;
            long jBegin = TraceLoad.begin();
            try {
                if (methodHookParam.args == null || !(methodHookParam.args[0] instanceof String)) {
                    str = "MadnessXEngine.LottieAssetRecolor.afterHookedMethod";
                    str2 = str;
                } else {
                    String str3 = (String) methodHookParam.args[0];
                    if (str3.endsWith(".json") && MadnessXEngine.looksLikeAnim(str3)) {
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
                            } while (j <= 1048576);
                            byte[] byteArray = byteArrayOutputStream.toByteArray();
                            if (j > 1048576) {
                                methodHookParam.setResult(new SequenceInputStream(new ByteArrayInputStream(byteArray), inputStream));
                                str2 = "MadnessXEngine.LottieAssetRecolor.afterHookedMethod";
                            } else {
                                try {
                                    inputStream.close();
                                } catch (Throwable th) {
                                    TraceLoad.error("MadnessXEngine:4038", th);
                                }
                                String strRecolorLottie = MadnessXEngine.recolorLottie(new String(byteArray, "UTF-8"));
                                if (strRecolorLottie != null) {
                                    byteArray = strRecolorLottie.getBytes("UTF-8");
                                }
                                methodHookParam.setResult(new ByteArrayInputStream(byteArray));
                            }
                            return;
                        }
                        str2 = "MadnessXEngine.LottieAssetRecolor.afterHookedMethod";
                    } else {
                        str = "MadnessXEngine.LottieAssetRecolor.afterHookedMethod";
                        str2 = str;
                    }
                }
                TraceLoad.end(str2, jBegin);
            } catch (Throwable th2) {
                try {
                    TraceLoad.error("MadnessXEngine:4042", th2);
                } finally {
                    TraceLoad.end("MadnessXEngine.LottieAssetRecolor.afterHookedMethod", jBegin);
                }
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
                TraceLoad.error("MadnessXEngine:1050", th);
            }
            return arrayList;
        }

        static String decrypt(String str) {
            try {
                if (!marked(str)) {
                    return null;
                }
                byte[] bArrDecode = Base64.decode(str.substring("\u2060\u200b\u2060".length()), 11);
                if (bArrDecode.length < 13) {
                    return null;
                }
                byte[] bArr = new byte[12];
                System.arraycopy(bArrDecode, 0, bArr, 0, 12);
                int length = bArrDecode.length - 12;
                byte[] bArr2 = new byte[length];
                System.arraycopy(bArrDecode, 12, bArr2, 0, length);
                for (SecretKeySpec secretKeySpec : allKeys()) {
                    try {
                        Cipher cipher = Cipher.getInstance("AES/GCM/NoPadding");
                        cipher.init(2, secretKeySpec, new GCMParameterSpec(96, bArr));
                        return new String(cipher.doFinal(bArr2), "UTF-8");
                    } catch (Throwable th) {
                        TraceLoad.error("MadnessXEngine:1096", th);
                    }
                }
                return null;
            } catch (Throwable th2) {
                TraceLoad.error("MadnessXEngine:1097", th2);
            }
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
                TraceLoad.error("MadnessXEngine:1082", th);
                return null;
            }
        }

        static SharedPreferences keyPrefs() {
            try {
                return ((Context) XposedHelpers.callStaticMethod(Class.forName("android.app.ActivityThread"), "currentApplication", new Object[0])).getSharedPreferences("ttmod", 4);
            } catch (Throwable th) {
                TraceLoad.error("MadnessXEngine:1043", th);
                return MadnessXEngine.sp();
            }
        }

        static SecretKeySpec keySpec(String str) {
            try {
                return new SecretKeySpec(MessageDigest.getInstance("SHA-256").digest(str.getBytes("UTF-8")), "AES");
            } catch (Throwable th) {
                TraceLoad.error("MadnessXEngine:1036", th);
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
                TraceLoad.error("MadnessXEngine:1031", th);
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
            long jBegin = TraceLoad.begin();
            try {
                MadnessXEngine.mcEncryptMessage(methodHookParam.getResult());
            } catch (Throwable th) {
                try {
                    TraceLoad.error("MadnessXEngine:1139", th);
                } finally {
                    TraceLoad.end("MadnessXEngine.MadCryptBuild.afterHookedMethod", jBegin);
                }
            }
        }
    }

    static final class MadCryptComposeCtor<Z> extends XC_MethodHook<Map<List<Map<Z, List<Z>>>, Set<Map<Z, Z[]>>>> {
        MadCryptComposeCtor() {
        }

        protected void afterHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) {
            long jBegin = TraceLoad.begin();
            try {
                MadnessXEngine.mcEncTextContent(methodHookParam.thisObject);
            } catch (Throwable th) {
                try {
                    TraceLoad.error("MadnessXEngine:1163", th);
                } finally {
                    TraceLoad.end("MadnessXEngine.MadCryptComposeCtor.afterHookedMethod", jBegin);
                }
            }
        }
    }

    static final class MadCryptGetText extends XC_MethodHook<MadCryptGetText[][][]> {
        MadCryptGetText() {
        }

        protected void afterHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) {
            long jBegin = TraceLoad.begin();
            try {
                Object result = methodHookParam.getResult();
                if (!(result instanceof String) || !MadCrypt.marked((String) result)) {
                    String str = "MadnessXEngine.MadCryptGetText.afterHookedMethod";
                    TraceLoad.end(str, jBegin);
                    return;
                } else {
                    String strDecrypt = MadCrypt.decrypt((String) result);
                    if (strDecrypt != null) {
                        methodHookParam.setResult(strDecrypt);
                    } else {
                        methodHookParam.setResult(MadCrypt.displayForm((String) result));
                    }
                }
            } catch (Throwable th) {
                try {
                    TraceLoad.error("MadnessXEngine:1182", th);
                } finally {
                    TraceLoad.end("MadnessXEngine.MadCryptGetText.afterHookedMethod", jBegin);
                }
            }
        }
    }

    static final class MadCryptSend<Z> extends XC_MethodHook<Map<List<Map<Z, List<Z>>>, Set<Map<Z, Z[]>>>> {
        MadCryptSend() {
        }

        protected void beforeHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) {
            long jBegin = TraceLoad.begin();
            try {
                if (methodHookParam.args != null && methodHookParam.args.length > 0) {
                    MadnessXEngine.mcEncryptMessage(methodHookParam.args[0]);
                }
            } catch (Throwable th) {
                try {
                    TraceLoad.error("MadnessXEngine:1127", th);
                } finally {
                    TraceLoad.end("MadnessXEngine.MadCryptSend.beforeHookedMethod", jBegin);
                }
            }
        }
    }

    static final class MafAdd extends XC_MethodHook<MafAdd[][][]> {
        MafAdd() {
        }

        protected void beforeHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) {
            long jBegin = TraceLoad.begin();
            try {
                if (methodHookParam.args != null && methodHookParam.args.length == 1 && methodHookParam.args[0] != null) {
                    String name = methodHookParam.args[0].getClass().getName();
                    if (name.indexOf("IMUser") >= 0 || name.indexOf("MAFIMUser") >= 0 || name.indexOf("Contact") >= 0) {
                        MadnessXEngine.friendPush(methodHookParam.args[0]);
                    }
                }
            } catch (Throwable th) {
                try {
                    TraceLoad.error("MadnessXEngine:143", th);
                } finally {
                    TraceLoad.end("MadnessXEngine.MafAdd.beforeHookedMethod", jBegin);
                }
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
            long jBegin = TraceLoad.begin();
            try {
                if (this.v.getVisibility() != 0) {
                    this.v.setVisibility(0);
                }
            } catch (Throwable th) {
                try {
                    TraceLoad.error("MadnessXEngine:6776", th);
                } finally {
                    TraceLoad.end("MadnessXEngine.MakeVisible.run", jBegin);
                }
            }
        }
    }

    static final class MessageOperatorGrab<A, B extends A & Comparable<B>> extends XC_MethodHook {
        MessageOperatorGrab() {
        }

        protected void afterHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) {
            long jBegin = TraceLoad.begin();
            try {
                MadnessXEngine.MSG_OPERATOR = methodHookParam.thisObject;
                MadnessXEngine.SLog("MSG_OPERATOR grabbed");
            } catch (Throwable th) {
                try {
                    TraceLoad.error("MadnessXEngine:2514", th);
                } finally {
                    TraceLoad.end("MadnessXEngine.MessageOperatorGrab.afterHookedMethod", jBegin);
                }
            }
        }
    }

    static final class MiscClean<A, B extends A & Comparable<B>> extends XC_MethodHook {
        MiscClean() {
        }

        protected void afterHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) {
            String str;
            long jBegin = TraceLoad.begin();
            try {
                Object result = methodHookParam.getResult();
                if (result instanceof List) {
                    try {
                        MadnessXEngine.lastVideoRef = new WeakReference<>(methodHookParam.thisObject);
                    } catch (Throwable th) {
                        TraceLoad.error("MadnessXEngine:6413", th);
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
                    } else {
                        str = "MadnessXEngine.MiscClean.afterHookedMethod";
                    }
                    return;
                }
                str = "MadnessXEngine.MiscClean.afterHookedMethod";
                TraceLoad.end(str, jBegin);
            } catch (Throwable th2) {
                try {
                    TraceLoad.error("MadnessXEngine:6421", th2);
                } finally {
                    TraceLoad.end("MadnessXEngine.MiscClean.afterHookedMethod", jBegin);
                }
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
                TraceLoad.error("MadnessXEngine:2815", th);
            }
        }
    }

    static final class NativeBlurDismiss<A, B extends A & Comparable<B>> extends XC_MethodHook {
        NativeBlurDismiss() {
        }

        protected void afterHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) {
            long jBegin = TraceLoad.begin();
            try {
                Dialog dialog = (Dialog) methodHookParam.thisObject;
                synchronized (MadnessXEngine.blurDlgs) {
                    if (MadnessXEngine.blurDlgs.remove(dialog) == null) {
                        TraceLoad.end("MadnessXEngine.NativeBlurDismiss.afterHookedMethod", jBegin);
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
                                TraceLoad.error("MadnessXEngine:6202", th);
                            }
                        }
                        MadnessXEngine.blurContentRef = null;
                    }
                }
            } catch (Throwable th2) {
                try {
                    TraceLoad.error("MadnessXEngine:6206", th2);
                } finally {
                    TraceLoad.end("MadnessXEngine.NativeBlurDismiss.afterHookedMethod", jBegin);
                }
            }
        }
    }

    static final class NativeBlurShow<A, B extends A & Comparable<B>> extends XC_MethodHook {
        NativeBlurShow() {
        }

        protected void afterHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) {
            View decorView;
            int iBlurRadiusPx;
            String str;
            boolean zIsCrossWindowBlurEnabled = MadnessXEngine.DEBUG;
            long jBegin = TraceLoad.begin();
            try {
                if (MadnessXEngine.prefEq("iface_blur", "1")) {
                    Dialog dialog = (Dialog) methodHookParam.thisObject;
                    Activity activityActFromCtx = MadnessXEngine.actFromCtx(dialog.getContext());
                    if (activityActFromCtx == null) {
                        str = "MadnessXEngine.NativeBlurShow.afterHookedMethod";
                    } else {
                        Window window = dialog.getWindow();
                        if (window != null) {
                            try {
                                window.clearFlags(2);
                            } catch (Throwable th) {
                                TraceLoad.error("MadnessXEngine:6106", th);
                            }
                            try {
                                window.setDimAmount(0.0f);
                            } catch (Throwable th2) {
                                TraceLoad.error("MadnessXEngine:6107", th2);
                            }
                            try {
                                window.setBackgroundDrawable(new ColorDrawable(1006632960));
                            } catch (Throwable th3) {
                                TraceLoad.error("MadnessXEngine:6108", th3);
                            }
                            try {
                                if (Build.VERSION.SDK_INT >= 31) {
                                    try {
                                        zIsCrossWindowBlurEnabled = activityActFromCtx.getWindowManager().isCrossWindowBlurEnabled();
                                    } catch (Throwable th4) {
                                        TraceLoad.error("MadnessXEngine:6114", th4);
                                    }
                                    if (!zIsCrossWindowBlurEnabled || (iBlurRadiusPx = MadnessXEngine.blurRadiusPx()) <= 0) {
                                        decorView = window.getDecorView();
                                        if (decorView != null) {
                                            decorView.post(new ScrimClear(decorView));
                                            decorView.postDelayed(new ScrimClear(decorView), 150L);
                                            decorView.postDelayed(new ScrimClear(decorView), 400L);
                                            decorView.postDelayed(new ScrimClear(decorView), 800L);
                                        }
                                    } else {
                                        window.addFlags(4);
                                        WindowManager.LayoutParams attributes = window.getAttributes();
                                        try {
                                            attributes.setBlurBehindRadius(iBlurRadiusPx);
                                        } catch (Throwable th5) {
                                            TraceLoad.error("MadnessXEngine:6117", th5);
                                        }
                                        window.setAttributes(attributes);
                                        decorView = window.getDecorView();
                                        if (decorView != null) {
                                            decorView.post(new ScrimClear(decorView));
                                            decorView.postDelayed(new ScrimClear(decorView), 150L);
                                            decorView.postDelayed(new ScrimClear(decorView), 400L);
                                            decorView.postDelayed(new ScrimClear(decorView), 800L);
                                        }
                                    }
                                } else {
                                    decorView = window.getDecorView();
                                    if (decorView != null) {
                                        decorView.post(new ScrimClear(decorView));
                                        decorView.postDelayed(new ScrimClear(decorView), 150L);
                                        decorView.postDelayed(new ScrimClear(decorView), 400L);
                                        decorView.postDelayed(new ScrimClear(decorView), 800L);
                                    }
                                }
                            } catch (Throwable th6) {
                                TraceLoad.error("MadnessXEngine:6119", th6);
                            }
                        }
                    }
                    return;
                }
                str = "MadnessXEngine.NativeBlurShow.afterHookedMethod";
                TraceLoad.end(str, jBegin);
            } catch (Throwable th7) {
                try {
                    TraceLoad.error("MadnessXEngine:6128", th7);
                } finally {
                    TraceLoad.end("MadnessXEngine.NativeBlurShow.afterHookedMethod", jBegin);
                }
            }
        }
    }

    static final class NativeBottomNodeView<Z> extends XC_MethodHook<Map<List<Map<Z, List<Z>>>, Set<Map<Z, Z[]>>>> {
        NativeBottomNodeView() {
        }

        protected void afterHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) {
            long jBegin = TraceLoad.begin();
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
                try {
                    TraceLoad.error("MadnessXEngine:8304", th);
                } finally {
                    TraceLoad.end("MadnessXEngine.NativeBottomNodeView.afterHookedMethod", jBegin);
                }
            }
        }
    }

    static final class NativeBottomTabs extends XC_MethodHook<? extends NativeBottomTabs> {
        NativeBottomTabs() {
        }

        protected void afterHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) {
            long jBegin = TraceLoad.begin();
            try {
                Object result = methodHookParam.getResult();
                if (result != null && MadnessXEngine.mtkClass != null) {
                    XposedHelpers.callStaticMethod(MadnessXEngine.mtkClass, "applyLiquidBarNative", new Object[]{result});
                }
            } catch (Throwable th) {
                try {
                    TraceLoad.error("MadnessXEngine:8227", th);
                } finally {
                    TraceLoad.end("MadnessXEngine.NativeBottomTabs.afterHookedMethod", jBegin);
                }
            }
        }
    }

    static final class NativeDateKeep extends XC_MethodHook<NativeDateKeep[][][]> {
        NativeDateKeep() {
        }

        protected void beforeHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) {
            String str;
            String str2;
            Long l;
            long jBegin = TraceLoad.begin();
            try {
                if (methodHookParam.args == null || methodHookParam.args.length == 0 || !(methodHookParam.args[0] instanceof CharSequence)) {
                    str = "MadnessXEngine.NativeDateKeep.beforeHookedMethod";
                    str2 = str;
                } else {
                    synchronized (MadnessXEngine.nativeDateViews) {
                        l = MadnessXEngine.nativeDateViews.get(methodHookParam.thisObject);
                    }
                    if (l == null || l.longValue() <= 0) {
                        str = "MadnessXEngine.NativeDateKeep.beforeHookedMethod";
                        str2 = str;
                    } else {
                        String strTrim = methodHookParam.args[0].toString().trim();
                        if (strTrim.length() != 0) {
                            String str3 = (strTrim.startsWith("·") ? "· " : "") + MadnessXEngine.fmtVideoDate(l.longValue());
                            if (!strTrim.equals(str3)) {
                                methodHookParam.args[0] = str3;
                            }
                            return;
                        }
                        str2 = "MadnessXEngine.NativeDateKeep.beforeHookedMethod";
                    }
                }
                TraceLoad.end(str2, jBegin);
            } catch (Throwable th) {
                try {
                    TraceLoad.error("MadnessXEngine:6928", th);
                } finally {
                    TraceLoad.end("MadnessXEngine.NativeDateKeep.beforeHookedMethod", jBegin);
                }
            }
        }
    }

    static final class NativeReadFactory<Z> extends XC_MethodHook<Map<List<Map<Z, List<Z>>>, Set<Map<Z, Z[]>>>> {
        NativeReadFactory() {
        }

        protected void afterHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) {
            String str;
            String str2;
            long jBegin = TraceLoad.begin();
            try {
                if (methodHookParam.args == null || methodHookParam.args.length < 2 || methodHookParam.args[1] == null || methodHookParam.getResult() == null) {
                    str = "MadnessXEngine.NativeReadFactory.afterHookedMethod";
                } else {
                    Object obj = methodHookParam.args[1];
                    Object result = methodHookParam.getResult();
                    Object objFieldValueOfType = MadnessXEngine.fieldValueOfType(result, "X.04tt");
                    if (objFieldValueOfType == null) {
                        str = "MadnessXEngine.NativeReadFactory.afterHookedMethod";
                    } else {
                        boolean zFirstBooleanField = MadnessXEngine.firstBooleanField(objFieldValueOfType);
                        String strValueOf = String.valueOf(XposedHelpers.callMethod(obj, "getUuid", new Object[0]));
                        if (strValueOf.length() != 0 && !"null".equals(strValueOf)) {
                            if (MadnessXEngine.firstBooleanField(result)) {
                                MadnessXEngine.nativeReadByUuid.put(strValueOf, Boolean.valueOf(zFirstBooleanField));
                                int i = MadnessXEngine.readFactoryDump;
                                MadnessXEngine.readFactoryDump = i + 1;
                                if (i < 40) {
                                    MadnessXEngine.TLog("native receipt uuid=" + strValueOf + " read=" + zFirstBooleanField + " assemble=true");
                                }
                                WeakReference<View> weakReference = MadnessXEngine.messageRootByUuid.get(strValueOf);
                                String str3 = null;
                                View view = weakReference == null ? null : weakReference.get();
                                if (view != null) {
                                    synchronized (MadnessXEngine.currentMessageByRoot) {
                                        str2 = MadnessXEngine.currentMessageByRoot.get(view);
                                    }
                                    str3 = str2;
                                }
                                if (view != null && strValueOf.equals(str3) && MadnessXEngine.mtkClass != null) {
                                    XposedHelpers.callStaticMethod(MadnessXEngine.mtkClass, "drawNativeMessageCheck", new Object[]{view, Boolean.TRUE, Boolean.valueOf(zFirstBooleanField), 2});
                                }
                            } else {
                                MadnessXEngine.nativeReadByUuid.remove(strValueOf);
                                str = "MadnessXEngine.NativeReadFactory.afterHookedMethod";
                            }
                            return;
                        }
                        str = "MadnessXEngine.NativeReadFactory.afterHookedMethod";
                    }
                }
                TraceLoad.end(str, jBegin);
            } catch (Throwable th) {
                try {
                    TraceLoad.error("MadnessXEngine:5093", th);
                    int i2 = MadnessXEngine.readFactoryDump;
                    MadnessXEngine.readFactoryDump = i2 + 1;
                    if (i2 < 40) {
                        MadnessXEngine.TLog("native receipt factory error=" + th.getClass().getSimpleName() + ":" + th.getMessage());
                    }
                } finally {
                    TraceLoad.end("MadnessXEngine.NativeReadFactory.afterHookedMethod", jBegin);
                }
            }
        }
    }

    static final class NativeSearchIcon extends XC_MethodHook<NativeSearchIcon[][][]> {
        NativeSearchIcon() {
        }

        protected void afterHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) {
            long jBegin = TraceLoad.begin();
            try {
                MadnessXEngine.mountNativeSearchIcon(methodHookParam.getResult(), "inflated");
            } catch (Throwable th) {
                try {
                    TraceLoad.error("MadnessXEngine:8208", th);
                    MadnessXEngine.MDbg("MadnessXEngine: ghost shortcut mount failed " + th);
                } finally {
                    TraceLoad.end("MadnessXEngine.NativeSearchIcon.afterHookedMethod", jBegin);
                }
            }
        }
    }

    static final class NativeSearchSlot extends XC_MethodHook<NativeSearchSlot[][][]> {
        NativeSearchSlot() {
        }

        protected void afterHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) {
            long jBegin = TraceLoad.begin();
            try {
                if (methodHookParam.args != null && methodHookParam.args.length >= 2 && (methodHookParam.args[0] instanceof Number) && ((Number) methodHookParam.args[0]).intValue() == 4) {
                    MadnessXEngine.mountNativeSearchIcon(methodHookParam.getResult(), "slot4");
                    return;
                }
                TraceLoad.end("MadnessXEngine.NativeSearchSlot.afterHookedMethod", jBegin);
            } catch (Throwable th) {
                try {
                    TraceLoad.error("MadnessXEngine:8197", th);
                    MadnessXEngine.MDbg("MadnessXEngine: native search slot failed " + th);
                } finally {
                    TraceLoad.end("MadnessXEngine.NativeSearchSlot.afterHookedMethod", jBegin);
                }
            }
        }
    }

    static final class NativeTabAttachListener<Z> extends Object<Map<List<Map<Z, List<Z>>>, Set<Map<Z, Z[]>>>> implements View.OnAttachStateChangeListener {
        NativeTabAttachListener() {
        }

        @Override
        public void onViewAttachedToWindow(View view) {
            long jBegin = TraceLoad.begin();
            try {
                MadnessXEngine.dispatchNativeBottomParent(view);
            } finally {
                TraceLoad.end("MadnessXEngine.NativeTabAttachListener.onViewAttachedToWindow", jBegin);
            }
        }

        @Override
        public void onViewDetachedFromWindow(View view) {
            TraceLoad.end("MadnessXEngine.NativeTabAttachListener.onViewDetachedFromWindow", TraceLoad.begin());
        }
    }

    static final class NativeTitleText<Z> extends XC_MethodHook<Map<List<Map<Z, List<Z>>>, Set<Map<Z, Z[]>>>> {
        NativeTitleText() {
        }

        protected void beforeHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) {
            String str;
            long jBegin = TraceLoad.begin();
            try {
                if (MadnessXEngine.mtkClass != null && methodHookParam.args != null && methodHookParam.args.length != 0 && (methodHookParam.args[0] instanceof CharSequence)) {
                    if (Boolean.TRUE.equals(MadnessXEngine.nativeTitleOnline.get(methodHookParam.thisObject))) {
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
                            TraceLoad.error("MadnessXEngine:5452", th);
                        }
                        methodHookParam.args[0] = charSequence;
                    } else {
                        str = "MadnessXEngine.NativeTitleText.beforeHookedMethod";
                    }
                    return;
                }
                str = "MadnessXEngine.NativeTitleText.beforeHookedMethod";
                TraceLoad.end(str, jBegin);
            } catch (Throwable th2) {
                try {
                    TraceLoad.error("MadnessXEngine:5454", th2);
                    MadnessXEngine.TLog("native title text error=" + th2.getClass().getSimpleName() + ":" + th2.getMessage());
                } finally {
                    TraceLoad.end("MadnessXEngine.NativeTitleText.beforeHookedMethod", jBegin);
                }
            }
        }
    }

    static final class NativeTranslateComment<A, B extends A & Comparable<B>> extends XC_MethodHook {
        NativeTranslateComment() {
        }

        protected void afterHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) {
            String str;
            long jBegin = TraceLoad.begin();
            try {
                if (MadnessXEngine.prefBool("comment_translate") && methodHookParam.args != null && methodHookParam.args.length != 0 && methodHookParam.args[0] != null) {
                    Object objCallMethod = XposedHelpers.callMethod(methodHookParam.args[0], "getCid", new Object[0]);
                    String string = objCallMethod == null ? null : objCallMethod.toString();
                    if (string == null || string.length() == 0) {
                        str = "MadnessXEngine.NativeTranslateComment.afterHookedMethod";
                    } else {
                        synchronized (MadnessXEngine.nativeXlateCids) {
                            MadnessXEngine.nativeXlateCids.put(methodHookParam.thisObject, string);
                        }
                        MadnessXEngine.XLog("comment-bind owner=" + methodHookParam.thisObject.getClass().getName() + " cid=" + string);
                        MadnessXEngine.fireTranslate(methodHookParam.thisObject, 0L);
                        MadnessXEngine.fireTranslate(methodHookParam.thisObject, 180L);
                        MadnessXEngine.fireTranslate(methodHookParam.thisObject, 600L);
                    }
                    return;
                }
                str = "MadnessXEngine.NativeTranslateComment.afterHookedMethod";
                TraceLoad.end(str, jBegin);
            } catch (Throwable th) {
                try {
                    TraceLoad.error("MadnessXEngine:3234", th);
                    MadnessXEngine.XLog("comment-bind error " + th.getClass().getSimpleName() + ":" + th.getMessage());
                } finally {
                    TraceLoad.end("MadnessXEngine.NativeTranslateComment.afterHookedMethod", jBegin);
                }
            }
        }
    }

    static final class NativeTranslateListener<Z> extends XC_MethodHook<Map<List<Map<Z, List<Z>>>, Set<Map<Z, Z[]>>>> {
        NativeTranslateListener() {
        }

        protected void afterHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) {
            long jBegin = TraceLoad.begin();
            try {
                if (MadnessXEngine.prefBool("comment_translate") && methodHookParam.args != null && methodHookParam.args.length != 0 && methodHookParam.args[0] != null) {
                    Object obj = methodHookParam.args[0];
                    String strCidOf = MadnessXEngine.cidOf(obj);
                    synchronized (MadnessXEngine.nativeXlateListeners) {
                        MadnessXEngine.nativeXlateListeners.put(methodHookParam.thisObject, obj);
                    }
                    synchronized (MadnessXEngine.nativeXlateCids) {
                        try {
                            if (strCidOf != null) {
                                MadnessXEngine.nativeXlateCids.put(methodHookParam.thisObject, strCidOf);
                            } else {
                                strCidOf = MadnessXEngine.nativeXlateCids.get(methodHookParam.thisObject);
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                    MadnessXEngine.XLog("bind owner=" + methodHookParam.thisObject.getClass().getName() + " listener=" + obj.getClass().getName() + " nativeCid=" + strCidOf);
                    MadnessXEngine.fireTranslate(methodHookParam.thisObject, 0L);
                    MadnessXEngine.fireTranslate(methodHookParam.thisObject, 200L);
                    MadnessXEngine.fireTranslate(methodHookParam.thisObject, 700L);
                    MadnessXEngine.fireTranslate(methodHookParam.thisObject, 1600L);
                    return;
                }
                TraceLoad.end("MadnessXEngine.NativeTranslateListener.afterHookedMethod", jBegin);
            } catch (Throwable th2) {
                try {
                    TraceLoad.error("MadnessXEngine:3203", th2);
                } finally {
                    TraceLoad.end("MadnessXEngine.NativeTranslateListener.afterHookedMethod", jBegin);
                }
            }
        }
    }

    static final class NativeTranslateRun implements Runnable {
        final Object owner;

        NativeTranslateRun(Object obj) {
            this.owner = obj;
        }

        @Override
        public void run() {
            Object obj;
            String str;
            Object obj2;
            String str2;
            String str3;
            String str4;
            long jBegin = TraceLoad.begin();
            try {
                if (MadnessXEngine.prefBool("comment_translate")) {
                    Object obj3 = this.owner;
                    if (!(obj3 instanceof View) || ((View) obj3).isShown()) {
                        synchronized (MadnessXEngine.nativeXlateListeners) {
                            obj = MadnessXEngine.nativeXlateListeners.get(this.owner);
                        }
                        if (obj == null) {
                            str2 = "MadnessXEngine.NativeTranslateRun.run";
                        } else {
                            synchronized (MadnessXEngine.nativeXlateCids) {
                                str = MadnessXEngine.nativeXlateCids.get(this.owner);
                            }
                            if (str != null && MadnessXEngine.XLATE_DONE.contains(str)) {
                                str3 = "MadnessXEngine.NativeTranslateRun.run";
                            } else if (str == null && MadnessXEngine.XLATE_LISTENER_DONE.containsKey(obj)) {
                                str3 = "MadnessXEngine.NativeTranslateRun.run";
                            } else {
                                synchronized (MadnessXEngine.nativeXlateStates) {
                                    obj2 = MadnessXEngine.nativeXlateStates.get(this.owner);
                                }
                                String strCidOf = MadnessXEngine.cidOf(obj2);
                                String strXlatePhase = MadnessXEngine.xlatePhase(obj2);
                                if (MadnessXEngine.xlateIdle(obj2)) {
                                    XposedHelpers.callMethod(obj, "LIZ", new Object[]{Boolean.TRUE});
                                    if (str != null) {
                                        MadnessXEngine.XLATE_DONE.add(str);
                                    } else {
                                        MadnessXEngine.XLATE_LISTENER_DONE.put(obj, Boolean.TRUE);
                                    }
                                    MadnessXEngine.XLog("fired cid=" + str + " listenerToken=" + System.identityHashCode(obj) + " phase=" + strXlatePhase + " stateCid=" + strCidOf);
                                    return;
                                }
                                MadnessXEngine.XLog("skip native-state cid=" + str + " phase=" + strXlatePhase);
                                str2 = "MadnessXEngine.NativeTranslateRun.run";
                            }
                            str2 = str3;
                        }
                    } else {
                        str4 = "MadnessXEngine.NativeTranslateRun.run";
                    }
                    TraceLoad.end(str2, jBegin);
                }
                str4 = "MadnessXEngine.NativeTranslateRun.run";
                str2 = str4;
                TraceLoad.end(str2, jBegin);
            } catch (Throwable th) {
                try {
                    TraceLoad.error("MadnessXEngine:3269", th);
                    MadnessXEngine.XLog("fire error " + th.getClass().getSimpleName() + ":" + th.getMessage());
                } finally {
                    TraceLoad.end("MadnessXEngine.NativeTranslateRun.run", jBegin);
                }
            }
        }
    }

    static final class NativeTranslateState<T extends NativeTranslateState<T>> extends XC_MethodHook<NativeTranslateState<T>> {
        NativeTranslateState() {
        }

        protected void afterHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) {
            long jBegin = TraceLoad.begin();
            try {
                if (MadnessXEngine.prefBool("comment_translate") && methodHookParam.args != null && methodHookParam.args.length != 0 && methodHookParam.args[0] != null) {
                    synchronized (MadnessXEngine.nativeXlateStates) {
                        MadnessXEngine.nativeXlateStates.put(methodHookParam.thisObject, methodHookParam.args[0]);
                    }
                    MadnessXEngine.XLog("state owner=" + methodHookParam.thisObject.getClass().getName() + " phase=" + MadnessXEngine.xlatePhase(methodHookParam.args[0]) + " cid=" + MadnessXEngine.cidOf(methodHookParam.args[0]));
                    MadnessXEngine.fireTranslate(methodHookParam.thisObject, 0L);
                    MadnessXEngine.fireTranslate(methodHookParam.thisObject, 250L);
                    return;
                }
                TraceLoad.end("MadnessXEngine.NativeTranslateState.afterHookedMethod", jBegin);
            } catch (Throwable th) {
                try {
                    TraceLoad.error("MadnessXEngine:3217", th);
                } finally {
                    TraceLoad.end("MadnessXEngine.NativeTranslateState.afterHookedMethod", jBegin);
                }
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
            String str;
            String str2;
            boolean z = MadnessXEngine.DEBUG;
            long jBegin = TraceLoad.begin();
            try {
                MadnessXEngine.loadNetCfg();
                Object objCallMethod2 = XposedHelpers.callMethod(methodHookParam.thisObject, "request", new Object[0]);
                if (objCallMethod2 != null && (objCallMethod = XposedHelpers.callMethod(objCallMethod2, "getUrl", new Object[0])) != null) {
                    String string = objCallMethod.toString();
                    String lowerCase = string.toLowerCase();
                    if (MadnessXEngine.blockProfile || MadnessXEngine.blockOnline || MadnessXEngine.blockRead) {
                        if ((MadnessXEngine.blockProfile && string.contains("/user/profile/view_record/add")) || ((MadnessXEngine.blockOnline && string.contains("/activity_status/report")) || (MadnessXEngine.blockRead && lowerCase.contains("mark_read") && (lowerCase.contains("conversation") || lowerCase.contains("stranger"))))) {
                            z = true;
                        }
                        if (z) {
                            MadnessXEngine.MDbg("MadnessXEngine: BLOCKED view-report " + string);
                            if (this.enqueue) {
                                methodHookParam.setResult((Object) null);
                            } else {
                                methodHookParam.setThrowable(new IOException("blocked by Madness"));
                            }
                            return;
                        }
                        str = "MadnessXEngine.NetBlock.beforeHookedMethod";
                    } else {
                        str2 = "MadnessXEngine.NetBlock.beforeHookedMethod";
                    }
                    TraceLoad.end(str2, jBegin);
                }
                str = "MadnessXEngine.NetBlock.beforeHookedMethod";
                str2 = str;
                TraceLoad.end(str2, jBegin);
            } catch (Throwable th) {
                try {
                    TraceLoad.error("MadnessXEngine:4152", th);
                } finally {
                    TraceLoad.end("MadnessXEngine.NetBlock.beforeHookedMethod", jBegin);
                }
            }
        }
    }

    static final class NoMuteAudio extends XC_MethodHook<NoMuteAudio[][][]> {
        NoMuteAudio() {
        }

        protected void afterHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) {
            long jBegin = TraceLoad.begin();
            try {
                if (!MadnessXEngine.unlockDownloadOn()) {
                    TraceLoad.end("MadnessXEngine.NoMuteAudio.afterHookedMethod", jBegin);
                    return;
                }
                if (Boolean.TRUE.equals(methodHookParam.getResult())) {
                    methodHookParam.setResult(Boolean.FALSE);
                }
                TraceLoad.end("MadnessXEngine.NoMuteAudio.afterHookedMethod", jBegin);
            } catch (Throwable th) {
                TraceLoad.end("MadnessXEngine.NoMuteAudio.afterHookedMethod", jBegin);
                throw th;
            }
        }
    }

    static final class NoSecureFlag<Z> extends XC_MethodHook<Map<List<Map<Z, List<Z>>>, Set<Map<Z, Z[]>>>> {
        NoSecureFlag() {
        }

        protected void beforeHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) {
            long jBegin = TraceLoad.begin();
            try {
                if (MadnessXEngine.prefEq("allow_screenshot", "1") && methodHookParam.args != null && methodHookParam.args.length != 0) {
                    if (methodHookParam.args.length == 2) {
                        methodHookParam.args[0] = Integer.valueOf(((Integer) methodHookParam.args[0]).intValue() & (-8193));
                    } else if ((((Integer) methodHookParam.args[0]).intValue() & 8192) != 0) {
                        methodHookParam.setResult((Object) null);
                    }
                    return;
                }
                TraceLoad.end("MadnessXEngine.NoSecureFlag.beforeHookedMethod", jBegin);
            } catch (Throwable th) {
                try {
                    TraceLoad.error("MadnessXEngine:5403", th);
                } finally {
                    TraceLoad.end("MadnessXEngine.NoSecureFlag.beforeHookedMethod", jBegin);
                }
            }
        }
    }

    static final class NoSecureSurface<Z> extends XC_MethodHook<Map<List<Map<Z, List<Z>>>, Set<Map<Z, Z[]>>>> {
        NoSecureSurface() {
        }

        protected void beforeHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) {
            long jBegin = TraceLoad.begin();
            try {
                if (MadnessXEngine.prefEq("allow_screenshot", "1") && methodHookParam.args != null && methodHookParam.args.length > 0) {
                    methodHookParam.args[0] = Boolean.FALSE;
                }
            } catch (Throwable th) {
                try {
                    TraceLoad.error("MadnessXEngine:5412", th);
                } finally {
                    TraceLoad.end("MadnessXEngine.NoSecureSurface.beforeHookedMethod", jBegin);
                }
            }
        }
    }

    static final class NoShrink<Z> extends XC_MethodHook<Map<List<Map<Z, List<Z>>>, Set<Map<Z, Z[]>>>> {
        NoShrink() {
        }

        protected void beforeHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) {
            String str;
            long jBegin = TraceLoad.begin();
            try {
                if (MadnessXEngine.cmtOpen) {
                    if (methodHookParam.args == null || methodHookParam.args.length == 0 || !(methodHookParam.args[0] instanceof Number)) {
                        str = "MadnessXEngine.NoShrink.beforeHookedMethod";
                    } else {
                        if (((Number) methodHookParam.args[0]).floatValue() < 0.999f && (methodHookParam.thisObject instanceof View)) {
                            View view = (View) methodHookParam.thisObject;
                            int width = view.getWidth();
                            int height = view.getHeight();
                            DisplayMetrics displayMetrics = view.getResources().getDisplayMetrics();
                            if (width < displayMetrics.widthPixels * 0.8f || height < displayMetrics.heightPixels * 0.8f) {
                                str = "MadnessXEngine.NoShrink.beforeHookedMethod";
                            } else {
                                methodHookParam.args[0] = Float.valueOf(1.0f);
                            }
                            return;
                        }
                        str = "MadnessXEngine.NoShrink.beforeHookedMethod";
                    }
                    TraceLoad.end(str, jBegin);
                }
                str = "MadnessXEngine.NoShrink.beforeHookedMethod";
                TraceLoad.end(str, jBegin);
            } catch (Throwable th) {
                try {
                    TraceLoad.error("MadnessXEngine:6346", th);
                } finally {
                    TraceLoad.end("MadnessXEngine.NoShrink.beforeHookedMethod", jBegin);
                }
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
            long jBegin = TraceLoad.begin();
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
                    TraceLoad.error("MadnessXEngine:6445", th);
                }
                if (strFirstUrl2 != null) {
                    try {
                        if (strFirstUrl2.contains(".mp3")) {
                            MadnessXEngine.lastMp3 = strFirstUrl2;
                        } else if (strFirstUrl != null && strFirstUrl.contains(".mp3")) {
                            MadnessXEngine.lastMp3 = strFirstUrl;
                        }
                    } catch (Throwable th2) {
                        TraceLoad.error("MadnessXEngine:6447", th2);
                    }
                    if (strFirstUrl2 != null && !strFirstUrl2.equals(strFirstUrl)) {
                        methodHookParam.setResult(objBitRateBest);
                        if (result != null && result != objBitRateBest) {
                            MadnessXEngine.swapField(methodHookParam.thisObject, result, objBitRateBest);
                            MadnessXEngine.copyUrls(objBitRateBest, result);
                        }
                    }
                } else {
                    if (strFirstUrl != null) {
                        MadnessXEngine.lastMp3 = strFirstUrl;
                    }
                    if (strFirstUrl2 != null) {
                        methodHookParam.setResult(objBitRateBest);
                        if (result != null) {
                            MadnessXEngine.swapField(methodHookParam.thisObject, result, objBitRateBest);
                            MadnessXEngine.copyUrls(objBitRateBest, result);
                        }
                    }
                }
            } catch (Throwable th3) {
                try {
                    TraceLoad.error("MadnessXEngine:6455", th3);
                } finally {
                    TraceLoad.end("MadnessXEngine.NoWatermark.afterHookedMethod", jBegin);
                }
            }
        }
    }

    static final class NotDetectedCheck<T extends NotDetectedCheck<T>> extends XC_MethodHook<NotDetectedCheck<T>> {
        NotDetectedCheck() {
        }

        protected void beforeHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) {
            long jBegin = TraceLoad.begin();
            try {
                if (MadnessXEngine.blockChecksOn()) {
                    methodHookParam.setResult("not_detected");
                }
            } finally {
                TraceLoad.end("MadnessXEngine.NotDetectedCheck.beforeHookedMethod", jBegin);
            }
        }
    }

    static final class NotifDecrypt extends XC_MethodHook<NotifDecrypt[][][]> {
        NotifDecrypt() {
        }

        protected void beforeHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) {
            long jBegin = TraceLoad.begin();
            try {
                if (methodHookParam.args != null) {
                    for (Object obj : methodHookParam.args) {
                        if (obj instanceof Notification) {
                            MadnessXEngine.mcFixNotification((Notification) obj, 0);
                        }
                    }
                }
            } catch (Throwable th) {
                try {
                    TraceLoad.error("MadnessXEngine:1233", th);
                } finally {
                    TraceLoad.end("MadnessXEngine.NotifDecrypt.beforeHookedMethod", jBegin);
                }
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
                TraceLoad.error("MadnessXEngine:3692", th);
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
            long jBegin = TraceLoad.begin();
            try {
                if (this.isBool) {
                    methodHookParam.setResult(Boolean.FALSE);
                } else {
                    methodHookParam.setResult((Object) null);
                }
            } catch (Throwable th) {
                try {
                    TraceLoad.error("MadnessXEngine:4793", th);
                } finally {
                    TraceLoad.end("MadnessXEngine.OneTapKill.beforeHookedMethod", jBegin);
                }
            }
        }
    }

    static final class PanelShow extends XC_MethodHook<PanelShow[][][]> {
        PanelShow() {
        }

        protected void afterHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) {
            long jBegin = TraceLoad.begin();
            try {
                MadnessXEngine.lpCtrl = new WeakReference<>(methodHookParam.thisObject);
            } finally {
                TraceLoad.end("MadnessXEngine.PanelShow.afterHookedMethod", jBegin);
            }
        }
    }

    static final class PeekTask implements Runnable {
        final String uid;

        PeekTask(String str) {
            this.uid = str;
        }

        @Override
        public void run() {
            Set<String> set;
            String str;
            long jBegin = TraceLoad.begin();
            long jNewestRepostTime = 0;
            try {
                try {
                    jNewestRepostTime = MadnessXEngine.newestRepostTime(RepostPeek.cl, this.uid);
                    if (jNewestRepostTime > 100000000000L) {
                        jNewestRepostTime /= 1000;
                    }
                    MadnessXEngine.RLog("PEEK uid=" + this.uid + " -> " + jNewestRepostTime);
                    RepostPeek.cache.put(this.uid, new long[]{jNewestRepostTime, System.currentTimeMillis()});
                    set = RepostPeek.inFlight;
                    str = this.uid;
                } catch (Throwable th) {
                    try {
                        TraceLoad.error("MadnessXEngine:3606", th);
                        MadnessXEngine.RLog("PEEK uid=" + this.uid + " failed=" + th);
                        RepostPeek.cache.put(this.uid, new long[]{jNewestRepostTime, System.currentTimeMillis()});
                        set = RepostPeek.inFlight;
                        str = this.uid;
                    } catch (Throwable th2) {
                        RepostPeek.cache.put(this.uid, new long[]{jNewestRepostTime, System.currentTimeMillis()});
                        RepostPeek.inFlight.remove(this.uid);
                        throw th2;
                    }
                }
                set.remove(str);
                TraceLoad.end("MadnessXEngine.PeekTask.run", jBegin);
            } catch (Throwable th3) {
                TraceLoad.end("MadnessXEngine.PeekTask.run", jBegin);
                throw th3;
            }
        }
    }

    static final class PhotoDetailLife<A, B extends A & Comparable<B>> extends XC_MethodHook {
        final boolean enter;

        PhotoDetailLife(boolean z) {
            this.enter = z;
        }

        protected void afterHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) {
            long jBegin = TraceLoad.begin();
            try {
                if (this.enter && (methodHookParam.thisObject instanceof Activity)) {
                    MadnessXEngine.photoDetailActivity = new WeakReference<>((Activity) methodHookParam.thisObject);
                } else {
                    MadnessXEngine.photoDetailActivity = null;
                }
            } finally {
                TraceLoad.end("MadnessXEngine.PhotoDetailLife.afterHookedMethod", jBegin);
            }
        }
    }

    static final class PhotoListClean<T extends PhotoListClean<T>> extends XC_MethodHook<PhotoListClean<T>> {
        PhotoListClean() {
        }

        protected void afterHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) {
            long jBegin = TraceLoad.begin();
            try {
                Object result = methodHookParam.getResult();
                if (result == null) {
                    TraceLoad.end("MadnessXEngine.PhotoListClean.afterHookedMethod", jBegin);
                    return;
                }
                if (result instanceof List) {
                    Iterator it = ((List) result).iterator();
                    while (it.hasNext()) {
                        MadnessXEngine.cleanPhotoModel(it.next());
                    }
                } else {
                    MadnessXEngine.cleanPhotoModel(result);
                }
            } catch (Throwable th) {
                try {
                    TraceLoad.error("MadnessXEngine:4605", th);
                } finally {
                    TraceLoad.end("MadnessXEngine.PhotoListClean.afterHookedMethod", jBegin);
                }
            }
        }
    }

    static final class PlusRqAlbum extends XC_MethodHook<? extends PlusRqAlbum> {
        final ClassLoader cl;
        final Field items;
        final Class<?> state;

        PlusRqAlbum(ClassLoader classLoader, Field field) {
            this.cl = classLoader;
            this.items = field;
            this.state = XposedHelpers.findClass("com.ss.android.ugc.aweme.im.strategy.businessconfig.PlusPanelItemState", classLoader);
        }

        protected void afterHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) {
            String str;
            Object obj;
            int i;
            String str2;
            long jBegin = TraceLoad.begin();
            try {
                if (methodHookParam.hasThrowable() || methodHookParam.args[0] == null) {
                    str = "MadnessXEngine.PlusRqAlbum.afterHookedMethod";
                } else {
                    Object result = methodHookParam.getResult();
                    if (result instanceof List) {
                        Object obj2 = this.items.get(methodHookParam.args[0]);
                        if (obj2 instanceof List) {
                            List list = (List) obj2;
                            Iterator it = list.iterator();
                            while (true) {
                                if (!it.hasNext()) {
                                    Iterator it2 = ((List) result).iterator();
                                    do {
                                        if (!it2.hasNext()) {
                                            ArrayList arrayList = new ArrayList();
                                            arrayList.addAll((List) result);
                                            Iterator it3 = arrayList.iterator();
                                            boolean z = MadnessXEngine.DEBUG;
                                            boolean z2 = MadnessXEngine.DEBUG;
                                            while (it3.hasNext()) {
                                                int intField = XposedHelpers.getIntField(it3.next(), "type");
                                                if (intField == 1) {
                                                    z = true;
                                                }
                                                if (intField == 2) {
                                                    z2 = true;
                                                }
                                            }
                                            Object objectField = null;
                                            if (list != null) {
                                                obj = null;
                                                i = 0;
                                                for (Object obj3 : list) {
                                                    if (obj3 != null) {
                                                        int intField2 = XposedHelpers.getIntField(obj3, "type");
                                                        if (intField2 == 2) {
                                                            obj = obj3;
                                                        }
                                                        if ((intField2 == 1 && !z) || (intField2 == 2 && !z2)) {
                                                            arrayList.add(0, obj3);
                                                            i++;
                                                            if (intField2 == 1) {
                                                                z = true;
                                                            } else {
                                                                z2 = true;
                                                            }
                                                        }
                                                    }
                                                }
                                            } else {
                                                obj = null;
                                                i = 0;
                                            }
                                            if (!z && !arrayList.isEmpty()) {
                                                if (obj != null) {
                                                    try {
                                                        objectField = XposedHelpers.getObjectField(obj, "icon");
                                                    } catch (Throwable th) {
                                                        TraceLoad.error("MadnessXEngine:7327", th);
                                                    }
                                                }
                                                arrayList.add(0, MadnessXEngine.plusItem(this.cl, "album", objectField, -1.0f, MadnessXEngine.L("Фото", "Photos", "Фото"), 1));
                                                i++;
                                                if (i > 0) {
                                                    methodHookParam.setResult(arrayList);
                                                }
                                            } else if (i > 0) {
                                                methodHookParam.setResult(arrayList);
                                            }
                                        }
                                        return;
                                    } while (this.state.isInstance(it2.next()));
                                    str2 = "MadnessXEngine.PlusRqAlbum.afterHookedMethod";
                                    break;
                                }
                                if (!this.state.isInstance(it.next())) {
                                    str2 = "MadnessXEngine.PlusRqAlbum.afterHookedMethod";
                                    break;
                                }
                            }
                            str = str2;
                        } else {
                            str = "MadnessXEngine.PlusRqAlbum.afterHookedMethod";
                        }
                    } else {
                        str = "MadnessXEngine.PlusRqAlbum.afterHookedMethod";
                    }
                }
                TraceLoad.end(str, jBegin);
            } catch (Throwable th2) {
                try {
                    TraceLoad.error("MadnessXEngine:7332", th2);
                } finally {
                    TraceLoad.end("MadnessXEngine.PlusRqAlbum.afterHookedMethod", jBegin);
                }
            }
        }
    }

    static final class PrefBanner<Z> extends Object<Map<List<Map<Z, List<Z>>>, Set<Map<Z, Z[]>>>> implements Runnable {
        PrefBanner() {
        }

        @Override
        public void run() {
            long jBegin = TraceLoad.begin();
            try {
                MadnessXEngine.RLog("PREFS read_ticks=" + MadnessXEngine.prefEq("read_ticks", "1") + " read_time=" + MadnessXEngine.prefEq("read_time", "1") + " net_time=" + MadnessXEngine.prefEq("net_time", "1") + " direct_links=" + MadnessXEngine.prefOnByDefault("direct_links") + " allow_screenshot=" + MadnessXEngine.prefEq("allow_screenshot", "1"));
            } catch (Throwable th) {
                try {
                    TraceLoad.error("MadnessXEngine:5289", th);
                    MadnessXEngine.RLog("PREFS error=" + th);
                } finally {
                    TraceLoad.end("MadnessXEngine.PrefBanner.run", jBegin);
                }
            }
        }
    }

    static final class ReLayout<Z> extends Object<Map<List<Map<Z, List<Z>>>, Set<Map<Z, Z[]>>>> implements Runnable {
        final View v;

        ReLayout(View view) {
            this.v = view;
        }

        @Override
        public void run() {
            long jBegin = TraceLoad.begin();
            try {
                View view = this.v;
                view.setLayoutParams(view.getLayoutParams());
            } catch (Throwable th) {
                try {
                    TraceLoad.error("MadnessXEngine:7788", th);
                } finally {
                    TraceLoad.end("MadnessXEngine.ReLayout.run", jBegin);
                }
            }
        }
    }

    static final class ReadBodyStrip extends XC_MethodHook<ReadBodyStrip[][][]> {
        ReadBodyStrip() {
        }

        protected void afterHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) {
            long jBegin = TraceLoad.begin();
            try {
                if (!MadnessXEngine.prefEq("ghost_read", "1")) {
                    TraceLoad.end("MadnessXEngine.ReadBodyStrip.afterHookedMethod", jBegin);
                    return;
                }
                Object obj = methodHookParam.thisObject;
                for (String str : MadnessXEngine.READ_BODIES) {
                    try {
                        if (XposedHelpers.getObjectField(obj, str) != null) {
                            XposedHelpers.setObjectField(obj, str, (Object) null);
                            int i = MadnessXEngine.readStripLog;
                            MadnessXEngine.readStripLog = i + 1;
                            if (i < 30) {
                                MadnessXEngine.MDbg("MadnessXEngine: ghost_read stripped " + str);
                            }
                        }
                    } catch (Throwable th) {
                        TraceLoad.error("MadnessXEngine:4174", th);
                    }
                }
            } catch (Throwable th2) {
                try {
                    TraceLoad.error("MadnessXEngine:4176", th2);
                } finally {
                    TraceLoad.end("MadnessXEngine.ReadBodyStrip.afterHookedMethod", jBegin);
                }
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
            String str2;
            long jBegin = TraceLoad.begin();
            try {
                if (MadnessXEngine.mtkClass == null) {
                    str2 = "MadnessXEngine.ReadCellRefresh.run";
                } else {
                    synchronized (MadnessXEngine.currentMessageByRoot) {
                        str = MadnessXEngine.currentMessageByRoot.get(this.root);
                    }
                    if (str == null || str.equals(this.uuid)) {
                        XposedHelpers.callStaticMethod(MadnessXEngine.mtkClass, "drawCellTick", new Object[]{this.root, Boolean.TRUE, Boolean.valueOf(MadnessXEngine.isReadByPeer(this.msg, this.uuid)), Boolean.valueOf(this.ok)});
                        return;
                    }
                    str2 = "MadnessXEngine.ReadCellRefresh.run";
                }
                TraceLoad.end(str2, jBegin);
            } catch (Throwable th) {
                try {
                    TraceLoad.error("MadnessXEngine:5854", th);
                } finally {
                    TraceLoad.end("MadnessXEngine.ReadCellRefresh.run", jBegin);
                }
            }
        }
    }

    static final class ReadSlotEverywhere<Z> extends XC_MethodHook<Map<List<Map<Z, List<Z>>>, Set<Map<Z, Z[]>>>> {
        final ClassLoader cl;

        ReadSlotEverywhere(ClassLoader classLoader) {
            this.cl = classLoader;
        }

        protected void afterHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) {
            String str;
            String str2;
            boolean zEquals;
            String str3;
            long jBegin = TraceLoad.begin();
            try {
                if (!(MadnessXEngine.prefEq("read_ticks", "1") && MadnessXEngine.prefEq("read_ticks_all", "1")) && (methodHookParam.args == null || methodHookParam.args.length <= 1 || !MadnessXEngine.mcIsEncMsg(methodHookParam.args[1]))) {
                    str = "MadnessXEngine.ReadSlotEverywhere.afterHookedMethod";
                    str2 = str;
                } else {
                    Object result = methodHookParam.getResult();
                    if (result != null) {
                        if (methodHookParam.args == null || methodHookParam.args.length < 2 || methodHookParam.args[1] == null) {
                            str = "MadnessXEngine.ReadSlotEverywhere.afterHookedMethod";
                            str2 = str;
                        } else {
                            if (MadnessXEngine.firstBooleanField(result)) {
                                str3 = "MadnessXEngine.ReadSlotEverywhere.afterHookedMethod";
                            } else {
                                Object obj = methodHookParam.args[1];
                                if (Boolean.TRUE.equals(XposedHelpers.callStaticMethod(XposedHelpers.findClass("X.0TNH", this.cl), "LJI", new Object[]{obj}))) {
                                    try {
                                        zEquals = Boolean.TRUE.equals(XposedHelpers.callMethod(obj, "isSuccessStatus", new Object[0]));
                                    } catch (Throwable th) {
                                        TraceLoad.error("MadnessXEngine:4910", th);
                                        zEquals = MadnessXEngine.DEBUG;
                                    }
                                    if (zEquals) {
                                        String strValueOf = String.valueOf(XposedHelpers.callMethod(obj, "getUuid", new Object[0]));
                                        boolean zIsReadByPeer = MadnessXEngine.isReadByPeer(obj, strValueOf);
                                        Object objFieldValueOfType = MadnessXEngine.fieldValueOfType(result, "X.04tt");
                                        if (objFieldValueOfType != null) {
                                            MadnessXEngine.setFirstBooleanField(objFieldValueOfType, zIsReadByPeer);
                                        }
                                        MadnessXEngine.setFirstBooleanField(result, true);
                                        if (MadnessXEngine.forceDump < 12) {
                                            MadnessXEngine.forceDump++;
                                            MadnessXEngine.RLog("FORCE slot uuid=" + strValueOf + " read=" + zIsReadByPeer);
                                        }
                                    } else {
                                        str3 = "MadnessXEngine.ReadSlotEverywhere.afterHookedMethod";
                                    }
                                } else {
                                    str3 = "MadnessXEngine.ReadSlotEverywhere.afterHookedMethod";
                                }
                            }
                            str2 = str3;
                        }
                        return;
                    }
                    str3 = "MadnessXEngine.ReadSlotEverywhere.afterHookedMethod";
                    str2 = str3;
                }
                TraceLoad.end(str2, jBegin);
            } catch (Throwable th2) {
                try {
                    TraceLoad.error("MadnessXEngine:4918", th2);
                    int i = MadnessXEngine.forceDump;
                    MadnessXEngine.forceDump = i + 1;
                    if (i < 12) {
                        MadnessXEngine.RLog("FORCE error=" + th2.getClass().getSimpleName() + ":" + th2.getMessage());
                    }
                } finally {
                    TraceLoad.end("MadnessXEngine.ReadSlotEverywhere.afterHookedMethod", jBegin);
                }
            }
        }
    }

    static final class ReadStoreCapture extends XC_MethodHook<? extends ReadStoreCapture> {
        ReadStoreCapture() {
        }

        protected void beforeHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) {
            long jBegin = TraceLoad.begin();
            try {
                if (methodHookParam.args != null && methodHookParam.args.length >= 3 && methodHookParam.args[2] != null) {
                    MadnessXEngine.readStore = methodHookParam.args[2];
                }
            } catch (Throwable th) {
                try {
                    TraceLoad.error("MadnessXEngine:4973", th);
                } finally {
                    TraceLoad.end("MadnessXEngine.ReadStoreCapture.beforeHookedMethod", jBegin);
                }
            }
        }
    }

    static final class ReadWatermark extends XC_MethodHook<ReadWatermark[][][]> {
        ReadWatermark() {
        }

        protected void beforeHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) {
            long jBegin = TraceLoad.begin();
            try {
                if (methodHookParam.args != null && methodHookParam.args.length > 0 && (methodHookParam.args[0] instanceof Long)) {
                    MadnessXEngine.readWatermark = ((Long) methodHookParam.args[0]).longValue();
                }
            } catch (Throwable th) {
                try {
                    TraceLoad.error("MadnessXEngine:4937", th);
                } finally {
                    TraceLoad.end("MadnessXEngine.ReadWatermark.beforeHookedMethod", jBegin);
                }
            }
        }
    }

    static final class RecallCapture extends XC_MethodHook<? extends RecallCapture> {
        RecallCapture() {
        }

        protected void beforeHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) {
            long jBegin = TraceLoad.begin();
            try {
                MadnessXEngine.DLog("recall entry " + methodHookParam.thisObject.getClass().getSimpleName() + ".LLJILJIL args=" + (methodHookParam.args == null ? 0 : methodHookParam.args.length));
                if (MadnessXEngine.saveDeletedOn() && methodHookParam.args != null && methodHookParam.args.length >= 1) {
                    MadnessXEngine.captureDeleted(methodHookParam.args[0]);
                    return;
                }
                String str = "MadnessXEngine.RecallCapture.beforeHookedMethod";
                TraceLoad.end(str, jBegin);
            } catch (Throwable th) {
                try {
                    TraceLoad.error("MadnessXEngine:5946", th);
                    MadnessXEngine.DLog("RecallCapture err " + th);
                } finally {
                    TraceLoad.end("MadnessXEngine.RecallCapture.beforeHookedMethod", jBegin);
                }
            }
        }
    }

    static final class RecallCellStyle<T extends RecallCellStyle<T>> extends XC_MethodHook<RecallCellStyle<T>> {
        RecallCellStyle() {
        }

        protected void afterHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) {
            View viewSlotView;
            boolean z;
            Object objCallStaticMethod;
            int i;
            String str;
            String str2;
            long jBegin = TraceLoad.begin();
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
                        TraceLoad.error("MadnessXEngine:6043", th);
                        viewSlotView = null;
                    }
                    if (viewSlotView instanceof View) {
                        View view = viewSlotView;
                        View viewCellRootOf = MadnessXEngine.cellRootOf(viewSlotView);
                        if (viewCellRootOf == null) {
                            str = "MadnessXEngine.RecallCellStyle.afterHookedMethod";
                        } else if (zSaveDeletedOn && !MadnessXEngine.DELMSGS.isEmpty()) {
                            String strDelRec = MadnessXEngine.delRec(methodHookParam.args[0]);
                            boolean z2 = strDelRec != null ? true : MadnessXEngine.DEBUG;
                            String strDelDisplayText = z2 ? MadnessXEngine.delDisplayText(strDelRec) : "";
                            long jOptLong = 0;
                            if (z2) {
                                try {
                                    jOptLong = new JSONObject(strDelRec).optLong("t", 0L);
                                } catch (Throwable th2) {
                                    TraceLoad.error("MadnessXEngine:6053", th2);
                                }
                                try {
                                    SharedPreferences sharedPreferencesSp = MadnessXEngine.sp();
                                    if (sharedPreferencesSp == null || !"1".equals(sharedPreferencesSp.getString("seconds", "0"))) {
                                        z = MadnessXEngine.DEBUG;
                                    } else {
                                        z = true;
                                    }
                                } catch (Throwable th3) {
                                    TraceLoad.error("MadnessXEngine:6054", th3);
                                }
                                objCallStaticMethod = XposedHelpers.callStaticMethod(MadnessXEngine.mtkClass, "styleDeletedCell", new Object[]{viewCellRootOf, Boolean.valueOf(z2), strDelDisplayText, Long.valueOf(jOptLong), Boolean.valueOf(z)});
                                if (z2) {
                                    i = MadnessXEngine.delDump;
                                    MadnessXEngine.delDump = i + 1;
                                    if (i < 3) {
                                        MadnessXEngine.DLog("style uuid=" + MadnessXEngine.svc(methodHookParam.args[0], "getUuid") + " txt='" + strDelDisplayText + "' -> " + objCallStaticMethod);
                                    }
                                }
                                if (zOn) {
                                    XposedHelpers.callStaticMethod(MadnessXEngine.mtkClass, "styleEncryptedCell", new Object[]{viewCellRootOf, Boolean.valueOf(MadnessXEngine.mcIsEncMsg(methodHookParam.args[0]))});
                                }
                            } else {
                                z = MadnessXEngine.DEBUG;
                                objCallStaticMethod = XposedHelpers.callStaticMethod(MadnessXEngine.mtkClass, "styleDeletedCell", new Object[]{viewCellRootOf, Boolean.valueOf(z2), strDelDisplayText, Long.valueOf(jOptLong), Boolean.valueOf(z)});
                                if (z2) {
                                    i = MadnessXEngine.delDump;
                                    MadnessXEngine.delDump = i + 1;
                                    if (i < 3) {
                                        MadnessXEngine.DLog("style uuid=" + MadnessXEngine.svc(methodHookParam.args[0], "getUuid") + " txt='" + strDelDisplayText + "' -> " + objCallStaticMethod);
                                    }
                                }
                                if (zOn) {
                                    XposedHelpers.callStaticMethod(MadnessXEngine.mtkClass, "styleEncryptedCell", new Object[]{viewCellRootOf, Boolean.valueOf(MadnessXEngine.mcIsEncMsg(methodHookParam.args[0]))});
                                }
                            }
                        } else if (zOn) {
                            XposedHelpers.callStaticMethod(MadnessXEngine.mtkClass, "styleEncryptedCell", new Object[]{viewCellRootOf, Boolean.valueOf(MadnessXEngine.mcIsEncMsg(methodHookParam.args[0]))});
                        }
                        return;
                    }
                    str = "MadnessXEngine.RecallCellStyle.afterHookedMethod";
                    str2 = str;
                } else {
                    str2 = "MadnessXEngine.RecallCellStyle.afterHookedMethod";
                }
                TraceLoad.end(str2, jBegin);
            } catch (Throwable th4) {
                try {
                    TraceLoad.error("MadnessXEngine:6065", th4);
                } finally {
                    TraceLoad.end("MadnessXEngine.RecallCellStyle.afterHookedMethod", jBegin);
                }
            }
        }
    }

    static final class RecallContent extends XC_MethodHook<RecallContent[][][]> {
        RecallContent() {
        }

        protected void afterHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) {
            String strDelRec;
            String str;
            String str2;
            long jBegin = TraceLoad.begin();
            try {
                if (MadnessXEngine.saveDeletedOn()) {
                    MadnessXEngine.loadDeleted();
                    if (!MadnessXEngine.DELMSGS.isEmpty() && (strDelRec = MadnessXEngine.delRec(methodHookParam.thisObject)) != null) {
                        Object result = methodHookParam.getResult();
                        String strOptString = new JSONObject(strDelRec).optString("c", "");
                        if (strOptString.length() == 0) {
                            str = "MadnessXEngine.RecallContent.afterHookedMethod";
                        } else if (result == null || String.valueOf(result).length() == 0) {
                            methodHookParam.setResult(strOptString);
                        }
                        return;
                    }
                    str2 = "MadnessXEngine.RecallContent.afterHookedMethod";
                    TraceLoad.end(str, jBegin);
                }
                str2 = "MadnessXEngine.RecallContent.afterHookedMethod";
                str = str2;
                TraceLoad.end(str, jBegin);
            } catch (Throwable th) {
                try {
                    TraceLoad.error("MadnessXEngine:5989", th);
                } finally {
                    TraceLoad.end("MadnessXEngine.RecallContent.afterHookedMethod", jBegin);
                }
            }
        }
    }

    static final class RecallContentPB<Z> extends XC_MethodHook<Map<List<Map<Z, List<Z>>>, Set<Map<Z, Z[]>>>> {
        RecallContentPB() {
        }

        protected void afterHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) {
            String strDelRec;
            String str;
            String str2;
            String strOptString;
            String str3;
            long jBegin = TraceLoad.begin();
            try {
                if (MadnessXEngine.saveDeletedOn()) {
                    MadnessXEngine.loadDeleted();
                    if (MadnessXEngine.DELMSGS.isEmpty() || (strDelRec = MadnessXEngine.delRec(methodHookParam.thisObject)) == null) {
                        str3 = "MadnessXEngine.RecallContentPB.afterHookedMethod";
                    } else {
                        Object result = methodHookParam.getResult();
                        if (result == null) {
                            strOptString = new JSONObject(strDelRec).optString("pb", "");
                            if (strOptString.length() == 0) {
                                str = "MadnessXEngine.RecallContentPB.afterHookedMethod";
                                str2 = str;
                            } else {
                                methodHookParam.setResult(XposedHelpers.callStaticMethod(XposedHelpers.findClass("okio.ByteString", MadnessXEngine.appCl()), "of", new Object[]{Base64.decode(strOptString, 2)}));
                            }
                            return;
                        }
                        try {
                            if (((Number) XposedHelpers.callMethod(result, "size", new Object[0])).intValue() <= 0) {
                                strOptString = new JSONObject(strDelRec).optString("pb", "");
                                if (strOptString.length() == 0) {
                                    str = "MadnessXEngine.RecallContentPB.afterHookedMethod";
                                } else {
                                    methodHookParam.setResult(XposedHelpers.callStaticMethod(XposedHelpers.findClass("okio.ByteString", MadnessXEngine.appCl()), "of", new Object[]{Base64.decode(strOptString, 2)}));
                                }
                                return;
                            }
                            str = "MadnessXEngine.RecallContentPB.afterHookedMethod";
                        } catch (Throwable th) {
                            TraceLoad.error("MadnessXEngine:6002", th);
                        }
                        str2 = str;
                    }
                    TraceLoad.end(str2, jBegin);
                }
                str3 = "MadnessXEngine.RecallContentPB.afterHookedMethod";
                str2 = str3;
                TraceLoad.end(str2, jBegin);
            } catch (Throwable th2) {
                try {
                    TraceLoad.error("MadnessXEngine:6008", th2);
                } finally {
                    TraceLoad.end("MadnessXEngine.RecallContentPB.afterHookedMethod", jBegin);
                }
            }
        }
    }

    static final class RecallHide<T extends RecallHide<T>> extends XC_MethodHook<RecallHide<T>> {
        RecallHide() {
        }

        protected void afterHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) {
            String str;
            String str2;
            long jBegin = TraceLoad.begin();
            try {
                if (MadnessXEngine.saveDeletedOn()) {
                    MadnessXEngine.loadDeleted();
                    if (MadnessXEngine.DELMSGS.isEmpty()) {
                        str2 = "MadnessXEngine.RecallHide.afterHookedMethod";
                    } else {
                        Object result = methodHookParam.getResult();
                        if ((result instanceof Boolean) && ((Boolean) result).booleanValue()) {
                            if (MadnessXEngine.delRec(methodHookParam.thisObject) != null) {
                                methodHookParam.setResult(Boolean.FALSE);
                            }
                            return;
                        }
                        str = "MadnessXEngine.RecallHide.afterHookedMethod";
                    }
                    TraceLoad.end(str, jBegin);
                }
                str2 = "MadnessXEngine.RecallHide.afterHookedMethod";
                str = str2;
                TraceLoad.end(str, jBegin);
            } catch (Throwable th) {
                try {
                    TraceLoad.error("MadnessXEngine:5972", th);
                } finally {
                    TraceLoad.end("MadnessXEngine.RecallHide.afterHookedMethod", jBegin);
                }
            }
        }
    }

    static final class RecallInlineLabel<A, B extends A & Comparable<B>> extends XC_MethodHook {
        RecallInlineLabel() {
        }

        protected void afterHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) {
            String str;
            View viewSlotView;
            boolean z;
            Object objCallStaticMethod;
            int i;
            String str2;
            long jBegin = TraceLoad.begin();
            try {
                if (MadnessXEngine.saveDeletedOn()) {
                    MadnessXEngine.loadDeleted();
                    if (MadnessXEngine.DELMSGS.isEmpty()) {
                        str = "MadnessXEngine.RecallInlineLabel.afterHookedMethod";
                        str2 = str;
                    } else {
                        if (methodHookParam.args != null && methodHookParam.args.length >= 1 && MadnessXEngine.mtkClass != null) {
                            try {
                                viewSlotView = MadnessXEngine.slotView(methodHookParam.thisObject);
                            } catch (Throwable th) {
                                TraceLoad.error("MadnessXEngine:6079", th);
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
                                        TraceLoad.error("MadnessXEngine:6083", th2);
                                    }
                                    try {
                                        SharedPreferences sharedPreferencesSp = MadnessXEngine.sp();
                                        if (sharedPreferencesSp == null || !"1".equals(sharedPreferencesSp.getString("seconds", "0"))) {
                                            z = MadnessXEngine.DEBUG;
                                        } else {
                                            z = true;
                                        }
                                    } catch (Throwable th3) {
                                        TraceLoad.error("MadnessXEngine:6084", th3);
                                    }
                                    objCallStaticMethod = XposedHelpers.callStaticMethod(MadnessXEngine.mtkClass, "setDeletedLabel", new Object[]{view, Boolean.valueOf(z2), Long.valueOf(jOptLong), Boolean.valueOf(z)});
                                    if (z2) {
                                        i = MadnessXEngine.lblDump;
                                        MadnessXEngine.lblDump = i + 1;
                                        if (i < 3) {
                                            MadnessXEngine.DLog("label uuid=" + MadnessXEngine.svc(methodHookParam.args[0], "getUuid") + " -> " + objCallStaticMethod);
                                        }
                                    }
                                } else {
                                    z = MadnessXEngine.DEBUG;
                                    objCallStaticMethod = XposedHelpers.callStaticMethod(MadnessXEngine.mtkClass, "setDeletedLabel", new Object[]{view, Boolean.valueOf(z2), Long.valueOf(jOptLong), Boolean.valueOf(z)});
                                    if (z2) {
                                        i = MadnessXEngine.lblDump;
                                        MadnessXEngine.lblDump = i + 1;
                                        if (i < 3) {
                                            MadnessXEngine.DLog("label uuid=" + MadnessXEngine.svc(methodHookParam.args[0], "getUuid") + " -> " + objCallStaticMethod);
                                        }
                                    }
                                }
                            } else {
                                str2 = "MadnessXEngine.RecallInlineLabel.afterHookedMethod";
                            }
                            return;
                        }
                        str = "MadnessXEngine.RecallInlineLabel.afterHookedMethod";
                    }
                    TraceLoad.end(str2, jBegin);
                }
                str = "MadnessXEngine.RecallInlineLabel.afterHookedMethod";
                str2 = str;
                TraceLoad.end(str2, jBegin);
            } catch (Throwable th4) {
                try {
                    TraceLoad.error("MadnessXEngine:6087", th4);
                } finally {
                    TraceLoad.end("MadnessXEngine.RecallInlineLabel.afterHookedMethod", jBegin);
                }
            }
        }
    }

    static final class RecallUpdaterLog extends XC_MethodHook<? extends RecallUpdaterLog> {
        RecallUpdaterLog() {
        }

        protected void beforeHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) {
            long jBegin = TraceLoad.begin();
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
                try {
                    TraceLoad.error("MadnessXEngine:5958", th);
                } finally {
                    TraceLoad.end("MadnessXEngine.RecallUpdaterLog.beforeHookedMethod", jBegin);
                }
            }
        }
    }

    static final class RecolorVerify<T extends RecolorVerify<T>> extends XC_MethodHook<RecolorVerify<T>> {
        RecolorVerify() {
        }

        protected void afterHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) {
            String str;
            long jBegin = TraceLoad.begin();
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
                    } else {
                        str = "MadnessXEngine.RecolorVerify.afterHookedMethod";
                    }
                    return;
                }
                str = "MadnessXEngine.RecolorVerify.afterHookedMethod";
                TraceLoad.end(str, jBegin);
            } catch (Throwable th) {
                try {
                    TraceLoad.error("MadnessXEngine:6507", th);
                } finally {
                    TraceLoad.end("MadnessXEngine.RecolorVerify.afterHookedMethod", jBegin);
                }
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
                TraceLoad.error("MadnessXEngine:3537", th);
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
                    TraceLoad.error("MadnessXEngine:3586", th);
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
                Object objFieldValueOfType = MadnessXEngine.fieldValueOfType(obj, "X.0TGh");
                if (objFieldValueOfType != null) {
                    return objFieldValueOfType;
                }
                return null;
            } catch (Throwable th) {
                TraceLoad.error("MadnessXEngine:3543", th);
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
                TraceLoad.error("MadnessXEngine:3555", th);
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
            String str2;
            StackTraceElement[] stackTrace;
            long jBegin = TraceLoad.begin();
            try {
                Object obj = methodHookParam.thisObject;
                try {
                    Object objectField7 = XposedHelpers.getObjectField(obj, "message_type");
                    if (objectField7 == null || !String.valueOf(objectField7).equals("1805") || MadnessXEngine.reqFullN >= 12) {
                        try {
                        } catch (Throwable th) {
                            TraceLoad.error("MadnessXEngine:2681", th);
                        }
                        Object objectField8 = null;
                        try {
                            str = (String) XposedHelpers.getObjectField(obj, "conversation_id");
                        } catch (Throwable th2) {
                            TraceLoad.error("MadnessXEngine:2682", th2);
                            str = null;
                        }
                        try {
                            objectField = XposedHelpers.getObjectField(obj, "message_type");
                        } catch (Throwable th3) {
                            TraceLoad.error("MadnessXEngine:2683", th3);
                            objectField = null;
                        }
                        try {
                            objectField2 = XposedHelpers.getObjectField(obj, "content_pb");
                        } catch (Throwable th4) {
                            TraceLoad.error("MadnessXEngine:2684", th4);
                            objectField2 = null;
                        }
                        try {
                            objectField3 = XposedHelpers.getObjectField(obj, "ticket");
                        } catch (Throwable th5) {
                            TraceLoad.error("MadnessXEngine:2686", th5);
                            objectField3 = null;
                        }
                        try {
                            objectField4 = XposedHelpers.getObjectField(obj, "client_message_id");
                        } catch (Throwable th6) {
                            TraceLoad.error("MadnessXEngine:2687", th6);
                            objectField4 = null;
                        }
                        try {
                            objectField5 = XposedHelpers.getObjectField(obj, "ext");
                        } catch (Throwable th7) {
                            TraceLoad.error("MadnessXEngine:2688", th7);
                            objectField5 = null;
                        }
                        try {
                            objectField6 = XposedHelpers.getObjectField(obj, "conversation_short_id");
                        } catch (Throwable th8) {
                            TraceLoad.error("MadnessXEngine:2689", th8);
                            objectField6 = null;
                        }
                        try {
                            objectField8 = XposedHelpers.getObjectField(obj, "conversation_type");
                        } catch (Throwable th9) {
                            TraceLoad.error("MadnessXEngine:2690", th9);
                        }
                        StringBuilder sbAppend = new StringBuilder().append("REQ ").append(obj.getClass().getSimpleName()).append(" mt=").append(objectField).append(" conv=").append(str).append(" shortId=").append(objectField6).append(" type=").append(objectField8).append(" ticket=").append(objectField3).append(" cmid=").append(objectField4).append(" ext=").append(objectField5).append(" pb=");
                        if (MadnessXEngine.b64(objectField2) == null) {
                            str2 = "null";
                        } else {
                            str2 = "len" + MadnessXEngine.b64(objectField2).length();
                        }
                        MadnessXEngine.SLog(sbAppend.append(str2).toString());
                        if (!MadnessXEngine.reqStackDumped) {
                            MadnessXEngine.reqStackDumped = true;
                            stackTrace = new Throwable().getStackTrace();
                            MadnessXEngine.SLog("REQ stack (find the real send method):");
                            for (int i = 0; i < stackTrace.length && i < 22; i++) {
                                MadnessXEngine.SLog("  at " + stackTrace[i]);
                            }
                        }
                    } else {
                        MadnessXEngine.reqFullN++;
                        MadnessXEngine.dumpFieldsSL("REQ-FULL#" + MadnessXEngine.reqFullN, obj);
                        Object objectField9 = null;
                        str = (String) XposedHelpers.getObjectField(obj, "conversation_id");
                        objectField = XposedHelpers.getObjectField(obj, "message_type");
                        objectField2 = XposedHelpers.getObjectField(obj, "content_pb");
                        objectField3 = XposedHelpers.getObjectField(obj, "ticket");
                        objectField4 = XposedHelpers.getObjectField(obj, "client_message_id");
                        objectField5 = XposedHelpers.getObjectField(obj, "ext");
                        objectField6 = XposedHelpers.getObjectField(obj, "conversation_short_id");
                        objectField9 = XposedHelpers.getObjectField(obj, "conversation_type");
                        StringBuilder sbAppend2 = new StringBuilder().append("REQ ").append(obj.getClass().getSimpleName()).append(" mt=").append(objectField).append(" conv=").append(str).append(" shortId=").append(objectField6).append(" type=").append(objectField9).append(" ticket=").append(objectField3).append(" cmid=").append(objectField4).append(" ext=").append(objectField5).append(" pb=");
                        if (MadnessXEngine.b64(objectField2) == null) {
                            str2 = "null";
                        } else {
                            str2 = "len" + MadnessXEngine.b64(objectField2).length();
                        }
                        MadnessXEngine.SLog(sbAppend2.append(str2).toString());
                        if (!MadnessXEngine.reqStackDumped) {
                            MadnessXEngine.reqStackDumped = true;
                            stackTrace = new Throwable().getStackTrace();
                            MadnessXEngine.SLog("REQ stack (find the real send method):");
                            while (i < stackTrace.length) {
                                MadnessXEngine.SLog("  at " + stackTrace[i]);
                            }
                        }
                    }
                } catch (Throwable th10) {
                    TraceLoad.error("MadnessXEngine:2679", th10);
                }
            } catch (Throwable th11) {
                try {
                    TraceLoad.error("MadnessXEngine:2699", th11);
                } finally {
                    TraceLoad.end("MadnessXEngine.ReqLog.afterHookedMethod", jBegin);
                }
            }
        }
    }

    static final class RerouteToast<T extends RerouteToast<T>> extends XC_MethodHook<RerouteToast<T>> {
        RerouteToast() {
        }

        protected void beforeHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) {
            long jBegin = TraceLoad.begin();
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
                try {
                    TraceLoad.error("MadnessXEngine:6616", th);
                } finally {
                    TraceLoad.end("MadnessXEngine.RerouteToast.beforeHookedMethod", jBegin);
                }
            }
        }
    }

    static final class SanitizeReport extends XC_MethodHook<? extends SanitizeReport> {
        SanitizeReport() {
        }

        protected void afterHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) {
            long jBegin = TraceLoad.begin();
            try {
                if (!MadnessXEngine.blockChecksOn()) {
                    TraceLoad.end("MadnessXEngine.SanitizeReport.afterHookedMethod", jBegin);
                    return;
                }
                try {
                    MadnessXEngine.sanitizeReport(methodHookParam.getResult(), 0);
                } catch (Throwable th) {
                    TraceLoad.error("MadnessXEngine:3085", th);
                }
                TraceLoad.end("MadnessXEngine.SanitizeReport.afterHookedMethod", jBegin);
            } catch (Throwable th2) {
                TraceLoad.end("MadnessXEngine.SanitizeReport.afterHookedMethod", jBegin);
                throw th2;
            }
        }
    }

    static final class SaveActionOpen<Z> extends XC_MethodHook<Map<List<Map<Z, List<Z>>>, Set<Map<Z, Z[]>>>> {
        static volatile int log = 0;

        SaveActionOpen() {
        }

        protected void afterHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) {
            Object obj;
            long jBegin = TraceLoad.begin();
            try {
                if (!MadnessXEngine.unlockDownloadOn()) {
                    TraceLoad.end("MadnessXEngine.SaveActionOpen.afterHookedMethod", jBegin);
                    return;
                }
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
                    TraceLoad.error("MadnessXEngine:8010", th);
                }
                TraceLoad.end("MadnessXEngine.SaveActionOpen.afterHookedMethod", jBegin);
            } catch (Throwable th2) {
                TraceLoad.end("MadnessXEngine.SaveActionOpen.afterHookedMethod", jBegin);
                throw th2;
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
            long jBegin = TraceLoad.begin();
            try {
                View view = this.decor;
                MadnessXEngine.clearScrims(view, view.getWidth(), this.decor.getHeight(), 0);
            } catch (Throwable th) {
                try {
                    TraceLoad.error("MadnessXEngine:6163", th);
                } finally {
                    TraceLoad.end("MadnessXEngine.ScrimClear.run", jBegin);
                }
            }
        }
    }

    static final class SeenSlotBind<T extends SeenSlotBind<T>> extends XC_MethodHook<SeenSlotBind<T>> {
        final ClassLoader cl;

        SeenSlotBind(ClassLoader classLoader) {
            this.cl = classLoader;
        }

        protected void afterHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) {
            String str;
            String str2;
            boolean zEquals;
            long jBegin = TraceLoad.begin();
            try {
                if (MadnessXEngine.mtkClass == null || methodHookParam.args == null || methodHookParam.args.length < 1 || methodHookParam.args[0] == null) {
                    str = "MadnessXEngine.SeenSlotBind.afterHookedMethod";
                    str2 = str;
                } else {
                    String name = methodHookParam.thisObject.getClass().getName();
                    boolean z = name.indexOf("InlineLabel") >= 0 ? true : MadnessXEngine.DEBUG;
                    boolean z2 = (name.indexOf("MessageStatus") < 0 || name.indexOf("Side") >= 0) ? MadnessXEngine.DEBUG : true;
                    if (z || z2) {
                        Object obj = methodHookParam.args[0];
                        boolean zMcIsEncMsg = MadnessXEngine.mcIsEncMsg(obj);
                        boolean z3 = (MadnessXEngine.prefEq("read_ticks", "1") || zMcIsEncMsg) ? true : MadnessXEngine.DEBUG;
                        boolean zEquals2 = Boolean.TRUE.equals(XposedHelpers.callStaticMethod(XposedHelpers.findClass("X.0TNH", this.cl), "LJI", new Object[]{obj}));
                        try {
                            zEquals = Boolean.TRUE.equals(XposedHelpers.callMethod(obj, "isSuccessStatus", new Object[0]));
                        } catch (Throwable th) {
                            TraceLoad.error("MadnessXEngine:7117", th);
                            zEquals = true;
                        }
                        synchronized (MadnessXEngine.inlineTick) {
                            MadnessXEngine.inlineUuid.put(methodHookParam.thisObject, String.valueOf(XposedHelpers.callMethod(obj, "getUuid", new Object[0])));
                        }
                        if (z3 && zEquals2 && zEquals) {
                            String strValueOf = String.valueOf(XposedHelpers.callMethod(obj, "getUuid", new Object[0]));
                            boolean zIsReadByPeer = MadnessXEngine.isReadByPeer(obj, strValueOf);
                            if (MadnessXEngine.slotDump < 12) {
                                MadnessXEngine.slotDump++;
                                MadnessXEngine.RLog("SLOTTICK " + (z ? "inline" : "status") + " uuid=" + strValueOf + " read=" + zIsReadByPeer + " enc=" + zMcIsEncMsg);
                            }
                            if (z) {
                                MadnessXEngine.applyInlineTick(methodHookParam.thisObject, zIsReadByPeer, zMcIsEncMsg);
                            } else {
                                Object objCallMethod = XposedHelpers.callMethod(methodHookParam.thisObject, "LJJIZ", new Object[0]);
                                if (objCallMethod instanceof View) {
                                    XposedHelpers.callStaticMethod(MadnessXEngine.mtkClass, "drawSlotTick", new Object[]{objCallMethod, Boolean.valueOf(zIsReadByPeer), Boolean.TRUE, Boolean.valueOf(zMcIsEncMsg)});
                                }
                            }
                            SlotRefresh slotRefresh = new SlotRefresh(methodHookParam.thisObject, z, obj, strValueOf, zMcIsEncMsg);
                            Object objCallMethod2 = XposedHelpers.callMethod(methodHookParam.thisObject, "LJJIZ", new Object[0]);
                            if (objCallMethod2 instanceof View) {
                                ((View) objCallMethod2).postDelayed(slotRefresh, 150L);
                                ((View) objCallMethod2).postDelayed(slotRefresh, 700L);
                            }
                        } else {
                            synchronized (MadnessXEngine.inlineTick) {
                                MadnessXEngine.inlineTick.remove(methodHookParam.thisObject);
                            }
                            Object objCallMethod3 = XposedHelpers.callMethod(methodHookParam.thisObject, "LJJIZ", new Object[0]);
                            if (objCallMethod3 instanceof View) {
                                Object tag = ((View) objCallMethod3).getTag();
                                if ((tag instanceof String) && MadnessXEngine.isTickGlyph((String) tag)) {
                                    str = "MadnessXEngine.SeenSlotBind.afterHookedMethod";
                                    ((View) objCallMethod3).setTag(null);
                                } else {
                                    str = "MadnessXEngine.SeenSlotBind.afterHookedMethod";
                                }
                            } else {
                                str = "MadnessXEngine.SeenSlotBind.afterHookedMethod";
                            }
                            str2 = str;
                        }
                        return;
                    }
                    str2 = "MadnessXEngine.SeenSlotBind.afterHookedMethod";
                }
                TraceLoad.end(str2, jBegin);
            } catch (Throwable th2) {
                try {
                    TraceLoad.error("MadnessXEngine:7138", th2);
                    int i = MadnessXEngine.slotDump;
                    MadnessXEngine.slotDump = i + 1;
                    if (i < 12) {
                        MadnessXEngine.RLog("SLOTTICK error=" + th2);
                    }
                } finally {
                    TraceLoad.end("MadnessXEngine.SeenSlotBind.afterHookedMethod", jBegin);
                }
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
                    TraceLoad.error("MadnessXEngine:1255", th);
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
            long jBegin = TraceLoad.begin();
            try {
                if (methodHookParam.args != null && methodHookParam.args.length >= 3) {
                    String strValueOf = String.valueOf(methodHookParam.args[1]);
                    if (strValueOf == null || !strValueOf.startsWith("s:send_response")) {
                        if ("s:log_id".equals(strValueOf)) {
                            str = "SEND-CHECK log_id = " + methodHookParam.args[2];
                        }
                        return;
                    }
                    str = "SEND-CHECK " + strValueOf + " = " + methodHookParam.args[2];
                    MadnessXEngine.SLog(str);
                    return;
                }
                TraceLoad.end("MadnessXEngine.SendCheckLog.beforeHookedMethod", jBegin);
            } catch (Throwable th) {
                try {
                    TraceLoad.error("MadnessXEngine:4118", th);
                } finally {
                    TraceLoad.end("MadnessXEngine.SendCheckLog.beforeHookedMethod", jBegin);
                }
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
            long jLongValue3;
            long jBegin = TraceLoad.begin();
            try {
                MadnessXEngine.SEND_MGR = methodHookParam.thisObject;
                String str3 = null;
                Object obj = (methodHookParam.args == null || methodHookParam.args.length <= 0) ? null : methodHookParam.args[0];
                if (obj == null) {
                    TraceLoad.end("MadnessXEngine.SendLog.afterHookedMethod", jBegin);
                    return;
                }
                try {
                    str = (String) XposedHelpers.callMethod(obj, "getContent", new Object[0]);
                } catch (Throwable th) {
                    TraceLoad.error("MadnessXEngine:2632", th);
                    str = null;
                }
                try {
                    intValue = ((Integer) XposedHelpers.callMethod(obj, "getMsgType", new Object[0])).intValue();
                } catch (Throwable th2) {
                    TraceLoad.error("MadnessXEngine:2633", th2);
                    intValue = -1;
                }
                try {
                    str2 = (String) XposedHelpers.callMethod(obj, "getConversationId", new Object[0]);
                } catch (Throwable th3) {
                    TraceLoad.error("MadnessXEngine:2634", th3);
                    str2 = null;
                }
                try {
                    objCallMethod = XposedHelpers.callMethod(obj, "getContentPB", new Object[0]);
                } catch (Throwable th4) {
                    TraceLoad.error("MadnessXEngine:2635", th4);
                    objCallMethod = null;
                }
                String strB64 = MadnessXEngine.b64(objCallMethod);
                try {
                    jLongValue = ((Long) XposedHelpers.callMethod(obj, "getSender", new Object[0])).longValue();
                } catch (Throwable th5) {
                    TraceLoad.error("MadnessXEngine:2638", th5);
                    jLongValue = -1;
                }
                try {
                    str3 = (String) XposedHelpers.callMethod(obj, "getSecSender", new Object[0]);
                } catch (Throwable th6) {
                    TraceLoad.error("MadnessXEngine:2639", th6);
                }
                try {
                    jLongValue2 = ((Long) XposedHelpers.callMethod(obj, "getConversationShortId", new Object[0])).longValue();
                } catch (Throwable th7) {
                    TraceLoad.error("MadnessXEngine:2640", th7);
                    jLongValue2 = -1;
                }
                try {
                    jLongValue3 = ((Long) XposedHelpers.callMethod(obj, "getMsgId", new Object[0])).longValue();
                } catch (Throwable th8) {
                    TraceLoad.error("MadnessXEngine:2641", th8);
                    jLongValue3 = -1;
                }
                MadnessXEngine.SLog("SEND msgType=" + intValue + " convId=" + str2 + " sender=" + jLongValue + " secSender=" + str3 + " shortId=" + jLongValue2 + " msgId=" + jLongValue3 + " content=" + str + " content_pb=" + (strB64 == null ? "null" : "len" + strB64.length()));
                if (intValue == 1805 && strB64 != null && strB64.length() > 0) {
                    MadnessXEngine.SLog("PB-B64 conv=" + str2 + " len=" + strB64.length() + " b64=" + strB64);
                }
            } catch (Throwable th9) {
                try {
                    TraceLoad.error("MadnessXEngine:2648", th9);
                } finally {
                    TraceLoad.end("MadnessXEngine.SendLog.afterHookedMethod", jBegin);
                }
            }
        }

        protected void beforeHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) {
            long j;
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
            long j2;
            String strMapJson;
            String strMapJson2;
            String strUrlFromBytes;
            String str6;
            String name;
            boolean z = MadnessXEngine.DEBUG;
            long jBegin = TraceLoad.begin();
            try {
                Object obj = (methodHookParam.args == null || methodHookParam.args.length <= 0) ? null : methodHookParam.args[0];
                if (obj != null) {
                    try {
                        str = (String) XposedHelpers.callMethod(obj, "getContent", new Object[0]);
                    } catch (Throwable th) {
                        TraceLoad.error("MadnessXEngine:2577", th);
                        str = null;
                    }
                    if (str != null && str.contains("\"text\":\"!s")) {
                        try {
                            str2 = (String) XposedHelpers.callMethod(obj, "getConversationId", new Object[0]);
                        } catch (Throwable th2) {
                            TraceLoad.error("MadnessXEngine:2579", th2);
                            str2 = null;
                        }
                        MadnessXEngine.handleCmd(str, str2);
                        methodHookParam.setResult((Object) null);
                        TraceLoad.end("MadnessXEngine.SendLog.beforeHookedMethod", jBegin);
                        return;
                    }
                    th = th;
                    j = jBegin;
                    try {
                        TraceLoad.error("MadnessXEngine:2621", th);
                    } finally {
                        TraceLoad.end("MadnessXEngine.SendLog.beforeHookedMethod", j);
                    }
                }
                if (!MadnessXEngine.CAPTURE_ARMED) {
                    TraceLoad.end("MadnessXEngine.SendLog.beforeHookedMethod", jBegin);
                    return;
                }
                if (obj == null) {
                    TraceLoad.end("MadnessXEngine.SendLog.beforeHookedMethod", jBegin);
                    return;
                }
                try {
                    str3 = (String) XposedHelpers.callMethod(obj, "getContent", new Object[0]);
                } catch (Throwable th3) {
                    TraceLoad.error("MadnessXEngine:2587", th3);
                    str3 = null;
                }
                try {
                    intValue = ((Integer) XposedHelpers.callMethod(obj, "getMsgType", new Object[0])).intValue();
                } catch (Throwable th4) {
                    TraceLoad.error("MadnessXEngine:2588", th4);
                    intValue = -1;
                }
                try {
                    objCallMethod = XposedHelpers.callMethod(obj, "getContentPB", new Object[0]);
                } catch (Throwable th5) {
                    TraceLoad.error("MadnessXEngine:2589", th5);
                    objCallMethod = null;
                }
                if (str3 != null && str3.contains("\"text\":\"!s")) {
                    TraceLoad.end("MadnessXEngine.SendLog.beforeHookedMethod", jBegin);
                    return;
                }
                String strB64 = MadnessXEngine.b64(objCallMethod);
                if ((str3 != null && str3.length() != 0) || (strB64 != null && strB64.length() != 0)) {
                    SharedPreferences sharedPreferencesSp = MadnessXEngine.sp();
                    if (sharedPreferencesSp != null) {
                        try {
                            objCallMethod2 = XposedHelpers.callMethod(obj, "getLocalCache", new Object[]{2004});
                        } catch (Throwable th6) {
                            TraceLoad.error("MadnessXEngine:2597", th6);
                            objCallMethod2 = null;
                        }
                        try {
                            Object objCallMethod3 = XposedHelpers.callMethod(obj, "getScene", new Object[0]);
                            strValueOf = objCallMethod3 != null ? String.valueOf(objCallMethod3) : "";
                        } catch (Throwable th7) {
                            TraceLoad.error("MadnessXEngine:2598", th7);
                            strValueOf = "";
                        }
                        try {
                            Object objCallMethod4 = XposedHelpers.callMethod(obj, "getSource", new Object[0]);
                            strValueOf2 = objCallMethod4 != null ? String.valueOf(objCallMethod4) : "";
                        } catch (Throwable th8) {
                            TraceLoad.error("MadnessXEngine:2599", th8);
                            strValueOf2 = "";
                        }
                        try {
                            String strB65 = MadnessXEngine.b64(XposedHelpers.callMethod(obj, "getTransientExt", new Object[0]));
                            if (strB65 == null) {
                                strB65 = "";
                            }
                            str4 = strB65;
                        } catch (Throwable th9) {
                            TraceLoad.error("MadnessXEngine:2600", th9);
                            str4 = "";
                        }
                        try {
                            String strB66 = MadnessXEngine.b64(XposedHelpers.callMethod(obj, "getPersistentExtra", new Object[0]));
                            if (strB66 == null) {
                                strB66 = "";
                            }
                            str5 = strB66;
                        } catch (Throwable th10) {
                            TraceLoad.error("MadnessXEngine:2601", th10);
                            str5 = "";
                        }
                        j2 = jBegin;
                        try {
                            strMapJson = MadnessXEngine.mapJson(XposedHelpers.callMethod(obj, "getExt", new Object[0]));
                        } catch (Throwable th11) {
                            try {
                                TraceLoad.error("MadnessXEngine:2602", th11);
                                strMapJson = "";
                            } catch (Throwable th12) {
                                th = th12;
                                j = j2;
                                TraceLoad.error("MadnessXEngine:2621", th);
                            }
                        }
                        try {
                            strMapJson2 = MadnessXEngine.mapJson(XposedHelpers.callMethod(obj, "getLocalExt", new Object[0]));
                        } catch (Throwable th13) {
                            TraceLoad.error("MadnessXEngine:2603", th13);
                            strMapJson2 = "";
                        }
                        MadnessXEngine.STREAK_TEMPLATE_OBJ = objCallMethod2;
                        if (objCallMethod != null) {
                            try {
                                strUrlFromBytes = MadnessXEngine.urlFromBytes((byte[]) XposedHelpers.callMethod(objCallMethod, "toByteArray", new Object[0]));
                            } catch (Throwable th14) {
                                TraceLoad.error("MadnessXEngine:2605", th14);
                                strUrlFromBytes = "";
                            }
                            SharedPreferences.Editor editorEdit = sharedPreferencesSp.edit();
                            if (str3 == null) {
                                str3 = "";
                            }
                            SharedPreferences.Editor editorPutString = editorEdit.putString("streak_tpl_content", str3);
                            if (strB64 == null) {
                                str6 = "";
                            } else {
                                str6 = strB64;
                            }
                            SharedPreferences.Editor editorPutString2 = editorPutString.putString("streak_tpl_pb", str6).putString("streak_tpl_type", String.valueOf(intValue)).putString("streak_tpl_scene", strValueOf).putString("streak_tpl_source", strValueOf2).putString("streak_tpl_transient", str4).putString("streak_tpl_persistent", str5).putString("streak_tpl_ext", strMapJson).putString("streak_tpl_local_ext", strMapJson2);
                            if (objCallMethod2 == null) {
                                name = "";
                            } else {
                                name = objCallMethod2.getClass().getName();
                            }
                            SharedPreferences.Editor editorPutString3 = editorPutString2.putString("streak_tpl_class", name).putString("streak_tpl_parcel", MadnessXEngine.parcel64(objCallMethod2));
                            if (strUrlFromBytes == null) {
                                strUrlFromBytes = "";
                            }
                            editorPutString3.putString("streak_custom_url", strUrlFromBytes).apply();
                        } else {
                            strUrlFromBytes = "";
                            SharedPreferences.Editor editorEdit2 = sharedPreferencesSp.edit();
                            if (str3 == null) {
                                str3 = "";
                            }
                            SharedPreferences.Editor editorPutString4 = editorEdit2.putString("streak_tpl_content", str3);
                            if (strB64 == null) {
                                str6 = "";
                            } else {
                                str6 = strB64;
                            }
                            SharedPreferences.Editor editorPutString5 = editorPutString4.putString("streak_tpl_pb", str6).putString("streak_tpl_type", String.valueOf(intValue)).putString("streak_tpl_scene", strValueOf).putString("streak_tpl_source", strValueOf2).putString("streak_tpl_transient", str4).putString("streak_tpl_persistent", str5).putString("streak_tpl_ext", strMapJson).putString("streak_tpl_local_ext", strMapJson2);
                            if (objCallMethod2 == null) {
                                name = "";
                            } else {
                                name = objCallMethod2.getClass().getName();
                            }
                            SharedPreferences.Editor editorPutString6 = editorPutString5.putString("streak_tpl_class", name).putString("streak_tpl_parcel", MadnessXEngine.parcel64(objCallMethod2));
                            if (strUrlFromBytes == null) {
                                strUrlFromBytes = "";
                            }
                            editorPutString6.putString("streak_custom_url", strUrlFromBytes).apply();
                        }
                    } else {
                        j2 = jBegin;
                    }
                    MadnessXEngine.CAPTURE_ARMED = MadnessXEngine.DEBUG;
                    MadnessXEngine.toast("Стикер выбран ✓ (ничего не отправлено)");
                    StringBuilder sbAppend = new StringBuilder().append("CAPTURE (no-send) type=").append(intValue).append(" pb=");
                    if (strB64 != null) {
                        z = true;
                    }
                    MadnessXEngine.SLog(sbAppend.append(z).toString());
                    methodHookParam.setResult((Object) null);
                    j = j2;
                }
                TraceLoad.end("MadnessXEngine.SendLog.beforeHookedMethod", jBegin);
                return;
            } catch (Throwable th15) {
                th = th15;
                j = jBegin;
                TraceLoad.error("MadnessXEngine:2621", th);
            }
        }
    }

    static final class SendRespLog extends XC_MethodHook<? extends SendRespLog> {
        SendRespLog() {
        }

        protected void afterHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) {
            boolean z = MadnessXEngine.DEBUG;
            long jBegin = TraceLoad.begin();
            try {
                Object obj = methodHookParam.thisObject;
                StringBuilder sbAppend = new StringBuilder().append("SEND-RESP status=").append(XposedHelpers.getObjectField(obj, "status")).append(" check_code=").append(XposedHelpers.getObjectField(obj, "check_code")).append(" check_message=").append(XposedHelpers.getObjectField(obj, "check_message")).append(" filter_reason=").append(XposedHelpers.getObjectField(obj, "filter_reason")).append(" filtered_content=").append(XposedHelpers.getObjectField(obj, "filtered_content")).append(" extra_info=").append(XposedHelpers.getObjectField(obj, "extra_info")).append(" serverMsgId=").append(XposedHelpers.getObjectField(obj, "server_message_id")).append(" clientMsgId=").append(XposedHelpers.getObjectField(obj, "client_message_id")).append(" newTicket=");
                if (XposedHelpers.getObjectField(obj, "new_ticket") != null) {
                    z = true;
                }
                MadnessXEngine.SLog(sbAppend.append(z).toString());
            } catch (Throwable th) {
                try {
                    TraceLoad.error("MadnessXEngine:4103", th);
                } finally {
                    TraceLoad.end("MadnessXEngine.SendRespLog.afterHookedMethod", jBegin);
                }
            }
        }
    }

    static final class ServiceStateRegion extends XC_MethodHook<? extends ServiceStateRegion> {
        ServiceStateRegion() {
        }

        protected void afterHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) {
            long jBegin = TraceLoad.begin();
            try {
                methodHookParam.setResult("getOperatorNumeric".equals(methodHookParam.method == null ? "" : methodHookParam.method.getName()) ? MadnessXEngine.regionPref("net_op", "722310") : MadnessXEngine.regionPref("net_op_name", "Claro AR"));
            } catch (Throwable th) {
                try {
                    TraceLoad.error("MadnessXEngine:3897", th);
                } finally {
                    TraceLoad.end("MadnessXEngine.ServiceStateRegion.afterHookedMethod", jBegin);
                }
            }
        }
    }

    static final class SideSlotForce extends XC_MethodHook<? extends SideSlotForce> {
        final ClassLoader cl;

        SideSlotForce(ClassLoader classLoader) {
            this.cl = classLoader;
        }

        protected void afterHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) {
            String str;
            String str2;
            boolean zEquals = MadnessXEngine.DEBUG;
            long jBegin = TraceLoad.begin();
            try {
                if (MadnessXEngine.prefEq("read_ticks", "1")) {
                    Object result = methodHookParam.getResult();
                    if (result == null || MadnessXEngine.firstBooleanField(result)) {
                        String str3 = "MadnessXEngine.SideSlotForce.afterHookedMethod";
                        str2 = str3;
                    } else {
                        if (methodHookParam.args == null || methodHookParam.args.length < 2 || methodHookParam.args[1] == null) {
                            str = "MadnessXEngine.SideSlotForce.afterHookedMethod";
                        } else {
                            Object obj = methodHookParam.args[1];
                            try {
                                if (Boolean.TRUE.equals(XposedHelpers.callStaticMethod(XposedHelpers.findClass("X.0TNH", this.cl), "LJI", new Object[]{obj}))) {
                                    try {
                                        zEquals = Boolean.TRUE.equals(XposedHelpers.callMethod(obj, "isSuccessStatus", new Object[0]));
                                    } catch (Throwable th) {
                                        TraceLoad.error("MadnessXEngine:5055", th);
                                    }
                                    if (zEquals) {
                                        MadnessXEngine.setFirstBooleanField(result, true);
                                        if (MadnessXEngine.sideForceDump < 10) {
                                            MadnessXEngine.sideForceDump++;
                                            MadnessXEngine.RLog("SIDE force assemble");
                                        }
                                    } else {
                                        str = "MadnessXEngine.SideSlotForce.afterHookedMethod";
                                    }
                                    return;
                                }
                                str = "MadnessXEngine.SideSlotForce.afterHookedMethod";
                            } catch (Throwable th2) {
                                th = th2;
                                try {
                                    TraceLoad.error("MadnessXEngine:5059", th);
                                    int i = MadnessXEngine.sideForceDump;
                                    MadnessXEngine.sideForceDump = i + 1;
                                    if (i < 10) {
                                        MadnessXEngine.RLog("SIDE force error=" + th);
                                    }
                                } finally {
                                    TraceLoad.end("MadnessXEngine.SideSlotForce.afterHookedMethod", jBegin);
                                }
                            }
                        }
                        str2 = str;
                    }
                } else {
                    str2 = "MadnessXEngine.SideSlotForce.afterHookedMethod";
                }
                TraceLoad.end(str2, jBegin);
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
            long jBegin = TraceLoad.begin();
            try {
                if (MadnessXEngine.mtkClass != null && MadnessXEngine.prefEq("read_ticks", "1")) {
                    Boolean bool = MadnessXEngine.nativeReadByUuid.get(this.uuid);
                    Class<?> cls = MadnessXEngine.mtkClass;
                    Object[] objArr = new Object[3];
                    objArr[0] = this.box;
                    objArr[1] = Boolean.valueOf(this.ok);
                    objArr[2] = Integer.valueOf(Boolean.TRUE.equals(bool) ? 1 : 0);
                    XposedHelpers.callStaticMethod(cls, "drawSendCheck", objArr);
                    return;
                }
                TraceLoad.end("MadnessXEngine.SideTickRetry.run", jBegin);
            } catch (Throwable th) {
                try {
                    TraceLoad.error("MadnessXEngine:5185", th);
                } finally {
                    TraceLoad.end("MadnessXEngine.SideTickRetry.run", jBegin);
                }
            }
        }
    }

    static final class SidebarFragRes<T extends SidebarFragRes<T>> extends XC_MethodHook<SidebarFragRes<T>> {
        SidebarFragRes() {
        }

        protected void afterHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) {
            Object objCallMethod;
            long jBegin = TraceLoad.begin();
            try {
                Object obj = methodHookParam.thisObject;
                String lowerCase = obj.getClass().getName().toLowerCase();
                if (!lowerCase.contains("sidebar") && !lowerCase.contains("pagemenu")) {
                    TraceLoad.end("MadnessXEngine.SidebarFragRes.afterHookedMethod", jBegin);
                    return;
                }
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
                if (objCallMethod != null && MadnessXEngine.mtkClass != null) {
                    XposedHelpers.callStaticMethod(MadnessXEngine.mtkClass, "onSidebarView", new Object[]{objCallMethod});
                }
            } catch (Throwable th) {
                try {
                    TraceLoad.error("MadnessXEngine:6238", th);
                } finally {
                    TraceLoad.end("MadnessXEngine.SidebarFragRes.afterHookedMethod", jBegin);
                }
            }
        }
    }

    static final class SimStateSpoof<A, B extends A & Comparable<B>> extends XC_MethodHook {
        SimStateSpoof() {
        }

        protected void afterHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) {
            long jBegin = TraceLoad.begin();
            try {
                Object result = methodHookParam.getResult();
                int intValue = result instanceof Integer ? ((Integer) result).intValue() : 0;
                if (intValue == 0 || intValue == 1) {
                    methodHookParam.setResult(5);
                }
            } catch (Throwable th) {
                try {
                    TraceLoad.error("MadnessXEngine:3885", th);
                } finally {
                    TraceLoad.end("MadnessXEngine.SimStateSpoof.afterHookedMethod", jBegin);
                }
            }
        }
    }

    static final class SkipImageWatermark<T extends SkipImageWatermark<T>> extends XC_MethodHook<SkipImageWatermark<T>> {
        SkipImageWatermark() {
        }

        protected void beforeHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) {
            String str;
            String str2;
            long jBegin = TraceLoad.begin();
            try {
                if (methodHookParam.args != null && methodHookParam.args.length >= 3 && (methodHookParam.args[1] instanceof String) && (methodHookParam.args[2] instanceof String)) {
                    String str3 = (String) methodHookParam.args[1];
                    String str4 = (String) methodHookParam.args[2];
                    if (str3 == null || !new File(str3).exists()) {
                        str2 = (str4 == null || !new File(str4).exists()) ? null : str4;
                    } else {
                        str2 = str3;
                    }
                    if (str2 == null) {
                        str = "MadnessXEngine.SkipImageWatermark.beforeHookedMethod";
                    } else {
                        if (str2.equals(str3)) {
                            str3 = str4;
                        }
                        if (str3 != null && !str3.equals(str2)) {
                            try {
                                MadnessXEngine.copyFile(str2, str3);
                            } catch (Throwable th) {
                                TraceLoad.error("MadnessXEngine:4440", th);
                            }
                        }
                        MadnessXEngine.MDbg("MadnessXEngine WM-SKIP image in=" + str2 + " -> out=" + str3);
                        methodHookParam.setResult((Object) null);
                    }
                    return;
                }
                str = "MadnessXEngine.SkipImageWatermark.beforeHookedMethod";
                TraceLoad.end(str, jBegin);
            } catch (Throwable th2) {
                try {
                    TraceLoad.error("MadnessXEngine:4443", th2);
                } finally {
                    TraceLoad.end("MadnessXEngine.SkipImageWatermark.beforeHookedMethod", jBegin);
                }
            }
        }
    }

    static final class SkipImg2<Z> extends XC_MethodHook<Map<List<Map<Z, List<Z>>>, Set<Map<Z, Z[]>>>> {
        SkipImg2() {
        }

        protected void beforeHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) {
            String str;
            String str2;
            long jBegin = TraceLoad.begin();
            try {
                if (methodHookParam.args != null && methodHookParam.args.length >= 2 && (methodHookParam.args[0] instanceof String) && (methodHookParam.args[1] instanceof String)) {
                    String str3 = (String) methodHookParam.args[0];
                    String str4 = (String) methodHookParam.args[1];
                    if (str3 == null || !new File(str3).exists()) {
                        str2 = (str4 == null || !new File(str4).exists()) ? null : str4;
                    } else {
                        str2 = str3;
                    }
                    if (str2 == null) {
                        str = "MadnessXEngine.SkipImg2.beforeHookedMethod";
                    } else {
                        if (str2.equals(str3)) {
                            str3 = str4;
                        }
                        if (str3 != null && !str3.equals(str2)) {
                            try {
                                MadnessXEngine.copyFile(str2, str3);
                            } catch (Throwable th) {
                                TraceLoad.error("MadnessXEngine:4459", th);
                            }
                        }
                        methodHookParam.setResult((Object) null);
                    }
                    return;
                }
                str = "MadnessXEngine.SkipImg2.beforeHookedMethod";
                TraceLoad.end(str, jBegin);
            } catch (Throwable th2) {
                try {
                    TraceLoad.error("MadnessXEngine:4462", th2);
                } finally {
                    TraceLoad.end("MadnessXEngine.SkipImg2.beforeHookedMethod", jBegin);
                }
            }
        }
    }

    static final class SkipVideoWatermark<T extends SkipVideoWatermark<T>> extends XC_MethodHook<SkipVideoWatermark<T>> {
        SkipVideoWatermark() {
        }

        protected void beforeHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) {
            String str;
            Object obj;
            String str2;
            boolean z = true;
            long jBegin = TraceLoad.begin();
            try {
                Object obj2 = (methodHookParam.args == null || methodHookParam.args.length <= 0) ? null : methodHookParam.args[0];
                if (obj2 == null) {
                    str2 = "MadnessXEngine.SkipVideoWatermark.beforeHookedMethod";
                } else {
                    String str3 = (String) MadnessXEngine.rf(obj2, "inputPath");
                    String str4 = (String) MadnessXEngine.rf(obj2, "outPath");
                    Object objRf = MadnessXEngine.rf(obj2, "listener");
                    if (str3 == null || str4 == null || objRf == null) {
                        Field[] declaredFields = obj2.getClass().getDeclaredFields();
                        int length = declaredFields.length;
                        Object obj3 = objRf;
                        String str5 = null;
                        int i = 0;
                        String str6 = null;
                        String str7 = str3;
                        while (i < length) {
                            Field field = declaredFields[i];
                            try {
                                field.setAccessible(z);
                                if (field.getType() == String.class) {
                                    Object obj4 = field.get(obj2);
                                    if (obj4 instanceof String) {
                                        String str8 = (String) obj4;
                                        if (new File(str8).exists()) {
                                            if (str7 == null) {
                                                str7 = str8;
                                            }
                                        } else if (str8.startsWith("/") && str5 == null) {
                                            str5 = str8;
                                        }
                                        if (str6 == null) {
                                            str6 = str8;
                                        }
                                    }
                                } else if (obj3 == null && field.getType().getName().endsWith("WaterMarkListener") && (obj = field.get(obj2)) != null) {
                                    obj3 = obj;
                                }
                            } catch (Throwable th) {
                                TraceLoad.error("MadnessXEngine:4410", th);
                            }
                            i++;
                            z = true;
                        }
                        String str9 = str7 == null ? str6 : str7;
                        if (str4 == null) {
                            str4 = (str5 == null || str5.equals(str9)) ? str9 : str5;
                        }
                        str = str9;
                        objRf = obj3;
                    } else {
                        str = str3;
                    }
                    if (str != null) {
                        if (str4 == null) {
                            str4 = str;
                        }
                        if (!str4.equals(str)) {
                            try {
                                MadnessXEngine.copyFile(str, str4);
                            } catch (Throwable th2) {
                                TraceLoad.error("MadnessXEngine:4416", th2);
                                str4 = str;
                            }
                        }
                        MadnessXEngine.MDbg("MadnessXEngine WM-SKIP video in=" + str + " -> out=" + str4);
                        if (objRf != null) {
                            try {
                                XposedHelpers.callMethod(objRf, "onStart", new Object[0]);
                            } catch (Throwable th3) {
                                TraceLoad.error("MadnessXEngine:4419", th3);
                            }
                            try {
                                XposedHelpers.callMethod(objRf, "onSuccess", new Object[]{str4});
                            } catch (Throwable th4) {
                                TraceLoad.error("MadnessXEngine:4421", th4);
                                try {
                                    XposedHelpers.callMethod(objRf, "onSuccess", new Object[]{str});
                                } catch (Throwable th5) {
                                    TraceLoad.error("MadnessXEngine:4421", th5);
                                }
                            }
                        }
                        methodHookParam.setResult((Object) null);
                        return;
                    }
                    str2 = "MadnessXEngine.SkipVideoWatermark.beforeHookedMethod";
                }
                TraceLoad.end(str2, jBegin);
            } catch (Throwable th6) {
                try {
                    TraceLoad.error("MadnessXEngine:4424", th6);
                } finally {
                    TraceLoad.end("MadnessXEngine.SkipVideoWatermark.beforeHookedMethod", jBegin);
                }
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
            String str2;
            long jBegin = TraceLoad.begin();
            try {
                if (MadnessXEngine.mtkClass == null) {
                    str2 = "MadnessXEngine.SlotRefresh.run";
                } else {
                    synchronized (MadnessXEngine.inlineTick) {
                        str = MadnessXEngine.inlineUuid.get(this.assem);
                    }
                    if (str == null || str.equals(this.uuid)) {
                        boolean zIsReadByPeer = MadnessXEngine.isReadByPeer(this.msg, this.uuid);
                        if (this.inline) {
                            MadnessXEngine.applyInlineTick(this.assem, zIsReadByPeer, this.enc);
                        } else {
                            Object objCallMethod = XposedHelpers.callMethod(this.assem, "LJJIZ", new Object[0]);
                            if (objCallMethod instanceof View) {
                                XposedHelpers.callStaticMethod(MadnessXEngine.mtkClass, "drawSlotTick", new Object[]{objCallMethod, Boolean.valueOf(zIsReadByPeer), Boolean.TRUE, Boolean.valueOf(this.enc)});
                            }
                        }
                        return;
                    }
                    str2 = "MadnessXEngine.SlotRefresh.run";
                }
                TraceLoad.end(str2, jBegin);
            } catch (Throwable th) {
                try {
                    TraceLoad.error("MadnessXEngine:7182", th);
                } finally {
                    TraceLoad.end("MadnessXEngine.SlotRefresh.run", jBegin);
                }
            }
        }
    }

    static final class SparkThirdOpen<T extends SparkThirdOpen<T>> extends XC_MethodHook<SparkThirdOpen<T>> {
        SparkThirdOpen() {
        }

        protected void beforeHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) {
            String str;
            long jBegin = TraceLoad.begin();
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
                        str = "MadnessXEngine.SparkThirdOpen.beforeHookedMethod";
                    } else {
                        Context contextAppCtx = methodHookParam.args[0] instanceof Context ? (Context) methodHookParam.args[0] : MadnessXEngine.appCtx();
                        if (contextAppCtx == null) {
                            contextAppCtx = MadnessXEngine.appCtx();
                        }
                        if (MadnessXEngine.openDirect(contextAppCtx, strUnwrapSafeLink)) {
                            methodHookParam.setResult((Object) null);
                        }
                    }
                    return;
                }
                str = "MadnessXEngine.SparkThirdOpen.beforeHookedMethod";
                TraceLoad.end(str, jBegin);
            } catch (Throwable th) {
                try {
                    TraceLoad.error("MadnessXEngine:5275", th);
                    int i = MadnessXEngine.linkDump;
                    MadnessXEngine.linkDump = i + 1;
                    if (i < 25) {
                        MadnessXEngine.RLog("SPARK error=" + th);
                    }
                } finally {
                    TraceLoad.end("MadnessXEngine.SparkThirdOpen.beforeHookedMethod", jBegin);
                }
            }
        }
    }

    static final class StatusText<A, B extends A & Comparable<B>> extends XC_MethodHook {
        static long calls;
        static long lastLog;

        StatusText() {
        }

        protected void afterHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) {
            TraceLoad.end("MadnessXEngine.StatusText.afterHookedMethod", TraceLoad.begin());
        }

        protected void beforeHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) {
            String str;
            long jBegin = TraceLoad.begin();
            try {
                if (MadnessXEngine.mtkClass != null && methodHookParam.args != null && methodHookParam.args.length != 0 && (methodHookParam.args[0] instanceof CharSequence)) {
                    if (methodHookParam.thisObject instanceof View) {
                        Object tag = ((View) methodHookParam.thisObject).getTag();
                        if ((tag instanceof String) && MadnessXEngine.isTickGlyph((String) tag)) {
                            str = "MadnessXEngine.StatusText.beforeHookedMethod";
                            methodHookParam.args[0] = tag;
                        }
                    }
                    CharSequence charSequence = (CharSequence) methodHookParam.args[0];
                    if (charSequence.length() > 0 && charSequence.length() < 8192 && charSequence.toString().indexOf(8291) >= 0) {
                        try {
                            Object objCallStaticMethod = XposedHelpers.callStaticMethod(MadnessXEngine.mtkClass, "decorateDecrypted", new Object[]{methodHookParam.thisObject, charSequence});
                            if (objCallStaticMethod != null) {
                                methodHookParam.args[0] = objCallStaticMethod;
                            }
                        } catch (Throwable th) {
                            TraceLoad.error("MadnessXEngine:4518", th);
                        }
                    }
                    return;
                }
                str = "MadnessXEngine.StatusText.beforeHookedMethod";
                TraceLoad.end(str, jBegin);
            } catch (Throwable th2) {
                try {
                    TraceLoad.error("MadnessXEngine:4520", th2);
                } finally {
                    TraceLoad.end("MadnessXEngine.StatusText.beforeHookedMethod", jBegin);
                }
            }
        }
    }

    static final class StickerDlAction extends XC_MethodHook<? extends StickerDlAction> {
        final ClassLoader cl;

        StickerDlAction(ClassLoader classLoader) {
            this.cl = classLoader;
        }

        protected void beforeHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) {
            String str;
            String str2;
            String str3;
            boolean z = MadnessXEngine.DEBUG;
            long jBegin = TraceLoad.begin();
            try {
                if (!MadnessXEngine.prefEq("sticker_dl", "1") || methodHookParam.args == null || methodHookParam.args.length < 1 || methodHookParam.args[0] == null) {
                    str = "MadnessXEngine.StickerDlAction.beforeHookedMethod";
                } else {
                    Object obj = methodHookParam.args[0];
                    Object objectField = XposedHelpers.getObjectField(obj, "LIZJ");
                    if (objectField instanceof List) {
                        List list = (List) objectField;
                        if (list.isEmpty()) {
                            str2 = "MadnessXEngine.StickerDlAction.beforeHookedMethod";
                        } else {
                            Iterator it = list.iterator();
                            while (it.hasNext()) {
                                if ("mds_sticker_dl".equals(MadnessXEngine.strField(it.next(), "LIZ"))) {
                                    str = "MadnessXEngine.StickerDlAction.beforeHookedMethod";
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
                                if (intField == 0 && objectField4 != null && "X.0zdl".equals(objectField4.getClass().getName())) {
                                    try {
                                        intField = XposedHelpers.getIntField(objectField4, "LIZ");
                                    } catch (Throwable th) {
                                        TraceLoad.error("MadnessXEngine:7228", th);
                                    }
                                }
                                objectField2 = objectField3;
                            }
                            if (z) {
                                if (objectField2 == null) {
                                    objectField2 = XposedHelpers.getObjectField(list.get(list.size() - 1), "LIZIZ");
                                }
                                if (objectField2 != null) {
                                    String strStickerUrlOf = MadnessXEngine.stickerUrlOf(this.cl, XposedHelpers.getObjectField(obj, "LIZIZ"));
                                    MadnessXEngine.StkLog("panel rows=" + list.size() + " icon=" + intField + " url=" + strStickerUrlOf);
                                    if (strStickerUrlOf == null) {
                                        str3 = "MadnessXEngine.StickerDlAction.beforeHookedMethod";
                                    } else {
                                        Object objMakeMenuItem = MadnessXEngine.makeMenuItem(this.cl, objectField2, intField, "Скачать", strStickerUrlOf);
                                        if (objMakeMenuItem == null) {
                                            str2 = "MadnessXEngine.StickerDlAction.beforeHookedMethod";
                                            str = str2;
                                        } else {
                                            ArrayList arrayList = new ArrayList(list);
                                            arrayList.add(objMakeMenuItem);
                                            XposedHelpers.setObjectField(obj, "LIZJ", arrayList);
                                        }
                                    }
                                    return;
                                }
                                str3 = "MadnessXEngine.StickerDlAction.beforeHookedMethod";
                                str = str3;
                            } else {
                                str = "MadnessXEngine.StickerDlAction.beforeHookedMethod";
                            }
                        }
                    } else {
                        str2 = "MadnessXEngine.StickerDlAction.beforeHookedMethod";
                    }
                    str = str2;
                }
                TraceLoad.end(str, jBegin);
            } catch (Throwable th2) {
                try {
                    TraceLoad.error("MadnessXEngine:7241", th2);
                    MadnessXEngine.StkLog("panel error=" + th2);
                } finally {
                    TraceLoad.end("MadnessXEngine.StickerDlAction.beforeHookedMethod", jBegin);
                }
            }
        }
    }

    static final class StickerDlIcon extends XC_MethodHook<StickerDlIcon[][][]> {
        StickerDlIcon() {
        }

        protected void afterHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) {
            String str;
            String str2;
            long jBegin = TraceLoad.begin();
            try {
                if (methodHookParam.args == null || methodHookParam.args.length < 2 || MadnessXEngine.mtkClass == null) {
                    str = "MadnessXEngine.StickerDlIcon.afterHookedMethod";
                    str2 = str;
                } else {
                    Object objFieldOfType = MadnessXEngine.fieldOfType(methodHookParam.thisObject, List.class);
                    if (objFieldOfType instanceof List) {
                        List list = (List) objFieldOfType;
                        int intValue = ((Integer) methodHookParam.args[1]).intValue();
                        if (intValue >= 0 && intValue < list.size()) {
                            if ("mds_sticker_dl".equals(MadnessXEngine.strField(list.get(intValue), "LIZ"))) {
                                Object objectField = XposedHelpers.getObjectField(methodHookParam.args[0], "itemView");
                                if (objectField instanceof View) {
                                    XposedHelpers.callStaticMethod(MadnessXEngine.mtkClass, "paintStickerDlIcon", new Object[]{objectField});
                                }
                            } else {
                                str2 = "MadnessXEngine.StickerDlIcon.afterHookedMethod";
                            }
                            return;
                        }
                        str = "MadnessXEngine.StickerDlIcon.afterHookedMethod";
                        str2 = str;
                    } else {
                        str2 = "MadnessXEngine.StickerDlIcon.afterHookedMethod";
                    }
                }
                TraceLoad.end(str2, jBegin);
            } catch (Throwable th) {
                try {
                    TraceLoad.error("MadnessXEngine:8398", th);
                } finally {
                    TraceLoad.end("MadnessXEngine.StickerDlIcon.afterHookedMethod", jBegin);
                }
            }
        }
    }

    static final class StopLocation extends XC_MethodHook<? extends StopLocation> {
        StopLocation() {
        }

        protected void beforeHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) {
            long jBegin = TraceLoad.begin();
            try {
                if (MadnessXEngine.blockChecksOn()) {
                    methodHookParam.setResult((Object) null);
                }
            } finally {
                TraceLoad.end("MadnessXEngine.StopLocation.beforeHookedMethod", jBegin);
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
            long jBegin = TraceLoad.begin();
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
                    TraceLoad.error("MadnessXEngine:2497", th);
                }
                MadnessXEngine.persistSoon();
            } catch (Throwable th2) {
                try {
                    TraceLoad.error("MadnessXEngine:2499", th2);
                } finally {
                    TraceLoad.end("MadnessXEngine.StreakGrab.afterHookedMethod", jBegin);
                }
            }
        }
    }

    static final class StreakTick implements Runnable {
        StreakTick() {
        }

        @Override
        public void run() {
            long jBegin = TraceLoad.begin();
            try {
                try {
                    MadnessXEngine.streakMaybeSend("tick");
                } catch (Throwable th) {
                    TraceLoad.error("MadnessXEngine:374", th);
                }
                try {
                    new Handler(Looper.getMainLooper()).postDelayed(this, 60000L);
                } catch (Throwable th2) {
                    TraceLoad.error("MadnessXEngine:375", th2);
                }
                TraceLoad.end("MadnessXEngine.StreakTick.run", jBegin);
            } catch (Throwable th3) {
                TraceLoad.end("MadnessXEngine.StreakTick.run", jBegin);
                throw th3;
            }
        }
    }

    static final class SubscriptionRegion<T extends SubscriptionRegion<T>> extends XC_MethodHook<SubscriptionRegion<T>> {
        SubscriptionRegion() {
        }

        protected void afterHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) {
            Object objValueOf;
            long jBegin = TraceLoad.begin();
            try {
                String name = methodHookParam.method == null ? "" : methodHookParam.method.getName();
                String strRegionPref = MadnessXEngine.regionPref("sim_op", "722310");
                String strSubstring = strRegionPref.length() >= 3 ? strRegionPref.substring(0, 3) : "722";
                String strSubstring2 = strRegionPref.length() > 3 ? strRegionPref.substring(3) : "310";
                if ("getCountryIso".equals(name)) {
                    objValueOf = MadnessXEngine.regionPref("sim_country", "ar");
                } else if ("getCarrierName".equals(name)) {
                    objValueOf = MadnessXEngine.regionPref("sim_op_name", "Claro AR");
                } else {
                    if (!"getMccString".equals(name)) {
                        if ("getMncString".equals(name)) {
                            methodHookParam.setResult(strSubstring2);
                        } else if ("getMcc".equals(name)) {
                            objValueOf = Integer.valueOf(Integer.parseInt(strSubstring));
                        } else if ("getMnc".equals(name)) {
                            objValueOf = Integer.valueOf(Integer.parseInt(strSubstring2));
                        }
                    }
                    objValueOf = strSubstring;
                }
                methodHookParam.setResult(objValueOf);
            } catch (Throwable th) {
                try {
                    TraceLoad.error("MadnessXEngine:3863", th);
                } finally {
                    TraceLoad.end("MadnessXEngine.SubscriptionRegion.afterHookedMethod", jBegin);
                }
            }
        }
    }

    static final class SystemPropRegion<T extends SystemPropRegion<T>> extends XC_MethodHook<SystemPropRegion<T>> {
        SystemPropRegion() {
        }

        protected void afterHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) {
            String str;
            String strSystemRegionKey;
            String str2;
            long jBegin = TraceLoad.begin();
            try {
                if (methodHookParam.args == null || methodHookParam.args.length == 0 || !(methodHookParam.args[0] instanceof String)) {
                    str = "MadnessXEngine.SystemPropRegion.afterHookedMethod";
                } else {
                    String str3 = (String) methodHookParam.args[0];
                    String lowerCase = str3.toLowerCase(Locale.US);
                    if (!MadnessXEngine.blockChecksOn()) {
                        strSystemRegionKey = MadnessXEngine.systemRegionKey(str3);
                        if (strSystemRegionKey == null) {
                            if (strSystemRegionKey.contains("country")) {
                                str2 = "ar";
                            } else if (strSystemRegionKey.contains("name")) {
                                str2 = "Claro AR";
                            } else {
                                str2 = "722310";
                            }
                            methodHookParam.setResult(MadnessXEngine.regionPref(strSystemRegionKey, str2));
                            return;
                        }
                        str = "MadnessXEngine.SystemPropRegion.afterHookedMethod";
                    } else if (lowerCase.startsWith("net.dns") || lowerCase.contains("private_dns")) {
                        str = "MadnessXEngine.SystemPropRegion.afterHookedMethod";
                        methodHookParam.setResult("");
                    } else if (lowerCase.equals("ro.debuggable")) {
                        str = "MadnessXEngine.SystemPropRegion.afterHookedMethod";
                        methodHookParam.setResult("0");
                    } else if (lowerCase.equals("ro.secure")) {
                        str = "MadnessXEngine.SystemPropRegion.afterHookedMethod";
                        methodHookParam.setResult("1");
                    } else if (lowerCase.equals("ro.build.tags")) {
                        str = "MadnessXEngine.SystemPropRegion.afterHookedMethod";
                        methodHookParam.setResult("release-keys");
                    } else if (lowerCase.equals("ro.boot.flash.locked")) {
                        str = "MadnessXEngine.SystemPropRegion.afterHookedMethod";
                        methodHookParam.setResult("1");
                    } else if (lowerCase.equals("ro.boot.verifiedbootstate")) {
                        str = "MadnessXEngine.SystemPropRegion.afterHookedMethod";
                        methodHookParam.setResult("green");
                    } else {
                        strSystemRegionKey = MadnessXEngine.systemRegionKey(str3);
                        if (strSystemRegionKey == null) {
                            if (strSystemRegionKey.contains("country")) {
                                str2 = "ar";
                            } else if (strSystemRegionKey.contains("name")) {
                                str2 = "Claro AR";
                            } else {
                                str2 = "722310";
                            }
                            methodHookParam.setResult(MadnessXEngine.regionPref(strSystemRegionKey, str2));
                            return;
                        }
                        str = "MadnessXEngine.SystemPropRegion.afterHookedMethod";
                    }
                }
                TraceLoad.end(str, jBegin);
            } catch (Throwable th) {
                try {
                    TraceLoad.error("MadnessXEngine:3843", th);
                } finally {
                    TraceLoad.end("MadnessXEngine.SystemPropRegion.afterHookedMethod", jBegin);
                }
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
            long jBegin = TraceLoad.begin();
            try {
                methodHookParam.setResult(MadnessXEngine.regionPref(this.key, this.def));
            } catch (Throwable th) {
                try {
                    TraceLoad.error("MadnessXEngine:3874", th);
                    methodHookParam.setResult(this.def);
                } finally {
                    TraceLoad.end("MadnessXEngine.TeleSpoof.afterHookedMethod", jBegin);
                }
            }
        }
    }

    static final class ToastMakeProbe<A, B extends A & Comparable<B>> extends XC_MethodHook {
        ToastMakeProbe() {
        }

        protected void beforeHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) {
            long jBegin = TraceLoad.begin();
            try {
                CharSequence charSequence = (methodHookParam.args == null || methodHookParam.args.length <= 1 || !(methodHookParam.args[1] instanceof CharSequence)) ? null : (CharSequence) methodHookParam.args[1];
                if (MadnessXEngine.toast2Probed) {
                    TraceLoad.end("MadnessXEngine.ToastMakeProbe.beforeHookedMethod", jBegin);
                    return;
                } else {
                    MadnessXEngine.toast2Probed = true;
                    MadnessXEngine.MDbg("MadnessXEngine TOAST-MAKE text=\"" + ((Object) charSequence) + "\"\n" + Log.getStackTraceString(new Throwable()));
                }
            } catch (Throwable th) {
                try {
                    TraceLoad.error("MadnessXEngine:6719", th);
                } finally {
                    TraceLoad.end("MadnessXEngine.ToastMakeProbe.beforeHookedMethod", jBegin);
                }
            }
        }
    }

    static final class ToastProbe<A, B extends A & Comparable<B>> extends XC_MethodHook {
        final String label;

        ToastProbe(String str) {
            this.label = str;
        }

        protected void beforeHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) {
            long jBegin = TraceLoad.begin();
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
                    return;
                }
                TraceLoad.end("MadnessXEngine.ToastProbe.beforeHookedMethod", jBegin);
            } catch (Throwable th) {
                try {
                    TraceLoad.error("MadnessXEngine:6591", th);
                } finally {
                    TraceLoad.end("MadnessXEngine.ToastProbe.beforeHookedMethod", jBegin);
                }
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
            long jBegin = TraceLoad.begin();
            try {
                MadnessXEngine.nativeToast(this.c, this.m);
            } finally {
                TraceLoad.end("MadnessXEngine.ToastRun.run", jBegin);
            }
        }
    }

    static final class ToastShowProbe<T extends ToastShowProbe<T>> extends XC_MethodHook<ToastShowProbe<T>> {
        ToastShowProbe() {
        }

        protected void beforeHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) {
            long jBegin = TraceLoad.begin();
            try {
                if (MadnessXEngine.toastShowLogged) {
                    TraceLoad.end("MadnessXEngine.ToastShowProbe.beforeHookedMethod", jBegin);
                    return;
                } else {
                    MadnessXEngine.toastShowLogged = true;
                    MadnessXEngine.MDbg("MadnessXEngine TOAST-SHOW:\n" + Log.getStackTraceString(new Throwable()));
                }
            } catch (Throwable th) {
                try {
                    TraceLoad.error("MadnessXEngine:6663", th);
                } finally {
                    TraceLoad.end("MadnessXEngine.ToastShowProbe.beforeHookedMethod", jBegin);
                }
            }
        }
    }

    static final class TraceLoad {
        static final ConcurrentHashMap<String, Long> errors = new ConcurrentHashMap<>();
        static final ConcurrentHashMap<String, Stat> stats = new ConcurrentHashMap<>();

        class Anon2<T extends Anon2<T>> extends Object<Anon2<T>> implements Runnable {
            Anon2() {
            }

            @Override
            public void run() {
                while (true) {
                    try {
                        Thread.sleep(10000L);
                        for (Map.Entry<String, Stat> entry : TraceLoad.stats.entrySet()) {
                            Stat value = entry.getValue();
                            synchronized (value) {
                                try {
                                    if (value.count > 0) {
                                        Log.i("MadnessXDiagnostic", entry.getKey() + " " + value.drain());
                                    }
                                } catch (Throwable th) {
                                    throw th;
                                }
                            }
                        }
                        TraceLoad.cacheReport();
                        Log.i("MadnessXDiagnostic", "MEM javaUsed=" + (Runtime.getRuntime().totalMemory() - Runtime.getRuntime().freeMemory()) + " javaMax=" + Runtime.getRuntime().maxMemory() + " nativeAllocated=" + Debug.getNativeHeapAllocatedSize());
                    } catch (InterruptedException e) {
                        return;
                    } catch (Throwable th2) {
                        Log.e("MadnessXDiagnostic", "report", th2);
                    }
                }
            }
        }

        static final class Stat<T extends Stat<T>> extends Object<Stat<T>> {
            long count;
            long lastSlow;
            long max;
            long total;

            Stat() {
            }

            synchronized void add(long j, String str) {
                boolean z = MadnessXEngine.DEBUG;
                this.count++;
                this.total += j;
                this.max = Math.max(this.max, j);
                long jUptimeMillis = SystemClock.uptimeMillis();
                if (j > 16000000 && jUptimeMillis - this.lastSlow > 2000) {
                    this.lastSlow = jUptimeMillis;
                    StringBuilder sbAppend = new StringBuilder().append("SLOW ").append(str).append(" wallMs=").append(j / 1000000.0d).append(" main=");
                    if (Looper.myLooper() == Looper.getMainLooper()) {
                        z = true;
                    }
                    Log.i("MadnessXDiagnostic", sbAppend.append(z).toString());
                }
            }

            synchronized String drain() {
                String str;
                str = "calls=" + this.count + " totalWallMs=" + (this.total / 1000000.0d) + " maxWallMs=" + (this.max / 1000000.0d);
                this.max = 0L;
                this.total = 0L;
                this.count = 0L;
                return str;
            }
        }

        TraceLoad() {
        }

        static long begin() {
            return 0L;
        }

        static void cacheReport() {
            new Handler(Looper.getMainLooper()).post(new Runnable() {
                @Override
                public void run() {
                    int size;
                    try {
                        synchronized (MadnessXEngine.videoOwner) {
                            size = MadnessXEngine.videoOwner.size();
                        }
                        Log.i("MadnessXDiagnostic", "CACHE videos=" + size + " dislikeButtons=" + MadnessXEngine.assemDislikeBtn.size() + " dislikeAssemblies=" + MadnessXEngine.dislikeBtnAssem.size() + " users=" + MadnessXEngine.USERS.size() + " streaks=" + MadnessXEngine.STREAKS.size() + " translatedComments=" + MadnessXEngine.XLATE_DONE.size() + " readStates=" + MadnessXEngine.nativeReadByUuid.size() + " messageRoots=" + MadnessXEngine.messageRootByUuid.size());
                    } catch (Throwable th) {
                        Log.e("MadnessXDiagnostic", "cache counts", th);
                    }
                }
            });
        }

        static void end(String str, long j) {
            Stat statPutIfAbsent;
            if (j == 0) {
                return;
            }
            ConcurrentHashMap<String, Stat> concurrentHashMap = stats;
            Stat stat = concurrentHashMap.get(str);
            if (stat == null && (statPutIfAbsent = concurrentHashMap.putIfAbsent(str, (stat = new Stat()))) != null) {
                stat = statPutIfAbsent;
            }
            stat.add(SystemClock.elapsedRealtimeNanos() - j, str);
        }

        static void error(String str, Throwable th) {
        }

        static void start() {
        }
    }

    static final class TreeDump implements Runnable {
        final View root;

        TreeDump(View view) {
            this.root = view;
        }

        @Override
        public void run() {
            long jBegin = TraceLoad.begin();
            try {
                MadnessXEngine.MLog("MadnessXEngine: === sheet tree ===");
                MadnessXEngine.dumpTree(this.root, 0);
            } catch (Throwable th) {
                try {
                    TraceLoad.error("MadnessXEngine:6139", th);
                } finally {
                    TraceLoad.end("MadnessXEngine.TreeDump.run", jBegin);
                }
            }
        }
    }

    static final class TypingBlock extends XC_MethodHook<TypingBlock[][][]> {
        TypingBlock() {
        }

        protected void beforeHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) {
            long jBegin = TraceLoad.begin();
            try {
                if (MadnessXEngine.typingOffPref()) {
                    methodHookParam.setResult((Object) null);
                }
            } catch (Throwable th) {
                try {
                    TraceLoad.error("MadnessXEngine:2476", th);
                } finally {
                    TraceLoad.end("MadnessXEngine.TypingBlock.beforeHookedMethod", jBegin);
                }
            }
        }
    }

    static final class UnameFree<T extends UnameFree<T>> extends XC_MethodHook<UnameFree<T>> {
        UnameFree() {
        }

        protected void beforeHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) {
            String str;
            boolean z;
            String str2;
            long jBegin = TraceLoad.begin();
            try {
                if (methodHookParam.args[1] != null || !Boolean.TRUE.equals(methodHookParam.args[2])) {
                    String string = null;
                    for (Class<?> superclass = methodHookParam.thisObject.getClass(); superclass != null && string == null; superclass = superclass.getSuperclass()) {
                        for (Field field : superclass.getDeclaredFields()) {
                            if (EditText.class.isAssignableFrom(field.getType())) {
                                field.setAccessible(true);
                                Object obj = field.get(methodHookParam.thisObject);
                                if (obj != null) {
                                    Editable text = ((EditText) obj).getText();
                                    if (text == null) {
                                        string = "";
                                        break;
                                    } else {
                                        string = text.toString();
                                        break;
                                    }
                                }
                            }
                        }
                    }
                    if (string != null && string.trim().length() != 0) {
                        int i = 0;
                        while (true) {
                            if (i >= string.length()) {
                                z = MadnessXEngine.DEBUG;
                                break;
                            } else {
                                if (string.charAt(i) > 127) {
                                    z = true;
                                    break;
                                }
                                i++;
                            }
                        }
                        if (z) {
                            methodHookParam.args[0] = 3;
                            methodHookParam.args[1] = null;
                            methodHookParam.args[2] = Boolean.TRUE;
                        } else {
                            str2 = "MadnessXEngine.UnameFree.beforeHookedMethod";
                        }
                        return;
                    }
                    str = "MadnessXEngine.UnameFree.beforeHookedMethod";
                    TraceLoad.end(str2, jBegin);
                }
                str = "MadnessXEngine.UnameFree.beforeHookedMethod";
                str2 = str;
                TraceLoad.end(str2, jBegin);
            } catch (Throwable th) {
                try {
                    TraceLoad.error("MadnessXEngine:7401", th);
                } finally {
                    TraceLoad.end("MadnessXEngine.UnameFree.beforeHookedMethod", jBegin);
                }
            }
        }
    }

    static final class UnamePass extends XC_MethodHook<? extends UnamePass> {
        UnamePass() {
        }

        protected void beforeHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) {
            long jBegin = TraceLoad.begin();
            try {
                if (MadnessXEngine.hasNonLatin(methodHookParam.args[0])) {
                    methodHookParam.setResult(Boolean.TRUE);
                }
            } catch (Throwable th) {
                try {
                    TraceLoad.error("MadnessXEngine:7380", th);
                } finally {
                    TraceLoad.end("MadnessXEngine.UnamePass.beforeHookedMethod", jBegin);
                }
            }
        }
    }

    static final class UnlockDownloadAcl<A, B extends A & Comparable<B>> extends XC_MethodHook {
        UnlockDownloadAcl() {
        }

        protected void afterHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) {
            Object obj;
            long jBegin = TraceLoad.begin();
            try {
                if (!MadnessXEngine.unlockDownloadOn()) {
                    return;
                }
                if (!"getShowType".equals(methodHookParam.method.getName())) {
                    obj = "getMute".equals(methodHookParam.method.getName()) ? Boolean.FALSE : 1;
                }
                methodHookParam.setResult(obj);
            } finally {
                TraceLoad.end("MadnessXEngine.UnlockDownloadAcl.afterHookedMethod", jBegin);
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
                TraceLoad.error("MadnessXEngine:8045", th);
            }
            try {
                int intField = XposedHelpers.getIntField(obj, "showType");
                if (intField == 0 || intField == 1) {
                    XposedHelpers.setIntField(obj, "showType", 2);
                }
            } catch (Throwable th2) {
                TraceLoad.error("MadnessXEngine:8049", th2);
            }
            try {
                XposedHelpers.setObjectField(obj, "toastMsg", (Object) null);
            } catch (Throwable th3) {
                TraceLoad.error("MadnessXEngine:8050", th3);
            }
            try {
                XposedHelpers.setObjectField(obj, "popupMsg", (Object) null);
            } catch (Throwable th4) {
                TraceLoad.error("MadnessXEngine:8051", th4);
            }
            try {
                XposedHelpers.setObjectField(obj, "mute", Boolean.FALSE);
            } catch (Throwable th5) {
                TraceLoad.error("MadnessXEngine:8054", th5);
            }
        }

        protected void afterHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) {
            String str;
            String str2;
            String str3;
            long jBegin = TraceLoad.begin();
            try {
                if (MadnessXEngine.unlockDownloadOn()) {
                    try {
                        Object result = methodHookParam.getResult();
                        if (result == null) {
                            str3 = "MadnessXEngine.UnlockDownloadAclFix.afterHookedMethod";
                        } else {
                            String name = methodHookParam.method.getName();
                            if ("getVideoControl".equals(name)) {
                                str = "MadnessXEngine.UnlockDownloadAclFix.afterHookedMethod";
                                try {
                                    XposedHelpers.setObjectField(result, "allowDownload", Boolean.TRUE);
                                } catch (Throwable th) {
                                    TraceLoad.error("MadnessXEngine:8024", th);
                                }
                                try {
                                    XposedHelpers.setIntField(result, "preventDownloadType", 0);
                                } catch (Throwable th2) {
                                    TraceLoad.error("MadnessXEngine:8025", th2);
                                }
                            } else {
                                if (!"getAwemeACLShareInfo".equals(name)) {
                                    openAcl(result);
                                    TraceLoad.end("MadnessXEngine.UnlockDownloadAclFix.afterHookedMethod", jBegin);
                                    return;
                                }
                                for (Field field : result.getClass().getDeclaredFields()) {
                                    if (field.getName().toLowerCase(Locale.US).indexOf("download") >= 0) {
                                        try {
                                            field.setAccessible(true);
                                            openAcl(field.get(result));
                                        } catch (Throwable th3) {
                                            TraceLoad.error("MadnessXEngine:8031", th3);
                                        }
                                    }
                                }
                                str = "MadnessXEngine.UnlockDownloadAclFix.afterHookedMethod";
                            }
                            str2 = str;
                        }
                        TraceLoad.end(str2, jBegin);
                    } catch (Throwable th4) {
                        TraceLoad.error("MadnessXEngine:8036", th4);
                    }
                } else {
                    str3 = "MadnessXEngine.UnlockDownloadAclFix.afterHookedMethod";
                }
                str2 = str3;
                TraceLoad.end(str2, jBegin);
            } catch (Throwable th5) {
                TraceLoad.end("MadnessXEngine.UnlockDownloadAclFix.afterHookedMethod", jBegin);
                throw th5;
            }
        }
    }

    static final class UnlockDownloadModel<A, B extends A & Comparable<B>> extends XC_MethodHook {
        UnlockDownloadModel() {
        }

        protected void afterHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) {
            long jBegin = TraceLoad.begin();
            try {
                if (!MadnessXEngine.unlockDownloadOn()) {
                    TraceLoad.end("MadnessXEngine.UnlockDownloadModel.afterHookedMethod", jBegin);
                    return;
                }
                try {
                    if ("isPreventDownload".equals(methodHookParam.method.getName())) {
                        methodHookParam.setResult(Boolean.FALSE);
                    }
                } catch (Throwable th) {
                    TraceLoad.error("MadnessXEngine:7265", th);
                }
                TraceLoad.end("MadnessXEngine.UnlockDownloadModel.afterHookedMethod", jBegin);
            } catch (Throwable th2) {
                TraceLoad.end("MadnessXEngine.UnlockDownloadModel.afterHookedMethod", jBegin);
                throw th2;
            }
        }

        protected void beforeHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) {
            long jBegin = TraceLoad.begin();
            try {
                if (!MadnessXEngine.unlockDownloadOn()) {
                    TraceLoad.end("MadnessXEngine.UnlockDownloadModel.beforeHookedMethod", jBegin);
                    return;
                }
                try {
                    if ("setPreventDownload".equals(methodHookParam.method.getName()) && methodHookParam.args.length > 0) {
                        methodHookParam.args[0] = Boolean.FALSE;
                    }
                } catch (Throwable th) {
                    TraceLoad.error("MadnessXEngine:7257", th);
                }
                TraceLoad.end("MadnessXEngine.UnlockDownloadModel.beforeHookedMethod", jBegin);
            } catch (Throwable th2) {
                TraceLoad.end("MadnessXEngine.UnlockDownloadModel.beforeHookedMethod", jBegin);
                throw th2;
            }
        }
    }

    static final class UserGrab<Z> extends XC_MethodHook<Map<List<Map<Z, List<Z>>>, Set<Map<Z, Z[]>>>> {
        UserGrab() {
        }

        protected void afterHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) {
            long jBegin = TraceLoad.begin();
            try {
                if (methodHookParam.thisObject != null) {
                    MadnessXEngine.userPush(methodHookParam.thisObject);
                    MadnessXEngine.persistSoon();
                }
            } catch (Throwable th) {
                try {
                    TraceLoad.error("MadnessXEngine:2529", th);
                } finally {
                    TraceLoad.end("MadnessXEngine.UserGrab.afterHookedMethod", jBegin);
                }
            }
        }
    }

    static final class VerifTypeProbe<A, B extends A & Comparable<B>> extends XC_MethodHook {
        VerifTypeProbe() {
        }

        protected void afterHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) {
            long jBegin = TraceLoad.begin();
            try {
                if ("1234".equals(MadnessXEngine.tryCall(methodHookParam.thisObject, "getUid")) && !MadnessXEngine.vtypeLogged) {
                    MadnessXEngine.vtypeLogged = true;
                    MadnessXEngine.MDbg("MadnessXEngine VTYPE=" + methodHookParam.getResult() + " CALLER:\n" + Log.getStackTraceString(new Throwable()));
                }
            } catch (Throwable th) {
                try {
                    TraceLoad.error("MadnessXEngine:6652", th);
                } finally {
                    TraceLoad.end("MadnessXEngine.VerifTypeProbe.afterHookedMethod", jBegin);
                }
            }
        }
    }

    static final class VideoOwnerCapture extends XC_MethodHook<VideoOwnerCapture[][][]> {
        VideoOwnerCapture() {
        }

        protected void afterHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) {
            long jBegin = TraceLoad.begin();
            try {
                Object result = methodHookParam.getResult();
                if (result != null) {
                    synchronized (MadnessXEngine.videoOwner) {
                        if (MadnessXEngine.videoOwner.get(result) != methodHookParam.thisObject) {
                            MadnessXEngine.videoOwner.put(result, methodHookParam.thisObject);
                        }
                    }
                }
            } catch (Throwable th) {
                try {
                    TraceLoad.error("MadnessXEngine:4307", th);
                } finally {
                    TraceLoad.end("MadnessXEngine.VideoOwnerCapture.afterHookedMethod", jBegin);
                }
            }
        }
    }

    static final class WmAddProbe extends XC_MethodHook<? extends WmAddProbe> {
        WmAddProbe() {
        }

        protected void beforeHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) {
            long jBegin = TraceLoad.begin();
            try {
                if (!MadnessXEngine.wmLogged && methodHookParam.args != null && methodHookParam.args.length != 0 && (methodHookParam.args[0] instanceof View)) {
                    StringBuilder sb = new StringBuilder();
                    grab((View) methodHookParam.args[0], sb);
                    String lowerCase = sb.toString().toLowerCase();
                    if (lowerCase.contains("удал") || lowerCase.contains("delet") || lowerCase.contains("коммент")) {
                        MadnessXEngine.wmLogged = true;
                        MadnessXEngine.MDbg("MadnessXEngine WM-TOAST view=" + methodHookParam.args[0].getClass().getName() + " text=[" + ((Object) sb) + "]\n" + Log.getStackTraceString(new Throwable()));
                    }
                    return;
                }
                TraceLoad.end("MadnessXEngine.WmAddProbe.beforeHookedMethod", jBegin);
            } catch (Throwable th) {
                try {
                    TraceLoad.error("MadnessXEngine:6700", th);
                } finally {
                    TraceLoad.end("MadnessXEngine.WmAddProbe.beforeHookedMethod", jBegin);
                }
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
                TraceLoad.error("MadnessXEngine:6706", th);
            }
        }
    }

    static final class WmSkipPaths extends XC_MethodHook<? extends WmSkipPaths> {
        WmSkipPaths() {
        }

        protected void beforeHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) {
            String str;
            String str2;
            String str3;
            int i = 0;
            long jBegin = TraceLoad.begin();
            try {
                if (methodHookParam.args == null) {
                    str2 = "MadnessXEngine.WmSkipPaths.beforeHookedMethod";
                } else {
                    String str4 = null;
                    while (true) {
                        if (i >= methodHookParam.args.length) {
                            str = null;
                            break;
                        }
                        if (methodHookParam.args[i] instanceof String) {
                            str = (String) methodHookParam.args[i];
                            if (str.length() != 0 && !str.startsWith("http")) {
                                if (str4 != null) {
                                    break;
                                } else {
                                    str4 = str;
                                }
                            }
                        }
                        i++;
                    }
                    if (str4 != null && str != null) {
                        if (new File(str4).exists()) {
                            str3 = str4;
                        } else {
                            str3 = new File(str).exists() ? str : null;
                        }
                        if (str3 == null) {
                            str2 = "MadnessXEngine.WmSkipPaths.beforeHookedMethod";
                        } else {
                            if (str3.equals(str4)) {
                                str4 = str;
                            }
                            if (str4 != null && !str4.equals(str3)) {
                                try {
                                    MadnessXEngine.copyFile(str3, str4);
                                } catch (Throwable th) {
                                    TraceLoad.error("MadnessXEngine:6398", th);
                                }
                            }
                            methodHookParam.setResult((Object) null);
                        }
                        return;
                    }
                    str2 = "MadnessXEngine.WmSkipPaths.beforeHookedMethod";
                }
                TraceLoad.end(str2, jBegin);
            } catch (Throwable th2) {
                try {
                    TraceLoad.error("MadnessXEngine:6401", th2);
                } finally {
                    TraceLoad.end("MadnessXEngine.WmSkipPaths.beforeHookedMethod", jBegin);
                }
            }
        }
    }

    static final class WmSkipRun extends XC_MethodHook<WmSkipRun[][][]> {
        WmSkipRun() {
        }

        protected void beforeHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) {
            long jBegin = TraceLoad.begin();
            try {
                Object obj = (methodHookParam.args == null || methodHookParam.args.length <= 0) ? null : methodHookParam.args[0];
                if (obj != null) {
                    try {
                        XposedHelpers.callMethod(obj, "onSuccess", new Object[0]);
                    } catch (Throwable th) {
                        TraceLoad.error("MadnessXEngine:6369", th);
                        try {
                            XposedHelpers.callMethod(obj, "onProgress", new Object[]{100});
                            XposedHelpers.callMethod(obj, "onSuccess", new Object[0]);
                        } catch (Throwable th2) {
                            TraceLoad.error("MadnessXEngine:6369", th2);
                        }
                    }
                    methodHookParam.setResult((Object) null);
                }
            } catch (Throwable th3) {
                try {
                    TraceLoad.error("MadnessXEngine:6373", th3);
                } finally {
                    TraceLoad.end("MadnessXEngine.WmSkipRun.beforeHookedMethod", jBegin);
                }
            }
        }
    }

    static final class XlateActive<A, B extends A & Comparable<B>> extends XC_MethodHook {
        static volatile boolean logged = MadnessXEngine.DEBUG;

        XlateActive() {
        }

        protected void beforeHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) {
            long jBegin = TraceLoad.begin();
            try {
                if (MadnessXEngine.prefBool("comment_translate")) {
                    methodHookParam.setResult(Boolean.TRUE);
                }
            } catch (Throwable th) {
                try {
                    TraceLoad.error("MadnessXEngine:3281", th);
                } finally {
                    TraceLoad.end("MadnessXEngine.XlateActive.beforeHookedMethod", jBegin);
                }
            }
        }
    }

    static final class XlateGate extends XC_MethodHook<? extends XlateGate> {
        XlateGate() {
        }

        protected void beforeHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) {
            String str;
            String str2;
            long jBegin = TraceLoad.begin();
            try {
                if (MadnessXEngine.prefBool("comment_translate")) {
                    if (methodHookParam.args != null && methodHookParam.args.length != 0 && methodHookParam.args[0] != null) {
                        Object objectField = XposedHelpers.getObjectField(methodHookParam.args[0], "claCombineSettings");
                        if (objectField == null) {
                            try {
                                str = null;
                                XposedHelpers.setObjectField(methodHookParam.args[0], "claCombineSettings", XposedHelpers.newInstance(XposedHelpers.findClass("com.ss.android.ugc.aweme.setting.serverpush.model.ClaCombineSettings", MadnessXEngine.appCl()), new Class[]{Integer.class, Integer.class, Integer.class, Integer.class, Integer.class, Integer.class, Integer.class}, new Object[]{1, 1, 1, 1, 1, 1, 1}));
                            } catch (Throwable th) {
                                TraceLoad.error("MadnessXEngine:3121", th);
                            }
                        } else {
                            XposedHelpers.setObjectField(objectField, "enableCommentAutoTranslation", 1);
                            try {
                                XposedHelpers.setObjectField(objectField, "enableMasterTranslation", 1);
                            } catch (Throwable th2) {
                                TraceLoad.error("MadnessXEngine:3124", th2);
                            }
                        }
                        return;
                    }
                    str = "MadnessXEngine.XlateGate.beforeHookedMethod";
                    str2 = str;
                } else {
                    str2 = "MadnessXEngine.XlateGate.beforeHookedMethod";
                }
                TraceLoad.end(str2, jBegin);
            } catch (Throwable th3) {
                try {
                    TraceLoad.error("MadnessXEngine:3127", th3);
                } finally {
                    TraceLoad.end("MadnessXEngine.XlateGate.beforeHookedMethod", jBegin);
                }
            }
        }
    }

    static final class ZeroLocation extends XC_MethodHook<? extends ZeroLocation> {
        ZeroLocation() {
        }

        protected void beforeHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) {
            long jBegin = TraceLoad.begin();
            try {
                if (MadnessXEngine.blockChecksOn()) {
                    methodHookParam.setResult(Double.valueOf(0.0d));
                }
            } finally {
                TraceLoad.end("MadnessXEngine.ZeroLocation.beforeHookedMethod", jBegin);
            }
        }
    }

    static void DLog(String str) {
    }

    static String L(String str, String str2, String str3) {
        try {
            String language = Locale.getDefault().getLanguage();
            if ("ru".equals(language)) {
                return str;
            }
            return "uk".equals(language) ? str3 : str2;
        } catch (Throwable th) {
            TraceLoad.error("MadnessXEngine:24", th);
            return str;
        }
    }

    static void MDbg(String str) {
    }

    static void MLog(String str) {
    }

    static void PLog(String str) {
    }

    static void RLog(String str) {
    }

    static void RTree(String str, View view) {
        try {
            RLog(str + " ---");
            rtree(view, 0);
        } catch (Throwable th) {
            TraceLoad.error("MadnessXEngine:42", th);
        }
    }

    static void SLog(String str) {
    }

    static void StkLog(String str) {
    }

    static void TLog(String str) {
    }

    static void XLog(String str) {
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
            TraceLoad.error("MadnessXEngine:5477", th);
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
            TraceLoad.error("MadnessXEngine:5471", th);
        }
        return null;
    }

    static Object activityTypeOf(Object obj) {
        boolean z;
        if (obj == null) {
            return null;
        }
        try {
            for (Field field : obj.getClass().getDeclaredFields()) {
                if (field.getType().isEnum() && !Modifier.isStatic(field.getModifiers())) {
                    Object[] enumConstants = field.getType().getEnumConstants();
                    int length = enumConstants.length;
                    int i = 0;
                    while (true) {
                        if (i >= length) {
                            z = DEBUG;
                            break;
                        }
                        if ("ACTIVE_NOW".equals(((Enum) enumConstants[i]).name())) {
                            z = true;
                            break;
                        }
                        i++;
                    }
                    if (z) {
                        field.setAccessible(true);
                        return field.get(obj);
                    }
                }
            }
        } catch (Throwable th) {
            TraceLoad.error("MadnessXEngine:5487", th);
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
            TraceLoad.error("MadnessXEngine:699", th);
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
            TraceLoad.error("MadnessXEngine:713", th);
        }
    }

    static void alog(String str) {
        if (actLineDump < 60) {
            actLineDump++;
            TLog("inbox activity " + str);
        }
    }

    static int animStylePref() {
        try {
            int i2 = Integer.parseInt(((Context) XposedHelpers.callStaticMethod(Class.forName("android.app.ActivityThread"), "currentApplication", new Object[0])).getSharedPreferences("ttmod", 0).getString("anim_style", "1"));
            return i2;
        } catch (Throwable th) {
            TraceLoad.error("MadnessXEngine:2757", th);
            return 1;
        }
    }

    static boolean animTuneOn() {
        int i = animStylePref() != 0 ? 1 : 0;
        return i;
    }

    static boolean anyFriendKnown() {
        try {
            for (String[] strArr : USERS.values()) {
                if (strArr != null && strArr.length > 2 && "1".equals(strArr[2])) {
                    return true;
                }
            }
        } catch (Throwable th) {
            TraceLoad.error("MadnessXEngine:7470", th);
        }
        return DEBUG;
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
            TraceLoad.error("MadnessXEngine:651", th);
        }
        return MadnessXEngine.class.getClassLoader();
    }

    static Context appCtx() {
        try {
            return (Context) XposedHelpers.callStaticMethod(Class.forName("android.app.ActivityThread"), "currentApplication", new Object[0]);
        } catch (Throwable th) {
            TraceLoad.error("MadnessXEngine:302", th);
            return null;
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
                        TraceLoad.error("MadnessXEngine:550", th);
                    }
                    String[] strArr2 = {"DEFAULT", "DEFAULT_BOLD", "SANS_SERIF", "SERIF", "MONOSPACE"};
                    for (int i2 = 0; i2 < 5; i2++) {
                        try {
                            Field declaredField2 = Typeface.class.getDeclaredField(strArr2[i2]);
                            declaredField2.setAccessible(true);
                            declaredField2.set(null, typefaceCreateFromFile);
                        } catch (Throwable th2) {
                            TraceLoad.error("MadnessXEngine:552", th2);
                        }
                    }
                    MDbg("MadnessXEngine: custom font applied " + string);
                }
            }
        } catch (Throwable th3) {
            TraceLoad.error("MadnessXEngine:555", th3);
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
            TraceLoad.error("MadnessXEngine:7154", th);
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
        try {
            try {
                XposedBridge.hookAllMethods(XposedHelpers.findClass("com.bytedance.lobby.google.GoogleAuth", classLoader), "isAvailable", new ForceBool(DEBUG));
                z = true;
            } catch (Throwable th) {
                TraceLoad.error("MadnessXEngine:4763", th);
            }
            try {
                XposedBridge.hookAllMethods(XposedHelpers.findClass("com.bytedance.lobby.google.GoogleWebAuth", classLoader), "isAvailable", new ForceBool(true));
                z = true;
            } catch (Throwable th2) {
                TraceLoad.error("MadnessXEngine:4765", th2);
            }
            if (z) {
                lobbyHooked = true;
                MLog("MadnessXEngine: Google web-login armed (isAvailable swap)");
            }
        } catch (Throwable th3) {
            TraceLoad.error("MadnessXEngine:4767", th3);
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
            TraceLoad.error("MadnessXEngine:4787", th);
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
            TraceLoad.error("MadnessXEngine:462", th);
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
            TraceLoad.error("MadnessXEngine:229", th);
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
                TraceLoad.error("MadnessXEngine:233", th);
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
                TraceLoad.error("MadnessXEngine:236", th2);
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
                TraceLoad.error("MadnessXEngine:240", th3);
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
                TraceLoad.error("MadnessXEngine:243", th4);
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
            TraceLoad.error("MadnessXEngine:6826", th);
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
            TraceLoad.error("MadnessXEngine:2535", th);
            return "<pb?>";
        }
    }

    static Object bitRateBest(Object obj) {
        boolean zEquals;
        int intValue;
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
                    try {
                        zEquals = Boolean.TRUE.equals(tryCall(obj3, "isDash"));
                    } catch (Throwable th) {
                        TraceLoad.error("MadnessXEngine:4223", th);
                        zEquals = DEBUG;
                    }
                    try {
                        Object objTryCall3 = tryCall(obj3, "getHdrType");
                        intValue = objTryCall3 instanceof Number ? ((Number) objTryCall3).intValue() : 0;
                    } catch (Throwable th2) {
                        TraceLoad.error("MadnessXEngine:4224", th2);
                    }
                    if (!zEquals && intValue <= 0 && brCodec(obj3) < 2) {
                        long jLongValue = 0;
                        try {
                            Object objTryCall4 = tryCall(obj3, "getBitRate");
                            if (objTryCall4 instanceof Number) {
                                jLongValue = ((Number) objTryCall4).longValue();
                            }
                        } catch (Throwable th3) {
                            TraceLoad.error("MadnessXEngine:4226", th3);
                        }
                        if (jLongValue > j) {
                            obj2 = objTryCall2;
                            j = jLongValue;
                        }
                    }
                }
            }
            return obj2;
        } catch (Throwable th4) {
            TraceLoad.error("MadnessXEngine:4230", th4);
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
            TraceLoad.error("MadnessXEngine:4211", th);
            return null;
        }
    }

    static boolean blockChecksOn() {
        try {
            SharedPreferences sharedPreferencesSp = sp();
            int i = (sharedPreferencesSp == null || "1".equals(sharedPreferencesSp.getString("block_checks", "1"))) ? 1 : 0;
            return i;
        } catch (Throwable th) {
            TraceLoad.error("MadnessXEngine:2894", th);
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
            TraceLoad.error("MadnessXEngine:600", th);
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
            TraceLoad.error("MadnessXEngine:602", th2);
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
            TraceLoad.error("MadnessXEngine:4240", th);
            return 0L;
        }
    }

    static int brCodec(Object obj) {
        try {
            Object objTryCall = tryCall(obj, "isBytevc1");
            if (objTryCall instanceof Number) {
                int intValue = ((Number) objTryCall).intValue();
                return intValue;
            }
        } catch (Throwable th) {
            TraceLoad.error("MadnessXEngine:4253", th);
        }
        return 0;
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
                TraceLoad.error("MadnessXEngine:4243", th);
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
            TraceLoad.error("MadnessXEngine:4250", th);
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
                TraceLoad.error("MadnessXEngine:819", th);
                jLongValue = 0;
            }
            try {
                jIntValue = ((Integer) XposedHelpers.callMethod(obj, "getConversationType", new Object[0])).intValue();
            } catch (Throwable th2) {
                TraceLoad.error("MadnessXEngine:820", th2);
            }
            ConcurrentHashMap<String, long[]> concurrentHashMap = CONV_META;
            long[] jArr = concurrentHashMap.get(str);
            if (jArr != null && jArr[0] == jLongValue && jArr[1] == jIntValue) {
                return;
            }
            concurrentHashMap.put(str, new long[]{jLongValue, jIntValue});
            saveConvMeta();
        } catch (Throwable th3) {
            TraceLoad.error("MadnessXEngine:823", th3);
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
                TraceLoad.error("MadnessXEngine:5924", th);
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
                TraceLoad.error("MadnessXEngine:5928", th2);
            }
            StringBuilder sbAppend = new StringBuilder().append("CAPTURED uuid=").append(strSvc).append(" sender=").append(svc(obj, "getSender")).append(" type=").append(svc(obj, "getMsgType")).append(" contentLen=").append(strSvc2 == null ? 0 : strSvc2.length()).append(" isRecalled=").append(svc(obj, "isRecalled")).append(" content=");
            if (strSvc2 == null) {
                strSvc2 = "";
            } else if (strSvc2.length() > 200) {
                strSvc2 = strSvc2.substring(0, 200);
            }
            DLog(sbAppend.append(strSvc2).toString());
        } catch (Throwable th3) {
            TraceLoad.error("MadnessXEngine:5931", th3);
            DLog("captureDeleted err " + th3);
        }
    }

    static Object cellMessage(Object obj) {
        Object objectField;
        if (obj == null) {
            return null;
        }
        try {
            Method method = CELL_DATA_GETTER.get(obj.getClass());
            if (method == null) {
                for (Class<?> superclass = obj.getClass(); superclass != null && superclass != Object.class && method == null; superclass = superclass.getSuperclass()) {
                    for (Method method2 : superclass.getDeclaredMethods()) {
                        if (method2.getParameterTypes().length == 0 && "X.153i".equals(method2.getReturnType().getName())) {
                            method = method2;
                            break;
                        }
                    }
                }
                if (method == null) {
                    for (Method method3 : obj.getClass().getMethods()) {
                        if (method3.getParameterTypes().length == 0 && "X.153i".equals(method3.getReturnType().getName())) {
                            method = method3;
                            break;
                        }
                    }
                }
                if (method == null) {
                    return null;
                }
                method.setAccessible(true);
                CELL_DATA_GETTER.put(obj.getClass(), method);
            }
            Object objInvoke = method.invoke(obj, new Object[0]);
            if (objInvoke == null || (objectField = XposedHelpers.getObjectField(objInvoke, "LIZ")) == null) {
                return null;
            }
            return fieldValueOfType(objectField, "X.0RoP");
        } catch (Throwable th) {
            TraceLoad.error("MadnessXEngine:5786", th);
            return null;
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

    static String cidOf(Object obj) {
        return cidOf0(obj, 0, new IdentityHashMap());
    }

    static String cidOf0(Object obj, int i, IdentityHashMap<Object, Boolean> identityHashMap) {
        Object objCallMethod;
        Object objCallMethod2;
        if (obj != null && i <= 2 && identityHashMap.put(obj, Boolean.TRUE) == null) {
            try {
                if ("com.ss.android.ugc.aweme.comment.model.Comment".equals(obj.getClass().getName()) && (objCallMethod2 = XposedHelpers.callMethod(obj, "getCid", new Object[0])) != null && objCallMethod2.toString().length() > 0) {
                    return objCallMethod2.toString();
                }
                for (Class<?> superclass = obj.getClass(); superclass != null && superclass != Object.class; superclass = superclass.getSuperclass()) {
                    for (Field field : superclass.getDeclaredFields()) {
                        if ((field.getModifiers() & 8) == 0) {
                            Class<?> type = field.getType();
                            String name = type.getName();
                            if (!type.isPrimitive() && !name.startsWith("java.") && !name.startsWith("android.") && !name.startsWith("kotlin.collections")) {
                                field.setAccessible(true);
                                Object obj2 = field.get(obj);
                                if (obj2 != null) {
                                    if (("com.ss.android.ugc.aweme.comment.model.Comment".equals(name) || "com.ss.android.ugc.aweme.comment.model.Comment".equals(obj2.getClass().getName())) && (objCallMethod = XposedHelpers.callMethod(obj2, "getCid", new Object[0])) != null && objCallMethod.toString().length() > 0) {
                                        return objCallMethod.toString();
                                    }
                                    String strCidOf0 = cidOf0(obj2, 1 + i, identityHashMap);
                                    if (strCidOf0 != null) {
                                        return strCidOf0;
                                    }
                                }
                            }
                        }
                    }
                }
            } catch (Throwable th) {
                TraceLoad.error("MadnessXEngine:3175", th);
            }
        }
        return null;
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
                    TraceLoad.error("MadnessXEngine:4616", th);
                }
            }
        } catch (Throwable th2) {
            TraceLoad.error("MadnessXEngine:4617", th2);
        }
    }

    static void clearScrims(View view, int i, int i2, int i3) {
        if (view == null || i <= 0 || i2 <= 0 || i3 > 12) {
            return;
        }
        try {
            Drawable background = view.getBackground();
            if (isFrosted(view)) {
                background = null;
            }
            int width = view.getWidth();
            int height = view.getHeight();
            float f = width;
            float f2 = i;
            boolean z = (f < 0.5f * f2 || ((float) height) < ((float) i2) * 0.22f) ? DEBUG : true;
            boolean z2 = (f < f2 * 0.6f || ((float) height) < ((float) i2) * 0.6f) ? DEBUG : true;
            if (background instanceof ColorDrawable) {
                int color = ((ColorDrawable) background).getColor();
                int i4 = color >>> 24;
                if (i4 > 4 && i4 < 192 && z2) {
                    view.setBackgroundColor(0);
                } else if (i4 >= 192 && z) {
                    view.setBackgroundColor((16777215 & color) | (frostAlpha() << 24));
                    markFrosted(view);
                }
            } else if (background != null && z && !(background instanceof RippleDrawable)) {
                try {
                    Drawable drawableMutate = background.mutate();
                    drawableMutate.setAlpha(frostAlpha());
                    view.setBackground(drawableMutate);
                    markFrosted(view);
                } catch (Throwable th) {
                    TraceLoad.error("MadnessXEngine:6186", th);
                }
            }
        } catch (Throwable th2) {
            TraceLoad.error("MadnessXEngine:6188", th2);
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
            XposedHelpers.callMethod(obj, "LIZIZ", new Object[]{XposedHelpers.getStaticObjectField(XposedHelpers.findClass("X.0Tdr", obj.getClass().getClassLoader()), "DISMISS")});
            StkLog("panel dismissed");
        } catch (Throwable th) {
            TraceLoad.error("MadnessXEngine:8340", th);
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
            TraceLoad.error("MadnessXEngine:4337", th);
        }
        try {
            Object objTryCall2 = tryCall(obj, "getUri");
            if (objTryCall2 != null) {
                XposedHelpers.callMethod(obj2, "setUri", new Object[]{objTryCall2});
            }
        } catch (Throwable th2) {
            TraceLoad.error("MadnessXEngine:4338", th2);
        }
        try {
            Object objTryCall3 = tryCall(obj, "getDataSize");
            if (objTryCall3 != null) {
                XposedHelpers.callMethod(obj2, "setDataSize", new Object[]{Long.valueOf(((Number) objTryCall3).longValue())});
            }
        } catch (Throwable th3) {
            TraceLoad.error("MadnessXEngine:4339", th3);
        }
        try {
            Object objTryCall4 = tryCall(obj, "getFileHash");
            if (objTryCall4 != null) {
                XposedHelpers.callMethod(obj2, "setFileHash", new Object[]{objTryCall4});
            }
        } catch (Throwable th4) {
            TraceLoad.error("MadnessXEngine:4340", th4);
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
            TraceLoad.error("MadnessXEngine:568", th);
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
            TraceLoad.error("MadnessXEngine:4984", th);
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
                TraceLoad.error("MadnessXEngine:5904", th);
            }
        } catch (Throwable th2) {
            TraceLoad.error("MadnessXEngine:5906", th2);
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
            TraceLoad.error("MadnessXEngine:5934", th);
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
            TraceLoad.error("MadnessXEngine:5878", th);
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
            TraceLoad.error("MadnessXEngine:8240", th);
        }
    }

    static int dlMode() {
        try {
            int i = Integer.parseInt(((Context) XposedHelpers.callStaticMethod(Class.forName("android.app.ActivityThread"), "currentApplication", new Object[0])).getSharedPreferences("ttmod", 0).getString("dl_mode", "1"));
            return i;
        } catch (Throwable th) {
            TraceLoad.error("MadnessXEngine:4238", th);
            return 1;
        }
    }

    static void dropInjectedDates(List<View> list) {
        for (View view : list) {
            while (true) {
                try {
                    View viewFindViewWithTag = view.findViewWithTag("mds_feeddate");
                    if (viewFindViewWithTag == null || !(viewFindViewWithTag.getParent() instanceof ViewGroup)) {
                        break;
                    } else {
                        ((ViewGroup) viewFindViewWithTag.getParent()).removeView(viewFindViewWithTag);
                    }
                } catch (Throwable th) {
                    TraceLoad.error("MadnessXEngine:6944", th);
                }
            }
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
                            TraceLoad.error("MadnessXEngine:676", th);
                        }
                    }
                }
                superclass = superclass.getSuperclass();
            }
            SLog(sb.toString());
        } catch (Throwable th2) {
            TraceLoad.error("MadnessXEngine:681", th2);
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
                TraceLoad.error("MadnessXEngine:6151", th);
            }
            if (view.getAlpha() != 1.0f) {
                sb.append(" a=").append(view.getAlpha());
            }
        } catch (Throwable th2) {
            TraceLoad.error("MadnessXEngine:6152", th2);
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
                    TraceLoad.error("MadnessXEngine:4706", th);
                    resourceEntryName = null;
                }
                if (resourceEntryName != null) {
                    sb.append(" #").append(resourceEntryName);
                }
            }
        } catch (Throwable th2) {
            TraceLoad.error("MadnessXEngine:4706", th2);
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
            TraceLoad.error("MadnessXEngine:5712", th);
        }
    }

    static String f4(float f) {
        return String.format(Locale.US, "%.4f", Float.valueOf(f));
    }

    static void fcAlertSoon(Object obj, String str) {
        try {
            Object objCallMethod = XposedHelpers.callMethod(obj, "getContentView", new Object[0]);
            if (objCallMethod instanceof View) {
                ((View) objCallMethod).postDelayed(new FcAlert(obj, str, 0), 250L);
            }
        } catch (Throwable th) {
            TraceLoad.error("MadnessXEngine:7582", th);
        }
    }

    static void fcFinish(String str, boolean z, String str2) {
        int i = 2;
        FcLru fcLru = fcState;
        synchronized (fcLru) {
            Integer num = (Integer) fcLru.get(str);
            if (num != null && num.intValue() == 0) {
                fcPending.decrementAndGet();
            }
            if (!z) {
                i = 1;
            }
            fcLru.put(str, Integer.valueOf(i));
        }
        if (z) {
            new Handler(Looper.getMainLooper()).post(new FcNotify(str));
        }
    }

    static boolean fcInit(ClassLoader classLoader) {
        Method method;
        if (fcSubM != null) {
            return true;
        }
        if (fcInitFailed) {
            return DEBUG;
        }
        try {
            for (Method method2 : XposedHelpers.findClass("X.0oah", classLoader).getDeclaredMethods()) {
                if (method2.getName().equals("LIZIZ") && method2.getParameterTypes().length == 18 && Modifier.isStatic(method2.getModifiers())) {
                    fcFetchM = method2;
                    break;
                }
            }
            Method[] declaredMethods = XposedHelpers.findClass("X.19ZK", classLoader).getDeclaredMethods();
            int length = declaredMethods.length;
            int i = 0;
            while (true) {
                if (i >= length) {
                    method = null;
                    break;
                }
                method = declaredMethods[i];
                if (method.getName().equals("LJJZ") && method.getParameterTypes().length == 2) {
                    break;
                }
                i++;
            }
            if (fcFetchM != null && method != null && method.getParameterTypes()[0].isInterface()) {
                fcFetchM.setAccessible(true);
                method.setAccessible(true);
                fcConsumer = method.getParameterTypes()[0];
                fcSubM = method;
                MDbg("FRIENDCMT: ready X.0oah.LIZIZ / X.19ZK.LJJZ");
                return true;
            }
            fcInitFailed = true;
            MDbg("FRIENDCMT: fetch/subscribe not found");
            return DEBUG;
        } catch (Throwable th) {
            TraceLoad.error("MadnessXEngine:7462", th);
            fcInitFailed = true;
            MDbg("FRIENDCMT init failed " + th);
            return DEBUG;
        }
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
            TraceLoad.error("MadnessXEngine:4865", th);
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
            TraceLoad.error("MadnessXEngine:895", th);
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
            TraceLoad.error("MadnessXEngine:4880", th);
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
            try {
                Object objCallMethod = XposedHelpers.callMethod(CONV_STORE, "LIZ", new Object[]{str});
                if (objCallMethod != null) {
                    return objCallMethod;
                }
            } catch (Throwable th) {
                TraceLoad.error("MadnessXEngine:810", th);
            }
            try {
                Object objCallMethod2 = XposedHelpers.callMethod(CONV_STORE, "LJJIJIIJIL", new Object[0]);
                if (!(objCallMethod2 instanceof Map) || (obj = ((Map) objCallMethod2).get(str)) == null) {
                    return null;
                }
                return obj;
            } catch (Throwable th2) {
                TraceLoad.error("MadnessXEngine:812", th2);
                return null;
            }
        } catch (Throwable th3) {
            TraceLoad.error("MadnessXEngine:813", th3);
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
                            TraceLoad.error("MadnessXEngine:932", th);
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
            return XposedHelpers.findClass("X.0RoP", classLoader);
        } catch (Throwable th) {
            TraceLoad.error("MadnessXEngine:873", th);
            return Object.class;
        }
    }

    static void fireTranslate(Object obj, long j) {
        if (j > 0) {
            try {
                if (obj instanceof View) {
                    ((View) obj).postDelayed(new NativeTranslateRun(obj), j);
                } else {
                    new NativeTranslateRun(obj).run();
                }
            } catch (Throwable th) {
                TraceLoad.error("MadnessXEngine:3249", th);
            }
        } else {
            new NativeTranslateRun(obj).run();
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
            TraceLoad.error("MadnessXEngine:4870", th);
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
            TraceLoad.error("MadnessXEngine:6463", th);
            return null;
        }
    }

    static String firstUrlField(Object obj) {
        if (obj == null) {
            return null;
        }
        try {
            Object objRfObj = rfObj(obj, "urlList");
            if ((objRfObj instanceof List) && !((List) objRfObj).isEmpty()) {
                return String.valueOf(((List) objRfObj).get(0));
            }
        } catch (Throwable th) {
            TraceLoad.error("MadnessXEngine:658", th);
        }
        try {
            String strFirstUrl = firstUrl(obj);
            if (strFirstUrl != null) {
                return strFirstUrl;
            }
            return null;
        } catch (Throwable th2) {
            TraceLoad.error("MadnessXEngine:659", th2);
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
            TraceLoad.error("MadnessXEngine:8434", th);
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
            try {
                strValueOf = String.valueOf(XposedHelpers.callMethod(obj, "getUid", new Object[0]));
            } catch (Throwable th) {
                TraceLoad.error("MadnessXEngine:122", th);
                strValueOf = null;
            }
            if (strValueOf == null || strValueOf.length() == 0 || "0".equals(strValueOf) || "null".equals(strValueOf)) {
                return;
            }
            try {
                str = (String) XposedHelpers.callMethod(obj, "getDisplayName", new Object[0]);
            } catch (Throwable th2) {
                TraceLoad.error("MadnessXEngine:124", th2);
                str = "";
            }
            if (str == null || str.length() == 0) {
                try {
                    str = (String) XposedHelpers.callMethod(obj, "getNickName", new Object[0]);
                } catch (Throwable th3) {
                    TraceLoad.error("MadnessXEngine:125", th3);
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
            TraceLoad.error("MadnessXEngine:132", th4);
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
            TraceLoad.error("MadnessXEngine:175", th);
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
            TraceLoad.error("MadnessXEngine:512", th);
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
            if (isFrosted(view)) {
                return;
            }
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
                if ((color >>> 24) < 192 || !z2 || z) {
                    return;
                }
                view.setBackgroundColor((color & 16777215) | (frostAlpha() << 24));
                markFrosted(view);
                return;
            }
            if (background == null || !z2 || z || (background instanceof RippleDrawable)) {
                return;
            }
            try {
                Drawable drawableMutate = background.mutate();
                drawableMutate.setAlpha(frostAlpha());
                view.setBackground(drawableMutate);
                markFrosted(view);
            } catch (Throwable th) {
                TraceLoad.error("MadnessXEngine:6304", th);
            }
        } catch (Throwable th2) {
            TraceLoad.error("MadnessXEngine:6306", th2);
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
            TraceLoad.error("MadnessXEngine:2768", th);
            return DEBUG;
        }
    }

    static boolean ghostOnPref() {
        try {
            boolean zEquals = "1".equals(((Context) XposedHelpers.callStaticMethod(Class.forName("android.app.ActivityThread"), "currentApplication", new Object[0])).getSharedPreferences("ttmod", 0).getString("ghost", "0"));
            return zEquals;
        } catch (Throwable th) {
            TraceLoad.error("MadnessXEngine:2464", th);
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
            TraceLoad.error("MadnessXEngine:2664", th);
            SLog("cmd err: " + th);
        }
    }

    static void harvestConvs() {
        try {
            if (CONV_STORE == null) {
                return;
            }
            Object objCallMethod = XposedHelpers.callMethod(CONV_STORE, "LJJIJIIJIL", new Object[0]);
            if (!(objCallMethod instanceof Map) || ((Map) objCallMethod).isEmpty()) {
                return;
            }
            for (Object obj : ((Map) objCallMethod).values()) {
                if (obj != null) {
                    cacheConvMeta(obj);
                }
            }
        } catch (Throwable th) {
            TraceLoad.error("MadnessXEngine:830", th);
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
            TraceLoad.error("MadnessXEngine:159", th);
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

    static boolean hasNonLatin(Object obj) {
        if (!(obj instanceof CharSequence)) {
            return DEBUG;
        }
        CharSequence charSequence = (CharSequence) obj;
        for (int i = 0; i < charSequence.length(); i++) {
            if (charSequence.charAt(i) > 127) {
                return true;
            }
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
            TraceLoad.error("MadnessXEngine:8446", th);
        }
        return DEBUG;
    }

    static String hmFmt() {
        return secondsOn() ? "HH:mm:ss" : "HH:mm";
    }

    static void hookCarrierRegion(ClassLoader classLoader) {
        try {
            XposedHelpers.findAndHookMethod("com.ss.android.ugc.aweme.setting.services.SettingServiceImpl", classLoader, "getCarrierRegionV2", new Object[]{new CarrierRegion()});
            MDbg("MadnessXEngine: hooked native getCarrierRegionV2");
        } catch (Throwable th) {
            TraceLoad.error("MadnessXEngine:3802", th);
            MDbg("MadnessXEngine: getCarrierRegionV2 unavailable (" + th + ")");
        }
    }

    static void hookEnvironmentChecks(ClassLoader classLoader) {
        try {
            XposedBridge.hookAllMethods(XposedHelpers.findClass("com.ttnet.org.chromium.net.AndroidNetworkLibrary", classLoader), "checkIsVpnOn", new AlwaysFalseCheck());
        } catch (Throwable th) {
            TraceLoad.error("MadnessXEngine:2957", th);
        }
        try {
            Class clsFindClass = XposedHelpers.findClass("com.ttnet.org.chromium.net.DnsStatus", classLoader);
            XposedBridge.hookAllMethods(clsFindClass, "getPrivateDnsActive", new AlwaysFalseCheck());
            XposedBridge.hookAllMethods(clsFindClass, "getPrivateDnsServerName", new AlwaysNullCheck());
        } catch (Throwable th2) {
            TraceLoad.error("MadnessXEngine:2960", th2);
        }
        try {
            XposedBridge.hookAllMethods(XposedHelpers.findClass("cs.bd.o.y0", classLoader), "LIZ", new AlwaysFalseCheck());
        } catch (Throwable th3) {
            TraceLoad.error("MadnessXEngine:2962", th3);
        }
        try {
            Class clsFindClass2 = XposedHelpers.findClass("X.0nPN", classLoader);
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
            TraceLoad.error("MadnessXEngine:2976", th4);
            MDbg("MadnessXEngine: no detect stub HookTargets.DETECT_STUB (" + th4 + ")");
        }
        String[] strArr = {"X.0VO0", "X.0V1I"};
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
                TraceLoad.error("MadnessXEngine:2982", th5);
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
                            TraceLoad.error("MadnessXEngine:885", th);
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
                    TraceLoad.error("MadnessXEngine:2931", th);
                }
            }
            String[] strArr2 = {"requestLocationUpdates", "requestSingleUpdate"};
            for (int i2 = 0; i2 < 2; i2++) {
                try {
                    XposedBridge.hookAllMethods(LocationManager.class, strArr2[i2], new LocNoop());
                } catch (Throwable th2) {
                    TraceLoad.error("MadnessXEngine:2933", th2);
                }
            }
            MDbg("MadnessXEngine: hooked LocationManager (geolocation block)");
        } catch (Throwable th3) {
            TraceLoad.error("MadnessXEngine:2935", th3);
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
                    TraceLoad.error("MadnessXEngine:3784", th);
                }
            }
        } catch (Throwable th2) {
            TraceLoad.error("MadnessXEngine:3785", th2);
        }
    }

    static void hookSystemRegion() {
        try {
            XposedBridge.hookAllMethods(Class.forName("android.os.SystemProperties"), "get", new SystemPropRegion());
        } catch (Throwable th) {
            TraceLoad.error("MadnessXEngine:3793", th);
        }
    }

    static int hookTranslateComment(Class<?> cls) {
        HashSet hashSet = new HashSet();
        int i2 = 0;
        for (Class<?> superclass = cls; superclass != null && superclass != Object.class; superclass = superclass.getSuperclass()) {
            try {
                for (Method method : superclass.getDeclaredMethods()) {
                    if (hashSet.add(method)) {
                        Class<?>[] parameterTypes = method.getParameterTypes();
                        if (parameterTypes.length == 1 && "com.ss.android.ugc.aweme.comment.model.Comment".equals(parameterTypes[0].getName()) && method.getReturnType() == Void.TYPE) {
                            try {
                                method.setAccessible(true);
                                XposedBridge.hookMethod(method, new NativeTranslateComment());
                                i2++;
                            } catch (Throwable th) {
                                TraceLoad.error("MadnessXEngine:3153", th);
                            }
                        }
                    }
                }
            } catch (Throwable th2) {
                TraceLoad.error("MadnessXEngine:3155", th2);
            }
        }
        return 0;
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
            TraceLoad.error("MadnessXEngine:6769", th);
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
            TraceLoad.error("MadnessXEngine:4806", th);
        }
        try {
            Object objTryCall = tryCall(obj, "isAd");
            if ((objTryCall instanceof Boolean) && ((Boolean) objTryCall).booleanValue()) {
                return true;
            }
        } catch (Throwable th2) {
            TraceLoad.error("MadnessXEngine:4807", th2);
        }
        try {
            Object objTryCall2 = tryCall(obj, "isSoftAd");
            if ((objTryCall2 instanceof Boolean) && ((Boolean) objTryCall2).booleanValue()) {
                return true;
            }
        } catch (Throwable th3) {
            TraceLoad.error("MadnessXEngine:4808", th3);
        }
        try {
            Object objTryCall3 = tryCall(obj, "getAdAwemeSource");
            if ((objTryCall3 instanceof Number) && ((Number) objTryCall3).intValue() != 0) {
                return true;
            }
        } catch (Throwable th4) {
            TraceLoad.error("MadnessXEngine:4809", th4);
        }
        return DEBUG;
    }

    static boolean isCommentContainer(Object obj) {
        try {
            int i = obj.getClass().getName().indexOf("CommentPageContainer") >= 0 ? 1 : 0;
            return i;
        } catch (Throwable th) {
            TraceLoad.error("MadnessXEngine:6218", th);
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
            TraceLoad.error("MadnessXEngine:8260", th);
            objCallMethod = null;
        }
        Object objCallMethod2 = objCallMethod;
        if (objCallMethod2 == null) {
            try {
                objCallMethod2 = XposedHelpers.callMethod(obj, "getTag", new Object[0]);
            } catch (Throwable th2) {
                TraceLoad.error("MadnessXEngine:8261", th2);
            }
        }
        String strValueOf = objCallMethod2 == null ? "" : String.valueOf(objCallMethod2);
        int i = ("activity".equalsIgnoreCase(strValueOf) || "homepage_explore".equalsIgnoreCase(strValueOf)) ? 1 : 0;
        return i;
    }

    static boolean isFriendUid(String str) {
        int i = 0;
        if (str == null || str.length() == 0 || "0".equals(str)) {
            return DEBUG;
        }
        String str2 = SELF_UID;
        if (str2 != null && str2.equals(str)) {
            return DEBUG;
        }
        String[] strArr = USERS.get(str);
        if (strArr != null && strArr.length > 2 && "1".equals(strArr[2])) {
            i = 1;
        }
        return i;
    }

    static boolean isFrosted(View view) {
        try {
            boolean zContainsKey = frosted.containsKey(view);
            return zContainsKey;
        } catch (Throwable th) {
            TraceLoad.error("MadnessXEngine:6172", th);
            return DEBUG;
        }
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
            TraceLoad.error("MadnessXEngine:5205", th);
        }
        return DEBUG;
    }

    static boolean isLiveAweme(Object obj) {
        try {
            if (tryCall(obj, "getRoom") != null) {
                return true;
            }
        } catch (Throwable th) {
            TraceLoad.error("MadnessXEngine:4813", th);
        }
        try {
            Object objTryCall = tryCall(obj, "getLiveId");
            if ((objTryCall instanceof Number) && ((Number) objTryCall).longValue() > 0) {
                return true;
            }
        } catch (Throwable th2) {
            TraceLoad.error("MadnessXEngine:4814", th2);
        }
        try {
            if (tryCall(obj, "getStreamUrlModel") != null) {
                return true;
            }
        } catch (Throwable th3) {
            TraceLoad.error("MadnessXEngine:4815", th3);
        }
        try {
            if (tryCall(obj, "getRoomFeedCellStruct") != null) {
                return true;
            }
        } catch (Throwable th4) {
            TraceLoad.error("MadnessXEngine:4816", th4);
        }
        try {
            Object objTryCall2 = tryCall(obj, "getAwemeType");
            if ((objTryCall2 instanceof Number) && ((Number) objTryCall2).intValue() == 101) {
                return true;
            }
        } catch (Throwable th5) {
            TraceLoad.error("MadnessXEngine:4817", th5);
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
            TraceLoad.error("MadnessXEngine:4953", th);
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
            TraceLoad.error("MadnessXEngine:3506", th);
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
            TraceLoad.error("MadnessXEngine:4483", th);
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
                TraceLoad.error("MadnessXEngine:2545", th);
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
                        objFindConv = XposedHelpers.callStaticMethod(XposedHelpers.findClass("X.0TNa", classLoader), "LJIL", new Object[]{str});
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
                TraceLoad.error("MadnessXEngine:5724", th);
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
                            TraceLoad.error("MadnessXEngine:844", th);
                        }
                    }
                }
                SLog("loadConvMeta -> " + CONV_META.size() + " cached conversations");
            }
        } catch (Throwable th2) {
            TraceLoad.error("MadnessXEngine:846", th2);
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
                TraceLoad.error("MadnessXEngine:4055", th);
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
            TraceLoad.error("MadnessXEngine:5886", th);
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
            TraceLoad.error("MadnessXEngine:5897", th2);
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
                        int i = netCfg;
                        int i2 = 4;
                        int i3 = blockProfile ? 2 : 0;
                        if (!blockOnline) {
                            i2 = 0;
                        }
                        netCfg = (blockRead ? 8 : 0) | i3 | i2;
                        netCfgAt = jUptimeMillis2;
                        if (i != netCfg) {
                            MDbg("MadnessXEngine: netCfg profile=" + blockProfile + " online=" + blockOnline + " read=" + blockRead);
                        }
                    } catch (Throwable th) {
                        TraceLoad.error("MadnessXEngine:2453", th);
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
                themeColor = zEquals ? NY_RED : (int) sharedPreferences.getLong("accent", 4292532422L);
                nyCfg = nyOn ? 1 : 0;
                nyLast = jUptimeMillis;
            } catch (Throwable th) {
                TraceLoad.error("MadnessXEngine:3924", th);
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
            TraceLoad.error("MadnessXEngine:267", th);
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
            TraceLoad.error("MadnessXEngine:288", th);
        }
    }

    static long localDay() {
        Calendar calendar = Calendar.getInstance();
        return (((long) calendar.get(1)) * 1000) + ((long) calendar.get(6));
    }

    static boolean looksLikeAnim(String str) {
        String lowerCase = str.toLowerCase(Locale.US);
        int i2 = (lowerCase.contains("like") || lowerCase.contains("digg") || lowerCase.contains("heart") || lowerCase.contains("favorite") || lowerCase.contains("lottie") || lowerCase.contains("anim") || lowerCase.contains("repost")) ? 1 : 0;
        return i2;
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
            Class clsFindClass = XposedHelpers.findClass("X.0zdp", classLoader);
            Class clsFindClass2 = XposedHelpers.findClass("X.0zdl", classLoader);
            Class clsFindClass3 = XposedHelpers.findClass("X.0zdi", classLoader);
            Class clsFindClass4 = XposedHelpers.findClass("X.0zeM", classLoader);
            Class clsFindClass5 = XposedHelpers.findClass("X.0zs5", classLoader);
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
                TraceLoad.error("MadnessXEngine:8352", th);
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
            TraceLoad.error("MadnessXEngine:8364", th2);
            StkLog("row build error=" + th2);
            return null;
        }
    }

    static Object makeSendCallback(ClassLoader classLoader, Class<?> cls, String str, boolean z) {
        try {
            return Proxy.newProxyInstance(classLoader, new Class[]{cls}, new SendCbHandler(str, z));
        } catch (Throwable th) {
            TraceLoad.error("MadnessXEngine:1241", th);
            return null;
        }
    }

    static String mapJson(Object obj) {
        try {
            return !(obj instanceof Map) ? "" : new JSONObject((Map) obj).toString();
        } catch (Throwable th) {
            TraceLoad.error("MadnessXEngine:2539", th);
            return "";
        }
    }

    static TextView mappedDate(View view) {
        try {
            WeakHashMap<View, Long> weakHashMap = nativeDateViews;
            synchronized (weakHashMap) {
                if ((view instanceof TextView) && weakHashMap.containsKey(view)) {
                    return (TextView) view;
                }
                if (!(view instanceof ViewGroup)) {
                    return null;
                }
                ViewGroup viewGroup = (ViewGroup) view;
                for (int i = 0; i < viewGroup.getChildCount(); i++) {
                    TextView textViewMappedDate = mappedDate(viewGroup.getChildAt(i));
                    if (textViewMappedDate != null) {
                        return textViewMappedDate;
                    }
                }
                return null;
            }
        } catch (Throwable th) {
            TraceLoad.error("MadnessXEngine:6938", th);
            return null;
        }
    }

    static void markFrosted(View view) {
        try {
            frosted.put(view, Boolean.TRUE);
        } catch (Throwable th) {
            TraceLoad.error("MadnessXEngine:6171", th);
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
                TraceLoad.error("MadnessXEngine:1308", th);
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
                        TraceLoad.error("MadnessXEngine:1153", th);
                    }
                    if (str == null || str.length() == 0 || MadCrypt.marked(str) || (strEncrypt = MadCrypt.encrypt(str, strRawKey)) == null) {
                        return;
                    }
                    try {
                        XposedHelpers.setObjectField(obj, "text", strEncrypt);
                    } catch (Throwable th2) {
                        TraceLoad.error("MadnessXEngine:1156", th2);
                    }
                }
            } catch (Throwable th3) {
                TraceLoad.error("MadnessXEngine:1158", th3);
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
                        TraceLoad.error("MadnessXEngine:1105", th);
                        str = null;
                    }
                    if (str == null || (strPeerOf = peerOf(str)) == null || (strRawKey = MadCrypt.rawKey(strPeerOf)) == null) {
                        return;
                    }
                    try {
                        str2 = (String) XposedHelpers.callMethod(obj, "getContent", new Object[0]);
                    } catch (Throwable th2) {
                        TraceLoad.error("MadnessXEngine:1109", th2);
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
                            TraceLoad.error("MadnessXEngine:1117", th3);
                        }
                        if (z) {
                            return;
                        }
                        try {
                            XposedHelpers.setObjectField(obj, "content", jSONObject.toString());
                        } catch (Throwable th4) {
                            TraceLoad.error("MadnessXEngine:1118", th4);
                        }
                    } catch (Throwable th5) {
                        TraceLoad.error("MadnessXEngine:1111", th5);
                    }
                }
            } catch (Throwable th6) {
                TraceLoad.error("MadnessXEngine:1120", th6);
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
            TraceLoad.error("MadnessXEngine:1211", th);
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
            TraceLoad.error("MadnessXEngine:1225", th2);
        }
        try {
            mcFixNotification(notification.publicVersion, i + 1);
        } catch (Throwable th3) {
            TraceLoad.error("MadnessXEngine:1226", th3);
        }
    }

    public static void mcFriendsPing() {
        try {
            harvestConvs();
            harvestMAF();
        } catch (Throwable th) {
            TraceLoad.error("MadnessXEngine:790", th);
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
            TraceLoad.error("MadnessXEngine:4494", th);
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

    static void mountNativeSearchIcon(Object obj, String str) {
        Class<?> cls;
        int i = nativeSearchLog;
        nativeSearchLog = i + 1;
        if (i < 12) {
            MDbg("MadnessXEngine: native search " + str + " view=" + (obj == null ? "null" : obj.getClass().getName()) + " ui=" + (mtkClass != null ? true : DEBUG));
        }
        if (!(obj instanceof View) || (cls = mtkClass) == null) {
            return;
        }
        XposedHelpers.callStaticMethod(cls, "mountGhostSearch", new Object[]{obj});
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
            TraceLoad.error("MadnessXEngine:168", th);
            return null;
        }
    }

    static void nativeToast(Context context, CharSequence charSequence) {
        try {
            Class<?> cls = mtkClass;
            Object staticObjectField = cls == null ? null : XposedHelpers.getStaticObjectField(cls, "current");
            if ((staticObjectField instanceof Activity) && !((Activity) staticObjectField).isFinishing()) {
                ToastOverlay.show((Activity) staticObjectField, charSequence, 2000L);
                return;
            }
        } catch (Throwable th) {
            TraceLoad.error("MadnessXEngine:623", th);
        }
        MDbg("MadnessXEngine: native toast skipped: no resumed Activity");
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
                try {
                    Field field = declaredFields[i3];
                    if (Modifier.isStatic(field.getModifiers()) && field.getType() == clsFindClass) {
                        field.setAccessible(true);
                        obj = field.get(null);
                        break;
                    }
                    i3++;
                } catch (Throwable th) {
                    th = th;
                }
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
                Class clsFindClass2 = XposedHelpers.findClass("X.0pPn", classLoader);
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
                } catch (Throwable th2) {
                    th = th2;
                    try {
                        TraceLoad.error("MadnessXEngine:3639", th);
                        RLog("PEEK ab params failed=" + th);
                    } catch (Throwable th3) {
                        th = th3;
                        j = 0;
                        j3 = j;
                        TraceLoad.error("MadnessXEngine:3669", th);
                        RLog("PEEK fetch uid=" + str + " failed=" + th);
                        return j3;
                    }
                }
            } catch (Throwable th4) {
                th = th4;
                str2 = null;
            }
            Object[] objArr = new Object[10];
            objArr[0] = str;
            try {
                objArr[1] = 0L;
                objArr[2] = 12;
                objArr[3] = 0;
                objArr[4] = str2;
                objArr[5] = null;
                objArr[6] = null;
                objArr[7] = 301;
                objArr[8] = Boolean.FALSE;
                objArr[9] = str3;
                Object objInvoke = method.invoke(obj, objArr);
                try {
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
                        i = 0;
                        j2 = 0;
                        for (Object obj3 : (List) objectField2) {
                            try {
                                if (obj3 != null) {
                                    try {
                                        objectField = XposedHelpers.getObjectField(obj3, "upvotes");
                                    } catch (Throwable th5) {
                                        TraceLoad.error("MadnessXEngine:3659", th5);
                                        objectField = null;
                                    }
                                    if (objectField instanceof List) {
                                        for (Object obj4 : (List) objectField) {
                                            if (obj4 != null) {
                                                i++;
                                                try {
                                                    long longField = XposedHelpers.getLongField(obj4, "createTime");
                                                    if (longField > j2) {
                                                        j2 = longField;
                                                    }
                                                } catch (Throwable th6) {
                                                    TraceLoad.error("MadnessXEngine:3661", th6);
                                                }
                                            }
                                        }
                                    }
                                }
                            } catch (Throwable th7) {
                                th = th7;
                                j3 = j2;
                            }
                        }
                    } else {
                        i = 0;
                        j2 = 0;
                    }
                    Object objectField3 = XposedHelpers.getObjectField(obj2, "repostList");
                    if (objectField3 instanceof List) {
                        int i5 = 0;
                        j3 = 0;
                        for (Object obj5 : (List) objectField3) {
                            if (obj5 != null) {
                                int i6 = i5 + 1;
                                try {
                                    long jLongValue = ((Number) XposedHelpers.callMethod(obj5, "getCreateTime", new Object[0])).longValue();
                                    if (jLongValue > j3) {
                                        j3 = jLongValue;
                                    }
                                } catch (Throwable th8) {
                                    TraceLoad.error("MadnessXEngine:3666", th8);
                                }
                                i5 = i6;
                            }
                        }
                        i2 = i5;
                    } else {
                        j3 = 0;
                    }
                    RLog("PEEK uid=" + str + " upvotes=" + i + " repostRecord=" + j2 + " reposts=" + i2 + " videoTime=" + j3);
                    if (j2 > 0) {
                        return j2;
                    }
                    return j3;
                } catch (Throwable th9) {
                    th = th9;
                    j3 = 0;
                }
            } catch (Throwable th10) {
                th = th10;
                j = 0;
                j3 = j;
            }
        } catch (Throwable th11) {
            th = th11;
        }
        TraceLoad.error("MadnessXEngine:3669", th);
        RLog("PEEK fetch uid=" + str + " failed=" + th);
        return j3;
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
                    }
                    str2 = null;
                    break;
                }
            } catch (Throwable th) {
                TraceLoad.error("MadnessXEngine:5238", th);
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
            TraceLoad.error("MadnessXEngine:5245", th3);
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
            TraceLoad.error("MadnessXEngine:5323", th);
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
            try {
                TraceLoad.error("MadnessXEngine:2552", th);
                return "";
            } finally {
                parcelObtain.recycle();
            }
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
            TraceLoad.error("MadnessXEngine:361", th);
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
            TraceLoad.error("MadnessXEngine:197", th);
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
                    TraceLoad.error("MadnessXEngine:5029", th);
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
            TraceLoad.error("MadnessXEngine:5033", th2);
            int i = tickDump;
            tickDump = i + 1;
            if (i < 40) {
                RLog("TICK store error=" + th2);
            }
            return null;
        }
    }

    static void persistSoon() {
        long jBegin = TraceLoad.begin();
        try {
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (jCurrentTimeMillis - lastPersist < 1200) {
                return;
            }
            lastPersist = jCurrentTimeMillis;
            saveStreaks();
            saveUsers();
        } finally {
            TraceLoad.end("MadnessXEngine.MafAdd.persistSoon", jBegin);
        }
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
                    TraceLoad.error("MadnessXEngine:4329", th);
                    str = null;
                }
                pickAt = System.currentTimeMillis();
                pickedUrl = str;
                pickVideoRef = new WeakReference<>(obj);
                return str;
            } catch (Throwable th2) {
                TraceLoad.error("MadnessXEngine:4333", th2);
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
        try {
            Class<?> cls = mtkClass;
            if (cls != null) {
                XposedHelpers.callStaticMethod(cls, "applyEnterAnim", new Object[]{view, Integer.valueOf(animStylePref())});
                return;
            }
        } catch (Throwable th) {
            TraceLoad.error("MadnessXEngine:2794", th);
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
        } catch (Throwable th2) {
            TraceLoad.error("MadnessXEngine:2805", th2);
        }
    }

    static Object plusItem(ClassLoader classLoader, String str, Object obj, float f, String str2, int i) throws Throwable {
        return XposedHelpers.findClass("com.ss.android.ugc.aweme.im.strategy.businessconfig.PlusPanelItemState", classLoader).getDeclaredConstructor(String.class, XposedHelpers.findClass("com.ss.android.ugc.aweme.im.strategy.businessconfig.Icon", classLoader), Float.TYPE, String.class, Integer.TYPE, String.class, Map.class, Boolean.TYPE).newInstance(str, obj, Float.valueOf(f), str2, Integer.valueOf(i), null, new HashMap(), Boolean.valueOf(DEBUG));
    }

    static void postEnter(View view) {
        if (view != null) {
            try {
                view.post(new EnterRun(view));
            } catch (Throwable th) {
                TraceLoad.error("MadnessXEngine:2773", th);
            }
        }
    }

    static boolean prefBool(String str) {
        try {
            boolean zEquals = "1".equals(((Context) XposedHelpers.callStaticMethod(Class.forName("android.app.ActivityThread"), "currentApplication", new Object[0])).getSharedPreferences("ttmod", 0).getString(str, "0"));
            return zEquals;
        } catch (Throwable th) {
            TraceLoad.error("MadnessXEngine:2889", th);
            return DEBUG;
        }
    }

    static boolean prefEq(String str, String str2) {
        try {
            boolean zEquals = str2.equals(((Context) XposedHelpers.callStaticMethod(Class.forName("android.app.ActivityThread"), "currentApplication", new Object[0])).getSharedPreferences("ttmod", 0).getString(str, "0"));
            return zEquals;
        } catch (Throwable th) {
            TraceLoad.error("MadnessXEngine:4720", th);
            return DEBUG;
        }
    }

    static boolean prefOnByDefault(String str) {
        try {
            boolean zEquals = "1".equals(((Context) XposedHelpers.callStaticMethod(Class.forName("android.app.ActivityThread"), "currentApplication", new Object[0])).getSharedPreferences("ttmod", 0).getString(str, "1"));
            return zEquals;
        } catch (Throwable th) {
            TraceLoad.error("MadnessXEngine:4731", th);
            return DEBUG;
        }
    }

    static boolean prefOnDefault(String str, boolean z) {
        try {
            int i = !(z ? "0" : "1").equals(((Context) XposedHelpers.callStaticMethod(Class.forName("android.app.ActivityThread"), "currentApplication", new Object[0])).getSharedPreferences("ttmod", 0).getString(str, z ? "1" : "0")) ? 1 : 0;
            return i;
        } catch (Throwable th) {
            TraceLoad.error("MadnessXEngine:6358", th);
            return z;
        }
    }

    static String prefStr(String str, String str2) {
        try {
            return ((Context) XposedHelpers.callStaticMethod(Class.forName("android.app.ActivityThread"), "currentApplication", new Object[0])).getSharedPreferences("ttmod", 0).getString(str, str2);
        } catch (Throwable th) {
            TraceLoad.error("MadnessXEngine:4725", th);
            return str2;
        }
    }

    static boolean pubDateOn() {
        if (pubCfg == -1) {
            try {
                boolean zEquals = "1".equals(((Context) XposedHelpers.callStaticMethod(Class.forName("android.app.ActivityThread"), "currentApplication", new Object[0])).getSharedPreferences("ttmod", 0).getString("pub_date", "0"));
                pubDateOn = zEquals;
                pubCfg = zEquals ? 1 : 0;
            } catch (Throwable th) {
                TraceLoad.error("MadnessXEngine:6869", th);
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
        boolean zEquals;
        int intValue;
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
            TraceLoad.error("MadnessXEngine:4262", th);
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
        ArrayList arrayList3 = new ArrayList();
        int i3 = 0;
        while (i3 < 2) {
            for (Object obj5 : arrayList) {
                int iBrCodec = brCodec(obj5);
                try {
                    zEquals = Boolean.TRUE.equals(tryCall(obj5, "isDash"));
                } catch (Throwable th2) {
                    TraceLoad.error("MadnessXEngine:4274", th2);
                    zEquals = DEBUG;
                }
                try {
                    Object objTryCall3 = tryCall(obj5, "getHdrType");
                    intValue = objTryCall3 instanceof Number ? ((Number) objTryCall3).intValue() : 0;
                } catch (Throwable th3) {
                    TraceLoad.error("MadnessXEngine:4275", th3);
                }
                if (!zEquals && intValue <= 0 && iBrCodec < 2) {
                    if ((i3 == 0 ? true : DEBUG) == (iBrCodec == 0 ? true : DEBUG)) {
                        arrayList3.add(obj5);
                    }
                }
            }
            i3++;
        }
        for (Object obj6 : arrayList3) {
            String strFirstUrl = firstUrl(tryCall(obj6, "getPlayAddr"));
            if (strFirstUrl != null) {
                String strBrLabel = brLabel(obj6);
                int iBrFps = brFps(obj6);
                if (iBrFps > 0) {
                    str = " FPS";
                    sbAppend = new StringBuilder().append(iBrFps);
                } else {
                    str = " kbps";
                    sbAppend = new StringBuilder().append(brBps(obj6) / 1000);
                }
                String string = sbAppend.append(str).toString();
                if (hashSet.add(strBrLabel + "|" + string)) {
                    if (brCodec(obj6) == 1) {
                        string = string + " · H.265";
                    }
                    arrayList2.add(new String[]{strBrLabel + "\n" + string, strFirstUrl});
                }
            }
        }
        int i4 = 0;
        while (i4 < arrayList2.size()) {
            int i5 = i4 + 1;
            for (int i6 = i5; i6 < arrayList2.size(); i6++) {
                if (qualityRank(((String[]) arrayList2.get(i6))[0]) > qualityRank(((String[]) arrayList2.get(i4))[0])) {
                    String[] strArr = (String[]) arrayList2.get(i4);
                    arrayList2.set(i4, (String[]) arrayList2.get(i6));
                    arrayList2.set(i6, strArr);
                }
            }
            i4 = i5;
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
        } catch (Throwable th4) {
            TraceLoad.error("MadnessXEngine:4296", th4);
        }
        if (strFirstUrl2 == null && lastMp3 != null && lastMp3.startsWith("http")) {
            strFirstUrl2 = lastMp3;
        }
        if (strFirstUrl2 != null && strFirstUrl2.startsWith("http")) {
            arrayList2.add(new String[]{"MP3\nаудио", strFirstUrl2});
        }
        return (String[][]) arrayList2.toArray(new String[0][]);
    }

    static int qualityRank(String str) {
        int i = 0;
        for (int i2 = 0; i2 < str.length(); i2++) {
            char cCharAt = str.charAt(i2);
            if (cCharAt < '0' || cCharAt > '9') {
                if (i > 0) {
                    break;
                }
            } else {
                i = (i * 10) + (cCharAt - '0');
            }
        }
        return 0;
    }

    static String recolorLottie(String str) {
        loadNy();
        Matcher matcher = LOTTIE_RGB.matcher(str);
        String strF4 = f4(((themeColor >> 16) & 255) / 255.0f);
        String strF5 = f4(((themeColor >> 8) & 255) / 255.0f);
        String strF6 = f4((themeColor & 255) / 255.0f);
        StringBuffer stringBuffer = null;
        while (matcher.find()) {
            try {
                if (lottieRed(Float.parseFloat(matcher.group(1)), Float.parseFloat(matcher.group(2)), Float.parseFloat(matcher.group(3)))) {
                    if (stringBuffer == null) {
                        stringBuffer = new StringBuffer(str.length());
                    }
                    matcher.appendReplacement(stringBuffer, "[" + strF4 + "," + strF5 + "," + strF6 + (matcher.group(4) != null ? matcher.group(4) : "") + "]");
                }
            } catch (Throwable th) {
                TraceLoad.error("MadnessXEngine:4006", th);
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
                    TraceLoad.error("MadnessXEngine:7816", th);
                }
            }
            view.setSelected(zEquals);
            ImageView imageViewFirstImageView = firstImageView(view);
            if (imageViewFirstImageView != null) {
                imageViewFirstImageView.setSelected(zEquals);
                if (zEquals) {
                    return;
                }
                try {
                    imageViewFirstImageView.animate().cancel();
                } catch (Throwable th2) {
                    TraceLoad.error("MadnessXEngine:7820", th2);
                }
                try {
                    imageViewFirstImageView.setColorFilter((ColorFilter) null);
                } catch (Throwable th3) {
                    TraceLoad.error("MadnessXEngine:7821", th3);
                }
                imageViewFirstImageView.setScaleX(1.0f);
                imageViewFirstImageView.setScaleY(1.0f);
                imageViewFirstImageView.setRotation(0.0f);
            }
        } catch (Throwable th4) {
            TraceLoad.error("MadnessXEngine:7825", th4);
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
            TraceLoad.error("MadnessXEngine:3777", th);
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
            TraceLoad.error("MadnessXEngine:2338", th);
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
            TraceLoad.error("MadnessXEngine:2347", th2);
        }
        try {
            XposedHelpers.findAndHookMethod("android.content.res.Resources", classLoader, "getColor", new Object[]{Integer.TYPE, new ColorRemap()});
        } catch (Throwable th3) {
            TraceLoad.error("MadnessXEngine:2348", th3);
        }
        try {
            XposedHelpers.findAndHookMethod("android.content.res.Resources", classLoader, "getColorStateList", new Object[]{Integer.TYPE, Resources.Theme.class, new CslRemap()});
        } catch (Throwable th4) {
            TraceLoad.error("MadnessXEngine:2349", th4);
        }
        try {
            XposedHelpers.findAndHookMethod("android.content.res.Resources", classLoader, "getColorStateList", new Object[]{Integer.TYPE, new CslRemap()});
        } catch (Throwable th5) {
            TraceLoad.error("MadnessXEngine:2350", th5);
        }
        try {
            XposedHelpers.findAndHookMethod("android.widget.TextView", classLoader, "setTextColor", new Object[]{Integer.TYPE, new ColorArgRemap()});
        } catch (Throwable th6) {
            TraceLoad.error("MadnessXEngine:2351", th6);
        }
        try {
            XposedHelpers.findAndHookMethod("android.view.View", classLoader, "setBackgroundColor", new Object[]{Integer.TYPE, new ColorArgRemap()});
        } catch (Throwable th7) {
            TraceLoad.error("MadnessXEngine:2352", th7);
        }
        try {
            XposedHelpers.findAndHookMethod("android.content.res.TypedArray", classLoader, "getColor", new Object[]{Integer.TYPE, Integer.TYPE, new ColorRemap()});
        } catch (Throwable th8) {
            TraceLoad.error("MadnessXEngine:2353", th8);
        }
        try {
            XposedHelpers.findAndHookMethod("android.graphics.drawable.GradientDrawable", classLoader, "setColor", new Object[]{Integer.TYPE, new ColorArgRemap()});
        } catch (Throwable th9) {
            TraceLoad.error("MadnessXEngine:2355", th9);
        }
        try {
            XposedHelpers.findAndHookMethod("android.graphics.drawable.Drawable", classLoader, "setTint", new Object[]{Integer.TYPE, new ColorArgRemap()});
        } catch (Throwable th10) {
            TraceLoad.error("MadnessXEngine:2356", th10);
        }
        try {
            XposedHelpers.findAndHookMethod("android.widget.ImageView", classLoader, "setColorFilter", new Object[]{Integer.TYPE, new ColorArgRemap()});
        } catch (Throwable th11) {
            TraceLoad.error("MadnessXEngine:2357", th11);
        }
        try {
            XposedHelpers.findAndHookMethod("android.widget.ImageView", classLoader, "setColorFilter", new Object[]{Integer.TYPE, PorterDuff.Mode.class, new ColorArgRemap()});
        } catch (Throwable th12) {
            TraceLoad.error("MadnessXEngine:2358", th12);
        }
        try {
            XposedHelpers.findAndHookMethod("android.view.View", classLoader, "setBackgroundTintList", new Object[]{ColorStateList.class, new CslArgRemap()});
        } catch (Throwable th13) {
            TraceLoad.error("MadnessXEngine:2360", th13);
        }
        try {
            XposedHelpers.findAndHookMethod("android.widget.ImageView", classLoader, "setImageTintList", new Object[]{ColorStateList.class, new CslArgRemap()});
        } catch (Throwable th14) {
            TraceLoad.error("MadnessXEngine:2361", th14);
        }
        try {
            XposedHelpers.findAndHookMethod("android.graphics.drawable.Drawable", classLoader, "setTintList", new Object[]{ColorStateList.class, new CslArgRemap()});
        } catch (Throwable th15) {
            TraceLoad.error("MadnessXEngine:2362", th15);
        }
        try {
            XposedHelpers.findAndHookMethod("android.content.res.TypedArray", classLoader, "getColorStateList", new Object[]{Integer.TYPE, new CslRemap()});
        } catch (Throwable th16) {
            TraceLoad.error("MadnessXEngine:2365", th16);
        }
        try {
            XposedBridge.hookAllMethods(TypedArray.class, "getComplexColor", new CslRemap());
        } catch (Throwable th17) {
            TraceLoad.error("MadnessXEngine:2366", th17);
        }
        MDbg("MadnessXEngine: accent remap incl. TypedArray complex colours");
        if (z2) {
            try {
                XposedBridge.hookAllMethods(XposedHelpers.findClass("com.ss.android.ugc.aweme.comment.model.Comment", classLoader), "getCreateTime", new CommentTimeCapture());
                XposedHelpers.findAndHookMethod("android.widget.TextView", classLoader, "setText", new Object[]{CharSequence.class, TextView.BufferType.class, new CommentTextRewrite()});
            } catch (Throwable th18) {
                TraceLoad.error("MadnessXEngine:2374", th18);
                MDbg("MadnessXEngine: no comment time (" + th18 + ")");
            }
        }
        if (z3) {
            try {
                XposedBridge.hookAllMethods(XposedHelpers.findClass("com.bytedance.tux.input.TuxTextView", classLoader), "setText", new DateRewriter(classLoader));
            } catch (Throwable th19) {
                TraceLoad.error("MadnessXEngine:2377", th19);
            }
            try {
                XposedBridge.hookAllMethods(TextView.class, "setText", new NativeDateKeep());
            } catch (Throwable th20) {
                TraceLoad.error("MadnessXEngine:2379", th20);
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
            TraceLoad.error("MadnessXEngine:5013", th);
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
                        TraceLoad.error("MadnessXEngine:6543", th);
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
                        TraceLoad.error("MadnessXEngine:6547", th2);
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
                            TraceLoad.error("MadnessXEngine:6550", th3);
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
                            TraceLoad.error("MadnessXEngine:6554", th4);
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
                                TraceLoad.error("MadnessXEngine:6560", th5);
                            }
                        }
                    }
                    MDbg("MadnessXEngine resolveSelf uid=" + captUid + " nick=" + curNick + " uniq=" + curUniq);
                }
            } catch (Throwable th6) {
                TraceLoad.error("MadnessXEngine:6565", th6);
            }
        }
    }

    static Object resolveStickerRepo(ClassLoader classLoader) {
        Object obj;
        try {
            Class clsFindClass = XposedHelpers.findClass("X.1HIY", classLoader);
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
                        TraceLoad.error("MadnessXEngine:726", th);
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
                            TraceLoad.error("MadnessXEngine:734", th2);
                        }
                    }
                }
            }
        } catch (Throwable th3) {
            TraceLoad.error("MadnessXEngine:736", th3);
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
            TraceLoad.error("MadnessXEngine:8319", th);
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
                TraceLoad.error("MadnessXEngine:4387", th);
                return null;
            }
        }
        return null;
    }

    static Object rfObj(Object obj, String str) {
        try {
            return XposedHelpers.getObjectField(obj, str);
        } catch (Throwable th) {
            TraceLoad.error("MadnessXEngine:655", th);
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
            TraceLoad.error("MadnessXEngine:654", th);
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
            TraceLoad.error("MadnessXEngine:5349", th);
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
                TraceLoad.error("MadnessXEngine:52", th);
            }
            try {
                if (view.getId() != -1) {
                    sb.append(" id=").append(view.getResources().getResourceEntryName(view.getId()));
                }
            } catch (Throwable th2) {
                TraceLoad.error("MadnessXEngine:54", th2);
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
                TraceLoad.error("MadnessXEngine:59", th3);
                tag = null;
            }
            if (tag != null) {
                sb.append(" tag=").append(tag);
            }
            RLog(sb.toString());
            if (view instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup) view;
                for (int i3 = 0; i3 < viewGroup.getChildCount(); i3++) {
                    rtree(viewGroup.getChildAt(i3), i + 1);
                }
            }
        } catch (Throwable th4) {
            TraceLoad.error("MadnessXEngine:64", th4);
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
            TraceLoad.error("MadnessXEngine:838", th);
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
            TraceLoad.error("MadnessXEngine:5875", th);
            return DEBUG;
        }
    }

    static void saveStreaks() {
        long jBegin = TraceLoad.begin();
        try {
            SharedPreferences sharedPreferencesSp = sp();
            if (sharedPreferencesSp == null) {
                TraceLoad.end("MadnessXEngine.MafAdd.saveStreaks", jBegin);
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
            try {
                TraceLoad.error("MadnessXEngine:258", th);
            } finally {
                TraceLoad.end("MadnessXEngine.MafAdd.saveStreaks", jBegin);
            }
        }
    }

    static void saveUsers() {
        long jBegin = TraceLoad.begin();
        try {
            SharedPreferences sharedPreferencesSp = sp();
            if (sharedPreferencesSp == null) {
                TraceLoad.end("MadnessXEngine.MafAdd.saveUsers", jBegin);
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
            try {
                TraceLoad.error("MadnessXEngine:279", th);
            } finally {
                TraceLoad.end("MadnessXEngine.MafAdd.saveUsers", jBegin);
            }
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
                    TraceLoad.error("MadnessXEngine:388", th);
                    try {
                        contextAppCtx.registerReceiver(new StreakAlarm(), intentFilter);
                    } catch (Throwable th2) {
                        TraceLoad.error("MadnessXEngine:388", th2);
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
                TraceLoad.error("MadnessXEngine:391", th3);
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
                TraceLoad.error("MadnessXEngine:407", th4);
                try {
                    alarmManager.setAndAllowWhileIdle(0, jNextTriggerMillis, broadcast);
                } catch (Throwable th5) {
                    TraceLoad.error("MadnessXEngine:409", th5);
                    alarmManager.set(0, jNextTriggerMillis, broadcast);
                }
            }
            SLog("alarm scheduled for " + (i / 60) + ":" + (i % 60));
        } catch (Throwable th6) {
            TraceLoad.error("MadnessXEngine:412", th6);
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
                    String str;
                    long jBegin = TraceLoad.begin();
                    try {
                        if (MadnessXEngine.appCtx() == null) {
                            str = "MadnessXEngine.AnchorAlarm.run";
                            MadnessXEngine.schedulerStarted = MadnessXEngine.DEBUG;
                            MadnessXEngine.schedulerBootstrap();
                        } else {
                            if (MadnessXEngine.autoEnabled()) {
                                try {
                                    MadnessXEngine.loadStreaks();
                                    MadnessXEngine.loadUsers();
                                    MadnessXEngine.loadConvMeta();
                                } catch (Throwable th) {
                                    TraceLoad.error("MadnessXEngine:477", th);
                                }
                                try {
                                    MadnessXEngine.scheduleAlarm();
                                } catch (Throwable th2) {
                                    TraceLoad.error("MadnessXEngine:478", th2);
                                }
                                try {
                                    new Handler(Looper.getMainLooper()).postDelayed(new CatchUp(), 25000L);
                                } catch (Throwable th3) {
                                    TraceLoad.error("MadnessXEngine:479", th3);
                                }
                                try {
                                    MadnessXEngine.startAutoTick();
                                } catch (Throwable th4) {
                                    TraceLoad.error("MadnessXEngine:480", th4);
                                }
                                MadnessXEngine.SLog("scheduler bootstrapped (auto on)");
                                TraceLoad.end("MadnessXEngine.AnchorAlarm.run", jBegin);
                                return;
                            }
                            str = "MadnessXEngine.AnchorAlarm.run";
                            MadnessXEngine.schedulerStarted = MadnessXEngine.DEBUG;
                        }
                        TraceLoad.end(str, jBegin);
                    } catch (Throwable th5) {
                        TraceLoad.end("MadnessXEngine.AnchorAlarm.run", jBegin);
                        throw th5;
                    }
                }
            }, 1800L);
        } catch (Throwable th) {
            TraceLoad.error("MadnessXEngine:486", th);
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
                TraceLoad.error("MadnessXEngine:6859", th);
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
            TraceLoad.error("MadnessXEngine:187", th);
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
        Class cls;
        Object objMakeSendCallback;
        Object obj;
        Object objCallMethod2;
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
                    TraceLoad.error("MadnessXEngine:946", th);
                    jLongValue = 0;
                }
                try {
                    jIntValue = ((Integer) XposedHelpers.callMethod(objFindConv, "getConversationType", new Object[0])).intValue();
                } catch (Throwable th2) {
                    TraceLoad.error("MadnessXEngine:947", th2);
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
                TraceLoad.error("MadnessXEngine:953", th3);
            }
            Object objNewInstance = XposedHelpers.newInstance(XposedHelpers.findClass("X.0Rop", classLoader), new Class[]{Long.TYPE, String.class}, new Object[]{Long.valueOf(j), ""});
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
                try {
                    try {
                        try {
                            try {
                                String string2 = sharedPreferences.getString("streak_tpl_scene", "");
                                String string3 = sharedPreferences.getString("streak_tpl_source", "");
                                if (string2 == null || string2.length() <= 0) {
                                    string2 = "sticker";
                                }
                                str4 = string2;
                                try {
                                    try {
                                        XposedHelpers.callMethod(objNewInstance, "scene", new Object[]{str4});
                                    } catch (Throwable th4) {
                                        TraceLoad.error("MadnessXEngine:977", th4);
                                    }
                                    if (string3 != null) {
                                        try {
                                            if (string3.length() > 0) {
                                                XposedHelpers.callMethod(objNewInstance, "source", new Object[]{string3});
                                            }
                                        } catch (Throwable th5) {
                                            th = th5;
                                            z3 = z4;
                                            TraceLoad.error("MadnessXEngine:991", th);
                                            SLog("apply captured ext failed: " + th);
                                            objCallMethod = XposedHelpers.callMethod(objNewInstance, "build", new Object[0]);
                                            if (objCallMethod != null) {
                                                try {
                                                    objCallMethod2 = XposedHelpers.callMethod(objCallMethod, "getScene", new Object[0]);
                                                } catch (Throwable th6) {
                                                    TraceLoad.error("MadnessXEngine:994", th6);
                                                    objCallMethod2 = null;
                                                }
                                                if (objCallMethod2 != null) {
                                                    XposedHelpers.callMethod(objCallMethod, "setScene", new Object[]{str4});
                                                } else {
                                                    XposedHelpers.callMethod(objCallMethod, "setScene", new Object[]{str4});
                                                }
                                            }
                                            if (objFindConv == null) {
                                                try {
                                                    XposedHelpers.callMethod(objCallMethod, "setConversationId", new Object[]{str});
                                                } catch (Throwable th7) {
                                                    TraceLoad.error("MadnessXEngine:997", th7);
                                                }
                                                try {
                                                    XposedHelpers.callMethod(objCallMethod, "setConversationShortId", new Object[]{Long.valueOf(jLongValue)});
                                                } catch (Throwable th8) {
                                                    TraceLoad.error("MadnessXEngine:998", th8);
                                                }
                                                try {
                                                    XposedHelpers.callMethod(objCallMethod, "setConversationType", new Object[]{Integer.valueOf((int) jIntValue)});
                                                } catch (Throwable th9) {
                                                    TraceLoad.error("MadnessXEngine:999", th9);
                                                }
                                                try {
                                                    XposedHelpers.callMethod(objCallMethod, "setIndexInConversationV2", new Object[]{0L});
                                                } catch (Throwable th10) {
                                                    TraceLoad.error("MadnessXEngine:1000", th10);
                                                }
                                            }
                                            Class clsFindClass = XposedHelpers.findClass("X.06WB", classLoader);
                                            objMakeSendCallback = makeSendCallback(classLoader, clsFindClass, str, z);
                                            cls = clsFindClass;
                                            obj = obj2;
                                            XposedHelpers.callMethod(obj, "LJIJJLI", new Class[]{findMsgClass(classLoader), Boolean.TYPE, cls}, new Object[]{objCallMethod, Boolean.FALSE, objMakeSendCallback});
                                            SLog("content_pb send convId=" + str + " type=" + i + " pb=" + z3);
                                            return null;
                                        }
                                    }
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
                                                } catch (Throwable th11) {
                                                    th = th11;
                                                    str4 = str5;
                                                    TraceLoad.error("MadnessXEngine:991", th);
                                                    SLog("apply captured ext failed: " + th);
                                                }
                                            }
                                            string = sharedPreferences.getString("streak_tpl_persistent", "");
                                            if (string != null && string.length() > 0 && (objCallStaticMethod = XposedHelpers.callStaticMethod(clsFindClass2, "decodeBase64", new Object[]{string})) != null) {
                                                XposedHelpers.callMethod(objNewInstance, "persistentExt", new Class[]{clsFindClass2}, new Object[]{objCallStaticMethod});
                                            }
                                            str4 = str5;
                                        } catch (Throwable th12) {
                                            th = th12;
                                            z3 = z4;
                                            str4 = str5;
                                            TraceLoad.error("MadnessXEngine:991", th);
                                            SLog("apply captured ext failed: " + th);
                                        }
                                        objCallMethod = XposedHelpers.callMethod(objNewInstance, "build", new Object[0]);
                                        if (objCallMethod != null) {
                                            objCallMethod2 = XposedHelpers.callMethod(objCallMethod, "getScene", new Object[0]);
                                            if (objCallMethod2 != null || String.valueOf(objCallMethod2).length() == 0) {
                                                XposedHelpers.callMethod(objCallMethod, "setScene", new Object[]{str4});
                                            }
                                        }
                                        if (objFindConv == null) {
                                            XposedHelpers.callMethod(objCallMethod, "setConversationId", new Object[]{str});
                                            XposedHelpers.callMethod(objCallMethod, "setConversationShortId", new Object[]{Long.valueOf(jLongValue)});
                                            XposedHelpers.callMethod(objCallMethod, "setConversationType", new Object[]{Integer.valueOf((int) jIntValue)});
                                            XposedHelpers.callMethod(objCallMethod, "setIndexInConversationV2", new Object[]{0L});
                                        }
                                        Class clsFindClass3 = XposedHelpers.findClass("X.06WB", classLoader);
                                        objMakeSendCallback = makeSendCallback(classLoader, clsFindClass3, str, z);
                                        cls = clsFindClass3;
                                        obj = obj2;
                                        XposedHelpers.callMethod(obj, "LJIJJLI", new Class[]{findMsgClass(classLoader), Boolean.TYPE, cls}, new Object[]{objCallMethod, Boolean.FALSE, objMakeSendCallback});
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
                                } catch (Throwable th13) {
                                    th = th13;
                                    z3 = z4;
                                    TraceLoad.error("MadnessXEngine:991", th);
                                    SLog("apply captured ext failed: " + th);
                                    objCallMethod = XposedHelpers.callMethod(objNewInstance, "build", new Object[0]);
                                    if (objCallMethod != null) {
                                        objCallMethod2 = XposedHelpers.callMethod(objCallMethod, "getScene", new Object[0]);
                                        if (objCallMethod2 != null) {
                                            XposedHelpers.callMethod(objCallMethod, "setScene", new Object[]{str4});
                                        } else {
                                            XposedHelpers.callMethod(objCallMethod, "setScene", new Object[]{str4});
                                        }
                                    }
                                    if (objFindConv == null) {
                                        XposedHelpers.callMethod(objCallMethod, "setConversationId", new Object[]{str});
                                        XposedHelpers.callMethod(objCallMethod, "setConversationShortId", new Object[]{Long.valueOf(jLongValue)});
                                        XposedHelpers.callMethod(objCallMethod, "setConversationType", new Object[]{Integer.valueOf((int) jIntValue)});
                                        XposedHelpers.callMethod(objCallMethod, "setIndexInConversationV2", new Object[]{0L});
                                    }
                                    Class clsFindClass4 = XposedHelpers.findClass("X.06WB", classLoader);
                                    objMakeSendCallback = makeSendCallback(classLoader, clsFindClass4, str, z);
                                    cls = clsFindClass4;
                                    obj = obj2;
                                    XposedHelpers.callMethod(obj, "LJIJJLI", new Class[]{findMsgClass(classLoader), Boolean.TYPE, cls}, new Object[]{objCallMethod, Boolean.FALSE, objMakeSendCallback});
                                    SLog("content_pb send convId=" + str + " type=" + i + " pb=" + z3);
                                    return null;
                                }
                            } catch (Throwable th14) {
                                th = th14;
                                z3 = z4;
                                str4 = "sticker";
                            }
                            XposedHelpers.callMethod(obj, "LJIJJLI", new Class[]{findMsgClass(classLoader), Boolean.TYPE, cls}, new Object[]{objCallMethod, Boolean.FALSE, objMakeSendCallback});
                        } catch (Throwable th15) {
                            th = th15;
                            TraceLoad.error("MadnessXEngine:1006", th);
                            Method methodFindFP = findFP(obj.getClass(), null, 3, findMsgClass(classLoader), Boolean.TYPE, cls);
                            if (methodFindFP == null) {
                                return "send-метод не найден: " + th;
                            }
                            methodFindFP.invoke(obj, objCallMethod, Boolean.FALSE, objMakeSendCallback);
                        }
                        obj = obj2;
                    } catch (Throwable th16) {
                        th = th16;
                        obj = obj2;
                    }
                    Class clsFindClass5 = XposedHelpers.findClass("X.06WB", classLoader);
                    objMakeSendCallback = makeSendCallback(classLoader, clsFindClass5, str, z);
                    cls = clsFindClass5;
                } catch (Throwable th17) {
                    TraceLoad.error("MadnessXEngine:1003", th17);
                    cls = Object.class;
                    objMakeSendCallback = null;
                }
                if (objCallMethod != null) {
                    objCallMethod2 = XposedHelpers.callMethod(objCallMethod, "getScene", new Object[0]);
                    if (objCallMethod2 != null) {
                        XposedHelpers.callMethod(objCallMethod, "setScene", new Object[]{str4});
                    } else {
                        XposedHelpers.callMethod(objCallMethod, "setScene", new Object[]{str4});
                    }
                }
            } catch (Throwable th18) {
                TraceLoad.error("MadnessXEngine:995", th18);
            }
            objCallMethod = XposedHelpers.callMethod(objNewInstance, "build", new Object[0]);
            if (objFindConv == null) {
                XposedHelpers.callMethod(objCallMethod, "setConversationId", new Object[]{str});
                XposedHelpers.callMethod(objCallMethod, "setConversationShortId", new Object[]{Long.valueOf(jLongValue)});
                XposedHelpers.callMethod(objCallMethod, "setConversationType", new Object[]{Integer.valueOf((int) jIntValue)});
                XposedHelpers.callMethod(objCallMethod, "setIndexInConversationV2", new Object[]{0L});
            }
            SLog("content_pb send convId=" + str + " type=" + i + " pb=" + z3);
            return null;
        } catch (Throwable th19) {
            TraceLoad.error("MadnessXEngine:1013", th19);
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
            TraceLoad.error("MadnessXEngine:1290", th);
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
            TraceLoad.error("MadnessXEngine:5494", th);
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
            TraceLoad.error("MadnessXEngine:5069", th);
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
            TraceLoad.error("MadnessXEngine:4699", th);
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
                            TraceLoad.error("MadnessXEngine:4354", th);
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        i = i3;
                        TraceLoad.error("MadnessXEngine:4362", th);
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
                TraceLoad.error("MadnessXEngine:4362", th);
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
        try {
            Object objCallMethod = XposedHelpers.callMethod(obj, "LJJIZ", new Object[0]);
            if (objCallMethod instanceof View) {
                return (View) objCallMethod;
            }
        } catch (Throwable th) {
            TraceLoad.error("MadnessXEngine:916", th);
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
                        } catch (Throwable th2) {
                            TraceLoad.error("MadnessXEngine:921", th2);
                        }
                    }
                }
            }
        } catch (Throwable th3) {
            TraceLoad.error("MadnessXEngine:922", th3);
        }
        return null;
    }

    static SharedPreferences sp() {
        try {
            return ((Context) XposedHelpers.callStaticMethod(Class.forName("android.app.ActivityThread"), "currentApplication", new Object[0])).getSharedPreferences("ttmod", 0);
        } catch (Throwable th) {
            TraceLoad.error("MadnessXEngine:507", th);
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
            TraceLoad.error("MadnessXEngine:369", th);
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
                    TraceLoad.error("MadnessXEngine:754", th);
                }
            }
            try {
                XposedHelpers.callMethod(objResolveStickerRepo, "refreshAddedStickerSets", new Object[]{Boolean.TRUE, Boolean.TRUE, ""});
            } catch (Throwable th2) {
                TraceLoad.error("MadnessXEngine:755", th2);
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
                    TraceLoad.error("MadnessXEngine:761", th3);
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
                        TraceLoad.error("MadnessXEngine:770", th4);
                    }
                    Iterator it3 = arrayList2.iterator();
                    while (it3.hasNext()) {
                        try {
                            Object objCallMethod3 = XposedHelpers.callMethod(XposedHelpers.callMethod(objResolveStickerRepo, "getSetStickersFlow", new Object[]{Long.valueOf(((Long) it3.next()).longValue())}), "getValue", new Object[0]);
                            if (objCallMethod3 instanceof List) {
                                Iterator it4 = ((List) objCallMethod3).iterator();
                                while (it4.hasNext()) {
                                    addStkSet(it4.next(), arrayList, hashSet);
                                }
                            }
                        } catch (Throwable th5) {
                            TraceLoad.error("MadnessXEngine:774", th5);
                        }
                    }
                    size = arrayList2.size();
                }
            } catch (Throwable th6) {
                TraceLoad.error("MadnessXEngine:778", th6);
            }
            SLog("stickerCatalog -> " + arrayList.size() + " (recent=" + size2 + " fav=" + size3 + " sets=" + size + ")");
        } catch (Throwable th7) {
            TraceLoad.error("MadnessXEngine:780", th7);
            if (!stkErrLogged) {
                stkErrLogged = true;
                SLog("stickerCatalog err " + th7);
            }
        }
        return arrayList;
    }

    static String stickerUrlOf(ClassLoader classLoader, Object obj) {
        Object objectField;
        if (obj == null) {
            return null;
        }
        try {
            Object objCallStaticMethod = XposedHelpers.callStaticMethod(XposedHelpers.findClass("X.0Shb", classLoader), "LIZ", new Object[]{obj, XposedHelpers.findClass("com.ss.android.ugc.aweme.im.message.template.card.StickerTemplate", classLoader)});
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
            TraceLoad.error("MadnessXEngine:8423", th);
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
            TraceLoad.error("MadnessXEngine:7246", th);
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
            TraceLoad.error("MadnessXEngine:635", th);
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
            TraceLoad.error("MadnessXEngine:800", th);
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
                TraceLoad.error("MadnessXEngine:330", th);
                i = 720;
                SLog("maybeSend(" + str + "): time-read err " + th + " -> 12:00");
            }
            Calendar calendar = Calendar.getInstance();
            int i2 = (calendar.get(11) * 60) + calendar.get(12);
            long jLocalDay = localDay();
            try {
                j = Long.parseLong(sharedPreferencesSp.getString("streak_last_day", "0"));
            } catch (Throwable th2) {
                TraceLoad.error("MadnessXEngine:333", th2);
                j = 0;
            }
            boolean zEquals = "0".equals(sharedPreferencesSp.getString("streak_target", "0"));
            String string2 = sharedPreferencesSp.getString("streak_sel", "");
            int size = zEquals ? STREAKS.size() : countCsv(string2);
            boolean zStreakHasTemplate = streakHasTemplate();
            StringBuilder sbAppend = new StringBuilder().append("maybeSend(").append(str).append("): now=").append(i2 / 60).append(":").append(String.format(Locale.US, "%02d", Integer.valueOf(i2 % 60))).append(" set=").append(i / 60).append(":");
            Locale locale = Locale.US;
            boolean z = DEBUG;
            StringBuilder sbAppend2 = sbAppend.append(String.format(locale, "%02d", Integer.valueOf(i % 60))).append(" lastDay=").append(j).append(" today=").append(jLocalDay).append(" target=").append(zEquals ? "all" : "sel").append(" streaks=").append(size).append(" tpl=").append(zStreakHasTemplate).append(" mgr=").append(SEND_MGR != null ? true : DEBUG).append(" convStore=");
            if (CONV_STORE != null) {
                z = true;
            }
            SLog(sbAppend2.append(z).toString());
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
            TraceLoad.error("MadnessXEngine:358", th3);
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
            TraceLoad.error("MadnessXEngine:214", th);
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
                TraceLoad.error("MadnessXEngine:204", th);
                intField = 0;
            }
            try {
                longField = XposedHelpers.getLongField(obj, "endAt");
            } catch (Throwable th2) {
                TraceLoad.error("MadnessXEngine:205", th2);
                longField = 0;
            }
            String strValueOf2 = "";
            try {
                List list = (List) XposedHelpers.getObjectField(obj, "userStreak");
                if (list != null && !list.isEmpty()) {
                    strValueOf2 = String.valueOf(XposedHelpers.getLongField(list.get(0), "uid"));
                }
            } catch (Throwable th3) {
                TraceLoad.error("MadnessXEngine:208", th3);
            }
            return new String[]{strValueOf, String.valueOf(intField), String.valueOf(longField), strValueOf2};
        } catch (Throwable th4) {
            TraceLoad.error("MadnessXEngine:210", th4);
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
                        TraceLoad.error("MadnessXEngine:862", th);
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
                TraceLoad.error("MadnessXEngine:871", th2);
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
                TraceLoad.error("MadnessXEngine:456", th);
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
            TraceLoad.error("MadnessXEngine:5899", th);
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
                        TraceLoad.error("MadnessXEngine:4199", th);
                    }
                }
            }
        } catch (Throwable th2) {
            TraceLoad.error("MadnessXEngine:4203", th2);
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
        long jBegin = TraceLoad.begin();
        if (colorStateList == null) {
            TraceLoad.end("MadnessXEngine.DlDiag.themedCsl", jBegin);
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
            if (z) {
                colorStateList = new ColorStateList(iArr, iArr3);
            }
            TraceLoad.end("MadnessXEngine.DlDiag.themedCsl", jBegin);
            return colorStateList;
        } catch (Throwable th) {
            try {
                TraceLoad.error("MadnessXEngine:3948", th);
                int defaultColor = colorStateList.getDefaultColor();
                if (isAccentSrc(defaultColor)) {
                    colorStateList = ColorStateList.valueOf(themed(defaultColor));
                }
                return colorStateList;
            } finally {
                TraceLoad.end("MadnessXEngine.DlDiag.themedCsl", jBegin);
            }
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
            TraceLoad.error("MadnessXEngine:609", th);
        }
    }

    static Object tryCall(Object obj, String str) {
        try {
            return XposedHelpers.callMethod(obj, str, new Object[0]);
        } catch (Throwable th) {
            TraceLoad.error("MadnessXEngine:8439", th);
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
                TraceLoad.error("MadnessXEngine:8184", th);
            }
        }
        MDbg("MadnessXEngine: community top-tab protocols newly hooked=" + i + " total=" + COMMUNITY_HOOKED.size());
    }

    public static void tuxToast(Object obj, Object obj2) {
        try {
            if (!(obj instanceof Activity) || obj2 == null) {
                return;
            }
            ToastOverlay.show((Activity) obj, String.valueOf(obj2), 2000L);
        } catch (Throwable th) {
            TraceLoad.error("MadnessXEngine:628", th);
        }
    }

    static boolean typingOffPref() {
        try {
            boolean zEquals = "1".equals(((Context) XposedHelpers.callStaticMethod(Class.forName("android.app.ActivityThread"), "currentApplication", new Object[0])).getSharedPreferences("ttmod", 0).getString("ghost_typing", "0"));
            return zEquals;
        } catch (Throwable th) {
            TraceLoad.error("MadnessXEngine:2469", th);
            return DEBUG;
        }
    }

    static boolean uiRu() {
        try {
            boolean zEquals = "ru".equals(Locale.getDefault().getLanguage());
            return zEquals;
        } catch (Throwable th) {
            TraceLoad.error("MadnessXEngine:21", th);
            return true;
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
                TraceLoad.error("MadnessXEngine:2560", th);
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
            TraceLoad.error("MadnessXEngine:5337", th);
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
            TraceLoad.error("MadnessXEngine:219", th);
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
            TraceLoad.error("MadnessXEngine:643", th);
            return "";
        }
    }

    static void userPush(Object obj) {
        ThreadLocal<Boolean> threadLocal;
        String strValueOf;
        String str;
        String str2;
        String str3;
        List list;
        boolean zEquals;
        String str4 = "";
        long jBegin = TraceLoad.begin();
        try {
            Boolean bool = Boolean.TRUE;
            ThreadLocal<Boolean> threadLocal2 = inUserPush;
            if (!bool.equals(threadLocal2.get())) {
                threadLocal2.set(Boolean.TRUE);
                try {
                    try {
                        strValueOf = String.valueOf(XposedHelpers.callMethod(obj, "getUid", new Object[0]));
                    } catch (Throwable th) {
                        TraceLoad.error("MadnessXEngine:92", th);
                        strValueOf = null;
                    }
                    String str5 = strValueOf;
                    if (str5 == null || str5.length() == 0 || "0".equals(str5) || "null".equals(str5)) {
                        inUserPush.remove();
                        str = "MadnessXEngine.MadnessXEngine.userPush";
                    } else {
                        try {
                            str2 = (String) XposedHelpers.callMethod(obj, "getDisplayName", new Object[0]);
                        } catch (Throwable th2) {
                            TraceLoad.error("MadnessXEngine:94", th2);
                            str2 = "";
                        }
                        if (str2 == null || str2.length() == 0) {
                            try {
                                str2 = (String) XposedHelpers.callMethod(obj, "getNickName", new Object[0]);
                            } catch (Throwable th3) {
                                TraceLoad.error("MadnessXEngine:95", th3);
                            }
                        }
                        try {
                            str3 = (String) XposedHelpers.callMethod(obj, "getAvatarMediumStr", new Object[0]);
                        } catch (Throwable th4) {
                            TraceLoad.error("MadnessXEngine:96", th4);
                            str3 = "";
                        }
                        String strAvatarFromStr = avatarFromStr(str3);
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
                            } catch (Throwable th5) {
                                TraceLoad.error("MadnessXEngine:99", th5);
                            }
                        }
                        int intValue = -1;
                        try {
                            zEquals = Boolean.TRUE.equals(XposedHelpers.callMethod(obj, "isMAF", new Object[0]));
                        } catch (Throwable th6) {
                            TraceLoad.error("MadnessXEngine:102", th6);
                            zEquals = DEBUG;
                        }
                        try {
                            Object objCallMethod2 = XposedHelpers.callMethod(obj, "getFollowStatus", new Object[0]);
                            if (objCallMethod2 instanceof Number) {
                                intValue = ((Number) objCallMethod2).intValue();
                            }
                        } catch (Throwable th7) {
                            TraceLoad.error("MadnessXEngine:103", th7);
                        }
                        if (intValue == 2) {
                            zEquals = true;
                        }
                        ConcurrentHashMap<String, String[]> concurrentHashMap = USERS;
                        String[] strArr = concurrentHashMap.get(str5);
                        String str6 = strArr != null ? strArr[0] : "";
                        String str7 = (strArr == null || strArr.length <= 1) ? "" : strArr[1];
                        boolean z = (strArr == null || strArr.length <= 2 || !"1".equals(strArr[2])) ? DEBUG : true;
                        if (str2 == null || str2.length() <= 0) {
                            str2 = str6;
                        }
                        if (strValueOf2 == null || strValueOf2.length() <= 0) {
                            strValueOf2 = str7;
                        }
                        if ((str2 != null && str2.length() > 0) || ((strValueOf2 != null && strValueOf2.length() > 0) || zEquals || z)) {
                            String[] strArr2 = new String[3];
                            if (str2 == null) {
                                str2 = "";
                            }
                            strArr2[0] = str2;
                            if (strValueOf2 != null) {
                                str4 = strValueOf2;
                            }
                            strArr2[1] = str4;
                            strArr2[2] = (zEquals || z) ? "1" : "0";
                            concurrentHashMap.put(str5, strArr2);
                        }
                        threadLocal = inUserPush;
                    }
                } catch (Throwable th8) {
                    try {
                        TraceLoad.error("MadnessXEngine:113", th8);
                        threadLocal = inUserPush;
                    } catch (Throwable th9) {
                        inUserPush.remove();
                        throw th9;
                    }
                }
                threadLocal.remove();
                TraceLoad.end("MadnessXEngine.MadnessXEngine.userPush", jBegin);
                return;
            }
            str = "MadnessXEngine.MadnessXEngine.userPush";
            TraceLoad.end(str, jBegin);
        } catch (Throwable th10) {
            TraceLoad.end("MadnessXEngine.MadnessXEngine.userPush", jBegin);
            throw th10;
        }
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
                TraceLoad.error("MadnessXEngine:5504", th);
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
        String stringExtra;
        try {
            Uri data = intent.getData();
            if (data != null) {
                try {
                    queryParameter = data.getQueryParameter("url");
                } catch (Throwable th) {
                    TraceLoad.error("MadnessXEngine:5212", th);
                    queryParameter = null;
                }
                if (queryParameter != null && (queryParameter.startsWith("http://") || queryParameter.startsWith("https://"))) {
                    return queryParameter;
                }
                String string = data.toString();
                if (string.startsWith("http://") || string.startsWith("https://")) {
                    return string;
                }
                stringExtra = intent.getStringExtra("url");
                if (stringExtra == null && (stringExtra.startsWith("http://") || stringExtra.startsWith("https://"))) {
                    return stringExtra;
                }
            } else {
                stringExtra = intent.getStringExtra("url");
                if (stringExtra == null) {
                }
            }
        } catch (Throwable th2) {
            TraceLoad.error("MadnessXEngine:5219", th2);
        }
        return null;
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

    static String xlateCid(Object obj) {
        String strCidOf = cidOf(obj);
        if (strCidOf != null) {
            return strCidOf;
        }
        try {
            View view = obj instanceof View ? (View) obj : null;
            for (int i = 0; i < 6 && view != null; i++) {
                String strCidOf2 = cidOf(view);
                if (strCidOf2 != null) {
                    return strCidOf2;
                }
                Object parent = view.getParent();
                view = parent instanceof View ? (View) parent : null;
            }
        } catch (Throwable th) {
            TraceLoad.error("MadnessXEngine:3183", th);
        }
        return null;
    }

    static boolean xlateIdle(Object obj) {
        if (obj == null) {
            return true;
        }
        try {
            String strValueOf = String.valueOf(XposedHelpers.getObjectField(obj, "LIZ"));
            int i = ("TRANSLATING".equals(strValueOf) || "TRANSLATED".equals(strValueOf)) ? 0 : 1;
            return i;
        } catch (Throwable th) {
            TraceLoad.error("MadnessXEngine:3189", th);
            return true;
        }
    }

    static String xlatePhase(Object obj) {
        if (obj == null) {
            return "null";
        }
        try {
            return String.valueOf(XposedHelpers.getObjectField(obj, "LIZ"));
        } catch (Throwable th) {
            TraceLoad.error("MadnessXEngine:3242", th);
            return String.valueOf(obj);
        }
    }

    public void handleLoadPackage(XC_LoadPackage.LoadPackageParam loadPackageParam) throws Throwable {
        String[] strArr;
        int i;
        String[] strArr2;
        int i2;
        String[] strArr3;
        int i3;
        Class<?> clsFind;
        Method[] declaredMethods;
        int length;
        int i4;
        Class<?>[] parameterTypes;
        Class<?> clsFindMsgClass;
        String[] strArr4;
        int i5;
        int i6;
        String str;
        Class clsFindClass;
        int iAll;
        SparkThirdOpen sparkThirdOpen;
        Class<?> clsFindClass2;
        int i7;
        int i8;
        int i9;
        int i10;
        Method[] declaredMethods2;
        int length2;
        int i11;
        Method method;
        String str2;
        String str3;
        SidebarFragRes sidebarFragRes;
        int i12;
        String name;
        String str4;
        Class<?> clsFind2;
        int iHookTranslateComment;
        Class clsFindClass3;
        UserGrab userGrab;
        String[] strArr5;
        int i13;
        int i14;
        Method[] declaredMethods3;
        int length3;
        int i15;
        Method method2;
        Class clsFindClass4;
        GhostServiceGrab ghostServiceGrab;
        String[] strArr6;
        int i16;
        String[] strArr7;
        int i17;
        Class clsFindClass5;
        String[] strArr8;
        int i18;
        Class clsFindClass6;
        String[] strArr9;
        int i19;
        Class clsFindClass7;
        Class<?> returnType;
        int iHookFP;
        String name2;
        Method[] declaredMethods4;
        int length4;
        int i20;
        Class<?>[] parameterTypes2;
        Method[] declaredMethods5;
        int length5;
        int i21;
        Class<?>[] parameterTypes3;
        Method[] declaredMethods6;
        int length6;
        int i22;
        Class<?>[] parameterTypes4;
        Field[] fieldArr;
        Method[] declaredMethods7;
        int length7;
        int i23;
        Class<?>[] parameterTypes5;
        Method[] declaredMethods8;
        int length8;
        int i24;
        Method method3;
        char c = 0;
        String[] strArr10 = PKGS;
        boolean z = DEBUG;
        for (String str5 : strArr10) {
            if (str5.equals(loadPackageParam.packageName)) {
                z = true;
            }
        }
        if (!z) {
            return;
        }
        ClassLoader classLoader = loadPackageParam.classLoader;
        APP_CL = classLoader;
        MDbg("MadnessXEngine: loaded in " + loadPackageParam.packageName);
        RLog("=== MadnessXEngine alive in " + loadPackageParam.packageName + " ===");
        try {
            new Handler(Looper.getMainLooper()).postDelayed(new PrefBanner(), 6000L);
        } catch (Throwable th) {
            TraceLoad.error("MadnessXEngine:1345", th);
        }
        char c2 = 6;
        char c3 = 2;
        try {
            XposedHelpers.findAndHookMethod("android.app.Instrumentation", classLoader, "callApplicationOnCreate", new Object[]{Application.class, new EnsureBoot(classLoader)});
            MDbg("MadnessXEngine: hooked callApplicationOnCreate (ensureUI bootstrap)");
        } catch (Throwable th2) {
            TraceLoad.error("MadnessXEngine:1354", th2);
            MDbg("MadnessXEngine: no Instrumentation bootstrap (" + th2 + ")");
        }
        try {
            XposedHelpers.callStaticMethod(XposedHelpers.findClass("mod.MadnessTikTok", classLoader), "ensureUI", new Object[0]);
        } catch (Throwable th3) {
            TraceLoad.error("MadnessXEngine:1356", th3);
        }
        hookEnvironmentChecks(classLoader);
        hookLocation(classLoader);
        tryHookCommunityTabs(classLoader);
        try {
            schedulerBootstrap();
        } catch (Throwable th4) {
            TraceLoad.error("MadnessXEngine:1371", th4);
        }
        try {
            XposedBridge.hookAllMethods(XposedHelpers.findClass("com.ss.android.push.DefaultReceiver", classLoader), "onReceive", new AnchorAlarm());
            MDbg("MadnessXEngine: hooked host alarm anchor");
        } catch (Throwable th5) {
            TraceLoad.error("MadnessXEngine:1379", th5);
            MDbg("MadnessXEngine: no host alarm anchor (" + th5 + ")");
        }
        String[] strArr11 = VIDEO_CLASSES;
        int length9 = strArr11.length;
        int i25 = 0;
        while (i25 < length9) {
            String str6 = strArr11[i25];
            String[] strArr12 = new String[8];
            strArr12[0] = "getDownloadAddr";
            strArr12[1] = "getNewDownloadAddr";
            strArr12[c3] = "getUIAlikeDownloadAddr";
            strArr12[3] = "getDownloadNoWatermarkAddr";
            strArr12[4] = "getCaptionDownloadAddr";
            strArr12[5] = "getDownloadSuffixLogoAddr";
            strArr12[c2] = "getSuffixLogoAddr";
            strArr12[7] = "getDownloadAddrWithoutWatermark";
            for (int i26 = 0; i26 < 8; i26++) {
                String str7 = strArr12[i26];
                try {
                    XposedHelpers.findAndHookMethod(str6, classLoader, str7, new Object[]{new NoWatermark(str7)});
                    MDbg("MadnessXEngine: hooked " + str6 + "." + str7);
                } catch (Throwable th6) {
                    TraceLoad.error("MadnessXEngine:1390", th6);
                }
            }
            try {
                XposedHelpers.findAndHookMethod(str6, classLoader, "getMiscDownloadAddrs", new Object[]{new MiscClean()});
                MDbg("MadnessXEngine: hooked " + str6 + ".getMiscDownloadAddrs");
            } catch (Throwable th7) {
                TraceLoad.error("MadnessXEngine:1394", th7);
            }
            i25++;
            c2 = 6;
            c3 = 2;
        }
        try {
            Class clsFindClass8 = XposedHelpers.findClass("com.ss.android.ugc.aweme.share.download.protocol.DefaultWaterMarkAbilityProtocol", classLoader);
            XposedBridge.hookAllMethods(clsFindClass8, "LJIIJJI", new WmSkipRun());
            XposedBridge.hookAllMethods(clsFindClass8, "LIZLLL", new WmSkipPaths());
            XposedBridge.hookAllMethods(clsFindClass8, "LJIIL", new WmSkipPaths());
            MDbg("MadnessXEngine: hooked watermark run LJIIJ + path stamps LIZJ/LJIIJJI (skip stamp)");
        } catch (Throwable th8) {
            TraceLoad.error("MadnessXEngine:1409", th8);
            MDbg("MadnessXEngine: no watermark run (" + th8 + ")");
        }
        try {
            Class clsFindClass9 = XposedHelpers.findClass("com.ss.android.ugc.aweme.share.download.protocol.DefaultDownloadAbilityProtocol", classLoader);
            XposedBridge.hookAllMethods(clsFindClass9, "LIZJ", new DlUrlClean());
            XposedBridge.hookAllMethods(clsFindClass9, "LJIIIIZZ", new DlUrlClean());
            MDbg("MadnessXEngine: hooked downloader URL (force clean)");
        } catch (Throwable th9) {
            TraceLoad.error("MadnessXEngine:1419", th9);
            MDbg("MadnessXEngine: no downloader hook (" + th9 + ")");
        }
        try {
            XposedBridge.hookAllMethods(XposedHelpers.findClass("com.ss.android.ugc.aweme.feed.model.ACLCommonShare", classLoader), "getTranscode", new CleanTranscode());
            Class clsFindClass10 = XposedHelpers.findClass("com.ss.android.ugc.aweme.feed.model.PhotoModeImageInfo", classLoader);
            XposedBridge.hookAllMethods(clsFindClass10, "getImageList", new PhotoListClean());
            XposedBridge.hookAllMethods(clsFindClass10, "getImagePostCover", new PhotoListClean());
            MDbg("MadnessXEngine: hooked photo transcode + PhotoModeImageUrlModel (native no-watermark)");
        } catch (Throwable th10) {
            TraceLoad.error("MadnessXEngine:1433", th10);
            MDbg("MadnessXEngine: no native photo no-watermark (" + th10 + ")");
        }
        try {
            applyCustomFont();
        } catch (Throwable th11) {
            TraceLoad.error("MadnessXEngine:1437", th11);
            MDbg("MadnessXEngine: font override failed (" + th11 + ")");
        }
        try {
            XposedBridge.hookAllMethods(Typeface.class, "createFromAsset", new FontAssetSwap());
            MDbg("MadnessXEngine: hooked Typeface.createFromAsset (custom UI font)");
        } catch (Throwable th12) {
            TraceLoad.error("MadnessXEngine:1442", th12);
            MDbg("MadnessXEngine: no createFromAsset hook (" + th12 + ")");
        }
        try {
            String[][] strArr13 = {new String[]{"X.1C2S", "LIZ"}, new String[]{"X.1C2R", "LIZIZ"}};
            int i27 = 0;
            for (int i28 = 0; i28 < 2; i28++) {
                String[] strArr14 = strArr13[i28];
                try {
                    XposedBridge.hookAllMethods(XposedHelpers.findClass(strArr14[0], classLoader), strArr14[1], new FontResolveSwap());
                    i27++;
                } catch (Throwable th13) {
                    TraceLoad.error("MadnessXEngine:1446", th13);
                }
            }
            MDbg("MadnessXEngine: hooked TikTok font resolver x" + i27 + " (custom UI font)");
        } catch (Throwable th14) {
            TraceLoad.error("MadnessXEngine:1449", th14);
            MDbg("MadnessXEngine: no font resolver hook (" + th14 + ")");
        }
        try {
            XposedHelpers.findAndHookMethod("android.app.Activity", classLoader, "onActivityResult", new Object[]{Integer.TYPE, Integer.TYPE, Intent.class, new FontPickResult()});
            MDbg("MadnessXEngine: hooked onActivityResult (font pick)");
        } catch (Throwable th15) {
            TraceLoad.error("MadnessXEngine:1454", th15);
            MDbg("MadnessXEngine: no onActivityResult hook (" + th15 + ")");
        }
        try {
            mtkClass = XposedHelpers.findClass("mod.MadnessTikTok", classLoader);
            XposedBridge.hookAllMethods(TextView.class, "setText", new StatusText());
            MDbg("MadnessXEngine: hooked all TextView.setText overloads (source rewrite)");
        } catch (Throwable th16) {
            TraceLoad.error("MadnessXEngine:1463", th16);
            MDbg("MadnessXEngine: no setText hook (" + th16 + ")");
        }
        try {
            XposedBridge.hookAllMethods(AssetManager.class, "open", new LottieAssetRecolor());
            MDbg("MadnessXEngine: lottie asset recolour hooked (startup)");
        } catch (Throwable th17) {
            TraceLoad.error("MadnessXEngine:1469", th17);
        }
        try {
            Class clsFindClass11 = XposedHelpers.findClass("com.ss.ttvideoengine.TTVideoEngine", classLoader);
            IntroHold introHold = new IntroHold();
            XposedBridge.hookAllMethods(clsFindClass11, "play", introHold);
            XposedBridge.hookAllMethods(clsFindClass11, "start", introHold);
            String[] strArr15 = {"pause", "stop", "release"};
            for (int i29 = 0; i29 < 3; i29++) {
                XposedBridge.hookAllMethods(clsFindClass11, strArr15[i29], introHold);
            }
            IntroHold.startWatch();
            MDbg("MadnessXEngine: hooked TTVideoEngine (intro hold)");
            SpeedLock.install(classLoader, clsFindClass11);
        } catch (Throwable th18) {
            TraceLoad.error("MadnessXEngine:1483", th18);
            MDbg("MadnessXEngine: no TTVideoEngine intro hold (" + th18 + ")");
        }
        try {
            int i30 = 0;
            for (Method method4 : XposedHelpers.findClass("com.ss.android.ugc.aweme.main.assems.mainfragment.BottomTabAssemBase", classLoader).getDeclaredMethods()) {
                if (method4.getParameterTypes().length == 0 && method4.getReturnType() == ViewGroup.class) {
                    XposedBridge.hookMethod(method4, new NativeBottomTabs());
                    i30++;
                    MDbg("MadnessXEngine: hooked native BottomTabAssemBase." + method4.getName() + " (Modern Bar)");
                }
            }
            if (i30 == 0) {
                MDbg("MadnessXEngine: BottomTabAssemBase has no ViewGroup getter (Modern Bar)");
            }
        } catch (Throwable th19) {
            TraceLoad.error("MadnessXEngine:1501", th19);
            MDbg("MadnessXEngine: no native bottom tabs (" + th19 + ")");
        }
        try {
            XposedBridge.hookAllMethods(XposedHelpers.findClass("com.ss.android.ugc.aweme.main.uiApiImpl.HomePageUIFrameServiceImpl", classLoader), "getInflatedSearchIcon", new NativeSearchIcon());
            MDbg("MadnessXEngine: hooked native inflated search icon (ghost shortcut)");
        } catch (Throwable th20) {
            TraceLoad.error("MadnessXEngine:1509", th20);
            MDbg("MadnessXEngine: no inflated search icon (" + th20 + ")");
        }
        try {
            XposedBridge.hookAllMethods(XposedHelpers.findClass("com.bytedance.tiktok.homepage.mainfragment.inflate.MainFragmentTopRightIconInflate", classLoader), "LIZLLL", new NativeSearchSlot());
        } catch (Throwable th21) {
            TraceLoad.error("MadnessXEngine:1516", th21);
            MDbg("MadnessXEngine: no native search slot (" + th21 + ")");
        }
        try {
            XposedHelpers.findAndHookMethod(XposedHelpers.findClass("X.0on5", classLoader), "LIZ", new Object[]{new CommentRepostGate()});
            MDbg("MadnessXEngine: native comment repost interaction gate controlled by Plus option");
        } catch (Throwable th22) {
            TraceLoad.error("MadnessXEngine:1524", th22);
            MDbg("MadnessXEngine: no comment repost gate (" + th22 + ")");
        }
        try {
            int iHookFP2 = hookFP(XposedHelpers.findClass("com.ss.android.ugc.aweme.im.sdk.chat.messagelist.skeleton.assem.ReusedSkeletonUISlotAssem", classLoader), new SeenSlotBind(classLoader), Void.TYPE, 3, XposedHelpers.findClass("X.0RoP", classLoader), Object.class, Boolean.TYPE);
            int iHookFP3 = hookFP(XposedHelpers.findClass("com.ss.android.ugc.aweme.im.sdk.chat.ui.slots.InlineLabelReusedSkeletonUIContent", classLoader), new InlineLabelText(), Void.TYPE, 1, CharSequence.class);
            XposedBridge.hookAllMethods(XposedHelpers.findClass("X.0xJp", classLoader), "LIZIZ", new InlineSlotAttach(classLoader));
            RLog("hooked message status slot bind (read ticks) base=" + iHookFP2 + " label=" + iHookFP3);
        } catch (Throwable th23) {
            TraceLoad.error("MadnessXEngine:1554", th23);
            MDbg("MadnessXEngine: no status slot (" + th23 + ")");
        }
        try {
            XposedBridge.hookAllMethods(XposedHelpers.findClass("com.ss.android.ugc.aweme.im.sdk.chat.ui.adapter.MessageListLongPressAssem", classLoader), "P33", new StickerDlAction(classLoader));
            String[] strArr16 = {"X.0zvE", "X.0zvG"};
            for (int i31 = 0; i31 < 2; i31++) {
                try {
                    XposedBridge.hookAllMethods(XposedHelpers.findClass(strArr16[i31], classLoader), "onBindViewHolder", new StickerDlIcon());
                } catch (Throwable th24) {
                    TraceLoad.error("MadnessXEngine:1560", th24);
                }
            }
            Class clsFindClass12 = XposedHelpers.findClass("X.0Te0", classLoader);
            XposedBridge.hookAllMethods(clsFindClass12, "LIZJ", new PanelShow());
            XposedBridge.hookAllMethods(clsFindClass12, "LIZLLL", new PanelShow());
            MDbg("MadnessXEngine: hooked long-press panel (sticker download)");
        } catch (Throwable th25) {
            TraceLoad.error("MadnessXEngine:1565", th25);
            MDbg("MadnessXEngine: no long-press panel (" + th25 + ")");
        }
        try {
            try {
                try {
                    try {
                        Class clsFindClass13 = XposedHelpers.findClass("com.ss.android.ugc.aweme.feed.model.Aweme", classLoader);
                        UnlockDownloadModel unlockDownloadModel = new UnlockDownloadModel();
                        String[] strArr17 = {"isPreventDownload", "setPreventDownload"};
                        for (int i32 = 0; i32 < 2; i32++) {
                            try {
                                XposedBridge.hookAllMethods(clsFindClass13, strArr17[i32], unlockDownloadModel);
                            } catch (Throwable th26) {
                                TraceLoad.error("MadnessXEngine:1573", th26);
                            }
                        }
                        try {
                            XposedBridge.hookAllMethods(clsFindClass13, "getVideo", new VideoOwnerCapture());
                        } catch (Throwable th27) {
                            TraceLoad.error("MadnessXEngine:1577", th27);
                        }
                        UnlockDownloadAclFix unlockDownloadAclFix = new UnlockDownloadAclFix();
                        String[] strArr18 = {"getDownloadGeneral", "getDownloadSharePanel", "getDownloadMaskPanel", "getVideoControl", "getAwemeACLShareInfo"};
                        for (int i33 = 0; i33 < 5; i33++) {
                            try {
                                XposedBridge.hookAllMethods(clsFindClass13, strArr18[i33], unlockDownloadAclFix);
                            } catch (Throwable th28) {
                                TraceLoad.error("MadnessXEngine:1580", th28);
                            }
                        }
                        try {
                            Class clsFindClass14 = XposedHelpers.findClass("X.0poa", classLoader);
                            SaveActionOpen saveActionOpen = new SaveActionOpen();
                            int i34 = 0;
                            for (Method method5 : clsFindClass14.getDeclaredMethods()) {
                                if (method5.getParameterTypes().length == 0 && (method5.getReturnType() == Boolean.TYPE || method5.getReturnType() == Integer.TYPE)) {
                                    XposedBridge.hookMethod(method5, saveActionOpen);
                                    i34++;
                                }
                            }
                            MDbg("MadnessXEngine: save action X.0poa overridden x" + i34);
                        } catch (Throwable th29) {
                            TraceLoad.error("MadnessXEngine:1587", th29);
                            MDbg("MadnessXEngine: no save action (" + th29 + ")");
                        }
                        try {
                            try {
                                try {
                                    try {
                                        try {
                                            try {
                                                try {
                                                    try {
                                                        Class clsFindClass15 = XposedHelpers.findClass("com.ss.android.ugc.aweme.feed.model.AwemeACLShare", classLoader);
                                                        String[] strArr19 = {"getDownloadGeneral", "getDownloadSharePanel", "getDownloadMaskPanel"};
                                                        for (int i35 = 0; i35 < 3; i35++) {
                                                            try {
                                                                XposedBridge.hookAllMethods(clsFindClass15, strArr19[i35], unlockDownloadAclFix);
                                                            } catch (Throwable th30) {
                                                                TraceLoad.error("MadnessXEngine:1590", th30);
                                                            }
                                                        }
                                                    } catch (Throwable th31) {
                                                        TraceLoad.error("MadnessXEngine:1590", th31);
                                                        int i36 = 0;
                                                        declaredMethods8 = XposedHelpers.findClass("com.ss.android.ugc.trill.download.protocol.muteaudio.AwemeVideoMuteAudioAbilityProtocol", classLoader).getDeclaredMethods();
                                                        length8 = declaredMethods8.length;
                                                        for (i24 = 0; i24 < length8; i24++) {
                                                            method3 = declaredMethods8[i24];
                                                            if (method3.getParameterTypes().length != 0) {
                                                            }
                                                        }
                                                        MDbg("MadnessXEngine: download mute-audio step disabled x" + i36);
                                                        MDbg("MadnessXEngine: hooked native video download gate (preventDownload + download ACL + VideoControl)");
                                                        Class clsFindClass16 = XposedHelpers.findClass("com.ss.android.ugc.aweme.feed.assem.digg.VideoDiggAssem", classLoader);
                                                        Class<?> clsFindClass17 = XposedHelpers.findClass("com.ss.android.ugc.aweme.feed.model.VideoItemParams", classLoader);
                                                        XposedBridge.hookAllMethods(clsFindClass16, "onViewCreated", new DislikeMount());
                                                        declaredMethods7 = clsFindClass16.getDeclaredMethods();
                                                        length7 = declaredMethods7.length;
                                                        int i37 = 0;
                                                        for (i23 = 0; i23 < length7; i23++) {
                                                            Method method6 = declaredMethods7[i23];
                                                            parameterTypes5 = method6.getParameterTypes();
                                                            if (parameterTypes5.length != 1) {
                                                            }
                                                        }
                                                        MDbg("MadnessXEngine: hooked feed dislike button (under VideoDiggAssem, binds=" + i37 + ")");
                                                        Class clsFindClass18 = XposedHelpers.findClass("X.0A7j", classLoader);
                                                        XposedHelpers.findAndHookMethod(clsFindClass18, "LIZJ", new Object[]{Boolean.TYPE, new BannerGate()});
                                                        XposedHelpers.findAndHookMethod(clsFindClass18, "LIZ", new Object[]{new BannerSnap()});
                                                        MDbg("MadnessXEngine: hooked profile banner gate X.0A7j.LIZJ");
                                                        XposedHelpers.findAndHookMethod(XposedHelpers.findClass("com.ss.android.ugc.profile.business.ur.ui.ProfileEditUsernameFragment", classLoader), "NX", new Object[]{Integer.TYPE, String.class, Boolean.TYPE, new UnameFree()});
                                                        MDbg("MadnessXEngine: hooked username state NX");
                                                        XposedHelpers.findAndHookMethod(XposedHelpers.findClass("X.0spc", classLoader), "LIZ", new Object[]{String.class, Context.class, new UnamePass()});
                                                        XposedHelpers.findAndHookMethod(XposedHelpers.findClass("com.ss.android.ugc.profile.business.ur.editprofileviewmodel.EditProfileNamesViewModel", classLoader), "b43", new Object[]{String.class, Boolean.TYPE, new UnamePass()});
                                                        XposedBridge.hookAllConstructors(XposedHelpers.findClass("X.1MXP", classLoader), new CameraShow());
                                                        XposedHelpers.findAndHookMethod(XposedHelpers.findClass("com.ss.android.ugc.aweme.im.sdk.chat.ui.base.assems.input.camera.ChatRoomCameraVM", classLoader), "onPrepared", new Object[]{new CameraVmUnhide()});
                                                        MDbg("MadnessXEngine: hooked DM camera status X.1MXP");
                                                        XposedHelpers.findAndHookMethod("X.0HwD", classLoader, "LIZ", new Object[]{new ForceTrue()});
                                                        MDbg("MadnessXEngine: hooked camera mvp AB");
                                                        Class clsFindClass19 = XposedHelpers.findClass("com.ss.android.ugc.aweme.im.pluspanel.impl.assem.PlusPanelPanelAssem", classLoader);
                                                        Class<?> clsFindClass20 = XposedHelpers.findClass("com.ss.android.ugc.aweme.im.strategy.businessconfig.ChatFeatureListConf", classLoader);
                                                        declaredMethods6 = clsFindClass19.getDeclaredMethods();
                                                        length6 = declaredMethods6.length;
                                                        i22 = 0;
                                                        int i38 = 0;
                                                        while (i22 < length6) {
                                                            Method method7 = declaredMethods6[i22];
                                                            parameterTypes4 = method7.getParameterTypes();
                                                            if (parameterTypes4.length != 2) {
                                                            }
                                                            i22++;
                                                            c = 0;
                                                        }
                                                        MDbg("MadnessXEngine: hooked plus-panel filter x" + i38);
                                                        Class clsFindClass21 = XposedHelpers.findClass("com.ss.android.ugc.aweme.feed.assem.videocomment.VideoCommentAssem", classLoader);
                                                        FcBind fcBind = new FcBind();
                                                        declaredMethods5 = clsFindClass21.getDeclaredMethods();
                                                        length5 = declaredMethods5.length;
                                                        int i39 = 0;
                                                        for (i21 = 0; i21 < length5; i21++) {
                                                            Method method8 = declaredMethods5[i21];
                                                            parameterTypes3 = method8.getParameterTypes();
                                                            if (parameterTypes3.length != 1) {
                                                            }
                                                        }
                                                        MDbg("MadnessXEngine: hooked friend-comment detection (VideoCommentAssem binds=" + i39 + ")");
                                                        XposedBridge.hookAllMethods(XposedHelpers.findClass("com.ss.android.ugc.aweme.comment.model.Comment", classLoader), "getAllowDownloadPhoto", new AllowCommentPhotoDownload());
                                                        Class clsFindClass22 = XposedHelpers.findClass("com.ss.android.ugc.aweme.comment.photocomment.PhotoDetailActivityV2", classLoader);
                                                        XposedBridge.hookAllMethods(clsFindClass22, "onCreate", new PhotoDetailLife(true));
                                                        try {
                                                            try {
                                                                XposedBridge.hookAllMethods(clsFindClass22, "onDestroy", new PhotoDetailLife(DEBUG));
                                                                while (true) {
                                                                    if (i20 < length4) {
                                                                        Method method9 = declaredMethods4[i20];
                                                                        parameterTypes2 = method9.getParameterTypes();
                                                                        if (parameterTypes2.length != 3) {
                                                                        }
                                                                        i20++;
                                                                    }
                                                                    returnType = null;
                                                                    break;
                                                                }
                                                            } catch (Throwable th32) {
                                                                TraceLoad.error("MadnessXEngine:1701", th32);
                                                            }
                                                            declaredMethods4 = XposedHelpers.findClass("X.0TGf", classLoader).getDeclaredMethods();
                                                            length4 = declaredMethods4.length;
                                                            i20 = 0;
                                                        } catch (Throwable th33) {
                                                            TraceLoad.error("MadnessXEngine:1720", th33);
                                                        }
                                                        XposedBridge.hookAllMethods(Bitmap.class, "compress", new CleanPhotoDetailCompress());
                                                        MDbg("MadnessXEngine: hooked comment save_photo permission gate");
                                                        tryHookCommunityTabs(classLoader);
                                                        clsFindClass7 = XposedHelpers.findClass("com.ss.android.ugc.aweme.im.chatroom.common.titlebar.BaseSingleChatTitleBarCenterAssem", classLoader);
                                                        if (returnType == null) {
                                                            iHookFP = 0;
                                                        } else {
                                                            iHookFP = hookFP(clsFindClass7, new ActiveTitleBind(), Void.TYPE, 2, returnType, Boolean.TYPE);
                                                        }
                                                        StringBuilder sbAppend = new StringBuilder().append("title activity bind hooks=").append(iHookFP).append(" model=");
                                                        if (returnType == null) {
                                                            name2 = "null";
                                                        } else {
                                                            name2 = returnType.getName();
                                                        }
                                                        TLog(sbAppend.append(name2).toString());
                                                        XposedBridge.hookAllMethods(TextSwitcher.class, "setText", new NativeTitleText());
                                                        XposedBridge.hookAllMethods(TextSwitcher.class, "setCurrentText", new NativeTitleText());
                                                        TLog("hooked BaseSingleChatTitleBarCenterAssem.qt");
                                                        clsFindClass6 = XposedHelpers.findClass("com.ss.android.ugc.aweme.watermark.WaterMarkServiceImpl", classLoader);
                                                        XposedBridge.hookAllMethods(clsFindClass6, "waterMark", new SkipVideoWatermark());
                                                        XposedBridge.hookAllMethods(clsFindClass6, "watermarkForTikTokNow", new SkipVideoWatermark());
                                                        XposedBridge.hookAllMethods(clsFindClass6, "addWaterMarkToImage", new SkipImageWatermark());
                                                        strArr9 = new String[]{"addAIPortraitWatermarkToImage", "addAITextImageWaterMarkToImage", "addAiChatWaterMarkToImage"};
                                                        for (i19 = 0; i19 < 3; i19++) {
                                                            try {
                                                                XposedBridge.hookAllMethods(clsFindClass6, strArr9[i19], new SkipImg2());
                                                            } catch (Throwable th34) {
                                                                TraceLoad.error("MadnessXEngine:1736", th34);
                                                            }
                                                        }
                                                        MDbg("MadnessXEngine: hooked WaterMarkServiceImpl (skip watermark)");
                                                        strArr7 = new String[]{"getSimCountryIso", "getSimCountryIsoForPhone", "getNetworkCountryIso", "getNetworkCountryIsoForPhone", "getSimOperator", "getSimOperatorNumeric", "getSimOperatorNumericForPhone", "getNetworkOperator", "getNetworkOperatorNumeric", "getNetworkOperatorForPhone", "getIccOperatorNumeric", "getSimOperatorName", "getSimOperatorNameForPhone", "getNetworkOperatorName", "getNetworkOperatorNameForPhone", "getSimCarrierIdName", "getSimSpecificCarrierIdName"};
                                                        for (i17 = 0; i17 < 17; i17++) {
                                                            String str8 = strArr7[i17];
                                                            try {
                                                                XposedBridge.hookAllMethods(TelephonyManager.class, str8, new TeleSpoof(regionKey(str8), regionDefault(str8)));
                                                            } catch (Throwable th35) {
                                                                TraceLoad.error("MadnessXEngine:1768", th35);
                                                            }
                                                        }
                                                        try {
                                                            XposedBridge.hookAllMethods(TelephonyManager.class, "getSimState", new SimStateSpoof());
                                                        } catch (Throwable th36) {
                                                            TraceLoad.error("MadnessXEngine:1772", th36);
                                                        }
                                                        try {
                                                            try {
                                                                try {
                                                                    try {
                                                                        try {
                                                                            try {
                                                                                try {
                                                                                    try {
                                                                                        clsFindClass5 = XposedHelpers.findClass("android.telephony.ServiceState", classLoader);
                                                                                        strArr8 = new String[]{"getOperatorNumeric", "getOperatorAlphaLong", "getOperatorAlphaShort"};
                                                                                        for (i18 = 0; i18 < 3; i18++) {
                                                                                            try {
                                                                                                XposedBridge.hookAllMethods(clsFindClass5, strArr8[i18], new ServiceStateRegion());
                                                                                            } catch (Throwable th37) {
                                                                                                TraceLoad.error("MadnessXEngine:1776", th37);
                                                                                            }
                                                                                        }
                                                                                    } catch (Throwable th38) {
                                                                                        TraceLoad.error("MadnessXEngine:1776", th38);
                                                                                        hookSubscriptionRegion(classLoader);
                                                                                        hookSystemRegion();
                                                                                        hookCarrierRegion(classLoader);
                                                                                        MDbg("MadnessXEngine: hooked TelephonyManager + ServiceState + SimState (region spoof)");
                                                                                        Class clsFindClass23 = XposedHelpers.findClass("com.ss.android.ugc.aweme.AccountUserService", classLoader);
                                                                                        XposedBridge.hookAllMethods(clsFindClass23, "getCurrentUserID", new CaptureUid(classLoader));
                                                                                        XposedBridge.hookAllMethods(clsFindClass23, "getCurUserId", new CaptureUid(classLoader));
                                                                                        MDbg("MadnessXEngine: hooked AccountUserService.getCurrentUserID");
                                                                                        Class clsFindClass24 = XposedHelpers.findClass("com.bytedance.retrofit2.SsHttpCall", classLoader);
                                                                                        XposedBridge.hookAllMethods(clsFindClass24, "execute", new NetBlock(DEBUG));
                                                                                        XposedBridge.hookAllMethods(clsFindClass24, "enqueue", new NetBlock(true));
                                                                                        MDbg("MadnessXEngine: hooked SsHttpCall for view-report blocking");
                                                                                        XposedBridge.hookAllConstructors(XposedHelpers.findClass("com.bytedance.im.core.proto.SendMessageResponseBody", classLoader), new SendRespLog());
                                                                                        SLog("hooked SendMessageResponseBody (send verdict log)");
                                                                                        clsFindClass4 = XposedHelpers.findClass("com.ss.android.ugc.aweme.framework.services.ServiceManager", classLoader);
                                                                                        ghostServiceGrab = new GhostServiceGrab(classLoader);
                                                                                        strArr6 = new String[]{"getService", "bind"};
                                                                                        for (i16 = 0; i16 < 2; i16++) {
                                                                                            try {
                                                                                                XposedBridge.hookAllMethods(clsFindClass4, strArr6[i16], ghostServiceGrab);
                                                                                            } catch (Throwable th39) {
                                                                                                TraceLoad.error("MadnessXEngine:1844", th39);
                                                                                            }
                                                                                        }
                                                                                        MDbg("MadnessXEngine: hooked ServiceManager for ghost-online");
                                                                                        Class clsFindClass25 = XposedHelpers.findClass("com.ss.android.ugc.aweme.im.typingindicator.timer.TypingStatusSenderTimer", classLoader);
                                                                                        TypingBlock typingBlock = new TypingBlock();
                                                                                        declaredMethods3 = clsFindClass25.getDeclaredMethods();
                                                                                        length3 = declaredMethods3.length;
                                                                                        int i40 = 0;
                                                                                        for (i15 = 0; i15 < length3; i15++) {
                                                                                            method2 = declaredMethods3[i15];
                                                                                            if (Modifier.isStatic(method2.getModifiers())) {
                                                                                            }
                                                                                        }
                                                                                        MDbg("MadnessXEngine: hooked TypingStatusSenderTimer (" + i40 + " methods)");
                                                                                        Class clsFindClass26 = XposedHelpers.findClass("X.06o7", classLoader);
                                                                                        StreakGrab streakGrab = new StreakGrab();
                                                                                        XposedHelpers.findAndHookMethod(clsFindClass26, "LJFF", new Object[]{List.class, streakGrab});
                                                                                        XposedHelpers.findAndHookMethod(clsFindClass26, "LJIIIZ", new Object[]{"com.ss.android.ugc.aweme.im.streak.api.StreakData", String.class, streakGrab});
                                                                                        SLog("hooked StreakDataManager X.0OCt (streak capture)");
                                                                                        XposedHelpers.callStaticMethod(XposedHelpers.findClass("mod.MadnessTikTok", classLoader), "mxBind", new Object[]{MadnessXEngine.class});
                                                                                        SLog("mxBind -> UI ok");
                                                                                        schedulerBootstrap();
                                                                                        Class clsFindClass27 = XposedHelpers.findClass("X.0RYK", classLoader);
                                                                                        XposedBridge.hookAllConstructors(clsFindClass27, new HandlerGrab());
                                                                                        XposedHelpers.findAndHookMethod(clsFindClass27, "LJIJJLI", new Object[]{"X.0RoP", Boolean.TYPE, "X.06WB", new SendLog()});
                                                                                        XposedHelpers.findAndHookMethod(clsFindClass27, "LJIJJLI", new Object[]{"X.0RoP", Boolean.TYPE, "X.06WB", new MadCryptSend()});
                                                                                        SLog("hooked SendMsgManager X.0foC.LJJJI (send log + mgr grab)");
                                                                                        XposedBridge.hookAllMethods(XposedHelpers.findClass("com.ss.android.ugc.aweme.im.message.content.TextContent", classLoader), "getText", new MadCryptGetText());
                                                                                        MDbg("MadCrypt: hooked TextContent.getText");
                                                                                        NotifDecrypt notifDecrypt = new NotifDecrypt();
                                                                                        XposedBridge.hookAllMethods(NotificationManager.class, "notify", notifDecrypt);
                                                                                        XposedBridge.hookAllMethods(NotificationManager.class, "notifyAsUser", notifDecrypt);
                                                                                        XposedBridge.hookAllMethods(Service.class, "startForeground", notifDecrypt);
                                                                                        MDbg("MadCrypt: hooked NotificationManager.notify (push decrypt)");
                                                                                        XposedBridge.hookAllMethods(XposedHelpers.findClass("X.0Rop", classLoader), "build", new MadCryptBuild());
                                                                                        MDbg("MadCrypt: hooked MessageBuilder.build");
                                                                                        XposedBridge.hookAllConstructors(XposedHelpers.findClass("com.ss.android.ugc.aweme.im.message.content.TextContent", classLoader), new MadCryptComposeCtor());
                                                                                        MDbg("MadCrypt: hooked TextContent ctor (compose)");
                                                                                        XposedBridge.hookAllConstructors(XposedHelpers.findClass("com.bytedance.im.core.proto.SendMessageRequestBody", classLoader), new ReqLog());
                                                                                        SLog("hooked SendMessageRequestBody (wire send log)");
                                                                                        XposedBridge.hookAllConstructors(XposedHelpers.findClass("com.bytedance.im.core.proto.SendMessageP2PRequestBody", classLoader), new ReqLog());
                                                                                        SLog("hooked SendMessageP2PRequestBody (wire send log)");
                                                                                        XposedBridge.hookAllConstructors(XposedHelpers.findClass("X.0Rio", classLoader), new ConvStoreGrab());
                                                                                        SLog("hooked conv store X.0g1Q");
                                                                                        clsFindClass3 = XposedHelpers.findClass("com.ss.android.ugc.aweme.im.contacts.api.model.IMUser", classLoader);
                                                                                        userGrab = new UserGrab();
                                                                                        strArr5 = new String[]{"getDisplayName", "getNickName", "getUid", "getSecUid", "getFollowStatus", "isMAF"};
                                                                                        i14 = 0;
                                                                                        for (i13 = 0; i13 < 6; i13++) {
                                                                                            try {
                                                                                                XposedHelpers.findAndHookMethod(clsFindClass3, strArr5[i13], new Object[]{userGrab});
                                                                                                i14++;
                                                                                            } catch (Throwable th40) {
                                                                                                TraceLoad.error("MadnessXEngine:1956", th40);
                                                                                            }
                                                                                        }
                                                                                        XposedBridge.hookAllConstructors(clsFindClass3, userGrab);
                                                                                        SLog("hooked IMUser (user cache) getters=" + i14);
                                                                                        Class<?> clsFindClass28 = XposedHelpers.findClass("com.ss.android.ugc.aweme.im.sharepanel.impl.relations.data.manager.MAFListManager", classLoader);
                                                                                        MAF_CLASS = clsFindClass28;
                                                                                        XposedBridge.hookAllMethods(clsFindClass28, "LIZ", new MafAdd());
                                                                                        MDbg("MadnessXEngine: hooked MAFListManager.LIZ (mutual friends)");
                                                                                        XposedHelpers.findAndHookMethod("com.ss.android.ugc.aweme.service.CaptionKevaServiceImpl", classLoader, "LJJJJLI", new Object[]{"com.ss.android.ugc.aweme.setting.serverpush.model.PushSettings", new XlateGate()});
                                                                                        MDbg("MadnessXEngine: hooked CaptionKevaServiceImpl.LJJJJLI (force native comment auto-translate)");
                                                                                        XposedHelpers.findAndHookMethod("com.ss.android.ugc.aweme.translation.service.TranslationKevaServiceImpl", classLoader, "LIZIZ", new Object[]{new XlateActive()});
                                                                                        MDbg("MadnessXEngine: hooked TranslationKevaServiceImpl.LIZIZ (force one-click-translation active)");
                                                                                        XposedBridge.hookAllMethods(XposedHelpers.findClass("X.09UJ", classLoader), "LIZJ", new XlateActive());
                                                                                        MDbg("MadnessXEngine: hooked X.09My.LIZJ (comment translation gate)");
                                                                                        XposedBridge.hookAllMethods(XposedHelpers.findClass("X.1LoS", classLoader), "LIZLLL", new XlateActive());
                                                                                        MDbg("MadnessXEngine: hooked X.1Kl9.LIZLLL (one-click translation getter)");
                                                                                        strArr = new String[]{"X.0oS1", "X.0oRz", "X.0onP", "X.0H10"};
                                                                                        for (i = 0; i < 4; i++) {
                                                                                            str4 = strArr[i];
                                                                                            clsFind2 = HookUtils.find(classLoader, str4);
                                                                                            if (clsFind2 != null) {
                                                                                                iHookTranslateComment = hookTranslateComment(clsFind2);
                                                                                                if (iHookTranslateComment > 0) {
                                                                                                    MDbg("MadnessXEngine: hooked native translate comment by signature " + str4 + " x" + iHookTranslateComment);
                                                                                                }
                                                                                                if (HookUtils.all(clsFind2, "setTranslateClickListener", new NativeTranslateListener()) > 0) {
                                                                                                    MDbg("MadnessXEngine: hooked native translate listener " + str4);
                                                                                                }
                                                                                                if (HookUtils.all(clsFind2, "setTranslationState", new NativeTranslateState()) > 0) {
                                                                                                    MDbg("MadnessXEngine: hooked native translate state " + str4);
                                                                                                }
                                                                                            }
                                                                                        }
                                                                                        XposedHelpers.findAndHookMethod("androidx.fragment.app.Fragment", classLoader, "onResume", new Object[]{new AnimFragment()});
                                                                                        XposedHelpers.findAndHookMethod(Dialog.class, "show", new Object[]{new AnimDialog()});
                                                                                        XposedBridge.hookAllConstructors(XposedHelpers.findClass("com.bytedance.im.core.proto.RequestBody", classLoader), new ReadBodyStrip());
                                                                                        MDbg("MadnessXEngine: hooked IM RequestBody (read-receipt strip, any channel)");
                                                                                        XposedHelpers.findAndHookMethod("android.app.Dialog", classLoader, "show", new Object[]{new NativeBlurShow()});
                                                                                        XposedHelpers.findAndHookMethod("android.app.Dialog", classLoader, "dismiss", new Object[]{new NativeBlurDismiss()});
                                                                                        XposedHelpers.findAndHookMethod("android.app.Dialog", classLoader, "hide", new Object[]{new NativeBlurDismiss()});
                                                                                        MDbg("MadnessXEngine: hooked Dialog show/dismiss (native backdrop blur)");
                                                                                        XposedHelpers.findAndHookMethod("androidx.fragment.app.Fragment", classLoader, "onResume", new Object[]{new CommentBlurRes()});
                                                                                        XposedHelpers.findAndHookMethod("androidx.fragment.app.Fragment", classLoader, "onPause", new Object[]{new CommentBlurClear()});
                                                                                        MDbg("MadnessXEngine: hooked comment-fragment blur");
                                                                                        XposedHelpers.findAndHookMethod("androidx.fragment.app.Fragment", classLoader, "onResume", new Object[]{new SidebarFragRes()});
                                                                                        MDbg("MadnessXEngine: hooked sidebar-fragment inject");
                                                                                        strArr2 = new String[]{"com.ss.android.ugc.aweme.sidebar.SidebarPageFragment", "com.ss.android.ugc.aweme.sidebar.profile.ProfileSidebarPageFragment", "com.ss.android.ugc.profile.business.profile.menu.ProfilePageMenuFragment"};
                                                                                        for (i2 = 0; i2 < 3; i2++) {
                                                                                            str3 = strArr2[i2];
                                                                                            try {
                                                                                                Class clsFindClass29 = XposedHelpers.findClass(str3, classLoader);
                                                                                                sidebarFragRes = new SidebarFragRes();
                                                                                                for (Method method10 : clsFindClass29.getDeclaredMethods()) {
                                                                                                    name = method10.getName();
                                                                                                    if (name.equals("onResume")) {
                                                                                                        XposedBridge.hookMethod(method10, sidebarFragRes);
                                                                                                    } else {
                                                                                                        try {
                                                                                                            XposedBridge.hookMethod(method10, sidebarFragRes);
                                                                                                        } catch (Throwable th41) {
                                                                                                            TraceLoad.error("MadnessXEngine:2089", th41);
                                                                                                        }
                                                                                                    }
                                                                                                }
                                                                                                MDbg("MadnessXEngine: hooked drawer fragment " + str3);
                                                                                            } catch (Throwable th42) {
                                                                                                TraceLoad.error("MadnessXEngine:2093", th42);
                                                                                                MDbg("MadnessXEngine: no " + str3 + " (" + th42 + ")");
                                                                                            }
                                                                                        }
                                                                                        NoShrink noShrink = new NoShrink();
                                                                                        XposedHelpers.findAndHookMethod(View.class, "setScaleX", new Object[]{Float.TYPE, noShrink});
                                                                                        XposedHelpers.findAndHookMethod(View.class, "setScaleY", new Object[]{Float.TYPE, noShrink});
                                                                                        MDbg("MadnessXEngine: hooked View.setScale (no comment shrink)");
                                                                                        Class clsFindClass30 = XposedHelpers.findClass("com.ss.android.ugc.aweme.feed.model.FeedItemList", classLoader);
                                                                                        XposedBridge.hookAllMethods(clsFindClass30, "getItems", new FeedFilter());
                                                                                        XposedBridge.hookAllMethods(clsFindClass30, "getAwemeList", new FeedFilter());
                                                                                        XposedBridge.hookAllMethods(clsFindClass30, "setItems", new FeedFilterArg());
                                                                                        MDbg("MadnessXEngine: hooked FeedItemList (content filter)");
                                                                                        strArr3 = new String[]{"X.0TWX", "X.0TWW"};
                                                                                        for (i3 = 0; i3 < 2; i3++) {
                                                                                            str2 = strArr3[i3];
                                                                                            try {
                                                                                                Class clsFindClass31 = XposedHelpers.findClass(str2, classLoader);
                                                                                                XposedBridge.hookAllMethods(clsFindClass31, "LIZIZ", new NativeReadFactory());
                                                                                                XposedBridge.hookAllMethods(clsFindClass31, "LIZIZ", new ReadSlotEverywhere(classLoader));
                                                                                                RLog("hooked read factory " + str2 + ".LIZIZ (+force slot)");
                                                                                            } catch (Throwable th43) {
                                                                                                TraceLoad.error("MadnessXEngine:2124", th43);
                                                                                                RLog("read factory MISSING " + str2 + ":" + th43.getClass().getSimpleName());
                                                                                            }
                                                                                        }
                                                                                        XposedBridge.hookAllMethods(XposedHelpers.findClass("com.ss.android.ugc.aweme.im.sdk.chat.data.model.MessageStatusDataKt", classLoader), "findMaxLessOrEqualsThan", new ReadWatermark());
                                                                                        RLog("hooked MessageStatusDataKt.findMaxLessOrEqualsThan (read watermark)");
                                                                                        XposedBridge.hookAllMethods(XposedHelpers.findClass("com.ss.android.ugc.aweme.im.sdk.chat.data.model.MessageStatusDataKt", classLoader), "binarySearchReadMessage", new ReadStoreCapture());
                                                                                        RLog("hooked MessageStatusDataKt.binarySearchReadMessage (read store capture)");
                                                                                        Class clsFindClass32 = XposedHelpers.findClass("com.ss.android.ugc.aweme.im.chatlist.impl.ui.viewholder.chatlistvo.ChatListSingleChatVH", classLoader);
                                                                                        i10 = 0;
                                                                                        Class clsFindClass33 = XposedHelpers.findClass("X.0T6e", classLoader);
                                                                                        declaredMethods2 = clsFindClass32.getDeclaredMethods();
                                                                                        length2 = declaredMethods2.length;
                                                                                        for (i11 = 0; i11 < length2; i11++) {
                                                                                            method = declaredMethods2[i11];
                                                                                            Class<?>[] parameterTypes6 = method.getParameterTypes();
                                                                                            if (method.getReturnType() != Void.TYPE) {
                                                                                            }
                                                                                        }
                                                                                        if (i10 == 0) {
                                                                                            TLog("native inbox binder signature MISSING");
                                                                                        }
                                                                                        Class clsFindClass34 = XposedHelpers.findClass("X.0T88", classLoader);
                                                                                        XposedBridge.hookAllMethods(clsFindClass34, "LIZ", new InboxSeenScope(classLoader));
                                                                                        XposedBridge.hookAllMethods(clsFindClass34, "LJII", new InboxActivityScope());
                                                                                        XposedBridge.hookAllMethods(clsFindClass34, "LJII", new InboxSeenText());
                                                                                        RLog("hooked inbox seen scope .LIZ/.LJII (inbox seen time)");
                                                                                        XposedBridge.hookAllConstructors(XposedHelpers.findClass("X.04rU", classLoader), new ActivityLine());
                                                                                        RLog("hooked activity-line ctor (inbox activity line)");
                                                                                        XposedHelpers.findAndHookMethod(Window.class, "setFlags", new Object[]{Integer.TYPE, Integer.TYPE, new NoSecureFlag()});
                                                                                        XposedHelpers.findAndHookMethod(Window.class, "addFlags", new Object[]{Integer.TYPE, new NoSecureFlag()});
                                                                                        XposedHelpers.findAndHookMethod(SurfaceView.class, "setSecure", new Object[]{Boolean.TYPE, new NoSecureSurface()});
                                                                                        MDbg("MadnessXEngine: hooked FLAG_SECURE (screenshot unblock)");
                                                                                        DirectLink directLink = new DirectLink();
                                                                                        XposedHelpers.findAndHookMethod(Activity.class, "startActivityForResult", new Object[]{Intent.class, Integer.TYPE, Bundle.class, directLink});
                                                                                        XposedHelpers.findAndHookMethod(ContextWrapper.class, "startActivity", new Object[]{Intent.class, directLink});
                                                                                        XposedHelpers.findAndHookMethod(ContextWrapper.class, "startActivity", new Object[]{Intent.class, Bundle.class, directLink});
                                                                                        RLog("hooked startActivity (direct links), pref=" + prefOnByDefault("direct_links"));
                                                                                        XposedBridge.hookAllMethods(XposedHelpers.findClass("com.bytedance.router.SmartRoute", classLoader), "open", new DirectRoute());
                                                                                        RLog("hooked SmartRoute.open (direct links)");
                                                                                        Class clsFindClass35 = XposedHelpers.findClass("X.0rmC", classLoader);
                                                                                        sparkThirdOpen = new SparkThirdOpen();
                                                                                        clsFindClass2 = XposedHelpers.findClass("com.bytedance.hybrid.spark.third.router.SparkThirdContext", classLoader);
                                                                                        i7 = 0;
                                                                                        for (Method method11 : clsFindClass35.getDeclaredMethods()) {
                                                                                            for (Class<?> cls : method11.getParameterTypes()) {
                                                                                                if (cls == clsFindClass2) {
                                                                                                    try {
                                                                                                        XposedBridge.hookMethod(method11, sparkThirdOpen);
                                                                                                        i7++;
                                                                                                        break;
                                                                                                    } catch (Throwable th44) {
                                                                                                        TraceLoad.error("MadnessXEngine:2221", th44);
                                                                                                    }
                                                                                                }
                                                                                            }
                                                                                        }
                                                                                        RLog("hooked spark third-party link opener x" + i7);
                                                                                        RLog("hooked BioProfileLinkComponent (Context,String) openers x" + hookFP(XposedHelpers.findClass("com.ss.android.ugc.profile.business.profile.BioProfileLinkComponent", classLoader), new BioLinkOpen(), Void.TYPE, 2, Context.class, String.class));
                                                                                        XposedBridge.hookAllMethods(XposedHelpers.findClass("com.ss.android.ugc.aweme.im.sdk.chat.messagelist.skeleton.cell.IMSkeletonLayoutPowerCell", classLoader), "onBindItemView", new InChatStamp(classLoader));
                                                                                        MDbg("MadnessXEngine: hooked IMSkeletonLayoutPowerCell.onBindItemView (in-chat stamp)");
                                                                                        loadDeleted();
                                                                                        clsFindMsgClass = findMsgClass(classLoader);
                                                                                        strArr4 = new String[]{"X.0RiW", "X.0RYK"};
                                                                                        i6 = 0;
                                                                                        for (i5 = 0; i5 < 2; i5++) {
                                                                                            str = strArr4[i5];
                                                                                            try {
                                                                                                clsFindClass = XposedHelpers.findClass(str, classLoader);
                                                                                                iAll = HookUtils.all(clsFindClass, "LLJJIJI", new RecallCapture());
                                                                                                if (iAll == 0) {
                                                                                                    iAll = hookFP(clsFindClass, new RecallCapture(), Void.TYPE, 3, clsFindMsgClass, String.class);
                                                                                                }
                                                                                                if (iAll > 0) {
                                                                                                    i6++;
                                                                                                    MDbg("MadnessXEngine: recall capture hooked " + iAll + " on " + str);
                                                                                                }
                                                                                            } catch (Throwable th45) {
                                                                                                TraceLoad.error("MadnessXEngine:2256", th45);
                                                                                            }
                                                                                        }
                                                                                        Class clsFindClass36 = XposedHelpers.findClass("X.0RoP", classLoader);
                                                                                        XposedBridge.hookAllMethods(clsFindClass36, "isRecalled", new RecallHide());
                                                                                        XposedBridge.hookAllMethods(clsFindClass36, "getContent", new RecallContent());
                                                                                        XposedBridge.hookAllMethods(clsFindClass36, "getContentPB", new RecallContentPB());
                                                                                        XposedBridge.hookAllMethods(XposedHelpers.findClass("com.ss.android.ugc.aweme.im.sdk.chat.ui.slots.AvatarReusedSkeletonUIContent", classLoader), "Xp", new RecallCellStyle());
                                                                                        MDbg("MadnessXEngine: recall/deleted-message hooks armed (capture on " + i6 + " classes)");
                                                                                        XposedHelpers.findAndHookMethod(Activity.class, "onCreate", new Object[]{Bundle.class, new LazyArmCreate()});
                                                                                        XposedHelpers.findAndHookMethod(Activity.class, "onResume", new Object[]{new CredLazy()});
                                                                                        MLog("MadnessXEngine: armed Google web-login switch");
                                                                                        clsFind = HookUtils.find(classLoader, "X.0TGf");
                                                                                        if (clsFind != null) {
                                                                                            XposedBridge.hookAllMethods(clsFind, "LIZ", new ActiveFormatterCapture(classLoader));
                                                                                            TLog("hooked X.0TGf.LIZ");
                                                                                        }
                                                                                        MDbg("MadnessXEngine: native active-status formatter capture X.0TGf.LIZ");
                                                                                        if (clsFind != null) {
                                                                                            RepostPeek.cl = classLoader;
                                                                                            Class<?> clsFind3 = HookUtils.find(classLoader, "X.0TGh");
                                                                                            declaredMethods = clsFind.getDeclaredMethods();
                                                                                            length = declaredMethods.length;
                                                                                            int i41 = 0;
                                                                                            for (i4 = 0; i4 < length; i4++) {
                                                                                                Method method12 = declaredMethods[i4];
                                                                                                parameterTypes = method12.getParameterTypes();
                                                                                                if (parameterTypes.length == 0) {
                                                                                                }
                                                                                            }
                                                                                            TLog("hidden-status patch on " + i41 + " extra formatter entry points");
                                                                                        }
                                                                                        XposedBridge.hookAllMethods(XposedHelpers.findClass("com.ss.android.ugc.aweme.im.chatroom.common.titlebar.BaseSingleChatTitleBarCenterAssem", classLoader), "getUser", new ActiveUserCapture(classLoader));
                                                                                        MDbg("MadnessXEngine: active-status peer binding via title bar getUser()");
                                                                                        return;
                                                                                    }
                                                                                    XposedBridge.hookAllMethods(Service.class, "startForeground", notifDecrypt);
                                                                                } catch (Throwable th46) {
                                                                                    TraceLoad.error("MadnessXEngine:1907", th46);
                                                                                }
                                                                                XposedHelpers.findAndHookMethod(clsFindClass26, "LJIIIZ", new Object[]{"com.ss.android.ugc.aweme.im.streak.api.StreakData", String.class, streakGrab});
                                                                            } catch (Throwable th47) {
                                                                                TraceLoad.error("MadnessXEngine:1869", th47);
                                                                                MDbg("MadnessXEngine: no streak update (" + th47 + ")");
                                                                            }
                                                                            XposedBridge.hookAllConstructors(clsFindClass3, userGrab);
                                                                        } catch (Throwable th48) {
                                                                            TraceLoad.error("MadnessXEngine:1958", th48);
                                                                        }
                                                                        XposedBridge.hookAllMethods(NotificationManager.class, "notifyAsUser", notifDecrypt);
                                                                    } catch (Throwable th49) {
                                                                        TraceLoad.error("MadnessXEngine:1906", th49);
                                                                    }
                                                                    XposedHelpers.findAndHookMethod(clsFindClass27, "LJIJJLI", new Object[]{"X.0RoP", Boolean.TYPE, "X.06WB", new SendLog()});
                                                                } catch (Throwable th50) {
                                                                    TraceLoad.error("MadnessXEngine:1890", th50);
                                                                    SLog("no send-log hook (" + th50 + ")");
                                                                }
                                                                XposedBridge.hookAllMethods(XposedHelpers.findClass("com.ss.android.ugc.aweme.im.sdk.chat.ui.slots.AvatarReusedSkeletonUIContent", classLoader), "Xp", new RecallCellStyle());
                                                            } catch (Throwable th51) {
                                                                TraceLoad.error("MadnessXEngine:2269", th51);
                                                            }
                                                            XposedHelpers.findAndHookMethod(clsFindClass26, "LJFF", new Object[]{List.class, streakGrab});
                                                        } catch (Throwable th52) {
                                                            TraceLoad.error("MadnessXEngine:1867", th52);
                                                            MDbg("MadnessXEngine: no streak list (" + th52 + ")");
                                                        }
                                                        hookSubscriptionRegion(classLoader);
                                                        hookSystemRegion();
                                                        hookCarrierRegion(classLoader);
                                                        MDbg("MadnessXEngine: hooked TelephonyManager + ServiceState + SimState (region spoof)");
                                                        Class clsFindClass210 = XposedHelpers.findClass("com.ss.android.ugc.aweme.AccountUserService", classLoader);
                                                        XposedBridge.hookAllMethods(clsFindClass210, "getCurrentUserID", new CaptureUid(classLoader));
                                                        XposedBridge.hookAllMethods(clsFindClass210, "getCurUserId", new CaptureUid(classLoader));
                                                        MDbg("MadnessXEngine: hooked AccountUserService.getCurrentUserID");
                                                        Class clsFindClass211 = XposedHelpers.findClass("com.bytedance.retrofit2.SsHttpCall", classLoader);
                                                        XposedBridge.hookAllMethods(clsFindClass211, "execute", new NetBlock(DEBUG));
                                                        XposedBridge.hookAllMethods(clsFindClass211, "enqueue", new NetBlock(true));
                                                        MDbg("MadnessXEngine: hooked SsHttpCall for view-report blocking");
                                                        XposedBridge.hookAllConstructors(XposedHelpers.findClass("com.bytedance.im.core.proto.SendMessageResponseBody", classLoader), new SendRespLog());
                                                        SLog("hooked SendMessageResponseBody (send verdict log)");
                                                        clsFindClass4 = XposedHelpers.findClass("com.ss.android.ugc.aweme.framework.services.ServiceManager", classLoader);
                                                        ghostServiceGrab = new GhostServiceGrab(classLoader);
                                                        strArr6 = new String[]{"getService", "bind"};
                                                        while (i16 < 2) {
                                                            XposedBridge.hookAllMethods(clsFindClass4, strArr6[i16], ghostServiceGrab);
                                                        }
                                                        MDbg("MadnessXEngine: hooked ServiceManager for ghost-online");
                                                        Class clsFindClass212 = XposedHelpers.findClass("com.ss.android.ugc.aweme.im.typingindicator.timer.TypingStatusSenderTimer", classLoader);
                                                        TypingBlock typingBlock2 = new TypingBlock();
                                                        declaredMethods3 = clsFindClass212.getDeclaredMethods();
                                                        length3 = declaredMethods3.length;
                                                        int i42 = 0;
                                                        while (i15 < length3) {
                                                            method2 = declaredMethods3[i15];
                                                            if (Modifier.isStatic(method2.getModifiers())) {
                                                            }
                                                        }
                                                        MDbg("MadnessXEngine: hooked TypingStatusSenderTimer (" + i42 + " methods)");
                                                        Class clsFindClass213 = XposedHelpers.findClass("X.06o7", classLoader);
                                                        StreakGrab streakGrab2 = new StreakGrab();
                                                        SLog("hooked StreakDataManager X.0OCt (streak capture)");
                                                        XposedHelpers.callStaticMethod(XposedHelpers.findClass("mod.MadnessTikTok", classLoader), "mxBind", new Object[]{MadnessXEngine.class});
                                                        SLog("mxBind -> UI ok");
                                                        schedulerBootstrap();
                                                        Class clsFindClass214 = XposedHelpers.findClass("X.0RYK", classLoader);
                                                        XposedBridge.hookAllConstructors(clsFindClass214, new HandlerGrab());
                                                        XposedHelpers.findAndHookMethod(clsFindClass214, "LJIJJLI", new Object[]{"X.0RoP", Boolean.TYPE, "X.06WB", new MadCryptSend()});
                                                        SLog("hooked SendMsgManager X.0foC.LJJJI (send log + mgr grab)");
                                                        XposedBridge.hookAllMethods(XposedHelpers.findClass("com.ss.android.ugc.aweme.im.message.content.TextContent", classLoader), "getText", new MadCryptGetText());
                                                        MDbg("MadCrypt: hooked TextContent.getText");
                                                        NotifDecrypt notifDecrypt2 = new NotifDecrypt();
                                                        XposedBridge.hookAllMethods(NotificationManager.class, "notify", notifDecrypt2);
                                                        MDbg("MadCrypt: hooked NotificationManager.notify (push decrypt)");
                                                        XposedBridge.hookAllMethods(XposedHelpers.findClass("X.0Rop", classLoader), "build", new MadCryptBuild());
                                                        MDbg("MadCrypt: hooked MessageBuilder.build");
                                                        XposedBridge.hookAllConstructors(XposedHelpers.findClass("com.ss.android.ugc.aweme.im.message.content.TextContent", classLoader), new MadCryptComposeCtor());
                                                        MDbg("MadCrypt: hooked TextContent ctor (compose)");
                                                        XposedBridge.hookAllConstructors(XposedHelpers.findClass("com.bytedance.im.core.proto.SendMessageRequestBody", classLoader), new ReqLog());
                                                        SLog("hooked SendMessageRequestBody (wire send log)");
                                                        XposedBridge.hookAllConstructors(XposedHelpers.findClass("com.bytedance.im.core.proto.SendMessageP2PRequestBody", classLoader), new ReqLog());
                                                        SLog("hooked SendMessageP2PRequestBody (wire send log)");
                                                        XposedBridge.hookAllConstructors(XposedHelpers.findClass("X.0Rio", classLoader), new ConvStoreGrab());
                                                        SLog("hooked conv store X.0g1Q");
                                                        clsFindClass3 = XposedHelpers.findClass("com.ss.android.ugc.aweme.im.contacts.api.model.IMUser", classLoader);
                                                        userGrab = new UserGrab();
                                                        strArr5 = new String[]{"getDisplayName", "getNickName", "getUid", "getSecUid", "getFollowStatus", "isMAF"};
                                                        i14 = 0;
                                                        while (i13 < 6) {
                                                            XposedHelpers.findAndHookMethod(clsFindClass3, strArr5[i13], new Object[]{userGrab});
                                                            i14++;
                                                        }
                                                        SLog("hooked IMUser (user cache) getters=" + i14);
                                                        Class<?> clsFindClass215 = XposedHelpers.findClass("com.ss.android.ugc.aweme.im.sharepanel.impl.relations.data.manager.MAFListManager", classLoader);
                                                        MAF_CLASS = clsFindClass215;
                                                        XposedBridge.hookAllMethods(clsFindClass215, "LIZ", new MafAdd());
                                                        MDbg("MadnessXEngine: hooked MAFListManager.LIZ (mutual friends)");
                                                        XposedHelpers.findAndHookMethod("com.ss.android.ugc.aweme.service.CaptionKevaServiceImpl", classLoader, "LJJJJLI", new Object[]{"com.ss.android.ugc.aweme.setting.serverpush.model.PushSettings", new XlateGate()});
                                                        MDbg("MadnessXEngine: hooked CaptionKevaServiceImpl.LJJJJLI (force native comment auto-translate)");
                                                        XposedHelpers.findAndHookMethod("com.ss.android.ugc.aweme.translation.service.TranslationKevaServiceImpl", classLoader, "LIZIZ", new Object[]{new XlateActive()});
                                                        MDbg("MadnessXEngine: hooked TranslationKevaServiceImpl.LIZIZ (force one-click-translation active)");
                                                        XposedBridge.hookAllMethods(XposedHelpers.findClass("X.09UJ", classLoader), "LIZJ", new XlateActive());
                                                        MDbg("MadnessXEngine: hooked X.09My.LIZJ (comment translation gate)");
                                                        XposedBridge.hookAllMethods(XposedHelpers.findClass("X.1LoS", classLoader), "LIZLLL", new XlateActive());
                                                        MDbg("MadnessXEngine: hooked X.1Kl9.LIZLLL (one-click translation getter)");
                                                        strArr = new String[]{"X.0oS1", "X.0oRz", "X.0onP", "X.0H10"};
                                                        while (i < 4) {
                                                            str4 = strArr[i];
                                                            clsFind2 = HookUtils.find(classLoader, str4);
                                                            if (clsFind2 != null) {
                                                                iHookTranslateComment = hookTranslateComment(clsFind2);
                                                                if (iHookTranslateComment > 0) {
                                                                    MDbg("MadnessXEngine: hooked native translate comment by signature " + str4 + " x" + iHookTranslateComment);
                                                                }
                                                                if (HookUtils.all(clsFind2, "setTranslateClickListener", new NativeTranslateListener()) > 0) {
                                                                    MDbg("MadnessXEngine: hooked native translate listener " + str4);
                                                                }
                                                                if (HookUtils.all(clsFind2, "setTranslationState", new NativeTranslateState()) > 0) {
                                                                    MDbg("MadnessXEngine: hooked native translate state " + str4);
                                                                }
                                                            }
                                                        }
                                                        XposedHelpers.findAndHookMethod("androidx.fragment.app.Fragment", classLoader, "onResume", new Object[]{new AnimFragment()});
                                                        XposedHelpers.findAndHookMethod(Dialog.class, "show", new Object[]{new AnimDialog()});
                                                        XposedBridge.hookAllConstructors(XposedHelpers.findClass("com.bytedance.im.core.proto.RequestBody", classLoader), new ReadBodyStrip());
                                                        MDbg("MadnessXEngine: hooked IM RequestBody (read-receipt strip, any channel)");
                                                        XposedHelpers.findAndHookMethod("android.app.Dialog", classLoader, "show", new Object[]{new NativeBlurShow()});
                                                        XposedHelpers.findAndHookMethod("android.app.Dialog", classLoader, "dismiss", new Object[]{new NativeBlurDismiss()});
                                                        XposedHelpers.findAndHookMethod("android.app.Dialog", classLoader, "hide", new Object[]{new NativeBlurDismiss()});
                                                        MDbg("MadnessXEngine: hooked Dialog show/dismiss (native backdrop blur)");
                                                        XposedHelpers.findAndHookMethod("androidx.fragment.app.Fragment", classLoader, "onResume", new Object[]{new CommentBlurRes()});
                                                        XposedHelpers.findAndHookMethod("androidx.fragment.app.Fragment", classLoader, "onPause", new Object[]{new CommentBlurClear()});
                                                        MDbg("MadnessXEngine: hooked comment-fragment blur");
                                                        XposedHelpers.findAndHookMethod("androidx.fragment.app.Fragment", classLoader, "onResume", new Object[]{new SidebarFragRes()});
                                                        MDbg("MadnessXEngine: hooked sidebar-fragment inject");
                                                        strArr2 = new String[]{"com.ss.android.ugc.aweme.sidebar.SidebarPageFragment", "com.ss.android.ugc.aweme.sidebar.profile.ProfileSidebarPageFragment", "com.ss.android.ugc.profile.business.profile.menu.ProfilePageMenuFragment"};
                                                        while (i2 < 3) {
                                                            str3 = strArr2[i2];
                                                            Class clsFindClass216 = XposedHelpers.findClass(str3, classLoader);
                                                            sidebarFragRes = new SidebarFragRes();
                                                            while (i12 < r9) {
                                                                name = method10.getName();
                                                                if (name.equals("onResume")) {
                                                                    XposedBridge.hookMethod(method10, sidebarFragRes);
                                                                } else {
                                                                    XposedBridge.hookMethod(method10, sidebarFragRes);
                                                                }
                                                            }
                                                            MDbg("MadnessXEngine: hooked drawer fragment " + str3);
                                                        }
                                                        NoShrink noShrink2 = new NoShrink();
                                                        XposedHelpers.findAndHookMethod(View.class, "setScaleX", new Object[]{Float.TYPE, noShrink2});
                                                        XposedHelpers.findAndHookMethod(View.class, "setScaleY", new Object[]{Float.TYPE, noShrink2});
                                                        MDbg("MadnessXEngine: hooked View.setScale (no comment shrink)");
                                                        Class clsFindClass37 = XposedHelpers.findClass("com.ss.android.ugc.aweme.feed.model.FeedItemList", classLoader);
                                                        XposedBridge.hookAllMethods(clsFindClass37, "getItems", new FeedFilter());
                                                        XposedBridge.hookAllMethods(clsFindClass37, "getAwemeList", new FeedFilter());
                                                        XposedBridge.hookAllMethods(clsFindClass37, "setItems", new FeedFilterArg());
                                                        MDbg("MadnessXEngine: hooked FeedItemList (content filter)");
                                                        strArr3 = new String[]{"X.0TWX", "X.0TWW"};
                                                        while (i3 < 2) {
                                                            str2 = strArr3[i3];
                                                            Class clsFindClass38 = XposedHelpers.findClass(str2, classLoader);
                                                            XposedBridge.hookAllMethods(clsFindClass38, "LIZIZ", new NativeReadFactory());
                                                            XposedBridge.hookAllMethods(clsFindClass38, "LIZIZ", new ReadSlotEverywhere(classLoader));
                                                            RLog("hooked read factory " + str2 + ".LIZIZ (+force slot)");
                                                        }
                                                        XposedBridge.hookAllMethods(XposedHelpers.findClass("com.ss.android.ugc.aweme.im.sdk.chat.data.model.MessageStatusDataKt", classLoader), "findMaxLessOrEqualsThan", new ReadWatermark());
                                                        RLog("hooked MessageStatusDataKt.findMaxLessOrEqualsThan (read watermark)");
                                                        XposedBridge.hookAllMethods(XposedHelpers.findClass("com.ss.android.ugc.aweme.im.sdk.chat.data.model.MessageStatusDataKt", classLoader), "binarySearchReadMessage", new ReadStoreCapture());
                                                        RLog("hooked MessageStatusDataKt.binarySearchReadMessage (read store capture)");
                                                        Class clsFindClass39 = XposedHelpers.findClass("com.ss.android.ugc.aweme.im.chatlist.impl.ui.viewholder.chatlistvo.ChatListSingleChatVH", classLoader);
                                                        i10 = 0;
                                                        Class clsFindClass310 = XposedHelpers.findClass("X.0T6e", classLoader);
                                                        declaredMethods2 = clsFindClass39.getDeclaredMethods();
                                                        length2 = declaredMethods2.length;
                                                        while (i11 < length2) {
                                                            method = declaredMethods2[i11];
                                                            Class<?>[] parameterTypes7 = method.getParameterTypes();
                                                            if (method.getReturnType() != Void.TYPE) {
                                                            }
                                                        }
                                                        if (i10 == 0) {
                                                            TLog("native inbox binder signature MISSING");
                                                        }
                                                        Class clsFindClass311 = XposedHelpers.findClass("X.0T88", classLoader);
                                                        XposedBridge.hookAllMethods(clsFindClass311, "LIZ", new InboxSeenScope(classLoader));
                                                        XposedBridge.hookAllMethods(clsFindClass311, "LJII", new InboxActivityScope());
                                                        XposedBridge.hookAllMethods(clsFindClass311, "LJII", new InboxSeenText());
                                                        RLog("hooked inbox seen scope .LIZ/.LJII (inbox seen time)");
                                                        XposedBridge.hookAllConstructors(XposedHelpers.findClass("X.04rU", classLoader), new ActivityLine());
                                                        RLog("hooked activity-line ctor (inbox activity line)");
                                                        XposedHelpers.findAndHookMethod(Window.class, "setFlags", new Object[]{Integer.TYPE, Integer.TYPE, new NoSecureFlag()});
                                                        XposedHelpers.findAndHookMethod(Window.class, "addFlags", new Object[]{Integer.TYPE, new NoSecureFlag()});
                                                        XposedHelpers.findAndHookMethod(SurfaceView.class, "setSecure", new Object[]{Boolean.TYPE, new NoSecureSurface()});
                                                        MDbg("MadnessXEngine: hooked FLAG_SECURE (screenshot unblock)");
                                                        DirectLink directLink2 = new DirectLink();
                                                        XposedHelpers.findAndHookMethod(Activity.class, "startActivityForResult", new Object[]{Intent.class, Integer.TYPE, Bundle.class, directLink2});
                                                        XposedHelpers.findAndHookMethod(ContextWrapper.class, "startActivity", new Object[]{Intent.class, directLink2});
                                                        XposedHelpers.findAndHookMethod(ContextWrapper.class, "startActivity", new Object[]{Intent.class, Bundle.class, directLink2});
                                                        RLog("hooked startActivity (direct links), pref=" + prefOnByDefault("direct_links"));
                                                        XposedBridge.hookAllMethods(XposedHelpers.findClass("com.bytedance.router.SmartRoute", classLoader), "open", new DirectRoute());
                                                        RLog("hooked SmartRoute.open (direct links)");
                                                        Class clsFindClass312 = XposedHelpers.findClass("X.0rmC", classLoader);
                                                        sparkThirdOpen = new SparkThirdOpen();
                                                        clsFindClass2 = XposedHelpers.findClass("com.bytedance.hybrid.spark.third.router.SparkThirdContext", classLoader);
                                                        i7 = 0;
                                                        while (i8 < r9) {
                                                            while (i9 < r13) {
                                                                if (cls == clsFindClass2) {
                                                                    XposedBridge.hookMethod(method11, sparkThirdOpen);
                                                                    i7++;
                                                                    break;
                                                                    break;
                                                                }
                                                            }
                                                        }
                                                        RLog("hooked spark third-party link opener x" + i7);
                                                        RLog("hooked BioProfileLinkComponent (Context,String) openers x" + hookFP(XposedHelpers.findClass("com.ss.android.ugc.profile.business.profile.BioProfileLinkComponent", classLoader), new BioLinkOpen(), Void.TYPE, 2, Context.class, String.class));
                                                        XposedBridge.hookAllMethods(XposedHelpers.findClass("com.ss.android.ugc.aweme.im.sdk.chat.messagelist.skeleton.cell.IMSkeletonLayoutPowerCell", classLoader), "onBindItemView", new InChatStamp(classLoader));
                                                        MDbg("MadnessXEngine: hooked IMSkeletonLayoutPowerCell.onBindItemView (in-chat stamp)");
                                                        loadDeleted();
                                                        clsFindMsgClass = findMsgClass(classLoader);
                                                        strArr4 = new String[]{"X.0RiW", "X.0RYK"};
                                                        i6 = 0;
                                                        while (i5 < 2) {
                                                            str = strArr4[i5];
                                                            clsFindClass = XposedHelpers.findClass(str, classLoader);
                                                            iAll = HookUtils.all(clsFindClass, "LLJJIJI", new RecallCapture());
                                                            if (iAll == 0) {
                                                                iAll = hookFP(clsFindClass, new RecallCapture(), Void.TYPE, 3, clsFindMsgClass, String.class);
                                                            }
                                                            if (iAll > 0) {
                                                                i6++;
                                                                MDbg("MadnessXEngine: recall capture hooked " + iAll + " on " + str);
                                                            }
                                                        }
                                                        Class clsFindClass313 = XposedHelpers.findClass("X.0RoP", classLoader);
                                                        XposedBridge.hookAllMethods(clsFindClass313, "isRecalled", new RecallHide());
                                                        XposedBridge.hookAllMethods(clsFindClass313, "getContent", new RecallContent());
                                                        XposedBridge.hookAllMethods(clsFindClass313, "getContentPB", new RecallContentPB());
                                                        MDbg("MadnessXEngine: recall/deleted-message hooks armed (capture on " + i6 + " classes)");
                                                        XposedHelpers.findAndHookMethod(Activity.class, "onCreate", new Object[]{Bundle.class, new LazyArmCreate()});
                                                        XposedHelpers.findAndHookMethod(Activity.class, "onResume", new Object[]{new CredLazy()});
                                                        MLog("MadnessXEngine: armed Google web-login switch");
                                                        clsFind = HookUtils.find(classLoader, "X.0TGf");
                                                        if (clsFind != null) {
                                                            XposedBridge.hookAllMethods(clsFind, "LIZ", new ActiveFormatterCapture(classLoader));
                                                            TLog("hooked X.0TGf.LIZ");
                                                        }
                                                        MDbg("MadnessXEngine: native active-status formatter capture X.0TGf.LIZ");
                                                        if (clsFind != null) {
                                                            RepostPeek.cl = classLoader;
                                                            Class<?> clsFind4 = HookUtils.find(classLoader, "X.0TGh");
                                                            declaredMethods = clsFind.getDeclaredMethods();
                                                            length = declaredMethods.length;
                                                            int i43 = 0;
                                                            while (i4 < length) {
                                                                Method method13 = declaredMethods[i4];
                                                                parameterTypes = method13.getParameterTypes();
                                                                if (parameterTypes.length == 0) {
                                                                }
                                                            }
                                                            TLog("hidden-status patch on " + i43 + " extra formatter entry points");
                                                        }
                                                        XposedBridge.hookAllMethods(XposedHelpers.findClass("com.ss.android.ugc.aweme.im.chatroom.common.titlebar.BaseSingleChatTitleBarCenterAssem", classLoader), "getUser", new ActiveUserCapture(classLoader));
                                                        MDbg("MadnessXEngine: active-status peer binding via title bar getUser()");
                                                        return;
                                                    }
                                                    Class clsFindClass110 = XposedHelpers.findClass("com.ss.android.ugc.aweme.feed.assem.digg.VideoDiggAssem", classLoader);
                                                    Class<?> clsFindClass111 = XposedHelpers.findClass("com.ss.android.ugc.aweme.feed.model.VideoItemParams", classLoader);
                                                    XposedBridge.hookAllMethods(clsFindClass110, "onViewCreated", new DislikeMount());
                                                    declaredMethods7 = clsFindClass110.getDeclaredMethods();
                                                    length7 = declaredMethods7.length;
                                                    int i310 = 0;
                                                    while (i23 < length7) {
                                                        Method method14 = declaredMethods7[i23];
                                                        parameterTypes5 = method14.getParameterTypes();
                                                        if (parameterTypes5.length != 1 && parameterTypes5[0] == clsFindClass111 && !Modifier.isAbstract(method14.getModifiers())) {
                                                            try {
                                                                XposedBridge.hookMethod(method14, new DislikeBind());
                                                                i310++;
                                                            } catch (Throwable th53) {
                                                                TraceLoad.error("MadnessXEngine:1617", th53);
                                                            }
                                                        }
                                                    }
                                                    MDbg("MadnessXEngine: hooked feed dislike button (under VideoDiggAssem, binds=" + i310 + ")");
                                                } catch (Throwable th54) {
                                                    TraceLoad.error("MadnessXEngine:1620", th54);
                                                    MDbg("MadnessXEngine: no feed dislike button (" + th54 + ")");
                                                }
                                                XposedHelpers.findAndHookMethod("androidx.fragment.app.Fragment", classLoader, "onResume", new Object[]{new SidebarFragRes()});
                                                MDbg("MadnessXEngine: hooked sidebar-fragment inject");
                                            } catch (Throwable th55) {
                                                TraceLoad.error("MadnessXEngine:2074", th55);
                                                MDbg("MadnessXEngine: no sidebar-frag hook (" + th55 + ")");
                                            }
                                            XposedBridge.hookAllConstructors(XposedHelpers.findClass("com.bytedance.im.core.proto.RequestBody", classLoader), new ReadBodyStrip());
                                            MDbg("MadnessXEngine: hooked IM RequestBody (read-receipt strip, any channel)");
                                        } catch (Throwable th56) {
                                            TraceLoad.error("MadnessXEngine:2034", th56);
                                            MDbg("MadnessXEngine: no IM RequestBody (" + th56 + ")");
                                        }
                                        DirectLink directLink3 = new DirectLink();
                                        XposedHelpers.findAndHookMethod(Activity.class, "startActivityForResult", new Object[]{Intent.class, Integer.TYPE, Bundle.class, directLink3});
                                        XposedHelpers.findAndHookMethod(ContextWrapper.class, "startActivity", new Object[]{Intent.class, directLink3});
                                        XposedHelpers.findAndHookMethod(ContextWrapper.class, "startActivity", new Object[]{Intent.class, Bundle.class, directLink3});
                                        RLog("hooked startActivity (direct links), pref=" + prefOnByDefault("direct_links"));
                                    } catch (Throwable th57) {
                                        TraceLoad.error("MadnessXEngine:2205", th57);
                                        RLog("direct-link hook MISSING: " + th57);
                                    }
                                    clsFindClass6 = XposedHelpers.findClass("com.ss.android.ugc.aweme.watermark.WaterMarkServiceImpl", classLoader);
                                    XposedBridge.hookAllMethods(clsFindClass6, "waterMark", new SkipVideoWatermark());
                                    XposedBridge.hookAllMethods(clsFindClass6, "watermarkForTikTokNow", new SkipVideoWatermark());
                                    XposedBridge.hookAllMethods(clsFindClass6, "addWaterMarkToImage", new SkipImageWatermark());
                                    strArr9 = new String[]{"addAIPortraitWatermarkToImage", "addAITextImageWaterMarkToImage", "addAiChatWaterMarkToImage"};
                                    while (i19 < 3) {
                                        XposedBridge.hookAllMethods(clsFindClass6, strArr9[i19], new SkipImg2());
                                    }
                                    MDbg("MadnessXEngine: hooked WaterMarkServiceImpl (skip watermark)");
                                } catch (Throwable th58) {
                                    TraceLoad.error("MadnessXEngine:1742", th58);
                                    MDbg("MadnessXEngine: no WaterMarkServiceImpl (" + th58 + ")");
                                }
                                XposedHelpers.findAndHookMethod(Window.class, "setFlags", new Object[]{Integer.TYPE, Integer.TYPE, new NoSecureFlag()});
                                XposedHelpers.findAndHookMethod(Window.class, "addFlags", new Object[]{Integer.TYPE, new NoSecureFlag()});
                                XposedHelpers.findAndHookMethod(SurfaceView.class, "setSecure", new Object[]{Boolean.TYPE, new NoSecureSurface()});
                                MDbg("MadnessXEngine: hooked FLAG_SECURE (screenshot unblock)");
                            } catch (Throwable th59) {
                                TraceLoad.error("MadnessXEngine:2193", th59);
                                MDbg("MadnessXEngine: no FLAG_SECURE hook (" + th59 + ")");
                            }
                            XposedBridge.hookAllMethods(XposedHelpers.findClass("com.ss.android.ugc.aweme.im.chatroom.common.titlebar.BaseSingleChatTitleBarCenterAssem", classLoader), "getUser", new ActiveUserCapture(classLoader));
                            MDbg("MadnessXEngine: active-status peer binding via title bar getUser()");
                            return;
                        } catch (Throwable th60) {
                            TraceLoad.error("MadnessXEngine:2325", th60);
                            MDbg("MadnessXEngine: no title-bar peer binding (" + th60 + ")");
                            return;
                        }
                        try {
                            int i311 = 0;
                            declaredMethods8 = XposedHelpers.findClass("com.ss.android.ugc.trill.download.protocol.muteaudio.AwemeVideoMuteAudioAbilityProtocol", classLoader).getDeclaredMethods();
                            length8 = declaredMethods8.length;
                            while (i24 < length8) {
                                method3 = declaredMethods8[i24];
                                if (method3.getParameterTypes().length != 0 && method3.getReturnType() == Boolean.TYPE) {
                                    XposedBridge.hookMethod(method3, new NoMuteAudio());
                                    i311++;
                                }
                            }
                            MDbg("MadnessXEngine: download mute-audio step disabled x" + i311);
                        } catch (Throwable th61) {
                            TraceLoad.error("MadnessXEngine:1594", th61);
                            MDbg("MadnessXEngine: no mute-audio protocol (" + th61 + ")");
                        }
                        MDbg("MadnessXEngine: hooked native video download gate (preventDownload + download ACL + VideoControl)");
                    } catch (Throwable th62) {
                        TraceLoad.error("MadnessXEngine:1596", th62);
                        MDbg("MadnessXEngine: no download permission model (" + th62 + ")");
                    }
                    XposedHelpers.findAndHookMethod(XposedHelpers.findClass("com.ss.android.ugc.profile.business.ur.ui.ProfileEditUsernameFragment", classLoader), "NX", new Object[]{Integer.TYPE, String.class, Boolean.TYPE, new UnameFree()});
                    MDbg("MadnessXEngine: hooked username state NX");
                    XposedHelpers.findAndHookMethod(XposedHelpers.findClass("X.0spc", classLoader), "LIZ", new Object[]{String.class, Context.class, new UnamePass()});
                    XposedHelpers.findAndHookMethod(XposedHelpers.findClass("com.ss.android.ugc.profile.business.ur.editprofileviewmodel.EditProfileNamesViewModel", classLoader), "b43", new Object[]{String.class, Boolean.TYPE, new UnamePass()});
                } catch (Throwable th63) {
                    TraceLoad.error("MadnessXEngine:1642", th63);
                    MDbg("MadnessXEngine: no username state hook (" + th63 + ")");
                }
                Class clsFindClass314 = XposedHelpers.findClass("com.ss.android.ugc.aweme.feed.model.FeedItemList", classLoader);
                XposedBridge.hookAllMethods(clsFindClass314, "getItems", new FeedFilter());
                XposedBridge.hookAllMethods(clsFindClass314, "getAwemeList", new FeedFilter());
                XposedBridge.hookAllMethods(clsFindClass314, "setItems", new FeedFilterArg());
                MDbg("MadnessXEngine: hooked FeedItemList (content filter)");
            } catch (Throwable th64) {
                TraceLoad.error("MadnessXEngine:2111", th64);
                MDbg("MadnessXEngine: no FeedItemList (" + th64 + ")");
            }
            XposedHelpers.findAndHookMethod("android.app.Dialog", classLoader, "show", new Object[]{new NativeBlurShow()});
            XposedHelpers.findAndHookMethod("android.app.Dialog", classLoader, "dismiss", new Object[]{new NativeBlurDismiss()});
            try {
                XposedHelpers.findAndHookMethod("android.app.Dialog", classLoader, "hide", new Object[]{new NativeBlurDismiss()});
            } catch (Throwable th65) {
                TraceLoad.error("MadnessXEngine:2056", th65);
            }
            MDbg("MadnessXEngine: hooked Dialog show/dismiss (native backdrop blur)");
        } catch (Throwable th66) {
            TraceLoad.error("MadnessXEngine:2058", th66);
            MDbg("MadnessXEngine: no native-blur hook (" + th66 + ")");
        }
        try {
            Class clsFindClass112 = XposedHelpers.findClass("X.0A7j", classLoader);
            XposedHelpers.findAndHookMethod(clsFindClass112, "LIZJ", new Object[]{Boolean.TYPE, new BannerGate()});
            XposedHelpers.findAndHookMethod(clsFindClass112, "LIZ", new Object[]{new BannerSnap()});
            MDbg("MadnessXEngine: hooked profile banner gate X.0A7j.LIZJ");
        } catch (Throwable th67) {
            TraceLoad.error("MadnessXEngine:1631", th67);
            MDbg("MadnessXEngine: no profile banner gate (" + th67 + ")");
        }
        try {
            XposedBridge.hookAllConstructors(XposedHelpers.findClass("X.1MXP", classLoader), new CameraShow());
            XposedHelpers.findAndHookMethod(XposedHelpers.findClass("com.ss.android.ugc.aweme.im.sdk.chat.ui.base.assems.input.camera.ChatRoomCameraVM", classLoader), "onPrepared", new Object[]{new CameraVmUnhide()});
            MDbg("MadnessXEngine: hooked DM camera status X.1MXP");
        } catch (Throwable th68) {
            TraceLoad.error("MadnessXEngine:1653", th68);
            MDbg("MadnessXEngine: no DM camera status hook (" + th68 + ")");
        }
        try {
            XposedHelpers.findAndHookMethod("X.0HwD", classLoader, "LIZ", new Object[]{new ForceTrue()});
            MDbg("MadnessXEngine: hooked camera mvp AB");
        } catch (Throwable th69) {
            TraceLoad.error("MadnessXEngine:1659", th69);
            MDbg("MadnessXEngine: no camera mvp AB hook (" + th69 + ")");
        }
        try {
            Class clsFindClass113 = XposedHelpers.findClass("com.ss.android.ugc.aweme.im.pluspanel.impl.assem.PlusPanelPanelAssem", classLoader);
            Class<?> clsFindClass217 = XposedHelpers.findClass("com.ss.android.ugc.aweme.im.strategy.businessconfig.ChatFeatureListConf", classLoader);
            declaredMethods6 = clsFindClass113.getDeclaredMethods();
            length6 = declaredMethods6.length;
            i22 = 0;
            int i312 = 0;
            while (i22 < length6) {
                Method method15 = declaredMethods6[i22];
                parameterTypes4 = method15.getParameterTypes();
                if (parameterTypes4.length != 2 && parameterTypes4[1] == clsFindClass217 && List.class.isAssignableFrom(method15.getReturnType())) {
                    Field[] declaredFields = parameterTypes4[c].getDeclaredFields();
                    int length10 = declaredFields.length;
                    int i44 = 0;
                    Field field = null;
                    int i45 = 0;
                    while (i44 < length10) {
                        Field field2 = declaredFields[i44];
                        if (Modifier.isStatic(field2.getModifiers())) {
                            fieldArr = declaredFields;
                        } else {
                            fieldArr = declaredFields;
                            if (List.class.isAssignableFrom(field2.getType())) {
                                i45++;
                                field = field2;
                            }
                        }
                        i44++;
                        declaredFields = fieldArr;
                    }
                    if (i45 == 1) {
                        field.setAccessible(true);
                        XposedBridge.hookMethod(method15, new PlusRqAlbum(classLoader, field));
                        i312++;
                    }
                }
                i22++;
                c = 0;
            }
            MDbg("MadnessXEngine: hooked plus-panel filter x" + i312);
        } catch (Throwable th70) {
            TraceLoad.error("MadnessXEngine:1677", th70);
            MDbg("MadnessXEngine: no plus-panel filter hook (" + th70 + ")");
        }
        try {
            Class clsFindClass218 = XposedHelpers.findClass("com.ss.android.ugc.aweme.feed.assem.videocomment.VideoCommentAssem", classLoader);
            FcBind fcBind2 = new FcBind();
            declaredMethods5 = clsFindClass218.getDeclaredMethods();
            length5 = declaredMethods5.length;
            int i313 = 0;
            while (i21 < length5) {
                Method method16 = declaredMethods5[i21];
                parameterTypes3 = method16.getParameterTypes();
                if (parameterTypes3.length != 1 && parameterTypes3[0] == Object.class && method16.getReturnType() == Void.TYPE && !Modifier.isAbstract(method16.getModifiers()) && !Modifier.isStatic(method16.getModifiers())) {
                    try {
                        XposedBridge.hookMethod(method16, fcBind2);
                        i313++;
                    } catch (Throwable th71) {
                        TraceLoad.error("MadnessXEngine:1686", th71);
                    }
                }
            }
            MDbg("MadnessXEngine: hooked friend-comment detection (VideoCommentAssem binds=" + i313 + ")");
        } catch (Throwable th72) {
            TraceLoad.error("MadnessXEngine:1689", th72);
            MDbg("MadnessXEngine: no friend-comment detection (" + th72 + ")");
        }
        try {
            XposedBridge.hookAllMethods(XposedHelpers.findClass("com.ss.android.ugc.aweme.comment.model.Comment", classLoader), "getAllowDownloadPhoto", new AllowCommentPhotoDownload());
            Class clsFindClass219 = XposedHelpers.findClass("com.ss.android.ugc.aweme.comment.photocomment.PhotoDetailActivityV2", classLoader);
            XposedBridge.hookAllMethods(clsFindClass219, "onCreate", new PhotoDetailLife(true));
            XposedBridge.hookAllMethods(clsFindClass219, "onDestroy", new PhotoDetailLife(DEBUG));
            XposedBridge.hookAllMethods(Bitmap.class, "compress", new CleanPhotoDetailCompress());
            MDbg("MadnessXEngine: hooked comment save_photo permission gate");
        } catch (Throwable th73) {
            TraceLoad.error("MadnessXEngine:1704", th73);
            MDbg("MadnessXEngine: no comment save_photo gate (" + th73 + ")");
        }
        tryHookCommunityTabs(classLoader);
        try {
            clsFindClass7 = XposedHelpers.findClass("com.ss.android.ugc.aweme.im.chatroom.common.titlebar.BaseSingleChatTitleBarCenterAssem", classLoader);
            declaredMethods4 = XposedHelpers.findClass("X.0TGf", classLoader).getDeclaredMethods();
            length4 = declaredMethods4.length;
            i20 = 0;
            while (true) {
                if (i20 < length4) {
                    Method method17 = declaredMethods4[i20];
                    parameterTypes2 = method17.getParameterTypes();
                    if (parameterTypes2.length != 3 && parameterTypes2[1] == Context.class && parameterTypes2[2] == Integer.TYPE) {
                        returnType = method17.getReturnType();
                        break;
                    }
                    i20++;
                }
                returnType = null;
                break;
            }
            if (returnType == null) {
                iHookFP = 0;
            } else {
                iHookFP = hookFP(clsFindClass7, new ActiveTitleBind(), Void.TYPE, 2, returnType, Boolean.TYPE);
            }
            StringBuilder sbAppend2 = new StringBuilder().append("title activity bind hooks=").append(iHookFP).append(" model=");
            if (returnType == null) {
                name2 = "null";
            } else {
                name2 = returnType.getName();
            }
            TLog(sbAppend2.append(name2).toString());
            XposedBridge.hookAllMethods(TextSwitcher.class, "setText", new NativeTitleText());
            XposedBridge.hookAllMethods(TextSwitcher.class, "setCurrentText", new NativeTitleText());
            TLog("hooked BaseSingleChatTitleBarCenterAssem.qt");
        } catch (Throwable th74) {
            TraceLoad.error("MadnessXEngine:1726", th74);
            TLog("title-status hook error=" + th74.getClass().getSimpleName());
        }
        try {
            strArr7 = new String[]{"getSimCountryIso", "getSimCountryIsoForPhone", "getNetworkCountryIso", "getNetworkCountryIsoForPhone", "getSimOperator", "getSimOperatorNumeric", "getSimOperatorNumericForPhone", "getNetworkOperator", "getNetworkOperatorNumeric", "getNetworkOperatorForPhone", "getIccOperatorNumeric", "getSimOperatorName", "getSimOperatorNameForPhone", "getNetworkOperatorName", "getNetworkOperatorNameForPhone", "getSimCarrierIdName", "getSimSpecificCarrierIdName"};
            while (i17 < 17) {
                String str9 = strArr7[i17];
                XposedBridge.hookAllMethods(TelephonyManager.class, str9, new TeleSpoof(regionKey(str9), regionDefault(str9)));
            }
            XposedBridge.hookAllMethods(TelephonyManager.class, "getSimState", new SimStateSpoof());
            clsFindClass5 = XposedHelpers.findClass("android.telephony.ServiceState", classLoader);
            strArr8 = new String[]{"getOperatorNumeric", "getOperatorAlphaLong", "getOperatorAlphaShort"};
            while (i18 < 3) {
                XposedBridge.hookAllMethods(clsFindClass5, strArr8[i18], new ServiceStateRegion());
            }
            hookSubscriptionRegion(classLoader);
            hookSystemRegion();
            hookCarrierRegion(classLoader);
            MDbg("MadnessXEngine: hooked TelephonyManager + ServiceState + SimState (region spoof)");
        } catch (Throwable th75) {
            TraceLoad.error("MadnessXEngine:1781", th75);
            MDbg("MadnessXEngine: no TelephonyManager (" + th75 + ")");
        }
        try {
            Class clsFindClass2110 = XposedHelpers.findClass("com.ss.android.ugc.aweme.AccountUserService", classLoader);
            XposedBridge.hookAllMethods(clsFindClass2110, "getCurrentUserID", new CaptureUid(classLoader));
            XposedBridge.hookAllMethods(clsFindClass2110, "getCurUserId", new CaptureUid(classLoader));
            MDbg("MadnessXEngine: hooked AccountUserService.getCurrentUserID");
        } catch (Throwable th76) {
            TraceLoad.error("MadnessXEngine:1794", th76);
            MDbg("MadnessXEngine: no AccountUserService (" + th76 + ")");
        }
        try {
            Class clsFindClass2111 = XposedHelpers.findClass("com.bytedance.retrofit2.SsHttpCall", classLoader);
            XposedBridge.hookAllMethods(clsFindClass2111, "execute", new NetBlock(DEBUG));
            XposedBridge.hookAllMethods(clsFindClass2111, "enqueue", new NetBlock(true));
            MDbg("MadnessXEngine: hooked SsHttpCall for view-report blocking");
        } catch (Throwable th77) {
            TraceLoad.error("MadnessXEngine:1822", th77);
            MDbg("MadnessXEngine: no SsHttpCall (" + th77 + ")");
        }
        try {
            XposedBridge.hookAllConstructors(XposedHelpers.findClass("com.bytedance.im.core.proto.SendMessageResponseBody", classLoader), new SendRespLog());
            SLog("hooked SendMessageResponseBody (send verdict log)");
        } catch (Throwable th78) {
            TraceLoad.error("MadnessXEngine:1828", th78);
            SLog("no SendMessageResponseBody (" + th78 + ")");
        }
        try {
            clsFindClass4 = XposedHelpers.findClass("com.ss.android.ugc.aweme.framework.services.ServiceManager", classLoader);
            ghostServiceGrab = new GhostServiceGrab(classLoader);
            strArr6 = new String[]{"getService", "bind"};
            while (i16 < 2) {
                XposedBridge.hookAllMethods(clsFindClass4, strArr6[i16], ghostServiceGrab);
            }
            MDbg("MadnessXEngine: hooked ServiceManager for ghost-online");
        } catch (Throwable th79) {
            TraceLoad.error("MadnessXEngine:1846", th79);
            MDbg("MadnessXEngine: no ServiceManager for ghost (" + th79 + ")");
        }
        try {
            Class clsFindClass2112 = XposedHelpers.findClass("com.ss.android.ugc.aweme.im.typingindicator.timer.TypingStatusSenderTimer", classLoader);
            TypingBlock typingBlock3 = new TypingBlock();
            declaredMethods3 = clsFindClass2112.getDeclaredMethods();
            length3 = declaredMethods3.length;
            int i46 = 0;
            while (i15 < length3) {
                method2 = declaredMethods3[i15];
                if (Modifier.isStatic(method2.getModifiers()) && method2.getReturnType() == Void.TYPE) {
                    try {
                        XposedBridge.hookMethod(method2, typingBlock3);
                        i46++;
                    } catch (Throwable th80) {
                        TraceLoad.error("MadnessXEngine:1855", th80);
                    }
                }
            }
            MDbg("MadnessXEngine: hooked TypingStatusSenderTimer (" + i46 + " methods)");
        } catch (Throwable th81) {
            TraceLoad.error("MadnessXEngine:1858", th81);
            MDbg("MadnessXEngine: no TypingStatusSenderTimer (" + th81 + ")");
        }
        try {
            Class clsFindClass2113 = XposedHelpers.findClass("X.06o7", classLoader);
            StreakGrab streakGrab3 = new StreakGrab();
            XposedHelpers.findAndHookMethod(clsFindClass2113, "LJFF", new Object[]{List.class, streakGrab3});
            XposedHelpers.findAndHookMethod(clsFindClass2113, "LJIIIZ", new Object[]{"com.ss.android.ugc.aweme.im.streak.api.StreakData", String.class, streakGrab3});
            SLog("hooked StreakDataManager X.0OCt (streak capture)");
        } catch (Throwable th82) {
            TraceLoad.error("MadnessXEngine:1871", th82);
            SLog("no StreakDataManager X.0OCt (" + th82 + ")");
        }
        try {
            XposedHelpers.callStaticMethod(XposedHelpers.findClass("mod.MadnessTikTok", classLoader), "mxBind", new Object[]{MadnessXEngine.class});
            SLog("mxBind -> UI ok");
        } catch (Throwable th83) {
            TraceLoad.error("MadnessXEngine:1875", th83);
            SLog("mxBind fail (" + th83 + ")");
        }
        schedulerBootstrap();
        try {
            Class clsFindClass2114 = XposedHelpers.findClass("X.0RYK", classLoader);
            XposedBridge.hookAllConstructors(clsFindClass2114, new HandlerGrab());
            XposedHelpers.findAndHookMethod(clsFindClass2114, "LJIJJLI", new Object[]{"X.0RoP", Boolean.TYPE, "X.06WB", new SendLog()});
            try {
                XposedHelpers.findAndHookMethod(clsFindClass2114, "LJIJJLI", new Object[]{"X.0RoP", Boolean.TYPE, "X.06WB", new MadCryptSend()});
            } catch (Throwable th84) {
                TraceLoad.error("MadnessXEngine:1893", th84);
                MDbg("MadCrypt: no send hook (" + th84 + ")");
            }
            SLog("hooked SendMsgManager X.0foC.LJJJI (send log + mgr grab)");
        } catch (Throwable th85) {
            TraceLoad.error("MadnessXEngine:1895", th85);
            SLog("no SendMsgManager X.0foC (" + th85 + ")");
        }
        try {
            XposedBridge.hookAllMethods(XposedHelpers.findClass("com.ss.android.ugc.aweme.im.message.content.TextContent", classLoader), "getText", new MadCryptGetText());
            MDbg("MadCrypt: hooked TextContent.getText");
        } catch (Throwable th86) {
            TraceLoad.error("MadnessXEngine:1901", th86);
            MDbg("MadCrypt: no TextContent.getText (" + th86 + ")");
        }
        try {
            NotifDecrypt notifDecrypt3 = new NotifDecrypt();
            XposedBridge.hookAllMethods(NotificationManager.class, "notify", notifDecrypt3);
            XposedBridge.hookAllMethods(NotificationManager.class, "notifyAsUser", notifDecrypt3);
            XposedBridge.hookAllMethods(Service.class, "startForeground", notifDecrypt3);
            MDbg("MadCrypt: hooked NotificationManager.notify (push decrypt)");
        } catch (Throwable th87) {
            TraceLoad.error("MadnessXEngine:1909", th87);
            MDbg("MadCrypt: no notify hook (" + th87 + ")");
        }
        try {
            XposedBridge.hookAllMethods(XposedHelpers.findClass("X.0Rop", classLoader), "build", new MadCryptBuild());
            MDbg("MadCrypt: hooked MessageBuilder.build");
        } catch (Throwable th88) {
            TraceLoad.error("MadnessXEngine:1914", th88);
            MDbg("MadCrypt: no MessageBuilder.build (" + th88 + ")");
        }
        try {
            XposedBridge.hookAllConstructors(XposedHelpers.findClass("com.ss.android.ugc.aweme.im.message.content.TextContent", classLoader), new MadCryptComposeCtor());
            MDbg("MadCrypt: hooked TextContent ctor (compose)");
        } catch (Throwable th89) {
            TraceLoad.error("MadnessXEngine:1921", th89);
            MDbg("MadCrypt: no TextContent ctor (" + th89 + ")");
        }
        try {
            XposedBridge.hookAllConstructors(XposedHelpers.findClass("com.bytedance.im.core.proto.SendMessageRequestBody", classLoader), new ReqLog());
            SLog("hooked SendMessageRequestBody (wire send log)");
        } catch (Throwable th90) {
            TraceLoad.error("MadnessXEngine:1935", th90);
            SLog("no SendMessageRequestBody (" + th90 + ")");
        }
        try {
            XposedBridge.hookAllConstructors(XposedHelpers.findClass("com.bytedance.im.core.proto.SendMessageP2PRequestBody", classLoader), new ReqLog());
            SLog("hooked SendMessageP2PRequestBody (wire send log)");
        } catch (Throwable th91) {
            TraceLoad.error("MadnessXEngine:1941", th91);
            SLog("no SendMessageP2PRequestBody (" + th91 + ")");
        }
        try {
            XposedBridge.hookAllConstructors(XposedHelpers.findClass("X.0Rio", classLoader), new ConvStoreGrab());
            SLog("hooked conv store X.0g1Q");
        } catch (Throwable th92) {
            TraceLoad.error("MadnessXEngine:1946", th92);
            SLog("no conv store X.0g1Q (" + th92 + ")");
        }
        try {
            clsFindClass3 = XposedHelpers.findClass("com.ss.android.ugc.aweme.im.contacts.api.model.IMUser", classLoader);
            userGrab = new UserGrab();
            strArr5 = new String[]{"getDisplayName", "getNickName", "getUid", "getSecUid", "getFollowStatus", "isMAF"};
            i14 = 0;
            while (i13 < 6) {
                XposedHelpers.findAndHookMethod(clsFindClass3, strArr5[i13], new Object[]{userGrab});
                i14++;
            }
            XposedBridge.hookAllConstructors(clsFindClass3, userGrab);
            SLog("hooked IMUser (user cache) getters=" + i14);
        } catch (Throwable th93) {
            TraceLoad.error("MadnessXEngine:1960", th93);
            SLog("no IMUser (" + th93 + ")");
        }
        try {
            Class<?> clsFindClass2115 = XposedHelpers.findClass("com.ss.android.ugc.aweme.im.sharepanel.impl.relations.data.manager.MAFListManager", classLoader);
            MAF_CLASS = clsFindClass2115;
            XposedBridge.hookAllMethods(clsFindClass2115, "LIZ", new MafAdd());
            MDbg("MadnessXEngine: hooked MAFListManager.LIZ (mutual friends)");
        } catch (Throwable th94) {
            TraceLoad.error("MadnessXEngine:1969", th94);
            MDbg("MadnessXEngine: no MAFListManager (" + th94 + ")");
        }
        try {
            XposedHelpers.findAndHookMethod("com.ss.android.ugc.aweme.service.CaptionKevaServiceImpl", classLoader, "LJJJJLI", new Object[]{"com.ss.android.ugc.aweme.setting.serverpush.model.PushSettings", new XlateGate()});
            MDbg("MadnessXEngine: hooked CaptionKevaServiceImpl.LJJJJLI (force native comment auto-translate)");
        } catch (Throwable th95) {
            TraceLoad.error("MadnessXEngine:1982", th95);
            MDbg("MadnessXEngine: no caption keva (" + th95 + ")");
        }
        try {
            XposedHelpers.findAndHookMethod("com.ss.android.ugc.aweme.translation.service.TranslationKevaServiceImpl", classLoader, "LIZIZ", new Object[]{new XlateActive()});
            MDbg("MadnessXEngine: hooked TranslationKevaServiceImpl.LIZIZ (force one-click-translation active)");
        } catch (Throwable th96) {
            TraceLoad.error("MadnessXEngine:1989", th96);
            MDbg("MadnessXEngine: no translation keva (" + th96 + ")");
        }
        try {
            XposedBridge.hookAllMethods(XposedHelpers.findClass("X.09UJ", classLoader), "LIZJ", new XlateActive());
            MDbg("MadnessXEngine: hooked X.09My.LIZJ (comment translation gate)");
        } catch (Throwable th97) {
            TraceLoad.error("MadnessXEngine:1996", th97);
            MDbg("MadnessXEngine: no X.09My.LIZJ (" + th97 + ")");
        }
        try {
            XposedBridge.hookAllMethods(XposedHelpers.findClass("X.1LoS", classLoader), "LIZLLL", new XlateActive());
            MDbg("MadnessXEngine: hooked X.1Kl9.LIZLLL (one-click translation getter)");
        } catch (Throwable th98) {
            TraceLoad.error("MadnessXEngine:2000", th98);
            MDbg("MadnessXEngine: no X.1Kl9.LIZLLL (" + th98 + ")");
        }
        strArr = new String[]{"X.0oS1", "X.0oRz", "X.0onP", "X.0H10"};
        while (i < 4) {
            str4 = strArr[i];
            clsFind2 = HookUtils.find(classLoader, str4);
            if (clsFind2 != null) {
                iHookTranslateComment = hookTranslateComment(clsFind2);
                if (iHookTranslateComment > 0) {
                    MDbg("MadnessXEngine: hooked native translate comment by signature " + str4 + " x" + iHookTranslateComment);
                }
                if (HookUtils.all(clsFind2, "setTranslateClickListener", new NativeTranslateListener()) > 0) {
                    MDbg("MadnessXEngine: hooked native translate listener " + str4);
                }
                if (HookUtils.all(clsFind2, "setTranslationState", new NativeTranslateState()) > 0) {
                    MDbg("MadnessXEngine: hooked native translate state " + str4);
                }
            }
        }
        try {
            XposedHelpers.findAndHookMethod("androidx.fragment.app.Fragment", classLoader, "onResume", new Object[]{new AnimFragment()});
        } catch (Throwable th99) {
            TraceLoad.error("MadnessXEngine:2020", th99);
            MDbg("MadnessXEngine: no androidx Fragment (" + th99 + ")");
        }
        try {
            XposedHelpers.findAndHookMethod(Dialog.class, "show", new Object[]{new AnimDialog()});
        } catch (Throwable th100) {
            TraceLoad.error("MadnessXEngine:2024", th100);
        }
        try {
            XposedHelpers.findAndHookMethod("androidx.fragment.app.Fragment", classLoader, "onResume", new Object[]{new CommentBlurRes()});
            XposedHelpers.findAndHookMethod("androidx.fragment.app.Fragment", classLoader, "onPause", new Object[]{new CommentBlurClear()});
            MDbg("MadnessXEngine: hooked comment-fragment blur");
        } catch (Throwable th101) {
            TraceLoad.error("MadnessXEngine:2068", th101);
            MDbg("MadnessXEngine: no comment-blur hook (" + th101 + ")");
        }
        strArr2 = new String[]{"com.ss.android.ugc.aweme.sidebar.SidebarPageFragment", "com.ss.android.ugc.aweme.sidebar.profile.ProfileSidebarPageFragment", "com.ss.android.ugc.profile.business.profile.menu.ProfilePageMenuFragment"};
        while (i2 < 3) {
            str3 = strArr2[i2];
            Class clsFindClass2116 = XposedHelpers.findClass(str3, classLoader);
            sidebarFragRes = new SidebarFragRes();
            while (i12 < r9) {
                name = method10.getName();
                if (name.equals("onResume") || name.equals("onViewCreated") || name.equals("onNodeShow") || name.equals("onStart")) {
                    XposedBridge.hookMethod(method10, sidebarFragRes);
                }
            }
            MDbg("MadnessXEngine: hooked drawer fragment " + str3);
        }
        try {
            NoShrink noShrink3 = new NoShrink();
            XposedHelpers.findAndHookMethod(View.class, "setScaleX", new Object[]{Float.TYPE, noShrink3});
            XposedHelpers.findAndHookMethod(View.class, "setScaleY", new Object[]{Float.TYPE, noShrink3});
            MDbg("MadnessXEngine: hooked View.setScale (no comment shrink)");
        } catch (Throwable th102) {
            TraceLoad.error("MadnessXEngine:2102", th102);
            MDbg("MadnessXEngine: no no-shrink hook (" + th102 + ")");
        }
        strArr3 = new String[]{"X.0TWX", "X.0TWW"};
        while (i3 < 2) {
            str2 = strArr3[i3];
            Class clsFindClass315 = XposedHelpers.findClass(str2, classLoader);
            XposedBridge.hookAllMethods(clsFindClass315, "LIZIZ", new NativeReadFactory());
            XposedBridge.hookAllMethods(clsFindClass315, "LIZIZ", new ReadSlotEverywhere(classLoader));
            RLog("hooked read factory " + str2 + ".LIZIZ (+force slot)");
        }
        try {
            XposedBridge.hookAllMethods(XposedHelpers.findClass("com.ss.android.ugc.aweme.im.sdk.chat.data.model.MessageStatusDataKt", classLoader), "findMaxLessOrEqualsThan", new ReadWatermark());
            RLog("hooked MessageStatusDataKt.findMaxLessOrEqualsThan (read watermark)");
        } catch (Throwable th103) {
            TraceLoad.error("MadnessXEngine:2131", th103);
            RLog("read watermark MISSING: " + th103);
        }
        try {
            XposedBridge.hookAllMethods(XposedHelpers.findClass("com.ss.android.ugc.aweme.im.sdk.chat.data.model.MessageStatusDataKt", classLoader), "binarySearchReadMessage", new ReadStoreCapture());
            RLog("hooked MessageStatusDataKt.binarySearchReadMessage (read store capture)");
        } catch (Throwable th104) {
            TraceLoad.error("MadnessXEngine:2138", th104);
            RLog("read store capture MISSING: " + th104);
        }
        try {
            Class clsFindClass316 = XposedHelpers.findClass("com.ss.android.ugc.aweme.im.chatlist.impl.ui.viewholder.chatlistvo.ChatListSingleChatVH", classLoader);
            i10 = 0;
            Class clsFindClass317 = XposedHelpers.findClass("X.0T6e", classLoader);
            declaredMethods2 = clsFindClass316.getDeclaredMethods();
            length2 = declaredMethods2.length;
            while (i11 < length2) {
                method = declaredMethods2[i11];
                Class<?>[] parameterTypes8 = method.getParameterTypes();
                if (method.getReturnType() != Void.TYPE && parameterTypes8.length == 2 && parameterTypes8[1] == Integer.TYPE && clsFindClass317.isAssignableFrom(parameterTypes8[0])) {
                    method.setAccessible(true);
                    XposedBridge.hookMethod(method, new InboxReadTime(classLoader));
                    i10++;
                    TLog("hooked native inbox binder " + method.getName() + "(" + parameterTypes8[0].getName() + ",int)");
                }
            }
            if (i10 == 0) {
                TLog("native inbox binder signature MISSING");
            }
        } catch (Throwable th105) {
            TraceLoad.error("MadnessXEngine:2158", th105);
            TLog("read-time hook error=" + th105.getClass().getSimpleName());
        }
        try {
            Class clsFindClass318 = XposedHelpers.findClass("X.0T88", classLoader);
            XposedBridge.hookAllMethods(clsFindClass318, "LIZ", new InboxSeenScope(classLoader));
            XposedBridge.hookAllMethods(clsFindClass318, "LJII", new InboxActivityScope());
            XposedBridge.hookAllMethods(clsFindClass318, "LJII", new InboxSeenText());
            RLog("hooked inbox seen scope .LIZ/.LJII (inbox seen time)");
            XposedBridge.hookAllConstructors(XposedHelpers.findClass("X.04rU", classLoader), new ActivityLine());
            RLog("hooked activity-line ctor (inbox activity line)");
        } catch (Throwable th106) {
            TraceLoad.error("MadnessXEngine:2169", th106);
            RLog("inbox seen hook MISSING: " + th106);
        }
        try {
            XposedBridge.hookAllMethods(XposedHelpers.findClass("com.bytedance.router.SmartRoute", classLoader), "open", new DirectRoute());
            RLog("hooked SmartRoute.open (direct links)");
        } catch (Throwable th107) {
            TraceLoad.error("MadnessXEngine:2210", th107);
            RLog("SmartRoute hook MISSING: " + th107);
        }
        try {
            Class clsFindClass319 = XposedHelpers.findClass("X.0rmC", classLoader);
            sparkThirdOpen = new SparkThirdOpen();
            clsFindClass2 = XposedHelpers.findClass("com.bytedance.hybrid.spark.third.router.SparkThirdContext", classLoader);
            i7 = 0;
            while (i8 < r9) {
                while (i9 < r13) {
                    if (cls == clsFindClass2) {
                        XposedBridge.hookMethod(method11, sparkThirdOpen);
                        i7++;
                        break;
                        break;
                    }
                }
            }
            RLog("hooked spark third-party link opener x" + i7);
        } catch (Throwable th108) {
            TraceLoad.error("MadnessXEngine:2223", th108);
            RLog("spark opener hook MISSING: " + th108);
        }
        try {
            RLog("hooked BioProfileLinkComponent (Context,String) openers x" + hookFP(XposedHelpers.findClass("com.ss.android.ugc.profile.business.profile.BioProfileLinkComponent", classLoader), new BioLinkOpen(), Void.TYPE, 2, Context.class, String.class));
        } catch (Throwable th109) {
            TraceLoad.error("MadnessXEngine:2231", th109);
            RLog("bio link hook MISSING: " + th109);
        }
        try {
            XposedBridge.hookAllMethods(XposedHelpers.findClass("com.ss.android.ugc.aweme.im.sdk.chat.messagelist.skeleton.cell.IMSkeletonLayoutPowerCell", classLoader), "onBindItemView", new InChatStamp(classLoader));
            MDbg("MadnessXEngine: hooked IMSkeletonLayoutPowerCell.onBindItemView (in-chat stamp)");
        } catch (Throwable th110) {
            TraceLoad.error("MadnessXEngine:2240", th110);
            MDbg("MadnessXEngine: no chat-cell hook (" + th110 + ")");
        }
        try {
            loadDeleted();
            clsFindMsgClass = findMsgClass(classLoader);
            strArr4 = new String[]{"X.0RiW", "X.0RYK"};
            i6 = 0;
            while (i5 < 2) {
                str = strArr4[i5];
                clsFindClass = XposedHelpers.findClass(str, classLoader);
                iAll = HookUtils.all(clsFindClass, "LLJJIJI", new RecallCapture());
                if (iAll == 0) {
                    iAll = hookFP(clsFindClass, new RecallCapture(), Void.TYPE, 3, clsFindMsgClass, String.class);
                }
                if (iAll > 0) {
                    i6++;
                    MDbg("MadnessXEngine: recall capture hooked " + iAll + " on " + str);
                }
            }
            try {
                Class clsFindClass3110 = XposedHelpers.findClass("X.0RoP", classLoader);
                XposedBridge.hookAllMethods(clsFindClass3110, "isRecalled", new RecallHide());
                XposedBridge.hookAllMethods(clsFindClass3110, "getContent", new RecallContent());
                XposedBridge.hookAllMethods(clsFindClass3110, "getContentPB", new RecallContentPB());
            } catch (Throwable th111) {
                TraceLoad.error("MadnessXEngine:2266", th111);
            }
            XposedBridge.hookAllMethods(XposedHelpers.findClass("com.ss.android.ugc.aweme.im.sdk.chat.ui.slots.AvatarReusedSkeletonUIContent", classLoader), "Xp", new RecallCellStyle());
            MDbg("MadnessXEngine: recall/deleted-message hooks armed (capture on " + i6 + " classes)");
        } catch (Throwable th112) {
            TraceLoad.error("MadnessXEngine:2271", th112);
            MDbg("MadnessXEngine: no recall hooks (" + th112 + ")");
        }
        try {
            XposedHelpers.findAndHookMethod(Activity.class, "onCreate", new Object[]{Bundle.class, new LazyArmCreate()});
            XposedHelpers.findAndHookMethod(Activity.class, "onResume", new Object[]{new CredLazy()});
            MLog("MadnessXEngine: armed Google web-login switch");
        } catch (Throwable th113) {
            TraceLoad.error("MadnessXEngine:2279", th113);
            MLog("MadnessXEngine: no Activity hooks for google-web (" + th113 + ")");
        }
        try {
            clsFind = HookUtils.find(classLoader, "X.0TGf");
            if (clsFind != null) {
                XposedBridge.hookAllMethods(clsFind, "LIZ", new ActiveFormatterCapture(classLoader));
                TLog("hooked X.0TGf.LIZ");
            }
            MDbg("MadnessXEngine: native active-status formatter capture X.0TGf.LIZ");
            if (clsFind != null) {
                RepostPeek.cl = classLoader;
                Class<?> clsFind5 = HookUtils.find(classLoader, "X.0TGh");
                declaredMethods = clsFind.getDeclaredMethods();
                length = declaredMethods.length;
                int i47 = 0;
                while (i4 < length) {
                    Method method18 = declaredMethods[i4];
                    parameterTypes = method18.getParameterTypes();
                    if (parameterTypes.length == 0 && clsFind5 != null) {
                        if (RepostPeek.carries(parameterTypes[0], clsFind5) && !"LIZ".equals(method18.getName())) {
                            XposedBridge.hookMethod(method18, new HiddenStatusPatch());
                            i47++;
                        }
                    }
                }
                TLog("hidden-status patch on " + i47 + " extra formatter entry points");
            }
        } catch (Throwable th114) {
            TraceLoad.error("MadnessXEngine:2318", th114);
            MDbg("MadnessXEngine: no native active-status formatter (" + th114 + ")");
        }
    }
}
