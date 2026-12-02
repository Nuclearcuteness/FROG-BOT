package p300i5;

import java.util.List;
import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p109M4.C3057n0;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p188W.C5136g0;
import p293h7.AbstractC7635F;
import p293h7.InterfaceC7631D;
import p396t3.C11122w;

/* renamed from: i5.V4 */
/* loaded from: classes3.dex */
public final class C8000V4 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f33549q;

    /* renamed from: r */
    public final /* synthetic */ C5136g0 f33550r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8000V4(C5136g0 c5136g0, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f33550r = c5136g0;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C8000V4) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C8000V4(this.f33550r, interfaceC2717d);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f33549q;
        C5136g0 c5136g0 = this.f33550r;
        if (i8 == 0) {
            AbstractC4759u.m7881Y(obj);
            List list = AbstractC8276x5.f35673a;
            if (((C11122w) c5136g0.getValue()) == null) {
                this.f33549q = 1;
                if (AbstractC7635F.m13231l(5000L, this) == enumC2975a) {
                    return enumC2975a;
                }
            }
            return C0900B.f3255a;
        }
        if (i8 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        AbstractC4759u.m7881Y(obj);
        List list2 = AbstractC8276x5.f35673a;
        if (((C11122w) c5136g0.getValue()) == null) {
            C3057n0.f11008a.m5415e("PlayerSurface controller still null after 5000ms");
        }
        return C0900B.f3255a;
    }
}
