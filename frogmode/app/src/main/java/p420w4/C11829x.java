package p420w4;

import p041E6.C0900B;
import p175U4.AbstractC4775K;
import p186V6.InterfaceC5042c;
import p186V6.InterfaceC5044e;
import p188W.C5145l;
import p188W.C5155q;
import p257d5.AbstractC6858D;
import p445z3.C12363D;

/* renamed from: w4.x */
/* loaded from: classes3.dex */
public final class C11829x implements InterfaceC5044e {

    /* renamed from: m */
    public final /* synthetic */ int f50099m;

    /* renamed from: n */
    public final /* synthetic */ C12363D f50100n;

    public /* synthetic */ C11829x(C12363D c12363d, int i8) {
        this.f50099m = i8;
        this.f50100n = c12363d;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        switch (this.f50099m) {
            case 0:
                C5155q c5155q = (C5155q) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c5155q.m8487E()) {
                    c5155q.m8500S();
                } else {
                    c5155q.m8506Y(5004770);
                    C12363D c12363d = this.f50100n;
                    boolean m8524i = c5155q.m8524i(c12363d);
                    Object m8497O = c5155q.m8497O();
                    if (m8524i || m8497O == C5145l.f20694a) {
                        m8497O = new C11823r(c12363d, 3);
                        c5155q.m8525i0(m8497O);
                    }
                    c5155q.m8536q(false);
                    AbstractC4775K.m7906c(0, (InterfaceC5042c) m8497O, c5155q, null);
                }
                break;
            default:
                C5155q c5155q2 = (C5155q) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c5155q2.m8487E()) {
                    c5155q2.m8500S();
                } else {
                    c5155q2.m8506Y(5004770);
                    C12363D c12363d2 = this.f50100n;
                    boolean m8524i2 = c5155q2.m8524i(c12363d2);
                    Object m8497O2 = c5155q2.m8497O();
                    if (m8524i2 || m8497O2 == C5145l.f20694a) {
                        m8497O2 = new C11823r(c12363d2, 8);
                        c5155q2.m8525i0(m8497O2);
                    }
                    c5155q2.m8536q(false);
                    AbstractC6858D.m12174g((InterfaceC5042c) m8497O2, null, null, c5155q2, 0);
                }
                break;
        }
        return C0900B.f3255a;
    }
}
