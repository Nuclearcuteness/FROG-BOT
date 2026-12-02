package p162T;

import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p293h7.InterfaceC7631D;
import p407v.C11363c;

/* renamed from: T.a1 */
/* loaded from: classes3.dex */
public final class C4331a1 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f16479q;

    /* renamed from: r */
    public final /* synthetic */ C11363c f16480r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4331a1(C11363c c11363c, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f16480r = c11363c;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C4331a1) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C4331a1(this.f16480r, interfaceC2717d);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f16479q;
        if (i8 == 0) {
            AbstractC4759u.m7881Y(obj);
            Float f8 = new Float(0.0f);
            this.f16479q = 1;
            if (C11363c.m18566c(this.f16480r, f8, null, null, this, 14) == enumC2975a) {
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
