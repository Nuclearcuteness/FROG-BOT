package p017C;

import p035E.C0686i0;
import p035E.InterfaceC0680f0;
import p041E6.C0900B;
import p043F.AbstractC0954J;
import p043F.AbstractC0959O;
import p043F.C0966e;
import p044F0.InterfaceC0998K;
import p102L6.EnumC2975a;
import p121O0.C3214b;
import p129P.AbstractC3487a;
import p188W.C5128c0;
import p188W.C5130d0;
import p213Y6.AbstractC5779a;
import p432y.EnumC11999d0;
import p432y.InterfaceC11945D0;

/* renamed from: C.e */
/* loaded from: classes.dex */
public final class C0405e implements InterfaceC0680f0 {

    /* renamed from: a */
    public final /* synthetic */ int f1397a;

    /* renamed from: b */
    public final /* synthetic */ boolean f1398b;

    /* renamed from: c */
    public final /* synthetic */ InterfaceC11945D0 f1399c;

    public /* synthetic */ C0405e(InterfaceC11945D0 interfaceC11945D0, boolean z8, int i8) {
        this.f1397a = i8;
        this.f1399c = interfaceC11945D0;
        this.f1398b = z8;
    }

    @Override // p035E.InterfaceC0680f0
    /* renamed from: a */
    public final int mo975a() {
        long m6332g;
        switch (this.f1397a) {
            case 0:
                C0396I c0396i = (C0396I) this.f1399c;
                if (c0396i.m966h().f1491n == EnumC11999d0.f50656m) {
                    InterfaceC0998K interfaceC0998K = c0396i.m966h().f1494q;
                    m6332g = AbstractC3487a.m6332g(interfaceC0998K.mo970k(), interfaceC0998K.mo969d()) & 4294967295L;
                } else {
                    InterfaceC0998K interfaceC0998K2 = c0396i.m966h().f1494q;
                    m6332g = AbstractC3487a.m6332g(interfaceC0998K2.mo970k(), interfaceC0998K2.mo969d()) >> 32;
                }
                return (int) m6332g;
            default:
                C0966e c0966e = (C0966e) this.f1399c;
                return (int) (c0966e.m2051k().f3402e == EnumC11999d0.f50656m ? c0966e.m2051k().m2043a() & 4294967295L : c0966e.m2051k().m2043a() >> 32);
        }
    }

    @Override // p035E.InterfaceC0680f0
    /* renamed from: b */
    public final float mo976b() {
        switch (this.f1397a) {
            case 0:
                C0396I c0396i = (C0396I) this.f1399c;
                return (((C5130d0) c0396i.f1344d.f1003b).m8389f() * 500) + ((C5130d0) c0396i.f1344d.f1004c).m8389f();
            default:
                C0966e c0966e = (C0966e) this.f1399c;
                return AbstractC5779a.m9571N(((C5128c0) c0966e.f3444c.f3312d).m8386f() * c0966e.m2054n()) + (c0966e.m2050j() * c0966e.m2054n());
        }
    }

    @Override // p035E.InterfaceC0680f0
    /* renamed from: c */
    public final C3214b mo977c() {
        switch (this.f1397a) {
            case 0:
                return this.f1398b ? new C3214b(-1, 1) : new C3214b(1, -1);
            default:
                boolean z8 = this.f1398b;
                C0966e c0966e = (C0966e) this.f1399c;
                return z8 ? new C3214b(c0966e.mo2052l(), 1) : new C3214b(1, c0966e.mo2052l());
        }
    }

    @Override // p035E.InterfaceC0680f0
    /* renamed from: d */
    public final int mo978d() {
        switch (this.f1397a) {
            case 0:
                C0396I c0396i = (C0396I) this.f1399c;
                return (-c0396i.m966h().f1488k) + c0396i.m966h().f1492o;
            default:
                C0966e c0966e = (C0966e) this.f1399c;
                return (-c0966e.m2051k().f3403f) + c0966e.m2051k().f3401d;
        }
    }

    @Override // p035E.InterfaceC0680f0
    /* renamed from: e */
    public final float mo979e() {
        switch (this.f1397a) {
            case 0:
                C0396I c0396i = (C0396I) this.f1399c;
                int m8389f = ((C5130d0) c0396i.f1344d.f1003b).m8389f();
                int m8389f2 = ((C5130d0) c0396i.f1344d.f1004c).m8389f();
                return c0396i.mo962d() ? (m8389f * 500) + m8389f2 + 100 : (m8389f * 500) + m8389f2;
            default:
                C0966e c0966e = (C0966e) this.f1399c;
                return AbstractC0959O.m2059a(c0966e.m2051k(), c0966e.mo2052l());
        }
    }

    @Override // p035E.InterfaceC0680f0
    /* renamed from: f */
    public final Object mo980f(int i8, C0686i0 c0686i0) {
        switch (this.f1397a) {
            case 0:
                Object m958j = C0396I.m958j(i8, (C0396I) this.f1399c, c0686i0);
                if (m958j != EnumC2975a.f10724m) {
                    break;
                }
                break;
            default:
                Object m2046t = AbstractC0954J.m2046t((C0966e) this.f1399c, i8, c0686i0);
                if (m2046t != EnumC2975a.f10724m) {
                    break;
                }
                break;
        }
        return C0900B.f3255a;
    }
}
