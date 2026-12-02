package p167T4;

import androidx.compose.p231ui.layout.AbstractC6100a;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import p005A4.AbstractC0165m;
import p041E6.C0900B;
import p041E6.C0911j;
import p044F0.AbstractC1006T;
import p044F0.AbstractC1007U;
import p044F0.InterfaceC0996I;
import p044F0.InterfaceC0997J;
import p044F0.InterfaceC0998K;
import p044F0.InterfaceC0999L;
import p044F0.InterfaceC1038o;
import p050F6.AbstractC1149r;
import p050F6.C1119A;
import p129P.AbstractC3487a;
import p129P.AbstractC3489c;
import p186V6.InterfaceC5042c;
import p195W6.AbstractC5444k;
import p213Y6.AbstractC5779a;
import p244c1.C6446a;

/* renamed from: T4.u */
/* loaded from: classes3.dex */
public final class C4577u implements InterfaceC0997J {

    /* renamed from: a */
    public final /* synthetic */ int f17769a;

    /* renamed from: b */
    public final /* synthetic */ int f17770b;

    public /* synthetic */ C4577u(int i8, int i9) {
        this.f17769a = i9;
        this.f17770b = i8;
    }

    /* renamed from: b */
    public static final void m7601b(int i8, int i9, ArrayList arrayList, AbstractC1006T abstractC1006T, int i10, int i11) {
        int i12 = i8 - i9;
        int i13 = 0;
        if (i12 < 0) {
            i12 = 0;
        }
        int size = arrayList.size();
        while (i13 < size) {
            Object obj = arrayList.get(i13);
            i13++;
            AbstractC1007U abstractC1007U = (AbstractC1007U) obj;
            AbstractC1006T.m2108d(i12, ((i11 - abstractC1007U.f3639n) / 2) + i10, abstractC1006T, abstractC1007U);
            i12 += abstractC1007U.f3638m;
        }
    }

    @Override // p044F0.InterfaceC0997J
    /* renamed from: a */
    public final /* synthetic */ int mo461a(InterfaceC1038o interfaceC1038o, List list, int i8) {
        int i9 = this.f17769a;
        return AbstractC0165m.m390b(this, interfaceC1038o, list, i8);
    }

    @Override // p044F0.InterfaceC0997J
    /* renamed from: d */
    public final /* synthetic */ int mo464d(InterfaceC1038o interfaceC1038o, List list, int i8) {
        int i9 = this.f17769a;
        return AbstractC0165m.m399k(this, interfaceC1038o, list, i8);
    }

    @Override // p044F0.InterfaceC0997J
    /* renamed from: f */
    public final /* synthetic */ int mo466f(InterfaceC1038o interfaceC1038o, List list, int i8) {
        int i9 = this.f17769a;
        return AbstractC0165m.m393e(this, interfaceC1038o, list, i8);
    }

    @Override // p044F0.InterfaceC0997J
    /* renamed from: h */
    public final /* synthetic */ int mo468h(InterfaceC1038o interfaceC1038o, List list, int i8) {
        int i9 = this.f17769a;
        return AbstractC0165m.m396h(this, interfaceC1038o, list, i8);
    }

