package p141Q4;

import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5044e;
import p188W.C5130d0;
import p188W.InterfaceC5122Z;
import p293h7.InterfaceC7631D;

/* renamed from: Q4.B */
/* loaded from: classes.dex */
public final class C3661B extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public final /* synthetic */ C3702z f13286q;

    /* renamed from: r */
    public final /* synthetic */ C5130d0 f13287r;

    /* renamed from: s */
    public final /* synthetic */ InterfaceC5122Z f13288s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3661B(C3702z c3702z, C5130d0 c5130d0, InterfaceC5122Z interfaceC5122Z, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f13286q = c3702z;
        this.f13287r = c5130d0;
        this.f13288s = interfaceC5122Z;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        C3661B c3661b = (C3661B) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj);
        C0900B c0900b = C0900B.f3255a;
        c3661b.mo5p(c0900b);
        return c0900b;
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C3661B(this.f13286q, this.f13287r, this.f13288s, interfaceC2717d);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        AbstractC4759u.m7881Y(obj);
        C3702z c3702z = this.f13286q;
        int m8389f = c3702z.f13429a.m8389f();
        C5130d0 c5130d0 = this.f13287r;
        int m8389f2 = c5130d0.m8389f();
        C0900B c0900b = C0900B.f3255a;
        if (m8389f == m8389f2) {
            return c0900b;
        }
        c5130d0.m8390g(c3702z.f13429a.m8389f());
        ((InterfaceC5040a) this.f13288s.getValue()).mo15a();
        return c0900b;
    }
}
