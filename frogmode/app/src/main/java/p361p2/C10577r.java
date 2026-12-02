package p361p2;

import android.net.Uri;
import android.text.TextUtils;
import android.util.Base64;
import fr.acinq.secp256k1.Secp256k1CFunctions;
import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.math.BigDecimal;
import java.nio.charset.StandardCharsets;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.UUID;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import p037E2.InterfaceC0736r;
import p129P.AbstractC3489c;
import p172U1.AbstractC4668T;
import p172U1.AbstractC4687g;
import p172U1.C4667S;
import p172U1.C4670V;
import p172U1.C4699m;
import p172U1.C4701n;
import p172U1.C4709r;
import p172U1.C4711s;
import p188W.AbstractC5147m;
import p199X1.AbstractC5617G;
import p199X1.AbstractC5619b;
import p199X1.AbstractC5622e;
import p246c3.AbstractC6486p;
import p301i6.AbstractC8318Q;
import p301i6.AbstractC8367u;
import p335m2.C10127h;
import p344n2.C10288r;
import p344n2.C10289s;

/* renamed from: p2.r */
/* loaded from: classes3.dex */
public final class C10577r implements InterfaceC0736r {

    /* renamed from: m */
    public final C10574o f44939m;

    /* renamed from: n */
    public final C10571l f44940n;

    /* renamed from: o */
    public static final Pattern f44915o = Pattern.compile("AVERAGE-BANDWIDTH=(\\d+)\\b");

    /* renamed from: p */
    public static final Pattern f44917p = Pattern.compile("VIDEO=\"((?:.|\f)+?)\"");

    /* renamed from: q */
    public static final Pattern f44919q = Pattern.compile("AUDIO=\"((?:.|\f)+?)\"");

    /* renamed from: r */
    public static final Pattern f44921r = Pattern.compile("SUBTITLES=\"((?:.|\f)+?)\"");

    /* renamed from: s */
    public static final Pattern f44923s = Pattern.compile("CLOSED-CAPTIONS=\"((?:.|\f)+?)\"");

    /* renamed from: t */
    public static final Pattern f44925t = Pattern.compile("[^-]BANDWIDTH=(\\d+)\\b");

    /* renamed from: u */
    public static final Pattern f44927u = Pattern.compile("CHANNELS=\"((?:.|\f)+?)\"");

    /* renamed from: v */
    public static final Pattern f44929v = Pattern.compile("VIDEO-RANGE=(SDR|PQ|HLG)");

    /* renamed from: w */
    public static final Pattern f44931w = Pattern.compile("CODECS=\"((?:.|\f)+?)\"");

    /* renamed from: x */
    public static final Pattern f44933x = Pattern.compile("SUPPLEMENTAL-CODECS=\"((?:.|\f)+?)\"");

    /* renamed from: y */
    public static final Pattern f44935y = Pattern.compile("RESOLUTION=(\\d+x\\d+)");

    /* renamed from: z */
    public static final Pattern f44937z = Pattern.compile("FRAME-RATE=([\\d\\.]+)\\b");

    /* renamed from: A */
    public static final Pattern f44867A = Pattern.compile("#EXT-X-TARGETDURATION:(\\d+)\\b");

    /* renamed from: B */
    public static final Pattern f44869B = Pattern.compile("DURATION=([\\d\\.]+)\\b");

    /* renamed from: C */
    public static final Pattern f44871C = Pattern.compile("[:,]DURATION=([\\d\\.]+)\\b");

    /* renamed from: D */
    public static final Pattern f44873D = Pattern.compile("PART-TARGET=([\\d\\.]+)\\b");

    /* renamed from: E */
    public static final Pattern f44875E = Pattern.compile("#EXT-X-VERSION:(\\d+)\\b");

    /* renamed from: F */
    public static final Pattern f44877F = Pattern.compile("#EXT-X-PLAYLIST-TYPE:(.+)\\b");

    /* renamed from: G */
    public static final Pattern f44879G = Pattern.compile("CAN-SKIP-UNTIL=([\\d\\.]+)\\b");

    /* renamed from: H */
    public static final Pattern f44881H = m17087a("CAN-SKIP-DATERANGES");

    /* renamed from: I */
    public static final Pattern f44883I = Pattern.compile("SKIPPED-SEGMENTS=(\\d+)\\b");

    /* renamed from: J */
    public static final Pattern f44884J = Pattern.compile("[:|,]HOLD-BACK=([\\d\\.]+)\\b");

    /* renamed from: K */
    public static final Pattern f44885K = Pattern.compile("PART-HOLD-BACK=([\\d\\.]+)\\b");

    /* renamed from: L */
    public static final Pattern f44886L = m17087a("CAN-BLOCK-RELOAD");

    /* renamed from: M */
    public static final Pattern f44887M = Pattern.compile("#EXT-X-MEDIA-SEQUENCE:(\\d+)\\b");

    /* renamed from: N */
    public static final Pattern f44888N = Pattern.compile("#EXTINF:([\\d\\.]+)\\b");

    /* renamed from: O */
    public static final Pattern f44889O = Pattern.compile("#EXTINF:[\\d\\.]+\\b,(.+)");

    /* renamed from: P */
    public static final Pattern f44890P = Pattern.compile("LAST-MSN=(\\d+)\\b");

    /* renamed from: Q */
    public static final Pattern f44891Q = Pattern.compile("LAST-PART=(\\d+)\\b");

    /* renamed from: R */
    public static final Pattern f44892R = Pattern.compile("TIME-OFFSET=(-?[\\d\\.]+)\\b");

    /* renamed from: S */
    public static final Pattern f44893S = Pattern.compile("#EXT-X-BYTERANGE:(\\d+(?:@\\d+)?)\\b");

    /* renamed from: T */
    public static final Pattern f44894T = Pattern.compile("BYTERANGE=\"(\\d+(?:@\\d+)?)\\b\"");

    /* renamed from: U */
    public static final Pattern f44895U = Pattern.compile("BYTERANGE-START=(\\d+)\\b");

    /* renamed from: V */
    public static final Pattern f44896V = Pattern.compile("BYTERANGE-LENGTH=(\\d+)\\b");

    /* renamed from: W */
    public static final Pattern f44897W = Pattern.compile("METHOD=(NONE|AES-128|SAMPLE-AES|SAMPLE-AES-CENC|SAMPLE-AES-CTR)\\s*(?:,|$)");

    /* renamed from: X */
    public static final Pattern f44898X = Pattern.compile("KEYFORMAT=\"((?:.|\f)+?)\"");

    /* renamed from: Y */
    public static final Pattern f44899Y = Pattern.compile("KEYFORMATVERSIONS=\"((?:.|\f)+?)\"");

    /* renamed from: Z */
    public static final Pattern f44900Z = Pattern.compile("URI=\"((?:.|\f)+?)\"");

    /* renamed from: a0 */
    public static final Pattern f44901a0 = Pattern.compile("IV=([^,.*]+)");

    /* renamed from: b0 */
    public static final Pattern f44902b0 = Pattern.compile("TYPE=(AUDIO|VIDEO|SUBTITLES|CLOSED-CAPTIONS)");

    /* renamed from: c0 */
    public static final Pattern f44903c0 = Pattern.compile("TYPE=(PART|MAP)");

    /* renamed from: d0 */
    public static final Pattern f44904d0 = Pattern.compile("LANGUAGE=\"((?:.|\f)+?)\"");

    /* renamed from: e0 */
    public static final Pattern f44905e0 = Pattern.compile("NAME=\"((?:.|\f)+?)\"");

    /* renamed from: f0 */
    public static final Pattern f44906f0 = Pattern.compile("GROUP-ID=\"((?:.|\f)+?)\"");

    /* renamed from: g0 */
    public static final Pattern f44907g0 = Pattern.compile("CHARACTERISTICS=\"((?:.|\f)+?)\"");

    /* renamed from: h0 */
    public static final Pattern f44908h0 = Pattern.compile("INSTREAM-ID=\"((?:CC|SERVICE)\\d+)\"");

    /* renamed from: i0 */
    public static final Pattern f44909i0 = m17087a("AUTOSELECT");

    /* renamed from: j0 */
    public static final Pattern f44910j0 = m17087a("DEFAULT");

    /* renamed from: k0 */
    public static final Pattern f44911k0 = m17087a("FORCED");

    /* renamed from: l0 */
    public static final Pattern f44912l0 = m17087a("INDEPENDENT");

    /* renamed from: m0 */
    public static final Pattern f44913m0 = m17087a("GAP");

    /* renamed from: n0 */
    public static final Pattern f44914n0 = m17087a("PRECISE");

    /* renamed from: o0 */
    public static final Pattern f44916o0 = Pattern.compile("VALUE=\"((?:.|\f)+?)\"");

    /* renamed from: p0 */
    public static final Pattern f44918p0 = Pattern.compile("IMPORT=\"((?:.|\f)+?)\"");

    /* renamed from: q0 */
    public static final Pattern f44920q0 = Pattern.compile("[:,]ID=\"((?:.|\f)+?)\"");

    /* renamed from: r0 */
    public static final Pattern f44922r0 = Pattern.compile("CLASS=\"((?:.|\f)+?)\"");

    /* renamed from: s0 */
    public static final Pattern f44924s0 = Pattern.compile("START-DATE=\"((?:.|\f)+?)\"");

    /* renamed from: t0 */
    public static final Pattern f44926t0 = Pattern.compile("CUE=\"((?:.|\f)+?)\"");

    /* renamed from: u0 */
    public static final Pattern f44928u0 = Pattern.compile("END-DATE=\"((?:.|\f)+?)\"");

    /* renamed from: v0 */
    public static final Pattern f44930v0 = Pattern.compile("PLANNED-DURATION=([\\d\\.]+)\\b");

    /* renamed from: w0 */
    public static final Pattern f44932w0 = m17087a("END-ON-NEXT");

    /* renamed from: x0 */
    public static final Pattern f44934x0 = Pattern.compile("X-ASSET-URI=\"((?:.|\f)+?)\"");

    /* renamed from: y0 */
    public static final Pattern f44936y0 = Pattern.compile("X-ASSET-LIST=\"((?:.|\f)+?)\"");

    /* renamed from: z0 */
    public static final Pattern f44938z0 = Pattern.compile("X-RESUME-OFFSET=(-?[\\d\\.]+)\\b");

    /* renamed from: A0 */
    public static final Pattern f44868A0 = Pattern.compile("X-PLAYOUT-LIMIT=([\\d\\.]+)\\b");

    /* renamed from: B0 */
    public static final Pattern f44870B0 = Pattern.compile("X-SNAP=\"((?:.|\f)+?)\"");

    /* renamed from: C0 */
    public static final Pattern f44872C0 = Pattern.compile("X-RESTRICT=\"((?:.|\f)+?)\"");

    /* renamed from: D0 */
    public static final Pattern f44874D0 = Pattern.compile("X-CONTENT-MAY-VARY=\"((?:.|\f)+?)\"");

    /* renamed from: E0 */
    public static final Pattern f44876E0 = Pattern.compile("X-TIMELINE-OCCUPIES=\"((?:.|\f)+?)\"");

    /* renamed from: F0 */
    public static final Pattern f44878F0 = Pattern.compile("X-TIMELINE-STYLE=\"((?:.|\f)+?)\"");

    /* renamed from: G0 */
    public static final Pattern f44880G0 = Pattern.compile("\\{\\$([a-zA-Z0-9\\-_]+)\\}");

    /* renamed from: H0 */
    public static final Pattern f44882H0 = Pattern.compile("\\b(X-[A-Z0-9-]+)=");

    public C10577r() {
        this(C10574o.f44855l, null);
    }

    /* renamed from: a */
    public static Pattern m17087a(String str) {
        return Pattern.compile(str.concat("=(NO|YES)"));
    }

    /* renamed from: b */
    public static C4701n m17088b(String str, C4699m[] c4699mArr) {
        C4699m[] c4699mArr2 = new C4699m[c4699mArr.length];
        for (int i8 = 0; i8 < c4699mArr.length; i8++) {
            C4699m c4699m = c4699mArr[i8];
            c4699mArr2[i8] = new C4699m(c4699m.f18386n, c4699m.f18387o, c4699m.f18388p, null);
        }
        return new C4701n(str, true, c4699mArr2);
    }

    /* renamed from: d */
    public static C4699m m17089d(String str, String str2, HashMap hashMap) {
        String m17095j = m17095j(str, f44899Y, "1", hashMap);
        boolean equals = "urn:uuid:edef8ba9-79d6-4ace-a3c8-27dcd51d21ed".equals(str2);
        Pattern pattern = f44900Z;
        if (equals) {
            String m17096k = m17096k(str, pattern, hashMap);
            return new C4699m(AbstractC4687g.f18337d, null, "video/mp4", Base64.decode(m17096k.substring(m17096k.indexOf(44)), 0));
        }
        if ("com.widevine".equals(str2)) {
            UUID uuid = AbstractC4687g.f18337d;
            String str3 = AbstractC5617G.f22445a;
            return new C4699m(uuid, null, "hls", str.getBytes(StandardCharsets.UTF_8));
        }
        if (!"com.microsoft.playready".equals(str2) || !"1".equals(m17095j)) {
            return null;
        }
        String m17096k2 = m17096k(str, pattern, hashMap);
        byte[] decode = Base64.decode(m17096k2.substring(m17096k2.indexOf(44)), 0);
        UUID uuid2 = AbstractC4687g.f18338e;
        return new C4699m(uuid2, null, "video/mp4", AbstractC6486p.m11242a(uuid2, null, decode));
    }

