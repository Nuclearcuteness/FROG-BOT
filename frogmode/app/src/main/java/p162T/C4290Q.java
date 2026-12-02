package p162T;

import p271f3.AbstractC7166j;
import p359p0.C10548x;
import p395t2.AbstractC10980c;

/* renamed from: T.Q */
/* loaded from: classes3.dex */
public final class C4290Q {

    /* renamed from: a */
    public final long f16252a;

    /* renamed from: b */
    public final long f16253b;

    /* renamed from: c */
    public final long f16254c;

    /* renamed from: d */
    public final long f16255d;

    /* renamed from: e */
    public final long f16256e;

    /* renamed from: f */
    public final long f16257f;

    /* renamed from: g */
    public final long f16258g;

    /* renamed from: h */
    public final long f16259h;

    public C4290Q(long j8, long j9, long j10, long j11, long j12, long j13, long j14, long j15) {
        this.f16252a = j8;
        this.f16253b = j9;
        this.f16254c = j10;
        this.f16255d = j11;
        this.f16256e = j12;
        this.f16257f = j13;
        this.f16258g = j14;
        this.f16259h = j15;
    }

    /* renamed from: a */
    public static C4290Q m7432a(C4290Q c4290q, long j8, long j9, long j10, long j11) {
        return new C4290Q(j8 != 16 ? j8 : c4290q.f16252a, j9 != 16 ? j9 : c4290q.f16253b, j10 != 16 ? j10 : c4290q.f16254c, j11 != 16 ? j11 : c4290q.f16255d, c4290q.f16256e, c4290q.f16257f, c4290q.f16258g, c4290q.f16259h);
    }

    /* renamed from: b */
    public final long m7433b() {
        return this.f16252a;
    }

    /* renamed from: c */
    public final long m7434c() {
        return this.f16253b;
    }

    /* renamed from: d */
    public final long m7435d() {
        return this.f16254c;
    }

    /* renamed from: e */
    public final long m7436e() {
        return this.f16255d;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof C4290Q)) {
            return false;
        }
        C4290Q c4290q = (C4290Q) obj;
        return C10548x.m17062d(this.f16252a, c4290q.f16252a) && C10548x.m17062d(this.f16253b, c4290q.f16253b) && C10548x.m17062d(this.f16254c, c4290q.f16254c) && C10548x.m17062d(this.f16255d, c4290q.f16255d) && C10548x.m17062d(this.f16256e, c4290q.f16256e) && C10548x.m17062d(this.f16257f, c4290q.f16257f) && C10548x.m17062d(this.f16258g, c4290q.f16258g) && C10548x.m17062d(this.f16259h, c4290q.f16259h);
    }

    public final int hashCode() {
        int i8 = C10548x.f44722j;
        return AbstractC7166j.m12518l(this.f16259h) + AbstractC10980c.m17929k(AbstractC10980c.m17929k(AbstractC10980c.m17929k(AbstractC10980c.m17929k(AbstractC10980c.m17929k(AbstractC10980c.m17929k(AbstractC7166j.m12518l(this.f16252a) * 31, this.f16253b, 31), this.f16254c, 31), this.f16255d, 31), this.f16256e, 31), this.f16257f, 31), this.f16258g, 31);
    }
}
