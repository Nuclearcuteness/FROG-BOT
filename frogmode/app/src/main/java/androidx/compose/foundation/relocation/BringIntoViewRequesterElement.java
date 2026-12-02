package androidx.compose.foundation.relocation;

import p052G.C1168c;
import p052G.C1169d;
import p062H0.AbstractC1368Y;
import p195W6.AbstractC5444k;
import p295i0.AbstractC7737p;

/* loaded from: classes3.dex */
final class BringIntoViewRequesterElement extends AbstractC1368Y {

    /* renamed from: m */
    public final C1168c f24438m;

    public BringIntoViewRequesterElement(C1168c c1168c) {
        this.f24438m = c1168c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof BringIntoViewRequesterElement) {
            return AbstractC5444k.m9023c(this.f24438m, ((BringIntoViewRequesterElement) obj).f24438m);
        }
        return false;
    }

    public final int hashCode() {
        return this.f24438m.hashCode();
    }

    @Override // p062H0.AbstractC1368Y
    /* renamed from: i */
    public final AbstractC7737p mo2971i() {
        C1169d c1169d = new C1169d();
        c1169d.f3988z = this.f24438m;
        return c1169d;
    }

    @Override // p062H0.AbstractC1368Y
    /* renamed from: o */
    public final void mo2972o(AbstractC7737p abstractC7737p) {
        C1169d c1169d = (C1169d) abstractC7737p;
        C1168c c1168c = c1169d.f3988z;
        if (c1168c != null) {
            c1168c.f3987a.m9513m(c1169d);
        }
        C1168c c1168c2 = this.f24438m;
        if (c1168c2 != null) {
            c1168c2.f3987a.m9502b(c1169d);
        }
        c1169d.f3988z = c1168c2;
    }
}
