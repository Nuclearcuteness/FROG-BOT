package p241b7;

/* renamed from: b7.f */
/* loaded from: classes.dex */
public final class C6434f extends C6432d {

    /* renamed from: p */
    public static final C6434f f25942p = new C6434f(1, 0, 1);

    public C6434f(int i8) {
        super(0, i8, 1);
    }

    @Override // p241b7.C6432d
    public final boolean equals(Object obj) {
        if (!(obj instanceof C6434f)) {
            return false;
        }
        if (isEmpty() && ((C6434f) obj).isEmpty()) {
            return true;
        }
        C6434f c6434f = (C6434f) obj;
        if (this.f25935m == c6434f.f25935m) {
            return this.f25936n == c6434f.f25936n;
        }
        return false;
    }

    /* renamed from: h */
    public final boolean m11008h(int i8) {
        return this.f25935m <= i8 && i8 <= this.f25936n;
    }

    @Override // p241b7.C6432d
    public final int hashCode() {
        if (isEmpty()) {
            return -1;
        }
        return (this.f25935m * 31) + this.f25936n;
    }

    @Override // p241b7.C6432d
    public final boolean isEmpty() {
        return this.f25935m > this.f25936n;
    }

    @Override // p241b7.C6432d
    public final String toString() {
        return this.f25935m + ".." + this.f25936n;
    }
}
