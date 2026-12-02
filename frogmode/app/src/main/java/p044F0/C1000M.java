package p044F0;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import p008B.AbstractC0209Q;
import p008B.AbstractC0220b;
import p008B.C0189E;
import p008B.C0197I;
import p008B.C0199J;
import p008B.C0201K;
import p008B.C0207O;
import p008B.C0208P;
import p008B.C0210S;
import p008B.C0211T;
import p008B.C0214W;
import p008B.C0215X;
import p008B.InterfaceC0232h;
import p050F6.AbstractC1147p;
import p050F6.C1119A;
import p050F6.C1157z;
import p058G5.AbstractC1302e;
import p129P.AbstractC3487a;
import p129P.AbstractC3489c;
import p195W6.AbstractC5444k;
import p206Y.C5707d;
import p213Y6.AbstractC5779a;
import p241b7.C6433e;
import p241b7.C6434f;
import p244c1.C6446a;
import p384s.AbstractC10830j;
import p384s.C10828h;
import p384s.C10837q;
import p384s.C10838r;
import p442z0.AbstractC12295c;

/* renamed from: F0.M */
/* loaded from: classes3.dex */
public final class C1000M implements InterfaceC0997J {

    /* renamed from: a */
    public final C0215X f3630a;

    public C1000M(C0215X c0215x) {
        this.f3630a = c0215x;
    }

