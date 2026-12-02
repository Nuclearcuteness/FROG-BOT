package p329l5;

import p041E6.C0900B;
import p043F.C0966e;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p293h7.InterfaceC7631D;
import p407v.AbstractC11365d;

/* renamed from: l5.z6 */
/* loaded from: classes3.dex */
public final class C10057z6 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f43167q;

    /* renamed from: r */
    public final /* synthetic */ C0966e f43168r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C10057z6(C0966e c0966e, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f43168r = c0966e;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C10057z6) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C10057z6(this.f43168r, interfaceC2717d);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        Object m2047f;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f43167q;
        if (i8 == 0) {
            AbstractC4759u.m7881Y(obj);
            C0966e c0966e = this.f43168r;
            int m2050j = c0966e.m2050j() - 1;
            this.f43167q = 1;
            m2047f = c0966e.m2047f(m2050j, AbstractC11365d.m18586q(0.0f, 0.0f, 7, null), this);
            if (m2047f == enumC2975a) {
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
