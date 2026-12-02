package p407v;

import java.util.concurrent.CancellationException;
import p035E.C0661S;
import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5042c;
import p195W6.C5453t;

/* renamed from: v.a */
/* loaded from: classes.dex */
public final class C11359a extends AbstractC3103i implements InterfaceC5042c {

    /* renamed from: q */
    public C11383m f48185q;

    /* renamed from: r */
    public C5453t f48186r;

    /* renamed from: s */
    public int f48187s;

    /* renamed from: t */
    public final /* synthetic */ C11363c f48188t;

    /* renamed from: u */
    public final /* synthetic */ Object f48189u;

    /* renamed from: v */
    public final /* synthetic */ C11384m0 f48190v;

    /* renamed from: w */
    public final /* synthetic */ long f48191w;

    /* renamed from: x */
    public final /* synthetic */ InterfaceC5042c f48192x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C11359a(C11363c c11363c, Object obj, C11384m0 c11384m0, long j8, InterfaceC5042c interfaceC5042c, InterfaceC2717d interfaceC2717d) {
        super(1, interfaceC2717d);
        this.f48188t = c11363c;
        this.f48189u = obj;
        this.f48190v = c11384m0;
        this.f48191w = j8;
        this.f48192x = interfaceC5042c;
    }

    @Override // p186V6.InterfaceC5042c
    /* renamed from: c */
    public final Object mo350c(Object obj) {
        C11384m0 c11384m0 = this.f48190v;
        return new C11359a(this.f48188t, this.f48189u, c11384m0, this.f48191w, this.f48192x, (InterfaceC2717d) obj).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        C5453t c5453t;
        C11383m c11383m;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f48187s;
        int i9 = 1;
        C11363c c11363c = this.f48188t;
        try {
            if (i8 == 0) {
                AbstractC4759u.m7881Y(obj);
                c11363c.f48220c.f48300o = (AbstractC11393r) c11363c.f48218a.f48066a.mo350c(this.f48189u);
                C11384m0 c11384m0 = this.f48190v;
                c11363c.f48222e.setValue(c11384m0.f48306c);
                c11363c.f48221d.setValue(Boolean.TRUE);
                C11383m c11383m2 = c11363c.f48220c;
                C11383m c11383m3 = new C11383m(c11383m2.f48298m, c11383m2.f48299n.getValue(), AbstractC11365d.m18580k(c11383m2.f48300o), c11383m2.f48301p, Long.MIN_VALUE, c11383m2.f48303r);
                C5453t c5453t2 = new C5453t();
                long j8 = this.f48191w;
                C0661S c0661s = new C0661S(c11363c, c11383m3, this.f48192x, c5453t2, 2);
                this.f48185q = c11383m3;
                this.f48186r = c5453t2;
                this.f48187s = 1;
                if (AbstractC11365d.m18573d(c11383m3, c11384m0, j8, c0661s, this) == enumC2975a) {
                    return enumC2975a;
                }
                c5453t = c5453t2;
                c11383m = c11383m3;
            } else {
                if (i8 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                c5453t = this.f48186r;
                c11383m = this.f48185q;
                AbstractC4759u.m7881Y(obj);
            }
            if (!c5453t.f22109m) {
                i9 = 2;
            }
            C11363c.m18565b(c11363c);
            return new C11377j(i9, c11383m);
        } catch (CancellationException e3) {
            C11363c.m18565b(c11363c);
            throw e3;
        }
    }
}
