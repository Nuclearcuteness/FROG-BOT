package p004A3;

import p041E6.C0900B;
import p100L4.C2804E;
import p186V6.InterfaceC5042c;
import p186V6.InterfaceC5044e;
import p188W.AbstractC5157r;
import p188W.C5145l;
import p188W.C5155q;
import p195W6.AbstractC5445l;
import p213Y6.AbstractC5779a;
import p244c1.AbstractC6463r;
import p261e0.AbstractC6929b;
import p261e0.C6928a;
import p268f0.C7066h;
import p277g0.C7365r;
import p295i0.InterfaceC7738q;
import p407v.C11326B0;
import p445z3.C12391m;

/* renamed from: A3.o */
/* loaded from: classes3.dex */
public final class C0141o extends AbstractC5445l implements InterfaceC5044e {

    /* renamed from: n */
    public final /* synthetic */ int f526n = 1;

    /* renamed from: o */
    public final /* synthetic */ Object f527o;

    /* renamed from: p */
    public final /* synthetic */ Object f528p;

    /* renamed from: q */
    public final /* synthetic */ Object f529q;

    /* renamed from: r */
    public final /* synthetic */ Object f530r;

    /* renamed from: s */
    public final /* synthetic */ Object f531s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0141o(C2804E c2804e, InterfaceC7738q interfaceC7738q, C11326B0 c11326b0, String str, C6928a c6928a, int i8) {
        super(2);
        this.f527o = c2804e;
        this.f528p = interfaceC7738q;
        this.f529q = c11326b0;
        this.f530r = str;
        this.f531s = c6928a;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        switch (this.f526n) {
            case 0:
                C5155q c5155q = (C5155q) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c5155q.m8487E()) {
                    c5155q.m8500S();
                } else {
                    C12391m c12391m = (C12391m) this.f527o;
                    boolean m8524i = c5155q.m8524i(c12391m);
                    C0148v c0148v = (C0148v) this.f528p;
                    boolean m8520g = m8524i | c5155q.m8520g(c0148v);
                    Object m8497O = c5155q.m8497O();
                    if (m8520g || m8497O == C5145l.f20694a) {
                        m8497O = new C0139m((C7365r) this.f530r, c12391m, c0148v, 0);
                        c5155q.m8525i0(m8497O);
                    }
                    AbstractC5157r.m8576c(c12391m, (InterfaceC5042c) m8497O, c5155q);
                    AbstractC5779a.m9583a(c12391m, (C7066h) this.f529q, AbstractC6929b.m12224b(-497631156, new C0140n((C0147u) this.f531s, 0, c12391m), c5155q), c5155q, 384);
                }
                break;
            default:
                ((Number) obj2).intValue();
                int m8587h0 = AbstractC5157r.m8587h0(28081);
                String str = (String) this.f530r;
                C6928a c6928a = (C6928a) this.f531s;
                C11326B0 c11326b0 = (C11326B0) this.f529q;
                AbstractC6463r.m11184d((C2804E) this.f527o, (InterfaceC7738q) this.f528p, c11326b0, str, c6928a, (C5155q) obj, m8587h0);
                break;
        }
        return C0900B.f3255a;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0141o(C12391m c12391m, C0148v c0148v, C7066h c7066h, C7365r c7365r, C0147u c0147u) {
        super(2);
        this.f527o = c12391m;
        this.f528p = c0148v;
        this.f529q = c7066h;
        this.f530r = c7365r;
        this.f531s = c0147u;
    }
}
