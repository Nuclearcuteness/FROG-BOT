package p162T;

import androidx.compose.foundation.layout.AbstractC6075a;
import java.util.ArrayList;
import java.util.List;
import p008B.C0227e0;
import p008B.C0253r0;
import p008B.InterfaceC0192F0;
import p041E6.C0900B;
import p044F0.AbstractC1007U;
import p044F0.InterfaceC0996I;
import p044F0.InterfaceC1030i0;
import p050F6.AbstractC1148q;
import p050F6.C1119A;
import p129P.AbstractC3489c;
import p170U.C4596H;
import p186V6.InterfaceC5042c;
import p186V6.InterfaceC5044e;
import p188W.AbstractC5157r;
import p188W.C5155q;
import p195W6.AbstractC5444k;
import p195W6.AbstractC5445l;
import p244c1.C6446a;
import p244c1.EnumC6458m;
import p261e0.C6928a;
import p295i0.C7730i;
import p295i0.InterfaceC7738q;
import p333m0.AbstractC10102f;
import p407v.C11400u0;

/* renamed from: T.j2 */
/* loaded from: classes.dex */
public final class C4377j2 extends AbstractC5445l implements InterfaceC5044e {

    /* renamed from: n */
    public final /* synthetic */ int f16832n = 0;

    /* renamed from: o */
    public final /* synthetic */ int f16833o;

    /* renamed from: p */
    public final /* synthetic */ C6928a f16834p;

    /* renamed from: q */
    public final /* synthetic */ Object f16835q;

    /* renamed from: r */
    public final /* synthetic */ Object f16836r;

    /* renamed from: s */
    public final /* synthetic */ Object f16837s;

    /* renamed from: t */
    public final /* synthetic */ Object f16838t;

