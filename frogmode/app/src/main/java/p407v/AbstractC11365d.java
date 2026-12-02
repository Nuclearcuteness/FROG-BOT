package p407v;

import com.google.android.gms.internal.cast.AbstractC6577C;
import java.util.concurrent.CancellationException;
import p004A3.C0113E;
import p041E6.C0900B;
import p070I0.C1546H0;
import p093K6.InterfaceC2723j;
import p102L6.EnumC2975a;
import p111M6.AbstractC3097c;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5042c;
import p186V6.InterfaceC5044e;
import p188W.AbstractC5157r;
import p188W.C5112U;
import p188W.C5145l;
import p188W.C5155q;
import p195W6.AbstractC5444k;
import p195W6.C5457x;
import p277g0.C7360m;
import p295i0.C7723b;
import p295i0.InterfaceC7740s;

/* renamed from: v.d */
/* loaded from: classes.dex */
public abstract class AbstractC11365d {

    /* renamed from: a */
    public static final C11385n f48229a = new C11385n(Float.POSITIVE_INFINITY);

    /* renamed from: b */
    public static final C11387o f48230b = new C11387o(Float.POSITIVE_INFINITY, Float.POSITIVE_INFINITY);

    /* renamed from: c */
    public static final C11389p f48231c = new C11389p(Float.POSITIVE_INFINITY, Float.POSITIVE_INFINITY, Float.POSITIVE_INFINITY);

    /* renamed from: d */
    public static final C11391q f48232d = new C11391q(Float.POSITIVE_INFINITY, Float.POSITIVE_INFINITY, Float.POSITIVE_INFINITY, Float.POSITIVE_INFINITY);

    /* renamed from: e */
    public static final C11385n f48233e = new C11385n(Float.NEGATIVE_INFINITY);

    /* renamed from: f */
    public static final C11387o f48234f = new C11387o(Float.NEGATIVE_INFINITY, Float.NEGATIVE_INFINITY);

    /* renamed from: g */
    public static final C11389p f48235g = new C11389p(Float.NEGATIVE_INFINITY, Float.NEGATIVE_INFINITY, Float.NEGATIVE_INFINITY);

    /* renamed from: h */
    public static final C11391q f48236h = new C11391q(Float.NEGATIVE_INFINITY, Float.NEGATIVE_INFINITY, Float.NEGATIVE_INFINITY, Float.NEGATIVE_INFINITY);

    /* renamed from: a */
    public static C11363c m18570a(float f8) {
        return new C11363c(Float.valueOf(f8), AbstractC11330D0.f48070a, Float.valueOf(0.01f), 8);
    }

    /* renamed from: b */
    public static C11383m m18571b(float f8, float f9, int i8) {
        if ((i8 & 2) != 0) {
            f9 = 0.0f;
        }
        return new C11383m(AbstractC11330D0.f48070a, Float.valueOf(f8), new C11385n(f9), Long.MIN_VALUE, Long.MIN_VALUE, false);
    }

