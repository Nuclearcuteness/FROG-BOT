package p432y;

import p004A3.C0140n;
import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p195W6.C5454u;
import p407v.AbstractC11365d;
import p407v.InterfaceC11325B;

/* renamed from: y.i0 */
/* loaded from: classes3.dex */
public final class C12014i0 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f50716q;

    /* renamed from: r */
    public /* synthetic */ Object f50717r;

    /* renamed from: s */
    public final /* synthetic */ float f50718s;

    /* renamed from: t */
    public final /* synthetic */ InterfaceC11325B f50719t;

    /* renamed from: u */
    public final /* synthetic */ C5454u f50720u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C12014i0(float f8, InterfaceC11325B interfaceC11325B, C5454u c5454u, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f50718s = f8;
        this.f50719t = interfaceC11325B;
        this.f50720u = c5454u;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C12014i0) mo4m((InterfaceC2717d) obj2, (InterfaceC12023l0) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        C12014i0 c12014i0 = new C12014i0(this.f50718s, this.f50719t, this.f50720u, interfaceC2717d);
        c12014i0.f50717r = obj;
        return c12014i0;
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f50716q;
        if (i8 == 0) {
            AbstractC4759u.m7881Y(obj);
            C0140n c0140n = new C0140n(this.f50720u, 12, (InterfaceC12023l0) this.f50717r);
            this.f50716q = 1;
            if (AbstractC11365d.m18574e(0.0f, this.f50718s, this.f50719t, c0140n, this, 4) == enumC2975a) {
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
