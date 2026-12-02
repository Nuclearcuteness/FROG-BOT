package p026D;

import p050F6.C1157z;
import p093K6.C2724k;
import p129P.AbstractC3489c;
import p186V6.InterfaceC5040a;
import p188W.C5145l;
import p188W.C5155q;
import p247c4.C6505n;
import p293h7.AbstractC7635F;
import p432y.EnumC11999d0;

/* renamed from: D.N */
/* loaded from: classes3.dex */
public abstract class AbstractC0491N {

    /* renamed from: a */
    public static final C0516x f1754a;

    static {
        C0489L c0489l = new C0489L();
        C1157z c1157z = C1157z.f3959m;
        EnumC11999d0 enumC11999d0 = EnumC11999d0.f50656m;
        AbstractC7635F.m13221b(C2724k.f9706m);
        f1754a = new C0516x(null, 0, false, 0.0f, c0489l, false, 0, C0515w.f1824r, c1157z, 0, 0, 0, enumC11999d0, 0, 0);
    }

    /* renamed from: a */
    public static final C0488K m1263a(int i8, int i9, C5155q c5155q) {
        if ((i9 & 1) != 0) {
            i8 = 0;
        }
        Object[] objArr = new Object[0];
        C6505n c6505n = C0488K.f1733t;
        boolean m8516e = c5155q.m8516e(i8) | c5155q.m8516e(0);
        Object m8497O = c5155q.m8497O();
        if (m8516e || m8497O == C5145l.f20694a) {
            m8497O = new C0490M(i8);
            c5155q.m8525i0(m8497O);
        }
        return (C0488K) AbstractC3489c.m6472m0(objArr, c6505n, (InterfaceC5040a) m8497O, c5155q, 0, 4);
    }
}
