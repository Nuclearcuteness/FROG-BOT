package p386s1;

import p304j$.util.Objects;

/* renamed from: s1.b */
/* loaded from: classes3.dex */
public final class C10872b {

    /* renamed from: a */
    public final Object f46268a;

    /* renamed from: b */
    public final Object f46269b;

    public C10872b(Object obj, Object obj2) {
        this.f46268a = obj;
        this.f46269b = obj2;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C10872b)) {
            return false;
        }
        C10872b c10872b = (C10872b) obj;
        return Objects.equals(c10872b.f46268a, this.f46268a) && Objects.equals(c10872b.f46269b, this.f46269b);
    }

    public final int hashCode() {
        Object obj = this.f46268a;
        int hashCode = obj == null ? 0 : obj.hashCode();
        Object obj2 = this.f46269b;
        return (obj2 != null ? obj2.hashCode() : 0) ^ hashCode;
    }

    public final String toString() {
        return "Pair{" + this.f46268a + " " + this.f46269b + "}";
    }
}
