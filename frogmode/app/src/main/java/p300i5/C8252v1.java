package p300i5;

import p041E6.C0900B;
import p186V6.InterfaceC5044e;
import p188W.AbstractC5157r;
import p188W.C5112U;
import p188W.C5132e0;
import p188W.C5136g0;
import p188W.C5145l;
import p188W.C5155q;
import p188W.InterfaceC5122Z;

/* renamed from: i5.v1 */
/* loaded from: classes3.dex */
public final class C8252v1 implements InterfaceC5044e {

    /* renamed from: m */
    public final /* synthetic */ EnumC7890J5 f35475m;

    /* renamed from: n */
    public final /* synthetic */ long f35476n;

    /* renamed from: o */
    public final /* synthetic */ Long f35477o;

    /* renamed from: p */
    public final /* synthetic */ Long f35478p;

    /* renamed from: q */
    public final /* synthetic */ Long f35479q;

    /* renamed from: r */
    public final /* synthetic */ long f35480r;

    /* renamed from: s */
    public final /* synthetic */ Long f35481s;

    /* renamed from: t */
    public final /* synthetic */ C5132e0 f35482t;

    /* renamed from: u */
    public final /* synthetic */ InterfaceC5122Z f35483u;

    /* renamed from: v */
    public final /* synthetic */ C5132e0 f35484v;

    /* renamed from: w */
    public final /* synthetic */ C5136g0 f35485w;

    public C8252v1(EnumC7890J5 enumC7890J5, long j8, Long l8, Long l9, Long l10, long j9, Long l11, C5132e0 c5132e0, InterfaceC5122Z interfaceC5122Z, C5132e0 c5132e02, C5136g0 c5136g0) {
        this.f35475m = enumC7890J5;
        this.f35476n = j8;
        this.f35477o = l8;
        this.f35478p = l9;
        this.f35479q = l10;
        this.f35480r = j9;
        this.f35481s = l11;
        this.f35482t = c5132e0;
        this.f35483u = interfaceC5122Z;
        this.f35484v = c5132e02;
        this.f35485w = c5136g0;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        Long l8 = this.f35479q;
        Long l9 = this.f35478p;
        Long l10 = this.f35477o;
        EnumC7890J5 enumC7890J5 = this.f35475m;
        C5155q c5155q = (C5155q) obj;
        if ((((Number) obj2).intValue() & 3) == 2 && c5155q.m8487E()) {
            c5155q.m8500S();
        } else {
            String str = (String) this.f35485w.getValue();
            long j8 = this.f35476n;
            Long valueOf = Long.valueOf(j8);
            C5132e0 c5132e0 = this.f35482t;
            Object[] objArr = {str, enumC7890J5, valueOf, l10, l9, l8, Long.valueOf(c5132e0.m8391f())};
            c5155q.m8506Y(-1224400529);
            boolean m8520g = c5155q.m8520g(l8) | c5155q.m8520g(l9) | c5155q.m8520g(l10) | c5155q.m8516e(enumC7890J5.ordinal()) | c5155q.m8518f(j8) | c5155q.m8518f(this.f35480r) | c5155q.m8520g(this.f35481s) | c5155q.m8520g(c5132e0);
            Object m8497O = c5155q.m8497O();
            C5112U c5112u = C5145l.f20694a;
            if (m8520g || m8497O == c5112u) {
                m8497O = new C8222s1(this.f35475m, this.f35476n, this.f35477o, this.f35478p, this.f35479q, this.f35480r, this.f35481s, this.f35482t, null);
                c5155q.m8525i0(m8497O);
            }
            c5155q.m8536q(false);
            AbstractC5157r.m8590j(objArr, (InterfaceC5044e) m8497O, c5155q);
            C5132e0 c5132e02 = this.f35484v;
            Long valueOf2 = Long.valueOf(c5132e02.m8391f());
            InterfaceC5122Z interfaceC5122Z = this.f35483u;
            Long l11 = (Long) interfaceC5122Z.getValue();
            c5155q.m8506Y(-1633490746);
            boolean m8520g2 = c5155q.m8520g(interfaceC5122Z) | c5155q.m8520g(c5132e02);
            Object m8497O2 = c5155q.m8497O();
            if (m8520g2 || m8497O2 == c5112u) {
                m8497O2 = new C8232t1(interfaceC5122Z, c5132e02, null);
                c5155q.m8525i0(m8497O2);
            }
            c5155q.m8536q(false);
            AbstractC5157r.m8586h(valueOf2, l11, (InterfaceC5044e) m8497O2, c5155q);
            Long l12 = (Long) interfaceC5122Z.getValue();
            c5155q.m8506Y(-1633490746);
            boolean m8520g3 = c5155q.m8520g(interfaceC5122Z) | c5155q.m8520g(c5132e02);
            Object m8497O3 = c5155q.m8497O();
            if (m8520g3 || m8497O3 == c5112u) {
                m8497O3 = new C8242u1(interfaceC5122Z, c5132e02, null);
                c5155q.m8525i0(m8497O3);
            }
            c5155q.m8536q(false);
            AbstractC5157r.m8584g((InterfaceC5044e) m8497O3, c5155q, l12);
        }
        return C0900B.f3255a;
    }
}
