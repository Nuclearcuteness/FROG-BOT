package androidx.compose.foundation.selection;

import p000A.C0013n;
import p061H.C1344d;
import p062H0.AbstractC1368Y;
import p062H0.AbstractC1382g;
import p121O0.C3220h;
import p186V6.InterfaceC5042c;
import p195W6.AbstractC5444k;
import p295i0.AbstractC7737p;

/* loaded from: classes3.dex */
final class ToggleableElement extends AbstractC1368Y {

    /* renamed from: m */
    public final boolean f24445m;

    /* renamed from: n */
    public final C0013n f24446n;

    /* renamed from: o */
    public final boolean f24447o;

    /* renamed from: p */
    public final C3220h f24448p;

    /* renamed from: q */
    public final InterfaceC5042c f24449q;

    public ToggleableElement(boolean z8, C0013n c0013n, boolean z9, C3220h c3220h, InterfaceC5042c interfaceC5042c) {
        this.f24445m = z8;
        this.f24446n = c0013n;
        this.f24447o = z9;
        this.f24448p = c3220h;
        this.f24449q = interfaceC5042c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || ToggleableElement.class != obj.getClass()) {
            return false;
        }
        ToggleableElement toggleableElement = (ToggleableElement) obj;
        return this.f24445m == toggleableElement.f24445m && AbstractC5444k.m9023c(this.f24446n, toggleableElement.f24446n) && this.f24447o == toggleableElement.f24447o && this.f24448p.equals(toggleableElement.f24448p) && this.f24449q == toggleableElement.f24449q;
    }

    public final int hashCode() {
        int i8 = (this.f24445m ? 1231 : 1237) * 31;
        C0013n c0013n = this.f24446n;
        return this.f24449q.hashCode() + ((((((i8 + (c0013n != null ? c0013n.hashCode() : 0)) * 961) + (this.f24447o ? 1231 : 1237)) * 31) + this.f24448p.f11591a) * 31);
    }

    @Override // p062H0.AbstractC1368Y
    /* renamed from: i */
    public final AbstractC7737p mo2971i() {
        C3220h c3220h = this.f24448p;
        return new C1344d(this.f24445m, this.f24446n, this.f24447o, c3220h, this.f24449q);
    }

    @Override // p062H0.AbstractC1368Y
    /* renamed from: o */
    public final void mo2972o(AbstractC7737p abstractC7737p) {
        C1344d c1344d = (C1344d) abstractC7737p;
        boolean z8 = c1344d.f4630T;
        boolean z9 = this.f24445m;
        if (z8 != z9) {
            c1344d.f4630T = z9;
            AbstractC1382g.m3011l(c1344d);
        }
        c1344d.f4631U = this.f24449q;
        c1344d.m18894F0(this.f24446n, null, this.f24447o, null, this.f24448p, c1344d.f4632V);
    }
}
