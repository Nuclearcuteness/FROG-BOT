package p091K4;

import p271f3.AbstractC7166j;

/* renamed from: K4.n0 */
/* loaded from: classes3.dex */
public final class C2532n0 {

    /* renamed from: a */
    public final int f9132a;

    /* renamed from: b */
    public final int f9133b;

    /* renamed from: c */
    public final boolean f9134c;

    public C2532n0(int i8, int i9, boolean z8) {
        this.f9132a = i8;
        this.f9133b = i9;
        this.f9134c = z8;
    }

    /* renamed from: a */
    public final int m4755a() {
        return this.f9132a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2532n0)) {
            return false;
        }
        C2532n0 c2532n0 = (C2532n0) obj;
        return this.f9132a == c2532n0.f9132a && this.f9133b == c2532n0.f9133b && this.f9134c == c2532n0.f9134c;
    }

    public final int hashCode() {
        return (((this.f9132a * 31) + this.f9133b) * 31) + (this.f9134c ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Episode(id=");
        sb.append(this.f9132a);
        sb.append(", number=");
        sb.append(this.f9133b);
        sb.append(", filler=");
        return AbstractC7166j.m12520n(")", sb, this.f9134c);
    }
}
