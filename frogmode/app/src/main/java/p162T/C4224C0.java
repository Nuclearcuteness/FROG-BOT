package p162T;

import p271f3.AbstractC7166j;
import p359p0.C10548x;
import p395t2.AbstractC10980c;

/* renamed from: T.C0 */
/* loaded from: classes.dex */
public final class C4224C0 {

    /* renamed from: a */
    public final long f15818a;

    /* renamed from: b */
    public final long f15819b;

    /* renamed from: c */
    public final long f15820c;

    /* renamed from: d */
    public final long f15821d;

    public C4224C0(long j8, long j9, long j10, long j11) {
        this.f15818a = j8;
        this.f15819b = j9;
        this.f15820c = j10;
        this.f15821d = j11;
    }

    /* renamed from: b */
    public static /* synthetic */ C4224C0 m7382b(C4224C0 c4224c0, long j8, long j9, long j10, int i8) {
        if ((i8 & 1) != 0) {
            j8 = c4224c0.f15818a;
        }
        long j11 = j8;
        if ((i8 & 8) != 0) {
            j10 = c4224c0.f15821d;
        }
        return c4224c0.m7383a(j11, j9, c4224c0.f15820c, j10);
    }

    /* renamed from: a */
    public final C4224C0 m7383a(long j8, long j9, long j10, long j11) {
        if (j8 == 16) {
            j8 = this.f15818a;
        }
        return new C4224C0(j8, j9 != 16 ? j9 : this.f15819b, j10 != 16 ? j10 : this.f15820c, j11 != 16 ? j11 : this.f15821d);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof C4224C0)) {
            return false;
        }
        C4224C0 c4224c0 = (C4224C0) obj;
        return C10548x.m17062d(this.f15818a, c4224c0.f15818a) && C10548x.m17062d(this.f15819b, c4224c0.f15819b) && C10548x.m17062d(this.f15820c, c4224c0.f15820c) && C10548x.m17062d(this.f15821d, c4224c0.f15821d);
    }

    public final int hashCode() {
        int i8 = C10548x.f44722j;
        return AbstractC7166j.m12518l(this.f15821d) + AbstractC10980c.m17929k(AbstractC10980c.m17929k(AbstractC7166j.m12518l(this.f15818a) * 31, this.f15819b, 31), this.f15820c, 31);
    }
}
