package p264e5;

import androidx.compose.animation.AbstractC6063a;
import androidx.compose.foundation.layout.AbstractC6079e;
import androidx.lifecycle.InterfaceC6230w;
import com.anilili.data.model.DiscoverOptions;
import java.util.ArrayList;
import java.util.List;
import p008B.AbstractC0240l;
import p008B.AbstractC0266y;
import p008B.C0181A;
import p041E6.C0900B;
import p050F6.C1157z;
import p062H0.C1386i;
import p062H0.C1388j;
import p062H0.C1390k;
import p062H0.InterfaceC1392l;
import p070I0.InterfaceC1599e1;
import p141Q4.C3679c;
import p141Q4.C3699w;
import p150R4.AbstractC3780G1;
import p159S4.C4137c0;
import p175U4.C4766B;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5042c;
import p186V6.InterfaceC5044e;
import p188W.AbstractC5157r;
import p188W.C5112U;
import p188W.C5136g0;
import p188W.C5145l;
import p188W.C5155q;
import p188W.InterfaceC5122Z;
import p188W.InterfaceC5142j0;
import p195W6.AbstractC5444k;
import p261e0.AbstractC6929b;
import p266e7.AbstractC7049p;
import p295i0.AbstractC7739r;
import p295i0.C7723b;
import p295i0.C7735n;
import p295i0.InterfaceC7738q;
import p300i5.C8201q0;
import p342n0.C10257p;
import p342n0.InterfaceC10248g;
import p349o.AbstractC10303E;
import p359p0.C10548x;

/* renamed from: e5.u0 */
/* loaded from: classes3.dex */
public final class C7021u0 implements InterfaceC5044e {

    /* renamed from: m */
    public final /* synthetic */ int f28306m = 1;

    /* renamed from: n */
    public final /* synthetic */ Object f28307n;

    /* renamed from: o */
    public final /* synthetic */ Object f28308o;

    /* renamed from: p */
    public final /* synthetic */ Object f28309p;

    /* renamed from: q */
    public final /* synthetic */ Object f28310q;

    /* renamed from: r */
    public final /* synthetic */ Object f28311r;

    /* renamed from: s */
    public final /* synthetic */ Object f28312s;

    /* renamed from: t */
    public final /* synthetic */ Object f28313t;

    /* renamed from: u */
    public final /* synthetic */ Object f28314u;

    /* renamed from: v */
    public final /* synthetic */ Object f28315v;

    /* renamed from: w */
    public final /* synthetic */ Object f28316w;

