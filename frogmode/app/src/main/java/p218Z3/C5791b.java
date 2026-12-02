package p218Z3;

import java.util.LinkedHashSet;
import p041E6.C0900B;
import p043F.C0972k;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p129P.AbstractC3489c;
import p166T3.C4521v;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p227a4.AbstractC5914g;
import p227a4.AbstractC5915h;
import p313j7.InterfaceC8960r;

/* renamed from: Z3.b */
/* loaded from: classes.dex */
public final class C5791b extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f22906q;

    /* renamed from: r */
    public /* synthetic */ Object f22907r;

    /* renamed from: s */
    public final /* synthetic */ AbstractC5792c f22908s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5791b(AbstractC5792c abstractC5792c, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f22908s = abstractC5792c;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C5791b) mo4m((InterfaceC2717d) obj2, (InterfaceC8960r) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        C5791b c5791b = new C5791b(this.f22908s, interfaceC2717d);
        c5791b.f22907r = obj;
        return c5791b;
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f22906q;
        if (i8 == 0) {
            AbstractC4759u.m7881Y(obj);
            InterfaceC8960r interfaceC8960r = (InterfaceC8960r) this.f22907r;
            AbstractC5792c abstractC5792c = this.f22908s;
            C5790a c5790a = new C5790a(abstractC5792c, interfaceC8960r);
            AbstractC5914g abstractC5914g = abstractC5792c.f22909a;
            abstractC5914g.getClass();
            synchronized (abstractC5914g.f23364c) {
                try {
                    if (((LinkedHashSet) abstractC5914g.f23366e).add(c5790a)) {
                        if (((LinkedHashSet) abstractC5914g.f23366e).size() == 1) {
                            abstractC5914g.f23365d = abstractC5914g.mo9783c();
                            C4521v.m7575e().m7577a(AbstractC5915h.f23367a, abstractC5914g.getClass().getSimpleName() + ": initial state = " + abstractC5914g.f23365d);
                            abstractC5914g.mo9788e();
                        }
                        c5790a.m9612a(abstractC5914g.f23365d);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            C0972k c0972k = new C0972k(this.f22908s, 5, c5790a);
            this.f22906q = 1;
            if (AbstractC3489c.m6483t(interfaceC8960r, c0972k, this) == enumC2975a) {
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
