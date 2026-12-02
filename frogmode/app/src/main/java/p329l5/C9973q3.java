package p329l5;

import androidx.compose.foundation.layout.AbstractC6079e;
import p008B.AbstractC0240l;
import p008B.C0230g;
import p041E6.C0900B;
import p091K4.C2657w;
import p159S4.C4066D1;
import p162T.AbstractC4362g2;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5042c;
import p186V6.InterfaceC5044e;
import p188W.C5145l;
import p188W.C5155q;
import p188W.InterfaceC5122Z;
import p266e7.AbstractC7049p;
import p295i0.C7735n;
import p295i0.InterfaceC7738q;
import p320k5.C9203X2;
import p320k5.C9261d3;
import p442z0.AbstractC12295c;

/* renamed from: l5.q3 */
/* loaded from: classes3.dex */
public final class C9973q3 implements InterfaceC5044e {

    /* renamed from: m */
    public final /* synthetic */ int f42652m = 1;

    /* renamed from: n */
    public final /* synthetic */ InterfaceC5122Z f42653n;

    /* renamed from: o */
    public final /* synthetic */ C9203X2 f42654o;

    /* renamed from: p */
    public final /* synthetic */ C9261d3 f42655p;

    /* renamed from: q */
    public final /* synthetic */ InterfaceC5122Z f42656q;

    public C9973q3(InterfaceC5122Z interfaceC5122Z, C9203X2 c9203x2, C9261d3 c9261d3, InterfaceC5122Z interfaceC5122Z2) {
        this.f42653n = interfaceC5122Z;
        this.f42654o = c9203x2;
        this.f42655p = c9261d3;
        this.f42656q = interfaceC5122Z2;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        switch (this.f42652m) {
            case 0:
                C5155q c5155q = (C5155q) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c5155q.m8487E()) {
                    c5155q.m8500S();
                } else {
                    InterfaceC5122Z interfaceC5122Z = this.f42653n;
                    boolean z8 = !AbstractC7049p.m12354c1((String) interfaceC5122Z.getValue());
                    c5155q.m8506Y(-1224400529);
                    C9261d3 c9261d3 = this.f42655p;
                    boolean m8524i = c5155q.m8524i(c9261d3);
                    C9203X2 c9203x2 = this.f42654o;
                    boolean m8524i2 = m8524i | c5155q.m8524i(c9203x2) | c5155q.m8520g(interfaceC5122Z);
                    InterfaceC5122Z interfaceC5122Z2 = this.f42656q;
                    boolean m8520g = m8524i2 | c5155q.m8520g(interfaceC5122Z2);
                    Object m8497O = c5155q.m8497O();
                    if (m8520g || m8497O == C5145l.f20694a) {
                        C4066D1 c4066d1 = new C4066D1(c9261d3, c9203x2, interfaceC5122Z, interfaceC5122Z2, 24);
                        c5155q.m8525i0(c4066d1);
                        m8497O = c4066d1;
                    }
                    c5155q.m8536q(false);
                    AbstractC4362g2.m7470e((InterfaceC5040a) m8497O, null, z8, null, null, null, AbstractC9834b2.f41804i, c5155q, 805306368, 506);
                }
                break;
            default:
                C5155q c5155q2 = (C5155q) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c5155q2.m8487E()) {
                    c5155q2.m8500S();
                } else {
                    InterfaceC7738q m10218i = AbstractC6079e.m10218i(AbstractC6079e.m10214e(C7735n.f31624m, 1.0f), 0.0f, 390, 1);
                    C0230g m577h = AbstractC0240l.m577h(4);
                    c5155q2.m8506Y(-1224400529);
                    InterfaceC5122Z interfaceC5122Z3 = this.f42653n;
                    boolean m8520g2 = c5155q2.m8520g(interfaceC5122Z3);
                    C9203X2 c9203x22 = this.f42654o;
                    boolean m8524i3 = m8520g2 | c5155q2.m8524i(c9203x22);
                    C9261d3 c9261d32 = this.f42655p;
                    boolean m8524i4 = m8524i3 | c5155q2.m8524i(c9261d32);
                    InterfaceC5122Z interfaceC5122Z4 = this.f42656q;
                    boolean m8520g3 = m8524i4 | c5155q2.m8520g(interfaceC5122Z4);
                    Object m8497O2 = c5155q2.m8497O();
                    if (m8520g3 || m8497O2 == C5145l.f20694a) {
                        C2657w c2657w = new C2657w(c9203x22, interfaceC5122Z3, c9261d32, interfaceC5122Z4, 20);
                        c5155q2.m8525i0(c2657w);
                        m8497O2 = c2657w;
                    }
                    c5155q2.m8536q(false);
                    AbstractC12295c.m19526c(m10218i, null, null, m577h, null, null, false, (InterfaceC5042c) m8497O2, c5155q2, 24582, 238);
                }
                break;
        }
        return C0900B.f3255a;
    }

    public C9973q3(C9261d3 c9261d3, C9203X2 c9203x2, InterfaceC5122Z interfaceC5122Z, InterfaceC5122Z interfaceC5122Z2) {
        this.f42655p = c9261d3;
        this.f42654o = c9203x2;
        this.f42653n = interfaceC5122Z;
        this.f42656q = interfaceC5122Z2;
    }
}
