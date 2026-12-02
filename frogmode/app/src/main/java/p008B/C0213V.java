package p008B;

import java.util.WeakHashMap;
import p044F0.InterfaceC0996I;
import p186V6.InterfaceC5045f;
import p188W.C5112U;
import p188W.C5145l;
import p188W.C5155q;
import p195W6.AbstractC5445l;

/* renamed from: B.V */
/* loaded from: classes3.dex */
public final class C0213V extends AbstractC5445l implements InterfaceC5045f {

    /* renamed from: o */
    public static final C0213V f743o = new C0213V(3, 0);

    /* renamed from: p */
    public static final C0213V f744p = new C0213V(3, 1);

    /* renamed from: q */
    public static final C0213V f745q = new C0213V(3, 2);

    /* renamed from: n */
    public final /* synthetic */ int f746n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0213V(int i8, int i9) {
        super(i8);
        this.f746n = i9;
    }

    @Override // p186V6.InterfaceC5045f
    /* renamed from: e */
    public final Object mo360e(Object obj, Object obj2, Object obj3) {
        C5112U c5112u = C5145l.f20694a;
        switch (this.f746n) {
            case 0:
                ((Number) obj2).intValue();
                return Integer.valueOf(((InterfaceC0996I) obj).mo2098U(((Number) obj3).intValue()));
            case 1:
                ((Number) obj2).intValue();
                return Integer.valueOf(((InterfaceC0996I) obj).mo2099W(((Number) obj3).intValue()));
            case 2:
                ((Number) obj2).intValue();
                return Integer.valueOf(((InterfaceC0996I) obj).mo2097O(((Number) obj3).intValue()));
            case 3:
                C5155q c5155q = (C5155q) obj2;
                ((Number) obj3).intValue();
                c5155q.m8506Y(359872873);
                WeakHashMap weakHashMap = C0194G0.f664w;
                C0194G0 m557f = C0222c.m557f(c5155q);
                boolean m8520g = c5155q.m8520g(m557f);
                Object m8497O = c5155q.m8497O();
                if (m8520g || m8497O == c5112u) {
                    m8497O = new C0225d0(m557f.f666b);
                    c5155q.m8525i0(m8497O);
                }
                C0225d0 c0225d0 = (C0225d0) m8497O;
                c5155q.m8536q(false);
                return c0225d0;
            case 4:
                C5155q c5155q2 = (C5155q) obj2;
                ((Number) obj3).intValue();
                c5155q2.m8506Y(359872873);
                WeakHashMap weakHashMap2 = C0194G0.f664w;
                C0194G0 m557f2 = C0222c.m557f(c5155q2);
                boolean m8520g2 = c5155q2.m8520g(m557f2);
                Object m8497O2 = c5155q2.m8497O();
                if (m8520g2 || m8497O2 == c5112u) {
                    m8497O2 = new C0225d0(m557f2.f667c);
                    c5155q2.m8525i0(m8497O2);
                }
                C0225d0 c0225d02 = (C0225d0) m8497O2;
                c5155q2.m8536q(false);
                return c0225d02;
            case 5:
                C5155q c5155q3 = (C5155q) obj2;
                ((Number) obj3).intValue();
                c5155q3.m8506Y(359872873);
                WeakHashMap weakHashMap3 = C0194G0.f664w;
                C0194G0 m557f3 = C0222c.m557f(c5155q3);
                boolean m8520g3 = c5155q3.m8520g(m557f3);
                Object m8497O3 = c5155q3.m8497O();
                if (m8520g3 || m8497O3 == c5112u) {
                    m8497O3 = new C0225d0(m557f3.f669e);
                    c5155q3.m8525i0(m8497O3);
                }
                C0225d0 c0225d03 = (C0225d0) m8497O3;
                c5155q3.m8536q(false);
                return c0225d03;
            default:
                C5155q c5155q4 = (C5155q) obj2;
                ((Number) obj3).intValue();
                c5155q4.m8506Y(359872873);
                WeakHashMap weakHashMap4 = C0194G0.f664w;
                C0194G0 m557f4 = C0222c.m557f(c5155q4);
                boolean m8520g4 = c5155q4.m8520g(m557f4);
                Object m8497O4 = c5155q4.m8497O();
                if (m8520g4 || m8497O4 == c5112u) {
                    m8497O4 = new C0225d0(m557f4.f670f);
                    c5155q4.m8525i0(m8497O4);
                }
                C0225d0 c0225d04 = (C0225d0) m8497O4;
                c5155q4.m8536q(false);
                return c0225d04;
        }
    }
}
