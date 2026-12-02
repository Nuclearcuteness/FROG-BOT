package p159S4;

import com.anilili.data.model.Media;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import p005A4.C0158f;
import p008B.AbstractC0203L;
import p020C2.C0444d;
import p041E6.C0911j;
import p050F6.AbstractC1125G;
import p050F6.AbstractC1145n;
import p050F6.AbstractC1147p;
import p050F6.AbstractC1148q;
import p050F6.AbstractC1149r;
import p050F6.C1119A;
import p050F6.C1127I;
import p091K4.C2090Gc;
import p091K4.C2313X2;
import p140Q3.AbstractC3656a;
import p150R4.C3906j3;
import p186V6.InterfaceC5042c;
import p195W6.AbstractC5444k;
import p241b7.C6433e;
import p241b7.C6434f;
import p266e7.AbstractC7056w;
import p266e7.C7045l;
import p266e7.C7047n;
import p266e7.EnumC7048o;
import p304j$.util.Map;
import p349o.AbstractC10303E;
import p442z0.AbstractC12295c;

/* renamed from: S4.h1 */
/* loaded from: classes3.dex */
public abstract class AbstractC4153h1 {

    /* renamed from: a */
    public static final C7047n f15434a;

    /* renamed from: b */
    public static final C7047n f15435b;

    /* renamed from: c */
    public static final C7047n f15436c;

    /* renamed from: d */
    public static final C7047n f15437d;

    /* renamed from: e */
    public static final C7047n f15438e;

    /* renamed from: f */
    public static final Object f15439f;

    static {
        EnumC7048o enumC7048o = EnumC7048o.f28389n;
        f15434a = new C7047n("\\bseason\\s*(\\d{1,2})\\b", enumC7048o);
        f15435b = new C7047n("\\b(\\d{1,2})(?:st|nd|rd|th)\\s+season\\b", enumC7048o);
        f15436c = new C7047n("\\bpart\\s*(\\d{1,2}|iv|i{1,3})\\b", enumC7048o);
        f15437d = new C7047n("\\bcour\\s*(\\d{1,2})\\b", enumC7048o);
        f15438e = new C7047n("\\b(\\d{1,2})(?:st|nd|rd|th)\\s+cour\\b", enumC7048o);
        f15439f = AbstractC1125G.m2226e0(new C0911j("i", 1), new C0911j("ii", 2), new C0911j("iii", 3), new C0911j("iv", 4));
    }

    /* renamed from: a */
    public static Integer m7339a(Object obj, Object obj2) {
        return (Integer) C4150g1.f15407u.mo3i(obj, obj2);
    }

