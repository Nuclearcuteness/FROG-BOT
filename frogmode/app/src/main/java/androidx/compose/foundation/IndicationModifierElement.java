package androidx.compose.foundation;

import p000A.InterfaceC0012m;
import p062H0.AbstractC1368Y;
import p062H0.InterfaceC1396n;
import p195W6.AbstractC5444k;
import p295i0.AbstractC7737p;
import p415w.C11665e0;
import p415w.InterfaceC11667f0;

/* loaded from: classes3.dex */
final class IndicationModifierElement extends AbstractC1368Y {

    /* renamed from: m */
    public final InterfaceC0012m f24322m;

    /* renamed from: n */
    public final InterfaceC11667f0 f24323n;

    public IndicationModifierElement(InterfaceC0012m interfaceC0012m, InterfaceC11667f0 interfaceC11667f0) {
        this.f24322m = interfaceC0012m;
        this.f24323n = interfaceC11667f0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof IndicationModifierElement)) {
            return false;
        }
        IndicationModifierElement indicationModifierElement = (IndicationModifierElement) obj;
        return AbstractC5444k.m9023c(this.f24322m, indicationModifierElement.f24322m) && AbstractC5444k.m9023c(this.f24323n, indicationModifierElement.f24323n);
    }

    public final int hashCode() {
        return this.f24323n.hashCode() + (this.f24322m.hashCode() * 31);
    }

    @Override // p062H0.AbstractC1368Y
    /* renamed from: i */
    public final AbstractC7737p mo2971i() {
        InterfaceC1396n mo7489b = this.f24323n.mo7489b(this.f24322m);
        C11665e0 c11665e0 = new C11665e0();
        c11665e0.f49397B = mo7489b;
        c11665e0.m3093y0(mo7489b);
        return c11665e0;
    }

    @Override // p062H0.AbstractC1368Y
    /* renamed from: o */
    public final void mo2972o(AbstractC7737p abstractC7737p) {
        C11665e0 c11665e0 = (C11665e0) abstractC7737p;
        InterfaceC1396n mo7489b = this.f24323n.mo7489b(this.f24322m);
        c11665e0.m3094z0(c11665e0.f49397B);
        c11665e0.f49397B = mo7489b;
        c11665e0.m3093y0(mo7489b);
    }
}
