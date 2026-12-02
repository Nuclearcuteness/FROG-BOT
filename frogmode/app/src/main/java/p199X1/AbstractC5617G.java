package p199X1;

import android.app.UiModeManager;
import android.content.Context;
import android.database.DatabaseUtils;
import android.database.sqlite.SQLiteDatabase;
import android.graphics.Point;
import android.hardware.display.DisplayManager;
import android.media.AudioFormat;
import android.net.Uri;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.SparseArray;
import android.view.Display;
import android.view.WindowManager;
import com.google.android.gms.internal.cast.AbstractC6581D;
import java.io.Closeable;
import java.io.IOException;
import java.io.InputStream;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.nio.ByteOrder;
import java.nio.charset.StandardCharsets;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Formatter;
import java.util.GregorianCalendar;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.MissingResourceException;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.zip.DataFormatException;
import java.util.zip.Inflater;
import org.chromium.net.UrlRequest;
import p003A2.RunnableC0045N;
import p008B.AbstractC0203L;
import p018C0.C0428b;
import p055G2.RunnableC1237v;
import p123O2.AbstractC3243d;
import p129P.AbstractC3489c;
import p172U1.AbstractC4668T;
import p172U1.C4670V;
import p172U1.C4674Z;
import p172U1.C4676a0;
import p172U1.InterfaceC4684e0;
import p241b7.AbstractC6437i;
import p301i6.AbstractC8318Q;
import p304j$.util.DesugarTimeZone;
import p304j$.util.Objects;
import p312j6.AbstractC8942b;
import p321k6.AbstractC9475c;
import p339m6.C10173M;
import p339m6.EnumC10198w;
import p339m6.InterfaceC10195t;
import p339m6.InterfaceFutureC10167G;
import p442z0.AbstractC12295c;

/* renamed from: X1.G */
/* loaded from: classes.dex */
public abstract class AbstractC5617G {

    /* renamed from: a */
    public static final String f22445a;

    /* renamed from: b */
    public static final byte[] f22446b;

    /* renamed from: c */
    public static final long[] f22447c;

    /* renamed from: d */
    public static final Pattern f22448d;

    /* renamed from: e */
    public static final Pattern f22449e;

    /* renamed from: f */
    public static final Pattern f22450f;

    /* renamed from: g */
    public static final Pattern f22451g;

    /* renamed from: h */
    public static HashMap f22452h;

    /* renamed from: i */
    public static final String[] f22453i;

    /* renamed from: j */
    public static final String[] f22454j;

    /* renamed from: k */
    public static final int[] f22455k;

    /* renamed from: l */
    public static final int[] f22456l;

    /* renamed from: m */
    public static final int[] f22457m;

