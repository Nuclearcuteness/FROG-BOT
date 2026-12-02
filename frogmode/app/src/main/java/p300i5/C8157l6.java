package p300i5;

import p009B0.C0283N;
import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p184V4.C4989k;
import p186V6.InterfaceC5044e;
import p188W.C5130d0;
import p188W.InterfaceC5122Z;
import p193W4.C5278K0;
import p432y.AbstractC11956J;

/* renamed from: i5.l6 */
/* loaded from: classes3.dex */
public final class C8157l6 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f34764q;

    /* renamed from: r */
    public /* synthetic */ Object f34765r;

    /* renamed from: s */
    public final /* synthetic */ InterfaceC5122Z f34766s;

    /* renamed from: t */
    public final /* synthetic */ InterfaceC5122Z f34767t;

    /* renamed from: u */
    public final /* synthetic */ InterfaceC5122Z f34768u;

    /* renamed from: v */
    public final /* synthetic */ InterfaceC5122Z f34769v;

    /* renamed from: w */
    public final /* synthetic */ C5130d0 f34770w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8157l6(InterfaceC2717d interfaceC2717d, InterfaceC5122Z interfaceC5122Z, InterfaceC5122Z interfaceC5122Z2, InterfaceC5122Z interfaceC5122Z3, InterfaceC5122Z interfaceC5122Z4, C5130d0 c5130d0) {
        super(2, interfaceC2717d);
        this.f34766s = interfaceC5122Z;
        this.f34767t = interfaceC5122Z2;
        this.f34768u = interfaceC5122Z3;
        this.f34769v = interfaceC5122Z4;
        this.f34770w = c5130d0;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C8157l6) mo4m((InterfaceC2717d) obj2, (C0283N) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        C8157l6 c8157l6 = new C8157l6(interfaceC2717d, this.f34766s, this.f34767t, this.f34768u, this.f34769v, this.f34770w);
        c8157l6.f34765r = obj;
        return c8157l6;
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f34764q;
        if (i8 == 0) {
            AbstractC4759u.m7881Y(obj);
            C0283N c0283n = (C0283N) this.f34765r;
            InterfaceC5122Z interfaceC5122Z = this.f34766s;
            InterfaceC5122Z interfaceC5122Z2 = this.f34767t;
            InterfaceC5122Z interfaceC5122Z3 = this.f34768u;
            C8254v3 c8254v3 = new C8254v3(c0283n, interfaceC5122Z, interfaceC5122Z2, interfaceC5122Z3, 1);
            InterfaceC5122Z interfaceC5122Z4 = this.f34769v;
            C5130d0 c5130d0 = this.f34770w;
            C8147k6 c8147k6 = new C8147k6(interfaceC5122Z3, interfaceC5122Z4, c5130d0, 0);
            C5278K0 c5278k0 = new C5278K0(interfaceC5122Z3, c5130d0, 2);
            C4989k c4989k = new C4989k(c0283n, interfaceC5122Z, interfaceC5122Z2, interfaceC5122Z3, 10);
            this.f34764q = 1;
            if (AbstractC11956J.m19186f(c0283n, c8254v3, c8147k6, c5278k0, c4989k, this) == enumC2975a) {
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
