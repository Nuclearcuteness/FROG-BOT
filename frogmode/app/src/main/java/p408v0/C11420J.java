package p408v0;

import p009B0.C0307x;
import p188W.AbstractC5157r;
import p188W.C5112U;
import p188W.C5130d0;
import p188W.C5136g0;
import p244c1.EnumC6458m;
import p247c4.C6491A;
import p290h4.C7572c;
import p349o.AbstractC10303E;
import p350o0.C10336f;
import p359p0.AbstractC10549y;
import p377r0.InterfaceC10742d;
import p400u0.AbstractC11205b;

/* renamed from: v0.J */
/* loaded from: classes.dex */
public final class C11420J extends AbstractC11205b {

    /* renamed from: q */
    public final C5136g0 f48461q;

    /* renamed from: r */
    public final C5136g0 f48462r;

    /* renamed from: s */
    public final C11416F f48463s;

    /* renamed from: t */
    public final C5130d0 f48464t;

    /* renamed from: u */
    public float f48465u;

    /* renamed from: v */
    public AbstractC10549y f48466v;

    /* renamed from: w */
    public int f48467w;

    public C11420J(C11425d c11425d) {
        C10336f c10336f = new C10336f(0L);
        C5112U c5112u = C5112U.f20651r;
        this.f48461q = AbstractC5157r.m8564S(c10336f, c5112u);
        this.f48462r = AbstractC5157r.m8564S(Boolean.FALSE, c5112u);
        C11416F c11416f = new C11416F(c11425d);
        c11416f.f48442f = new C7572c(2, this);
        this.f48463s = c11416f;
        this.f48464t = AbstractC5157r.m8562Q(0);
        this.f48465u = 1.0f;
        this.f48467w = -1;
    }

    @Override // p400u0.AbstractC11205b
    /* renamed from: a */
    public final void mo13176a(float f8) {
        this.f48465u = f8;
    }

    @Override // p400u0.AbstractC11205b
    /* renamed from: e */
    public final void mo13177e(AbstractC10549y abstractC10549y) {
        this.f48466v = abstractC10549y;
    }

    @Override // p400u0.AbstractC11205b
    /* renamed from: i */
    public final long mo13178i() {
        return ((C10336f) this.f48461q.getValue()).f44147a;
    }

    @Override // p400u0.AbstractC11205b
    /* renamed from: j */
    public final void mo13179j(InterfaceC10742d interfaceC10742d) {
        AbstractC10549y abstractC10549y = this.f48466v;
        C11416F c11416f = this.f48463s;
        if (abstractC10549y == null) {
            abstractC10549y = (AbstractC10549y) c11416f.f48443g.getValue();
        }
        if (((Boolean) this.f48462r.getValue()).booleanValue() && interfaceC10742d.getLayoutDirection() == EnumC6458m.f26000n) {
            long mo2898R = interfaceC10742d.mo2898R();
            C6491A mo2890C = interfaceC10742d.mo2890C();
            long m11270B = mo2890C.m11270B();
            mo2890C.m11306w().mo17011m();
            try {
                ((C0307x) mo2890C.f26214n).m722N(-1.0f, 1.0f, mo2898R);
                c11416f.m18646e(interfaceC10742d, this.f48465u, abstractC10549y);
            } finally {
                AbstractC10303E.m16438B(mo2890C, m11270B);
            }
        } else {
            c11416f.m18646e(interfaceC10742d, this.f48465u, abstractC10549y);
        }
        this.f48467w = this.f48464t.m8389f();
    }
}
