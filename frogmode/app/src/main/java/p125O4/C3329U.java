package p125O4;

import p003A2.InterfaceC0049S;
import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p172U1.C4662M;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p279g2.C7449m0;
import p293h7.C7691l;
import p293h7.InterfaceC7631D;
import p339m6.AbstractC10183h;
import p367q.ExecutorC10653a;

/* renamed from: O4.U */
/* loaded from: classes3.dex */
public final class C3329U extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f11968q;

    /* renamed from: r */
    public final /* synthetic */ InterfaceC0049S f11969r;

    /* renamed from: s */
    public final /* synthetic */ C4662M f11970s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3329U(InterfaceC0049S interfaceC0049S, C4662M c4662m, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f11969r = interfaceC0049S;
        this.f11970s = c4662m;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C3329U) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C3329U(this.f11969r, this.f11970s, interfaceC2717d);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f11968q;
        if (i8 != 0) {
            if (i8 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC4759u.m7881Y(obj);
            return obj;
        }
        AbstractC4759u.m7881Y(obj);
        AbstractC10183h m12946b = C7449m0.m12946b(this.f11969r, this.f11970s);
        this.f11968q = 1;
        C7691l c7691l = new C7691l(1, AbstractC4759u.m7870L(this));
        c7691l.m13310u();
        m12946b.mo11832c(new RunnableC3310P(m12946b, c7691l, 0), new ExecutorC10653a(1));
        c7691l.m13312w(new C3314Q(m12946b, 0));
        Object m13309t = c7691l.m13309t();
        return m13309t == enumC2975a ? enumC2975a : m13309t;
    }
}
