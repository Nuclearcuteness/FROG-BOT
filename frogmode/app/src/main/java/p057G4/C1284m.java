package p057G4;

import p136P7.C3591m;
import p195W6.AbstractC5444k;
import p414v7.AbstractC11572P;

/* renamed from: G4.m */
/* loaded from: classes3.dex */
public final class C1284m implements InterfaceC1261T {
    public static final C1283l Companion = new C1283l();

    /* renamed from: a */
    public final C3591m f4402a;

    /* renamed from: b */
    public final C3591m f4403b;

    public /* synthetic */ C1284m(int i8, C3591m c3591m, C3591m c3591m2) {
        if (3 != (i8 & 3)) {
            AbstractC11572P.m18854e(i8, 3, C1282k.INSTANCE.getDescriptor());
            throw null;
        }
        this.f4402a = c3591m;
        this.f4403b = c3591m2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1284m)) {
            return false;
        }
        C1284m c1284m = (C1284m) obj;
        return AbstractC5444k.m9023c(this.f4402a, c1284m.f4402a) && AbstractC5444k.m9023c(this.f4403b, c1284m.f4403b);
    }

    public final int hashCode() {
        return this.f4403b.hashCode() + (this.f4402a.hashCode() * 31);
    }

    public final String toString() {
        return "CredentialFrame(iv=" + this.f4402a + ", ciphertext=" + this.f4403b + ")";
    }

    public C1284m(C3591m c3591m, C3591m c3591m2) {
        this.f4402a = c3591m;
        this.f4403b = c3591m2;
    }
}
