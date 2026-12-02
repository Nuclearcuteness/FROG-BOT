package p112N;

import p009B0.C0283N;
import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5042c;
import p186V6.InterfaceC5044e;

/* renamed from: N.y */
/* loaded from: classes3.dex */
public final class C3151y extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f11289q;

    /* renamed from: r */
    public /* synthetic */ Object f11290r;

    /* renamed from: s */
    public final /* synthetic */ InterfaceC5042c f11291s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3151y(InterfaceC5042c interfaceC5042c, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f11291s = interfaceC5042c;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C3151y) mo4m((InterfaceC2717d) obj2, (C0283N) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        C3151y c3151y = new C3151y(this.f11291s, interfaceC2717d);
        c3151y.f11290r = obj;
        return c3151y;
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f11289q;
        if (i8 == 0) {
            AbstractC4759u.m7881Y(obj);
            C0283N c0283n = (C0283N) this.f11290r;
            C3150x c3150x = new C3150x(this.f11291s, null);
            this.f11289q = 1;
            if (c0283n.m635y0(c3150x, this) == enumC2975a) {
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
