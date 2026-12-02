package p091K4;

import p195W6.AbstractC5444k;

/* renamed from: K4.f1 */
/* loaded from: classes3.dex */
public final class C2421f1 {

    /* renamed from: a */
    public final String f8769a;

    /* renamed from: b */
    public final double f8770b;

    /* renamed from: c */
    public final double f8771c;

    /* renamed from: d */
    public final Double f8772d;

    /* renamed from: e */
    public final String f8773e;

    public C2421f1(String str, double d8, double d9, Double d10, String str2) {
        AbstractC5444k.m9028h(str, "type");
        this.f8769a = str;
        this.f8770b = d8;
        this.f8771c = d9;
        this.f8772d = d10;
        this.f8773e = str2;
    }

    /* renamed from: a */
    public final double m4607a() {
        return this.f8771c;
    }

    /* renamed from: b */
    public final Double m4608b() {
        return this.f8772d;
    }

    /* renamed from: c */
    public final String m4609c() {
        return this.f8773e;
    }

    /* renamed from: d */
    public final double m4610d() {
        return this.f8770b;
    }

    /* renamed from: e */
    public final String m4611e() {
        return this.f8769a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2421f1)) {
            return false;
        }
        C2421f1 c2421f1 = (C2421f1) obj;
        return AbstractC5444k.m9023c(this.f8769a, c2421f1.f8769a) && Double.compare(this.f8770b, c2421f1.f8770b) == 0 && Double.compare(this.f8771c, c2421f1.f8771c) == 0 && AbstractC5444k.m9023c(this.f8772d, c2421f1.f8772d) && AbstractC5444k.m9023c(this.f8773e, c2421f1.f8773e);
    }

    public final int hashCode() {
        int hashCode = this.f8769a.hashCode() * 31;
        long doubleToLongBits = Double.doubleToLongBits(this.f8770b);
        int i8 = (hashCode + ((int) (doubleToLongBits ^ (doubleToLongBits >>> 32)))) * 31;
        long doubleToLongBits2 = Double.doubleToLongBits(this.f8771c);
        int i9 = (i8 + ((int) (doubleToLongBits2 ^ (doubleToLongBits2 >>> 32)))) * 31;
        Double d8 = this.f8772d;
        int hashCode2 = (i9 + (d8 == null ? 0 : d8.hashCode())) * 31;
        String str = this.f8773e;
        return hashCode2 + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        return "AniSkipSegment(type=" + this.f8769a + ", start=" + this.f8770b + ", end=" + this.f8771c + ", episodeLength=" + this.f8772d + ", skipId=" + this.f8773e + ")";
    }
}