    static {
        int i8 = Build.VERSION.SDK_INT;
        String str = Build.DEVICE;
        String str2 = Build.MANUFACTURER;
        f22445a = str + ", " + Build.MODEL + ", " + str2 + ", " + i8;
        f22446b = new byte[0];
        f22447c = new long[0];
        f22448d = Pattern.compile("(\\d\\d\\d\\d)\\-(\\d\\d)\\-(\\d\\d)[Tt](\\d\\d):(\\d\\d):(\\d\\d)([\\.,](\\d+))?([Zz]|((\\+|\\-)(\\d?\\d):?(\\d\\d)))?");
        f22449e = Pattern.compile("^(-)?P(([0-9]*)Y)?(([0-9]*)M)?(([0-9]*)D)?(T(([0-9]*)H)?(([0-9]*)M)?(([0-9.]*)S)?)?$");
        f22450f = Pattern.compile("%([A-Fa-f0-9]{2})");
        f22451g = Pattern.compile("(?:.*\\.)?isml?(?:/(manifest(.*))?)?", 2);
        f22453i = new String[]{"alb", "sq", "arm", "hy", "baq", "eu", "bur", "my", "tib", "bo", "chi", "zh", "cze", "cs", "dut", "nl", "ger", "de", "gre", "el", "fre", "fr", "geo", "ka", "ice", "is", "mac", "mk", "mao", "mi", "may", "ms", "per", "fa", "rum", "ro", "scc", "hbs-srp", "slo", "sk", "wel", "cy", "id", "ms-ind", "iw", "he", "heb", "he", "ji", "yi", "arb", "ar-arb", "in", "ms-ind", "ind", "ms-ind", "nb", "no-nob", "nob", "no-nob", "nn", "no-nno", "nno", "no-nno", "tw", "ak-twi", "twi", "ak-twi", "bs", "hbs-bos", "bos", "hbs-bos", "hr", "hbs-hrv", "hrv", "hbs-hrv", "sr", "hbs-srp", "srp", "hbs-srp", "cmn", "zh-cmn", "hak", "zh-hak", "nan", "zh-nan", "hsn", "zh-hsn"};
        f22454j = new String[]{"i-lux", "lb", "i-hak", "zh-hak", "i-navajo", "nv", "no-bok", "no-nob", "no-nyn", "no-nno", "zh-guoyu", "zh-cmn", "zh-hakka", "zh-hak", "zh-min-nan", "zh-nan", "zh-xiang", "zh-hsn"};
        f22455k = new int[]{0, 79764919, 159529838, 222504665, 319059676, 398814059, 445009330, 507990021, 638119352, 583659535, 797628118, 726387553, 890018660, 835552979, 1015980042, 944750013, 1276238704, 1221641927, 1167319070, 1095957929, 1595256236, 1540665371, 1452775106, 1381403509, 1780037320, 1859660671, 1671105958, 1733955601, 2031960084, 2111593891, 1889500026, 1952343757, -1742489888, -1662866601, -1851683442, -1788833735, -1960329156, -1880695413, -2103051438, -2040207643, -1104454824, -1159051537, -1213636554, -1284997759, -1389417084, -1444007885, -1532160278, -1603531939, -734892656, -789352409, -575645954, -646886583, -952755380, -1007220997, -827056094, -898286187, -231047128, -151282273, -71779514, -8804623, -515967244, -436212925, -390279782, -327299027, 881225847, 809987520, 1023691545, 969234094, 662832811, 591600412, 771767749, 717299826, 311336399, 374308984, 453813921, 533576470, 25881363, 88864420, 134795389, 214552010, 2023205639, 2086057648, 1897238633, 1976864222, 1804852699, 1867694188, 1645340341, 1724971778, 1587496639, 1516133128, 1461550545, 1406951526, 1302016099, 1230646740, 1142491917, 1087903418, -1398421865, -1469785312, -1524105735, -1578704818, -1079922613, -1151291908, -1239184603, -1293773166, -1968362705, -1905510760, -2094067647, -2014441994, -1716953613, -1654112188, -1876203875, -1796572374, -525066777, -462094256, -382327159, -302564546, -206542021, -143559028, -97365931, -17609246, -960696225, -1031934488, -817968335, -872425850, -709327229, -780559564, -600130067, -654598054, 1762451694, 1842216281, 1619975040, 1682949687, 2047383090, 2127137669, 1938468188, 2001449195, 1325665622, 1271206113, 1183200824, 1111960463, 1543535498, 1489069629, 1434599652, 1363369299, 622672798, 568075817, 748617968, 677256519, 907627842, 853037301, 1067152940, 995781531, 51762726, 131386257, 177728840, 240578815, 269590778, 349224269, 429104020, 491947555, -248556018, -168932423, -122852000, -60002089, -500490030, -420856475, -341238852, -278395381, -685261898, -739858943, -559578920, -630940305, -1004286614, -1058877219, -845023740, -916395085, -1119974018, -1174433591, -1262701040, -1333941337, -1371866206, -1426332139, -1481064244, -1552294533, -1690935098, -1611170447, -1833673816, -1770699233, -2009983462, -1930228819, -2119160460, -2056179517, 1569362073, 1498123566, 1409854455, 1355396672, 1317987909, 1246755826, 1192025387, 1137557660, 2072149281, 2135122070, 1912620623, 1992383480, 1753615357, 1816598090, 1627664531, 1707420964, 295390185, 358241886, 404320391, 483945776, 43990325, 106832002, 186451547, 266083308, 932423249, 861060070, 1041341759, 986742920, 613929101, 542559546, 756411363, 701822548, -978770311, -1050133554, -869589737, -924188512, -693284699, -764654318, -550540341, -605129092, -475935807, -413084042, -366743377, -287118056, -257573603, -194731862, -114850189, -35218492, -1984365303, -1921392450, -2143631769, -2063868976, -1698919467, -1635936670, -1824608069, -1744851700, -1347415887, -1418654458, -1506661409, -1561119128, -1129027987, -1200260134, -1254728445, -1309196108};
        f22456l = new int[]{0, 4129, 8258, 12387, 16516, 20645, 24774, 28903, 33032, 37161, 41290, 45419, 49548, 53677, 57806, 61935};
        f22457m = new int[]{0, 7, 14, 9, 28, 27, 18, 21, 56, 63, 54, 49, 36, 35, 42, 45, 112, 119, 126, 121, 108, 107, 98, 101, 72, 79, 70, 65, 84, 83, 90, 93, 224, 231, 238, 233, 252, 251, 242, 245, 216, 223, 214, 209, 196, 195, 202, 205, 144, 151, 158, 153, 140, 139, 130, 133, 168, 175, 166, 161, 180, 179, 186, 189, 199, 192, 201, 206, 219, 220, 213, 210, 255, 248, 241, 246, 227, 228, 237, 234, 183, 176, 185, 190, 171, 172, 165, 162, 143, 136, 129, 134, 147, 148, 157, 154, 39, 32, 41, 46, 59, 60, 53, 50, 31, 24, 17, 22, 3, 4, 13, 10, 87, 80, 89, 94, 75, 76, 69, 66, 111, 104, 97, 102, 115, 116, 125, 122, 137, 142, 135, 128, 149, 146, 155, 156, 177, 182, 191, 184, 173, 170, 163, 164, 249, 254, 247, 240, 229, 226, 235, 236, 193, 198, 207, 200, 221, 218, 211, 212, 105, 110, 103, 96, 117, 114, 123, 124, 81, 86, 95, 88, 77, 74, 67, 68, 25, 30, 23, 16, 5, 2, 11, 12, 33, 38, 47, 40, 61, 58, 51, 52, 78, 73, 64, 71, 82, 85, 92, 91, 118, 113, 120, 127, 106, 109, 100, 99, 62, 57, 48, 55, 34, 37, 44, 43, 6, 1, 8, 15, 26, 29, 20, 19, 174, 169, 160, 167, 178, 181, 188, 187, 150, 145, 152, 159, 138, 141, 132, 131, 222, 217, 208, 215, 194, 197, 204, 203, 230, 225, 232, 239, 250, 253, 244, 243};
    }

    /* renamed from: A */
    public static Looper m9256A() {
        Looper myLooper = Looper.myLooper();
        return myLooper != null ? myLooper : Looper.getMainLooper();
    }

    /* renamed from: B */
    public static int m9257B(int i8) {
        if (i8 == 2 || i8 == 4) {
            return 6005;
        }
        if (i8 == 10) {
            return 6004;
        }
        if (i8 == 7) {
            return 6005;
        }
        if (i8 == 8) {
            return 6003;
        }
        switch (i8) {
            case AbstractC12295c.f51960e /* 15 */:
                return 6003;
            case 16:
            case 18:
                return 6005;
            case 17:
            case 19:
            case 20:
            case 21:
            case 22:
                return 6004;
            default:
                switch (i8) {
                    case 24:
                    case 25:
                    case 26:
                    case 27:
                    case 28:
                        return 6002;
                    default:
                        return 6006;
                }
        }
    }

