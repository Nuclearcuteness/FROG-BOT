package p008B;

import p244c1.C6450e;
import p244c1.EnumC6458m;
import p395t2.AbstractC10980c;

/* renamed from: B.r0 */
/* loaded from: classes.dex */
public final class C0253r0 implements InterfaceC0251q0 {

    /* renamed from: a */
    public final float f844a;

    /* renamed from: b */
    public final float f845b;

    /* renamed from: c */
    public final float f846c;

    /* renamed from: d */
    public final float f847d;

    public C0253r0(float f8, float f9, float f10, float f11) {
        this.f844a = f8;
        this.f845b = f9;
        this.f846c = f10;
        this.f847d = f11;
        if (f8 < 0.0f) {
            throw new IllegalArgumentException("Start padding must be non-negative");
        }
        if (f9 < 0.0f) {
            throw new IllegalArgumentException("Top padding must be non-negative");
        }
        if (f10 < 0.0f) {
            throw new IllegalArgumentException("End padding must be non-negative");
        }
        if (f11 < 0.0f) {
            throw new IllegalArgumentException("Bottom padding must be non-negative");
        }
    }

    @Override // p008B.InterfaceC0251q0
    /* renamed from: a */
    public final float mo564a() {
        return this.f847d;
    }

    @Override // p008B.InterfaceC0251q0
    /* renamed from: b */
    public final float mo565b(EnumC6458m enumC6458m) {
        return enumC6458m == EnumC6458m.f25999m ? this.f846c : this.f844a;
    }

    @Override // p008B.InterfaceC0251q0
    /* renamed from: c */
    public final float mo566c() {
        return this.f845b;
    }

    @Override // p008B.InterfaceC0251q0
    /* renamed from: d */
    public final float mo567d(EnumC6458m enumC6458m) {
        return enumC6458m == EnumC6458m.f25999m ? this.f844a : this.f846c;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C0253r0)) {
            return false;
        }
        C0253r0 c0253r0 = (C0253r0) obj;
        return C6450e.m11067b(this.f844a, c0253r0.f844a) && C6450e.m11067b(this.f845b, c0253r0.f845b) && C6450e.m11067b(this.f846c, c0253r0.f846c) && C6450e.m11067b(this.f847d, c0253r0.f847d);
    }

    public final int hashCode() {
        return Float.floatToIntBits(this.f847d) + AbstractC10980c.m17928j(this.f846c, AbstractC10980c.m17928j(this.f845b, Float.floatToIntBits(this.f844a) * 31, 31), 31);
    }

    public final String toString() {
        return "PaddingValues(start=" + ((Object) C6450e.m11068c(this.f844a)) + ", top=" + ((Object) C6450e.m11068c(this.f845b)) + ", end=" + ((Object) C6450e.m11068c(this.f846c)) + ", bottom=" + ((Object) C6450e.m11068c(this.f847d)) + ')';
    }
}
