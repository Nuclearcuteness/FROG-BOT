package p026D;

import androidx.compose.foundation.AbstractC6065a;
import androidx.compose.foundation.layout.AbstractC6075a;
import androidx.compose.foundation.layout.AbstractC6079e;
import java.util.ArrayList;
import java.util.List;
import p008B.AbstractC0240l;
import p008B.AbstractC0266y;
import p008B.C0181A;
import p017C.C0404d;
import p041E6.C0900B;
import p041E6.C0911j;
import p062H0.C1386i;
import p062H0.C1388j;
import p062H0.C1390k;
import p062H0.InterfaceC1392l;
import p069I.AbstractC1523g;
import p141Q4.AbstractC3692p;
import p141Q4.C3693q;
import p162T.AbstractC4219B0;
import p162T.AbstractC4237E3;
import p162T.AbstractC4277M3;
import p162T.AbstractC4365h0;
import p162T.AbstractC4380k0;
import p162T.C4272L3;
import p162T.C4370i0;
import p186V6.InterfaceC5046g;
import p188W.AbstractC5157r;
import p188W.C5115V0;
import p188W.C5155q;
import p188W.InterfaceC5142j0;
import p195W6.AbstractC5444k;
import p195W6.AbstractC5445l;
import p222a.AbstractC5852a;
import p261e0.AbstractC6929b;
import p261e0.C6928a;
import p264e5.C6952E;
import p264e5.C6980a;
import p295i0.AbstractC7739r;
import p295i0.C7723b;
import p295i0.C7735n;
import p295i0.InterfaceC7738q;
import p333m0.AbstractC10102f;
import p349o.AbstractC10303E;
import p359p0.AbstractC10513V;

/* renamed from: D.n */
/* loaded from: classes3.dex */
public final class C0506n extends AbstractC5445l implements InterfaceC5046g {

    /* renamed from: n */
    public final /* synthetic */ int f1790n;

    /* renamed from: o */
    public final /* synthetic */ Object f1791o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0506n(int i8, Object obj) {
        super(4);
        this.f1790n = i8;
        this.f1791o = obj;
    }

