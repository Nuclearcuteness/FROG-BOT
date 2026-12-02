package p112N;

import p003A2.C0061c;
import p078J.C1825P0;
import p078J.C1860h0;
import p078J.EnumC1835V;
import p078J.InterfaceC1886u0;
import p189W0.C5176B;
import p195W6.AbstractC5444k;
import p333m0.AbstractC10102f;
import p350o0.C10333c;

/* renamed from: N.M */
/* loaded from: classes3.dex */
public final class C3116M implements InterfaceC1886u0 {

    /* renamed from: a */
    public final /* synthetic */ C3117N f11158a;

    /* renamed from: b */
    public final /* synthetic */ boolean f11159b;

    public C3116M(C3117N c3117n, boolean z8) {
        this.f11158a = c3117n;
        this.f11159b = z8;
    }

    @Override // p078J.InterfaceC1886u0
    /* renamed from: a */
    public final void mo3927a() {
        C3117N c3117n = this.f11158a;
        c3117n.f11175p.setValue(null);
        c3117n.f11176q.setValue(null);
        c3117n.m5526p(true);
    }

    @Override // p078J.InterfaceC1886u0
    /* renamed from: b */
    public final void mo3928b() {
        C3117N c3117n = this.f11158a;
        c3117n.f11175p.setValue(null);
        c3117n.f11176q.setValue(null);
        c3117n.m5526p(true);
    }

    @Override // p078J.InterfaceC1886u0
    /* renamed from: d */
    public final void mo3930d() {
        C1825P0 m3921d;
        boolean z8 = this.f11159b;
        EnumC1835V enumC1835V = z8 ? EnumC1835V.f6567n : EnumC1835V.f6568o;
        C3117N c3117n = this.f11158a;
        c3117n.f11175p.setValue(enumC1835V);
        long m5519i = c3117n.m5519i(z8);
        float f8 = AbstractC3104A.f11118a;
        long m16042I = AbstractC10102f.m16042I(C10333c.m16533f(m5519i), C10333c.m16534g(m5519i) - 1.0f);
        C1860h0 c1860h0 = c3117n.f11163d;
        if (c1860h0 == null || (m3921d = c1860h0.m3921d()) == null) {
            return;
        }
        long m3877e = m3921d.m3877e(m16042I);
        c3117n.f11172m = m3877e;
        c3117n.f11176q.setValue(new C10333c(m3877e));
        c3117n.f11174o = 0L;
        c3117n.f11177r = -1;
        C1860h0 c1860h02 = c3117n.f11163d;
        if (c1860h02 != null) {
            c1860h02.f6658q.setValue(Boolean.TRUE);
        }
        c3117n.m5526p(false);
    }

    @Override // p078J.InterfaceC1886u0
    /* renamed from: e */
    public final void mo3931e(long j8) {
        C3117N c3117n = this.f11158a;
        long m16537j = C10333c.m16537j(c3117n.f11174o, j8);
        c3117n.f11174o = m16537j;
        c3117n.f11176q.setValue(new C10333c(C10333c.m16537j(c3117n.f11172m, m16537j)));
        C5176B m5520j = c3117n.m5520j();
        C10333c m5517g = c3117n.m5517g();
        AbstractC5444k.m9025e(m5517g);
        C0061c c0061c = C3142p.f11256g;
        C3117N.m5511a(c3117n, m5520j, m5517g.f44133a, false, this.f11159b, c0061c, true);
        c3117n.m5526p(false);
    }

    @Override // p078J.InterfaceC1886u0
    public final void onCancel() {
    }

    @Override // p078J.InterfaceC1886u0
    /* renamed from: c */
    public final void mo3929c(long j8) {
    }
}
