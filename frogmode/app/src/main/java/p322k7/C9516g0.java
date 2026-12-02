package p322k7;

import p041E6.C0900B;
import p041E6.C0907f;
import p078J.C1862i0;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p195W6.C5453t;
import p331l7.C10067F;

/* renamed from: k7.g0 */
/* loaded from: classes3.dex */
public final class C9516g0 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f40116q;

    /* renamed from: r */
    public /* synthetic */ Object f40117r;

    /* renamed from: s */
    public final /* synthetic */ C10067F f40118s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9516g0(C10067F c10067f, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f40118s = c10067f;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        ((C9516g0) mo4m((InterfaceC2717d) obj2, (InterfaceC9519i) obj)).mo5p(C0900B.f3255a);
        return EnumC2975a.f10724m;
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        C9516g0 c9516g0 = new C9516g0(this.f40118s, interfaceC2717d);
        c9516g0.f40117r = obj;
        return c9516g0;
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f40116q;
        if (i8 != 0) {
            if (i8 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC4759u.m7881Y(obj);
            throw new C0907f();
        }
        AbstractC4759u.m7881Y(obj);
        C1862i0 c1862i0 = new C1862i0(new C5453t(), 9, (InterfaceC9519i) this.f40117r);
        this.f40116q = 1;
        this.f40118s.mo5838b(c1862i0, this);
        return enumC2975a;
    }
}
