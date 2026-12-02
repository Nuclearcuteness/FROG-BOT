package p300i5;

import p041E6.C0900B;
import p186V6.InterfaceC5042c;
import p186V6.InterfaceC5044e;
import p188W.AbstractC5157r;
import p188W.C5145l;
import p188W.C5155q;
import p188W.InterfaceC5122Z;

/* renamed from: i5.e4 */
/* loaded from: classes3.dex */
public final class C8085e4 implements InterfaceC5044e {

    /* renamed from: m */
    public final /* synthetic */ boolean f34193m;

    /* renamed from: n */
    public final /* synthetic */ boolean f34194n;

    /* renamed from: o */
    public final /* synthetic */ InterfaceC5122Z f34195o;

    /* renamed from: p */
    public final /* synthetic */ InterfaceC5122Z f34196p;

    /* renamed from: q */
    public final /* synthetic */ InterfaceC5122Z f34197q;

    /* renamed from: r */
    public final /* synthetic */ InterfaceC5122Z f34198r;

    public C8085e4(boolean z8, boolean z9, InterfaceC5122Z interfaceC5122Z, InterfaceC5122Z interfaceC5122Z2, InterfaceC5122Z interfaceC5122Z3, InterfaceC5122Z interfaceC5122Z4) {
        this.f34193m = z8;
        this.f34194n = z9;
        this.f34195o = interfaceC5122Z;
        this.f34196p = interfaceC5122Z2;
        this.f34197q = interfaceC5122Z3;
        this.f34198r = interfaceC5122Z4;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        C5155q c5155q = (C5155q) obj;
        int intValue = ((Number) obj2).intValue() & 3;
        C0900B c0900b = C0900B.f3255a;
        if (intValue == 2 && c5155q.m8487E()) {
            c5155q.m8500S();
            return c0900b;
        }
        c5155q.m8506Y(-1224400529);
        boolean m8522h = c5155q.m8522h(this.f34193m) | c5155q.m8522h(this.f34194n);
        InterfaceC5122Z interfaceC5122Z = this.f34195o;
        boolean m8520g = m8522h | c5155q.m8520g(interfaceC5122Z);
        InterfaceC5122Z interfaceC5122Z2 = this.f34196p;
        boolean m8520g2 = m8520g | c5155q.m8520g(interfaceC5122Z2);
        InterfaceC5122Z interfaceC5122Z3 = this.f34197q;
        boolean m8520g3 = m8520g2 | c5155q.m8520g(interfaceC5122Z3);
        InterfaceC5122Z interfaceC5122Z4 = this.f34198r;
        boolean m8520g4 = m8520g3 | c5155q.m8520g(interfaceC5122Z4);
        Object m8497O = c5155q.m8497O();
        if (m8520g4 || m8497O == C5145l.f20694a) {
            m8497O = new C8075d4(this.f34193m, this.f34194n, interfaceC5122Z, interfaceC5122Z2, interfaceC5122Z3, interfaceC5122Z4, 0);
            c5155q.m8525i0(m8497O);
        }
        c5155q.m8536q(false);
        AbstractC5157r.m8576c(c0900b, (InterfaceC5042c) m8497O, c5155q);
        return c0900b;
    }
}
