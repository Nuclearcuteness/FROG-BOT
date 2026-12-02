package p380r4;

/* renamed from: r4.n */
/* loaded from: classes3.dex */
public final class C10787n {

    /* renamed from: a */
    public final Integer f45948a;

    public C10787n(Integer num) {
        this.f45948a = num;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C10787n) {
            return this.f45948a.equals(((C10787n) obj).f45948a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f45948a.hashCode() * 31;
    }

    public final String toString() {
        return "Entry(value=" + this.f45948a + ", memoryCacheKey=null)";
    }
}
