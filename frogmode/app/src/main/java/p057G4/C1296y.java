package p057G4;

import p136P7.C3591m;
import p195W6.AbstractC5444k;
import p414v7.AbstractC11572P;

/* renamed from: G4.y */
/* loaded from: classes3.dex */
public final class C1296y implements InterfaceC1261T {
    public static final C1295x Companion = new C1295x();

    /* renamed from: a */
    public final C3591m f4431a;

    /* renamed from: b */
    public final C3591m f4432b;

    public /* synthetic */ C1296y(int i8, C3591m c3591m, C3591m c3591m2) {
        if (3 != (i8 & 3)) {
            AbstractC11572P.m18854e(i8, 3, C1294w.INSTANCE.getDescriptor());
            throw null;
        }
        this.f4431a = c3591m;
        this.f4432b = c3591m2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1296y)) {
            return false;
        }
        C1296y c1296y = (C1296y) obj;
        return AbstractC5444k.m9023c(this.f4431a, c1296y.f4431a) && AbstractC5444k.m9023c(this.f4432b, c1296y.f4432b);
    }

    public final int hashCode() {
        return this.f4432b.hashCode() + (this.f4431a.hashCode() * 31);
    }

    public final String toString() {
        return "OpenFrame(key=" + this.f4431a + ", nonce=" + this.f4432b + ")";
    }

    public C1296y(C3591m c3591m, C3591m c3591m2) {
        this.f4431a = c3591m;
        this.f4432b = c3591m2;
    }
}
