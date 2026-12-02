package p150R4;

import p009B0.C0283N;
import p041E6.C0900B;
import p091K4.C2294V9;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p109M4.C3036d;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p188W.C5128c0;
import p432y.AbstractC11956J;

/* renamed from: R4.D0 */
/* loaded from: classes3.dex */
public final class C3767D0 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f13633q;

    /* renamed from: r */
    public /* synthetic */ Object f13634r;

    /* renamed from: s */
    public final /* synthetic */ C5128c0 f13635s;

    /* renamed from: t */
    public final /* synthetic */ C5128c0 f13636t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3767D0(C5128c0 c5128c0, C5128c0 c5128c02, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f13635s = c5128c0;
        this.f13636t = c5128c02;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C3767D0) mo4m((InterfaceC2717d) obj2, (C0283N) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        C3767D0 c3767d0 = new C3767D0(this.f13635s, this.f13636t, interfaceC2717d);
        c3767d0.f13634r = obj;
        return c3767d0;
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f13633q;
        if (i8 == 0) {
            AbstractC4759u.m7881Y(obj);
            C0283N c0283n = (C0283N) this.f13634r;
            C5128c0 c5128c0 = this.f13635s;
            C5128c0 c5128c02 = this.f13636t;
            C3763C0 c3763c0 = new C3763C0(c5128c0, c5128c02, 0);
            C2294V9 c2294v9 = new C2294V9(26);
            C2294V9 c2294v92 = new C2294V9(27);
            C3036d c3036d = new C3036d(c0283n, c5128c0, c5128c02, 3);
            this.f13633q = 1;
            if (AbstractC11956J.m19185e(c0283n, c3763c0, c2294v9, c2294v92, c3036d, this) == enumC2975a) {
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
