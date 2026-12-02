package p228a5;

import java.util.List;
import p041E6.C0900B;
import p133P4.InterfaceC3532w;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5044e;
import p188W.C5112U;
import p188W.C5145l;
import p188W.C5155q;
import p188W.InterfaceC5122Z;
import p195W6.AbstractC5442i;
import p239b5.AbstractC6426z0;
import p239b5.C6405p;

/* renamed from: a5.n0 */
/* loaded from: classes3.dex */
public final class C5999n0 implements InterfaceC5044e {

    /* renamed from: m */
    public final /* synthetic */ int f23805m;

    /* renamed from: n */
    public final /* synthetic */ InterfaceC5122Z f23806n;

    /* renamed from: o */
    public final /* synthetic */ InterfaceC5122Z f23807o;

    public /* synthetic */ C5999n0(InterfaceC5122Z interfaceC5122Z, InterfaceC5122Z interfaceC5122Z2, int i8) {
        this.f23805m = i8;
        this.f23806n = interfaceC5122Z;
        this.f23807o = interfaceC5122Z2;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        C0900B c0900b = C0900B.f3255a;
        InterfaceC5122Z interfaceC5122Z = this.f23807o;
        InterfaceC5122Z interfaceC5122Z2 = this.f23806n;
        C5112U c5112u = C5145l.f20694a;
        switch (this.f23805m) {
            case 0:
                C5155q c5155q = (C5155q) obj;
                if ((((Number) obj2).intValue() & 3) != 2 || !c5155q.m8487E()) {
                    List list = AbstractC5927D0.f23408a;
                    InterfaceC3532w interfaceC3532w = (InterfaceC3532w) interfaceC5122Z2.getValue();
                    c5155q.m8506Y(5004770);
                    Object m8497O = c5155q.m8497O();
                    if (m8497O == c5112u) {
                        m8497O = new C5959U(14, interfaceC5122Z);
                        c5155q.m8525i0(m8497O);
                    }
                    c5155q.m8536q(false);
                    AbstractC5927D0.m9816f(interfaceC3532w, (InterfaceC5040a) m8497O, null, c5155q, 48);
                    break;
                } else {
                    c5155q.m8500S();
                    break;
                }
                break;
            default:
                C5155q c5155q2 = (C5155q) obj;
                if ((((Number) obj2).intValue() & 3) != 2 || !c5155q2.m8487E()) {
                    c5155q2.m8506Y(-1633490746);
                    Object m8497O2 = c5155q2.m8497O();
                    if (m8497O2 == c5112u) {
                        m8497O2 = new C6405p(interfaceC5122Z2, interfaceC5122Z, 1);
                        c5155q2.m8525i0(m8497O2);
                    }
                    c5155q2.m8536q(false);
                    AbstractC6426z0.m10985k(54, 28, (InterfaceC5040a) ((AbstractC5442i) m8497O2), c5155q2, null, "Back", false, false);
                    break;
                } else {
                    c5155q2.m8500S();
                    break;
                }
        }
        return c0900b;
    }
}
