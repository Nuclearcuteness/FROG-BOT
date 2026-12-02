package p170U;

import p041E6.C0900B;
import p066H4.C1467t;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;

/* renamed from: U.o */
/* loaded from: classes3.dex */
public final class C4628o extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f17936q;

    /* renamed from: r */
    public /* synthetic */ Object f17937r;

    /* renamed from: s */
    public final /* synthetic */ C1467t f17938s;

    /* renamed from: t */
    public final /* synthetic */ C4632s f17939t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4628o(C1467t c1467t, C4632s c4632s, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f17938s = c1467t;
        this.f17939t = c4632s;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C4628o) mo4m((InterfaceC2717d) obj2, (C4590B) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        C4628o c4628o = new C4628o(this.f17938s, this.f17939t, interfaceC2717d);
        c4628o.f17937r = obj;
        return c4628o;
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f17936q;
        if (i8 == 0) {
            AbstractC4759u.m7881Y(obj);
            C4590B c4590b = (C4590B) this.f17937r;
            C4631r c4631r = this.f17939t.f17962n;
            this.f17936q = 1;
            if (this.f17938s.mo360e(c4631r, c4590b, this) == enumC2975a) {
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
