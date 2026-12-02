package p162T;

import androidx.compose.p231ui.layout.AbstractC6100a;
import java.util.ArrayList;
import java.util.List;
import java.util.NoSuchElementException;
import p005A4.AbstractC0165m;
import p044F0.AbstractC1007U;
import p044F0.AbstractC1017c;
import p044F0.C1037n;
import p044F0.InterfaceC0996I;
import p044F0.InterfaceC0997J;
import p044F0.InterfaceC0998K;
import p044F0.InterfaceC0999L;
import p044F0.InterfaceC1038o;
import p050F6.AbstractC1147p;
import p050F6.C1119A;
import p078J.C1841Y;
import p129P.AbstractC3489c;
import p170U.AbstractC4610W;
import p179V.AbstractC4842w;
import p195W6.AbstractC5444k;
import p195W6.C5455v;
import p244c1.C6446a;

/* renamed from: T.b0 */
/* loaded from: classes3.dex */
public final class C4335b0 implements InterfaceC0997J {

    /* renamed from: b */
    public static final C4335b0 f16495b = new C4335b0(0);

    /* renamed from: a */
    public final /* synthetic */ int f16496a;

    public /* synthetic */ C4335b0(int i8) {
        this.f16496a = i8;
    }

    /* renamed from: b */
    public static final void m7455b(ArrayList arrayList, C5455v c5455v, InterfaceC0999L interfaceC0999L, ArrayList arrayList2, ArrayList arrayList3, C5455v c5455v2, ArrayList arrayList4, C5455v c5455v3, C5455v c5455v4) {
        float f8 = AbstractC4369i.f16741d;
        if (!arrayList.isEmpty()) {
            c5455v.f22111m = interfaceC0999L.mo611N(f8) + c5455v.f22111m;
        }
        arrayList.add(0, AbstractC1147p.m2332r1(arrayList2));
        arrayList3.add(Integer.valueOf(c5455v2.f22111m));
        arrayList4.add(Integer.valueOf(c5455v.f22111m));
        c5455v.f22111m += c5455v2.f22111m;
        c5455v3.f22111m = Math.max(c5455v3.f22111m, c5455v4.f22111m);
        arrayList2.clear();
        c5455v4.f22111m = 0;
        c5455v2.f22111m = 0;
    }

    @Override // p044F0.InterfaceC0997J
    /* renamed from: a */
    public final /* synthetic */ int mo461a(InterfaceC1038o interfaceC1038o, List list, int i8) {
        int i9 = this.f16496a;
        return AbstractC0165m.m390b(this, interfaceC1038o, list, i8);
    }

    @Override // p044F0.InterfaceC0997J
    /* renamed from: d */
    public final /* synthetic */ int mo464d(InterfaceC1038o interfaceC1038o, List list, int i8) {
        int i9 = this.f16496a;
        return AbstractC0165m.m399k(this, interfaceC1038o, list, i8);
    }

    @Override // p044F0.InterfaceC0997J
    /* renamed from: f */
    public final /* synthetic */ int mo466f(InterfaceC1038o interfaceC1038o, List list, int i8) {
        int i9 = this.f16496a;
        return AbstractC0165m.m393e(this, interfaceC1038o, list, i8);
    }

    @Override // p044F0.InterfaceC0997J
    /* renamed from: h */
    public final /* synthetic */ int mo468h(InterfaceC1038o interfaceC1038o, List list, int i8) {
        int i9 = this.f16496a;
        return AbstractC0165m.m396h(this, interfaceC1038o, list, i8);
    }

