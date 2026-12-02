package p091K4;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import p041E6.C0913l;
import p050F6.AbstractC1125G;
import p050F6.AbstractC1147p;
import p050F6.AbstractC1148q;
import p050F6.AbstractC1149r;
import p050F6.C1120B;
import p050F6.C1157z;
import p100L4.C2792A;
import p136P7.C3591m;
import p174U3.AbstractC4759u;
import p188W.AbstractC5147m;
import p195W6.AbstractC5444k;
import p266e7.AbstractC7034a;
import p266e7.AbstractC7049p;
import p266e7.AbstractC7055v;
import p266e7.AbstractC7056w;
import p414v7.C11557A;
import p423w7.AbstractC11841E;
import p423w7.AbstractC11857n;
import p423w7.AbstractC11858o;
import p423w7.C11849f;
import p423w7.C11862s;
import p423w7.C11866w;
import p423w7.C11869z;

/* renamed from: K4.w1 */
/* loaded from: classes3.dex */
public abstract class AbstractC2659w1 {

    /* renamed from: a */
    public static final List f9521a = AbstractC1148q.m2345h0("@$", "^^", "~@", "%?", "*~", "!!", "#&");

    /* renamed from: a */
    public static int m4890a(String str) {
        String lowerCase = AbstractC7049p.m12333E1(str).toString().toLowerCase(Locale.ROOT);
        AbstractC5444k.m9027g(lowerCase, "toLowerCase(...)");
        int hashCode = lowerCase.hashCode();
        return hashCode != -1764324364 ? hashCode != 116940 ? (hashCode == 544144434 && lowerCase.equals("mp4upload")) ? 2 : Integer.MAX_VALUE : lowerCase.equals("voe") ? 0 : Integer.MAX_VALUE : !lowerCase.equals("yourupload") ? Integer.MAX_VALUE : 1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: b */
    public static AbstractC11857n m4891b(C11849f c11849f, int i8, int i9) {
        if (i8 < 0 || i8 >= c11849f.f50146m.size() || i9 > 64) {
            return C11866w.INSTANCE;
        }
        AbstractC11857n abstractC11857n = c11849f.get(i8);
        if (abstractC11857n instanceof C11869z) {
            Map map = (Map) abstractC11857n;
            LinkedHashMap linkedHashMap = new LinkedHashMap(AbstractC1125G.m2224c0(map.size()));
            for (Map.Entry entry : map.entrySet()) {
                linkedHashMap.put(entry.getKey(), m4894e(c11849f, (AbstractC11857n) entry.getValue(), i9));
            }
            return new C11869z(linkedHashMap);
        }
        if (!(abstractC11857n instanceof C11849f)) {
            return abstractC11857n;
        }
        Object m2301M0 = AbstractC1147p.m2301M0((List) abstractC11857n);
        AbstractC11841E abstractC11841E = m2301M0 instanceof AbstractC11841E ? (AbstractC11841E) m2301M0 : null;
        if (abstractC11841E != null && abstractC11841E.mo19036h()) {
            return (C11849f) abstractC11857n;
        }
        Iterable iterable = (Iterable) abstractC11857n;
        ArrayList arrayList = new ArrayList(AbstractC1149r.m2354q0(iterable, 10));
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            arrayList.add(m4894e(c11849f, (AbstractC11857n) it.next(), i9));
        }
        return new C11849f(arrayList);
    }

