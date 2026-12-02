package p202X4;

import java.math.BigDecimal;
import java.math.BigInteger;
import p181V1.AbstractC4881d;
import p195W6.AbstractC5444k;
import p266e7.C7047n;

/* renamed from: X4.g */
/* loaded from: classes3.dex */
public final class C5661g implements InterfaceC5662h {

    /* renamed from: a */
    public final int f22571a;

    /* renamed from: b */
    public final double f22572b;

    /* renamed from: c */
    public final Double f22573c;

    public C5661g(int i8, double d8, Double d9) {
        this.f22571a = i8;
        this.f22572b = d8;
        this.f22573c = d9;
    }

    @Override // p202X4.InterfaceC5662h
    /* renamed from: a */
    public final String mo9451a() {
        return AbstractC4881d.m8100d0(this);
    }

    /* renamed from: b */
    public final String m9458b() {
        C7047n c7047n = AbstractC5663i.f22574a;
        double d8 = this.f22572b;
        if (d8 % 1.0d == 0.0d) {
            return String.valueOf((long) d8);
        }
        BigDecimal valueOf = BigDecimal.valueOf(d8);
        String plainString = (valueOf.signum() == 0 ? new BigDecimal(BigInteger.ZERO, 0) : valueOf.stripTrailingZeros()).toPlainString();
        AbstractC5444k.m9027g(plainString, "toPlainString(...)");
        return plainString;
    }

    /* renamed from: c */
    public final int m9459c() {
        return this.f22571a;
    }

    /* renamed from: d */
    public final Double m9460d() {
        return this.f22573c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C5661g)) {
            return false;
        }
        C5661g c5661g = (C5661g) obj;
        return this.f22571a == c5661g.f22571a && Double.compare(this.f22572b, c5661g.f22572b) == 0 && AbstractC5444k.m9023c(this.f22573c, c5661g.f22573c);
    }

    public final int hashCode() {
        int i8 = this.f22571a * 31;
        long doubleToLongBits = Double.doubleToLongBits(this.f22572b);
        int i9 = (i8 + ((int) (doubleToLongBits ^ (doubleToLongBits >>> 32)))) * 31;
        Double d8 = this.f22573c;
        return i9 + (d8 == null ? 0 : d8.hashCode());
    }

    public final String toString() {
        return "Watch(id=" + this.f22571a + ", episode=" + this.f22572b + ", startSeconds=" + this.f22573c + ")";
    }
}
