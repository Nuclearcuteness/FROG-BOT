package p091K4;

import java.net.URI;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.TreeMap;
import p041E6.C0911j;
import p041E6.C0913l;
import p050F6.AbstractC1125G;
import p050F6.AbstractC1147p;
import p050F6.C1119A;
import p050F6.C1127I;
import p050F6.C1157z;
import p174U3.AbstractC4759u;
import p195W6.AbstractC5444k;
import p241b7.C6434f;
import p259d7.AbstractC6904o;
import p259d7.C6901l;
import p266e7.AbstractC7049p;
import p266e7.AbstractC7056w;
import p266e7.C7045l;
import p266e7.C7047n;
import p266e7.EnumC7048o;
import p304j$.util.Map;
import p311j5.AbstractC8939a;

/* renamed from: K4.g2 */
/* loaded from: classes3.dex */
public abstract class AbstractC2436g2 {

    /* renamed from: a */
    public static final C7047n f8821a;

    /* renamed from: b */
    public static final C7047n f8822b;

    /* renamed from: c */
    public static final C7047n f8823c;

    /* renamed from: d */
    public static final C7047n f8824d;

    /* renamed from: e */
    public static final C7047n f8825e;

    /* renamed from: f */
    public static final C7047n f8826f;

    /* renamed from: g */
    public static final C7047n f8827g;

    /* renamed from: h */
    public static final C7047n f8828h;

    /* renamed from: i */
    public static final C7047n f8829i;

    static {
        EnumC7048o enumC7048o = EnumC7048o.f28389n;
        f8821a = new C7047n("<article\\b[^>]*>([\\s\\S]*?)</article>", enumC7048o);
        f8822b = new C7047n("<a\\b[^>]*>", enumC7048o);
        f8823c = new C7047n("<div\\b[^>]*class=[\"'][^\"']*\\btypez\\b\\s*([^\"']*)[\"']", enumC7048o);
        f8824d = new C7047n("<div\\b[^>]*class=[\"'][^\"']*\\beplister\\b[^\"']*[\"'][^>]*>", enumC7048o);
        f8825e = new C7047n("<li\\b[^>]*>([\\s\\S]*?)</li>", enumC7048o);
        f8826f = new C7047n("<div\\b[^>]*class=[\"'][^\"']*\\bepl-num\\b[^\"']*[\"'][^>]*>([\\s\\S]*?)</div>", enumC7048o);
        f8827g = new C7047n("<div\\b[^>]*class=[\"'][^\"']*\\bmobius\\b[^\"']*[\"'][^>]*>", enumC7048o);
        f8828h = new C7047n("<option\\b[^>]*value=[\"']([^\"']*)[\"'][^>]*>([\\s\\S]*?)</option>", enumC7048o);
        f8829i = new C7047n("<iframe\\b[^>]*>", enumC7048o);
    }

    /* renamed from: a */
    public static String m4646a(String str) {
        Object m7903z;
        try {
            String host = new URI(str).getHost();
            if (host == null) {
                host = "";
            }
            m7903z = AbstractC7049p.m12363l1(host, "www.");
        } catch (Throwable th) {
            m7903z = AbstractC4759u.m7903z(th);
        }
        String str2 = (String) (m7903z instanceof C0913l ? "" : m7903z);
        String m12376y1 = AbstractC7049p.m12376y1('.', str2, str2);
        if (m12376y1.length() > 0) {
            StringBuilder sb = new StringBuilder();
            String valueOf = String.valueOf(m12376y1.charAt(0));
            AbstractC5444k.m9026f(valueOf, "null cannot be cast to non-null type java.lang.String");
            String upperCase = valueOf.toUpperCase(Locale.ROOT);
            AbstractC5444k.m9027g(upperCase, "toUpperCase(...)");
            sb.append((Object) upperCase);
            String substring = m12376y1.substring(1);
            AbstractC5444k.m9027g(substring, "substring(...)");
            sb.append(substring);
            m12376y1 = sb.toString();
        }
        return AbstractC7049p.m12354c1(m12376y1) ? "Mirror" : m12376y1;
    }

