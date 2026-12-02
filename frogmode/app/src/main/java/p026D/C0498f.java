package p026D;

/* renamed from: D.f */
/* loaded from: classes3.dex */
public final class C0498f {

    /* renamed from: a */
    public final long f1761a;

    public final boolean equals(Object obj) {
        if (obj instanceof C0498f) {
            return this.f1761a == ((C0498f) obj).f1761a;
        }
        return false;
    }

    public final int hashCode() {
        long j8 = this.f1761a;
        return (int) (j8 ^ (j8 >>> 32));
    }

    public final String toString() {
        return "GridItemSpan(packedValue=" + this.f1761a + ')';
    }
}
