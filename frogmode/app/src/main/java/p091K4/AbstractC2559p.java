package p091K4;

import com.anilili.data.model.SubtitleItem;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import javax.crypto.Cipher;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import p041E6.C0911j;
import p041E6.C0913l;
import p050F6.AbstractC1125G;
import p050F6.AbstractC1130L;
import p050F6.AbstractC1145n;
import p050F6.AbstractC1147p;
import p050F6.AbstractC1148q;
import p050F6.AbstractC1149r;
import p050F6.C1157z;
import p100L4.C2792A;
import p129P.AbstractC3487a;
import p136P7.C3591m;
import p174U3.AbstractC4759u;
import p195W6.AbstractC5439f;
import p195W6.AbstractC5444k;
import p266e7.AbstractC7049p;
import p266e7.AbstractC7055v;
import p266e7.AbstractC7056w;
import p266e7.C7047n;
import p266e7.EnumC7048o;
import p311j5.AbstractC8939a;
import p414v7.C11557A;
import p423w7.AbstractC11841E;
import p423w7.AbstractC11847d;
import p423w7.AbstractC11857n;
import p423w7.AbstractC11858o;
import p423w7.C11849f;
import p423w7.C11869z;

/* renamed from: K4.p */
/* loaded from: classes3.dex */
public abstract class AbstractC2559p {

    /* renamed from: a */
    public static final List f9221a;

    /* renamed from: b */
    public static final List f9222b;

    /* renamed from: c */
    public static final List f9223c;

    /* renamed from: d */
    public static final Set f9224d;

    /* renamed from: e */
    public static final C7047n f9225e;

    /* renamed from: f */
    public static final int[] f9226f;

