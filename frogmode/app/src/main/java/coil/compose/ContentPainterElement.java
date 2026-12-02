package coil.compose;

import p044F0.InterfaceC1031j;
import p062H0.AbstractC1368Y;
import p062H0.AbstractC1382g;
import p195W6.AbstractC5444k;
import p290h4.C7583n;
import p290h4.C7591v;
import p295i0.AbstractC7737p;
import p295i0.InterfaceC7725d;
import p350o0.C10336f;
import p395t2.AbstractC10980c;

/* loaded from: classes.dex */
public final class ContentPainterElement extends AbstractC1368Y {

    /* renamed from: m */
    public final C7583n f26523m;

    /* renamed from: n */
    public final InterfaceC7725d f26524n;

    /* renamed from: o */
    public final InterfaceC1031j f26525o;

    /* renamed from: p */
    public final float f26526p;

    public ContentPainterElement(C7583n c7583n, InterfaceC7725d interfaceC7725d, InterfaceC1031j interfaceC1031j, float f8) {
        this.f26523m = c7583n;
        this.f26524n = interfaceC7725d;
        this.f26525o = interfaceC1031j;
        this.f26526p = f8;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ContentPainterElement)) {
            return false;
        }
        ContentPainterElement contentPainterElement = (ContentPainterElement) obj;
        return AbstractC5444k.m9023c(this.f26523m, contentPainterElement.f26523m) && AbstractC5444k.m9023c(this.f26524n, contentPainterElement.f26524n) && AbstractC5444k.m9023c(this.f26525o, contentPainterElement.f26525o) && Float.compare(this.f26526p, contentPainterElement.f26526p) == 0;
    }

    public final int hashCode() {
        return AbstractC10980c.m17928j(this.f26526p, (this.f26525o.hashCode() + ((this.f26524n.hashCode() + (this.f26523m.hashCode() * 31)) * 31)) * 31, 31);
    }

    @Override // p062H0.AbstractC1368Y
    /* renamed from: i */
    public final AbstractC7737p mo2971i() {
        C7591v c7591v = new C7591v();
        c7591v.f31338z = this.f26523m;
        c7591v.f31335A = this.f26524n;
        c7591v.f31336B = this.f26525o;
        c7591v.f31337C = this.f26526p;
        return c7591v;
    }

    @Override // p062H0.AbstractC1368Y
    /* renamed from: o */
    public final void mo2972o(AbstractC7737p abstractC7737p) {
        C7591v c7591v = (C7591v) abstractC7737p;
        long mo13178i = c7591v.f31338z.mo13178i();
        C7583n c7583n = this.f26523m;
        boolean m16551a = C10336f.m16551a(mo13178i, c7583n.mo13178i());
        c7591v.f31338z = c7583n;
        c7591v.f31335A = this.f26524n;
        c7591v.f31336B = this.f26525o;
        c7591v.f31337C = this.f26526p;
        if (!m16551a) {
            AbstractC1382g.m3010k(c7591v);
        }
        AbstractC1382g.m3009j(c7591v);
    }

    public final String toString() {
        return "ContentPainterElement(painter=" + this.f26523m + ", alignment=" + this.f26524n + ", contentScale=" + this.f26525o + ", alpha=" + this.f26526p + ", colorFilter=null)";
    }
}
