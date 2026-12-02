package p188W;

import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p293h7.InterfaceC7631D;

/* renamed from: W.M0 */
/* loaded from: classes.dex */
public final class C5098M0 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f20599q;

    /* renamed from: r */
    public /* synthetic */ Object f20600r;

    /* renamed from: s */
    public final /* synthetic */ InterfaceC5044e f20601s;

    /* renamed from: t */
    public final /* synthetic */ InterfaceC5122Z f20602t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5098M0(InterfaceC5044e interfaceC5044e, InterfaceC5122Z interfaceC5122Z, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f20601s = interfaceC5044e;
        this.f20602t = interfaceC5122Z;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C5098M0) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        C5098M0 c5098m0 = new C5098M0(this.f20601s, this.f20602t, interfaceC2717d);
        c5098m0.f20600r = obj;
        return c5098m0;
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f20599q;
        if (i8 == 0) {
            AbstractC4759u.m7881Y(obj);
            C5146l0 c5146l0 = new C5146l0(this.f20602t, ((InterfaceC7631D) this.f20600r).mo3532l());
            this.f20599q = 1;
            if (this.f20601s.mo3i(c5146l0, this) == enumC2975a) {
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
