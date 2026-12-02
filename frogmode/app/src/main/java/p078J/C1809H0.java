package p078J;

import p000A.C0013n;
import p009B0.C0283N;
import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p188W.InterfaceC5122Z;
import p340m7.C10207e;
import p432y.AbstractC12018j1;

/* renamed from: J.H0 */
/* loaded from: classes3.dex */
public final class C1809H0 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f6478q;

    /* renamed from: r */
    public /* synthetic */ Object f6479r;

    /* renamed from: s */
    public final /* synthetic */ C10207e f6480s;

    /* renamed from: t */
    public final /* synthetic */ InterfaceC5122Z f6481t;

    /* renamed from: u */
    public final /* synthetic */ C0013n f6482u;

    /* renamed from: v */
    public final /* synthetic */ InterfaceC5122Z f6483v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1809H0(C10207e c10207e, InterfaceC5122Z interfaceC5122Z, C0013n c0013n, InterfaceC5122Z interfaceC5122Z2, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f6480s = c10207e;
        this.f6481t = interfaceC5122Z;
        this.f6482u = c0013n;
        this.f6483v = interfaceC5122Z2;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C1809H0) mo4m((InterfaceC2717d) obj2, (C0283N) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        C1809H0 c1809h0 = new C1809H0(this.f6480s, this.f6481t, this.f6482u, this.f6483v, interfaceC2717d);
        c1809h0.f6479r = obj;
        return c1809h0;
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f6478q;
        if (i8 == 0) {
            AbstractC4759u.m7881Y(obj);
            C0283N c0283n = (C0283N) this.f6479r;
            C1807G0 c1807g0 = new C1807G0(this.f6480s, this.f6481t, this.f6482u, null);
            C1867l c1867l = new C1867l(2, this.f6483v);
            this.f6478q = 1;
            if (AbstractC12018j1.m19208d(c0283n, c1807g0, c1867l, this) == enumC2975a) {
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
