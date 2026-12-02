package com.anilili;

import android.app.ActivityManager;
import android.app.Application;
import android.app.ApplicationStartInfo;
import android.content.Context;
import android.net.ConnectivityManager;
import android.os.Build;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.PowerManager;
import android.os.Process;
import android.os.StatFs;
import android.os.SystemClock;
import androidx.lifecycle.C6184G;
import com.anilili.MiruroApp;
import java.io.File;
import java.lang.Thread;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.function.Consumer;
import p008B.AbstractC0203L;
import p028D1.RunnableC0550v;
import p031D4.C0598L;
import p031D4.C0624m;
import p039E4.AbstractC0832e0;
import p039E4.C0812O;
import p041E6.C0900B;
import p041E6.C0911j;
import p041E6.C0913l;
import p041E6.C0914m;
import p050F6.AbstractC1125G;
import p050F6.AbstractC1145n;
import p066H4.C1447I;
import p068H7.C1497g;
import p073I3.C1757c;
import p082J4.AbstractC1913g;
import p082J4.AbstractC1922p;
import p082J4.AbstractC1925s;
import p082J4.C1907a;
import p082J4.C1912f;
import p091K4.AbstractC2235R4;
import p100L4.AbstractC2810G;
import p100L4.C2792A;
import p100L4.C2880c2;
import p109M4.AbstractC3046i;
import p109M4.C3051k0;
import p109M4.C3057n0;
import p109M4.C3059o0;
import p109M4.C3071u0;
import p109M4.C3072v;
import p109M4.C3073v0;
import p109M4.C3075w0;
import p129P.AbstractC3487a;
import p136P7.C3565A;
import p150R4.C3829T;
import p152R6.AbstractC4000l;
import p166T3.C4503d;
import p174U3.AbstractC4759u;
import p174U3.C4757s;
import p176U5.AbstractC4802a;
import p186V6.InterfaceC5040a;
import p188W.AbstractC5147m;
import p193W4.C5371l2;
import p195W6.AbstractC5444k;
import p195W6.C5457x;
import p266e7.AbstractC7049p;
import p281g4.C7494k;
import p281g4.InterfaceC7488e;
import p293h7.AbstractC7635F;
import p293h7.AbstractC7655P;
import p304j$.util.function.Consumer$CC;
import p310j4.C8931a;
import p320k5.C9117N5;
import p320k5.C9366o0;
import p320k5.C9379p4;
import p333m0.AbstractC10102f;
import p340m7.C10207e;
import p363p4.C10613a;
import p380r4.C10775b;
import p404u4.C11308a;
import p412v4.C11542h;
import p420w4.C11808h0;
import p420w4.C11810i0;
import p420w4.C11812j0;
import p420w4.C11814k0;
import p420w4.C11816l0;
import p437y4.C12144J1;
import p437y4.C12251v1;
import p442z0.AbstractC12295c;
import p446z4.C12414J;
import p446z4.C12438e;
import p446z4.C12447k;
import p446z4.C12460x;

/* loaded from: classes.dex */
public final class MiruroApp extends Application implements InterfaceC7488e {

    /* renamed from: n */
    public static final /* synthetic */ int f26538n = 0;

    /* renamed from: m */
    public final C10207e f26539m = AbstractC7635F.m13221b(AbstractC4759u.m7874R(AbstractC7635F.m13223d(), AbstractC7655P.f31476b));

    /* renamed from: a */
    public final String m11538a() {
        List<ActivityManager.RunningAppProcessInfo> runningAppProcesses;
        Object obj;
        String processName;
        if (Build.VERSION.SDK_INT >= 28) {
            processName = Application.getProcessName();
            return processName;
        }
        int myPid = Process.myPid();
        Object systemService = getSystemService("activity");
        ActivityManager activityManager = systemService instanceof ActivityManager ? (ActivityManager) systemService : null;
        if (activityManager != null && (runningAppProcesses = activityManager.getRunningAppProcesses()) != null) {
            Iterator<T> it = runningAppProcesses.iterator();
            while (true) {
                if (!it.hasNext()) {
                    obj = null;
                    break;
                }
                obj = it.next();
                if (((ActivityManager.RunningAppProcessInfo) obj).pid == myPid) {
                    break;
                }
            }
            ActivityManager.RunningAppProcessInfo runningAppProcessInfo = (ActivityManager.RunningAppProcessInfo) obj;
            if (runningAppProcessInfo != null) {
                return runningAppProcessInfo.processName;
            }
        }
        return null;
    }

