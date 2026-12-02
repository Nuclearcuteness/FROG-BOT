package androidx.compose.p231ui.graphics;

import p062H0.AbstractC1368Y;
import p062H0.AbstractC1382g;
import p062H0.AbstractC1383g0;
import p186V6.InterfaceC5042c;
import p195W6.AbstractC5444k;
import p295i0.AbstractC7737p;
import p359p0.C10541q;

/* loaded from: classes.dex */
final class BlockGraphicsLayerElement extends AbstractC1368Y {

    /* renamed from: m */
    public final InterfaceC5042c f24523m;

    public BlockGraphicsLayerElement(InterfaceC5042c interfaceC5042c) {
        this.f24523m = interfaceC5042c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof BlockGraphicsLayerElement) && AbstractC5444k.m9023c(this.f24523m, ((BlockGraphicsLayerElement) obj).f24523m);
    }

    public final int hashCode() {
        return this.f24523m.hashCode();
    }

    @Override // p062H0.AbstractC1368Y
    /* renamed from: i */
    public final AbstractC7737p mo2971i() {
        return new C10541q(this.f24523m);
    }

    @Override // p062H0.AbstractC1368Y
    /* renamed from: o */
    public final void mo2972o(AbstractC7737p abstractC7737p) {
        C10541q c10541q = (C10541q) abstractC7737p;
        c10541q.f44707z = this.f24523m;
        AbstractC1383g0 abstractC1383g0 = AbstractC1382g.m3014o(c10541q, 2).f4875y;
        if (abstractC1383g0 != null) {
            abstractC1383g0.m3048f1(c10541q.f44707z, true);
        }
    }

    public final String toString() {
        return "BlockGraphicsLayerElement(block=" + this.f24523m + ')';
    }
}
