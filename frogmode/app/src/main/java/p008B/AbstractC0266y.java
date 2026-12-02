package p008B;

import p129P.AbstractC3489c;
import p188W.C5145l;
import p188W.C5155q;
import p195W6.AbstractC5444k;
import p295i0.C7723b;
import p295i0.C7728g;

/* renamed from: B.y */
/* loaded from: classes.dex */
public abstract class AbstractC0266y {

    /* renamed from: a */
    public static final C0181A f883a = new C0181A(AbstractC0240l.f808c, C7723b.f31611y);

    /* renamed from: a */
    public static final C0181A m591a(InterfaceC0232h interfaceC0232h, C7728g c7728g, C5155q c5155q, int i8) {
        if (AbstractC5444k.m9023c(interfaceC0232h, AbstractC0240l.f808c) && c7728g.equals(C7723b.f31611y)) {
            c5155q.m8506Y(345962472);
            c5155q.m8536q(false);
            return f883a;
        }
        c5155q.m8506Y(346016319);
        boolean z8 = true;
        boolean z9 = (((i8 & 14) ^ 6) > 4 && c5155q.m8520g(interfaceC0232h)) || (i8 & 6) == 4;
        if ((((i8 & 112) ^ 48) <= 32 || !c5155q.m8520g(c7728g)) && (i8 & 48) != 32) {
            z8 = false;
        }
        boolean z10 = z9 | z8;
        Object m8497O = c5155q.m8497O();
        if (z10 || m8497O == C5145l.f20694a) {
            m8497O = new C0181A(interfaceC0232h, c7728g);
            c5155q.m8525i0(m8497O);
        }
        C0181A c0181a = (C0181A) m8497O;
        c5155q.m8536q(false);
        return c0181a;
    }

    /* renamed from: b */
    public static final long m592b(int i8, int i9, int i10, boolean z8) {
        if (!z8) {
            return AbstractC3489c.m6449b(0, i10, i8, i9);
        }
        int min = Math.min(i8, 262142);
        int min2 = i9 == Integer.MAX_VALUE ? Integer.MAX_VALUE : Math.min(i9, 262142);
        int m6475o = AbstractC3489c.m6475o(min2 == Integer.MAX_VALUE ? min : min2);
        return AbstractC3489c.m6449b(Math.min(m6475o, 0), i10 != Integer.MAX_VALUE ? Math.min(m6475o, i10) : Integer.MAX_VALUE, min, min2);
    }
}
