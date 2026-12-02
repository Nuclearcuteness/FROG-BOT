package androidx.compose.foundation.selection;

import p000A.C0013n;
import p061H.C1342b;
import p062H0.AbstractC1368Y;
import p062H0.AbstractC1382g;
import p121O0.C3220h;
import p186V6.InterfaceC5040a;
import p195W6.AbstractC5444k;
import p295i0.AbstractC7737p;
import p395t2.AbstractC10980c;
import p415w.InterfaceC11667f0;

/* loaded from: classes.dex */
final class SelectableElement extends AbstractC1368Y {

    /* renamed from: m */
    public final boolean f24439m;

    /* renamed from: n */
    public final C0013n f24440n;

    /* renamed from: o */
    public final InterfaceC11667f0 f24441o;

    /* renamed from: p */
    public final boolean f24442p;

    /* renamed from: q */
    public final C3220h f24443q;

    /* renamed from: r */
    public final InterfaceC5040a f24444r;

    public SelectableElement(boolean z8, C0013n c0013n, InterfaceC11667f0 interfaceC11667f0, boolean z9, C3220h c3220h, InterfaceC5040a interfaceC5040a) {
        this.f24439m = z8;
        this.f24440n = c0013n;
        this.f24441o = interfaceC11667f0;
        this.f24442p = z9;
        this.f24443q = c3220h;
        this.f24444r = interfaceC5040a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || SelectableElement.class != obj.getClass()) {
            return false;
        }
        SelectableElement selectableElement = (SelectableElement) obj;
        return this.f24439m == selectableElement.f24439m && AbstractC5444k.m9023c(this.f24440n, selectableElement.f24440n) && AbstractC5444k.m9023c(this.f24441o, selectableElement.f24441o) && this.f24442p == selectableElement.f24442p && AbstractC5444k.m9023c(this.f24443q, selectableElement.f24443q) && this.f24444r == selectableElement.f24444r;
    }

    public final int hashCode() {
        int m17930l = AbstractC10980c.m17930l(this.f24439m) * 31;
        C0013n c0013n = this.f24440n;
        int hashCode = (m17930l + (c0013n != null ? c0013n.hashCode() : 0)) * 31;
        InterfaceC11667f0 interfaceC11667f0 = this.f24441o;
        int m17930l2 = (AbstractC10980c.m17930l(this.f24442p) + ((hashCode + (interfaceC11667f0 != null ? interfaceC11667f0.hashCode() : 0)) * 31)) * 31;
        C3220h c3220h = this.f24443q;
        return this.f24444r.hashCode() + ((m17930l2 + (c3220h != null ? c3220h.f11591a : 0)) * 31);
    }

    @Override // p062H0.AbstractC1368Y
    /* renamed from: i */
    public final AbstractC7737p mo2971i() {
        C1342b c1342b = new C1342b(this.f24440n, this.f24441o, this.f24442p, null, this.f24443q, this.f24444r);
        c1342b.f4626T = this.f24439m;
        return c1342b;
    }

    @Override // p062H0.AbstractC1368Y
    /* renamed from: o */
    public final void mo2972o(AbstractC7737p abstractC7737p) {
        C1342b c1342b = (C1342b) abstractC7737p;
        boolean z8 = c1342b.f4626T;
        boolean z9 = this.f24439m;
        if (z8 != z9) {
            c1342b.f4626T = z9;
            AbstractC1382g.m3011l(c1342b);
        }
        c1342b.m18894F0(this.f24440n, this.f24441o, this.f24442p, null, this.f24443q, this.f24444r);
    }
}
