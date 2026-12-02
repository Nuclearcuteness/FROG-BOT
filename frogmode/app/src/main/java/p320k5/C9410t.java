package p320k5;

import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p293h7.InterfaceC7631D;

/* renamed from: k5.t */
/* loaded from: classes3.dex */
public final class C9410t extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f39744q;

    /* renamed from: r */
    public final /* synthetic */ C9227a f39745r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9410t(C9227a c9227a, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f39745r = c9227a;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C9410t) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C9410t(this.f39745r, interfaceC2717d);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f39744q;
        if (i8 != 0) {
            if (i8 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC4759u.m7881Y(obj);
            return obj;
        }
        AbstractC4759u.m7881Y(obj);
        C9278f0 c9278f0 = C9278f0.f39110a;
        this.f39744q = 1;
        Object m15419d = C9278f0.m15419d(this.f39745r, this);
        return m15419d == enumC2975a ? enumC2975a : m15419d;
    }
}
