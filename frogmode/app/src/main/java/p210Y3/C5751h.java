package p210Y3;

import p395t2.AbstractC10980c;

/* renamed from: Y3.h */
/* loaded from: classes.dex */
public final class C5751h {

    /* renamed from: a */
    public final boolean f22767a;

    /* renamed from: b */
    public final boolean f22768b;

    /* renamed from: c */
    public final boolean f22769c;

    /* renamed from: d */
    public final boolean f22770d;

    public C5751h(boolean z8, boolean z9, boolean z10, boolean z11) {
        this.f22767a = z8;
        this.f22768b = z9;
        this.f22769c = z10;
        this.f22770d = z11;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C5751h)) {
            return false;
        }
        C5751h c5751h = (C5751h) obj;
        return this.f22767a == c5751h.f22767a && this.f22768b == c5751h.f22768b && this.f22769c == c5751h.f22769c && this.f22770d == c5751h.f22770d;
    }

    public final int hashCode() {
        return AbstractC10980c.m17930l(this.f22770d) + ((AbstractC10980c.m17930l(this.f22769c) + ((AbstractC10980c.m17930l(this.f22768b) + (AbstractC10980c.m17930l(this.f22767a) * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "NetworkState(isConnected=" + this.f22767a + ", isValidated=" + this.f22768b + ", isMetered=" + this.f22769c + ", isNotRoaming=" + this.f22770d + ')';
    }
}
