package p432y;

import p008B.C0247o0;
import p017C.C0417q;
import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p293h7.InterfaceC7692l0;

/* renamed from: y.i */
/* loaded from: classes.dex */
public final class C12013i extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f50710q;

    /* renamed from: r */
    public /* synthetic */ Object f50711r;

    /* renamed from: s */
    public final /* synthetic */ C12027m1 f50712s;

    /* renamed from: t */
    public final /* synthetic */ C12019k f50713t;

    /* renamed from: u */
    public final /* synthetic */ InterfaceC11998d f50714u;

    /* renamed from: v */
    public final /* synthetic */ InterfaceC7692l0 f50715v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C12013i(C12027m1 c12027m1, C12019k c12019k, InterfaceC11998d interfaceC11998d, InterfaceC7692l0 interfaceC7692l0, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f50712s = c12027m1;
        this.f50713t = c12019k;
        this.f50714u = interfaceC11998d;
        this.f50715v = interfaceC7692l0;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C12013i) mo4m((InterfaceC2717d) obj2, (C11953H0) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        C12013i c12013i = new C12013i(this.f50712s, this.f50713t, this.f50714u, this.f50715v, interfaceC2717d);
        c12013i.f50711r = obj;
        return c12013i;
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f50710q;
        if (i8 == 0) {
            AbstractC4759u.m7881Y(obj);
            C11953H0 c11953h0 = (C11953H0) this.f50711r;
            InterfaceC11998d interfaceC11998d = this.f50714u;
            C12019k c12019k = this.f50713t;
            float m19212y0 = C12019k.m19212y0(c12019k, interfaceC11998d);
            C12027m1 c12027m1 = this.f50712s;
            c12027m1.f50772e = m19212y0;
            C0247o0 c0247o0 = new C0247o0(c12019k, this.f50715v, c11953h0, 8);
            C0417q c0417q = new C0417q(c12019k, c12027m1, interfaceC11998d, 8);
            this.f50710q = 1;
            if (c12027m1.m19217a(c0247o0, c0417q, this) == enumC2975a) {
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
