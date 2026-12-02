package p329l5;

import p017C.C0396I;
import p041E6.C0900B;
import p043F.C0966e;
import p091K4.C2409e3;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p188W.AbstractC5157r;
import p188W.InterfaceC5122Z;
import p277g0.C7368u;
import p293h7.InterfaceC7631D;
import p322k7.AbstractC9502Z;
import p322k7.InterfaceC9517h;

/* renamed from: l5.v5 */
/* loaded from: classes3.dex */
public final class C10020v5 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f42966q;

    /* renamed from: r */
    public final /* synthetic */ C7368u f42967r;

    /* renamed from: s */
    public final /* synthetic */ C0396I f42968s;

    /* renamed from: t */
    public final /* synthetic */ C0396I f42969t;

    /* renamed from: u */
    public final /* synthetic */ C0966e f42970u;

    /* renamed from: v */
    public final /* synthetic */ InterfaceC5122Z f42971v;

    /* renamed from: w */
    public final /* synthetic */ InterfaceC5122Z f42972w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C10020v5(C7368u c7368u, C0396I c0396i, C0396I c0396i2, C0966e c0966e, InterfaceC5122Z interfaceC5122Z, InterfaceC5122Z interfaceC5122Z2, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f42967r = c7368u;
        this.f42968s = c0396i;
        this.f42969t = c0396i2;
        this.f42970u = c0966e;
        this.f42971v = interfaceC5122Z;
        this.f42972w = interfaceC5122Z2;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C10020v5) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        InterfaceC5122Z interfaceC5122Z = this.f42971v;
        InterfaceC5122Z interfaceC5122Z2 = this.f42972w;
        return new C10020v5(this.f42967r, this.f42968s, this.f42969t, this.f42970u, interfaceC5122Z, interfaceC5122Z2, interfaceC2717d);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f42966q;
        if (i8 == 0) {
            AbstractC4759u.m7881Y(obj);
            InterfaceC9517h m15754h = AbstractC9502Z.m15754h(AbstractC5157r.m8581e0(new C2409e3(this.f42967r, this.f42968s, this.f42969t, this.f42970u, this.f42971v, 13)));
            C10011u5 c10011u5 = new C10011u5(this.f42972w, null);
            this.f42966q = 1;
            if (AbstractC9502Z.m15753g(m15754h, c10011u5, this) == enumC2975a) {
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
