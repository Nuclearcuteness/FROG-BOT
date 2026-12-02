package androidx.compose.p231ui.draw;

import p004A3.C0109A;
import p062H0.AbstractC1368Y;
import p062H0.AbstractC1382g;
import p062H0.AbstractC1383g0;
import p195W6.AbstractC5444k;
import p244c1.C6450e;
import p271f3.AbstractC7166j;
import p295i0.AbstractC7737p;
import p359p0.C10541q;
import p359p0.C10548x;
import p359p0.InterfaceC10521b0;
import p395t2.AbstractC10980c;

/* loaded from: classes.dex */
public final class ShadowGraphicsLayerElement extends AbstractC1368Y {

    /* renamed from: m */
    public final float f24503m;

    /* renamed from: n */
    public final InterfaceC10521b0 f24504n;

    /* renamed from: o */
    public final boolean f24505o;

    /* renamed from: p */
    public final long f24506p;

    /* renamed from: q */
    public final long f24507q;

    public ShadowGraphicsLayerElement(float f8, InterfaceC10521b0 interfaceC10521b0, boolean z8, long j8, long j9) {
        this.f24503m = f8;
        this.f24504n = interfaceC10521b0;
        this.f24505o = z8;
        this.f24506p = j8;
        this.f24507q = j9;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ShadowGraphicsLayerElement)) {
            return false;
        }
        ShadowGraphicsLayerElement shadowGraphicsLayerElement = (ShadowGraphicsLayerElement) obj;
        return C6450e.m11067b(this.f24503m, shadowGraphicsLayerElement.f24503m) && AbstractC5444k.m9023c(this.f24504n, shadowGraphicsLayerElement.f24504n) && this.f24505o == shadowGraphicsLayerElement.f24505o && C10548x.m17062d(this.f24506p, shadowGraphicsLayerElement.f24506p) && C10548x.m17062d(this.f24507q, shadowGraphicsLayerElement.f24507q);
    }

    public final int hashCode() {
        int m17930l = (AbstractC10980c.m17930l(this.f24505o) + ((this.f24504n.hashCode() + (Float.floatToIntBits(this.f24503m) * 31)) * 31)) * 31;
        int i8 = C10548x.f44722j;
        return AbstractC7166j.m12518l(this.f24507q) + AbstractC10980c.m17929k(m17930l, this.f24506p, 31);
    }

    @Override // p062H0.AbstractC1368Y
    /* renamed from: i */
    public final AbstractC7737p mo2971i() {
        return new C10541q(new C0109A(24, this));
    }

    @Override // p062H0.AbstractC1368Y
    /* renamed from: o */
    public final void mo2972o(AbstractC7737p abstractC7737p) {
        C10541q c10541q = (C10541q) abstractC7737p;
        c10541q.f44707z = new C0109A(24, this);
        AbstractC1383g0 abstractC1383g0 = AbstractC1382g.m3014o(c10541q, 2).f4875y;
        if (abstractC1383g0 != null) {
            abstractC1383g0.m3048f1(c10541q.f44707z, true);
        }
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ShadowGraphicsLayerElement(elevation=");
        sb.append((Object) C6450e.m11068c(this.f24503m));
        sb.append(", shape=");
        sb.append(this.f24504n);
        sb.append(", clip=");
        sb.append(this.f24505o);
        sb.append(", ambientColor=");
        AbstractC10980c.m17934p(this.f24506p, ", spotColor=", sb);
        sb.append((Object) C10548x.m17068j(this.f24507q));
        sb.append(')');
        return sb.toString();
    }
}
