package p320k5;

import com.anilili.data.model.StreamItem;
import java.net.URI;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CancellationException;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.json.JSONObject;
import p013B4.C0340b;
import p041E6.C0900B;
import p041E6.C0913l;
import p041E6.C0916o;
import p050F6.AbstractC1130L;
import p050F6.AbstractC1145n;
import p050F6.AbstractC1147p;
import p050F6.AbstractC1148q;
import p050F6.C1127I;
import p050F6.C1157z;
import p059G6.C1329g;
import p059G6.C1330h;
import p068H7.C1497g;
import p091K4.C1995A1;
import p091K4.C2007B;
import p091K4.C2671x;
import p100L4.C2792A;
import p102L6.EnumC2975a;
import p111M6.AbstractC3097c;
import p129P.AbstractC3487a;
import p129P.AbstractC3488b;
import p136P7.C3591m;
import p152R6.C3998j;
import p174U3.AbstractC4759u;
import p188W.AbstractC5147m;
import p193W4.C5370l1;
import p195W6.AbstractC5444k;
import p195W6.C5457x;
import p259d7.AbstractC6904o;
import p259d7.C6892c;
import p259d7.C6901l;
import p259d7.C6911v;
import p266e7.AbstractC7049p;
import p266e7.AbstractC7055v;
import p266e7.AbstractC7056w;
import p266e7.C7045l;
import p266e7.C7047n;
import p266e7.EnumC7048o;
import p266e7.InterfaceC7037d;
import p273f5.C7200F0;
import p293h7.AbstractC7635F;
import p304j$.time.Instant;
import p304j$.util.Map;
import p304j$.util.concurrent.ConcurrentHashMap;
import p442z0.AbstractC12295c;
import p449z7.C12470D;
import p449z7.C12472F;

/* renamed from: k5.N3 */
/* loaded from: classes3.dex */
public final class C9115N3 {

    /* renamed from: a */
    public static final C9115N3 f38260a = new C9115N3();

    /* renamed from: b */
    public static final ConcurrentHashMap f38261b = new ConcurrentHashMap();

    /* renamed from: c */
    public static final ConcurrentHashMap f38262c = new ConcurrentHashMap();

    /* renamed from: d */
    public static final ConcurrentHashMap f38263d = new ConcurrentHashMap();

    /* renamed from: e */
    public static final C0916o f38264e = AbstractC12295c.m19507B(new C9405s3(0));

    /* renamed from: f */
    public static final int[] f38265f = {2, 0, 3, 1};

    /* renamed from: g */
    public static final List f38266g = AbstractC1148q.m2345h0("waterera", "ehgembxe", "dembed", "optimserve", "wideiptv", "bluetier", "cdnlivetv", "hdm1");

    /* renamed from: h */
    public static final List f38267h = AbstractC1148q.m2345h0("bluetier", "wideiptv", "cdnlivetv", "hdm1");

    /* renamed from: i */
    public static final List f38268i = AbstractC1148q.m2345h0("sytes.net", "ehgembxe");

    /* renamed from: j */
    public static final C7047n f38269j;

    /* renamed from: k */
    public static final C7047n f38270k;

    /* renamed from: l */
    public static final C7047n f38271l;

    /* renamed from: m */
    public static final C7047n f38272m;

    /* renamed from: n */
    public static final C7047n f38273n;

    /* renamed from: o */
    public static final C7047n f38274o;

    /* renamed from: p */
    public static final C7047n f38275p;

    /* renamed from: q */
    public static final C7047n f38276q;

    /* renamed from: r */
    public static final C7047n f38277r;

    /* renamed from: s */
    public static final C7047n f38278s;

    /* renamed from: t */
    public static final C7047n f38279t;

    /* renamed from: u */
    public static final C7047n f38280u;

    /* renamed from: v */
    public static final C7047n f38281v;

    /* renamed from: w */
    public static final C7047n f38282w;

    static {
        EnumC7048o enumC7048o = EnumC7048o.f28389n;
        EnumC7048o enumC7048o2 = EnumC7048o.f28391p;
        f38269j = new C7047n("<iframe\\b[^>]*>", AbstractC1130L.m2244W(enumC7048o, enumC7048o2));
        f38270k = new C7047n("\\bsrc\\s*=\\s*([\"'])(.*?)\\1", AbstractC1130L.m2244W(enumC7048o, enumC7048o2));
        f38271l = new C7047n("window\\._econfig\\s*=\\s*([\"'])(.*?)\\1", AbstractC1130L.m2244W(enumC7048o, enumC7048o2));
        f38272m = new C7047n("<script\\b[^>]*>(.*?)</script\\s*>", AbstractC1130L.m2244W(enumC7048o, enumC7048o2));
        f38273n = new C7047n("var\\s+(\\w+)\\s*=\\s*\\[([0-9,\\s]{500,})]", enumC7048o);
        f38274o = new C7047n(",\\s*\\w+\\s*=\\s*(\\d+)\\s*,\\s*\\w+\\s*=\\s*(\\d+)\\s*,");
        f38275p = new C7047n("([\"']ticketUrl[\"']\\s*:\\s*)([\"'])(.*?)\\2", AbstractC1130L.m2244W(enumC7048o, enumC7048o2));
        f38276q = new C7047n("streamUrl\\s*:\\s*[\"']((?:\\\\/|[^\"'])+)[\"']", AbstractC1130L.m2244W(enumC7048o, enumC7048o2));
        f38277r = new C7047n("function\\s+(\\w+)\\s*\\(s\\)\\s*\\{[^}]*atob", AbstractC1130L.m2244W(enumC7048o, enumC7048o2));
        f38278s = new C7047n("var\\s+(\\w+)\\s*=\\s*[\"']([A-Za-z0-9+/=_-]+)[\"']");
        f38279t = new C7047n("atob\\s*\\(\\s*([\"'])([A-Za-z0-9+/=_-]+)\\1\\s*\\)", enumC7048o);
        f38280u = new C7047n("/stream-([^/?#]+)\\.php", enumC7048o);
        f38281v = new C7047n("\\bURI\\s*=\\s*[\"']([^\"']+)[\"']", enumC7048o);
        f38282w = new C7047n("https:\\\\/\\\\/[^\\s\"'`<>]+?\\.m3u8[^\\s\"'`<>]*|https://[^\\s\"'`<>]+?\\.m3u8[^\\s\"'`<>]*", enumC7048o);
    }

    /* renamed from: a */
    public static void m15232a(C2007B c2007b, Object obj, Object obj2) {
        c2007b.mo3i(obj, obj2);
    }

    /* renamed from: b */
    public static String m15233b(String str, String str2) {
        Object obj;
        try {
            String uri = new URI(str).resolve(str2).toString();
            AbstractC5444k.m9025e(uri);
            boolean m12391I0 = AbstractC7056w.m12391I0(uri, "https://", true);
            obj = uri;
            if (!m12391I0) {
                obj = null;
            }
        } catch (Throwable th) {
            obj = AbstractC4759u.m7903z(th);
        }
        return (String) (obj instanceof C0913l ? null : obj);
    }

    /* renamed from: c */
    public static final StreamItem m15234c(C9423u3 c9423u3, C9186V3 c9186v3) {
        Object obj;
        C1329g m15247s = m15247s(c9423u3.f39787a, c9423u3.f39788b);
        String str = c9186v3.f38681g;
        Iterator it = ((C1330h) m15247s.entrySet()).iterator();
        while (true) {
            if (!it.hasNext()) {
                obj = null;
                break;
            }
            obj = it.next();
            if (AbstractC7056w.m12384B0((String) ((Map.Entry) obj).getKey(), "Referer", true)) {
                break;
            }
        }
        Map.Entry entry = (Map.Entry) obj;
        return new StreamItem(c9423u3.f39787a, "hls", str, null, entry != null ? (String) entry.getValue() : null, true, null, null, c9423u3.f39790d ? "live-webp-ts" : null, m15247s, true, 0L, null, null, 14336, null);
    }

