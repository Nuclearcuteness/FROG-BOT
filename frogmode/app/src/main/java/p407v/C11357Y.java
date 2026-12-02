package p407v;

import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5042c;
import p293h7.AbstractC7635F;

/* renamed from: v.Y */
/* loaded from: classes3.dex */
public final class C11357Y extends AbstractC3103i implements InterfaceC5042c {

    /* renamed from: q */
    public int f48174q;

    /* renamed from: r */
    public final /* synthetic */ Object f48175r;

    /* renamed from: s */
    public final /* synthetic */ Object f48176s;

    /* renamed from: t */
    public final /* synthetic */ C11362b0 f48177t;

    /* renamed from: u */
    public final /* synthetic */ C11400u0 f48178u;

    /* renamed from: v */
    public final /* synthetic */ float f48179v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C11357Y(Object obj, Object obj2, C11362b0 c11362b0, C11400u0 c11400u0, float f8, InterfaceC2717d interfaceC2717d) {
        super(1, interfaceC2717d);
        this.f48175r = obj;
        this.f48176s = obj2;
        this.f48177t = c11362b0;
        this.f48178u = c11400u0;
        this.f48179v = f8;
    }

    @Override // p186V6.InterfaceC5042c
    /* renamed from: c */
    public final Object mo350c(Object obj) {
        C11400u0 c11400u0 = this.f48178u;
        float f8 = this.f48179v;
        return new C11357Y(this.f48175r, this.f48176s, this.f48177t, c11400u0, f8, (InterfaceC2717d) obj).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f48174q;
        if (i8 == 0) {
            AbstractC4759u.m7881Y(obj);
            C11356X c11356x = new C11356X(this.f48175r, this.f48176s, this.f48177t, this.f48178u, this.f48179v, null);
            this.f48174q = 1;
            if (AbstractC7635F.m13230k(c11356x, this) == enumC2975a) {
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
