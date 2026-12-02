package p150R4;

import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5044e;
import p188W.InterfaceC5122Z;
import p293h7.InterfaceC7631D;
import p407v.AbstractC11323A;
import p407v.AbstractC11365d;
import p407v.C11326B0;
import p407v.C11363c;

/* renamed from: R4.d0 */
/* loaded from: classes.dex */
public final class C3873d0 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f14108q;

    /* renamed from: r */
    public final /* synthetic */ C11363c f14109r;

    /* renamed from: s */
    public final /* synthetic */ boolean f14110s;

    /* renamed from: t */
    public final /* synthetic */ boolean f14111t;

    /* renamed from: u */
    public final /* synthetic */ InterfaceC5122Z f14112u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3873d0(C11363c c11363c, boolean z8, boolean z9, InterfaceC5122Z interfaceC5122Z, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f14109r = c11363c;
        this.f14110s = z8;
        this.f14111t = z9;
        this.f14112u = interfaceC5122Z;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C3873d0) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C3873d0(this.f14109r, this.f14110s, this.f14111t, this.f14112u, interfaceC2717d);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        C3873d0 c3873d0;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f14108q;
        if (i8 == 0) {
            AbstractC4759u.m7881Y(obj);
            Float f8 = new Float(1.0f);
            C11326B0 m18587r = AbstractC11365d.m18587r(this.f14110s ? 160 : this.f14111t ? 540 : 420, 0, AbstractC11323A.f48058a, 2);
            this.f14108q = 1;
            c3873d0 = this;
            if (C11363c.m18566c(this.f14109r, f8, m18587r, null, c3873d0, 12) == enumC2975a) {
                return enumC2975a;
            }
        } else {
            if (i8 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC4759u.m7881Y(obj);
            c3873d0 = this;
        }
        ((InterfaceC5040a) c3873d0.f14112u.getValue()).mo15a();
        return C0900B.f3255a;
    }
}
