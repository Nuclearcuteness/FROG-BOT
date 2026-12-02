package p228a5;

import androidx.compose.foundation.layout.AbstractC6075a;
import p008B.AbstractC0203L;
import p017C.C0404d;
import p041E6.C0900B;
import p141Q4.C3679c;
import p175U4.C4785j;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5042c;
import p186V6.InterfaceC5045f;
import p188W.C5112U;
import p188W.C5145l;
import p188W.C5155q;
import p188W.InterfaceC5122Z;
import p195W6.AbstractC5444k;
import p295i0.C7735n;

/* renamed from: a5.r0 */
/* loaded from: classes3.dex */
public final class C6007r0 implements InterfaceC5045f {

    /* renamed from: m */
    public final /* synthetic */ int f23864m;

    /* renamed from: n */
    public final /* synthetic */ C3679c f23865n;

    /* renamed from: o */
    public final /* synthetic */ InterfaceC5122Z f23866o;

    /* renamed from: p */
    public final /* synthetic */ InterfaceC5122Z f23867p;

    public /* synthetic */ C6007r0(C3679c c3679c, InterfaceC5122Z interfaceC5122Z, InterfaceC5122Z interfaceC5122Z2, int i8) {
        this.f23864m = i8;
        this.f23865n = c3679c;
        this.f23866o = interfaceC5122Z;
        this.f23867p = interfaceC5122Z2;
    }

    @Override // p186V6.InterfaceC5045f
    /* renamed from: e */
    public final Object mo360e(Object obj, Object obj2, Object obj3) {
        switch (this.f23864m) {
            case 0:
                C5155q c5155q = (C5155q) obj2;
                int intValue = ((Number) obj3).intValue();
                AbstractC5444k.m9028h((C0404d) obj, "$this$item");
                if ((intValue & 17) == 16 && c5155q.m8487E()) {
                    c5155q.m8500S();
                } else {
                    c5155q.m8506Y(5004770);
                    Object m8497O = c5155q.m8497O();
                    C5112U c5112u = C5145l.f20694a;
                    if (m8497O == c5112u) {
                        m8497O = new C4785j(24, this.f23866o);
                        c5155q.m8525i0(m8497O);
                    }
                    InterfaceC5042c interfaceC5042c = (InterfaceC5042c) m8497O;
                    Object m507h = AbstractC0203L.m507h(5004770, c5155q, false);
                    if (m507h == c5112u) {
                        m507h = new C5959U(15, this.f23867p);
                        c5155q.m8525i0(m507h);
                    }
                    c5155q.m8536q(false);
                    AbstractC5927D0.m9819i(interfaceC5042c, (InterfaceC5040a) m507h, AbstractC6075a.m10199j(C7735n.f31624m, this.f23865n.m6840b(), 0.0f, 2), c5155q, 54);
                }
                break;
            default:
                C5155q c5155q2 = (C5155q) obj2;
                int intValue2 = ((Number) obj3).intValue();
                AbstractC5444k.m9028h((C0404d) obj, "$this$item");
                if ((intValue2 & 17) == 16 && c5155q2.m8487E()) {
                    c5155q2.m8500S();
                } else {
                    c5155q2.m8506Y(5004770);
                    Object m8497O2 = c5155q2.m8497O();
                    C5112U c5112u2 = C5145l.f20694a;
                    if (m8497O2 == c5112u2) {
                        m8497O2 = new C6011t0(5, this.f23866o);
                        c5155q2.m8525i0(m8497O2);
                    }
                    InterfaceC5042c interfaceC5042c2 = (InterfaceC5042c) m8497O2;
                    Object m507h2 = AbstractC0203L.m507h(5004770, c5155q2, false);
                    if (m507h2 == c5112u2) {
                        m507h2 = new C5959U(19, this.f23867p);
                        c5155q2.m8525i0(m507h2);
                    }
                    c5155q2.m8536q(false);
                    AbstractC5927D0.m9819i(interfaceC5042c2, (InterfaceC5040a) m507h2, AbstractC6075a.m10199j(C7735n.f31624m, this.f23865n.m6840b(), 0.0f, 2), c5155q2, 54);
                }
                break;
        }
        return C0900B.f3255a;
    }
}
