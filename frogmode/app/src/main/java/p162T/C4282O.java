package p162T;

import p244c1.C6450e;
import p395t2.AbstractC10980c;

/* renamed from: T.O */
/* loaded from: classes3.dex */
public final class C4282O {

    /* renamed from: a */
    public final float f16227a;

    /* renamed from: b */
    public final float f16228b;

    /* renamed from: c */
    public final float f16229c;

    /* renamed from: d */
    public final float f16230d;

    /* renamed from: e */
    public final float f16231e;

    public C4282O(float f8, float f9, float f10, float f11, float f12, float f13) {
        this.f16227a = f8;
        this.f16228b = f9;
        this.f16229c = f10;
        this.f16230d = f11;
        this.f16231e = f13;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof C4282O)) {
            return false;
        }
        C4282O c4282o = (C4282O) obj;
        return C6450e.m11067b(this.f16227a, c4282o.f16227a) && C6450e.m11067b(this.f16228b, c4282o.f16228b) && C6450e.m11067b(this.f16229c, c4282o.f16229c) && C6450e.m11067b(this.f16230d, c4282o.f16230d) && C6450e.m11067b(this.f16231e, c4282o.f16231e);
    }

    public final int hashCode() {
        return Float.floatToIntBits(this.f16231e) + AbstractC10980c.m17928j(this.f16230d, AbstractC10980c.m17928j(this.f16229c, AbstractC10980c.m17928j(this.f16228b, Float.floatToIntBits(this.f16227a) * 31, 31), 31), 31);
    }
}