    /* renamed from: c */
    public static C2617t1 m4892c(C11869z c11869z) {
        Double d8;
        Object obj = c11869z.get("media");
        Integer num = null;
        C11869z c11869z2 = obj instanceof C11869z ? (C11869z) obj : null;
        if (c11869z2 == null) {
            throw new IllegalStateException("AnimeAV1 page carried no media");
        }
        Object obj2 = c11869z2.get("episodes");
        Iterable<AbstractC11857n> iterable = obj2 instanceof C11849f ? (C11849f) obj2 : null;
        if (iterable == null) {
            iterable = C1157z.f3959m;
        }
        ArrayList arrayList = new ArrayList();
        for (AbstractC11857n abstractC11857n : iterable) {
            C11869z c11869z3 = abstractC11857n instanceof C11869z ? (C11869z) abstractC11857n : null;
            AbstractC11857n abstractC11857n2 = c11869z3 != null ? (AbstractC11857n) c11869z3.get("number") : null;
            AbstractC11841E abstractC11841E = abstractC11857n2 instanceof AbstractC11841E ? (AbstractC11841E) abstractC11857n2 : null;
            if (abstractC11841E != null) {
                C11557A c11557a = AbstractC11858o.f50173a;
                d8 = AbstractC7055v.m12381w0(abstractC11841E.mo19035a());
            } else {
                d8 = null;
            }
            if (d8 != null) {
                arrayList.add(d8);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i8 = 0;
        int i9 = 0;
        while (i9 < size) {
            Object obj3 = arrayList.get(i9);
            i9++;
            double doubleValue = ((Number) obj3).doubleValue();
            if (doubleValue > 0.0d && doubleValue % 1.0d == 0.0d) {
                arrayList2.add(obj3);
            }
        }
        ArrayList arrayList3 = new ArrayList(AbstractC1149r.m2354q0(arrayList2, 10));
        int size2 = arrayList2.size();
        while (i8 < size2) {
            Object obj4 = arrayList2.get(i8);
            i8++;
            arrayList3.add(Integer.valueOf((int) ((Number) obj4).doubleValue()));
        }
        List m2323i1 = AbstractC1147p.m2323i1(AbstractC1147p.m2295G0(arrayList3));
        Object obj5 = c11869z2.get("malId");
        AbstractC11841E abstractC11841E2 = obj5 instanceof AbstractC11841E ? (AbstractC11841E) obj5 : null;
        if (abstractC11841E2 != null) {
            if (abstractC11841E2.mo19036h()) {
                abstractC11841E2 = null;
            }
            if (abstractC11841E2 != null) {
                num = AbstractC11858o.m19051h(abstractC11841E2);
            }
        }
        return new C2617t1(num, m2323i1);
    }

    /* renamed from: d */
    public static String m4893d(String str) {
        return AbstractC5147m.m8442m(str, AbstractC7056w.m12387E0((4 - (str.length() % 4)) % 4, "="));
    }

    /* renamed from: e */
    public static AbstractC11857n m4894e(C11849f c11849f, AbstractC11857n abstractC11857n, int i8) {
        Integer m19051h;
        AbstractC11841E abstractC11841E = abstractC11857n instanceof AbstractC11841E ? (AbstractC11841E) abstractC11857n : null;
        if (abstractC11841E != null) {
            AbstractC11841E abstractC11841E2 = abstractC11841E.mo19036h() ? null : abstractC11841E;
            if (abstractC11841E2 != null && (m19051h = AbstractC11858o.m19051h(abstractC11841E2)) != null) {
                return m4891b(c11849f, m19051h.intValue(), i8 + 1);
            }
        }
        return C11866w.INSTANCE;
    }

    /* renamed from: f */
    public static ArrayList m4895f(C11869z c11869z) {
        String m4896g;
        C2645v1 c2645v1;
        Object obj = c11869z.get("results");
        Iterable<AbstractC11857n> iterable = obj instanceof C11849f ? (C11849f) obj : null;
        if (iterable == null) {
            iterable = C1157z.f3959m;
        }
        ArrayList arrayList = new ArrayList();
        for (AbstractC11857n abstractC11857n : iterable) {
            C11869z c11869z2 = abstractC11857n instanceof C11869z ? (C11869z) abstractC11857n : null;
            if (c11869z2 == null || (m4896g = m4896g("slug", c11869z2)) == null) {
                c2645v1 = null;
            } else {
                String m4896g2 = m4896g("title", c11869z2);
                if (m4896g2 == null) {
                    m4896g2 = "";
                }
                c2645v1 = new C2645v1(m4896g, m4896g2);
            }
            if (c2645v1 != null) {
                arrayList.add(c2645v1);
            }
        }
        return arrayList;
    }

    /* renamed from: g */
    public static String m4896g(String str, C11869z c11869z) {
        String m19048e;
        Object obj = c11869z.get(str);
        AbstractC11841E abstractC11841E = obj instanceof AbstractC11841E ? (AbstractC11841E) obj : null;
        if (abstractC11841E != null) {
            if (!abstractC11841E.mo19036h()) {
                abstractC11841E = null;
            }
            if (abstractC11841E != null && (m19048e = AbstractC11858o.m19048e(abstractC11841E)) != null && !AbstractC7049p.m12354c1(m19048e)) {
                return m19048e;
            }
        }
        return null;
    }

    /* renamed from: h */
    public static Set m4897h(C11869z c11869z) {
        Integer m19051h;
        Object obj = c11869z.get("episode");
        C11869z c11869z2 = obj instanceof C11869z ? (C11869z) obj : null;
        AbstractC11857n abstractC11857n = c11869z2 != null ? (AbstractC11857n) c11869z2.get("variants") : null;
        C11869z c11869z3 = abstractC11857n instanceof C11869z ? (C11869z) abstractC11857n : null;
        if (c11869z3 == null) {
            return C1120B.f3914m;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry entry : c11869z3.f50184m.entrySet()) {
            AbstractC11857n abstractC11857n2 = (AbstractC11857n) entry.getValue();
            AbstractC11841E abstractC11841E = abstractC11857n2 instanceof AbstractC11841E ? (AbstractC11841E) abstractC11857n2 : null;
            if (((abstractC11841E == null || (m19051h = AbstractC11858o.m19051h(abstractC11841E)) == null) ? 0 : m19051h.intValue()) > 0) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        return linkedHashMap.keySet();
    }

    /* renamed from: i */
    public static C11869z m4898i(String str, C11862s c11862s) {
        Object m7903z;
        int i8;
        int m12352a1;
        int i9;
        int m12352a12;
        AbstractC11857n abstractC11857n;
        int i10;
        try {
            m12352a1 = AbstractC7049p.m12352a1(str, "<script type=\"application/json\">", 0, false, 6);
        } catch (Throwable th) {
            m7903z = AbstractC4759u.m7903z(th);
        }
        if (m12352a1 >= 0 && (m12352a12 = AbstractC7049p.m12352a1(str, "</script>", (i9 = m12352a1 + 32), false, 4)) > i9) {
            String substring = str.substring(i9, m12352a12);
            AbstractC5444k.m9027g(substring, "substring(...)");
            AbstractC11857n m19040d = c11862s.m19040d(substring);
            C11849f c11849f = m19040d instanceof C11849f ? (C11849f) m19040d : null;
            if (c11849f != null && (abstractC11857n = (AbstractC11857n) AbstractC1147p.m2301M0(c11849f)) != null) {
                AbstractC11841E abstractC11841E = abstractC11857n instanceof AbstractC11841E ? (AbstractC11841E) abstractC11857n : null;
                String m19048e = abstractC11841E != null ? AbstractC11858o.m19048e(abstractC11841E) : null;
                if (m19048e != null) {
                    StringBuilder sb = new StringBuilder(m19048e.length());
                    for (int i11 = 0; i11 < m19048e.length(); i11++) {
                        char charAt = m19048e.charAt(i11);
                        int i12 = 97;
                        if ('a' > charAt || charAt >= '{') {
                            i12 = 65;
                            if ('A' <= charAt && charAt < '[') {
                                i10 = (charAt - '4') % 26;
                            }
                            sb.append(charAt);
                        } else {
                            i10 = (charAt - 'T') % 26;
                        }
                        charAt = (char) (i10 + i12);
                        sb.append(charAt);
                    }
                    String sb2 = sb.toString();
                    Iterator it = f9521a.iterator();
                    while (it.hasNext()) {
                        sb2 = AbstractC7056w.m12388F0(sb2, (String) it.next(), "", false);
                    }
                    String m4893d = m4893d(sb2);
                    AbstractC5444k.m9028h(m4893d, "value");
                    C3591m c3591m = C3591m.f12992p;
                    C3591m m5105j = C2792A.m5105j(m4893d);
                    if (m5105j == null) {
                        throw new IllegalArgumentException("Invalid Base64");
                    }
                    String str2 = new String(m5105j.mo6604r(), AbstractC7034a.f28354c);
                    ArrayList arrayList = new ArrayList(str2.length());
                    for (i8 = 0; i8 < str2.length(); i8++) {
                        arrayList.add(Character.valueOf((char) (str2.charAt(i8) - 3)));
                    }
                    String m2306R0 = AbstractC1147p.m2306R0(arrayList, "", null, null, 0, null, null, 62);
                    AbstractC5444k.m9028h(m2306R0, "<this>");
                    String m4893d2 = m4893d(new StringBuilder((CharSequence) m2306R0).reverse().toString());
                    AbstractC5444k.m9028h(m4893d2, "value");
                    C3591m c3591m2 = C3591m.f12992p;
                    C3591m m5105j2 = C2792A.m5105j(m4893d2);
                    if (m5105j2 == null) {
                        throw new IllegalArgumentException("Invalid Base64");
                    }
                    Object m19040d2 = c11862s.m19040d(new String(m5105j2.mo6604r(), AbstractC7034a.f28352a));
                    m7903z = m19040d2 instanceof C11869z ? (C11869z) m19040d2 : null;
                    return (C11869z) (m7903z instanceof C0913l ? null : m7903z);
                }
            }
        }
        return null;
    }
}
