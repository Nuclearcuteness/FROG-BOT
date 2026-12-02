package androidx.compose.foundation;

import p000A.C0013n;
import p062H0.AbstractC1368Y;
import p195W6.AbstractC5444k;
import p295i0.AbstractC7737p;
import p415w.C11645O;

/* loaded from: classes3.dex */
final class FocusableElement extends AbstractC1368Y {

    /* renamed from: m */
    public final C0013n f24319m;

    public FocusableElement(C0013n c0013n) {
        this.f24319m = c0013n;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof FocusableElement) {
            return AbstractC5444k.m9023c(this.f24319m, ((FocusableElement) obj).f24319m);
        }
        return false;
    }

    public final int hashCode() {
        C0013n c0013n = this.f24319m;
        if (c0013n != null) {
            return c0013n.hashCode();
        }
        return 0;
    }

    @Override // p062H0.AbstractC1368Y
    /* renamed from: i */
    public final AbstractC7737p mo2971i() {
        return new C11645O(this.f24319m);
    }

    @Override // p062H0.AbstractC1368Y
    /* renamed from: o */
    public final void mo2972o(AbstractC7737p abstractC7737p) {
        ((C11645O) abstractC7737p).m18881B0(this.f24319m);
    }
}
