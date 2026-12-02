package p162T;

import p271f3.AbstractC7166j;
import p359p0.C10548x;
import p395t2.AbstractC10980c;

/* renamed from: T.D2 */
/* loaded from: classes3.dex */
public final class C4231D2 {

    /* renamed from: a */
    public final long f15872a;

    /* renamed from: b */
    public final long f15873b;

    /* renamed from: c */
    public final long f15874c;

    /* renamed from: d */
    public final long f15875d;

    /* renamed from: e */
    public final long f15876e;

    /* renamed from: f */
    public final long f15877f;

    /* renamed from: g */
    public final long f15878g;

    /* renamed from: h */
    public final long f15879h;

    /* renamed from: i */
    public final long f15880i;

    /* renamed from: j */
    public final long f15881j;

    public C4231D2(long j8, long j9, long j10, long j11, long j12, long j13, long j14, long j15, long j16, long j17) {
        this.f15872a = j8;
        this.f15873b = j9;
        this.f15874c = j10;
        this.f15875d = j11;
        this.f15876e = j12;
        this.f15877f = j13;
        this.f15878g = j14;
        this.f15879h = j15;
        this.f15880i = j16;
        this.f15881j = j17;
    }

    /* renamed from: a */
    public final long m7385a(boolean z8, boolean z9) {
        return z8 ? z9 ? this.f15873b : this.f15875d : z9 ? this.f15878g : this.f15880i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof C4231D2)) {
            return false;
        }
        C4231D2 c4231d2 = (C4231D2) obj;
        return C10548x.m17062d(this.f15872a, c4231d2.f15872a) && C10548x.m17062d(this.f15873b, c4231d2.f15873b) && C10548x.m17062d(this.f15874c, c4231d2.f15874c) && C10548x.m17062d(this.f15875d, c4231d2.f15875d) && C10548x.m17062d(this.f15876e, c4231d2.f15876e) && C10548x.m17062d(this.f15877f, c4231d2.f15877f) && C10548x.m17062d(this.f15878g, c4231d2.f15878g) && C10548x.m17062d(this.f15879h, c4231d2.f15879h) && C10548x.m17062d(this.f15880i, c4231d2.f15880i) && C10548x.m17062d(this.f15881j, c4231d2.f15881j);
    }

    public final int hashCode() {
        int i8 = C10548x.f44722j;
        return AbstractC7166j.m12518l(this.f15881j) + AbstractC10980c.m17929k(AbstractC10980c.m17929k(AbstractC10980c.m17929k(AbstractC10980c.m17929k(AbstractC10980c.m17929k(AbstractC10980c.m17929k(AbstractC10980c.m17929k(AbstractC10980c.m17929k(AbstractC7166j.m12518l(this.f15872a) * 31, this.f15873b, 31), this.f15874c, 31), this.f15875d, 31), this.f15876e, 31), this.f15877f, 31), this.f15878g, 31), this.f15879h, 31), this.f15880i, 31);
    }
}
