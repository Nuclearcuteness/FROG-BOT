package androidx.compose.foundation.layout;

import p008B.C0245n0;
import p062H0.AbstractC1368Y;
import p186V6.InterfaceC5042c;
import p295i0.AbstractC7737p;

/* loaded from: classes3.dex */
final class OffsetPxElement extends AbstractC1368Y {

    /* renamed from: m */
    public final InterfaceC5042c f24384m;

    /* renamed from: n */
    public final boolean f24385n;

    public OffsetPxElement(InterfaceC5042c interfaceC5042c, boolean z8) {
        this.f24384m = interfaceC5042c;
        this.f24385n = z8;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        OffsetPxElement offsetPxElement = obj instanceof OffsetPxElement ? (OffsetPxElement) obj : null;
        return offsetPxElement != null && this.f24384m == offsetPxElement.f24384m && this.f24385n == offsetPxElement.f24385n;
    }

    public final int hashCode() {
        return (this.f24384m.hashCode() * 31) + (this.f24385n ? 1231 : 1237);
    }

    @Override // p062H0.AbstractC1368Y
    /* renamed from: i */
    public final AbstractC7737p mo2971i() {
        C0245n0 c0245n0 = new C0245n0();
        c0245n0.f822z = this.f24384m;
        c0245n0.f821A = this.f24385n;
        return c0245n0;
    }

    @Override // p062H0.AbstractC1368Y
    /* renamed from: o */
    public final void mo2972o(AbstractC7737p abstractC7737p) {
        C0245n0 c0245n0 = (C0245n0) abstractC7737p;
        c0245n0.f822z = this.f24384m;
        c0245n0.f821A = this.f24385n;
    }

    public final String toString() {
        return "OffsetPxModifier(offset=" + this.f24384m + ", rtlAware=" + this.f24385n + ')';
    }
}
