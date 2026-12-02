package p300i5;

import p041E6.C0900B;
import p041E6.C0907f;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p170U.C4624k;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p188W.InterfaceC5122Z;
import p293h7.InterfaceC7631D;

/* renamed from: i5.N7 */
/* loaded from: classes3.dex */
public final class C7932N7 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f33109q;

    /* renamed from: r */
    public final /* synthetic */ C7893J8 f33110r;

    /* renamed from: s */
    public final /* synthetic */ InterfaceC5122Z f33111s;

    /* renamed from: t */
    public final /* synthetic */ InterfaceC5122Z f33112t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7932N7(C7893J8 c7893j8, InterfaceC5122Z interfaceC5122Z, InterfaceC5122Z interfaceC5122Z2, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f33110r = c7893j8;
        this.f33111s = interfaceC5122Z;
        this.f33112t = interfaceC5122Z2;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        ((C7932N7) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
        return EnumC2975a.f10724m;
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C7932N7(this.f33110r, this.f33111s, this.f33112t, interfaceC2717d);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f33109q;
        if (i8 == 0) {
            AbstractC4759u.m7881Y(obj);
            C7893J8 c7893j8 = this.f33110r;
            C4624k c4624k = new C4624k(c7893j8, this.f33111s, this.f33112t, 2);
            this.f33109q = 1;
            if (c7893j8.f32571N.f40063m.mo5838b(c4624k, this) == enumC2975a) {
                return enumC2975a;
            }
        } else {
            if (i8 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC4759u.m7881Y(obj);
        }
        throw new C0907f();
    }
}
