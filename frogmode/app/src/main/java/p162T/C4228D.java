package p162T;

import p271f3.AbstractC7166j;
import p359p0.C10548x;
import p395t2.AbstractC10980c;

/* renamed from: T.D */
/* loaded from: classes.dex */
public final class C4228D {

    /* renamed from: a */
    public final long f15852a;

    /* renamed from: b */
    public final long f15853b;

    /* renamed from: c */
    public final long f15854c;

    /* renamed from: d */
    public final long f15855d;

    public C4228D(long j8, long j9, long j10, long j11) {
        this.f15852a = j8;
        this.f15853b = j9;
        this.f15854c = j10;
        this.f15855d = j11;
    }

    /* renamed from: a */
    public final C4228D m7384a(long j8, long j9, long j10, long j11) {
        if (j8 == 16) {
            j8 = this.f15852a;
        }
        return new C4228D(j8, j9 != 16 ? j9 : this.f15853b, j10 != 16 ? j10 : this.f15854c, j11 != 16 ? j11 : this.f15855d);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof C4228D)) {
            return false;
        }
        C4228D c4228d = (C4228D) obj;
        return C10548x.m17062d(this.f15852a, c4228d.f15852a) && C10548x.m17062d(this.f15853b, c4228d.f15853b) && C10548x.m17062d(this.f15854c, c4228d.f15854c) && C10548x.m17062d(this.f15855d, c4228d.f15855d);
    }

    public final int hashCode() {
        int i8 = C10548x.f44722j;
        return AbstractC7166j.m12518l(this.f15855d) + AbstractC10980c.m17929k(AbstractC10980c.m17929k(AbstractC7166j.m12518l(this.f15852a) * 31, this.f15853b, 31), this.f15854c, 31);
    }
}
