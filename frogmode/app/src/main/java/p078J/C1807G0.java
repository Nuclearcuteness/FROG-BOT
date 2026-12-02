package p078J;

import p000A.C0013n;
import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5045f;
import p188W.InterfaceC5122Z;
import p293h7.AbstractC7635F;
import p340m7.C10207e;
import p350o0.C10333c;
import p432y.C12008g0;

/* renamed from: J.G0 */
/* loaded from: classes3.dex */
public final class C1807G0 extends AbstractC3103i implements InterfaceC5045f {

    /* renamed from: q */
    public int f6470q;

    /* renamed from: r */
    public /* synthetic */ C12008g0 f6471r;

    /* renamed from: s */
    public /* synthetic */ long f6472s;

    /* renamed from: t */
    public final /* synthetic */ C10207e f6473t;

    /* renamed from: u */
    public final /* synthetic */ InterfaceC5122Z f6474u;

    /* renamed from: v */
    public final /* synthetic */ C0013n f6475v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1807G0(C10207e c10207e, InterfaceC5122Z interfaceC5122Z, C0013n c0013n, InterfaceC2717d interfaceC2717d) {
        super(3, interfaceC2717d);
        this.f6473t = c10207e;
        this.f6474u = interfaceC5122Z;
        this.f6475v = c0013n;
    }

    @Override // p186V6.InterfaceC5045f
    /* renamed from: e */
    public final Object mo360e(Object obj, Object obj2, Object obj3) {
        long j8 = ((C10333c) obj2).f44133a;
        C1807G0 c1807g0 = new C1807G0(this.f6473t, this.f6474u, this.f6475v, (InterfaceC2717d) obj3);
        c1807g0.f6471r = (C12008g0) obj;
        c1807g0.f6472s = j8;
        return c1807g0.mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f6470q;
        C10207e c10207e = this.f6473t;
        if (i8 == 0) {
            AbstractC4759u.m7881Y(obj);
            C12008g0 c12008g0 = this.f6471r;
            AbstractC7635F.m13243x(c10207e, null, null, new C1803E0(this.f6474u, this.f6472s, this.f6475v, null), 3);
            this.f6470q = 1;
            obj = c12008g0.m19204d(this);
            if (obj == enumC2975a) {
                return enumC2975a;
            }
        } else {
            if (i8 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC4759u.m7881Y(obj);
        }
        AbstractC7635F.m13243x(c10207e, null, null, new C1805F0(this.f6474u, ((Boolean) obj).booleanValue(), this.f6475v, null), 3);
        return C0900B.f3255a;
    }
}
