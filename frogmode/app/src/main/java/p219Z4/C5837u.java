package p219Z4;

import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;

/* renamed from: Z4.u */
/* loaded from: classes3.dex */
public final class C5837u extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f23022q;

    /* renamed from: r */
    public /* synthetic */ Object f23023r;

    /* renamed from: s */
    public final /* synthetic */ C5841y f23024s;

    /* renamed from: t */
    public final /* synthetic */ String f23025t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5837u(C5841y c5841y, String str, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f23024s = c5841y;
        this.f23025t = str;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C5837u) mo4m((InterfaceC2717d) obj2, (String) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        C5837u c5837u = new C5837u(this.f23024s, this.f23025t, interfaceC2717d);
        c5837u.f23023r = obj;
        return c5837u;
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f23022q;
        if (i8 != 0) {
            if (i8 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC4759u.m7881Y(obj);
            return obj;
        }
        AbstractC4759u.m7881Y(obj);
        String str = (String) this.f23023r;
        this.f23022q = 1;
        Object m9620e = C5841y.m9620e(this.f23024s, this.f23025t, str, this);
        return m9620e == enumC2975a ? enumC2975a : m9620e;
    }
}
