package p320k5;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import p008B.AbstractC0203L;
import p050F6.AbstractC1147p;
import p050F6.AbstractC1148q;
import p050F6.AbstractC1149r;
import p100L4.EnumC2941u;
import p188W.AbstractC5147m;
import p193W4.C5411w;
import p195W6.AbstractC5444k;
import p266e7.AbstractC7049p;
import p266e7.AbstractC7055v;
import p266e7.AbstractC7056w;
import p266e7.C7047n;
import p300i5.C7903K8;

/* renamed from: k5.v4 */
/* loaded from: classes3.dex */
public abstract class AbstractC9433v4 {

    /* renamed from: a */
    public static final C7047n f39832a = new C7047n("(?i)^(?:chapter|chap|ch|#)\\.?\\s*");

    /* renamed from: b */
    public static final C7047n f39833b = new C7047n("\\d+(?:\\.\\d*)?");

    /* renamed from: a */
    public static final List m15656a(String str, List list) {
        BigDecimal bigDecimal;
        AbstractC5444k.m9028h(list, "entries");
        AbstractC5444k.m9028h(str, "query");
        String obj = AbstractC7049p.m12333E1(str).toString();
        if (obj.length() == 0) {
            return list;
        }
        String m12327g = f39832a.m12327g(obj, "");
        BigDecimal bigDecimal2 = null;
        if (!f39833b.m12325e(m12327g)) {
            m12327g = null;
        }
        String m15361b = AbstractC9202X1.m15361b(obj);
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        if (m12327g != null) {
            try {
                if (AbstractC7055v.m12380v0(m12327g)) {
                    bigDecimal2 = new BigDecimal(m12327g);
                }
            } catch (NumberFormatException unused) {
            }
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            C9442w4 c9442w4 = (C9442w4) it.next();
            if (bigDecimal2 != null && (bigDecimal = c9442w4.f39870c) != null && bigDecimal.compareTo(bigDecimal2) == 0) {
                arrayList.add(c9442w4);
            } else if (m12327g != null && AbstractC7056w.m12391I0(c9442w4.f39871d, m12327g, false)) {
                arrayList2.add(c9442w4);
            } else if (!AbstractC7049p.m12354c1(m15361b) && AbstractC7049p.m12340O0(c9442w4.f39872e, m15361b, false)) {
                arrayList3.add(c9442w4);
            }
        }
        return AbstractC1147p.m2317c1(AbstractC1147p.m2317c1(arrayList, arrayList2), arrayList3);
    }

    /* renamed from: b */
    public static final int m15657b(List list, String str, Integer num) {
        AbstractC5444k.m9028h(list, "blocks");
        int i8 = -1;
        if (str != null) {
            Iterator it = list.iterator();
            int i9 = 0;
            loop0: while (true) {
                if (!it.hasNext()) {
                    i9 = -1;
                    break;
                }
                List list2 = ((C9424u4) it.next()).f39792b;
                if (!(list2 instanceof Collection) || !list2.isEmpty()) {
                    Iterator it2 = list2.iterator();
                    while (it2.hasNext()) {
                        if (AbstractC5444k.m9023c(((C9442w4) it2.next()).f39869b.f22018b, str)) {
                            break loop0;
                        }
                    }
                }
                i9++;
            }
            Integer valueOf = Integer.valueOf(i9);
            if (valueOf.intValue() < 0) {
                valueOf = null;
            }
            if (valueOf != null) {
                return valueOf.intValue();
            }
        }
        if (num == null) {
            return 0;
        }
        Iterator it3 = list.iterator();
        int i10 = 0;
        loop2: while (true) {
            if (!it3.hasNext()) {
                break;
            }
            List list3 = ((C9424u4) it3.next()).f39792b;
            if (!(list3 instanceof Collection) || !list3.isEmpty()) {
                Iterator it4 = list3.iterator();
                while (it4.hasNext()) {
                    if (((C9442w4) it4.next()).f39868a == num.intValue()) {
                        i8 = i10;
                        break loop2;
                    }
                }
            }
            i10++;
        }
        if (i8 < 0) {
            return 0;
        }
        return i8;
    }

