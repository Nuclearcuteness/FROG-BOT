package p235b1;

/* renamed from: b1.d */
/* loaded from: classes.dex */
public final class C6302d {

    /* renamed from: a */
    public final int f25478a;

    /* renamed from: a */
    public static String m10876a(int i8) {
        return i8 == 1 ? "Hyphens.None" : i8 == 2 ? "Hyphens.Auto" : i8 == Integer.MIN_VALUE ? "Hyphens.Unspecified" : "Invalid";
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C6302d) {
            return this.f25478a == ((C6302d) obj).f25478a;
        }
        return false;
    }

    public final int hashCode() {
        return this.f25478a;
    }

    public final String toString() {
        return m10876a(this.f25478a);
    }
}
