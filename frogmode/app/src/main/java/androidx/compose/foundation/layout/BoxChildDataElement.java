package androidx.compose.foundation.layout;

import p008B.C0246o;
import p062H0.AbstractC1368Y;
import p195W6.AbstractC5444k;
import p295i0.AbstractC7737p;
import p295i0.InterfaceC7725d;
import p395t2.AbstractC10980c;

/* loaded from: classes.dex */
final class BoxChildDataElement extends AbstractC1368Y {

    /* renamed from: m */
    public final InterfaceC7725d f24375m;

    /* renamed from: n */
    public final boolean f24376n;

    public BoxChildDataElement(InterfaceC7725d interfaceC7725d, boolean z8) {
        this.f24375m = interfaceC7725d;
        this.f24376n = z8;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        BoxChildDataElement boxChildDataElement = obj instanceof BoxChildDataElement ? (BoxChildDataElement) obj : null;
        return boxChildDataElement != null && AbstractC5444k.m9023c(this.f24375m, boxChildDataElement.f24375m) && this.f24376n == boxChildDataElement.f24376n;
    }

    public final int hashCode() {
        return AbstractC10980c.m17930l(this.f24376n) + (this.f24375m.hashCode() * 31);
    }

    @Override // p062H0.AbstractC1368Y
    /* renamed from: i */
    public final AbstractC7737p mo2971i() {
        C0246o c0246o = new C0246o();
        c0246o.f824z = this.f24375m;
        c0246o.f823A = this.f24376n;
        return c0246o;
    }

    @Override // p062H0.AbstractC1368Y
    /* renamed from: o */
    public final void mo2972o(AbstractC7737p abstractC7737p) {
        C0246o c0246o = (C0246o) abstractC7737p;
        c0246o.f824z = this.f24375m;
        c0246o.f823A = this.f24376n;
    }
}
