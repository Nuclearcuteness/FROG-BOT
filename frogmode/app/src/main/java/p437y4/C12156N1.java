package p437y4;

/* renamed from: y4.N1 */
/* loaded from: classes3.dex */
public final class C12156N1 {

    /* renamed from: a */
    public final long f51276a;

    /* renamed from: b */
    public final EnumC12162P1 f51277b;

    public C12156N1(long j8, EnumC12162P1 enumC12162P1) {
        this.f51276a = j8;
        this.f51277b = enumC12162P1;
    }

    /* renamed from: a */
    public final long m19374a() {
        return this.f51276a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C12156N1)) {
            return false;
        }
        C12156N1 c12156n1 = (C12156N1) obj;
        return this.f51276a == c12156n1.f51276a && this.f51277b == c12156n1.f51277b;
    }

    public final int hashCode() {
        long j8 = this.f51276a;
        return this.f51277b.hashCode() + (((int) (j8 ^ (j8 >>> 32))) * 31);
    }

    public final String toString() {
        return "EpisodeCooldown(untilMs=" + this.f51276a + ", kind=" + this.f51277b + ")";
    }
}
