package p415w;

import p041E6.C0900B;
import p078J.C1879r;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p195W6.C5455v;
import p293h7.InterfaceC7631D;
import p322k7.InterfaceC9517h;

/* renamed from: w.D */
/* loaded from: classes3.dex */
public final class C11632D extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f49298q;

    /* renamed from: r */
    public final /* synthetic */ C11634E f49299r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C11632D(C11634E c11634e, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f49299r = c11634e;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C11632D) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C11632D(this.f49299r, interfaceC2717d);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f49298q;
        if (i8 == 0) {
            AbstractC4759u.m7881Y(obj);
            C5455v c5455v = new C5455v();
            C5455v c5455v2 = new C5455v();
            C5455v c5455v3 = new C5455v();
            C11634E c11634e = this.f49299r;
            InterfaceC9517h mo6a = c11634e.f49312z.mo6a();
            C1879r c1879r = new C1879r(c5455v, c5455v2, c5455v3, c11634e, 5);
            this.f49298q = 1;
            if (mo6a.mo5838b(c1879r, this) == enumC2975a) {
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
