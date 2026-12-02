package p432y;

import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p293h7.InterfaceC7631D;
import p415w.EnumC11677k0;

/* renamed from: y.x0 */
/* loaded from: classes3.dex */
public final class C12049x0 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f50828q;

    /* renamed from: r */
    public final /* synthetic */ C11943C0 f50829r;

    /* renamed from: s */
    public final /* synthetic */ long f50830s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C12049x0(C11943C0 c11943c0, long j8, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f50829r = c11943c0;
        this.f50830s = j8;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C12049x0) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C12049x0(this.f50829r, this.f50830s, interfaceC2717d);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f50828q;
        if (i8 == 0) {
            AbstractC4759u.m7881Y(obj);
            C11959K0 c11959k0 = this.f50829r.f50457O;
            EnumC11677k0 enumC11677k0 = EnumC11677k0.f49444n;
            C12047w0 c12047w0 = new C12047w0(this.f50830s, null);
            this.f50828q = 1;
            if (c11959k0.m19194e(enumC11677k0, c12047w0, this) == enumC2975a) {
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
