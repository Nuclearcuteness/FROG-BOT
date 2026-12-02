package p329l5;

import androidx.compose.foundation.layout.AbstractC6075a;
import p008B.AbstractC0240l;
import p008B.AbstractC0266y;
import p008B.C0181A;
import p017C.C0404d;
import p041E6.C0900B;
import p062H0.C1386i;
import p062H0.C1390k;
import p062H0.InterfaceC1392l;
import p162T.AbstractC4237E3;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5045f;
import p188W.AbstractC5157r;
import p188W.C5130d0;
import p188W.C5145l;
import p188W.C5155q;
import p188W.InterfaceC5142j0;
import p193W4.C5273I1;
import p195W6.AbstractC5444k;
import p295i0.AbstractC7739r;
import p295i0.C7723b;
import p295i0.C7735n;
import p295i0.InterfaceC7738q;
import p320k5.C9180U6;
import p349o.AbstractC10303E;

/* renamed from: l5.F4 */
/* loaded from: classes3.dex */
public final class C9638F4 implements InterfaceC5045f {

    /* renamed from: m */
    public final /* synthetic */ int f40658m;

    /* renamed from: n */
    public final /* synthetic */ C9180U6 f40659n;

    /* renamed from: o */
    public final /* synthetic */ C5130d0 f40660o;

    public /* synthetic */ C9638F4(C9180U6 c9180u6, C5130d0 c5130d0, int i8) {
        this.f40658m = i8;
        this.f40659n = c9180u6;
        this.f40660o = c5130d0;
    }

    @Override // p186V6.InterfaceC5045f
    /* renamed from: e */
    public final Object mo360e(Object obj, Object obj2, Object obj3) {
        switch (this.f40658m) {
            case 0:
                C5155q c5155q = (C5155q) obj2;
                int intValue = ((Number) obj3).intValue();
                AbstractC5444k.m9028h((C0404d) obj, "$this$item");
                if ((intValue & 17) == 16 && c5155q.m8487E()) {
                    c5155q.m8500S();
                } else {
                    InterfaceC7738q m10197h = AbstractC6075a.m10197h(C7735n.f31624m, 20);
                    C0181A m591a = AbstractC0266y.m591a(AbstractC0240l.m577h(10), C7723b.f31611y, c5155q, 6);
                    int i8 = c5155q.f20740P;
                    InterfaceC5142j0 m8533n = c5155q.m8533n();
                    InterfaceC7738q m13360c = AbstractC7739r.m13360c(c5155q, m10197h);
                    InterfaceC1392l.f4899d.getClass();
                    InterfaceC5040a interfaceC5040a = C1390k.f4891b;
                    c5155q.m8513c0();
                    if (c5155q.f20739O) {
                        c5155q.m8532m(interfaceC5040a);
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
                    AbstractC4237E3.m7395b("Couldn’t refresh the schedule.", null, this.f40659n.f38631l, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, AbstractC9820Z7.f41706e, c5155q, 6, 1572864, 65530);
                    c5155q.m8506Y(5004770);
                    C5130d0 c5130d0 = this.f40660o;
                    boolean m8520g = c5155q.m8520g(c5130d0);
                    Object m8497O = c5155q.m8497O();
                    if (m8520g || m8497O == C5145l.f20694a) {
                        m8497O = new C5273I1(c5130d0, 19);
                        c5155q.m8525i0(m8497O);
                    }
                    c5155q.m8536q(false);
                    AbstractC9778V1.m15941c("Retry", false, (InterfaceC5040a) m8497O, null, 0, c5155q, 54, 24);
                    c5155q.m8536q(true);
                }
                break;
            default:
                C5155q c5155q2 = (C5155q) obj2;
                int intValue2 = ((Number) obj3).intValue();
                AbstractC5444k.m9028h((C0404d) obj, "$this$item");
                if ((intValue2 & 17) == 16 && c5155q2.m8487E()) {
                    c5155q2.m8500S();
                } else {
                    InterfaceC7738q m10199j = AbstractC6075a.m10199j(C7735n.f31624m, 20, 0.0f, 2);
                    C0181A m591a2 = AbstractC0266y.m591a(AbstractC0240l.m577h(8), C7723b.f31611y, c5155q2, 6);
                    int i9 = c5155q2.f20740P;
                    InterfaceC5142j0 m8533n2 = c5155q2.m8533n();
                    InterfaceC7738q m13360c2 = AbstractC7739r.m13360c(c5155q2, m10199j);
                    InterfaceC1392l.f4899d.getClass();
                    InterfaceC5040a interfaceC5040a2 = C1390k.f4891b;
                    c5155q2.m8513c0();
                    if (c5155q2.f20739O) {
                        c5155q2.m8532m(interfaceC5040a2);
                    } else {
                        c5155q2.m8531l0();
                    }
                    AbstractC5157r.m8579d0(C1390k.f4895f, c5155q2, m591a2);
                    AbstractC5157r.m8579d0(C1390k.f4894e, c5155q2, m8533n2);
                    C1386i c1386i2 = C1390k.f4896g;
                    if (c5155q2.f20739O || !AbstractC5444k.m9023c(c5155q2.m8497O(), Integer.valueOf(i9))) {
                        AbstractC10303E.m16437A(i9, c5155q2, i9, c1386i2);
                    }
                    AbstractC5157r.m8579d0(C1390k.f4893d, c5155q2, m13360c2);
                    AbstractC4237E3.m7395b("Couldn’t load this person's credits.", null, this.f40659n.f38631l, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, AbstractC9820Z7.f41706e, c5155q2, 6, 1572864, 65530);
                    c5155q2.m8506Y(5004770);
                    C5130d0 c5130d02 = this.f40660o;
                    boolean m8520g2 = c5155q2.m8520g(c5130d02);
                    Object m8497O2 = c5155q2.m8497O();
                    if (m8520g2 || m8497O2 == C5145l.f20694a) {
                        m8497O2 = new C5273I1(c5130d02, 23);
                        c5155q2.m8525i0(m8497O2);
                    }
                    c5155q2.m8536q(false);
                    AbstractC9778V1.m15952n("Try again", null, (InterfaceC5040a) m8497O2, null, false, false, c5155q2, 24630, 40);
                    c5155q2.m8536q(true);
                }
                break;
        }
        return C0900B.f3255a;
    }
}
