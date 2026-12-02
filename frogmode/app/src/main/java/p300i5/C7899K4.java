package p300i5;

import com.anilili.data.model.StreamItem;
import java.util.List;
import p008B.AbstractC0203L;
import p041E6.C0900B;
import p141Q4.C3679c;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5042c;
import p186V6.InterfaceC5044e;
import p188W.AbstractC5157r;
import p188W.C5128c0;
import p188W.C5130d0;
import p188W.C5132e0;
import p188W.C5136g0;
import p188W.C5145l;
import p188W.C5155q;
import p188W.InterfaceC5122Z;
import p273f5.C7267i0;
import p277g0.AbstractC7342B;
import p342n0.C10257p;
import p396t3.C11122w;
import p419w3.C11729D;

/* renamed from: i5.K4 */
/* loaded from: classes3.dex */
public final class C7899K4 implements InterfaceC5044e {

    /* renamed from: A */
    public final /* synthetic */ Object f32672A;

    /* renamed from: B */
    public final /* synthetic */ AbstractC7342B f32673B;

    /* renamed from: m */
    public final /* synthetic */ int f32674m = 0;

    /* renamed from: n */
    public final /* synthetic */ C3679c f32675n;

    /* renamed from: o */
    public final /* synthetic */ boolean f32676o;

    /* renamed from: p */
    public final /* synthetic */ boolean f32677p;

    /* renamed from: q */
    public final /* synthetic */ InterfaceC5122Z f32678q;

    /* renamed from: r */
    public final /* synthetic */ C5136g0 f32679r;

    /* renamed from: s */
    public final /* synthetic */ C5136g0 f32680s;

    /* renamed from: t */
    public final /* synthetic */ C5136g0 f32681t;

    /* renamed from: u */
    public final /* synthetic */ C5136g0 f32682u;

    /* renamed from: v */
    public final /* synthetic */ Object f32683v;

    /* renamed from: w */
    public final /* synthetic */ InterfaceC5122Z f32684w;

    /* renamed from: x */
    public final /* synthetic */ InterfaceC5122Z f32685x;

    /* renamed from: y */
    public final /* synthetic */ AbstractC7342B f32686y;

    /* renamed from: z */
    public final /* synthetic */ AbstractC7342B f32687z;

