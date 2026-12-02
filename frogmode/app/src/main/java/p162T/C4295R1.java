package p162T;

import androidx.compose.p231ui.layout.AbstractC6100a;
import java.util.List;
import java.util.NoSuchElementException;
import p008B.C0253r0;
import p044F0.AbstractC1007U;
import p044F0.InterfaceC0996I;
import p044F0.InterfaceC0997J;
import p044F0.InterfaceC0998K;
import p044F0.InterfaceC0999L;
import p044F0.InterfaceC1038o;
import p050F6.C1119A;
import p129P.AbstractC3489c;
import p170U.AbstractC4610W;
import p186V6.InterfaceC5042c;
import p186V6.InterfaceC5044e;
import p195W6.AbstractC5444k;
import p244c1.C6446a;
import p333m0.AbstractC10102f;
import p350o0.C10336f;

/* renamed from: T.R1 */
/* loaded from: classes3.dex */
public final class C4295R1 implements InterfaceC0997J {

    /* renamed from: a */
    public final InterfaceC5042c f16277a;

    /* renamed from: b */
    public final boolean f16278b;

    /* renamed from: c */
    public final float f16279c;

    /* renamed from: d */
    public final C0253r0 f16280d;

    public C4295R1(InterfaceC5042c interfaceC5042c, boolean z8, float f8, C0253r0 c0253r0) {
        this.f16277a = interfaceC5042c;
        this.f16278b = z8;
        this.f16279c = f8;
        this.f16280d = c0253r0;
    }

    @Override // p044F0.InterfaceC0997J
    /* renamed from: a */
    public final int mo461a(InterfaceC1038o interfaceC1038o, List list, int i8) {
        return m7440b(interfaceC1038o, list, i8, C4405p0.f16992s);
    }

