package p329l5;

import java.util.Iterator;
import p008B.AbstractC0254s;
import p008B.C0183B;
import p017C.C0404d;
import p041E6.C0900B;
import p044F0.InterfaceC0997J;
import p050F6.AbstractC1148q;
import p062H0.C1386i;
import p062H0.C1388j;
import p062H0.C1390k;
import p062H0.InterfaceC1392l;
import p162T.AbstractC4389m;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5045f;
import p188W.AbstractC5157r;
import p188W.C5112U;
import p188W.C5128c0;
import p188W.C5145l;
import p188W.C5155q;
import p188W.InterfaceC5122Z;
import p188W.InterfaceC5142j0;
import p195W6.AbstractC5444k;
import p261e0.AbstractC6929b;
import p261e0.C6928a;
import p295i0.AbstractC7739r;
import p295i0.C7723b;
import p295i0.C7735n;
import p295i0.InterfaceC7738q;
import p300i5.C7829D4;
import p349o.AbstractC10303E;
import p396t3.C11122w;

/* renamed from: l5.p1 */
/* loaded from: classes3.dex */
public final class C9962p1 implements InterfaceC5045f {

    /* renamed from: m */
    public final /* synthetic */ int f42613m = 0;

    /* renamed from: n */
    public final /* synthetic */ C5128c0 f42614n;

    /* renamed from: o */
    public final /* synthetic */ InterfaceC5122Z f42615o;

    /* renamed from: p */
    public final /* synthetic */ InterfaceC5122Z f42616p;

    public C9962p1(InterfaceC5122Z interfaceC5122Z, C5128c0 c5128c0, InterfaceC5122Z interfaceC5122Z2) {
        this.f42615o = interfaceC5122Z;
        this.f42614n = c5128c0;
        this.f42616p = interfaceC5122Z2;
    }

    @Override // p186V6.InterfaceC5045f
    /* renamed from: e */
    public final Object mo360e(Object obj, Object obj2, Object obj3) {
        C0900B c0900b = C0900B.f3255a;
        final InterfaceC5122Z interfaceC5122Z = this.f42616p;
        final InterfaceC5122Z interfaceC5122Z2 = this.f42615o;
        C5112U c5112u = C5145l.f20694a;
        final C5128c0 c5128c0 = this.f42614n;
        switch (this.f42613m) {
            case 0:
                C5155q c5155q = (C5155q) obj2;
                int intValue = ((Number) obj3).intValue();
                AbstractC5444k.m9028h((C0183B) obj, "$this$DropdownMenu");
                if ((intValue & 17) != 16 || !c5155q.m8487E()) {
                    Iterator it = AbstractC1148q.m2345h0(Float.valueOf(0.75f), Float.valueOf(1.0f), Float.valueOf(1.25f), Float.valueOf(1.5f), Float.valueOf(1.75f), Float.valueOf(2.0f)).iterator();
                    while (it.hasNext()) {
                        final float floatValue = ((Number) it.next()).floatValue();
                        C6928a m12224b = AbstractC6929b.m12224b(-2146994300, new C9953o1(floatValue), c5155q);
                        c5155q.m8506Y(-1224400529);
                        boolean m8520g = c5155q.m8520g(interfaceC5122Z2) | c5155q.m8514d(floatValue);
                        Object m8497O = c5155q.m8497O();
                        if (m8520g || m8497O == c5112u) {
                            m8497O = new InterfaceC5040a() { // from class: l5.n1
                                @Override // p186V6.InterfaceC5040a
                                /* renamed from: a */
                                public final Object mo15a() {
                                    C11122w c11122w = (C11122w) interfaceC5122Z2.getValue();
                                    float f8 = floatValue;
                                    if (c11122w != null) {
                                        c11122w.mo5706e(f8);
                                    }
                                    c5128c0.m8387g(f8);
                                    interfaceC5122Z.setValue(Boolean.FALSE);
                                    return C0900B.f3255a;
                                }
                            };
                            c5155q.m8525i0(m8497O);
                        }
                        c5155q.m8536q(false);
                        C5155q c5155q2 = c5155q;
                        AbstractC4389m.m7495b(m12224b, (InterfaceC5040a) m8497O, null, null, null, false, null, null, c5155q2, 6, 508);
                        c5155q = c5155q2;
                    }
                    break;
                } else {
                    c5155q.m8500S();
                    break;
                }
                break;
            default:
                C5155q c5155q3 = (C5155q) obj2;
                int intValue2 = ((Number) obj3).intValue();
                AbstractC5444k.m9028h((C0404d) obj, "$this$item");
                if ((intValue2 & 17) != 16 || !c5155q3.m8487E()) {
                    C7735n c7735n = C7735n.f31624m;
                    InterfaceC0997J m587e = AbstractC0254s.m587e(C7723b.f31599m, false);
                    int i8 = c5155q3.f20740P;
                    InterfaceC5142j0 m8533n = c5155q3.m8533n();
                    InterfaceC7738q m13360c = AbstractC7739r.m13360c(c5155q3, c7735n);
                    InterfaceC1392l.f4899d.getClass();
                    C1388j c1388j = C1390k.f4891b;
                    c5155q3.m8513c0();
                    if (c5155q3.f20739O) {
                        c5155q3.m8532m(c1388j);
                    } else {
                        c5155q3.m8531l0();
                    }
                    AbstractC5157r.m8579d0(C1390k.f4895f, c5155q3, m587e);
                    AbstractC5157r.m8579d0(C1390k.f4894e, c5155q3, m8533n);
                    C1386i c1386i = C1390k.f4896g;
                    if (c5155q3.f20739O || !AbstractC5444k.m9023c(c5155q3.m8497O(), Integer.valueOf(i8))) {
                        AbstractC10303E.m16437A(i8, c5155q3, i8, c1386i);
                    }
                    AbstractC5157r.m8579d0(C1390k.f4893d, c5155q3, m13360c);
                    String str = c5128c0.m8386f() + "×";
                    c5155q3.m8506Y(5004770);
                    Object m8497O2 = c5155q3.m8497O();
                    if (m8497O2 == c5112u) {
                        m8497O2 = new C7829D4(29, interfaceC5122Z2);
                        c5155q3.m8525i0(m8497O2);
                    }
                    c5155q3.m8536q(false);
                    AbstractC9778V1.m15941c(str, false, (InterfaceC5040a) m8497O2, null, 0, c5155q3, 432, 24);
                    boolean booleanValue = ((Boolean) interfaceC5122Z2.getValue()).booleanValue();
                    c5155q3.m8506Y(5004770);
                    Object m8497O3 = c5155q3.m8497O();
                    if (m8497O3 == c5112u) {
                        m8497O3 = new C9935m1(0, interfaceC5122Z2);
                        c5155q3.m8525i0(m8497O3);
                    }
                    c5155q3.m8536q(false);
                    AbstractC4389m.m7494a(booleanValue, (InterfaceC5040a) m8497O3, null, 0L, null, null, null, 0L, 0.0f, 0.0f, AbstractC6929b.m12224b(1691339833, new C9962p1(interfaceC5122Z, c5128c0, interfaceC5122Z2), c5155q3), c5155q3, 48, 2044);
                    c5155q3.m8536q(true);
                    break;
                } else {
                    c5155q3.m8500S();
                    break;
                }
                break;
        }
        return c0900b;
    }

    public C9962p1(C5128c0 c5128c0, InterfaceC5122Z interfaceC5122Z, InterfaceC5122Z interfaceC5122Z2) {
        this.f42614n = c5128c0;
        this.f42615o = interfaceC5122Z;
        this.f42616p = interfaceC5122Z2;
    }
}
