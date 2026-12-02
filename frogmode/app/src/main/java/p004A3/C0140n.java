package p004A3;

import androidx.compose.foundation.AbstractC6073h;
import androidx.compose.foundation.layout.AbstractC6079e;
import androidx.compose.p231ui.layout.AbstractC6100a;
import androidx.compose.p231ui.layout.AbstractC6101b;
import androidx.compose.p231ui.semantics.AppendedSemanticsElement;
import com.frogmode.skeleton.R;
import java.util.ArrayList;
import java.util.Collection;
import p008B.AbstractC0203L;
import p008B.AbstractC0254s;
import p009B0.C0305v;
import p018C0.C0430d;
import p026D.C0505m;
import p026D.C0513u;
import p041E6.C0900B;
import p044F0.InterfaceC0997J;
import p058G5.AbstractC1302e;
import p062H0.C1386i;
import p062H0.C1388j;
import p062H0.C1390k;
import p062H0.InterfaceC1392l;
import p078J.C1811I0;
import p162T.AbstractC4367h2;
import p162T.AbstractC4369i;
import p162T.C4384l;
import p169T7.AbstractC4587d;
import p170U.C4593E;
import p170U.C4631r;
import p170U.C4632s;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5042c;
import p186V6.InterfaceC5044e;
import p188W.AbstractC5157r;
import p188W.C5145l;
import p188W.C5155q;
import p188W.InterfaceC5122Z;
import p188W.InterfaceC5142j0;
import p195W6.AbstractC5444k;
import p195W6.AbstractC5445l;
import p195W6.C5454u;
import p247c4.AbstractC6513v;
import p261e0.AbstractC6929b;
import p261e0.C6928a;
import p277g0.C7365r;
import p278g1.C7375b;
import p278g1.C7377d;
import p278g1.C7381h;
import p278g1.C7392s;
import p295i0.AbstractC7739r;
import p295i0.C7723b;
import p295i0.C7735n;
import p295i0.InterfaceC7738q;
import p300i5.AbstractC7972S3;
import p313j7.C8947e;
import p333m0.AbstractC10102f;
import p349o.AbstractC10303E;
import p350o0.C10333c;
import p359p0.InterfaceC10521b0;
import p424x.AbstractC11883n;
import p424x.C11870a;
import p424x.C11876g;
import p432y.AbstractC11975T;
import p432y.C12038s;
import p432y.InterfaceC12023l0;
import p445z3.C12391m;

/* renamed from: A3.n */
/* loaded from: classes3.dex */
public final class C0140n extends AbstractC5445l implements InterfaceC5044e {

    /* renamed from: n */
    public final /* synthetic */ int f523n;

    /* renamed from: o */
    public final /* synthetic */ Object f524o;

