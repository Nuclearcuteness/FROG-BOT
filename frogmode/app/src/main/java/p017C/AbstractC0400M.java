package p017C;

import p050F6.C1157z;
import p093K6.C2724k;
import p129P.AbstractC3487a;
import p129P.AbstractC3489c;
import p186V6.InterfaceC5040a;
import p188W.C5145l;
import p188W.C5155q;
import p247c4.C6505n;
import p293h7.AbstractC7635F;
import p432y.EnumC11999d0;

/* renamed from: C.M */
/* loaded from: classes.dex */
public abstract class AbstractC0400M {

    /* renamed from: a */
    public static final float f1367a = 1;

    /* renamed from: b */
    public static final C0423w f1368b = new C0423w(null, 0, false, 0.0f, new C0397J(), 0.0f, false, AbstractC7635F.m13221b(C2724k.f9706m), AbstractC3487a.m6328e(), AbstractC3489c.m6451c(0, 0, 0, 15), C1157z.f3959m, 0, 0, 0, EnumC11999d0.f50656m, 0, 0);

    /* renamed from: a */
    public static final C0396I m974a(int i8, int i9, C5155q c5155q) {
        if ((i9 & 1) != 0) {
            i8 = 0;
        }
        Object[] objArr = new Object[0];
        C6505n c6505n = C0396I.f1340x;
        boolean m8516e = c5155q.m8516e(i8) | c5155q.m8516e(0);
        Object m8497O = c5155q.m8497O();
        if (m8516e || m8497O == C5145l.f20694a) {
            m8497O = new C0398K(i8);
            c5155q.m8525i0(m8497O);
        }
        return (C0396I) AbstractC3489c.m6472m0(objArr, c6505n, (InterfaceC5040a) m8497O, c5155q, 0, 4);
    }
}
