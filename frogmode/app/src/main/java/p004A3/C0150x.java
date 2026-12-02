package p004A3;

import androidx.compose.foundation.AbstractC6065a;
import androidx.compose.foundation.layout.AbstractC6075a;
import androidx.compose.foundation.layout.AbstractC6078d;
import androidx.compose.foundation.layout.AbstractC6079e;
import androidx.compose.foundation.layout.LayoutWeightElement;
import androidx.compose.p231ui.draw.AbstractC6092a;
import androidx.compose.p231ui.graphics.AbstractC6096a;
import androidx.compose.p231ui.layout.AbstractC6100a;
import p008B.AbstractC0200J0;
import p008B.AbstractC0240l;
import p008B.AbstractC0254s;
import p008B.AbstractC0266y;
import p008B.C0181A;
import p008B.C0183B;
import p008B.C0241l0;
import p008B.C0253r0;
import p008B.InterfaceC0226e;
import p026D.C0479B;
import p026D.C0513u;
import p026D.InterfaceC0497e;
import p041E6.C0900B;
import p044F0.InterfaceC0997J;
import p050F6.AbstractC1147p;
import p061H.C1341a;
import p062H0.C1386i;
import p062H0.C1388j;
import p062H0.C1390k;
import p062H0.InterfaceC1392l;
import p078J.AbstractC1852d0;
import p112N.C3117N;
import p121O0.AbstractC3225m;
import p162T.AbstractC4240F1;
import p162T.AbstractC4274M0;
import p162T.AbstractC4288P1;
import p162T.AbstractC4454z;
import p162T.C4431u1;
import p162T.C4441w1;
import p170U.C4600L;
import p174U3.AbstractC4759u;
import p179V.AbstractC4834o;
import p186V6.InterfaceC5042c;
import p186V6.InterfaceC5044e;
import p188W.AbstractC5157r;
import p188W.C5145l;
import p188W.C5155q;
import p188W.InterfaceC5113U0;
import p188W.InterfaceC5122Z;
import p188W.InterfaceC5142j0;
import p195W6.AbstractC5444k;
import p195W6.AbstractC5445l;
import p195W6.C5454u;
import p213Y6.AbstractC5779a;
import p244c1.C6446a;
import p244c1.EnumC6458m;
import p244c1.InterfaceC6447b;
import p261e0.C6928a;
import p268f0.C7066h;
import p295i0.AbstractC7739r;
import p295i0.C7723b;
import p295i0.C7735n;
import p295i0.InterfaceC7738q;
import p316k1.AbstractC8970b;
import p349o.AbstractC10303E;
import p359p0.InterfaceC10521b0;
import p415w.C11633D0;
import p432y.C11953H0;
import p432y.C11959K0;
import p445z3.C12391m;

/* renamed from: A3.x */
/* loaded from: classes3.dex */
public final class C0150x extends AbstractC5445l implements InterfaceC5044e {

    /* renamed from: n */
    public final /* synthetic */ int f552n;

    /* renamed from: o */
    public final /* synthetic */ Object f553o;

    /* renamed from: p */
    public final /* synthetic */ Object f554p;

