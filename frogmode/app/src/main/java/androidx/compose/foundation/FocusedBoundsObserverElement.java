package androidx.compose.foundation;

import p062H0.AbstractC1368Y;
import p186V6.InterfaceC5042c;
import p295i0.AbstractC7737p;
import p415w.C11648S;

/* loaded from: classes3.dex */
final class FocusedBoundsObserverElement extends AbstractC1368Y {

    /* renamed from: m */
    public final InterfaceC5042c f24320m;

    public FocusedBoundsObserverElement(InterfaceC5042c interfaceC5042c) {
        this.f24320m = interfaceC5042c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        FocusedBoundsObserverElement focusedBoundsObserverElement = obj instanceof FocusedBoundsObserverElement ? (FocusedBoundsObserverElement) obj : null;
        return focusedBoundsObserverElement != null && this.f24320m == focusedBoundsObserverElement.f24320m;
    }

    public final int hashCode() {
        return this.f24320m.hashCode();
    }

    @Override // p062H0.AbstractC1368Y
    /* renamed from: i */
    public final AbstractC7737p mo2971i() {
        return new C11648S(this.f24320m);
    }

    @Override // p062H0.AbstractC1368Y
    /* renamed from: o */
    public final void mo2972o(AbstractC7737p abstractC7737p) {
        ((C11648S) abstractC7737p).f49355z = this.f24320m;
    }
}
