package p162T;

import p001A0.InterfaceC0019a;
import p093K6.InterfaceC2717d;
import p170U.C4632s;
import p186V6.InterfaceC5042c;
import p188W.C5128c0;
import p244c1.C6462q;
import p333m0.AbstractC10102f;
import p350o0.C10333c;

/* renamed from: T.y2 */
/* loaded from: classes3.dex */
public final class C4452y2 implements InterfaceC0019a {

    /* renamed from: m */
    public final /* synthetic */ C4221B2 f17198m;

    /* renamed from: n */
    public final /* synthetic */ InterfaceC5042c f17199n;

    public C4452y2(C4221B2 c4221b2, InterfaceC5042c interfaceC5042c) {
        this.f17198m = c4221b2;
        this.f17199n = interfaceC5042c;
    }

    @Override // p001A0.InterfaceC0019a
    /* renamed from: L */
    public final long mo10L(int i8, long j8, long j9) {
        if (i8 != 1) {
            return 0L;
        }
        C4632s c4632s = this.f17198m.f15815b;
        float m7679e = c4632s.m7679e(C10333c.m16534g(j9));
        C5128c0 c5128c0 = c4632s.f17958j;
        float m8386f = Float.isNaN(c5128c0.m8386f()) ? 0.0f : c5128c0.m8386f();
        c5128c0.m8387g(m7679e);
        return AbstractC10102f.m16042I(0.0f, m7679e - m8386f);
    }

    @Override // p001A0.InterfaceC0019a
    /* renamed from: d0 */
    public final long mo11d0(int i8, long j8) {
        float m16534g = C10333c.m16534g(j8);
        if (m16534g >= 0.0f || i8 != 1) {
            return 0L;
        }
        C4632s c4632s = this.f17198m.f15815b;
        float m7679e = c4632s.m7679e(m16534g);
        C5128c0 c5128c0 = c4632s.f17958j;
        float m8386f = Float.isNaN(c5128c0.m8386f()) ? 0.0f : c5128c0.m8386f();
        c5128c0.m8387g(m7679e);
        return AbstractC10102f.m16042I(0.0f, m7679e - m8386f);
    }

    @Override // p001A0.InterfaceC0019a
    /* renamed from: h0 */
    public final Object mo12h0(long j8, InterfaceC2717d interfaceC2717d) {
        float m11161e = C6462q.m11161e(j8);
        C4221B2 c4221b2 = this.f17198m;
        float m7680f = c4221b2.f15815b.m7680f();
        float m7667c = c4221b2.f15815b.m7678d().m7667c();
        if (m11161e >= 0.0f || m7680f <= m7667c) {
            j8 = 0;
        } else {
            this.f17199n.mo350c(new Float(m11161e));
        }
        return new C6462q(j8);
    }

    @Override // p001A0.InterfaceC0019a
    /* renamed from: x */
    public final Object mo13x(long j8, long j9, InterfaceC2717d interfaceC2717d) {
        this.f17199n.mo350c(new Float(C6462q.m11161e(j9)));
        return new C6462q(j9);
    }
}
