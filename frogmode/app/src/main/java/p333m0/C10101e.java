package p333m0;

import p009B0.C0307x;
import p186V6.InterfaceC5042c;
import p188W.AbstractC5147m;
import p244c1.InterfaceC6447b;

/* renamed from: m0.e */
/* loaded from: classes.dex */
public final class C10101e implements InterfaceC6447b {

    /* renamed from: m */
    public InterfaceC10098b f43267m = C10106j.f43280m;

    /* renamed from: n */
    public C0307x f43268n;

    @Override // p244c1.InterfaceC6447b
    /* renamed from: F */
    public final int mo609F(long j8) {
        return Math.round(mo613V(j8));
    }

    @Override // p244c1.InterfaceC6447b
    /* renamed from: H */
    public final /* synthetic */ float mo610H(long j8) {
        return AbstractC5147m.m8435f(j8, this);
    }

    @Override // p244c1.InterfaceC6447b
    /* renamed from: N */
    public final /* synthetic */ int mo611N(float f8) {
        return AbstractC5147m.m8433d(f8, this);
    }

    @Override // p244c1.InterfaceC6447b
    /* renamed from: T */
    public final /* synthetic */ long mo612T(long j8) {
        return AbstractC5147m.m8438i(j8, this);
    }

    @Override // p244c1.InterfaceC6447b
    /* renamed from: V */
    public final /* synthetic */ float mo613V(long j8) {
        return AbstractC5147m.m8437h(j8, this);
    }

    /* renamed from: a */
    public final C0307x m16032a(InterfaceC5042c interfaceC5042c) {
        C0307x c0307x = new C0307x(17, false);
        c0307x.f990n = interfaceC5042c;
        this.f43268n = c0307x;
        return c0307x;
    }

    @Override // p244c1.InterfaceC6447b
    /* renamed from: b */
    public final float mo615b() {
        return this.f43267m.mo2994b().mo615b();
    }

    @Override // p244c1.InterfaceC6447b
    /* renamed from: c0 */
    public final long mo616c0(float f8) {
        return AbstractC5147m.m8439j(mo624k0(f8), this);
    }

    @Override // p244c1.InterfaceC6447b
    /* renamed from: i0 */
    public final float mo622i0(int i8) {
        return i8 / mo615b();
    }

    @Override // p244c1.InterfaceC6447b
    /* renamed from: k0 */
    public final float mo624k0(float f8) {
        return f8 / mo615b();
    }

    @Override // p244c1.InterfaceC6447b
    /* renamed from: p */
    public final float mo625p() {
        return this.f43267m.mo2994b().mo625p();
    }

    @Override // p244c1.InterfaceC6447b
    /* renamed from: v */
    public final /* synthetic */ long mo626v(long j8) {
        return AbstractC5147m.m8436g(j8, this);
    }

    @Override // p244c1.InterfaceC6447b
    /* renamed from: y */
    public final float mo627y(float f8) {
        return mo615b() * f8;
    }
}
