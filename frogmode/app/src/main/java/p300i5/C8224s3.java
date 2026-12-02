package p300i5;

import p009B0.C0283N;
import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p167T4.C4564h;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p188W.C5130d0;
import p432y.AbstractC12018j1;

/* renamed from: i5.s3 */
/* loaded from: classes3.dex */
public final class C8224s3 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f35243q;

    /* renamed from: r */
    public /* synthetic */ Object f35244r;

    /* renamed from: s */
    public final /* synthetic */ C5130d0 f35245s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8224s3(C5130d0 c5130d0, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f35245s = c5130d0;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C8224s3) mo4m((InterfaceC2717d) obj2, (C0283N) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        C8224s3 c8224s3 = new C8224s3(this.f35245s, interfaceC2717d);
        c8224s3.f35244r = obj;
        return c8224s3;
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f35243q;
        if (i8 == 0) {
            AbstractC4759u.m7881Y(obj);
            C0283N c0283n = (C0283N) this.f35244r;
            C5130d0 c5130d0 = this.f35245s;
            C4564h c4564h = new C4564h(c5130d0, 4);
            C4564h c4564h2 = new C4564h(c5130d0, 5);
            C8214r3 c8214r3 = new C8214r3(3, null, 0);
            C4564h c4564h3 = new C4564h(c5130d0, 6);
            this.f35243q = 1;
            if (AbstractC12018j1.m19209e(c0283n, this, c4564h, c4564h2, c4564h3, c8214r3) == enumC2975a) {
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
