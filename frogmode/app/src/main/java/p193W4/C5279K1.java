package p193W4;

import p008B.AbstractC0203L;
import p015B6.C0377o;
import p041E6.C0900B;
import p150R4.AbstractC3853Z;
import p159S4.C4156i1;
import p175U4.C4770F;
import p184V4.AbstractC4912E0;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5042c;
import p186V6.InterfaceC5044e;
import p188W.C5130d0;
import p188W.C5145l;
import p188W.C5155q;
import p188W.InterfaceC5113U0;
import p188W.InterfaceC5122Z;
import p261e0.AbstractC6929b;
import p266e7.AbstractC7049p;

/* renamed from: W4.K1 */
/* loaded from: classes3.dex */
public final class C5279K1 implements InterfaceC5044e {

    /* renamed from: m */
    public final /* synthetic */ int f21315m;

    /* renamed from: n */
    public final /* synthetic */ InterfaceC5040a f21316n;

    /* renamed from: o */
    public final /* synthetic */ InterfaceC5122Z f21317o;

    /* renamed from: p */
    public final /* synthetic */ C0377o f21318p;

    /* renamed from: q */
    public final /* synthetic */ InterfaceC5113U0 f21319q;

    /* renamed from: r */
    public final /* synthetic */ InterfaceC5122Z f21320r;

    /* renamed from: s */
    public final /* synthetic */ InterfaceC5122Z f21321s;

    /* renamed from: t */
    public final /* synthetic */ InterfaceC5122Z f21322t;

    /* renamed from: u */
    public final /* synthetic */ InterfaceC5122Z f21323u;

    /* renamed from: v */
    public final /* synthetic */ C5130d0 f21324v;

    public /* synthetic */ C5279K1(InterfaceC5040a interfaceC5040a, InterfaceC5122Z interfaceC5122Z, C0377o c0377o, InterfaceC5113U0 interfaceC5113U0, InterfaceC5122Z interfaceC5122Z2, InterfaceC5122Z interfaceC5122Z3, InterfaceC5122Z interfaceC5122Z4, InterfaceC5122Z interfaceC5122Z5, C5130d0 c5130d0, int i8) {
        this.f21315m = i8;
        this.f21316n = interfaceC5040a;
        this.f21317o = interfaceC5122Z;
        this.f21318p = c0377o;
        this.f21319q = interfaceC5113U0;
        this.f21320r = interfaceC5122Z2;
        this.f21321s = interfaceC5122Z3;
        this.f21322t = interfaceC5122Z4;
        this.f21323u = interfaceC5122Z5;
        this.f21324v = c5130d0;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        C0900B c0900b = C0900B.f3255a;
        switch (this.f21315m) {
            case 0:
                C5155q c5155q = (C5155q) obj;
                if ((((Number) obj2).intValue() & 3) != 2 || !c5155q.m8487E()) {
                    int i8 = AbstractC5343e2.f21676c;
                    boolean booleanValue = ((Boolean) this.f21319q.getValue()).booleanValue();
                    InterfaceC5122Z interfaceC5122Z = this.f21320r;
                    String str = (String) interfaceC5122Z.getValue();
                    if (AbstractC7049p.m12354c1(str)) {
                        str = null;
                    }
                    String str2 = str;
                    c5155q.m8506Y(5004770);
                    Object m8497O = c5155q.m8497O();
                    Object obj3 = C5145l.f20694a;
                    InterfaceC5122Z interfaceC5122Z2 = this.f21321s;
                    if (m8497O == obj3) {
                        m8497O = new C4770F(17, interfaceC5122Z2);
                        c5155q.m8525i0(m8497O);
                    }
                    InterfaceC5040a interfaceC5040a = (InterfaceC5040a) m8497O;
                    c5155q.m8536q(false);
                    c5155q.m8506Y(-1746271574);
                    InterfaceC5122Z interfaceC5122Z3 = this.f21317o;
                    boolean m8520g = c5155q.m8520g(interfaceC5122Z3);
                    Object m8497O2 = c5155q.m8497O();
                    if (m8520g || m8497O2 == obj3) {
                        m8497O2 = new C5276J1(this.f21322t, interfaceC5122Z3, this.f21323u, 0);
                        c5155q.m8525i0(m8497O2);
                    }
                    InterfaceC5040a interfaceC5040a2 = (InterfaceC5040a) m8497O2;
                    Object m507h = AbstractC0203L.m507h(5004770, c5155q, false);
                    if (m507h == obj3) {
                        m507h = new C4770F(18, interfaceC5122Z2);
                        c5155q.m8525i0(m507h);
                    }
                    InterfaceC5040a interfaceC5040a3 = (InterfaceC5040a) m507h;
                    Object m507h2 = AbstractC0203L.m507h(5004770, c5155q, false);
                    if (m507h2 == obj3) {
                        m507h2 = new C4770F(19, interfaceC5122Z2);
                        c5155q.m8525i0(m507h2);
                    }
                    InterfaceC5040a interfaceC5040a4 = (InterfaceC5040a) m507h2;
                    Object m507h3 = AbstractC0203L.m507h(-1633490746, c5155q, false);
                    if (m507h3 == obj3) {
                        m507h3 = new C4156i1(interfaceC5122Z, this.f21324v, 2);
                        c5155q.m8525i0(m507h3);
                    }
                    c5155q.m8536q(false);
                    AbstractC4912E0.m8174k(true, this.f21316n, booleanValue, true, str2, interfaceC5040a, interfaceC5040a2, interfaceC5040a3, interfaceC5040a4, (InterfaceC5042c) m507h3, this.f21318p, c5155q, 918752262, 0);
                    break;
                } else {
                    c5155q.m8500S();
                    break;
                }
            default:
                C5155q c5155q2 = (C5155q) obj;
                if ((((Number) obj2).intValue() & 3) != 2 || !c5155q2.m8487E()) {
                    InterfaceC5122Z interfaceC5122Z4 = this.f21321s;
                    AbstractC3853Z.m7069b(false, AbstractC6929b.m12224b(-1256835479, new C5279K1(this.f21316n, this.f21317o, this.f21318p, this.f21319q, this.f21320r, interfaceC5122Z4, this.f21322t, this.f21323u, this.f21324v, 0), c5155q2), c5155q2, 48, 1);
                    break;
                } else {
                    c5155q2.m8500S();
                    break;
                }
        }
        return c0900b;
    }
}
