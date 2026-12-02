package p304j$.util;

/* loaded from: classes2.dex */
public final class Optional<T> {

    /* renamed from: b */
    public static final Optional f36405b = new Optional();

    /* renamed from: a */
    public final Object f36406a;

    public Optional() {
        this.f36406a = null;
    }

    public Optional(Object obj) {
        this.f36406a = Objects.requireNonNull(obj);
    }

    public T orElse(T t4) {
        T t6 = (T) this.f36406a;
        return t6 != null ? t6 : t4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof Optional) {
            return Objects.equals(this.f36406a, ((Optional) obj).f36406a);
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hashCode(this.f36406a);
    }

    public final String toString() {
        Object obj = this.f36406a;
        if (obj != null) {
            return String.format("Optional[%s]", obj);
        }
        return "Optional.empty";
    }
}
