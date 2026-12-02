package p175U4;

import androidx.compose.foundation.layout.AbstractC6075a;
import androidx.compose.foundation.layout.AbstractC6079e;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import p008B.AbstractC0240l;
import p008B.AbstractC0261v0;
import p008B.C0222c;
import p008B.C0265x0;
import p008B.C0269z0;
import p017C.C0404d;
import p039E4.C0798A;
import p039E4.C0799B;
import p041E6.C0900B;
import p062H0.C1386i;
import p062H0.C1388j;
import p062H0.C1390k;
import p062H0.InterfaceC1392l;
import p125O4.C3366c2;
import p141Q4.C3679c;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5046g;
import p188W.AbstractC5157r;
import p188W.C5112U;
import p188W.C5145l;
import p188W.C5155q;
import p188W.InterfaceC5122Z;
import p188W.InterfaceC5142j0;
import p195W6.AbstractC5444k;
import p295i0.AbstractC7739r;
import p295i0.C7723b;
import p295i0.C7735n;
import p295i0.InterfaceC7738q;
import p349o.AbstractC10303E;

/* renamed from: U4.A */
/* loaded from: classes3.dex */
public final class C4765A implements InterfaceC5046g {

    /* renamed from: m */
    public final /* synthetic */ C3679c f18848m;

    /* renamed from: n */
    public final /* synthetic */ ArrayList f18849n;

    /* renamed from: o */
    public final /* synthetic */ Map f18850o;

    /* renamed from: p */
    public final /* synthetic */ InterfaceC5122Z f18851p;

    /* renamed from: q */
    public final /* synthetic */ int f18852q;

    /* renamed from: r */
    public final /* synthetic */ InterfaceC5122Z f18853r;

    public C4765A(C3679c c3679c, ArrayList arrayList, Map map, InterfaceC5122Z interfaceC5122Z, int i8, InterfaceC5122Z interfaceC5122Z2) {
        this.f18848m = c3679c;
        this.f18849n = arrayList;
        this.f18850o = map;
        this.f18851p = interfaceC5122Z;
        this.f18852q = i8;
        this.f18853r = interfaceC5122Z2;
    }

    @Override // p186V6.InterfaceC5046g
    /* renamed from: l */
    public final Object mo358l(Object obj, Object obj2, Object obj3, Object obj4) {
        int intValue = ((Number) obj2).intValue();
        C5155q c5155q = (C5155q) obj3;
        int intValue2 = ((Number) obj4).intValue();
        AbstractC5444k.m9028h((C0404d) obj, "$this$items");
        if ((intValue2 & 48) == 0) {
            intValue2 |= c5155q.m8516e(intValue) ? 32 : 16;
        }
        if ((intValue2 & 145) == 144 && c5155q.m8487E()) {
            c5155q.m8500S();
        } else {
            C7735n c7735n = C7735n.f31624m;
            InterfaceC7738q m10199j = AbstractC6075a.m10199j(AbstractC6079e.m10214e(c7735n, 1.0f), this.f18848m.m6840b(), 0.0f, 2);
            C0222c c0222c = AbstractC0240l.f806a;
            C0265x0 m589b = AbstractC0261v0.m589b(AbstractC0240l.m577h(AbstractC4775K.f18913a), C7723b.f31608v, c5155q, 6);
            int i8 = c5155q.f20740P;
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
            if (c5155q.f20739O || !AbstractC5444k.m9023c(c5155q.m8497O(), Integer.valueOf(i8))) {
                AbstractC10303E.m16437A(i8, c5155q, i8, c1386i);
            }
            AbstractC5157r.m8579d0(C1390k.f4893d, c5155q, m13360c);
            C0269z0 c0269z0 = C0269z0.f889a;
            c5155q.m8506Y(1790756714);
            ArrayList arrayList = this.f18849n;
            for (C3366c2 c3366c2 : (List) arrayList.get(intValue)) {
                C0799B c0799b = (C0799B) this.f18850o.get(Integer.valueOf(c3366c2.f12134a));
                c5155q.m8506Y(-1633490746);
                InterfaceC5122Z interfaceC5122Z = this.f18851p;
                boolean m8520g = c5155q.m8520g(interfaceC5122Z) | c5155q.m8524i(c3366c2);
                Object m8497O = c5155q.m8497O();
                C5112U c5112u = C5145l.f20694a;
                if (m8520g || m8497O == c5112u) {
                    m8497O = new C4799x(c3366c2, interfaceC5122Z, 1);
                    c5155q.m8525i0(m8497O);
                }
                InterfaceC5040a interfaceC5040a = (InterfaceC5040a) m8497O;
                c5155q.m8536q(false);
                c5155q.m8506Y(-1633490746);
                boolean m8524i = c5155q.m8524i(c3366c2);
                Object m8497O2 = c5155q.m8497O();
                if (m8524i || m8497O2 == c5112u) {
                    m8497O2 = new C4799x(c3366c2, this.f18853r, 2);
                    c5155q.m8525i0(m8497O2);
                }
                InterfaceC5040a interfaceC5040a2 = (InterfaceC5040a) m8497O2;
                c5155q.m8536q(false);
                InterfaceC7738q mo536a = c0269z0.mo536a(c7735n, 1.0f, true);
                C0798A c0798a = C0799B.Companion;
                AbstractC4775K.m7905b(c3366c2, c0799b, interfaceC5040a, interfaceC5040a2, mo536a, c5155q, 64);
            }
            c5155q.m8536q(false);
            c5155q.m8506Y(1790774982);
            int size = this.f18852q - ((List) arrayList.get(intValue)).size();
            for (int i9 = 0; i9 < size; i9++) {
                AbstractC4759u.m7893n(c5155q, c0269z0.mo536a(c7735n, 1.0f, true));
            }
            c5155q.m8536q(false);
            c5155q.m8536q(true);
        }
        return C0900B.f3255a;
    }
}
