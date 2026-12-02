package p150R4;

import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p188W.InterfaceC5122Z;
import p293h7.AbstractC7635F;

/* renamed from: R4.w2 */
/* loaded from: classes3.dex */
public final class C3970w2 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f14603q;

    /* renamed from: r */
    public /* synthetic */ boolean f14604r;

    /* renamed from: s */
    public final /* synthetic */ InterfaceC5122Z f14605s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3970w2(InterfaceC5122Z interfaceC5122Z, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f14605s = interfaceC5122Z;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        Boolean bool = (Boolean) obj;
        bool.booleanValue();
        return ((C3970w2) mo4m((InterfaceC2717d) obj2, bool)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        C3970w2 c3970w2 = new C3970w2(this.f14605s, interfaceC2717d);
        c3970w2.f14604r = ((Boolean) obj).booleanValue();
        return c3970w2;
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f14603q;
        InterfaceC5122Z interfaceC5122Z = this.f14605s;
        if (i8 == 0) {
            AbstractC4759u.m7881Y(obj);
            if (this.f14604r) {
                float f8 = AbstractC3980y2.f14646a;
                interfaceC5122Z.setValue(Boolean.TRUE);
                return C0900B.f3255a;
            }
            this.f14603q = 1;
            if (AbstractC7635F.m13231l(600L, this) == enumC2975a) {
                return enumC2975a;
            }
        } else {
            if (i8 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC4759u.m7881Y(obj);
        }
        float f9 = AbstractC3980y2.f14646a;
        interfaceC5122Z.setValue(Boolean.FALSE);
        return C0900B.f3255a;
    }
}
