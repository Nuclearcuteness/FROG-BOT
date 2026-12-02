package p154S;

import p000A.C0015p;
import p041E6.C0900B;
import p062H0.AbstractC1382g;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p293h7.InterfaceC7631D;

/* renamed from: S.c */
/* loaded from: classes3.dex */
public final class C4010c extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f14734q;

    /* renamed from: r */
    public final /* synthetic */ C4023p f14735r;

    /* renamed from: s */
    public final /* synthetic */ C4011d f14736s;

    /* renamed from: t */
    public final /* synthetic */ C0015p f14737t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4010c(C4023p c4023p, C4011d c4011d, C0015p c0015p, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f14735r = c4023p;
        this.f14736s = c4011d;
        this.f14737t = c0015p;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C4010c) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C4010c(this.f14735r, this.f14736s, this.f14737t, interfaceC2717d);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f14734q;
        C0015p c0015p = this.f14737t;
        C4011d c4011d = this.f14736s;
        try {
            if (i8 == 0) {
                AbstractC4759u.m7881Y(obj);
                C4023p c4023p = this.f14735r;
                this.f14734q = 1;
                if (c4023p.m7197a(this) == enumC2975a) {
                    return enumC2975a;
                }
            } else {
                if (i8 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                AbstractC4759u.m7881Y(obj);
            }
            c4011d.f14738J.m17468g(c0015p);
            AbstractC1382g.m3009j(c4011d);
            return C0900B.f3255a;
        } catch (Throwable th) {
            c4011d.f14738J.m17468g(c0015p);
            AbstractC1382g.m3009j(c4011d);
            throw th;
        }
    }
}