    /* renamed from: C */
    public static int m9258C(String str) {
        String[] split;
        int length;
        int i8 = 0;
        if (str == null || (length = (split = str.split("_", -1)).length) < 2) {
            return 0;
        }
        String str2 = split[length - 1];
        boolean z8 = length >= 3 && "neg".equals(split[length - 2]);
        try {
            str2.getClass();
            i8 = Integer.parseInt(str2);
            if (z8) {
                return -i8;
            }
        } catch (NumberFormatException unused) {
        }
        return i8;
    }

    /* renamed from: D */
    public static String m9259D(int i8) {
        if (i8 == 0) {
            return "NO";
        }
        if (i8 == 1) {
            return "NO_UNSUPPORTED_TYPE";
        }
        if (i8 == 2) {
            return "NO_UNSUPPORTED_DRM";
        }
        if (i8 == 3) {
            return "NO_EXCEEDS_CAPABILITIES";
        }
        if (i8 == 4) {
            return "YES";
        }
        throw new IllegalStateException();
    }

    /* renamed from: E */
    public static long m9260E(float f8, long j8) {
        return f8 == 1.0f ? j8 : Math.round(j8 * f8);
    }

    /* renamed from: F */
    public static long m9261F(long j8) {
        return j8 == -9223372036854775807L ? System.currentTimeMillis() : SystemClock.elapsedRealtime() + j8;
    }

    /* renamed from: G */
    public static int m9262G(int i8, ByteOrder byteOrder) {
        if (i8 == 8) {
            return 3;
        }
        if (i8 == 16) {
            return byteOrder.equals(ByteOrder.LITTLE_ENDIAN) ? 2 : 268435456;
        }
        if (i8 == 24) {
            return byteOrder.equals(ByteOrder.LITTLE_ENDIAN) ? 21 : 1342177280;
        }
        if (i8 != 32) {
            return 0;
        }
        return byteOrder.equals(ByteOrder.LITTLE_ENDIAN) ? 22 : 1610612736;
    }

    /* renamed from: H */
    public static long m9263H(float f8, long j8) {
        return f8 == 1.0f ? j8 : Math.round(j8 / f8);
    }

    /* renamed from: I */
    public static String m9264I(StringBuilder sb, Formatter formatter, long j8) {
        long j9 = j8 == -9223372036854775807L ? 0L : j8;
        String str = j9 < 0 ? "-" : "";
        long abs = (Math.abs(j9) + 500) / 1000;
        long j10 = abs % 60;
        long j11 = (abs / 60) % 60;
        long j12 = abs / 3600;
        sb.setLength(0);
        return j12 > 0 ? formatter.format("%s%d:%02d:%02d", str, Long.valueOf(j12), Long.valueOf(j11), Long.valueOf(j10)).toString() : formatter.format("%s%02d:%02d", str, Long.valueOf(j11), Long.valueOf(j10)).toString();
    }

    /* renamed from: J */
    public static String m9265J(String str) {
        try {
            Class<?> cls = Class.forName("android.os.SystemProperties");
            return (String) cls.getMethod("get", String.class).invoke(cls, str);
        } catch (Exception e3) {
            AbstractC5622e.m9358e("Util", "Failed to read system property ".concat(str), e3);
            return null;
        }
    }

