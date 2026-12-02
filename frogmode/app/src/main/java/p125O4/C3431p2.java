package p125O4;

import android.os.Bundle;
import p003A2.AbstractC0057a;
import p003A2.C0097u;
import p003A2.InterfaceC0038G;
import p172U1.C4662M;
import p194W5.C5429g;
import p195W6.AbstractC5444k;
import p395t2.AbstractC10980c;

/* renamed from: O4.p2 */
/* loaded from: classes3.dex */
public final class C3431p2 implements InterfaceC0038G {

    /* renamed from: a */
    public final /* synthetic */ C0097u f12402a;

    /* renamed from: b */
    public final /* synthetic */ C0097u f12403b;

    /* renamed from: c */
    public final /* synthetic */ C0097u f12404c;

    public C3431p2(C0097u c0097u, C0097u c0097u2) {
        this.f12403b = c0097u;
        this.f12404c = c0097u2;
        this.f12402a = c0097u;
    }

    @Override // p003A2.InterfaceC0038G
    /* renamed from: b */
    public final InterfaceC0038G mo78b() {
        return this;
    }

    @Override // p003A2.InterfaceC0038G
    /* renamed from: e */
    public final InterfaceC0038G mo79e(C5429g c5429g) {
        return this;
    }

    @Override // p003A2.InterfaceC0038G
    /* renamed from: f */
    public final InterfaceC0038G mo80f(boolean z8) {
        return this;
    }

    @Override // p003A2.InterfaceC0038G
    /* renamed from: g */
    public final InterfaceC0038G mo81g(AbstractC10980c abstractC10980c) {
        AbstractC5444k.m9028h(abstractC10980c, "p0");
        C0097u c0097u = this.f12402a;
        c0097u.m335c(abstractC10980c);
        return c0097u;
    }

    @Override // p003A2.InterfaceC0038G
    /* renamed from: h */
    public final AbstractC0057a mo82h(C4662M c4662m) {
        AbstractC5444k.m9028h(c4662m, "item");
        Bundle bundle = c4662m.f18123d.f18207I;
        if (bundle == null || !bundle.getBoolean("frogmode.offlineOnly")) {
            AbstractC0057a mo82h = this.f12403b.mo82h(c4662m);
            AbstractC5444k.m9027g(mo82h, "createMediaSource(...)");
            return mo82h;
        }
        AbstractC0057a mo82h2 = this.f12404c.mo82h(c4662m);
        AbstractC5444k.m9027g(mo82h2, "createMediaSource(...)");
        return mo82h2;
    }

    @Override // p003A2.InterfaceC0038G
    /* renamed from: i */
    public final InterfaceC0038G mo83i(C3317Q2 c3317q2) {
        AbstractC5444k.m9028h(c3317q2, "p0");
        C0097u c0097u = this.f12402a;
        c0097u.m336d(c3317q2);
        return c0097u;
    }
}
