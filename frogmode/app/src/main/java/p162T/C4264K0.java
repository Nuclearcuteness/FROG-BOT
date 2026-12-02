package p162T;

import p271f3.AbstractC7166j;
import p359p0.C10548x;
import p395t2.AbstractC10980c;

/* renamed from: T.K0 */
/* loaded from: classes3.dex */
public final class C4264K0 {

    /* renamed from: a */
    public final long f16069a;

    /* renamed from: b */
    public final long f16070b;

    /* renamed from: c */
    public final long f16071c;

    /* renamed from: d */
    public final long f16072d;

    /* renamed from: e */
    public final long f16073e;

    /* renamed from: f */
    public final long f16074f;

    public C4264K0(long j8, long j9, long j10, long j11, long j12, long j13) {
        this.f16069a = j8;
        this.f16070b = j9;
        this.f16071c = j10;
        this.f16072d = j11;
        this.f16073e = j12;
        this.f16074f = j13;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof C4264K0)) {
            return false;
        }
        C4264K0 c4264k0 = (C4264K0) obj;
        return C10548x.m17062d(this.f16069a, c4264k0.f16069a) && C10548x.m17062d(this.f16070b, c4264k0.f16070b) && C10548x.m17062d(this.f16071c, c4264k0.f16071c) && C10548x.m17062d(this.f16072d, c4264k0.f16072d) && C10548x.m17062d(this.f16073e, c4264k0.f16073e) && C10548x.m17062d(this.f16074f, c4264k0.f16074f);
    }

    public final int hashCode() {
        int i8 = C10548x.f44722j;
        return AbstractC7166j.m12518l(this.f16074f) + AbstractC10980c.m17929k(AbstractC10980c.m17929k(AbstractC10980c.m17929k(AbstractC10980c.m17929k(AbstractC7166j.m12518l(this.f16069a) * 31, this.f16070b, 31), this.f16071c, 31), this.f16072d, 31), this.f16073e, 31);
    }
}
