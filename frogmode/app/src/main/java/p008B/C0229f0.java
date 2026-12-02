package p008B;

import p188W.AbstractC5147m;

/* renamed from: B.f0 */
/* loaded from: classes.dex */
public final class C0229f0 {

    /* renamed from: a */
    public final int f787a;

    /* renamed from: b */
    public final int f788b;

    /* renamed from: c */
    public final int f789c;

    /* renamed from: d */
    public final int f790d;

    public C0229f0(int i8, int i9, int i10, int i11) {
        this.f787a = i8;
        this.f788b = i9;
        this.f789c = i10;
        this.f790d = i11;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0229f0)) {
            return false;
        }
        C0229f0 c0229f0 = (C0229f0) obj;
        return this.f787a == c0229f0.f787a && this.f788b == c0229f0.f788b && this.f789c == c0229f0.f789c && this.f790d == c0229f0.f790d;
    }

    public final int hashCode() {
        return (((((this.f787a * 31) + this.f788b) * 31) + this.f789c) * 31) + this.f790d;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("InsetsValues(left=");
        sb.append(this.f787a);
        sb.append(", top=");
        sb.append(this.f788b);
        sb.append(", right=");
        sb.append(this.f789c);
        sb.append(", bottom=");
        return AbstractC5147m.m8446q(sb, this.f790d, ')');
    }
}
