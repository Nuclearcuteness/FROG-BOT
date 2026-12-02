package p150R4;

import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p188W.InterfaceC5113U0;
import p241b7.AbstractC6437i;
import p293h7.InterfaceC7631D;
import p407v.AbstractC11365d;
import p415w.C11633D0;

/* renamed from: R4.E2 */
/* loaded from: classes3.dex */
public final class C3773E2 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f13659q;

    /* renamed from: r */
    public final /* synthetic */ C11633D0 f13660r;

    /* renamed from: s */
    public final /* synthetic */ InterfaceC5113U0 f13661s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3773E2(C11633D0 c11633d0, InterfaceC5113U0 interfaceC5113U0, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f13660r = c11633d0;
        this.f13661s = interfaceC5113U0;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C3773E2) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C3773E2(this.f13660r, this.f13661s, interfaceC2717d);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f13659q;
        if (i8 == 0) {
            AbstractC4759u.m7881Y(obj);
            float floatValue = ((Number) this.f13661s.getValue()).floatValue();
            this.f13659q = 1;
            if (AbstractC6437i.m11047w(this.f13660r, floatValue, AbstractC11365d.m18586q(0.0f, 0.0f, 7, null), this) == enumC2975a) {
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
