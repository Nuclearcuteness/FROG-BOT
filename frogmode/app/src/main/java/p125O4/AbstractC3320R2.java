package p125O4;

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import p050F6.AbstractC1147p;
import p050F6.AbstractC1149r;
import p100L4.EnumC2913l;
import p117N4.C3173d;
import p129P.AbstractC3487a;
import p190W1.C5213a;
import p190W1.C5214b;
import p195W6.AbstractC5444k;
import p241b7.C6434f;
import p266e7.AbstractC7049p;
import p266e7.C7047n;

/* renamed from: O4.R2 */
/* loaded from: classes3.dex */
public abstract class AbstractC3320R2 {

    /* renamed from: a */
    public static final C7047n f11936a = new C7047n("\\s*m\\s+-?\\d+(?:\\.\\d+)?\\s+-?\\d+(?:\\.\\d+)?(?:\\s+(?:[mnlbspc]|-?\\d+(?:\\.\\d+)?))*\\s*");

    /* renamed from: a */
    public static final Integer m5887a(C5214b c5214b) {
        CharSequence charSequence;
        if (c5214b.f21006f == 1 && (charSequence = c5214b.f21001a) != null && !AbstractC7049p.m12354c1(charSequence)) {
            float f8 = c5214b.f21005e;
            if (f8 < 0.0f && f8 == ((float) Math.floor(f8))) {
                return Integer.valueOf(-((int) f8));
            }
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:116:0x0419  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x02bd  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0315  */
    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v1, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r0v2, types: [java.util.List] */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final List m5888b(List list, EnumC2913l enumC2913l, int i8) {
        ArrayList<C5214b> arrayList;
        ArrayList<C5214b> arrayList2;
        int m6301E;
        String obj;
        ?? r02 = list;
        AbstractC5444k.m9028h(r02, "cues");
        AbstractC5444k.m9028h(enumC2913l, "position");
        Iterable<C5214b> iterable = (Iterable) r02;
        if (!(iterable instanceof Collection) || !((Collection) iterable).isEmpty()) {
            Iterator it = iterable.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                CharSequence charSequence = ((C5214b) it.next()).f21001a;
                if (charSequence != null) {
                    List<String> m12359h1 = AbstractC7049p.m12359h1(charSequence);
                    if (!(m12359h1 instanceof Collection) || !m12359h1.isEmpty()) {
                        for (String str : m12359h1) {
                            AbstractC5444k.m9028h(str, "line");
                            C7047n c7047n = f11936a;
                            if (c7047n.m12325e(str)) {
                                r02 = new ArrayList();
                                for (C5214b c5214b : iterable) {
                                    CharSequence charSequence2 = c5214b.f21001a;
                                    if (charSequence2 != null) {
                                        List m12359h12 = AbstractC7049p.m12359h1(charSequence2);
                                        if (!(m12359h12 instanceof Collection) || !m12359h12.isEmpty()) {
                                            Iterator it2 = m12359h12.iterator();
                                            while (true) {
                                                if (!it2.hasNext()) {
                                                    break;
                                                }
                                                String str2 = (String) it2.next();
                                                AbstractC5444k.m9028h(str2, "line");
                                                if (c7047n.m12325e(str2)) {
                                                    ArrayList arrayList3 = new ArrayList();
                                                    for (Object obj2 : m12359h12) {
                                                        String str3 = (String) obj2;
                                                        AbstractC5444k.m9028h(str3, "line");
                                                        if (!c7047n.m12325e(str3)) {
                                                            arrayList3.add(obj2);
                                                        }
                                                    }
                                                    ArrayList arrayList4 = new ArrayList();
                                                    int size = arrayList3.size();
                                                    int i9 = 0;
                                                    while (i9 < size) {
                                                        Object obj3 = arrayList3.get(i9);
                                                        i9++;
                                                        if (!AbstractC7049p.m12354c1((String) obj3)) {
                                                            arrayList4.add(obj3);
                                                        }
                                                    }
                                                    if (arrayList4.isEmpty()) {
                                                        c5214b = null;
                                                    } else {
                                                        C5213a m8697a = c5214b.m8697a();
                                                        m8697a.f20963a = AbstractC1147p.m2306R0(arrayList4, "\n", null, null, 0, null, null, 62);
                                                        m8697a.f20964b = null;
                                                        c5214b = m8697a.m8695a();
                                                    }
                                                }
                                            }
                                        }
                                    }
                                    if (c5214b != null) {
                                        r02.add(c5214b);
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        int size2 = r02.size();
        ArrayList arrayList5 = r02;
        if (size2 >= 2) {
            HashSet hashSet = new HashSet(r02.size());
            ArrayList arrayList6 = new ArrayList(r02.size());
            for (C5214b c5214b2 : r02) {
                CharSequence charSequence3 = c5214b2.f21001a;
                String obj4 = (charSequence3 == null || (obj = charSequence3.toString()) == null) ? null : AbstractC7049p.m12333E1(obj).toString();
                if (obj4 == null || obj4.length() == 0 || hashSet.add(obj4)) {
                    arrayList6.add(c5214b2);
                }
            }
            int size3 = arrayList6.size();
            int size4 = r02.size();
            arrayList5 = r02;
            if (size3 != size4) {
                arrayList5 = arrayList6;
            }
        }
        if (!arrayList5.isEmpty()) {
            ArrayList arrayList7 = new ArrayList();
            for (Object obj5 : arrayList5) {
                if (m5887a((C5214b) obj5) != null) {
                    arrayList7.add(obj5);
                }
            }
            if (!arrayList7.isEmpty()) {
                ArrayList arrayList8 = new ArrayList();
                int size5 = arrayList7.size();
                int i10 = 0;
                while (i10 < size5) {
                    Object obj6 = arrayList7.get(i10);
                    i10++;
                    Integer m5887a = m5887a((C5214b) obj6);
                    if (m5887a != null) {
                        arrayList8.add(m5887a);
                    }
                }
                if (AbstractC1147p.m2337w1(arrayList8).equals(AbstractC1147p.m2337w1(new C6434f(1, arrayList7.size(), 1)))) {
                    HashSet hashSet2 = new HashSet();
                    ArrayList arrayList9 = new ArrayList();
                    int size6 = arrayList7.size();
                    int i11 = 0;
                    ArrayList arrayList10 = arrayList5;
                    while (i11 < size6) {
                        Object obj7 = arrayList7.get(i11);
                        i11++;
                        C5214b c5214b3 = (C5214b) obj7;
                        ArrayList arrayList11 = arrayList10;
                        if (hashSet2.add(new C3309O2(c5214b3.f21007g, c5214b3.f21008h, c5214b3.f21009i, c5214b3.f21010j, c5214b3.f21016p, c5214b3.f21015o, c5214b3.f21014n, c5214b3.f21002b, c5214b3.f21003c))) {
                            arrayList9.add(obj7);
                        }
                        arrayList10 = arrayList11;
                    }
                    arrayList = arrayList10;
                    if (arrayList9.size() == 1) {
                        List m2324j1 = AbstractC1147p.m2324j1(arrayList7, new C3364c0(6));
                        C5213a m8697a2 = ((C5214b) AbstractC1147p.m2299K0(m2324j1)).m8697a();
                        m8697a2.f20963a = AbstractC1147p.m2306R0(m2324j1, "\n", null, null, 0, null, new C3173d(23), 30);
                        m8697a2.f20964b = null;
                        m8697a2.f20967e = -3.4028235E38f;
                        m8697a2.f20968f = Integer.MIN_VALUE;
                        m8697a2.f20969g = Integer.MIN_VALUE;
                        C5214b m8695a = m8697a2.m8695a();
                        ArrayList arrayList12 = new ArrayList((arrayList.size() - arrayList7.size()) + 1);
                        for (C5214b c5214b4 : arrayList) {
                            if (m5887a(c5214b4) == null) {
                                arrayList12.add(c5214b4);
                            } else if (AbstractC1147p.m2299K0(arrayList7) == c5214b4) {
                                arrayList12.add(m8695a);
                            }
                        }
                        arrayList2 = arrayList12;
                        if (enumC2913l == EnumC2913l.f10507q) {
                            ArrayList<C5214b> arrayList13 = arrayList2;
                            ArrayList arrayList14 = new ArrayList(AbstractC1149r.m2354q0(arrayList13, 10));
                            boolean z8 = false;
                            for (C5214b c5214b5 : arrayList13) {
                                float f8 = c5214b5.f21005e;
                                if (f8 == -3.4028235E38f || (c5214b5.f21006f == 0 && c5214b5.f21007g == 2 && f8 >= 0.5f)) {
                                    C5213a m8697a3 = c5214b5.m8697a();
                                    m8697a3.f20967e = 0.0f;
                                    m8697a3.f20968f = 0;
                                    m8697a3.f20969g = 0;
                                    c5214b5 = m8697a3.m8695a();
                                    z8 = true;
                                }
                                arrayList14.add(c5214b5);
                            }
                            if (z8) {
                                arrayList2 = arrayList14;
                            }
                        }
                        if (arrayList2.size() >= 2) {
                            LinkedHashMap linkedHashMap = new LinkedHashMap();
                            boolean z9 = false;
                            for (C5214b c5214b6 : arrayList2) {
                                CharSequence charSequence4 = c5214b6.f21001a;
                                if (charSequence4 != null && !AbstractC7049p.m12354c1(charSequence4)) {
                                    C3262D c3262d = new C3262D(c5214b6.f21005e, c5214b6.f21006f, c5214b6.f21007g, c5214b6.f21008h, c5214b6.f21009i, c5214b6.f21010j, c5214b6.f21016p, c5214b6.f21015o, c5214b6.f21014n, c5214b6.f21002b, c5214b6.f21003c);
                                    Object obj8 = linkedHashMap.get(c3262d);
                                    if (obj8 == null) {
                                        obj8 = new ArrayList(2);
                                        linkedHashMap.put(c3262d, obj8);
                                    }
                                    List list2 = (List) obj8;
                                    list2.add(c5214b6);
                                    if (list2.size() > 1) {
                                        z9 = true;
                                    }
                                }
                            }
                            if (z9) {
                                ArrayList arrayList15 = new ArrayList(linkedHashMap.size());
                                for (C5214b c5214b7 : arrayList2) {
                                    CharSequence charSequence5 = c5214b7.f21001a;
                                    List list3 = (charSequence5 == null || AbstractC7049p.m12354c1(charSequence5)) ? null : (List) linkedHashMap.get(new C3262D(c5214b7.f21005e, c5214b7.f21006f, c5214b7.f21007g, c5214b7.f21008h, c5214b7.f21009i, c5214b7.f21010j, c5214b7.f21016p, c5214b7.f21015o, c5214b7.f21014n, c5214b7.f21002b, c5214b7.f21003c));
                                    if (list3 == null) {
                                        arrayList15.add(c5214b7);
                                    } else if (AbstractC1147p.m2299K0(list3) == c5214b7) {
                                        if (list3.size() == 1) {
                                            arrayList15.add(c5214b7);
                                        } else {
                                            C5213a m8697a4 = c5214b7.m8697a();
                                            m8697a4.f20963a = AbstractC1147p.m2306R0(list3, "\n", null, null, 0, null, new C3173d(24), 30);
                                            m8697a4.f20964b = null;
                                            arrayList15.add(m8697a4.m8695a());
                                        }
                                    }
                                }
                                arrayList2 = arrayList15;
                            }
                        }
                        boolean z10 = false;
                        m6301E = AbstractC3487a.m6301E(i8, 0, 100);
                        if (m6301E != 50) {
                            ArrayList<C5214b> arrayList16 = arrayList2;
                            ArrayList arrayList17 = new ArrayList(AbstractC1149r.m2354q0(arrayList16, 10));
                            for (C5214b c5214b8 : arrayList16) {
                                if (c5214b8.f21008h == -3.4028235E38f) {
                                    C5213a m8697a5 = c5214b8.m8697a();
                                    m8697a5.f20970h = m6301E / 100.0f;
                                    m8697a5.f20971i = 1;
                                    c5214b8 = m8697a5.m8695a();
                                    z10 = true;
                                }
                                arrayList17.add(c5214b8);
                            }
                            if (z10) {
                                return arrayList17;
                            }
                        }
                        return arrayList2;
                    }
                    arrayList2 = arrayList;
                    if (enumC2913l == EnumC2913l.f10507q) {
                    }
                    if (arrayList2.size() >= 2) {
                    }
                    boolean z102 = false;
                    m6301E = AbstractC3487a.m6301E(i8, 0, 100);
                    if (m6301E != 50) {
                    }
                    return arrayList2;
                }
            }
        }
        arrayList = arrayList5;
        arrayList2 = arrayList;
        if (enumC2913l == EnumC2913l.f10507q) {
        }
        if (arrayList2.size() >= 2) {
        }
        boolean z1022 = false;
        m6301E = AbstractC3487a.m6301E(i8, 0, 100);
        if (m6301E != 50) {
        }
        return arrayList2;
    }
}
