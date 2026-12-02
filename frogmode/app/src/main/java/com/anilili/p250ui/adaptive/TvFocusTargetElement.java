package com.anilili.p250ui.adaptive;

import p062H0.AbstractC1368Y;
import p141Q4.C3699w;
import p141Q4.C3701y;
import p188W.AbstractC5147m;
import p195W6.AbstractC5444k;
import p295i0.AbstractC7737p;

/* loaded from: classes3.dex */
final class TvFocusTargetElement extends AbstractC1368Y {

    /* renamed from: m */
    public final C3699w f26590m;

    public TvFocusTargetElement(C3699w c3699w) {
        AbstractC5444k.m9028h(c3699w, "target");
        this.f26590m = c3699w;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof TvFocusTargetElement) && AbstractC5444k.m9023c(this.f26590m, ((TvFocusTargetElement) obj).f26590m);
    }

    public final int hashCode() {
        return this.f26590m.hashCode();
    }

    @Override // p062H0.AbstractC1368Y
    /* renamed from: i */
    public final AbstractC7737p mo2971i() {
        C3699w c3699w = this.f26590m;
        AbstractC5444k.m9028h(c3699w, "target");
        C3701y c3701y = new C3701y();
        c3701y.f13428z = c3699w;
        return c3701y;
    }

    @Override // p062H0.AbstractC1368Y
    /* renamed from: o */
    public final void mo2972o(AbstractC7737p abstractC7737p) {
        C3701y c3701y = (C3701y) abstractC7737p;
        AbstractC5444k.m9028h(c3701y, "node");
        C3699w c3699w = this.f26590m;
        AbstractC5444k.m9028h(c3699w, "next");
        if (c3699w == c3701y.f13428z) {
            return;
        }
        if (!c3701y.f31637y) {
            c3701y.f13428z = c3699w;
            return;
        }
        boolean z8 = c3701y.f13427A;
        c3701y.m6869y0(false);
        AbstractC5147m.m8423B(c3701y.f13428z.f13423b, -1);
        AbstractC5147m.m8423B(c3699w.f13423b, 1);
        c3701y.f13428z = c3699w;
        c3701y.m6869y0(z8);
    }

    public final String toString() {
        return "TvFocusTargetElement(target=" + this.f26590m + ")";
    }
}
