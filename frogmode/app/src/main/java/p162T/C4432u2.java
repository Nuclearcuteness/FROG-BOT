package p162T;

import p244c1.C6450e;
import p395t2.AbstractC10980c;

/* renamed from: T.u2 */
/* loaded from: classes3.dex */
public final class C4432u2 {

    /* renamed from: a */
    public final float f17105a;

    /* renamed from: b */
    public final float f17106b;

    /* renamed from: c */
    public final float f17107c;

    /* renamed from: d */
    public final float f17108d;

    /* renamed from: e */
    public final float f17109e;

    /* renamed from: f */
    public final float f17110f;

    public C4432u2(float f8, float f9, float f10, float f11, float f12, float f13) {
        this.f17105a = f8;
        this.f17106b = f9;
        this.f17107c = f10;
        this.f17108d = f11;
        this.f17109e = f12;
        this.f17110f = f13;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof C4432u2)) {
            return false;
        }
        C4432u2 c4432u2 = (C4432u2) obj;
        return C6450e.m11067b(this.f17105a, c4432u2.f17105a) && C6450e.m11067b(this.f17106b, c4432u2.f17106b) && C6450e.m11067b(this.f17107c, c4432u2.f17107c) && C6450e.m11067b(this.f17108d, c4432u2.f17108d) && C6450e.m11067b(this.f17110f, c4432u2.f17110f);
    }

    public final int hashCode() {
        return Float.floatToIntBits(this.f17110f) + AbstractC10980c.m17928j(this.f17108d, AbstractC10980c.m17928j(this.f17107c, AbstractC10980c.m17928j(this.f17106b, Float.floatToIntBits(this.f17105a) * 31, 31), 31), 31);
    }
}
