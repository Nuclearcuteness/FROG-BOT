package androidx.compose.foundation;

import p062H0.AbstractC1368Y;
import p195W6.AbstractC5444k;
import p244c1.C6450e;
import p295i0.AbstractC7737p;
import p333m0.C10099c;
import p359p0.AbstractC10543s;
import p359p0.InterfaceC10521b0;
import p415w.C11698v;

/* loaded from: classes.dex */
public final class BorderModifierNodeElement extends AbstractC1368Y {

    /* renamed from: m */
    public final float f24303m;

    /* renamed from: n */
    public final AbstractC10543s f24304n;

    /* renamed from: o */
    public final InterfaceC10521b0 f24305o;

    public BorderModifierNodeElement(float f8, AbstractC10543s abstractC10543s, InterfaceC10521b0 interfaceC10521b0) {
        this.f24303m = f8;
        this.f24304n = abstractC10543s;
        this.f24305o = interfaceC10521b0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof BorderModifierNodeElement)) {
            return false;
        }
        BorderModifierNodeElement borderModifierNodeElement = (BorderModifierNodeElement) obj;
        return C6450e.m11067b(this.f24303m, borderModifierNodeElement.f24303m) && AbstractC5444k.m9023c(this.f24304n, borderModifierNodeElement.f24304n) && AbstractC5444k.m9023c(this.f24305o, borderModifierNodeElement.f24305o);
    }

    public final int hashCode() {
        return this.f24305o.hashCode() + ((this.f24304n.hashCode() + (Float.floatToIntBits(this.f24303m) * 31)) * 31);
    }

    @Override // p062H0.AbstractC1368Y
    /* renamed from: i */
    public final AbstractC7737p mo2971i() {
        return new C11698v(this.f24303m, this.f24304n, this.f24305o);
    }

    @Override // p062H0.AbstractC1368Y
    /* renamed from: o */
    public final void mo2972o(AbstractC7737p abstractC7737p) {
        C11698v c11698v = (C11698v) abstractC7737p;
        float f8 = c11698v.f49523C;
        float f9 = this.f24303m;
        boolean m11067b = C6450e.m11067b(f8, f9);
        C10099c c10099c = c11698v.f49526F;
        if (!m11067b) {
            c11698v.f49523C = f9;
            c10099c.m16031y0();
        }
        AbstractC10543s abstractC10543s = c11698v.f49524D;
        AbstractC10543s abstractC10543s2 = this.f24304n;
        if (!AbstractC5444k.m9023c(abstractC10543s, abstractC10543s2)) {
            c11698v.f49524D = abstractC10543s2;
            c10099c.m16031y0();
        }
        InterfaceC10521b0 interfaceC10521b0 = c11698v.f49525E;
        InterfaceC10521b0 interfaceC10521b02 = this.f24305o;
        if (AbstractC5444k.m9023c(interfaceC10521b0, interfaceC10521b02)) {
            return;
        }
        c11698v.f49525E = interfaceC10521b02;
        c10099c.m16031y0();
    }

    public final String toString() {
        return "BorderModifierNodeElement(width=" + ((Object) C6450e.m11068c(this.f24303m)) + ", brush=" + this.f24304n + ", shape=" + this.f24305o + ')';
    }
}