    /* renamed from: c */
    public static final Object m18572c(float f8, float f9, float f10, InterfaceC11381l interfaceC11381l, InterfaceC5044e interfaceC5044e, AbstractC3103i abstractC3103i) {
        C11328C0 c11328c0 = AbstractC11330D0.f48070a;
        Float f11 = new Float(f8);
        Float f12 = new Float(f9);
        C11385n c11385n = new C11385n(new Float(f10).floatValue());
        Object m18573d = m18573d(new C11383m(c11328c0, f11, c11385n, 56), new C11384m0(interfaceC11381l, c11328c0, f11, f12, c11385n), Long.MIN_VALUE, new C7360m(interfaceC5044e), abstractC3103i);
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        C0900B c0900b = C0900B.f3255a;
        if (m18573d != enumC2975a) {
            m18573d = c0900b;
        }
        return m18573d == enumC2975a ? m18573d : c0900b;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0125 A[Catch: CancellationException -> 0x003b, TRY_LEAVE, TryCatch #3 {CancellationException -> 0x003b, blocks: (B:13:0x0036, B:15:0x0110, B:17:0x0125, B:22:0x0149, B:24:0x0159, B:26:0x0163, B:34:0x0170, B:35:0x0175, B:37:0x0176), top: B:12:0x0036 }] */
    /* JADX WARN: Removed duplicated region for block: B:44:0x01a0  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x01ad  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0191 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:58:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x002a  */
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object m18573d(C11383m c11383m, InterfaceC11373h interfaceC11373h, long j8, InterfaceC5042c interfaceC5042c, AbstractC3097c abstractC3097c) {
        C11374h0 c11374h0;
        EnumC2975a enumC2975a;
        int i8;
        C5457x c5457x;
        C11383m c11383m2;
        C5457x c5457x2;
        C11383m c11383m3;
        C11378j0 c11378j0;
        Object mo3548O;
        InterfaceC5042c interfaceC5042c2;
        C11379k c11379k;
        C11379k c11379k2;
        Object obj;
        Object mo3548O2;
        InterfaceC11373h interfaceC11373h2 = interfaceC11373h;
        if (abstractC3097c instanceof C11374h0) {
            c11374h0 = (C11374h0) abstractC3097c;
            int i9 = c11374h0.f48270u;
            if ((i9 & Integer.MIN_VALUE) != 0) {
                c11374h0.f48270u = i9 - Integer.MIN_VALUE;
                C11374h0 c11374h02 = c11374h0;
                Object obj2 = c11374h02.f48269t;
                enumC2975a = EnumC2975a.f10724m;
                i8 = c11374h02.f48270u;
                C1546H0 c1546h0 = C1546H0.f5432m;
                if (i8 == 0) {
                    if (i8 == 1) {
                        c5457x = c11374h02.f48268s;
                        interfaceC5042c2 = c11374h02.f48267r;
                        interfaceC11373h2 = c11374h02.f48266q;
                        c11383m3 = c11374h02.f48265p;
                    } else {
                        if (i8 != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        c5457x = c11374h02.f48268s;
                        interfaceC5042c2 = c11374h02.f48267r;
                        interfaceC11373h2 = c11374h02.f48266q;
                        c11383m3 = c11374h02.f48265p;
                    }
                    try {
                        AbstractC4759u.m7881Y(obj2);
                    } catch (CancellationException e3) {
                        e = e3;
                        c11379k = (C11379k) c5457x.f22113m;
                        if (c11379k != null) {
                        }
                        c11379k2 = (C11379k) c5457x.f22113m;
                        if (c11379k2 != null) {
                        }
                        throw e;
                    }
                } else {
                    AbstractC4759u.m7881Y(obj2);
                    Object mo18594c = interfaceC11373h2.mo18594c(0L);
                    AbstractC11393r mo18598g = interfaceC11373h2.mo18598g(0L);
                    c5457x = new C5457x();
                    InterfaceC2723j interfaceC2723j = c11374h02.f11112n;
                    if (j8 == Long.MIN_VALUE) {
                        try {
                            AbstractC5444k.m9025e(interfaceC2723j);
                            try {
                                c11383m2 = c11383m;
                            } catch (CancellationException e8) {
                                e = e8;
                                c11383m2 = c11383m;
                            }
                            try {
                                c11378j0 = new C11378j0(c5457x, mo18594c, interfaceC11373h2, mo18598g, c11383m2, m18583n(interfaceC2723j), interfaceC5042c);
                                c5457x2 = c5457x;
                            } catch (CancellationException e9) {
                                e = e9;
                                c11383m3 = c11383m2;
                                c11379k = (C11379k) c5457x.f22113m;
                                if (c11379k != null) {
                                    c11379k.f48291i.setValue(Boolean.FALSE);
                                }
                                c11379k2 = (C11379k) c5457x.f22113m;
                                if (c11379k2 != null && c11379k2.f48289g == c11383m3.f48301p) {
                                    c11383m3.f48303r = false;
                                }
                                throw e;
                            }
                            try {
                                c11374h02.f48265p = c11383m2;
                                c11374h02.f48266q = interfaceC11373h2;
                                c11374h02.f48267r = interfaceC5042c;
                                c11374h02.f48268s = c5457x2;
                                c11374h02.f48270u = 1;
                                if (!interfaceC11373h2.mo18593b()) {
                                    mo3548O = AbstractC5157r.m8557L(c11374h02.mo620h()).mo3548O(new C7360m(c11378j0, 2), c11374h02);
                                } else {
                                    if (c11374h02.mo620h().mo3363z(c1546h0) != null) {
                                        throw new ClassCastException();
                                    }
                                    mo3548O = AbstractC5157r.m8557L(c11374h02.mo620h()).mo3548O(c11378j0, c11374h02);
                                }
                                if (mo3548O != enumC2975a) {
                                    c11383m3 = c11383m2;
                                    interfaceC5042c2 = interfaceC5042c;
                                }
                                return enumC2975a;
                            } catch (CancellationException e10) {
                                e = e10;
                                c11383m3 = c11383m2;
                                c5457x = c5457x2;
                                c11379k = (C11379k) c5457x.f22113m;
                                if (c11379k != null) {
                                }
                                c11379k2 = (C11379k) c5457x.f22113m;
                                if (c11379k2 != null) {
                                }
                                throw e;
                            }
                        } catch (CancellationException e11) {
                            e = e11;
                            c11383m2 = c11383m;
                            c5457x2 = c5457x;
                        }
                    } else {
                        c5457x2 = c5457x;
                        try {
                            C11379k c11379k3 = new C11379k(mo18594c, interfaceC11373h2.mo18596e(), mo18598g, j8, interfaceC11373h2.mo18597f(), j8, new C11376i0(1, c11383m));
                            AbstractC5444k.m9025e(interfaceC2723j);
                            m18582m(c11379k3, j8, m18583n(interfaceC2723j), interfaceC11373h2, c11383m, interfaceC5042c);
                            c5457x2.f22113m = c11379k3;
                            c11383m3 = c11383m;
                            interfaceC11373h2 = interfaceC11373h;
                            interfaceC5042c2 = interfaceC5042c;
                        } catch (CancellationException e12) {
                            e = e12;
                            c11383m3 = c11383m;
                            c5457x = c5457x2;
                            c11379k = (C11379k) c5457x.f22113m;
                            if (c11379k != null) {
                            }
                            c11379k2 = (C11379k) c5457x.f22113m;
                            if (c11379k2 != null) {
                            }
                            throw e;
                        }
                    }
                    c5457x = c5457x2;
                }
                do {
                    obj = c5457x.f22113m;
                    AbstractC5444k.m9025e(obj);
                    if (((Boolean) ((C11379k) obj).f48291i.getValue()).booleanValue()) {
                        return C0900B.f3255a;
                    }
                    InterfaceC2723j interfaceC2723j2 = c11374h02.f11112n;
                    AbstractC5444k.m9025e(interfaceC2723j2);
                    C5457x c5457x3 = c5457x;
                    InterfaceC5042c interfaceC5042c3 = interfaceC5042c2;
                    InterfaceC11373h interfaceC11373h3 = interfaceC11373h2;
                    C11383m c11383m4 = c11383m3;
                    try {
                        C11380k0 c11380k0 = new C11380k0(c5457x3, m18583n(interfaceC2723j2), interfaceC11373h3, c11383m4, interfaceC5042c3);
                        c5457x = c5457x3;
                        interfaceC11373h2 = interfaceC11373h3;
                        c11383m3 = c11383m4;
                        interfaceC5042c2 = interfaceC5042c3;
                        c11374h02.f48265p = c11383m3;
                        c11374h02.f48266q = interfaceC11373h2;
                        c11374h02.f48267r = interfaceC5042c2;
                        c11374h02.f48268s = c5457x;
                        c11374h02.f48270u = 2;
                        if (!interfaceC11373h2.mo18593b()) {
                            mo3548O2 = AbstractC5157r.m8557L(c11374h02.mo620h()).mo3548O(new C7360m(c11380k0, 2), c11374h02);
                        } else {
                            if (c11374h02.mo620h().mo3363z(c1546h0) != null) {
                                throw new ClassCastException();
                            }
                            mo3548O2 = AbstractC5157r.m8557L(c11374h02.mo620h()).mo3548O(c11380k0, c11374h02);
                        }
                    } catch (CancellationException e13) {
                        e = e13;
                        c5457x = c5457x3;
                        c11383m3 = c11383m4;
                        c11379k = (C11379k) c5457x.f22113m;
                        if (c11379k != null) {
                        }
                        c11379k2 = (C11379k) c5457x.f22113m;
                        if (c11379k2 != null) {
                            c11383m3.f48303r = false;
                        }
                        throw e;
                    }
                } while (mo3548O2 != enumC2975a);
                return enumC2975a;
            }
        }
        c11374h0 = new C11374h0(abstractC3097c);
        C11374h0 c11374h022 = c11374h0;
        Object obj22 = c11374h022.f48269t;
        enumC2975a = EnumC2975a.f10724m;
        i8 = c11374h022.f48270u;
        C1546H0 c1546h02 = C1546H0.f5432m;
        if (i8 == 0) {
        }
        do {
            obj = c5457x.f22113m;
            AbstractC5444k.m9025e(obj);
            if (((Boolean) ((C11379k) obj).f48291i.getValue()).booleanValue()) {
            }
        } while (mo3548O2 != enumC2975a);
        return enumC2975a;
    }

    /* renamed from: e */
    public static /* synthetic */ Object m18574e(float f8, float f9, InterfaceC11381l interfaceC11381l, InterfaceC5044e interfaceC5044e, AbstractC3103i abstractC3103i, int i8) {
        if ((i8 & 8) != 0) {
            interfaceC11381l = m18586q(0.0f, 0.0f, 7, null);
        }
        return m18572c(f8, f9, 0.0f, interfaceC11381l, interfaceC5044e, abstractC3103i);
    }

    /* renamed from: f */
    public static final Object m18575f(C11383m c11383m, C11405x c11405x, boolean z8, InterfaceC5042c interfaceC5042c, AbstractC3097c abstractC3097c) {
        Object m18573d = m18573d(c11383m, new C11403w(c11405x, c11383m.f48298m, c11383m.f48299n.getValue(), c11383m.f48300o), z8 ? c11383m.f48301p : Long.MIN_VALUE, interfaceC5042c, abstractC3097c);
        return m18573d == EnumC2975a.f10724m ? m18573d : C0900B.f3255a;
    }

    /* renamed from: g */
    public static final C11335G m18576g(C11341J c11341j, float f8, float f9, C11333F c11333f, String str, C5155q c5155q, int i8, int i9) {
        if ((i9 & 8) != 0) {
            str = "FloatAnimation";
        }
        return m18579j(c11341j, Float.valueOf(f8), Float.valueOf(f9), AbstractC11330D0.f48070a, c11333f, str, c5155q, (i8 & 1022) | 32768 | ((i8 << 3) & 458752), 0);
    }

    /* renamed from: h */
    public static final Object m18577h(C11383m c11383m, Float f8, InterfaceC11381l interfaceC11381l, boolean z8, InterfaceC5042c interfaceC5042c, AbstractC3097c abstractC3097c) {
        Object m18573d = m18573d(c11383m, new C11384m0(interfaceC11381l, c11383m.f48298m, c11383m.f48299n.getValue(), f8, c11383m.f48300o), z8 ? c11383m.f48301p : Long.MIN_VALUE, interfaceC5042c, abstractC3097c);
        return m18573d == EnumC2975a.f10724m ? m18573d : C0900B.f3255a;
    }

    /* renamed from: i */
    public static /* synthetic */ Object m18578i(C11383m c11383m, Float f8, C11368e0 c11368e0, boolean z8, InterfaceC5042c interfaceC5042c, AbstractC3103i abstractC3103i, int i8) {
        if ((i8 & 2) != 0) {
            c11368e0 = m18586q(0.0f, 0.0f, 7, null);
        }
        C11368e0 c11368e02 = c11368e0;
        if ((i8 & 8) != 0) {
            interfaceC5042c = C11382l0.f48297n;
        }
        return m18577h(c11383m, f8, c11368e02, z8, interfaceC5042c, abstractC3103i);
    }

    /* renamed from: j */
    public static final C11335G m18579j(C11341J c11341j, Number number, Number number2, C11328C0 c11328c0, C11333F c11333f, String str, C5155q c5155q, int i8, int i9) {
        C11341J c11341j2;
        Number number3;
        Number number4;
        C11333F c11333f2;
        Object m8497O = c5155q.m8497O();
        C5112U c5112u = C5145l.f20694a;
        if (m8497O == c5112u) {
            c11341j2 = c11341j;
            number3 = number;
            number4 = number2;
            c11333f2 = c11333f;
            C11335G c11335g = new C11335G(c11341j2, number3, number4, c11328c0, c11333f2);
            c5155q.m8525i0(c11335g);
            m8497O = c11335g;
        } else {
            c11341j2 = c11341j;
            number3 = number;
            number4 = number2;
            c11333f2 = c11333f;
        }
        C11335G c11335g2 = (C11335G) m8497O;
        boolean z8 = true;
        boolean z9 = (((i8 & 896) ^ 384) > 256 && c5155q.m8524i(number4)) || (i8 & 384) == 256;
        if ((((57344 & i8) ^ 24576) <= 16384 || !c5155q.m8524i(c11333f2)) && (i8 & 24576) != 16384) {
            z8 = false;
        }
        boolean z10 = z9 | z8;
        Object m8497O2 = c5155q.m8497O();
        if (z10 || m8497O2 == c5112u) {
            m8497O2 = new C11343K(number3, c11335g2, number4, c11333f2);
            c5155q.m8525i0(m8497O2);
        }
        AbstractC5157r.m8591k((InterfaceC5040a) m8497O2, c5155q);
        boolean m8524i = c5155q.m8524i(c11341j2);
        Object m8497O3 = c5155q.m8497O();
        if (m8524i || m8497O3 == c5112u) {
            m8497O3 = new C0113E(c11341j2, 22, c11335g2);
            c5155q.m8525i0(m8497O3);
        }
        AbstractC5157r.m8576c(c11335g2, (InterfaceC5042c) m8497O3, c5155q);
        return c11335g2;
    }

    /* renamed from: k */
    public static final AbstractC11393r m18580k(AbstractC11393r abstractC11393r) {
        AbstractC11393r mo18610c = abstractC11393r.mo18610c();
        int mo18609b = mo18610c.mo18609b();
        for (int i8 = 0; i8 < mo18609b; i8++) {
            mo18610c.mo18612e(i8, abstractC11393r.mo18608a(i8));
        }
        return mo18610c;
    }

    /* renamed from: l */
    public static C11383m m18581l(C11383m c11383m, float f8, float f9, int i8) {
        if ((i8 & 1) != 0) {
            f8 = ((Number) c11383m.f48299n.getValue()).floatValue();
        }
        if ((i8 & 2) != 0) {
            f9 = ((C11385n) c11383m.f48300o).f48313a;
        }
        return new C11383m(c11383m.f48298m, Float.valueOf(f8), new C11385n(f9), c11383m.f48301p, c11383m.f48302q, c11383m.f48303r);
    }

    /* renamed from: m */
    public static final void m18582m(C11379k c11379k, long j8, float f8, InterfaceC11373h interfaceC11373h, C11383m c11383m, InterfaceC5042c interfaceC5042c) {
        long mo18595d = f8 == 0.0f ? interfaceC11373h.mo18595d() : (long) ((j8 - c11379k.f48285c) / f8);
        c11379k.f48289g = j8;
        c11379k.f48287e.setValue(interfaceC11373h.mo18594c(mo18595d));
        c11379k.f48288f = interfaceC11373h.mo18598g(mo18595d);
        if (interfaceC11373h.mo18599h(mo18595d)) {
            c11379k.f48290h = c11379k.f48289g;
            c11379k.f48291i.setValue(Boolean.FALSE);
        }
        m18588s(c11379k, c11383m);
        interfaceC5042c.mo350c(c11379k);
    }

    /* renamed from: n */
    public static final float m18583n(InterfaceC2723j interfaceC2723j) {
        InterfaceC7740s interfaceC7740s = (InterfaceC7740s) interfaceC2723j.mo3363z(C7723b.f31598B);
        float mo3360H = interfaceC7740s != null ? interfaceC7740s.mo3360H() : 1.0f;
        if (mo3360H >= 0.0f) {
            return mo3360H;
        }
        AbstractC6577C.m11702O("negative scale factor");
        throw null;
    }

    /* renamed from: o */
    public static C11333F m18584o(InterfaceC11407y interfaceC11407y, int i8, int i9) {
        if ((i9 & 2) != 0) {
            i8 = 1;
        }
        return new C11333F(interfaceC11407y, i8, 0);
    }

    /* renamed from: p */
    public static final C11341J m18585p(String str, C5155q c5155q, int i8) {
        Object m8497O = c5155q.m8497O();
        if (m8497O == C5145l.f20694a) {
            m8497O = new C11341J();
            c5155q.m8525i0(m8497O);
        }
        C11341J c11341j = (C11341J) m8497O;
        c11341j.m18548a(0, c5155q);
        return c11341j;
    }

    /* renamed from: q */
    public static C11368e0 m18586q(float f8, float f9, int i8, Object obj) {
        if ((i8 & 1) != 0) {
            f8 = 1.0f;
        }
        if ((i8 & 2) != 0) {
            f9 = 1500.0f;
        }
        if ((i8 & 4) != 0) {
            obj = null;
        }
        return new C11368e0(f8, f9, obj);
    }

    /* renamed from: r */
    public static C11326B0 m18587r(int i8, int i9, InterfaceC11409z interfaceC11409z, int i10) {
        if ((i10 & 1) != 0) {
            i8 = 300;
        }
        if ((i10 & 2) != 0) {
            i9 = 0;
        }
        if ((i10 & 4) != 0) {
            interfaceC11409z = AbstractC11323A.f48058a;
        }
        return new C11326B0(i8, i9, interfaceC11409z);
    }

    /* renamed from: s */
    public static final void m18588s(C11379k c11379k, C11383m c11383m) {
        c11383m.f48299n.setValue(c11379k.f48287e.getValue());
        AbstractC11393r abstractC11393r = c11383m.f48300o;
        AbstractC11393r abstractC11393r2 = c11379k.f48288f;
        int mo18609b = abstractC11393r.mo18609b();
        for (int i8 = 0; i8 < mo18609b; i8++) {
            abstractC11393r.mo18612e(i8, abstractC11393r2.mo18608a(i8));
        }
        c11383m.f48302q = c11379k.f48290h;
        c11383m.f48301p = c11379k.f48289g;
        c11383m.f48303r = ((Boolean) c11379k.f48291i.getValue()).booleanValue();
    }
}
