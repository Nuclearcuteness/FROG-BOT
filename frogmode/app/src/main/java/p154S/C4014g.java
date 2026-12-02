package p154S;

import p000A.InterfaceC0012m;
import p041E6.C0900B;
import p078J.C1862i0;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p293h7.InterfaceC7631D;
import p322k7.InterfaceC9517h;

/* renamed from: S.g */
/* loaded from: classes3.dex */
public final class C4014g extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f14743q;

    /* renamed from: r */
    public /* synthetic */ Object f14744r;

    /* renamed from: s */
    public final /* synthetic */ InterfaceC0012m f14745s;

    /* renamed from: t */
    public final /* synthetic */ C4008a f14746t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4014g(InterfaceC0012m interfaceC0012m, C4008a c4008a, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f14745s = interfaceC0012m;
        this.f14746t = c4008a;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C4014g) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        C4014g c4014g = new C4014g(this.f14745s, this.f14746t, interfaceC2717d);
        c4014g.f14744r = obj;
        return c4014g;
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f14743q;
        if (i8 == 0) {
            AbstractC4759u.m7881Y(obj);
            InterfaceC7631D interfaceC7631D = (InterfaceC7631D) this.f14744r;
            InterfaceC9517h mo6a = this.f14745s.mo6a();
            C1862i0 c1862i0 = new C1862i0(this.f14746t, 3, interfaceC7631D);
            this.f14743q = 1;
            if (mo6a.mo5838b(c1862i0, this) == enumC2975a) {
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
