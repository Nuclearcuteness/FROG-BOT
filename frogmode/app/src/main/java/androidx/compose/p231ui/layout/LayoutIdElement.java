package androidx.compose.p231ui.layout;

import p044F0.C1042s;
import p062H0.AbstractC1368Y;
import p195W6.AbstractC5444k;
import p295i0.AbstractC7737p;

/* loaded from: classes.dex */
final class LayoutIdElement extends AbstractC1368Y {

    /* renamed from: m */
    public final Object f24544m;

    public LayoutIdElement(Object obj) {
        this.f24544m = obj;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof LayoutIdElement) && AbstractC5444k.m9023c(this.f24544m, ((LayoutIdElement) obj).f24544m);
    }

    public final int hashCode() {
        return this.f24544m.hashCode();
    }

    @Override // p062H0.AbstractC1368Y
    /* renamed from: i */
    public final AbstractC7737p mo2971i() {
        C1042s c1042s = new C1042s();
        c1042s.f3697z = this.f24544m;
        return c1042s;
    }

    @Override // p062H0.AbstractC1368Y
    /* renamed from: o */
    public final void mo2972o(AbstractC7737p abstractC7737p) {
        ((C1042s) abstractC7737p).f3697z = this.f24544m;
    }

    public final String toString() {
        return "LayoutIdElement(layoutId=" + this.f24544m + ')';
    }
}
