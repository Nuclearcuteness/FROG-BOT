package p091K4;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import p041E6.C0911j;
import p041E6.C0917p;
import p050F6.AbstractC1125G;
import p050F6.AbstractC1145n;
import p050F6.AbstractC1147p;
import p050F6.AbstractC1148q;
import p050F6.AbstractC1149r;
import p050F6.C1127I;
import p050F6.C1157z;
import p070I0.C1554K;
import p140Q3.AbstractC3656a;
import p195W6.AbstractC5444k;
import p221Z6.AbstractC5851d;
import p221Z6.C5850c;
import p266e7.AbstractC7049p;
import p266e7.AbstractC7056w;
import p266e7.C7045l;
import p266e7.C7047n;
import p266e7.EnumC7048o;
import p423w7.AbstractC11841E;
import p423w7.AbstractC11857n;
import p423w7.AbstractC11858o;
import p423w7.C11869z;
import p442z0.AbstractC12295c;

/* renamed from: K4.ib */
/* loaded from: classes3.dex */
public final class C2473ib {

    /* renamed from: a */
    public static final C5850c f8947a = AbstractC5851d.f23061m;

    /* renamed from: b */
    public static final Set f8948b = AbstractC12295c.m19518M("streamtape");

    /* renamed from: c */
    public static final List f8949c = AbstractC1148q.m2345h0(new C0917p("google", "Google", "Pixel 8 Pro"), new C0917p("google", "Google", "Pixel 7"), new C0917p("samsung", "samsung", "Galaxy S23"), new C0917p("xiaomi", "Xiaomi", "Xiaomi 13"));

    /* renamed from: d */
    public static final C7047n f8950d = new C7047n("anilistcdn/media/anime/(?:cover|banner)/[^/]+/(?:bx|b|nx|n)?(\\d+)(?:-[^/]*)?\\.(?:jpg|png|webp)", EnumC7048o.f28389n);

    /* renamed from: e */
    public static final C7047n f8951e = new C7047n("(\\d{3,4})");

