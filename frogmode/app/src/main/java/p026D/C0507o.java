package p026D;

import p008B.C0236j;
import p035E.AbstractC0653J;
import p035E.C0698o0;
import p186V6.InterfaceC5042c;
import p261e0.C6928a;

/* renamed from: D.o */
/* loaded from: classes3.dex */
public final class C0507o extends AbstractC0653J {

    /* renamed from: b */
    public final C0483F f1792b = new C0483F(this);

    /* renamed from: c */
    public final C0698o0 f1793c = new C0698o0();

    /* renamed from: d */
    public boolean f1794d;

    public C0507o(InterfaceC5042c interfaceC5042c) {
        interfaceC5042c.mo350c(this);
    }

    @Override // p035E.AbstractC0653J
    /* renamed from: m */
    public final C0698o0 mo989m() {
        return this.f1793c;
    }

    /* renamed from: q */
    public final void m1268q(Object obj, InterfaceC5042c interfaceC5042c, String str, C6928a c6928a) {
        int i8 = 0;
        this.f1793c.m1559a(1, new C0502j(obj != null ? new C0504l(0, obj) : null, interfaceC5042c != null ? new C0236j(1, interfaceC5042c) : C0503k.f1783o, new C0505m(str, i8), new C6928a(new C0506n(i8, c6928a), true, -34608120)));
        if (interfaceC5042c != null) {
            this.f1794d = true;
        }
    }

    /* renamed from: r */
    public final void m1269r(int i8, InterfaceC5042c interfaceC5042c, InterfaceC5042c interfaceC5042c2, C6928a c6928a) {
        this.f1793c.m1559a(i8, new C0502j(interfaceC5042c, C0503k.f1783o, interfaceC5042c2, c6928a));
    }
}
