package p320k5;

import p041E6.C0900B;
import p041E6.C0911j;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p266e7.AbstractC7049p;
import p293h7.AbstractC7635F;
import p293h7.InterfaceC7631D;

/* renamed from: k5.u */
/* loaded from: classes3.dex */
public final class C9419u extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public String f39769q;

    /* renamed from: r */
    public int f39770r;

    /* renamed from: s */
    public final /* synthetic */ C9227a f39771s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9419u(C9227a c9227a, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f39771s = c9227a;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C9419u) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C9419u(this.f39771s, interfaceC2717d);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        String str;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f39770r;
        C9227a c9227a = this.f39771s;
        if (i8 == 0) {
            AbstractC4759u.m7881Y(obj);
            String m15385b = c9227a.m15385b();
            C9410t c9410t = new C9410t(c9227a, null);
            this.f39769q = m15385b;
            this.f39770r = 1;
            Object m13218J = AbstractC7635F.m13218J(2500L, c9410t, this);
            if (m13218J == enumC2975a) {
                return enumC2975a;
            }
            str = m15385b;
            obj = m13218J;
        } else {
            if (i8 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            str = this.f39769q;
            AbstractC4759u.m7881Y(obj);
        }
        String str2 = (String) obj;
        if (str2 == null) {
            str2 = AbstractC7049p.m12363l1(c9227a.m15384a(), "@");
        }
        return new C0911j(str, str2);
    }
}
