package androidx.compose.foundation;

import p062H0.AbstractC1368Y;
import p195W6.AbstractC5444k;
import p295i0.AbstractC7737p;
import p395t2.AbstractC10980c;
import p415w.C11633D0;
import p415w.C11635E0;

/* loaded from: classes.dex */
public final class ScrollingLayoutElement extends AbstractC1368Y {

    /* renamed from: m */
    public final C11633D0 f24329m;

    /* renamed from: n */
    public final boolean f24330n;

    public ScrollingLayoutElement(C11633D0 c11633d0, boolean z8) {
        this.f24329m = c11633d0;
        this.f24330n = z8;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof ScrollingLayoutElement)) {
            return false;
        }
        ScrollingLayoutElement scrollingLayoutElement = (ScrollingLayoutElement) obj;
        return AbstractC5444k.m9023c(this.f24329m, scrollingLayoutElement.f24329m) && this.f24330n == scrollingLayoutElement.f24330n;
    }

    public final int hashCode() {
        return AbstractC10980c.m17930l(this.f24330n) + (((this.f24329m.hashCode() * 31) + 1237) * 31);
    }

    @Override // p062H0.AbstractC1368Y
    /* renamed from: i */
    public final AbstractC7737p mo2971i() {
        C11635E0 c11635e0 = new C11635E0();
        c11635e0.f49314z = this.f24329m;
        c11635e0.f49313A = this.f24330n;
        return c11635e0;
    }

    @Override // p062H0.AbstractC1368Y
    /* renamed from: o */
    public final void mo2972o(AbstractC7737p abstractC7737p) {
        C11635E0 c11635e0 = (C11635E0) abstractC7737p;
        c11635e0.f49314z = this.f24329m;
        c11635e0.f49313A = this.f24330n;
    }
}
