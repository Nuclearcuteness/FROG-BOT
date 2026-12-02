package androidx.compose.p231ui.input.nestedscroll;

import p001A0.C0020b;
import p001A0.C0023e;
import p001A0.C0026h;
import p001A0.InterfaceC0019a;
import p062H0.AbstractC1368Y;
import p195W6.AbstractC5444k;
import p295i0.AbstractC7737p;

/* loaded from: classes.dex */
final class NestedScrollElement extends AbstractC1368Y {

    /* renamed from: m */
    public final InterfaceC0019a f24536m;

    /* renamed from: n */
    public final C0023e f24537n;

    public NestedScrollElement(InterfaceC0019a interfaceC0019a, C0023e c0023e) {
        this.f24536m = interfaceC0019a;
        this.f24537n = c0023e;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof NestedScrollElement)) {
            return false;
        }
        NestedScrollElement nestedScrollElement = (NestedScrollElement) obj;
        return AbstractC5444k.m9023c(nestedScrollElement.f24536m, this.f24536m) && AbstractC5444k.m9023c(nestedScrollElement.f24537n, this.f24537n);
    }

    public final int hashCode() {
        int hashCode = this.f24536m.hashCode() * 31;
        C0023e c0023e = this.f24537n;
        return hashCode + (c0023e != null ? c0023e.hashCode() : 0);
    }

    @Override // p062H0.AbstractC1368Y
    /* renamed from: i */
    public final AbstractC7737p mo2971i() {
        return new C0026h(this.f24536m, this.f24537n);
    }

    @Override // p062H0.AbstractC1368Y
    /* renamed from: o */
    public final void mo2972o(AbstractC7737p abstractC7737p) {
        C0026h c0026h = (C0026h) abstractC7737p;
        c0026h.f47z = this.f24536m;
        C0023e c0023e = c0026h.f45A;
        if (c0023e.f31a == c0026h) {
            c0023e.f31a = null;
        }
        C0023e c0023e2 = this.f24537n;
        if (c0023e2 == null) {
            c0026h.f45A = new C0023e();
        } else if (!c0023e2.equals(c0023e)) {
            c0026h.f45A = c0023e2;
        }
        if (c0026h.f31637y) {
            C0023e c0023e3 = c0026h.f45A;
            c0023e3.f31a = c0026h;
            c0023e3.f32b = new C0020b(1, c0026h);
            c0023e3.f33c = c0026h.m13357m0();
        }
    }
}