    /* renamed from: u */
    public final /* synthetic */ Object f16839u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4377j2(int i8, C6928a c6928a, C6928a c6928a2, C6928a c6928a3, C6928a c6928a4, C4596H c4596h, C6928a c6928a5) {
        super(2);
        this.f16833o = i8;
        this.f16834p = c6928a;
        this.f16835q = c6928a2;
        this.f16836r = c6928a3;
        this.f16837s = c6928a4;
        this.f16839u = c4596h;
        this.f16838t = c6928a5;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        Integer num;
        Object obj3;
        Object obj4;
        Object obj5;
        int i8;
        C4214A0 c4214a0;
        Object obj6;
        Integer num2;
        ArrayList arrayList;
        int i9;
        int mo611N;
        int mo479b;
        Object obj7;
        Object obj8;
        int i10;
        int mo611N2;
        int mo611N3;
        switch (this.f16832n) {
            case 0:
                C5155q c5155q = (C5155q) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c5155q.m8487E()) {
                    c5155q.m8500S();
                } else {
                    AbstractC4397n2.m7497b(this.f16833o, this.f16834p, (C6928a) this.f16835q, (C6928a) this.f16836r, (C6928a) this.f16837s, (C4596H) this.f16839u, (C6928a) this.f16838t, c5155q, 0);
                }
                return C0900B.f3255a;
            case 1:
                C5155q c5155q2 = (C5155q) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c5155q2.m8487E()) {
                    c5155q2.m8500S();
                } else {
                    InterfaceC0192F0 interfaceC0192F0 = (InterfaceC0192F0) this.f16835q;
                    InterfaceC1030i0 interfaceC1030i0 = (InterfaceC1030i0) this.f16836r;
                    C0227e0 c0227e0 = new C0227e0(interfaceC0192F0, interfaceC1030i0);
                    this.f16834p.mo360e(new C0253r0(AbstractC6075a.m10195f(c0227e0, interfaceC1030i0.getLayoutDirection()), ((ArrayList) this.f16837s).isEmpty() ? c0227e0.mo566c() : interfaceC1030i0.mo622i0(this.f16833o), AbstractC6075a.m10194e(c0227e0, interfaceC1030i0.getLayoutDirection()), (((ArrayList) this.f16838t).isEmpty() || (num = (Integer) this.f16839u) == null) ? c0227e0.mo564a() : interfaceC1030i0.mo622i0(num.intValue())), c5155q2, 0);
                }
                return C0900B.f3255a;
            case 2:
                InterfaceC1030i0 interfaceC1030i02 = (InterfaceC1030i0) obj;
                long j8 = ((C6446a) obj2).f25979a;
                int m11061h = C6446a.m11061h(j8);
                int m11060g = C6446a.m11060g(j8);
                long m11054a = C6446a.m11054a(j8, 0, 0, 0, 0, 10);
                List mo2131j0 = interfaceC1030i02.mo2131j0(EnumC4402o2.f16968m, this.f16834p);
                ArrayList arrayList2 = new ArrayList(mo2131j0.size());
                int size = mo2131j0.size();
                for (int i11 = 0; i11 < size; i11++) {
                    arrayList2.add(((InterfaceC0996I) mo2131j0.get(i11)).mo2100d(m11054a));
                }
                if (arrayList2.isEmpty()) {
                    obj3 = null;
                } else {
                    obj3 = arrayList2.get(0);
                    int i12 = ((AbstractC1007U) obj3).f3639n;
                    int m2344g0 = AbstractC1148q.m2344g0(arrayList2);
                    if (1 <= m2344g0) {
                        int i13 = 1;
                        while (true) {
                            Object obj9 = arrayList2.get(i13);
                            int i14 = ((AbstractC1007U) obj9).f3639n;
                            if (i12 < i14) {
                                obj3 = obj9;
                                i12 = i14;
                            }
                            if (i13 != m2344g0) {
                                i13++;
                            }
                        }
                    }
                }
                AbstractC1007U abstractC1007U = (AbstractC1007U) obj3;
                int i15 = abstractC1007U != null ? abstractC1007U.f3639n : 0;
                List mo2131j02 = interfaceC1030i02.mo2131j0(EnumC4402o2.f16970o, (C6928a) this.f16835q);
                ArrayList arrayList3 = new ArrayList(mo2131j02.size());
                int size2 = mo2131j02.size();
                int i16 = 0;
                while (true) {
                    InterfaceC0192F0 interfaceC0192F02 = (InterfaceC0192F0) this.f16839u;
                    if (i16 >= size2) {
                        if (arrayList3.isEmpty()) {
                            obj4 = null;
                        } else {
                            obj4 = arrayList3.get(0);
                            int i17 = ((AbstractC1007U) obj4).f3639n;
                            int m2344g02 = AbstractC1148q.m2344g0(arrayList3);
                            if (1 <= m2344g02) {
                                Object obj10 = obj4;
                                int i18 = i17;
                                int i19 = 1;
                                while (true) {
                                    Object obj11 = arrayList3.get(i19);
                                    int i20 = ((AbstractC1007U) obj11).f3639n;
                                    if (i18 < i20) {
                                        obj10 = obj11;
                                        i18 = i20;
                                    }
                                    if (i19 != m2344g02) {
                                        i19++;
                                    } else {
                                        obj4 = obj10;
                                    }
                                }
                            }
                        }
                        AbstractC1007U abstractC1007U2 = (AbstractC1007U) obj4;
                        int i21 = abstractC1007U2 != null ? abstractC1007U2.f3639n : 0;
                        if (arrayList3.isEmpty()) {
                            i8 = m11061h;
                            obj5 = null;
                        } else {
                            obj5 = arrayList3.get(0);
                            int i22 = ((AbstractC1007U) obj5).f3638m;
                            int m2344g03 = AbstractC1148q.m2344g0(arrayList3);
                            if (1 <= m2344g03) {
                                Object obj12 = obj5;
                                int i23 = i22;
                                int i24 = 1;
                                while (true) {
                                    Object obj13 = arrayList3.get(i24);
                                    i8 = m11061h;
                                    int i25 = ((AbstractC1007U) obj13).f3638m;
                                    if (i23 < i25) {
                                        i23 = i25;
                                        obj12 = obj13;
                                    }
                                    if (i24 != m2344g03) {
                                        i24++;
                                        m11061h = i8;
                                    } else {
                                        obj5 = obj12;
                                    }
                                }
                            } else {
                                i8 = m11061h;
                            }
                        }
                        AbstractC1007U abstractC1007U3 = (AbstractC1007U) obj5;
                        int i26 = abstractC1007U3 != null ? abstractC1007U3.f3638m : 0;
                        List mo2131j03 = interfaceC1030i02.mo2131j0(EnumC4402o2.f16971p, (C6928a) this.f16836r);
                        ArrayList arrayList4 = new ArrayList(mo2131j03.size());
                        int size3 = mo2131j03.size();
                        int i27 = 0;
                        while (i27 < size3) {
                            int i28 = i26;
                            int i29 = i21;
                            AbstractC1007U mo2100d = ((InterfaceC0996I) mo2131j03.get(i27)).mo2100d(AbstractC3489c.m6462h0((-interfaceC0192F02.mo480c(interfaceC1030i02, interfaceC1030i02.getLayoutDirection())) - interfaceC0192F02.mo481d(interfaceC1030i02, interfaceC1030i02.getLayoutDirection()), m11054a, -interfaceC0192F02.mo479b(interfaceC1030i02)));
                            if (mo2100d.f3639n == 0 || mo2100d.f3638m == 0) {
                                mo2100d = null;
                            }
                            if (mo2100d != null) {
                                arrayList4.add(mo2100d);
                            }
                            i27++;
                            i26 = i28;
                            i21 = i29;
                        }
                        int i30 = i26;
                        int i31 = i21;
                        boolean isEmpty = arrayList4.isEmpty();
                        int i32 = this.f16833o;
                        if (isEmpty) {
                            c4214a0 = null;
                        } else {
                            if (arrayList4.isEmpty()) {
                                obj7 = null;
                            } else {
                                obj7 = arrayList4.get(0);
                                int i33 = ((AbstractC1007U) obj7).f3638m;
                                int m2344g04 = AbstractC1148q.m2344g0(arrayList4);
                                if (1 <= m2344g04) {
                                    Object obj14 = obj7;
                                    int i34 = i33;
                                    int i35 = 1;
                                    while (true) {
                                        Object obj15 = arrayList4.get(i35);
                                        int i36 = ((AbstractC1007U) obj15).f3638m;
                                        if (i34 < i36) {
                                            i34 = i36;
                                            obj14 = obj15;
                                        }
                                        if (i35 != m2344g04) {
                                            i35++;
                                        } else {
                                            obj7 = obj14;
                                        }
                                    }
                                }
                            }
                            AbstractC5444k.m9025e(obj7);
                            int i37 = ((AbstractC1007U) obj7).f3638m;
                            if (arrayList4.isEmpty()) {
                                i10 = i37;
                                obj8 = null;
                            } else {
                                obj8 = arrayList4.get(0);
                                int i38 = ((AbstractC1007U) obj8).f3639n;
                                int m2344g05 = AbstractC1148q.m2344g0(arrayList4);
                                if (1 <= m2344g05) {
                                    Object obj16 = obj8;
                                    int i39 = i38;
                                    int i40 = 1;
                                    while (true) {
                                        Object obj17 = arrayList4.get(i40);
                                        i10 = i37;
                                        int i41 = ((AbstractC1007U) obj17).f3639n;
                                        if (i39 < i41) {
                                            i39 = i41;
                                            obj16 = obj17;
                                        }
                                        if (i40 != m2344g05) {
                                            i40++;
                                            i37 = i10;
                                        } else {
                                            obj8 = obj16;
                                        }
                                    }
                                } else {
                                    i10 = i37;
                                }
                            }
                            AbstractC5444k.m9025e(obj8);
                            int i42 = ((AbstractC1007U) obj8).f3639n;
                            EnumC6458m enumC6458m = EnumC6458m.f25999m;
                            if (i32 != 0) {
                                if (i32 != 2 && i32 != 3) {
                                    mo611N2 = (i8 - i10) / 2;
                                } else if (interfaceC1030i02.getLayoutDirection() == enumC6458m) {
                                    mo611N3 = interfaceC1030i02.mo611N(AbstractC4397n2.f16940a);
                                    mo611N2 = (i8 - mo611N3) - i10;
                                } else {
                                    mo611N2 = interfaceC1030i02.mo611N(AbstractC4397n2.f16940a);
                                }
                                c4214a0 = new C4214A0(mo611N2, i42);
                            } else if (interfaceC1030i02.getLayoutDirection() == enumC6458m) {
                                mo611N2 = interfaceC1030i02.mo611N(AbstractC4397n2.f16940a);
                                c4214a0 = new C4214A0(mo611N2, i42);
                            } else {
                                mo611N3 = interfaceC1030i02.mo611N(AbstractC4397n2.f16940a);
                                mo611N2 = (i8 - mo611N3) - i10;
                                c4214a0 = new C4214A0(mo611N2, i42);
                            }
                        }
                        List mo2131j04 = interfaceC1030i02.mo2131j0(EnumC4402o2.f16972q, new C6928a(new C4409q((C6928a) this.f16837s, 1), true, -2146438447));
                        ArrayList arrayList5 = new ArrayList(mo2131j04.size());
                        int size4 = mo2131j04.size();
                        for (int i43 = 0; i43 < size4; i43++) {
                            arrayList5.add(((InterfaceC0996I) mo2131j04.get(i43)).mo2100d(m11054a));
                        }
                        if (arrayList5.isEmpty()) {
                            obj6 = null;
                        } else {
                            obj6 = arrayList5.get(0);
                            int i44 = ((AbstractC1007U) obj6).f3639n;
                            int m2344g06 = AbstractC1148q.m2344g0(arrayList5);
                            if (1 <= m2344g06) {
                                int i45 = 1;
                                while (true) {
                                    Object obj18 = arrayList5.get(i45);
                                    Object obj19 = obj6;
                                    int i46 = ((AbstractC1007U) obj18).f3639n;
                                    if (i44 < i46) {
                                        i44 = i46;
                                        obj6 = obj18;
                                    } else {
                                        obj6 = obj19;
                                    }
                                    if (i45 != m2344g06) {
                                        i45++;
                                    }
                                }
                            }
                        }
                        AbstractC1007U abstractC1007U4 = (AbstractC1007U) obj6;
                        Integer valueOf = abstractC1007U4 != null ? Integer.valueOf(abstractC1007U4.f3639n) : null;
                        if (c4214a0 != null) {
                            int i47 = c4214a0.f15797b;
                            if (valueOf == null || i32 == 3) {
                                mo611N = interfaceC1030i02.mo611N(AbstractC4397n2.f16940a) + i47;
                                mo479b = interfaceC0192F02.mo479b(interfaceC1030i02);
                            } else {
                                mo611N = valueOf.intValue() + i47;
                                mo479b = interfaceC1030i02.mo611N(AbstractC4397n2.f16940a);
                            }
                            num2 = Integer.valueOf(mo479b + mo611N);
                        } else {
                            num2 = null;
                        }
                        if (i31 != 0) {
                            int intValue = i31 + (num2 != null ? num2.intValue() : valueOf != null ? valueOf.intValue() : interfaceC0192F02.mo479b(interfaceC1030i02));
                            arrayList = arrayList3;
                            i9 = intValue;
                        } else {
                            arrayList = arrayList3;
                            i9 = 0;
                        }
                        Integer num3 = valueOf;
                        List mo2131j05 = interfaceC1030i02.mo2131j0(EnumC4402o2.f16969n, new C6928a(new C4377j2((InterfaceC0192F0) this.f16839u, interfaceC1030i02, arrayList2, i15, arrayList5, num3, (C6928a) this.f16838t), true, -1213360416));
                        ArrayList arrayList6 = new ArrayList(mo2131j05.size());
                        int size5 = mo2131j05.size();
                        for (int i48 = 0; i48 < size5; i48++) {
                            arrayList6.add(((InterfaceC0996I) mo2131j05.get(i48)).mo2100d(m11054a));
                        }
                        int i49 = i8;
                        return interfaceC1030i02.mo1534l0(i49, m11060g, C1119A.f3913m, new C4387l2(arrayList6, arrayList2, arrayList, arrayList5, c4214a0, i49, i30, (InterfaceC0192F0) this.f16839u, interfaceC1030i02, m11060g, i9, num3, arrayList4, num2));
                    }
                    arrayList3.add(((InterfaceC0996I) mo2131j02.get(i16)).mo2100d(AbstractC3489c.m6462h0((-interfaceC0192F02.mo480c(interfaceC1030i02, interfaceC1030i02.getLayoutDirection())) - interfaceC0192F02.mo481d(interfaceC1030i02, interfaceC1030i02.getLayoutDirection()), m11054a, -interfaceC0192F02.mo479b(interfaceC1030i02))));
                    i16++;
                }
                break;
            default:
                ((Number) obj2).intValue();
                AbstractC10102f.m16040G((C11400u0) this.f16835q, (InterfaceC7738q) this.f16836r, (InterfaceC5042c) this.f16837s, (C7730i) this.f16838t, (InterfaceC5042c) this.f16839u, this.f16834p, (C5155q) obj, AbstractC5157r.m8587h0(this.f16833o | 1));
                return C0900B.f3255a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4377j2(InterfaceC0192F0 interfaceC0192F0, InterfaceC1030i0 interfaceC1030i0, ArrayList arrayList, int i8, ArrayList arrayList2, Integer num, C6928a c6928a) {
        super(2);
        this.f16835q = interfaceC0192F0;
        this.f16836r = interfaceC1030i0;
        this.f16837s = arrayList;
        this.f16833o = i8;
        this.f16838t = arrayList2;
        this.f16839u = num;
        this.f16834p = c6928a;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4377j2(C6928a c6928a, C6928a c6928a2, C6928a c6928a3, int i8, InterfaceC0192F0 interfaceC0192F0, C6928a c6928a4, C6928a c6928a5) {
        super(2);
        this.f16834p = c6928a;
        this.f16835q = c6928a2;
        this.f16836r = c6928a3;
        this.f16833o = i8;
        this.f16839u = interfaceC0192F0;
        this.f16837s = c6928a4;
        this.f16838t = c6928a5;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4377j2(C11400u0 c11400u0, InterfaceC7738q interfaceC7738q, InterfaceC5042c interfaceC5042c, C7730i c7730i, InterfaceC5042c interfaceC5042c2, C6928a c6928a, int i8) {
        super(2);
        this.f16835q = c11400u0;
        this.f16836r = interfaceC7738q;
        this.f16837s = interfaceC5042c;
        this.f16838t = c7730i;
        this.f16839u = interfaceC5042c2;
        this.f16834p = c6928a;
        this.f16833o = i8;
    }
}
