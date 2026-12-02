package p162T;

import p244c1.C6450e;
import p395t2.AbstractC10980c;

/* renamed from: T.V */
/* loaded from: classes3.dex */
public final class C4309V {

    /* renamed from: a */
    public final float f16335a;

    /* renamed from: b */
    public final float f16336b;

    /* renamed from: c */
    public final float f16337c;

    /* renamed from: d */
    public final float f16338d;

    /* renamed from: e */
    public final float f16339e;

    /* renamed from: f */
    public final float f16340f;

    public C4309V(float f8, float f9, float f10, float f11, float f12, float f13) {
        this.f16335a = f8;
        this.f16336b = f9;
        this.f16337c = f10;
        this.f16338d = f11;
        this.f16339e = f12;
        this.f16340f = f13;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof C4309V)) {
            return false;
        }
        C4309V c4309v = (C4309V) obj;
        return C6450e.m11067b(this.f16335a, c4309v.f16335a) && C6450e.m11067b(this.f16336b, c4309v.f16336b) && C6450e.m11067b(this.f16337c, c4309v.f16337c) && C6450e.m11067b(this.f16338d, c4309v.f16338d) && C6450e.m11067b(this.f16340f, c4309v.f16340f);
    }

    public final int hashCode() {
        return Float.floatToIntBits(this.f16340f) + AbstractC10980c.m17928j(this.f16338d, AbstractC10980c.m17928j(this.f16337c, AbstractC10980c.m17928j(this.f16336b, Float.floatToIntBits(this.f16335a) * 31, 31), 31), 31);
    }
}
