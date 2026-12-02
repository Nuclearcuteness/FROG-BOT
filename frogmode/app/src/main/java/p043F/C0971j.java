package p043F;

import p009B0.C0283N;
import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p293h7.AbstractC7635F;

/* renamed from: F.j */
/* loaded from: classes.dex */
public final class C0971j extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f3521q;

    /* renamed from: r */
    public /* synthetic */ Object f3522r;

    /* renamed from: s */
    public final /* synthetic */ C0966e f3523s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0971j(C0966e c0966e, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f3523s = c0966e;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C0971j) mo4m((InterfaceC2717d) obj2, (C0283N) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        C0971j c0971j = new C0971j(this.f3523s, interfaceC2717d);
        c0971j.f3522r = obj;
        return c0971j;
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f3521q;
        if (i8 == 0) {
            AbstractC4759u.m7881Y(obj);
            C0970i c0970i = new C0970i((C0283N) this.f3522r, this.f3523s, null);
            this.f3521q = 1;
            if (AbstractC7635F.m13230k(c0970i, this) == enumC2975a) {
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
