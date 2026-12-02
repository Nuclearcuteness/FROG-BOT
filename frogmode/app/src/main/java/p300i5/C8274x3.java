package p300i5;

import p009B0.C0283N;
import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p175U4.C4787l;
import p184V4.C4986j;
import p186V6.InterfaceC5044e;
import p188W.InterfaceC5122Z;
import p193W4.C5261E1;
import p228a5.C6022z;
import p432y.AbstractC11956J;

/* renamed from: i5.x3 */
/* loaded from: classes3.dex */
public final class C8274x3 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f35656q;

    /* renamed from: r */
    public /* synthetic */ Object f35657r;

    /* renamed from: s */
    public final /* synthetic */ boolean f35658s;

    /* renamed from: t */
    public final /* synthetic */ InterfaceC5122Z f35659t;

    /* renamed from: u */
    public final /* synthetic */ InterfaceC5122Z f35660u;

    /* renamed from: v */
    public final /* synthetic */ InterfaceC5122Z f35661v;

    /* renamed from: w */
    public final /* synthetic */ InterfaceC5122Z f35662w;

    /* renamed from: x */
    public final /* synthetic */ InterfaceC5122Z f35663x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8274x3(boolean z8, InterfaceC5122Z interfaceC5122Z, InterfaceC5122Z interfaceC5122Z2, InterfaceC5122Z interfaceC5122Z3, InterfaceC5122Z interfaceC5122Z4, InterfaceC5122Z interfaceC5122Z5, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f35658s = z8;
        this.f35659t = interfaceC5122Z;
        this.f35660u = interfaceC5122Z2;
        this.f35661v = interfaceC5122Z3;
        this.f35662w = interfaceC5122Z4;
        this.f35663x = interfaceC5122Z5;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C8274x3) mo4m((InterfaceC2717d) obj2, (C0283N) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        InterfaceC5122Z interfaceC5122Z = this.f35662w;
        InterfaceC5122Z interfaceC5122Z2 = this.f35663x;
        C8274x3 c8274x3 = new C8274x3(this.f35658s, this.f35659t, this.f35660u, this.f35661v, interfaceC5122Z, interfaceC5122Z2, interfaceC2717d);
        c8274x3.f35657r = obj;
        return c8274x3;
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f35656q;
        C0900B c0900b = C0900B.f3255a;
        if (i8 != 0) {
            if (i8 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC4759u.m7881Y(obj);
            return c0900b;
        }
        AbstractC4759u.m7881Y(obj);
        C0283N c0283n = (C0283N) this.f35657r;
        if (this.f35658s) {
            InterfaceC5122Z interfaceC5122Z = this.f35659t;
            InterfaceC5122Z interfaceC5122Z2 = this.f35660u;
            InterfaceC5122Z interfaceC5122Z3 = this.f35661v;
            InterfaceC5122Z interfaceC5122Z4 = this.f35662w;
            C4986j c4986j = new C4986j(c0283n, interfaceC5122Z, interfaceC5122Z2, interfaceC5122Z3, interfaceC5122Z4, 8);
            C5261E1 c5261e1 = new C5261E1(interfaceC5122Z, interfaceC5122Z3, this.f35663x, interfaceC5122Z4, interfaceC5122Z2, 1);
            C6022z c6022z = new C6022z(interfaceC5122Z, interfaceC5122Z2, 14);
            C4787l c4787l = new C4787l(c0283n, interfaceC5122Z, interfaceC5122Z2, interfaceC5122Z3, interfaceC5122Z4, 7);
            this.f35656q = 1;
            if (AbstractC11956J.m19185e(c0283n, c4986j, c5261e1, c6022z, c4787l, this) == enumC2975a) {
                return enumC2975a;
            }
        }
        return c0900b;
    }
}
