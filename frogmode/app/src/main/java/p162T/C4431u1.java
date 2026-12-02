package p162T;

import p271f3.AbstractC7166j;
import p359p0.C10548x;
import p395t2.AbstractC10980c;

/* renamed from: T.u1 */
/* loaded from: classes3.dex */
public final class C4431u1 {

    /* renamed from: a */
    public final long f17098a;

    /* renamed from: b */
    public final long f17099b;

    /* renamed from: c */
    public final long f17100c;

    /* renamed from: d */
    public final long f17101d;

    /* renamed from: e */
    public final long f17102e;

    /* renamed from: f */
    public final long f17103f;

    /* renamed from: g */
    public final long f17104g;

    public C4431u1(long j8, long j9, long j10, long j11, long j12, long j13, long j14) {
        this.f17098a = j8;
        this.f17099b = j9;
        this.f17100c = j10;
        this.f17101d = j11;
        this.f17102e = j12;
        this.f17103f = j13;
        this.f17104g = j14;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof C4431u1)) {
            return false;
        }
        C4431u1 c4431u1 = (C4431u1) obj;
        return C10548x.m17062d(this.f17098a, c4431u1.f17098a) && C10548x.m17062d(this.f17101d, c4431u1.f17101d) && C10548x.m17062d(this.f17099b, c4431u1.f17099b) && C10548x.m17062d(this.f17102e, c4431u1.f17102e) && C10548x.m17062d(this.f17100c, c4431u1.f17100c) && C10548x.m17062d(this.f17103f, c4431u1.f17103f) && C10548x.m17062d(this.f17104g, c4431u1.f17104g);
    }

    public final int hashCode() {
        int i8 = C10548x.f44722j;
        return AbstractC7166j.m12518l(this.f17104g) + AbstractC10980c.m17929k(AbstractC10980c.m17929k(AbstractC10980c.m17929k(AbstractC10980c.m17929k(AbstractC10980c.m17929k(AbstractC7166j.m12518l(this.f17098a) * 31, this.f17101d, 31), this.f17099b, 31), this.f17102e, 31), this.f17100c, 31), this.f17103f, 31);
    }
}
