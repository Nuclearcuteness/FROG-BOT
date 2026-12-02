package androidx.compose.p231ui.draw;

import p044F0.InterfaceC1031j;
import p062H0.AbstractC1368Y;
import p062H0.AbstractC1382g;
import p195W6.AbstractC5444k;
import p295i0.AbstractC7737p;
import p295i0.InterfaceC7725d;
import p333m0.C10107k;
import p350o0.C10336f;
import p359p0.AbstractC10549y;
import p395t2.AbstractC10980c;
import p400u0.AbstractC11205b;

/* loaded from: classes.dex */
final class PainterElement extends AbstractC1368Y {

    /* renamed from: m */
    public final AbstractC11205b f24498m;

    /* renamed from: n */
    public final InterfaceC7725d f24499n;

    /* renamed from: o */
    public final InterfaceC1031j f24500o;

    /* renamed from: p */
    public final float f24501p;

    /* renamed from: q */
    public final AbstractC10549y f24502q;

    public PainterElement(AbstractC11205b abstractC11205b, InterfaceC7725d interfaceC7725d, InterfaceC1031j interfaceC1031j, float f8, AbstractC10549y abstractC10549y) {
        this.f24498m = abstractC11205b;
        this.f24499n = interfaceC7725d;
        this.f24500o = interfaceC1031j;
        this.f24501p = f8;
        this.f24502q = abstractC10549y;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PainterElement)) {
            return false;
        }
        PainterElement painterElement = (PainterElement) obj;
        return AbstractC5444k.m9023c(this.f24498m, painterElement.f24498m) && AbstractC5444k.m9023c(this.f24499n, painterElement.f24499n) && AbstractC5444k.m9023c(this.f24500o, painterElement.f24500o) && Float.compare(this.f24501p, painterElement.f24501p) == 0 && AbstractC5444k.m9023c(this.f24502q, painterElement.f24502q);
    }

    public final int hashCode() {
        int m17928j = AbstractC10980c.m17928j(this.f24501p, (this.f24500o.hashCode() + ((this.f24499n.hashCode() + (((this.f24498m.hashCode() * 31) + 1231) * 31)) * 31)) * 31, 31);
        AbstractC10549y abstractC10549y = this.f24502q;
        return m17928j + (abstractC10549y == null ? 0 : abstractC10549y.hashCode());
    }

    @Override // p062H0.AbstractC1368Y
    /* renamed from: i */
    public final AbstractC7737p mo2971i() {
        C10107k c10107k = new C10107k();
        c10107k.f43287z = this.f24498m;
        c10107k.f43282A = true;
        c10107k.f43283B = this.f24499n;
        c10107k.f43284C = this.f24500o;
        c10107k.f43285D = this.f24501p;
        c10107k.f43286E = this.f24502q;
        return c10107k;
    }

    @Override // p062H0.AbstractC1368Y
    /* renamed from: o */
    public final void mo2972o(AbstractC7737p abstractC7737p) {
        C10107k c10107k = (C10107k) abstractC7737p;
        boolean z8 = c10107k.f43282A;
        AbstractC11205b abstractC11205b = this.f24498m;
        boolean z9 = (z8 && C10336f.m16551a(c10107k.f43287z.mo13178i(), abstractC11205b.mo13178i())) ? false : true;
        c10107k.f43287z = abstractC11205b;
        c10107k.f43282A = true;
        c10107k.f43283B = this.f24499n;
        c10107k.f43284C = this.f24500o;
        c10107k.f43285D = this.f24501p;
        c10107k.f43286E = this.f24502q;
        if (z9) {
            AbstractC1382g.m3010k(c10107k);
        }
        AbstractC1382g.m3009j(c10107k);
    }

    public final String toString() {
        return "PainterElement(painter=" + this.f24498m + ", sizeToIntrinsics=true, alignment=" + this.f24499n + ", contentScale=" + this.f24500o + ", alpha=" + this.f24501p + ", colorFilter=" + this.f24502q + ')';
    }
}
