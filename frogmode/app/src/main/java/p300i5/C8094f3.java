package p300i5;

import p009B0.C0281L;
import p009B0.EnumC0294k;
import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3102h;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p432y.AbstractC12018j1;

/* renamed from: i5.f3 */
/* loaded from: classes3.dex */
public final class C8094f3 extends AbstractC3102h implements InterfaceC5044e {

    /* renamed from: o */
    public int f34231o;

    /* renamed from: p */
    public /* synthetic */ Object f34232p;

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C8094f3) mo4m((InterfaceC2717d) obj2, (C0281L) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        C8094f3 c8094f3 = new C8094f3(2, interfaceC2717d);
        c8094f3.f34232p = obj;
        return c8094f3;
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        Object m19206b;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f34231o;
        if (i8 != 0) {
            if (i8 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC4759u.m7881Y(obj);
            return obj;
        }
        AbstractC4759u.m7881Y(obj);
        C0281L c0281l = (C0281L) this.f34232p;
        this.f34231o = 1;
        m19206b = AbstractC12018j1.m19206b(c0281l, (r3 & 1) != 0, EnumC0294k.f958n, this);
        return m19206b == enumC2975a ? enumC2975a : m19206b;
    }
}
