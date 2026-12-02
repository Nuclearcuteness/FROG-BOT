package p154S;

import p000A.C0015p;
import p000A.InterfaceC0012m;
import p009B0.C0307x;
import p041E6.C0900B;
import p062H0.AbstractC1382g;
import p062H0.C1353I;
import p129P.AbstractC3489c;
import p162T.C4430u0;
import p162T.C4435v0;
import p195W6.AbstractC5444k;
import p247c4.C6491A;
import p293h7.AbstractC7635F;
import p333m0.AbstractC10102f;
import p349o.AbstractC10303E;
import p350o0.C10333c;
import p350o0.C10336f;
import p359p0.C10548x;
import p377r0.C10740b;
import p384s.C10846z;
import p407v.C11363c;

/* renamed from: S.d */
/* loaded from: classes3.dex */
public final class C4011d extends AbstractC4030w {

    /* renamed from: J */
    public final C10846z f14738J;

    public C4011d(InterfaceC0012m interfaceC0012m, boolean z8, float f8, C4430u0 c4430u0, C4435v0 c4435v0) {
        super(interfaceC0012m, z8, f8, c4430u0, c4435v0);
        this.f14738J = new C10846z();
    }

    @Override // p154S.AbstractC4030w
    /* renamed from: B0 */
    public final void mo7191B0(C0015p c0015p) {
        C4023p c4023p = (C4023p) this.f14738J.m17466e(c0015p);
        if (c4023p != null) {
            c4023p.f14777k.setValue(Boolean.TRUE);
            c4023p.f14775i.m13344c0(C0900B.f3255a);
        }
    }

    @Override // p295i0.AbstractC7737p
    /* renamed from: r0 */
    public final void mo21r0() {
        this.f14738J.m17462a();
    }

