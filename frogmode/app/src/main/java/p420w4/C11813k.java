package p420w4;

import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p239b5.C6349A0;
import p293h7.InterfaceC7631D;
import p322k7.C9528m0;

/* renamed from: w4.k */
/* loaded from: classes3.dex */
public final class C11813k extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public final /* synthetic */ boolean f50046q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C11813k(boolean z8, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f50046q = z8;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        C11813k c11813k = (C11813k) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj);
        C0900B c0900b = C0900B.f3255a;
        c11813k.mo5p(c0900b);
        return c0900b;
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C11813k(this.f50046q, interfaceC2717d);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        AbstractC4759u.m7881Y(obj);
        if (this.f50046q) {
            C9528m0 c9528m0 = C6349A0.f25655d;
            Boolean bool = Boolean.TRUE;
            c9528m0.getClass();
            c9528m0.m15773k(null, bool);
        }
        return C0900B.f3255a;
    }
}
