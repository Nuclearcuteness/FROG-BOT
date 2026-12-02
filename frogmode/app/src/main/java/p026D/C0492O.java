package p026D;

import p035E.C0686i0;
import p035E.InterfaceC0680f0;
import p041E6.C0900B;
import p044F0.InterfaceC0998K;
import p102L6.EnumC2975a;
import p121O0.C3214b;
import p129P.AbstractC3487a;
import p188W.C5130d0;
import p432y.EnumC11999d0;

/* renamed from: D.O */
/* loaded from: classes3.dex */
public final class C0492O implements InterfaceC0680f0 {

    /* renamed from: a */
    public final /* synthetic */ C0488K f1755a;

    public C0492O(C0488K c0488k) {
        this.f1755a = c0488k;
    }

    @Override // p035E.InterfaceC0680f0
    /* renamed from: a */
    public final int mo975a() {
        long m6332g;
        C0488K c0488k = this.f1755a;
        if (c0488k.m1261g().f1836k == EnumC11999d0.f50656m) {
            InterfaceC0998K interfaceC0998K = c0488k.m1261g().f1839n;
            m6332g = AbstractC3487a.m6332g(interfaceC0998K.mo970k(), interfaceC0998K.mo969d()) & 4294967295L;
        } else {
            InterfaceC0998K interfaceC0998K2 = c0488k.m1261g().f1839n;
            m6332g = AbstractC3487a.m6332g(interfaceC0998K2.mo970k(), interfaceC0998K2.mo969d()) >> 32;
        }
        return (int) m6332g;
    }

    @Override // p035E.InterfaceC0680f0
    /* renamed from: b */
    public final float mo976b() {
        C0488K c0488k = this.f1755a;
        return (((C5130d0) c0488k.f1735b.f1700c).m8389f() * 500) + ((C5130d0) c0488k.f1735b.f1701d).m8389f();
    }

    @Override // p035E.InterfaceC0680f0
    /* renamed from: c */
    public final C3214b mo977c() {
        return new C3214b(-1, -1);
    }

    @Override // p035E.InterfaceC0680f0
    /* renamed from: d */
    public final int mo978d() {
        C0488K c0488k = this.f1755a;
        return (-c0488k.m1261g().f1833h) + c0488k.m1261g().f1837l;
    }

    @Override // p035E.InterfaceC0680f0
    /* renamed from: e */
    public final float mo979e() {
        C0488K c0488k = this.f1755a;
        int m8389f = ((C5130d0) c0488k.f1735b.f1700c).m8389f();
        int m8389f2 = ((C5130d0) c0488k.f1735b.f1701d).m8389f();
        return c0488k.mo962d() ? (m8389f * 500) + m8389f2 + 100 : (m8389f * 500) + m8389f2;
    }

    @Override // p035E.InterfaceC0680f0
    /* renamed from: f */
    public final Object mo980f(int i8, C0686i0 c0686i0) {
        Object m1259i = C0488K.m1259i(this.f1755a, i8, c0686i0);
        return m1259i == EnumC2975a.f10724m ? m1259i : C0900B.f3255a;
    }
}
