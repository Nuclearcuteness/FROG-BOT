package p273f5;

import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p100L4.C2880c2;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p188W.InterfaceC5122Z;
import p293h7.AbstractC7635F;
import p293h7.InterfaceC7631D;

/* renamed from: f5.y1 */
/* loaded from: classes3.dex */
public final class C7316y1 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f30063q;

    /* renamed from: r */
    public final /* synthetic */ int f30064r;

    /* renamed from: s */
    public final /* synthetic */ InterfaceC5122Z f30065s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7316y1(int i8, InterfaceC5122Z interfaceC5122Z, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f30064r = i8;
        this.f30065s = interfaceC5122Z;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C7316y1) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C7316y1(this.f30064r, this.f30065s, interfaceC2717d);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f30063q;
        C0900B c0900b = C0900B.f3255a;
        if (i8 == 0) {
            AbstractC4759u.m7881Y(obj);
            if (!((Boolean) this.f30065s.getValue()).booleanValue()) {
                return c0900b;
            }
            this.f30063q = 1;
            if (AbstractC7635F.m13231l(300L, this) == enumC2975a) {
                return enumC2975a;
            }
        } else {
            if (i8 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC4759u.m7881Y(obj);
        }
        C2880c2 c2880c2 = C2880c2.f10210a;
        C2880c2.m5194v0(this.f30064r);
        return c0900b;
    }
}
