package p008B;

import p129P.AbstractC3489c;
import p188W.C5145l;
import p188W.C5155q;
import p195W6.AbstractC5444k;
import p295i0.C7723b;
import p295i0.C7729h;

/* renamed from: B.v0 */
/* loaded from: classes.dex */
public abstract class AbstractC0261v0 {

    /* renamed from: a */
    public static final C0265x0 f869a = new C0265x0(AbstractC0240l.f806a, C7723b.f31608v);

    /* renamed from: a */
    public static final long m588a(int i8, int i9, int i10, boolean z8) {
        if (!z8) {
            return AbstractC3489c.m6449b(i8, i9, 0, i10);
        }
        int min = Math.min(i8, 262142);
        int min2 = i9 == Integer.MAX_VALUE ? Integer.MAX_VALUE : Math.min(i9, 262142);
        int m6475o = AbstractC3489c.m6475o(min2 == Integer.MAX_VALUE ? min : min2);
        return AbstractC3489c.m6449b(min, min2, Math.min(m6475o, 0), i10 != Integer.MAX_VALUE ? Math.min(m6475o, i10) : Integer.MAX_VALUE);
    }

    /* renamed from: b */
    public static final C0265x0 m589b(InterfaceC0226e interfaceC0226e, C7729h c7729h, C5155q c5155q, int i8) {
        if (AbstractC5444k.m9023c(interfaceC0226e, AbstractC0240l.f806a) && AbstractC5444k.m9023c(c7729h, C7723b.f31608v)) {
            c5155q.m8506Y(-849081669);
            c5155q.m8536q(false);
            return f869a;
        }
        c5155q.m8506Y(-849030798);
        boolean z8 = true;
        boolean z9 = (((i8 & 14) ^ 6) > 4 && c5155q.m8520g(interfaceC0226e)) || (i8 & 6) == 4;
        if ((((i8 & 112) ^ 48) <= 32 || !c5155q.m8520g(c7729h)) && (i8 & 48) != 32) {
            z8 = false;
        }
        boolean z10 = z9 | z8;
        Object m8497O = c5155q.m8497O();
        if (z10 || m8497O == C5145l.f20694a) {
            m8497O = new C0265x0(interfaceC0226e, c7729h);
            c5155q.m8525i0(m8497O);
        }
        C0265x0 c0265x0 = (C0265x0) m8497O;
        c5155q.m8536q(false);
        return c0265x0;
    }
}