    /* JADX WARN: Type inference failed for: r2v2, types: [V6.f, W6.l] */
    /* JADX WARN: Type inference failed for: r3v5, types: [V6.f, W6.l] */
    @Override // p044F0.InterfaceC0997J
    /* renamed from: a */
    public final int mo461a(InterfaceC1038o interfaceC1038o, List list, int i8) {
        ArrayList m2693A = AbstractC1302e.m2693A(interfaceC1038o);
        C0215X c0215x = this.f3630a;
        c0215x.getClass();
        List list2 = (List) AbstractC1147p.m2302N0(1, m2693A);
        InterfaceC0996I interfaceC0996I = list2 != null ? (InterfaceC0996I) AbstractC1147p.m2301M0(list2) : null;
        List list3 = (List) AbstractC1147p.m2302N0(2, m2693A);
        c0215x.f755f.m533b(interfaceC0996I, list3 != null ? (InterfaceC0996I) AbstractC1147p.m2301M0(list3) : null, AbstractC3489c.m6451c(0, i8, 0, 13));
        List list4 = (List) AbstractC1147p.m2301M0(m2693A);
        if (list4 == null) {
            list4 = C1157z.f3959m;
        }
        return (int) (AbstractC0209Q.m530b(list4, c0215x.f758i, c0215x.f757h, i8, interfaceC1038o.mo611N(c0215x.f752c), interfaceC1038o.mo611N(c0215x.f754e), c0215x.f755f) >> 32);
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [V6.f, W6.l] */
    /* JADX WARN: Type inference failed for: r2v6, types: [V6.f, W6.l] */
    @Override // p044F0.InterfaceC0997J
    /* renamed from: d */
    public final int mo464d(InterfaceC1038o interfaceC1038o, List list, int i8) {
        ArrayList m2693A = AbstractC1302e.m2693A(interfaceC1038o);
        C0215X c0215x = this.f3630a;
        c0215x.getClass();
        List list2 = (List) AbstractC1147p.m2302N0(1, m2693A);
        InterfaceC0996I interfaceC0996I = list2 != null ? (InterfaceC0996I) AbstractC1147p.m2301M0(list2) : null;
        List list3 = (List) AbstractC1147p.m2302N0(2, m2693A);
        c0215x.f755f.m533b(interfaceC0996I, list3 != null ? (InterfaceC0996I) AbstractC1147p.m2301M0(list3) : null, AbstractC3489c.m6451c(0, 0, i8, 7));
        List list4 = (List) AbstractC1147p.m2301M0(m2693A);
        if (list4 == null) {
            list4 = C1157z.f3959m;
        }
        List list5 = list4;
        int mo611N = interfaceC1038o.mo611N(c0215x.f752c);
        int mo611N2 = interfaceC1038o.mo611N(c0215x.f754e);
        ?? r02 = c0215x.f758i;
        ?? r22 = c0215x.f757h;
        if (list5.isEmpty()) {
            return 0;
        }
        int size = list5.size();
        int[] iArr = new int[size];
        for (int i9 = 0; i9 < size; i9++) {
            iArr[i9] = 0;
        }
        int size2 = list5.size();
        int[] iArr2 = new int[size2];
        for (int i10 = 0; i10 < size2; i10++) {
            iArr2[i10] = 0;
        }
        int size3 = list5.size();
        for (int i11 = 0; i11 < size3; i11++) {
            InterfaceC0996I interfaceC0996I2 = (InterfaceC0996I) list5.get(i11);
            int intValue = ((Number) r02.mo360e(interfaceC0996I2, Integer.valueOf(i11), Integer.valueOf(i8))).intValue();
            iArr[i11] = intValue;
            iArr2[i11] = ((Number) r22.mo360e(interfaceC0996I2, Integer.valueOf(i11), Integer.valueOf(intValue))).intValue();
        }
        int size4 = list5.size();
        C0211T c0211t = c0215x.f755f;
        if (Integer.MAX_VALUE < size4) {
            c0211t.getClass();
        }
        if (Integer.MAX_VALUE >= list5.size()) {
            c0211t.getClass();
        }
        int min = Math.min(Integer.MAX_VALUE, list5.size());
        int i12 = 0;
        for (int i13 = 0; i13 < size; i13++) {
            i12 += iArr[i13];
        }
        int size5 = ((list5.size() - 1) * mo611N) + i12;
        if (size2 == 0) {
            throw new NoSuchElementException();
        }
        int i14 = iArr2[0];
        C6433e it = new C6434f(1, size2 - 1, 1).iterator();
        while (it.f25940o) {
            int i15 = iArr2[it.mo2221a()];
            if (i14 < i15) {
                i14 = i15;
            }
        }
        if (size == 0) {
            throw new NoSuchElementException();
        }
        int i16 = iArr[0];
        C6433e it2 = new C6434f(1, size - 1, 1).iterator();
        while (it2.f25940o) {
            int i17 = iArr[it2.mo2221a()];
            if (i16 < i17) {
                i16 = i17;
            }
        }
        int i18 = i14;
        int i19 = size5;
        while (i16 <= size5 && i18 != i8) {
            int i20 = (i16 + size5) / 2;
            C0211T c0211t2 = c0211t;
            int[] iArr3 = iArr2;
            long m530b = AbstractC0209Q.m530b(list5, new C0207O(iArr, 0), new C0207O(iArr2, 1), i20, mo611N, mo611N2, c0211t2);
            int i21 = (int) (m530b >> 32);
            int i22 = (int) (m530b & 4294967295L);
            if (i21 > i8 || i22 < min) {
                i16 = i20 + 1;
                if (i16 > size5) {
                    return i16;
                }
            } else {
                if (i21 >= i8) {
                    return i20;
                }
                size5 = i20 - 1;
            }
            iArr2 = iArr3;
            i18 = i21;
            i19 = i20;
            c0211t = c0211t2;
        }
        return i19;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C1000M) && AbstractC5444k.m9023c(this.f3630a, ((C1000M) obj).f3630a);
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [V6.f, W6.l] */
    @Override // p044F0.InterfaceC0997J
    /* renamed from: f */
    public final int mo466f(InterfaceC1038o interfaceC1038o, List list, int i8) {
        ArrayList m2693A = AbstractC1302e.m2693A(interfaceC1038o);
        C0215X c0215x = this.f3630a;
        c0215x.getClass();
        List list2 = (List) AbstractC1147p.m2302N0(1, m2693A);
        InterfaceC0996I interfaceC0996I = list2 != null ? (InterfaceC0996I) AbstractC1147p.m2301M0(list2) : null;
        List list3 = (List) AbstractC1147p.m2302N0(2, m2693A);
        c0215x.f755f.m533b(interfaceC0996I, list3 != null ? (InterfaceC0996I) AbstractC1147p.m2301M0(list3) : null, AbstractC3489c.m6451c(0, 0, i8, 7));
        List list4 = (List) AbstractC1147p.m2301M0(m2693A);
        if (list4 == null) {
            list4 = C1157z.f3959m;
        }
        int mo611N = interfaceC1038o.mo611N(c0215x.f752c);
        ?? r02 = c0215x.f756g;
        int size = list4.size();
        int i9 = 0;
        int i10 = 0;
        int i11 = 0;
        int i12 = 0;
        while (i9 < size) {
            int intValue = ((Number) r02.mo360e((InterfaceC0996I) list4.get(i9), Integer.valueOf(i9), Integer.valueOf(i8))).intValue() + mo611N;
            int i13 = i9 + 1;
            if (i13 - i11 == Integer.MAX_VALUE || i13 == list4.size()) {
                i10 = Math.max(i10, (i12 + intValue) - mo611N);
                i11 = i9;
                i12 = 0;
            } else {
                i12 += intValue;
            }
            i9 = i13;
        }
        return i10;
    }

    /* JADX WARN: Type inference failed for: r2v2, types: [V6.f, W6.l] */
    /* JADX WARN: Type inference failed for: r3v5, types: [V6.f, W6.l] */
    @Override // p044F0.InterfaceC0997J
    /* renamed from: h */
    public final int mo468h(InterfaceC1038o interfaceC1038o, List list, int i8) {
        ArrayList m2693A = AbstractC1302e.m2693A(interfaceC1038o);
        C0215X c0215x = this.f3630a;
        c0215x.getClass();
        List list2 = (List) AbstractC1147p.m2302N0(1, m2693A);
        InterfaceC0996I interfaceC0996I = list2 != null ? (InterfaceC0996I) AbstractC1147p.m2301M0(list2) : null;
        List list3 = (List) AbstractC1147p.m2302N0(2, m2693A);
        c0215x.f755f.m533b(interfaceC0996I, list3 != null ? (InterfaceC0996I) AbstractC1147p.m2301M0(list3) : null, AbstractC3489c.m6451c(0, i8, 0, 13));
        List list4 = (List) AbstractC1147p.m2301M0(m2693A);
        if (list4 == null) {
            list4 = C1157z.f3959m;
        }
        return (int) (AbstractC0209Q.m530b(list4, c0215x.f758i, c0215x.f757h, i8, interfaceC1038o.mo611N(c0215x.f752c), interfaceC1038o.mo611N(c0215x.f754e), c0215x.f755f) >> 32);
    }

    public final int hashCode() {
        return this.f3630a.hashCode();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:107:0x0382 A[LOOP:1: B:106:0x0380->B:107:0x0382, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0392 A[LOOP:2: B:110:0x0390->B:111:0x0392, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:115:0x039e A[LOOP:3: B:114:0x039c->B:115:0x039e, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:119:0x03ad A[LOOP:4: B:118:0x03ab->B:119:0x03ad, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:123:0x0409  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x040d  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x01bb  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x0163  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x014e  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x0139  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00f6  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0144  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0159  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x01a3  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x021b  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0262  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0273  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0288  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x02ba  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0304  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x028f  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x027d  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x026e  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x025b  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x020e  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x031d  */
    @Override // p044F0.InterfaceC0997J
    /* renamed from: i */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final InterfaceC0998K mo469i(InterfaceC0999L interfaceC0999L, List list, long j8) {
        InterfaceC0996I interfaceC0996I;
        C5707d c5707d;
        int i8;
        C1119A c1119a;
        C10828h c10828h;
        AbstractC1007U abstractC1007U;
        Integer valueOf;
        C0201K c0201k;
        C0211T c0211t;
        int i9;
        C0199J m495b;
        int i10;
        C0199J c0199j;
        C0197I c0197i;
        InterfaceC0996I interfaceC0996I2;
        Integer num;
        AbstractC1007U abstractC1007U2;
        C0199J c0199j2;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        int size;
        int i18;
        int i19;
        int i20;
        int i21;
        int i22;
        int i23;
        int i24;
        C5707d c5707d2;
        int i25;
        InterfaceC0996I interfaceC0996I3;
        long j9;
        AbstractC1007U abstractC1007U3;
        C10828h c10828h2;
        InterfaceC0996I interfaceC0996I4;
        int i26;
        C10828h c10828h3;
        C0199J m495b2;
        C0199J c0199j3;
        long m17389a;
        AbstractC1007U abstractC1007U4;
        long m17389a2;
        AbstractC1007U abstractC1007U5;
        ArrayList m2693A = AbstractC1302e.m2693A(interfaceC0999L);
        C0215X c0215x = this.f3630a;
        c0215x.getClass();
        boolean isEmpty = m2693A.isEmpty();
        C1119A c1119a2 = C1119A.f3913m;
        if (!isEmpty) {
            int m11060g = C6446a.m11060g(j8);
            C0211T c0211t2 = c0215x.f755f;
            if (m11060g != 0) {
                List list2 = (List) AbstractC1147p.m2299K0(m2693A);
                if (list2.isEmpty()) {
                    return interfaceC0999L.mo1534l0(0, 0, c1119a2, C0214W.f748p);
                }
                List list3 = (List) AbstractC1147p.m2302N0(1, m2693A);
                InterfaceC0996I interfaceC0996I5 = list3 != null ? (InterfaceC0996I) AbstractC1147p.m2301M0(list3) : null;
                List list4 = (List) AbstractC1147p.m2302N0(2, m2693A);
                InterfaceC0996I interfaceC0996I6 = list4 != null ? (InterfaceC0996I) AbstractC1147p.m2301M0(list4) : null;
                list2.size();
                c0211t2.getClass();
                long m552n = AbstractC0220b.m552n(AbstractC0220b.m548j(10, AbstractC0220b.m547i(1, j8)));
                if (interfaceC0996I5 != null) {
                    AbstractC0209Q.m531c(interfaceC0996I5, c0215x, m552n, new C0210S(c0211t2, c0215x, 0));
                    c0211t2.f728a = interfaceC0996I5;
                }
                if (interfaceC0996I6 != null) {
                    AbstractC0209Q.m531c(interfaceC0996I6, c0215x, m552n, new C0210S(c0211t2, c0215x, 1));
                    c0211t2.f730c = interfaceC0996I6;
                }
                Iterator it = list2.iterator();
                long m547i = AbstractC0220b.m547i(1, j8);
                C5707d c5707d3 = new C5707d(new InterfaceC0998K[16]);
                int m11061h = C6446a.m11061h(m547i);
                int m11063j = C6446a.m11063j(m547i);
                int m11060g2 = C6446a.m11060g(m547i);
                C10838r c10838r = AbstractC10830j.f46053a;
                C10838r c10838r2 = new C10838r();
                ArrayList arrayList = new ArrayList();
                int ceil = (int) Math.ceil(interfaceC0999L.mo627y(c0215x.f752c));
                int ceil2 = (int) Math.ceil(interfaceC0999L.mo627y(c0215x.f754e));
                long m6449b = AbstractC3489c.m6449b(0, m11061h, 0, m11060g2);
                long m552n2 = AbstractC0220b.m552n(AbstractC0220b.m548j(14, m6449b));
                if (it.hasNext()) {
                    C0189E c0189e = AbstractC0209Q.f724a;
                    try {
                        interfaceC0996I = (InterfaceC0996I) it.next();
                    } catch (IndexOutOfBoundsException unused) {
                    }
                    if (interfaceC0996I == null) {
                        if (AbstractC5779a.m9561B(AbstractC5779a.m9560A(interfaceC0996I)) == 0.0f) {
                            AbstractC5779a.m9560A(interfaceC0996I);
                            abstractC1007U5 = interfaceC0996I.mo2100d(m552n2);
                            c5707d = c5707d3;
                            m17389a2 = C10828h.m17389a(abstractC1007U5.mo2117a0(), abstractC1007U5.mo2116Z());
                        } else {
                            c5707d = c5707d3;
                            int mo2097O = interfaceC0996I.mo2097O(Integer.MAX_VALUE);
                            m17389a2 = C10828h.m17389a(mo2097O, interfaceC0996I.mo2099W(mo2097O));
                            abstractC1007U5 = null;
                        }
                        i8 = m11063j;
                        c1119a = c1119a2;
                        c10828h = new C10828h(m17389a2);
                        abstractC1007U = abstractC1007U5;
                    } else {
                        c5707d = c5707d3;
                        i8 = m11063j;
                        c1119a = c1119a2;
                        c10828h = null;
                        abstractC1007U = null;
                    }
                    AbstractC1007U abstractC1007U6 = abstractC1007U;
                    valueOf = c10828h == null ? Integer.valueOf((int) (c10828h.f46051a >> 32)) : null;
                    Integer valueOf2 = c10828h == null ? Integer.valueOf((int) (c10828h.f46051a & 4294967295L)) : null;
                    C10837q c10837q = new C10837q();
                    int i27 = i8;
                    C10837q c10837q2 = new C10837q();
                    C10828h c10828h4 = c10828h;
                    c0211t = c0215x.f755f;
                    c0201k = new C0201K(c0211t, m547i, ceil, ceil2);
                    i9 = ceil2;
                    m495b = c0201k.m495b(it.hasNext(), 0, C10828h.m17389a(m11061h, m11060g2), c10828h4, 0, 0, 0, false, false);
                    i10 = ceil;
                    if (m495b.f695b) {
                        c0199j = m495b;
                        c0197i = null;
                    } else {
                        c0199j = m495b;
                        c0197i = c0201k.m494a(c0199j, c10828h4 != null, -1, 0, m11061h, 0);
                    }
                    interfaceC0996I2 = interfaceC0996I;
                    int i28 = i27;
                    C0215X c0215x2 = c0215x;
                    num = valueOf2;
                    abstractC1007U2 = abstractC1007U6;
                    c0199j2 = c0199j;
                    i11 = 0;
                    i12 = 0;
                    i13 = 0;
                    i14 = 0;
                    i15 = 0;
                    i16 = 0;
                    i17 = m11061h;
                    while (!c0199j2.f695b && interfaceC0996I2 != null) {
                        AbstractC5444k.m9025e(valueOf);
                        int intValue = valueOf.intValue();
                        AbstractC5444k.m9025e(num);
                        int i29 = i9;
                        int i30 = i13 + intValue;
                        int max = Math.max(i11, num.intValue());
                        int i31 = i17 - intValue;
                        int i32 = i12 + 1;
                        c0211t.getClass();
                        arrayList.add(interfaceC0996I2);
                        c10838r2.m17427i(i12, abstractC1007U2);
                        int i33 = i32 - i14;
                        if (it.hasNext()) {
                            C0189E c0189e2 = AbstractC0209Q.f724a;
                            try {
                                interfaceC0996I3 = (InterfaceC0996I) it.next();
                            } catch (IndexOutOfBoundsException unused2) {
                            }
                            if (interfaceC0996I3 != null) {
                                if (AbstractC5779a.m9561B(AbstractC5779a.m9560A(interfaceC0996I3)) == 0.0f) {
                                    AbstractC5779a.m9560A(interfaceC0996I3);
                                    AbstractC1007U mo2100d = interfaceC0996I3.mo2100d(m552n2);
                                    m17389a = C10828h.m17389a(mo2100d.mo2117a0(), mo2100d.mo2116Z());
                                    abstractC1007U4 = mo2100d;
                                } else {
                                    int mo2097O2 = interfaceC0996I3.mo2097O(Integer.MAX_VALUE);
                                    m17389a = C10828h.m17389a(mo2097O2, interfaceC0996I3.mo2099W(mo2097O2));
                                    abstractC1007U4 = null;
                                }
                                j9 = m552n2;
                                c10828h2 = new C10828h(m17389a);
                                abstractC1007U3 = abstractC1007U4;
                            } else {
                                j9 = m552n2;
                                abstractC1007U3 = null;
                                c10828h2 = null;
                            }
                            AbstractC1007U abstractC1007U7 = abstractC1007U3;
                            Integer valueOf3 = c10828h2 != null ? Integer.valueOf(((int) (c10828h2.f46051a >> 32)) + i10) : null;
                            Integer valueOf4 = c10828h2 != null ? Integer.valueOf((int) (c10828h2.f46051a & 4294967295L)) : null;
                            boolean hasNext = it.hasNext();
                            long m17389a3 = C10828h.m17389a(i31, m11060g2);
                            if (c10828h2 == null) {
                                interfaceC0996I4 = interfaceC0996I3;
                                i26 = i31;
                                c10828h3 = null;
                            } else {
                                AbstractC5444k.m9025e(valueOf3);
                                int intValue2 = valueOf3.intValue();
                                AbstractC5444k.m9025e(valueOf4);
                                interfaceC0996I4 = interfaceC0996I3;
                                i26 = i31;
                                c10828h3 = new C10828h(C10828h.m17389a(intValue2, valueOf4.intValue()));
                            }
                            m495b2 = c0201k.m495b(hasNext, i33, m17389a3, c10828h3, i15, i16, max, false, false);
                            int i34 = max;
                            if (m495b2.f694a) {
                                int min = Math.min(Math.max(i28, i30), m11061h);
                                int i35 = i16 + i34;
                                c0199j3 = m495b2;
                                C0201K c0201k2 = c0201k;
                                int i36 = i15;
                                C0197I m494a = c0201k2.m494a(c0199j3, c10828h2 != null, i36, i35, i26, i33);
                                c0201k = c0201k2;
                                c10837q2.m17413a(i34);
                                m11060g2 = (m11060g2 - i35) - i29;
                                c10837q.m17413a(i32);
                                i15 = i36 + 1;
                                i16 = i35 + i29;
                                i28 = min;
                                i26 = m11061h;
                                c0197i = m494a;
                                valueOf3 = valueOf3 != null ? Integer.valueOf(valueOf3.intValue() - i10) : null;
                                i14 = i32;
                                i34 = 0;
                                i13 = 0;
                            } else {
                                c0199j3 = m495b2;
                                i13 = i30;
                            }
                            num = valueOf4;
                            i9 = i29;
                            m552n2 = j9;
                            valueOf = valueOf3;
                            interfaceC0996I2 = interfaceC0996I4;
                            abstractC1007U2 = abstractC1007U7;
                            i12 = i32;
                            i11 = i34;
                            c0199j2 = c0199j3;
                            i17 = i26;
                        }
                        interfaceC0996I3 = null;
                        if (interfaceC0996I3 != null) {
                        }
                        AbstractC1007U abstractC1007U72 = abstractC1007U3;
                        Integer valueOf32 = c10828h2 != null ? Integer.valueOf(((int) (c10828h2.f46051a >> 32)) + i10) : null;
                        if (c10828h2 != null) {
                        }
                        boolean hasNext2 = it.hasNext();
                        long m17389a32 = C10828h.m17389a(i31, m11060g2);
                        if (c10828h2 == null) {
                        }
                        m495b2 = c0201k.m495b(hasNext2, i33, m17389a32, c10828h3, i15, i16, max, false, false);
                        int i342 = max;
                        if (m495b2.f694a) {
                        }
                        num = valueOf4;
                        i9 = i29;
                        m552n2 = j9;
                        valueOf = valueOf32;
                        interfaceC0996I2 = interfaceC0996I4;
                        abstractC1007U2 = abstractC1007U72;
                        i12 = i32;
                        i11 = i342;
                        c0199j2 = c0199j3;
                        i17 = i26;
                    }
                    if (c0197i != null) {
                        arrayList.add(c0197i.f688a);
                        c10838r2.m17427i(arrayList.size() - 1, c0197i.f689b);
                        int i37 = c10837q.f46075b - 1;
                        boolean z8 = c0197i.f691d;
                        long j10 = c0197i.f690c;
                        if (z8) {
                            c10837q2.m17418f(i37, Math.max(c10837q2.m17415c(i37), (int) (j10 & 4294967295L)));
                            int i38 = c10837q.f46075b;
                            if (i38 == 0) {
                                throw new NoSuchElementException("IntList is empty.");
                            }
                            c10837q.m17418f(i37, c10837q.f46074a[i38 - 1] + 1);
                        } else {
                            c10837q2.m17413a((int) (j10 & 4294967295L));
                            int i39 = c10837q.f46075b;
                            if (i39 == 0) {
                                throw new NoSuchElementException("IntList is empty.");
                            }
                            c10837q.m17413a(c10837q.f46074a[i39 - 1] + 1);
                        }
                    }
                    size = arrayList.size();
                    AbstractC1007U[] abstractC1007UArr = new AbstractC1007U[size];
                    for (i18 = 0; i18 < size; i18++) {
                        abstractC1007UArr[i18] = c10838r2.m17424f(i18);
                    }
                    i19 = c10837q.f46075b;
                    int[] iArr = new int[i19];
                    for (i20 = 0; i20 < i19; i20++) {
                        iArr[i20] = 0;
                    }
                    i21 = c10837q.f46075b;
                    int[] iArr2 = new int[i21];
                    for (i22 = 0; i22 < i21; i22++) {
                        iArr2[i22] = 0;
                    }
                    int[] iArr3 = c10837q.f46074a;
                    i23 = c10837q.f46075b;
                    int i40 = 0;
                    i24 = 0;
                    int i41 = 0;
                    AbstractC1007U[] abstractC1007UArr2 = abstractC1007UArr;
                    while (i24 < i23) {
                        ArrayList arrayList2 = arrayList;
                        int i42 = iArr3[i24];
                        AbstractC1007U[] abstractC1007UArr3 = abstractC1007UArr2;
                        int i43 = i28;
                        int i44 = i23;
                        int i45 = i10;
                        C0215X c0215x3 = c0215x2;
                        C10837q c10837q3 = c10837q2;
                        C5707d c5707d4 = c5707d;
                        InterfaceC0998K m19508C = AbstractC12295c.m19508C(c0215x3, i43, C6446a.m11062i(m6449b), C6446a.m11061h(m6449b), c10837q2.m17415c(i24), i45, interfaceC0999L, arrayList2, abstractC1007UArr3, i40, i42, iArr, i24);
                        int mo970k = m19508C.mo970k();
                        int mo969d = m19508C.mo969d();
                        iArr2[i24] = mo969d;
                        i41 += mo969d;
                        i28 = Math.max(i43, mo970k);
                        c5707d4.m9502b(m19508C);
                        i24++;
                        c0215x2 = c0215x3;
                        abstractC1007UArr2 = abstractC1007UArr3;
                        i40 = i42;
                        c1119a = c1119a;
                        c5707d = c5707d4;
                        c10837q2 = c10837q3;
                        iArr3 = iArr3;
                        i23 = i44;
                        i10 = i45;
                        arrayList = arrayList2;
                    }
                    int i46 = i28;
                    c5707d2 = c5707d;
                    C1119A c1119a3 = c1119a;
                    C0215X c0215x4 = c0215x2;
                    if (c5707d2.m9511k()) {
                        i25 = i46;
                    } else {
                        i25 = 0;
                        i41 = 0;
                    }
                    InterfaceC0232h interfaceC0232h = c0215x4.f751b;
                    int m6301E = AbstractC3487a.m6301E(((c5707d2.f22632o - 1) * interfaceC0999L.mo611N(interfaceC0232h.mo534a())) + i41, C6446a.m11062i(m547i), C6446a.m11060g(m547i));
                    interfaceC0232h.mo558c(interfaceC0999L, m6301E, iArr2, iArr);
                    return interfaceC0999L.mo1534l0(AbstractC3487a.m6301E(i25, C6446a.m11063j(m547i), C6446a.m11061h(m547i)), m6301E, c1119a3, new C0208P(0, c5707d2));
                }
                interfaceC0996I = null;
                if (interfaceC0996I == null) {
                }
                AbstractC1007U abstractC1007U62 = abstractC1007U;
                valueOf = c10828h == null ? Integer.valueOf((int) (c10828h.f46051a >> 32)) : null;
                if (c10828h == null) {
                }
                C10837q c10837q4 = new C10837q();
                int i272 = i8;
                C10837q c10837q22 = new C10837q();
                C10828h c10828h42 = c10828h;
                c0211t = c0215x.f755f;
                c0201k = new C0201K(c0211t, m547i, ceil, ceil2);
                i9 = ceil2;
                m495b = c0201k.m495b(it.hasNext(), 0, C10828h.m17389a(m11061h, m11060g2), c10828h42, 0, 0, 0, false, false);
                i10 = ceil;
                if (m495b.f695b) {
                }
                interfaceC0996I2 = interfaceC0996I;
                int i282 = i272;
                C0215X c0215x22 = c0215x;
                num = valueOf2;
                abstractC1007U2 = abstractC1007U62;
                c0199j2 = c0199j;
                i11 = 0;
                i12 = 0;
                i13 = 0;
                i14 = 0;
                i15 = 0;
                i16 = 0;
                i17 = m11061h;
                while (!c0199j2.f695b) {
                    AbstractC5444k.m9025e(valueOf);
                    int intValue3 = valueOf.intValue();
                    AbstractC5444k.m9025e(num);
                    int i292 = i9;
                    int i302 = i13 + intValue3;
                    int max2 = Math.max(i11, num.intValue());
                    int i312 = i17 - intValue3;
                    int i322 = i12 + 1;
                    c0211t.getClass();
                    arrayList.add(interfaceC0996I2);
                    c10838r2.m17427i(i12, abstractC1007U2);
                    int i332 = i322 - i14;
                    if (it.hasNext()) {
                    }
                    interfaceC0996I3 = null;
                    if (interfaceC0996I3 != null) {
                    }
                    AbstractC1007U abstractC1007U722 = abstractC1007U3;
                    Integer valueOf322 = c10828h2 != null ? Integer.valueOf(((int) (c10828h2.f46051a >> 32)) + i10) : null;
                    if (c10828h2 != null) {
                    }
                    boolean hasNext22 = it.hasNext();
                    long m17389a322 = C10828h.m17389a(i312, m11060g2);
                    if (c10828h2 == null) {
                    }
                    m495b2 = c0201k.m495b(hasNext22, i332, m17389a322, c10828h3, i15, i16, max2, false, false);
                    int i3422 = max2;
                    if (m495b2.f694a) {
                    }
                    num = valueOf4;
                    i9 = i292;
                    m552n2 = j9;
                    valueOf = valueOf322;
                    interfaceC0996I2 = interfaceC0996I4;
                    abstractC1007U2 = abstractC1007U722;
                    i12 = i322;
                    i11 = i3422;
                    c0199j2 = c0199j3;
                    i17 = i26;
                }
                if (c0197i != null) {
                }
                size = arrayList.size();
                AbstractC1007U[] abstractC1007UArr4 = new AbstractC1007U[size];
                while (i18 < size) {
                }
                i19 = c10837q4.f46075b;
                int[] iArr4 = new int[i19];
                while (i20 < i19) {
                }
                i21 = c10837q4.f46075b;
                int[] iArr22 = new int[i21];
                while (i22 < i21) {
                }
                int[] iArr32 = c10837q4.f46074a;
                i23 = c10837q4.f46075b;
                int i402 = 0;
                i24 = 0;
                int i412 = 0;
                AbstractC1007U[] abstractC1007UArr22 = abstractC1007UArr4;
                while (i24 < i23) {
                }
                int i462 = i282;
                c5707d2 = c5707d;
                C1119A c1119a32 = c1119a;
                C0215X c0215x42 = c0215x22;
                if (c5707d2.m9511k()) {
                }
                InterfaceC0232h interfaceC0232h2 = c0215x42.f751b;
                int m6301E2 = AbstractC3487a.m6301E(((c5707d2.f22632o - 1) * interfaceC0999L.mo611N(interfaceC0232h2.mo534a())) + i412, C6446a.m11062i(m547i), C6446a.m11060g(m547i));
                interfaceC0232h2.mo558c(interfaceC0999L, m6301E2, iArr22, iArr4);
                return interfaceC0999L.mo1534l0(AbstractC3487a.m6301E(i25, C6446a.m11063j(m547i), C6446a.m11061h(m547i)), m6301E2, c1119a32, new C0208P(0, c5707d2));
            }
            c0211t2.getClass();
        }
        return interfaceC0999L.mo1534l0(0, 0, c1119a2, C0214W.f747o);
    }

    public final String toString() {
        return "MultiContentMeasurePolicyImpl(measurePolicy=" + this.f3630a + ')';
    }
}
