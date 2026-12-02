package p359p0;

/* renamed from: p0.L */
/* loaded from: classes.dex */
public final class C10504L {

    /* renamed from: a */
    public final int f44616a;

    public final boolean equals(Object obj) {
        if (obj instanceof C10504L) {
            return this.f44616a == ((C10504L) obj).f44616a;
        }
        return false;
    }

    public final int hashCode() {
        return this.f44616a;
    }

    public final String toString() {
        int i8 = this.f44616a;
        return i8 == 0 ? "Argb8888" : i8 == 1 ? "Alpha8" : i8 == 2 ? "Rgb565" : i8 == 3 ? "F16" : i8 == 4 ? "Gpu" : "Unknown";
    }
}