    /* JADX WARN: Removed duplicated region for block: B:154:0x064f  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x0654  */
    /* JADX WARN: Removed duplicated region for block: B:199:0x073d  */
    /* JADX WARN: Removed duplicated region for block: B:296:0x0965  */
    /* JADX WARN: Removed duplicated region for block: B:302:0x0999  */
    /* JADX WARN: Removed duplicated region for block: B:356:0x0b03  */
    /* JADX WARN: Removed duplicated region for block: B:359:0x0b13  */
    /* JADX WARN: Removed duplicated region for block: B:361:0x0b3d  */
    /* JADX WARN: Removed duplicated region for block: B:370:0x0b95  */
    /* JADX WARN: Removed duplicated region for block: B:380:0x0bc2  */
    /* JADX WARN: Removed duplicated region for block: B:391:0x0bf4  */
    /* JADX WARN: Removed duplicated region for block: B:402:0x0c2b  */
    /* JADX WARN: Removed duplicated region for block: B:419:0x0ca3  */
    /* JADX WARN: Removed duplicated region for block: B:422:0x0cab  */
    /* JADX WARN: Removed duplicated region for block: B:433:0x0cdd  */
    /* JADX WARN: Removed duplicated region for block: B:444:0x0d12  */
    /* JADX WARN: Removed duplicated region for block: B:463:0x0d97  */
    /* JADX WARN: Removed duplicated region for block: B:484:0x0e73  */
    /* JADX WARN: Removed duplicated region for block: B:489:0x0e9b  */
    /* JADX WARN: Removed duplicated region for block: B:494:0x0ec3  */
    /* JADX WARN: Removed duplicated region for block: B:500:0x0e19  */
    /* JADX WARN: Removed duplicated region for block: B:511:0x0b67  */
    /* JADX WARN: Removed duplicated region for block: B:519:0x0b17  */
    /* JADX WARN: Removed duplicated region for block: B:523:0x0b0a  */
    /* JADX WARN: Removed duplicated region for block: B:528:0x097b  */
    /* JADX WARN: Removed duplicated region for block: B:559:0x0f8f  */
    /* JADX WARN: Removed duplicated region for block: B:563:0x0fc2  */
    /* JADX WARN: Removed duplicated region for block: B:565:0x0fc5  */
    /* JADX WARN: Removed duplicated region for block: B:566:0x0fa8  */
    /* JADX WARN: Removed duplicated region for block: B:721:0x1132  */
    /* JADX WARN: Removed duplicated region for block: B:724:0x1135 A[SYNTHETIC] */
    /* renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static C10571l m17090e(C10574o c10574o, C10571l c10571l, C10127h c10127h, String str) {
        HashMap hashMap;
        ArrayList arrayList;
        Iterator it;
        C10565f c10565f;
        ArrayList arrayList2;
        String str2;
        HashMap hashMap2;
        HashMap hashMap3;
        ArrayList arrayList3;
        ArrayList arrayList4;
        TreeMap treeMap;
        String str3;
        long j8;
        LinkedHashMap linkedHashMap;
        String str4;
        long j9;
        boolean z8;
        C10568i c10568i;
        int i8;
        String str5;
        HashMap hashMap4;
        ArrayList arrayList5;
        ArrayList arrayList6;
        C10568i c10568i2;
        C10568i c10568i3;
        C4701n c4701n;
        String str6;
        long j10;
        String str7;
        String str8;
        String str9;
        String m17095j;
        String str10;
        String str11;
        ArrayList arrayList7;
        String str12;
        Matcher matcher;
        ArrayList arrayList8;
        long j11;
        Boolean bool;
        long j12;
        long j13;
        HashMap hashMap5;
        ArrayList arrayList9;
        ArrayList arrayList10;
        long j14;
        long j15;
        long j16;
        long j17;
        Boolean bool2;
        char c6;
        ArrayList arrayList11;
        long j18;
        long j19;
        C10563d c10563d;
        int i9;
        char c8;
        long j20;
        C4701n c4701n2;
        C4701n c4701n3;
        C4701n c4701n4;
        C4701n c4701n5;
        C10566g c10566g;
        int i10;
        C10574o c10574o2 = c10574o;
        C10571l c10571l2 = c10571l;
        String str13 = "HIGHLIGHT";
        String str14 = "POINT";
        boolean z9 = c10574o2.f44866c;
        HashMap hashMap6 = new HashMap();
        HashMap hashMap7 = new HashMap();
        ArrayList arrayList12 = new ArrayList();
        ArrayList arrayList13 = new ArrayList();
        ArrayList arrayList14 = new ArrayList();
        ArrayList arrayList15 = new ArrayList();
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        C10570k c10570k = new C10570k(-9223372036854775807L, false, -9223372036854775807L, -9223372036854775807L, false);
        TreeMap treeMap2 = new TreeMap();
        char c9 = 0;
        String str15 = "";
        String str16 = "";
        boolean z10 = z9;
        long j21 = -9223372036854775807L;
        long j22 = -9223372036854775807L;
        long j23 = 0;
        long j24 = 0;
        long j25 = 0;
        long j26 = 0;
        long j27 = 0;
        long j28 = 0;
        long j29 = 0;
        long j30 = -1;
        C10566g c10566g2 = null;
        boolean z11 = false;
        C10568i c10568i4 = null;
        C4701n c4701n6 = null;
        int i11 = 0;
        String str17 = null;
        String str18 = null;
        int i12 = 0;
        int i13 = 1;
        boolean z12 = false;
        String str19 = null;
        boolean z13 = false;
        boolean z14 = false;
        long j31 = -9223372036854775807L;
        long j32 = 0;
        boolean z15 = false;
        int i14 = 0;
        C4701n c4701n7 = null;
        while (c10127h.m16247z()) {
            String m16222B = c10127h.m16222B();
            C10570k c10570k2 = c10570k;
            if (m16222B.startsWith("#EXT")) {
                arrayList15.add(m16222B);
            }
            if (m16222B.startsWith("#EXT-X-PLAYLIST-TYPE")) {
                String m17096k = m17096k(m16222B, f44877F, hashMap6);
                if ("VOD".equals(m17096k)) {
                    i12 = 1;
                } else if ("EVENT".equals(m17096k)) {
                    i12 = 2;
                }
                c10570k = c10570k2;
            } else if (m16222B.equals("#EXT-X-I-FRAMES-ONLY")) {
                c10570k = c10570k2;
                z13 = true;
            } else {
                if (m16222B.startsWith("#EXT-X-START")) {
                    arrayList2 = arrayList15;
                    long parseDouble = (long) (Double.parseDouble(m17096k(m16222B, f44892R, Collections.EMPTY_MAP)) * 1000000.0d);
                    z11 = m17092g(m16222B, f44914n0);
                    linkedHashMap2 = linkedHashMap2;
                    j21 = parseDouble;
                } else {
                    arrayList2 = arrayList15;
                    LinkedHashMap linkedHashMap3 = linkedHashMap2;
                    if (m16222B.startsWith("#EXT-X-SERVER-CONTROL")) {
                        double m17093h = m17093h(m16222B, f44879G, -9.223372036854776E18d);
                        long j33 = m17093h == -9.223372036854776E18d ? -9223372036854775807L : (long) (m17093h * 1000000.0d);
                        boolean m17092g = m17092g(m16222B, f44881H);
                        double m17093h2 = m17093h(m16222B, f44884J, -9.223372036854776E18d);
                        long j34 = m17093h2 == -9.223372036854776E18d ? -9223372036854775807L : (long) (m17093h2 * 1000000.0d);
                        double m17093h3 = m17093h(m16222B, f44885K, -9.223372036854776E18d);
                        linkedHashMap2 = linkedHashMap3;
                        arrayList15 = arrayList2;
                        c10570k = new C10570k(j33, m17092g, j34, m17093h3 == -9.223372036854776E18d ? -9223372036854775807L : (long) (m17093h3 * 1000000.0d), m17092g(m16222B, f44886L));
                    } else if (m16222B.startsWith("#EXT-X-PART-INF")) {
                        j31 = (long) (Double.parseDouble(m17096k(m16222B, f44873D, Collections.EMPTY_MAP)) * 1000000.0d);
                        linkedHashMap2 = linkedHashMap3;
                    } else {
                        boolean startsWith = m16222B.startsWith("#EXT-X-MAP");
                        Pattern pattern = f44894T;
                        Pattern pattern2 = f44900Z;
                        if (startsWith) {
                            String m17096k2 = m17096k(m16222B, pattern2, hashMap6);
                            String m17095j2 = m17095j(m16222B, pattern, null, hashMap6);
                            if (m17095j2 != null) {
                                String str20 = AbstractC5617G.f22445a;
                                String[] split = m17095j2.split("@", -1);
                                j30 = Long.parseLong(split[c9]);
                                if (split.length > 1) {
                                    j26 = Long.parseLong(split[1]);
                                }
                            }
                            long j35 = j30;
                            if (j35 == -1) {
                                j26 = 0;
                            }
                            if (str17 != null && str18 == null) {
                                throw C4670V.m7744b("The encryption IV attribute must be present when an initialization segment is encrypted with METHOD=AES-128.", null);
                            }
                            String str21 = str17;
                            C10568i c10568i5 = new C10568i(m17096k2, j26, j35, str21, str18);
                            str17 = str21;
                            String str22 = str18;
                            if (j35 != -1) {
                                j26 += j35;
                            }
                            c10568i4 = c10568i5;
                            j30 = -1;
                            linkedHashMap2 = linkedHashMap3;
                            c10570k = c10570k2;
                            arrayList15 = arrayList2;
                            str18 = str22;
                        } else {
                            C10566g c10566g3 = c10566g2;
                            String str23 = str18;
                            String str24 = str13;
                            String str25 = str14;
                            if (m16222B.startsWith("#EXT-X-TARGETDURATION")) {
                                j22 = Integer.parseInt(m17096k(m16222B, f44867A, Collections.EMPTY_MAP)) * 1000000;
                            } else if (m16222B.startsWith("#EXT-X-MEDIA-SEQUENCE")) {
                                j25 = Long.parseLong(m17096k(m16222B, f44887M, Collections.EMPTY_MAP));
                                j24 = j25;
                            } else if (m16222B.startsWith("#EXT-X-VERSION")) {
                                i13 = Integer.parseInt(m17096k(m16222B, f44875E, Collections.EMPTY_MAP));
                            } else {
                                if (m16222B.startsWith("#EXT-X-DEFINE")) {
                                    String m17095j3 = m17095j(m16222B, f44918p0, null, hashMap6);
                                    if (m17095j3 != null) {
                                        String str26 = (String) c10574o2.f44862j.get(m17095j3);
                                        if (str26 != null) {
                                            hashMap6.put(m17095j3, str26);
                                        }
                                    } else {
                                        hashMap6.put(m17096k(m16222B, f44905e0, hashMap6), m17096k(m16222B, f44916o0, hashMap6));
                                    }
                                    str2 = str15;
                                    hashMap2 = hashMap6;
                                    hashMap3 = hashMap7;
                                    arrayList3 = arrayList12;
                                    arrayList4 = arrayList14;
                                    treeMap = treeMap2;
                                    str3 = str17;
                                    j8 = j30;
                                    linkedHashMap = linkedHashMap3;
                                    str4 = str19;
                                    j9 = j27;
                                    z8 = z14;
                                    c10568i = c10568i4;
                                } else if (m16222B.startsWith("#EXTINF")) {
                                    j28 = new BigDecimal(m17096k(m16222B, f44888N, Collections.EMPTY_MAP)).multiply(new BigDecimal(1000000L)).longValue();
                                    str16 = m17095j(m16222B, f44889O, str15, hashMap6);
                                } else {
                                    if (m16222B.startsWith("#EXT-X-SKIP")) {
                                        int parseInt = Integer.parseInt(m17096k(m16222B, f44883I, Collections.EMPTY_MAP));
                                        AbstractC3489c.m6426F(c10571l2 != null && arrayList12.isEmpty());
                                        String str27 = AbstractC5617G.f22445a;
                                        int i15 = (int) (j24 - c10571l2.f44832k);
                                        int i16 = parseInt + i15;
                                        if (i15 >= 0) {
                                            AbstractC8318Q abstractC8318Q = c10571l2.f44839r;
                                            if (i16 <= abstractC8318Q.size()) {
                                                long j36 = j27;
                                                str18 = str23;
                                                while (i15 < i16) {
                                                    C10568i c10568i6 = (C10568i) abstractC8318Q.get(i15);
                                                    if (j24 != c10571l2.f44832k) {
                                                        int i17 = (c10571l2.f44831j - i14) + c10568i6.f44812p;
                                                        ArrayList arrayList16 = new ArrayList();
                                                        long j37 = j36;
                                                        int i18 = 0;
                                                        while (true) {
                                                            AbstractC8318Q abstractC8318Q2 = c10568i6.f44808y;
                                                            if (i18 < abstractC8318Q2.size()) {
                                                                C10566g c10566g4 = (C10566g) abstractC8318Q2.get(i18);
                                                                arrayList16.add(new C10566g(c10566g4.f44809m, c10566g4.f44810n, c10566g4.f44811o, i17, j37, c10566g4.f44814r, c10566g4.f44815s, c10566g4.f44816t, c10566g4.f44817u, c10566g4.f44818v, c10566g4.f44819w, c10566g4.f44802x, c10566g4.f44803y));
                                                                j37 += c10566g4.f44811o;
                                                                i18++;
                                                                i16 = i16;
                                                            } else {
                                                                i10 = i16;
                                                                c10568i6 = new C10568i(c10568i6.f44809m, c10568i6.f44810n, c10568i6.f44807x, c10568i6.f44811o, i17, j36, c10568i6.f44814r, c10568i6.f44815s, c10568i6.f44816t, c10568i6.f44817u, c10568i6.f44818v, c10568i6.f44819w, arrayList16);
                                                            }
                                                        }
                                                    } else {
                                                        i10 = i16;
                                                    }
                                                    arrayList12.add(c10568i6);
                                                    j36 += c10568i6.f44811o;
                                                    long j38 = c10568i6.f44818v;
                                                    if (j38 != -1) {
                                                        j26 = c10568i6.f44817u + j38;
                                                    }
                                                    String str28 = c10568i6.f44816t;
                                                    if (str28 == null || !str28.equals(Long.toHexString(j25))) {
                                                        str18 = str28;
                                                    }
                                                    j25++;
                                                    i15++;
                                                    i11 = c10568i6.f44812p;
                                                    c10568i4 = c10568i6.f44810n;
                                                    c4701n7 = c10568i6.f44814r;
                                                    str17 = c10568i6.f44815s;
                                                    i16 = i10;
                                                    j23 = j36;
                                                    c10571l2 = c10571l;
                                                }
                                                c10574o2 = c10574o;
                                                c10571l2 = c10571l;
                                                linkedHashMap2 = linkedHashMap3;
                                                c10570k = c10570k2;
                                                arrayList15 = arrayList2;
                                                c10566g2 = c10566g3;
                                                str13 = str24;
                                                str14 = str25;
                                                j27 = j36;
                                            }
                                        }
                                        throw new C10576q();
                                    }
                                    if (m16222B.startsWith("#EXT-X-KEY")) {
                                        String m17096k3 = m17096k(m16222B, f44897W, hashMap6);
                                        String m17095j4 = m17095j(m16222B, f44898X, "identity", hashMap6);
                                        if ("NONE".equals(m17096k3)) {
                                            treeMap2.clear();
                                            c4701n7 = null;
                                            str17 = null;
                                            str18 = null;
                                        } else {
                                            String m17095j5 = m17095j(m16222B, f44901a0, null, hashMap6);
                                            if (!"identity".equals(m17095j4)) {
                                                String str29 = str19;
                                                if (str29 == null) {
                                                    str19 = ("SAMPLE-AES-CENC".equals(m17096k3) || "SAMPLE-AES-CTR".equals(m17096k3)) ? "cenc" : "cbcs";
                                                } else {
                                                    str19 = str29;
                                                }
                                                C4699m m17089d = m17089d(m16222B, m17095j4, hashMap6);
                                                if (m17089d != null) {
                                                    treeMap2.put(m17095j4, m17089d);
                                                    str18 = m17095j5;
                                                    c4701n7 = null;
                                                    str17 = null;
                                                }
                                            } else if ("AES-128".equals(m17096k3)) {
                                                str17 = m17096k(m16222B, pattern2, hashMap6);
                                                str18 = m17095j5;
                                            }
                                            str18 = m17095j5;
                                            str17 = null;
                                        }
                                        c10574o2 = c10574o;
                                        c10571l2 = c10571l;
                                        linkedHashMap2 = linkedHashMap3;
                                        c10570k = c10570k2;
                                        arrayList15 = arrayList2;
                                        c10566g2 = c10566g3;
                                        str13 = str24;
                                        str14 = str25;
                                    } else {
                                        String str30 = str19;
                                        if (m16222B.startsWith("#EXT-X-BYTERANGE")) {
                                            String m17096k4 = m17096k(m16222B, f44893S, hashMap6);
                                            String str31 = AbstractC5617G.f22445a;
                                            String[] split2 = m17096k4.split("@", -1);
                                            j30 = Long.parseLong(split2[c9]);
                                            if (split2.length > 1) {
                                                j26 = Long.parseLong(split2[1]);
                                            }
                                        } else if (m16222B.startsWith("#EXT-X-DISCONTINUITY-SEQUENCE")) {
                                            i14 = Integer.parseInt(m16222B.substring(m16222B.indexOf(58) + 1));
                                            c10574o2 = c10574o;
                                            c10571l2 = c10571l;
                                            str19 = str30;
                                            linkedHashMap2 = linkedHashMap3;
                                            c10570k = c10570k2;
                                            arrayList15 = arrayList2;
                                            str18 = str23;
                                            c10566g2 = c10566g3;
                                            str13 = str24;
                                            str14 = str25;
                                            z15 = true;
                                        } else if (m16222B.equals("#EXT-X-DISCONTINUITY")) {
                                            i11++;
                                        } else {
                                            if (m16222B.startsWith("#EXT-X-PROGRAM-DATE-TIME")) {
                                                if (j32 == 0) {
                                                    j32 = AbstractC5617G.m9277V(AbstractC5617G.m9280Y(m16222B.substring(m16222B.indexOf(58) + 1))) - j27;
                                                }
                                            } else if (m16222B.equals("#EXT-X-GAP")) {
                                                c10574o2 = c10574o;
                                                c10571l2 = c10571l;
                                                str19 = str30;
                                                linkedHashMap2 = linkedHashMap3;
                                                c10570k = c10570k2;
                                                arrayList15 = arrayList2;
                                                str18 = str23;
                                                c10566g2 = c10566g3;
                                                str13 = str24;
                                                str14 = str25;
                                                z14 = true;
                                            } else if (m16222B.equals("#EXT-X-INDEPENDENT-SEGMENTS")) {
                                                c10574o2 = c10574o;
                                                c10571l2 = c10571l;
                                                str19 = str30;
                                                linkedHashMap2 = linkedHashMap3;
                                                c10570k = c10570k2;
                                                arrayList15 = arrayList2;
                                                str18 = str23;
                                                c10566g2 = c10566g3;
                                                str13 = str24;
                                                str14 = str25;
                                                z10 = true;
                                            } else if (m16222B.equals("#EXT-X-ENDLIST")) {
                                                c10574o2 = c10574o;
                                                c10571l2 = c10571l;
                                                str19 = str30;
                                                linkedHashMap2 = linkedHashMap3;
                                                c10570k = c10570k2;
                                                arrayList15 = arrayList2;
                                                str18 = str23;
                                                c10566g2 = c10566g3;
                                                str13 = str24;
                                                str14 = str25;
                                                z12 = true;
                                            } else if (m16222B.startsWith("#EXT-X-RENDITION-REPORT")) {
                                                long m17094i = m17094i(m16222B, f44890P);
                                                Matcher matcher2 = f44891Q.matcher(m16222B);
                                                if (matcher2.find()) {
                                                    String group = matcher2.group(1);
                                                    group.getClass();
                                                    i8 = Integer.parseInt(group);
                                                } else {
                                                    i8 = -1;
                                                }
                                                arrayList14.add(new C10567h(i8, m17094i, Uri.parse(AbstractC5619b.m9325E(str, m17096k(m16222B, pattern2, hashMap6)))));
                                            } else {
                                                if (m16222B.startsWith("#EXT-X-PRELOAD-HINT")) {
                                                    if (c10566g3 == null && "PART".equals(m17096k(m16222B, f44903c0, hashMap6))) {
                                                        String m17096k5 = m17096k(m16222B, pattern2, hashMap6);
                                                        long m17094i2 = m17094i(m16222B, f44895U);
                                                        long m17094i3 = m17094i(m16222B, f44896V);
                                                        String hexString = str17 == null ? null : str23 != null ? str23 : Long.toHexString(j25);
                                                        if (c4701n7 != null || treeMap2.isEmpty()) {
                                                            c4701n4 = c4701n7;
                                                        } else {
                                                            C4699m[] c4699mArr = (C4699m[]) treeMap2.values().toArray(new C4699m[0]);
                                                            C4701n c4701n8 = new C4701n(str30, true, c4699mArr);
                                                            if (c4701n6 == null) {
                                                                c4701n5 = m17088b(str30, c4699mArr);
                                                                c4701n4 = c4701n8;
                                                                if (m17094i2 == -1 && m17094i3 == -1) {
                                                                    c10566g = c10566g3;
                                                                } else {
                                                                    C10568i c10568i7 = c10568i4;
                                                                    long j39 = j23;
                                                                    c10566g = new C10566g(m17096k5, c10568i7, 0L, i11, j39, c4701n4, str17, hexString, m17094i2 == -1 ? m17094i2 : 0L, m17094i3, false, false, true);
                                                                    c10568i4 = c10568i7;
                                                                    j23 = j39;
                                                                }
                                                                c10571l2 = c10571l;
                                                                c10566g2 = c10566g;
                                                                str19 = str30;
                                                                c4701n6 = c4701n5;
                                                                c4701n7 = c4701n4;
                                                                linkedHashMap2 = linkedHashMap3;
                                                                c10570k = c10570k2;
                                                                arrayList15 = arrayList2;
                                                                str18 = str23;
                                                            } else {
                                                                c4701n4 = c4701n8;
                                                            }
                                                        }
                                                        c4701n5 = c4701n6;
                                                        if (m17094i2 == -1) {
                                                        }
                                                        C10568i c10568i72 = c10568i4;
                                                        long j392 = j23;
                                                        c10566g = new C10566g(m17096k5, c10568i72, 0L, i11, j392, c4701n4, str17, hexString, m17094i2 == -1 ? m17094i2 : 0L, m17094i3, false, false, true);
                                                        c10568i4 = c10568i72;
                                                        j23 = j392;
                                                        c10571l2 = c10571l;
                                                        c10566g2 = c10566g;
                                                        str19 = str30;
                                                        c4701n6 = c4701n5;
                                                        c4701n7 = c4701n4;
                                                        linkedHashMap2 = linkedHashMap3;
                                                        c10570k = c10570k2;
                                                        arrayList15 = arrayList2;
                                                        str18 = str23;
                                                    }
                                                } else if (m16222B.startsWith("#EXT-X-PART")) {
                                                    String hexString2 = str17 == null ? null : str23 != null ? str23 : Long.toHexString(j25);
                                                    String m17096k6 = m17096k(m16222B, pattern2, hashMap6);
                                                    long parseDouble2 = (long) (Double.parseDouble(m17096k(m16222B, f44869B, Collections.EMPTY_MAP)) * 1000000.0d);
                                                    boolean m17092g2 = m17092g(m16222B, f44912l0) | (z10 && arrayList13.isEmpty());
                                                    boolean m17092g3 = m17092g(m16222B, f44913m0);
                                                    String m17095j6 = m17095j(m16222B, pattern, null, hashMap6);
                                                    if (m17095j6 != null) {
                                                        String str32 = AbstractC5617G.f22445a;
                                                        String[] split3 = m17095j6.split("@", -1);
                                                        long parseLong = Long.parseLong(split3[0]);
                                                        if (split3.length > 1) {
                                                            j29 = Long.parseLong(split3[1]);
                                                        }
                                                        j20 = parseLong;
                                                    } else {
                                                        j20 = -1;
                                                    }
                                                    long j40 = j20 == -1 ? 0L : j29;
                                                    if (c4701n7 != null || treeMap2.isEmpty()) {
                                                        c4701n2 = c4701n7;
                                                    } else {
                                                        C4699m[] c4699mArr2 = (C4699m[]) treeMap2.values().toArray(new C4699m[0]);
                                                        C4701n c4701n9 = new C4701n(str30, true, c4699mArr2);
                                                        if (c4701n6 == null) {
                                                            c4701n3 = m17088b(str30, c4699mArr2);
                                                            c4701n2 = c4701n9;
                                                            C10568i c10568i8 = c10568i4;
                                                            long j41 = j23;
                                                            arrayList13.add(new C10566g(m17096k6, c10568i8, parseDouble2, i11, j41, c4701n2, str17, hexString2, j40, j20, m17092g3, m17092g2, false));
                                                            j23 = j41 + parseDouble2;
                                                            if (j20 != -1) {
                                                                j40 += j20;
                                                            }
                                                            j29 = j40;
                                                            c10571l2 = c10571l;
                                                            c10568i4 = c10568i8;
                                                            str19 = str30;
                                                            c4701n6 = c4701n3;
                                                            c4701n7 = c4701n2;
                                                            linkedHashMap2 = linkedHashMap3;
                                                            c10570k = c10570k2;
                                                            arrayList15 = arrayList2;
                                                            str18 = str23;
                                                            c10566g2 = c10566g3;
                                                        } else {
                                                            c4701n2 = c4701n9;
                                                        }
                                                    }
                                                    c4701n3 = c4701n6;
                                                    C10568i c10568i82 = c10568i4;
                                                    long j412 = j23;
                                                    arrayList13.add(new C10566g(m17096k6, c10568i82, parseDouble2, i11, j412, c4701n2, str17, hexString2, j40, j20, m17092g3, m17092g2, false));
                                                    j23 = j412 + parseDouble2;
                                                    if (j20 != -1) {
                                                    }
                                                    j29 = j40;
                                                    c10571l2 = c10571l;
                                                    c10568i4 = c10568i82;
                                                    str19 = str30;
                                                    c4701n6 = c4701n3;
                                                    c4701n7 = c4701n2;
                                                    linkedHashMap2 = linkedHashMap3;
                                                    c10570k = c10570k2;
                                                    arrayList15 = arrayList2;
                                                    str18 = str23;
                                                    c10566g2 = c10566g3;
                                                } else {
                                                    C10568i c10568i9 = c10568i4;
                                                    if (m16222B.startsWith("#EXT-X-DATERANGE") && m17095j(m16222B, f44922r0, str15, hashMap6).equals("com.apple.hls.interstitial")) {
                                                        String m17096k7 = m17096k(m16222B, f44920q0, hashMap6);
                                                        String m17095j7 = m17095j(m16222B, f44934x0, null, hashMap6);
                                                        Uri parse = m17095j7 != null ? Uri.parse(m17095j7) : null;
                                                        String m17095j8 = m17095j(m16222B, f44936y0, null, hashMap6);
                                                        Uri parse2 = m17095j8 != null ? Uri.parse(m17095j8) : null;
                                                        String m17095j9 = m17095j(m16222B, f44924s0, null, hashMap6);
                                                        if (m17095j9 != null) {
                                                            long m9277V = AbstractC5617G.m9277V(AbstractC5617G.m9280Y(m17095j9));
                                                            str6 = str15;
                                                            j10 = m9277V;
                                                        } else {
                                                            str6 = str15;
                                                            j10 = -9223372036854775807L;
                                                        }
                                                        c10568i = c10568i9;
                                                        String m17095j10 = m17095j(m16222B, f44928u0, null, hashMap6);
                                                        long m9277V2 = m17095j10 != null ? AbstractC5617G.m9277V(AbstractC5617G.m9280Y(m17095j10)) : -9223372036854775807L;
                                                        ArrayList arrayList17 = new ArrayList();
                                                        arrayList6 = arrayList13;
                                                        String m17095j11 = m17095j(m16222B, f44926t0, null, hashMap6);
                                                        if (m17095j11 != null) {
                                                            String str33 = AbstractC5617G.f22445a;
                                                            str2 = str6;
                                                            String[] split4 = m17095j11.split(",", -1);
                                                            int length = split4.length;
                                                            int i19 = 0;
                                                            while (i19 < length) {
                                                                int i20 = i19;
                                                                String trim = split4[i19].trim();
                                                                trim.getClass();
                                                                switch (trim.hashCode()) {
                                                                    case 79491:
                                                                        i9 = length;
                                                                        if (trim.equals("PRE")) {
                                                                            c8 = 0;
                                                                            break;
                                                                        }
                                                                        c8 = 65535;
                                                                        break;
                                                                    case 2430593:
                                                                        i9 = length;
                                                                        if (trim.equals("ONCE")) {
                                                                            c8 = 1;
                                                                            break;
                                                                        }
                                                                        c8 = 65535;
                                                                        break;
                                                                    case 2461856:
                                                                        i9 = length;
                                                                        if (trim.equals("POST")) {
                                                                            c8 = 2;
                                                                            break;
                                                                        }
                                                                        c8 = 65535;
                                                                        break;
                                                                    default:
                                                                        i9 = length;
                                                                        c8 = 65535;
                                                                        break;
                                                                }
                                                                switch (c8) {
                                                                    case 0:
                                                                    case 1:
                                                                    case 2:
                                                                        arrayList17.add(trim);
                                                                        break;
                                                                }
                                                                i19 = i20 + 1;
                                                                length = i9;
                                                            }
                                                        } else {
                                                            str2 = str6;
                                                        }
                                                        treeMap = treeMap2;
                                                        double m17093h4 = m17093h(m16222B, f44871C, -1.0d);
                                                        long j42 = m17093h4 >= 0.0d ? (long) (m17093h4 * 1000000.0d) : -9223372036854775807L;
                                                        hashMap4 = hashMap7;
                                                        arrayList5 = arrayList12;
                                                        double m17093h5 = m17093h(m16222B, f44930v0, -1.0d);
                                                        long j43 = m17093h5 >= 0.0d ? (long) (m17093h5 * 1000000.0d) : -9223372036854775807L;
                                                        boolean m17092g4 = m17092g(m16222B, f44932w0);
                                                        long j44 = j43;
                                                        double m17093h6 = m17093h(m16222B, f44938z0, Double.MIN_VALUE);
                                                        long j45 = m17093h6 != Double.MIN_VALUE ? (long) (m17093h6 * 1000000.0d) : -9223372036854775807L;
                                                        double m17093h7 = m17093h(m16222B, f44868A0, -1.0d);
                                                        long j46 = m17093h7 >= 0.0d ? (long) (m17093h7 * 1000000.0d) : -9223372036854775807L;
                                                        ArrayList arrayList18 = new ArrayList();
                                                        arrayList4 = arrayList14;
                                                        str5 = str30;
                                                        String m17095j12 = m17095j(m16222B, f44870B0, null, hashMap6);
                                                        if (m17095j12 != null) {
                                                            String str34 = AbstractC5617G.f22445a;
                                                            String[] split5 = m17095j12.split(",", -1);
                                                            int length2 = split5.length;
                                                            int i21 = 0;
                                                            while (i21 < length2) {
                                                                int i22 = length2;
                                                                String trim2 = split5[i21].trim();
                                                                trim2.getClass();
                                                                int i23 = i21;
                                                                if (trim2.equals("IN") || trim2.equals("OUT")) {
                                                                    arrayList18.add(trim2);
                                                                }
                                                                i21 = i23 + 1;
                                                                length2 = i22;
                                                            }
                                                        }
                                                        ArrayList arrayList19 = new ArrayList();
                                                        String m17095j13 = m17095j(m16222B, f44872C0, null, hashMap6);
                                                        if (m17095j13 != null) {
                                                            String str35 = AbstractC5617G.f22445a;
                                                            String[] split6 = m17095j13.split(",", -1);
                                                            int length3 = split6.length;
                                                            int i24 = 0;
                                                            while (i24 < length3) {
                                                                int i25 = length3;
                                                                String trim3 = split6[i24].trim();
                                                                trim3.getClass();
                                                                String[] strArr = split6;
                                                                if (trim3.equals("JUMP") || trim3.equals("SKIP")) {
                                                                    arrayList19.add(trim3);
                                                                }
                                                                i24++;
                                                                split6 = strArr;
                                                                length3 = i25;
                                                            }
                                                        }
                                                        Boolean valueOf = m17095j(m16222B, f44874D0, null, hashMap6) != null ? Boolean.valueOf(!r10.equals("NO")) : null;
                                                        String m17095j14 = m17095j(m16222B, f44876E0, null, hashMap6);
                                                        if (m17095j14 != null) {
                                                            if (m17095j14.equals("RANGE")) {
                                                                str8 = "RANGE";
                                                            } else {
                                                                str7 = str25;
                                                                if (m17095j14.equals(str7)) {
                                                                    str8 = str7;
                                                                    str25 = str8;
                                                                }
                                                            }
                                                            str9 = str8;
                                                            m17095j = m17095j(m16222B, f44878F0, null, hashMap6);
                                                            if (m17095j == null) {
                                                                if (m17095j.equals("PRIMARY")) {
                                                                    str11 = "PRIMARY";
                                                                } else {
                                                                    str10 = str24;
                                                                    if (m17095j.equals(str10)) {
                                                                        str11 = str10;
                                                                        str24 = str11;
                                                                    }
                                                                }
                                                                arrayList7 = new ArrayList();
                                                                str12 = str11;
                                                                String substring = m16222B.substring(17);
                                                                matcher = f44882H0.matcher(substring);
                                                                while (matcher.find()) {
                                                                    Matcher matcher3 = matcher;
                                                                    String group2 = matcher3.group();
                                                                    group2.getClass();
                                                                    switch (group2.hashCode()) {
                                                                        case -2136701954:
                                                                            bool2 = valueOf;
                                                                            if (group2.equals("X-SNAP=")) {
                                                                                c6 = 0;
                                                                                break;
                                                                            }
                                                                            c6 = 65535;
                                                                            break;
                                                                        case -1843050726:
                                                                            bool2 = valueOf;
                                                                            if (group2.equals("X-CONTENT-MAY-VARY=")) {
                                                                                c6 = 1;
                                                                                break;
                                                                            }
                                                                            c6 = 65535;
                                                                            break;
                                                                        case -148960310:
                                                                            bool2 = valueOf;
                                                                            if (group2.equals("X-PLAYOUT-LIMIT=")) {
                                                                                c6 = 2;
                                                                                break;
                                                                            }
                                                                            c6 = 65535;
                                                                            break;
                                                                        case -36345757:
                                                                            bool2 = valueOf;
                                                                            if (group2.equals("X-TIMELINE-STYLE=")) {
                                                                                c6 = 3;
                                                                                break;
                                                                            }
                                                                            c6 = 65535;
                                                                            break;
                                                                        case 397239341:
                                                                            bool2 = valueOf;
                                                                            if (group2.equals("X-ASSET-LIST=")) {
                                                                                c6 = 4;
                                                                                break;
                                                                            }
                                                                            c6 = 65535;
                                                                            break;
                                                                        case 850193465:
                                                                            bool2 = valueOf;
                                                                            if (group2.equals("X-TIMELINE-OCCUPIES=")) {
                                                                                c6 = 5;
                                                                                break;
                                                                            }
                                                                            c6 = 65535;
                                                                            break;
                                                                        case 1472528844:
                                                                            bool2 = valueOf;
                                                                            if (group2.equals("X-RESTRICT=")) {
                                                                                c6 = 6;
                                                                                break;
                                                                            }
                                                                            c6 = 65535;
                                                                            break;
                                                                        case 1748487807:
                                                                            bool2 = valueOf;
                                                                            if (group2.equals("X-RESUME-OFFSET=")) {
                                                                                c6 = 7;
                                                                                break;
                                                                            }
                                                                            c6 = 65535;
                                                                            break;
                                                                        case 1814205923:
                                                                            bool2 = valueOf;
                                                                            if (group2.equals("X-ASSET-URI=")) {
                                                                                c6 = '\b';
                                                                                break;
                                                                            }
                                                                            c6 = 65535;
                                                                            break;
                                                                        default:
                                                                            bool2 = valueOf;
                                                                            c6 = 65535;
                                                                            break;
                                                                    }
                                                                    switch (c6) {
                                                                        case 0:
                                                                        case 1:
                                                                        case 2:
                                                                        case 3:
                                                                        case 4:
                                                                        case 5:
                                                                        case 6:
                                                                        case 7:
                                                                        case '\b':
                                                                            arrayList11 = arrayList19;
                                                                            j18 = j46;
                                                                            j19 = j42;
                                                                            break;
                                                                        default:
                                                                            arrayList11 = arrayList19;
                                                                            String substring2 = group2.substring(0, group2.length() - 1);
                                                                            String m8442m = AbstractC5147m.m8442m(substring2, "=");
                                                                            int length4 = m8442m.length() + substring.indexOf(m8442m);
                                                                            j18 = j46;
                                                                            String substring3 = substring.substring(length4, (substring.length() == length4 + 1 ? 1 : 2) + length4);
                                                                            if (substring3.startsWith("\"")) {
                                                                                c10563d = new C10563d(substring2, 0, m17096k(substring, Pattern.compile(substring2 + "=\"((?:.|\f)+?)\""), hashMap6));
                                                                                j19 = j42;
                                                                            } else if (substring3.equals("0x") || substring3.equals("0X")) {
                                                                                j19 = j42;
                                                                                c10563d = new C10563d(substring2, 1, m17096k(substring, Pattern.compile(substring2 + "=(0[xX][A-F0-9]+)"), hashMap6));
                                                                            } else {
                                                                                j19 = j42;
                                                                                c10563d = new C10563d(Double.parseDouble(m17096k(substring, Pattern.compile(substring2 + "=([\\d\\.]+)\\b"), Collections.EMPTY_MAP)), substring2);
                                                                            }
                                                                            arrayList7.add(c10563d);
                                                                            break;
                                                                    }
                                                                    matcher = matcher3;
                                                                    valueOf = bool2;
                                                                    arrayList19 = arrayList11;
                                                                    j46 = j18;
                                                                    j42 = j19;
                                                                }
                                                                arrayList8 = arrayList19;
                                                                j11 = j46;
                                                                bool = valueOf;
                                                                j12 = j42;
                                                                linkedHashMap = linkedHashMap3;
                                                                C10564e c10564e = linkedHashMap.containsKey(m17096k7) ? (C10564e) linkedHashMap.get(m17096k7) : new C10564e(m17096k7);
                                                                if (parse == null) {
                                                                    c10564e.getClass();
                                                                } else {
                                                                    Uri uri = c10564e.f44770c;
                                                                    if (uri != null) {
                                                                        AbstractC3489c.m6488y("Can't change assetUri from " + c10564e.f44770c + " to " + parse, uri.equals(parse));
                                                                    }
                                                                    c10564e.f44770c = parse;
                                                                }
                                                                if (parse2 != null) {
                                                                    Uri uri2 = c10564e.f44771d;
                                                                    if (uri2 != null) {
                                                                        AbstractC3489c.m6488y("Can't change assetListUri from " + c10564e.f44771d + " to " + parse2, uri2.equals(parse2));
                                                                    }
                                                                    c10564e.f44771d = parse2;
                                                                }
                                                                if (j10 != -9223372036854775807L) {
                                                                    long j47 = c10564e.f44772e;
                                                                    if (j47 != -9223372036854775807L) {
                                                                        AbstractC3489c.m6488y("Can't change startDateUnixUs from " + c10564e.f44772e + " to " + j10, j47 == j10);
                                                                    }
                                                                    c10564e.f44772e = j10;
                                                                }
                                                                j13 = m9277V2;
                                                                if (j13 != -9223372036854775807L) {
                                                                    long j48 = c10564e.f44773f;
                                                                    if (j48 != -9223372036854775807L) {
                                                                        AbstractC3489c.m6488y("Can't change endDateUnixUs from " + c10564e.f44773f + " to " + j13, j48 == j13);
                                                                    }
                                                                    c10564e.f44773f = j13;
                                                                }
                                                                if (j12 != -9223372036854775807L) {
                                                                    long j49 = c10564e.f44774g;
                                                                    if (j49 != -9223372036854775807L) {
                                                                        boolean z16 = j49 == j12;
                                                                        StringBuilder sb = new StringBuilder("Can't change durationUs from ");
                                                                        sb.append(c10564e.f44774g);
                                                                        sb.append(" to ");
                                                                        j17 = j12;
                                                                        sb.append(j17);
                                                                        AbstractC3489c.m6488y(sb.toString(), z16);
                                                                    } else {
                                                                        j17 = j12;
                                                                    }
                                                                    c10564e.f44774g = j17;
                                                                }
                                                                if (j44 != -9223372036854775807L) {
                                                                    long j50 = c10564e.f44775h;
                                                                    if (j50 != -9223372036854775807L) {
                                                                        boolean z17 = j50 == j44;
                                                                        StringBuilder sb2 = new StringBuilder("Can't change plannedDurationUs from ");
                                                                        sb2.append(c10564e.f44775h);
                                                                        sb2.append(" to ");
                                                                        j16 = j44;
                                                                        sb2.append(j16);
                                                                        AbstractC3489c.m6488y(sb2.toString(), z17);
                                                                    } else {
                                                                        j16 = j44;
                                                                    }
                                                                    c10564e.f44775h = j16;
                                                                }
                                                                if (!arrayList17.isEmpty()) {
                                                                    if (!c10564e.f44776i.isEmpty()) {
                                                                        boolean equals = c10564e.f44776i.equals(arrayList17);
                                                                        StringBuilder sb3 = new StringBuilder("Can't change cue from ");
                                                                        ArrayList arrayList20 = c10564e.f44776i;
                                                                        StringBuilder sb4 = new StringBuilder();
                                                                        Iterator it2 = arrayList20.iterator();
                                                                        if (it2.hasNext()) {
                                                                            while (true) {
                                                                                sb4.append((CharSequence) it2.next());
                                                                                if (it2.hasNext()) {
                                                                                    sb4.append((CharSequence) ", ");
                                                                                }
                                                                            }
                                                                        }
                                                                        sb3.append(sb4.toString());
                                                                        sb3.append(" to ");
                                                                        StringBuilder sb5 = new StringBuilder();
                                                                        Iterator it3 = arrayList17.iterator();
                                                                        if (it3.hasNext()) {
                                                                            while (true) {
                                                                                sb5.append((CharSequence) it3.next());
                                                                                if (it3.hasNext()) {
                                                                                    sb5.append((CharSequence) ", ");
                                                                                }
                                                                            }
                                                                        }
                                                                        sb3.append(sb5.toString());
                                                                        AbstractC3489c.m6488y(sb3.toString(), equals);
                                                                    }
                                                                    c10564e.f44776i = arrayList17;
                                                                }
                                                                if (m17092g4) {
                                                                    c10564e.f44777j = true;
                                                                }
                                                                if (j45 != -9223372036854775807L) {
                                                                    long j51 = c10564e.f44778k;
                                                                    if (j51 != -9223372036854775807L) {
                                                                        boolean z18 = j51 == j45;
                                                                        StringBuilder sb6 = new StringBuilder("Can't change resumeOffsetUs from ");
                                                                        sb6.append(c10564e.f44778k);
                                                                        sb6.append(" to ");
                                                                        j15 = j45;
                                                                        sb6.append(j15);
                                                                        AbstractC3489c.m6488y(sb6.toString(), z18);
                                                                    } else {
                                                                        j15 = j45;
                                                                    }
                                                                    c10564e.f44778k = j15;
                                                                }
                                                                if (j11 != -9223372036854775807L) {
                                                                    long j52 = c10564e.f44779l;
                                                                    if (j52 != -9223372036854775807L) {
                                                                        boolean z19 = j52 == j11;
                                                                        StringBuilder sb7 = new StringBuilder("Can't change playoutLimitUs from ");
                                                                        sb7.append(c10564e.f44779l);
                                                                        sb7.append(" to ");
                                                                        j14 = j11;
                                                                        sb7.append(j14);
                                                                        AbstractC3489c.m6488y(sb7.toString(), z19);
                                                                    } else {
                                                                        j14 = j11;
                                                                    }
                                                                    c10564e.f44779l = j14;
                                                                }
                                                                if (!arrayList18.isEmpty()) {
                                                                    if (c10564e.f44780m.isEmpty()) {
                                                                        arrayList10 = arrayList18;
                                                                    } else {
                                                                        arrayList10 = arrayList18;
                                                                        boolean equals2 = c10564e.f44780m.equals(arrayList10);
                                                                        StringBuilder sb8 = new StringBuilder("Can't change snapTypes from ");
                                                                        ArrayList arrayList21 = c10564e.f44780m;
                                                                        StringBuilder sb9 = new StringBuilder();
                                                                        Iterator it4 = arrayList21.iterator();
                                                                        if (it4.hasNext()) {
                                                                            while (true) {
                                                                                sb9.append((CharSequence) it4.next());
                                                                                if (it4.hasNext()) {
                                                                                    sb9.append((CharSequence) ", ");
                                                                                }
                                                                            }
                                                                        }
                                                                        sb8.append(sb9.toString());
                                                                        sb8.append(" to ");
                                                                        StringBuilder sb10 = new StringBuilder();
                                                                        Iterator it5 = arrayList10.iterator();
                                                                        if (it5.hasNext()) {
                                                                            while (true) {
                                                                                sb10.append((CharSequence) it5.next());
                                                                                if (it5.hasNext()) {
                                                                                    sb10.append((CharSequence) ", ");
                                                                                }
                                                                            }
                                                                        }
                                                                        sb8.append(sb10.toString());
                                                                        AbstractC3489c.m6488y(sb8.toString(), equals2);
                                                                    }
                                                                    c10564e.f44780m = arrayList10;
                                                                }
                                                                c10564e.getClass();
                                                                if (!arrayList8.isEmpty()) {
                                                                    if (c10564e.f44781n.isEmpty()) {
                                                                        arrayList9 = arrayList8;
                                                                    } else {
                                                                        arrayList9 = arrayList8;
                                                                        boolean equals3 = c10564e.f44781n.equals(arrayList9);
                                                                        StringBuilder sb11 = new StringBuilder("Can't change restrictions from ");
                                                                        ArrayList arrayList22 = c10564e.f44781n;
                                                                        StringBuilder sb12 = new StringBuilder();
                                                                        Iterator it6 = arrayList22.iterator();
                                                                        if (it6.hasNext()) {
                                                                            while (true) {
                                                                                sb12.append((CharSequence) it6.next());
                                                                                if (it6.hasNext()) {
                                                                                    sb12.append((CharSequence) ", ");
                                                                                }
                                                                            }
                                                                        }
                                                                        sb11.append(sb12.toString());
                                                                        sb11.append(" to ");
                                                                        StringBuilder sb13 = new StringBuilder();
                                                                        Iterator it7 = arrayList9.iterator();
                                                                        if (it7.hasNext()) {
                                                                            while (true) {
                                                                                sb13.append((CharSequence) it7.next());
                                                                                if (it7.hasNext()) {
                                                                                    sb13.append((CharSequence) ", ");
                                                                                }
                                                                            }
                                                                        }
                                                                        sb11.append(sb13.toString());
                                                                        AbstractC3489c.m6488y(sb11.toString(), equals3);
                                                                    }
                                                                    c10564e.f44781n = arrayList9;
                                                                }
                                                                if (!arrayList7.isEmpty()) {
                                                                    int i26 = 0;
                                                                    while (i26 < arrayList7.size()) {
                                                                        C10563d c10563d2 = (C10563d) arrayList7.get(i26);
                                                                        String str36 = c10563d2.f44764a;
                                                                        HashMap hashMap8 = c10564e.f44769b;
                                                                        C10563d c10563d3 = (C10563d) hashMap8.get(str36);
                                                                        if (c10563d3 != null) {
                                                                            boolean equals4 = c10563d3.equals(c10563d2);
                                                                            StringBuilder m8452w = AbstractC5147m.m8452w("Can't change ", str36, " from ");
                                                                            m8452w.append(c10563d3.f44767d);
                                                                            m8452w.append(" ");
                                                                            hashMap5 = hashMap6;
                                                                            m8452w.append(c10563d3.f44766c);
                                                                            m8452w.append(" to ");
                                                                            m8452w.append(c10563d2.f44767d);
                                                                            m8452w.append(" ");
                                                                            m8452w.append(c10563d2.f44766c);
                                                                            AbstractC3489c.m6488y(m8452w.toString(), equals4);
                                                                        } else {
                                                                            hashMap5 = hashMap6;
                                                                        }
                                                                        hashMap8.put(str36, c10563d2);
                                                                        i26++;
                                                                        hashMap6 = hashMap5;
                                                                    }
                                                                }
                                                                hashMap2 = hashMap6;
                                                                if (bool != null) {
                                                                    Boolean bool3 = c10564e.f44782o;
                                                                    if (bool3 != null) {
                                                                        AbstractC3489c.m6488y("Can't change contentMayVary from " + c10564e.f44782o + " to " + bool, bool3.equals(bool));
                                                                    }
                                                                    c10564e.f44782o = bool;
                                                                }
                                                                if (str9 != null) {
                                                                    String str37 = c10564e.f44783p;
                                                                    if (str37 != null) {
                                                                        AbstractC3489c.m6488y("Can't change timelineOccupies from " + c10564e.f44783p + " to " + str9, str37.equals(str9));
                                                                    }
                                                                    c10564e.f44783p = str9;
                                                                }
                                                                if (str12 != null) {
                                                                    String str38 = c10564e.f44784q;
                                                                    if (str38 != null) {
                                                                        AbstractC3489c.m6488y("Can't change timelineStyle from " + c10564e.f44784q + " to " + str12, str38.equals(str12));
                                                                    }
                                                                    c10564e.f44784q = str12;
                                                                }
                                                                linkedHashMap.put(m17096k7, c10564e);
                                                            } else {
                                                                str10 = str24;
                                                            }
                                                            str24 = str10;
                                                            str11 = null;
                                                            arrayList7 = new ArrayList();
                                                            str12 = str11;
                                                            String substring4 = m16222B.substring(17);
                                                            matcher = f44882H0.matcher(substring4);
                                                            while (matcher.find()) {
                                                            }
                                                            arrayList8 = arrayList19;
                                                            j11 = j46;
                                                            bool = valueOf;
                                                            j12 = j42;
                                                            linkedHashMap = linkedHashMap3;
                                                            if (linkedHashMap.containsKey(m17096k7)) {
                                                            }
                                                            if (parse == null) {
                                                            }
                                                            if (parse2 != null) {
                                                            }
                                                            if (j10 != -9223372036854775807L) {
                                                            }
                                                            j13 = m9277V2;
                                                            if (j13 != -9223372036854775807L) {
                                                            }
                                                            if (j12 != -9223372036854775807L) {
                                                            }
                                                            if (j44 != -9223372036854775807L) {
                                                            }
                                                            if (!arrayList17.isEmpty()) {
                                                            }
                                                            if (m17092g4) {
                                                            }
                                                            if (j45 != -9223372036854775807L) {
                                                            }
                                                            if (j11 != -9223372036854775807L) {
                                                            }
                                                            if (!arrayList18.isEmpty()) {
                                                            }
                                                            c10564e.getClass();
                                                            if (!arrayList8.isEmpty()) {
                                                            }
                                                            if (!arrayList7.isEmpty()) {
                                                            }
                                                            hashMap2 = hashMap6;
                                                            if (bool != null) {
                                                            }
                                                            if (str9 != null) {
                                                            }
                                                            if (str12 != null) {
                                                            }
                                                            linkedHashMap.put(m17096k7, c10564e);
                                                        } else {
                                                            str7 = str25;
                                                        }
                                                        str25 = str7;
                                                        str8 = null;
                                                        str9 = str8;
                                                        m17095j = m17095j(m16222B, f44878F0, null, hashMap6);
                                                        if (m17095j == null) {
                                                        }
                                                        str24 = str10;
                                                        str11 = null;
                                                        arrayList7 = new ArrayList();
                                                        str12 = str11;
                                                        String substring42 = m16222B.substring(17);
                                                        matcher = f44882H0.matcher(substring42);
                                                        while (matcher.find()) {
                                                        }
                                                        arrayList8 = arrayList19;
                                                        j11 = j46;
                                                        bool = valueOf;
                                                        j12 = j42;
                                                        linkedHashMap = linkedHashMap3;
                                                        if (linkedHashMap.containsKey(m17096k7)) {
                                                        }
                                                        if (parse == null) {
                                                        }
                                                        if (parse2 != null) {
                                                        }
                                                        if (j10 != -9223372036854775807L) {
                                                        }
                                                        j13 = m9277V2;
                                                        if (j13 != -9223372036854775807L) {
                                                        }
                                                        if (j12 != -9223372036854775807L) {
                                                        }
                                                        if (j44 != -9223372036854775807L) {
                                                        }
                                                        if (!arrayList17.isEmpty()) {
                                                        }
                                                        if (m17092g4) {
                                                        }
                                                        if (j45 != -9223372036854775807L) {
                                                        }
                                                        if (j11 != -9223372036854775807L) {
                                                        }
                                                        if (!arrayList18.isEmpty()) {
                                                        }
                                                        c10564e.getClass();
                                                        if (!arrayList8.isEmpty()) {
                                                        }
                                                        if (!arrayList7.isEmpty()) {
                                                        }
                                                        hashMap2 = hashMap6;
                                                        if (bool != null) {
                                                        }
                                                        if (str9 != null) {
                                                        }
                                                        if (str12 != null) {
                                                        }
                                                        linkedHashMap.put(m17096k7, c10564e);
                                                    } else {
                                                        c10568i = c10568i9;
                                                        str5 = str30;
                                                        str2 = str15;
                                                        hashMap2 = hashMap6;
                                                        hashMap4 = hashMap7;
                                                        arrayList5 = arrayList12;
                                                        arrayList6 = arrayList13;
                                                        arrayList4 = arrayList14;
                                                        treeMap = treeMap2;
                                                        linkedHashMap = linkedHashMap3;
                                                        if (!m16222B.startsWith("#")) {
                                                            String hexString3 = str17 == null ? null : str23 != null ? str23 : Long.toHexString(j25);
                                                            long j53 = j25 + 1;
                                                            String m17097l = m17097l(m16222B, hashMap2);
                                                            hashMap3 = hashMap4;
                                                            C10568i c10568i10 = (C10568i) hashMap3.get(m17097l);
                                                            if (j30 == -1) {
                                                                c10568i2 = c10568i10;
                                                                j26 = 0;
                                                            } else {
                                                                if (z13 && c10568i == null && c10568i10 == null) {
                                                                    c10568i10 = new C10568i(m17097l, 0L, j26, null, null);
                                                                    hashMap3.put(m17097l, c10568i10);
                                                                }
                                                                c10568i2 = c10568i10;
                                                            }
                                                            if (c4701n7 != null || treeMap.isEmpty()) {
                                                                str4 = str5;
                                                            } else {
                                                                C4699m[] c4699mArr3 = (C4699m[]) treeMap.values().toArray(new C4699m[0]);
                                                                str4 = str5;
                                                                C4701n c4701n10 = new C4701n(str4, true, c4699mArr3);
                                                                if (c4701n6 == null) {
                                                                    c4701n = m17088b(str4, c4699mArr3);
                                                                    c4701n7 = c4701n10;
                                                                    c10568i3 = c10568i2;
                                                                    int i27 = i11;
                                                                    String str39 = str17;
                                                                    long j54 = j30;
                                                                    long j55 = j26;
                                                                    long j56 = j27;
                                                                    long j57 = j28;
                                                                    C4701n c4701n11 = c4701n7;
                                                                    i11 = i27;
                                                                    arrayList5.add(new C10568i(m17097l, c10568i == null ? c10568i : c10568i3, str16, j57, i27, j56, c4701n11, str39, hexString3, j55, j54, z14, arrayList6));
                                                                    j23 = j56 + j57;
                                                                    arrayList13 = new ArrayList();
                                                                    j26 = j30 == -1 ? j55 + j54 : j55;
                                                                    j25 = j53;
                                                                    arrayList12 = arrayList5;
                                                                    c4701n6 = c4701n;
                                                                    hashMap6 = hashMap2;
                                                                    linkedHashMap2 = linkedHashMap;
                                                                    j27 = j23;
                                                                    c4701n7 = c4701n11;
                                                                    str17 = str39;
                                                                    j30 = -1;
                                                                    j28 = 0;
                                                                    c10568i4 = c10568i;
                                                                    c10570k = c10570k2;
                                                                    arrayList15 = arrayList2;
                                                                    str18 = str23;
                                                                    c10566g2 = c10566g3;
                                                                    str13 = str24;
                                                                    str15 = str2;
                                                                    str16 = str15;
                                                                    treeMap2 = treeMap;
                                                                    arrayList14 = arrayList4;
                                                                    c9 = 0;
                                                                    z14 = false;
                                                                    c10574o2 = c10574o;
                                                                    c10571l2 = c10571l;
                                                                    str19 = str4;
                                                                    hashMap7 = hashMap3;
                                                                    str14 = str25;
                                                                } else {
                                                                    c4701n7 = c4701n10;
                                                                }
                                                            }
                                                            c10568i3 = c10568i2;
                                                            c4701n = c4701n6;
                                                            int i272 = i11;
                                                            String str392 = str17;
                                                            long j542 = j30;
                                                            long j552 = j26;
                                                            long j562 = j27;
                                                            long j572 = j28;
                                                            C4701n c4701n112 = c4701n7;
                                                            i11 = i272;
                                                            arrayList5.add(new C10568i(m17097l, c10568i == null ? c10568i : c10568i3, str16, j572, i272, j562, c4701n112, str392, hexString3, j552, j542, z14, arrayList6));
                                                            j23 = j562 + j572;
                                                            arrayList13 = new ArrayList();
                                                            if (j30 == -1) {
                                                            }
                                                            j25 = j53;
                                                            arrayList12 = arrayList5;
                                                            c4701n6 = c4701n;
                                                            hashMap6 = hashMap2;
                                                            linkedHashMap2 = linkedHashMap;
                                                            j27 = j23;
                                                            c4701n7 = c4701n112;
                                                            str17 = str392;
                                                            j30 = -1;
                                                            j28 = 0;
                                                            c10568i4 = c10568i;
                                                            c10570k = c10570k2;
                                                            arrayList15 = arrayList2;
                                                            str18 = str23;
                                                            c10566g2 = c10566g3;
                                                            str13 = str24;
                                                            str15 = str2;
                                                            str16 = str15;
                                                            treeMap2 = treeMap;
                                                            arrayList14 = arrayList4;
                                                            c9 = 0;
                                                            z14 = false;
                                                            c10574o2 = c10574o;
                                                            c10571l2 = c10571l;
                                                            str19 = str4;
                                                            hashMap7 = hashMap3;
                                                            str14 = str25;
                                                        }
                                                    }
                                                    str3 = str17;
                                                    arrayList13 = arrayList6;
                                                    j8 = j30;
                                                    j9 = j27;
                                                    z8 = z14;
                                                    hashMap3 = hashMap4;
                                                    arrayList3 = arrayList5;
                                                    str4 = str5;
                                                }
                                                str13 = str24;
                                                str14 = str25;
                                                c9 = 0;
                                                c10574o2 = c10574o;
                                            }
                                            str2 = str15;
                                            hashMap2 = hashMap6;
                                            hashMap3 = hashMap7;
                                            arrayList4 = arrayList14;
                                            treeMap = treeMap2;
                                            c10568i = c10568i4;
                                            str3 = str17;
                                            j8 = j30;
                                            linkedHashMap = linkedHashMap3;
                                            j9 = j27;
                                            z8 = z14;
                                            str4 = str30;
                                            arrayList3 = arrayList12;
                                        }
                                        c10574o2 = c10574o;
                                        c10571l2 = c10571l;
                                        str19 = str30;
                                    }
                                }
                                c10574o2 = c10574o;
                                c10571l2 = c10571l;
                                arrayList12 = arrayList3;
                                hashMap6 = hashMap2;
                                linkedHashMap2 = linkedHashMap;
                                j27 = j9;
                                str17 = str3;
                                j30 = j8;
                                z14 = z8;
                                c10568i4 = c10568i;
                                c10570k = c10570k2;
                                arrayList15 = arrayList2;
                                str18 = str23;
                                c10566g2 = c10566g3;
                                str13 = str24;
                                str15 = str2;
                                treeMap2 = treeMap;
                                arrayList14 = arrayList4;
                                c9 = 0;
                                str19 = str4;
                                hashMap7 = hashMap3;
                                str14 = str25;
                            }
                            linkedHashMap2 = linkedHashMap3;
                            c10570k = c10570k2;
                            arrayList15 = arrayList2;
                            str18 = str23;
                            c10566g2 = c10566g3;
                            str13 = str24;
                            str14 = str25;
                        }
                    }
                }
                c10570k = c10570k2;
                arrayList15 = arrayList2;
            }
        }
        String str40 = str13;
        String str41 = str14;
        C10566g c10566g5 = c10566g2;
        ArrayList arrayList23 = arrayList12;
        ArrayList arrayList24 = arrayList14;
        ArrayList arrayList25 = arrayList15;
        C10570k c10570k3 = c10570k;
        LinkedHashMap linkedHashMap4 = linkedHashMap2;
        HashMap hashMap9 = new HashMap();
        int i28 = 0;
        while (i28 < arrayList24.size()) {
            ArrayList arrayList26 = arrayList24;
            C10567h c10567h = (C10567h) arrayList26.get(i28);
            long j58 = c10567h.f44805b;
            if (j58 == -1) {
                j58 = (j24 + arrayList23.size()) - (arrayList13.isEmpty() ? 1L : 0L);
            }
            int i29 = c10567h.f44806c;
            if (i29 == -1 && j31 != -9223372036854775807L) {
                i29 = (arrayList13.isEmpty() ? ((C10568i) AbstractC8367u.m13987p(arrayList23)).f44808y : arrayList13).size() - 1;
            }
            Uri uri3 = c10567h.f44804a;
            hashMap9.put(uri3, new C10567h(i29, j58, uri3));
            i28++;
            arrayList24 = arrayList26;
        }
        if (c10566g5 != null) {
            arrayList13.add(c10566g5);
        }
        ArrayList arrayList27 = new ArrayList();
        Iterator it8 = linkedHashMap4.values().iterator();
        while (it8.hasNext()) {
            C10564e c10564e2 = (C10564e) it8.next();
            Uri uri4 = c10564e2.f44771d;
            if ((uri4 == null && c10564e2.f44770c != null) || (uri4 != null && c10564e2.f44770c == null)) {
                long j59 = c10564e2.f44772e;
                if (j59 != -9223372036854775807L) {
                    Uri uri5 = c10564e2.f44770c;
                    long j60 = c10564e2.f44773f;
                    long j61 = c10564e2.f44774g;
                    long j62 = c10564e2.f44775h;
                    ArrayList arrayList28 = c10564e2.f44776i;
                    boolean z20 = c10564e2.f44777j;
                    arrayList = arrayList23;
                    it = it8;
                    long j63 = c10564e2.f44778k;
                    long j64 = c10564e2.f44779l;
                    hashMap = hashMap9;
                    ArrayList arrayList29 = c10564e2.f44780m;
                    ArrayList arrayList30 = c10564e2.f44781n;
                    ArrayList arrayList31 = new ArrayList(c10564e2.f44769b.values());
                    Boolean bool4 = c10564e2.f44782o;
                    boolean z21 = bool4 == null || bool4.booleanValue();
                    String str42 = c10564e2.f44783p;
                    String str43 = str42 != null ? str42 : str41;
                    String str44 = c10564e2.f44784q;
                    c10565f = new C10565f(c10564e2.f44768a, uri5, uri4, j59, j60, j61, j62, arrayList28, z20, j63, j64, arrayList29, arrayList30, arrayList31, z21, str43, str44 != null ? str44 : str40);
                    if (c10565f == null) {
                        arrayList27.add(c10565f);
                    }
                    it8 = it;
                    arrayList23 = arrayList;
                    hashMap9 = hashMap;
                }
            }
            hashMap = hashMap9;
            arrayList = arrayList23;
            it = it8;
            c10565f = null;
            if (c10565f == null) {
            }
            it8 = it;
            arrayList23 = arrayList;
            hashMap9 = hashMap;
        }
        return new C10571l(i12, str, arrayList25, j21, z11, j32, z15, i14, j24, i13, j22, j31, z10, z12, j32 != 0, c4701n6, arrayList23, arrayList13, c10570k3, hashMap9, arrayList27);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:90:0x0225, code lost:
    
        if (r0 > 0) goto L99;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:100:0x02af  */
    /* JADX WARN: Removed duplicated region for block: B:102:0x025e  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x0237  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x01bd  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x01fe  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0204  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x01c7  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x020e  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0232  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0253  */
    /* JADX WARN: Type inference failed for: r38v3 */
    /* JADX WARN: Type inference failed for: r38v5 */
    /* JADX WARN: Type inference failed for: r38v7 */
    /* renamed from: f */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static C10574o m17091f(C10127h c10127h, String str) {
        int i8;
        String str2;
        char c6;
        int i9;
        ArrayList arrayList;
        C10573n c10573n;
        String str3;
        ArrayList arrayList2;
        int parseInt;
        String str4;
        C10573n c10573n2;
        String str5;
        C10573n c10573n3;
        HashMap hashMap;
        ArrayList arrayList3;
        ArrayList arrayList4;
        int i10;
        ArrayList arrayList5;
        ArrayList arrayList6;
        ArrayList arrayList7;
        ArrayList arrayList8;
        int i11;
        String str6;
        String str7;
        String m9319y;
        String m17095j;
        int i12;
        int i13;
        Uri m9326F;
        ArrayList arrayList9;
        String[] m9299i0;
        String sb;
        String str8 = str;
        HashMap hashMap2 = new HashMap();
        HashMap hashMap3 = new HashMap();
        ArrayList arrayList10 = new ArrayList();
        ArrayList arrayList11 = new ArrayList();
        ArrayList arrayList12 = new ArrayList();
        ArrayList arrayList13 = new ArrayList();
        ArrayList arrayList14 = new ArrayList();
        ArrayList arrayList15 = new ArrayList();
        ArrayList arrayList16 = new ArrayList();
        ArrayList arrayList17 = new ArrayList();
        boolean z8 = false;
        boolean z9 = false;
        while (true) {
            boolean m16247z = c10127h.m16247z();
            Pattern pattern = f44900Z;
            Pattern pattern2 = f44905e0;
            String str9 = ",";
            if (!m16247z) {
                ArrayList arrayList18 = arrayList11;
                ArrayList arrayList19 = arrayList12;
                ArrayList arrayList20 = arrayList13;
                boolean z10 = z8;
                ArrayList arrayList21 = arrayList15;
                ArrayList arrayList22 = arrayList16;
                ArrayList arrayList23 = arrayList17;
                ArrayList arrayList24 = new ArrayList();
                HashSet hashSet = new HashSet();
                int i14 = 0;
                HashMap hashMap4 = hashMap2;
                while (i14 < arrayList10.size()) {
                    C10573n c10573n4 = (C10573n) arrayList10.get(i14);
                    if (hashSet.add(c10573n4.f44849a)) {
                        C4711s c4711s = c10573n4.f44850b;
                        AbstractC3489c.m6426F(c4711s.f18562l == null);
                        ArrayList arrayList25 = (ArrayList) hashMap4.get(c10573n4.f44849a);
                        arrayList25.getClass();
                        hashMap = hashMap4;
                        C4667S c4667s = new C4667S(new C10289s(null, null, arrayList25));
                        C4709r m7810a = c4711s.m7810a();
                        m7810a.f18478k = c4667s;
                        arrayList24.add(new C10573n(c10573n4.f44849a, new C4711s(m7810a), c10573n4.f44851c, c10573n4.f44852d, c10573n4.f44853e, c10573n4.f44854f));
                    } else {
                        hashMap = hashMap4;
                    }
                    i14++;
                    hashMap4 = hashMap;
                }
                int i15 = 0;
                C4711s c4711s2 = null;
                List list = null;
                while (i15 < arrayList21.size()) {
                    ArrayList arrayList26 = arrayList21;
                    String str10 = (String) arrayList26.get(i15);
                    String m17096k = m17096k(str10, f44906f0, hashMap3);
                    String m17096k2 = m17096k(str10, pattern2, hashMap3);
                    C4709r c4709r = new C4709r();
                    Pattern pattern3 = pattern2;
                    c4709r.f18468a = AbstractC5147m.m8428G(m17096k, ":", m17096k2);
                    c4709r.f18469b = m17096k2;
                    c4709r.f18479l = AbstractC4668T.m7742q("application/x-mpegURL");
                    boolean m17092g = m17092g(str10, f44910j0);
                    ?? r38 = m17092g;
                    if (m17092g(str10, f44911k0)) {
                        r38 = (m17092g ? 1 : 0) | 2;
                    }
                    c4709r.f18472e = m17092g(str10, f44909i0) ? r38 | 4 : r38;
                    ArrayList arrayList27 = arrayList24;
                    String m17095j2 = m17095j(str10, f44907g0, null, hashMap3);
                    if (TextUtils.isEmpty(m17095j2)) {
                        str2 = str9;
                        i8 = 0;
                    } else {
                        String str11 = AbstractC5617G.f22445a;
                        String[] split = m17095j2.split(str9, -1);
                        i8 = AbstractC5617G.m9304l(split, "public.accessibility.describes-video") ? Secp256k1CFunctions.SECP256K1_FLAGS_BIT_CONTEXT_SIGN : 0;
                        str2 = str9;
                        if (AbstractC5617G.m9304l(split, "public.accessibility.transcribes-spoken-dialog")) {
                            i8 |= 4096;
                        }
                        if (AbstractC5617G.m9304l(split, "public.accessibility.describes-music-and-sound")) {
                            i8 |= 1024;
                        }
                        if (AbstractC5617G.m9304l(split, "public.easy-to-read")) {
                            i8 |= 8192;
                        }
                    }
                    c4709r.f18473f = i8;
                    c4709r.f18471d = m17095j(str10, f44904d0, null, hashMap3);
                    String m17095j3 = m17095j(str10, pattern, null, hashMap3);
                    Uri m9326F2 = m17095j3 == null ? null : AbstractC5619b.m9326F(str8, m17095j3);
                    C4667S c4667s2 = new C4667S(new C10289s(m17096k, m17096k2, Collections.EMPTY_LIST));
                    String m17096k3 = m17096k(str10, f44902b0, hashMap3);
                    switch (m17096k3.hashCode()) {
                        case -959297733:
                            if (m17096k3.equals("SUBTITLES")) {
                                c6 = 0;
                                break;
                            }
                            c6 = 65535;
                            break;
                        case -333210994:
                            if (m17096k3.equals("CLOSED-CAPTIONS")) {
                                c6 = 1;
                                break;
                            }
                            c6 = 65535;
                            break;
                        case 62628790:
                            if (m17096k3.equals("AUDIO")) {
                                c6 = 2;
                                break;
                            }
                            c6 = 65535;
                            break;
                        case 81665115:
                            if (m17096k3.equals("VIDEO")) {
                                c6 = 3;
                                break;
                            }
                            c6 = 65535;
                            break;
                        default:
                            c6 = 65535;
                            break;
                    }
                    switch (c6) {
                        case 0:
                            i9 = i15;
                            arrayList = arrayList19;
                            int i16 = 0;
                            while (true) {
                                if (i16 < arrayList10.size()) {
                                    c10573n = (C10573n) arrayList10.get(i16);
                                    if (!m17096k.equals(c10573n.f44853e)) {
                                        i16++;
                                    }
                                } else {
                                    c10573n = null;
                                }
                            }
                            if (c10573n != null) {
                                String m9319y2 = AbstractC5617G.m9319y(3, c10573n.f44850b.f18561k);
                                c4709r.f18477j = m9319y2;
                                str3 = AbstractC4668T.m7730e(m9319y2);
                            } else {
                                str3 = null;
                            }
                            if (str3 == null) {
                                str3 = "text/vtt";
                            }
                            c4709r.f18480m = AbstractC4668T.m7742q(str3);
                            c4709r.f18478k = c4667s2;
                            if (m9326F2 == null) {
                                arrayList2 = arrayList20;
                                AbstractC5622e.m9364k("HlsPlaylistParser", "EXT-X-MEDIA tag with missing mandatory URI attribute: skipping");
                                break;
                            } else {
                                C10572m c10572m = new C10572m(m9326F2, new C4711s(c4709r), m17096k, m17096k2);
                                arrayList2 = arrayList20;
                                arrayList2.add(c10572m);
                                break;
                            }
                        case 1:
                            i9 = i15;
                            arrayList = arrayList19;
                            String m17096k4 = m17096k(str10, f44908h0, hashMap3);
                            if (m17096k4.startsWith("CC")) {
                                parseInt = Integer.parseInt(m17096k4.substring(2));
                                str4 = "application/cea-608";
                            } else {
                                parseInt = Integer.parseInt(m17096k4.substring(7));
                                str4 = "application/cea-708";
                            }
                            if (list == null) {
                                list = new ArrayList();
                            }
                            c4709r.f18480m = AbstractC4668T.m7742q(str4);
                            c4709r.f18463J = parseInt;
                            list.add(new C4711s(c4709r));
                            arrayList2 = arrayList20;
                            break;
                        case 2:
                            int i17 = 0;
                            while (true) {
                                if (i17 < arrayList10.size()) {
                                    c10573n2 = (C10573n) arrayList10.get(i17);
                                    int i18 = i17;
                                    if (!m17096k.equals(c10573n2.f44852d)) {
                                        i17 = i18 + 1;
                                    }
                                } else {
                                    c10573n2 = null;
                                }
                            }
                            i9 = i15;
                            if (c10573n2 != null) {
                                String m9319y3 = AbstractC5617G.m9319y(1, c10573n2.f44850b.f18561k);
                                c4709r.f18477j = m9319y3;
                                str5 = AbstractC4668T.m7730e(m9319y3);
                            } else {
                                str5 = null;
                            }
                            C10573n c10573n5 = c10573n2;
                            String m17095j4 = m17095j(str10, f44927u, null, hashMap3);
                            if (m17095j4 != null) {
                                String str12 = AbstractC5617G.f22445a;
                                c4709r.f18458E = Integer.parseInt(m17095j4.split("/", 2)[0]);
                                if ("audio/eac3".equals(str5) && m17095j4.endsWith("/JOC")) {
                                    c4709r.f18477j = "ec+3";
                                    str5 = "audio/eac3-joc";
                                }
                            }
                            c4709r.m7807d(str5);
                            if (m9326F2 == null) {
                                arrayList = arrayList19;
                                if (c10573n5 != null) {
                                    c4711s2 = new C4711s(c4709r);
                                    arrayList2 = arrayList20;
                                    break;
                                }
                            } else {
                                c4709r.f18478k = c4667s2;
                                arrayList = arrayList19;
                                arrayList.add(new C10572m(m9326F2, new C4711s(c4709r), m17096k, m17096k2));
                            }
                            arrayList2 = arrayList20;
                            break;
                        case 3:
                            int i19 = 0;
                            while (true) {
                                if (i19 < arrayList10.size()) {
                                    c10573n3 = (C10573n) arrayList10.get(i19);
                                    if (!m17096k.equals(c10573n3.f44851c)) {
                                        i19++;
                                    }
                                } else {
                                    c10573n3 = null;
                                }
                            }
                            if (c10573n3 != null) {
                                C4711s c4711s3 = c10573n3.f44850b;
                                String m9319y4 = AbstractC5617G.m9319y(2, c4711s3.f18561k);
                                c4709r.f18477j = m9319y4;
                                c4709r.f18480m = AbstractC4668T.m7742q(AbstractC4668T.m7730e(m9319y4));
                                c4709r.f18487t = c4711s3.f18571u;
                                c4709r.f18488u = c4711s3.f18572v;
                                c4709r.f18491x = c4711s3.f18575y;
                            }
                            if (m9326F2 != null) {
                                c4709r.f18478k = c4667s2;
                                arrayList18.add(new C10572m(m9326F2, new C4711s(c4709r), m17096k, m17096k2));
                            }
                        default:
                            i9 = i15;
                            arrayList2 = arrayList20;
                            arrayList = arrayList19;
                            break;
                    }
                    arrayList24 = arrayList27;
                    arrayList20 = arrayList2;
                    arrayList19 = arrayList;
                    arrayList21 = arrayList26;
                    pattern2 = pattern3;
                    str9 = str2;
                    i15 = i9 + 1;
                    str8 = str;
                }
                ArrayList arrayList28 = arrayList24;
                ArrayList arrayList29 = arrayList20;
                ArrayList arrayList30 = arrayList19;
                if (z9) {
                    list = Collections.EMPTY_LIST;
                }
                return new C10574o(str, arrayList23, arrayList28, arrayList18, arrayList30, arrayList29, arrayList14, c4711s2, list, z10, hashMap3, arrayList22);
            }
            String m16222B = c10127h.m16222B();
            boolean z11 = z8;
            if (m16222B.startsWith("#EXT")) {
                arrayList17.add(m16222B);
            }
            boolean startsWith = m16222B.startsWith("#EXT-X-I-FRAME-STREAM-INF");
            if (m16222B.startsWith("#EXT-X-DEFINE")) {
                hashMap3.put(m17096k(m16222B, pattern2, hashMap3), m17096k(m16222B, f44916o0, hashMap3));
            } else if (m16222B.equals("#EXT-X-INDEPENDENT-SEGMENTS")) {
                arrayList7 = arrayList11;
                arrayList6 = arrayList12;
                arrayList5 = arrayList13;
                arrayList8 = arrayList15;
                arrayList3 = arrayList16;
                arrayList4 = arrayList17;
                z8 = true;
                arrayList16 = arrayList3;
                arrayList17 = arrayList4;
                arrayList13 = arrayList5;
                arrayList12 = arrayList6;
                arrayList11 = arrayList7;
                arrayList15 = arrayList8;
            } else if (m16222B.startsWith("#EXT-X-MEDIA")) {
                arrayList15.add(m16222B);
            } else if (m16222B.startsWith("#EXT-X-SESSION-KEY")) {
                C4699m m17089d = m17089d(m16222B, m17095j(m16222B, f44898X, "identity", hashMap3), hashMap3);
                if (m17089d != null) {
                    String m17096k5 = m17096k(m16222B, f44897W, hashMap3);
                    arrayList16.add(new C4701n(("SAMPLE-AES-CENC".equals(m17096k5) || "SAMPLE-AES-CTR".equals(m17096k5)) ? "cenc" : "cbcs", true, m17089d));
                }
            } else if (m16222B.startsWith("#EXT-X-STREAM-INF") || startsWith) {
                z9 |= m16222B.contains("CLOSED-CAPTIONS=NONE");
                int i20 = startsWith ? 16384 : 0;
                arrayList3 = arrayList16;
                int parseInt2 = Integer.parseInt(m17096k(m16222B, f44925t, Collections.EMPTY_MAP));
                Matcher matcher = f44915o.matcher(m16222B);
                if (matcher.find()) {
                    arrayList4 = arrayList17;
                    String group = matcher.group(1);
                    group.getClass();
                    i10 = Integer.parseInt(group);
                } else {
                    arrayList4 = arrayList17;
                    i10 = -1;
                }
                arrayList5 = arrayList13;
                String m17095j5 = m17095j(m16222B, f44929v, null, hashMap3);
                arrayList6 = arrayList12;
                String m17095j6 = m17095j(m16222B, f44931w, null, hashMap3);
                arrayList7 = arrayList11;
                String m17095j7 = m17095j(m16222B, f44933x, null, hashMap3);
                if (m17095j7 != null) {
                    String str13 = AbstractC5617G.f22445a;
                    String[] split2 = m17095j7.split(",", 2)[0].split("/", -1);
                    str6 = split2[0];
                    if (split2.length > 1) {
                        str7 = split2[1];
                        arrayList8 = arrayList15;
                        i11 = 2;
                        m9319y = AbstractC5617G.m9319y(i11, m17095j6);
                        if (AbstractC4668T.m7738m(m9319y, str6) && (str6 == null || (m17095j5 != null && str7 != null && ((!m17095j5.equals("PQ") || str7.equals("db1p")) && ((!m17095j5.equals("SDR") || str7.equals("db2g")) && (!m17095j5.equals("HLG") || str7.startsWith("db4"))))))) {
                            if (str6 == null) {
                                str6 = m9319y;
                            }
                            m9299i0 = AbstractC5617G.m9299i0(m17095j6);
                            if (m9299i0.length != 0) {
                                StringBuilder sb2 = new StringBuilder();
                                int length = m9299i0.length;
                                int i21 = 0;
                                while (i21 < length) {
                                    String str14 = m9299i0[i21];
                                    String[] strArr = m9299i0;
                                    int i22 = length;
                                    if (2 != AbstractC4668T.m7735j(str14)) {
                                        if (sb2.length() > 0) {
                                            sb2.append(",");
                                        }
                                        sb2.append(str14);
                                    }
                                    i21++;
                                    m9299i0 = strArr;
                                    length = i22;
                                }
                                if (sb2.length() > 0) {
                                    sb = sb2.toString();
                                    m17095j6 = sb != null ? AbstractC5147m.m8428G(str6, ",", sb) : str6;
                                }
                            }
                            sb = null;
                            if (sb != null) {
                            }
                        }
                        m17095j = m17095j(m16222B, f44935y, null, hashMap3);
                        if (m17095j != null) {
                            String[] split3 = m17095j.split("x", -1);
                            i13 = Integer.parseInt(split3[0]);
                            i12 = Integer.parseInt(split3[1]);
                            if (i13 > 0) {
                            }
                        }
                        i12 = -1;
                        i13 = -1;
                        String m17095j8 = m17095j(m16222B, f44937z, null, hashMap3);
                        float parseFloat = m17095j8 == null ? Float.parseFloat(m17095j8) : -1.0f;
                        String m17095j9 = m17095j(m16222B, f44917p, null, hashMap3);
                        String m17095j10 = m17095j(m16222B, f44919q, null, hashMap3);
                        String m17095j11 = m17095j(m16222B, f44921r, null, hashMap3);
                        String m17095j12 = m17095j(m16222B, f44923s, null, hashMap3);
                        if (!startsWith) {
                            m9326F = AbstractC5619b.m9326F(str8, m17096k(m16222B, pattern, hashMap3));
                        } else {
                            if (!c10127h.m16247z()) {
                                throw C4670V.m7744b("#EXT-X-STREAM-INF must be followed by another line", null);
                            }
                            m9326F = AbstractC5619b.m9326F(str8, m17097l(c10127h.m16222B(), hashMap3));
                        }
                        Uri uri = m9326F;
                        C4709r c4709r2 = new C4709r();
                        c4709r2.f18468a = Integer.toString(arrayList10.size());
                        c4709r2.f18479l = AbstractC4668T.m7742q("application/x-mpegURL");
                        c4709r2.f18477j = m17095j6;
                        c4709r2.f18475h = i10;
                        c4709r2.f18476i = parseInt2;
                        c4709r2.f18487t = i13;
                        c4709r2.f18488u = i12;
                        c4709r2.f18491x = parseFloat;
                        c4709r2.f18473f = i20;
                        arrayList10.add(new C10573n(uri, new C4711s(c4709r2), m17095j9, m17095j10, m17095j11, m17095j12));
                        arrayList9 = (ArrayList) hashMap2.get(uri);
                        if (arrayList9 == null) {
                            arrayList9 = new ArrayList();
                            hashMap2.put(uri, arrayList9);
                        }
                        arrayList9.add(new C10288r(i10, parseInt2, m17095j9, m17095j10, m17095j11, m17095j12));
                        z8 = z11;
                        arrayList16 = arrayList3;
                        arrayList17 = arrayList4;
                        arrayList13 = arrayList5;
                        arrayList12 = arrayList6;
                        arrayList11 = arrayList7;
                        arrayList15 = arrayList8;
                    } else {
                        arrayList8 = arrayList15;
                        i11 = 2;
                    }
                } else {
                    arrayList8 = arrayList15;
                    i11 = 2;
                    str6 = null;
                }
                str7 = null;
                m9319y = AbstractC5617G.m9319y(i11, m17095j6);
                if (AbstractC4668T.m7738m(m9319y, str6)) {
                    if (str6 == null) {
                    }
                    m9299i0 = AbstractC5617G.m9299i0(m17095j6);
                    if (m9299i0.length != 0) {
                    }
                    sb = null;
                    if (sb != null) {
                    }
                }
                m17095j = m17095j(m16222B, f44935y, null, hashMap3);
                if (m17095j != null) {
                }
                i12 = -1;
                i13 = -1;
                String m17095j82 = m17095j(m16222B, f44937z, null, hashMap3);
                if (m17095j82 == null) {
                }
                String m17095j92 = m17095j(m16222B, f44917p, null, hashMap3);
                String m17095j102 = m17095j(m16222B, f44919q, null, hashMap3);
                String m17095j112 = m17095j(m16222B, f44921r, null, hashMap3);
                String m17095j122 = m17095j(m16222B, f44923s, null, hashMap3);
                if (!startsWith) {
                }
                Uri uri2 = m9326F;
                C4709r c4709r22 = new C4709r();
                c4709r22.f18468a = Integer.toString(arrayList10.size());
                c4709r22.f18479l = AbstractC4668T.m7742q("application/x-mpegURL");
                c4709r22.f18477j = m17095j6;
                c4709r22.f18475h = i10;
                c4709r22.f18476i = parseInt2;
                c4709r22.f18487t = i13;
                c4709r22.f18488u = i12;
                c4709r22.f18491x = parseFloat;
                c4709r22.f18473f = i20;
                arrayList10.add(new C10573n(uri2, new C4711s(c4709r22), m17095j92, m17095j102, m17095j112, m17095j122));
                arrayList9 = (ArrayList) hashMap2.get(uri2);
                if (arrayList9 == null) {
                }
                arrayList9.add(new C10288r(i10, parseInt2, m17095j92, m17095j102, m17095j112, m17095j122));
                z8 = z11;
                arrayList16 = arrayList3;
                arrayList17 = arrayList4;
                arrayList13 = arrayList5;
                arrayList12 = arrayList6;
                arrayList11 = arrayList7;
                arrayList15 = arrayList8;
            }
            arrayList7 = arrayList11;
            arrayList6 = arrayList12;
            arrayList5 = arrayList13;
            arrayList8 = arrayList15;
            arrayList3 = arrayList16;
            arrayList4 = arrayList17;
            z8 = z11;
            arrayList16 = arrayList3;
            arrayList17 = arrayList4;
            arrayList13 = arrayList5;
            arrayList12 = arrayList6;
            arrayList11 = arrayList7;
            arrayList15 = arrayList8;
        }
    }

