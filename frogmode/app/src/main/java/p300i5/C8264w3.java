package p300i5;

import p009B0.C0283N;
import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p188W.InterfaceC5122Z;
import p432y.AbstractC12018j1;

/* renamed from: i5.w3 */
/* loaded from: classes3.dex */
public final class C8264w3 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f35580q;

    /* renamed from: r */
    public /* synthetic */ Object f35581r;

    /* renamed from: s */
    public final /* synthetic */ boolean f35582s;

    /* renamed from: t */
    public final /* synthetic */ InterfaceC5122Z f35583t;

    /* renamed from: u */
    public final /* synthetic */ InterfaceC5122Z f35584u;

    /* renamed from: v */
    public final /* synthetic */ InterfaceC5122Z f35585v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8264w3(boolean z8, InterfaceC5122Z interfaceC5122Z, InterfaceC5122Z interfaceC5122Z2, InterfaceC5122Z interfaceC5122Z3, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f35582s = z8;
        this.f35583t = interfaceC5122Z;
        this.f35584u = interfaceC5122Z2;
        this.f35585v = interfaceC5122Z3;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C8264w3) mo4m((InterfaceC2717d) obj2, (C0283N) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        InterfaceC5122Z interfaceC5122Z = this.f35584u;
        InterfaceC5122Z interfaceC5122Z2 = this.f35585v;
        C8264w3 c8264w3 = new C8264w3(this.f35582s, this.f35583t, interfaceC5122Z, interfaceC5122Z2, interfaceC2717d);
        c8264w3.f35581r = obj;
        return c8264w3;
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f35580q;
        C0900B c0900b = C0900B.f3255a;
        if (i8 != 0) {
            if (i8 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC4759u.m7881Y(obj);
            return c0900b;
        }
        AbstractC4759u.m7881Y(obj);
        C0283N c0283n = (C0283N) this.f35581r;
        if (this.f35582s) {
            C8254v3 c8254v3 = new C8254v3(c0283n, this.f35583t, this.f35584u, this.f35585v, 0);
            this.f35580q = 1;
            if (AbstractC12018j1.m19210f(c0283n, null, null, c8254v3, this, 7) == enumC2975a) {
                return enumC2975a;
            }
        }
        return c0900b;
    }
}
