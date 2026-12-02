package androidx.compose.p231ui.input.pointer;

import p009B0.C0284a;
import p009B0.C0299p;
import p062H0.AbstractC1368Y;
import p295i0.AbstractC7737p;

/* loaded from: classes3.dex */
public final class PointerHoverIconModifierElement extends AbstractC1368Y {

    /* renamed from: m */
    public final C0284a f24538m;

    public PointerHoverIconModifierElement(C0284a c0284a) {
        this.f24538m = c0284a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof PointerHoverIconModifierElement) {
            return this.f24538m.equals(((PointerHoverIconModifierElement) obj).f24538m);
        }
        return false;
    }

    public final int hashCode() {
        return (this.f24538m.f929b * 31) + 1237;
    }

    @Override // p062H0.AbstractC1368Y
    /* renamed from: i */
    public final AbstractC7737p mo2971i() {
        C0284a c0284a = this.f24538m;
        C0299p c0299p = new C0299p();
        c0299p.f967z = c0284a;
        return c0299p;
    }

    @Override // p062H0.AbstractC1368Y
    /* renamed from: o */
    public final void mo2972o(AbstractC7737p abstractC7737p) {
        C0299p c0299p = (C0299p) abstractC7737p;
        C0284a c0284a = c0299p.f967z;
        C0284a c0284a2 = this.f24538m;
        if (c0284a.equals(c0284a2)) {
            return;
        }
        c0299p.f967z = c0284a2;
        if (c0299p.f966A) {
            c0299p.m691z0();
        }
    }

    public final String toString() {
        return "PointerHoverIconModifierElement(icon=" + this.f24538m + ", overrideDescendants=false)";
    }
}
