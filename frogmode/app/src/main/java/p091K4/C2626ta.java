package p091K4;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import p039E4.C0800C;
import p041E6.C0911j;
import p041E6.C0917p;
import p050F6.AbstractC1125G;
import p050F6.AbstractC1147p;
import p050F6.AbstractC1149r;
import p050F6.C1119A;
import p050F6.C1120B;
import p050F6.C1127I;
import p050F6.C1157z;
import p195W6.AbstractC5444k;
import p259d7.AbstractC6904o;
import p266e7.AbstractC7049p;
import p266e7.AbstractC7056w;
import p266e7.C7045l;
import p266e7.C7047n;
import p266e7.EnumC7048o;
import p423w7.AbstractC11841E;
import p423w7.AbstractC11857n;
import p423w7.AbstractC11858o;
import p423w7.C11849f;
import p423w7.C11869z;

/* renamed from: K4.ta */
/* loaded from: classes3.dex */
public final class C2626ta {

    /* renamed from: a */
    public static final C2626ta f9430a = new C2626ta();

    /* renamed from: b */
    public static final C7047n f9431b = new C7047n("let\\s+url\\s*=\\s*[\"']([^\"']+)[\"']");

    /* renamed from: c */
    public static final C7047n f9432c = new C7047n("https?://[^\\s'\"\\\\]+\\.m3u8[^\\s'\"\\\\]*");

    /* renamed from: d */
    public static final C7047n f9433d = new C7047n("anilist\\.co/anime/(\\d+)");

    /* renamed from: e */
    public static final C7047n f9434e = new C7047n("myanimelist\\.net/anime/(\\d+)");

    /* renamed from: f */
    public static final C7047n f9435f;

    /* renamed from: g */
    public static final C7047n f9436g;

    /* renamed from: h */
    public static final C7047n f9437h;

    static {
        EnumC7048o enumC7048o = EnumC7048o.f28389n;
        f9435f = new C7047n("<meta\\b[^>]*\\bname=[\"']anilist[\"'][^>]*\\bcontent=[\"'](\\d+)[\"']", enumC7048o);
        f9436g = new C7047n("<meta\\b[^>]*\\bname=[\"']mal[\"'][^>]*\\bcontent=[\"'](\\d+)[\"']", enumC7048o);
        f9437h = new C7047n("<button\\b([^>]*\\bdata-src\\s*=[^>]*)>", enumC7048o);
    }

    /* renamed from: a */
    public static Integer m4873a(String str, C11869z c11869z) {
        Object obj = c11869z.get(str);
        AbstractC11841E abstractC11841E = obj instanceof AbstractC11841E ? (AbstractC11841E) obj : null;
        if (abstractC11841E != null) {
            return AbstractC11858o.m19051h(abstractC11841E);
        }
        return null;
    }

    /* renamed from: b */
    public static C0911j m4874b(String str) {
        AbstractC5444k.m9028h(str, "html");
        return new C0911j(m4875c(str, f9433d, f9435f), m4875c(str, f9434e, f9436g));
    }

