package p261e0;

import p041E6.InterfaceC0906e;
import p188W.C5145l;
import p188W.C5154p0;
import p188W.C5155q;
import p195W6.AbstractC5444k;

/* renamed from: e0.b */
/* loaded from: classes.dex */
public abstract class AbstractC6929b {

    /* renamed from: a */
    public static final Object f27766a = new Object();

    /* renamed from: b */
    public static final C6933f f27767b = new C6933f(0, new long[0], new Object[0]);

    /* renamed from: a */
    public static final int m12223a(int i8, int i9) {
        return i8 << (((i9 % 10) * 3) + 1);
    }

    /* renamed from: b */
    public static final C6928a m12224b(int i8, InterfaceC0906e interfaceC0906e, C5155q c5155q) {
        Object m8497O = c5155q.m8497O();
        if (m8497O == C5145l.f20694a) {
            m8497O = new C6928a(interfaceC0906e, true, i8);
            c5155q.m8525i0(m8497O);
        }
        C6928a c6928a = (C6928a) m8497O;
        c6928a.m12222k(interfaceC0906e);
        return c6928a;
    }

    /* renamed from: c */
    public static final boolean m12225c(C5154p0 c5154p0, C5154p0 c5154p02) {
        if (c5154p0 == null) {
            return true;
        }
        if (c5154p0 instanceof C5154p0) {
            return !c5154p0.m8477b() || c5154p0.equals(c5154p02) || AbstractC5444k.m9023c(c5154p0.f20720c, c5154p02.f20720c);
        }
        return false;
    }
}