    /* renamed from: b */
    public final C7494k m11539b() {
        C1497g c1497g = new C1497g(this);
        c1497g.f5258f = AbstractC12295c.m19507B(new C3829T(9));
        final int i8 = 0;
        c1497g.f5256d = AbstractC12295c.m19507B(new InterfaceC5040a(this) { // from class: w4.f0

            /* renamed from: n */
            public final /* synthetic */ MiruroApp f50034n;

            {
                this.f50034n = this;
            }

            @Override // p186V6.InterfaceC5040a
            /* renamed from: a */
            public final Object mo15a() {
                Object m7903z;
                MiruroApp miruroApp = this.f50034n;
                switch (i8) {
                    case 0:
                        int i9 = MiruroApp.f26538n;
                        C10613a c10613a = new C10613a(miruroApp);
                        double d8 = AbstractC10102f.f43275g ? 0.12d : 0.25d;
                        if (0.0d > d8 || d8 > 1.0d) {
                            throw new IllegalArgumentException("size must be in the range [0.0, 1.0].");
                        }
                        c10613a.f45282b = d8;
                        return c10613a.m17133a();
                    default:
                        int i10 = MiruroApp.f26538n;
                        C8931a c8931a = new C8931a();
                        File cacheDir = miruroApp.getCacheDir();
                        AbstractC5444k.m9027g(cacheDir, "getCacheDir(...)");
                        File m7149z0 = AbstractC4000l.m7149z0(cacheDir, "images");
                        String str = C3565A.f12929n;
                        c8931a.f37423a = C2792A.m5112r(m7149z0);
                        long j8 = AbstractC10102f.f43275g ? 134217728L : 268435456L;
                        try {
                            m7903z = Long.valueOf(new StatFs(miruroApp.getCacheDir().getAbsolutePath()).getAvailableBytes());
                        } catch (Throwable th) {
                            m7903z = AbstractC4759u.m7903z(th);
                        }
                        if (m7903z instanceof C0913l) {
                            m7903z = null;
                        }
                        Long l8 = (Long) m7903z;
                        if (l8 != null) {
                            j8 = AbstractC3487a.m6303G(l8.longValue() / 20, 33554432L, j8);
                        }
                        if (j8 <= 0) {
                            throw new IllegalArgumentException("size must be > 0.");
                        }
                        c8931a.f37425c = 0.0d;
                        c8931a.f37428f = j8;
                        return c8931a.m14890a();
                }
            }
        });
        final int i9 = 1;
        c1497g.f5257e = AbstractC12295c.m19507B(new InterfaceC5040a(this) { // from class: w4.f0

            /* renamed from: n */
            public final /* synthetic */ MiruroApp f50034n;

            {
                this.f50034n = this;
            }

            @Override // p186V6.InterfaceC5040a
            /* renamed from: a */
            public final Object mo15a() {
                Object m7903z;
                MiruroApp miruroApp = this.f50034n;
                switch (i9) {
                    case 0:
                        int i92 = MiruroApp.f26538n;
                        C10613a c10613a = new C10613a(miruroApp);
                        double d8 = AbstractC10102f.f43275g ? 0.12d : 0.25d;
                        if (0.0d > d8 || d8 > 1.0d) {
                            throw new IllegalArgumentException("size must be in the range [0.0, 1.0].");
                        }
                        c10613a.f45282b = d8;
                        return c10613a.m17133a();
                    default:
                        int i10 = MiruroApp.f26538n;
                        C8931a c8931a = new C8931a();
                        File cacheDir = miruroApp.getCacheDir();
                        AbstractC5444k.m9027g(cacheDir, "getCacheDir(...)");
                        File m7149z0 = AbstractC4000l.m7149z0(cacheDir, "images");
                        String str = C3565A.f12929n;
                        c8931a.f37423a = C2792A.m5112r(m7149z0);
                        long j8 = AbstractC10102f.f43275g ? 134217728L : 268435456L;
                        try {
                            m7903z = Long.valueOf(new StatFs(miruroApp.getCacheDir().getAbsolutePath()).getAvailableBytes());
                        } catch (Throwable th) {
                            m7903z = AbstractC4759u.m7903z(th);
                        }
                        if (m7903z instanceof C0913l) {
                            m7903z = null;
                        }
                        Long l8 = (Long) m7903z;
                        if (l8 != null) {
                            j8 = AbstractC3487a.m6303G(l8.longValue() / 20, 33554432L, j8);
                        }
                        if (j8 <= 0) {
                            throw new IllegalArgumentException("size must be > 0.");
                        }
                        c8931a.f37425c = 0.0d;
                        c8931a.f37428f = j8;
                        return c8931a.m14890a();
                }
            }
        });
        C11308a c11308a = new C11308a(150);
        C10775b c10775b = (C10775b) c1497g.f5255c;
        c1497g.f5255c = new C10775b(c10775b.f45854a, c10775b.f45855b, c10775b.f45856c, c10775b.f45857d, c11308a, c10775b.f45859f, c10775b.f45860g, c10775b.f45861h, c10775b.f45862i, c10775b.f45863j, c10775b.f45864k, c10775b.f45865l, c10775b.f45866m, c10775b.f45867n, c10775b.f45868o);
        C11542h c11542h = (C11542h) c1497g.f5259g;
        c1497g.f5259g = new C11542h(c11542h.f49132a, c11542h.f49133b, false, c11542h.f49135d, c11542h.f49136e);
        return c1497g.m3219e();
    }

