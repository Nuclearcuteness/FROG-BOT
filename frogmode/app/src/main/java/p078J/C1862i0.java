package p078J;

import android.content.Context;
import java.util.List;
import p000A.C0005f;
import p000A.C0006g;
import p000A.C0009j;
import p000A.C0010k;
import p000A.C0014o;
import p000A.C0015p;
import p000A.C0016q;
import p000A.InterfaceC0011l;
import p039E4.C0799B;
import p041E6.C0900B;
import p062H0.AbstractC1382g;
import p093K6.InterfaceC2717d;
import p100L4.EnumC2916l2;
import p102L6.EnumC2975a;
import p109M4.C3057n0;
import p112N.C3107D;
import p125O4.AbstractC3265D2;
import p125O4.C3254B;
import p125O4.C3277G2;
import p125O4.C3335V1;
import p154S.AbstractC4003A;
import p154S.C4008a;
import p154S.C4015h;
import p154S.C4025r;
import p154S.C4027t;
import p162T.C4257I3;
import p170U.C4591C;
import p170U.C4593E;
import p174U3.AbstractC4759u;
import p184V4.AbstractC4925I1;
import p186V6.InterfaceC5040a;
import p188W.InterfaceC5122Z;
import p195W6.AbstractC5444k;
import p195W6.C5453t;
import p195W6.C5455v;
import p195W6.C5457x;
import p236b2.C6336v;
import p293h7.AbstractC7635F;
import p293h7.InterfaceC7631D;
import p320k5.C9071I4;
import p320k5.C9132P2;
import p320k5.C9193W1;
import p320k5.C9295g7;
import p322k7.C9483F;
import p322k7.C9514f0;
import p322k7.C9528m0;
import p322k7.C9540w;
import p322k7.EnumC9506b0;
import p322k7.InterfaceC9519i;
import p329l5.C9920k4;
import p331l7.C10069a;
import p333m0.AbstractC10102f;
import p350o0.C10333c;
import p359p0.C10548x;
import p384s.C10844x;
import p407v.C11363c;

/* renamed from: J.i0 */
/* loaded from: classes3.dex */
public final class C1862i0 implements InterfaceC9519i {

    /* renamed from: m */
    public final /* synthetic */ int f6685m;

    /* renamed from: n */
    public final /* synthetic */ Object f6686n;

    /* renamed from: o */
    public final /* synthetic */ Object f6687o;