    /* renamed from: b */
    public final int m7440b(InterfaceC1038o interfaceC1038o, List list, int i8, InterfaceC5044e interfaceC5044e) {
        Object obj;
        int i9;
        int i10;
        Object obj2;
        int i11;
        Object obj3;
        Object obj4;
        int i12;
        Object obj5;
        int i13;
        Object obj6;
        Object obj7;
        int size = list.size();
        int i14 = 0;
        while (true) {
            if (i14 >= size) {
                obj = null;
                break;
            }
            obj = list.get(i14);
            if (AbstractC5444k.m9023c(AbstractC4610W.m7674d((InterfaceC0996I) obj), "Leading")) {
                break;
            }
            i14++;
        }
        InterfaceC0996I interfaceC0996I = (InterfaceC0996I) obj;
        if (interfaceC0996I != null) {
            i9 = i8 == Integer.MAX_VALUE ? i8 : i8 - interfaceC0996I.mo2098U(Integer.MAX_VALUE);
            i10 = ((Number) interfaceC5044e.mo3i(interfaceC0996I, Integer.valueOf(i8))).intValue();
        } else {
            i9 = i8;
            i10 = 0;
        }
        int size2 = list.size();
        int i15 = 0;
        while (true) {
            if (i15 >= size2) {
                obj2 = null;
                break;
            }
            obj2 = list.get(i15);
            if (AbstractC5444k.m9023c(AbstractC4610W.m7674d((InterfaceC0996I) obj2), "Trailing")) {
                break;
            }
            i15++;
        }
        InterfaceC0996I interfaceC0996I2 = (InterfaceC0996I) obj2;
        if (interfaceC0996I2 != null) {
            int mo2098U = interfaceC0996I2.mo2098U(Integer.MAX_VALUE);
            if (i9 != Integer.MAX_VALUE) {
                i9 -= mo2098U;
            }
            i11 = ((Number) interfaceC5044e.mo3i(interfaceC0996I2, Integer.valueOf(i8))).intValue();
        } else {
            i11 = 0;
        }
        int size3 = list.size();
        int i16 = 0;
        while (true) {
            if (i16 >= size3) {
                obj3 = null;
                break;
            }
            obj3 = list.get(i16);
            if (AbstractC5444k.m9023c(AbstractC4610W.m7674d((InterfaceC0996I) obj3), "Label")) {
                break;
            }
            i16++;
        }
        Object obj8 = (InterfaceC0996I) obj3;
        int intValue = obj8 != null ? ((Number) interfaceC5044e.mo3i(obj8, Integer.valueOf(AbstractC3489c.m6460g0(this.f16279c, i9, i8)))).intValue() : 0;
        int size4 = list.size();
        int i17 = 0;
        while (true) {
            if (i17 >= size4) {
                obj4 = null;
                break;
            }
            obj4 = list.get(i17);
            if (AbstractC5444k.m9023c(AbstractC4610W.m7674d((InterfaceC0996I) obj4), "Prefix")) {
                break;
            }
            i17++;
        }
        InterfaceC0996I interfaceC0996I3 = (InterfaceC0996I) obj4;
        if (interfaceC0996I3 != null) {
            i12 = ((Number) interfaceC5044e.mo3i(interfaceC0996I3, Integer.valueOf(i9))).intValue();
            int mo2098U2 = interfaceC0996I3.mo2098U(Integer.MAX_VALUE);
            if (i9 != Integer.MAX_VALUE) {
                i9 -= mo2098U2;
            }
        } else {
            i12 = 0;
        }
        int size5 = list.size();
        int i18 = 0;
        while (true) {
            if (i18 >= size5) {
                obj5 = null;
                break;
            }
            obj5 = list.get(i18);
            if (AbstractC5444k.m9023c(AbstractC4610W.m7674d((InterfaceC0996I) obj5), "Suffix")) {
                break;
            }
            i18++;
        }
        InterfaceC0996I interfaceC0996I4 = (InterfaceC0996I) obj5;
        if (interfaceC0996I4 != null) {
            int intValue2 = ((Number) interfaceC5044e.mo3i(interfaceC0996I4, Integer.valueOf(i9))).intValue();
            int mo2098U3 = interfaceC0996I4.mo2098U(Integer.MAX_VALUE);
            if (i9 != Integer.MAX_VALUE) {
                i9 -= mo2098U3;
            }
            i13 = intValue2;
        } else {
            i13 = 0;
        }
        int size6 = list.size();
        for (int i19 = 0; i19 < size6; i19++) {
            Object obj9 = list.get(i19);
            if (AbstractC5444k.m9023c(AbstractC4610W.m7674d((InterfaceC0996I) obj9), "TextField")) {
                int intValue3 = ((Number) interfaceC5044e.mo3i(obj9, Integer.valueOf(i9))).intValue();
                int size7 = list.size();
                int i20 = 0;
                while (true) {
                    if (i20 >= size7) {
                        obj6 = null;
                        break;
                    }
                    obj6 = list.get(i20);
                    if (AbstractC5444k.m9023c(AbstractC4610W.m7674d((InterfaceC0996I) obj6), "Hint")) {
                        break;
                    }
                    i20++;
                }
                Object obj10 = (InterfaceC0996I) obj6;
                int intValue4 = obj10 != null ? ((Number) interfaceC5044e.mo3i(obj10, Integer.valueOf(i9))).intValue() : 0;
                int size8 = list.size();
                int i21 = 0;
                while (true) {
                    if (i21 >= size8) {
                        obj7 = null;
                        break;
                    }
                    Object obj11 = list.get(i21);
                    if (AbstractC5444k.m9023c(AbstractC4610W.m7674d((InterfaceC0996I) obj11), "Supporting")) {
                        obj7 = obj11;
                        break;
                    }
                    i21++;
                }
                Object obj12 = (InterfaceC0996I) obj7;
                return AbstractC4288P1.m7429c(i10, i11, i12, i13, intValue3, intValue, intValue4, obj12 != null ? ((Number) interfaceC5044e.mo3i(obj12, Integer.valueOf(i8))).intValue() : 0, this.f16279c, AbstractC4610W.f17879a, interfaceC1038o.mo615b(), this.f16280d);
            }
        }
        throw new NoSuchElementException("Collection contains no element matching the predicate.");
    }

