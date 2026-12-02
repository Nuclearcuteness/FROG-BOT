package p329l5;

import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p159S4.C4077H0;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p293h7.InterfaceC7631D;

/* renamed from: l5.x3 */
/* loaded from: classes3.dex */
public final class C10036x3 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f43058q;

    /* renamed from: r */
    public final /* synthetic */ C4077H0 f43059r;

    /* renamed from: s */
    public final /* synthetic */ int f43060s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C10036x3(C4077H0 c4077h0, int i8, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f43059r = c4077h0;
        this.f43060s = i8;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C10036x3) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C10036x3(this.f43059r, this.f43060s, interfaceC2717d);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f43058q;
        if (i8 != 0) {
            if (i8 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC4759u.m7881Y(obj);
            return obj;
        }
        AbstractC4759u.m7881Y(obj);
        this.f43058q = 1;
        Object m7249m = this.f43059r.m7249m(this.f43060s, this);
        return m7249m == enumC2975a ? enumC2975a : m7249m;
    }
}
