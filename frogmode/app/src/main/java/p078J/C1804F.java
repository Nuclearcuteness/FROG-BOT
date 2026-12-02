package p078J;

import p008B.C0208P;
import p041E6.C0900B;
import p044F0.InterfaceC1041r;
import p058G5.AbstractC1302e;
import p070I0.C1638r1;
import p070I0.InterfaceC1635q1;
import p112N.C3117N;
import p137Q0.C3616L;
import p186V6.InterfaceC5042c;
import p188W.C5136g0;
import p189W0.C5176B;
import p189W0.C5183I;
import p189W0.InterfaceC5207u;
import p195W6.AbstractC5444k;
import p195W6.AbstractC5445l;
import p222a.AbstractC5852a;
import p350o0.C10334d;

/* renamed from: J.F */
/* loaded from: classes3.dex */
public final class C1804F extends AbstractC5445l implements InterfaceC5042c {

    /* renamed from: n */
    public final /* synthetic */ C1860h0 f6453n;

    /* renamed from: o */
    public final /* synthetic */ boolean f6454o;

    /* renamed from: p */
    public final /* synthetic */ InterfaceC1635q1 f6455p;

    /* renamed from: q */
    public final /* synthetic */ C3117N f6456q;

    /* renamed from: r */
    public final /* synthetic */ C5176B f6457r;

    /* renamed from: s */
    public final /* synthetic */ InterfaceC5207u f6458s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1804F(C1860h0 c1860h0, boolean z8, InterfaceC1635q1 interfaceC1635q1, C3117N c3117n, C5176B c5176b, InterfaceC5207u interfaceC5207u) {
        super(1);
        this.f6453n = c1860h0;
        this.f6454o = z8;
        this.f6455p = interfaceC1635q1;
        this.f6456q = c3117n;
        this.f6457r = c5176b;
        this.f6458s = interfaceC5207u;
    }

    @Override // p186V6.InterfaceC5042c
    /* renamed from: c */
    public final Object mo350c(Object obj) {
        C5183I c5183i;
        InterfaceC1041r interfaceC1041r;
        InterfaceC1041r interfaceC1041r2;
        InterfaceC1041r interfaceC1041r3 = (InterfaceC1041r) obj;
        C1860h0 c1860h0 = this.f6453n;
        c1860h0.f6649h = interfaceC1041r3;
        C1825P0 m3921d = c1860h0.m3921d();
        if (m3921d != null) {
            m3921d.f6543b = interfaceC1041r3;
        }
        if (this.f6454o) {
            EnumC1837W m3918a = c1860h0.m3918a();
            EnumC1837W enumC1837W = EnumC1837W.f6574n;
            C5176B c5176b = this.f6457r;
            C3117N c3117n = this.f6456q;
            C5136g0 c5136g0 = c1860h0.f6656o;
            if (m3918a == enumC1837W) {
                if (((Boolean) c1860h0.f6653l.getValue()).booleanValue() && ((C1638r1) this.f6455p).m3560a()) {
                    c3117n.m5525o();
                } else {
                    c3117n.m5521k();
                }
                c1860h0.f6654m.setValue(Boolean.valueOf(AbstractC1302e.m2705M(c3117n, true)));
                c1860h0.f6655n.setValue(Boolean.valueOf(AbstractC1302e.m2705M(c3117n, false)));
                c5136g0.setValue(Boolean.valueOf(C3616L.m6717b(c5176b.f20868b)));
            } else if (c1860h0.m3918a() == EnumC1837W.f6575o) {
                c5136g0.setValue(Boolean.valueOf(AbstractC1302e.m2705M(c3117n, true)));
            }
            InterfaceC5207u interfaceC5207u = this.f6458s;
            AbstractC1852d0.m3911n(c1860h0, c5176b, interfaceC5207u);
            C1825P0 m3921d2 = c1860h0.m3921d();
            if (m3921d2 != null && (c5183i = c1860h0.f6646e) != null && c1860h0.m3919b() && (interfaceC1041r = m3921d2.f6543b) != null && interfaceC1041r.mo2095u() && (interfaceC1041r2 = m3921d2.f6544c) != null) {
                C0208P c0208p = new C0208P(12, interfaceC1041r);
                C10334d m9661X = AbstractC5852a.m9661X(interfaceC1041r);
                C10334d mo2082A = interfaceC1041r.mo2082A(interfaceC1041r2, false);
                if (AbstractC5444k.m9023c((C5183I) c5183i.f20896a.f20871b.get(), c5183i)) {
                    c5183i.f20897b.mo4929a(c5176b, interfaceC5207u, m3921d2.f6542a, c0208p, m9661X, mo2082A);
                }
            }
        }
        return C0900B.f3255a;
    }
}
