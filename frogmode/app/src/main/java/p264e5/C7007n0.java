package p264e5;

import com.anilili.data.model.DiscoverFilters;
import java.util.List;
import p008B.InterfaceC0262w;
import p015B6.C0367e;
import p026D.C0488K;
import p041E6.C0900B;
import p133P4.C3531v;
import p141Q4.C3679c;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5042c;
import p186V6.InterfaceC5045f;
import p188W.C5112U;
import p188W.C5145l;
import p188W.C5155q;
import p188W.InterfaceC5122Z;
import p193W4.C5271I;
import p195W6.AbstractC5442i;
import p195W6.AbstractC5444k;
import p342n0.C10257p;

/* renamed from: e5.n0 */
/* loaded from: classes3.dex */
public final class C7007n0 implements InterfaceC5045f {

    /* renamed from: A */
    public final /* synthetic */ InterfaceC5122Z f28218A;

    /* renamed from: B */
    public final /* synthetic */ C10257p f28219B;

    /* renamed from: C */
    public final /* synthetic */ InterfaceC5122Z f28220C;

    /* renamed from: D */
    public final /* synthetic */ InterfaceC5122Z f28221D;

    /* renamed from: E */
    public final /* synthetic */ InterfaceC5122Z f28222E;

    /* renamed from: m */
    public final /* synthetic */ C3531v f28223m;

    /* renamed from: n */
    public final /* synthetic */ C6961I0 f28224n;

    /* renamed from: o */
    public final /* synthetic */ InterfaceC5042c f28225o;

    /* renamed from: p */
    public final /* synthetic */ C0488K f28226p;

    /* renamed from: q */
    public final /* synthetic */ float f28227q;

    /* renamed from: r */
    public final /* synthetic */ float f28228r;

    /* renamed from: s */
    public final /* synthetic */ C3679c f28229s;

    /* renamed from: t */
    public final /* synthetic */ boolean f28230t;

    /* renamed from: u */
    public final /* synthetic */ InterfaceC5042c f28231u;

    /* renamed from: v */
    public final /* synthetic */ InterfaceC5042c f28232v;

    /* renamed from: w */
    public final /* synthetic */ InterfaceC5122Z f28233w;

    /* renamed from: x */
    public final /* synthetic */ InterfaceC5122Z f28234x;

    /* renamed from: y */
    public final /* synthetic */ InterfaceC5122Z f28235y;

    /* renamed from: z */
    public final /* synthetic */ InterfaceC5122Z f28236z;

    public C7007n0(C3531v c3531v, C6961I0 c6961i0, InterfaceC5042c interfaceC5042c, C0488K c0488k, float f8, float f9, C3679c c3679c, boolean z8, InterfaceC5042c interfaceC5042c2, InterfaceC5042c interfaceC5042c3, InterfaceC5122Z interfaceC5122Z, InterfaceC5122Z interfaceC5122Z2, InterfaceC5122Z interfaceC5122Z3, InterfaceC5122Z interfaceC5122Z4, InterfaceC5122Z interfaceC5122Z5, C10257p c10257p, InterfaceC5122Z interfaceC5122Z6, InterfaceC5122Z interfaceC5122Z7, InterfaceC5122Z interfaceC5122Z8) {
        this.f28223m = c3531v;
        this.f28224n = c6961i0;
        this.f28225o = interfaceC5042c;
        this.f28226p = c0488k;
        this.f28227q = f8;
        this.f28228r = f9;
        this.f28229s = c3679c;
        this.f28230t = z8;
        this.f28231u = interfaceC5042c2;
        this.f28232v = interfaceC5042c3;
        this.f28233w = interfaceC5122Z;
        this.f28234x = interfaceC5122Z2;
        this.f28235y = interfaceC5122Z3;
        this.f28236z = interfaceC5122Z4;
        this.f28218A = interfaceC5122Z5;
        this.f28219B = c10257p;
        this.f28220C = interfaceC5122Z6;
        this.f28221D = interfaceC5122Z7;
        this.f28222E = interfaceC5122Z8;
    }

