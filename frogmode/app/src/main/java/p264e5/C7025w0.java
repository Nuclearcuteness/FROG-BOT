package p264e5;

import p026D.C0488K;
import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p170U.C4624k;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p188W.AbstractC5157r;
import p188W.C5130d0;
import p188W.InterfaceC5122Z;
import p195W6.C5455v;
import p293h7.InterfaceC7631D;
import p322k7.AbstractC9502Z;
import p322k7.InterfaceC9517h;

/* renamed from: e5.w0 */
/* loaded from: classes3.dex */
public final class C7025w0 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f28331q;

    /* renamed from: r */
    public final /* synthetic */ C0488K f28332r;

    /* renamed from: s */
    public final /* synthetic */ InterfaceC5122Z f28333s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7025w0(C0488K c0488k, InterfaceC5122Z interfaceC5122Z, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f28332r = c0488k;
        this.f28333s = interfaceC5122Z;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C7025w0) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C7025w0(this.f28332r, this.f28333s, interfaceC2717d);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f28331q;
        if (i8 == 0) {
            AbstractC4759u.m7881Y(obj);
            C5455v c5455v = new C5455v();
            C0488K c0488k = this.f28332r;
            c5455v.f22111m = ((C5130d0) c0488k.f1735b.f1700c).m8389f();
            C5455v c5455v2 = new C5455v();
            c5455v2.f22111m = ((C5130d0) c0488k.f1735b.f1701d).m8389f();
            InterfaceC9517h m15754h = AbstractC9502Z.m15754h(AbstractC5157r.m8581e0(new C7014r(c0488k, 2)));
            C4624k c4624k = new C4624k(c5455v, c5455v2, this.f28333s, 1);
            this.f28331q = 1;
            if (m15754h.mo5838b(c4624k, this) == enumC2975a) {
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
