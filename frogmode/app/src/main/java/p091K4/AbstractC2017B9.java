package p091K4;

import java.net.URI;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import p005A4.AbstractC0165m;
import p041E6.C0913l;
import p050F6.AbstractC1130L;
import p050F6.AbstractC1147p;
import p050F6.C1127I;
import p174U3.AbstractC4759u;
import p195W6.AbstractC5444k;
import p266e7.AbstractC7049p;
import p266e7.AbstractC7056w;
import p266e7.C7045l;
import p266e7.C7047n;
import p266e7.EnumC7048o;
import p304j$.util.concurrent.ConcurrentHashMap;

/* renamed from: K4.B9 */
/* loaded from: classes3.dex */
public abstract class AbstractC2017B9 {

    /* renamed from: a */
    public static final C7047n f7277a;

    /* renamed from: b */
    public static final ConcurrentHashMap f7278b;

    /* renamed from: c */
    public static final ConcurrentHashMap f7279c;

    /* renamed from: d */
    public static final C7047n f7280d;

    /* renamed from: e */
    public static final C7047n f7281e;

    /* renamed from: f */
    public static final C7047n f7282f;

    /* renamed from: g */
    public static final C7047n f7283g;

    /* renamed from: h */
    public static final C7047n f7284h;

    /* renamed from: i */
    public static final C7047n f7285i;

    /* renamed from: j */
    public static final C7047n f7286j;

    /* renamed from: k */
    public static final C7047n f7287k;

    /* renamed from: l */
    public static final C7047n f7288l;

    /* renamed from: m */
    public static final C7047n f7289m;

    /* renamed from: n */
    public static final C7047n f7290n;

    /* renamed from: o */
    public static final C7047n f7291o;

    /* renamed from: p */
    public static final C7047n f7292p;

    /* renamed from: q */
    public static final C7047n f7293q;

    /* renamed from: r */
    public static final C7047n f7294r;

    /* renamed from: s */
    public static final C7047n f7295s;

    /* renamed from: t */
    public static final C7047n f7296t;

    /* renamed from: u */
    public static final C7047n f7297u;

    /* renamed from: v */
    public static final C7047n f7298v;