    @Override // p186V6.InterfaceC5046g
    /* renamed from: l */
    public final Object mo358l(Object obj, Object obj2, Object obj3, Object obj4) {
        int i8;
        int i9;
        switch (this.f1790n) {
            case 0:
                C0511s c0511s = (C0511s) obj;
                ((Number) obj2).intValue();
                C5155q c5155q = (C5155q) obj3;
                int intValue = ((Number) obj4).intValue();
                if ((intValue & 6) == 0) {
                    intValue |= c5155q.m8520g(c0511s) ? 4 : 2;
                }
                if ((intValue & 131) == 130 && c5155q.m8487E()) {
                    c5155q.m8500S();
                } else {
                    ((C6928a) this.f1791o).mo360e(c0511s, c5155q, Integer.valueOf(intValue & 14));
                }
                break;
            case 1:
                C0404d c0404d = (C0404d) obj;
                int intValue2 = ((Number) obj2).intValue();
                C5155q c5155q2 = (C5155q) obj3;
                int intValue3 = ((Number) obj4).intValue();
                if ((intValue3 & 6) == 0) {
                    i8 = (c5155q2.m8520g(c0404d) ? 4 : 2) | intValue3;
                } else {
                    i8 = intValue3;
                }
                if ((intValue3 & 48) == 0) {
                    i8 |= c5155q2.m8516e(intValue2) ? 32 : 16;
                }
                if ((i8 & 147) == 146 && c5155q2.m8487E()) {
                    c5155q2.m8500S();
                } else {
                    C0911j c0911j = (C0911j) ((ArrayList) this.f1791o).get(intValue2);
                    c5155q2.m8506Y(1455824960);
                    String str = (String) c0911j.f3268m;
                    String str2 = (String) c0911j.f3269n;
                    C7735n c7735n = C7735n.f31624m;
                    float f8 = 12;
                    InterfaceC7738q m16047N = AbstractC10102f.m16047N(AbstractC6079e.m10227r(c7735n, 112, 0.0f, 2), AbstractC5852a.m9664c(f8, 0.0f, f8, 0.0f, 10));
                    C5115V0 c5115v0 = AbstractC4380k0.f16860a;
                    InterfaceC7738q m10197h = AbstractC6075a.m10197h(AbstractC10102f.m16044K(AbstractC6065a.m10176b(m16047N, ((C4370i0) c5155q2.m8530l(c5115v0)).f16783p, AbstractC10513V.f44630a), 1, ((C4370i0) c5155q2.m8530l(c5115v0)).f16745A, AbstractC5852a.m9664c(f8, 0.0f, f8, 0.0f, 10)), f8);
                    C0181A m591a = AbstractC0266y.m591a(AbstractC0240l.f808c, C7723b.f31612z, c5155q2, 48);
                    int i10 = c5155q2.f20740P;
                    InterfaceC5142j0 m8533n = c5155q2.m8533n();
                    InterfaceC7738q m13360c = AbstractC7739r.m13360c(c5155q2, m10197h);
                    InterfaceC1392l.f4899d.getClass();
                    C1388j c1388j = C1390k.f4891b;
                    c5155q2.m8513c0();
                    if (c5155q2.f20739O) {
                        c5155q2.m8532m(c1388j);
                    } else {
                        c5155q2.m8531l0();
                    }
                    AbstractC5157r.m8579d0(C1390k.f4895f, c5155q2, m591a);
                    AbstractC5157r.m8579d0(C1390k.f4894e, c5155q2, m8533n);
                    C1386i c1386i = C1390k.f4896g;
                    if (c5155q2.f20739O || !AbstractC5444k.m9023c(c5155q2.m8497O(), Integer.valueOf(i10))) {
                        AbstractC10303E.m16437A(i10, c5155q2, i10, c1386i);
                    }
                    AbstractC5157r.m8579d0(C1390k.f4893d, c5155q2, m13360c);
                    C5115V0 c5115v02 = AbstractC4277M3.f16205a;
                    AbstractC4237E3.m7395b(str, null, 0L, 0L, null, null, 0L, null, 0L, 0, false, 1, 0, null, ((C4272L3) c5155q2.m8530l(c5115v02)).f16147h, c5155q2, 0, 3456, 53246);
                    AbstractC4237E3.m7395b(str2, AbstractC6075a.m10201l(c7735n, 0.0f, 3, 0.0f, 0.0f, 13), ((C4370i0) c5155q2.m8530l(c5115v0)).f16786s, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, ((C4272L3) c5155q2.m8530l(c5115v02)).f16154o, c5155q2, 48, 0, 65528);
                    c5155q2.m8536q(true);
                    c5155q2.m8536q(false);
                }
                break;
            default:
                C0404d c0404d2 = (C0404d) obj;
                int intValue4 = ((Number) obj2).intValue();
                C5155q c5155q3 = (C5155q) obj3;
                int intValue5 = ((Number) obj4).intValue();
                if ((intValue5 & 6) == 0) {
                    i9 = (c5155q3.m8520g(c0404d2) ? 4 : 2) | intValue5;
                } else {
                    i9 = intValue5;
                }
                if ((intValue5 & 48) == 0) {
                    i9 |= c5155q3.m8516e(intValue4) ? 32 : 16;
                }
                if ((i9 & 147) == 146 && c5155q3.m8487E()) {
                    c5155q3.m8500S();
                } else {
                    C6980a c6980a = (C6980a) ((List) this.f1791o).get(intValue4);
                    c5155q3.m8506Y(-774098776);
                    C3693q m6858c = AbstractC3692p.m6858c(c5155q3);
                    AbstractC4365h0.m7478c(true, c6980a.f28033c, AbstractC6929b.m12224b(1980797182, new C6952E(c6980a, 0), c5155q3), AbstractC3692p.m6856a(C7735n.f31624m, m6858c, AbstractC1523g.m3266b(8), 0.0f, c5155q3, 6, 4), false, null, AbstractC6929b.m12224b(-396787966, new C6952E(c6980a, 1), c5155q3), null, m6858c.m6863e(AbstractC4219B0.m7373b(c5155q3)), null, null, c5155q3, 1573254, 3760);
                    c5155q3.m8536q(false);
                }
                break;
        }
        return C0900B.f3255a;
    }
}
