package p300i5;

import p041E6.C0900B;
import p186V6.InterfaceC5042c;
import p186V6.InterfaceC5044e;
import p188W.AbstractC5157r;
import p188W.C5112U;
import p188W.C5130d0;
import p188W.C5136g0;
import p188W.C5145l;
import p188W.C5155q;
import p188W.InterfaceC5122Z;
import p342n0.C10257p;

/* renamed from: i5.m5 */
/* loaded from: classes3.dex */
public final class C8166m5 implements InterfaceC5044e {

    /* renamed from: m */
    public final /* synthetic */ boolean f34821m;

    /* renamed from: n */
    public final /* synthetic */ InterfaceC5042c f34822n;

    /* renamed from: o */
    public final /* synthetic */ C5130d0 f34823o;

    /* renamed from: p */
    public final /* synthetic */ C5136g0 f34824p;

    /* renamed from: q */
    public final /* synthetic */ InterfaceC5122Z f34825q;

    /* renamed from: r */
    public final /* synthetic */ InterfaceC5122Z f34826r;

    /* renamed from: s */
    public final /* synthetic */ InterfaceC5122Z f34827s;

    /* renamed from: t */
    public final /* synthetic */ C10257p f34828t;

    public C8166m5(boolean z8, InterfaceC5042c interfaceC5042c, C5130d0 c5130d0, C5136g0 c5136g0, InterfaceC5122Z interfaceC5122Z, InterfaceC5122Z interfaceC5122Z2, InterfaceC5122Z interfaceC5122Z3, C10257p c10257p) {
        this.f34821m = z8;
        this.f34822n = interfaceC5042c;
        this.f34823o = c5130d0;
        this.f34824p = c5136g0;
        this.f34825q = interfaceC5122Z;
        this.f34826r = interfaceC5122Z2;
        this.f34827s = interfaceC5122Z3;
        this.f34828t = c10257p;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        C5155q c5155q = (C5155q) obj;
        if ((((Number) obj2).intValue() & 3) == 2 && c5155q.m8487E()) {
            c5155q.m8500S();
        } else {
            Boolean valueOf = Boolean.valueOf(AbstractC8276x5.m13827e(this.f34824p));
            boolean z8 = this.f34821m;
            Boolean valueOf2 = Boolean.valueOf(z8);
            c5155q.m8506Y(-1224400529);
            boolean m8522h = c5155q.m8522h(z8);
            InterfaceC5042c interfaceC5042c = this.f34822n;
            boolean m8524i = m8522h | c5155q.m8524i(interfaceC5042c);
            Object m8497O = c5155q.m8497O();
            C5112U c5112u = C5145l.f20694a;
            if (m8524i || m8497O == c5112u) {
                C8146k5 c8146k5 = new C8146k5(this.f34821m, this.f34822n, this.f34824p, this.f34825q, this.f34826r, this.f34827s, this.f34828t, null);
                c5155q.m8525i0(c8146k5);
                m8497O = c8146k5;
            }
            c5155q.m8536q(false);
            AbstractC5157r.m8586h(valueOf, valueOf2, (InterfaceC5044e) m8497O, c5155q);
            C5130d0 c5130d0 = this.f34823o;
            Integer valueOf3 = Integer.valueOf(c5130d0.m8389f());
            Boolean valueOf4 = Boolean.valueOf(z8);
            c5155q.m8506Y(-1746271574);
            boolean m8520g = c5155q.m8520g(c5130d0) | c5155q.m8522h(z8) | c5155q.m8524i(interfaceC5042c);
            Object m8497O2 = c5155q.m8497O();
            if (m8520g || m8497O2 == c5112u) {
                m8497O2 = new C8156l5(z8, interfaceC5042c, c5130d0, null);
                c5155q.m8525i0(m8497O2);
            }
            c5155q.m8536q(false);
            AbstractC5157r.m8586h(valueOf3, valueOf4, (InterfaceC5044e) m8497O2, c5155q);
        }
        return C0900B.f3255a;
    }
}
