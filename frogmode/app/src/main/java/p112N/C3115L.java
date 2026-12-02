package p112N;

import p003A2.C0061c;
import p058G5.AbstractC1302e;
import p078J.C1825P0;
import p078J.C1860h0;
import p078J.EnumC1835V;
import p078J.EnumC1837W;
import p078J.InterfaceC1886u0;
import p129P.AbstractC3489c;
import p137Q0.C3616L;
import p188W.C5136g0;
import p189W0.C5176B;
import p189W0.InterfaceC5207u;
import p195W6.AbstractC5444k;
import p333m0.AbstractC10102f;
import p350o0.C10333c;
import p425x0.C11885b;
import p425x0.InterfaceC11884a;

/* renamed from: N.L */
/* loaded from: classes3.dex */
public final class C3115L implements InterfaceC1886u0 {

    /* renamed from: a */
    public final /* synthetic */ int f11156a;

    /* renamed from: b */
    public final /* synthetic */ C3117N f11157b;

    public /* synthetic */ C3115L(C3117N c3117n, int i8) {
        this.f11156a = i8;
        this.f11157b = c3117n;
    }

    @Override // p078J.InterfaceC1886u0
    /* renamed from: a */
    public final void mo3927a() {
        switch (this.f11156a) {
            case 0:
                C3117N c3117n = this.f11157b;
                c3117n.f11175p.setValue(null);
                c3117n.f11176q.setValue(null);
                break;
            default:
                m5510i();
                break;
        }
    }

    @Override // p078J.InterfaceC1886u0
    /* renamed from: b */
    public final void mo3928b() {
        switch (this.f11156a) {
            case 0:
                C3117N c3117n = this.f11157b;
                c3117n.f11175p.setValue(null);
                c3117n.f11176q.setValue(null);
                break;
        }
    }

    /* JADX WARN: Type inference failed for: r15v10, types: [V6.c, W6.l] */
    @Override // p078J.InterfaceC1886u0
    /* renamed from: c */
    public final void mo3929c(long j8) {
        C1825P0 m3921d;
        long j9;
        C1825P0 m3921d2;
        C1825P0 m3921d3;
        switch (this.f11156a) {
            case 0:
                C3117N c3117n = this.f11157b;
                long m5519i = c3117n.m5519i(true);
                float f8 = AbstractC3104A.f11118a;
                long m16042I = AbstractC10102f.m16042I(C10333c.m16533f(m5519i), C10333c.m16534g(m5519i) - 1.0f);
                C1860h0 c1860h0 = c3117n.f11163d;
                if (c1860h0 != null && (m3921d = c1860h0.m3921d()) != null) {
                    long m3877e = m3921d.m3877e(m16042I);
                    c3117n.f11172m = m3877e;
                    c3117n.f11176q.setValue(new C10333c(m3877e));
                    c3117n.f11174o = 0L;
                    c3117n.f11175p.setValue(EnumC1835V.f6566m);
                    c3117n.m5526p(false);
                    break;
                }
                break;
            default:
                C3117N c3117n2 = this.f11157b;
                if (c3117n2.m5518h()) {
                    C5136g0 c5136g0 = c3117n2.f11175p;
                    if (((EnumC1835V) c5136g0.getValue()) == null) {
                        c5136g0.setValue(EnumC1835V.f6568o);
                        c3117n2.f11177r = -1;
                        c3117n2.m5521k();
                        C1860h0 c1860h02 = c3117n2.f11163d;
                        if (c1860h02 == null || (m3921d3 = c1860h02.m3921d()) == null || !m3921d3.m3875c(j8)) {
                            j9 = j8;
                            C1860h0 c1860h03 = c3117n2.f11163d;
                            if (c1860h03 != null && (m3921d2 = c1860h03.m3921d()) != null) {
                                int mo3885d = c3117n2.f11161b.mo3885d(m3921d2.m3874b(j9, true));
                                C5176B m5512c = C3117N.m5512c(c3117n2.m5520j().f20867a, AbstractC3489c.m6471m(mo3885d, mo3885d));
                                c3117n2.m5516f(false);
                                InterfaceC11884a interfaceC11884a = c3117n2.f11168i;
                                if (interfaceC11884a != null) {
                                    ((C11885b) interfaceC11884a).m19065a(9);
                                }
                                c3117n2.f11162c.mo350c(m5512c);
                            }
                        } else if (c3117n2.m5520j().f20867a.f13147m.length() != 0) {
                            c3117n2.m5516f(false);
                            j9 = j8;
                            c3117n2.f11173n = Integer.valueOf((int) (C3117N.m5511a(c3117n2, C5176B.m8653a(c3117n2.m5520j(), null, C3616L.f13119b, 5), j9, true, false, C3142p.f11254e, true) >> 32));
                        }
                        c3117n2.m5524n(EnumC1837W.f6573m);
                        c3117n2.f11172m = j9;
                        c3117n2.f11176q.setValue(new C10333c(j9));
                        c3117n2.f11174o = 0L;
                        break;
                    }
                }
                break;
        }
    }

    @Override // p078J.InterfaceC1886u0
    /* renamed from: d */
    public final void mo3930d() {
        int i8 = this.f11156a;
    }

