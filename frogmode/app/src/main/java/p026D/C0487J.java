package p026D;

import p041E6.C0900B;
import p062H0.C1351G;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p188W.C5130d0;
import p432y.InterfaceC12023l0;

/* renamed from: D.J */
/* loaded from: classes3.dex */
public final class C0487J extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public final /* synthetic */ C0488K f1731q;

    /* renamed from: r */
    public final /* synthetic */ int f1732r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0487J(C0488K c0488k, int i8, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f1731q = c0488k;
        this.f1732r = i8;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        C0487J c0487j = (C0487J) mo4m((InterfaceC2717d) obj2, (InterfaceC12023l0) obj);
        C0900B c0900b = C0900B.f3255a;
        c0487j.mo5p(c0900b);
        return c0900b;
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C0487J(this.f1731q, this.f1732r, interfaceC2717d);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        AbstractC4759u.m7881Y(obj);
        C0488K c0488k = this.f1731q;
        C0478A c0478a = c0488k.f1735b;
        int m8389f = ((C5130d0) c0478a.f1700c).m8389f();
        int i8 = this.f1732r;
        if (m8389f != i8 || ((C5130d0) c0478a.f1701d).m8389f() != 0) {
            c0488k.f1744k.m10237f();
        }
        c0478a.m1214f(i8, 0);
        c0478a.f1698a = null;
        C1351G c1351g = c0488k.f1741h;
        if (c1351g != null) {
            c1351g.m2871k();
        }
        return C0900B.f3255a;
    }
}
