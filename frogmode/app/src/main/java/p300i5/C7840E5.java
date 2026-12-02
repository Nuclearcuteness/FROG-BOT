package p300i5;

import p009B0.C0283N;
import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p167T4.C4568l;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p340m7.C10207e;
import p415w.C11633D0;
import p432y.AbstractC12018j1;

/* renamed from: i5.E5 */
/* loaded from: classes3.dex */
public final class C7840E5 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f32191q;

    /* renamed from: r */
    public /* synthetic */ Object f32192r;

    /* renamed from: s */
    public final /* synthetic */ C10207e f32193s;

    /* renamed from: t */
    public final /* synthetic */ C11633D0 f32194t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7840E5(C10207e c10207e, C11633D0 c11633d0, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f32193s = c10207e;
        this.f32194t = c11633d0;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C7840E5) mo4m((InterfaceC2717d) obj2, (C0283N) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        C7840E5 c7840e5 = new C7840E5(this.f32193s, this.f32194t, interfaceC2717d);
        c7840e5.f32192r = obj;
        return c7840e5;
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f32191q;
        if (i8 == 0) {
            AbstractC4759u.m7881Y(obj);
            C0283N c0283n = (C0283N) this.f32192r;
            C4568l c4568l = new C4568l(this.f32193s, this.f32194t);
            this.f32191q = 1;
            if (AbstractC12018j1.m19210f(c0283n, null, null, c4568l, this, 7) == enumC2975a) {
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
