package p091K4;

import p195W6.AbstractC5444k;

/* renamed from: K4.H */
/* loaded from: classes3.dex */
public final class C2091H {

    /* renamed from: a */
    public final C2077G f7585a;

    /* renamed from: b */
    public final boolean f7586b;

    public C2091H(C2077G c2077g, boolean z8) {
        this.f7585a = c2077g;
        this.f7586b = z8;
    }

    /* renamed from: a */
    public final C2077G m4248a() {
        return this.f7585a;
    }

    /* renamed from: b */
    public final boolean m4249b() {
        return this.f7586b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2091H)) {
            return false;
        }
        C2091H c2091h = (C2091H) obj;
        return AbstractC5444k.m9023c(this.f7585a, c2091h.f7585a) && this.f7586b == c2091h.f7586b;
    }

    public final int hashCode() {
        C2077G c2077g = this.f7585a;
        return ((c2077g == null ? 0 : c2077g.hashCode()) * 31) + (this.f7586b ? 1231 : 1237);
    }

    public final String toString() {
        return "BootstrapAttempt(bootstrap=" + this.f7585a + ", stale=" + this.f7586b + ")";
    }
}
