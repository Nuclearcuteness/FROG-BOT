package p329l5;

import androidx.compose.foundation.layout.AbstractC6075a;
import java.util.List;
import p008B.AbstractC0203L;
import p008B.AbstractC0240l;
import p008B.AbstractC0266y;
import p008B.C0181A;
import p008B.C0230g;
import p008B.C0253r0;
import p017C.C0404d;
import p017C.InterfaceC0425y;
import p041E6.C0900B;
import p062H0.C1386i;
import p062H0.C1390k;
import p062H0.InterfaceC1392l;
import p150R4.C3906j3;
import p162T.AbstractC4237E3;
import p175U4.C4795t;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5042c;
import p186V6.InterfaceC5045f;
import p188W.AbstractC5157r;
import p188W.C5130d0;
import p188W.C5145l;
import p188W.C5155q;
import p188W.InterfaceC5142j0;
import p193W4.C5339d2;
import p195W6.AbstractC5444k;
import p261e0.C6928a;
import p264e5.C6976W;
import p273f5.C7295r1;
import p295i0.AbstractC7739r;
import p295i0.C7723b;
import p295i0.C7735n;
import p295i0.InterfaceC7738q;
import p302i7.C8382d;
import p320k5.C9180U6;
import p349o.AbstractC10303E;
import p442z0.AbstractC12295c;

/* renamed from: l5.D3 */
/* loaded from: classes3.dex */
public final class C9619D3 implements InterfaceC5045f {

    /* renamed from: m */
    public final /* synthetic */ int f40538m;

    /* renamed from: n */
    public final /* synthetic */ List f40539n;

    /* renamed from: o */
    public final /* synthetic */ C9180U6 f40540o;

    /* renamed from: p */
    public final /* synthetic */ int f40541p;

    /* renamed from: q */
    public final /* synthetic */ C5130d0 f40542q;

    public /* synthetic */ C9619D3(List list, C9180U6 c9180u6, int i8, C5130d0 c5130d0, int i9) {
        this.f40538m = i9;
        this.f40539n = list;
        this.f40540o = c9180u6;
        this.f40541p = i8;
        this.f40542q = c5130d0;
    }

