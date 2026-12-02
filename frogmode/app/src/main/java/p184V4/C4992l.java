package p184V4;

import p009B0.C0283N;
import p041E6.C0900B;
import p091K4.C2492k2;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p159S4.C4066D1;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5042c;
import p186V6.InterfaceC5044e;
import p188W.C5128c0;
import p188W.C5130d0;
import p188W.InterfaceC5122Z;
import p432y.AbstractC11956J;

/* renamed from: V4.l */
/* loaded from: classes3.dex */
public final class C4992l extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f20163q;

    /* renamed from: r */
    public /* synthetic */ Object f20164r;

    /* renamed from: s */
    public final /* synthetic */ EnumC5007q f20165s;

    /* renamed from: t */
    public final /* synthetic */ InterfaceC5122Z f20166t;

    /* renamed from: u */
    public final /* synthetic */ C5128c0 f20167u;

    /* renamed from: v */
    public final /* synthetic */ InterfaceC5122Z f20168v;

    /* renamed from: w */
    public final /* synthetic */ InterfaceC5122Z f20169w;

    /* renamed from: x */
    public final /* synthetic */ InterfaceC5042c f20170x;

    /* renamed from: y */
    public final /* synthetic */ C5130d0 f20171y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4992l(EnumC5007q enumC5007q, InterfaceC5122Z interfaceC5122Z, C5128c0 c5128c0, InterfaceC5122Z interfaceC5122Z2, InterfaceC5122Z interfaceC5122Z3, InterfaceC5042c interfaceC5042c, C5130d0 c5130d0, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f20165s = enumC5007q;
        this.f20166t = interfaceC5122Z;
        this.f20167u = c5128c0;
        this.f20168v = interfaceC5122Z2;
        this.f20169w = interfaceC5122Z3;
        this.f20170x = interfaceC5042c;
        this.f20171y = c5130d0;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C4992l) mo4m((InterfaceC2717d) obj2, (C0283N) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        C4992l c4992l = new C4992l(this.f20165s, this.f20166t, this.f20167u, this.f20168v, this.f20169w, this.f20170x, this.f20171y, interfaceC2717d);
        c4992l.f20164r = obj;
        return c4992l;
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f20163q;
        if (i8 == 0) {
            AbstractC4759u.m7881Y(obj);
            C0283N c0283n = (C0283N) this.f20164r;
            InterfaceC5122Z interfaceC5122Z = this.f20168v;
            InterfaceC5122Z interfaceC5122Z2 = this.f20169w;
            EnumC5007q enumC5007q = this.f20165s;
            InterfaceC5122Z interfaceC5122Z3 = this.f20166t;
            C5128c0 c5128c0 = this.f20167u;
            C4986j c4986j = new C4986j(enumC5007q, interfaceC5122Z3, c5128c0, interfaceC5122Z, interfaceC5122Z2);
            C4066D1 c4066d1 = new C4066D1(this.f20170x, interfaceC5122Z2, interfaceC5122Z3, c5128c0, 3);
            C2492k2 c2492k2 = new C2492k2(interfaceC5122Z3, c5128c0, interfaceC5122Z2, 7);
            C4989k c4989k = new C4989k(enumC5007q, interfaceC5122Z2, this.f20171y, c5128c0, 0);
            this.f20163q = 1;
            if (AbstractC11956J.m19185e(c0283n, c4986j, c4066d1, c2492k2, c4989k, this) == enumC2975a) {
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
