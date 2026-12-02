package p017C;

import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p293h7.InterfaceC7631D;
import p407v.AbstractC11365d;
import p407v.C11368e0;
import p407v.C11383m;

/* renamed from: C.H */
/* loaded from: classes3.dex */
public final class C0395H extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f1338q;

    /* renamed from: r */
    public final /* synthetic */ C0396I f1339r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0395H(C0396I c0396i, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f1339r = c0396i;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C0395H) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C0395H(this.f1339r, interfaceC2717d);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f1338q;
        if (i8 == 0) {
            AbstractC4759u.m7881Y(obj);
            C11383m c11383m = this.f1339r.f1363w;
            Float f8 = new Float(0.0f);
            C11368e0 m18586q = AbstractC11365d.m18586q(0.0f, 400.0f, 1, new Float(0.5f));
            this.f1338q = 1;
            if (AbstractC11365d.m18578i(c11383m, f8, m18586q, true, null, this, 8) == enumC2975a) {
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