    public C7021u0(InterfaceC6230w interfaceC6230w, String str, String str2, InterfaceC5122Z interfaceC5122Z, InterfaceC5122Z interfaceC5122Z2, InterfaceC5122Z interfaceC5122Z3, InterfaceC5122Z interfaceC5122Z4, InterfaceC5122Z interfaceC5122Z5, C5136g0 c5136g0, InterfaceC5122Z interfaceC5122Z6) {
        this.f28307n = interfaceC6230w;
        this.f28308o = str;
        this.f28309p = str2;
        this.f28310q = interfaceC5122Z;
        this.f28311r = interfaceC5122Z2;
        this.f28312s = interfaceC5122Z3;
        this.f28313t = interfaceC5122Z4;
        this.f28314u = interfaceC5122Z5;
        this.f28315v = c5136g0;
        this.f28316w = interfaceC5122Z6;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        switch (this.f28306m) {
            case 0:
                C5155q c5155q = (C5155q) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c5155q.m8487E()) {
                    c5155q.m8500S();
                } else {
                    C6961I0 c6961i0 = (C6961I0) this.f28307n;
                    InterfaceC5122Z m8606z = AbstractC5157r.m8606z(c6961i0.f27926f, c5155q);
                    InterfaceC5122Z m8606z2 = AbstractC5157r.m8606z(c6961i0.f27929i, c5155q);
                    c5155q.m8506Y(1849434622);
                    Object m8497O = c5155q.m8497O();
                    C5112U c5112u = C5145l.f20694a;
                    if (m8497O == c5112u) {
                        m8497O = AbstractC5157r.m8564S(Boolean.FALSE, C5112U.f20651r);
                        c5155q.m8525i0(m8497O);
                    }
                    InterfaceC5122Z interfaceC5122Z = (InterfaceC5122Z) m8497O;
                    c5155q.m8536q(false);
                    List list = (List) m8606z.getValue();
                    String query = c6961i0.m12260k().getQuery();
                    boolean booleanValue = ((Boolean) interfaceC5122Z.getValue()).booleanValue();
                    C3679c c3679c = (C3679c) this.f28308o;
                    boolean m6847i = c3679c.m6847i();
                    c5155q.m8506Y(-1224400529);
                    boolean m8520g = c5155q.m8520g(list) | c5155q.m8520g(query) | c5155q.m8522h(booleanValue) | c5155q.m8522h(m6847i);
                    Object m8497O2 = c5155q.m8497O();
                    List list2 = C1157z.f3959m;
                    if (m8520g || m8497O2 == c5112u) {
                        if (c3679c.m6847i() || ((Boolean) interfaceC5122Z.getValue()).booleanValue()) {
                            String obj3 = AbstractC7049p.m12333E1(c6961i0.m12260k().getQuery()).toString();
                            List list3 = (List) m8606z.getValue();
                            ArrayList arrayList = new ArrayList();
                            for (Object obj4 : list3) {
                                String str = (String) obj4;
                                if (AbstractC7049p.m12340O0(str, obj3, true) && !str.equalsIgnoreCase(obj3)) {
                                    arrayList.add(obj4);
                                }
                            }
                            m8497O2 = arrayList;
                        } else {
                            m8497O2 = list2;
                        }
                        c5155q.m8525i0(m8497O2);
                    }
                    List list4 = (List) m8497O2;
                    c5155q.m8536q(false);
                    if (c3679c.m6847i() || ((Boolean) interfaceC5122Z.getValue()).booleanValue()) {
                        list2 = (List) m8606z2.getValue();
                    }
                    List list5 = list2;
                    c5155q.m8506Y(468307960);
                    boolean z8 = !c3679c.m6847i() && ((Boolean) AbstractC5157r.m8606z(c6961i0.f27927g, c5155q).getValue()).booleanValue();
                    c5155q.m8536q(false);
                    InterfaceC7738q m10214e = AbstractC6079e.m10214e(C7735n.f31624m, 1.0f);
                    C0181A m591a = AbstractC0266y.m591a(AbstractC0240l.f808c, C7723b.f31611y, c5155q, 0);
                    int i8 = c5155q.f20740P;
                    InterfaceC5142j0 m8533n = c5155q.m8533n();
                    InterfaceC7738q m13360c = AbstractC7739r.m13360c(c5155q, m10214e);
                    InterfaceC1392l.f4899d.getClass();
                    C1388j c1388j = C1390k.f4891b;
                    c5155q.m8513c0();
                    if (c5155q.f20739O) {
                        c5155q.m8532m(c1388j);
                    } else {
                        c5155q.m8531l0();
                    }
                    AbstractC5157r.m8579d0(C1390k.f4895f, c5155q, m591a);
                    AbstractC5157r.m8579d0(C1390k.f4894e, c5155q, m8533n);
                    C1386i c1386i = C1390k.f4896g;
                    if (c5155q.f20739O || !AbstractC5444k.m9023c(c5155q.m8497O(), Integer.valueOf(i8))) {
                        AbstractC10303E.m16437A(i8, c5155q, i8, c1386i);
                    }
                    AbstractC5157r.m8579d0(C1390k.f4893d, c5155q, m13360c);
                    String str2 = z8 ? null : "Find your next obsession";
                    long j8 = C10548x.f44720h;
                    InterfaceC1599e1 interfaceC1599e1 = (InterfaceC1599e1) this.f28309p;
                    InterfaceC10248g interfaceC10248g = (InterfaceC10248g) this.f28310q;
                    InterfaceC5040a interfaceC5040a = (InterfaceC5040a) this.f28311r;
                    C3679c c3679c2 = (C3679c) this.f28308o;
                    AbstractC3780G1.m6999O("Browse", null, str2, null, AbstractC6929b.m12224b(486122602, new C4137c0(interfaceC1599e1, interfaceC10248g, interfaceC5040a, c6961i0, c3679c2, z8), c5155q), new C10548x(j8), c5155q, 221190, 10);
                    AbstractC6063a.m10170c(!z8, null, null, null, null, AbstractC6929b.m12224b(-2126468953, new C4766B(c3679c2, list4, list5, c6961i0, interfaceC10248g, (InterfaceC5042c) this.f28313t, interfaceC1599e1, (DiscoverOptions) this.f28314u, (C3699w) this.f28315v, (C10257p) this.f28316w, (InterfaceC5040a) this.f28312s, interfaceC5122Z), c5155q), c5155q, 1572870);
                    c5155q.m8536q(true);
                }
                break;
            default:
                C5155q c5155q2 = (C5155q) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c5155q2.m8487E()) {
                    c5155q2.m8500S();
                } else {
                    String str3 = (String) ((C5136g0) this.f28315v).getValue();
                    c5155q2.m8506Y(-1224400529);
                    boolean m8520g2 = c5155q2.m8520g((String) this.f28308o) | c5155q2.m8520g((String) this.f28309p);
                    InterfaceC6230w interfaceC6230w = (InterfaceC6230w) this.f28307n;
                    boolean m8524i = m8520g2 | c5155q2.m8524i(interfaceC6230w) | c5155q2.m8520g((InterfaceC5122Z) this.f28310q);
                    InterfaceC5122Z interfaceC5122Z2 = (InterfaceC5122Z) this.f28311r;
                    boolean m8520g3 = m8524i | c5155q2.m8520g(interfaceC5122Z2);
                    InterfaceC5122Z interfaceC5122Z3 = (InterfaceC5122Z) this.f28312s;
                    boolean m8520g4 = m8520g3 | c5155q2.m8520g(interfaceC5122Z3);
                    InterfaceC5122Z interfaceC5122Z4 = (InterfaceC5122Z) this.f28313t;
                    boolean m8520g5 = m8520g4 | c5155q2.m8520g(interfaceC5122Z4);
                    InterfaceC5122Z interfaceC5122Z5 = (InterfaceC5122Z) this.f28314u;
                    boolean m8520g6 = m8520g5 | c5155q2.m8520g(interfaceC5122Z5);
                    Object m8497O3 = c5155q2.m8497O();
                    if (m8520g6 || m8497O3 == C5145l.f20694a) {
                        C8201q0 c8201q0 = new C8201q0((String) this.f28308o, (String) this.f28309p, (InterfaceC6230w) this.f28307n, (InterfaceC5122Z) this.f28310q, (InterfaceC5122Z) this.f28316w, interfaceC5122Z2, interfaceC5122Z3, interfaceC5122Z4, interfaceC5122Z5, null);
                        c5155q2.m8525i0(c8201q0);
                        m8497O3 = c8201q0;
                    }
                    c5155q2.m8536q(false);
                    AbstractC5157r.m8586h(str3, interfaceC6230w, (InterfaceC5044e) m8497O3, c5155q2);
                }
                break;
        }
        return C0900B.f3255a;
    }

    public C7021u0(C6961I0 c6961i0, C3679c c3679c, InterfaceC1599e1 interfaceC1599e1, InterfaceC10248g interfaceC10248g, InterfaceC5040a interfaceC5040a, InterfaceC5042c interfaceC5042c, DiscoverOptions discoverOptions, C3699w c3699w, C10257p c10257p, InterfaceC5040a interfaceC5040a2) {
        this.f28307n = c6961i0;
        this.f28308o = c3679c;
        this.f28309p = interfaceC1599e1;
        this.f28310q = interfaceC10248g;
        this.f28311r = interfaceC5040a;
        this.f28313t = interfaceC5042c;
        this.f28314u = discoverOptions;
        this.f28315v = c3699w;
        this.f28316w = c10257p;
        this.f28312s = interfaceC5040a2;
    }
}
