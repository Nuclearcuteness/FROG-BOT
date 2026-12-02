package p180V0;

/* renamed from: V0.q */
/* loaded from: classes.dex */
public final class C4868q {

    /* renamed from: a */
    public final int f19465a;

    public final boolean equals(Object obj) {
        if (obj instanceof C4868q) {
            return this.f19465a == ((C4868q) obj).f19465a;
        }
        return false;
    }

    public final int hashCode() {
        return this.f19465a;
    }

    public final String toString() {
        int i8 = this.f19465a;
        return i8 == 0 ? "None" : i8 == 1 ? "All" : i8 == 2 ? "Weight" : i8 == 3 ? "Style" : "Invalid";
    }
}
