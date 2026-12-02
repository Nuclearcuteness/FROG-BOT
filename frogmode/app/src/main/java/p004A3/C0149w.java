package p004A3;

import androidx.compose.foundation.layout.AbstractC6075a;
import androidx.compose.foundation.layout.AbstractC6079e;
import androidx.compose.foundation.layout.C6077c;
import androidx.compose.p231ui.platform.AndroidCompositionLocals_androidKt;
import p008B.AbstractC0240l;
import p008B.AbstractC0261v0;
import p008B.C0253r0;
import p008B.C0265x0;
import p008B.C0269z0;
import p035E.AbstractC0653J;
import p035E.C0655L;
import p035E.C0656M;
import p035E.C0663U;
import p035E.C0696n0;
import p035E.InterfaceC0658O;
import p041E6.C0900B;
import p044F0.C1046w;
import p044F0.InterfaceC0997J;
import p044F0.InterfaceC0998K;
import p044F0.InterfaceC1030i0;
import p062H0.C1386i;
import p062H0.C1388j;
import p062H0.C1390k;
import p062H0.InterfaceC1392l;
import p070I0.C1660z;
import p129P.AbstractC3487a;
import p162T.AbstractC4233E;
import p162T.AbstractC4237E3;
import p162T.C4272L3;
import p186V6.InterfaceC5042c;
import p186V6.InterfaceC5044e;
import p186V6.InterfaceC5045f;
import p188W.AbstractC5157r;
import p188W.C5078C0;
import p188W.C5145l;
import p188W.C5155q;
import p188W.InterfaceC5142j0;
import p195W6.AbstractC5444k;
import p195W6.AbstractC5445l;
import p195W6.C5454u;
import p197X.C5581a;
import p197X.C5582b;
import p197X.C5586f;
import p213Y6.AbstractC5779a;
import p244c1.C6446a;
import p261e0.C6928a;
import p268f0.C7066h;
import p295i0.AbstractC7739r;
import p295i0.C7723b;
import p295i0.C7735n;
import p295i0.InterfaceC7738q;
import p349o.AbstractC10303E;
import p399u.C11187j;
import p432y.InterfaceC12023l0;
import p445z3.AbstractC12403y;
import p445z3.C12391m;

/* renamed from: A3.w */
/* loaded from: classes.dex */
public final class C0149w extends AbstractC5445l implements InterfaceC5044e {

    /* renamed from: n */
    public final /* synthetic */ int f549n;

    /* renamed from: o */
    public final /* synthetic */ Object f550o;

