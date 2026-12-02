package p239b5;

import p015B6.C0367e;
import p041E6.C0900B;
import p066H4.C1447I;
import p066H4.C1453f;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5044e;
import p188W.C5145l;
import p188W.C5155q;
import p195W6.AbstractC5442i;

/* renamed from: b5.r */
/* loaded from: classes3.dex */
public final class C6409r implements InterfaceC5044e {

    /* renamed from: m */
    public final /* synthetic */ int f25872m;

    /* renamed from: n */
    public final /* synthetic */ C1453f f25873n;

    public /* synthetic */ C6409r(C1453f c1453f, int i8) {
        this.f25872m = i8;
        this.f25873n = c1453f;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        switch (this.f25872m) {
            case 0:
                C5155q c5155q = (C5155q) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c5155q.m8487E()) {
                    c5155q.m8500S();
                } else {
                    AbstractC6426z0.m10987m(this.f25873n, 96, null, c5155q, 48, 4);
                }
                break;
            case 1:
                C5155q c5155q2 = (C5155q) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c5155q2.m8487E()) {
                    c5155q2.m8500S();
                } else {
                    AbstractC6426z0.m10987m(this.f25873n, 96, null, c5155q2, 48, 4);
                }
                break;
            default:
                C5155q c5155q3 = (C5155q) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c5155q3.m8487E()) {
                    c5155q3.m8500S();
                } else {
                    C1447I c1447i = C1447I.f5064a;
                    c5155q3.m8506Y(5004770);
                    boolean m8524i = c5155q3.m8524i(c1447i);
                    Object m8497O = c5155q3.m8497O();
                    if (m8524i || m8497O == C5145l.f20694a) {
                        m8497O = new C0367e(0, c1447i, C1447I.class, "markAccountStepDone", "markAccountStepDone()V", 0, 16);
                        c5155q3.m8525i0(m8497O);
                    }
                    c5155q3.m8536q(false);
                    AbstractC6426z0.m10975a(this.f25873n, (InterfaceC5040a) ((AbstractC5442i) m8497O), c5155q3, 0);
                }
                break;
        }
        return C0900B.f3255a;
    }
}
