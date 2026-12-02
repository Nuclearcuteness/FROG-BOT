package p264e5;

import androidx.compose.foundation.layout.AbstractC6079e;
import p041E6.C0900B;
import p069I.AbstractC1523g;
import p141Q4.AbstractC3692p;
import p141Q4.C3693q;
import p162T.AbstractC4237E3;
import p162T.AbstractC4362g2;
import p162T.C4224C0;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5044e;
import p188W.C5145l;
import p188W.C5155q;
import p295i0.C7735n;
import p295i0.InterfaceC7738q;

/* renamed from: e5.s0 */
/* loaded from: classes3.dex */
public final class C7017s0 implements InterfaceC5044e {

    /* renamed from: m */
    public final /* synthetic */ int f28276m;

    /* renamed from: n */
    public final /* synthetic */ C6961I0 f28277n;

    public /* synthetic */ C7017s0(C6961I0 c6961i0, int i8) {
        this.f28276m = i8;
        this.f28277n = c6961i0;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        switch (this.f28276m) {
            case 0:
                C5155q c5155q = (C5155q) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c5155q.m8487E()) {
                    c5155q.m8500S();
                } else {
                    AbstractC4237E3.m7395b(this.f28277n.f27922b ? "Search manga…" : "Search anime…", null, 0L, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, null, c5155q, 0, 0, 131070);
                }
                break;
            default:
                C5155q c5155q2 = (C5155q) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c5155q2.m8487E()) {
                    c5155q2.m8500S();
                } else {
                    C6961I0 c6961i0 = this.f28277n;
                    if (c6961i0.m12260k().getQuery().length() > 0) {
                        C3693q m6858c = AbstractC3692p.m6858c(c5155q2);
                        C4224C0 m6866h = m6858c.m6866h(AbstractC4362g2.m7474i(c5155q2));
                        InterfaceC7738q m6856a = AbstractC3692p.m6856a(AbstractC6079e.m10221l(C7735n.f31624m, 40), m6858c, AbstractC1523g.f5359a, 0.0f, c5155q2, 6, 4);
                        c5155q2.m8506Y(5004770);
                        boolean m8524i = c5155q2.m8524i(c6961i0);
                        Object m8497O = c5155q2.m8497O();
                        if (m8524i || m8497O == C5145l.f20694a) {
                            m8497O = new C7028y(c6961i0, 13);
                            c5155q2.m8525i0(m8497O);
                        }
                        c5155q2.m8536q(false);
                        AbstractC4362g2.m7468c((InterfaceC5040a) m8497O, m6856a, false, m6866h, AbstractC6990f.f28142d, c5155q2, 196608, 20);
                    }
                }
                break;
        }
        return C0900B.f3255a;
    }
}