    /* renamed from: g */
    public static boolean m17092g(String str, Pattern pattern) {
        Matcher matcher = pattern.matcher(str);
        if (matcher.find()) {
            return "YES".equals(matcher.group(1));
        }
        return false;
    }

    /* renamed from: h */
    public static double m17093h(String str, Pattern pattern, double d8) {
        Matcher matcher = pattern.matcher(str);
        if (!matcher.find()) {
            return d8;
        }
        String group = matcher.group(1);
        group.getClass();
        return Double.parseDouble(group);
    }

    /* renamed from: i */
    public static long m17094i(String str, Pattern pattern) {
        Matcher matcher = pattern.matcher(str);
        if (!matcher.find()) {
            return -1L;
        }
        String group = matcher.group(1);
        group.getClass();
        return Long.parseLong(group);
    }

    /* renamed from: j */
    public static String m17095j(String str, Pattern pattern, String str2, Map map) {
        Matcher matcher = pattern.matcher(str);
        if (matcher.find()) {
            str2 = matcher.group(1);
            str2.getClass();
        }
        return (map.isEmpty() || str2 == null) ? str2 : m17097l(str2, map);
    }

    /* renamed from: k */
    public static String m17096k(String str, Pattern pattern, Map map) {
        String m17095j = m17095j(str, pattern, null, map);
        if (m17095j != null) {
            return m17095j;
        }
        throw C4670V.m7744b("Couldn't match " + pattern.pattern() + " in " + str, null);
    }

