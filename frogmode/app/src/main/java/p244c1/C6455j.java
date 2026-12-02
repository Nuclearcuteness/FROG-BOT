package p244c1;

import p129P.AbstractC3489c;
import p188W.AbstractC5147m;

/* renamed from: c1.j */
/* loaded from: classes3.dex */
public final class C6455j {

    /* renamed from: e */
    public static final C6455j f25993e = new C6455j(0, 0, 0, 0);

    /* renamed from: a */
    public final int f25994a;

    /* renamed from: b */
    public final int f25995b;

    /* renamed from: c */
    public final int f25996c;

    /* renamed from: d */
    public final int f25997d;

    public C6455j(int i8, int i9, int i10, int i11) {
        this.f25994a = i8;
        this.f25995b = i9;
        this.f25996c = i10;
        this.f25997d = i11;
    }

    /* renamed from: a */
    public final int m11112a() {
        return this.f25997d - this.f25995b;
    }

    /* renamed from: b */
    public final long m11113b() {
        return AbstractC3489c.m6465j(this.f25994a, this.f25995b);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C6455j)) {
            return false;
        }
        C6455j c6455j = (C6455j) obj;
        return this.f25994a == c6455j.f25994a && this.f25995b == c6455j.f25995b && this.f25996c == c6455j.f25996c && this.f25997d == c6455j.f25997d;
    }

    public final int hashCode() {
        return (((((this.f25994a * 31) + this.f25995b) * 31) + this.f25996c) * 31) + this.f25997d;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("IntRect.fromLTRB(");
        sb.append(this.f25994a);
        sb.append(", ");
        sb.append(this.f25995b);
        sb.append(", ");
        sb.append(this.f25996c);
        sb.append(", ");
        return AbstractC5147m.m8446q(sb, this.f25997d, ')');
    }
}
