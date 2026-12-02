package p009B0;

import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p293h7.InterfaceC7631D;

/* renamed from: B0.M */
/* loaded from: classes3.dex */
public final class C0282M extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f917q;

    /* renamed from: r */
    public final /* synthetic */ C0283N f918r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0282M(C0283N c0283n, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f918r = c0283n;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C0282M) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C0282M(this.f918r, interfaceC2717d);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f917q;
        if (i8 == 0) {
            AbstractC4759u.m7881Y(obj);
            C0283N c0283n = this.f918r;
            InterfaceC5044e interfaceC5044e = c0283n.f921C;
            this.f917q = 1;
            if (interfaceC5044e.mo3i(c0283n, this) == enumC2975a) {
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
