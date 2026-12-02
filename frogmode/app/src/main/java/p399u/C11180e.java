package p399u;

import p008B.C0247o0;
import p041E6.C0900B;
import p186V6.InterfaceC5042c;
import p186V6.InterfaceC5045f;
import p188W.AbstractC5157r;
import p188W.C5112U;
import p188W.C5145l;
import p188W.C5155q;
import p195W6.AbstractC5444k;
import p195W6.AbstractC5445l;
import p261e0.C6928a;
import p277g0.C7365r;
import p384s.C10846z;

/* renamed from: u.e */
/* loaded from: classes.dex */
public final class C11180e extends AbstractC5445l implements InterfaceC5045f {

    /* renamed from: n */
    public final /* synthetic */ C7365r f47557n;

    /* renamed from: o */
    public final /* synthetic */ Object f47558o;

    /* renamed from: p */
    public final /* synthetic */ C11191n f47559p;

    /* renamed from: q */
    public final /* synthetic */ C6928a f47560q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C11180e(C7365r c7365r, Object obj, C11191n c11191n, C6928a c6928a) {
        super(3);
        this.f47557n = c7365r;
        this.f47558o = obj;
        this.f47559p = c11191n;
        this.f47560q = c6928a;
    }

    @Override // p186V6.InterfaceC5045f
    /* renamed from: e */
    public final Object mo360e(Object obj, Object obj2, Object obj3) {
        InterfaceC11202y interfaceC11202y = (InterfaceC11202y) obj;
        C5155q c5155q = (C5155q) obj2;
        int intValue = ((Number) obj3).intValue();
        if ((intValue & 6) == 0) {
            intValue |= (intValue & 8) == 0 ? c5155q.m8520g(interfaceC11202y) : c5155q.m8524i(interfaceC11202y) ? 4 : 2;
        }
        if ((intValue & 19) == 18 && c5155q.m8487E()) {
            c5155q.m8500S();
        } else {
            C7365r c7365r = this.f47557n;
            boolean m8520g = c5155q.m8520g(c7365r);
            Object obj4 = this.f47558o;
            boolean m8524i = m8520g | c5155q.m8524i(obj4);
            C11191n c11191n = this.f47559p;
            boolean m8524i2 = m8524i | c5155q.m8524i(c11191n);
            Object m8497O = c5155q.m8497O();
            C5112U c5112u = C5145l.f20694a;
            if (m8524i2 || m8497O == c5112u) {
                m8497O = new C0247o0(c7365r, obj4, c11191n, 6);
                c5155q.m8525i0(m8497O);
            }
            AbstractC5157r.m8576c(interfaceC11202y, (InterfaceC5042c) m8497O, c5155q);
            C10846z c10846z = c11191n.f47590d;
            AbstractC5444k.m9026f(interfaceC11202y, "null cannot be cast to non-null type androidx.compose.animation.AnimatedVisibilityScopeImpl");
            c10846z.m17470i(obj4, ((C11203z) interfaceC11202y).f47641a);
            Object m8497O2 = c5155q.m8497O();
            if (m8497O2 == c5112u) {
                m8497O2 = new C11187j();
                c5155q.m8525i0(m8497O2);
            }
            this.f47560q.mo358l((C11187j) m8497O2, obj4, c5155q, 0);
        }
        return C0900B.f3255a;
    }
}