    static {
        EnumC7048o enumC7048o = EnumC7048o.f28389n;
        f7277a = new C7047n("^watch/([a-z0-9]+)/(-?\\d+)/(sub|dub)/[a-z0-9]+-(\\d+)$", enumC7048o);
        f7278b = new ConcurrentHashMap();
        f7279c = new ConcurrentHashMap();
        f7280d = new C7047n("\\bSeason\\s*0*(\\d+)\\b", enumC7048o);
        f7281e = new C7047n("\\b0*(\\d+)(?:st|nd|rd|th)\\s+Season\\b", enumC7048o);
        f7282f = new C7047n("\\b(II|III|IV|V|VI)\\s*$", enumC7048o);
        f7283g = new C7047n("(?<![.#])\\s([2-9])\\s*$");
        f7284h = new C7047n("\\s*[-–—:|(\\[]?\\s*\\b(?:\\d+(?:st|nd|rd|th)\\s+)?(?:the\\s+)?(?:final\\s+)?season\\b.*$", enumC7048o);
        f7285i = new C7047n("<[^>]*>");
        f7286j = new C7047n("\\s+");
        f7287k = new C7047n("&#(\\d+);");
        f7288l = new C7047n("&#x([0-9a-f]+);", enumC7048o);
        f7289m = new C7047n("[^a-z0-9]");
        f7290n = new C7047n("(?:https?:)?(?:\\\\/|/)[^\"'\\s<>]+?\\.m3u8[^\"'\\s<>]*", enumC7048o);
        f7291o = new C7047n("<a\\b[^>]*\\bdata-(?:num|slug)\\s*=\\s*([\"'])\\d+\\1[^>]*>", enumC7048o);
        f7292p = new C7047n("<li\\b[^>]*>([\\s\\S]*?)</li>", enumC7048o);
        f7293q = new C7047n("<strong[^>]*>[\\s\\S]*?(\\d+)\\s*</strong>", enumC7048o);
        f7294r = new C7047n("<article\\b[^>]*class=[\"'][^\"']*nv-info-episode-item[^\"']*[\"'][^>]*>([\\s\\S]*?)</article>", enumC7048o);
        f7295s = new C7047n("/ep-(\\d+)", enumC7048o);
        f7296t = new C7047n(">\\s*(?:SUB|HSUB)\\s*<", enumC7048o);
        f7297u = new C7047n(">\\s*DUB\\s*<", enumC7048o);
        f7298v = new C7047n("\\b(\\d+)\\s+Episodes\\b", enumC7048o);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v2, types: [E6.l] */
    /* renamed from: a */
    public static String m4161a(String str, String str2) {
        String str3;
        AbstractC5444k.m9028h(str, "base");
        AbstractC5444k.m9028h(str2, "value");
        if (AbstractC7056w.m12391I0(str2, "http://", false) || AbstractC7056w.m12391I0(str2, "https://", false)) {
            return str2;
        }
        try {
            str3 = new URI(str).resolve(str2).toString();
        } catch (Throwable th) {
            str3 = AbstractC4759u.m7903z(th);
        }
        if (!(str3 instanceof C0913l)) {
            str2 = str3;
        }
        return str2;
    }

    /* renamed from: b */
    public static C2328Y4 m4162b(String str) {
        String str2;
        Integer m12394L0;
        AbstractC5444k.m9028h(str, "html");
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        LinkedHashSet linkedHashSet2 = new LinkedHashSet();
        Matcher matcher = f7294r.f28388m.matcher(str);
        while (matcher.find()) {
            String group = matcher.group(1);
            if (group == null) {
                group = "";
            }
            C7045l m12323b = f7295s.m12323b(group, 0);
            if (m12323b != null && (str2 = (String) ((C1127I) m12323b.m12317a()).get(1)) != null && (m12394L0 = AbstractC7056w.m12394L0(str2)) != null) {
                if (f7296t.m12322a(group)) {
                    linkedHashSet.add(m12394L0);
                }
                if (f7297u.m12322a(group)) {
                    linkedHashSet2.add(m12394L0);
                }
            }
        }
        return new C2328Y4(linkedHashSet, linkedHashSet2);
    }

    /* renamed from: c */
    public static C2328Y4 m4163c(String str) {
        C7045l m12323b;
        String str2;
        Integer m12394L0;
        AbstractC5444k.m9028h(str, "html");
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        LinkedHashSet linkedHashSet2 = new LinkedHashSet();
        Matcher matcher = f7292p.f28388m.matcher(str);
        while (matcher.find()) {
            String group = matcher.group(1);
            if (group == null) {
                group = "";
            }
            if (AbstractC7049p.m12340O0(group, "anm_det_pop", true) && (m12323b = f7293q.m12323b(group, 0)) != null && (str2 = (String) ((C1127I) m12323b.m12317a()).get(1)) != null && (m12394L0 = AbstractC7056w.m12394L0(str2)) != null) {
                if (AbstractC7049p.m12340O0(group, "btn-subbed", true)) {
                    linkedHashSet.add(m12394L0);
                }
                if (AbstractC7049p.m12340O0(group, "btn-dubbed", true)) {
                    linkedHashSet2.add(m12394L0);
                }
            }
        }
        return new C2328Y4(linkedHashSet, linkedHashSet2);
    }

    /* renamed from: d */
    public static String m4164d(String str, String str2) {
        AbstractC5444k.m9028h(str, "tag");
        ConcurrentHashMap concurrentHashMap = f7278b;
        Object obj = concurrentHashMap.get(str2);
        if (obj == null) {
            String quote = Pattern.quote(str2);
            obj = new C7047n(AbstractC0165m.m378A(quote, "quote(...)", "\\b", quote, "\\s*=\\s*([\"'])(.*?)\\1"), AbstractC1130L.m2244W(EnumC7048o.f28389n, EnumC7048o.f28391p));
            Object putIfAbsent = concurrentHashMap.putIfAbsent(str2, obj);
            if (putIfAbsent != null) {
                obj = putIfAbsent;
            }
        }
        C7045l m12323b = ((C7047n) obj).m12323b(str, 0);
        String str3 = m12323b != null ? (String) ((C1127I) m12323b.m12317a()).get(2) : null;
        if (str3 == null) {
            ConcurrentHashMap concurrentHashMap2 = f7279c;
            Object obj2 = concurrentHashMap2.get(str2);
            if (obj2 == null) {
                String quote2 = Pattern.quote(str2);
                obj2 = new C7047n(AbstractC0165m.m378A(quote2, "quote(...)", "\\b", quote2, "\\s*=\\s*([^\"'\\s>]+)"), EnumC7048o.f28389n);
                Object putIfAbsent2 = concurrentHashMap2.putIfAbsent(str2, obj2);
                if (putIfAbsent2 != null) {
                    obj2 = putIfAbsent2;
                }
            }
            C7045l m12323b2 = ((C7047n) obj2).m12323b(str, 0);
            str3 = m12323b2 != null ? (String) ((C1127I) m12323b2.m12317a()).get(1) : null;
        }
        String m4166f = str3 != null ? m4166f(str3) : null;
        return m4166f == null ? "" : m4166f;
    }

    /* renamed from: e */
    public static String m4165e(String str) {
        AbstractC5444k.m9028h(str, "title");
        return AbstractC7049p.m12333E1(AbstractC7049p.m12334F1(AbstractC7049p.m12333E1(f7284h.m12327g(str, "")).toString(), '-', 8211, 8212, ':', '|', '(', '[')).toString();
    }

    /* renamed from: f */
    public static String m4166f(String str) {
        AbstractC5444k.m9028h(str, "value");
        if (!AbstractC7049p.m12341P0(str, '&') && !AbstractC7049p.m12341P0(str, '\\')) {
            return str;
        }
        String m12388F0 = AbstractC7056w.m12388F0(AbstractC7056w.m12388F0(AbstractC7056w.m12388F0(AbstractC7056w.m12388F0(AbstractC7056w.m12388F0(AbstractC7056w.m12388F0(AbstractC7056w.m12388F0(str, "&quot;", "\"", false), "&#39;", "'", false), "&apos;", "'", false), "&amp;", "&", false), "&lt;", "<", false), "&gt;", ">", false), "&nbsp;", " ", false);
        String m12326f = f7287k.m12326f(new C2394d2(27), m12388F0);
        return AbstractC7056w.m12388F0(f7288l.m12326f(new C2394d2(28), m12326f), "\\/", "/", false);
    }

    /* renamed from: g */
    public static C2003A9 m4167g(String str) {
        AbstractC5444k.m9028h(str, "path");
        C7045l m12324d = f7277a.m12324d(AbstractC7049p.m12334F1(str, '/'));
        if (m12324d == null) {
            return null;
        }
        String str2 = (String) ((C1127I) m12324d.m12317a()).get(1);
        Locale locale = Locale.ROOT;
        String lowerCase = str2.toLowerCase(locale);
        AbstractC5444k.m9027g(lowerCase, "toLowerCase(...)");
        Integer m12394L0 = AbstractC7056w.m12394L0((String) ((C1127I) m12324d.m12317a()).get(2));
        if (m12394L0 == null) {
            return null;
        }
        int intValue = m12394L0.intValue();
        String lowerCase2 = ((String) ((C1127I) m12324d.m12317a()).get(3)).toLowerCase(locale);
        AbstractC5444k.m9027g(lowerCase2, "toLowerCase(...)");
        Integer m12394L02 = AbstractC7056w.m12394L0((String) ((C1127I) m12324d.m12317a()).get(4));
        if (m12394L02 != null) {
            return new C2003A9(intValue, m12394L02.intValue(), lowerCase, lowerCase2);
        }
        return null;
    }

    /* renamed from: h */
    public static List m4168h(String str) {
        AbstractC5444k.m9028h(str, "html");
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        Matcher matcher = f7290n.f28388m.matcher(str);
        while (matcher.find()) {
            String group = matcher.group();
            AbstractC5444k.m9027g(group, "group(...)");
            String m12388F0 = AbstractC7056w.m12388F0(m4166f(group), "\\/", "/", false);
            if (AbstractC7056w.m12391I0(m12388F0, "//", false)) {
                m12388F0 = "https:".concat(m12388F0);
            }
            linkedHashSet.add(m12388F0);
        }
        return AbstractC1147p.m2332r1(linkedHashSet);
    }

    /* renamed from: i */
    public static Integer m4169i(String str) {
        String str2;
        AbstractC5444k.m9028h(str, "html");
        C7045l m12323b = f7298v.m12323b(str, 0);
        if (m12323b == null || (str2 = (String) ((C1127I) m12323b.m12317a()).get(1)) == null) {
            return null;
        }
        return AbstractC7056w.m12394L0(str2);
    }

    /* renamed from: j */
    public static String m4170j(String str) {
        AbstractC5444k.m9028h(str, "value");
        String lowerCase = str.toLowerCase(Locale.ROOT);
        AbstractC5444k.m9027g(lowerCase, "toLowerCase(...)");
        return f7289m.m12327g(lowerCase, "");
    }

    /* renamed from: k */
    public static double m4171k(String str, String str2) {
        if (AbstractC7049p.m12354c1(str) || AbstractC7049p.m12354c1(str2)) {
            return 0.0d;
        }
        if (str.equals(str2)) {
            return 1.0d;
        }
        if (AbstractC7049p.m12340O0(str2, str, false) || AbstractC7049p.m12340O0(str, str2, false)) {
            return 0.86d;
        }
        if (str.length() < 2 || str2.length() < 2) {
            return 0.0d;
        }
        HashMap hashMap = new HashMap();
        int length = str.length() - 1;
        for (int i8 = 0; i8 < length; i8++) {
            String substring = str.substring(i8, i8 + 2);
            AbstractC5444k.m9027g(substring, "substring(...)");
            Integer num = (Integer) hashMap.get(substring);
            hashMap.put(substring, Integer.valueOf((num != null ? num.intValue() : 0) + 1));
        }
        int length2 = str2.length() - 1;
        int i9 = 0;
        for (int i10 = 0; i10 < length2; i10++) {
            String substring2 = str2.substring(i10, i10 + 2);
            AbstractC5444k.m9027g(substring2, "substring(...)");
            Integer num2 = (Integer) hashMap.get(substring2);
            int intValue = num2 != null ? num2.intValue() : 0;
            if (intValue > 0) {
                i9++;
                hashMap.put(substring2, Integer.valueOf(intValue - 1));
            }
        }
        return (i9 * 2.0d) / ((str2.length() - 1) + (str.length() - 1));
    }

    /* renamed from: l */
    public static Integer m4172l(List list) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            Integer m4173m = m4173m((String) it.next());
            if (m4173m != null) {
                return m4173m;
            }
        }
        return null;
    }

    /* renamed from: m */
    public static Integer m4173m(String str) {
        String str2;
        AbstractC5444k.m9028h(str, "title");
        C7045l m12323b = f7280d.m12323b(str, 0);
        if (m12323b != null) {
            return AbstractC7056w.m12394L0((String) ((C1127I) m12323b.m12317a()).get(1));
        }
        C7045l m12323b2 = f7281e.m12323b(str, 0);
        if (m12323b2 != null) {
            return AbstractC7056w.m12394L0((String) ((C1127I) m12323b2.m12317a()).get(1));
        }
        C7045l m12323b3 = f7282f.m12323b(AbstractC7049p.m12333E1(str).toString(), 0);
        if (m12323b3 != null) {
            String upperCase = ((String) ((C1127I) m12323b3.m12317a()).get(1)).toUpperCase(Locale.ROOT);
            AbstractC5444k.m9027g(upperCase, "toUpperCase(...)");
            int hashCode = upperCase.hashCode();
            return hashCode != 86 ? hashCode != 2336 ? hashCode != 2349 ? hashCode != 2739 ? (hashCode == 72489 && upperCase.equals("III")) ? 3 : null : !upperCase.equals("VI") ? null : 6 : !upperCase.equals("IV") ? null : 4 : !upperCase.equals("II") ? null : 2 : !upperCase.equals("V") ? null : 5;
        }
        C7045l m12323b4 = f7283g.m12323b(AbstractC7049p.m12333E1(str).toString(), 0);
        if (m12323b4 == null || (str2 = (String) ((C1127I) m12323b4.m12317a()).get(1)) == null) {
            return null;
        }
        return AbstractC7056w.m12394L0(str2);
    }

    /* renamed from: n */
    public static String m4174n(String str) {
        AbstractC5444k.m9028h(str, "html");
        return m4166f(AbstractC7049p.m12333E1(f7286j.m12327g(f7285i.m12327g(str, " "), " ")).toString());
    }

    /* renamed from: o */
    public static double m4175o(String str, String str2) {
        AbstractC5444k.m9028h(str, "query");
        AbstractC5444k.m9028h(str2, "candidate");
        return m4171k(m4170j(str), m4170j(str2));
    }

    /* renamed from: p */
    public static double m4176p(String str, String str2) {
        AbstractC5444k.m9028h(str, "query");
        AbstractC5444k.m9028h(str2, "candidate");
        String m4170j = m4170j(str);
        String m4170j2 = m4170j(str2);
        double m4171k = m4171k(m4170j, m4170j2);
        return (AbstractC7049p.m12354c1(m4170j) || AbstractC7049p.m12354c1(m4170j2) || m4170j.equals(m4170j2)) ? m4171k : (((Math.min(m4170j.length(), m4170j2.length()) / Math.max(m4170j.length(), m4170j2.length())) * 0.4d) + 0.6d) * m4171k;
    }
}
