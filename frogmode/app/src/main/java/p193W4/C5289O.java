package p193W4;

import androidx.compose.foundation.AbstractC6065a;
import androidx.compose.foundation.layout.AbstractC6075a;
import androidx.compose.foundation.layout.AbstractC6079e;
import p008B.AbstractC0254s;
import p026D.C0511s;
import p041E6.C0900B;
import p044F0.InterfaceC0997J;
import p062H0.C1386i;
import p062H0.C1388j;
import p062H0.C1390k;
import p062H0.InterfaceC1392l;
import p069I.C1519c;
import p141Q4.AbstractC3692p;
import p141Q4.C3693q;
import p159S4.C4140d0;
import p162T.AbstractC4237E3;
import p180V0.AbstractC4860i;
import p180V0.C4871t;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5042c;
import p186V6.InterfaceC5046g;
import p188W.AbstractC5157r;
import p188W.C5145l;
import p188W.C5155q;
import p188W.InterfaceC5142j0;
import p195W6.AbstractC5444k;
import p222a.AbstractC5852a;
import p295i0.AbstractC7739r;
import p295i0.C7723b;
import p295i0.C7735n;
import p295i0.InterfaceC7738q;
import p333m0.AbstractC10102f;
import p349o.AbstractC10303E;
import p359p0.AbstractC10513V;
import p359p0.C10548x;

/* renamed from: W4.O */
/* loaded from: classes3.dex */
public final class C5289O implements InterfaceC5046g {

    /* renamed from: m */
    public final /* synthetic */ int f21399m;

    /* renamed from: n */
    public final /* synthetic */ long f21400n;

    /* renamed from: o */
    public final /* synthetic */ InterfaceC5042c f21401o;

    /* renamed from: p */
    public final /* synthetic */ InterfaceC5040a f21402p;

    public C5289O(int i8, long j8, InterfaceC5042c interfaceC5042c, InterfaceC5040a interfaceC5040a) {
        this.f21399m = i8;
        this.f21400n = j8;
        this.f21401o = interfaceC5042c;
        this.f21402p = interfaceC5040a;
    }

    @Override // p186V6.InterfaceC5046g
    /* renamed from: l */
    public final Object mo358l(Object obj, Object obj2, Object obj3, Object obj4) {
        int intValue = ((Number) obj2).intValue();
        C5155q c5155q = (C5155q) obj3;
        int intValue2 = ((Number) obj4).intValue();
        AbstractC5444k.m9028h((C0511s) obj, "$this$items");
        if ((intValue2 & 48) == 0) {
            intValue2 |= c5155q.m8516e(intValue) ? 32 : 16;
        }
        int i8 = intValue2;
        if ((i8 & 145) == 144 && c5155q.m8487E()) {
            c5155q.m8500S();
        } else {
            C1519c m9662a = AbstractC5852a.m9662a(7);
            C3693q m6858c = AbstractC3692p.m6858c(c5155q);
            InterfaceC7738q m16047N = AbstractC10102f.m16047N(AbstractC6079e.m10218i(C7735n.f31624m, 48, 0.0f, 2), m9662a);
            long j8 = this.f21400n;
            int i9 = this.f21399m;
            InterfaceC7738q m6856a = AbstractC3692p.m6856a(AbstractC10102f.m16044K(AbstractC6065a.m10176b(m16047N, intValue == i9 ? j8 : C10548x.m17061c(0.08f, j8), AbstractC10513V.f44630a), 1, C10548x.m17061c(0.5f, j8), m9662a), m6858c, m9662a, 0.0f, c5155q, 0, 4);
            c5155q.m8506Y(-1746271574);
            InterfaceC5042c interfaceC5042c = this.f21401o;
            boolean m8520g = ((i8 & 112) == 32) | c5155q.m8520g(interfaceC5042c);
            InterfaceC5040a interfaceC5040a = this.f21402p;
            boolean m8520g2 = m8520g | c5155q.m8520g(interfaceC5040a);
            Object m8497O = c5155q.m8497O();
            if (m8520g2 || m8497O == C5145l.f20694a) {
                m8497O = new C4140d0(interfaceC5042c, intValue, interfaceC5040a, 2);
                c5155q.m8525i0(m8497O);
            }
            c5155q.m8536q(false);
            InterfaceC7738q m10199j = AbstractC6075a.m10199j(AbstractC6065a.m10179e(m6856a, false, null, null, (InterfaceC5040a) m8497O, 7), 0.0f, 12, 1);
            InterfaceC0997J m587e = AbstractC0254s.m587e(C7723b.f31603q, false);
            int i10 = c5155q.f20740P;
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
            AbstractC5157r.m8579d0(C1390k.f4895f, c5155q, m587e);
            AbstractC5157r.m8579d0(C1390k.f4894e, c5155q, m8533n);
            C1386i c1386i = C1390k.f4896g;
            if (c5155q.f20739O || !AbstractC5444k.m9023c(c5155q.m8497O(), Integer.valueOf(i10))) {
                AbstractC10303E.m16437A(i10, c5155q, i10, c1386i);
            }
            AbstractC5157r.m8579d0(C1390k.f4893d, c5155q, m13360c);
            AbstractC4237E3.m7395b(String.valueOf(intValue + 1), null, intValue == i9 ? C10548x.f44714b : C10548x.f44717e, 0L, C4871t.f19475v, AbstractC4860i.f19449o, 0L, null, 0L, 0, false, 0, 0, null, null, c5155q, 196608, 0, 130970);
            c5155q.m8536q(true);
        }
        return C0900B.f3255a;
    }
}