    /* renamed from: p */
    public final /* synthetic */ Object f525p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0140n(Object obj, int i8, Object obj2) {
        super(2);
        this.f523n = i8;
        this.f524o = obj;
        this.f525p = obj2;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        switch (this.f523n) {
            case 0:
                C5155q c5155q = (C5155q) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c5155q.m8487E()) {
                    c5155q.m8500S();
                } else {
                    ((C0147u) this.f524o).f548w.mo360e((C12391m) this.f525p, c5155q, 0);
                }
                break;
            case 1:
                ((Number) obj2).intValue();
                AbstractC4759u.m7892m((C7365r) this.f524o, (Collection) this.f525p, (C5155q) obj, AbstractC5157r.m8587h0(1));
                break;
            case 2:
                ((Number) obj2).intValue();
                int m8587h0 = AbstractC5157r.m8587h0(49);
                AbstractC7972S3.m13588c((InterfaceC7738q) this.f524o, (C6928a) this.f525p, (C5155q) obj, m8587h0);
                break;
            case 3:
                C5155q c5155q2 = (C5155q) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c5155q2.m8487E()) {
                    c5155q2.m8500S();
                } else {
                    String m2700H = AbstractC1302e.m2700H(R.string.m3c_dialog, c5155q2);
                    InterfaceC7738q m10224o = AbstractC6079e.m10224o((C7735n) this.f524o, AbstractC4369i.f16738a, AbstractC4369i.f16739b, 10);
                    boolean m8520g = c5155q2.m8520g(m2700H);
                    Object m8497O = c5155q2.m8497O();
                    if (m8520g || m8497O == C5145l.f20694a) {
                        m8497O = new C0505m(m2700H, 2);
                        c5155q2.m8525i0(m8497O);
                    }
                    InterfaceC7738q mo483j = m10224o.mo483j(new AppendedSemanticsElement((InterfaceC5042c) m8497O, false));
                    InterfaceC0997J m587e = AbstractC0254s.m587e(C7723b.f31599m, true);
                    int i8 = c5155q2.f20740P;
                    InterfaceC5142j0 m8533n = c5155q2.m8533n();
                    InterfaceC7738q m13360c = AbstractC7739r.m13360c(c5155q2, mo483j);
                    InterfaceC1392l.f4899d.getClass();
                    C1388j c1388j = C1390k.f4891b;
                    c5155q2.m8513c0();
                    if (c5155q2.f20739O) {
                        c5155q2.m8532m(c1388j);
                    } else {
                        c5155q2.m8531l0();
                    }
                    AbstractC5157r.m8579d0(C1390k.f4895f, c5155q2, m587e);
                    AbstractC5157r.m8579d0(C1390k.f4894e, c5155q2, m8533n);
                    C1386i c1386i = C1390k.f4896g;
                    if (c5155q2.f20739O || !AbstractC5444k.m9023c(c5155q2.m8497O(), Integer.valueOf(i8))) {
                        AbstractC10303E.m16437A(i8, c5155q2, i8, c1386i);
                    }
                    AbstractC5157r.m8579d0(C1390k.f4893d, c5155q2, m13360c);
                    ((C6928a) this.f525p).mo3i(c5155q2, 0);
                    c5155q2.m8536q(true);
                }
                break;
            case 4:
                C5155q c5155q3 = (C5155q) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c5155q3.m8487E()) {
                    c5155q3.m8500S();
                } else {
                    AbstractC0254s.m583a(AbstractC6073h.m10189a(AbstractC10102f.m16047N(AbstractC6100a.m10274c(C7735n.f31624m, "indicatorRipple"), (InterfaceC10521b0) this.f524o), (C4593E) this.f525p, AbstractC4367h2.m7481a(false, 0.0f, 0L, c5155q3, 0, 7)), c5155q3, 0);
                }
                break;
            case 5:
                C5155q c5155q4 = (C5155q) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c5155q4.m8487E()) {
                    c5155q4.m8500S();
                } else {
                    ((C6928a) this.f524o).mo360e((ArrayList) this.f525p, c5155q4, 0);
                }
                break;
            case 6:
                float floatValue = ((Number) obj).floatValue();
                float floatValue2 = ((Number) obj2).floatValue();
                C4632s c4632s = ((C4631r) this.f524o).f17948a;
                c4632s.f17958j.m8387g(floatValue);
                c4632s.f17959k.m8387g(floatValue2);
                ((C5454u) this.f525p).f22110m = floatValue;
                break;
            case 7:
                C5155q c5155q5 = (C5155q) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c5155q5.m8487E()) {
                    c5155q5.m8500S();
                } else {
                    AppendedSemanticsElement appendedSemanticsElement = new AppendedSemanticsElement(C7375b.f30244r, false);
                    C7392s c7392s = (C7392s) this.f524o;
                    boolean m8524i = c5155q5.m8524i(c7392s);
                    Object m8497O2 = c5155q5.m8497O();
                    if (m8524i || m8497O2 == C5145l.f20694a) {
                        m8497O2 = new C7381h(c7392s, 1);
                        c5155q5.m8525i0(m8497O2);
                    }
                    InterfaceC7738q m11426u = AbstractC6513v.m11426u(AbstractC6101b.m10276a(appendedSemanticsElement, (InterfaceC5042c) m8497O2), c7392s.getCanCalculatePosition() ? 1.0f : 0.0f);
                    C6928a m12224b = AbstractC6929b.m12224b(606497925, new C4384l(4, (InterfaceC5122Z) this.f525p), c5155q5);
                    C7377d c7377d = C7377d.f30253c;
                    int i9 = c5155q5.f20740P;
                    InterfaceC5142j0 m8533n2 = c5155q5.m8533n();
                    InterfaceC7738q m13360c2 = AbstractC7739r.m13360c(c5155q5, m11426u);
                    InterfaceC1392l.f4899d.getClass();
                    C1388j c1388j2 = C1390k.f4891b;
                    c5155q5.m8513c0();
                    if (c5155q5.f20739O) {
                        c5155q5.m8532m(c1388j2);
                    } else {
                        c5155q5.m8531l0();
                    }
                    AbstractC5157r.m8579d0(C1390k.f4895f, c5155q5, c7377d);
                    AbstractC5157r.m8579d0(C1390k.f4894e, c5155q5, m8533n2);
                    C1386i c1386i2 = C1390k.f4896g;
                    if (c5155q5.f20739O || !AbstractC5444k.m9023c(c5155q5.m8497O(), Integer.valueOf(i9))) {
                        AbstractC10303E.m16437A(i9, c5155q5, i9, c1386i2);
                    }
                    AbstractC5157r.m8579d0(C1390k.f4893d, c5155q5, m13360c2);
                    AbstractC0203L.m521v(6, c5155q5, m12224b, true);
                }
                break;
            case 8:
                ((Number) obj2).intValue();
                ((C11876g) this.f524o).m19060a((C11870a) this.f525p, (C5155q) obj, AbstractC5157r.m8587h0(1));
                break;
            case 9:
                ((Number) obj2).intValue();
                int m8587h02 = AbstractC5157r.m8587h0(385);
                AbstractC11883n.m19061a((C11870a) this.f524o, (C6928a) this.f525p, (C5155q) obj, m8587h02);
                break;
            case 10:
                C5155q c5155q6 = (C5155q) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c5155q6.m8487E()) {
                    c5155q6.m8500S();
                } else {
                    C0513u c0513u = (C0513u) this.f525p;
                    C11870a c11870a = (C11870a) this.f524o;
                    AbstractC11883n.m19061a(c11870a, AbstractC6929b.m12224b(1156688164, new C1811I0(c0513u, 3, c11870a), c5155q6), c5155q6, 384);
                }
                break;
            case 11:
                long j8 = ((C10333c) obj2).f44133a;
                AbstractC4587d.m7640b((C0430d) this.f524o, (C0305v) obj);
                C8947e c8947e = ((AbstractC11975T) this.f525p).f50596F;
                if (c8947e != null) {
                    c8947e.mo14943s(new C12038s(j8));
                }
                break;
            default:
                float floatValue3 = ((Number) obj).floatValue();
                ((Number) obj2).floatValue();
                C5454u c5454u = (C5454u) this.f524o;
                float f8 = c5454u.f22110m;
                c5454u.f22110m = ((InterfaceC12023l0) this.f525p).mo19180a(floatValue3 - f8) + f8;
                break;
        }
        return C0900B.f3255a;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0140n(Object obj, Object obj2, int i8, int i9) {
        super(2);
        this.f523n = i9;
        this.f524o = obj;
        this.f525p = obj2;
    }
}
