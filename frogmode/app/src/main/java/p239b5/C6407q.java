package p239b5;

import p041E6.C0900B;
import p066H4.C1453f;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5044e;
import p188W.C5145l;
import p188W.C5155q;

/* renamed from: b5.q */
/* loaded from: classes3.dex */
public final class C6407q implements InterfaceC5044e {

    /* renamed from: m */
    public final /* synthetic */ int f25868m;

    /* renamed from: n */
    public final /* synthetic */ C1453f f25869n;

    /* renamed from: o */
    public final /* synthetic */ InterfaceC5040a f25870o;

    public /* synthetic */ C6407q(C1453f c1453f, InterfaceC5040a interfaceC5040a, int i8) {
        this.f25868m = i8;
        this.f25869n = c1453f;
        this.f25870o = interfaceC5040a;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        switch (this.f25868m) {
            case 0:
                C5155q c5155q = (C5155q) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c5155q.m8487E()) {
                    c5155q.m8500S();
                } else {
                    c5155q.m8506Y(-1633490746);
                    C1453f c1453f = this.f25869n;
                    boolean m8520g = c5155q.m8520g(c1453f);
                    InterfaceC5040a interfaceC5040a = this.f25870o;
                    boolean m8520g2 = m8520g | c5155q.m8520g(interfaceC5040a);
                    Object m8497O = c5155q.m8497O();
                    if (m8520g2 || m8497O == C5145l.f20694a) {
                        m8497O = new C6399m(c1453f, interfaceC5040a, 1);
                        c5155q.m8525i0(m8497O);
                    }
                    c5155q.m8536q(false);
                    AbstractC6426z0.m10985k(24582, 12, (InterfaceC5040a) m8497O, c5155q, null, "Remove lock", false, true);
                }
                break;
            default:
                C5155q c5155q2 = (C5155q) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c5155q2.m8487E()) {
                    c5155q2.m8500S();
                } else {
                    InterfaceC5040a interfaceC5040a2 = this.f25870o;
                    C1453f c1453f2 = this.f25869n;
                    if (c1453f2 != null) {
                        AbstractC6419w.m10973f(c1453f2, interfaceC5040a2, c5155q2, 48);
                    } else {
                        interfaceC5040a2.mo15a();
                    }
                }
                break;
        }
        return C0900B.f3255a;
    }
}