    /* renamed from: c */
    public static final Integer m4875c(String str, C7047n c7047n, C7047n c7047n2) {
        String str2;
        C7045l m12323b = c7047n.m12323b(str, 0);
        if (m12323b == null) {
            m12323b = c7047n2.m12323b(str, 0);
        }
        if (m12323b == null || (str2 = (String) ((C1127I) m12323b.m12317a()).get(1)) == null) {
            return null;
        }
        return AbstractC7056w.m12394L0(str2);
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x008c A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x003d A[SYNTHETIC] */
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static C2570pa m4876d(AbstractC11857n abstractC11857n, Integer num) {
        int i8;
        Integer m4873a;
        String m4878f;
        C0917p c0917p;
        AbstractC5444k.m9028h(abstractC11857n, "element");
        C11869z c11869z = abstractC11857n instanceof C11869z ? (C11869z) abstractC11857n : null;
        if (c11869z == null) {
            return new C2570pa(0, 0, 0, C1119A.f3913m, 0, C1120B.f3914m);
        }
        AbstractC11857n abstractC11857n2 = (AbstractC11857n) c11869z.get("data");
        Iterable<AbstractC11857n> iterable = abstractC11857n2 instanceof C11849f ? (C11849f) abstractC11857n2 : null;
        if (iterable == null) {
            iterable = C1157z.f3959m;
        }
        ArrayList arrayList = new ArrayList();
        for (AbstractC11857n abstractC11857n3 : iterable) {
            C11869z c11869z2 = abstractC11857n3 instanceof C11869z ? (C11869z) abstractC11857n3 : null;
            if (c11869z2 != null && (m4873a = m4873a("episode", c11869z2)) != null && (m4878f = m4878f("session", c11869z2)) != null) {
                if (AbstractC7049p.m12354c1(m4878f)) {
                    m4878f = null;
                }
                if (m4878f != null) {
                    String m4878f2 = m4878f("audio", c11869z2);
                    if (m4878f2 == null) {
                        m4878f2 = "";
                    }
                    String lowerCase = m4878f2.toLowerCase(Locale.ROOT);
                    AbstractC5444k.m9027g(lowerCase, "toLowerCase(...)");
                    c0917p = new C0917p(m4873a, m4878f, lowerCase);
                    if (c0917p == null) {
                        arrayList.add(c0917p);
                    }
                }
            }
            c0917p = null;
            if (c0917p == null) {
            }
        }
        int m2224c0 = AbstractC1125G.m2224c0(AbstractC1149r.m2354q0(arrayList, 10));
        if (m2224c0 < 16) {
            m2224c0 = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(m2224c0);
        int size = arrayList.size();
        int i9 = 0;
        while (i9 < size) {
            Object obj = arrayList.get(i9);
            i9++;
            C0917p c0917p2 = (C0917p) obj;
            linkedHashMap.put(Integer.valueOf(((Number) c0917p2.f3278m).intValue()), (String) c0917p2.f3279n);
        }
        if (num != null) {
            i8 = num.intValue();
        } else {
            Integer num2 = (Integer) AbstractC1147p.m2313Y0(linkedHashMap.keySet());
            int intValue = (num2 != null ? num2.intValue() : 1) - 1;
            i8 = intValue >= 0 ? intValue : 0;
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(AbstractC1125G.m2224c0(linkedHashMap.size()));
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            linkedHashMap2.put(Integer.valueOf(((Number) entry.getKey()).intValue() - i8), entry.getValue());
        }
        Set m12201D0 = AbstractC6904o.m12201D0(AbstractC6904o.m12210w0(AbstractC6904o.m12205r0(AbstractC1147p.m2292D0(arrayList), new C2171M9(2)), new C0800C(i8, 2)));
        Integer m4873a2 = m4873a("total", c11869z);
        int intValue2 = m4873a2 != null ? m4873a2.intValue() : linkedHashMap2.size();
        Integer m4873a3 = m4873a("per_page", c11869z);
        int intValue3 = m4873a3 != null ? m4873a3.intValue() : linkedHashMap2.size();
        Integer m4873a4 = m4873a("last_page", c11869z);
        return new C2570pa(intValue2, intValue3, m4873a4 != null ? m4873a4.intValue() : 1, linkedHashMap2, i8, m12201D0);
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0073 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0031 A[SYNTHETIC] */
    /* renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static ArrayList m4877e(AbstractC11857n abstractC11857n) {
        String m4878f;
        C2556oa c2556oa;
        AbstractC5444k.m9028h(abstractC11857n, "element");
        C11869z c11869z = abstractC11857n instanceof C11869z ? (C11869z) abstractC11857n : null;
        AbstractC11857n abstractC11857n2 = c11869z != null ? (AbstractC11857n) c11869z.get("data") : null;
        Iterable<AbstractC11857n> iterable = abstractC11857n2 instanceof C11849f ? (C11849f) abstractC11857n2 : null;
        if (iterable == null) {
            iterable = C1157z.f3959m;
        }
        ArrayList arrayList = new ArrayList();
        for (AbstractC11857n abstractC11857n3 : iterable) {
            C11869z c11869z2 = abstractC11857n3 instanceof C11869z ? (C11869z) abstractC11857n3 : null;
            if (c11869z2 != null && (m4878f = m4878f("session", c11869z2)) != null) {
                if (AbstractC7049p.m12354c1(m4878f)) {
                    m4878f = null;
                }
                if (m4878f != null) {
                    String m4878f2 = m4878f("title", c11869z2);
                    if (m4878f2 == null) {
                        m4878f2 = "";
                    }
                    c2556oa = new C2556oa(m4878f, m4878f2, m4873a("episodes", c11869z2));
                    if (c2556oa == null) {
                        arrayList.add(c2556oa);
                    }
                }
            }
            c2556oa = null;
            if (c2556oa == null) {
            }
        }
        return arrayList;
    }

    /* renamed from: f */
    public static String m4878f(String str, C11869z c11869z) {
        Object obj = c11869z.get(str);
        AbstractC11841E abstractC11841E = obj instanceof AbstractC11841E ? (AbstractC11841E) obj : null;
        if (abstractC11841E != null) {
            return AbstractC11858o.m19048e(abstractC11841E);
        }
        return null;
    }
}
