package p333m0;

import p009B0.C0307x;
import p043F.C0972k;
import p062H0.AbstractC1382g;
import p062H0.C1353I;
import p062H0.InterfaceC1387i0;
import p062H0.InterfaceC1400p;
import p129P.AbstractC3487a;
import p186V6.InterfaceC5042c;
import p195W6.AbstractC5444k;
import p213Y6.AbstractC5779a;
import p244c1.EnumC6458m;
import p244c1.InterfaceC6447b;
import p295i0.AbstractC7737p;

/* renamed from: m0.c */
/* loaded from: classes.dex */
public final class C10099c extends AbstractC7737p implements InterfaceC1387i0, InterfaceC10098b, InterfaceC1400p {

    /* renamed from: A */
    public boolean f43262A;

    /* renamed from: B */
    public InterfaceC5042c f43263B;

    /* renamed from: z */
    public final C10101e f43264z;

    public C10099c(C10101e c10101e, InterfaceC5042c interfaceC5042c) {
        this.f43264z = c10101e;
        this.f43263B = interfaceC5042c;
        c10101e.f43267m = this;
    }

    @Override // p062H0.InterfaceC1387i0
    /* renamed from: I */
    public final void mo875I() {
        m16031y0();
    }

    @Override // p333m0.InterfaceC10098b
    /* renamed from: b */
    public final InterfaceC6447b mo2994b() {
        return AbstractC1382g.m3016q(this).f4646E;
    }

    @Override // p333m0.InterfaceC10098b
    /* renamed from: c */
    public final long mo2995c() {
        return AbstractC3487a.m6335h0(AbstractC1382g.m3014o(this, 128).f3640o);
    }

    @Override // p062H0.InterfaceC1400p
    /* renamed from: d */
    public final void mo877d(C1353I c1353i) {
        boolean z8 = this.f43262A;
        C10101e c10101e = this.f43264z;
        if (!z8) {
            c10101e.f43268n = null;
            AbstractC1382g.m3013n(this, new C0972k(this, 6, c10101e));
            if (c10101e.f43268n == null) {
                AbstractC5779a.m9578V("DrawResult not defined, did you forget to call onDraw?");
                throw null;
            }
            this.f43262A = true;
        }
        C0307x c0307x = c10101e.f43268n;
        AbstractC5444k.m9025e(c0307x);
        ((InterfaceC5042c) c0307x.f990n).mo350c(c1353i);
    }

    @Override // p062H0.InterfaceC1400p
    /* renamed from: e0 */
    public final void mo878e0() {
        m16031y0();
    }

    @Override // p333m0.InterfaceC10098b
    public final EnumC6458m getLayoutDirection() {
        return AbstractC1382g.m3016q(this).f4647F;
    }

    /* renamed from: y0 */
    public final void m16031y0() {
        this.f43262A = false;
        this.f43264z.f43268n = null;
        AbstractC1382g.m3009j(this);
    }

    @Override // p295i0.AbstractC7737p
    /* renamed from: r0 */
    public final void mo21r0() {
    }
}
