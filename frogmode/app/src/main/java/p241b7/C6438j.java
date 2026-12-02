package p241b7;

/* renamed from: b7.j */
/* loaded from: classes3.dex */
public final class C6438j extends AbstractC6435g {

    /* renamed from: p */
    public static final C6438j f25963p = new C6438j(1, 0);

    public C6438j(long j8, long j9) {
        super(j8, j9);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C6438j)) {
            return false;
        }
        if (isEmpty() && ((C6438j) obj).isEmpty()) {
            return true;
        }
        C6438j c6438j = (C6438j) obj;
        if (this.f25943m == c6438j.f25943m) {
            return this.f25944n == c6438j.f25944n;
        }
        return false;
    }

    public final int hashCode() {
        if (isEmpty()) {
            return -1;
        }
        long j8 = this.f25943m;
        long j9 = 31 * (j8 ^ (j8 >>> 32));
        long j10 = this.f25944n;
        return (int) (j9 + (j10 ^ (j10 >>> 32)));
    }

    public final boolean isEmpty() {
        return this.f25943m > this.f25944n;
    }

    /* renamed from: j */
    public final boolean m11051j(long j8) {
        return this.f25943m <= j8 && j8 <= this.f25944n;
    }

    public final String toString() {
        return this.f25943m + ".." + this.f25944n;
    }
}