    public /* synthetic */ C1862i0(Object obj, int i8, Object obj2) {
        this.f6685m = i8;
        this.f6686n = obj;
        this.f6687o = obj2;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0031  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object m3924a(int i8, InterfaceC2717d interfaceC2717d) {
        C9514f0 c9514f0;
        int i9;
        if (interfaceC2717d instanceof C9514f0) {
            c9514f0 = (C9514f0) interfaceC2717d;
            int i10 = c9514f0.f40114r;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c9514f0.f40114r = i10 - Integer.MIN_VALUE;
                Object obj = c9514f0.f40112p;
                EnumC2975a enumC2975a = EnumC2975a.f10724m;
                i9 = c9514f0.f40114r;
                C0900B c0900b = C0900B.f3255a;
                if (i9 == 0) {
                    if (i9 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    AbstractC4759u.m7881Y(obj);
                    return c0900b;
                }
                AbstractC4759u.m7881Y(obj);
                if (i8 > 0) {
                    C5453t c5453t = (C5453t) this.f6686n;
                    if (!c5453t.f22109m) {
                        c5453t.f22109m = true;
                        EnumC9506b0 enumC9506b0 = EnumC9506b0.f40097m;
                        c9514f0.f40114r = 1;
                        if (((InterfaceC9519i) this.f6687o).mo2j(enumC9506b0, c9514f0) == enumC2975a) {
                            return enumC2975a;
                        }
                    }
                }
                return c0900b;
            }
        }
        c9514f0 = new C9514f0(this, interfaceC2717d);
        Object obj2 = c9514f0.f40112p;
        EnumC2975a enumC2975a2 = EnumC2975a.f10724m;
        i9 = c9514f0.f40114r;
        C0900B c0900b2 = C0900B.f3255a;
        if (i9 == 0) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00ea  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00f9  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x015a  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0169  */
    @Override // p322k7.InterfaceC9519i
    /* renamed from: j */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo2j(Object obj, InterfaceC2717d interfaceC2717d) {
        C4591C c4591c;
        int i8;
        InterfaceC0011l interfaceC0011l;
        C9540w c9540w;
        int i9;
        C9483F c9483f;
        Object obj2;
        int i10;
        C1862i0 c1862i0;
        int i11 = 0;
        switch (this.f6685m) {
            case 0:
                InterfaceC0011l interfaceC0011l2 = (InterfaceC0011l) obj;
                boolean z8 = interfaceC0011l2 instanceof C0009j ? true : interfaceC0011l2 instanceof C0005f ? true : interfaceC0011l2 instanceof C0015p;
                C10844x c10844x = (C10844x) this.f6686n;
                if (z8) {
                    c10844x.m17454a(interfaceC0011l2);
                } else if (interfaceC0011l2 instanceof C0010k) {
                    c10844x.m17456c(((C0010k) interfaceC0011l2).f15a);
                } else if (interfaceC0011l2 instanceof C0006g) {
                    c10844x.m17456c(((C0006g) interfaceC0011l2).f8a);
                } else if (interfaceC0011l2 instanceof C0016q) {
                    c10844x.m17456c(((C0016q) interfaceC0011l2).f19a);
                } else if (interfaceC0011l2 instanceof C0014o) {
                    c10844x.m17456c(((C0014o) interfaceC0011l2).f17a);
                }
                Object[] objArr = c10844x.f46110a;
                int i12 = c10844x.f46111b;
                int i13 = 0;
                while (true) {
                    C1864j0 c1864j0 = (C1864j0) this.f6687o;
                    if (i11 >= i12) {
                        c1864j0.f6688a.m8390g(i13);
                        return C0900B.f3255a;
                    }
                    InterfaceC0011l interfaceC0011l3 = (InterfaceC0011l) objArr[i11];
                    if (interfaceC0011l3 instanceof C0009j) {
                        c1864j0.getClass();
                        i13 |= 2;
                    } else if (interfaceC0011l3 instanceof C0005f) {
                        c1864j0.getClass();
                        i13 |= 1;
                    } else if (interfaceC0011l3 instanceof C0015p) {
                        c1864j0.getClass();
                        i13 |= 4;
                    }
                    i11++;
                }
            case 1:
                long j8 = ((C10333c) obj).f44133a;
                C11363c c11363c = (C11363c) this.f6686n;
                boolean m16064l0 = AbstractC10102f.m16064l0(((C10333c) c11363c.m18567d()).f44133a);
                C0900B c0900b = C0900B.f3255a;
                if (m16064l0 && AbstractC10102f.m16064l0(j8) && C10333c.m16534g(((C10333c) c11363c.m18567d()).f44133a) != C10333c.m16534g(j8)) {
                    AbstractC7635F.m13243x((InterfaceC7631D) this.f6687o, null, null, new C3107D(c11363c, j8, null), 3);
                    return c0900b;
                }
                Object m18568e = c11363c.m18568e(interfaceC2717d, new C10333c(j8));
                return m18568e == EnumC2975a.f10724m ? m18568e : c0900b;
            case 2:
                EnumC2916l2 enumC2916l2 = (EnumC2916l2) obj;
                C3335V1 c3335v1 = C3335V1.f11987a;
                Context context = (Context) this.f6686n;
                AbstractC5444k.m9025e(context);
                C6336v c6336v = (C6336v) this.f6687o;
                C3254B m5907e = C3335V1.m5907e(context);
                long m5817k0 = AbstractC3265D2.m5817k0(enumC2916l2, m5907e);
                synchronized (c6336v) {
                    C3277G2 c3277g2 = C3335V1.f11989c;
                    c3277g2.getClass();
                    c3277g2.f11814a = m5817k0;
                    c3277g2.m5849f(c6336v, 0L);
                }
                C9528m0 c9528m0 = C3335V1.f11991e;
                Long valueOf = Long.valueOf(m5817k0);
                c9528m0.getClass();
                c9528m0.m15773k(null, valueOf);
                C3057n0 c3057n0 = C3057n0.f11008a;
                String str = enumC2916l2.f10521m;
                boolean z9 = m5907e.f11750a;
                boolean z10 = m5907e.f11751b;
                long j9 = m5907e.f11752c / 1048576;
                long j10 = m5907e.f11753d / 1048576;
                Long l8 = m5907e.f11754e;
                c3057n0.m5415e("MediaCache budget size=" + str + " bytes=" + m5817k0 + " tv=" + z9 + " lowRam=" + z10 + " freeMb=" + j9 + " cachedMb=" + j10 + " quotaMb=" + (l8 != null ? l8.longValue() / 1048576 : -1L));
                return C0900B.f3255a;
            case 3:
                InterfaceC0011l interfaceC0011l4 = (InterfaceC0011l) obj;
                boolean z11 = interfaceC0011l4 instanceof C0015p;
                C4008a c4008a = (C4008a) this.f6686n;
                if (z11) {
                    C0015p c0015p = (C0015p) interfaceC0011l4;
                    C4025r c4025r = c4008a.f14726t;
                    if (c4025r == null) {
                        c4025r = AbstractC4003A.m7186a(c4008a.f14725s);
                        c4008a.f14726t = c4025r;
                        AbstractC5444k.m9025e(c4025r);
                    }
                    C4027t m7199a = c4025r.m7199a(c4008a);
                    m7199a.m7201b(c0015p, c4008a.f14721o, c4008a.f14729w, c4008a.f14730x, ((C10548x) c4008a.f14723q.getValue()).f44723a, ((C4015h) c4008a.f14724r.getValue()).f14750d, c4008a.f14731y);
                    c4008a.f14727u.setValue(m7199a);
                } else if (interfaceC0011l4 instanceof C0016q) {
                    C0015p c0015p2 = ((C0016q) interfaceC0011l4).f19a;
                    C4027t c4027t = (C4027t) c4008a.f14727u.getValue();
                    if (c4027t != null) {
                        c4027t.m7203d();
                    }
                } else if (interfaceC0011l4 instanceof C0014o) {
                    C0015p c0015p3 = ((C0014o) interfaceC0011l4).f17a;
                    C4027t c4027t2 = (C4027t) c4008a.f14727u.getValue();
                    if (c4027t2 != null) {
                        c4027t2.m7203d();
                    }
                } else {
                    c4008a.f14720n.m771k(interfaceC0011l4, (InterfaceC7631D) this.f6687o);
                }
                return C0900B.f3255a;
            case 4:
                InterfaceC0011l interfaceC0011l5 = (InterfaceC0011l) obj;
                boolean z12 = interfaceC0011l5 instanceof C0015p;
                C5455v c5455v = (C5455v) this.f6686n;
                if (z12) {
                    c5455v.f22111m++;
                } else if (interfaceC0011l5 instanceof C0016q) {
                    c5455v.f22111m--;
                } else if (interfaceC0011l5 instanceof C0014o) {
                    c5455v.f22111m--;
                }
                boolean z13 = c5455v.f22111m > 0;
                C4257I3 c4257i3 = (C4257I3) this.f6687o;
                if (c4257i3.f16026B != z13) {
                    c4257i3.f16026B = z13;
                    AbstractC1382g.m3010k(c4257i3);
                }
                return C0900B.f3255a;
            case 5:
                if (interfaceC2717d instanceof C4591C) {
                    c4591c = (C4591C) interfaceC2717d;
                    int i14 = c4591c.f17820q;
                    if ((i14 & Integer.MIN_VALUE) != 0) {
                        c4591c.f17820q = i14 - Integer.MIN_VALUE;
                        Object obj3 = c4591c.f17819p;
                        EnumC2975a enumC2975a = EnumC2975a.f10724m;
                        i8 = c4591c.f17820q;
                        if (i8 != 0) {
                            AbstractC4759u.m7881Y(obj3);
                            InterfaceC0011l interfaceC0011l6 = (InterfaceC0011l) obj;
                            boolean z14 = interfaceC0011l6 instanceof C0015p;
                            C4593E c4593e = (C4593E) this.f6687o;
                            if (z14) {
                                c4593e.getClass();
                                C0015p c0015p4 = new C0015p(C10333c.m16536i(((C0015p) interfaceC0011l6).f18a, c4593e.f17825a));
                                c4593e.f17826b.put(interfaceC0011l6, c0015p4);
                                interfaceC0011l = c0015p4;
                            } else if (interfaceC0011l6 instanceof C0014o) {
                                C0014o c0014o = (C0014o) interfaceC0011l6;
                                C0015p c0015p5 = (C0015p) c4593e.f17826b.remove(c0014o.f17a);
                                interfaceC0011l = c0014o;
                                if (c0015p5 != null) {
                                    interfaceC0011l = new C0014o(c0015p5);
                                }
                            } else {
                                boolean z15 = interfaceC0011l6 instanceof C0016q;
                                interfaceC0011l = interfaceC0011l6;
                                if (z15) {
                                    C0016q c0016q = (C0016q) interfaceC0011l6;
                                    C0015p c0015p6 = (C0015p) c4593e.f17826b.remove(c0016q.f19a);
                                    interfaceC0011l = c0016q;
                                    if (c0015p6 != null) {
                                        interfaceC0011l = new C0016q(c0015p6);
                                    }
                                }
                            }
                            c4591c.f17820q = 1;
                            if (((InterfaceC9519i) this.f6686n).mo2j(interfaceC0011l, c4591c) == enumC2975a) {
                                return enumC2975a;
                            }
                        } else {
                            if (i8 != 1) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            AbstractC4759u.m7881Y(obj3);
                        }
                        return C0900B.f3255a;
                    }
                }
                c4591c = new C4591C(this, interfaceC2717d);
                Object obj32 = c4591c.f17819p;
                EnumC2975a enumC2975a2 = EnumC2975a.f10724m;
                i8 = c4591c.f17820q;
                if (i8 != 0) {
                }
                return C0900B.f3255a;
            case 6:
                int intValue = ((Number) obj).intValue();
                if (intValue >= 0 && intValue >= ((List) this.f6686n).size() - 5) {
                    float f8 = AbstractC4925I1.f19757a;
                    ((InterfaceC5040a) ((InterfaceC5122Z) this.f6687o).getValue()).mo15a();
                }
                return C0900B.f3255a;
            case 7:
                if (interfaceC2717d instanceof C9540w) {
                    c9540w = (C9540w) interfaceC2717d;
                    int i15 = c9540w.f40187r;
                    if ((i15 & Integer.MIN_VALUE) != 0) {
                        c9540w.f40187r = i15 - Integer.MIN_VALUE;
                        Object obj4 = c9540w.f40185p;
                        EnumC2975a enumC2975a3 = EnumC2975a.f10724m;
                        i9 = c9540w.f40187r;
                        C0900B c0900b2 = C0900B.f3255a;
                        if (i9 != 0) {
                            AbstractC4759u.m7881Y(obj4);
                            C5455v c5455v2 = (C5455v) this.f6686n;
                            int i16 = c5455v2.f22111m;
                            if (i16 >= 1) {
                                c9540w.f40187r = 1;
                                if (((InterfaceC9519i) this.f6687o).mo2j(obj, c9540w) == enumC2975a3) {
                                    return enumC2975a3;
                                }
                            } else {
                                c5455v2.f22111m = i16 + 1;
                            }
                        } else {
                            if (i9 != 1) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            AbstractC4759u.m7881Y(obj4);
                        }
                        return c0900b2;
                    }
                }
                c9540w = new C9540w(this, interfaceC2717d);
                Object obj42 = c9540w.f40185p;
                EnumC2975a enumC2975a32 = EnumC2975a.f10724m;
                i9 = c9540w.f40187r;
                C0900B c0900b22 = C0900B.f3255a;
                if (i9 != 0) {
                }
                return c0900b22;
            case 8:
                if (interfaceC2717d instanceof C9483F) {
                    c9483f = (C9483F) interfaceC2717d;
                    int i17 = c9483f.f40024r;
                    if ((i17 & Integer.MIN_VALUE) != 0) {
                        c9483f.f40024r = i17 - Integer.MIN_VALUE;
                        obj2 = c9483f.f40023q;
                        EnumC2975a enumC2975a4 = EnumC2975a.f10724m;
                        i10 = c9483f.f40024r;
                        if (i10 != 0) {
                            AbstractC4759u.m7881Y(obj2);
                            c9483f.f40022p = this;
                            c9483f.f40026t = obj;
                            c9483f.f40024r = 1;
                            obj2 = ((C9920k4) this.f6686n).mo3i(obj, c9483f);
                            if (obj2 == enumC2975a4) {
                                return enumC2975a4;
                            }
                            c1862i0 = this;
                        } else {
                            if (i10 != 1) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            obj = c9483f.f40026t;
                            c1862i0 = c9483f.f40022p;
                            AbstractC4759u.m7881Y(obj2);
                        }
                        if (((Boolean) obj2).booleanValue()) {
                            return C0900B.f3255a;
                        }
                        ((C5457x) c1862i0.f6687o).f22113m = obj;
                        throw new C10069a(c1862i0);
                    }
                }
                c9483f = new C9483F(this, interfaceC2717d);
                obj2 = c9483f.f40023q;
                EnumC2975a enumC2975a42 = EnumC2975a.f10724m;
                i10 = c9483f.f40024r;
                if (i10 != 0) {
                }
                if (((Boolean) obj2).booleanValue()) {
                }
            case 9:
                return m3924a(((Number) obj).intValue(), interfaceC2717d);
            default:
                for (C0799B c0799b : (List) obj) {
                    C9132P2 m15345m = ((C9193W1) this.f6686n).m15345m(c0799b.f2861a);
                    if (m15345m != null) {
                        int i18 = (int) c0799b.f2864d;
                        if (i18 < 1) {
                            i18 = 1;
                        }
                        float m1834c = c0799b.m1834c();
                        C9071I4 c9071i4 = (C9071I4) this.f6687o;
                        C9295g7 c9295g7 = (C9295g7) c9071i4.f37998f.get(new Integer(m15345m.f38350a));
                        if (c9295g7 == null || c9295g7.f39192a != i18 || Math.abs(c9295g7.f39193b - m1834c) >= 0.03f) {
                            c9071i4.m15212k(m15345m, i18, m1834c, false);
                        }
                    }
                }
                return C0900B.f3255a;
        }
    }
}