    /* JADX WARN: Type inference failed for: r0v6, types: [V6.c, W6.l] */
    @Override // p078J.InterfaceC1886u0
    /* renamed from: e */
    public final void mo3931e(long j8) {
        C1825P0 m3921d;
        InterfaceC11884a interfaceC11884a;
        C1825P0 m3921d2;
        switch (this.f11156a) {
            case 0:
                C3117N c3117n = this.f11157b;
                c3117n.f11174o = C10333c.m16537j(c3117n.f11174o, j8);
                C1860h0 c1860h0 = c3117n.f11163d;
                if (c1860h0 != null && (m3921d = c1860h0.m3921d()) != null) {
                    c3117n.f11176q.setValue(new C10333c(C10333c.m16537j(c3117n.f11172m, c3117n.f11174o)));
                    InterfaceC5207u interfaceC5207u = c3117n.f11161b;
                    C10333c m5517g = c3117n.m5517g();
                    AbstractC5444k.m9025e(m5517g);
                    int mo3885d = interfaceC5207u.mo3885d(m3921d.m3874b(m5517g.f44133a, true));
                    long m6471m = AbstractC3489c.m6471m(mo3885d, mo3885d);
                    if (!C3616L.m6716a(m6471m, c3117n.m5520j().f20868b)) {
                        C1860h0 c1860h02 = c3117n.f11163d;
                        if ((c1860h02 == null || ((Boolean) c1860h02.f6658q.getValue()).booleanValue()) && (interfaceC11884a = c3117n.f11168i) != null) {
                            ((C11885b) interfaceC11884a).m19065a(9);
                        }
                        c3117n.f11162c.mo350c(C3117N.m5512c(c3117n.m5520j().f20867a, m6471m));
                        break;
                    }
                }
                break;
            default:
                C3117N c3117n2 = this.f11157b;
                if (c3117n2.m5518h() && c3117n2.m5520j().f20867a.f13147m.length() != 0) {
                    c3117n2.f11174o = C10333c.m16537j(c3117n2.f11174o, j8);
                    C1860h0 c1860h03 = c3117n2.f11163d;
                    if (c1860h03 != null && (m3921d2 = c1860h03.m3921d()) != null) {
                        c3117n2.f11176q.setValue(new C10333c(C10333c.m16537j(c3117n2.f11172m, c3117n2.f11174o)));
                        Integer num = c3117n2.f11173n;
                        C0061c c0061c = C3142p.f11254e;
                        if (num == null) {
                            C10333c m5517g2 = c3117n2.m5517g();
                            AbstractC5444k.m9025e(m5517g2);
                            if (!m3921d2.m3875c(m5517g2.f44133a)) {
                                int mo3885d2 = c3117n2.f11161b.mo3885d(m3921d2.m3874b(c3117n2.f11172m, true));
                                InterfaceC5207u interfaceC5207u2 = c3117n2.f11161b;
                                C10333c m5517g3 = c3117n2.m5517g();
                                AbstractC5444k.m9025e(m5517g3);
                                if (mo3885d2 == interfaceC5207u2.mo3885d(m3921d2.m3874b(m5517g3.f44133a, true))) {
                                    c0061c = C3142p.f11253d;
                                }
                                C5176B m5520j = c3117n2.m5520j();
                                C10333c m5517g4 = c3117n2.m5517g();
                                AbstractC5444k.m9025e(m5517g4);
                                C3117N.m5511a(c3117n2, m5520j, m5517g4.f44133a, false, false, c0061c, true);
                                int i8 = C3616L.f13120c;
                            }
                        }
                        Integer num2 = c3117n2.f11173n;
                        int intValue = num2 != null ? num2.intValue() : m3921d2.m3874b(c3117n2.f11172m, false);
                        C10333c m5517g5 = c3117n2.m5517g();
                        AbstractC5444k.m9025e(m5517g5);
                        int m3874b = m3921d2.m3874b(m5517g5.f44133a, false);
                        if (c3117n2.f11173n != null || intValue != m3874b) {
                            C5176B m5520j2 = c3117n2.m5520j();
                            C10333c m5517g6 = c3117n2.m5517g();
                            AbstractC5444k.m9025e(m5517g6);
                            C3117N.m5511a(c3117n2, m5520j2, m5517g6.f44133a, false, false, c0061c, true);
                            int i82 = C3616L.f13120c;
                        }
                    }
                    c3117n2.m5526p(false);
                    break;
                }
                break;
        }
    }

    /* renamed from: i */
    public void m5510i() {
        C3117N c3117n = this.f11157b;
        c3117n.f11175p.setValue(null);
        c3117n.f11176q.setValue(null);
        c3117n.m5526p(true);
        c3117n.f11173n = null;
        boolean m6717b = C3616L.m6717b(c3117n.m5520j().f20868b);
        c3117n.m5524n(m6717b ? EnumC1837W.f6575o : EnumC1837W.f6574n);
        C1860h0 c1860h0 = c3117n.f11163d;
        if (c1860h0 != null) {
            c1860h0.f6654m.setValue(Boolean.valueOf(!m6717b && AbstractC1302e.m2705M(c3117n, true)));
        }
        C1860h0 c1860h02 = c3117n.f11163d;
        if (c1860h02 != null) {
            c1860h02.f6655n.setValue(Boolean.valueOf(!m6717b && AbstractC1302e.m2705M(c3117n, false)));
        }
        C1860h0 c1860h03 = c3117n.f11163d;
        if (c1860h03 == null) {
            return;
        }
        c1860h03.f6656o.setValue(Boolean.valueOf(m6717b && AbstractC1302e.m2705M(c3117n, true)));
    }

    @Override // p078J.InterfaceC1886u0
    public final void onCancel() {
        switch (this.f11156a) {
            case 0:
                break;
            default:
                m5510i();
                break;
        }
    }

    /* renamed from: f */
    private final void m5506f() {
    }

    /* renamed from: g */
    private final void m5507g() {
    }

    /* renamed from: h */
    private final void m5508h() {
    }

    /* renamed from: j */
    private final void m5509j() {
    }
}
