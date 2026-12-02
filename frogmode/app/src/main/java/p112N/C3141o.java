package p112N;

import p195W6.AbstractC5444k;

/* renamed from: N.o */
/* loaded from: classes3.dex */
public final class C3141o {

    /* renamed from: a */
    public final C3140n f11248a;

    /* renamed from: b */
    public final C3140n f11249b;

    /* renamed from: c */
    public final boolean f11250c;

    public C3141o(C3140n c3140n, C3140n c3140n2, boolean z8) {
        this.f11248a = c3140n;
        this.f11249b = c3140n2;
        this.f11250c = z8;
    }

    /* renamed from: a */
    public static C3141o m5534a(C3141o c3141o, C3140n c3140n, C3140n c3140n2, boolean z8, int i8) {
        if ((i8 & 1) != 0) {
            c3140n = c3141o.f11248a;
        }
        if ((i8 & 2) != 0) {
            c3140n2 = c3141o.f11249b;
        }
        c3141o.getClass();
        return new C3141o(c3140n, c3140n2, z8);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3141o)) {
            return false;
        }
        C3141o c3141o = (C3141o) obj;
        return AbstractC5444k.m9023c(this.f11248a, c3141o.f11248a) && AbstractC5444k.m9023c(this.f11249b, c3141o.f11249b) && this.f11250c == c3141o.f11250c;
    }

    public final int hashCode() {
        return ((this.f11249b.hashCode() + (this.f11248a.hashCode() * 31)) * 31) + (this.f11250c ? 1231 : 1237);
    }

    public final String toString() {
        return "Selection(start=" + this.f11248a + ", end=" + this.f11249b + ", handlesCrossed=" + this.f11250c + ')';
    }
}
