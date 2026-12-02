package p166T3;

/* renamed from: T3.s */
/* loaded from: classes.dex */
public final class C4518s extends AbstractC4519t {

    /* renamed from: a */
    public final C4508i f17471a = C4508i.f17452b;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C4518s.class != obj.getClass()) {
            return false;
        }
        return this.f17471a.equals(((C4518s) obj).f17471a);
    }

    public final int hashCode() {
        return this.f17471a.hashCode() + (C4518s.class.getName().hashCode() * 31);
    }

    public final String toString() {
        return "Success {mOutputData=" + this.f17471a + '}';
    }
}
