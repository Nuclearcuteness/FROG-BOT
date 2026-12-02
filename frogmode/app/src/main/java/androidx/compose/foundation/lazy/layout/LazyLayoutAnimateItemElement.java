package androidx.compose.foundation.lazy.layout;

import p035E.C0697o;
import p062H0.AbstractC1368Y;
import p195W6.AbstractC5444k;
import p295i0.AbstractC7737p;
import p407v.C11368e0;

/* loaded from: classes3.dex */
public final class LazyLayoutAnimateItemElement extends AbstractC1368Y {

    /* renamed from: m */
    public final C11368e0 f24415m;

    public LazyLayoutAnimateItemElement(C11368e0 c11368e0) {
        this.f24415m = c11368e0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LazyLayoutAnimateItemElement)) {
            return false;
        }
        LazyLayoutAnimateItemElement lazyLayoutAnimateItemElement = (LazyLayoutAnimateItemElement) obj;
        lazyLayoutAnimateItemElement.getClass();
        return AbstractC5444k.m9023c(this.f24415m, lazyLayoutAnimateItemElement.f24415m);
    }

    public final int hashCode() {
        C11368e0 c11368e0 = this.f24415m;
        return (c11368e0 == null ? 0 : c11368e0.hashCode()) * 31;
    }

    @Override // p062H0.AbstractC1368Y
    /* renamed from: i */
    public final AbstractC7737p mo2971i() {
        C0697o c0697o = new C0697o();
        c0697o.f2455z = this.f24415m;
        return c0697o;
    }

    @Override // p062H0.AbstractC1368Y
    /* renamed from: o */
    public final void mo2972o(AbstractC7737p abstractC7737p) {
        C0697o c0697o = (C0697o) abstractC7737p;
        c0697o.getClass();
        c0697o.f2455z = this.f24415m;
    }

    public final String toString() {
        return "LazyLayoutAnimateItemElement(fadeInSpec=null, placementSpec=" + this.f24415m + ", fadeOutSpec=null)";
    }
}
