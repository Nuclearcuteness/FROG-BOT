package p109M4;

import android.app.Activity;
import android.app.ActivityManager;
import android.app.ApplicationExitInfo;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.res.Configuration;
import android.hardware.display.DisplayManager;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.net.NetworkInfo;
import android.os.Build;
import android.os.PowerManager;
import android.os.Process;
import android.os.SystemClock;
import android.view.Display;
import android.view.View;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.InputStream;
import java.io.PrintWriter;
import java.io.RandomAccessFile;
import java.io.StringWriter;
import java.nio.channels.FileChannel;
import java.nio.channels.FileLock;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Date;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.TreeMap;
import java.util.UUID;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicLong;
import java.util.zip.ZipEntry;
import java.util.zip.ZipOutputStream;
import org.chromium.net.UrlRequest;
import p005A4.C0158f;
import p008B.AbstractC0203L;
import p013B4.C0340b;
import p022C4.C0462b;
import p039E4.C0801D;
import p041E6.C0900B;
import p041E6.C0911j;
import p041E6.C0913l;
import p041E6.C0914m;
import p050F6.AbstractC1125G;
import p050F6.AbstractC1145n;
import p050F6.AbstractC1147p;
import p050F6.AbstractC1148q;
import p050F6.C1119A;
import p059G6.C1329g;
import p070I0.C1601f0;
import p129P.AbstractC3487a;
import p152R6.AbstractC4000l;
import p174U3.AbstractC4759u;
import p174U3.C4757s;
import p176U5.AbstractC4802a;
import p188W.AbstractC5147m;
import p195W6.AbstractC5444k;
import p213Y6.AbstractC5779a;
import p266e7.AbstractC7049p;
import p266e7.AbstractC7056w;
import p266e7.C7047n;
import p311j5.AbstractC8939a;
import p349o.AbstractC10303E;
import p423w7.C11862s;
import p442z0.AbstractC12295c;

/* renamed from: M4.n0 */
/* loaded from: classes.dex */
public final class C3057n0 {

    /* renamed from: e */
    public static volatile Context f11012e;

    /* renamed from: f */
    public static volatile C3072v f11013f;

    /* renamed from: h */
    public static volatile boolean f11015h;

    /* renamed from: i */
    public static volatile boolean f11016i;

    /* renamed from: j */
    public static volatile long f11017j;

    /* renamed from: k */
    public static volatile long f11018k;

    /* renamed from: l */
    public static final String f11019l;

    /* renamed from: m */
    public static final long f11020m;

    /* renamed from: n */
    public static final AtomicLong f11021n;

    /* renamed from: o */
    public static final C1601f0 f11022o;

    /* renamed from: a */
    public static final C3057n0 f11008a = new C3057n0();

    /* renamed from: b */
    public static final C7047n f11009b = new C7047n("[^A-Za-z0-9_-]");

    /* renamed from: c */
    public static final C7047n f11010c = new C7047n("[^A-Za-z0-9_.-]");

    /* renamed from: d */
    public static final C7047n f11011d = new C7047n("[^A-Za-z0-9_.-]");

    /* renamed from: g */
    public static volatile String f11014g = "unknown";

    static {
        String uuid = UUID.randomUUID().toString();
        AbstractC5444k.m9027g(uuid, "toString(...)");
        f11019l = uuid;
        f11020m = SystemClock.elapsedRealtime();
        f11021n = new AtomicLong(0L);
        f11022o = new C1601f0(1);
    }

    /* renamed from: a */
    public static void m5398a(File file) {
        long currentTimeMillis = System.currentTimeMillis() - 86400000;
        File[] listFiles = file.listFiles();
        int i8 = 0;
        if (listFiles == null) {
            listFiles = new File[0];
        }
        ArrayList arrayList = new ArrayList();
        for (File file2 : listFiles) {
            if (file2.isFile()) {
                String name = file2.getName();
                AbstractC5444k.m9027g(name, "getName(...)");
                if (AbstractC7056w.m12391I0(name, "Frog Anime-diagnostics", false) && file2.lastModified() < currentTimeMillis) {
                    arrayList.add(file2);
                }
            }
        }
        int size = arrayList.size();
        while (i8 < size) {
            Object obj = arrayList.get(i8);
            i8++;
            try {
                ((File) obj).delete();
            } catch (Throwable th) {
                AbstractC4759u.m7903z(th);
            }
        }
    }

    /* renamed from: b */
    public static void m5399b(Context context) {
        File[] listFiles = m5401d(context).listFiles();
        if (listFiles == null) {
            listFiles = new File[0];
        }
        ArrayList arrayList = new ArrayList();
        for (File file : listFiles) {
            if (file.isFile()) {
                String name = file.getName();
                AbstractC5444k.m9027g(name, "getName(...)");
                if (AbstractC7056w.m12391I0(name, "exit-", false)) {
                    arrayList.add(file);
                }
            }
        }
        Iterator it = AbstractC1147p.m2296H0(AbstractC1147p.m2324j1(arrayList, new C3070u(4)), 5).iterator();
        while (it.hasNext()) {
            ((File) it.next()).delete();
        }
    }

