package p150R4;

import androidx.compose.foundation.AbstractC6065a;
import androidx.compose.foundation.layout.AbstractC6079e;
import p041E6.C0900B;
import p069I.AbstractC1523g;
import p109M4.C3018N;
import p141Q4.AbstractC3692p;
import p141Q4.C3693q;
import p162T.AbstractC4239F0;
import p162T.AbstractC4362g2;
import p162T.C4224C0;
import p181V1.AbstractC4881d;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5042c;
import p186V6.InterfaceC5044e;
import p188W.C5145l;
import p188W.C5155q;
import p261e0.AbstractC6929b;
import p295i0.C7735n;
import p295i0.InterfaceC7738q;
import p333m0.AbstractC10102f;
import p408v0.C11428g;

/* renamed from: R4.p2 */
/* loaded from: classes3.dex */
public final class C3935p2 implements InterfaceC5044e {

    /* renamed from: m */
    public final /* synthetic */ int f14395m = 0;

    /* renamed from: n */
    public final /* synthetic */ String f14396n;

    /* renamed from: o */
    public final /* synthetic */ InterfaceC5042c f14397o;

    public C3935p2(InterfaceC5042c interfaceC5042c, String str) {
        this.f14397o = interfaceC5042c;
        this.f14396n = str;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        switch (this.f14395m) {
            case 0:
                C5155q c5155q = (C5155q) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c5155q.m8487E()) {
                    c5155q.m8500S();
                } else {
                    C3693q m6858c = AbstractC3692p.m6858c(c5155q);
                    C4224C0 m6866h = m6858c.m6866h(AbstractC4362g2.m7474i(c5155q));
                    InterfaceC7738q m6856a = AbstractC3692p.m6856a(C7735n.f31624m, m6858c, AbstractC1523g.f5359a, 0.0f, c5155q, 6, 4);
                    c5155q.m8506Y(5004770);
                    InterfaceC5042c interfaceC5042c = this.f14397o;
                    boolean m8520g = c5155q.m8520g(interfaceC5042c);
                    Object m8497O = c5155q.m8497O();
                    if (m8520g || m8497O == C5145l.f20694a) {
                        m8497O = new C3974x1(interfaceC5042c, 2);
                        c5155q.m8525i0(m8497O);
                    }
                    c5155q.m8536q(false);
                    AbstractC4362g2.m7468c((InterfaceC5040a) m8497O, m6856a, false, m6866h, AbstractC6929b.m12224b(1291161047, new C3018N(this.f14396n, 2), c5155q), c5155q, 196608, 20);
                }
                break;
            default:
                C5155q c5155q2 = (C5155q) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c5155q2.m8487E()) {
                    c5155q2.m8500S();
                } else {
                    C11428g m8117w = AbstractC4881d.m8117w();
                    StringBuilder sb = new StringBuilder("Remove ");
                    String str = this.f14396n;
                    sb.append(str);
                    String sb2 = sb.toString();
                    InterfaceC7738q m16047N = AbstractC10102f.m16047N(AbstractC6079e.m10221l(C7735n.f31624m, 16), AbstractC1523g.f5359a);
                    c5155q2.m8506Y(-1633490746);
                    InterfaceC5042c interfaceC5042c2 = this.f14397o;
                    boolean m8520g2 = c5155q2.m8520g(interfaceC5042c2) | c5155q2.m8520g(str);
                    Object m8497O2 = c5155q2.m8497O();
                    if (m8520g2 || m8497O2 == C5145l.f20694a) {
                        m8497O2 = new C3891g3(3, str, interfaceC5042c2);
                        c5155q2.m8525i0(m8497O2);
                    }
                    c5155q2.m8536q(false);
                    AbstractC4239F0.m7398b(m8117w, sb2, AbstractC6065a.m10179e(m16047N, false, null, null, (InterfaceC5040a) m8497O2, 7), 0L, c5155q2, 0, 8);
                }
                break;
        }
        return C0900B.f3255a;
    }

    public C3935p2(String str, InterfaceC5042c interfaceC5042c) {
        this.f14396n = str;
        this.f14397o = interfaceC5042c;
    }
}
