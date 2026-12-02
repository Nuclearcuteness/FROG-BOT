package androidx.compose.foundation.lazy.layout;

import p035E.C0676d0;
import p035E.C0710u0;
import p062H0.AbstractC1368Y;
import p195W6.AbstractC5444k;
import p295i0.AbstractC7737p;

/* loaded from: classes.dex */
final class TraversablePrefetchStateModifierElement extends AbstractC1368Y {

    /* renamed from: m */
    public final C0676d0 f24422m;

    public TraversablePrefetchStateModifierElement(C0676d0 c0676d0) {
        this.f24422m = c0676d0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof TraversablePrefetchStateModifierElement) && AbstractC5444k.m9023c(this.f24422m, ((TraversablePrefetchStateModifierElement) obj).f24422m);
    }

    public final int hashCode() {
        return this.f24422m.hashCode();
    }

    @Override // p062H0.AbstractC1368Y
    /* renamed from: i */
    public final AbstractC7737p mo2971i() {
        C0710u0 c0710u0 = new C0710u0();
        c0710u0.f2492z = this.f24422m;
        return c0710u0;
    }

    @Override // p062H0.AbstractC1368Y
    /* renamed from: o */
    public final void mo2972o(AbstractC7737p abstractC7737p) {
        ((C0710u0) abstractC7737p).f2492z = this.f24422m;
    }

    public final String toString() {
        return "TraversablePrefetchStateModifierElement(prefetchState=" + this.f24422m + ')';
    }
}
