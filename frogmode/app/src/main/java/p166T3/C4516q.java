package p166T3;

/* renamed from: T3.q */
/* loaded from: classes3.dex */
public final class C4516q extends AbstractC4519t {

    /* renamed from: a */
    public final C4508i f17470a;

    public C4516q(C4508i c4508i) {
        this.f17470a = c4508i;
    }

    /* renamed from: b */
    public final C4508i m7570b() {
        return this.f17470a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C4516q.class != obj.getClass()) {
            return false;
        }
        return this.f17470a.equals(((C4516q) obj).f17470a);
    }

    public final int hashCode() {
        return this.f17470a.hashCode() + (C4516q.class.getName().hashCode() * 31);
    }

    public final String toString() {
        return "Failure {mOutputData=" + this.f17470a + '}';
    }

    public C4516q() {
        this(C4508i.f17452b);
    }
}