    /* renamed from: b */
    public static final Integer m7340b(Media media) {
        Integer num;
        String str;
        String str2;
        Integer m12394L0;
        ArrayList m2276j0 = AbstractC1145n.m2276j0(new String[]{media.getTitle().getEnglish(), media.getTitle().getRomaji()});
        int size = m2276j0.size();
        int i8 = 0;
        do {
            num = null;
            if (i8 >= size) {
                break;
            }
            Object obj = m2276j0.get(i8);
            i8++;
            String str3 = (String) obj;
            C7045l m12323b = f15434a.m12323b(str3, 0);
            if (m12323b == null || (str2 = (String) ((C1127I) m12323b.m12317a()).get(1)) == null || (m12394L0 = AbstractC7056w.m12394L0(str2)) == null) {
                C7045l m12323b2 = f15435b.m12323b(str3, 0);
                if (m12323b2 != null && (str = (String) ((C1127I) m12323b2.m12317a()).get(1)) != null) {
                    num = AbstractC7056w.m12394L0(str);
                }
            } else {
                num = m12394L0;
            }
        } while (num == null);
        return num;
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0035, code lost:
    
        r13 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x017f, code lost:
    
        if (r6 != null) goto L79;
     */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Map m7341c(ArrayList arrayList, InterfaceC5042c interfaceC5042c) {
        ArrayList arrayList2;
        ArrayList arrayList3;
        int i8 = 1;
        if (arrayList.isEmpty()) {
            return C1119A.f3913m;
        }
        ArrayList arrayList4 = new ArrayList(AbstractC1149r.m2354q0(arrayList, 10));
        int size = arrayList.size();
        int i9 = 0;
        while (true) {
            arrayList2 = null;
            if (i9 < size) {
                Object obj = arrayList.get(i9);
                i9++;
                C2090Gc c2090Gc = (C2090Gc) interfaceC5042c.mo350c(Integer.valueOf(((Media) obj).getId()));
                if (c2090Gc == null) {
                    break;
                }
                arrayList4.add(c2090Gc);
            } else {
                ArrayList arrayList5 = new ArrayList(AbstractC1149r.m2354q0(arrayList4, 10));
                int size2 = arrayList4.size();
                int i10 = 0;
                while (i10 < size2) {
                    Object obj2 = arrayList4.get(i10);
                    i10++;
                    arrayList5.add(Integer.valueOf(((C2090Gc) obj2).f7583a));
                }
                if (AbstractC1147p.m2295G0(arrayList5).size() == 1) {
                    arrayList3 = new ArrayList(AbstractC1149r.m2354q0(arrayList4, 10));
                    int size3 = arrayList4.size();
                    int i11 = 0;
                    while (i11 < size3) {
                        Object obj3 = arrayList4.get(i11);
                        i11++;
                        Integer num = ((C2090Gc) obj3).f7584b;
                        if (num != null) {
                            if (num.intValue() < 1) {
                                num = null;
                            }
                            if (num != null) {
                                arrayList3.add(num);
                            }
                        }
                    }
                }
            }
        }
        if (arrayList3 != null) {
            Iterable m2343f0 = AbstractC1148q.m2343f0(arrayList);
            if (!(m2343f0 instanceof Collection) || !((Collection) m2343f0).isEmpty()) {
                C6433e it = m2343f0.iterator();
                while (it.f25940o) {
                    int mo2221a = it.mo2221a();
                    Integer m7340b = m7340b((Media) arrayList.get(mo2221a));
                    if (m7340b != null && m7340b.intValue() != ((Number) arrayList3.get(mo2221a)).intValue()) {
                        break;
                    }
                }
            }
            C6434f m2343f02 = AbstractC1148q.m2343f0(arrayList);
            ArrayList arrayList6 = new ArrayList();
            C6433e it2 = m2343f02.iterator();
            while (it2.f25940o) {
                Object next = it2.next();
                if (((Media) arrayList.get(((Number) next).intValue())).getSeasonYear() != null) {
                    arrayList6.add(next);
                }
            }
            List m2324j1 = AbstractC1147p.m2324j1(arrayList6, AbstractC12295c.m19534k(new C0158f(23, arrayList), new C3906j3(12)));
            ArrayList arrayList7 = new ArrayList(AbstractC1149r.m2354q0(m2324j1, 10));
            Iterator it3 = m2324j1.iterator();
            while (it3.hasNext()) {
                arrayList7.add(Integer.valueOf(((Number) arrayList3.get(((Number) it3.next()).intValue())).intValue()));
            }
            List<C0911j> m2340z1 = AbstractC1147p.m2340z1(arrayList7);
            if (!(m2340z1 instanceof Collection) || !m2340z1.isEmpty()) {
                for (C0911j c0911j : m2340z1) {
                    if (((Number) c0911j.f3268m).intValue() > ((Number) c0911j.f3269n).intValue()) {
                        break;
                    }
                }
            }
            arrayList2 = arrayList3;
        }
        ArrayList m7342d = m7342d(arrayList, true);
        List m2340z12 = AbstractC1147p.m2340z1(AbstractC1147p.m2323i1(AbstractC1147p.m2295G0(m7342d)));
        if (!(m2340z12 instanceof Collection) || !m2340z12.isEmpty()) {
            Iterator it4 = m2340z12.iterator();
            while (true) {
                if (!it4.hasNext()) {
                    break;
                }
                C0911j c0911j2 = (C0911j) it4.next();
                if (((Number) c0911j2.f3269n).intValue() != ((Number) c0911j2.f3268m).intValue() + 1) {
                    m7342d = m7342d(arrayList, false);
                    break;
                }
            }
        }
        arrayList2 = m7342d;
        Map m6814u = AbstractC3656a.m6814u(new C0444d(i8, arrayList2));
        boolean z8 = m6814u.size() == 1 && arrayList.size() > 1;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        C6434f m2343f03 = AbstractC1148q.m2343f0(arrayList);
        int m2224c0 = AbstractC1125G.m2224c0(AbstractC1149r.m2354q0(m2343f03, 10));
        if (m2224c0 < 16) {
            m2224c0 = 16;
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(m2224c0);
        C6433e it5 = m2343f03.iterator();
        while (it5.f25940o) {
            int mo2221a2 = it5.mo2221a();
            int intValue = ((Number) arrayList2.get(mo2221a2)).intValue();
            Integer valueOf = Integer.valueOf(intValue);
            C4150g1 c4150g1 = C4150g1.f15407u;
            Object merge = Map.EL.merge(linkedHashMap, valueOf, 1, new C2313X2(i8));
            AbstractC5444k.m9025e(merge);
            int intValue2 = ((Number) merge).intValue();
            Integer num2 = (Integer) m6814u.get(Integer.valueOf(intValue));
            linkedHashMap2.put(Integer.valueOf(((Media) arrayList.get(mo2221a2)).getId()), z8 ? AbstractC10303E.m16467u(intValue2, "Part ") : (num2 != null ? num2.intValue() : 1) > 1 ? AbstractC0203L.m509j(intValue, intValue2, "Season ", " Part ") : AbstractC10303E.m16467u(intValue, "Season "));
        }
        return linkedHashMap2;
    }

    /* JADX WARN: Type inference failed for: r11v8, types: [java.lang.Object, java.util.Map] */
    /* renamed from: d */
    public static final ArrayList m7342d(ArrayList arrayList, boolean z8) {
        Integer num;
        String str;
        String str2;
        Integer m12394L0;
        ArrayList arrayList2 = new ArrayList(AbstractC1149r.m2354q0(arrayList, 10));
        int size = arrayList.size();
        int i8 = 0;
        int i9 = 0;
        while (i9 < size) {
            Object obj = arrayList.get(i9);
            i9++;
            Media media = (Media) obj;
            ArrayList m2276j0 = AbstractC1145n.m2276j0(new String[]{media.getTitle().getEnglish(), media.getTitle().getRomaji()});
            int size2 = m2276j0.size();
            int i10 = 0;
            do {
                num = null;
                if (i10 >= size2) {
                    break;
                }
                Object obj2 = m2276j0.get(i10);
                i10++;
                String str3 = (String) obj2;
                C7045l m12323b = f15436c.m12323b(str3, 0);
                if (m12323b != null) {
                    String str4 = (String) ((C1127I) m12323b.m12317a()).get(1);
                    Integer m12394L02 = AbstractC7056w.m12394L0(str4);
                    if (m12394L02 == null) {
                        ?? r11 = f15439f;
                        String lowerCase = str4.toLowerCase(Locale.ROOT);
                        AbstractC5444k.m9027g(lowerCase, "toLowerCase(...)");
                        num = (Integer) r11.get(lowerCase);
                    } else {
                        num = m12394L02;
                    }
                } else {
                    C7045l m12323b2 = f15437d.m12323b(str3, 0);
                    if (m12323b2 == null || (str2 = (String) ((C1127I) m12323b2.m12317a()).get(1)) == null || (m12394L0 = AbstractC7056w.m12394L0(str2)) == null) {
                        C7045l m12323b3 = f15438e.m12323b(str3, 0);
                        if (m12323b3 != null && (str = (String) ((C1127I) m12323b3.m12317a()).get(1)) != null) {
                            num = AbstractC7056w.m12394L0(str);
                        }
                    } else {
                        num = m12394L0;
                    }
                }
            } while (num == null);
            boolean z9 = z8 && num != null && num.intValue() >= 2 && i8 > 0;
            Integer m7340b = m7340b(media);
            if (m7340b != null) {
                i8 = m7340b.intValue();
            } else if (!z9) {
                i8++;
            }
            arrayList2.add(Integer.valueOf(i8));
        }
        return arrayList2;
    }
}
