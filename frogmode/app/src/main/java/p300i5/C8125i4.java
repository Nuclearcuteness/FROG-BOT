package p300i5;

import java.util.List;
import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5042c;
import p186V6.InterfaceC5044e;
import p188W.C5130d0;
import p188W.InterfaceC5122Z;
import p293h7.InterfaceC7631D;

/* renamed from: i5.i4 */
/* loaded from: classes3.dex */
public final class C8125i4 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public final /* synthetic */ InterfaceC5122Z f34542q;

    /* renamed from: r */
    public final /* synthetic */ C5130d0 f34543r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8125i4(InterfaceC5122Z interfaceC5122Z, C5130d0 c5130d0, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f34542q = interfaceC5122Z;
        this.f34543r = c5130d0;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        C8125i4 c8125i4 = (C8125i4) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj);
        C0900B c0900b = C0900B.f3255a;
        c8125i4.mo5p(c0900b);
        return c0900b;
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C8125i4(this.f34542q, this.f34543r, interfaceC2717d);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        AbstractC4759u.m7881Y(obj);
        List list = AbstractC8276x5.f35673a;
        InterfaceC5042c interfaceC5042c = (InterfaceC5042c) this.f34542q.getValue();
        if (interfaceC5042c != null) {
            int m8389f = this.f34543r.m8389f();
            interfaceC5042c.mo350c(Boolean.valueOf(m8389f == 3 || m8389f == 4));
        }
        return C0900B.f3255a;
    }
}
