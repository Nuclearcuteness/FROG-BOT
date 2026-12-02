package p415w;

import android.view.View;
import p041E6.C0900B;
import p062H0.AbstractC1382g;
import p062H0.AbstractC1383g0;
import p062H0.C1353I;
import p062H0.InterfaceC1387i0;
import p062H0.InterfaceC1400p;
import p062H0.InterfaceC1402q;
import p062H0.InterfaceC1409t0;
import p112N.C3122T;
import p112N.C3123U;
import p121O0.C3223k;
import p129P.AbstractC3487a;
import p129P.AbstractC3488b;
import p188W.AbstractC5147m;
import p188W.AbstractC5157r;
import p188W.C5083F;
import p188W.C5112U;
import p188W.C5136g0;
import p244c1.AbstractC6452g;
import p244c1.C6457l;
import p244c1.InterfaceC6447b;
import p293h7.AbstractC7635F;
import p295i0.AbstractC7737p;
import p313j7.C8947e;
import p333m0.AbstractC10102f;
import p350o0.C10333c;

/* renamed from: w.i0 */
/* loaded from: classes3.dex */
public final class C11673i0 extends AbstractC7737p implements InterfaceC1402q, InterfaceC1400p, InterfaceC1409t0, InterfaceC1387i0 {

    /* renamed from: A */
    public C3123U f49410A;

    /* renamed from: B */
    public InterfaceC11697u0 f49411B;

    /* renamed from: C */
    public View f49412C;

    /* renamed from: D */
    public InterfaceC6447b f49413D;

    /* renamed from: E */
    public InterfaceC11695t0 f49414E;

    /* renamed from: G */
    public C5083F f49416G;

    /* renamed from: I */
    public C6457l f49418I;

    /* renamed from: J */
    public C8947e f49419J;

    /* renamed from: z */
    public C3122T f49420z;

    /* renamed from: F */
    public final C5136g0 f49415F = AbstractC5157r.m8564S(null, C5112U.f20648o);

    /* renamed from: H */
    public long f49417H = 9205357640488583168L;

    public C11673i0(C3122T c3122t, C3123U c3123u, InterfaceC11697u0 interfaceC11697u0) {
        this.f49420z = c3122t;
        this.f49410A = c3123u;
        this.f49411B = interfaceC11697u0;
    }

    /* renamed from: A0 */
    public final void m18887A0() {
        InterfaceC6447b interfaceC6447b = this.f49413D;
        if (interfaceC6447b == null) {
            interfaceC6447b = AbstractC1382g.m3016q(this).f4646E;
            this.f49413D = interfaceC6447b;
        }
        long j8 = ((C10333c) this.f49420z.mo350c(interfaceC6447b)).f44133a;
        if (!AbstractC10102f.m16064l0(j8) || !AbstractC10102f.m16064l0(m18889y0())) {
            this.f49417H = 9205357640488583168L;
            InterfaceC11695t0 interfaceC11695t0 = this.f49414E;
            if (interfaceC11695t0 != null) {
                ((C11699v0) interfaceC11695t0).m18916b();
                return;
            }
            return;
        }
        this.f49417H = C10333c.m16537j(m18889y0(), j8);
        if (this.f49414E == null) {
            m18890z0();
        }
        InterfaceC11695t0 interfaceC11695t02 = this.f49414E;
        if (interfaceC11695t02 != null) {
            interfaceC11695t02.mo18913a(this.f49417H, 9205357640488583168L);
        }
        m18888B0();
    }

