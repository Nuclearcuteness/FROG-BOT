package p342n0;

/* renamed from: n0.b */
/* loaded from: classes.dex */
public final class C10243b {

    /* renamed from: a */
    public final int f43688a;

    /* renamed from: a */
    public static String m16354a(int i8) {
        return i8 == 1 ? "Next" : i8 == 2 ? "Previous" : i8 == 3 ? "Left" : i8 == 4 ? "Right" : i8 == 5 ? "Up" : i8 == 6 ? "Down" : i8 == 7 ? "Enter" : i8 == 8 ? "Exit" : "Invalid FocusDirection";
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C10243b) {
            return this.f43688a == ((C10243b) obj).f43688a;
        }
        return false;
    }

    public final int hashCode() {
        return this.f43688a;
    }

    public final String toString() {
        return m16354a(this.f43688a);
    }
}
