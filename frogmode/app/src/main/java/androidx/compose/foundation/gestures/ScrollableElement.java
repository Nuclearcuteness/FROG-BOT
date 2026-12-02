package androidx.compose.foundation.gestures;

import p000A.C0013n;
import p062H0.AbstractC1368Y;
import p062H0.AbstractC1382g;
import p195W6.AbstractC5444k;
import p295i0.AbstractC7737p;
import p395t2.AbstractC10980c;
import p415w.InterfaceC11693s0;
import p432y.C11943C0;
import p432y.C11959K0;
import p432y.C12001e;
import p432y.C12019k;
import p432y.EnumC11999d0;
import p432y.InterfaceC11945D0;
import p432y.InterfaceC11990a0;
import p432y.InterfaceC11998d;

/* loaded from: classes.dex */
final class ScrollableElement extends AbstractC1368Y {

    /* renamed from: m */
    public final InterfaceC11945D0 f24360m;

    /* renamed from: n */
    public final EnumC11999d0 f24361n;

    /* renamed from: o */
    public final InterfaceC11693s0 f24362o;

    /* renamed from: p */
    public final boolean f24363p;

    /* renamed from: q */
    public final boolean f24364q;

    /* renamed from: r */
    public final InterfaceC11990a0 f24365r;

    /* renamed from: s */
    public final C0013n f24366s;

    /* renamed from: t */
    public final InterfaceC11998d f24367t;

    public ScrollableElement(C0013n c0013n, InterfaceC11693s0 interfaceC11693s0, InterfaceC11998d interfaceC11998d, InterfaceC11990a0 interfaceC11990a0, EnumC11999d0 enumC11999d0, InterfaceC11945D0 interfaceC11945D0, boolean z8, boolean z9) {
        this.f24360m = interfaceC11945D0;
        this.f24361n = enumC11999d0;
        this.f24362o = interfaceC11693s0;
        this.f24363p = z8;
        this.f24364q = z9;
        this.f24365r = interfaceC11990a0;
        this.f24366s = c0013n;
        this.f24367t = interfaceC11998d;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ScrollableElement)) {
            return false;
        }
        ScrollableElement scrollableElement = (ScrollableElement) obj;
        return AbstractC5444k.m9023c(this.f24360m, scrollableElement.f24360m) && this.f24361n == scrollableElement.f24361n && AbstractC5444k.m9023c(this.f24362o, scrollableElement.f24362o) && this.f24363p == scrollableElement.f24363p && this.f24364q == scrollableElement.f24364q && AbstractC5444k.m9023c(this.f24365r, scrollableElement.f24365r) && AbstractC5444k.m9023c(this.f24366s, scrollableElement.f24366s) && AbstractC5444k.m9023c(this.f24367t, scrollableElement.f24367t);
    }

    public final int hashCode() {
        int hashCode = (this.f24361n.hashCode() + (this.f24360m.hashCode() * 31)) * 31;
        InterfaceC11693s0 interfaceC11693s0 = this.f24362o;
        int m17930l = (AbstractC10980c.m17930l(this.f24364q) + ((AbstractC10980c.m17930l(this.f24363p) + ((hashCode + (interfaceC11693s0 != null ? interfaceC11693s0.hashCode() : 0)) * 31)) * 31)) * 31;
        InterfaceC11990a0 interfaceC11990a0 = this.f24365r;
        int hashCode2 = (m17930l + (interfaceC11990a0 != null ? interfaceC11990a0.hashCode() : 0)) * 31;
        C0013n c0013n = this.f24366s;
        int hashCode3 = (hashCode2 + (c0013n != null ? c0013n.hashCode() : 0)) * 31;
        InterfaceC11998d interfaceC11998d = this.f24367t;
        return hashCode3 + (interfaceC11998d != null ? interfaceC11998d.hashCode() : 0);
    }

    @Override // p062H0.AbstractC1368Y
    /* renamed from: i */
    public final AbstractC7737p mo2971i() {
        return new C11943C0(this.f24366s, this.f24362o, this.f24367t, this.f24365r, this.f24361n, this.f24360m, this.f24363p, this.f24364q);
    }

    @Override // p062H0.AbstractC1368Y
    /* renamed from: o */
    public final void mo2972o(AbstractC7737p abstractC7737p) {
        boolean z8;
        C11943C0 c11943c0 = (C11943C0) abstractC7737p;
        boolean z9 = c11943c0.f50594D;
        boolean z10 = this.f24363p;
        boolean z11 = true;
        boolean z12 = false;
        if (z9 != z10) {
            c11943c0.f50458P.f50805n = z10;
            c11943c0.f50455M.f50766z = z10;
            z8 = true;
        } else {
            z8 = false;
        }
        InterfaceC11990a0 interfaceC11990a0 = this.f24365r;
        InterfaceC11990a0 interfaceC11990a02 = interfaceC11990a0 == null ? c11943c0.f50456N : interfaceC11990a0;
        C11959K0 c11959k0 = c11943c0.f50457O;
        InterfaceC11945D0 interfaceC11945D0 = c11959k0.f50526a;
        InterfaceC11945D0 interfaceC11945D02 = this.f24360m;
        if (!AbstractC5444k.m9023c(interfaceC11945D0, interfaceC11945D02)) {
            c11959k0.f50526a = interfaceC11945D02;
            z12 = true;
        }
        InterfaceC11693s0 interfaceC11693s0 = this.f24362o;
        c11959k0.f50527b = interfaceC11693s0;
        EnumC11999d0 enumC11999d0 = c11959k0.f50529d;
        EnumC11999d0 enumC11999d02 = this.f24361n;
        if (enumC11999d0 != enumC11999d02) {
            c11959k0.f50529d = enumC11999d02;
            z12 = true;
        }
        boolean z13 = c11959k0.f50530e;
        boolean z14 = this.f24364q;
        if (z13 != z14) {
            c11959k0.f50530e = z14;
        } else {
            z11 = z12;
        }
        c11959k0.f50528c = interfaceC11990a02;
        c11959k0.f50531f = c11943c0.f50454L;
        C12019k c12019k = c11943c0.f50459Q;
        c12019k.f50743z = enumC11999d02;
        c12019k.f50735B = z14;
        c12019k.f50736C = this.f24367t;
        c11943c0.f50452J = interfaceC11693s0;
        c11943c0.f50453K = interfaceC11990a0;
        boolean z15 = z11;
        C12001e c12001e = C12001e.f50661p;
        EnumC11999d0 enumC11999d03 = c11959k0.f50529d;
        EnumC11999d0 enumC11999d04 = EnumC11999d0.f50656m;
        if (enumC11999d03 != enumC11999d04) {
            enumC11999d04 = EnumC11999d0.f50657n;
        }
        c11943c0.m19201J0(c12001e, z10, this.f24366s, enumC11999d04, z15);
        if (z8) {
            c11943c0.f50461S = null;
            c11943c0.f50462T = null;
            AbstractC1382g.m3011l(c11943c0);
        }
    }
}