    /* renamed from: c */
    public static Map m5400c(Context context) {
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        Object m7903z;
        Object systemService = context.getApplicationContext().getSystemService("activity");
        ActivityManager activityManager = systemService instanceof ActivityManager ? (ActivityManager) systemService : null;
        Iterator it = AbstractC1148q.m2345h0("ro.build.version.fireos", "ro.build.version.fireos.sdk").iterator();
        while (true) {
            if (!it.hasNext()) {
                str = null;
                break;
            }
            try {
                Object invoke = Class.forName("android.os.SystemProperties").getMethod("get", String.class).invoke(null, (String) it.next());
                m7903z = invoke instanceof String ? (String) invoke : null;
            } catch (Throwable th) {
                m7903z = AbstractC4759u.m7903z(th);
            }
            if (m7903z instanceof C0913l) {
                m7903z = null;
            }
            str = (String) m7903z;
            if (str == null || AbstractC7049p.m12354c1(str)) {
                str = null;
            }
            if (str != null) {
                break;
            }
        }
        String str6 = Build.MANUFACTURER;
        boolean m12384B0 = AbstractC7056w.m12384B0(str6, "Amazon", true);
        C0462b m9568K = AbstractC5779a.m9568K(context);
        C0911j c0911j = new C0911j("manufacturer", str6);
        C0911j c0911j2 = new C0911j("model", Build.MODEL);
        C0911j c0911j3 = new C0911j("device", Build.DEVICE);
        C0911j c0911j4 = new C0911j("product", Build.PRODUCT);
        C0911j c0911j5 = new C0911j("fingerprint", Build.FINGERPRINT);
        C0911j c0911j6 = new C0911j("android", Build.VERSION.RELEASE);
        int i8 = Build.VERSION.SDK_INT;
        C0911j c0911j7 = new C0911j("sdk", String.valueOf(i8));
        C0911j c0911j8 = new C0911j("securityPatch", i8 >= 23 ? Build.VERSION.SECURITY_PATCH : "unavailable");
        if (str == null) {
            str = m12384B0 ? "amazon-unknown" : "no";
        }
        C0911j c0911j9 = new C0911j("fireOs", str);
        C0911j c0911j10 = new C0911j("leanbackFeature", String.valueOf(m9568K.f1618a));
        C0911j c0911j11 = new C0911j("televisionFeature", String.valueOf(m9568K.f1619b));
        C0911j c0911j12 = new C0911j("systemUiModeTelevision", String.valueOf(m9568K.f1620c));
        C0911j c0911j13 = new C0911j("touchscreen", String.valueOf(m9568K.f1622e));
        if (activityManager == null || (str3 = Boolean.valueOf(activityManager.isLowRamDevice()).toString()) == null) {
            str2 = "unknown";
            str3 = str2;
        } else {
            str2 = "unknown";
        }
        C0911j c0911j14 = new C0911j("lowRam", str3);
        if (activityManager == null || (str4 = Integer.valueOf(activityManager.getMemoryClass()).toString()) == null) {
            str4 = str2;
        }
        C0911j c0911j15 = new C0911j("memoryClassMb", str4);
        if (activityManager == null || (str5 = Integer.valueOf(activityManager.getLargeMemoryClass()).toString()) == null) {
            str5 = str2;
        }
        C0911j c0911j16 = new C0911j("largeMemoryClassMb", str5);
        String[] strArr = Build.SUPPORTED_ABIS;
        AbstractC5444k.m9027g(strArr, "SUPPORTED_ABIS");
        return AbstractC1125G.m2226e0(c0911j, c0911j2, c0911j3, c0911j4, c0911j5, c0911j6, c0911j7, c0911j8, c0911j9, c0911j10, c0911j11, c0911j12, c0911j13, c0911j14, c0911j15, c0911j16, new C0911j("abis", AbstractC1145n.m2281o0(strArr, "/", null, 62)));
    }

    /* renamed from: d */
    public static File m5401d(Context context) {
        File file = new File(context.getApplicationContext().getFilesDir(), "diagnostics");
        file.mkdirs();
        return file;
    }

    /* renamed from: f */
    public static void m5402f(C3057n0 c3057n0, String str, String str2, Map map, int i8) {
        String str3;
        if ((i8 & 4) != 0) {
            map = C1119A.f3913m;
        }
        c3057n0.getClass();
        AbstractC5444k.m9028h(str2, "name");
        LinkedHashMap linkedHashMap = new LinkedHashMap(AbstractC1125G.m2224c0(map.size()));
        for (Map.Entry entry : map.entrySet()) {
            Object key = entry.getKey();
            Object value = entry.getValue();
            if (value == null || (str3 = value.toString()) == null) {
                str3 = "null";
            }
            linkedHashMap.put(key, str3);
        }
        C3072v c3072v = f11013f;
        if (c3072v != null) {
            c3072v.m5429a(m5409n(c3057n0, "INFO", str, str2, null, linkedHashMap, null, 32));
        }
    }

    /* renamed from: g */
    public static String m5403g(int i8) {
        switch (i8) {
            case 0:
                return "UNKNOWN";
            case 1:
                return "EXIT_SELF";
            case 2:
                return "SIGNALED";
            case 3:
                return "LOW_MEMORY";
            case 4:
                return "CRASH";
            case 5:
                return "CRASH_NATIVE";
            case 6:
                return "ANR";
            case 7:
                return "INIT_FAILURE";
            case 8:
                return "PERMISSION_CHANGE";
            case 9:
                return "EXCESSIVE_RESOURCES";
            case 10:
                return "USER_REQUESTED";
            case 11:
                return "USER_STOPPED";
            case UrlRequest.Status.SENDING_REQUEST /* 12 */:
                return "DEPENDENCY_DIED";
            case UrlRequest.Status.WAITING_FOR_RESPONSE /* 13 */:
                return "OTHER";
            case UrlRequest.Status.READING_RESPONSE /* 14 */:
                return "FREEZER";
            case AbstractC12295c.f51960e /* 15 */:
                return "PACKAGE_STATE_CHANGE";
            case 16:
                return "PACKAGE_UPDATED";
            default:
                return AbstractC0203L.m513n("UNKNOWN(", i8, ")");
        }
    }