    /* renamed from: q */
    public final /* synthetic */ Object f555q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0150x(C0241l0 c0241l0, C6928a c6928a, C6928a c6928a2) {
        super(2);
        this.f552n = 6;
        this.f553o = c0241l0;
        this.f555q = c6928a;
        this.f554p = c6928a2;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        C0183B c0183b = C0183B.f648a;
        C7735n c7735n = C7735n.f31624m;
        int i8 = 0;
        C0900B c0900b = C0900B.f3255a;
        Object obj3 = this.f555q;
        Object obj4 = this.f554p;
        Object obj5 = this.f553o;
        switch (this.f552n) {
            case 0:
                ((Number) obj2).intValue();
                AbstractC5779a.m9583a((C12391m) obj5, (C7066h) obj4, (C6928a) obj3, (C5155q) obj, AbstractC5157r.m8587h0(385));
                return c0900b;
            case 1:
                InterfaceC6447b interfaceC6447b = (InterfaceC6447b) obj;
                long j8 = ((C6446a) obj2).f25979a;
                if (C6446a.m11061h(j8) == Integer.MAX_VALUE) {
                    throw new IllegalArgumentException("LazyVerticalGrid's width should be bound by parent.");
                }
                EnumC6458m enumC6458m = EnumC6458m.f25999m;
                C0253r0 c0253r0 = (C0253r0) obj5;
                int m11061h = C6446a.m11061h(j8) - interfaceC6447b.mo611N(AbstractC6075a.m10194e(c0253r0, enumC6458m) + AbstractC6075a.m10195f(c0253r0, enumC6458m));
                InterfaceC0226e interfaceC0226e = (InterfaceC0226e) obj3;
                int[] m2331q1 = AbstractC1147p.m2331q1(((InterfaceC0497e) obj4).mo1267a(interfaceC6447b, m11061h, interfaceC6447b.mo611N(interfaceC0226e.mo534a())));
                int[] iArr = new int[m2331q1.length];
                interfaceC0226e.mo535b(interfaceC6447b, m11061h, m2331q1, enumC6458m, iArr);
                return new C0479B(m2331q1, iArr);
            case 2:
                ((Number) obj2).intValue();
                AbstractC1852d0.m3900c((InterfaceC7738q) obj5, (C3117N) obj4, (C6928a) obj3, (C5155q) obj, AbstractC5157r.m8587h0(385));
                return c0900b;
            case 3:
                ((Number) obj2).intValue();
                AbstractC4454z.m7521b((C6928a) obj3, (InterfaceC7738q) obj5, (C6928a) obj4, (C5155q) obj, AbstractC5157r.m8587h0(391));
                return c0900b;
            case 4:
                C5155q c5155q = (C5155q) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c5155q.m8487E()) {
                    c5155q.m8500S();
                } else {
                    InterfaceC7738q m15015T = AbstractC8970b.m15015T(AbstractC6078d.m10209e(AbstractC6075a.m10199j((InterfaceC7738q) obj5, 0.0f, AbstractC4274M0.f16167d, 1)), (C11633D0) obj4);
                    C0181A m591a = AbstractC0266y.m591a(AbstractC0240l.f808c, C7723b.f31611y, c5155q, 0);
                    int i9 = c5155q.f20740P;
                    InterfaceC5142j0 m8533n = c5155q.m8533n();
                    InterfaceC7738q m13360c = AbstractC7739r.m13360c(c5155q, m15015T);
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
                    if (c5155q.f20739O || !AbstractC5444k.m9023c(c5155q.m8497O(), Integer.valueOf(i9))) {
                        AbstractC10303E.m16437A(i9, c5155q, i9, c1386i);
                    }
                    AbstractC5157r.m8579d0(C1390k.f4893d, c5155q, m13360c);
                    ((C6928a) obj3).mo360e(c0183b, c5155q, 6);
                    c5155q.m8536q(true);
                }
                return c0900b;
            case 5:
                C5155q c5155q2 = (C5155q) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c5155q2.m8487E()) {
                    c5155q2.m8500S();
                } else {
                    if (1.0f <= 0.0d) {
                        throw new IllegalArgumentException(AbstractC10303E.m16469w("invalid weight ", 1.0f, "; must be greater than zero").toString());
                    }
                    InterfaceC7738q m10201l = AbstractC6075a.m10201l(new LayoutWeightElement(1.0f > Float.MAX_VALUE ? Float.MAX_VALUE : 1.0f, true), ((C6928a) obj3) != null ? AbstractC4274M0.f16166c : 0, 0.0f, ((C6928a) obj5) != null ? AbstractC4274M0.f16166c : 0, 0.0f, 10);
                    InterfaceC0997J m587e = AbstractC0254s.m587e(C7723b.f31599m, false);
                    int i10 = c5155q2.f20740P;
                    InterfaceC5142j0 m8533n2 = c5155q2.m8533n();
                    InterfaceC7738q m13360c2 = AbstractC7739r.m13360c(c5155q2, m10201l);
                    InterfaceC1392l.f4899d.getClass();
                    C1388j c1388j2 = C1390k.f4891b;
                    c5155q2.m8513c0();
                    if (c5155q2.f20739O) {
                        c5155q2.m8532m(c1388j2);
                    } else {
                        c5155q2.m8531l0();
                    }
                    AbstractC5157r.m8579d0(C1390k.f4895f, c5155q2, m587e);
                    AbstractC5157r.m8579d0(C1390k.f4894e, c5155q2, m8533n2);
                    C1386i c1386i2 = C1390k.f4896g;
                    if (c5155q2.f20739O || !AbstractC5444k.m9023c(c5155q2.m8497O(), Integer.valueOf(i10))) {
                        AbstractC10303E.m16437A(i10, c5155q2, i10, c1386i2);
                    }
                    AbstractC5157r.m8579d0(C1390k.f4893d, c5155q2, m13360c2);
                    ((C6928a) obj4).mo3i(c5155q2, 0);
                    c5155q2.m8536q(true);
                }
                return c0900b;
            case 6:
                C5155q c5155q3 = (C5155q) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c5155q3.m8487E()) {
                    c5155q3.m8500S();
                } else {
                    InterfaceC7738q m10227r = AbstractC6079e.m10227r(AbstractC0200J0.m493a(AbstractC6079e.m10212c(c7735n, 1.0f), (C0241l0) obj5), AbstractC4834o.f19327c, 0.0f, 2);
                    float f8 = AbstractC4240F1.f15934a;
                    InterfaceC7738q m5612a = AbstractC3225m.m5612a(AbstractC6075a.m10199j(m10227r, 0.0f, f8, 1), false, C1341a.f4625n);
                    C0181A m591a2 = AbstractC0266y.m591a(AbstractC0240l.m577h(f8), C7723b.f31612z, c5155q3, 54);
                    int i11 = c5155q3.f20740P;
                    InterfaceC5142j0 m8533n3 = c5155q3.m8533n();
                    InterfaceC7738q m13360c3 = AbstractC7739r.m13360c(c5155q3, m5612a);
                    InterfaceC1392l.f4899d.getClass();
                    C1388j c1388j3 = C1390k.f4891b;
                    c5155q3.m8513c0();
                    if (c5155q3.f20739O) {
                        c5155q3.m8532m(c1388j3);
                    } else {
                        c5155q3.m8531l0();
                    }
                    AbstractC5157r.m8579d0(C1390k.f4895f, c5155q3, m591a2);
                    AbstractC5157r.m8579d0(C1390k.f4894e, c5155q3, m8533n3);
                    C1386i c1386i3 = C1390k.f4896g;
                    if (c5155q3.f20739O || !AbstractC5444k.m9023c(c5155q3.m8497O(), Integer.valueOf(i11))) {
                        AbstractC10303E.m16437A(i11, c5155q3, i11, c1386i3);
                    }
                    AbstractC5157r.m8579d0(C1390k.f4893d, c5155q3, m13360c3);
                    c5155q3.m8506Y(722845512);
                    C6928a c6928a = (C6928a) obj3;
                    if (c6928a != null) {
                        c6928a.mo360e(c0183b, c5155q3, 6);
                        AbstractC4759u.m7893n(c5155q3, AbstractC6079e.m10216g(c7735n, AbstractC4240F1.f15935b));
                    }
                    c5155q3.m8536q(false);
                    ((C6928a) obj4).mo360e(c0183b, c5155q3, 6);
                    c5155q3.m8536q(true);
                }
                return c0900b;
            case 7:
                C5155q c5155q4 = (C5155q) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c5155q4.m8487E()) {
                    c5155q4.m8500S();
                } else {
                    InterfaceC7738q m10274c = AbstractC6100a.m10274c(c7735n, "indicator");
                    InterfaceC5113U0 interfaceC5113U0 = (InterfaceC5113U0) obj5;
                    boolean m8520g = c5155q4.m8520g(interfaceC5113U0);
                    Object m8497O = c5155q4.m8497O();
                    if (m8520g || m8497O == C5145l.f20694a) {
                        m8497O = new C4441w1(interfaceC5113U0, i8);
                        c5155q4.m8525i0(m8497O);
                    }
                    AbstractC0254s.m583a(AbstractC6065a.m10176b(AbstractC6096a.m10266a(m10274c, (InterfaceC5042c) m8497O), ((C4431u1) obj4).f17100c, (InterfaceC10521b0) obj3), c5155q4, 0);
                }
                return c0900b;
            case 8:
                C5155q c5155q5 = (C5155q) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c5155q5.m8487E()) {
                    c5155q5.m8500S();
                } else {
                    InterfaceC7738q m10274c2 = AbstractC6100a.m10274c(c7735n, "Container");
                    C4600L c4600l = new C4600L((InterfaceC5122Z) obj5, InterfaceC5122Z.class, "value", "getValue()Ljava/lang/Object;", 0);
                    float f9 = AbstractC4288P1.f16249a;
                    InterfaceC7738q m10254c = AbstractC6092a.m10254c(m10274c2, new C0513u(c4600l, 24, (C0253r0) obj4));
                    InterfaceC0997J m587e2 = AbstractC0254s.m587e(C7723b.f31599m, true);
                    int i12 = c5155q5.f20740P;
                    InterfaceC5142j0 m8533n4 = c5155q5.m8533n();
                    InterfaceC7738q m13360c4 = AbstractC7739r.m13360c(c5155q5, m10254c);
                    InterfaceC1392l.f4899d.getClass();
                    C1388j c1388j4 = C1390k.f4891b;
                    c5155q5.m8513c0();
                    if (c5155q5.f20739O) {
                        c5155q5.m8532m(c1388j4);
                    } else {
                        c5155q5.m8531l0();
                    }
                    AbstractC5157r.m8579d0(C1390k.f4895f, c5155q5, m587e2);
                    AbstractC5157r.m8579d0(C1390k.f4894e, c5155q5, m8533n4);
                    C1386i c1386i4 = C1390k.f4896g;
                    if (c5155q5.f20739O || !AbstractC5444k.m9023c(c5155q5.m8497O(), Integer.valueOf(i12))) {
                        AbstractC10303E.m16437A(i12, c5155q5, i12, c1386i4);
                    }
                    AbstractC5157r.m8579d0(C1390k.f4893d, c5155q5, m13360c4);
                    ((C6928a) obj3).mo3i(c5155q5, 0);
                    c5155q5.m8536q(true);
                }
                return c0900b;
            default:
                float floatValue = ((Number) obj).floatValue();
                ((Number) obj2).floatValue();
                C5454u c5454u = (C5454u) obj5;
                C11959K0 c11959k0 = (C11959K0) obj4;
                long m19196g = c11959k0.m19196g(c11959k0.m19192c(floatValue - c5454u.f22110m));
                C11959K0 c11959k02 = ((C11953H0) obj3).f50500a;
                c5454u.f22110m += c11959k0.m19192c(c11959k0.m19195f(C11959K0.m19190a(c11959k02, c11959k02.f50533h, m19196g, 1)));
                return c0900b;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0150x(C6928a c6928a, C6928a c6928a2, C6928a c6928a3) {
        super(2);
        this.f552n = 5;
        this.f555q = c6928a;
        this.f553o = c6928a2;
        this.f554p = c6928a3;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0150x(C6928a c6928a, InterfaceC7738q interfaceC7738q, C6928a c6928a2, int i8) {
        super(2);
        this.f552n = 3;
        this.f555q = c6928a;
        this.f553o = interfaceC7738q;
        this.f554p = c6928a2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0150x(Object obj, Object obj2, C6928a c6928a, int i8, int i9) {
        super(2);
        this.f552n = i9;
        this.f553o = obj;
        this.f554p = obj2;
        this.f555q = c6928a;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0150x(Object obj, Object obj2, Object obj3, int i8) {
        super(2);
        this.f552n = i8;
        this.f553o = obj;
        this.f554p = obj2;
        this.f555q = obj3;
    }
}