    /* renamed from: c */
    public final int m7441c(InterfaceC1038o interfaceC1038o, List list, int i8, InterfaceC5044e interfaceC5044e) {
        Object obj;
        Object obj2;
        Object obj3;
        Object obj4;
        Object obj5;
        Object obj6;
        int size = list.size();
        for (int i9 = 0; i9 < size; i9++) {
            Object obj7 = list.get(i9);
            if (AbstractC5444k.m9023c(AbstractC4610W.m7674d((InterfaceC0996I) obj7), "TextField")) {
                int intValue = ((Number) interfaceC5044e.mo3i(obj7, Integer.valueOf(i8))).intValue();
                int size2 = list.size();
                int i10 = 0;
                while (true) {
                    obj = null;
                    if (i10 >= size2) {
                        obj2 = null;
                        break;
                    }
                    obj2 = list.get(i10);
                    if (AbstractC5444k.m9023c(AbstractC4610W.m7674d((InterfaceC0996I) obj2), "Label")) {
                        break;
                    }
                    i10++;
                }
                InterfaceC0996I interfaceC0996I = (InterfaceC0996I) obj2;
                int intValue2 = interfaceC0996I != null ? ((Number) interfaceC5044e.mo3i(interfaceC0996I, Integer.valueOf(i8))).intValue() : 0;
                int size3 = list.size();
                int i11 = 0;
                while (true) {
                    if (i11 >= size3) {
                        obj3 = null;
                        break;
                    }
                    obj3 = list.get(i11);
                    if (AbstractC5444k.m9023c(AbstractC4610W.m7674d((InterfaceC0996I) obj3), "Trailing")) {
                        break;
                    }
                    i11++;
                }
                InterfaceC0996I interfaceC0996I2 = (InterfaceC0996I) obj3;
                int intValue3 = interfaceC0996I2 != null ? ((Number) interfaceC5044e.mo3i(interfaceC0996I2, Integer.valueOf(i8))).intValue() : 0;
                int size4 = list.size();
                int i12 = 0;
                while (true) {
                    if (i12 >= size4) {
                        obj4 = null;
                        break;
                    }
                    obj4 = list.get(i12);
                    if (AbstractC5444k.m9023c(AbstractC4610W.m7674d((InterfaceC0996I) obj4), "Leading")) {
                        break;
                    }
                    i12++;
                }
                InterfaceC0996I interfaceC0996I3 = (InterfaceC0996I) obj4;
                int intValue4 = interfaceC0996I3 != null ? ((Number) interfaceC5044e.mo3i(interfaceC0996I3, Integer.valueOf(i8))).intValue() : 0;
                int size5 = list.size();
                int i13 = 0;
                while (true) {
                    if (i13 >= size5) {
                        obj5 = null;
                        break;
                    }
                    obj5 = list.get(i13);
                    if (AbstractC5444k.m9023c(AbstractC4610W.m7674d((InterfaceC0996I) obj5), "Prefix")) {
                        break;
                    }
                    i13++;
                }
                InterfaceC0996I interfaceC0996I4 = (InterfaceC0996I) obj5;
                int intValue5 = interfaceC0996I4 != null ? ((Number) interfaceC5044e.mo3i(interfaceC0996I4, Integer.valueOf(i8))).intValue() : 0;
                int size6 = list.size();
                int i14 = 0;
                while (true) {
                    if (i14 >= size6) {
                        obj6 = null;
                        break;
                    }
                    obj6 = list.get(i14);
                    if (AbstractC5444k.m9023c(AbstractC4610W.m7674d((InterfaceC0996I) obj6), "Suffix")) {
                        break;
                    }
                    i14++;
                }
                InterfaceC0996I interfaceC0996I5 = (InterfaceC0996I) obj6;
                int intValue6 = interfaceC0996I5 != null ? ((Number) interfaceC5044e.mo3i(interfaceC0996I5, Integer.valueOf(i8))).intValue() : 0;
                int size7 = list.size();
                int i15 = 0;
                while (true) {
                    if (i15 >= size7) {
                        break;
                    }
                    Object obj8 = list.get(i15);
                    if (AbstractC5444k.m9023c(AbstractC4610W.m7674d((InterfaceC0996I) obj8), "Hint")) {
                        obj = obj8;
                        break;
                    }
                    i15++;
                }
                InterfaceC0996I interfaceC0996I6 = (InterfaceC0996I) obj;
                return AbstractC4288P1.m7430d(intValue4, intValue3, intValue5, intValue6, intValue, intValue2, interfaceC0996I6 != null ? ((Number) interfaceC5044e.mo3i(interfaceC0996I6, Integer.valueOf(i8))).intValue() : 0, this.f16279c, AbstractC4610W.f17879a, interfaceC1038o.mo615b(), this.f16280d);
            }
        }
        throw new NoSuchElementException("Collection contains no element matching the predicate.");
    }