    @Override // p044F0.InterfaceC0997J
    /* renamed from: i */
    public final InterfaceC0998K mo469i(InterfaceC0999L interfaceC0999L, List list, long j8) {
        Integer num;
        Object obj;
        Integer num2;
        switch (this.f17769a) {
            case 0:
                AbstractC5444k.m9028h(interfaceC0999L, "$this$Layout");
                AbstractC5444k.m9028h(list, "measurables");
                List<InterfaceC0996I> list2 = list;
                ArrayList arrayList = new ArrayList(AbstractC1149r.m2354q0(list2, 10));
                for (InterfaceC0996I interfaceC0996I : list2) {
                    long j9 = j8;
                    arrayList.add(new C0911j(AbstractC6100a.m10272a(interfaceC0996I), interfaceC0996I.mo2100d(C6446a.m11054a(j9, 0, 0, 0, 0, 10))));
                    j8 = j9;
                }
                long j10 = j8;
                int size = arrayList.size();
                int i8 = 0;
                while (true) {
                    num = null;
                    if (i8 < size) {
                        obj = arrayList.get(i8);
                        i8++;
                        if (AbstractC5444k.m9023c(((C0911j) obj).f3268m, "midnightFooterDanger")) {
                        }
                    } else {
                        obj = null;
                    }
                }
                C0911j c0911j = (C0911j) obj;
                AbstractC1007U abstractC1007U = c0911j != null ? (AbstractC1007U) c0911j.f3269n : null;
                ArrayList arrayList2 = new ArrayList();
                int size2 = arrayList.size();
                int i9 = 0;
                while (i9 < size2) {
                    Object obj2 = arrayList.get(i9);
                    i9++;
                    if (!AbstractC5444k.m9023c(((C0911j) obj2).f3268m, "midnightFooterDanger")) {
                        arrayList2.add(obj2);
                    }
                }
                final ArrayList arrayList3 = new ArrayList(AbstractC1149r.m2354q0(arrayList2, 10));
                int size3 = arrayList2.size();
                int i10 = 0;
                while (i10 < size3) {
                    Object obj3 = arrayList2.get(i10);
                    i10++;
                    arrayList3.add((AbstractC1007U) ((C0911j) obj3).f3269n);
                }
                int size4 = arrayList3.size();
                int i11 = 0;
                final int i12 = 0;
                while (i11 < size4) {
                    Object obj4 = arrayList3.get(i11);
                    i11++;
                    i12 += ((AbstractC1007U) obj4).f3638m;
                }
                final int m11061h = C6446a.m11057d(j10) ? C6446a.m11061h(j10) : Math.max((abstractC1007U != null ? abstractC1007U.f3638m : 0) + i12, C6446a.m11063j(j10));
                C1119A c1119a = C1119A.f3913m;
                if (abstractC1007U == null || arrayList3.isEmpty() || abstractC1007U.f3638m + i12 <= m11061h) {
                    final AbstractC1007U abstractC1007U2 = abstractC1007U;
                    Iterator it = arrayList.iterator();
                    if (it.hasNext()) {
                        Integer valueOf = Integer.valueOf(((AbstractC1007U) ((C0911j) it.next()).f3269n).f3639n);
                        while (true) {
                            num = valueOf;
                            while (it.hasNext()) {
                                valueOf = Integer.valueOf(((AbstractC1007U) ((C0911j) it.next()).f3269n).f3639n);
                                if (num.compareTo(valueOf) < 0) {
                                    break;
                                }
                            }
                        }
                    }
                    final int intValue = num != null ? num.intValue() : 0;
                    return interfaceC0999L.mo1534l0(m11061h, intValue, c1119a, new InterfaceC5042c() { // from class: T4.t
                        @Override // p186V6.InterfaceC5042c
                        /* renamed from: c */
                        public final Object mo350c(Object obj5) {
                            AbstractC1006T abstractC1006T = (AbstractC1006T) obj5;
                            AbstractC5444k.m9028h(abstractC1006T, "$this$layout");
                            AbstractC1007U abstractC1007U3 = AbstractC1007U.this;
                            int i13 = intValue;
                            if (abstractC1007U3 != null) {
                                AbstractC1006T.m2108d(0, (i13 - abstractC1007U3.f3639n) / 2, abstractC1006T, abstractC1007U3);
                            }
                            C4577u.m7601b(m11061h, i12, arrayList3, abstractC1006T, 0, i13);
                            return C0900B.f3255a;
                        }
                    });
                }
                Iterator it2 = arrayList3.iterator();
                if (!it2.hasNext()) {
                    throw new NoSuchElementException();
                }
                int i13 = ((AbstractC1007U) it2.next()).f3639n;
                while (it2.hasNext()) {
                    int i14 = ((AbstractC1007U) it2.next()).f3639n;
                    if (i13 < i14) {
                        i13 = i14;
                    }
                }
                int i15 = abstractC1007U.f3639n;
                final int i16 = this.f17770b;
                final AbstractC1007U abstractC1007U3 = abstractC1007U;
                final int i17 = i12;
                final int i18 = i13;
                return interfaceC0999L.mo1534l0(m11061h, i15 + i16 + i13, c1119a, new InterfaceC5042c() { // from class: T4.s
                    @Override // p186V6.InterfaceC5042c
                    /* renamed from: c */
                    public final Object mo350c(Object obj5) {
                        AbstractC1006T abstractC1006T = (AbstractC1006T) obj5;
                        AbstractC5444k.m9028h(abstractC1006T, "$this$layout");
                        AbstractC1007U abstractC1007U4 = AbstractC1007U.this;
                        AbstractC1006T.m2108d(0, 0, abstractC1006T, abstractC1007U4);
                        int i19 = abstractC1007U4.f3639n + i16;
                        C4577u.m7601b(m11061h, i17, arrayList3, abstractC1006T, i19, i18);
                        return C0900B.f3255a;
                    }
                });
            default:
                AbstractC5444k.m9028h(interfaceC0999L, "$this$Layout");
                AbstractC5444k.m9028h(list, "measurables");
                List list3 = list;
                final ArrayList arrayList4 = new ArrayList(AbstractC1149r.m2354q0(list3, 10));
                Iterator it3 = list3.iterator();
                while (it3.hasNext()) {
                    arrayList4.add(((InterfaceC0996I) it3.next()).mo2100d(AbstractC3489c.m6451c(0, 0, 0, 15)));
                }
                int size5 = arrayList4.size() - 1;
                if (size5 < 0) {
                    size5 = 0;
                }
                final int i19 = this.f17770b;
                int i20 = size5 * i19;
                int size6 = arrayList4.size();
                int i21 = 0;
                int i22 = 0;
                while (i22 < size6) {
                    Object obj5 = arrayList4.get(i22);
                    i22++;
                    i21 += ((AbstractC1007U) obj5).f3638m;
                }
                int i23 = i21 + i20;
                final float m6300D = i23 > 0 ? AbstractC3487a.m6300D(C6446a.m11061h(j8) / i23, 0.0f, 1.0f) : 1.0f;
                Iterator it4 = arrayList4.iterator();
                if (it4.hasNext()) {
                    Integer valueOf2 = Integer.valueOf(((AbstractC1007U) it4.next()).f3639n);
                    while (it4.hasNext()) {
                        Integer valueOf3 = Integer.valueOf(((AbstractC1007U) it4.next()).f3639n);
                        if (valueOf2.compareTo(valueOf3) < 0) {
                            valueOf2 = valueOf3;
                        }
                    }
                    num2 = valueOf2;
                } else {
                    num2 = null;
                }
                final int m6301E = AbstractC3487a.m6301E(AbstractC5779a.m9570M((num2 != null ? num2.intValue() : 0) * m6300D), 0, C6446a.m11060g(j8));
                int m11061h2 = C6446a.m11061h(j8);
                if (i23 > m11061h2) {
                    i23 = m11061h2;
                }
                return interfaceC0999L.mo1534l0(i23, m6301E, C1119A.f3913m, new InterfaceC5042c() { // from class: i5.Q2
                    @Override // p186V6.InterfaceC5042c
                    /* renamed from: c */
                    public final Object mo350c(Object obj6) {
                        AbstractC1006T abstractC1006T = (AbstractC1006T) obj6;
                        AbstractC5444k.m9028h(abstractC1006T, "$this$layout");
                        ArrayList arrayList5 = arrayList4;
                        int size7 = arrayList5.size();
                        int i24 = 0;
                        float f8 = 0.0f;
                        while (i24 < size7) {
                            int i25 = i24 + 1;
                            AbstractC1007U abstractC1007U4 = (AbstractC1007U) arrayList5.get(i24);
                            int m9570M = AbstractC5779a.m9570M(f8);
                            float f9 = m6301E;
                            float f10 = abstractC1007U4.f3639n;
                            float f11 = m6300D;
                            AbstractC1006T.m2113i(abstractC1006T, abstractC1007U4, m9570M, AbstractC5779a.m9570M((f9 - (f10 * f11)) / 2.0f), new C8043a2(1, f11), 4);
                            f8 += (abstractC1007U4.f3638m + i19) * f11;
                            i24 = i25;
                        }
                        return C0900B.f3255a;
                    }
                });
        }
    }
}
