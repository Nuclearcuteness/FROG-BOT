package p154S;

import p000A.C0014o;
import p000A.C0015p;
import p000A.C0016q;
import p000A.InterfaceC0012m;
import p000A.InterfaceC0017r;
import p009B0.C0309z;
import p044F0.InterfaceC1041r;
import p050F6.AbstractC1145n;
import p062H0.AbstractC1382g;
import p062H0.C1353I;
import p062H0.InterfaceC1394m;
import p062H0.InterfaceC1400p;
import p062H0.InterfaceC1416x;
import p129P.AbstractC3487a;
import p162T.C4430u0;
import p162T.C4435v0;
import p244c1.InterfaceC6447b;
import p293h7.AbstractC7635F;
import p295i0.AbstractC7737p;
import p384s.C10844x;

/* renamed from: S.w */
/* loaded from: classes.dex */
public abstract class AbstractC4030w extends AbstractC7737p implements InterfaceC1394m, InterfaceC1400p, InterfaceC1416x {

    /* renamed from: A */
    public final boolean f14795A;

    /* renamed from: B */
    public final float f14796B;

    /* renamed from: C */
    public final C4430u0 f14797C;

    /* renamed from: D */
    public final C4435v0 f14798D;

    /* renamed from: E */
    public C0309z f14799E;

    /* renamed from: F */
    public float f14800F;

    /* renamed from: H */
    public boolean f14802H;

    /* renamed from: z */
    public final InterfaceC0012m f14804z;

    /* renamed from: G */
    public long f14801G = 0;

    /* renamed from: I */
    public final C10844x f14803I = new C10844x();

    public AbstractC4030w(InterfaceC0012m interfaceC0012m, boolean z8, float f8, C4430u0 c4430u0, C4435v0 c4435v0) {
        this.f14804z = interfaceC0012m;
        this.f14795A = z8;
        this.f14796B = f8;
        this.f14797C = c4430u0;
        this.f14798D = c4435v0;
    }

    /* renamed from: A0 */
    public final void m7205A0(InterfaceC0017r interfaceC0017r) {
        if (interfaceC0017r instanceof C0015p) {
            mo7192y0((C0015p) interfaceC0017r, this.f14801G, this.f14800F);
        } else if (interfaceC0017r instanceof C0016q) {
            mo7191B0(((C0016q) interfaceC0017r).f19a);
        } else if (interfaceC0017r instanceof C0014o) {
            mo7191B0(((C0014o) interfaceC0017r).m9a());
        }
    }

    /* renamed from: B0 */
    public abstract void mo7191B0(C0015p c0015p);

    @Override // p062H0.InterfaceC1400p
    /* renamed from: d */
    public final void mo877d(C1353I c1353i) {
        c1353i.m2900a();
        C0309z c0309z = this.f14799E;
        if (c0309z != null) {
            c0309z.m770j(c1353i, this.f14800F, this.f14797C.m7511a());
        }
        mo7193z0(c1353i);
    }

    @Override // p062H0.InterfaceC1400p
    /* renamed from: e0 */
    public final /* synthetic */ void mo878e0() {
    }

    @Override // p295i0.AbstractC7737p
    /* renamed from: n0 */
    public final boolean mo881n0() {
        return false;
    }

    @Override // p295i0.AbstractC7737p
    /* renamed from: q0 */
    public final void mo20q0() {
        AbstractC7635F.m13243x(m13357m0(), null, null, new C4029v(this, null), 3);
    }

    @Override // p062H0.InterfaceC1416x
    /* renamed from: r */
    public final /* synthetic */ void mo882r(InterfaceC1041r interfaceC1041r) {
    }

    @Override // p062H0.InterfaceC1416x
    /* renamed from: s */
    public final void mo883s(long j8) {
        this.f14802H = true;
        InterfaceC6447b interfaceC6447b = AbstractC1382g.m3016q(this).f4646E;
        this.f14801G = AbstractC3487a.m6335h0(j8);
        float f8 = this.f14796B;
        this.f14800F = Float.isNaN(f8) ? AbstractC4024q.m7198a(interfaceC6447b, this.f14795A, this.f14801G) : interfaceC6447b.mo627y(f8);
        C10844x c10844x = this.f14803I;
        Object[] objArr = c10844x.f46110a;
        int i8 = c10844x.f46111b;
        for (int i9 = 0; i9 < i8; i9++) {
            m7205A0((InterfaceC0017r) objArr[i9]);
        }
        AbstractC1145n.m2273g0(c10844x.f46110a, null, 0, c10844x.f46111b);
        c10844x.f46111b = 0;
    }

    /* renamed from: y0 */
    public abstract void mo7192y0(C0015p c0015p, long j8, float f8);

    /* renamed from: z0 */
    public abstract void mo7193z0(C1353I c1353i);
}
