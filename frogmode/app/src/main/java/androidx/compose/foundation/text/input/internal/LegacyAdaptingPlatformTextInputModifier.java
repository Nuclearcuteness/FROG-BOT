package androidx.compose.foundation.text.input.internal;

import p062H0.AbstractC1368Y;
import p078J.C1860h0;
import p095L.C2754g;
import p095L.C2772y;
import p112N.C3117N;
import p195W6.AbstractC5444k;
import p295i0.AbstractC7737p;

/* loaded from: classes3.dex */
final class LegacyAdaptingPlatformTextInputModifier extends AbstractC1368Y {

    /* renamed from: m */
    public final C2754g f24461m;

    /* renamed from: n */
    public final C1860h0 f24462n;

    /* renamed from: o */
    public final C3117N f24463o;

    public LegacyAdaptingPlatformTextInputModifier(C2754g c2754g, C1860h0 c1860h0, C3117N c3117n) {
        this.f24461m = c2754g;
        this.f24462n = c1860h0;
        this.f24463o = c3117n;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LegacyAdaptingPlatformTextInputModifier)) {
            return false;
        }
        LegacyAdaptingPlatformTextInputModifier legacyAdaptingPlatformTextInputModifier = (LegacyAdaptingPlatformTextInputModifier) obj;
        return AbstractC5444k.m9023c(this.f24461m, legacyAdaptingPlatformTextInputModifier.f24461m) && AbstractC5444k.m9023c(this.f24462n, legacyAdaptingPlatformTextInputModifier.f24462n) && AbstractC5444k.m9023c(this.f24463o, legacyAdaptingPlatformTextInputModifier.f24463o);
    }

    public final int hashCode() {
        return this.f24463o.hashCode() + ((this.f24462n.hashCode() + (this.f24461m.hashCode() * 31)) * 31);
    }

    @Override // p062H0.AbstractC1368Y
    /* renamed from: i */
    public final AbstractC7737p mo2971i() {
        C3117N c3117n = this.f24463o;
        return new C2772y(this.f24461m, this.f24462n, c3117n);
    }

    @Override // p062H0.AbstractC1368Y
    /* renamed from: o */
    public final void mo2972o(AbstractC7737p abstractC7737p) {
        C2772y c2772y = (C2772y) abstractC7737p;
        if (c2772y.f31637y) {
            c2772y.f9806z.mo4936h();
            c2772y.f9806z.m4939k(c2772y);
        }
        C2754g c2754g = this.f24461m;
        c2772y.f9806z = c2754g;
        if (c2772y.f31637y) {
            if (c2754g.f9776a != null) {
                throw new IllegalStateException("Expected textInputModifierNode to be null");
            }
            c2754g.f9776a = c2772y;
        }
        c2772y.f9803A = this.f24462n;
        c2772y.f9804B = this.f24463o;
    }

    public final String toString() {
        return "LegacyAdaptingPlatformTextInputModifier(serviceAdapter=" + this.f24461m + ", legacyTextFieldState=" + this.f24462n + ", textFieldSelectionManager=" + this.f24463o + ')';
    }
}
