package p300i5;

import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p188W.InterfaceC5122Z;
import p293h7.AbstractC7635F;
import p293h7.InterfaceC7631D;

/* renamed from: i5.L7 */
/* loaded from: classes3.dex */
public final class C7912L7 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f32793q;

    /* renamed from: r */
    public final /* synthetic */ InterfaceC5122Z f32794r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7912L7(InterfaceC5122Z interfaceC5122Z, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f32794r = interfaceC5122Z;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C7912L7) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C7912L7(this.f32794r, interfaceC2717d);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f32793q;
        if (i8 == 0) {
            AbstractC4759u.m7881Y(obj);
            this.f32793q = 1;
            if (AbstractC7635F.m13231l(1500L, this) == enumC2975a) {
                return enumC2975a;
            }
        } else {
            if (i8 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC4759u.m7881Y(obj);
        }
        float f8 = AbstractC7985T7.f33415a;
        this.f32794r.setValue(Boolean.TRUE);
        return C0900B.f3255a;
    }
}
