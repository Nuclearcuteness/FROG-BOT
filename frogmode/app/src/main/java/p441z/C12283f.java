package p441z;

import p003A2.C0064d0;
import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5042c;
import p186V6.InterfaceC5044e;
import p195W6.AbstractC5445l;
import p195W6.C5454u;
import p293h7.InterfaceC7631D;
import p407v.AbstractC11330D0;
import p407v.AbstractC11365d;
import p407v.C11328C0;
import p407v.C11368e0;
import p407v.C11383m;
import p407v.C11385n;
import p407v.C11405x;
import p432y.C11949F0;

/* renamed from: z.f */
/* loaded from: classes3.dex */
public final class C12283f extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public C5454u f51885q;

    /* renamed from: r */
    public int f51886r;

    /* renamed from: s */
    public final /* synthetic */ C12286i f51887s;

    /* renamed from: t */
    public final /* synthetic */ float f51888t;

    /* renamed from: u */
    public final /* synthetic */ AbstractC5445l f51889u;

    /* renamed from: v */
    public final /* synthetic */ C11949F0 f51890v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public C12283f(C12286i c12286i, float f8, InterfaceC5042c interfaceC5042c, C11949F0 c11949f0, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f51887s = c12286i;
        this.f51888t = f8;
        this.f51889u = (AbstractC5445l) interfaceC5042c;
        this.f51890v = c11949f0;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C12283f) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    /* JADX WARN: Type inference failed for: r3v0, types: [V6.c, W6.l] */
    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C12283f(this.f51887s, this.f51888t, this.f51889u, this.f51890v, interfaceC2717d);
    }

    /* JADX WARN: Type inference failed for: r3v0, types: [V6.c, W6.l] */
    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        C12283f c12283f;
        C5454u c5454u;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f51886r;
        ?? r3 = this.f51889u;
        C12286i c12286i = this.f51887s;
        if (i8 == 0) {
            AbstractC4759u.m7881Y(obj);
            C11405x c11405x = c12286i.f51898b;
            C11328C0 c11328c0 = AbstractC11330D0.f48070a;
            C0064d0 c0064d0 = new C0064d0(c11405x.f48422a);
            C11385n c11385n = new C11385n(0.0f);
            float f8 = this.f51888t;
            float mo19496a = c12286i.f51897a.mo19496a(f8, ((C11385n) c0064d0.m224t(c11385n, new C11385n(f8))).f48313a);
            if (Float.isNaN(mo19496a)) {
                throw new IllegalStateException("calculateApproachOffset returned NaN. Please use a valid value.");
            }
            C5454u c5454u2 = new C5454u();
            float signum = Math.signum(f8) * Math.abs(mo19496a);
            c5454u2.f22110m = signum;
            r3.mo350c(new Float(signum));
            float f9 = c5454u2.f22110m;
            C12282e c12282e = new C12282e(c5454u2, r3, 1);
            this.f51885q = c5454u2;
            this.f51886r = 1;
            c12283f = this;
            obj = C12286i.m19498b(this.f51887s, this.f51890v, f9, this.f51888t, c12282e, c12283f);
            if (obj != enumC2975a) {
                c5454u = c5454u2;
            }
        }
        if (i8 != 1) {
            if (i8 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC4759u.m7881Y(obj);
            return obj;
        }
        c5454u = this.f51885q;
        AbstractC4759u.m7881Y(obj);
        c12283f = this;
        C11383m c11383m = (C11383m) obj;
        float mo19497b = c12286i.f51897a.mo19497b(((Number) c11383m.m18605a()).floatValue());
        if (Float.isNaN(mo19497b)) {
            throw new IllegalStateException("calculateSnapOffset returned NaN. Please use a valid value.");
        }
        c5454u.f22110m = mo19497b;
        C11383m m18581l = AbstractC11365d.m18581l(c11383m, 0.0f, 0.0f, 30);
        C11368e0 c11368e0 = c12286i.f51899c;
        C12282e c12282e2 = new C12282e(c5454u, r3, 0);
        c12283f.f51885q = null;
        c12283f.f51886r = 2;
        Object m19502b = AbstractC12290m.m19502b(c12283f.f51890v, mo19497b, mo19497b, m18581l, c11368e0, c12282e2, c12283f);
        return m19502b == enumC2975a ? enumC2975a : m19502b;
    }
}
