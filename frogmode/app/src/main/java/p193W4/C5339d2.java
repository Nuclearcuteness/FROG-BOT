package p193W4;

import androidx.compose.foundation.layout.AbstractC6075a;
import androidx.compose.foundation.layout.AbstractC6079e;
import java.util.ArrayList;
import java.util.List;
import p008B.AbstractC0240l;
import p008B.AbstractC0261v0;
import p008B.C0265x0;
import p008B.C0269z0;
import p017C.C0404d;
import p041E6.C0900B;
import p062H0.C1386i;
import p062H0.C1388j;
import p062H0.C1390k;
import p062H0.InterfaceC1392l;
import p150R4.C3934p1;
import p159S4.C4155i0;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5046g;
import p188W.AbstractC5147m;
import p188W.AbstractC5157r;
import p188W.C5130d0;
import p188W.C5145l;
import p188W.C5155q;
import p188W.InterfaceC5122Z;
import p188W.InterfaceC5142j0;
import p195W6.AbstractC5444k;
import p195W6.AbstractC5445l;
import p273f5.AbstractC7277l1;
import p273f5.C7301t1;
import p295i0.AbstractC7739r;
import p295i0.C7723b;
import p295i0.C7735n;
import p295i0.InterfaceC7738q;
import p329l5.AbstractC9778V1;
import p329l5.C9776V;
import p349o.AbstractC10303E;

/* renamed from: W4.d2 */
/* loaded from: classes3.dex */
public final class C5339d2 extends AbstractC5445l implements InterfaceC5046g {

    /* renamed from: n */
    public final /* synthetic */ int f21637n;

    /* renamed from: o */
    public final /* synthetic */ int f21638o;

    /* renamed from: p */
    public final /* synthetic */ List f21639p;

    /* renamed from: q */
    public final /* synthetic */ InterfaceC5122Z f21640q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C5339d2(List list, int i8, InterfaceC5122Z interfaceC5122Z, int i9) {
        super(4);
        this.f21637n = i9;
        this.f21639p = list;
        this.f21638o = i8;
        this.f21640q = interfaceC5122Z;
    }

    @Override // p186V6.InterfaceC5046g
    /* renamed from: l */
    public final Object mo358l(Object obj, Object obj2, Object obj3, Object obj4) {
        switch (this.f21637n) {
            case 0:
                C0404d c0404d = (C0404d) obj;
                int intValue = ((Number) obj2).intValue();
                C5155q c5155q = (C5155q) obj3;
                int intValue2 = ((Number) obj4).intValue();
                int i8 = (intValue2 & 6) == 0 ? (c5155q.m8520g(c0404d) ? 4 : 2) | intValue2 : intValue2;
                if ((intValue2 & 48) == 0) {
                    i8 |= c5155q.m8516e(intValue) ? 32 : 16;
                }
                if ((i8 & 147) == 146 && c5155q.m8487E()) {
                    c5155q.m8500S();
                } else {
                    List<C7301t1> list = (List) ((ArrayList) this.f21639p).get(intValue);
                    c5155q.m8506Y(1331559188);
                    C7735n c7735n = C7735n.f31624m;
                    InterfaceC7738q m10199j = AbstractC6075a.m10199j(AbstractC6079e.m10214e(c7735n, 1.0f), 0.0f, 5, 1);
                    C0265x0 m589b = AbstractC0261v0.m589b(AbstractC0240l.m577h(10), C7723b.f31608v, c5155q, 6);
                    int i9 = c5155q.f20740P;
                    InterfaceC5142j0 m8533n = c5155q.m8533n();
                    InterfaceC7738q m13360c = AbstractC7739r.m13360c(c5155q, m10199j);
                    InterfaceC1392l.f4899d.getClass();
                    C1388j c1388j = C1390k.f4891b;
                    c5155q.m8513c0();
                    if (c5155q.f20739O) {
                        c5155q.m8532m(c1388j);
                    } else {
                        c5155q.m8531l0();
                    }
                    AbstractC5157r.m8579d0(C1390k.f4895f, c5155q, m589b);
                    AbstractC5157r.m8579d0(C1390k.f4894e, c5155q, m8533n);
                    C1386i c1386i = C1390k.f4896g;
                    if (c5155q.f20739O || !AbstractC5444k.m9023c(c5155q.m8497O(), Integer.valueOf(i9))) {
                        AbstractC10303E.m16437A(i9, c5155q, i9, c1386i);
                    }
                    AbstractC5157r.m8579d0(C1390k.f4893d, c5155q, m13360c);
                    C0269z0 c0269z0 = C0269z0.f889a;
                    c5155q.m8506Y(-475419831);
                    for (C7301t1 c7301t1 : list) {
                        c5155q.m8506Y(-1633490746);
                        boolean m8520g = c5155q.m8520g(c7301t1);
                        Object m8497O = c5155q.m8497O();
                        if (m8520g || m8497O == C5145l.f20694a) {
                            m8497O = new C4155i0(c7301t1, 6, this.f21640q);
                            c5155q.m8525i0(m8497O);
                        }
                        c5155q.m8536q(false);
                        AbstractC7277l1.m12538A(c7301t1, (InterfaceC5040a) m8497O, c0269z0.mo536a(c7735n, 1.0f, true), false, c5155q, 0, 8);
                    }
                    c5155q.m8536q(false);
                    c5155q.m8506Y(-475412959);
                    int size = this.f21638o - list.size();
                    for (int i10 = 0; i10 < size; i10++) {
                        AbstractC4759u.m7893n(c5155q, c0269z0.mo536a(c7735n, 1.0f, true));
                    }
                    AbstractC5147m.m8422A(c5155q, false, true, false);
                }
                break;
            default:
                Object obj5 = (C0404d) obj;
                int intValue3 = ((Number) obj2).intValue();
                C5155q c5155q2 = (C5155q) obj3;
                int intValue4 = ((Number) obj4).intValue();
                int i11 = (intValue4 & 6) == 0 ? (c5155q2.m8520g(obj5) ? 4 : 2) | intValue4 : intValue4;
                if ((intValue4 & 48) == 0) {
                    i11 |= c5155q2.m8516e(intValue3) ? 32 : 16;
                }
                if ((i11 & 147) == 146 && c5155q2.m8487E()) {
                    c5155q2.m8500S();
                } else {
                    C3934p1 c3934p1 = (C3934p1) this.f21639p.get(intValue3);
                    c5155q2.m8506Y(1656561010);
                    String str = c3934p1.f14393a;
                    boolean z8 = intValue3 == this.f21638o;
                    boolean z9 = true;
                    c5155q2.m8506Y(-1633490746);
                    C5130d0 c5130d0 = (C5130d0) this.f21640q;
                    boolean m8520g2 = c5155q2.m8520g(c5130d0);
                    if ((((i11 & 112) ^ 48) <= 32 || !c5155q2.m8516e(intValue3)) && (i11 & 48) != 32) {
                        z9 = false;
                    }
                    boolean z10 = m8520g2 | z9;
                    Object m8497O2 = c5155q2.m8497O();
                    if (z10 || m8497O2 == C5145l.f20694a) {
                        m8497O2 = new C9776V(intValue3, c5130d0, 1);
                        c5155q2.m8525i0(m8497O2);
                    }
                    c5155q2.m8536q(false);
                    AbstractC9778V1.m15941c(str, z8, (InterfaceC5040a) m8497O2, null, 0, c5155q2, 0, 24);
                    c5155q2.m8536q(false);
                }
                break;
        }
        return C0900B.f3255a;
    }
}