    /* renamed from: c */
    public static ArrayList m15658c(List list) {
        AbstractC5444k.m9028h(list, "entries");
        ArrayList m2293E0 = AbstractC1147p.m2293E0(list, 100);
        ArrayList arrayList = new ArrayList(AbstractC1149r.m2354q0(m2293E0, 10));
        int size = m2293E0.size();
        int i8 = 0;
        int i9 = 0;
        while (i9 < size) {
            Object obj = m2293E0.get(i9);
            i9++;
            int i10 = i8 + 1;
            if (i8 < 0) {
                AbstractC1148q.m2353p0();
                throw null;
            }
            List list2 = (List) obj;
            ArrayList arrayList2 = new ArrayList();
            for (Object obj2 : list2) {
                if (((C9442w4) obj2).f39870c != null) {
                    arrayList2.add(obj2);
                }
            }
            List m2324j1 = AbstractC1147p.m2324j1(arrayList2, new C7903K8(10, new C9392r(16)));
            C9442w4 c9442w4 = (C9442w4) AbstractC1147p.m2301M0(m2324j1);
            String str = c9442w4 != null ? c9442w4.f39871d : null;
            C9442w4 c9442w42 = (C9442w4) AbstractC1147p.m2308T0(m2324j1);
            String str2 = c9442w42 != null ? c9442w42.f39871d : null;
            C9442w4 c9442w43 = (C9442w4) AbstractC1147p.m2301M0(m2324j1);
            Integer m15695b = c9442w43 != null ? AbstractC9460y4.m15695b(c9442w43.f39869b) : null;
            C9442w4 c9442w44 = (C9442w4) AbstractC1147p.m2308T0(m2324j1);
            Integer m15695b2 = c9442w44 != null ? AbstractC9460y4.m15695b(c9442w44.f39869b) : null;
            if (str == null) {
                int i11 = i8 * 100;
                str = AbstractC0203L.m509j(i11 + 1, list2.size() + i11, "Entries ", " – ");
            } else if (m15695b != null && m15695b2 != null && !m15695b.equals(m15695b2)) {
                str = "V" + m15695b + ":" + str + " – V" + m15695b2 + ":" + str2;
            } else if (m15695b != null && AbstractC5444k.m9023c(m15695b2, m15695b)) {
                if (!str.equals(str2)) {
                    str = AbstractC5147m.m8428G(str, " – ", str2);
                }
                str = "Vol " + m15695b + " · " + str;
            } else if (!str.equals(str2)) {
                str = AbstractC5147m.m8428G(str, " – ", str2);
            }
            arrayList.add(new C9424u4(str, list2));
            i8 = i10;
        }
        return arrayList;
    }

    /* renamed from: d */
    public static final ArrayList m15659d(List list, EnumC2941u enumC2941u) {
        AbstractC5444k.m9028h(list, "chapters");
        AbstractC5444k.m9028h(enumC2941u, "order");
        List list2 = list;
        ArrayList arrayList = new ArrayList(AbstractC1149r.m2354q0(list2, 10));
        int i8 = 0;
        for (Object obj : list2) {
            int i9 = i8 + 1;
            if (i8 < 0) {
                AbstractC1148q.m2353p0();
                throw null;
            }
            C5411w c5411w = (C5411w) obj;
            arrayList.add(new C9442w4(i8, c5411w, AbstractC9460y4.m15694a(c5411w)));
            i8 = i9;
        }
        List m15697d = AbstractC9460y4.m15697d(list);
        if (enumC2941u == EnumC2941u.f10624p) {
            m15697d = AbstractC1147p.m2291C0(m15697d);
        }
        List list3 = m15697d;
        ArrayList arrayList2 = new ArrayList(AbstractC1149r.m2354q0(list3, 10));
        Iterator it = list3.iterator();
        while (it.hasNext()) {
            arrayList2.add((C9442w4) arrayList.get(((Number) it.next()).intValue()));
        }
        return arrayList2;
    }
}
