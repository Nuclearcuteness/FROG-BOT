package p304j$.util;

/* renamed from: j$.util.k */
/* loaded from: classes2.dex */
public final class C8577k {

    /* renamed from: c */
    public static final C8577k f36555c = new C8577k();

    /* renamed from: a */
    public final boolean f36556a;

    /* renamed from: b */
    public final double f36557b;

    public C8577k() {
        this.f36556a = false;
        this.f36557b = Double.NaN;
    }

    public C8577k(double d8) {
        this.f36556a = true;
        this.f36557b = d8;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C8577k)) {
            return false;
        }
        C8577k c8577k = (C8577k) obj;
        boolean z8 = this.f36556a;
        return (z8 && c8577k.f36556a) ? Double.compare(this.f36557b, c8577k.f36557b) == 0 : z8 == c8577k.f36556a;
    }

    public final int hashCode() {
        if (!this.f36556a) {
            return 0;
        }
        long doubleToLongBits = Double.doubleToLongBits(this.f36557b);
        return (int) (doubleToLongBits ^ (doubleToLongBits >>> 32));
    }

    public final String toString() {
        if (this.f36556a) {
            return "OptionalDouble[" + this.f36557b + "]";
        }
        return "OptionalDouble.empty";
    }
}
