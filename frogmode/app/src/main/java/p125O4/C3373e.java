package p125O4;

import java.io.IOException;
import p003A2.C0034D;
import p003A2.C0105y;
import p172U1.C4657H0;
import p172U1.C4672X;
import p172U1.C4682d0;
import p172U1.C4711s;
import p195W6.AbstractC5444k;
import p199X1.AbstractC5617G;
import p279g2.C7402D;
import p279g2.C7436g;
import p288h2.C7540a;
import p288h2.C7541b;
import p288h2.InterfaceC7542c;
import p297i2.C7761k;
import p322k7.C9528m0;

/* renamed from: O4.e */
/* loaded from: classes3.dex */
public final class C3373e implements InterfaceC7542c {

    /* renamed from: a */
    public final C7402D f12174a;

    public C3373e(C7402D c7402d) {
        AbstractC5444k.m9028h(c7402d, "player");
        this.f12174a = c7402d;
    }

    @Override // p288h2.InterfaceC7542c
    /* renamed from: a */
    public final /* synthetic */ void mo6041a(C7402D c7402d, C7541b c7541b) {
    }

    @Override // p288h2.InterfaceC7542c
    /* renamed from: b */
    public final /* synthetic */ void mo6042b(C7540a c7540a, C0034D c0034d) {
    }

    @Override // p288h2.InterfaceC7542c
    /* renamed from: c */
    public final /* synthetic */ void mo6043c(int i8, long j8, C7540a c7540a) {
    }

    @Override // p288h2.InterfaceC7542c
    /* renamed from: d */
    public final /* synthetic */ void mo6044d(int i8, long j8, C7540a c7540a) {
    }

    @Override // p288h2.InterfaceC7542c
    /* renamed from: e */
    public final /* synthetic */ void mo6045e(C7436g c7436g) {
    }

    @Override // p288h2.InterfaceC7542c
    /* renamed from: g */
    public final void mo6046g(C7540a c7540a, C7436g c7436g) {
        AbstractC5444k.m9028h(c7436g, "counters");
        if (AbstractC3378f.f12202c == this.f12174a) {
            AbstractC3378f.f12202c = null;
            AbstractC3378f.f12200a.m15772i(null);
        }
    }

    @Override // p288h2.InterfaceC7542c
    /* renamed from: h */
    public final /* synthetic */ void mo6047h(C7540a c7540a, String str, long j8) {
    }

    @Override // p288h2.InterfaceC7542c
    /* renamed from: i */
    public final /* synthetic */ void mo6048i(C7540a c7540a, C4657H0 c4657h0) {
    }

    @Override // p288h2.InterfaceC7542c
    /* renamed from: j */
    public final /* synthetic */ void mo6049j(C7540a c7540a, String str, long j8) {
    }

    @Override // p288h2.InterfaceC7542c
    /* renamed from: m */
    public final void mo6050m(C7540a c7540a, C4711s c4711s) {
        C3368d c3368d;
        AbstractC5444k.m9028h(c4711s, "format");
        C7402D c7402d = AbstractC3378f.f12202c;
        C7402D c7402d2 = this.f12174a;
        EnumC3383g enumC3383g = (c7402d != c7402d2 || (c3368d = (C3368d) AbstractC3378f.f12200a.getValue()) == null) ? null : c3368d.f12143d;
        AbstractC3378f.f12202c = c7402d2;
        C9528m0 c9528m0 = AbstractC3378f.f12200a;
        C3368d c3368d2 = new C3368d(c4711s.f18564n, c4711s.f18561k, c4711s.f18540F, enumC3383g);
        c9528m0.getClass();
        c9528m0.m15773k(null, c3368d2);
    }

    @Override // p288h2.InterfaceC7542c
    /* renamed from: n */
    public final /* synthetic */ void mo6051n(C4672X c4672x) {
    }

    @Override // p288h2.InterfaceC7542c
    /* renamed from: p */
    public final void mo6052p(C7540a c7540a, C7761k c7761k) {
        int i8;
        if (AbstractC3378f.f12202c != this.f12174a) {
            return;
        }
        EnumC3383g enumC3383g = (c7761k.f31730e || (i8 = c7761k.f31726a) == 0 || AbstractC5617G.m9270O(i8)) ? EnumC3383g.f12217n : EnumC3383g.f12218o;
        C9528m0 c9528m0 = AbstractC3378f.f12200a;
        C3368d c3368d = (C3368d) c9528m0.getValue();
        c9528m0.m15772i(c3368d != null ? new C3368d(c3368d.f12140a, c3368d.f12141b, c3368d.f12142c, enumC3383g) : null);
    }

    @Override // p288h2.InterfaceC7542c
    /* renamed from: q */
    public final /* synthetic */ void mo6053q(Exception exc) {
    }

    @Override // p288h2.InterfaceC7542c
    /* renamed from: r */
    public final /* synthetic */ void mo6054r(C7540a c7540a, C0105y c0105y, C0034D c0034d, IOException iOException, boolean z8) {
    }

    @Override // p288h2.InterfaceC7542c
    /* renamed from: s */
    public final /* synthetic */ void mo6055s(C4682d0 c4682d0, int i8) {
    }
}