    /* renamed from: b */
    public static String m4647b(String str) {
        String str2;
        C6901l c6901l = new C6901l(C7047n.m12321c(f8829i, str));
        do {
            str2 = null;
            if (!c6901l.hasNext()) {
                break;
            }
            C7045l c7045l = (C7045l) c6901l.next();
            C7047n c7047n = AbstractC2017B9.f7277a;
            String m4164d = AbstractC2017B9.m4164d(c7045l.m12319c(), "src");
            if (AbstractC7049p.m12354c1(m4164d)) {
                m4164d = AbstractC2017B9.m4164d(c7045l.m12319c(), "data-src");
            }
            String obj = AbstractC7049p.m12333E1(m4164d).toString();
            if (obj.length() <= 0) {
                obj = null;
            }
            if (obj != null) {
                str2 = AbstractC7056w.m12391I0(obj, "//", false) ? "https:".concat(obj) : AbstractC2017B9.m4161a("https://animekhor.org", obj);
            }
        } while (str2 == null);
        return str2;
    }

    /* renamed from: c */
    public static Map m4648c(String str) {
        C7045l m12323b;
        String str2;
        Iterable m7871M;
        C7045l m12323b2 = f8824d.m12323b(str, 0);
        if (m12323b2 == null) {
            return C1119A.f3913m;
        }
        int m12349X0 = AbstractC7049p.m12349X0(str, "</ul>", m12323b2.m12318b().f25936n + 1, true);
        Integer valueOf = Integer.valueOf(m12349X0);
        if (m12349X0 < 0) {
            valueOf = null;
        }
        String substring = str.substring(m12323b2.m12318b().f25936n + 1, valueOf != null ? valueOf.intValue() : str.length());
        AbstractC5444k.m9027g(substring, "substring(...)");
        TreeMap treeMap = new TreeMap();
        AbstractC1125G.m2231j0(treeMap, new C0911j[0]);
        C6901l c6901l = new C6901l(C7047n.m12321c(f8825e, substring));
        while (c6901l.hasNext()) {
            String str3 = (String) ((C1127I) ((C7045l) c6901l.next()).m12317a()).get(1);
            C7045l m12323b3 = f8822b.m12323b(str3, 0);
            if (m12323b3 != null) {
                C7047n c7047n = AbstractC2017B9.f7277a;
                String m4164d = AbstractC2017B9.m4164d(m12323b3.m12319c(), "href");
                if (AbstractC7049p.m12354c1(m4164d)) {
                    m4164d = null;
                }
                if (m4164d != null && (m12323b = f8826f.m12323b(str3, 0)) != null && (str2 = (String) ((C1127I) m12323b.m12317a()).get(1)) != null) {
                    String obj = AbstractC7049p.m12333E1(AbstractC2017B9.m4174n(str2)).toString();
                    EnumC7048o enumC7048o = EnumC7048o.f28389n;
                    List m12199B0 = AbstractC6904o.m12199B0(AbstractC6904o.m12211x0(C7047n.m12321c(AbstractC8939a.m14907a("\\d+"), AbstractC8939a.m14909c("\\bE(?=\\d)").m12327g(AbstractC8939a.m14909c("^S\\d+\\s*").m12327g(obj, ""), "")), new C2394d2(1)));
                    if (m12199B0.isEmpty()) {
                        m7871M = C1157z.f3959m;
                    } else if (m12199B0.size() == 1) {
                        m7871M = AbstractC4759u.m7871M(AbstractC1147p.m2299K0(m12199B0));
                    } else {
                        int intValue = ((Number) AbstractC1147p.m2299K0(m12199B0)).intValue();
                        int intValue2 = ((Number) AbstractC1147p.m2307S0(m12199B0)).intValue();
                        m7871M = (intValue > intValue2 || intValue2 > intValue + 26) ? AbstractC4759u.m7871M(Integer.valueOf(intValue)) : AbstractC1147p.m2332r1(new C6434f(intValue, intValue2, 1));
                    }
                    Iterator it = m7871M.iterator();
                    while (it.hasNext()) {
                        Map.EL.putIfAbsent(treeMap, Integer.valueOf(((Number) it.next()).intValue()), m4164d);
                    }
                }
            }
        }
        return treeMap;
    }

    /* renamed from: d */
    public static List m4649d(String str) {
        return AbstractC6904o.m12199B0(AbstractC6904o.m12204q0(AbstractC6904o.m12211x0(C7047n.m12321c(f8821a, str), new C2601s(27)), new C2601s(28)));
    }
}