    /* renamed from: p */
    public final /* synthetic */ Object f551p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0149w(C1660z c1660z, C6928a c6928a, int i8) {
        super(2);
        this.f549n = 9;
        this.f550o = c1660z;
        this.f551p = c6928a;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        switch (this.f549n) {
            case 0:
                C5155q c5155q = (C5155q) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c5155q.m8487E()) {
                    c5155q.m8500S();
                } else {
                    AbstractC5779a.m9588f((C7066h) this.f550o, (C6928a) this.f551p, c5155q, 0);
                }
                return C0900B.f3255a;
            case 1:
                C5155q c5155q2 = (C5155q) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c5155q2.m8487E()) {
                    c5155q2.m8500S();
                } else {
                    C12391m c12391m = (C12391m) this.f550o;
                    AbstractC12403y abstractC12403y = c12391m.f52290n;
                    AbstractC5444k.m9026f(abstractC12403y, "null cannot be cast to non-null type androidx.navigation.compose.ComposeNavigator.Destination");
                    ((C0134h) abstractC12403y).f509v.mo358l((C11187j) this.f551p, c12391m, c5155q2, 0);
                }
                return C0900B.f3255a;
            case 2:
                C5155q c5155q3 = (C5155q) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c5155q3.m8487E()) {
                    c5155q3.m8500S();
                } else {
                    ((C6928a) this.f551p).mo360e((C6077c) this.f550o, c5155q3, 0);
                }
                return C0900B.f3255a;
            case 3:
                InterfaceC1030i0 interfaceC1030i0 = (InterfaceC1030i0) obj;
                long j8 = ((C6446a) obj2).f25979a;
                return ((InterfaceC0997J) this.f550o).mo469i(interfaceC1030i0, interfaceC1030i0.mo2131j0(C0900B.f3255a, new C6928a(new C0149w((C6928a) this.f551p, new C6077c(interfaceC1030i0, j8)), true, -1945019079)), j8);
            case 4:
                C5155q c5155q4 = (C5155q) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c5155q4.m8487E()) {
                    c5155q4.m8500S();
                } else {
                    C0656M c0656m = (C0656M) this.f550o;
                    InterfaceC0658O interfaceC0658O = (InterfaceC0658O) c0656m.f2331b.mo15a();
                    C0655L c0655l = (C0655L) this.f551p;
                    int i8 = c0655l.f2327c;
                    int mo990a = interfaceC0658O.mo990a();
                    Object obj3 = c0655l.f2325a;
                    if ((i8 >= mo990a || !interfaceC0658O.mo992c(i8).equals(obj3)) && (i8 = interfaceC0658O.mo991b(obj3)) != -1) {
                        c0655l.f2327c = i8;
                    }
                    int i9 = i8;
                    if (i9 != -1) {
                        c5155q4.m8506Y(-660479623);
                        AbstractC0653J.m1520g(interfaceC0658O, c0656m.f2330a, i9, c0655l.f2325a, c5155q4, 0);
                        c5155q4.m8536q(false);
                    } else {
                        c5155q4.m8506Y(-660272047);
                        c5155q4.m8536q(false);
                    }
                    boolean m8524i = c5155q4.m8524i(c0655l);
                    Object m8497O = c5155q4.m8497O();
                    if (m8524i || m8497O == C5145l.f20694a) {
                        m8497O = new C0109A(3, c0655l);
                        c5155q4.m8525i0(m8497O);
                    }
                    AbstractC5157r.m8576c(obj3, (InterfaceC5042c) m8497O, c5155q4);
                }
                return C0900B.f3255a;
            case 5:
                return (InterfaceC0998K) ((InterfaceC5044e) this.f551p).mo3i(new C0663U((C0656M) this.f550o, (InterfaceC1030i0) obj), new C6446a(((C6446a) obj2).f25979a));
            case 6:
                C5155q c5155q5 = (C5155q) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c5155q5.m8487E()) {
                    c5155q5.m8500S();
                } else {
                    C7066h m6321a0 = AbstractC3487a.m6321a0(c5155q5);
                    C0696n0 c0696n0 = (C0696n0) this.f550o;
                    c0696n0.f2453b.setValue(m6321a0);
                    ((C6928a) this.f551p).mo360e(c0696n0, c5155q5, 0);
                }
                return C0900B.f3255a;
            case 7:
                float floatValue = ((Number) obj).floatValue();
                ((Number) obj2).floatValue();
                C5454u c5454u = (C5454u) this.f550o;
                c5454u.f22110m += ((InterfaceC12023l0) this.f551p).mo19180a(floatValue - c5454u.f22110m);
                return C0900B.f3255a;
            case 8:
                C5155q c5155q6 = (C5155q) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c5155q6.m8487E()) {
                    c5155q6.m8500S();
                } else {
                    Boolean bool = (Boolean) ((C1046w) this.f550o).f3706f.getValue();
                    boolean booleanValue = bool.booleanValue();
                    c5155q6.m8511b0(bool);
                    boolean m8522h = c5155q6.m8522h(booleanValue);
                    c5155q6.m8506Y(-869707859);
                    if (booleanValue) {
                        ((InterfaceC5044e) this.f551p).mo3i(c5155q6, 0);
                    } else {
                        if (!(c5155q6.f20751k == 0)) {
                            AbstractC5157r.m8546A("No nodes can be emitted before calling dactivateToEndGroup");
                            throw null;
                        }
                        if (!c5155q6.f20739O) {
                            if (m8522h) {
                                C5078C0 c5078c0 = c5155q6.f20730F;
                                int i10 = c5078c0.f20525g;
                                int i11 = c5078c0.f20526h;
                                C5582b c5582b = c5155q6.f20736L;
                                c5582b.getClass();
                                c5582b.m9234d(false);
                                C5581a c5581a = c5582b.f22387b;
                                c5581a.getClass();
                                c5581a.f22385e.m9229p0(C5586f.f22402c);
                                AbstractC5157r.m8601u(c5155q6.f20758r, i10, i11);
                                c5155q6.f20730F.m8324m();
                            } else {
                                c5155q6.m8499R();
                            }
                        }
                    }
                    c5155q6.m8536q(false);
                    if (c5155q6.f20764x && c5155q6.f20730F.f20527i == c5155q6.f20765y) {
                        c5155q6.f20765y = -1;
                        c5155q6.f20764x = false;
                    }
                    c5155q6.m8536q(false);
                }
                return C0900B.f3255a;
            case 9:
                ((Number) obj2).intValue();
                AndroidCompositionLocals_androidKt.m10277a((C1660z) this.f550o, (C6928a) this.f551p, (C5155q) obj, AbstractC5157r.m8587h0(1));
                return C0900B.f3255a;
            case 10:
                C5155q c5155q7 = (C5155q) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c5155q7.m8487E()) {
                    c5155q7.m8500S();
                } else {
                    InterfaceC7738q m10196g = AbstractC6075a.m10196g(AbstractC6079e.m10210a(C7735n.f31624m, AbstractC4233E.f15902c, AbstractC4233E.f15903d), (C0253r0) this.f550o);
                    C0265x0 m589b = AbstractC0261v0.m589b(AbstractC0240l.f810e, C7723b.f31609w, c5155q7, 54);
                    int i12 = c5155q7.f20740P;
                    InterfaceC5142j0 m8533n = c5155q7.m8533n();
                    InterfaceC7738q m13360c = AbstractC7739r.m13360c(c5155q7, m10196g);
                    InterfaceC1392l.f4899d.getClass();
                    C1388j c1388j = C1390k.f4891b;
                    c5155q7.m8513c0();
                    if (c5155q7.f20739O) {
                        c5155q7.m8532m(c1388j);
                    } else {
                        c5155q7.m8531l0();
                    }
                    AbstractC5157r.m8579d0(C1390k.f4895f, c5155q7, m589b);
                    AbstractC5157r.m8579d0(C1390k.f4894e, c5155q7, m8533n);
                    C1386i c1386i = C1390k.f4896g;
                    if (c5155q7.f20739O || !AbstractC5444k.m9023c(c5155q7.m8497O(), Integer.valueOf(i12))) {
                        AbstractC10303E.m16437A(i12, c5155q7, i12, c1386i);
                    }
                    AbstractC5157r.m8579d0(C1390k.f4893d, c5155q7, m13360c);
                    ((InterfaceC5045f) this.f551p).mo360e(C0269z0.f889a, c5155q7, 6);
                    c5155q7.m8536q(true);
                }
                return C0900B.f3255a;
            default:
                C5155q c5155q8 = (C5155q) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c5155q8.m8487E()) {
                    c5155q8.m8500S();
                } else {
                    AbstractC4237E3.m7394a(((C4272L3) this.f550o).f16149j, (C6928a) this.f551p, c5155q8, 0);
                }
                return C0900B.f3255a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0149w(C6928a c6928a, C6077c c6077c) {
        super(2);
        this.f549n = 2;
        this.f551p = c6928a;
        this.f550o = c6077c;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0149w(Object obj, int i8, Object obj2) {
        super(2);
        this.f549n = i8;
        this.f550o = obj;
        this.f551p = obj2;
    }
}
