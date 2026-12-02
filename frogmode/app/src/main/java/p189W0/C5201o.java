package p189W0;

/* renamed from: W0.o */
/* loaded from: classes.dex */
public final class C5201o {

    /* renamed from: a */
    public final int f20947a;

    /* renamed from: a */
    public static String m8688a(int i8) {
        return i8 == -1 ? "Unspecified" : i8 == 0 ? "None" : i8 == 1 ? "Characters" : i8 == 2 ? "Words" : i8 == 3 ? "Sentences" : "Invalid";
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C5201o) {
            return this.f20947a == ((C5201o) obj).f20947a;
        }
        return false;
    }

    public final int hashCode() {
        return this.f20947a;
    }

    public final String toString() {
        return m8688a(this.f20947a);
    }
}