    /* renamed from: h */
    public static String m5404h(C3078y c3078y, List list, int i8, String str) {
        Object m7903z;
        Object m7903z2;
        StringBuilder sb = new StringBuilder("Frog Anime diagnostics\n");
        sb.append("Generated: " + c3078y.m5452e());
        sb.append('\n');
        String m5448a = c3078y.m5448a();
        int m5453f = c3078y.m5453f();
        String m5450c = c3078y.m5450c();
        StringBuilder m8450u = AbstractC5147m.m8450u("App: ", m5453f, m5448a, " (", ") ");
        m8450u.append(m5450c);
        sb.append(m8450u.toString());
        sb.append('\n');
        sb.append("Build: " + c3078y.m5449b());
        sb.append('\n');
        sb.append("Device: " + c3078y.m5451d().get("manufacturer") + " " + c3078y.m5451d().get("model"));
        sb.append('\n');
        sb.append("Android: " + c3078y.m5451d().get("android") + " (SDK " + c3078y.m5451d().get("sdk") + ")");
        sb.append('\n');
        StringBuilder sb2 = new StringBuilder("Events: ");
        sb2.append(i8);
        sb.append(sb2.toString());
        sb.append("\nPrivacy: URL paths/query strings, credentials, tokens, cookies, search terms, titles, and slugs are redacted.\nNative traces: raw Android native-crash traces can contain low-level device or process details.\n\n== system ==\n");
        Map m5451d = c3078y.m5451d();
        AbstractC5444k.m9028h(m5451d, "<this>");
        for (Map.Entry entry : new TreeMap(m5451d).entrySet()) {
            sb.append(((String) entry.getKey()) + ": " + ((String) entry.getValue()));
            sb.append('\n');
        }
        sb.append("\n== background work ==\n");
        sb.append(str);
        sb.append("\n\n== catalogue cache ==\n");
        List<String> list2 = list;
        ArrayList arrayList = new ArrayList();
        Iterator it = list2.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            String str2 = (String) it.next();
            try {
                C11862s c11862s = AbstractC3054m.f11005a;
                AbstractC5444k.m9028h(str2, "line");
                C11862s c11862s2 = AbstractC3054m.f11005a;
                c11862s2.getClass();
                m7903z2 = (C3052l) c11862s2.m19038b(str2, C3052l.Companion.serializer());
            } catch (Throwable th) {
                m7903z2 = AbstractC4759u.m7903z(th);
            }
            C3052l c3052l = (C3052l) (m7903z2 instanceof C0913l ? null : m7903z2);
            if (c3052l != null) {
                arrayList.add(c3052l);
            }
        }
        sb.append(AbstractC4802a.m7921C(arrayList));
        sb.append("\n\n== recent events ==\n");
        for (String str3 : list2) {
            try {
                C11862s c11862s3 = AbstractC3054m.f11005a;
                AbstractC5444k.m9028h(str3, "line");
                C11862s c11862s4 = AbstractC3054m.f11005a;
                c11862s4.getClass();
                m7903z = (C3052l) c11862s4.m19038b(str3, C3052l.Companion.serializer());
            } catch (Throwable th2) {
                m7903z = AbstractC4759u.m7903z(th2);
            }
            if (m7903z instanceof C0913l) {
                m7903z = null;
            }
            C3052l c3052l2 = (C3052l) m7903z;
            if (c3052l2 != null) {
                sb.append(c3052l2.f10987b);
                sb.append(" [" + c3052l2.f10996k + "/" + c3052l2.f10997l + "] ");
                sb.append(c3052l2.f10998m);
                String str4 = c3052l2.f10999n;
                if (str4 != null) {
                    sb.append(" — ");
                    sb.append(str4);
                }
                Map map = c3052l2.f11000o;
                if (!map.isEmpty()) {
                    sb.append(" ");
                    sb.append(map);
                }
                C3060p c3060p = c3052l2.f11001p;
                if (c3060p != null) {
                    sb.append(" — ");
                    sb.append(c3060p.f11030a);
                    sb.append(": ");
                    String str5 = c3060p.f11031b;
                    if (str5 == null) {
                        str5 = "";
                    }
                    sb.append(str5);
                }
                sb.append('\n');
            }
        }
        return sb.toString();
    }

    /* renamed from: i */
    public static String m5405i(String str) {
        String m12376y1 = AbstractC7049p.m12376y1(' ', str, str);
        String m12327g = f11009b.m12327g(AbstractC7049p.m12376y1('.', m12376y1, m12376y1), "");
        if (AbstractC7049p.m12354c1(m12327g)) {
            m12327g = "app";
        }
        Locale locale = Locale.US;
        return AbstractC0203L.m516q(locale, "US", m12327g, locale, "toLowerCase(...)");
    }

    /* renamed from: l */
    public static Map m5407l(Context context) {
        Object m7903z;
        ConnectivityManager connectivityManager;
        Network activeNetwork;
        String typeName;
        try {
            Object systemService = context.getSystemService("connectivity");
            connectivityManager = systemService instanceof ConnectivityManager ? (ConnectivityManager) systemService : null;
        } catch (Throwable th) {
            m7903z = AbstractC4759u.m7903z(th);
        }
        if (connectivityManager == null) {
            return AbstractC1125G.m2225d0(new C0911j("network", "unknown"));
        }
        String str = "offline";
        if (Build.VERSION.SDK_INT < 23) {
            NetworkInfo activeNetworkInfo = connectivityManager.getActiveNetworkInfo();
            if (activeNetworkInfo != null && (typeName = activeNetworkInfo.getTypeName()) != null) {
                Locale locale = Locale.US;
                AbstractC5444k.m9027g(locale, "US");
                str = typeName.toLowerCase(locale);
                AbstractC5444k.m9027g(str, "toLowerCase(...)");
            }
            return AbstractC1125G.m2225d0(new C0911j("network", str));
        }
        activeNetwork = connectivityManager.getActiveNetwork();
        if (activeNetwork == null) {
            return AbstractC1125G.m2225d0(new C0911j("network", "offline"));
        }
        NetworkCapabilities networkCapabilities = connectivityManager.getNetworkCapabilities(activeNetwork);
        if (networkCapabilities == null) {
            return AbstractC1125G.m2225d0(new C0911j("network", "unknown"));
        }
        m7903z = AbstractC1125G.m2226e0(new C0911j("network", networkCapabilities.hasTransport(4) ? "vpn" : networkCapabilities.hasTransport(3) ? "ethernet" : networkCapabilities.hasTransport(1) ? "wifi" : networkCapabilities.hasTransport(0) ? "cellular" : networkCapabilities.hasTransport(2) ? "bluetooth" : "other"), new C0911j("networkValidated", String.valueOf(networkCapabilities.hasCapability(16))), new C0911j("networkMetered", String.valueOf(!networkCapabilities.hasCapability(11))), new C0911j("networkCaptivePortal", String.valueOf(networkCapabilities.hasCapability(17))), new C0911j("networkVpn", String.valueOf(networkCapabilities.hasTransport(4))), new C0911j("networkDownKbps", String.valueOf(networkCapabilities.getLinkDownstreamBandwidthKbps())), new C0911j("networkUpKbps", String.valueOf(networkCapabilities.getLinkUpstreamBandwidthKbps())));
        if (C0914m.m1988a(m7903z) != null) {
            m7903z = AbstractC10303E.m16471y("network", "unknown");
        }
        return (Map) m7903z;
    }

    /* renamed from: m */
    public static C3052l m5408m(String str, String str2, String str3, String str4, Map map, C3060p c3060p) {
        Thread currentThread = Thread.currentThread();
        long elapsedRealtime = SystemClock.elapsedRealtime();
        Object obj = f11022o.get();
        AbstractC5444k.m9025e(obj);
        String format = ((SimpleDateFormat) obj).format(new Date());
        AbstractC5444k.m9027g(format, "format(...)");
        long j8 = elapsedRealtime - f11020m;
        if (j8 < 0) {
            j8 = 0;
        }
        String str5 = f11019l;
        long incrementAndGet = f11021n.incrementAndGet();
        String str6 = f11014g;
        int myPid = Process.myPid();
        String name = currentThread.getName();
        AbstractC5444k.m9027g(name, "getName(...)");
        long id = currentThread.getId();
        Locale locale = Locale.US;
        String m12332D1 = AbstractC7049p.m12332D1(40, AbstractC0203L.m516q(locale, "US", str2, locale, "toLowerCase(...)"));
        String lowerCase = str3.toLowerCase(locale);
        AbstractC5444k.m9027g(lowerCase, "toLowerCase(...)");
        return new C3052l(1, format, elapsedRealtime, j8, str5, incrementAndGet, str6, myPid, name, id, str, m12332D1, AbstractC7049p.m12332D1(80, AbstractC7056w.m12389G0(lowerCase, ' ', '_')), str4, map, c3060p);
    }

    /* renamed from: n */
    public static /* synthetic */ C3052l m5409n(C3057n0 c3057n0, String str, String str2, String str3, String str4, Map map, C3060p c3060p, int i8) {
        if ((i8 & 16) != 0) {
            map = C1119A.f3913m;
        }
        Map map2 = map;
        if ((i8 & 32) != 0) {
            c3060p = null;
        }
        c3057n0.getClass();
        return m5408m(str, str2, str3, str4, map2, c3060p);
    }

    /* renamed from: o */
    public static void m5410o(ZipOutputStream zipOutputStream, String str, String str2) {
        zipOutputStream.putNextEntry(new ZipEntry(str));
        Charset charset = StandardCharsets.UTF_8;
        AbstractC5444k.m9027g(charset, "UTF_8");
        byte[] bytes = str2.getBytes(charset);
        AbstractC5444k.m9027g(bytes, "getBytes(...)");
        zipOutputStream.write(bytes);
        zipOutputStream.closeEntry();
    }

    /* renamed from: q */
    public static String m5411q(Context context, int i8, ApplicationExitInfo applicationExitInfo) {
        Object m7903z;
        InputStream traceInputStream;
        int reason;
        long timestamp;
        int reason2;
        int read;
        try {
            traceInputStream = applicationExitInfo.getTraceInputStream();
        } catch (Throwable th) {
            m7903z = AbstractC4759u.m7903z(th);
        }
        if (traceInputStream == null) {
            return null;
        }
        reason = applicationExitInfo.getReason();
        boolean z8 = reason == 5 && Build.VERSION.SDK_INT >= 31;
        String str = z8 ? "pb" : "txt";
        File m5401d = m5401d(context);
        timestamp = applicationExitInfo.getTimestamp();
        reason2 = applicationExitInfo.getReason();
        String m5403g = m5403g(reason2);
        Locale locale = Locale.US;
        AbstractC5444k.m9027g(locale, "US");
        String lowerCase = m5403g.toLowerCase(locale);
        AbstractC5444k.m9027g(lowerCase, "toLowerCase(...)");
        File m7149z0 = AbstractC4000l.m7149z0(m5401d, "exit-" + timestamp + "-" + i8 + "-" + lowerCase + "." + str);
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            byte[] bArr = new byte[8192];
            long j8 = 1500000;
            while (j8 > 0 && (read = traceInputStream.read(bArr, 0, (int) Math.min(8192, j8))) >= 0) {
                byteArrayOutputStream.write(bArr, 0, read);
                j8 -= read;
            }
            byte[] byteArray = byteArrayOutputStream.toByteArray();
            AbstractC5444k.m9027g(byteArray, "toByteArray(...)");
            if (z8) {
                AbstractC4000l.m7139A0(m7149z0, byteArray);
            } else {
                C7047n c7047n = AbstractC3080z.f11087a;
                Charset charset = StandardCharsets.UTF_8;
                AbstractC5444k.m9027g(charset, "UTF_8");
                AbstractC4000l.m7140B0(m7149z0, AbstractC3080z.m5458b(new String(byteArray, charset)), charset);
            }
            traceInputStream.close();
            m5399b(context);
            m7903z = m7149z0.getName();
            return (String) (m7903z instanceof C0913l ? null : m7903z);
        } finally {
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x0067, code lost:
    
        r6 = r11.getHdrCapabilities();
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x006d, code lost:
    
        r6 = r6.getSupportedHdrTypes();
     */
    /* JADX WARN: Code restructure failed: missing block: B:84:0x02c0, code lost:
    
        if (r13 == null) goto L103;
     */
    /* renamed from: s */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static LinkedHashMap m5412s(Context context) {
        String str;
        C0911j c0911j;
        int i8;
        C0911j c0911j2;
        int i9;
        String str2;
        C0911j c0911j3;
        C0911j c0911j4;
        C0911j c0911j5;
        String str3;
        Display.Mode mode;
        int physicalWidth;
        int physicalHeight;
        float refreshRate;
        C1329g m2804c;
        int currentThermalStatus;
        Display.HdrCapabilities hdrCapabilities;
        int[] supportedHdrTypes;
        Context applicationContext = context.getApplicationContext();
        Object systemService = applicationContext.getSystemService("activity");
        ActivityManager activityManager = systemService instanceof ActivityManager ? (ActivityManager) systemService : null;
        ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
        if (activityManager != null) {
            try {
                activityManager.getMemoryInfo(memoryInfo);
            } catch (Throwable th) {
                AbstractC4759u.m7903z(th);
            }
        }
        Runtime runtime = Runtime.getRuntime();
        Configuration configuration = applicationContext.getResources().getConfiguration();
        Intent registerReceiver = applicationContext.registerReceiver(null, new IntentFilter("android.intent.action.BATTERY_CHANGED"));
        Object systemService2 = applicationContext.getSystemService("power");
        PowerManager powerManager = systemService2 instanceof PowerManager ? (PowerManager) systemService2 : null;
        Object systemService3 = applicationContext.getSystemService("display");
        DisplayManager displayManager = systemService3 instanceof DisplayManager ? (DisplayManager) systemService3 : null;
        Display display = displayManager != null ? displayManager.getDisplay(0) : null;
        if (Build.VERSION.SDK_INT >= 24) {
            if (display == null || hdrCapabilities == null || supportedHdrTypes == null) {
                str = null;
            } else {
                StringBuilder sb = new StringBuilder();
                sb.append((CharSequence) "");
                int length = supportedHdrTypes.length;
                int i10 = 0;
                int i11 = 0;
                while (i10 < length) {
                    int i12 = supportedHdrTypes[i10];
                    int i13 = i11 + 1;
                    if (i13 > 1) {
                        sb.append((CharSequence) "/");
                    }
                    sb.append((CharSequence) String.valueOf(i12));
                    i10++;
                    i11 = i13;
                }
                sb.append((CharSequence) "");
                str = sb.toString();
            }
            if (str == null) {
                str = "";
            }
        } else {
            str = "unavailable";
        }
        AbstractC5444k.m9025e(configuration);
        int i14 = configuration.orientation;
        C0911j c0911j6 = new C0911j("orientation", i14 != 1 ? i14 != 2 ? "undefined" : "landscape" : "portrait");
        int i15 = configuration.uiMode & 15;
        C0911j c0911j7 = new C0911j("uiMode", i15 != 1 ? i15 != 6 ? i15 != 3 ? i15 != 4 ? "unknown" : "tv" : "car" : "watch" : "normal");
        C0911j c0911j8 = new C0911j("fontScale", String.valueOf(configuration.fontScale));
        C0911j c0911j9 = new C0911j("screenDp", configuration.screenWidthDp + "x" + configuration.screenHeightDp);
        C0911j c0911j10 = new C0911j("smallestDp", String.valueOf(configuration.smallestScreenWidthDp));
        long j8 = (long) 1024;
        C0911j c0911j11 = new C0911j("memoryAvailableMb", String.valueOf((memoryInfo.availMem / j8) / j8));
        C0911j c0911j12 = new C0911j("memoryLow", String.valueOf(memoryInfo.lowMemory));
        C0911j c0911j13 = new C0911j("memoryThresholdMb", String.valueOf((memoryInfo.threshold / j8) / j8));
        Collection values = AbstractC3027X.f10911a.values();
        AbstractC5444k.m9027g(values, "<get-values>(...)");
        ArrayList arrayList = new ArrayList();
        Iterator it = values.iterator();
        while (it.hasNext()) {
            Object next = it.next();
            Runtime runtime2 = runtime;
            Iterator it2 = it;
            C0911j c0911j14 = c0911j13;
            if (C3028Y.m5316l(((C3028Y) next).f10913c) >= 4000) {
                arrayList.add(next);
            }
            runtime = runtime2;
            c0911j13 = c0911j14;
            it = it2;
        }
        Runtime runtime3 = runtime;
        C0911j c0911j15 = c0911j13;
        String m2306R0 = AbstractC1147p.m2306R0(AbstractC1147p.m2326l1(AbstractC1147p.m2324j1(arrayList, new C0801D(1)), 6), ",", null, null, 0, null, new C0340b(15), 30);
        if (m2306R0.length() == 0) {
            m2306R0 = "none";
        }
        C0911j c0911j16 = new C0911j("httpStalled", m2306R0);
        C0911j c0911j17 = new C0911j("heapUsedMb", String.valueOf(((runtime3.totalMemory() - runtime3.freeMemory()) / j8) / j8));
        C0911j c0911j18 = new C0911j("heapMaxMb", String.valueOf((runtime3.maxMemory() / j8) / j8));
        C0911j c0911j19 = new C0911j("storageAvailableMb", String.valueOf((applicationContext.getFilesDir().getUsableSpace() / j8) / j8));
        C0911j c0911j20 = new C0911j("storageTotalMb", String.valueOf((applicationContext.getFilesDir().getTotalSpace() / j8) / j8));
        int intExtra = registerReceiver != null ? registerReceiver.getIntExtra("level", -1) : -1;
        int intExtra2 = registerReceiver != null ? registerReceiver.getIntExtra("scale", -1) : -1;
        C0911j c0911j21 = new C0911j("batteryPercent", String.valueOf((intExtra < 0 || intExtra2 <= 0) ? -1 : (intExtra * 100) / intExtra2));
        if (registerReceiver != null) {
            c0911j = c0911j21;
            i8 = registerReceiver.getIntExtra("status", -1);
        } else {
            c0911j = c0911j21;
            i8 = -1;
        }
        C0911j c0911j22 = new C0911j("batteryCharging", String.valueOf(i8 == 2 || i8 == 5));
        if (registerReceiver != null) {
            c0911j2 = c0911j22;
            i9 = registerReceiver.getIntExtra("temperature", 0);
        } else {
            c0911j2 = c0911j22;
            i9 = 0;
        }
        C0911j c0911j23 = new C0911j("batteryTemperatureC", String.valueOf(i9 / 10.0f));
        int i16 = Build.VERSION.SDK_INT;
        if (i16 >= 29) {
            if (powerManager != null) {
                currentThermalStatus = powerManager.getCurrentThermalStatus();
                str2 = Integer.valueOf(currentThermalStatus).toString();
            }
            str2 = "unknown";
        } else {
            str2 = "unavailable";
        }
        C0911j c0911j24 = new C0911j("thermalStatus", str2);
        if (display == null) {
            str3 = "unknown";
            c0911j3 = c0911j23;
            c0911j4 = c0911j16;
            c0911j5 = c0911j7;
        } else {
            c0911j3 = c0911j23;
            c0911j4 = c0911j16;
            if (i16 >= 23) {
                mode = display.getMode();
                physicalWidth = mode.getPhysicalWidth();
                physicalHeight = mode.getPhysicalHeight();
                refreshRate = mode.getRefreshRate();
                c0911j5 = c0911j7;
                str3 = physicalWidth + "x" + physicalHeight + "@" + refreshRate;
            } else {
                c0911j5 = c0911j7;
                str3 = display.getWidth() + "x" + display.getHeight() + "@" + display.getRefreshRate();
            }
        }
        int i17 = 0;
        Map m2226e0 = AbstractC1125G.m2226e0(c0911j6, c0911j5, c0911j8, c0911j9, c0911j10, c0911j11, c0911j12, c0911j15, c0911j4, c0911j17, c0911j18, c0911j19, c0911j20, c0911j, c0911j2, c0911j3, c0911j24, new C0911j("display", str3), new C0911j("hdrTypes", str));
        synchronized (AbstractC3079y0.f11085a) {
            try {
                long elapsedRealtime = SystemClock.elapsedRealtime();
                C1329g c1329g = new C1329g();
                Collection values2 = AbstractC3079y0.f11086b.values();
                AbstractC5444k.m9027g(values2, "<get-values>(...)");
                Iterator it3 = values2.iterator();
                int i18 = 0;
                while (it3.hasNext()) {
                    i18 += ((C3077x0) it3.next()).m5434a();
                }
                c1329g.put("resolverActiveRequests", String.valueOf(i18));
                Collection values3 = AbstractC3079y0.f11086b.values();
                AbstractC5444k.m9027g(values3, "<get-values>(...)");
                Iterator it4 = values3.iterator();
                while (it4.hasNext()) {
                    i17 += ((C3077x0) it4.next()).m5436c();
                }
                c1329g.put("resolverAttachedWebViews", String.valueOf(i17));
                LinkedHashMap linkedHashMap = AbstractC3079y0.f11086b;
                LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                for (Map.Entry entry : linkedHashMap.entrySet()) {
                    if (((C3077x0) entry.getValue()).m5434a() > 0) {
                        linkedHashMap2.put(entry.getKey(), entry.getValue());
                    }
                }
                String m2306R02 = AbstractC1147p.m2306R0(linkedHashMap2.keySet(), "/", null, null, 0, null, null, 62);
                if (AbstractC7049p.m12354c1(m2306R02)) {
                    m2306R02 = "none";
                }
                c1329g.put("resolverActiveNames", m2306R02);
                for (Map.Entry entry2 : AbstractC3079y0.f11086b.entrySet()) {
                    String str4 = (String) entry2.getKey();
                    C3077x0 c3077x0 = (C3077x0) entry2.getValue();
                    String lowerCase = str4.toLowerCase(Locale.ROOT);
                    AbstractC5444k.m9027g(lowerCase, "toLowerCase(...)");
                    String m12327g = AbstractC8939a.m14907a("[^a-z0-9]").m12327g(lowerCase, "");
                    long j9 = 0;
                    long m5435b = c3077x0.m5435b() > 0 ? elapsedRealtime - c3077x0.m5435b() : 0L;
                    c1329g.put("resolver" + m12327g + "Requests", String.valueOf(c3077x0.m5440g()));
                    String str5 = "resolver" + m12327g + "CurrentMs";
                    if (m5435b >= 0) {
                        j9 = m5435b;
                    }
                    c1329g.put(str5, String.valueOf(j9));
                    c1329g.put("resolver" + m12327g + "LastMs", String.valueOf(c3077x0.m5437d()));
                    c1329g.put("resolver" + m12327g + "MaxMs", String.valueOf(c3077x0.m5438e()));
                    c1329g.put("resolver" + m12327g + "RendererGone", String.valueOf(c3077x0.m5439f()));
                }
                m2804c = c1329g.m2804c();
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return AbstractC1125G.m2229h0(AbstractC1125G.m2229h0(m2226e0, m2804c), AbstractC3007C0.m5301c());
    }

    /* renamed from: u */
    public static Map m5413u(View view) {
        return AbstractC1125G.m2226e0(new C0911j("attached", Boolean.valueOf(view.isAttachedToWindow())), new C0911j("shown", Boolean.valueOf(view.isShown())), new C0911j("width", Integer.valueOf(view.getWidth())), new C0911j("height", Integer.valueOf(view.getHeight())), new C0911j("visibility", Integer.valueOf(view.getVisibility())), new C0911j("windowFocus", Boolean.valueOf(view.hasWindowFocus())));
    }

    /* renamed from: w */
    public static String m5414w(Context context) {
        Object m7903z;
        if (AbstractC7056w.m12383A0(f11014g, ":diagnostics", false)) {
            return "Unavailable from the lightweight diagnostics process.";
        }
        try {
            Context applicationContext = context.getApplicationContext();
            AbstractC5444k.m9027g(applicationContext, "getApplicationContext(...)");
            m7903z = AbstractC1147p.m2306R0(AbstractC1148q.m2345h0("episode-export", "release-sync"), "\n", null, null, 0, null, new C0158f(12, C4757s.m7851g(applicationContext)), 30);
        } catch (Throwable th) {
            m7903z = AbstractC4759u.m7903z(th);
        }
        Throwable m1988a = C0914m.m1988a(m7903z);
        if (m1988a != null) {
            m7903z = "WorkManager snapshot unavailable: ".concat(m1988a.getClass().getSimpleName());
        }
        return (String) m7903z;
    }

    /* renamed from: e */
    public final void m5415e(String str) {
        String str2;
        Object obj;
        Object obj2;
        AbstractC5444k.m9028h(str, "message");
        String m5405i = m5405i(str);
        String m12327g = f11010c.m12327g(AbstractC7049p.m12376y1(' ', str, str), "_");
        if (AbstractC7049p.m12354c1(m12327g)) {
            m12327g = "event";
        }
        Locale locale = Locale.US;
        String m516q = AbstractC0203L.m516q(locale, "US", m12327g, locale, "toLowerCase(...)");
        C1119A c1119a = C1119A.f3913m;
        C3072v c3072v = f11013f;
        if (c3072v != null) {
            str2 = str;
            c3072v.m5429a(m5409n(this, "INFO", m5405i, m516q, str2, c1119a, null, 32));
        } else {
            str2 = str;
        }
        Iterator it = AbstractC1148q.m2345h0("Nav route=", "PlaybackService player state=", "PlaybackService route=", "Watch resolve").iterator();
        while (true) {
            obj = null;
            if (it.hasNext()) {
                obj2 = it.next();
                if (AbstractC7056w.m12391I0(str2, (String) obj2, false)) {
                    break;
                }
            } else {
                obj2 = null;
                break;
            }
        }
        String str3 = (String) obj2;
        if (str3 == null) {
            return;
        }
        String m12376y1 = AbstractC7049p.m12376y1(' ', str3, str3);
        Locale locale2 = Locale.US;
        String m516q2 = AbstractC0203L.m516q(locale2, "US", m12376y1, locale2, "toLowerCase(...)");
        if (Build.VERSION.SDK_INT < 30) {
            return;
        }
        long elapsedRealtime = SystemClock.elapsedRealtime();
        if (elapsedRealtime - f11018k < 5000) {
            return;
        }
        f11018k = elapsedRealtime;
        StringBuilder sb = new StringBuilder();
        sb.append(AbstractC7049p.m12332D1(24, m516q2));
        sb.append(':');
        sb.append(AbstractC7049p.m12332D1(72, AbstractC3080z.m5458b(str2)));
        for (Map.Entry entry : AbstractC1147p.m2326l1(AbstractC3080z.m5457a(c1119a).entrySet(), 3)) {
            String str4 = (String) entry.getKey();
            String str5 = (String) entry.getValue();
            sb.append(';');
            sb.append(AbstractC7049p.m12332D1(12, str4));
            sb.append('=');
            sb.append(AbstractC7049p.m12332D1(20, str5));
        }
        String sb2 = sb.toString();
        Charset charset = StandardCharsets.UTF_8;
        AbstractC5444k.m9027g(charset, "UTF_8");
        byte[] bytes = sb2.getBytes(charset);
        AbstractC5444k.m9027g(bytes, "getBytes(...)");
        byte[] m2328n1 = AbstractC1147p.m2328n1(AbstractC1145n.m2285s0(128, bytes));
        try {
            Context context = f11012e;
            Object systemService = context != null ? context.getSystemService("activity") : null;
            ActivityManager activityManager = systemService instanceof ActivityManager ? (ActivityManager) systemService : null;
            if (activityManager != null) {
                activityManager.setProcessStateSummary(m2328n1);
                obj = C0900B.f3255a;
            }
        } catch (Throwable th) {
            obj = AbstractC4759u.m7903z(th);
        }
        Throwable m1988a = C0914m.m1988a(obj);
        if (m1988a != null) {
            f11008a.m5419t("process state summary unavailable", m1988a);
        }
    }

    /* renamed from: j */
    public final void m5416j(Activity activity, String str, Map map) {
        m5402f(this, "lifecycle", "activity.".concat(str), AbstractC1125G.m2229h0(AbstractC1125G.m2225d0(new C0911j("activity", activity.getClass().getSimpleName())), map), 8);
    }

    /* renamed from: p */
    public final void m5417p(String str, String str2, Throwable th, boolean z8) {
        StringWriter stringWriter = new StringWriter();
        th.printStackTrace(new PrintWriter(stringWriter));
        String stringWriter2 = stringWriter.toString();
        AbstractC5444k.m9027g(stringWriter2, "toString(...)");
        C3052l m5409n = m5409n(this, str, m5405i(str2), str.equals("FATAL") ? "exception.fatal" : "exception.caught", str2, null, new C3060p(th.getClass().getName(), th.getMessage(), stringWriter2), 16);
        C3072v c3072v = f11013f;
        if (!z8) {
            if (c3072v != null) {
                c3072v.m5429a(m5409n);
                return;
            }
            return;
        }
        if (c3072v != null) {
            String m5428b = C3072v.m5428b(m5409n);
            CountDownLatch countDownLatch = new CountDownLatch(1);
            ArrayBlockingQueue arrayBlockingQueue = c3072v.f11061c;
            C3062q c3062q = new C3062q(countDownLatch);
            TimeUnit timeUnit = TimeUnit.MILLISECONDS;
            if (arrayBlockingQueue.offer(c3062q, 250L, timeUnit)) {
                countDownLatch.await(250L, timeUnit);
            }
            String m8442m = AbstractC5147m.m8442m(AbstractC7049p.m12336H1(m5428b, '\r', '\n'), "\n");
            synchronized (C3072v.f11058e) {
                c3072v.f11059a.mkdirs();
                FileChannel channel = new RandomAccessFile(AbstractC4000l.m7149z0(c3072v.f11059a, "events.lock"), "rw").getChannel();
                try {
                    FileLock lock = channel.lock();
                    try {
                        c3072v.f11059a.mkdirs();
                        Charset charset = StandardCharsets.UTF_8;
                        AbstractC5444k.m9027g(charset, "UTF_8");
                        byte[] bytes = m8442m.getBytes(charset);
                        AbstractC5444k.m9027g(bytes, "getBytes(...)");
                        c3072v.m5432e(bytes.length);
                        AbstractC4000l.m7143t0(c3072v.m5430c(), m8442m);
                        AbstractC3487a.m6359z(lock, null);
                        channel.close();
                    } finally {
                    }
                } finally {
                }
            }
        }
    }

    /* renamed from: r */
    public final void m5418r(Context context, String str) {
        AbstractC5444k.m9028h(context, "context");
        m5402f(this, "system", "system.snapshot", AbstractC1125G.m2230i0(m5412s(context), new C0911j("label", str)), 8);
    }

    /* renamed from: t */
    public final void m5419t(String str, Throwable th) {
        AbstractC5444k.m9028h(str, "message");
        AbstractC5444k.m9028h(th, "throwable");
        m5417p("ERROR", str, th, false);
    }

    /* renamed from: v */
    public final void m5420v(String str) {
        C3003A0 m5298a = AbstractC3005B0.m5298a(f11012e);
        C0911j c0911j = new C0911j("label", str);
        String str2 = m5298a.f10836a;
        if (str2 == null) {
            str2 = "unknown";
        }
        C0911j c0911j2 = new C0911j("package", str2);
        String str3 = m5298a.f10837b;
        if (str3 == null) {
            str3 = "none";
        }
        m5402f(this, "webview", "webview.package", AbstractC1125G.m2226e0(c0911j, c0911j2, new C0911j("version", str3), new C0911j("versionCode", Long.valueOf(m5298a.f10838c)), new C0911j("lookup", "selected-provider-setting")), 8);
    }
}