    @Override // p044F0.InterfaceC0997J
    /* renamed from: i */
    public final InterfaceC0998K mo469i(InterfaceC0999L interfaceC0999L, List list, long j8) {
        Object obj;
        Object obj2;
        long j9;
        AbstractC1007U abstractC1007U;
        ArrayList arrayList;
        ArrayList arrayList2;
        AbstractC1007U abstractC1007U2;
        ArrayList arrayList3;
        ArrayList arrayList4;
        Object obj3;
        boolean z8;
        Object obj4;
        int mo611N;
        int max;
        int i8;
        int mo2115Y;
        C1119A c1119a = C1119A.f3913m;
        switch (this.f16496a) {
            case 0:
                int size = list.size();
                int i9 = 0;
                while (true) {
                    if (i9 < size) {
                        obj = list.get(i9);
                        if (!AbstractC5444k.m9023c(AbstractC6100a.m10272a((InterfaceC0996I) obj), "leadingIcon")) {
                            i9++;
                        }
                    } else {
                        obj = null;
                    }
                }
                InterfaceC0996I interfaceC0996I = (InterfaceC0996I) obj;
                AbstractC1007U mo2100d = interfaceC0996I != null ? interfaceC0996I.mo2100d(C6446a.m11054a(j8, 0, 0, 0, 0, 10)) : null;
                float f8 = AbstractC4610W.f17880b;
                int i10 = mo2100d != null ? mo2100d.f3638m : 0;
                int i11 = mo2100d != null ? mo2100d.f3639n : 0;
                int size2 = list.size();
                int i12 = 0;
                while (true) {
                    if (i12 < size2) {
                        obj2 = list.get(i12);
                        if (!AbstractC5444k.m9023c(AbstractC6100a.m10272a((InterfaceC0996I) obj2), "trailingIcon")) {
                            i12++;
                        }
                    } else {
                        obj2 = null;
                    }
                }
                InterfaceC0996I interfaceC0996I2 = (InterfaceC0996I) obj2;
                if (interfaceC0996I2 != null) {
                    j9 = j8;
                    abstractC1007U = interfaceC0996I2.mo2100d(C6446a.m11054a(j9, 0, 0, 0, 0, 10));
                } else {
                    j9 = j8;
                    abstractC1007U = null;
                }
                int i13 = abstractC1007U != null ? abstractC1007U.f3638m : 0;
                int i14 = abstractC1007U != null ? abstractC1007U.f3639n : 0;
                int size3 = list.size();
                int i15 = 0;
                while (i15 < size3) {
                    InterfaceC0996I interfaceC0996I3 = (InterfaceC0996I) list.get(i15);
                    AbstractC1007U abstractC1007U3 = abstractC1007U;
                    if (AbstractC5444k.m9023c(AbstractC6100a.m10272a(interfaceC0996I3), "label")) {
                        AbstractC1007U mo2100d2 = interfaceC0996I3.mo2100d(AbstractC3489c.m6464i0(-(i10 + i13), 0, 2, j9));
                        int i16 = i10 + mo2100d2.f3638m + i13;
                        int max2 = Math.max(i11, Math.max(mo2100d2.f3639n, i14));
                        return interfaceC0999L.mo1534l0(i16, max2, c1119a, new C4330a0(mo2100d, i11, max2, mo2100d2, i10, abstractC1007U3, i14));
                    }
                    i15++;
                    abstractC1007U = abstractC1007U3;
                }
                throw new NoSuchElementException("Collection contains no element matching the predicate.");
            case 1:
                long j10 = j8;
                int i17 = 0;
                ArrayList arrayList5 = new ArrayList();
                ArrayList arrayList6 = new ArrayList();
                ArrayList arrayList7 = new ArrayList();
                C5455v c5455v = new C5455v();
                C5455v c5455v2 = new C5455v();
                ArrayList arrayList8 = new ArrayList();
                C5455v c5455v3 = new C5455v();
                ArrayList arrayList9 = arrayList6;
                C5455v c5455v4 = new C5455v();
                int size4 = list.size();
                while (i17 < size4) {
                    ArrayList arrayList10 = arrayList5;
                    AbstractC1007U mo2100d3 = ((InterfaceC0996I) list.get(i17)).mo2100d(j10);
                    boolean isEmpty = arrayList8.isEmpty();
                    ArrayList arrayList11 = arrayList8;
                    float f9 = AbstractC4369i.f16740c;
                    if (isEmpty) {
                        arrayList2 = arrayList9;
                        abstractC1007U2 = mo2100d3;
                        arrayList3 = arrayList11;
                        arrayList4 = arrayList10;
                    } else {
                        C5455v c5455v5 = c5455v2;
                        if (interfaceC0999L.mo611N(f9) + c5455v3.f22111m + mo2100d3.f3638m <= C6446a.m11061h(j10)) {
                            arrayList2 = arrayList9;
                            c5455v2 = c5455v5;
                            abstractC1007U2 = mo2100d3;
                            arrayList4 = arrayList10;
                            arrayList3 = arrayList11;
                        } else {
                            float f10 = AbstractC4369i.f16738a;
                            arrayList2 = arrayList9;
                            c5455v2 = c5455v5;
                            arrayList4 = arrayList10;
                            arrayList3 = arrayList11;
                            abstractC1007U2 = mo2100d3;
                            m7455b(arrayList4, c5455v2, interfaceC0999L, arrayList3, arrayList2, c5455v4, arrayList7, c5455v, c5455v3);
                        }
                    }
                    ArrayList arrayList12 = arrayList4;
                    if (!arrayList3.isEmpty()) {
                        c5455v3.f22111m = interfaceC0999L.mo611N(f9) + c5455v3.f22111m;
                    }
                    arrayList3.add(abstractC1007U2);
                    c5455v3.f22111m += abstractC1007U2.f3638m;
                    c5455v4.f22111m = Math.max(c5455v4.f22111m, abstractC1007U2.f3639n);
                    i17++;
                    arrayList8 = arrayList3;
                    arrayList9 = arrayList2;
                    arrayList5 = arrayList12;
                    j10 = j8;
                }
                ArrayList arrayList13 = arrayList5;
                ArrayList arrayList14 = arrayList8;
                ArrayList arrayList15 = arrayList9;
                if (arrayList14.isEmpty()) {
                    arrayList = arrayList13;
                } else {
                    float f11 = AbstractC4369i.f16738a;
                    arrayList = arrayList13;
                    m7455b(arrayList, c5455v2, interfaceC0999L, arrayList14, arrayList15, c5455v4, arrayList7, c5455v, c5455v3);
                }
                int max3 = Math.max(c5455v.f22111m, C6446a.m11063j(j8));
                int max4 = Math.max(c5455v2.f22111m, C6446a.m11062i(j8));
                float f12 = AbstractC4369i.f16738a;
                return interfaceC0999L.mo1534l0(max3, max4, c1119a, new C1841Y(arrayList, interfaceC0999L, max3, arrayList7));
            default:
                int min = Math.min(C6446a.m11061h(j8), interfaceC0999L.mo611N(AbstractC4333a3.f16487a));
                int size5 = list.size();
                int i18 = 0;
                while (true) {
                    if (i18 < size5) {
                        obj3 = list.get(i18);
                        if (!AbstractC5444k.m9023c(AbstractC6100a.m10272a((InterfaceC0996I) obj3), "action")) {
                            i18++;
                        }
                    } else {
                        obj3 = null;
                    }
                }
                InterfaceC0996I interfaceC0996I4 = (InterfaceC0996I) obj3;
                AbstractC1007U mo2100d4 = interfaceC0996I4 != null ? interfaceC0996I4.mo2100d(j8) : null;
                int size6 = list.size();
                int i19 = 0;
                while (true) {
                    if (i19 < size6) {
                        obj4 = list.get(i19);
                        z8 = true;
                        if (!AbstractC5444k.m9023c(AbstractC6100a.m10272a((InterfaceC0996I) obj4), "dismissAction")) {
                            i19++;
                        }
                    } else {
                        z8 = true;
                        obj4 = null;
                    }
                }
                InterfaceC0996I interfaceC0996I5 = (InterfaceC0996I) obj4;
                AbstractC1007U mo2100d5 = interfaceC0996I5 != null ? interfaceC0996I5.mo2100d(j8) : null;
                int i20 = mo2100d4 != null ? mo2100d4.f3638m : 0;
                int i21 = mo2100d4 != null ? mo2100d4.f3639n : 0;
                int i22 = mo2100d5 != null ? mo2100d5.f3638m : 0;
                int i23 = mo2100d5 != null ? mo2100d5.f3639n : 0;
                int mo611N2 = ((min - i20) - i22) - (i22 == 0 ? interfaceC0999L.mo611N(AbstractC4333a3.f16492f) : 0);
                int m11063j = C6446a.m11063j(j8);
                if (mo611N2 >= m11063j) {
                    m11063j = mo611N2;
                }
                int size7 = list.size();
                int i24 = 0;
                while (i24 < size7) {
                    InterfaceC0996I interfaceC0996I6 = (InterfaceC0996I) list.get(i24);
                    if (AbstractC5444k.m9023c(AbstractC6100a.m10272a(interfaceC0996I6), "text")) {
                        int i25 = i23;
                        AbstractC1007U abstractC1007U4 = mo2100d4;
                        int i26 = i21;
                        AbstractC1007U mo2100d6 = interfaceC0996I6.mo2100d(C6446a.m11054a(j8, 0, m11063j, 0, 0, 9));
                        C1037n c1037n = AbstractC1017c.f3654a;
                        int mo2115Y2 = mo2100d6.mo2115Y(c1037n);
                        int mo2115Y3 = mo2100d6.mo2115Y(AbstractC1017c.f3655b);
                        boolean z9 = (mo2115Y2 == Integer.MIN_VALUE || mo2115Y3 == Integer.MIN_VALUE) ? false : true;
                        if (mo2115Y2 != mo2115Y3 && z9) {
                            z8 = false;
                        }
                        int i27 = min - i22;
                        int i28 = i27 - i20;
                        if (z8) {
                            max = Math.max(interfaceC0999L.mo611N(AbstractC4842w.f19410e), Math.max(i26, i25));
                            mo611N = (max - mo2100d6.f3639n) / 2;
                            if (abstractC1007U4 != null && (mo2115Y = abstractC1007U4.mo2115Y(c1037n)) != Integer.MIN_VALUE) {
                                i8 = (mo2115Y2 + mo611N) - mo2115Y;
                            }
                            i8 = 0;
                        } else {
                            mo611N = interfaceC0999L.mo611N(AbstractC4333a3.f16488b) - mo2115Y2;
                            max = Math.max(interfaceC0999L.mo611N(AbstractC4842w.f19411f), mo2100d6.f3639n + mo611N);
                            if (abstractC1007U4 != null) {
                                i8 = (max - abstractC1007U4.f3639n) / 2;
                            }
                            i8 = 0;
                        }
                        return interfaceC0999L.mo1534l0(min, max, c1119a, new C4316W2(mo2100d6, mo611N, mo2100d5, i27, mo2100d5 != null ? (max - mo2100d5.f3639n) / 2 : 0, abstractC1007U4, i28, i8));
                    }
                    i24++;
                    mo2100d4 = mo2100d4;
                    i21 = i21;
                }
                throw new NoSuchElementException("Collection contains no element matching the predicate.");
        }
    }
}
