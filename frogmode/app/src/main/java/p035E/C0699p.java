package p035E;

import p188W.AbstractC5147m;

/* renamed from: E.p */
/* loaded from: classes.dex */
public final class C0699p {

    /* renamed from: a */
    public final int f2460a;

    /* renamed from: b */
    public final int f2461b;

    public C0699p(int i8, int i9) {
        this.f2460a = i8;
        this.f2461b = i9;
        if (i8 < 0) {
            throw new IllegalArgumentException("negative start index");
        }
        if (i9 < i8) {
            throw new IllegalArgumentException("end index greater than start");
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0699p)) {
            return false;
        }
        C0699p c0699p = (C0699p) obj;
        return this.f2460a == c0699p.f2460a && this.f2461b == c0699p.f2461b;
    }

    public final int hashCode() {
        return (this.f2460a * 31) + this.f2461b;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Interval(start=");
        sb.append(this.f2460a);
        sb.append(", end=");
        return AbstractC5147m.m8446q(sb, this.f2461b, ')');
    }
}
