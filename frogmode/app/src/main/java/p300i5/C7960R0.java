package p300i5;

import p041E6.C0900B;
import p150R4.AbstractC3771E0;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5044e;
import p188W.C5136g0;
import p188W.C5145l;
import p188W.C5155q;

/* renamed from: i5.R0 */
/* loaded from: classes3.dex */
public final class C7960R0 implements InterfaceC5044e {

    /* renamed from: m */
    public final /* synthetic */ int f33253m = 1;

    /* renamed from: n */
    public final /* synthetic */ InterfaceC5040a f33254n;

    /* renamed from: o */
    public final /* synthetic */ C5136g0 f33255o;

    public C7960R0(InterfaceC5040a interfaceC5040a, C5136g0 c5136g0) {
        this.f33254n = interfaceC5040a;
        this.f33255o = c5136g0;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        switch (this.f33253m) {
            case 0:
                C5155q c5155q = (C5155q) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c5155q.m8487E()) {
                    c5155q.m8500S();
                } else {
                    c5155q.m8506Y(-1633490746);
                    C5136g0 c5136g0 = this.f33255o;
                    boolean m8520g = c5155q.m8520g(c5136g0);
                    InterfaceC5040a interfaceC5040a = this.f33254n;
                    boolean m8520g2 = m8520g | c5155q.m8520g(interfaceC5040a);
                    Object m8497O = c5155q.m8497O();
                    if (m8520g2 || m8497O == C5145l.f20694a) {
                        m8497O = new C7952Q0(interfaceC5040a, c5136g0, 0);
                        c5155q.m8525i0(m8497O);
                    }
                    c5155q.m8536q(false);
                    AbstractC3771E0.m6978a((InterfaceC5040a) m8497O, "This server renders its own subtitles, so it may ignore some of these.", c5155q, 48, 0);
                }
                break;
            default:
                C5155q c5155q2 = (C5155q) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c5155q2.m8487E()) {
                    c5155q2.m8500S();
                } else {
                    c5155q2.m8506Y(-1633490746);
                    InterfaceC5040a interfaceC5040a2 = this.f33254n;
                    boolean m8520g3 = c5155q2.m8520g(interfaceC5040a2);
                    Object m8497O2 = c5155q2.m8497O();
                    if (m8520g3 || m8497O2 == C5145l.f20694a) {
                        m8497O2 = new C7952Q0(interfaceC5040a2, this.f33255o, 7);
                        c5155q2.m8525i0(m8497O2);
                    }
                    c5155q2.m8536q(false);
                    AbstractC3771E0.m6978a((InterfaceC5040a) m8497O2, null, c5155q2, 0, 2);
                }
                break;
        }
        return C0900B.f3255a;
    }

    public C7960R0(C5136g0 c5136g0, InterfaceC5040a interfaceC5040a) {
        this.f33255o = c5136g0;
        this.f33254n = interfaceC5040a;
    }
}
