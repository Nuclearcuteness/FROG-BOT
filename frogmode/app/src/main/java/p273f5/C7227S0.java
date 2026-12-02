package p273f5;

import p041E6.C0900B;
import p150R4.AbstractC3771E0;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5044e;
import p188W.C5136g0;
import p188W.C5145l;
import p188W.C5155q;
import p248c5.AbstractC6537b;

/* renamed from: f5.S0 */
/* loaded from: classes3.dex */
public final class C7227S0 implements InterfaceC5044e {

    /* renamed from: m */
    public final /* synthetic */ int f29361m;

    /* renamed from: n */
    public final /* synthetic */ C5136g0 f29362n;

    public /* synthetic */ C7227S0(C5136g0 c5136g0, int i8) {
        this.f29361m = i8;
        this.f29362n = c5136g0;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        switch (this.f29361m) {
            case 0:
                C5155q c5155q = (C5155q) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c5155q.m8487E()) {
                    c5155q.m8500S();
                } else {
                    C5136g0 c5136g0 = this.f29362n;
                    if (((Boolean) c5136g0.getValue()).booleanValue()) {
                        c5155q.m8506Y(5004770);
                        Object m8497O = c5155q.m8497O();
                        if (m8497O == C5145l.f20694a) {
                            m8497O = new C7197E0(c5136g0, 21);
                            c5155q.m8525i0(m8497O);
                        }
                        c5155q.m8536q(false);
                        AbstractC6537b.m11502g((InterfaceC5040a) m8497O, c5155q, 6);
                    }
                }
                break;
            default:
                C5155q c5155q2 = (C5155q) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c5155q2.m8487E()) {
                    c5155q2.m8500S();
                } else {
                    C5136g0 c5136g02 = this.f29362n;
                    if (((Boolean) c5136g02.getValue()).booleanValue()) {
                        c5155q2.m8506Y(5004770);
                        Object m8497O2 = c5155q2.m8497O();
                        if (m8497O2 == C5145l.f20694a) {
                            m8497O2 = new C7197E0(c5136g02, 22);
                            c5155q2.m8525i0(m8497O2);
                        }
                        c5155q2.m8536q(false);
                        AbstractC3771E0.m6978a((InterfaceC5040a) m8497O2, "Applies to the built-in player. Servers that play in a web view render their own subtitles and may ignore some of these.", c5155q2, 6, 0);
                    }
                }
                break;
        }
        return C0900B.f3255a;
    }
}
