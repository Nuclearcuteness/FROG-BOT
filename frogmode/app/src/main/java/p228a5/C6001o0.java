package p228a5;

import p041E6.C0900B;
import p141Q4.C3679c;
import p150R4.AbstractC3780G1;
import p150R4.AbstractC3853Z;
import p186V6.InterfaceC5044e;
import p188W.C5155q;
import p188W.InterfaceC5122Z;
import p261e0.AbstractC6929b;
import p261e0.C6928a;

/* renamed from: a5.o0 */
/* loaded from: classes3.dex */
public final class C6001o0 implements InterfaceC5044e {

    /* renamed from: m */
    public final /* synthetic */ int f23817m;

    /* renamed from: n */
    public final /* synthetic */ C3679c f23818n;

    /* renamed from: o */
    public final /* synthetic */ boolean f23819o;

    /* renamed from: p */
    public final /* synthetic */ InterfaceC5122Z f23820p;

    /* renamed from: q */
    public final /* synthetic */ InterfaceC5122Z f23821q;

    public /* synthetic */ C6001o0(C3679c c3679c, boolean z8, InterfaceC5122Z interfaceC5122Z, InterfaceC5122Z interfaceC5122Z2, int i8) {
        this.f23817m = i8;
        this.f23818n = c3679c;
        this.f23819o = z8;
        this.f23820p = interfaceC5122Z;
        this.f23821q = interfaceC5122Z2;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        switch (this.f23817m) {
            case 0:
                C5155q c5155q = (C5155q) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c5155q.m8487E()) {
                    c5155q.m8500S();
                } else {
                    c5155q.m8506Y(1935669425);
                    C6928a m12224b = (this.f23818n.m6847i() || !this.f23819o) ? null : AbstractC6929b.m12224b(-2015731615, new C5999n0(this.f23820p, this.f23821q, 0), c5155q);
                    c5155q.m8536q(false);
                    AbstractC3780G1.m6999O("My List", null, null, null, m12224b, null, c5155q, 6, 46);
                }
                break;
            default:
                C5155q c5155q2 = (C5155q) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c5155q2.m8487E()) {
                    c5155q2.m8500S();
                } else {
                    C3679c c3679c = this.f23818n;
                    boolean m6847i = c3679c.m6847i();
                    boolean z8 = this.f23819o;
                    if (!m6847i || !z8) {
                        AbstractC3853Z.m7069b(false, AbstractC6929b.m12224b(882460160, new C6001o0(c3679c, z8, this.f23820p, this.f23821q, 0), c5155q2), c5155q2, 48, 1);
                    }
                }
                break;
        }
        return C0900B.f3255a;
    }
}