    /* renamed from: B0 */
    public final void m18888B0() {
        InterfaceC6447b interfaceC6447b;
        InterfaceC11695t0 interfaceC11695t0 = this.f49414E;
        if (interfaceC11695t0 == null || (interfaceC6447b = this.f49413D) == null) {
            return;
        }
        C11699v0 c11699v0 = (C11699v0) interfaceC11695t0;
        long m18917c = c11699v0.m18917c();
        C6457l c6457l = this.f49418I;
        if (AbstractC5147m.m8426E(c6457l) && m18917c == c6457l.f25998a) {
            return;
        }
        C3123U c3123u = this.f49410A;
        long mo626v = interfaceC6447b.mo626v(AbstractC3487a.m6335h0(c11699v0.m18917c()));
        float m11071b = AbstractC6452g.m11071b(mo626v);
        InterfaceC6447b interfaceC6447b2 = c3123u.f11194o;
        c3123u.f11195p.setValue(new C6457l(AbstractC3487a.m6332g(interfaceC6447b2.mo611N(m11071b), interfaceC6447b2.mo611N(AbstractC6452g.m11070a(mo626v)))));
        this.f49418I = new C6457l(c11699v0.m18917c());
    }

    @Override // p062H0.InterfaceC1387i0
    /* renamed from: I */
    public final void mo875I() {
        AbstractC1382g.m3013n(this, new C11669g0(this, 2));
    }

    @Override // p062H0.InterfaceC1402q
    /* renamed from: K */
    public final void mo876K(AbstractC1383g0 abstractC1383g0) {
        this.f49415F.setValue(abstractC1383g0);
    }

    @Override // p062H0.InterfaceC1409t0
    /* renamed from: Y */
    public final /* synthetic */ boolean mo1546Y() {
        return false;
    }

    @Override // p062H0.InterfaceC1409t0
    /* renamed from: a0 */
    public final /* synthetic */ boolean mo1547a0() {
        return false;
    }

    @Override // p062H0.InterfaceC1400p
    /* renamed from: d */
    public final void mo877d(C1353I c1353i) {
        c1353i.m2900a();
        C8947e c8947e = this.f49419J;
        if (c8947e != null) {
            c8947e.mo14943s(C0900B.f3255a);
        }
    }

    @Override // p062H0.InterfaceC1400p
    /* renamed from: e0 */
    public final /* synthetic */ void mo878e0() {
    }

    @Override // p062H0.InterfaceC1409t0
    /* renamed from: i */
    public final void mo1548i(C3223k c3223k) {
        c3223k.m5610h(AbstractC11675j0.f49424a, new C11669g0(this, 1));
    }

    @Override // p295i0.AbstractC7737p
    /* renamed from: q0 */
    public final void mo20q0() {
        mo875I();
        this.f49419J = AbstractC3488b.m6384a(0, 7, null);
        AbstractC7635F.m13243x(m13357m0(), null, null, new C11671h0(this, null), 3);
    }

    @Override // p295i0.AbstractC7737p
    /* renamed from: r0 */
    public final void mo21r0() {
        InterfaceC11695t0 interfaceC11695t0 = this.f49414E;
        if (interfaceC11695t0 != null) {
            ((C11699v0) interfaceC11695t0).m18916b();
        }
        this.f49414E = null;
    }

    /* renamed from: y0 */
    public final long m18889y0() {
        if (this.f49416G == null) {
            this.f49416G = AbstractC5157r.m8552G(new C11669g0(this, 0));
        }
        C5083F c5083f = this.f49416G;
        if (c5083f != null) {
            return ((C10333c) c5083f.getValue()).f44133a;
        }
        return 9205357640488583168L;
    }

    /* renamed from: z0 */
    public final void m18890z0() {
        InterfaceC11695t0 interfaceC11695t0 = this.f49414E;
        if (interfaceC11695t0 != null) {
            ((C11699v0) interfaceC11695t0).m18916b();
        }
        View view = this.f49412C;
        if (view == null) {
            view = AbstractC1382g.m3018s(this);
        }
        this.f49412C = view;
        InterfaceC6447b interfaceC6447b = this.f49413D;
        if (interfaceC6447b == null) {
            interfaceC6447b = AbstractC1382g.m3016q(this).f4646E;
        }
        this.f49413D = interfaceC6447b;
        this.f49414E = this.f49411B.mo18914a(view, interfaceC6447b);
        m18888B0();
    }
}
