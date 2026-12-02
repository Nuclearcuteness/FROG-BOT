package p241b7;

import p204X6.InterfaceC5668a;
import p213Y6.AbstractC5779a;

/* renamed from: b7.d */
/* loaded from: classes.dex */
public class C6432d implements Iterable, InterfaceC5668a {

    /* renamed from: m */
    public final int f25935m;

    /* renamed from: n */
    public final int f25936n;

    /* renamed from: o */
    public final int f25937o;

    public C6432d(int i8, int i9, int i10) {
        if (i10 == 0) {
            throw new IllegalArgumentException("Step must be non-zero.");
        }
        if (i10 == Integer.MIN_VALUE) {
            throw new IllegalArgumentException("Step must be greater than Int.MIN_VALUE to avoid overflow on negation.");
        }
        this.f25935m = i8;
        this.f25936n = AbstractC5779a.m9606z(i8, i9, i10);
        this.f25937o = i10;
    }

    @Override // java.lang.Iterable
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C6433e iterator() {
        return new C6433e(this.f25935m, this.f25936n, this.f25937o);
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof C6432d)) {
            return false;
        }
        if (isEmpty() && ((C6432d) obj).isEmpty()) {
            return true;
        }
        C6432d c6432d = (C6432d) obj;
        return this.f25935m == c6432d.f25935m && this.f25936n == c6432d.f25936n && this.f25937o == c6432d.f25937o;
    }

    public int hashCode() {
        if (isEmpty()) {
            return -1;
        }
        return (((this.f25935m * 31) + this.f25936n) * 31) + this.f25937o;
    }

    public boolean isEmpty() {
        int i8 = this.f25937o;
        int i9 = this.f25936n;
        int i10 = this.f25935m;
        return i8 > 0 ? i10 > i9 : i10 < i9;
    }

    public String toString() {
        StringBuilder sb;
        int i8 = this.f25936n;
        int i9 = this.f25935m;
        int i10 = this.f25937o;
        if (i10 > 0) {
            sb = new StringBuilder();
            sb.append(i9);
            sb.append("..");
            sb.append(i8);
            sb.append(" step ");
            sb.append(i10);
        } else {
            sb = new StringBuilder();
            sb.append(i9);
            sb.append(" downTo ");
            sb.append(i8);
            sb.append(" step ");
            sb.append(-i10);
        }
        return sb.toString();
    }
}