    /* renamed from: a */
    public static C2389cb m4687a(ArrayList arrayList, List list, Integer num, int i8) {
        Object obj;
        Object next;
        Double d8;
        double d9;
        Double valueOf;
        int i9;
        int i10;
        Double valueOf2;
        int i11;
        int i12;
        Double valueOf3;
        int size = arrayList.size();
        int i13 = 0;
        int i14 = 0;
        while (true) {
            if (i14 >= size) {
                obj = null;
                break;
            }
            obj = arrayList.get(i14);
            i14++;
            Integer num2 = ((C2389cb) obj).f8664e;
            if (num2 != null && num2.intValue() == i8) {
                break;
            }
        }
        C2389cb c2389cb = (C2389cb) obj;
        if (c2389cb != null) {
            return c2389cb;
        }
        ArrayList arrayList2 = new ArrayList(AbstractC1149r.m2354q0(arrayList, 10));
        int size2 = arrayList.size();
        while (i13 < size2) {
            Object obj2 = arrayList.get(i13);
            int i15 = i13 + 1;
            C2389cb c2389cb2 = (C2389cb) obj2;
            Iterator it = list.iterator();
            if (it.hasNext()) {
                String str = (String) it.next();
                String str2 = c2389cb2.f8661b;
                String str3 = c2389cb2.f8662c;
                Iterator it2 = AbstractC1145n.m2276j0(new String[]{str2, str3}).iterator();
                if (it2.hasNext()) {
                    double m4176p = AbstractC2017B9.m4176p(str, (String) it2.next());
                    d8 = null;
                    d9 = 0.55d;
                    while (it2.hasNext()) {
                        m4176p = Math.max(m4176p, AbstractC2017B9.m4176p(str, (String) it2.next()));
                    }
                    valueOf = Double.valueOf(m4176p);
                } else {
                    valueOf = null;
                    d8 = null;
                    d9 = 0.55d;
                }
                double doubleValue = valueOf != null ? valueOf.doubleValue() : 0.0d;
                while (it.hasNext()) {
                    String str4 = (String) it.next();
                    Iterator it3 = AbstractC1145n.m2276j0(new String[]{c2389cb2.f8661b, str3}).iterator();
                    if (it3.hasNext()) {
                        double m4176p2 = AbstractC2017B9.m4176p(str4, (String) it3.next());
                        while (it3.hasNext()) {
                            m4176p2 = Math.max(m4176p2, AbstractC2017B9.m4176p(str4, (String) it3.next()));
                            size2 = size2;
                            i15 = i15;
                        }
                        i11 = i15;
                        i12 = size2;
                        valueOf3 = Double.valueOf(m4176p2);
                    } else {
                        i11 = i15;
                        i12 = size2;
                        valueOf3 = d8;
                    }
                    doubleValue = Math.max(doubleValue, valueOf3 != null ? valueOf3.doubleValue() : 0.0d);
                    size2 = i12;
                    i15 = i11;
                }
                i9 = i15;
                i10 = size2;
                valueOf2 = Double.valueOf(doubleValue);
            } else {
                i9 = i15;
                i10 = size2;
                valueOf2 = null;
                d9 = 0.55d;
            }
            double doubleValue2 = valueOf2 != null ? valueOf2.doubleValue() : 0.0d;
            Integer num3 = c2389cb2.f8663d;
            if (num3 != null) {
                int intValue = num3.intValue();
                if (num != null) {
                    doubleValue2 *= intValue == num.intValue() ? 1.15d : d9;
                }
            }
            Integer num4 = c2389cb2.f8664e;
            if (num4 != null && num4.intValue() != i8) {
                doubleValue2 *= 0.4d;
            }
            if (doubleValue2 > 1.0d) {
                doubleValue2 = 1.0d;
            }
            arrayList2.add(new C0911j(c2389cb2, Double.valueOf(doubleValue2)));
            size2 = i10;
            i13 = i9;
        }
        Iterator it4 = arrayList2.iterator();
        if (it4.hasNext()) {
            next = it4.next();
            if (it4.hasNext()) {
                double doubleValue3 = ((Number) ((C0911j) next).f3269n).doubleValue();
                do {
                    Object next2 = it4.next();
                    double doubleValue4 = ((Number) ((C0911j) next2).f3269n).doubleValue();
                    if (Double.compare(doubleValue3, doubleValue4) < 0) {
                        next = next2;
                        doubleValue3 = doubleValue4;
                    }
                } while (it4.hasNext());
            }
        } else {
            next = null;
        }
        C0911j c0911j = (C0911j) next;
        if (c0911j != null) {
            C2389cb c2389cb3 = (C2389cb) c0911j.f3268m;
            if (((Number) c0911j.f3269n).doubleValue() >= 0.55d) {
                return c2389cb3;
            }
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x0144 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0071 A[SYNTHETIC] */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static List m4688b(String str, C11869z c11869z) {
        String m6807n;
        C2417eb c2417eb;
        String m6807n2;
        Integer m6803j;
        AbstractC5444k.m9028h(c11869z, "root");
        List m6801h = AbstractC3656a.m6801h("configs", c11869z);
        List list = C1157z.f3959m;
        if (m6801h == null) {
            m6801h = list;
        }
        ArrayList arrayList = new ArrayList();
        Iterator<AbstractC11857n> it = m6801h.iterator();
        while (true) {
            C0911j c0911j = null;
            if (!it.hasNext()) {
                break;
            }
            AbstractC11857n next = it.next();
            C11869z c11869z2 = next instanceof C11869z ? (C11869z) next : null;
            if (c11869z2 != null && (m6807n2 = AbstractC3656a.m6807n("server_key", c11869z2)) != null) {
                if (AbstractC7049p.m12354c1(m6807n2)) {
                    m6807n2 = null;
                }
                if (m6807n2 != null && (m6803j = AbstractC3656a.m6803j("priority", c11869z2)) != null) {
                    c0911j = new C0911j(m6807n2, m6803j);
                }
            }
            if (c0911j != null) {
                arrayList.add(c0911j);
            }
        }
        Map m2232k0 = AbstractC1125G.m2232k0(arrayList);
        List m6801h2 = AbstractC3656a.m6801h("items", c11869z);
        if (m6801h2 == null) {
            m6801h2 = list;
        }
        ArrayList arrayList2 = new ArrayList();
        for (AbstractC11857n abstractC11857n : m6801h2) {
            C11869z c11869z3 = abstractC11857n instanceof C11869z ? (C11869z) abstractC11857n : null;
            if (c11869z3 != null && (m6807n = AbstractC3656a.m6807n("_id", c11869z3)) != null) {
                String str2 = !AbstractC7049p.m12354c1(m6807n) ? m6807n : null;
                if (str2 != null) {
                    String m6807n3 = AbstractC3656a.m6807n("sub_title", c11869z3);
                    String str3 = m6807n3 == null ? "" : m6807n3;
                    int i8 = 0;
                    if (AbstractC7056w.m12391I0(str3, str, false) || (str.equals("ar_sub") && AbstractC7049p.m12354c1(str3))) {
                        String m6807n4 = AbstractC3656a.m6807n("provider", c11869z3);
                        String str4 = m6807n4 == null ? "" : m6807n4;
                        String m6807n5 = AbstractC3656a.m6807n("server_name", c11869z3);
                        String str5 = m6807n5 == null ? "" : m6807n5;
                        List m6801h3 = AbstractC3656a.m6801h("qualities", c11869z3);
                        if (m6801h3 == null) {
                            m6801h3 = list;
                        }
                        ArrayList arrayList3 = new ArrayList();
                        for (AbstractC11857n abstractC11857n2 : m6801h3) {
                            AbstractC11841E abstractC11841E = abstractC11857n2 instanceof AbstractC11841E ? (AbstractC11841E) abstractC11857n2 : null;
                            String m19048e = abstractC11841E != null ? AbstractC11858o.m19048e(abstractC11841E) : null;
                            if (m19048e != null) {
                                arrayList3.add(m19048e);
                            }
                        }
                        ArrayList arrayList4 = new ArrayList();
                        int size = arrayList3.size();
                        while (i8 < size) {
                            Object obj = arrayList3.get(i8);
                            i8++;
                            if (!AbstractC7049p.m12354c1((String) obj)) {
                                arrayList4.add(obj);
                            }
                        }
                        Integer num = (Integer) m2232k0.get(str4);
                        c2417eb = new C2417eb(str2, str4, str5, str3, arrayList4, num != null ? num.intValue() : 50);
                        if (c2417eb == null) {
                            arrayList2.add(c2417eb);
                        }
                    }
                }
            }
            c2417eb = null;
            if (c2417eb == null) {
            }
        }
        return AbstractC1147p.m2324j1(arrayList2, new C1554K(17, new C1554K(16, new C1554K(15, new C2228Qa(2)))));
    }

    /* renamed from: c */
    public static Integer m4689c(String str) {
        String str2;
        AbstractC5444k.m9028h(str, "quality");
        C7045l m12323b = f8951e.m12323b(str, 0);
        if (m12323b == null || (str2 = (String) ((C1127I) m12323b.m12317a()).get(1)) == null) {
            return null;
        }
        return AbstractC7056w.m12394L0(str2);
    }

    /* renamed from: d */
    public static C2445gb m4690d(C11869z c11869z) {
        Double m6802i;
        if (c11869z == null || (m6802i = AbstractC3656a.m6802i("start", c11869z)) == null) {
            return null;
        }
        double doubleValue = m6802i.doubleValue();
        Double m6802i2 = AbstractC3656a.m6802i("end", c11869z);
        if (m6802i2 != null) {
            return new C2445gb(doubleValue, m6802i2.doubleValue());
        }
        return null;
    }
}