    @Override // p044F0.InterfaceC0997J
    /* renamed from: d */
    public final int mo464d(InterfaceC1038o interfaceC1038o, List list, int i8) {
        return m7441c(interfaceC1038o, list, i8, C4405p0.f16995v);
    }

    @Override // p044F0.InterfaceC0997J
    /* renamed from: f */
    public final int mo466f(InterfaceC1038o interfaceC1038o, List list, int i8) {
        return m7441c(interfaceC1038o, list, i8, C4405p0.f16993t);
    }

    @Override // p044F0.InterfaceC0997J
    /* renamed from: h */
    public final int mo468h(InterfaceC1038o interfaceC1038o, List list, int i8) {
        return m7440b(interfaceC1038o, list, i8, C4405p0.f16994u);
    }

    @Override // p044F0.InterfaceC0997J
    /* renamed from: i */
    public final InterfaceC0998K mo469i(InterfaceC0999L interfaceC0999L, List list, long j8) {
        Object obj;
        Object obj2;
        int i8;
        AbstractC1007U abstractC1007U;
        Object obj3;
        AbstractC1007U abstractC1007U2;
        int i9;
        AbstractC1007U abstractC1007U3;
        Object obj4;
        int i10;
        AbstractC1007U abstractC1007U4;
        Object obj5;
        int i11;
        Object obj6;
        Object obj7;
        C4295R1 c4295r1 = this;
        List list2 = list;
        C0253r0 c0253r0 = c4295r1.f16280d;
        int mo611N = interfaceC0999L.mo611N(c0253r0.f847d);
        long m11054a = C6446a.m11054a(j8, 0, 0, 0, 0, 10);
        int size = list2.size();
        int i12 = 0;
        while (true) {
            if (i12 >= size) {
                obj = null;
                break;
            }
            obj = list2.get(i12);
            if (AbstractC5444k.m9023c(AbstractC6100a.m10272a((InterfaceC0996I) obj), "Leading")) {
                break;
            }
            i12++;
        }
        InterfaceC0996I interfaceC0996I = (InterfaceC0996I) obj;
        AbstractC1007U mo2100d = interfaceC0996I != null ? interfaceC0996I.mo2100d(m11054a) : null;
        float f8 = AbstractC4610W.f17880b;
        int i13 = mo2100d != null ? mo2100d.f3638m : 0;
        int max = Math.max(0, mo2100d != null ? mo2100d.f3639n : 0);
        int size2 = list2.size();
        int i14 = 0;
        while (true) {
            if (i14 >= size2) {
                obj2 = null;
                break;
            }
            obj2 = list2.get(i14);
            if (AbstractC5444k.m9023c(AbstractC6100a.m10272a((InterfaceC0996I) obj2), "Trailing")) {
                break;
            }
            i14++;
        }
        InterfaceC0996I interfaceC0996I2 = (InterfaceC0996I) obj2;
        if (interfaceC0996I2 != null) {
            i8 = i13;
            abstractC1007U = interfaceC0996I2.mo2100d(AbstractC3489c.m6464i0(-i13, 0, 2, m11054a));
        } else {
            i8 = i13;
            abstractC1007U = null;
        }
        int i15 = (abstractC1007U != null ? abstractC1007U.f3638m : 0) + i8;
        int max2 = Math.max(max, abstractC1007U != null ? abstractC1007U.f3639n : 0);
        int size3 = list2.size();
        int i16 = 0;
        while (true) {
            if (i16 >= size3) {
                obj3 = null;
                break;
            }
            obj3 = list2.get(i16);
            if (AbstractC5444k.m9023c(AbstractC6100a.m10272a((InterfaceC0996I) obj3), "Prefix")) {
                break;
            }
            i16++;
        }
        InterfaceC0996I interfaceC0996I3 = (InterfaceC0996I) obj3;
        if (interfaceC0996I3 != null) {
            abstractC1007U2 = abstractC1007U;
            i9 = i15;
            abstractC1007U3 = interfaceC0996I3.mo2100d(AbstractC3489c.m6464i0(-i15, 0, 2, m11054a));
        } else {
            abstractC1007U2 = abstractC1007U;
            i9 = i15;
            abstractC1007U3 = null;
        }
        int i17 = i9 + (abstractC1007U3 != null ? abstractC1007U3.f3638m : 0);
        int max3 = Math.max(max2, abstractC1007U3 != null ? abstractC1007U3.f3639n : 0);
        int size4 = list2.size();
        int i18 = 0;
        while (true) {
            if (i18 >= size4) {
                obj4 = null;
                break;
            }
            obj4 = list2.get(i18);
            if (AbstractC5444k.m9023c(AbstractC6100a.m10272a((InterfaceC0996I) obj4), "Suffix")) {
                break;
            }
            i18++;
        }
        InterfaceC0996I interfaceC0996I4 = (InterfaceC0996I) obj4;
        if (interfaceC0996I4 != null) {
            i10 = i17;
            abstractC1007U4 = interfaceC0996I4.mo2100d(AbstractC3489c.m6464i0(-i17, 0, 2, m11054a));
        } else {
            i10 = i17;
            abstractC1007U4 = null;
        }
        int i19 = (abstractC1007U4 != null ? abstractC1007U4.f3638m : 0) + i10;
        int max4 = Math.max(max3, abstractC1007U4 != null ? abstractC1007U4.f3639n : 0);
        int mo611N2 = interfaceC0999L.mo611N(c0253r0.mo565b(interfaceC0999L.getLayoutDirection())) + interfaceC0999L.mo611N(c0253r0.mo567d(interfaceC0999L.getLayoutDirection()));
        int i20 = -i19;
        int m6460g0 = AbstractC3489c.m6460g0(c4295r1.f16279c, i20 - mo611N2, -mo611N2);
        int i21 = -mo611N;
        long m6462h0 = AbstractC3489c.m6462h0(m6460g0, m11054a, i21);
        int size5 = list2.size();
        int i22 = 0;
        while (true) {
            if (i22 >= size5) {
                obj5 = null;
                break;
            }
            obj5 = list2.get(i22);
            int i23 = i22;
            int i24 = size5;
            if (AbstractC5444k.m9023c(AbstractC6100a.m10272a((InterfaceC0996I) obj5), "Label")) {
                break;
            }
            i22 = i23 + 1;
            size5 = i24;
        }
        InterfaceC0996I interfaceC0996I5 = (InterfaceC0996I) obj5;
        AbstractC1007U mo2100d2 = interfaceC0996I5 != null ? interfaceC0996I5.mo2100d(m6462h0) : null;
        c4295r1.f16277a.mo350c(new C10336f(mo2100d2 != null ? AbstractC10102f.m16043J(mo2100d2.f3638m, mo2100d2.f3639n) : 0L));
        int size6 = list2.size();
        int i25 = 0;
        while (true) {
            if (i25 >= size6) {
                i11 = i21;
                obj6 = null;
                break;
            }
            obj6 = list2.get(i25);
            int i26 = size6;
            i11 = i21;
            if (AbstractC5444k.m9023c(AbstractC6100a.m10272a((InterfaceC0996I) obj6), "Supporting")) {
                break;
            }
            i25++;
            i21 = i11;
            size6 = i26;
        }
        InterfaceC0996I interfaceC0996I6 = (InterfaceC0996I) obj6;
        int mo2099W = interfaceC0996I6 != null ? interfaceC0996I6.mo2099W(C6446a.m11063j(j8)) : 0;
        int max5 = Math.max((mo2100d2 != null ? mo2100d2.f3639n : 0) / 2, interfaceC0999L.mo611N(c0253r0.f845b));
        long m11054a2 = C6446a.m11054a(AbstractC3489c.m6462h0(i20, j8, (i11 - max5) - mo2099W), 0, 0, 0, 0, 11);
        int size7 = list2.size();
        int i27 = 0;
        while (i27 < size7) {
            InterfaceC0996I interfaceC0996I7 = (InterfaceC0996I) list2.get(i27);
            int i28 = i27;
            int i29 = size7;
            if (AbstractC5444k.m9023c(AbstractC6100a.m10272a(interfaceC0996I7), "TextField")) {
                AbstractC1007U mo2100d3 = interfaceC0996I7.mo2100d(m11054a2);
                long m11054a3 = C6446a.m11054a(m11054a2, 0, 0, 0, 0, 14);
                int size8 = list2.size();
                int i30 = 0;
                while (true) {
                    if (i30 >= size8) {
                        obj7 = null;
                        break;
                    }
                    obj7 = list2.get(i30);
                    int i31 = size8;
                    int i32 = i30;
                    if (AbstractC5444k.m9023c(AbstractC6100a.m10272a((InterfaceC0996I) obj7), "Hint")) {
                        break;
                    }
                    i30 = i32 + 1;
                    size8 = i31;
                }
                InterfaceC0996I interfaceC0996I8 = (InterfaceC0996I) obj7;
                AbstractC1007U mo2100d4 = interfaceC0996I8 != null ? interfaceC0996I8.mo2100d(m11054a3) : null;
                int max6 = Math.max(max4, Math.max(mo2100d3.f3639n, mo2100d4 != null ? mo2100d4.f3639n : 0) + max5 + mo611N);
                AbstractC1007U abstractC1007U5 = abstractC1007U2;
                int m7430d = AbstractC4288P1.m7430d(mo2100d != null ? mo2100d.f3638m : 0, abstractC1007U2 != null ? abstractC1007U5.f3638m : 0, abstractC1007U3 != null ? abstractC1007U3.f3638m : 0, abstractC1007U4 != null ? abstractC1007U4.f3638m : 0, mo2100d3.f3638m, mo2100d2 != null ? mo2100d2.f3638m : 0, mo2100d4 != null ? mo2100d4.f3638m : 0, c4295r1.f16279c, j8, interfaceC0999L.mo615b(), c4295r1.f16280d);
                AbstractC1007U mo2100d5 = interfaceC0996I6 != null ? interfaceC0996I6.mo2100d(C6446a.m11054a(AbstractC3489c.m6464i0(0, -max6, 1, m11054a), 0, m7430d, 0, 0, 9)) : null;
                int i33 = mo2100d5 != null ? mo2100d5.f3639n : 0;
                int m7429c = AbstractC4288P1.m7429c(mo2100d != null ? mo2100d.f3639n : 0, abstractC1007U5 != null ? abstractC1007U5.f3639n : 0, abstractC1007U3 != null ? abstractC1007U3.f3639n : 0, abstractC1007U4 != null ? abstractC1007U4.f3639n : 0, mo2100d3.f3639n, mo2100d2 != null ? mo2100d2.f3639n : 0, mo2100d4 != null ? mo2100d4.f3639n : 0, mo2100d5 != null ? mo2100d5.f3639n : 0, c4295r1.f16279c, j8, interfaceC0999L.mo615b(), c4295r1.f16280d);
                int i34 = m7429c - i33;
                int size9 = list2.size();
                int i35 = 0;
                while (i35 < size9) {
                    InterfaceC0996I interfaceC0996I9 = (InterfaceC0996I) list2.get(i35);
                    int i36 = m7429c;
                    if (AbstractC5444k.m9023c(AbstractC6100a.m10272a(interfaceC0996I9), "Container")) {
                        return interfaceC0999L.mo1534l0(m7430d, i36, C1119A.f3913m, new C4292Q1(i36, m7430d, mo2100d, abstractC1007U5, abstractC1007U3, abstractC1007U4, mo2100d3, mo2100d2, mo2100d4, interfaceC0996I9.mo2100d(AbstractC3489c.m6449b(m7430d != Integer.MAX_VALUE ? m7430d : 0, m7430d, i34 != Integer.MAX_VALUE ? i34 : 0, i34)), mo2100d5, c4295r1, interfaceC0999L));
                    }
                    m7429c = i36;
                    i35++;
                    mo2100d = mo2100d;
                    mo2100d2 = mo2100d2;
                    c4295r1 = this;
                    list2 = list;
                }
                throw new NoSuchElementException("Collection contains no element matching the predicate.");
            }
            i27 = i28 + 1;
            mo2100d = mo2100d;
            mo2100d2 = mo2100d2;
            c4295r1 = this;
            size7 = i29;
            m11054a2 = m11054a2;
            list2 = list;
        }
        throw new NoSuchElementException("Collection contains no element matching the predicate.");
    }
}
