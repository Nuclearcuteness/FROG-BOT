package p433y0;

/* renamed from: y0.a */
/* loaded from: classes.dex */
public final class C12054a {

    /* renamed from: a */
    public final int f50848a;

    public final boolean equals(Object obj) {
        if (obj instanceof C12054a) {
            return this.f50848a == ((C12054a) obj).f50848a;
        }
        return false;
    }

    public final int hashCode() {
        return this.f50848a;
    }

    public final String toString() {
        int i8 = this.f50848a;
        return i8 == 1 ? "Touch" : i8 == 2 ? "Keyboard" : "Error";
    }
}
