package p415w;

import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p293h7.InterfaceC7631D;

/* renamed from: w.N */
/* loaded from: classes.dex */
public final class C11644N extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f49343q;

    /* renamed from: r */
    public final /* synthetic */ C11645O f49344r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C11644N(C11645O c11645o, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f49344r = c11645o;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C11644N) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C11644N(this.f49344r, interfaceC2717d);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f49343q;
        if (i8 == 0) {
            AbstractC4759u.m7881Y(obj);
            this.f49343q = 1;
            if (AbstractC4759u.m7877U(this.f49344r, null, this) == enumC2975a) {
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
