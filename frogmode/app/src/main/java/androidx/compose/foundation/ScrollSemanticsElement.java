package androidx.compose.foundation;

import p062H0.AbstractC1368Y;
import p195W6.AbstractC5444k;
import p295i0.AbstractC7737p;
import p395t2.AbstractC10980c;
import p415w.C11627A0;
import p415w.C11633D0;

/* loaded from: classes.dex */
final class ScrollSemanticsElement extends AbstractC1368Y {

    /* renamed from: m */
    public final C11633D0 f24327m;

    /* renamed from: n */
    public final boolean f24328n;

    public ScrollSemanticsElement(C11633D0 c11633d0, boolean z8) {
        this.f24327m = c11633d0;
        this.f24328n = z8;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ScrollSemanticsElement)) {
            return false;
        }
        ScrollSemanticsElement scrollSemanticsElement = (ScrollSemanticsElement) obj;
        return AbstractC5444k.m9023c(this.f24327m, scrollSemanticsElement.f24327m) && this.f24328n == scrollSemanticsElement.f24328n;
    }

    public final int hashCode() {
        return AbstractC10980c.m17930l(this.f24328n) + (((((this.f24327m.hashCode() * 31) + 1237) * 961) + 1231) * 31);
    }

    @Override // p062H0.AbstractC1368Y
    /* renamed from: i */
    public final AbstractC7737p mo2971i() {
        C11627A0 c11627a0 = new C11627A0();
        c11627a0.f49290z = this.f24327m;
        c11627a0.f49289A = this.f24328n;
        return c11627a0;
    }

    @Override // p062H0.AbstractC1368Y
    /* renamed from: o */
    public final void mo2972o(AbstractC7737p abstractC7737p) {
        C11627A0 c11627a0 = (C11627A0) abstractC7737p;
        c11627a0.f49290z = this.f24327m;
        c11627a0.f49289A = this.f24328n;
    }

    public final String toString() {
        return "ScrollSemanticsElement(state=" + this.f24327m + ", reverseScrolling=false, flingBehavior=null, isScrollable=true, isVertical=" + this.f24328n + ')';
    }
}
