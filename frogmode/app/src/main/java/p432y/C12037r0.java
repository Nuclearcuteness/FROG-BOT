package p432y;

import p004A3.C0150x;
import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p195W6.C5454u;
import p407v.AbstractC11365d;

/* renamed from: y.r0 */
/* loaded from: classes3.dex */
public final class C12037r0 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f50793q;

    /* renamed from: r */
    public /* synthetic */ Object f50794r;

    /* renamed from: s */
    public final /* synthetic */ C11959K0 f50795s;

    /* renamed from: t */
    public final /* synthetic */ long f50796t;

    /* renamed from: u */
    public final /* synthetic */ C5454u f50797u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C12037r0(C11959K0 c11959k0, long j8, C5454u c5454u, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f50795s = c11959k0;
        this.f50796t = j8;
        this.f50797u = c5454u;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C12037r0) mo4m((InterfaceC2717d) obj2, (C11953H0) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        C12037r0 c12037r0 = new C12037r0(this.f50795s, this.f50796t, this.f50797u, interfaceC2717d);
        c12037r0.f50794r = obj;
        return c12037r0;
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f50793q;
        if (i8 == 0) {
            AbstractC4759u.m7881Y(obj);
            C11953H0 c11953h0 = (C11953H0) this.f50794r;
            C11959K0 c11959k0 = this.f50795s;
            float m19195f = c11959k0.m19195f(this.f50796t);
            C0150x c0150x = new C0150x(this.f50797u, c11959k0, c11953h0, 9);
            this.f50793q = 1;
            if (AbstractC11365d.m18574e(0.0f, m19195f, null, c0150x, this, 12) == enumC2975a) {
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
