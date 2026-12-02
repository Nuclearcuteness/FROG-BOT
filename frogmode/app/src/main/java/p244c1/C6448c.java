package p244c1;

import p188W.AbstractC5147m;
import p395t2.AbstractC10980c;

/* renamed from: c1.c */
/* loaded from: classes.dex */
public final class C6448c implements InterfaceC6447b {

    /* renamed from: m */
    public final float f25980m;

    /* renamed from: n */
    public final float f25981n;

    public C6448c(float f8, float f9) {
        this.f25980m = f8;
        this.f25981n = f9;
    }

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

    @Override // p244c1.InterfaceC6447b
    /* renamed from: b */
    public final float mo615b() {
        return this.f25980m;
    }

    @Override // p244c1.InterfaceC6447b
    /* renamed from: c0 */
    public final long mo616c0(float f8) {
        return AbstractC5147m.m8439j(mo624k0(f8), this);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C6448c)) {
            return false;
        }
        C6448c c6448c = (C6448c) obj;
        return Float.compare(this.f25980m, c6448c.f25980m) == 0 && Float.compare(this.f25981n, c6448c.f25981n) == 0;
    }

    public final int hashCode() {
        return Float.floatToIntBits(this.f25981n) + (Float.floatToIntBits(this.f25980m) * 31);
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
        return this.f25981n;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("DensityImpl(density=");
        sb.append(this.f25980m);
        sb.append(", fontScale=");
        return AbstractC10980c.m17933o(sb, this.f25981n, ')');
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
