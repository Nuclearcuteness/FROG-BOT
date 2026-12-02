package p329l5;

import java.util.List;
import p017C.C0396I;
import p041E6.C0900B;
import p043F.C0966e;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p188W.AbstractC5157r;
import p188W.InterfaceC5122Z;
import p293h7.InterfaceC7631D;
import p320k5.EnumC9469z4;
import p322k7.AbstractC9502Z;
import p322k7.InterfaceC9517h;

/* renamed from: l5.t5 */
/* loaded from: classes3.dex */
public final class C10002t5 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f42875q;

    /* renamed from: r */
    public final /* synthetic */ EnumC9469z4 f42876r;

    /* renamed from: s */
    public final /* synthetic */ InterfaceC5122Z f42877s;

    /* renamed from: t */
    public final /* synthetic */ C0396I f42878t;

    /* renamed from: u */
    public final /* synthetic */ C0396I f42879u;

    /* renamed from: v */
    public final /* synthetic */ C0966e f42880v;

    /* renamed from: w */
    public final /* synthetic */ List f42881w;

    /* renamed from: x */
    public final /* synthetic */ InterfaceC5122Z f42882x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C10002t5(EnumC9469z4 enumC9469z4, InterfaceC5122Z interfaceC5122Z, C0396I c0396i, C0396I c0396i2, C0966e c0966e, List list, InterfaceC5122Z interfaceC5122Z2, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f42876r = enumC9469z4;
        this.f42877s = interfaceC5122Z;
        this.f42878t = c0396i;
        this.f42879u = c0396i2;
        this.f42880v = c0966e;
        this.f42881w = list;
        this.f42882x = interfaceC5122Z2;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C10002t5) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        InterfaceC5122Z interfaceC5122Z = this.f42882x;
        return new C10002t5(this.f42876r, this.f42877s, this.f42878t, this.f42879u, this.f42880v, this.f42881w, interfaceC5122Z, interfaceC2717d);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f42875q;
        C0900B c0900b = C0900B.f3255a;
        if (i8 != 0) {
            if (i8 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC4759u.m7881Y(obj);
            return c0900b;
        }
        AbstractC4759u.m7881Y(obj);
        InterfaceC5122Z interfaceC5122Z = this.f42877s;
        if (this.f42876r == ((EnumC9469z4) interfaceC5122Z.getValue())) {
            InterfaceC9517h m15754h = AbstractC9502Z.m15754h(AbstractC5157r.m8581e0(new C9984r5(this.f42878t, this.f42879u, this.f42880v, interfaceC5122Z, 0)));
            C9993s5 c9993s5 = new C9993s5(this.f42881w, this.f42882x, null);
            this.f42875q = 1;
            if (AbstractC9502Z.m15753g(m15754h, c9993s5, this) == enumC2975a) {
                return enumC2975a;
            }
        }
        return c0900b;
    }
}
