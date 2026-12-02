package p078J;

import androidx.compose.foundation.gestures.AbstractC6072a;
import p000A.C0013n;
import p008B.C0208P;
import p041E6.C0900B;
import p070I0.AbstractC1652w0;
import p162T.C4231D2;
import p162T.C4266K2;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5042c;
import p186V6.InterfaceC5045f;
import p188W.AbstractC5157r;
import p188W.C5145l;
import p188W.C5155q;
import p188W.InterfaceC5122Z;
import p195W6.AbstractC5445l;
import p244c1.EnumC6458m;
import p266e7.AbstractC7049p;
import p295i0.C7735n;
import p295i0.InterfaceC7738q;
import p424x.AbstractC11883n;
import p424x.C11870a;
import p432y.C12034q;
import p432y.EnumC11999d0;
import p432y.InterfaceC11945D0;

/* renamed from: J.L0 */
/* loaded from: classes3.dex */
public final class C1817L0 extends AbstractC5445l implements InterfaceC5045f {

    /* renamed from: n */
    public final /* synthetic */ int f6514n = 1;

    /* renamed from: o */
    public final /* synthetic */ Object f6515o;

    /* renamed from: p */
    public final /* synthetic */ boolean f6516p;

    /* renamed from: q */
    public final /* synthetic */ Object f6517q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1817L0(C0013n c0013n, C4231D2 c4231d2, boolean z8) {
        super(3);
        this.f6515o = c0013n;
        this.f6517q = c4231d2;
        this.f6516p = z8;
    }

    /* JADX WARN: Type inference failed for: r5v4, types: [V6.a, W6.l] */
    @Override // p186V6.InterfaceC5045f
    /* renamed from: e */
    public final Object mo360e(Object obj, Object obj2, Object obj3) {
        switch (this.f6514n) {
            case 0:
                C5155q c5155q = (C5155q) obj2;
                ((Number) obj3).intValue();
                c5155q.m8506Y(805428266);
                boolean z8 = c5155q.m8530l(AbstractC1652w0.f5732l) == EnumC6458m.f26000n;
                C1821N0 c1821n0 = (C1821N0) this.f6517q;
                boolean z9 = ((EnumC11999d0) c1821n0.f6528e.getValue()) == EnumC11999d0.f50656m || !z8;
                boolean m8520g = c5155q.m8520g(c1821n0);
                Object m8497O = c5155q.m8497O();
                Object obj4 = C5145l.f20694a;
                if (m8520g || m8497O == obj4) {
                    m8497O = new C0208P(13, c1821n0);
                    c5155q.m8525i0(m8497O);
                }
                InterfaceC5122Z m8571Z = AbstractC5157r.m8571Z((InterfaceC5042c) m8497O, c5155q);
                Object m8497O2 = c5155q.m8497O();
                if (m8497O2 == obj4) {
                    Object c12034q = new C12034q(new C1867l(3, m8571Z));
                    c5155q.m8525i0(c12034q);
                    m8497O2 = c12034q;
                }
                InterfaceC11945D0 interfaceC11945D0 = (InterfaceC11945D0) m8497O2;
                boolean m8520g2 = c5155q.m8520g(interfaceC11945D0) | c5155q.m8520g(c1821n0);
                Object m8497O3 = c5155q.m8497O();
                if (m8520g2 || m8497O3 == obj4) {
                    m8497O3 = new C1815K0(interfaceC11945D0, c1821n0);
                    c5155q.m8525i0(m8497O3);
                }
                InterfaceC7738q m10188b = AbstractC6072a.m10188b(C7735n.f31624m, (C1815K0) m8497O3, (EnumC11999d0) c1821n0.f6528e.getValue(), null, this.f6516p && c1821n0.f6525b.m8386f() != 0.0f, z9, null, (C0013n) this.f6515o, null);
                c5155q.m8536q(false);
                return m10188b;
            case 1:
                ((Number) obj3).intValue();
                C4266K2.f16088a.m7410a((C0013n) this.f6515o, null, (C4231D2) this.f6517q, this.f6516p, 0L, (C5155q) obj2, 196608);
                return C0900B.f3255a;
            default:
                C11870a c11870a = (C11870a) obj;
                C5155q c5155q2 = (C5155q) obj2;
                int intValue = ((Number) obj3).intValue();
                if ((intValue & 6) == 0) {
                    intValue |= c5155q2.m8520g(c11870a) ? 4 : 2;
                }
                if ((intValue & 19) == 18 && c5155q2.m8487E()) {
                    c5155q2.m8500S();
                } else {
                    String str = (String) ((C1877q) this.f6517q).mo3i(c5155q2, 0);
                    if (AbstractC7049p.m12354c1(str)) {
                        throw new IllegalStateException("Label must not be blank");
                    }
                    AbstractC11883n.m19062b(str, this.f6516p, c11870a, (AbstractC5445l) this.f6515o, c5155q2, (intValue << 6) & 896);
                }
                return C0900B.f3255a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public C1817L0(C1877q c1877q, boolean z8, InterfaceC5040a interfaceC5040a) {
        super(3);
        this.f6517q = c1877q;
        this.f6516p = z8;
        this.f6515o = (AbstractC5445l) interfaceC5040a;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1817L0(C1821N0 c1821n0, boolean z8, C0013n c0013n) {
        super(3);
        this.f6517q = c1821n0;
        this.f6516p = z8;
        this.f6515o = c0013n;
    }
}
