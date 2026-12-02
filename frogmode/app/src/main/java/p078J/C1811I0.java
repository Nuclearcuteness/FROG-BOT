package p078J;

import androidx.compose.p231ui.input.pointer.SuspendPointerInputElement;
import p000A.C0013n;
import p000A.InterfaceC0012m;
import p009B0.C0305v;
import p017C.C0399L;
import p018C0.C0430d;
import p026D.C0513u;
import p041E6.C0900B;
import p112N.AbstractC3109F;
import p112N.C3108E;
import p129P.AbstractC3488b;
import p169T7.AbstractC4587d;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5042c;
import p186V6.InterfaceC5044e;
import p186V6.InterfaceC5045f;
import p188W.AbstractC5147m;
import p188W.AbstractC5157r;
import p188W.C5112U;
import p188W.C5145l;
import p188W.C5155q;
import p188W.C5171y;
import p188W.InterfaceC5113U0;
import p188W.InterfaceC5122Z;
import p195W6.AbstractC5445l;
import p293h7.AbstractC7635F;
import p295i0.InterfaceC7738q;
import p313j7.C8947e;
import p340m7.C10207e;
import p350o0.C10333c;
import p407v.C11363c;
import p407v.C11383m;
import p415w.C11663d0;
import p415w.InterfaceC11657a0;
import p415w.InterfaceC11659b0;
import p424x.C11870a;
import p424x.C11876g;
import p432y.AbstractC11975T;
import p432y.C11973S;
import p432y.C12040t;

/* renamed from: J.I0 */
/* loaded from: classes3.dex */
public final class C1811I0 extends AbstractC5445l implements InterfaceC5045f {

    /* renamed from: n */
    public final /* synthetic */ int f6489n;

    /* renamed from: o */
    public final /* synthetic */ Object f6490o;

    /* renamed from: p */
    public final /* synthetic */ Object f6491p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1811I0(InterfaceC5040a interfaceC5040a, InterfaceC5042c interfaceC5042c) {
        super(3);
        this.f6489n = 1;
        this.f6491p = interfaceC5040a;
        this.f6490o = interfaceC5042c;
    }

