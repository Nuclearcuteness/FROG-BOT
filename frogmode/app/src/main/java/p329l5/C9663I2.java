package p329l5;

import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p188W.C5130d0;
import p293h7.InterfaceC7631D;
import p320k5.C9071I4;
import p320k5.C9181U7;

/* renamed from: l5.I2 */
/* loaded from: classes3.dex */
public final class C9663I2 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public final /* synthetic */ C9181U7 f40782q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9663I2(C9181U7 c9181u7, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f40782q = c9181u7;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        C9663I2 c9663i2 = (C9663I2) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj);
        C0900B c0900b = C0900B.f3255a;
        c9663i2.mo5p(c0900b);
        return c0900b;
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C9663I2(this.f40782q, interfaceC2717d);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        AbstractC4759u.m7881Y(obj);
        C9071I4 c9071i4 = this.f40782q.f38641c;
        int m8389f = c9071i4.f38008p.m8389f() + 1;
        C5130d0 c5130d0 = c9071i4.f38008p;
        c5130d0.m8390g(m8389f);
        c9071i4.f37995c.edit().putInt("spins", c5130d0.m8389f()).apply();
        return C0900B.f3255a;
    }
}
