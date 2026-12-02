package p244c1;

/* renamed from: c1.e */
/* loaded from: classes.dex */
public final class C6450e implements Comparable {

    /* renamed from: m */
    public final float f25985m;

    public /* synthetic */ C6450e(float f8) {
        this.f25985m = f8;
    }

    /* renamed from: a */
    public static final /* synthetic */ C6450e m11066a(float f8) {
        return new C6450e(f8);
    }

    /* renamed from: b */
    public static final boolean m11067b(float f8, float f9) {
        return Float.compare(f8, f9) == 0;
    }

    /* renamed from: c */
    public static String m11068c(float f8) {
        if (Float.isNaN(f8)) {
            return "Dp.Unspecified";
        }
        return f8 + ".dp";
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        return Float.compare(this.f25985m, ((C6450e) obj).f25985m);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C6450e) {
            return Float.compare(this.f25985m, ((C6450e) obj).f25985m) == 0;
        }
        return false;
    }

    public final int hashCode() {
        return Float.floatToIntBits(this.f25985m);
    }

    public final String toString() {
        return m11068c(this.f25985m);
    }
}