    /* JADX WARN: Type inference failed for: r2v7, types: [V6.c, W6.l] */
    @Override // p186V6.InterfaceC5045f
    /* renamed from: e */
    public final Object mo360e(Object obj, Object obj2, Object obj3) {
        switch (this.f6489n) {
            case 0:
                C5155q c5155q = (C5155q) obj2;
                ((Number) obj3).intValue();
                c5155q.m8506Y(-102778667);
                Object m8497O = c5155q.m8497O();
                Object obj4 = C5145l.f20694a;
                if (m8497O == obj4) {
                    m8497O = AbstractC5147m.m8440k(AbstractC5157r.m8548C(c5155q), c5155q);
                }
                C10207e c10207e = ((C5171y) m8497O).f20858m;
                Object m8497O2 = c5155q.m8497O();
                if (m8497O2 == obj4) {
                    m8497O2 = AbstractC5157r.m8564S(null, C5112U.f20651r);
                    c5155q.m8525i0(m8497O2);
                }
                InterfaceC5122Z interfaceC5122Z = (InterfaceC5122Z) m8497O2;
                InterfaceC5122Z m8571Z = AbstractC5157r.m8571Z((InterfaceC5042c) this.f6490o, c5155q);
                Object obj5 = (C0013n) this.f6491p;
                boolean m8520g = c5155q.m8520g(obj5);
                Object m8497O3 = c5155q.m8497O();
                if (m8520g || m8497O3 == obj4) {
                    m8497O3 = new C0513u(interfaceC5122Z, 8, obj5);
                    c5155q.m8525i0(m8497O3);
                }
                AbstractC5157r.m8576c(obj5, (InterfaceC5042c) m8497O3, c5155q);
                boolean m8520g2 = c5155q.m8520g(obj5) | c5155q.m8524i(c10207e) | c5155q.m8520g(m8571Z);
                Object m8497O4 = c5155q.m8497O();
                if (m8520g2 || m8497O4 == obj4) {
                    m8497O4 = new C1809H0(c10207e, interfaceC5122Z, (C0013n) this.f6491p, m8571Z, null);
                    c5155q.m8525i0(m8497O4);
                }
                SuspendPointerInputElement suspendPointerInputElement = new SuspendPointerInputElement((C0013n) this.f6491p, null, null, (InterfaceC5044e) m8497O4, 6);
                c5155q.m8536q(false);
                break;
            case 1:
                C5155q c5155q2 = (C5155q) obj2;
                ((Number) obj3).intValue();
                c5155q2.m8506Y(759876635);
                Object m8497O5 = c5155q2.m8497O();
                C5112U c5112u = C5145l.f20694a;
                if (m8497O5 == c5112u) {
                    m8497O5 = AbstractC5157r.m8552G((InterfaceC5040a) this.f6491p);
                    c5155q2.m8525i0(m8497O5);
                }
                InterfaceC5113U0 interfaceC5113U0 = (InterfaceC5113U0) m8497O5;
                Object m8497O6 = c5155q2.m8497O();
                if (m8497O6 == c5112u) {
                    m8497O6 = new C11363c(new C10333c(((C10333c) interfaceC5113U0.getValue()).f44133a), AbstractC3109F.f11135b, new C10333c(AbstractC3109F.f11136c), 8);
                    c5155q2.m8525i0(m8497O6);
                }
                C11363c c11363c = (C11363c) m8497O6;
                C0900B c0900b = C0900B.f3255a;
                boolean m8524i = c5155q2.m8524i(c11363c);
                Object m8497O7 = c5155q2.m8497O();
                if (m8524i || m8497O7 == c5112u) {
                    m8497O7 = new C3108E(interfaceC5113U0, c11363c, null);
                    c5155q2.m8525i0(m8497O7);
                }
                AbstractC5157r.m8584g((InterfaceC5044e) m8497O7, c5155q2, c0900b);
                C11383m c11383m = c11363c.f48220c;
                boolean m8520g3 = c5155q2.m8520g(c11383m);
                Object m8497O8 = c5155q2.m8497O();
                if (m8520g3 || m8497O8 == c5112u) {
                    m8497O8 = new C0399L(11, c11383m);
                    c5155q2.m8525i0(m8497O8);
                }
                InterfaceC7738q interfaceC7738q = (InterfaceC7738q) ((InterfaceC5042c) this.f6490o).mo350c((InterfaceC5040a) m8497O8);
                c5155q2.m8536q(false);
                break;
            case 2:
                C5155q c5155q3 = (C5155q) obj2;
                ((Number) obj3).intValue();
                c5155q3.m8506Y(-353972293);
                InterfaceC11659b0 mo7196a = ((InterfaceC11657a0) this.f6490o).mo7196a((InterfaceC0012m) this.f6491p, c5155q3);
                boolean m8520g4 = c5155q3.m8520g(mo7196a);
                Object m8497O9 = c5155q3.m8497O();
                if (m8520g4 || m8497O9 == C5145l.f20694a) {
                    m8497O9 = new C11663d0(mo7196a);
                    c5155q3.m8525i0(m8497O9);
                }
                C11663d0 c11663d0 = (C11663d0) m8497O9;
                c5155q3.m8536q(false);
                break;
            case 3:
                C5155q c5155q4 = (C5155q) obj2;
                if ((((Number) obj3).intValue() & 17) == 16 && c5155q4.m8487E()) {
                    c5155q4.m8500S();
                } else {
                    Object m8497O10 = c5155q4.m8497O();
                    if (m8497O10 == C5145l.f20694a) {
                        m8497O10 = new C11876g();
                        c5155q4.m8525i0(m8497O10);
                    }
                    C11876g c11876g = (C11876g) m8497O10;
                    c11876g.f50201a.clear();
                    ((C0513u) this.f6490o).mo350c(c11876g);
                    c11876g.m19060a((C11870a) this.f6491p, c5155q4, 0);
                }
                break;
            default:
                C0305v c0305v = (C0305v) obj;
                C0305v c0305v2 = (C0305v) obj2;
                long j8 = ((C10333c) obj3).f44133a;
                AbstractC11975T abstractC11975T = (AbstractC11975T) this.f6490o;
                if (((Boolean) abstractC11975T.f50593C.mo350c(c0305v)).booleanValue()) {
                    if (!abstractC11975T.f50598H) {
                        if (abstractC11975T.f50596F == null) {
                            abstractC11975T.f50596F = AbstractC3488b.m6384a(Integer.MAX_VALUE, 6, null);
                        }
                        abstractC11975T.f50598H = true;
                        AbstractC7635F.m13243x(abstractC11975T.m13357m0(), null, null, new C11973S(abstractC11975T, null), 3);
                    }
                    AbstractC4587d.m7640b((C0430d) this.f6491p, c0305v);
                    long m16536i = C10333c.m16536i(c0305v2.f975c, j8);
                    C8947e c8947e = abstractC11975T.f50596F;
                    if (c8947e != null) {
                        c8947e.mo14943s(new C12040t(m16536i));
                    }
                }
                break;
        }
        return C0900B.f3255a;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C1811I0(Object obj, int i8, Object obj2) {
        super(3);
        this.f6489n = i8;
        this.f6490o = obj;
        this.f6491p = obj2;
    }
}
