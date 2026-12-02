package p189W0;

/* renamed from: W0.m */
/* loaded from: classes.dex */
public final class C5199m {

    /* renamed from: a */
    public final int f20939a;

    /* renamed from: a */
    public static String m8687a(int i8) {
        return i8 == -1 ? "Unspecified" : i8 == 0 ? "None" : i8 == 1 ? "Default" : i8 == 2 ? "Go" : i8 == 3 ? "Search" : i8 == 4 ? "Send" : i8 == 5 ? "Previous" : i8 == 6 ? "Next" : i8 == 7 ? "Done" : "Invalid";
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C5199m) {
            return this.f20939a == ((C5199m) obj).f20939a;
        }
        return false;
    }

    public final int hashCode() {
        return this.f20939a;
    }

    public final String toString() {
        return m8687a(this.f20939a);
    }
}