    @Override // p154S.AbstractC4030w
    /* renamed from: y0 */
    public final void mo7192y0(C0015p c0015p, long j8, float f8) {
        C10846z c10846z = this.f14738J;
        Object[] objArr = c10846z.f46119b;
        Object[] objArr2 = c10846z.f46120c;
        long[] jArr = c10846z.f46118a;
        int length = jArr.length - 2;
        if (length >= 0) {
            int i8 = 0;
            while (true) {
                long j9 = jArr[i8];
                if ((((~j9) << 7) & j9 & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i9 = 8 - ((~(i8 - length)) >>> 31);
                    for (int i10 = 0; i10 < i9; i10++) {
                        if ((255 & j9) < 128) {
                            int i11 = (i8 << 3) + i10;
                            Object obj = objArr[i11];
                            C4023p c4023p = (C4023p) objArr2[i11];
                            c4023p.f14777k.setValue(Boolean.TRUE);
                            c4023p.f14775i.m13344c0(C0900B.f3255a);
                        }
                        j9 >>= 8;
                    }
                    if (i9 != 8) {
                        break;
                    }
                }
                if (i8 == length) {
                    break;
                } else {
                    i8++;
                }
            }
        }
        boolean z8 = this.f14795A;
        C4023p c4023p2 = new C4023p(z8 ? new C10333c(c0015p.f18a) : null, f8, z8);
        c10846z.m17470i(c0015p, c4023p2);
        AbstractC7635F.m13243x(m13357m0(), null, null, new C4010c(c4023p2, this, c0015p, null), 3);
        AbstractC1382g.m3009j(this);
    }

    @Override // p154S.AbstractC4030w
    /* renamed from: z0 */
    public final void mo7193z0(C1353I c1353i) {
        long[] jArr;
        Object[] objArr;
        long[] jArr2;
        Object[] objArr2;
        char c6;
        C4011d c4011d = this;
        c4011d.f14798D.mo15a();
        float f8 = 0.1f;
        if (0.1f == 0.0f) {
            return;
        }
        C10846z c10846z = c4011d.f14738J;
        Object[] objArr3 = c10846z.f46119b;
        Object[] objArr4 = c10846z.f46120c;
        long[] jArr3 = c10846z.f46118a;
        int length = jArr3.length - 2;
        if (length < 0) {
            return;
        }
        int i8 = 0;
        while (true) {
            long j8 = jArr3[i8];
            if ((((~j8) << 7) & j8 & (-9187201950435737472L)) != -9187201950435737472L) {
                int i9 = 8 - ((~(i8 - length)) >>> 31);
                int i10 = 0;
                while (i10 < i9) {
                    if ((255 & j8) < 128) {
                        int i11 = (i8 << 3) + i10;
                        Object obj = objArr3[i11];
                        C4023p c4023p = (C4023p) objArr4[i11];
                        long m17061c = C10548x.m17061c(f8, c4011d.f14797C.m7511a());
                        if (c4023p.f14770d == null) {
                            long mo2902c = c1353i.mo2902c();
                            float f9 = AbstractC4024q.f14778a;
                            c4023p.f14770d = Float.valueOf(Math.max(C10336f.m16555e(mo2902c), C10336f.m16552b(mo2902c)) * 0.3f);
                        }
                        C10333c c10333c = c4023p.f14767a;
                        c6 = '\b';
                        C10740b c10740b = c1353i.f4678m;
                        if (c10333c == null) {
                            jArr2 = jArr3;
                            c4023p.f14767a = new C10333c(c10740b.mo2898R());
                        } else {
                            jArr2 = jArr3;
                        }
                        if (c4023p.f14771e == null) {
                            c4023p.f14771e = new C10333c(AbstractC10102f.m16042I(C10336f.m16555e(c1353i.mo2902c()) / 2.0f, C10336f.m16552b(c1353i.mo2902c()) / 2.0f));
                        }
                        float floatValue = (!((Boolean) c4023p.f14777k.getValue()).booleanValue() || ((Boolean) c4023p.f14776j.getValue()).booleanValue()) ? ((Number) c4023p.f14772f.m18567d()).floatValue() : 1.0f;
                        Float f10 = c4023p.f14770d;
                        AbstractC5444k.m9025e(f10);
                        float f11 = floatValue;
                        float m6458f0 = AbstractC3489c.m6458f0(f10.floatValue(), c4023p.f14768b, ((Number) c4023p.f14773g.m18567d()).floatValue());
                        C10333c c10333c2 = c4023p.f14767a;
                        AbstractC5444k.m9025e(c10333c2);
                        float m16533f = C10333c.m16533f(c10333c2.f44133a);
                        C10333c c10333c3 = c4023p.f14771e;
                        AbstractC5444k.m9025e(c10333c3);
                        float m16533f2 = C10333c.m16533f(c10333c3.f44133a);
                        C11363c c11363c = c4023p.f14774h;
                        float m6458f02 = AbstractC3489c.m6458f0(m16533f, m16533f2, ((Number) c11363c.m18567d()).floatValue());
                        C10333c c10333c4 = c4023p.f14767a;
                        AbstractC5444k.m9025e(c10333c4);
                        float m16534g = C10333c.m16534g(c10333c4.f44133a);
                        C10333c c10333c5 = c4023p.f14771e;
                        AbstractC5444k.m9025e(c10333c5);
                        objArr2 = objArr3;
                        long m16042I = AbstractC10102f.m16042I(m6458f02, AbstractC3489c.m6458f0(m16534g, C10333c.m16534g(c10333c5.f44133a), ((Number) c11363c.m18567d()).floatValue()));
                        long m17061c2 = C10548x.m17061c(C10548x.m17063e(m17061c) * f11, m17061c);
                        if (c4023p.f14769c) {
                            float m16555e = C10336f.m16555e(c1353i.mo2902c());
                            float m16552b = C10336f.m16552b(c1353i.mo2902c());
                            C6491A c6491a = c10740b.f45701n;
                            long m11270B = c6491a.m11270B();
                            c6491a.m11306w().mo17011m();
                            try {
                                ((C0307x) c6491a.f26214n).m739r(0.0f, 0.0f, m16555e, m16552b, 1);
                                AbstractC10303E.m16451e(c1353i, m17061c2, m6458f0, m16042I, null, 120);
                            } finally {
                                AbstractC10303E.m16438B(c6491a, m11270B);
                            }
                        } else {
                            AbstractC10303E.m16451e(c1353i, m17061c2, m6458f0, m16042I, null, 120);
                        }
                    } else {
                        jArr2 = jArr3;
                        objArr2 = objArr3;
                        c6 = '\b';
                    }
                    j8 >>= c6;
                    i10++;
                    c4011d = this;
                    jArr3 = jArr2;
                    objArr3 = objArr2;
                    f8 = 0.1f;
                }
                jArr = jArr3;
                objArr = objArr3;
                if (i9 != 8) {
                    return;
                }
            } else {
                jArr = jArr3;
                objArr = objArr3;
            }
            if (i8 == length) {
                return;
            }
            i8++;
            c4011d = this;
            jArr3 = jArr;
            objArr3 = objArr;
            f8 = 0.1f;
        }
    }
}
