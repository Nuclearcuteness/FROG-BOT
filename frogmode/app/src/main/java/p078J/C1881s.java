package p078J;

import p026D.C0510r;
import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p112N.C3117N;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p188W.AbstractC5157r;
import p188W.InterfaceC5122Z;
import p189W0.C5177C;
import p189W0.C5200n;
import p210Y3.C5755l;
import p293h7.InterfaceC7631D;

/* renamed from: J.s */
/* loaded from: classes3.dex */
public final class C1881s extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f6777q;

    /* renamed from: r */
    public final /* synthetic */ C1860h0 f6778r;

    /* renamed from: s */
    public final /* synthetic */ InterfaceC5122Z f6779s;

    /* renamed from: t */
    public final /* synthetic */ C5177C f6780t;

    /* renamed from: u */
    public final /* synthetic */ C3117N f6781u;

    /* renamed from: v */
    public final /* synthetic */ C5200n f6782v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1881s(C1860h0 c1860h0, InterfaceC5122Z interfaceC5122Z, C5177C c5177c, C3117N c3117n, C5200n c5200n, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f6778r = c1860h0;
        this.f6779s = interfaceC5122Z;
        this.f6780t = c5177c;
        this.f6781u = c3117n;
        this.f6782v = c5200n;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C1881s) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C1881s(this.f6778r, this.f6779s, this.f6780t, this.f6781u, this.f6782v, interfaceC2717d);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f6777q;
        C1860h0 c1860h0 = this.f6778r;
        try {
            if (i8 == 0) {
                AbstractC4759u.m7881Y(obj);
                C5755l m8581e0 = AbstractC5157r.m8581e0(new C0510r(2, this.f6779s));
                C1879r c1879r = new C1879r(c1860h0, this.f6780t, this.f6781u, this.f6782v, 0);
                this.f6777q = 1;
                if (m8581e0.mo5838b(c1879r, this) == enumC2975a) {
                    return enumC2975a;
                }
            } else {
                if (i8 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                AbstractC4759u.m7881Y(obj);
            }
            AbstractC1852d0.m3903f(c1860h0);
            return C0900B.f3255a;
        } catch (Throwable th) {
            AbstractC1852d0.m3903f(c1860h0);
            throw th;
        }
    }
}
