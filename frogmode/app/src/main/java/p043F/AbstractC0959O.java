package p043F;

import p093K6.C2724k;
import p129P.AbstractC3487a;
import p129P.AbstractC3489c;
import p186V6.InterfaceC5040a;
import p188W.C5145l;
import p188W.C5155q;
import p247c4.C6505n;
import p293h7.AbstractC7635F;
import p432y.EnumC11999d0;
import p441z.C12292o;

/* renamed from: F.O */
/* loaded from: classes.dex */
public abstract class AbstractC0959O {

    /* renamed from: a */
    public static final float f3477a = 56;

    /* renamed from: b */
    public static final C0947C f3478b;

    /* renamed from: c */
    public static final C0956L f3479c;

    static {
        EnumC11999d0 enumC11999d0 = EnumC11999d0.f50657n;
        C12292o c12292o = C12292o.f51918a;
        C0955K c0955k = new C0955K();
        AbstractC7635F.m13221b(C2724k.f9706m);
        f3478b = new C0947C(0, 0, 0, enumC11999d0, 0, 0, 0, c12292o, c0955k);
        f3479c = new C0956L();
    }

    /* renamed from: a */
    public static final long m2059a(C0947C c0947c, int i8) {
        long j8 = (i8 * (c0947c.f3400c + c0947c.f3399b)) + (-c0947c.f3403f) + c0947c.f3401d;
        EnumC11999d0 enumC11999d0 = EnumC11999d0.f50657n;
        EnumC11999d0 enumC11999d02 = c0947c.f3402e;
        long m2043a = c0947c.m2043a();
        int i9 = (int) (enumC11999d02 == enumC11999d0 ? m2043a >> 32 : m2043a & 4294967295L);
        c0947c.f3412o.getClass();
        long m6301E = j8 - (i9 - AbstractC3487a.m6301E(0, 0, i9));
        if (m6301E < 0) {
            return 0L;
        }
        return m6301E;
    }

    /* renamed from: b */
    public static final C0966e m2060b(int i8, InterfaceC5040a interfaceC5040a, C5155q c5155q, int i9) {
        if ((i9 & 1) != 0) {
            i8 = 0;
        }
        Object[] objArr = new Object[0];
        C6505n c6505n = C0966e.f3491I;
        boolean m8516e = c5155q.m8516e(i8) | c5155q.m8514d(0.0f) | c5155q.m8520g(interfaceC5040a);
        Object m8497O = c5155q.m8497O();
        if (m8516e || m8497O == C5145l.f20694a) {
            m8497O = new C0958N(i8, interfaceC5040a);
            c5155q.m8525i0(m8497O);
        }
        C0966e c0966e = (C0966e) AbstractC3489c.m6472m0(objArr, c6505n, (InterfaceC5040a) m8497O, c5155q, 0, 4);
        c0966e.f3492H.setValue(interfaceC5040a);
        return c0966e;
    }
}
