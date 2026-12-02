package p078J;

import p000A.C0013n;
import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p293h7.InterfaceC7631D;
import p322k7.C9501Y;
import p384s.C10844x;

/* renamed from: J.R0 */
/* loaded from: classes3.dex */
public final class C1828R0 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f6552q;

    /* renamed from: r */
    public final /* synthetic */ C1864j0 f6553r;

    /* renamed from: s */
    public final /* synthetic */ C0013n f6554s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1828R0(C1864j0 c1864j0, C0013n c0013n, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f6553r = c1864j0;
        this.f6554s = c0013n;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C1828R0) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C1828R0(this.f6553r, this.f6554s, interfaceC2717d);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f6552q;
        C0900B c0900b = C0900B.f3255a;
        if (i8 != 0) {
            if (i8 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC4759u.m7881Y(obj);
            return c0900b;
        }
        AbstractC4759u.m7881Y(obj);
        this.f6552q = 1;
        C1864j0 c1864j0 = this.f6553r;
        c1864j0.getClass();
        C10844x c10844x = new C10844x();
        C9501Y c9501y = this.f6554s.f16a;
        C1862i0 c1862i0 = new C1862i0(c10844x, 0, c1864j0);
        c9501y.getClass();
        C9501Y.m15730k(c9501y, c1862i0, this);
        return enumC2975a;
    }
}
