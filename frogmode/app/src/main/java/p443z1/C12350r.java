package p443z1;

import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5045f;

/* renamed from: z1.r */
/* loaded from: classes.dex */
public final class C12350r extends AbstractC3103i implements InterfaceC5045f {

    /* renamed from: q */
    public final /* synthetic */ int f52146q = 1;

    /* renamed from: r */
    public int f52147r;

    /* renamed from: s */
    public /* synthetic */ Object f52148s;

    public /* synthetic */ C12350r(int i8, InterfaceC2717d interfaceC2717d) {
        super(i8, interfaceC2717d);
    }

    @Override // p186V6.InterfaceC5045f
    /* renamed from: e */
    public final Object mo360e(Object obj, Object obj2, Object obj3) {
        switch (this.f52146q) {
            case 0:
                return new C12350r((C12309L) this.f52148s, (InterfaceC2717d) obj3).mo5p(C0900B.f3255a);
            default:
                ((Boolean) obj2).getClass();
                C12350r c12350r = new C12350r(3, (InterfaceC2717d) obj3);
                c12350r.f52148s = (C12311N) obj;
                return c12350r.mo5p(C0900B.f3255a);
        }
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        switch (this.f52146q) {
            case 0:
                EnumC2975a enumC2975a = EnumC2975a.f10724m;
                int i8 = this.f52147r;
                if (i8 == 0) {
                    AbstractC4759u.m7881Y(obj);
                    this.f52147r = 1;
                    if (C12309L.m19550a((C12309L) this.f52148s, this) == enumC2975a) {
                        return enumC2975a;
                    }
                } else {
                    if (i8 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    AbstractC4759u.m7881Y(obj);
                }
                return C0900B.f3255a;
            default:
                EnumC2975a enumC2975a2 = EnumC2975a.f10724m;
                int i9 = this.f52147r;
                if (i9 != 0) {
                    if (i9 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    AbstractC4759u.m7881Y(obj);
                    return obj;
                }
                AbstractC4759u.m7881Y(obj);
                C12311N c12311n = (C12311N) this.f52148s;
                this.f52147r = 1;
                c12311n.getClass();
                Object m19559a = C12311N.m19559a(c12311n, this);
                return m19559a == enumC2975a2 ? enumC2975a2 : m19559a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C12350r(C12309L c12309l, InterfaceC2717d interfaceC2717d) {
        super(3, interfaceC2717d);
        this.f52148s = c12309l;
    }
}