    /* renamed from: l */
    public static String m17097l(String str, Map map) {
        Matcher matcher = f44880G0.matcher(str);
        StringBuffer stringBuffer = new StringBuffer();
        while (matcher.find()) {
            String group = matcher.group(1);
            if (map.containsKey(group)) {
                matcher.appendReplacement(stringBuffer, Matcher.quoteReplacement((String) map.get(group)));
            }
        }
        matcher.appendTail(stringBuffer);
        return stringBuffer.toString();
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0069 A[Catch: all -> 0x0096, LOOP:0: B:13:0x0069->B:38:0x0069, LOOP_START, TryCatch #0 {all -> 0x0096, blocks: (B:3:0x000f, B:5:0x0018, B:7:0x0020, B:10:0x0029, B:13:0x0069, B:15:0x006f, B:18:0x007a, B:53:0x0082, B:20:0x0098, B:22:0x00a0, B:24:0x00a8, B:26:0x00b0, B:28:0x00b8, B:30:0x00c0, B:32:0x00c8, B:34:0x00d0, B:36:0x00d9, B:41:0x00dd, B:62:0x00ff, B:63:0x0105, B:67:0x0030, B:69:0x0036, B:74:0x003f, B:76:0x0048, B:81:0x0051, B:83:0x0057, B:85:0x005d, B:87:0x0062), top: B:2:0x000f }] */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00ff A[Catch: all -> 0x0096, TRY_ENTER, TryCatch #0 {all -> 0x0096, blocks: (B:3:0x000f, B:5:0x0018, B:7:0x0020, B:10:0x0029, B:13:0x0069, B:15:0x006f, B:18:0x007a, B:53:0x0082, B:20:0x0098, B:22:0x00a0, B:24:0x00a8, B:26:0x00b0, B:28:0x00b8, B:30:0x00c0, B:32:0x00c8, B:34:0x00d0, B:36:0x00d9, B:41:0x00dd, B:62:0x00ff, B:63:0x0105, B:67:0x0030, B:69:0x0036, B:74:0x003f, B:76:0x0048, B:81:0x0051, B:83:0x0057, B:85:0x005d, B:87:0x0062), top: B:2:0x000f }] */
    @Override // p037E2.InterfaceC0736r
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final AbstractC10575p mo1600X(Uri uri, InputStream inputStream) {
        String trim;
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStream));
        ArrayDeque arrayDeque = new ArrayDeque();
        try {
            int read = bufferedReader.read();
            boolean z8 = false;
            if (read == 239) {
                if (bufferedReader.read() == 187 && bufferedReader.read() == 191) {
                    read = bufferedReader.read();
                }
                if (z8) {
                    throw C4670V.m7744b("Input does not start with the #EXTM3U header.", null);
                }
                while (true) {
                    String readLine = bufferedReader.readLine();
                    if (readLine == null) {
                        AbstractC5617G.m9294g(bufferedReader);
                        throw C4670V.m7744b("Failed to parse the playlist, could not identify any tags.", null);
                    }
                    trim = readLine.trim();
                    if (!trim.isEmpty()) {
                        if (!trim.startsWith("#EXT-X-STREAM-INF")) {
                            if (trim.startsWith("#EXT-X-TARGETDURATION") || trim.startsWith("#EXT-X-MEDIA-SEQUENCE") || trim.startsWith("#EXTINF") || trim.startsWith("#EXT-X-KEY") || trim.startsWith("#EXT-X-BYTERANGE") || trim.equals("#EXT-X-DISCONTINUITY") || trim.equals("#EXT-X-DISCONTINUITY-SEQUENCE") || trim.equals("#EXT-X-ENDLIST")) {
                                break;
                            }
                            arrayDeque.add(trim);
                        } else {
                            arrayDeque.add(trim);
                            return m17091f(new C10127h(arrayDeque, bufferedReader), uri.toString());
                        }
                    }
                }
                arrayDeque.add(trim);
                return m17090e(this.f44939m, this.f44940n, new C10127h(arrayDeque, bufferedReader), uri.toString());
            }
            while (read != -1 && Character.isWhitespace(read)) {
                read = bufferedReader.read();
            }
            int i8 = 0;
            while (true) {
                if (i8 >= 7) {
                    while (read != -1 && Character.isWhitespace(read) && !AbstractC5617G.m9272Q(read)) {
                        read = bufferedReader.read();
                    }
                    z8 = AbstractC5617G.m9272Q(read);
                } else {
                    if (read != "#EXTM3U".charAt(i8)) {
                        break;
                    }
                    read = bufferedReader.read();
                    i8++;
                }
            }
            if (z8) {
            }
        } finally {
            AbstractC5617G.m9294g(bufferedReader);
        }
    }

    public C10577r(C10574o c10574o, C10571l c10571l) {
        this.f44939m = c10574o;
        this.f44940n = c10571l;
    }
}
