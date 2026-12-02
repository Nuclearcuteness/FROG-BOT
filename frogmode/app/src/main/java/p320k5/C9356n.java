package p320k5;

import p271f3.AbstractC7166j;

/* renamed from: k5.n */
/* loaded from: classes3.dex */
public final class C9356n {

    /* renamed from: a */
    public final C9277f f39451a;

    /* renamed from: b */
    public final boolean f39452b;

    public C9356n(C9277f c9277f, boolean z8) {
        this.f39451a = c9277f;
        this.f39452b = z8;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C9356n)) {
            return false;
        }
        C9356n c9356n = (C9356n) obj;
        return this.f39451a.equals(c9356n.f39451a) && this.f39452b == c9356n.f39452b;
    }

    public final int hashCode() {
        return (this.f39451a.hashCode() * 31) + (this.f39452b ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("CachedPostMedia(media=");
        sb.append(this.f39451a);
        sb.append(", fromDetail=");
        return AbstractC7166j.m12520n(")", sb, this.f39452b);
    }
}
