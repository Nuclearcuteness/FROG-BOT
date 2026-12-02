package p407v;

import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5042c;
import p186V6.InterfaceC5044e;
import p188W.InterfaceC5122Z;
import p195W6.AbstractC5444k;
import p293h7.InterfaceC7631D;

/* renamed from: v.e */
/* loaded from: classes.dex */
public final class C11367e extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f48244q;

    /* renamed from: r */
    public final /* synthetic */ Object f48245r;

    /* renamed from: s */
    public final /* synthetic */ C11363c f48246s;

    /* renamed from: t */
    public final /* synthetic */ InterfaceC5122Z f48247t;

    /* renamed from: u */
    public final /* synthetic */ InterfaceC5122Z f48248u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C11367e(Object obj, C11363c c11363c, InterfaceC5122Z interfaceC5122Z, InterfaceC5122Z interfaceC5122Z2, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f48245r = obj;
        this.f48246s = c11363c;
        this.f48247t = interfaceC5122Z;
        this.f48248u = interfaceC5122Z2;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C11367e) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C11367e(this.f48245r, this.f48246s, this.f48247t, this.f48248u, interfaceC2717d);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        C11367e c11367e;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f48244q;
        C11363c c11363c = this.f48246s;
        if (i8 == 0) {
            AbstractC4759u.m7881Y(obj);
            if (AbstractC5444k.m9023c(this.f48245r, c11363c.f48222e.getValue())) {
                return C0900B.f3255a;
            }
            C11368e0 c11368e0 = AbstractC11371g.f48261a;
            InterfaceC11381l interfaceC11381l = (InterfaceC11381l) this.f48247t.getValue();
            this.f48244q = 1;
            c11367e = this;
            if (C11363c.m18566c(this.f48246s, this.f48245r, interfaceC11381l, null, c11367e, 12) == enumC2975a) {
                return enumC2975a;
            }
        } else {
            if (i8 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC4759u.m7881Y(obj);
            c11367e = this;
        }
        C11368e0 c11368e02 = AbstractC11371g.f48261a;
        InterfaceC5042c interfaceC5042c = (InterfaceC5042c) c11367e.f48248u.getValue();
        if (interfaceC5042c != null) {
            interfaceC5042c.mo350c(c11363c.m18567d());
        }
        return C0900B.f3255a;
    }
}
