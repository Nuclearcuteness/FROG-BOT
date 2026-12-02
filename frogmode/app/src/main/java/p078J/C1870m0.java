package p078J;

import p008B.C0236j;
import p009B0.C0283N;
import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p293h7.InterfaceC7631D;
import p432y.AbstractC11956J;

/* renamed from: J.m0 */
/* loaded from: classes3.dex */
public final class C1870m0 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f6716q;

    /* renamed from: r */
    public final /* synthetic */ C0283N f6717r;

    /* renamed from: s */
    public final /* synthetic */ InterfaceC1886u0 f6718s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1870m0(C0283N c0283n, InterfaceC1886u0 interfaceC1886u0, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f6717r = c0283n;
        this.f6718s = interfaceC1886u0;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C1870m0) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C1870m0(this.f6717r, this.f6718s, interfaceC2717d);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f6716q;
        C0900B c0900b = C0900B.f3255a;
        if (i8 != 0) {
            if (i8 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC4759u.m7881Y(obj);
            return c0900b;
        }
        AbstractC4759u.m7881Y(obj);
        this.f6716q = 1;
        InterfaceC1886u0 interfaceC1886u0 = this.f6718s;
        Object m19185e = AbstractC11956J.m19185e(this.f6717r, new C1874o0(interfaceC1886u0, 0), new C1876p0(interfaceC1886u0, 0), new C1876p0(interfaceC1886u0, 1), new C0236j(4, interfaceC1886u0), this);
        if (m19185e != enumC2975a) {
            m19185e = c0900b;
        }
        return m19185e == enumC2975a ? enumC2975a : c0900b;
    }
}
