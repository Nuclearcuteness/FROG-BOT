package p057G4;

import p414v7.AbstractC11572P;

/* renamed from: G4.j */
/* loaded from: classes3.dex */
public final class C1281j implements InterfaceC1261T {
    public static final C1280i Companion = new C1280i();

    /* renamed from: a */
    public final boolean f4401a;

    public /* synthetic */ C1281j(int i8, boolean z8) {
        if (1 == (i8 & 1)) {
            this.f4401a = z8;
        } else {
            AbstractC11572P.m18854e(i8, 1, C1279h.INSTANCE.getDescriptor());
            throw null;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C1281j) && this.f4401a == ((C1281j) obj).f4401a;
    }

    public final int hashCode() {
        return this.f4401a ? 1231 : 1237;
    }

    public final String toString() {
        return "ConfirmFrame(ok=" + this.f4401a + ")";
    }

    public C1281j(boolean z8) {
        this.f4401a = z8;
    }
}