    @Override // p186V6.InterfaceC5045f
    /* renamed from: e */
    public final Object mo360e(Object obj, Object obj2, Object obj3) {
        switch (this.f40538m) {
            case 0:
                C5155q c5155q = (C5155q) obj2;
                int intValue = ((Number) obj3).intValue();
                AbstractC5444k.m9028h((C0404d) obj, "$this$item");
                if ((intValue & 17) == 16 && c5155q.m8487E()) {
                    c5155q.m8500S();
                } else {
                    C7735n c7735n = C7735n.f31624m;
                    C0181A m591a = AbstractC0266y.m591a(AbstractC0240l.f808c, C7723b.f31611y, c5155q, 0);
                    int i8 = c5155q.f20740P;
                    InterfaceC5142j0 m8533n = c5155q.m8533n();
                    InterfaceC7738q m13360c = AbstractC7739r.m13360c(c5155q, c7735n);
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
                    final List list = this.f40539n;
                    float f8 = 20;
                    AbstractC4237E3.m7395b(AbstractC0203L.m513n("EPISODE RANGE // ", list.size(), " CHUNKS"), AbstractC6075a.m10198i(c7735n, f8, 2), this.f40540o.f38631l, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, AbstractC9820Z7.f41710i, c5155q, 48, 1572864, 65528);
                    C0253r0 m10190a = AbstractC6075a.m10190a(2, f8);
                    C0230g m577h = AbstractC0240l.m577h(8);
                    c5155q.m8506Y(-1746271574);
                    boolean m8524i = c5155q.m8524i(list);
                    final int i9 = this.f40541p;
                    boolean m8516e = m8524i | c5155q.m8516e(i9);
                    final C5130d0 c5130d0 = this.f40542q;
                    boolean m8520g = m8516e | c5155q.m8520g(c5130d0);
                    Object m8497O = c5155q.m8497O();
                    if (m8520g || m8497O == C5145l.f20694a) {
                        final int i10 = 0;
                        m8497O = new InterfaceC5042c() { // from class: l5.C3
                            @Override // p186V6.InterfaceC5042c
                            /* renamed from: c */
                            public final Object mo350c(Object obj4) {
                                InterfaceC0425y interfaceC0425y = (InterfaceC0425y) obj4;
                                switch (i10) {
                                    case 0:
                                        AbstractC5444k.m9028h(interfaceC0425y, "$this$LazyRow");
                                        C6976W c6976w = new C6976W(24);
                                        List list2 = list;
                                        interfaceC0425y.mo988c(list2.size(), new C8382d(c6976w, 9, list2), new C7295r1(22, list2, false), new C6928a(new C5339d2(list2, i9, c5130d0, 1), true, -1091073711));
                                        break;
                                    default:
                                        AbstractC5444k.m9028h(interfaceC0425y, "$this$LazyRow");
                                        List list3 = list;
                                        AbstractC0203L.m502c(interfaceC0425y, list3.size(), new C3906j3(12), new C6928a(new C4795t(i9, c5130d0, list3), true, 609340876), 4);
                                        break;
                                }
                                return C0900B.f3255a;
                            }
                        };
                        c5155q.m8525i0(m8497O);
                    }
                    c5155q.m8536q(false);
                    AbstractC12295c.m19527d(null, null, m10190a, false, m577h, null, null, false, (InterfaceC5042c) m8497O, c5155q, 24960, 235);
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
                    C7735n c7735n2 = C7735n.f31624m;
                    C0181A m591a2 = AbstractC0266y.m591a(AbstractC0240l.f808c, C7723b.f31611y, c5155q2, 0);
                    int i11 = c5155q2.f20740P;
                    InterfaceC5142j0 m8533n2 = c5155q2.m8533n();
                    InterfaceC7738q m13360c2 = AbstractC7739r.m13360c(c5155q2, c7735n2);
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
                    if (c5155q2.f20739O || !AbstractC5444k.m9023c(c5155q2.m8497O(), Integer.valueOf(i11))) {
                        AbstractC10303E.m16437A(i11, c5155q2, i11, c1386i2);
                    }
                    AbstractC5157r.m8579d0(C1390k.f4893d, c5155q2, m13360c2);
                    final List list2 = this.f40539n;
                    float f9 = 20;
                    AbstractC4237E3.m7395b(AbstractC0203L.m513n("EPISODE RANGE // ", list2.size(), " CHUNKS"), AbstractC6075a.m10198i(c7735n2, f9, 2), this.f40540o.f38631l, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, AbstractC9820Z7.f41710i, c5155q2, 48, 1572864, 65528);
                    C0253r0 m10190a2 = AbstractC6075a.m10190a(2, f9);
                    C0230g m577h2 = AbstractC0240l.m577h(8);
                    c5155q2.m8506Y(-1746271574);
                    boolean m8524i2 = c5155q2.m8524i(list2);
                    final int i12 = this.f40541p;
                    boolean m8516e2 = m8524i2 | c5155q2.m8516e(i12);
                    final C5130d0 c5130d02 = this.f40542q;
                    boolean m8520g2 = m8516e2 | c5155q2.m8520g(c5130d02);
                    Object m8497O2 = c5155q2.m8497O();
                    if (m8520g2 || m8497O2 == C5145l.f20694a) {
                        final int i13 = 1;
                        m8497O2 = new InterfaceC5042c() { // from class: l5.C3
                            @Override // p186V6.InterfaceC5042c
                            /* renamed from: c */
                            public final Object mo350c(Object obj4) {
                                InterfaceC0425y interfaceC0425y = (InterfaceC0425y) obj4;
                                switch (i13) {
                                    case 0:
                                        AbstractC5444k.m9028h(interfaceC0425y, "$this$LazyRow");
                                        C6976W c6976w = new C6976W(24);
                                        List list22 = list2;
                                        interfaceC0425y.mo988c(list22.size(), new C8382d(c6976w, 9, list22), new C7295r1(22, list22, false), new C6928a(new C5339d2(list22, i12, c5130d02, 1), true, -1091073711));
                                        break;
                                    default:
                                        AbstractC5444k.m9028h(interfaceC0425y, "$this$LazyRow");
                                        List list3 = list2;
                                        AbstractC0203L.m502c(interfaceC0425y, list3.size(), new C3906j3(12), new C6928a(new C4795t(i12, c5130d02, list3), true, 609340876), 4);
                                        break;
                                }
                                return C0900B.f3255a;
                            }
                        };
                        c5155q2.m8525i0(m8497O2);
                    }
                    c5155q2.m8536q(false);
                    AbstractC12295c.m19527d(null, null, m10190a2, false, m577h2, null, null, false, (InterfaceC5042c) m8497O2, c5155q2, 24960, 235);
                    c5155q2.m8536q(true);
                }
                break;
        }
        return C0900B.f3255a;
    }
}
