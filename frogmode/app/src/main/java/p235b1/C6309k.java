package p235b1;

/* renamed from: b1.k */
/* loaded from: classes.dex */
public final class C6309k {

    /* renamed from: a */
    public final int f25495a;

    /* renamed from: a */
    public static String m10880a(int i8) {
        return i8 == 1 ? "Ltr" : i8 == 2 ? "Rtl" : i8 == 3 ? "Content" : i8 == 4 ? "ContentOrLtr" : i8 == 5 ? "ContentOrRtl" : i8 == Integer.MIN_VALUE ? "Unspecified" : "Invalid";
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C6309k) {
            return this.f25495a == ((C6309k) obj).f25495a;
        }
        return false;
    }

    public final int hashCode() {
        return this.f25495a;
    }

    public final String toString() {
        return m10880a(this.f25495a);
    }
}
