package androidx.compose.foundation.lazy.layout;

import p035E.C0688j0;
import p035E.InterfaceC0680f0;
import p062H0.AbstractC1368Y;
import p062H0.AbstractC1382g;
import p195W6.AbstractC5444k;
import p249c7.InterfaceC6564c;
import p295i0.AbstractC7737p;
import p395t2.AbstractC10980c;
import p432y.EnumC11999d0;

/* loaded from: classes.dex */
final class LazyLayoutSemanticsModifier extends AbstractC1368Y {

    /* renamed from: m */
    public final InterfaceC6564c f24417m;

    /* renamed from: n */
    public final InterfaceC0680f0 f24418n;

    /* renamed from: o */
    public final EnumC11999d0 f24419o;

    /* renamed from: p */
    public final boolean f24420p;

    /* renamed from: q */
    public final boolean f24421q;

    public LazyLayoutSemanticsModifier(InterfaceC6564c interfaceC6564c, InterfaceC0680f0 interfaceC0680f0, EnumC11999d0 enumC11999d0, boolean z8, boolean z9) {
        this.f24417m = interfaceC6564c;
        this.f24418n = interfaceC0680f0;
        this.f24419o = enumC11999d0;
        this.f24420p = z8;
        this.f24421q = z9;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LazyLayoutSemanticsModifier)) {
            return false;
        }
        LazyLayoutSemanticsModifier lazyLayoutSemanticsModifier = (LazyLayoutSemanticsModifier) obj;
        return this.f24417m == lazyLayoutSemanticsModifier.f24417m && AbstractC5444k.m9023c(this.f24418n, lazyLayoutSemanticsModifier.f24418n) && this.f24419o == lazyLayoutSemanticsModifier.f24419o && this.f24420p == lazyLayoutSemanticsModifier.f24420p && this.f24421q == lazyLayoutSemanticsModifier.f24421q;
    }

    public final int hashCode() {
        return AbstractC10980c.m17930l(this.f24421q) + ((AbstractC10980c.m17930l(this.f24420p) + ((this.f24419o.hashCode() + ((this.f24418n.hashCode() + (this.f24417m.hashCode() * 31)) * 31)) * 31)) * 31);
    }

    @Override // p062H0.AbstractC1368Y
    /* renamed from: i */
    public final AbstractC7737p mo2971i() {
        return new C0688j0(this.f24417m, this.f24418n, this.f24419o, this.f24420p, this.f24421q);
    }

    @Override // p062H0.AbstractC1368Y
    /* renamed from: o */
    public final void mo2972o(AbstractC7737p abstractC7737p) {
        C0688j0 c0688j0 = (C0688j0) abstractC7737p;
        c0688j0.f2423z = this.f24417m;
        c0688j0.f2416A = this.f24418n;
        EnumC11999d0 enumC11999d0 = c0688j0.f2417B;
        EnumC11999d0 enumC11999d02 = this.f24419o;
        if (enumC11999d0 != enumC11999d02) {
            c0688j0.f2417B = enumC11999d02;
            AbstractC1382g.m3011l(c0688j0);
        }
        boolean z8 = c0688j0.f2418C;
        boolean z9 = this.f24420p;
        boolean z10 = this.f24421q;
        if (z8 == z9 && c0688j0.f2419D == z10) {
            return;
        }
        c0688j0.f2418C = z9;
        c0688j0.f2419D = z10;
        c0688j0.m1549y0();
        AbstractC1382g.m3011l(c0688j0);
    }
}
