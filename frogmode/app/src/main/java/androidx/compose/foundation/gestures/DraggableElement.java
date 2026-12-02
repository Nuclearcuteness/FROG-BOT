package androidx.compose.foundation.gestures;

import p000A.C0013n;
import p062H0.AbstractC1368Y;
import p186V6.InterfaceC5045f;
import p195W6.AbstractC5444k;
import p295i0.AbstractC7737p;
import p300i5.C8214r3;
import p432y.C11948F;
import p432y.C11985Y;
import p432y.EnumC11999d0;
import p432y.InterfaceC11987Z;

/* loaded from: classes3.dex */
public final class DraggableElement extends AbstractC1368Y {

    /* renamed from: m */
    public final InterfaceC11987Z f24352m;

    /* renamed from: n */
    public final EnumC11999d0 f24353n;

    /* renamed from: o */
    public final boolean f24354o;

    /* renamed from: p */
    public final C0013n f24355p;

    /* renamed from: q */
    public final boolean f24356q;

    /* renamed from: r */
    public final C8214r3 f24357r;

    /* renamed from: s */
    public final InterfaceC5045f f24358s;

    /* renamed from: t */
    public final boolean f24359t;

    public DraggableElement(InterfaceC11987Z interfaceC11987Z, EnumC11999d0 enumC11999d0, boolean z8, C0013n c0013n, boolean z9, C8214r3 c8214r3, InterfaceC5045f interfaceC5045f, boolean z10) {
        this.f24352m = interfaceC11987Z;
        this.f24353n = enumC11999d0;
        this.f24354o = z8;
        this.f24355p = c0013n;
        this.f24356q = z9;
        this.f24357r = c8214r3;
        this.f24358s = interfaceC5045f;
        this.f24359t = z10;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || DraggableElement.class != obj.getClass()) {
            return false;
        }
        DraggableElement draggableElement = (DraggableElement) obj;
        return AbstractC5444k.m9023c(this.f24352m, draggableElement.f24352m) && this.f24353n == draggableElement.f24353n && this.f24354o == draggableElement.f24354o && AbstractC5444k.m9023c(this.f24355p, draggableElement.f24355p) && this.f24356q == draggableElement.f24356q && AbstractC5444k.m9023c(this.f24357r, draggableElement.f24357r) && AbstractC5444k.m9023c(this.f24358s, draggableElement.f24358s) && this.f24359t == draggableElement.f24359t;
    }

    public final int hashCode() {
        int hashCode = (((this.f24353n.hashCode() + (this.f24352m.hashCode() * 31)) * 31) + (this.f24354o ? 1231 : 1237)) * 31;
        C0013n c0013n = this.f24355p;
        return ((this.f24358s.hashCode() + ((this.f24357r.hashCode() + ((((hashCode + (c0013n != null ? c0013n.hashCode() : 0)) * 31) + (this.f24356q ? 1231 : 1237)) * 31)) * 31)) * 31) + (this.f24359t ? 1231 : 1237);
    }

    @Override // p062H0.AbstractC1368Y
    /* renamed from: i */
    public final AbstractC7737p mo2971i() {
        C11948F c11948f = C11948F.f50476p;
        EnumC11999d0 enumC11999d0 = this.f24353n;
        C11985Y c11985y = new C11985Y(c11948f, this.f24354o, this.f24355p, enumC11999d0);
        c11985y.f50629J = this.f24352m;
        c11985y.f50630K = enumC11999d0;
        c11985y.f50631L = this.f24356q;
        c11985y.f50632M = this.f24357r;
        c11985y.f50633N = this.f24358s;
        c11985y.f50634O = this.f24359t;
        return c11985y;
    }

    @Override // p062H0.AbstractC1368Y
    /* renamed from: o */
    public final void mo2972o(AbstractC7737p abstractC7737p) {
        boolean z8;
        boolean z9;
        C11985Y c11985y = (C11985Y) abstractC7737p;
        C11948F c11948f = C11948F.f50476p;
        InterfaceC11987Z interfaceC11987Z = c11985y.f50629J;
        InterfaceC11987Z interfaceC11987Z2 = this.f24352m;
        if (AbstractC5444k.m9023c(interfaceC11987Z, interfaceC11987Z2)) {
            z8 = false;
        } else {
            c11985y.f50629J = interfaceC11987Z2;
            z8 = true;
        }
        EnumC11999d0 enumC11999d0 = c11985y.f50630K;
        EnumC11999d0 enumC11999d02 = this.f24353n;
        if (enumC11999d0 != enumC11999d02) {
            c11985y.f50630K = enumC11999d02;
            z8 = true;
        }
        boolean z10 = c11985y.f50634O;
        boolean z11 = this.f24359t;
        if (z10 != z11) {
            c11985y.f50634O = z11;
            z9 = true;
        } else {
            z9 = z8;
        }
        c11985y.f50632M = this.f24357r;
        c11985y.f50633N = this.f24358s;
        c11985y.f50631L = this.f24356q;
        c11985y.m19201J0(c11948f, this.f24354o, this.f24355p, enumC11999d02, z9);
    }
}
