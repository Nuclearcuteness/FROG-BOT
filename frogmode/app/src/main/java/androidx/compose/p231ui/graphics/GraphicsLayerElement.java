package androidx.compose.p231ui.graphics;

import p004A3.C0109A;
import p062H0.AbstractC1368Y;
import p062H0.AbstractC1382g;
import p062H0.AbstractC1383g0;
import p195W6.AbstractC5444k;
import p271f3.AbstractC7166j;
import p295i0.AbstractC7737p;
import p359p0.C10523c0;
import p359p0.C10529f0;
import p359p0.C10548x;
import p359p0.InterfaceC10521b0;
import p395t2.AbstractC10980c;

/* loaded from: classes.dex */
final class GraphicsLayerElement extends AbstractC1368Y {

    /* renamed from: m */
    public final float f24524m;

    /* renamed from: n */
    public final float f24525n;

    /* renamed from: o */
    public final float f24526o;

    /* renamed from: p */
    public final float f24527p;

    /* renamed from: q */
    public final float f24528q;

    /* renamed from: r */
    public final long f24529r;

    /* renamed from: s */
    public final InterfaceC10521b0 f24530s;

    /* renamed from: t */
    public final boolean f24531t;

    /* renamed from: u */
    public final long f24532u;

    /* renamed from: v */
    public final long f24533v;

    public GraphicsLayerElement(float f8, float f9, float f10, float f11, float f12, long j8, InterfaceC10521b0 interfaceC10521b0, boolean z8, long j9, long j10) {
        this.f24524m = f8;
        this.f24525n = f9;
        this.f24526o = f10;
        this.f24527p = f11;
        this.f24528q = f12;
        this.f24529r = j8;
        this.f24530s = interfaceC10521b0;
        this.f24531t = z8;
        this.f24532u = j9;
        this.f24533v = j10;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof GraphicsLayerElement)) {
            return false;
        }
        GraphicsLayerElement graphicsLayerElement = (GraphicsLayerElement) obj;
        return Float.compare(this.f24524m, graphicsLayerElement.f24524m) == 0 && Float.compare(this.f24525n, graphicsLayerElement.f24525n) == 0 && Float.compare(this.f24526o, graphicsLayerElement.f24526o) == 0 && Float.compare(0.0f, 0.0f) == 0 && Float.compare(0.0f, 0.0f) == 0 && Float.compare(this.f24527p, graphicsLayerElement.f24527p) == 0 && Float.compare(0.0f, 0.0f) == 0 && Float.compare(0.0f, 0.0f) == 0 && Float.compare(this.f24528q, graphicsLayerElement.f24528q) == 0 && Float.compare(8.0f, 8.0f) == 0 && C10529f0.m17025a(this.f24529r, graphicsLayerElement.f24529r) && AbstractC5444k.m9023c(this.f24530s, graphicsLayerElement.f24530s) && this.f24531t == graphicsLayerElement.f24531t && C10548x.m17062d(this.f24532u, graphicsLayerElement.f24532u) && C10548x.m17062d(this.f24533v, graphicsLayerElement.f24533v);
    }

    public final int hashCode() {
        int m17928j = AbstractC10980c.m17928j(8.0f, AbstractC10980c.m17928j(this.f24528q, AbstractC10980c.m17928j(0.0f, AbstractC10980c.m17928j(0.0f, AbstractC10980c.m17928j(this.f24527p, AbstractC10980c.m17928j(0.0f, AbstractC10980c.m17928j(0.0f, AbstractC10980c.m17928j(this.f24526o, AbstractC10980c.m17928j(this.f24525n, Float.floatToIntBits(this.f24524m) * 31, 31), 31), 31), 31), 31), 31), 31), 31), 31);
        int i8 = C10529f0.f44684c;
        int m17930l = (AbstractC10980c.m17930l(this.f24531t) + ((this.f24530s.hashCode() + ((AbstractC7166j.m12518l(this.f24529r) + m17928j) * 31)) * 31)) * 961;
        int i9 = C10548x.f44722j;
        return AbstractC10980c.m17929k(AbstractC10980c.m17929k(m17930l, this.f24532u, 31), this.f24533v, 31);
    }

    @Override // p062H0.AbstractC1368Y
    /* renamed from: i */
    public final AbstractC7737p mo2971i() {
        C10523c0 c10523c0 = new C10523c0();
        c10523c0.f44676z = this.f24524m;
        c10523c0.f44665A = this.f24525n;
        c10523c0.f44666B = this.f24526o;
        c10523c0.f44667C = this.f24527p;
        c10523c0.f44668D = this.f24528q;
        c10523c0.f44669E = 8.0f;
        c10523c0.f44670F = this.f24529r;
        c10523c0.f44671G = this.f24530s;
        c10523c0.f44672H = this.f24531t;
        c10523c0.f44673I = this.f24532u;
        c10523c0.f44674J = this.f24533v;
        c10523c0.f44675K = new C0109A(25, c10523c0);
        return c10523c0;
    }

    @Override // p062H0.AbstractC1368Y
    /* renamed from: o */
    public final void mo2972o(AbstractC7737p abstractC7737p) {
        C10523c0 c10523c0 = (C10523c0) abstractC7737p;
        c10523c0.f44676z = this.f24524m;
        c10523c0.f44665A = this.f24525n;
        c10523c0.f44666B = this.f24526o;
        c10523c0.f44667C = this.f24527p;
        c10523c0.f44668D = this.f24528q;
        c10523c0.f44669E = 8.0f;
        c10523c0.f44670F = this.f24529r;
        c10523c0.f44671G = this.f24530s;
        c10523c0.f44672H = this.f24531t;
        c10523c0.f44673I = this.f24532u;
        c10523c0.f44674J = this.f24533v;
        AbstractC1383g0 abstractC1383g0 = AbstractC1382g.m3014o(c10523c0, 2).f4875y;
        if (abstractC1383g0 != null) {
            abstractC1383g0.m3048f1(c10523c0.f44675K, true);
        }
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("GraphicsLayerElement(scaleX=");
        sb.append(this.f24524m);
        sb.append(", scaleY=");
        sb.append(this.f24525n);
        sb.append(", alpha=");
        sb.append(this.f24526o);
        sb.append(", translationX=0.0, translationY=0.0, shadowElevation=");
        sb.append(this.f24527p);
        sb.append(", rotationX=0.0, rotationY=0.0, rotationZ=");
        sb.append(this.f24528q);
        sb.append(", cameraDistance=8.0, transformOrigin=");
        sb.append((Object) C10529f0.m17028d(this.f24529r));
        sb.append(", shape=");
        sb.append(this.f24530s);
        sb.append(", clip=");
        sb.append(this.f24531t);
        sb.append(", renderEffect=null, ambientShadowColor=");
        AbstractC10980c.m17934p(this.f24532u, ", spotShadowColor=", sb);
        sb.append((Object) C10548x.m17068j(this.f24533v));
        sb.append(", compositingStrategy=CompositingStrategy(value=0))");
        return sb.toString();
    }
}
