package p154S;

import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p293h7.InterfaceC7631D;
import p407v.AbstractC11323A;
import p407v.AbstractC11365d;
import p407v.C11326B0;
import p407v.C11363c;

/* renamed from: S.k */
/* loaded from: classes3.dex */
public final class C4018k extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f14757q;

    /* renamed from: r */
    public final /* synthetic */ C4023p f14758r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4018k(C4023p c4023p, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f14758r = c4023p;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C4018k) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C4018k(this.f14758r, interfaceC2717d);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f14757q;
        if (i8 == 0) {
            AbstractC4759u.m7881Y(obj);
            C11363c c11363c = this.f14758r.f14773g;
            Float f8 = new Float(1.0f);
            C11326B0 m18587r = AbstractC11365d.m18587r(225, 0, AbstractC11323A.f48058a, 2);
            this.f14757q = 1;
            if (C11363c.m18566c(c11363c, f8, m18587r, null, this, 12) == enumC2975a) {
                return enumC2975a;
            }
        } else {
            if (i8 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC4759u.m7881Y(obj);
        }
        return C0900B.f3255a;
    }
}
