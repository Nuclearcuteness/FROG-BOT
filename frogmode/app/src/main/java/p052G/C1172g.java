package p052G;

import p017C.C0417q;
import p041E6.C0900B;
import p062H0.AbstractC1382g;
import p062H0.AbstractC1383g0;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p293h7.InterfaceC7631D;

/* renamed from: G.g */
/* loaded from: classes.dex */
public final class C1172g extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f3996q;

    /* renamed from: r */
    public final /* synthetic */ C1174i f3997r;

    /* renamed from: s */
    public final /* synthetic */ C0417q f3998s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1172g(C1174i c1174i, C0417q c0417q, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f3997r = c1174i;
        this.f3998s = c0417q;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C1172g) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C1172g(this.f3997r, this.f3998s, interfaceC2717d);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        InterfaceC1166a interfaceC1166a;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f3996q;
        if (i8 == 0) {
            AbstractC4759u.m7881Y(obj);
            C1174i c1174i = this.f3997r;
            if (c1174i.f31637y) {
                if (c1174i.f31625m.f31637y) {
                    interfaceC1166a = (InterfaceC1166a) AbstractC1382g.m3006g(c1174i, C1174i.f4004B);
                    if (interfaceC1166a == null) {
                        interfaceC1166a = new C1175j(c1174i);
                    }
                } else {
                    interfaceC1166a = null;
                }
                if (interfaceC1166a != null) {
                    AbstractC1383g0 m3015p = AbstractC1382g.m3015p(c1174i);
                    this.f3996q = 1;
                    if (interfaceC1166a.mo2385u(m3015p, this.f3998s, this) == enumC2975a) {
                        return enumC2975a;
                    }
                }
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
