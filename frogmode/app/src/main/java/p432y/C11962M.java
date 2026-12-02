package p432y;

import p004A3.C0140n;
import p009B0.C0283N;
import p018C0.C0430d;
import p041E6.C0900B;
import p078J.C1811I0;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p293h7.AbstractC7635F;
import p329l5.C9631E6;

/* renamed from: y.M */
/* loaded from: classes3.dex */
public final class C11962M extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f50543q;

    /* renamed from: r */
    public /* synthetic */ Object f50544r;

    /* renamed from: s */
    public final /* synthetic */ AbstractC11975T f50545s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C11962M(AbstractC11975T abstractC11975T, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f50545s = abstractC11975T;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C11962M) mo4m((InterfaceC2717d) obj2, (C0283N) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        C11962M c11962m = new C11962M(this.f50545s, interfaceC2717d);
        c11962m.f50544r = obj;
        return c11962m;
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f50543q;
        if (i8 == 0) {
            AbstractC4759u.m7881Y(obj);
            C0283N c0283n = (C0283N) this.f50544r;
            C0430d c0430d = new C0430d();
            AbstractC11975T abstractC11975T = this.f50545s;
            C11958K c11958k = new C11958K(abstractC11975T, c0283n, new C1811I0(abstractC11975T, 4, c0430d), new C9631E6(c0430d, 24, abstractC11975T), new C11960L(abstractC11975T, 0), new C11960L(abstractC11975T, 1), new C0140n(c0430d, 11, abstractC11975T), null);
            this.f50543q = 1;
            if (AbstractC7635F.m13230k(c11958k, this) == enumC2975a) {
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
