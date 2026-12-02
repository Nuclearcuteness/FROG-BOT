package p150R4;

import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p293h7.InterfaceC7631D;
import p407v.C11363c;
import p407v.C11368e0;

/* renamed from: R4.L1 */
/* loaded from: classes3.dex */
public final class C3800L1 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f13764q;

    /* renamed from: r */
    public final /* synthetic */ C11363c f13765r;

    /* renamed from: s */
    public final /* synthetic */ boolean f13766s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3800L1(InterfaceC2717d interfaceC2717d, C11363c c11363c, boolean z8) {
        super(2, interfaceC2717d);
        this.f13765r = c11363c;
        this.f13766s = z8;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C3800L1) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C3800L1(interfaceC2717d, this.f13765r, this.f13766s);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f13764q;
        if (i8 == 0) {
            AbstractC4759u.m7881Y(obj);
            Float f8 = new Float(this.f13766s ? 1.0f : 0.0f);
            C11368e0 c11368e0 = AbstractC3812O1.f13821g;
            this.f13764q = 1;
            if (C11363c.m18566c(this.f13765r, f8, c11368e0, null, this, 12) == enumC2975a) {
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
