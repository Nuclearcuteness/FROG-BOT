package p260e;

import p009B0.C0287d;
import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p195W6.C5453t;
import p293h7.InterfaceC7631D;
import p313j7.C8947e;
import p322k7.C9509d;
import p322k7.C9531o;

/* renamed from: e.l */
/* loaded from: classes.dex */
public final class C6924l extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public C5453t f27749q;

    /* renamed from: r */
    public int f27750r;

    /* renamed from: s */
    public final /* synthetic */ C6925m f27751s;

    /* renamed from: t */
    public final /* synthetic */ InterfaceC5044e f27752t;

    /* renamed from: u */
    public final /* synthetic */ C0287d f27753u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6924l(C6925m c6925m, InterfaceC5044e interfaceC5044e, C0287d c0287d, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f27751s = c6925m;
        this.f27752t = interfaceC5044e;
        this.f27753u = c0287d;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C6924l) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C6924l(this.f27751s, this.f27752t, this.f27753u, interfaceC2717d);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        C5453t c5453t;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f27750r;
        boolean z8 = true;
        if (i8 == 0) {
            AbstractC4759u.m7881Y(obj);
            if (this.f27751s.f27202a) {
                C5453t c5453t2 = new C5453t();
                C9531o c9531o = new C9531o(new C9509d((C8947e) this.f27753u.f935b, z8), new C6923k(c5453t2, null));
                this.f27749q = c5453t2;
                this.f27750r = 1;
                if (this.f27752t.mo3i(c9531o, this) == enumC2975a) {
                    return enumC2975a;
                }
                c5453t = c5453t2;
            }
            return C0900B.f3255a;
        }
        if (i8 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        c5453t = this.f27749q;
        AbstractC4759u.m7881Y(obj);
        if (!c5453t.f22109m) {
            throw new IllegalStateException("You must collect the progress flow");
        }
        return C0900B.f3255a;
    }
}
