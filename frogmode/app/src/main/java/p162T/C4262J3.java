package p162T;

import p271f3.AbstractC7166j;
import p359p0.C10548x;
import p395t2.AbstractC10980c;

/* renamed from: T.J3 */
/* loaded from: classes.dex */
public final class C4262J3 {

    /* renamed from: a */
    public final long f16053a;

    /* renamed from: b */
    public final long f16054b;

    /* renamed from: c */
    public final long f16055c;

    /* renamed from: d */
    public final long f16056d;

    /* renamed from: e */
    public final long f16057e;

    public C4262J3(long j8, long j9, long j10, long j11, long j12) {
        this.f16053a = j8;
        this.f16054b = j9;
        this.f16055c = j10;
        this.f16056d = j11;
        this.f16057e = j12;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof C4262J3)) {
            return false;
        }
        C4262J3 c4262j3 = (C4262J3) obj;
        return C10548x.m17062d(this.f16053a, c4262j3.f16053a) && C10548x.m17062d(this.f16054b, c4262j3.f16054b) && C10548x.m17062d(this.f16055c, c4262j3.f16055c) && C10548x.m17062d(this.f16056d, c4262j3.f16056d) && C10548x.m17062d(this.f16057e, c4262j3.f16057e);
    }

    public final int hashCode() {
        int i8 = C10548x.f44722j;
        return AbstractC7166j.m12518l(this.f16057e) + AbstractC10980c.m17929k(AbstractC10980c.m17929k(AbstractC10980c.m17929k(AbstractC7166j.m12518l(this.f16053a) * 31, this.f16054b, 31), this.f16055c, 31), this.f16056d, 31);
    }
}
