package p184V4;

import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p293h7.InterfaceC7631D;

/* renamed from: V4.z */
/* loaded from: classes3.dex */
public final class C5034z extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f20435q;

    /* renamed from: r */
    public final /* synthetic */ C4902B f20436r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5034z(C4902B c4902b, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f20436r = c4902b;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C5034z) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C5034z(this.f20436r, interfaceC2717d);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f20435q;
        if (i8 == 0) {
            AbstractC4759u.m7881Y(obj);
            C4902B c4902b = this.f20436r;
            Float f8 = new Float(0.0f);
            this.f20435q = 1;
            if (c4902b.f19627h.m18568e(this, f8) == enumC2975a) {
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
