package p320k5;

import p195W6.AbstractC5444k;

/* renamed from: k5.n4 */
/* loaded from: classes3.dex */
public final class C9361n4 {

    /* renamed from: a */
    public final String f39478a;

    /* renamed from: b */
    public final boolean f39479b;

    public C9361n4(String str, boolean z8) {
        this.f39478a = str;
        this.f39479b = z8;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C9361n4)) {
            return false;
        }
        C9361n4 c9361n4 = (C9361n4) obj;
        return AbstractC5444k.m9023c(this.f39478a, c9361n4.f39478a) && this.f39479b == c9361n4.f39479b;
    }

    public final int hashCode() {
        return (this.f39478a.hashCode() * 31) + (this.f39479b ? 1231 : 1237);
    }

    public final String toString() {
        return "CachedPlaylist(text=" + this.f39478a + ", fresh=" + this.f39479b + ")";
    }
}
