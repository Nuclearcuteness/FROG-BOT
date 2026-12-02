package androidx.compose.material3.internal;

import p062H0.AbstractC1368Y;
import p170U.C4632s;
import p170U.C4634u;
import p186V6.InterfaceC5044e;
import p195W6.AbstractC5444k;
import p295i0.AbstractC7737p;
import p432y.EnumC11999d0;

/* loaded from: classes3.dex */
final class DraggableAnchorsElement<T> extends AbstractC1368Y {

    /* renamed from: m */
    public final C4632s f24492m;

    /* renamed from: n */
    public final InterfaceC5044e f24493n;

    public DraggableAnchorsElement(C4632s c4632s, InterfaceC5044e interfaceC5044e) {
        this.f24492m = c4632s;
        this.f24493n = interfaceC5044e;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DraggableAnchorsElement)) {
            return false;
        }
        DraggableAnchorsElement draggableAnchorsElement = (DraggableAnchorsElement) obj;
        return AbstractC5444k.m9023c(this.f24492m, draggableAnchorsElement.f24492m) && this.f24493n == draggableAnchorsElement.f24493n;
    }

    public final int hashCode() {
        return EnumC11999d0.f50656m.hashCode() + ((this.f24493n.hashCode() + (this.f24492m.hashCode() * 31)) * 31);
    }

    @Override // p062H0.AbstractC1368Y
    /* renamed from: i */
    public final AbstractC7737p mo2971i() {
        C4634u c4634u = new C4634u();
        c4634u.f17967z = this.f24492m;
        c4634u.f17964A = this.f24493n;
        c4634u.f17965B = EnumC11999d0.f50656m;
        return c4634u;
    }

    @Override // p062H0.AbstractC1368Y
    /* renamed from: o */
    public final void mo2972o(AbstractC7737p abstractC7737p) {
        C4634u c4634u = (C4634u) abstractC7737p;
        c4634u.f17967z = this.f24492m;
        c4634u.f17964A = this.f24493n;
        c4634u.f17965B = EnumC11999d0.f50656m;
    }
}
