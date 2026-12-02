package p137Q0;

import p195W6.AbstractC5444k;

/* renamed from: Q0.y */
/* loaded from: classes.dex */
public final class C3644y {

    /* renamed from: a */
    public final C3643x f13209a;

    /* renamed from: b */
    public final C3642w f13210b;

    public C3644y(C3643x c3643x, C3642w c3642w) {
        this.f13209a = c3643x;
        this.f13210b = c3642w;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3644y)) {
            return false;
        }
        C3644y c3644y = (C3644y) obj;
        return AbstractC5444k.m9023c(this.f13210b, c3644y.f13210b) && AbstractC5444k.m9023c(this.f13209a, c3644y.f13209a);
    }

    public final int hashCode() {
        C3643x c3643x = this.f13209a;
        int hashCode = (c3643x != null ? c3643x.hashCode() : 0) * 31;
        C3642w c3642w = this.f13210b;
        return hashCode + (c3642w != null ? c3642w.hashCode() : 0);
    }

    public final String toString() {
        return "PlatformTextStyle(spanStyle=" + this.f13209a + ", paragraphSyle=" + this.f13210b + ')';
    }
}
