package p038E3;

import p008B.AbstractC0203L;

/* renamed from: E3.a */
/* loaded from: classes3.dex */
public final class C0765a {

    /* renamed from: a */
    public int f2682a;

    /* renamed from: b */
    public int f2683b;

    /* renamed from: c */
    public int f2684c;

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (!(obj instanceof C0765a)) {
                return false;
            }
            C0765a c0765a = (C0765a) obj;
            int i8 = this.f2682a;
            if (i8 != c0765a.f2682a) {
                return false;
            }
            if (i8 != 8 || Math.abs(this.f2684c - this.f2683b) != 1 || this.f2684c != c0765a.f2683b || this.f2683b != c0765a.f2684c) {
                return this.f2684c == c0765a.f2684c && this.f2683b == c0765a.f2683b;
            }
        }
        return true;
    }

    public final int hashCode() {
        return (((this.f2682a * 31) + this.f2683b) * 31) + this.f2684c;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append("[");
        int i8 = this.f2682a;
        sb.append(i8 != 1 ? i8 != 2 ? i8 != 4 ? i8 != 8 ? "??" : "mv" : "up" : "rm" : "add");
        sb.append(",s:");
        sb.append(this.f2683b);
        sb.append("c:");
        return AbstractC0203L.m514o(sb, this.f2684c, ",p:null]");
    }
}