    /* renamed from: K */
    public static String m9266K(int i8) {
        switch (i8) {
            case -2:
                return "none";
            case -1:
                return "unknown";
            case 0:
                return "default";
            case 1:
                return "audio";
            case 2:
                return "video";
            case 3:
                return "text";
            case 4:
                return "image";
            case 5:
                return "metadata";
            case 6:
                return "camera motion";
            default:
                return i8 >= 10000 ? AbstractC0203L.m513n("custom (", i8, ")") : "?";
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x002a  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x002e A[RETURN] */
    /* renamed from: L */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean m9267L(InterfaceC4684e0 interfaceC4684e0) {
        boolean z8 = false;
        if (interfaceC4684e0 == null) {
            return false;
        }
        int mo5700b = interfaceC4684e0.mo5700b();
        if (mo5700b != 1 || !interfaceC4684e0.mo5680Q0(2)) {
            if (mo5700b == 4 && interfaceC4684e0.mo5680Q0(4)) {
                interfaceC4684e0.mo5691W();
            }
            if (interfaceC4684e0.mo5680Q0(1)) {
                return z8;
            }
            interfaceC4684e0.mo5712h();
            return true;
        }
        interfaceC4684e0.mo5702c();
        z8 = true;
        if (interfaceC4684e0.mo5680Q0(1)) {
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
     */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00e1 A[RETURN] */
    /* renamed from: M */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static int m9268M(Uri uri, String str) {
        int i8;
        if (str == null) {
            String scheme = uri.getScheme();
            if (scheme == null || (!AbstractC6581D.m11792q("rtsp", scheme) && !AbstractC6581D.m11792q("rtspt", scheme))) {
                String lastPathSegment = uri.getLastPathSegment();
                if (lastPathSegment != null) {
                    int lastIndexOf = lastPathSegment.lastIndexOf(46);
                    if (lastIndexOf >= 0) {
                        String m11801z = AbstractC6581D.m11801z(lastPathSegment.substring(lastIndexOf + 1));
                        m11801z.getClass();
                        switch (m11801z) {
                            case "ism":
                            case "isml":
                                i8 = 1;
                                break;
                            case "mpd":
                                i8 = 0;
                                break;
                            case "m3u8":
                                i8 = 2;
                                break;
                            default:
                                i8 = 4;
                                break;
                        }
                        if (i8 != 4) {
                            return i8;
                        }
                    }
                    String path = uri.getPath();
                    path.getClass();
                    Matcher matcher = f22451g.matcher(path);
                    if (matcher.matches()) {
                        String group = matcher.group(2);
                        if (group != null) {
                            if (!group.contains("format=mpd-time-csf")) {
                                if (group.contains("format=m3u8-aapl")) {
                                    return 2;
                                }
                            }
                            return 0;
                        }
                        return 1;
                    }
                }
                return 4;
            }
            return 3;
        }
        switch (str.hashCode()) {
            case -979127466:
                if (str.equals("application/x-mpegURL")) {
                    break;
                }
                break;
            case -156749520:
                if (str.equals("application/vnd.ms-sstr+xml")) {
                    break;
                }
                break;
            case 64194685:
                if (str.equals("application/dash+xml")) {
                    break;
                }
                break;
            case 1154777587:
                if (str.equals("application/x-rtsp")) {
                    break;
                }
                break;
        }
        /*  JADX ERROR: Method code generation error
            java.lang.NullPointerException: Switch insn not found in header
            	at java.base/java.util.Objects.requireNonNull(Objects.java:259)
            	at jadx.core.codegen.RegionGen.makeSwitch(RegionGen.java:246)
            	at jadx.core.dex.regions.SwitchRegion.generate(SwitchRegion.java:84)
            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
            	at jadx.core.dex.regions.Region.generate(Region.java:35)
            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
            	at jadx.core.dex.regions.Region.generate(Region.java:35)
            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
            	at jadx.core.dex.regions.Region.generate(Region.java:35)
            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
            	at jadx.core.codegen.MethodGen.addRegionInsns(MethodGen.java:297)
            	at jadx.core.codegen.MethodGen.addInstructions(MethodGen.java:276)
            	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:406)
            	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:335)
            	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$3(ClassGen.java:301)
            	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(ForEachOps.java:184)
            	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
            	at java.base/java.util.stream.SortedOps$RefSortingSink.end(SortedOps.java:395)
            	at java.base/java.util.stream.Sink$ChainedReference.end(Sink.java:261)
            */
        /*
            Method dump skipped, instructions count: 286
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p199X1.AbstractC5617G.m9268M(android.net.Uri, java.lang.String):int");
    }

    /* renamed from: N */
    public static boolean m9269N(C5642y c5642y, C5642y c5642y2, Inflater inflater) {
        if (c5642y.m9410a() == 0) {
            return false;
        }
        if (c5642y2.m9411b() < c5642y.m9410a()) {
            c5642y2.m9412d(c5642y.m9410a() * 2);
        }
        if (inflater == null) {
            inflater = new Inflater();
        }
        inflater.setInput(c5642y.m9413e(), c5642y.m9414f(), c5642y.m9410a());
        int i8 = 0;
        while (true) {
            try {
                i8 += inflater.inflate(c5642y2.m9413e(), i8, c5642y2.m9411b() - i8);
                if (!inflater.finished()) {
                    if (inflater.needsDictionary() || inflater.needsInput()) {
                        break;
                    }
                    if (i8 == c5642y2.m9411b()) {
                        c5642y2.m9412d(c5642y2.m9411b() * 2);
                    }
                } else {
                    c5642y2.m9407M(i8);
                    inflater.reset();
                    return true;
                }
            } catch (DataFormatException unused) {
                return false;
            } finally {
                inflater.reset();
            }
        }
        return false;
    }

    /* renamed from: O */
    public static boolean m9270O(int i8) {
        return i8 == 3 || i8 == 2 || i8 == 268435456 || i8 == 21 || i8 == 1342177280 || i8 == 22 || i8 == 1610612736 || i8 == 4;
    }

    /* renamed from: P */
    public static boolean m9271P(Context context) {
        int i8 = Build.VERSION.SDK_INT;
        if (i8 < 29 || context.getApplicationInfo().targetSdkVersion < 29) {
            return true;
        }
        if (i8 == 30) {
            String str = Build.MODEL;
            if (AbstractC6581D.m11792q(str, "moto g(20)") || AbstractC6581D.m11792q(str, "rmx3231")) {
                return true;
            }
        }
        return i8 == 34 && AbstractC6581D.m11792q(Build.MODEL, "sm-x200");
    }

    /* renamed from: Q */
    public static boolean m9272Q(int i8) {
        return i8 == 10 || i8 == 13;
    }

    /* renamed from: R */
    public static boolean m9273R() {
        String m11801z = AbstractC6581D.m11801z(Build.DEVICE);
        return m11801z.contains("emulator") || m11801z.contains("emu64a") || m11801z.contains("emu64x") || m11801z.contains("generic");
    }

    /* renamed from: S */
    public static boolean m9274S(Context context) {
        UiModeManager uiModeManager = (UiModeManager) context.getApplicationContext().getSystemService("uimode");
        return uiModeManager != null && uiModeManager.getCurrentModeType() == 4;
    }

    /* renamed from: T */
    public static String m9275T(Context context, String str) {
        InputStream inputStream = null;
        try {
            inputStream = context.getAssets().open(str);
            return m9311q(AbstractC8942b.m14911b(inputStream));
        } finally {
            m9294g(inputStream);
        }
    }

    /* renamed from: U */
    public static void m9276U(ArrayList arrayList, int i8, int i9, int i10) {
        ArrayDeque arrayDeque = new ArrayDeque();
        for (int i11 = (i9 - i8) - 1; i11 >= 0; i11--) {
            arrayDeque.addFirst(arrayList.remove(i8 + i11));
        }
        arrayList.addAll(Math.min(i10, arrayList.size()), arrayDeque);
    }

    /* renamed from: V */
    public static long m9277V(long j8) {
        return (j8 == -9223372036854775807L || j8 == Long.MIN_VALUE) ? j8 : j8 * 1000;
    }

    /* renamed from: W */
    public static String m9278W(String str) {
        if (str == null) {
            return null;
        }
        String replace = str.replace('_', '-');
        if (!replace.isEmpty() && !replace.equals("und")) {
            str = replace;
        }
        String m11801z = AbstractC6581D.m11801z(str);
        int i8 = 0;
        String str2 = m11801z.split("-", 2)[0];
        if (f22452h == null) {
            String[] iSOLanguages = Locale.getISOLanguages();
            int length = iSOLanguages.length;
            String[] strArr = f22453i;
            HashMap hashMap = new HashMap(length + strArr.length);
            for (String str3 : iSOLanguages) {
                try {
                    String iSO3Language = new Locale(str3).getISO3Language();
                    if (!TextUtils.isEmpty(iSO3Language)) {
                        hashMap.put(iSO3Language, str3);
                    }
                } catch (MissingResourceException unused) {
                }
            }
            for (int i9 = 0; i9 < strArr.length; i9 += 2) {
                hashMap.put(strArr[i9], strArr[i9 + 1]);
            }
            f22452h = hashMap;
        }
        String str4 = (String) f22452h.get(str2);
        if (str4 != null) {
            m11801z = str4 + m11801z.substring(str2.length());
            str2 = str4;
        }
        if (!"no".equals(str2) && !"i".equals(str2) && !"zh".equals(str2)) {
            return m11801z;
        }
        while (true) {
            String[] strArr2 = f22454j;
            if (i8 >= strArr2.length) {
                return m11801z;
            }
            if (m11801z.startsWith(strArr2[i8])) {
                return strArr2[i8 + 1] + m11801z.substring(strArr2[i8].length());
            }
            i8 += 2;
        }
    }

    /* renamed from: X */
    public static Object[] m9279X(int i8, Object[] objArr) {
        AbstractC3489c.m6489z(i8 <= objArr.length);
        return Arrays.copyOf(objArr, i8);
    }

    /* renamed from: Y */
    public static long m9280Y(String str) {
        Matcher matcher = f22448d.matcher(str);
        if (!matcher.matches()) {
            throw C4670V.m7743a(null, "Invalid date/time format: " + str);
        }
        int i8 = 0;
        if (matcher.group(9) != null && !matcher.group(9).equalsIgnoreCase("Z")) {
            i8 = Integer.parseInt(matcher.group(13)) + (Integer.parseInt(matcher.group(12)) * 60);
            if ("-".equals(matcher.group(11))) {
                i8 *= -1;
            }
        }
        GregorianCalendar gregorianCalendar = new GregorianCalendar(DesugarTimeZone.getTimeZone("GMT"));
        gregorianCalendar.clear();
        gregorianCalendar.set(Integer.parseInt(matcher.group(1)), Integer.parseInt(matcher.group(2)) - 1, Integer.parseInt(matcher.group(3)), Integer.parseInt(matcher.group(4)), Integer.parseInt(matcher.group(5)), Integer.parseInt(matcher.group(6)));
        if (!TextUtils.isEmpty(matcher.group(8))) {
            gregorianCalendar.set(14, new BigDecimal("0." + matcher.group(8)).movePointRight(3).intValue());
        }
        long timeInMillis = gregorianCalendar.getTimeInMillis();
        return i8 != 0 ? timeInMillis - (i8 * 60000) : timeInMillis;
    }

    /* renamed from: Z */
    public static float m9281Z(long j8, long j9) {
        if (j9 == 0 || j8 != j9) {
            return (j8 / j9) * 100.0f;
        }
        return 100.0f;
    }

    /* renamed from: a */
    public static int m9282a(long[] jArr, long j8, boolean z8) {
        int i8;
        int binarySearch = Arrays.binarySearch(jArr, j8);
        if (binarySearch < 0) {
            return ~binarySearch;
        }
        while (true) {
            i8 = binarySearch + 1;
            if (i8 >= jArr.length || jArr[i8] != j8) {
                break;
            }
            binarySearch = i8;
        }
        return z8 ? binarySearch : i8;
    }

    /* renamed from: a0 */
    public static int m9283a0(long j8, long j9) {
        long m11798w = AbstractC6581D.m11798w(j8, 100L);
        return AbstractC6437i.m11050z((m11798w == Long.MAX_VALUE || m11798w == Long.MIN_VALUE) ? j8 / (j9 / 100) : m11798w / j9);
    }

    /* renamed from: b */
    public static int m9284b(C0428b c0428b, long j8) {
        int m1023m = c0428b.m1023m() - 1;
        int i8 = 0;
        while (i8 <= m1023m) {
            int i9 = (i8 + m1023m) >>> 1;
            if (c0428b.m1016f(i9) < j8) {
                i8 = i9 + 1;
            } else {
                m1023m = i9 - 1;
            }
        }
        int i10 = m1023m + 1;
        if (i10 < c0428b.m1023m() && c0428b.m1016f(i10) == j8) {
            return i10;
        }
        if (m1023m == -1) {
            return 0;
        }
        return m1023m;
    }

    /* renamed from: b0 */
    public static void m9285b0(Handler handler, Runnable runnable) {
        Looper looper = handler.getLooper();
        if (looper.getThread().isAlive()) {
            if (looper == Looper.myLooper()) {
                runnable.run();
            } else {
                handler.post(runnable);
            }
        }
    }

    /* renamed from: c */
    public static int m9286c(AbstractC8318Q abstractC8318Q, Long l8, boolean z8) {
        int i8;
        int binarySearch = Collections.binarySearch(abstractC8318Q, l8);
        if (binarySearch < 0) {
            i8 = -(binarySearch + 2);
        } else {
            while (true) {
                int i9 = binarySearch - 1;
                if (i9 < 0 || ((Comparable) abstractC8318Q.get(i9)).compareTo(l8) != 0) {
                    break;
                }
                binarySearch = i9;
            }
            i8 = binarySearch;
        }
        return z8 ? Math.max(0, i8) : i8;
    }

    /* renamed from: c0 */
    public static void m9287c0(int i8, int i9, List list) {
        if (i8 < 0 || i9 > list.size() || i8 > i9) {
            throw new IllegalArgumentException();
        }
        if (i8 != i9) {
            list.subList(i8, i9).clear();
        }
    }

    /* renamed from: d */
    public static int m9288d(int[] iArr, int i8, boolean z8, boolean z9) {
        int i9;
        int i10;
        int binarySearch = Arrays.binarySearch(iArr, i8);
        if (binarySearch < 0) {
            i10 = -(binarySearch + 2);
        } else {
            while (true) {
                i9 = binarySearch - 1;
                if (i9 < 0 || iArr[i9] != i8) {
                    break;
                }
                binarySearch = i9;
            }
            i10 = z8 ? binarySearch : i9;
        }
        return z9 ? Math.max(0, i10) : i10;
    }

    /* renamed from: d0 */
    public static long m9289d0(int i8, long j8) {
        return m9293f0(j8, 1000000L, i8, RoundingMode.DOWN);
    }

    /* renamed from: e */
    public static int m9290e(long[] jArr, long j8, boolean z8) {
        int i8;
        int binarySearch = Arrays.binarySearch(jArr, j8);
        if (binarySearch < 0) {
            i8 = -(binarySearch + 2);
        } else {
            while (true) {
                int i9 = binarySearch - 1;
                if (i9 < 0 || jArr[i9] != j8) {
                    break;
                }
                binarySearch = i9;
            }
            i8 = binarySearch;
        }
        return z8 ? Math.max(0, i8) : i8;
    }

    /* renamed from: e0 */
    public static void m9291e0(long[] jArr, long j8) {
        long j9;
        RoundingMode roundingMode = RoundingMode.DOWN;
        int i8 = 0;
        if (j8 >= 1000000 && j8 % 1000000 == 0) {
            long m11791p = AbstractC6581D.m11791p(j8, 1000000L, RoundingMode.UNNECESSARY);
            while (i8 < jArr.length) {
                jArr[i8] = AbstractC6581D.m11791p(jArr[i8], m11791p, roundingMode);
                i8++;
            }
            return;
        }
        if (j8 < 1000000 && 1000000 % j8 == 0) {
            long m11791p2 = AbstractC6581D.m11791p(1000000L, j8, RoundingMode.UNNECESSARY);
            while (i8 < jArr.length) {
                jArr[i8] = AbstractC6581D.m11798w(jArr[i8], m11791p2);
                i8++;
            }
            return;
        }
        int i9 = 0;
        while (i9 < jArr.length) {
            long j10 = jArr[i9];
            if (j10 != 0) {
                if (j8 >= j10 && j8 % j10 == 0) {
                    jArr[i9] = AbstractC6581D.m11791p(1000000L, AbstractC6581D.m11791p(j8, j10, RoundingMode.UNNECESSARY), roundingMode);
                } else if (j8 >= j10 || j10 % j8 != 0) {
                    j9 = j8;
                    jArr[i9] = m9295g0(j10, 1000000L, j9, roundingMode);
                    i9++;
                    j8 = j9;
                } else {
                    jArr[i9] = AbstractC6581D.m11798w(1000000L, AbstractC6581D.m11791p(j10, j8, RoundingMode.UNNECESSARY));
                }
            }
            j9 = j8;
            i9++;
            j8 = j9;
        }
    }

    /* renamed from: f */
    public static int m9292f(int i8, int i9) {
        return ((i8 + i9) - 1) / i9;
    }

    /* renamed from: f0 */
    public static long m9293f0(long j8, long j9, long j10, RoundingMode roundingMode) {
        if (j8 == 0 || j9 == 0) {
            return 0L;
        }
        return (j10 < j9 || j10 % j9 != 0) ? (j10 >= j9 || j9 % j10 != 0) ? (j10 < j8 || j10 % j8 != 0) ? (j10 >= j8 || j8 % j10 != 0) ? m9295g0(j8, j9, j10, roundingMode) : AbstractC6581D.m11798w(j9, AbstractC6581D.m11791p(j8, j10, RoundingMode.UNNECESSARY)) : AbstractC6581D.m11791p(j9, AbstractC6581D.m11791p(j10, j8, RoundingMode.UNNECESSARY), roundingMode) : AbstractC6581D.m11798w(j8, AbstractC6581D.m11791p(j9, j10, RoundingMode.UNNECESSARY)) : AbstractC6581D.m11791p(j8, AbstractC6581D.m11791p(j10, j9, RoundingMode.UNNECESSARY), roundingMode);
    }

    /* renamed from: g */
    public static void m9294g(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (IOException unused) {
            }
        }
    }

    /* renamed from: g0 */
    public static long m9295g0(long j8, long j9, long j10, RoundingMode roundingMode) {
        long m11798w = AbstractC6581D.m11798w(j8, j9);
        if (m11798w != Long.MAX_VALUE && m11798w != Long.MIN_VALUE) {
            return AbstractC6581D.m11791p(m11798w, j10, roundingMode);
        }
        long m11793r = AbstractC6581D.m11793r(Math.abs(j9), Math.abs(j10));
        RoundingMode roundingMode2 = RoundingMode.UNNECESSARY;
        long m11791p = AbstractC6581D.m11791p(j9, m11793r, roundingMode2);
        long m11791p2 = AbstractC6581D.m11791p(j10, m11793r, roundingMode2);
        long m11793r2 = AbstractC6581D.m11793r(Math.abs(j8), Math.abs(m11791p2));
        long m11791p3 = AbstractC6581D.m11791p(j8, m11793r2, roundingMode2);
        long m11791p4 = AbstractC6581D.m11791p(m11791p2, m11793r2, roundingMode2);
        long m11798w2 = AbstractC6581D.m11798w(m11791p3, m11791p);
        if (m11798w2 != Long.MAX_VALUE && m11798w2 != Long.MIN_VALUE) {
            return AbstractC6581D.m11791p(m11798w2, m11791p4, roundingMode);
        }
        double d8 = m11791p3 * (m11791p / m11791p4);
        if (d8 > 9.223372036854776E18d) {
            return Long.MAX_VALUE;
        }
        if (d8 < -9.223372036854776E18d) {
            return Long.MIN_VALUE;
        }
        return AbstractC9475c.m15728d(d8, roundingMode);
    }

    /* renamed from: h */
    public static float m9296h(float f8, float f9, float f10) {
        return Math.max(f9, Math.min(f8, f10));
    }

    /* renamed from: h0 */
    public static boolean m9297h0(InterfaceC4684e0 interfaceC4684e0, boolean z8) {
        return interfaceC4684e0 == null || !interfaceC4684e0.mo5653D() || interfaceC4684e0.mo5700b() == 1 || interfaceC4684e0.mo5700b() == 4 || !(!z8 || interfaceC4684e0.mo5723m0() == 0 || interfaceC4684e0.mo5723m0() == 4);
    }

    /* renamed from: i */
    public static int m9298i(int i8, int i9, int i10) {
        return Math.max(i9, Math.min(i8, i10));
    }

    /* renamed from: i0 */
    public static String[] m9299i0(String str) {
        return TextUtils.isEmpty(str) ? new String[0] : str.trim().split("(\\s*,\\s*)", -1);
    }

    /* renamed from: j */
    public static long m9300j(long j8, long j9, long j10) {
        return Math.max(j9, Math.min(j8, j10));
    }

    /* renamed from: j0 */
    public static boolean m9301j0(SQLiteDatabase sQLiteDatabase, String str) {
        return DatabaseUtils.queryNumEntries(sQLiteDatabase, "sqlite_master", "tbl_name = ?", new String[]{str}) > 0;
    }

    /* renamed from: k */
    public static boolean m9302k(SparseArray sparseArray, int i8) {
        return sparseArray.indexOfKey(i8) >= 0;
    }

    /* renamed from: k0 */
    public static String m9303k0(byte[] bArr) {
        StringBuilder sb = new StringBuilder(bArr.length * 2);
        for (int i8 = 0; i8 < bArr.length; i8++) {
            sb.append(Character.forDigit((bArr[i8] >> 4) & 15, 16));
            sb.append(Character.forDigit(bArr[i8] & 15, 16));
        }
        return sb.toString();
    }

    /* renamed from: l */
    public static boolean m9304l(Object[] objArr, Object obj) {
        for (Object obj2 : objArr) {
            if (Objects.equals(obj2, obj)) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: l0 */
    public static C10173M m9305l0(InterfaceFutureC10167G interfaceFutureC10167G, InterfaceC10195t interfaceC10195t) {
        C10173M m16274r = C10173M.m16274r();
        RunnableC0045N runnableC0045N = new RunnableC0045N(m16274r, 19, interfaceFutureC10167G);
        EnumC10198w enumC10198w = EnumC10198w.f43564m;
        m16274r.mo11832c(runnableC0045N, enumC10198w);
        interfaceFutureC10167G.mo11832c(new RunnableC1237v(interfaceFutureC10167G, m16274r, interfaceC10195t, 8), enumC10198w);
        return m16274r;
    }

    /* renamed from: m */
    public static int m9306m(int i8, int i9, int i10, byte[] bArr) {
        while (i8 < i9) {
            i10 = f22455k[((i10 >>> 24) ^ (bArr[i8] & 255)) & 255] ^ (i10 << 8);
            i8++;
        }
        return i10;
    }

    /* renamed from: m0 */
    public static long m9307m0(long j8) {
        return (j8 == -9223372036854775807L || j8 == Long.MIN_VALUE) ? j8 : j8 / 1000;
    }

    /* renamed from: n */
    public static Handler m9308n(Handler.Callback callback) {
        Looper myLooper = Looper.myLooper();
        AbstractC3489c.m6427G(myLooper);
        return new Handler(myLooper, callback);
    }

    /* renamed from: o */
    public static Handler m9309o(Handler.Callback callback) {
        return new Handler(m9256A(), callback);
    }

    /* renamed from: p */
    public static long m9310p(int i8, long j8) {
        return m9293f0(j8, i8, 1000000L, RoundingMode.UP);
    }

    /* renamed from: q */
    public static String m9311q(byte[] bArr) {
        return new String(bArr, StandardCharsets.UTF_8);
    }

    /* renamed from: r */
    public static int m9312r(int i8) {
        if (i8 == 30) {
            return 34;
        }
        switch (i8) {
            case 2:
            case 3:
                return 3;
            case 4:
            case 5:
            case 6:
                return 21;
            case 7:
            case 8:
                return 23;
            case 9:
            case 10:
            case 11:
            case UrlRequest.Status.SENDING_REQUEST /* 12 */:
                return 28;
            default:
                switch (i8) {
                    case UrlRequest.Status.READING_RESPONSE /* 14 */:
                        return 25;
                    case AbstractC12295c.f51960e /* 15 */:
                    case 16:
                    case 17:
                    case 18:
                        return 28;
                    default:
                        switch (i8) {
                            case 20:
                                return 30;
                            case 21:
                            case 22:
                                return 31;
                            default:
                                return Integer.MAX_VALUE;
                        }
                }
        }
    }

    /* renamed from: s */
    public static AudioFormat m9313s(int i8, int i9, int i10) {
        return new AudioFormat.Builder().setSampleRate(i8).setChannelMask(i9).setEncoding(i10).build();
    }

    /* renamed from: t */
    public static int m9314t(int i8) {
        if (i8 == 10) {
            return Build.VERSION.SDK_INT >= 32 ? 737532 : 6396;
        }
        if (i8 == 12) {
            return 743676;
        }
        if (i8 == 24) {
            return Build.VERSION.SDK_INT >= 32 ? 67108860 : 0;
        }
        switch (i8) {
            case 1:
                return 4;
            case 2:
                return 12;
            case 3:
                return 28;
            case 4:
                return 204;
            case 5:
                return 220;
            case 6:
                return 252;
            case 7:
                return 1276;
            case 8:
                return 6396;
            default:
                return 0;
        }
    }

    /* renamed from: u */
    public static C4676a0 m9315u(AbstractC3243d abstractC3243d, C4676a0 c4676a0) {
        boolean mo5732r = abstractC3243d.mo5732r();
        boolean mo5674N0 = abstractC3243d.mo5674N0();
        boolean m5740v = abstractC3243d.m5740v();
        boolean m5698a = abstractC3243d.m5698a();
        boolean mo5690V0 = abstractC3243d.mo5690V0();
        boolean mo5682R0 = abstractC3243d.mo5682R0();
        boolean m7797p = abstractC3243d.mo5733r0().m7797p();
        C4674Z c4674z = new C4674Z();
        c4674z.m7750a(c4676a0);
        boolean z8 = !mo5732r;
        c4674z.m7751b(4, z8);
        c4674z.m7751b(5, mo5674N0 && !mo5732r);
        c4674z.m7751b(6, m5740v && !mo5732r);
        c4674z.m7751b(7, !m7797p && (m5740v || !mo5690V0 || mo5674N0) && !mo5732r);
        c4674z.m7751b(8, m5698a && !mo5732r);
        c4674z.m7751b(9, !m7797p && (m5698a || (mo5690V0 && mo5682R0)) && !mo5732r);
        c4674z.m7751b(10, z8);
        c4674z.m7751b(11, mo5674N0 && !mo5732r);
        c4674z.m7751b(12, mo5674N0 && !mo5732r);
        return c4674z.m7752c();
    }

    /* renamed from: v */
    public static int m9316v(int i8) {
        if (i8 != 2) {
            if (i8 == 3) {
                return 1;
            }
            if (i8 != 4) {
                if (i8 != 21) {
                    if (i8 != 22) {
                        if (i8 != 268435456) {
                            if (i8 != 1342177280) {
                                if (i8 != 1610612736) {
                                    throw new IllegalArgumentException();
                                }
                            }
                        }
                    }
                }
                return 3;
            }
            return 4;
        }
        return 2;
    }

    /* renamed from: w */
    public static byte[] m9317w(String str) {
        int length = str.length() / 2;
        byte[] bArr = new byte[length];
        for (int i8 = 0; i8 < length; i8++) {
            int i9 = i8 * 2;
            bArr[i8] = (byte) (Character.digit(str.charAt(i9 + 1), 16) + (Character.digit(str.charAt(i9), 16) << 4));
        }
        return bArr;
    }

    /* renamed from: x */
    public static int m9318x(int i8, String str) {
        int i9 = 0;
        for (String str2 : m9299i0(str)) {
            if (i8 == AbstractC4668T.m7735j(str2)) {
                i9++;
            }
        }
        return i9;
    }

    /* renamed from: y */
    public static String m9319y(int i8, String str) {
        String[] m9299i0 = m9299i0(str);
        if (m9299i0.length == 0) {
            return null;
        }
        StringBuilder sb = new StringBuilder();
        for (String str2 : m9299i0) {
            if (i8 == AbstractC4668T.m7735j(str2)) {
                if (sb.length() > 0) {
                    sb.append(",");
                }
                sb.append(str2);
            }
        }
        if (sb.length() > 0) {
            return sb.toString();
        }
        return null;
    }

    /* renamed from: z */
    public static Point m9320z(Context context) {
        Display.Mode mode;
        int physicalWidth;
        int physicalHeight;
        DisplayManager displayManager = (DisplayManager) context.getSystemService("display");
        Display display = displayManager != null ? displayManager.getDisplay(0) : null;
        if (display == null) {
            WindowManager windowManager = (WindowManager) context.getSystemService("window");
            windowManager.getClass();
            display = windowManager.getDefaultDisplay();
        }
        if (display.getDisplayId() == 0 && m9274S(context)) {
            String m9265J = Build.VERSION.SDK_INT < 28 ? m9265J("sys.display-size") : m9265J("vendor.display-size");
            if (!TextUtils.isEmpty(m9265J)) {
                try {
                    String[] split = m9265J.trim().split("x", -1);
                    if (split.length == 2) {
                        int parseInt = Integer.parseInt(split[0]);
                        int parseInt2 = Integer.parseInt(split[1]);
                        if (parseInt > 0 && parseInt2 > 0) {
                            return new Point(parseInt, parseInt2);
                        }
                    }
                } catch (NumberFormatException unused) {
                }
                AbstractC5622e.m9357d("Util", "Invalid display size: " + m9265J);
            }
            if ("Sony".equals(Build.MANUFACTURER) && Build.MODEL.startsWith("BRAVIA") && context.getPackageManager().hasSystemFeature("com.sony.dtv.hardware.panel.qfhd")) {
                return new Point(3840, 2160);
            }
        }
        Point point = new Point();
        if (Build.VERSION.SDK_INT < 23) {
            display.getRealSize(point);
            return point;
        }
        mode = display.getMode();
        physicalWidth = mode.getPhysicalWidth();
        point.x = physicalWidth;
        physicalHeight = mode.getPhysicalHeight();
        point.y = physicalHeight;
        return point;
    }
}
