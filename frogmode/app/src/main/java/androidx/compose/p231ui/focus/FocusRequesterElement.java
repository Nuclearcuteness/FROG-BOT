package androidx.compose.p231ui.focus;

import p062H0.AbstractC1368Y;
import p195W6.AbstractC5444k;
import p295i0.AbstractC7737p;
import p342n0.C10257p;
import p342n0.C10259r;

/* loaded from: classes.dex */
final class FocusRequesterElement extends AbstractC1368Y {

    /* renamed from: m */
    public final C10257p f24511m;

    public FocusRequesterElement(C10257p c10257p) {
        this.f24511m = c10257p;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof FocusRequesterElement) && AbstractC5444k.m9023c(this.f24511m, ((FocusRequesterElement) obj).f24511m);
    }

    public final int hashCode() {
        return this.f24511m.hashCode();
    }

    @Override // p062H0.AbstractC1368Y
    /* renamed from: i */
    public final AbstractC7737p mo2971i() {
        C10259r c10259r = new C10259r();
        c10259r.f43723z = this.f24511m;
        return c10259r;
    }

    @Override // p062H0.AbstractC1368Y
    /* renamed from: o */
    public final void mo2972o(AbstractC7737p abstractC7737p) {
        C10259r c10259r = (C10259r) abstractC7737p;
        c10259r.f43723z.f43722a.m9513m(c10259r);
        C10257p c10257p = this.f24511m;
        c10259r.f43723z = c10257p;
        c10257p.f43722a.m9502b(c10259r);
    }

    public final String toString() {
        return "FocusRequesterElement(focusRequester=" + this.f24511m + ')';
    }
}
