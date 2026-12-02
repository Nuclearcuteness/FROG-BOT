package p389s4;

import p333m0.AbstractC10102f;

/* renamed from: s4.a */
/* loaded from: classes.dex */
public final class C10879a extends AbstractC10102f {

    /* renamed from: j */
    public final int f46281j;

    public C10879a(int i8) {
        this.f46281j = i8;
        if (i8 <= 0) {
            throw new IllegalArgumentException("px must be > 0.");
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C10879a) {
            return this.f46281j == ((C10879a) obj).f46281j;
        }
        return false;
    }

    public final int hashCode() {
        return this.f46281j;
    }

    public final String toString() {
        return String.valueOf(this.f46281j);
    }
}
