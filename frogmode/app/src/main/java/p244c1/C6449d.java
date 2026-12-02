package p244c1;

import p129P.AbstractC3488b;
import p188W.AbstractC5147m;
import p195W6.AbstractC5444k;
import p253d1.InterfaceC6819a;
import p395t2.AbstractC10980c;

/* renamed from: c1.d */
/* loaded from: classes.dex */
public final class C6449d implements InterfaceC6447b {

    /* renamed from: m */
    public final float f25982m;

    /* renamed from: n */
    public final float f25983n;

    /* renamed from: o */
    public final InterfaceC6819a f25984o;

    public C6449d(float f8, float f9, InterfaceC6819a interfaceC6819a) {
        this.f25982m = f8;
        this.f25983n = f9;
        this.f25984o = interfaceC6819a;
    }

    @Override // p244c1.InterfaceC6447b
    /* renamed from: F */
    public final int mo609F(long j8) {
        return Math.round(mo613V(j8));
    }

    @Override // p244c1.InterfaceC6447b
    /* renamed from: H */
    public final float mo610H(long j8) {
        if (C6461p.m11155a(C6460o.m11152b(j8), 4294967296L)) {
            return this.f25984o.mo11150b(C6460o.m11153c(j8));
        }
        throw new IllegalStateException("Only Sp can convert to Px");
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

    @Override // p244c1.InterfaceC6447b
    /* renamed from: b */
    public final float mo615b() {
        return this.f25982m;
    }

    @Override // p244c1.InterfaceC6447b
    /* renamed from: c0 */
    public final long mo616c0(float f8) {
        return AbstractC3488b.m6380U(this.f25984o.mo11149a(mo624k0(f8)), 4294967296L);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C6449d)) {
            return false;
        }
        C6449d c6449d = (C6449d) obj;
        return Float.compare(this.f25982m, c6449d.f25982m) == 0 && Float.compare(this.f25983n, c6449d.f25983n) == 0 && AbstractC5444k.m9023c(this.f25984o, c6449d.f25984o);
    }

    public final int hashCode() {
        return this.f25984o.hashCode() + AbstractC10980c.m17928j(this.f25983n, Float.floatToIntBits(this.f25982m) * 31, 31);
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
        return this.f25983n;
    }

    public final String toString() {
        return "DensityWithConverter(density=" + this.f25982m + ", fontScale=" + this.f25983n + ", converter=" + this.f25984o + ')';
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
