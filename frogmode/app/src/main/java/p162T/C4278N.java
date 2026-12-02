package p162T;

import p271f3.AbstractC7166j;
import p359p0.C10548x;
import p395t2.AbstractC10980c;

/* renamed from: T.N */
/* loaded from: classes3.dex */
public final class C4278N {

    /* renamed from: a */
    public final long f16206a;

    /* renamed from: b */
    public final long f16207b;

    /* renamed from: c */
    public final long f16208c;

    /* renamed from: d */
    public final long f16209d;

    public C4278N(long j8, long j9, long j10, long j11) {
        this.f16206a = j8;
        this.f16207b = j9;
        this.f16208c = j10;
        this.f16209d = j11;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof C4278N)) {
            return false;
        }
        C4278N c4278n = (C4278N) obj;
        return C10548x.m17062d(this.f16206a, c4278n.f16206a) && C10548x.m17062d(this.f16207b, c4278n.f16207b) && C10548x.m17062d(this.f16208c, c4278n.f16208c) && C10548x.m17062d(this.f16209d, c4278n.f16209d);
    }

    public final int hashCode() {
        int i8 = C10548x.f44722j;
        return AbstractC7166j.m12518l(this.f16209d) + AbstractC10980c.m17929k(AbstractC10980c.m17929k(AbstractC7166j.m12518l(this.f16206a) * 31, this.f16207b, 31), this.f16208c, 31);
    }
}
