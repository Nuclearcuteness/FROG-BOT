package p407v;

import p004A3.C0143q;
import p186V6.InterfaceC5044e;
import p188W.AbstractC5157r;
import p188W.C5112U;
import p188W.C5136g0;
import p188W.C5145l;
import p188W.C5154p0;
import p188W.C5155q;
import p188W.InterfaceC5122Z;
import p206Y.C5707d;

/* renamed from: v.J */
/* loaded from: classes.dex */
public final class C11341J {

    /* renamed from: a */
    public final C5707d f48108a = new C5707d(new C11335G[16]);

    /* renamed from: b */
    public final C5136g0 f48109b;

    /* renamed from: c */
    public long f48110c;

    /* renamed from: d */
    public final C5136g0 f48111d;

    public C11341J() {
        Boolean bool = Boolean.FALSE;
        C5112U c5112u = C5112U.f20651r;
        this.f48109b = AbstractC5157r.m8564S(bool, c5112u);
        this.f48110c = Long.MIN_VALUE;
        this.f48111d = AbstractC5157r.m8564S(Boolean.TRUE, c5112u);
    }

    /* renamed from: a */
    public final void m18548a(int i8, C5155q c5155q) {
        c5155q.m8509a0(-318043801);
        if ((((c5155q.m8524i(this) ? 4 : 2) | i8) & 3) == 2 && c5155q.m8487E()) {
            c5155q.m8500S();
        } else {
            Object m8497O = c5155q.m8497O();
            C5112U c5112u = C5145l.f20694a;
            if (m8497O == c5112u) {
                m8497O = AbstractC5157r.m8564S(null, C5112U.f20651r);
                c5155q.m8525i0(m8497O);
            }
            InterfaceC5122Z interfaceC5122Z = (InterfaceC5122Z) m8497O;
            if (((Boolean) this.f48111d.getValue()).booleanValue() || ((Boolean) this.f48109b.getValue()).booleanValue()) {
                c5155q.m8506Y(1719915818);
                boolean m8524i = c5155q.m8524i(this);
                Object m8497O2 = c5155q.m8497O();
                if (m8524i || m8497O2 == c5112u) {
                    m8497O2 = new C11339I(interfaceC5122Z, this, null);
                    c5155q.m8525i0(m8497O2);
                }
                AbstractC5157r.m8584g((InterfaceC5044e) m8497O2, c5155q, this);
                c5155q.m8536q(false);
            } else {
                c5155q.m8506Y(1721436120);
                c5155q.m8536q(false);
            }
        }
        C5154p0 m8541v = c5155q.m8541v();
        if (m8541v != null) {
            m8541v.f20721d = new C0143q(this, i8, 15);
        }
    }
}