    @Override // android.app.Application
    public final void onCreate() {
        Context context;
        String str;
        List<ActivityManager.RunningAppProcessInfo> runningAppProcesses;
        Object obj;
        String str2;
        boolean z8;
        Object m7903z;
        final ActivityManager activityManager;
        Executor mainExecutor;
        Object m7903z2;
        String processName;
        super.onCreate();
        String processName2 = Build.VERSION.SDK_INT >= 28 ? Application.getProcessName() : m11538a();
        if (processName2 == null || processName2.length() == 0 || processName2.equals(getPackageName())) {
            final C3057n0 c3057n0 = C3057n0.f11008a;
            c3057n0.getClass();
            Context applicationContext = getApplicationContext();
            C3057n0.f11012e = applicationContext;
            AbstractC5444k.m9025e(applicationContext);
            if (Build.VERSION.SDK_INT >= 28) {
                processName = Application.getProcessName();
                context = applicationContext;
                str = processName;
            } else {
                Object systemService = applicationContext.getSystemService("activity");
                ActivityManager activityManager2 = systemService instanceof ActivityManager ? (ActivityManager) systemService : null;
                if (activityManager2 == null || (runningAppProcesses = activityManager2.getRunningAppProcesses()) == null) {
                    context = applicationContext;
                } else {
                    Iterator it = runningAppProcesses.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            context = applicationContext;
                            obj = null;
                            break;
                        }
                        obj = it.next();
                        context = applicationContext;
                        Iterator it2 = it;
                        if (((ActivityManager.RunningAppProcessInfo) obj).pid == Process.myPid()) {
                            break;
                        }
                        applicationContext = context;
                        it = it2;
                    }
                    ActivityManager.RunningAppProcessInfo runningAppProcessInfo = (ActivityManager.RunningAppProcessInfo) obj;
                    if (runningAppProcessInfo != null) {
                        str = runningAppProcessInfo.processName;
                    }
                }
                str = null;
            }
            if (str == null) {
                str = context.getPackageName();
                AbstractC5444k.m9027g(str, "getPackageName(...)");
            }
            C3057n0.f11014g = str;
            if (C3057n0.f11013f == null) {
                String str3 = C3057n0.f11014g;
                String packageName = context.getPackageName();
                AbstractC5444k.m9027g(packageName, "getPackageName(...)");
                String m12338J1 = AbstractC7049p.m12338J1(AbstractC7049p.m12363l1(str3, packageName), ':');
                if (AbstractC7049p.m12354c1(m12338J1)) {
                    m12338J1 = "main";
                }
                String m12327g = C3057n0.f11011d.m12327g(m12338J1, "_");
                File m5401d = C3057n0.m5401d(context);
                str2 = "AdultSourceStore.init complete in ";
                C3057n0.f11013f = new C3072v(m5401d, "events-".concat(m12327g));
            } else {
                str2 = "AdultSourceStore.init complete in ";
            }
            C3057n0.m5402f(c3057n0, "app", "process.start", AbstractC1125G.m2226e0(new C0911j("appVersion", "1.0.30"), new C0911j("versionCode", 85), new C0911j("buildType", "release"), new C0911j("buildSha", "unknown"), new C0911j("device", AbstractC5147m.m8428G(Build.MANUFACTURER, " ", Build.MODEL)), new C0911j("android", Build.VERSION.RELEASE), new C0911j("sdk", Integer.valueOf(Build.VERSION.SDK_INT))), 8);
            File file = AbstractC3046i.f10974a;
            final File file2 = new File(getFilesDir(), "last_crash.txt");
            AbstractC3046i.f10974a = file2;
            if (AbstractC3046i.f10975b.compareAndSet(false, true)) {
                final Thread.UncaughtExceptionHandler defaultUncaughtExceptionHandler = Thread.getDefaultUncaughtExceptionHandler();
                Thread.setDefaultUncaughtExceptionHandler(new Thread.UncaughtExceptionHandler() { // from class: M4.h
                    @Override // java.lang.Thread.UncaughtExceptionHandler
                    public final void uncaughtException(Thread thread, Throwable th) {
                        File file3 = file2;
                        File file4 = AbstractC3046i.f10974a;
                        try {
                            String str4 = "FATAL on thread " + thread.getName();
                            AbstractC5444k.m9025e(th);
                            AbstractC3046i.m5393a(file3, AbstractC3046i.m5395c(str4, th), true, null);
                            C3057n0 c3057n02 = C3057n0.f11008a;
                            String str5 = "FATAL on thread " + thread.getName();
                            AbstractC5444k.m9028h(str5, "message");
                            c3057n02.m5417p("FATAL", str5, th, true);
                        } catch (Throwable th2) {
                            AbstractC4759u.m7903z(th2);
                        }
                        Thread.UncaughtExceptionHandler uncaughtExceptionHandler = defaultUncaughtExceptionHandler;
                        if (uncaughtExceptionHandler != null) {
                            uncaughtExceptionHandler.uncaughtException(thread, th);
                        }
                    }
                });
            }
            c3057n0.m5415e("MiruroApp.onCreate start");
            if (C3057n0.f11015h) {
                z8 = true;
            } else {
                z8 = true;
                C3057n0.f11015h = true;
                registerActivityLifecycleCallbacks(new C3051k0(0));
            }
            if (!C3057n0.f11016i) {
                C3057n0.f11016i = z8;
                Thread thread = new Thread(new RunnableC0550v(6, new Handler(Looper.getMainLooper())));
                thread.setName("anilili-diagnostics-watchdog");
                thread.setDaemon(z8);
                thread.start();
                C3057n0.m5402f(c3057n0, "thread", "main.watchdog.started", null, 12);
            }
            if (Build.VERSION.SDK_INT >= 35) {
                try {
                    Object systemService2 = getSystemService("activity");
                    activityManager = systemService2 instanceof ActivityManager ? (ActivityManager) systemService2 : null;
                } catch (Throwable th) {
                    m7903z = AbstractC4759u.m7903z(th);
                }
                if (activityManager != null) {
                    final C5457x c5457x = new C5457x();
                    c5457x.f22113m = new Consumer() { // from class: M4.i0
                        @Override // java.util.function.Consumer
                        /* renamed from: accept */
                        public final void m14499q(Object obj2) {
                            String str4;
                            int startComponent;
                            ActivityManager activityManager3 = activityManager;
                            C5457x c5457x2 = c5457x;
                            ApplicationStartInfo applicationStartInfo = (ApplicationStartInfo) obj2;
                            AbstractC5444k.m9028h(applicationStartInfo, "info");
                            C3057n0 c3057n02 = C3057n0.this;
                            c3057n02.getClass();
                            Map startupTimestamps = applicationStartInfo.getStartupTimestamps();
                            AbstractC5444k.m9027g(startupTimestamps, "getStartupTimestamps(...)");
                            Long l8 = (Long) startupTimestamps.get(1);
                            Long l9 = (Long) startupTimestamps.get(4);
                            int reason = applicationStartInfo.getReason();
                            switch (reason) {
                                case 0:
                                    str4 = "ALARM";
                                    break;
                                case 1:
                                    str4 = "BACKUP";
                                    break;
                                case 2:
                                    str4 = "BOOT_COMPLETE";
                                    break;
                                case 3:
                                    str4 = "BROADCAST";
                                    break;
                                case 4:
                                    str4 = "CONTENT_PROVIDER";
                                    break;
                                case 5:
                                    str4 = "JOB";
                                    break;
                                case 6:
                                    str4 = "LAUNCHER";
                                    break;
                                case 7:
                                    str4 = "LAUNCHER_RECENTS";
                                    break;
                                case 8:
                                default:
                                    str4 = AbstractC0203L.m513n("OTHER(", reason, ")");
                                    break;
                                case 9:
                                    str4 = "PUSH";
                                    break;
                                case 10:
                                    str4 = "SERVICE";
                                    break;
                                case 11:
                                    str4 = "START_ACTIVITY";
                                    break;
                            }
                            C0911j c0911j = new C0911j("reason", str4);
                            int startType = applicationStartInfo.getStartType();
                            C0911j[] c0911jArr = {c0911j, new C0911j("startType", startType != 1 ? startType != 2 ? startType != 3 ? "UNSET" : "HOT" : "WARM" : "COLD"), new C0911j("startupState", Integer.valueOf(applicationStartInfo.getStartupState())), new C0911j("process", applicationStartInfo.getProcessName()), new C0911j("pid", Integer.valueOf(applicationStartInfo.getPid())), new C0911j("wasForceStopped", Boolean.valueOf(applicationStartInfo.wasForceStopped())), new C0911j("forkToFirstFrameMs", (l8 == null || l9 == null) ? "unknown" : Long.valueOf((l9.longValue() - l8.longValue()) / 1000000))};
                            LinkedHashMap linkedHashMap = new LinkedHashMap(AbstractC1125G.m2224c0(7));
                            AbstractC1125G.m2231j0(linkedHashMap, c0911jArr);
                            if (Build.VERSION.SDK_INT >= 36) {
                                startComponent = applicationStartInfo.getStartComponent();
                                linkedHashMap.put("startComponent", Integer.valueOf(startComponent));
                            }
                            C3057n0.m5402f(c3057n02, "startup", "application.start_info", linkedHashMap, 8);
                            try {
                                Object obj3 = c5457x2.f22113m;
                                if (obj3 != null) {
                                    activityManager3.removeApplicationStartInfoCompletionListener((Consumer) obj3);
                                } else {
                                    AbstractC5444k.m9032l("listener");
                                    throw null;
                                }
                            } catch (Throwable th2) {
                                AbstractC4759u.m7903z(th2);
                            }
                        }

                        public final /* synthetic */ Consumer andThen(Consumer consumer) {
                            return Consumer$CC.$default$andThen(this, consumer);
                        }
                    };
                    mainExecutor = getMainExecutor();
                    Object obj2 = c5457x.f22113m;
                    if (obj2 == null) {
                        AbstractC5444k.m9032l("listener");
                        throw null;
                    }
                    activityManager.addApplicationStartInfoCompletionListener(mainExecutor, (Consumer) obj2);
                    m7903z = C0900B.f3255a;
                    Throwable m1988a = C0914m.m1988a(m7903z);
                    if (m1988a != null) {
                        C3057n0.f11008a.m5419t("application start info unavailable", m1988a);
                    }
                }
            }
            C10207e c10207e = this.f26539m;
            AbstractC7635F.m13243x(c10207e, null, null, new C11808h0(this, null), 3);
            String m11538a = m11538a();
            if (m11538a == null) {
                m11538a = "unknown";
            }
            int myPid = Process.myPid();
            String name = Thread.currentThread().getName();
            String[] strArr = Build.SUPPORTED_ABIS;
            AbstractC5444k.m9027g(strArr, "SUPPORTED_ABIS");
            String m2281o0 = AbstractC1145n.m2281o0(strArr, null, null, 63);
            StringBuilder m8450u = AbstractC5147m.m8450u("MiruroApp process=", myPid, m11538a, " pid=", " thread=");
            m8450u.append(name);
            m8450u.append(" abis=");
            m8450u.append(m2281o0);
            c3057n0.m5415e(m8450u.toString());
            if (AbstractC5444k.m9023c(m11538a(), getPackageName() + ":diagnostics")) {
                c3057n0.m5415e("MiruroApp diagnostics process; skipping normal app init");
                return;
            }
            C3075w0 c3075w0 = C3075w0.f11065a;
            c3075w0.getClass();
            if (C3075w0.f11066b.compareAndSet(false, true)) {
                Context applicationContext2 = getApplicationContext();
                AbstractC5444k.m9027g(applicationContext2, "getApplicationContext(...)");
                int i8 = Build.VERSION.SDK_INT;
                Object obj3 = C0900B.f3255a;
                if (i8 >= 24) {
                    Object systemService3 = applicationContext2.getSystemService("connectivity");
                    ConnectivityManager connectivityManager = systemService3 instanceof ConnectivityManager ? (ConnectivityManager) systemService3 : null;
                    if (connectivityManager != null) {
                        try {
                            connectivityManager.registerDefaultNetworkCallback(new C3073v0(0, c3075w0));
                            m7903z2 = obj3;
                        } catch (Throwable th2) {
                            m7903z2 = AbstractC4759u.m7903z(th2);
                        }
                        Throwable m1988a2 = C0914m.m1988a(m7903z2);
                        if (m1988a2 != null) {
                            C3057n0.f11008a.m5419t("default network monitor unavailable", m1988a2);
                        }
                    }
                }
                Context applicationContext3 = getApplicationContext();
                AbstractC5444k.m9027g(applicationContext3, "getApplicationContext(...)");
                if (Build.VERSION.SDK_INT >= 29) {
                    Object systemService4 = applicationContext3.getSystemService("power");
                    PowerManager powerManager = systemService4 instanceof PowerManager ? (PowerManager) systemService4 : null;
                    if (powerManager != null) {
                        try {
                            powerManager.addThermalStatusListener(new C3071u0());
                        } catch (Throwable th3) {
                            obj3 = AbstractC4759u.m7903z(th3);
                        }
                        Throwable m1988a3 = C0914m.m1988a(obj3);
                        if (m1988a3 != null) {
                            C3057n0.f11008a.m5419t("thermal monitor unavailable", m1988a3);
                        }
                    }
                }
            }
            AtomicBoolean atomicBoolean = C3059o0.f11023a;
            if (C3059o0.f11023a.compareAndSet(false, true)) {
                C3059o0.f11029g = getApplicationContext();
                HandlerThread handlerThread = new HandlerThread("anilili-performance", 10);
                handlerThread.start();
                C3059o0.f11025c = new Handler(handlerThread.getLooper());
                registerActivityLifecycleCallbacks(new C3051k0(1));
            }
            AbstractC7635F.m13243x(c10207e, null, null, new C11810i0(this, null), 3);
            AbstractC7635F.m13243x(c10207e, null, null, new C11812j0(this, null), 3);
            long elapsedRealtime = SystemClock.elapsedRealtime();
            c3057n0.m5415e("Profiles.init start");
            try {
                C1447I c1447i = C1447I.f5064a;
                C1447I.m3144f(this);
                c3057n0.m5415e("Profiles.init complete in " + (SystemClock.elapsedRealtime() - elapsedRealtime) + "ms");
                long elapsedRealtime2 = SystemClock.elapsedRealtime();
                c3057n0.m5415e("CloudflareClearanceStore.init start");
                try {
                    AbstractC2235R4.m4391b(this, c10207e);
                    c3057n0.m5415e("CloudflareClearanceStore.init complete in " + (SystemClock.elapsedRealtime() - elapsedRealtime2) + "ms");
                    long elapsedRealtime3 = SystemClock.elapsedRealtime();
                    c3057n0.m5415e("AppGraph.init start");
                    try {
                        AbstractC10102f.m16061i0(this);
                        c3057n0.m5415e("AppGraph.init complete in " + (SystemClock.elapsedRealtime() - elapsedRealtime3) + "ms");
                        long elapsedRealtime4 = SystemClock.elapsedRealtime();
                        c3057n0.m5415e("MovieTvSourceStore.init start");
                        try {
                            C9117N5.f38291a.m15266e(this);
                            c3057n0.m5415e("MovieTvSourceStore.init complete in " + (SystemClock.elapsedRealtime() - elapsedRealtime4) + "ms");
                            long elapsedRealtime5 = SystemClock.elapsedRealtime();
                            c3057n0.m5415e("MangaSourceStore.init start");
                            try {
                                C5371l2.f21793a.m8866a(this);
                                c3057n0.m5415e("MangaSourceStore.init complete in " + (SystemClock.elapsedRealtime() - elapsedRealtime5) + "ms");
                                long elapsedRealtime6 = SystemClock.elapsedRealtime();
                                c3057n0.m5415e("LiveTvSourceStore.init start");
                                try {
                                    C9379p4.f39575a.m15604d(this);
                                    c3057n0.m5415e("LiveTvSourceStore.init complete in " + (SystemClock.elapsedRealtime() - elapsedRealtime6) + "ms");
                                    long elapsedRealtime7 = SystemClock.elapsedRealtime();
                                    c3057n0.m5415e("AdultSourceStore.init start");
                                    try {
                                        C9366o0.f39506a.m15588a(this);
                                        c3057n0.m5415e(str2 + (SystemClock.elapsedRealtime() - elapsedRealtime7) + "ms");
                                        long elapsedRealtime8 = SystemClock.elapsedRealtime();
                                        c3057n0.m5415e("LibraryStore.init start");
                                        try {
                                            C0812O c0812o = C0812O.f2913a;
                                            C0812O.m1856l(this);
                                            c3057n0.m5415e("LibraryStore.init complete in " + (SystemClock.elapsedRealtime() - elapsedRealtime8) + "ms");
                                            long elapsedRealtime9 = SystemClock.elapsedRealtime();
                                            c3057n0.m5415e("SearchHistoryStore.init start");
                                            try {
                                                AbstractC0832e0.m1885a(this);
                                                c3057n0.m5415e("SearchHistoryStore.init complete in " + (SystemClock.elapsedRealtime() - elapsedRealtime9) + "ms");
                                                long elapsedRealtime10 = SystemClock.elapsedRealtime();
                                                c3057n0.m5415e("NetworkIdentity.init start");
                                                try {
                                                    C12251v1.m19470d(this);
                                                    c3057n0.m5415e("NetworkIdentity.init complete in " + (SystemClock.elapsedRealtime() - elapsedRealtime10) + "ms");
                                                    long elapsedRealtime11 = SystemClock.elapsedRealtime();
                                                    c3057n0.m5415e("ProviderSpeed.init start");
                                                    try {
                                                        C12144J1 c12144j1 = C12144J1.f51226a;
                                                        C12144J1.m19369b(this);
                                                        c3057n0.m5415e("ProviderSpeed.init complete in " + (SystemClock.elapsedRealtime() - elapsedRealtime11) + "ms");
                                                        long elapsedRealtime12 = SystemClock.elapsedRealtime();
                                                        c3057n0.m5415e("SettingsSearchHistory.init start");
                                                        try {
                                                            AbstractC2810G.m5122a(this);
                                                            c3057n0.m5415e("SettingsSearchHistory.init complete in " + (SystemClock.elapsedRealtime() - elapsedRealtime12) + "ms");
                                                            long elapsedRealtime13 = SystemClock.elapsedRealtime();
                                                            c3057n0.m5415e("AuthManager.init start");
                                                            try {
                                                                C12438e c12438e = C12438e.f52436a;
                                                                C12438e.m19670e(this);
                                                                c3057n0.m5415e("AuthManager.init complete in " + (SystemClock.elapsedRealtime() - elapsedRealtime13) + "ms");
                                                                long elapsedRealtime14 = SystemClock.elapsedRealtime();
                                                                c3057n0.m5415e("MalAuthManager.init start");
                                                                try {
                                                                    C12447k c12447k = C12447k.f52458a;
                                                                    C12447k.m19682g(this, AbstractC10102f.m16058f0());
                                                                    c3057n0.m5415e("MalAuthManager.init complete in " + (SystemClock.elapsedRealtime() - elapsedRealtime14) + "ms");
                                                                    long elapsedRealtime15 = SystemClock.elapsedRealtime();
                                                                    c3057n0.m5415e("SimklAuthManager.init start");
                                                                    try {
                                                                        C12414J c12414j = C12414J.f52388a;
                                                                        C12414J.m19655e(this, AbstractC10102f.m16058f0());
                                                                        AbstractC4802a.m7951v(this);
                                                                        c3057n0.m5415e("SimklAuthManager.init complete in " + (SystemClock.elapsedRealtime() - elapsedRealtime15) + "ms");
                                                                        long elapsedRealtime16 = SystemClock.elapsedRealtime();
                                                                        c3057n0.m5415e("OpenSubtitlesAuthManager.init start");
                                                                        try {
                                                                            C12460x c12460x = C12460x.f52493a;
                                                                            C12460x.m19695c(this, AbstractC10102f.m16059g0());
                                                                            c3057n0.m5415e("OpenSubtitlesAuthManager.init complete in " + (SystemClock.elapsedRealtime() - elapsedRealtime16) + "ms");
                                                                            long elapsedRealtime17 = SystemClock.elapsedRealtime();
                                                                            c3057n0.m5415e("SettingsStore.init start");
                                                                            try {
                                                                                C2880c2 c2880c2 = C2880c2.f10210a;
                                                                                C2880c2.m5154a0(this);
                                                                                c3057n0.m5415e("SettingsStore.init complete in " + (SystemClock.elapsedRealtime() - elapsedRealtime17) + "ms");
                                                                                long elapsedRealtime18 = SystemClock.elapsedRealtime();
                                                                                c3057n0.m5415e("DiscordAuthManager.init start");
                                                                                try {
                                                                                    C0624m c0624m = C0624m.f2214a;
                                                                                    C0624m.m1476h(this, AbstractC10102f.m16058f0());
                                                                                    c3057n0.m5415e("DiscordAuthManager.init complete in " + (SystemClock.elapsedRealtime() - elapsedRealtime18) + "ms");
                                                                                    long elapsedRealtime19 = SystemClock.elapsedRealtime();
                                                                                    c3057n0.m5415e("DiscordPresence.init start");
                                                                                    try {
                                                                                        C0598L c0598l = C0598L.f2128a;
                                                                                        C0598L.m1450c(this);
                                                                                        c3057n0.m5415e("DiscordPresence.init complete in " + (SystemClock.elapsedRealtime() - elapsedRealtime19) + "ms");
                                                                                        long elapsedRealtime20 = SystemClock.elapsedRealtime();
                                                                                        c3057n0.m5415e("ReminderManager.init start");
                                                                                        try {
                                                                                            AbstractC1925s.m3966c(this);
                                                                                            c3057n0.m5415e("ReminderManager.init complete in " + (SystemClock.elapsedRealtime() - elapsedRealtime20) + "ms");
                                                                                            long elapsedRealtime21 = SystemClock.elapsedRealtime();
                                                                                            c3057n0.m5415e("AutomaticReleaseManager.init start");
                                                                                            try {
                                                                                                AbstractC1913g.m3950b(this);
                                                                                                c3057n0.m5415e("AutomaticReleaseManager.init complete in " + (SystemClock.elapsedRealtime() - elapsedRealtime21) + "ms");
                                                                                                long elapsedRealtime22 = SystemClock.elapsedRealtime();
                                                                                                c3057n0.m5415e("AniListNotificationPushManager.init start");
                                                                                                try {
                                                                                                    C1912f c1912f = C1912f.f6914a;
                                                                                                    C1912f.m3945c(this);
                                                                                                    c3057n0.m5415e("AniListNotificationPushManager.init complete in " + (SystemClock.elapsedRealtime() - elapsedRealtime22) + "ms");
                                                                                                    long elapsedRealtime23 = SystemClock.elapsedRealtime();
                                                                                                    c3057n0.m5415e("ReleaseSyncScheduler.schedule start");
                                                                                                    try {
                                                                                                        AbstractC1922p.m3963c(this);
                                                                                                        c3057n0.m5415e("ReleaseSyncScheduler.schedule complete in " + (SystemClock.elapsedRealtime() - elapsedRealtime23) + "ms");
                                                                                                        long elapsedRealtime24 = SystemClock.elapsedRealtime();
                                                                                                        c3057n0.m5415e("AiringPollScheduler.sync start");
                                                                                                        try {
                                                                                                            C4503d c4503d = C1907a.f6882a;
                                                                                                            C1907a.m3942c(this);
                                                                                                            c3057n0.m5415e("AiringPollScheduler.sync complete in " + (SystemClock.elapsedRealtime() - elapsedRealtime24) + "ms");
                                                                                                            long elapsedRealtime25 = SystemClock.elapsedRealtime();
                                                                                                            c3057n0.m5415e("AnnouncementScheduler.schedule start");
                                                                                                            try {
                                                                                                                Context applicationContext4 = getApplicationContext();
                                                                                                                AbstractC5444k.m9027g(applicationContext4, "getApplicationContext(...)");
                                                                                                                C4757s m7851g = C4757s.m7851g(applicationContext4);
                                                                                                                m7851g.m7853c("announcement-check");
                                                                                                                m7851g.m7853c("announcement-check-now");
                                                                                                                c3057n0.m5415e("AnnouncementScheduler.schedule complete in " + (SystemClock.elapsedRealtime() - elapsedRealtime25) + "ms");
                                                                                                                long elapsedRealtime26 = SystemClock.elapsedRealtime();
                                                                                                                c3057n0.m5415e("AppIcon observer start");
                                                                                                                try {
                                                                                                                    C6184G.f24785u.f24791r.mo5282a(new C1757c(1, this));
                                                                                                                    c3057n0.m5415e("AppIcon observer complete in " + (SystemClock.elapsedRealtime() - elapsedRealtime26) + "ms");
                                                                                                                    if (C1447I.m3140b()) {
                                                                                                                        long elapsedRealtime27 = SystemClock.elapsedRealtime();
                                                                                                                        c3057n0.m5415e("Profiles account refresh start");
                                                                                                                        try {
                                                                                                                            C1912f.m3943a(this);
                                                                                                                            AbstractC1922p.m3962b(this);
                                                                                                                            C1907a.m3940a(this);
                                                                                                                            c3057n0.m5415e("Profiles account refresh complete in " + (SystemClock.elapsedRealtime() - elapsedRealtime27) + "ms");
                                                                                                                        } catch (Throwable th4) {
                                                                                                                            C3057n0.f11008a.m5419t(AbstractC0203L.m512m(SystemClock.elapsedRealtime() - elapsedRealtime27, "Profiles account refresh failed after ", "ms"), th4);
                                                                                                                            throw th4;
                                                                                                                        }
                                                                                                                    }
                                                                                                                    c3057n0.m5415e("MiruroApp.onCreate complete");
                                                                                                                } catch (Throwable th5) {
                                                                                                                    C3057n0.f11008a.m5419t(AbstractC0203L.m512m(SystemClock.elapsedRealtime() - elapsedRealtime26, "AppIcon observer failed after ", "ms"), th5);
                                                                                                                    throw th5;
                                                                                                                }
                                                                                                            } catch (Throwable th6) {
                                                                                                                C3057n0.f11008a.m5419t(AbstractC0203L.m512m(SystemClock.elapsedRealtime() - elapsedRealtime25, "AnnouncementScheduler.schedule failed after ", "ms"), th6);
                                                                                                                throw th6;
                                                                                                            }
                                                                                                        } catch (Throwable th7) {
                                                                                                            C3057n0.f11008a.m5419t(AbstractC0203L.m512m(SystemClock.elapsedRealtime() - elapsedRealtime24, "AiringPollScheduler.sync failed after ", "ms"), th7);
                                                                                                            throw th7;
                                                                                                        }
                                                                                                    } catch (Throwable th8) {
                                                                                                        C3057n0.f11008a.m5419t(AbstractC0203L.m512m(SystemClock.elapsedRealtime() - elapsedRealtime23, "ReleaseSyncScheduler.schedule failed after ", "ms"), th8);
                                                                                                        throw th8;
                                                                                                    }
                                                                                                } catch (Throwable th9) {
                                                                                                    C3057n0.f11008a.m5419t(AbstractC0203L.m512m(SystemClock.elapsedRealtime() - elapsedRealtime22, "AniListNotificationPushManager.init failed after ", "ms"), th9);
                                                                                                    throw th9;
                                                                                                }
                                                                                            } catch (Throwable th10) {
                                                                                                C3057n0.f11008a.m5419t(AbstractC0203L.m512m(SystemClock.elapsedRealtime() - elapsedRealtime21, "AutomaticReleaseManager.init failed after ", "ms"), th10);
                                                                                                throw th10;
                                                                                            }
                                                                                        } catch (Throwable th11) {
                                                                                            C3057n0.f11008a.m5419t(AbstractC0203L.m512m(SystemClock.elapsedRealtime() - elapsedRealtime20, "ReminderManager.init failed after ", "ms"), th11);
                                                                                            throw th11;
                                                                                        }
                                                                                    } catch (Throwable th12) {
                                                                                        C3057n0.f11008a.m5419t(AbstractC0203L.m512m(SystemClock.elapsedRealtime() - elapsedRealtime19, "DiscordPresence.init failed after ", "ms"), th12);
                                                                                        throw th12;
                                                                                    }
                                                                                } catch (Throwable th13) {
                                                                                    C3057n0.f11008a.m5419t(AbstractC0203L.m512m(SystemClock.elapsedRealtime() - elapsedRealtime18, "DiscordAuthManager.init failed after ", "ms"), th13);
                                                                                    throw th13;
                                                                                }
                                                                            } catch (Throwable th14) {
                                                                                C3057n0.f11008a.m5419t(AbstractC0203L.m512m(SystemClock.elapsedRealtime() - elapsedRealtime17, "SettingsStore.init failed after ", "ms"), th14);
                                                                                throw th14;
                                                                            }
                                                                        } catch (Throwable th15) {
                                                                            C3057n0.f11008a.m5419t(AbstractC0203L.m512m(SystemClock.elapsedRealtime() - elapsedRealtime16, "OpenSubtitlesAuthManager.init failed after ", "ms"), th15);
                                                                            throw th15;
                                                                        }
                                                                    } catch (Throwable th16) {
                                                                        C3057n0.f11008a.m5419t(AbstractC0203L.m512m(SystemClock.elapsedRealtime() - elapsedRealtime15, "SimklAuthManager.init failed after ", "ms"), th16);
                                                                        throw th16;
                                                                    }
                                                                } catch (Throwable th17) {
                                                                    C3057n0.f11008a.m5419t(AbstractC0203L.m512m(SystemClock.elapsedRealtime() - elapsedRealtime14, "MalAuthManager.init failed after ", "ms"), th17);
                                                                    throw th17;
                                                                }
                                                            } catch (Throwable th18) {
                                                                C3057n0.f11008a.m5419t(AbstractC0203L.m512m(SystemClock.elapsedRealtime() - elapsedRealtime13, "AuthManager.init failed after ", "ms"), th18);
                                                                throw th18;
                                                            }
                                                        } catch (Throwable th19) {
                                                            C3057n0.f11008a.m5419t(AbstractC0203L.m512m(SystemClock.elapsedRealtime() - elapsedRealtime12, "SettingsSearchHistory.init failed after ", "ms"), th19);
                                                            throw th19;
                                                        }
                                                    } catch (Throwable th20) {
                                                        C3057n0.f11008a.m5419t(AbstractC0203L.m512m(SystemClock.elapsedRealtime() - elapsedRealtime11, "ProviderSpeed.init failed after ", "ms"), th20);
                                                        throw th20;
                                                    }
                                                } catch (Throwable th21) {
                                                    C3057n0.f11008a.m5419t(AbstractC0203L.m512m(SystemClock.elapsedRealtime() - elapsedRealtime10, "NetworkIdentity.init failed after ", "ms"), th21);
                                                    throw th21;
                                                }
                                            } catch (Throwable th22) {
                                                C3057n0.f11008a.m5419t(AbstractC0203L.m512m(SystemClock.elapsedRealtime() - elapsedRealtime9, "SearchHistoryStore.init failed after ", "ms"), th22);
                                                throw th22;
                                            }
                                        } catch (Throwable th23) {
                                            C3057n0.f11008a.m5419t(AbstractC0203L.m512m(SystemClock.elapsedRealtime() - elapsedRealtime8, "LibraryStore.init failed after ", "ms"), th23);
                                            throw th23;
                                        }
                                    } catch (Throwable th24) {
                                        C3057n0.f11008a.m5419t(AbstractC0203L.m512m(SystemClock.elapsedRealtime() - elapsedRealtime7, "AdultSourceStore.init failed after ", "ms"), th24);
                                        throw th24;
                                    }
                                } catch (Throwable th25) {
                                    C3057n0.f11008a.m5419t(AbstractC0203L.m512m(SystemClock.elapsedRealtime() - elapsedRealtime6, "LiveTvSourceStore.init failed after ", "ms"), th25);
                                    throw th25;
                                }
                            } catch (Throwable th26) {
                                C3057n0.f11008a.m5419t(AbstractC0203L.m512m(SystemClock.elapsedRealtime() - elapsedRealtime5, "MangaSourceStore.init failed after ", "ms"), th26);
                                throw th26;
                            }
                        } catch (Throwable th27) {
                            C3057n0.f11008a.m5419t(AbstractC0203L.m512m(SystemClock.elapsedRealtime() - elapsedRealtime4, "MovieTvSourceStore.init failed after ", "ms"), th27);
                            throw th27;
                        }
                    } catch (Throwable th28) {
                        C3057n0.f11008a.m5419t(AbstractC0203L.m512m(SystemClock.elapsedRealtime() - elapsedRealtime3, "AppGraph.init failed after ", "ms"), th28);
                        throw th28;
                    }
                } catch (Throwable th29) {
                    C3057n0.f11008a.m5419t(AbstractC0203L.m512m(SystemClock.elapsedRealtime() - elapsedRealtime2, "CloudflareClearanceStore.init failed after ", "ms"), th29);
                    throw th29;
                }
            } catch (Throwable th30) {
                C3057n0.f11008a.m5419t(AbstractC0203L.m512m(SystemClock.elapsedRealtime() - elapsedRealtime, "Profiles.init failed after ", "ms"), th30);
                throw th30;
            }
        }
    }

    @Override // android.app.Application, android.content.ComponentCallbacks
    public final void onLowMemory() {
        super.onLowMemory();
        C3057n0.f11008a.m5415e("MiruroApp.onLowMemory");
        AbstractC7635F.m13243x(this.f26539m, null, null, new C11814k0(this, null), 3);
    }

    @Override // android.app.Application, android.content.ComponentCallbacks2
    public final void onTrimMemory(int i8) {
        super.onTrimMemory(i8);
        C3057n0.f11008a.m5415e("MiruroApp.onTrimMemory level=" + i8);
        AbstractC7635F.m13243x(this.f26539m, null, null, new C11816l0(this, null), 3);
    }
}