    @Override // p186V6.InterfaceC5045f
    /* renamed from: e */
    public final Object mo360e(Object obj, Object obj2, Object obj3) {
        C6961I0 c6961i0;
        C5112U c5112u;
        boolean z8;
        C5112U c5112u2;
        Object c0367e;
        C6961I0 c6961i02;
        InterfaceC0262w interfaceC0262w = (InterfaceC0262w) obj;
        C5155q c5155q = (C5155q) obj2;
        int intValue = ((Number) obj3).intValue();
        AbstractC5444k.m9028h(interfaceC0262w, "$this$PullRefreshContainer");
        if ((intValue & 6) == 0) {
            intValue |= c5155q.m8520g(interfaceC0262w) ? 4 : 2;
        }
        if ((intValue & 19) == 18 && c5155q.m8487E()) {
            c5155q.m8500S();
        } else {
            List list = (List) this.f28223m.f12820a;
            DiscoverFilters discoverFilters = (DiscoverFilters) this.f28233w.getValue();
            int intValue2 = ((Number) this.f28234x.getValue()).intValue();
            C7012q c7012q = (C7012q) this.f28235y.getValue();
            c5155q.m8506Y(5004770);
            C6961I0 c6961i03 = this.f28224n;
            boolean m8524i = c5155q.m8524i(c6961i03);
            Object m8497O = c5155q.m8497O();
            C5112U c5112u3 = C5145l.f20694a;
            if (m8524i || m8497O == c5112u3) {
                C0367e c0367e2 = new C0367e(0, c6961i03, C6961I0.class, "searchInstead", "searchInstead()V", 0, 22);
                c5155q.m8525i0(c0367e2);
                m8497O = c0367e2;
            }
            c5155q.m8536q(false);
            InterfaceC5040a interfaceC5040a = (InterfaceC5040a) ((AbstractC5442i) m8497O);
            c5155q.m8506Y(5004770);
            boolean m8524i2 = c5155q.m8524i(c6961i03);
            Object m8497O2 = c5155q.m8497O();
            if (m8524i2 || m8497O2 == c5112u3) {
                m8497O2 = new C0367e(0, c6961i03, C6961I0.class, "acceptCorrection", "acceptCorrection()V", 0, 23);
                c5155q.m8525i0(m8497O2);
            }
            c5155q.m8536q(false);
            InterfaceC5040a interfaceC5040a2 = (InterfaceC5040a) ((AbstractC5442i) m8497O2);
            c5155q.m8506Y(-1633490746);
            boolean m8524i3 = c5155q.m8524i(c6961i03);
            InterfaceC5042c interfaceC5042c = this.f28225o;
            boolean m8520g = m8524i3 | c5155q.m8520g(interfaceC5042c);
            Object m8497O3 = c5155q.m8497O();
            if (m8520g || m8497O3 == c5112u3) {
                m8497O3 = new C7003l0(c6961i03, interfaceC5042c, 0);
                c5155q.m8525i0(m8497O3);
            }
            InterfaceC5042c interfaceC5042c2 = (InterfaceC5042c) m8497O3;
            c5155q.m8536q(false);
            boolean booleanValue = ((Boolean) this.f28236z.getValue()).booleanValue();
            c5155q.m8506Y(5004770);
            boolean m8524i4 = c5155q.m8524i(c6961i03);
            Object m8497O4 = c5155q.m8497O();
            if (m8524i4 || m8497O4 == c5112u3) {
                m8497O4 = new C0367e(0, c6961i03, C6961I0.class, "loadMore", "loadMore()V", 0, 24);
                c6961i0 = c6961i03;
                c5155q.m8525i0(m8497O4);
            } else {
                c6961i0 = c6961i03;
            }
            c5155q.m8536q(false);
            InterfaceC5040a interfaceC5040a3 = (InterfaceC5040a) ((AbstractC5442i) m8497O4);
            c5155q.m8506Y(-1633490746);
            C3679c c3679c = this.f28229s;
            boolean m8520g2 = c5155q.m8520g(c3679c);
            Object m8497O5 = c5155q.m8497O();
            InterfaceC5122Z interfaceC5122Z = this.f28218A;
            if (m8520g2 || m8497O5 == c5112u3) {
                m8497O5 = new C6971Q(c3679c, 2, interfaceC5122Z);
                c5155q.m8525i0(m8497O5);
            }
            InterfaceC5040a interfaceC5040a4 = (InterfaceC5040a) m8497O5;
            c5155q.m8536q(false);
            c5155q.m8506Y(-1224400529);
            boolean m8520g3 = ((intValue & 14) == 4) | c5155q.m8520g(c3679c) | c5155q.m8522h(this.f28230t);
            Object m8497O6 = c5155q.m8497O();
            if (m8520g3 || m8497O6 == c5112u3) {
                c5112u = c5112u3;
                z8 = false;
                C7005m0 c7005m0 = new C7005m0(c3679c, this.f28230t, interfaceC0262w, this.f28219B, interfaceC5122Z, this.f28220C);
                c5155q.m8525i0(c7005m0);
                m8497O6 = c7005m0;
            } else {
                c5112u = c5112u3;
                z8 = false;
            }
            InterfaceC5040a interfaceC5040a5 = (InterfaceC5040a) m8497O6;
            c5155q.m8536q(z8);
            c5155q.m8506Y(5004770);
            boolean m8524i5 = c5155q.m8524i(c6961i0);
            Object m8497O7 = c5155q.m8497O();
            if (m8524i5 || m8497O7 == c5112u) {
                c5112u2 = c5112u;
                C6961I0 c6961i04 = c6961i0;
                c0367e = new C0367e(0, c6961i04, C6961I0.class, "refresh", "refresh()V", 0, 25);
                c6961i02 = c6961i04;
                c5155q.m8525i0(c0367e);
            } else {
                c5112u2 = c5112u;
                c0367e = m8497O7;
                c6961i02 = c6961i0;
            }
            c5155q.m8536q(z8);
            InterfaceC5040a interfaceC5040a6 = (InterfaceC5040a) ((AbstractC5442i) c0367e);
            boolean booleanValue2 = ((Boolean) this.f28221D.getValue()).booleanValue();
            c5155q.m8506Y(5004770);
            boolean m8524i6 = c5155q.m8524i(c6961i02);
            Object m8497O8 = c5155q.m8497O();
            if (m8524i6 || m8497O8 == c5112u2) {
                C5271I c5271i = new C5271I(1, c6961i02, C6961I0.class, "setSort", "setSort(Ljava/lang/String;)V", 0, 27);
                c5155q.m8525i0(c5271i);
                m8497O8 = c5271i;
            }
            c5155q.m8536q(z8);
            InterfaceC5042c interfaceC5042c3 = (InterfaceC5042c) ((AbstractC5442i) m8497O8);
            c5155q.m8506Y(5004770);
            Object m8497O9 = c5155q.m8497O();
            if (m8497O9 == c5112u2) {
                m8497O9 = new C6946B(3, this.f28222E);
                c5155q.m8525i0(m8497O9);
            }
            c5155q.m8536q(z8);
            AbstractC7027x0.m12296g(list, discoverFilters, intValue2, c7012q, interfaceC5040a, interfaceC5040a2, interfaceC5042c2, this.f28226p, this.f28227q, this.f28228r, booleanValue, interfaceC5040a3, interfaceC5040a4, interfaceC5040a5, interfaceC5040a6, booleanValue2, interfaceC5042c3, c6961i02.f27922b, this.f28231u, this.f28232v, (InterfaceC5040a) m8497O9, c5155q, 0);
        }
        return C0900B.f3255a;
    }
}
