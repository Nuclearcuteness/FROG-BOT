package p329l5;

import p041E6.C0900B;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5044e;
import p188W.C5145l;
import p188W.C5155q;
import p241b7.AbstractC6437i;
import p300i5.AbstractC7985T7;
import p320k5.C9181U7;

/* renamed from: l5.J5 */
/* loaded from: classes3.dex */
public final class C9675J5 implements InterfaceC5044e {

    /* renamed from: m */
    public final /* synthetic */ int f40848m = 1;

    /* renamed from: n */
    public final /* synthetic */ int f40849n;

    /* renamed from: o */
    public final /* synthetic */ int f40850o;

    /* renamed from: p */
    public final /* synthetic */ C9181U7 f40851p;

    public C9675J5(int i8, int i9, C9181U7 c9181u7) {
        this.f40849n = i8;
        this.f40850o = i9;
        this.f40851p = c9181u7;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        switch (this.f40848m) {
            case 0:
                C5155q c5155q = (C5155q) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c5155q.m8487E()) {
                    c5155q.m8500S();
                } else {
                    AbstractC6437i.m11032h(this.f40851p, this.f40849n, this.f40850o, c5155q, 0);
                }
                break;
            default:
                C5155q c5155q2 = (C5155q) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c5155q2.m8487E()) {
                    c5155q2.m8500S();
                } else {
                    String valueOf = String.valueOf(this.f40849n);
                    c5155q2.m8506Y(5004770);
                    C9181U7 c9181u7 = this.f40851p;
                    boolean m8520g = c5155q2.m8520g(c9181u7);
                    Object m8497O = c5155q2.m8497O();
                    Object obj3 = C5145l.f20694a;
                    if (m8520g || m8497O == obj3) {
                        m8497O = new C9897i(17, c9181u7);
                        c5155q2.m8525i0(m8497O);
                    }
                    InterfaceC5040a interfaceC5040a = (InterfaceC5040a) m8497O;
                    c5155q2.m8536q(false);
                    c5155q2.m8506Y(5004770);
                    boolean m8520g2 = c5155q2.m8520g(c9181u7);
                    Object m8497O2 = c5155q2.m8497O();
                    if (m8520g2 || m8497O2 == obj3) {
                        m8497O2 = new C9897i(18, c9181u7);
                        c5155q2.m8525i0(m8497O2);
                    }
                    c5155q2.m8536q(false);
                    AbstractC7985T7.m13663q(this.f40850o, "auto", "sub", valueOf, false, false, null, interfaceC5040a, (InterfaceC5040a) m8497O2, false, false, null, null, null, c5155q2, 432, 54, 29296);
                }
                break;
        }
        return C0900B.f3255a;
    }

    public C9675J5(C9181U7 c9181u7, int i8, int i9) {
        this.f40851p = c9181u7;
        this.f40849n = i8;
        this.f40850o = i9;
    }
}
