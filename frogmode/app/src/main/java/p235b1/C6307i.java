package p235b1;

/* renamed from: b1.i */
/* loaded from: classes.dex */
public final class C6307i {

    /* renamed from: a */
    public final int f25490a;

    /* renamed from: a */
    public static String m10879a(int i8) {
        return i8 == 1 ? "Left" : i8 == 2 ? "Right" : i8 == 3 ? "Center" : i8 == 4 ? "Justify" : i8 == 5 ? "Start" : i8 == 6 ? "End" : i8 == Integer.MIN_VALUE ? "Unspecified" : "Invalid";
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C6307i) {
            return this.f25490a == ((C6307i) obj).f25490a;
        }
        return false;
    }

    public final int hashCode() {
        return this.f25490a;
    }

    public final String toString() {
        return m10879a(this.f25490a);
    }
}
