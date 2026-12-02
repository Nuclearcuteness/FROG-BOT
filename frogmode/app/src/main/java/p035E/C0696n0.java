package p035E;

import java.util.LinkedHashSet;
import java.util.Map;
import p004A3.C0113E;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5042c;
import p188W.AbstractC5157r;
import p188W.C5112U;
import p188W.C5115V0;
import p188W.C5136g0;
import p188W.C5145l;
import p188W.C5154p0;
import p188W.C5155q;
import p261e0.C6928a;
import p268f0.AbstractC7071m;
import p268f0.C7070l;
import p268f0.InterfaceC7061c;
import p268f0.InterfaceC7068j;
import p268f0.InterfaceC7069k;

/* renamed from: E.n0 */
/* loaded from: classes.dex */
public final class C0696n0 implements InterfaceC7069k, InterfaceC7061c {

    /* renamed from: a */
    public final C7070l f2452a;

    /* renamed from: b */
    public final C5136g0 f2453b;

    /* renamed from: c */
    public final LinkedHashSet f2454c;

    public C0696n0(InterfaceC7069k interfaceC7069k, Map map) {
        C0690k0 c0690k0 = new C0690k0(interfaceC7069k, 0);
        C5115V0 c5115v0 = AbstractC7071m.f28433a;
        this.f2452a = new C7070l(map, c0690k0);
        this.f2453b = AbstractC5157r.m8564S(null, C5112U.f20651r);
        this.f2454c = new LinkedHashSet();
    }

    @Override // p268f0.InterfaceC7069k
    /* renamed from: a */
    public final boolean mo1553a(Object obj) {
        return this.f2452a.mo1553a(obj);
    }

    @Override // p268f0.InterfaceC7061c
    /* renamed from: b */
    public final void mo1554b(Object obj, C6928a c6928a, C5155q c5155q, int i8) {
        int i9;
        c5155q.m8509a0(-697180401);
        if ((i8 & 6) == 0) {
            i9 = (c5155q.m8524i(obj) ? 4 : 2) | i8;
        } else {
            i9 = i8;
        }
        if ((i8 & 48) == 0) {
            i9 |= c5155q.m8524i(c6928a) ? 32 : 16;
        }
        if ((i8 & 384) == 0) {
            i9 |= c5155q.m8524i(this) ? 256 : 128;
        }
        if ((i9 & 147) == 146 && c5155q.m8487E()) {
            c5155q.m8500S();
        } else {
            InterfaceC7061c interfaceC7061c = (InterfaceC7061c) this.f2453b.getValue();
            if (interfaceC7061c == null) {
                throw new IllegalArgumentException("null wrappedHolder");
            }
            interfaceC7061c.mo1554b(obj, c6928a, c5155q, i9 & 126);
            boolean m8524i = c5155q.m8524i(this) | c5155q.m8524i(obj);
            Object m8497O = c5155q.m8497O();
            if (m8524i || m8497O == C5145l.f20694a) {
                m8497O = new C0113E(this, 4, obj);
                c5155q.m8525i0(m8497O);
            }
            AbstractC5157r.m8576c(obj, (InterfaceC5042c) m8497O, c5155q);
        }
        C5154p0 m8541v = c5155q.m8541v();
        if (m8541v != null) {
            m8541v.f20721d = new C0694m0(this, obj, c6928a, i8);
        }
    }

    @Override // p268f0.InterfaceC7069k
    /* renamed from: c */
    public final InterfaceC7068j mo1555c(String str, InterfaceC5040a interfaceC5040a) {
        return this.f2452a.mo1555c(str, interfaceC5040a);
    }

    @Override // p268f0.InterfaceC7069k
    /* renamed from: d */
    public final Object mo1556d(String str) {
        return this.f2452a.mo1556d(str);
    }

    @Override // p268f0.InterfaceC7061c
    /* renamed from: e */
    public final void mo1557e(Object obj) {
        InterfaceC7061c interfaceC7061c = (InterfaceC7061c) this.f2453b.getValue();
        if (interfaceC7061c == null) {
            throw new IllegalArgumentException("null wrappedHolder");
        }
        interfaceC7061c.mo1557e(obj);
    }
}
