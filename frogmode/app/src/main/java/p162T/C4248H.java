package p162T;

import p244c1.C6450e;
import p395t2.AbstractC10980c;

/* renamed from: T.H */
/* loaded from: classes.dex */
public final class C4248H {

    /* renamed from: a */
    public final float f15975a;

    /* renamed from: b */
    public final float f15976b;

    /* renamed from: c */
    public final float f15977c;

    /* renamed from: d */
    public final float f15978d;

    /* renamed from: e */
    public final float f15979e;

    public C4248H(float f8, float f9, float f10, float f11, float f12) {
        this.f15975a = f8;
        this.f15976b = f9;
        this.f15977c = f10;
        this.f15978d = f11;
        this.f15979e = f12;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof C4248H)) {
            return false;
        }
        C4248H c4248h = (C4248H) obj;
        return C6450e.m11067b(this.f15975a, c4248h.f15975a) && C6450e.m11067b(this.f15976b, c4248h.f15976b) && C6450e.m11067b(this.f15977c, c4248h.f15977c) && C6450e.m11067b(this.f15978d, c4248h.f15978d) && C6450e.m11067b(this.f15979e, c4248h.f15979e);
    }

    public final int hashCode() {
        return Float.floatToIntBits(this.f15979e) + AbstractC10980c.m17928j(this.f15978d, AbstractC10980c.m17928j(this.f15977c, AbstractC10980c.m17928j(this.f15976b, Float.floatToIntBits(this.f15975a) * 31, 31), 31), 31);
    }
}