    /*  JADX ERROR: JadxRuntimeException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't find top splitter block for handler:B:143:0x0370
        	at jadx.core.utils.BlockUtils.getTopSplitterForHandler(BlockUtils.java:1179)
        	at jadx.core.dex.visitors.regions.maker.ExcHandlersRegionMaker.collectHandlerRegions(ExcHandlersRegionMaker.java:53)
        	at jadx.core.dex.visitors.regions.maker.ExcHandlersRegionMaker.process(ExcHandlersRegionMaker.java:38)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:27)
        */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:100:0x02ab A[Catch: Exception -> 0x01be, CancellationException -> 0x03ed, TRY_ENTER, TryCatch #12 {CancellationException -> 0x03ed, blocks: (B:24:0x037d, B:36:0x0156, B:40:0x0182, B:41:0x0193, B:44:0x0199, B:47:0x01a3, B:62:0x01c6, B:64:0x01ca, B:68:0x01d9, B:69:0x01e7, B:71:0x01ed, B:73:0x01fc, B:76:0x01ff, B:215:0x0205, B:217:0x020a, B:219:0x0212, B:82:0x0227, B:83:0x0230, B:85:0x0236, B:86:0x023f, B:88:0x0258, B:89:0x0261, B:91:0x0267, B:92:0x0270, B:93:0x027a, B:95:0x0280, B:97:0x028f, B:98:0x02a2, B:100:0x02ab, B:103:0x02ba, B:108:0x02be, B:111:0x02ca, B:181:0x02d0, B:200:0x030e, B:194:0x031a, B:115:0x032d, B:118:0x0338, B:121:0x033f, B:123:0x0341, B:127:0x034d, B:21:0x0394, B:252:0x006a, B:268:0x00bb), top: B:7:0x002a }] */
    /* JADX WARN: Removed duplicated region for block: B:107:0x02be A[EDGE_INSN: B:107:0x02be->B:108:0x02be BREAK  A[LOOP:3: B:98:0x02a2->B:105:0x02a2], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:113:0x032c  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x0351  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x0395  */
    /* JADX WARN: Removed duplicated region for block: B:180:0x02d0 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:214:0x0205 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:245:0x03fd  */
    /* JADX WARN: Removed duplicated region for block: B:247:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:273:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:281:0x0107  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0131  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0199 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:71:0x01ed A[Catch: Exception -> 0x01be, CancellationException -> 0x03ed, LOOP:1: B:69:0x01e7->B:71:0x01ed, LOOP_END, TRY_ENTER, TRY_LEAVE, TryCatch #12 {CancellationException -> 0x03ed, blocks: (B:24:0x037d, B:36:0x0156, B:40:0x0182, B:41:0x0193, B:44:0x0199, B:47:0x01a3, B:62:0x01c6, B:64:0x01ca, B:68:0x01d9, B:69:0x01e7, B:71:0x01ed, B:73:0x01fc, B:76:0x01ff, B:215:0x0205, B:217:0x020a, B:219:0x0212, B:82:0x0227, B:83:0x0230, B:85:0x0236, B:86:0x023f, B:88:0x0258, B:89:0x0261, B:91:0x0267, B:92:0x0270, B:93:0x027a, B:95:0x0280, B:97:0x028f, B:98:0x02a2, B:100:0x02ab, B:103:0x02ba, B:108:0x02be, B:111:0x02ca, B:181:0x02d0, B:200:0x030e, B:194:0x031a, B:115:0x032d, B:118:0x0338, B:121:0x033f, B:123:0x0341, B:127:0x034d, B:21:0x0394, B:252:0x006a, B:268:0x00bb), top: B:7:0x002a }] */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0221  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0227 A[Catch: Exception -> 0x01be, CancellationException -> 0x03ed, TRY_ENTER, TRY_LEAVE, TryCatch #12 {CancellationException -> 0x03ed, blocks: (B:24:0x037d, B:36:0x0156, B:40:0x0182, B:41:0x0193, B:44:0x0199, B:47:0x01a3, B:62:0x01c6, B:64:0x01ca, B:68:0x01d9, B:69:0x01e7, B:71:0x01ed, B:73:0x01fc, B:76:0x01ff, B:215:0x0205, B:217:0x020a, B:219:0x0212, B:82:0x0227, B:83:0x0230, B:85:0x0236, B:86:0x023f, B:88:0x0258, B:89:0x0261, B:91:0x0267, B:92:0x0270, B:93:0x027a, B:95:0x0280, B:97:0x028f, B:98:0x02a2, B:100:0x02ab, B:103:0x02ba, B:108:0x02be, B:111:0x02ca, B:181:0x02d0, B:200:0x030e, B:194:0x031a, B:115:0x032d, B:118:0x0338, B:121:0x033f, B:123:0x0341, B:127:0x034d, B:21:0x0394, B:252:0x006a, B:268:0x00bb), top: B:7:0x002a }] */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0236 A[Catch: Exception -> 0x01be, CancellationException -> 0x03ed, TRY_ENTER, TRY_LEAVE, TryCatch #12 {CancellationException -> 0x03ed, blocks: (B:24:0x037d, B:36:0x0156, B:40:0x0182, B:41:0x0193, B:44:0x0199, B:47:0x01a3, B:62:0x01c6, B:64:0x01ca, B:68:0x01d9, B:69:0x01e7, B:71:0x01ed, B:73:0x01fc, B:76:0x01ff, B:215:0x0205, B:217:0x020a, B:219:0x0212, B:82:0x0227, B:83:0x0230, B:85:0x0236, B:86:0x023f, B:88:0x0258, B:89:0x0261, B:91:0x0267, B:92:0x0270, B:93:0x027a, B:95:0x0280, B:97:0x028f, B:98:0x02a2, B:100:0x02ab, B:103:0x02ba, B:108:0x02be, B:111:0x02ca, B:181:0x02d0, B:200:0x030e, B:194:0x031a, B:115:0x032d, B:118:0x0338, B:121:0x033f, B:123:0x0341, B:127:0x034d, B:21:0x0394, B:252:0x006a, B:268:0x00bb), top: B:7:0x002a }] */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0258 A[Catch: Exception -> 0x01be, CancellationException -> 0x03ed, TRY_ENTER, TRY_LEAVE, TryCatch #12 {CancellationException -> 0x03ed, blocks: (B:24:0x037d, B:36:0x0156, B:40:0x0182, B:41:0x0193, B:44:0x0199, B:47:0x01a3, B:62:0x01c6, B:64:0x01ca, B:68:0x01d9, B:69:0x01e7, B:71:0x01ed, B:73:0x01fc, B:76:0x01ff, B:215:0x0205, B:217:0x020a, B:219:0x0212, B:82:0x0227, B:83:0x0230, B:85:0x0236, B:86:0x023f, B:88:0x0258, B:89:0x0261, B:91:0x0267, B:92:0x0270, B:93:0x027a, B:95:0x0280, B:97:0x028f, B:98:0x02a2, B:100:0x02ab, B:103:0x02ba, B:108:0x02be, B:111:0x02ca, B:181:0x02d0, B:200:0x030e, B:194:0x031a, B:115:0x032d, B:118:0x0338, B:121:0x033f, B:123:0x0341, B:127:0x034d, B:21:0x0394, B:252:0x006a, B:268:0x00bb), top: B:7:0x002a }] */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0267 A[Catch: Exception -> 0x01be, CancellationException -> 0x03ed, TRY_ENTER, TRY_LEAVE, TryCatch #12 {CancellationException -> 0x03ed, blocks: (B:24:0x037d, B:36:0x0156, B:40:0x0182, B:41:0x0193, B:44:0x0199, B:47:0x01a3, B:62:0x01c6, B:64:0x01ca, B:68:0x01d9, B:69:0x01e7, B:71:0x01ed, B:73:0x01fc, B:76:0x01ff, B:215:0x0205, B:217:0x020a, B:219:0x0212, B:82:0x0227, B:83:0x0230, B:85:0x0236, B:86:0x023f, B:88:0x0258, B:89:0x0261, B:91:0x0267, B:92:0x0270, B:93:0x027a, B:95:0x0280, B:97:0x028f, B:98:0x02a2, B:100:0x02ab, B:103:0x02ba, B:108:0x02be, B:111:0x02ca, B:181:0x02d0, B:200:0x030e, B:194:0x031a, B:115:0x032d, B:118:0x0338, B:121:0x033f, B:123:0x0341, B:127:0x034d, B:21:0x0394, B:252:0x006a, B:268:0x00bb), top: B:7:0x002a }] */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0280 A[Catch: Exception -> 0x01be, CancellationException -> 0x03ed, LOOP:2: B:93:0x027a->B:95:0x0280, LOOP_END, TRY_ENTER, TRY_LEAVE, TryCatch #12 {CancellationException -> 0x03ed, blocks: (B:24:0x037d, B:36:0x0156, B:40:0x0182, B:41:0x0193, B:44:0x0199, B:47:0x01a3, B:62:0x01c6, B:64:0x01ca, B:68:0x01d9, B:69:0x01e7, B:71:0x01ed, B:73:0x01fc, B:76:0x01ff, B:215:0x0205, B:217:0x020a, B:219:0x0212, B:82:0x0227, B:83:0x0230, B:85:0x0236, B:86:0x023f, B:88:0x0258, B:89:0x0261, B:91:0x0267, B:92:0x0270, B:93:0x027a, B:95:0x0280, B:97:0x028f, B:98:0x02a2, B:100:0x02ab, B:103:0x02ba, B:108:0x02be, B:111:0x02ca, B:181:0x02d0, B:200:0x030e, B:194:0x031a, B:115:0x032d, B:118:0x0338, B:121:0x033f, B:123:0x0341, B:127:0x034d, B:21:0x0394, B:252:0x006a, B:268:0x00bb), top: B:7:0x002a }] */
    /* JADX WARN: Removed duplicated region for block: B:9:0x002c  */
    /* JADX WARN: Type inference failed for: r10v0 */
    /* JADX WARN: Type inference failed for: r10v12 */
    /* JADX WARN: Type inference failed for: r10v21 */
    /* JADX WARN: Type inference failed for: r10v29 */
    /* JADX WARN: Type inference failed for: r10v30, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r10v6 */
    /* JADX WARN: Type inference failed for: r10v8, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r11v0 */
    /* JADX WARN: Type inference failed for: r11v3 */
    /* JADX WARN: Type inference failed for: r11v4 */
    /* JADX WARN: Type inference failed for: r5v0, types: [int] */
    /* JADX WARN: Type inference failed for: r5v13 */
    /* JADX WARN: Type inference failed for: r5v22, types: [W6.x] */
    /* JADX WARN: Type inference failed for: r5v43, types: [W6.x] */
    /* JADX WARN: Type inference failed for: r5v46 */
    /* JADX WARN: Type inference failed for: r5v7 */
    /* JADX WARN: Type inference failed for: r5v9, types: [W6.x] */
    /* JADX WARN: Type inference failed for: r7v0 */
    /* JADX WARN: Type inference failed for: r7v3 */
    /* JADX WARN: Type inference failed for: r7v37 */
    /* JADX WARN: Type inference failed for: r7v39 */
    /* JADX WARN: Type inference failed for: r7v4, types: [F6.m] */
    /* JADX WARN: Type inference failed for: r7v40 */
    /* JADX WARN: Type inference failed for: r7v45 */
    /* JADX WARN: Type inference failed for: r8v0 */
    /* JADX WARN: Type inference failed for: r8v15 */
    /* JADX WARN: Type inference failed for: r8v29 */
    /* JADX WARN: Type inference failed for: r8v34, types: [java.lang.String, java.util.Iterator] */
    /* JADX WARN: Type inference failed for: r8v36 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:130:0x0395 -> B:25:0x037f). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:171:0x030e -> B:87:0x02ca). Please report as a decompilation issue!!! */
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final java.lang.Object m15235d(p320k5.C9186V3 r20, java.lang.String r21, p449z7.C12470D r22, p111M6.AbstractC3097c r23) {
        /*
            Method dump skipped, instructions count: 1042
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p320k5.C9115N3.m15235d(k5.V3, java.lang.String, z7.D, M6.c):java.lang.Object");
    }

    /* renamed from: e */
    public static C1497g m15236e(String str, String str2) {
        C12472F c12472f = new C12472F();
        c12472f.m19719i(str);
        c12472f.m19715e("User-Agent", "Mozilla/5.0 (Macintosh; Intel Mac OS X 10_15_7) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/131.0.0.0 Safari/537.36");
        c12472f.m19715e("Referer", str2);
        c12472f.m19715e("Accept", "text/html,application/xhtml+xml,application/x-mpegURL,*/*;q=0.8");
        c12472f.m19715e("Cache-Control", "no-cache, no-store");
        return c12472f.m19712b();
    }

    /* renamed from: g */
    public static byte[] m15237g(String str) {
        String m12389G0 = AbstractC7056w.m12389G0(AbstractC7056w.m12389G0(AbstractC7049p.m12333E1(str).toString(), '-', '+'), '_', '/');
        String str2 = m12389G0 + AbstractC7056w.m12387E0((4 - (m12389G0.length() % 4)) % 4, "=");
        AbstractC5444k.m9028h(str2, "value");
        C3591m c3591m = C3591m.f12992p;
        C3591m m5105j = C2792A.m5105j(str2);
        if (m5105j != null) {
            return m5105j.mo6604r();
        }
        throw new IllegalArgumentException("Invalid Base64");
    }

    /* renamed from: h */
    public static String m15238h(String str) {
        String str2;
        String str3;
        C7045l m12323b = f38277r.m12323b(str, 0);
        if (m12323b == null || (str2 = (String) AbstractC1147p.m2302N0(1, m12323b.m12317a())) == null) {
            return null;
        }
        String quote = Pattern.quote(str2);
        AbstractC5444k.m9027g(quote, "quote(...)");
        String m8443n = AbstractC5147m.m8443n("var\\s+(\\w+)\\s*=\\s*((?:", quote.concat("\\(\\w+\\)"), "\\s*\\+?\\s*)+);\\s*var\\s+_p2pMode");
        Set m2244W = AbstractC1130L.m2244W(EnumC7048o.f28389n, EnumC7048o.f28391p);
        AbstractC5444k.m9028h(m8443n, "pattern");
        Iterator it = m2244W.iterator();
        int i8 = 0;
        while (it.hasNext()) {
            i8 |= ((EnumC7048o) ((InterfaceC7037d) it.next())).f28393m;
        }
        Pattern compile = Pattern.compile(m8443n, C2792A.m5099a(i8));
        AbstractC5444k.m9027g(compile, "compile(...)");
        Matcher matcher = compile.matcher(str);
        AbstractC5444k.m9027g(matcher, "matcher(...)");
        C7045l m6403k = AbstractC3488b.m6403k(matcher, 0, str);
        if (m6403k == null || (str3 = (String) AbstractC1147p.m2302N0(2, m6403k.m12317a())) == null) {
            return null;
        }
        C6892c m12321c = C7047n.m12321c(f38278s, str);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        C6901l c6901l = new C6901l(m12321c);
        while (c6901l.hasNext()) {
            C7045l c7045l = (C7045l) c6901l.next();
            linkedHashMap.put(((C1127I) c7045l.m12317a()).get(1), ((C1127I) c7045l.m12317a()).get(2));
        }
        String quote2 = Pattern.quote(str2);
        AbstractC5444k.m9027g(quote2, "quote(...)");
        String m12208u0 = AbstractC6904o.m12208u0(C7047n.m12321c(new C7047n(quote2.concat("\\((\\w+)\\)")), str3), "", new C5370l1(20, linkedHashMap), 30);
        if (m15245q(m12208u0)) {
            return m12208u0;
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00f3 A[Catch: all -> 0x008d, TryCatch #0 {all -> 0x008d, blocks: (B:6:0x001c, B:9:0x0038, B:11:0x0042, B:13:0x005e, B:22:0x0090, B:24:0x00c8, B:27:0x00d1, B:28:0x00e2, B:29:0x00ed, B:31:0x00f3, B:34:0x0100, B:39:0x0104, B:46:0x00da), top: B:5:0x001c }] */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0112  */
    /* JADX WARN: Type inference failed for: r12v21, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r12v6, types: [E6.l] */
    /* renamed from: i */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static List m15239i(String str) {
        String str2;
        C1157z c1157z;
        JSONObject jSONObject;
        String optString;
        String optString2;
        List m2345h0;
        C7045l m12323b = f38271l.m12323b(str, 0);
        C1157z c1157z2 = C1157z.f3959m;
        if (m12323b == null || (str2 = (String) AbstractC1147p.m2302N0(2, m12323b.m12317a())) == null) {
            return c1157z2;
        }
        try {
            byte[] m15237g = m15237g(str2);
            Charset charset = StandardCharsets.ISO_8859_1;
            AbstractC5444k.m9027g(charset, "ISO_8859_1");
            String str3 = new String(m15237g, charset);
            int length = (str3.length() + 3) / 4;
            String[] strArr = new String[4];
            for (int i8 = 0; i8 < 4; i8++) {
                int i9 = i8 * length;
                if (i9 >= str3.length()) {
                    return c1157z2;
                }
                String substring = str3.substring(i9, Math.min(str3.length(), i9 + length));
                AbstractC5444k.m9027g(substring, "substring(...)");
                if (substring.length() < 5) {
                    return c1157z2;
                }
                StringBuilder sb = new StringBuilder(substring.length() - 1);
                sb.append((CharSequence) substring, 0, 3);
                sb.append((CharSequence) substring, 4, substring.length());
                String obj = sb.toString();
                int i10 = f38265f[i8];
                byte[] m15237g2 = m15237g(obj);
                Charset charset2 = StandardCharsets.ISO_8859_1;
                AbstractC5444k.m9027g(charset2, "ISO_8859_1");
                strArr[i10] = new String(m15237g2, charset2);
            }
            byte[] m15237g3 = m15237g(AbstractC1145n.m2281o0(strArr, "", new C9023D1(15), 30));
            Charset charset3 = StandardCharsets.UTF_8;
            AbstractC5444k.m9027g(charset3, "UTF_8");
            jSONObject = new JSONObject(new String(m15237g3, charset3));
            optString = jSONObject.optString("stream_url");
            optString2 = jSONObject.optString("stream_url_nop2p");
        } catch (Throwable th) {
            c1157z = AbstractC4759u.m7903z(th);
        }
        if (!jSONObject.optBoolean("url_nop2p", false) && jSONObject.optBoolean("p2p", true)) {
            m2345h0 = AbstractC1148q.m2345h0(optString, optString2);
            ArrayList arrayList = new ArrayList();
            for (Object obj2 : m2345h0) {
                if (m15245q((String) obj2)) {
                    arrayList.add(obj2);
                }
            }
            c1157z = AbstractC1147p.m2295G0(arrayList);
            if (!(c1157z instanceof C0913l)) {
                c1157z2 = c1157z;
            }
            return c1157z2;
        }
        m2345h0 = AbstractC1148q.m2345h0(optString2, optString);
        ArrayList arrayList2 = new ArrayList();
        while (r12.hasNext()) {
        }
        c1157z = AbstractC1147p.m2295G0(arrayList2);
        if (!(c1157z instanceof C0913l)) {
        }
        return c1157z2;
    }

    /* renamed from: j */
    public static String m15240j(String str) {
        return AbstractC7049p.m12333E1(AbstractC7056w.m12388F0(AbstractC7056w.m12388F0(str, "&amp;", "&", true), "&#38;", "&", true)).toString();
    }

    /* renamed from: k */
    public static String m15241k(int i8, int i9, String str) {
        StringBuilder sb = new StringBuilder(str.length() / 4);
        int i10 = 0;
        boolean z8 = false;
        for (int i11 = 0; i11 < str.length(); i11++) {
            char charAt = str.charAt(i11);
            if ('0' <= charAt && charAt < ':') {
                i10 = (charAt - '0') + (i10 * 10);
                z8 = true;
            } else if (z8) {
                sb.append((char) ((((i10 ^ i8) - i9) + 256) & 255));
                i10 = 0;
                z8 = false;
            }
        }
        if (z8) {
            sb.append((char) ((((i8 ^ i10) - i9) + 256) & 255));
        }
        String sb2 = sb.toString();
        AbstractC5444k.m9027g(sb2, "toString(...)");
        return sb2;
    }

    /* renamed from: l */
    public static String m15242l(String str) {
        return AbstractC7056w.m12388F0(AbstractC7056w.m12388F0(m15240j(str), "\\/", "/", false), "\\u0026", "&", true);
    }

    /* renamed from: o */
    public static List m15243o(String str, String str2) {
        return AbstractC6904o.m12199B0(AbstractC6904o.m12204q0(AbstractC6904o.m12210w0(new C3998j(AbstractC6904o.m12205r0(AbstractC6904o.m12211x0(C7047n.m12321c(f38269j, str), new C1995A1(str2, 28)), new C9023D1(16)), new C9392r(9), 1), C8998A3.f37675t), new C0340b(22)));
    }

    /* renamed from: p */
    public static void m15244p(C9186V3 c9186v3, boolean z8, int i8) {
        int i9 = 0;
        boolean z9 = (i8 & 2) == 0;
        if ((i8 & 4) != 0) {
            z8 = false;
        }
        AbstractC5444k.m9028h(c9186v3, "variant");
        ArrayList m2317c1 = AbstractC1147p.m2317c1(AbstractC4759u.m7871M(c9186v3.f38678d), c9186v3.f38683i);
        String str = (String) f38262c.remove(m15250w(c9186v3));
        ConcurrentHashMap concurrentHashMap = f38263d;
        ConcurrentHashMap concurrentHashMap2 = f38261b;
        if (!z9) {
            if (str == null || !m2317c1.contains(str)) {
                return;
            }
            concurrentHashMap2.remove(str);
            concurrentHashMap.put(str, Long.valueOf(System.currentTimeMillis() + (z8 ? 8000L : 300000L)));
            return;
        }
        int size = m2317c1.size();
        while (i9 < size) {
            Object obj = m2317c1.get(i9);
            i9++;
            String str2 = (String) obj;
            concurrentHashMap2.remove(str2);
            concurrentHashMap.remove(str2);
        }
    }

    /* renamed from: q */
    public static boolean m15245q(String str) {
        return AbstractC7056w.m12391I0(str, "https://", true) && AbstractC7049p.m12340O0(AbstractC7049p.m12376y1('#', str, str), ".m3u8", true);
    }

    /* renamed from: r */
    public static C9459y3 m15246r(String str) {
        Long l8;
        String str2;
        C6911v m12210w0 = AbstractC6904o.m12210w0(AbstractC7049p.m12358g1(str), C9016C3.f37745u);
        Iterator it = m12210w0.f27721a.iterator();
        long j8 = 4000;
        String str3 = "";
        String str4 = str3;
        String str5 = str4;
        Object obj = null;
        Long l9 = null;
        while (it.hasNext()) {
            String str6 = (String) m12210w0.f27722b.mo350c(it.next());
            if (AbstractC7056w.m12391I0(str6, "#EXT-X-MEDIA-SEQUENCE:", true)) {
                str5 = AbstractC7049p.m12333E1(AbstractC7049p.m12373v1(':', str6, str6)).toString();
            } else if (AbstractC7056w.m12391I0(str6, "#EXT-X-TARGETDURATION:", true)) {
                Double m12381w0 = AbstractC7055v.m12381w0(AbstractC7049p.m12333E1(AbstractC7049p.m12373v1(':', str6, str6)).toString());
                if (m12381w0 != null) {
                    if (m12381w0.doubleValue() <= 0.0d) {
                        m12381w0 = null;
                    }
                    if (m12381w0 != null) {
                        j8 = (long) (m12381w0.doubleValue() * 1000.0d);
                    }
                }
            } else if (AbstractC7056w.m12391I0(str6, "#EXT-X-PROGRAM-DATE-TIME:", true)) {
                try {
                    obj = Long.valueOf(Instant.parse(AbstractC7049p.m12333E1(AbstractC7049p.m12373v1(':', str6, str6)).toString()).toEpochMilli());
                } catch (Throwable th) {
                    obj = AbstractC4759u.m7903z(th);
                }
                if (obj instanceof C0913l) {
                    obj = null;
                }
            } else if (AbstractC7056w.m12391I0(str6, "#EXTINF:", true)) {
                String m12373v1 = AbstractC7049p.m12373v1(':', str6, str6);
                Double m12381w02 = AbstractC7055v.m12381w0(AbstractC7049p.m12333E1(AbstractC7049p.m12376y1(',', m12373v1, m12373v1)).toString());
                Long valueOf = m12381w02 != null ? Long.valueOf((long) (m12381w02.doubleValue() * 1000.0d)) : null;
                if (valueOf != null && (l8 = (Long) obj) != null) {
                    l9 = Long.valueOf(valueOf.longValue() + l8.longValue());
                    obj = l9;
                }
            } else if (AbstractC7056w.m12391I0(str6, "#EXT-X-PART:", true) || AbstractC7056w.m12391I0(str6, "#EXT-X-PRELOAD-HINT:", true)) {
                C7045l m12323b = f38281v.m12323b(str6, 0);
                if (m12323b != null && (str2 = (String) AbstractC1147p.m2302N0(1, m12323b.m12317a())) != null) {
                    str4 = m15251x(str2);
                }
            } else if (!AbstractC7049p.m12354c1(str6) && !AbstractC7049p.m12371t1(str6, '#')) {
                str3 = m15251x(str6);
            }
        }
        if (AbstractC7049p.m12354c1(str3) && AbstractC7049p.m12354c1(str4)) {
            throw new IllegalStateException("Live playlist contained no edge");
        }
        String l10 = l9 != null ? l9.toString() : null;
        return new C9459y3(j8, AbstractC1147p.m2306R0(AbstractC1148q.m2345h0(str5, str3, str4, l10 != null ? l10 : ""), "|", null, null, 0, null, null, 62));
    }

    /* renamed from: s */
    public static C1329g m15247s(String str, String str2) {
        Object m7903z;
        try {
            String host = new URI(str).getHost();
            if (host == null) {
                host = "";
            }
            m7903z = host.toLowerCase(Locale.ROOT);
            AbstractC5444k.m9027g(m7903z, "toLowerCase(...)");
        } catch (Throwable th) {
            m7903z = AbstractC4759u.m7903z(th);
        }
        if (m7903z instanceof C0913l) {
            m7903z = "";
        }
        String str3 = (String) m7903z;
        List list = f38267h;
        if (!(list instanceof Collection) || !list.isEmpty()) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                if (AbstractC7049p.m12340O0(str3, (CharSequence) it.next(), false)) {
                    str2 = "";
                    break;
                }
            }
        }
        List list2 = f38268i;
        if (!(list2 instanceof Collection) || !list2.isEmpty()) {
            Iterator it2 = list2.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    break;
                }
                if (AbstractC7049p.m12340O0(str3, (CharSequence) it2.next(), false)) {
                    str2 = "https://ehgembxe.cfd/";
                    break;
                }
            }
        }
        C1329g c1329g = new C1329g();
        c1329g.put("User-Agent", "Mozilla/5.0 (Macintosh; Intel Mac OS X 10_15_7) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/131.0.0.0 Safari/537.36");
        c1329g.put("Accept", "*/*");
        if (!AbstractC7049p.m12354c1(str2)) {
            c1329g.put("Referer", str2);
            String m15249u = m15249u(str2);
            if (AbstractC7049p.m12354c1(m15249u)) {
                m15249u = null;
            }
            if (m15249u != null) {
                c1329g.put("Origin", m15249u);
            }
        }
        return c1329g.m2804c();
    }

    /* renamed from: t */
    public static C12472F m15248t(String str, C9423u3 c9423u3) {
        C12472F c12472f = new C12472F();
        c12472f.m19719i(str);
        Map.EL.forEach(m15247s(str, c9423u3.f39788b), new C2671x(new C2007B(2, 8, C12472F.class, c12472f, "header", "header(Ljava/lang/String;Ljava/lang/String;)Lokhttp3/Request$Builder;"), 2));
        c12472f.m19715e("Cache-Control", "no-cache, no-store");
        return c12472f;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x004b  */
    /* renamed from: u */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static String m15249u(String str) {
        Object m7903z;
        URI uri;
        String scheme;
        String host;
        try {
            uri = new URI(str);
            scheme = uri.getScheme();
        } catch (Throwable th) {
            m7903z = AbstractC4759u.m7903z(th);
        }
        if (scheme != null && !AbstractC7049p.m12354c1(scheme) && (host = uri.getHost()) != null && !AbstractC7049p.m12354c1(host)) {
            m7903z = uri.getScheme() + "://" + uri.getHost();
            return (String) (m7903z instanceof C0913l ? "" : m7903z);
        }
        m7903z = "";
        return (String) (m7903z instanceof C0913l ? "" : m7903z);
    }

    /* renamed from: w */
    public static String m15250w(C9186V3 c9186v3) {
        return AbstractC1147p.m2306R0(AbstractC1147p.m2317c1(AbstractC4759u.m7871M(c9186v3.f38678d), c9186v3.f38683i), "\n", null, null, 0, null, null, 62);
    }

    /* renamed from: x */
    public static String m15251x(String str) {
        Object m7903z;
        String m15240j = m15240j(str);
        try {
            URI uri = new URI(m15240j);
            String host = uri.getHost();
            String str2 = "";
            if (host == null) {
                host = "";
            }
            String path = uri.getPath();
            if (path == null) {
                path = "";
            }
            String fragment = uri.getFragment();
            if (fragment != null) {
                str2 = fragment;
            }
            m7903z = AbstractC1147p.m2306R0(AbstractC1148q.m2345h0(host, path, str2), "|", null, null, 0, null, null, 62);
        } catch (Throwable th) {
            m7903z = AbstractC4759u.m7903z(th);
        }
        Object m12376y1 = AbstractC7049p.m12376y1('?', m15240j, m15240j);
        if (m7903z instanceof C0913l) {
            m7903z = m12376y1;
        }
        return (String) m7903z;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(10:0|1|(2:3|(6:5|6|7|(1:(1:(1:(1:(3:13|14|15)(2:17|18))(11:19|20|21|22|23|24|25|26|27|(2:28|(2:30|(1:32)(1:33))(3:49|50|(2:52|(1:54))(2:55|(1:59)(2:57|58))))|40))(4:69|70|71|(2:73|74)(1:76)))(1:77))(2:113|(1:115)(2:117|118))|78|(2:80|(2:109|110)(2:84|(2:86|(6:88|89|(3:92|(1:99)(6:94|95|96|(2:98|40)|71|(0)(0))|90)|100|101|(1:105)(2:103|104))(4:106|27|(3:28|(0)(0)|32)|40))(2:107|108)))(2:111|112)))|123|6|7|(0)(0)|78|(0)(0)|(1:(0))) */
    /* JADX WARN: Code restructure failed: missing block: B:116:0x00c4, code lost:
    
        if (r3 == r7) goto L97;
     */
    /* JADX WARN: Code restructure failed: missing block: B:119:0x0170, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:120:0x0175, code lost:
    
        throw r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:121:0x008e, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:122:0x0172, code lost:
    
        r8.f22113m = r0;
        r1 = r1;
        r2 = r2;
        r8 = r8;
        r9 = r9;
        r12 = r12;
        r13 = r13;
        r15 = r15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x01be, code lost:
    
        r14.f38170p = r12;
        r14.f38171q = r13;
        r14.f38172r = r10;
        r14.f38173s = r5;
        r14.f38174t = r2;
        r14.f38175u = r4;
        r14.f38176v = r1;
        r14.f38177w = r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x01cf, code lost:
    
        r14.f38169A = 3;
        r0 = m15253z(r0, r12, r13, r14);
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x01d5, code lost:
    
        if (r0 != r7) goto L77;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x01d9, code lost:
    
        r6 = r5;
        r8 = r10;
        r10 = r13;
        r5 = r2;
        r2 = r4;
        r4 = r0;
        r0 = r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x01f4, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x01ee, code lost:
    
        r6 = r4;
        r4 = r2;
        r2 = r6;
        r8 = r10;
        r10 = r13;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0252  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x01ac  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0205 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:73:0x016b A[Catch: Exception -> 0x008e, CancellationException -> 0x0170, TRY_LEAVE, TryCatch #7 {CancellationException -> 0x0170, Exception -> 0x008e, blocks: (B:70:0x0089, B:71:0x0161, B:73:0x016b, B:96:0x0149), top: B:7:0x0031 }] */
    /* JADX WARN: Removed duplicated region for block: B:76:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00e0  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0033  */
    /* JADX WARN: Type inference failed for: r12v0 */
    /* JADX WARN: Type inference failed for: r12v1 */
    /* JADX WARN: Type inference failed for: r12v3, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r12v33 */
    /* JADX WARN: Type inference failed for: r12v34 */
    /* JADX WARN: Type inference failed for: r13v0 */
    /* JADX WARN: Type inference failed for: r13v1 */
    /* JADX WARN: Type inference failed for: r13v20 */
    /* JADX WARN: Type inference failed for: r13v21 */
    /* JADX WARN: Type inference failed for: r13v3 */
    /* JADX WARN: Type inference failed for: r15v0 */
    /* JADX WARN: Type inference failed for: r15v1 */
    /* JADX WARN: Type inference failed for: r15v3 */
    /* JADX WARN: Type inference failed for: r15v6 */
    /* JADX WARN: Type inference failed for: r15v7 */
    /* JADX WARN: Type inference failed for: r1v12 */
    /* JADX WARN: Type inference failed for: r1v2, types: [int] */
    /* JADX WARN: Type inference failed for: r1v23, types: [int] */
    /* JADX WARN: Type inference failed for: r1v33 */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.lang.Object, java.util.Iterator] */
    /* JADX WARN: Type inference failed for: r2v21, types: [java.util.Iterator] */
    /* JADX WARN: Type inference failed for: r2v30 */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARN: Type inference failed for: r8v0, types: [int] */
    /* JADX WARN: Type inference failed for: r8v1, types: [W6.x] */
    /* JADX WARN: Type inference failed for: r8v14 */
    /* JADX WARN: Type inference failed for: r8v15 */
    /* JADX WARN: Type inference failed for: r8v3 */
    /* JADX WARN: Type inference failed for: r9v0, types: [k5.N3] */
    /* JADX WARN: Type inference failed for: r9v1 */
    /* JADX WARN: Type inference failed for: r9v3, types: [java.lang.CharSequence] */
    /* JADX WARN: Type inference failed for: r9v8 */
    /* JADX WARN: Type inference failed for: r9v9 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:38:0x01d9 -> B:23:0x01e0). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:90:0x015d -> B:67:0x0161). Please report as a decompilation issue!!! */
    /* renamed from: y */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object m15252y(C9423u3 c9423u3, C12470D c12470d, String str, int i8, AbstractC3097c abstractC3097c) {
        C9097L3 c9097l3;
        ?? r8;
        int i9;
        C12470D c12470d2;
        String m12338J1;
        C5457x c5457x;
        C5457x c5457x2;
        C9423u3 c9423u32;
        C12470D c12470d3;
        Iterator it;
        C9097L3 c9097l32;
        String str2;
        String str3;
        Exception e3;
        boolean booleanValue;
        String str4;
        C9423u3 c9423u33;
        String str5;
        C5457x c5457x3;
        Object obj;
        C9423u3 c9423u34 = c9423u3;
        C12470D c12470d4 = c12470d;
        int i10 = i8;
        int i11 = 14;
        if (abstractC3097c instanceof C9097L3) {
            c9097l3 = (C9097L3) abstractC3097c;
            int i12 = c9097l3.f38169A;
            if ((i12 & Integer.MIN_VALUE) != 0) {
                c9097l3.f38169A = i12 - Integer.MIN_VALUE;
                Object obj2 = c9097l3.f38180z;
                EnumC2975a enumC2975a = EnumC2975a.f10724m;
                r8 = c9097l3.f38169A;
                ?? r9 = f38260a;
                ?? r15 = 6;
                ?? r12 = 4;
                ?? r13 = 3;
                if (r8 != 0) {
                    AbstractC4759u.m7881Y(obj2);
                    if (i10 >= 3) {
                        throw new IllegalStateException("Live playlist nesting was too deep");
                    }
                    c9097l3.f38170p = c9423u34;
                    c9097l3.f38171q = c12470d4;
                    c9097l3.f38178x = i10 == true ? 1 : 0;
                    c9097l3.f38169A = 1;
                    obj2 = AbstractC9053G4.m15176g(c12470d4, m15248t(str, c9423u34).m19712b(), new C9023D1(11), c9097l3);
                    c12470d2 = c12470d4;
                    i9 = i10;
                } else {
                    if (r8 != 1) {
                        if (r8 == 2) {
                            ?? r14 = c9097l3.f38178x;
                            ?? r22 = (Iterator) c9097l3.f38175u;
                            C5457x c5457x4 = c9097l3.f38174t;
                            String str6 = c9097l3.f38173s;
                            String str7 = c9097l3.f38172r;
                            C12470D c12470d5 = (C12470D) c9097l3.f38171q;
                            C9423u3 c9423u35 = c9097l3.f38170p;
                            AbstractC4759u.m7881Y(obj2);
                            c12470d4 = r14;
                            i10 = r22;
                            r8 = c5457x4;
                            r9 = str6;
                            r12 = str7;
                            r13 = c12470d5;
                            r15 = c9423u35;
                            C9423u3 c9423u36 = (C9423u3) obj2;
                            return !AbstractC7049p.m12340O0(r9, "#EXT-X-MEDIA:", true) ? C9423u3.m15654a(c9423u36, r12, null, false, 14) : c9423u36;
                        }
                        if (r8 != 3) {
                            if (r8 != 4) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            booleanValue = c9097l3.f38179y;
                            String str8 = (String) c9097l3.f38171q;
                            c9423u33 = c9097l3.f38170p;
                            AbstractC4759u.m7881Y(obj2);
                            str2 = str8;
                            str4 = null;
                            return C9423u3.m15654a(c9423u33, str2, str4, booleanValue, 6);
                        }
                        C5457x c5457x5 = c9097l3.f38177w;
                        it = c9097l3.f38176v;
                        C5457x c5457x6 = (C5457x) c9097l3.f38175u;
                        C5457x c5457x7 = c9097l3.f38174t;
                        str3 = c9097l3.f38173s;
                        String str9 = c9097l3.f38172r;
                        C12470D c12470d6 = (C12470D) c9097l3.f38171q;
                        C9423u3 c9423u37 = c9097l3.f38170p;
                        try {
                            try {
                                AbstractC4759u.m7881Y(obj2);
                                c9423u32 = c9423u37;
                                c9097l32 = c9097l3;
                                str5 = str3;
                                c5457x3 = c5457x7;
                                obj = obj2;
                            } catch (CancellationException e8) {
                                throw e8;
                            }
                        } catch (Exception e9) {
                            c5457x7.f22113m = e9;
                            c5457x2 = c5457x6;
                            c5457x = c5457x7;
                            c12470d3 = c12470d6;
                            c9423u32 = c9423u37;
                            c9097l32 = c9097l3;
                        }
                        try {
                        } catch (Exception e10) {
                            e3 = e10;
                            C5457x c5457x8 = c5457x3;
                            str3 = str5;
                            C9097L3 c9097l33 = c9097l32;
                            C9423u3 c9423u38 = c9423u32;
                            c5457x8.f22113m = e3;
                            C5457x c5457x9 = c5457x8;
                            c5457x2 = c5457x6;
                            c5457x = c5457x9;
                            c12470d3 = c12470d6;
                            c9423u32 = c9423u38;
                            c9097l32 = c9097l33;
                            str2 = str9;
                            while (true) {
                                if (it.hasNext()) {
                                }
                            }
                            return enumC2975a;
                        }
                        c5457x5.f22113m = obj;
                        c5457x2 = c5457x6;
                        c5457x = c5457x3;
                        str3 = str5;
                        c12470d3 = c12470d6;
                        str2 = str9;
                        while (true) {
                            if (it.hasNext()) {
                                String m15233b = m15233b(str2, m15240j((String) it.next()));
                                if (m15233b != null) {
                                    try {
                                        break;
                                    } catch (Exception e11) {
                                        e3 = e11;
                                    }
                                }
                            } else {
                                Boolean bool = (Boolean) c5457x2.f22113m;
                                if (bool == null) {
                                    Exception exc = (Exception) c5457x.f22113m;
                                    if (exc != null) {
                                        throw exc;
                                    }
                                    throw new IllegalStateException("No working live segments");
                                }
                                booleanValue = bool.booleanValue();
                                c9097l32.f38170p = c9423u32;
                                c9097l32.f38171q = str2;
                                c9097l32.f38172r = null;
                                c9097l32.f38173s = null;
                                c9097l32.f38174t = null;
                                c9097l32.f38175u = null;
                                c9097l32.f38176v = null;
                                c9097l32.f38177w = null;
                                c9097l32.f38179y = booleanValue;
                                c9097l32.f38169A = 4;
                                str4 = null;
                                if (r9.m15254f(str2, str3, c9423u32, c12470d3, c9097l32) != enumC2975a) {
                                    c9423u33 = c9423u32;
                                }
                            }
                        }
                        return enumC2975a;
                    }
                    int i13 = c9097l3.f38178x;
                    C12470D c12470d7 = (C12470D) c9097l3.f38171q;
                    C9423u3 c9423u39 = c9097l3.f38170p;
                    AbstractC4759u.m7881Y(obj2);
                    i9 = i13;
                    c9423u34 = c9423u39;
                    c12470d2 = c12470d7;
                }
                C9441w3 c9441w3 = (C9441w3) obj2;
                String str10 = c9441w3.f39867b;
                m12338J1 = AbstractC7049p.m12338J1(c9441w3.f39866a, 65279, ' ', '\n', '\r', '\t');
                if (AbstractC7056w.m12391I0(m12338J1, "#EXTM3U", false)) {
                    throw new IllegalStateException(AbstractC5147m.m8442m(new URI(str10).getHost(), " did not return HLS").toString());
                }
                if (AbstractC7049p.m12340O0(m12338J1, "#EXT-X-ENDLIST", true) || AbstractC7049p.m12340O0(m12338J1, "#EXT-X-PLAYLIST-TYPE:VOD", true)) {
                    throw new IllegalStateException("Live source returned a finished clip");
                }
                List m12199B0 = AbstractC6904o.m12199B0(AbstractC6904o.m12205r0(AbstractC6904o.m12210w0(AbstractC7049p.m12358g1(m12338J1), C9106M3.f38226u), new C9023D1(i11)));
                if (m12199B0.isEmpty()) {
                    throw new IllegalStateException("Live playlist contained no media");
                }
                if (!AbstractC7049p.m12340O0(m12338J1, "#EXT-X-STREAM-INF", true)) {
                    c5457x = new C5457x();
                    c5457x2 = new C5457x();
                    Iterator it2 = AbstractC1147p.m2326l1(AbstractC1147p.m2327m1(3, m12199B0), 2).iterator();
                    c9423u32 = c9423u34;
                    c12470d3 = c12470d2;
                    it = it2;
                    c9097l32 = c9097l3;
                    str2 = str10;
                    str3 = m12338J1;
                    while (true) {
                        if (it.hasNext()) {
                        }
                    }
                    return enumC2975a;
                }
                C5457x c5457x10 = new C5457x();
                C9423u3 c9423u310 = c9423u34;
                C12470D c12470d8 = c12470d2;
                ?? r16 = i9;
                ?? r23 = AbstractC1147p.m2326l1(m12199B0, 6).iterator();
                String str11 = str10;
                C5457x c5457x11 = c5457x10;
                String str12 = m12338J1;
                while (r23.hasNext()) {
                    String m15233b2 = m15233b(str11, m15240j((String) r23.next()));
                    if (m15233b2 != null) {
                        int i14 = r16 + 1;
                        c9097l3.f38170p = c9423u310;
                        c9097l3.f38171q = c12470d8;
                        c9097l3.f38172r = str11;
                        c9097l3.f38173s = str12;
                        c9097l3.f38174t = c5457x11;
                        c9097l3.f38175u = r23;
                        c9097l3.f38178x = r16;
                        c9097l3.f38169A = 2;
                        obj2 = m15252y(c9423u310, c12470d8, m15233b2, i14, c9097l3);
                        c12470d4 = r16;
                        i10 = r23;
                        r8 = c5457x11;
                        r9 = str12;
                        r12 = str11;
                        r13 = c12470d8;
                        r15 = c9423u310;
                        if (obj2 == enumC2975a) {
                            return enumC2975a;
                        }
                        C9423u3 c9423u362 = (C9423u3) obj2;
                        if (!AbstractC7049p.m12340O0(r9, "#EXT-X-MEDIA:", true)) {
                        }
                    }
                }
                Exception exc2 = (Exception) c5457x11.f22113m;
                if (exc2 != null) {
                    throw exc2;
                }
                throw new IllegalStateException("No working live rendition");
            }
        }
        c9097l3 = new C9097L3(abstractC3097c);
        Object obj22 = c9097l3.f38180z;
        EnumC2975a enumC2975a2 = EnumC2975a.f10724m;
        r8 = c9097l3.f38169A;
        ?? r92 = f38260a;
        ?? r152 = 6;
        ?? r122 = 4;
        ?? r132 = 3;
        if (r8 != 0) {
        }
        C9441w3 c9441w32 = (C9441w3) obj22;
        String str102 = c9441w32.f39867b;
        m12338J1 = AbstractC7049p.m12338J1(c9441w32.f39866a, 65279, ' ', '\n', '\r', '\t');
        if (AbstractC7056w.m12391I0(m12338J1, "#EXTM3U", false)) {
        }
    }

    /* renamed from: z */
    public static Object m15253z(String str, C9423u3 c9423u3, C12470D c12470d, C9097L3 c9097l3) {
        C12472F m15248t = m15248t(str, c9423u3);
        m15248t.m19715e("Range", "bytes=0-65535");
        return AbstractC9053G4.m15176g(c12470d, m15248t.m19712b(), new C9023D1(18), c9097l3);
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00e9  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x004e  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0028  */
    /* renamed from: f */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m15254f(String str, String str2, C9423u3 c9423u3, C12470D c12470d, AbstractC3097c abstractC3097c) {
        C9468z3 c9468z3;
        EnumC2975a enumC2975a;
        int i8;
        C9459y3 m15246r;
        String str3;
        C12470D c12470d2;
        C9423u3 c9423u32;
        Object m15176g;
        C9459y3 c9459y3;
        String m12338J1;
        if (abstractC3097c instanceof C9468z3) {
            c9468z3 = (C9468z3) abstractC3097c;
            int i9 = c9468z3.f39984v;
            if ((i9 & Integer.MIN_VALUE) != 0) {
                c9468z3.f39984v = i9 - Integer.MIN_VALUE;
                Object obj = c9468z3.f39982t;
                enumC2975a = EnumC2975a.f10724m;
                i8 = c9468z3.f39984v;
                if (i8 != 0) {
                    AbstractC4759u.m7881Y(obj);
                    m15246r = m15246r(str2);
                    long m6303G = AbstractC3487a.m6303G(m15246r.f39938b + 350, 400L, 12000L);
                    str3 = str;
                    c9468z3.f39978p = str3;
                    c9468z3.f39979q = c9423u3;
                    c12470d2 = c12470d;
                    c9468z3.f39980r = c12470d2;
                    c9468z3.f39981s = m15246r;
                    c9468z3.f39984v = 1;
                    if (AbstractC7635F.m13231l(m6303G, c9468z3) != enumC2975a) {
                        c9423u32 = c9423u3;
                    }
                    return enumC2975a;
                }
                if (i8 != 1) {
                    if (i8 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    c9459y3 = (C9459y3) c9468z3.f39978p;
                    AbstractC4759u.m7881Y(obj);
                    m12338J1 = AbstractC7049p.m12338J1(((C9441w3) obj).f39866a, 65279, ' ', '\n', '\r', '\t');
                    if (AbstractC7056w.m12391I0(m12338J1, "#EXTM3U", false)) {
                        throw new IllegalStateException("Live playlist refresh did not return HLS");
                    }
                    if (AbstractC7049p.m12340O0(m12338J1, "#EXT-X-ENDLIST", true) || AbstractC7049p.m12340O0(m12338J1, "#EXT-X-PLAYLIST-TYPE:VOD", true)) {
                        throw new IllegalStateException("Live source finished during validation");
                    }
                    C9459y3 m15246r2 = m15246r(m12338J1);
                    if (AbstractC5444k.m9023c(m15246r2.f39937a, c9459y3.f39937a)) {
                        throw new IllegalStateException("Live playlist did not advance");
                    }
                    return C0900B.f3255a;
                }
                C9459y3 c9459y32 = c9468z3.f39981s;
                C12470D c12470d3 = c9468z3.f39980r;
                c9423u32 = c9468z3.f39979q;
                String str4 = (String) c9468z3.f39978p;
                AbstractC4759u.m7881Y(obj);
                m15246r = c9459y32;
                c12470d2 = c12470d3;
                str3 = str4;
                c9468z3.f39978p = m15246r;
                c9468z3.f39979q = null;
                c9468z3.f39980r = null;
                c9468z3.f39981s = null;
                c9468z3.f39984v = 2;
                m15176g = AbstractC9053G4.m15176g(c12470d2, m15248t(str3, c9423u32).m19712b(), new C9023D1(11), c9468z3);
                if (m15176g != enumC2975a) {
                    c9459y3 = m15246r;
                    obj = m15176g;
                    m12338J1 = AbstractC7049p.m12338J1(((C9441w3) obj).f39866a, 65279, ' ', '\n', '\r', '\t');
                    if (AbstractC7056w.m12391I0(m12338J1, "#EXTM3U", false)) {
                    }
                }
                return enumC2975a;
            }
        }
        c9468z3 = new C9468z3(this, abstractC3097c);
        Object obj2 = c9468z3.f39982t;
        enumC2975a = EnumC2975a.f10724m;
        i8 = c9468z3.f39984v;
        if (i8 != 0) {
        }
        c9468z3.f39978p = m15246r;
        c9468z3.f39979q = null;
        c9468z3.f39980r = null;
        c9468z3.f39981s = null;
        c9468z3.f39984v = 2;
        m15176g = AbstractC9053G4.m15176g(c12470d2, m15248t(str3, c9423u32).m19712b(), new C9023D1(11), c9468z3);
        if (m15176g != enumC2975a) {
        }
        return enumC2975a;
    }

    /* renamed from: m */
    public final String m15255m(String str) {
        C7045l m12323b = f38273n.m12323b(str, 0);
        if (m12323b == null) {
            return null;
        }
        C7045l m12323b2 = f38274o.m12323b(str, m12323b.m12318b().f25936n + 1);
        if (m12323b2 == null) {
            return null;
        }
        String str2 = (String) ((C1127I) m12323b.m12317a()).get(2);
        Integer m12394L0 = AbstractC7056w.m12394L0((String) ((C1127I) m12323b2.m12317a()).get(1));
        if (m12394L0 == null) {
            return null;
        }
        int intValue = m12394L0.intValue();
        Integer m12394L02 = AbstractC7056w.m12394L0((String) ((C1127I) m12323b2.m12317a()).get(2));
        if (m12394L02 != null) {
            return (String) AbstractC1147p.m2301M0(m15256n(m15241k(intValue, m12394L02.intValue(), str2)));
        }
        return null;
    }

    /* renamed from: n */
    public final List m15256n(String str) {
        return AbstractC6904o.m12199B0(AbstractC6904o.m12198A0(AbstractC6904o.m12204q0(AbstractC6904o.m12205r0(AbstractC6904o.m12210w0(C7047n.m12321c(f38282w, str), new C9023D1(13)), new C7200F0(1, this, C9115N3.class, "isHttpsManifest", "isHttpsManifest(Ljava/lang/String;)Z", 0, 17)), new C0340b(22)), 6));
    }

    /* JADX WARN: Can't wrap try/catch for region: R(13:0|1|(2:3|(10:5|6|7|(1:(2:10|11)(2:46|47))(5:48|(2:49|(5:51|(2:69|(2:71|(2:73|(3:75|76|(1:56)(1:68)))))|53|54|(0)(0))(2:77|78))|(1:67)(1:58)|(2:60|(1:62))|44)|12|13|(1:15)|16|(4:18|(6:28|29|30|(1:32)|33|(4:35|(1:37)|38|39))|20|(4:22|(1:24)|25|26))|44))|81|6|7|(0)(0)|12|13|(0)|16|(0)|44) */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x0189, code lost:
    
        if (m15245q(r11) != false) goto L75;
     */
    /* JADX WARN: Code restructure failed: missing block: B:79:0x002f, code lost:
    
        r13 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:80:0x0105, code lost:
    
        r14 = p174U3.AbstractC4759u.m7903z(r13);
     */
    /* JADX WARN: Removed duplicated region for block: B:15:0x010d  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0114  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x003a  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00c4 A[EDGE_INSN: B:56:0x00c4->B:57:0x00c4 BREAK  A[LOOP:1: B:49:0x0052->B:68:?], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:68:? A[LOOP:1: B:49:0x0052->B:68:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0024  */
    /* renamed from: v */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m15257v(String str, String str2, C12470D c12470d, AbstractC3097c abstractC3097c) {
        C9088K3 c9088k3;
        int i8;
        Object m7903z;
        byte[] bArr;
        Object m7903z2;
        String obj;
        String str3;
        C7045l m12323b;
        String str4;
        if (abstractC3097c instanceof C9088K3) {
            c9088k3 = (C9088K3) abstractC3097c;
            int i9 = c9088k3.f38140t;
            if ((i9 & Integer.MIN_VALUE) != 0) {
                c9088k3.f38140t = i9 - Integer.MIN_VALUE;
                Object obj2 = c9088k3.f38138r;
                EnumC2975a enumC2975a = EnumC2975a.f10724m;
                i8 = c9088k3.f38140t;
                if (i8 != 0) {
                    AbstractC4759u.m7881Y(obj2);
                    AbstractC5444k.m9028h(str, "html");
                    AbstractC5444k.m9028h(str2, "pageUrl");
                    C6901l c6901l = new C6901l(C7047n.m12321c(f38272m, str));
                    while (true) {
                        if (!c6901l.hasNext()) {
                            str3 = null;
                            break;
                        }
                        String str5 = (String) ((C1127I) ((C7045l) c6901l.next()).m12317a()).get(1);
                        C7045l m12323b2 = f38273n.m12323b(str5, 0);
                        if (m12323b2 != null) {
                            C7045l m12323b3 = f38274o.m12323b(str5, m12323b2.m12318b().f25936n + 1);
                            if (m12323b3 != null) {
                                String str6 = (String) ((C1127I) m12323b2.m12317a()).get(2);
                                Integer m12394L0 = AbstractC7056w.m12394L0((String) ((C1127I) m12323b3.m12317a()).get(1));
                                if (m12394L0 != null) {
                                    int intValue = m12394L0.intValue();
                                    Integer m12394L02 = AbstractC7056w.m12394L0((String) ((C1127I) m12323b3.m12317a()).get(2));
                                    if (m12394L02 != null) {
                                        str3 = m15241k(intValue, m12394L02.intValue(), str6);
                                        if (str3 == null) {
                                            break;
                                        }
                                    }
                                }
                            }
                        }
                        str3 = null;
                        if (str3 == null) {
                        }
                    }
                    str = (str3 == null || (m12323b = f38275p.m12323b(str3, 0)) == null || (str4 = (String) AbstractC1147p.m2302N0(3, m12323b.m12317a())) == null) ? null : m15233b(str2, m15242l(str4));
                    if (str != null) {
                        c9088k3.f38136p = str2;
                        c9088k3.f38137q = str;
                        c9088k3.f38140t = 1;
                        obj2 = AbstractC9053G4.m15176g(c12470d, m15236e(str, str2), new C9023D1(10), c9088k3);
                        if (obj2 == enumC2975a) {
                            return enumC2975a;
                        }
                    }
                    return null;
                }
                if (i8 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                str = c9088k3.f38137q;
                str2 = c9088k3.f38136p;
                AbstractC4759u.m7881Y(obj2);
                m7903z = (byte[]) obj2;
                if (m7903z instanceof C0913l) {
                    m7903z = null;
                }
                bArr = (byte[]) m7903z;
                if (bArr != null) {
                    AbstractC5444k.m9028h(str, "ticketUrl");
                    if (bArr.length >= 2) {
                        try {
                            String path = new URI(str).getPath();
                            AbstractC5444k.m9027g(path, "getPath(...)");
                            m7903z2 = AbstractC7049p.m12375x1('/', path, path);
                        } catch (Throwable th) {
                            m7903z2 = AbstractC4759u.m7903z(th);
                        }
                        if (m7903z2 instanceof C0913l) {
                            m7903z2 = "";
                        }
                        String str7 = (String) m7903z2;
                        if (!AbstractC7049p.m12354c1(str7)) {
                            int i10 = bArr[0] & 255;
                            byte[] bArr2 = new byte[bArr.length - 1];
                            int length = bArr.length;
                            for (int i11 = 1; i11 < length; i11++) {
                                int i12 = i11 - 1;
                                bArr2[i12] = (byte) (((bArr[i11] & 255) ^ str7.charAt(i12 % str7.length())) ^ (((i10 + i11) - 1) & 255));
                            }
                            Charset charset = StandardCharsets.UTF_8;
                            AbstractC5444k.m9027g(charset, "UTF_8");
                            obj = AbstractC7049p.m12333E1(new String(bArr2, charset)).toString();
                        }
                    }
                    obj = null;
                    if (obj != null) {
                        String m15249u = m15249u(str2);
                        if (!AbstractC7049p.m12354c1(m15249u)) {
                            str2 = m15249u.concat("/");
                        }
                        return new C9423u3(obj, str2, "", false);
                    }
                }
                return null;
            }
        }
        c9088k3 = new C9088K3(this, abstractC3097c);
        Object obj22 = c9088k3.f38138r;
        EnumC2975a enumC2975a2 = EnumC2975a.f10724m;
        i8 = c9088k3.f38140t;
        if (i8 != 0) {
        }
        m7903z = (byte[]) obj22;
        if (m7903z instanceof C0913l) {
        }
        bArr = (byte[]) m7903z;
        if (bArr != null) {
        }
        return null;
    }
}
