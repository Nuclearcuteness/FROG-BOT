package androidx.compose.foundation;

import p000A.C0013n;
import p062H0.AbstractC1368Y;
import p195W6.AbstractC5444k;
import p295i0.AbstractC7737p;
import p415w.C11654Y;

/* loaded from: classes3.dex */
final class HoverableElement extends AbstractC1368Y {

    /* renamed from: m */
    public final C0013n f24321m;

    public HoverableElement(C0013n c0013n) {
        this.f24321m = c0013n;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof HoverableElement) && AbstractC5444k.m9023c(((HoverableElement) obj).f24321m, this.f24321m);
    }

    public final int hashCode() {
        return this.f24321m.hashCode() * 31;
    }

    @Override // p062H0.AbstractC1368Y
    /* renamed from: i */
    public final AbstractC7737p mo2971i() {
        C11654Y c11654y = new C11654Y();
        c11654y.f49372z = this.f24321m;
        return c11654y;
    }

    @Override // p062H0.AbstractC1368Y
    /* renamed from: o */
    public final void mo2972o(AbstractC7737p abstractC7737p) {
        C11654Y c11654y = (C11654Y) abstractC7737p;
        C0013n c0013n = c11654y.f49372z;
        C0013n c0013n2 = this.f24321m;
        if (AbstractC5444k.m9023c(c0013n, c0013n2)) {
            return;
        }
        c11654y.m18886A0();
        c11654y.f49372z = c0013n2;
    }
}
