package p193W4;

import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p188W.InterfaceC5122Z;
import p293h7.AbstractC7635F;
import p293h7.AbstractC7655P;
import p302i7.C8383e;
import p340m7.AbstractC10217o;
import p357o7.C10363e;

/* renamed from: W4.U0 */
/* loaded from: classes3.dex */
public final class C5307U0 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f21474q;

    /* renamed from: r */
    public /* synthetic */ Object f21475r;

    /* renamed from: s */
    public final /* synthetic */ InterfaceC5122Z f21476s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5307U0(InterfaceC5122Z interfaceC5122Z, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f21476s = interfaceC5122Z;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C5307U0) mo4m((InterfaceC2717d) obj2, (C5319Y0) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        C5307U0 c5307u0 = new C5307U0(this.f21476s, interfaceC2717d);
        c5307u0.f21475r = obj;
        return c5307u0;
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f21474q;
        if (i8 == 0) {
            AbstractC4759u.m7881Y(obj);
            C5319Y0 c5319y0 = (C5319Y0) this.f21475r;
            C10363e c10363e = AbstractC7655P.f31475a;
            C8383e c8383e = AbstractC10217o.f43607a.f36049r;
            C5304T0 c5304t0 = new C5304T0(c5319y0, this.f21476s, null);
            this.f21474q = 1;
            if (AbstractC7635F.m13216H(c8383e, c5304t0, this) == enumC2975a) {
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
