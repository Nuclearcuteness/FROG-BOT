package p407v;

import p395t2.AbstractC10980c;

/* renamed from: v.u */
/* loaded from: classes.dex */
public final class C11399u {

    /* renamed from: a */
    public double f48372a;

    /* renamed from: b */
    public double f48373b;

    public C11399u(double d8, double d9) {
        this.f48372a = d8;
        this.f48373b = d9;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C11399u)) {
            return false;
        }
        C11399u c11399u = (C11399u) obj;
        return Double.compare(this.f48372a, c11399u.f48372a) == 0 && Double.compare(this.f48373b, c11399u.f48373b) == 0;
    }

    public final int hashCode() {
        return AbstractC10980c.m17927i(this.f48373b) + (AbstractC10980c.m17927i(this.f48372a) * 31);
    }

    public final String toString() {
        return "ComplexDouble(_real=" + this.f48372a + ", _imaginary=" + this.f48373b + ')';
    }
}
