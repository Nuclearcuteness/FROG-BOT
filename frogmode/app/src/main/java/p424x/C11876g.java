package p424x;

import p004A3.C0140n;
import p078J.C1817L0;
import p078J.C1877q;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5045f;
import p188W.C5154p0;
import p188W.C5155q;
import p261e0.C6928a;
import p277g0.C7365r;

/* renamed from: x.g */
/* loaded from: classes3.dex */
public final class C11876g {

    /* renamed from: a */
    public final C7365r f50201a = new C7365r();

    /* renamed from: b */
    public static void m19059b(C11876g c11876g, C1877q c1877q, boolean z8, InterfaceC5040a interfaceC5040a) {
        c11876g.getClass();
        c11876g.f50201a.add(new C6928a(new C1817L0(c1877q, z8, interfaceC5040a), true, 262103052));
    }

    /* renamed from: a */
    public final void m19060a(C11870a c11870a, C5155q c5155q, int i8) {
        c5155q.m8509a0(1320309496);
        int i9 = (c5155q.m8520g(c11870a) ? 4 : 2) | i8 | (c5155q.m8520g(this) ? 32 : 16);
        if ((i9 & 19) == 18 && c5155q.m8487E()) {
            c5155q.m8500S();
        } else {
            C7365r c7365r = this.f50201a;
            int size = c7365r.size();
            for (int i10 = 0; i10 < size; i10++) {
                ((InterfaceC5045f) c7365r.get(i10)).mo360e(c11870a, c5155q, Integer.valueOf(i9 & 14));
            }
        }
        C5154p0 m8541v = c5155q.m8541v();
        if (m8541v != null) {
            m8541v.f20721d = new C0140n(this, c11870a, i8, 8);
        }
    }
}
