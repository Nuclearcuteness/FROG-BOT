package p180V0;

/* renamed from: V0.p */
/* loaded from: classes.dex */
public final class C4867p {

    /* renamed from: a */
    public final int f19464a;

    public final boolean equals(Object obj) {
        if (obj instanceof C4867p) {
            return this.f19464a == ((C4867p) obj).f19464a;
        }
        return false;
    }

    public final int hashCode() {
        return this.f19464a;
    }

    public final String toString() {
        int i8 = this.f19464a;
        return i8 == 0 ? "Normal" : i8 == 1 ? "Italic" : "Invalid";
    }
}
