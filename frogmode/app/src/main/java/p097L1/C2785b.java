package p097L1;

import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p188W.C5146l0;
import p293h7.InterfaceC7631D;
import p322k7.InterfaceC9524k0;

/* renamed from: L1.b */
/* loaded from: classes3.dex */
public final class C2785b extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f9830q;

    /* renamed from: r */
    public final /* synthetic */ InterfaceC9524k0 f9831r;

    /* renamed from: s */
    public final /* synthetic */ C5146l0 f9832s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2785b(InterfaceC9524k0 interfaceC9524k0, C5146l0 c5146l0, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f9831r = interfaceC9524k0;
        this.f9832s = c5146l0;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C2785b) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C2785b(this.f9831r, this.f9832s, interfaceC2717d);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f9830q;
        if (i8 == 0) {
            AbstractC4759u.m7881Y(obj);
            C2784a c2784a = new C2784a(this.f9832s, 1);
            this.f9830q = 1;
            if (this.f9831r.mo5838b(c2784a, this) == enumC2975a) {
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
