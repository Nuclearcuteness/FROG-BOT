package p320k5;

import p008B.AbstractC0203L;

/* renamed from: k5.e */
/* loaded from: classes3.dex */
public final class C9267e {

    /* renamed from: a */
    public final int f39065a;

    /* renamed from: b */
    public final int f39066b;

    public C9267e(int i8, int i9) {
        this.f39065a = i8;
        this.f39066b = i9;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C9267e)) {
            return false;
        }
        C9267e c9267e = (C9267e) obj;
        return this.f39065a == c9267e.f39065a && this.f39066b == c9267e.f39066b;
    }

    public final int hashCode() {
        return (this.f39065a * 31) + this.f39066b;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("AdultMediaDimensions(width=");
        sb.append(this.f39065a);
        sb.append(", height=");
        return AbstractC0203L.m514o(sb, this.f39066b, ")");
    }
}
