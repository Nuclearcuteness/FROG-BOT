package p078J;

import androidx.compose.p231ui.draw.AbstractC6092a;
import p070I0.AbstractC1652w0;
import p070I0.C1638r1;
import p070I0.InterfaceC1635q1;
import p095L.C2763p;
import p137Q0.C3616L;
import p186V6.InterfaceC5042c;
import p186V6.InterfaceC5044e;
import p186V6.InterfaceC5045f;
import p188W.AbstractC5157r;
import p188W.C5145l;
import p188W.C5155q;
import p189W0.C5176B;
import p189W0.InterfaceC5207u;
import p195W6.AbstractC5445l;
import p295i0.C7735n;
import p295i0.InterfaceC7738q;
import p359p0.C10525d0;

/* renamed from: J.x0 */
/* loaded from: classes3.dex */
public final class C1892x0 extends AbstractC5445l implements InterfaceC5045f {

    /* renamed from: n */
    public final /* synthetic */ C10525d0 f6818n;

    /* renamed from: o */
    public final /* synthetic */ C1860h0 f6819o;

    /* renamed from: p */
    public final /* synthetic */ C5176B f6820p;

    /* renamed from: q */
    public final /* synthetic */ InterfaceC5207u f6821q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1892x0(C10525d0 c10525d0, C1860h0 c1860h0, C5176B c5176b, InterfaceC5207u interfaceC5207u) {
        super(3);
        this.f6818n = c10525d0;
        this.f6819o = c1860h0;
        this.f6820p = c5176b;
        this.f6821q = interfaceC5207u;
    }

    @Override // p186V6.InterfaceC5045f
    /* renamed from: e */
    public final Object mo360e(Object obj, Object obj2, Object obj3) {
        Object obj4;
        InterfaceC7738q interfaceC7738q = (InterfaceC7738q) obj;
        C5155q c5155q = (C5155q) obj2;
        ((Number) obj3).intValue();
        c5155q.m8506Y(-84507373);
        Object m8497O = c5155q.m8497O();
        Object obj5 = C5145l.f20694a;
        if (m8497O == obj5) {
            m8497O = new C2763p();
            c5155q.m8525i0(m8497O);
        }
        C2763p c2763p = (C2763p) m8497O;
        C10525d0 c10525d0 = this.f6818n;
        boolean z8 = c10525d0.f44680a != 16;
        if (((C1638r1) ((InterfaceC1635q1) c5155q.m8530l(AbstractC1652w0.f5738r))).m3560a()) {
            C1860h0 c1860h0 = this.f6819o;
            if (c1860h0.m3919b()) {
                C5176B c5176b = this.f6820p;
                long j8 = c5176b.f20868b;
                if (C3616L.m6717b(j8) && z8) {
                    c5155q.m8506Y(808320157);
                    C3616L c3616l = new C3616L(j8);
                    boolean m8524i = c5155q.m8524i(c2763p);
                    Object m8497O2 = c5155q.m8497O();
                    if (m8524i || m8497O2 == obj5) {
                        m8497O2 = new C1888v0(c2763p, null);
                        c5155q.m8525i0(m8497O2);
                    }
                    AbstractC5157r.m8586h(c5176b.f20867a, c3616l, (InterfaceC5044e) m8497O2, c5155q);
                    boolean m8524i2 = c5155q.m8524i(c2763p);
                    Object obj6 = this.f6821q;
                    boolean m8524i3 = m8524i2 | c5155q.m8524i(obj6) | c5155q.m8520g(c5176b) | c5155q.m8524i(c1860h0) | c5155q.m8520g(c10525d0);
                    Object m8497O3 = c5155q.m8497O();
                    if (m8524i3 || m8497O3 == obj5) {
                        Object c1890w0 = new C1890w0(c2763p, obj6, c5176b, c1860h0, c10525d0, 0);
                        c5155q.m8525i0(c1890w0);
                        m8497O3 = c1890w0;
                    }
                    obj4 = AbstractC6092a.m10254c(interfaceC7738q, (InterfaceC5042c) m8497O3);
                    c5155q.m8536q(false);
                    c5155q.m8536q(false);
                    return obj4;
                }
            }
        }
        c5155q.m8506Y(809534830);
        c5155q.m8536q(false);
        obj4 = C7735n.f31624m;
        c5155q.m8536q(false);
        return obj4;
    }
}
