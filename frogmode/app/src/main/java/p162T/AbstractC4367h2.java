package p162T;

import p154S.AbstractC4028u;
import p154S.C4013f;
import p188W.AbstractC5157r;
import p188W.C5115V0;
import p188W.C5145l;
import p188W.C5155q;
import p188W.C5173z;
import p188W.InterfaceC5122Z;
import p244c1.C6450e;
import p359p0.C10548x;
import p407v.C11326B0;
import p415w.InterfaceC11657a0;

/* renamed from: T.h2 */
/* loaded from: classes.dex */
public abstract class AbstractC4367h2 {

    /* renamed from: a */
    public static final C5115V0 f16727a = new C5115V0(C4375j0.f16824v);

    /* renamed from: b */
    public static final C5173z f16728b = new C5173z(C4375j0.f16823u);

    /* renamed from: c */
    public static final C4372i2 f16729c;

    /* renamed from: d */
    public static final C4372i2 f16730d;

    static {
        long j8 = C10548x.f44721i;
        f16729c = new C4372i2(true, Float.NaN, j8);
        f16730d = new C4372i2(false, Float.NaN, j8);
    }

    /* renamed from: a */
    public static final InterfaceC11657a0 m7481a(boolean z8, float f8, long j8, C5155q c5155q, int i8, int i9) {
        InterfaceC11657a0 c4372i2;
        boolean z9 = true;
        if ((i9 & 1) != 0) {
            z8 = true;
        }
        if ((i9 & 2) != 0) {
            f8 = Float.NaN;
        }
        if ((i9 & 4) != 0) {
            j8 = C10548x.f44721i;
        }
        c5155q.m8506Y(-1280632857);
        if (((Boolean) c5155q.m8530l(f16727a)).booleanValue()) {
            C11326B0 c11326b0 = AbstractC4028u.f14791a;
            InterfaceC5122Z m8571Z = AbstractC5157r.m8571Z(new C10548x(j8), c5155q);
            boolean z10 = (((i8 & 14) ^ 6) > 4 && c5155q.m8522h(z8)) || (i8 & 6) == 4;
            if ((((i8 & 112) ^ 48) <= 32 || !c5155q.m8514d(f8)) && (i8 & 48) != 32) {
                z9 = false;
            }
            boolean z11 = z10 | z9;
            Object m8497O = c5155q.m8497O();
            if (z11 || m8497O == C5145l.f20694a) {
                m8497O = new C4013f(z8, f8, m8571Z);
                c5155q.m8525i0(m8497O);
            }
            c4372i2 = (C4013f) m8497O;
        } else if (C6450e.m11067b(f8, Float.NaN) && C10548x.m17062d(j8, C10548x.f44721i)) {
            c4372i2 = z8 ? f16729c : f16730d;
        } else {
            c4372i2 = new C4372i2(z8, f8, j8);
        }
        c5155q.m8536q(false);
        return c4372i2;
    }
}
