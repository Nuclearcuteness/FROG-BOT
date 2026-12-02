package p432y;

import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p329l5.C9631E6;

/* renamed from: y.u0 */
/* loaded from: classes3.dex */
public final class C12043u0 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f50807q;

    /* renamed from: r */
    public /* synthetic */ Object f50808r;

    /* renamed from: s */
    public final /* synthetic */ C11970Q f50809s;

    /* renamed from: t */
    public final /* synthetic */ C11959K0 f50810t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C12043u0(C11970Q c11970q, C11959K0 c11959k0, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f50809s = c11970q;
        this.f50810t = c11959k0;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C12043u0) mo4m((InterfaceC2717d) obj2, (C11953H0) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        C12043u0 c12043u0 = new C12043u0(this.f50809s, this.f50810t, interfaceC2717d);
        c12043u0.f50808r = obj;
        return c12043u0;
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f50807q;
        if (i8 == 0) {
            AbstractC4759u.m7881Y(obj);
            C9631E6 c9631e6 = new C9631E6((C11953H0) this.f50808r, 26, this.f50810t);
            this.f50807q = 1;
            if (this.f50809s.mo3i(c9631e6, this) == enumC2975a) {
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
