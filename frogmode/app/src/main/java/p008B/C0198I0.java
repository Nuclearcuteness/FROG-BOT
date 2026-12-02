package p008B;

import p004A3.C0113E;
import p044F0.AbstractC1007U;
import p044F0.InterfaceC0996I;
import p044F0.InterfaceC0999L;
import p050F6.C1119A;
import p186V6.InterfaceC5042c;
import p186V6.InterfaceC5045f;
import p188W.C5145l;
import p188W.C5155q;
import p195W6.AbstractC5445l;
import p244c1.C6446a;
import p399u.C11148B;

/* renamed from: B.I0 */
/* loaded from: classes.dex */
public final class C0198I0 extends AbstractC5445l implements InterfaceC5045f {

    /* renamed from: n */
    public final /* synthetic */ int f692n;

    /* renamed from: o */
    public final /* synthetic */ Object f693o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0198I0(int i8, Object obj) {
        super(3);
        this.f692n = i8;
        this.f693o = obj;
    }

    @Override // p186V6.InterfaceC5045f
    /* renamed from: e */
    public final Object mo360e(Object obj, Object obj2, Object obj3) {
        switch (this.f692n) {
            case 0:
                C5155q c5155q = (C5155q) obj2;
                ((Number) obj3).intValue();
                c5155q.m8506Y(-1608161351);
                InterfaceC5042c interfaceC5042c = (InterfaceC5042c) this.f693o;
                boolean m8520g = c5155q.m8520g(interfaceC5042c);
                Object m8497O = c5155q.m8497O();
                if (m8520g || m8497O == C5145l.f20694a) {
                    m8497O = new C0185C(interfaceC5042c);
                    c5155q.m8525i0(m8497O);
                }
                C0185C c0185c = (C0185C) m8497O;
                c5155q.m8536q(false);
                return c0185c;
            case 1:
                C5155q c5155q2 = (C5155q) obj2;
                ((Number) obj3).intValue();
                c5155q2.m8506Y(-1415685722);
                InterfaceC0192F0 interfaceC0192F0 = (InterfaceC0192F0) this.f693o;
                boolean m8520g2 = c5155q2.m8520g(interfaceC0192F0);
                Object m8497O2 = c5155q2.m8497O();
                if (m8520g2 || m8497O2 == C5145l.f20694a) {
                    m8497O2 = new C0225d0(interfaceC0192F0);
                    c5155q2.m8525i0(m8497O2);
                }
                C0225d0 c0225d0 = (C0225d0) m8497O2;
                c5155q2.m8536q(false);
                return c0225d0;
            default:
                AbstractC1007U mo2100d = ((InterfaceC0996I) obj2).mo2100d(((C6446a) obj3).f25979a);
                return ((InterfaceC0999L) obj).mo1534l0(mo2100d.f3638m, mo2100d.f3639n, C1119A.f3913m, new C0113E(mo2100d, 21, (C11148B) this.f693o));
        }
    }
}