    static {
        AbstractC1125G.m2226e0(new C0911j("79", 'A'), new C0911j("7a", 'B'), new C0911j("7b", 'C'), new C0911j("7c", 'D'), new C0911j("7d", 'E'), new C0911j("7e", 'F'), new C0911j("7f", 'G'), new C0911j("70", 'H'), new C0911j("71", 'I'), new C0911j("72", 'J'), new C0911j("73", 'K'), new C0911j("74", 'L'), new C0911j("75", 'M'), new C0911j("76", 'N'), new C0911j("77", 'O'), new C0911j("68", 'P'), new C0911j("69", 'Q'), new C0911j("6a", 'R'), new C0911j("6b", 'S'), new C0911j("6c", 'T'), new C0911j("6d", 'U'), new C0911j("6e", 'V'), new C0911j("6f", 'W'), new C0911j("60", 'X'), new C0911j("61", 'Y'), new C0911j("62", 'Z'), new C0911j("59", 'a'), new C0911j("5a", 'b'), new C0911j("5b", 'c'), new C0911j("5c", 'd'), new C0911j("5d", 'e'), new C0911j("5e", 'f'), new C0911j("5f", 'g'), new C0911j("50", 'h'), new C0911j("51", 'i'), new C0911j("52", 'j'), new C0911j("53", 'k'), new C0911j("54", 'l'), new C0911j("55", 'm'), new C0911j("56", 'n'), new C0911j("57", 'o'), new C0911j("48", 'p'), new C0911j("49", 'q'), new C0911j("4a", 'r'), new C0911j("4b", 's'), new C0911j("4c", 't'), new C0911j("4d", 'u'), new C0911j("4e", 'v'), new C0911j("4f", 'w'), new C0911j("40", 'x'), new C0911j("41", 'y'), new C0911j("42", 'z'), new C0911j("08", '0'), new C0911j("09", '1'), new C0911j("0a", '2'), new C0911j("0b", '3'), new C0911j("0c", '4'), new C0911j("0d", '5'), new C0911j("0e", '6'), new C0911j("0f", '7'), new C0911j("00", '8'), new C0911j("01", '9'), new C0911j("15", '-'), new C0911j("16", '.'), new C0911j("67", '_'), new C0911j("46", '~'), new C0911j("02", ':'), new C0911j("17", '/'), new C0911j("07", '?'), new C0911j("1b", '#'), new C0911j("63", '['), new C0911j("65", ']'), new C0911j("78", '@'), new C0911j("19", '!'), new C0911j("1c", '$'), new C0911j("1e", '&'), new C0911j("10", '('), new C0911j("11", ')'), new C0911j("12", '*'), new C0911j("13", '+'), new C0911j("14", ','), new C0911j("03", ';'), new C0911j("05", '='), new C0911j("1d", '%'));
        f9221a = AbstractC1148q.m2345h0("url", "src", "file", "link");
        f9222b = AbstractC1148q.m2345h0("label", "name", "title");
        f9223c = AbstractC1148q.m2345h0("language", "lang", "srclang", "languageCode");
        f9224d = AbstractC1130L.m2244W("subtitles", "subtitle", "captions", "caption");
        f9225e = new C7047n("\\.(?:vtt|srt|ass|ssa)(?:[?#]|$)", EnumC7048o.f28389n);
        String[] strArr = {"allanimenews", "1234567890123456789", "1234567890123456789012345", "s5feqxw21", "feqx1"};
        ArrayList arrayList = new ArrayList(5);
        for (int i8 = 0; i8 < 5; i8++) {
            String str = strArr[i8];
            int i9 = 0;
            for (int i10 = 0; i10 < str.length(); i10++) {
                i9 ^= str.charAt(i10);
            }
            arrayList.add(Integer.valueOf(i9));
        }
        f9226f = AbstractC1147p.m2331q1(arrayList);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v0, types: [E6.l] */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v5, types: [java.util.ArrayList] */
    /* renamed from: a */
    public static String m4786a(String str) {
        C0911j c0911j;
        ?? m7903z;
        AbstractC5444k.m9028h(str, "value");
        if (AbstractC7056w.m12391I0(str, "--", false)) {
            c0911j = new C0911j(AbstractC7049p.m12343R0(2, str), 3);
        } else if (AbstractC7056w.m12391I0(str, "#-", false)) {
            c0911j = new C0911j(AbstractC7049p.m12343R0(2, str), 2);
        } else if (AbstractC7056w.m12391I0(str, "##", false)) {
            c0911j = new C0911j(AbstractC7049p.m12343R0(2, str), 1);
        } else if (AbstractC7056w.m12391I0(str, "-#", false)) {
            c0911j = new C0911j(AbstractC7049p.m12343R0(2, str), 4);
        } else {
            if (!AbstractC7049p.m12371t1(str, '#')) {
                return str;
            }
            c0911j = new C0911j(AbstractC7049p.m12343R0(1, str), 0);
        }
        String str2 = (String) c0911j.f3268m;
        int intValue = ((Number) c0911j.f3269n).intValue();
        try {
            ArrayList m12339N0 = AbstractC7049p.m12339N0(2, str2);
            m7903z = new ArrayList(AbstractC1149r.m2354q0(m12339N0, 10));
            int size = m12339N0.size();
            int i8 = 0;
            while (i8 < size) {
                Object obj = m12339N0.get(i8);
                i8++;
                AbstractC3487a.m6356w(16);
                m7903z.add(Integer.valueOf(Integer.parseInt((String) obj, 16)));
            }
        } catch (Throwable th) {
            m7903z = AbstractC4759u.m7903z(th);
        }
        boolean z8 = m7903z instanceof C0913l;
        List list = m7903z;
        if (z8) {
            list = null;
        }
        List list2 = list;
        if (list2 == null || list2.isEmpty() || str2.length() % 2 != 0) {
            return str;
        }
        int i9 = f9226f[intValue];
        int size2 = list2.size();
        char[] cArr = new char[size2];
        for (int i10 = 0; i10 < size2; i10++) {
            cArr[i10] = (char) ((((Number) list2.get(i10)).intValue() ^ i9) & 255);
        }
        String m12388F0 = AbstractC7056w.m12388F0(new String(cArr), "/clock?", "/clock.json?", false);
        return AbstractC7056w.m12383A0(m12388F0, "/clock", false) ? m12388F0.concat(".json") : m12388F0;
    }

    /* renamed from: b */
    public static AbstractC11857n m4787b(String str) {
        C3591m c3591m = C3591m.f12992p;
        C3591m m5105j = C2792A.m5105j(str);
        if (m5105j == null) {
            throw new IllegalArgumentException("Invalid Base64");
        }
        byte[] mo6604r = m5105j.mo6604r();
        if (mo6604r.length <= 29) {
            throw new IllegalArgumentException("AllAnime encrypted payload is too short");
        }
        byte[] m2282p0 = AbstractC1145n.m2282p0(AbstractC1145n.m2271e0(mo6604r, 1, 13), new byte[]{0, 0, 0, 2});
        byte[] m2271e0 = AbstractC1145n.m2271e0(mo6604r, 13, mo6604r.length - 16);
        MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
        Charset charset = StandardCharsets.UTF_8;
        AbstractC5444k.m9027g(charset, "UTF_8");
        byte[] bytes = "Xot36i3lK3:v1".getBytes(charset);
        AbstractC5444k.m9027g(bytes, "getBytes(...)");
        byte[] digest = messageDigest.digest(bytes);
        Cipher cipher = Cipher.getInstance("AES/CTR/NoPadding");
        cipher.init(2, new SecretKeySpec(digest, "AES"), new IvParameterSpec(m2282p0));
        byte[] doFinal = cipher.doFinal(m2271e0);
        AbstractC5444k.m9027g(doFinal, "doFinal(...)");
        return AbstractC11847d.f50142d.m19040d(new String(doFinal, charset));
    }

    /* renamed from: c */
    public static boolean m4788c(String str) {
        AbstractC5444k.m9028h(str, "value");
        return AbstractC7056w.m12391I0(str, "--", false) || AbstractC7056w.m12391I0(str, "#-", false) || AbstractC7056w.m12391I0(str, "##", false) || AbstractC7056w.m12391I0(str, "-#", false) || AbstractC7049p.m12371t1(str, '#');
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x003f, code lost:
    
        if (r2 == null) goto L27;
     */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00b5  */
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static List m4789d(AbstractC11857n abstractC11857n) {
        String m4792g;
        C2545o c2545o;
        double d8;
        String m4792g2;
        C11869z c11869z = abstractC11857n instanceof C11869z ? (C11869z) abstractC11857n : null;
        C1157z c1157z = C1157z.f3959m;
        if (c11869z != null) {
            Object obj = c11869z.get("episode");
            C11869z c11869z2 = obj instanceof C11869z ? (C11869z) obj : null;
            AbstractC11857n abstractC11857n2 = c11869z2 != null ? (AbstractC11857n) c11869z2.get("sourceUrls") : null;
            C11849f c11849f = abstractC11857n2 instanceof C11849f ? (C11849f) abstractC11857n2 : null;
            if (c11849f == null) {
                Object obj2 = c11869z.get("sourceUrls");
                c11849f = obj2 instanceof C11849f ? (C11849f) obj2 : null;
            }
            ArrayList arrayList = new ArrayList();
            for (AbstractC11857n abstractC11857n3 : c11849f.f50146m) {
                C11869z c11869z3 = abstractC11857n3 instanceof C11869z ? (C11869z) abstractC11857n3 : null;
                if (c11869z3 == null || (m4792g = m4792g("sourceUrl", c11869z3)) == null) {
                    c2545o = null;
                } else {
                    String m4792g3 = m4792g("sourceName", c11869z3);
                    if (m4792g3 == null) {
                        m4792g3 = "";
                    }
                    String m4792g4 = m4792g("type", c11869z3);
                    if (m4792g4 == null) {
                        m4792g4 = "";
                    }
                    String m4792g5 = m4792g("resolutionStr", c11869z3);
                    Object obj3 = c11869z3.get("priority");
                    AbstractC11841E abstractC11841E = obj3 instanceof AbstractC11841E ? (AbstractC11841E) obj3 : null;
                    if (abstractC11841E != null) {
                        C11557A c11557a = AbstractC11858o.f50173a;
                        Double m12381w0 = AbstractC7055v.m12381w0(abstractC11841E.mo19035a());
                        if (m12381w0 != null) {
                            d8 = m12381w0.doubleValue();
                            m4792g2 = m4792g("fileExtenstion", c11869z3);
                            if (m4792g2 == null) {
                                m4792g2 = m4792g("fallBack", c11869z3);
                            }
                            c2545o = new C2545o(m4792g3, m4792g, m4792g4, m4792g5, d8, m4792g2);
                        }
                    }
                    d8 = 0.0d;
                    m4792g2 = m4792g("fileExtenstion", c11869z3);
                    if (m4792g2 == null) {
                    }
                    c2545o = new C2545o(m4792g3, m4792g, m4792g4, m4792g5, d8, m4792g2);
                }
                if (c2545o != null) {
                    arrayList.add(c2545o);
                }
            }
            return arrayList;
        }
        return c1157z;
    }

    /* renamed from: e */
    public static ArrayList m4790e(AbstractC11857n abstractC11857n) {
        ArrayList arrayList = new ArrayList();
        int i8 = 0;
        m4791f(arrayList, abstractC11857n, false);
        HashSet hashSet = new HashSet();
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        while (i8 < size) {
            Object obj = arrayList.get(i8);
            i8++;
            if (hashSet.add(((SubtitleItem) obj).getUrl())) {
                arrayList2.add(obj);
            }
        }
        return arrayList2;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:101:0x0170, code lost:
    
        if (r2.equals("deu") == false) goto L146;
     */
    /* JADX WARN: Code restructure failed: missing block: B:103:0x017a, code lost:
    
        if (r2.equals("ara") == false) goto L146;
     */
    /* JADX WARN: Code restructure failed: missing block: B:106:0x0182, code lost:
    
        if (r2.equals("pt") == false) goto L146;
     */
    /* JADX WARN: Code restructure failed: missing block: B:108:0x018e, code lost:
    
        if (r2.equals("ja") == false) goto L146;
     */
    /* JADX WARN: Code restructure failed: missing block: B:110:0x0196, code lost:
    
        if (r2.equals("it") == false) goto L146;
     */
    /* JADX WARN: Code restructure failed: missing block: B:112:0x01a2, code lost:
    
        if (r2.equals("fr") == false) goto L146;
     */
    /* JADX WARN: Code restructure failed: missing block: B:114:0x01aa, code lost:
    
        if (r2.equals("es") == false) goto L146;
     */
    /* JADX WARN: Code restructure failed: missing block: B:116:0x01b2, code lost:
    
        if (r2.equals("en") == false) goto L146;
     */
    /* JADX WARN: Code restructure failed: missing block: B:118:0x01b9, code lost:
    
        if (r2.equals("de") == false) goto L146;
     */
    /* JADX WARN: Code restructure failed: missing block: B:120:0x01c0, code lost:
    
        if (r2.equals("ar") == false) goto L146;
     */
    /* JADX WARN: Code restructure failed: missing block: B:122:0x01c9, code lost:
    
        if (r2.equals("japanese") == false) goto L146;
     */
    /* JADX WARN: Code restructure failed: missing block: B:124:0x01d5, code lost:
    
        if (r2.equals("german") == false) goto L146;
     */
    /* JADX WARN: Code restructure failed: missing block: B:126:0x01e1, code lost:
    
        if (r2.equals("french") == false) goto L146;
     */
    /* JADX WARN: Code restructure failed: missing block: B:128:0x01ed, code lost:
    
        if (r2.equals("arabic") == false) goto L146;
     */
    /* JADX WARN: Code restructure failed: missing block: B:130:0x01f9, code lost:
    
        if (r2.equals("english") == false) goto L146;
     */
    /* JADX WARN: Code restructure failed: missing block: B:132:0x0205, code lost:
    
        if (r2.equals("spanish") == false) goto L146;
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x010c, code lost:
    
        if (r2.equals("italian") == false) goto L146;
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x019a, code lost:
    
        r19 = "it";
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x022b, code lost:
    
        if (r9 == null) goto L165;
     */
    /* JADX WARN: Code restructure failed: missing block: B:77:0x0116, code lost:
    
        if (r2.equals("portuguese") == false) goto L146;
     */
    /* JADX WARN: Code restructure failed: missing block: B:78:0x0186, code lost:
    
        r19 = "pt";
     */
    /* JADX WARN: Code restructure failed: missing block: B:80:0x0120, code lost:
    
        if (r2.equals("spa") == false) goto L146;
     */
    /* JADX WARN: Code restructure failed: missing block: B:81:0x021b, code lost:
    
        r19 = "es";
     */
    /* JADX WARN: Code restructure failed: missing block: B:83:0x012a, code lost:
    
        if (r2.equals("por") == false) goto L146;
     */
    /* JADX WARN: Code restructure failed: missing block: B:85:0x0134, code lost:
    
        if (r2.equals("jpn") == false) goto L146;
     */
    /* JADX WARN: Code restructure failed: missing block: B:86:0x01cc, code lost:
    
        r19 = "ja";
     */
    /* JADX WARN: Code restructure failed: missing block: B:88:0x013e, code lost:
    
        if (r2.equals("ita") == false) goto L146;
     */
    /* JADX WARN: Code restructure failed: missing block: B:90:0x0148, code lost:
    
        if (r2.equals("ger") == false) goto L146;
     */
    /* JADX WARN: Code restructure failed: missing block: B:91:0x01d8, code lost:
    
        r19 = "de";
     */
    /* JADX WARN: Code restructure failed: missing block: B:93:0x0152, code lost:
    
        if (r2.equals("fre") == false) goto L146;
     */
    /* JADX WARN: Code restructure failed: missing block: B:94:0x01e4, code lost:
    
        r19 = "fr";
     */
    /* JADX WARN: Code restructure failed: missing block: B:96:0x015c, code lost:
    
        if (r2.equals("fra") == false) goto L146;
     */
    /* JADX WARN: Code restructure failed: missing block: B:98:0x0166, code lost:
    
        if (r2.equals("eng") == false) goto L146;
     */
    /* JADX WARN: Code restructure failed: missing block: B:99:0x01fc, code lost:
    
        r19 = "en";
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: f */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void m4791f(ArrayList arrayList, AbstractC11857n abstractC11857n, boolean z8) {
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        if (abstractC11857n instanceof C11849f) {
            Iterator it = ((Iterable) abstractC11857n).iterator();
            while (it.hasNext()) {
                m4791f(arrayList, (AbstractC11857n) it.next(), z8);
            }
            return;
        }
        if (abstractC11857n instanceof C11869z) {
            Iterator it2 = f9221a.iterator();
            while (true) {
                if (it2.hasNext()) {
                    str = m4792g((String) it2.next(), (C11869z) abstractC11857n);
                    if (str != null) {
                        break;
                    }
                } else {
                    str = null;
                    break;
                }
            }
            C11869z c11869z = (C11869z) abstractC11857n;
            String m4792g = m4792g("kind", c11869z);
            if (m4792g == null && (m4792g = m4792g("type", c11869z)) == null) {
                m4792g = m4792g("trackType", c11869z);
            }
            boolean z9 = false;
            boolean z10 = str != null && f9225e.m12322a(str);
            if (m4792g != null) {
                EnumC7048o enumC7048o = EnumC7048o.f28389n;
                if (AbstractC8939a.m14909c("subtitle|caption").m12322a(m4792g)) {
                    z9 = true;
                }
            }
            if (str != null && !AbstractC7049p.m12354c1(str) && (z8 || z10 || z9)) {
                Iterator it3 = f9223c.iterator();
                while (true) {
                    if (it3.hasNext()) {
                        str2 = m4792g((String) it3.next(), c11869z);
                        if (str2 != null) {
                            break;
                        }
                    } else {
                        str2 = null;
                        break;
                    }
                }
                Iterator it4 = f9222b.iterator();
                while (true) {
                    if (it4.hasNext()) {
                        str3 = m4792g((String) it4.next(), c11869z);
                        if (str3 != null) {
                            break;
                        }
                    } else {
                        str3 = null;
                        break;
                    }
                }
                String str6 = str2 == null ? str3 : str2;
                if (str6 == null) {
                    str6 = "";
                }
                String lowerCase = AbstractC7049p.m12333E1(str6).toString().toLowerCase(Locale.ROOT);
                AbstractC5444k.m9027g(lowerCase, "toLowerCase(...)");
                String m12376y1 = AbstractC7049p.m12376y1('-', lowerCase, lowerCase);
                String m12376y12 = AbstractC7049p.m12376y1('_', m12376y1, m12376y1);
                String str7 = "ar";
                switch (m12376y12.hashCode()) {
                    case -2011831052:
                        break;
                    case -1603757456:
                        break;
                    case -1409670996:
                        break;
                    case -1266394726:
                        break;
                    case -1249385082:
                        break;
                    case -752730191:
                        break;
                    case 3121:
                        break;
                    case 3201:
                        break;
                    case 3241:
                        break;
                    case 3246:
                        break;
                    case 3276:
                        break;
                    case 3371:
                        break;
                    case 3383:
                        break;
                    case 3588:
                        break;
                    case 96848:
                        break;
                    case 99348:
                        break;
                    case 100574:
                        break;
                    case 101653:
                        break;
                    case 101657:
                        break;
                    case 102228:
                        break;
                    case 104598:
                        break;
                    case 105448:
                        break;
                    case 111187:
                        break;
                    case 114084:
                        break;
                    case 837788213:
                        break;
                    case 2112490496:
                        break;
                    default:
                        int length = m12376y12.length();
                        if (2 > length || length >= 4) {
                            m12376y12 = null;
                        }
                        if (m12376y12 == null) {
                            str7 = "und";
                            str4 = str7;
                            break;
                        } else {
                            str4 = m12376y12;
                            break;
                        }
                }
                String m4166f = AbstractC2017B9.m4166f(str);
                if (str3 != null) {
                    if (AbstractC7049p.m12354c1(str3)) {
                        str3 = null;
                    }
                }
                String str8 = (str2 == null || AbstractC7049p.m12354c1(str2)) ? null : str2;
                if (str8 == null) {
                    str3 = "Subtitle";
                    str5 = str3;
                    arrayList.add(new SubtitleItem(m4166f, str5, str4, (String) null, (String) null, (Map) null, 56, (AbstractC5439f) null));
                } else {
                    str5 = str8;
                    arrayList.add(new SubtitleItem(m4166f, str5, str4, (String) null, (String) null, (Map) null, 56, (AbstractC5439f) null));
                }
            }
            for (Map.Entry entry : ((Map) abstractC11857n).entrySet()) {
                String str9 = (String) entry.getKey();
                AbstractC11857n abstractC11857n2 = (AbstractC11857n) entry.getValue();
                String lowerCase2 = str9.toLowerCase(Locale.ROOT);
                AbstractC5444k.m9027g(lowerCase2, "toLowerCase(...)");
                m4791f(arrayList, abstractC11857n2, f9224d.contains(AbstractC8939a.m14907a("[^a-z]").m12327g(lowerCase2, "")));
            }
        }
    }

    /* renamed from: g */
    public static String m4792g(String str, C11869z c11869z) {
        Object obj = c11869z.get(str);
        AbstractC11841E abstractC11841E = obj instanceof AbstractC11841E ? (AbstractC11841E) obj : null;
        if (abstractC11841E != null) {
            return AbstractC11858o.m19048e(abstractC11841E);
        }
        return null;
    }
}
