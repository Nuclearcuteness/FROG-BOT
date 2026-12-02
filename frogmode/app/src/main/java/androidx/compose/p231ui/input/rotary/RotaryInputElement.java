package androidx.compose.p231ui.input.rotary;

import p027D0.C0519a;
import p062H0.AbstractC1368Y;
import p070I0.C1630p;
import p295i0.AbstractC7737p;

/* loaded from: classes.dex */
final class RotaryInputElement extends AbstractC1368Y {
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof RotaryInputElement)) {
            return false;
        }
        ((RotaryInputElement) obj).getClass();
        Object obj2 = C1630p.f5693p;
        return obj2.equals(obj2);
    }

    public final int hashCode() {
        return C1630p.f5693p.hashCode() * 31;
    }

    @Override // p062H0.AbstractC1368Y
    /* renamed from: i */
    public final AbstractC7737p mo2971i() {
        C0519a c0519a = new C0519a();
        c0519a.f1870z = C1630p.f5693p;
        return c0519a;
    }

    @Override // p062H0.AbstractC1368Y
    /* renamed from: o */
    public final void mo2972o(AbstractC7737p abstractC7737p) {
        ((C0519a) abstractC7737p).f1870z = C1630p.f5693p;
    }

    public final String toString() {
        return "RotaryInputElement(onRotaryScrollEvent=" + C1630p.f5693p + ", onPreRotaryScrollEvent=null)";
    }
}
