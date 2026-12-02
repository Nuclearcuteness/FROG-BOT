package p121O0;

/* renamed from: O0.h */
/* loaded from: classes.dex */
public final class C3220h {

    /* renamed from: a */
    public final int f11591a;

    public final boolean equals(Object obj) {
        if (obj instanceof C3220h) {
            return this.f11591a == ((C3220h) obj).f11591a;
        }
        return false;
    }

    public final int hashCode() {
        return this.f11591a;
    }

    public final String toString() {
        int i8 = this.f11591a;
        return i8 == 0 ? "Button" : i8 == 1 ? "Checkbox" : i8 == 2 ? "Switch" : i8 == 3 ? "RadioButton" : i8 == 4 ? "Tab" : i8 == 5 ? "Image" : i8 == 6 ? "DropdownList" : "Unknown";
    }
}
