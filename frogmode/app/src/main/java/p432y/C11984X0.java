package p432y;

import p009B0.C0281L;
import p009B0.EnumC0294k;
import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3102h;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;

/* renamed from: y.X0 */
/* loaded from: classes3.dex */
public final class C11984X0 extends AbstractC3102h implements InterfaceC5044e {

    /* renamed from: o */
    public int f50627o;

    /* renamed from: p */
    public /* synthetic */ Object f50628p;

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C11984X0) mo4m((InterfaceC2717d) obj2, (C0281L) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        C11984X0 c11984x0 = new C11984X0(2, interfaceC2717d);
        c11984x0.f50628p = obj;
        return c11984x0;
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f50627o;
        if (i8 != 0) {
            if (i8 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC4759u.m7881Y(obj);
            return obj;
        }
        AbstractC4759u.m7881Y(obj);
        C0281L c0281l = (C0281L) this.f50628p;
        this.f50627o = 1;
        Object m19211g = AbstractC12018j1.m19211g(c0281l, EnumC0294k.f958n, this);
        return m19211g == enumC2975a ? enumC2975a : m19211g;
    }
}
