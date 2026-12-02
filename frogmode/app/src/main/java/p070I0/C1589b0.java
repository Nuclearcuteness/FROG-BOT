package p070I0;

import p026D.C0513u;
import p041E6.C0900B;
import p041E6.C0907f;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p189W0.C5177C;
import p189W0.C5183I;
import p189W0.InterfaceC5209w;
import p293h7.C7691l;

/* renamed from: I0.b0 */
/* loaded from: classes3.dex */
public final class C1589b0 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f5602q;

    /* renamed from: r */
    public /* synthetic */ Object f5603r;

    /* renamed from: s */
    public final /* synthetic */ C1592c0 f5604s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1589b0(C1592c0 c1592c0, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f5604s = c1592c0;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        ((C1589b0) mo4m((InterfaceC2717d) obj2, (C1549I0) obj)).mo5p(C0900B.f3255a);
        return EnumC2975a.f10724m;
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        C1589b0 c1589b0 = new C1589b0(this.f5604s, interfaceC2717d);
        c1589b0.f5603r = obj;
        return c1589b0;
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f5602q;
        if (i8 == 0) {
            AbstractC4759u.m7881Y(obj);
            C1549I0 c1549i0 = (C1549I0) this.f5603r;
            this.f5603r = c1549i0;
            C1592c0 c1592c0 = this.f5604s;
            this.f5602q = 1;
            C7691l c7691l = new C7691l(1, AbstractC4759u.m7870L(this));
            c7691l.m13310u();
            C5177C c5177c = c1592c0.f5617n;
            InterfaceC5209w interfaceC5209w = c5177c.f20870a;
            interfaceC5209w.mo4932d();
            c5177c.f20871b.set(new C5183I(c5177c, interfaceC5209w));
            c7691l.m13312w(new C0513u(c1549i0, 3, c1592c0));
            if (c7691l.m13309t() == enumC2975a) {
                return enumC2975a;
            }
        } else {
            if (i8 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC4759u.m7881Y(obj);
        }
        throw new C0907f();
    }
}