    public C7899K4(C3679c c3679c, boolean z8, InterfaceC5122Z interfaceC5122Z, boolean z9, C5136g0 c5136g0, C5136g0 c5136g02, C5132e0 c5132e0, C5132e0 c5132e02, InterfaceC5122Z interfaceC5122Z2, InterfaceC5122Z interfaceC5122Z3, InterfaceC5122Z interfaceC5122Z4, C5136g0 c5136g03, C5130d0 c5130d0, C5128c0 c5128c0, C5136g0 c5136g04) {
        this.f32675n = c3679c;
        this.f32676o = z8;
        this.f32678q = interfaceC5122Z;
        this.f32677p = z9;
        this.f32679r = c5136g0;
        this.f32680s = c5136g02;
        this.f32686y = c5132e0;
        this.f32687z = c5132e02;
        this.f32683v = interfaceC5122Z2;
        this.f32684w = interfaceC5122Z3;
        this.f32685x = interfaceC5122Z4;
        this.f32681t = c5136g03;
        this.f32672A = c5130d0;
        this.f32673B = c5128c0;
        this.f32682u = c5136g04;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        InterfaceC5042c interfaceC5042c;
        boolean z8;
        boolean z9;
        InterfaceC5042c interfaceC5042c2;
        boolean z10;
        InterfaceC5042c interfaceC5042c3;
        C5136g0 c5136g0;
        C3679c c3679c;
        InterfaceC5122Z interfaceC5122Z;
        C5136g0 c5136g02;
        C0900B c0900b = C0900B.f3255a;
        AbstractC7342B abstractC7342B = this.f32687z;
        AbstractC7342B abstractC7342B2 = this.f32686y;
        InterfaceC5122Z interfaceC5122Z2 = this.f32684w;
        InterfaceC5122Z interfaceC5122Z3 = this.f32685x;
        Object obj3 = C5145l.f20694a;
        boolean z11 = this.f32676o;
        C5136g0 c5136g03 = this.f32681t;
        C5136g0 c5136g04 = this.f32680s;
        AbstractC7342B abstractC7342B3 = this.f32673B;
        Object obj4 = this.f32672A;
        Object obj5 = this.f32683v;
        switch (this.f32674m) {
            case 0:
                C5155q c5155q = (C5155q) obj;
                if ((((Number) obj2).intValue() & 3) != 2 || !c5155q.m8487E()) {
                    List list = AbstractC8276x5.f35673a;
                    C5136g0 c5136g05 = this.f32679r;
                    if (((C11122w) c5136g05.getValue()) != null && !this.f32675n.m6847i() && !((Boolean) c5136g04.getValue()).booleanValue()) {
                        long m8391f = ((C5132e0) abstractC7342B2).m8391f();
                        long m8391f2 = ((C5132e0) abstractC7342B).m8391f();
                        boolean booleanValue = ((Boolean) ((InterfaceC5122Z) obj5).getValue()).booleanValue();
                        boolean z12 = ((Boolean) interfaceC5122Z2.getValue()).booleanValue() && !z11;
                        InterfaceC5122Z interfaceC5122Z4 = this.f32678q;
                        float floatValue = ((Number) interfaceC5122Z4.getValue()).floatValue();
                        boolean booleanValue2 = ((Boolean) interfaceC5122Z3.getValue()).booleanValue();
                        c5155q.m8506Y(1599046224);
                        C5130d0 c5130d0 = (C5130d0) obj4;
                        if (z11) {
                            z8 = false;
                            interfaceC5042c = null;
                        } else {
                            c5155q.m8506Y(-1746271574);
                            Object m8497O = c5155q.m8497O();
                            if (m8497O == obj3) {
                                m8497O = new C7267i0(c5136g05, c5136g03, c5130d0, 10);
                                c5155q.m8525i0(m8497O);
                            }
                            interfaceC5042c = (InterfaceC5042c) m8497O;
                            z8 = false;
                            c5155q.m8536q(false);
                        }
                        c5155q.m8536q(z8);
                        c5155q.m8506Y(1599059113);
                        if (z11) {
                            z9 = false;
                            interfaceC5042c2 = null;
                        } else {
                            c5155q.m8506Y(-1633490746);
                            Object m8497O2 = c5155q.m8497O();
                            if (m8497O2 == obj3) {
                                m8497O2 = new C8111h0(c5136g05, c5130d0, 4);
                                c5155q.m8525i0(m8497O2);
                            }
                            z9 = false;
                            c5155q.m8536q(false);
                            interfaceC5042c2 = (InterfaceC5042c) m8497O2;
                        }
                        c5155q.m8536q(z9);
                        c5155q.m8506Y(1599065308);
                        if (z11) {
                            z10 = false;
                            interfaceC5042c3 = null;
                        } else {
                            c5155q.m8506Y(-1746271574);
                            boolean m8520g = c5155q.m8520g(interfaceC5122Z4);
                            Object m8497O3 = c5155q.m8497O();
                            if (m8520g || m8497O3 == obj3) {
                                m8497O3 = new C7267i0(c5136g05, (C5128c0) abstractC7342B3, interfaceC5122Z4, false, 11);
                                c5155q.m8525i0(m8497O3);
                            }
                            z10 = false;
                            c5155q.m8536q(false);
                            interfaceC5042c3 = (InterfaceC5042c) m8497O3;
                        }
                        Object m507h = AbstractC0203L.m507h(-1633490746, c5155q, z10);
                        if (m507h == obj3) {
                            m507h = new C8101g0(this.f32682u, c5130d0, 5);
                            c5155q.m8525i0(m507h);
                        }
                        c5155q.m8536q(z10);
                        AbstractC8134j3.m13765e(null, m8391f, m8391f2, (InterfaceC5040a) m507h, interfaceC5042c, interfaceC5042c2, interfaceC5042c3, floatValue, booleanValue2, booleanValue, z12, this.f32677p, c5155q, 3072, 1);
                        break;
                    }
                } else {
                    c5155q.m8500S();
                    break;
                }
                break;
            default:
                C5155q c5155q2 = (C5155q) obj;
                if ((((Number) obj2).intValue() & 3) != 2 || !c5155q2.m8487E()) {
                    String url = ((StreamItem) c5136g04.getValue()).getUrl();
                    C11729D c11729d = (C11729D) c5136g03.getValue();
                    C3679c c3679c2 = this.f32675n;
                    Boolean valueOf = Boolean.valueOf(c3679c2.m6847i());
                    Boolean valueOf2 = Boolean.valueOf(z11);
                    boolean z13 = this.f32677p;
                    Object[] objArr = {url, c11729d, valueOf, valueOf2, Boolean.valueOf(z13)};
                    c5155q2.m8506Y(-1224400529);
                    boolean m8520g2 = c5155q2.m8520g(c3679c2) | c5155q2.m8522h(z11) | c5155q2.m8522h(z13);
                    InterfaceC5122Z interfaceC5122Z5 = this.f32678q;
                    boolean m8520g3 = m8520g2 | c5155q2.m8520g(interfaceC5122Z5);
                    C5136g0 c5136g06 = this.f32679r;
                    boolean m8520g4 = m8520g3 | c5155q2.m8520g(c5136g06);
                    InterfaceC5042c interfaceC5042c4 = (InterfaceC5042c) obj5;
                    boolean m8524i = m8520g4 | c5155q2.m8524i(interfaceC5042c4);
                    Object m8497O4 = c5155q2.m8497O();
                    C5136g0 c5136g07 = (C5136g0) interfaceC5122Z3;
                    C5136g0 c5136g08 = (C5136g0) interfaceC5122Z2;
                    C5136g0 c5136g09 = this.f32682u;
                    C5136g0 c5136g010 = (C5136g0) abstractC7342B2;
                    if (m8524i || m8497O4 == obj3) {
                        c5136g0 = c5136g09;
                        m8497O4 = new C8206q5(null, c3679c2, (InterfaceC5042c) obj5, interfaceC5122Z5, this.f32681t, c5136g0, c5136g08, c5136g07, c5136g06, c5136g010, (C5136g0) abstractC7342B, (C10257p) obj4, this.f32676o, this.f32677p);
                        c3679c = c3679c2;
                        interfaceC5122Z = interfaceC5122Z5;
                        c5136g02 = c5136g06;
                        c5155q2.m8525i0(m8497O4);
                    } else {
                        c5136g0 = c5136g09;
                        c3679c = c3679c2;
                        interfaceC5122Z = interfaceC5122Z5;
                        c5136g02 = c5136g06;
                    }
                    c5155q2.m8536q(false);
                    AbstractC5157r.m8590j(objArr, (InterfaceC5044e) m8497O4, c5155q2);
                    Boolean bool = (Boolean) ((C5136g0) abstractC7342B3).getValue();
                    bool.booleanValue();
                    Boolean bool2 = (Boolean) c5136g010.getValue();
                    bool2.booleanValue();
                    Object[] objArr2 = {bool, bool2, (C11729D) c5136g03.getValue(), Boolean.valueOf(z11), Boolean.valueOf(z13)};
                    c5155q2.m8506Y(-1224400529);
                    boolean m8522h = c5155q2.m8522h(z13) | c5155q2.m8520g(c3679c) | c5155q2.m8522h(z11) | c5155q2.m8520g(interfaceC5122Z) | c5155q2.m8520g(c5136g02) | c5155q2.m8524i(interfaceC5042c4);
                    Object m8497O5 = c5155q2.m8497O();
                    if (m8522h || m8497O5 == obj3) {
                        m8497O5 = new C8216r5(null, c3679c, (InterfaceC5042c) obj5, interfaceC5122Z, (C5136g0) abstractC7342B3, this.f32681t, c5136g0, c5136g08, c5136g07, c5136g02, c5136g010, (C10257p) obj4, this.f32676o, this.f32677p);
                        c5155q2.m8525i0(m8497O5);
                    }
                    c5155q2.m8536q(false);
                    AbstractC5157r.m8590j(objArr2, (InterfaceC5044e) m8497O5, c5155q2);
                    break;
                } else {
                    c5155q2.m8500S();
                    break;
                }
                break;
        }
        return c0900b;
    }

    public C7899K4(C3679c c3679c, boolean z8, boolean z9, InterfaceC5122Z interfaceC5122Z, C5136g0 c5136g0, InterfaceC5042c interfaceC5042c, C5136g0 c5136g02, C5136g0 c5136g03, C5136g0 c5136g04, C5136g0 c5136g05, C5136g0 c5136g06, C5136g0 c5136g07, C5136g0 c5136g08, C10257p c10257p, C5136g0 c5136g09) {
        this.f32675n = c3679c;
        this.f32676o = z8;
        this.f32677p = z9;
        this.f32678q = interfaceC5122Z;
        this.f32679r = c5136g0;
        this.f32683v = interfaceC5042c;
        this.f32680s = c5136g02;
        this.f32681t = c5136g03;
        this.f32682u = c5136g04;
        this.f32684w = c5136g05;
        this.f32685x = c5136g06;
        this.f32686y = c5136g07;
        this.f32687z = c5136g08;
        this.f32672A = c10257p;
        this.f32673B = c5136g09;
    }
}
