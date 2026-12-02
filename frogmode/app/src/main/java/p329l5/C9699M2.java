package p329l5;

import p009B0.C0283N;
import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p150R4.C3859a1;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p188W.C5130d0;
import p188W.InterfaceC5122Z;
import p248c5.C6556u;
import p293h7.InterfaceC7631D;
import p320k5.C9181U7;
import p407v.C11363c;
import p432y.AbstractC11956J;
import p432y.C11940B;
import p432y.C11948F;

/* renamed from: l5.M2 */
/* loaded from: classes3.dex */
public final class C9699M2 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f40970q;

    /* renamed from: r */
    public /* synthetic */ Object f40971r;

    /* renamed from: s */
    public final /* synthetic */ InterfaceC5122Z f40972s;

    /* renamed from: t */
    public final /* synthetic */ C11363c f40973t;

    /* renamed from: u */
    public final /* synthetic */ InterfaceC7631D f40974u;

    /* renamed from: v */
    public final /* synthetic */ C9181U7 f40975v;

    /* renamed from: w */
    public final /* synthetic */ InterfaceC5122Z f40976w;

    /* renamed from: x */
    public final /* synthetic */ C5130d0 f40977x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9699M2(InterfaceC5122Z interfaceC5122Z, C11363c c11363c, InterfaceC7631D interfaceC7631D, C9181U7 c9181u7, InterfaceC5122Z interfaceC5122Z2, C5130d0 c5130d0, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f40972s = interfaceC5122Z;
        this.f40973t = c11363c;
        this.f40974u = interfaceC7631D;
        this.f40975v = c9181u7;
        this.f40976w = interfaceC5122Z2;
        this.f40977x = c5130d0;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C9699M2) mo4m((InterfaceC2717d) obj2, (C0283N) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        C9699M2 c9699m2 = new C9699M2(this.f40972s, this.f40973t, this.f40974u, this.f40975v, this.f40976w, this.f40977x, interfaceC2717d);
        c9699m2.f40971r = obj;
        return c9699m2;
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f40970q;
        if (i8 == 0) {
            AbstractC4759u.m7881Y(obj);
            C0283N c0283n = (C0283N) this.f40971r;
            if (!AbstractC9761T2.m15925n(this.f40972s)) {
                C9181U7 c9181u7 = this.f40975v;
                InterfaceC5122Z interfaceC5122Z = this.f40976w;
                C5130d0 c5130d0 = this.f40977x;
                C11363c c11363c = this.f40973t;
                InterfaceC7631D interfaceC7631D = this.f40974u;
                C6556u c6556u = new C6556u(c0283n, c11363c, interfaceC7631D, c9181u7, interfaceC5122Z, c5130d0, 5);
                C3859a1 c3859a1 = new C3859a1(interfaceC7631D, 19, c11363c);
                this.f40970q = 1;
                float f8 = AbstractC11956J.f50512a;
                if (AbstractC11956J.m19186f(c0283n, C11948F.f50475o, c6556u, C11940B.f50430p, c3859a1, this) == enumC2975a) {
                    return enumC2975a;
                }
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
