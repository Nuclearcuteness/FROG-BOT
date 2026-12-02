package androidx.compose.p231ui.focus;

import p062H0.AbstractC1368Y;
import p195W6.AbstractC5444k;
import p295i0.AbstractC7737p;
import p342n0.C10253l;
import p342n0.C10255n;

/* loaded from: classes.dex */
final class FocusPropertiesElement extends AbstractC1368Y {

    /* renamed from: m */
    public final C10253l f24510m;

    public FocusPropertiesElement(C10253l c10253l) {
        this.f24510m = c10253l;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof FocusPropertiesElement) && AbstractC5444k.m9023c(this.f24510m, ((FocusPropertiesElement) obj).f24510m);
    }

    public final int hashCode() {
        return this.f24510m.hashCode();
    }

    @Override // p062H0.AbstractC1368Y
    /* renamed from: i */
    public final AbstractC7737p mo2971i() {
        C10255n c10255n = new C10255n();
        c10255n.f43716z = this.f24510m;
        return c10255n;
    }

    @Override // p062H0.AbstractC1368Y
    /* renamed from: o */
    public final void mo2972o(AbstractC7737p abstractC7737p) {
        ((C10255n) abstractC7737p).f43716z = this.f24510m;
    }

    public final String toString() {
        return "FocusPropertiesElement(scope=" + this.f24510m + ')';
    }
}
