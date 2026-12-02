package p043F;

import p004A3.C0143q;
import p004A3.C0149w;
import p009B0.C0307x;
import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p195W6.C5454u;
import p407v.AbstractC11365d;
import p407v.InterfaceC11381l;
import p432y.InterfaceC12023l0;

/* renamed from: F.M */
/* loaded from: classes.dex */
public final class C0957M extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f3468q;

    /* renamed from: r */
    public /* synthetic */ Object f3469r;

    /* renamed from: s */
    public final /* synthetic */ C0143q f3470s;

    /* renamed from: t */
    public final /* synthetic */ int f3471t;

    /* renamed from: u */
    public final /* synthetic */ C0307x f3472u;

    /* renamed from: v */
    public final /* synthetic */ float f3473v;

    /* renamed from: w */
    public final /* synthetic */ InterfaceC11381l f3474w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0957M(C0143q c0143q, int i8, C0307x c0307x, float f8, InterfaceC11381l interfaceC11381l, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f3470s = c0143q;
        this.f3471t = i8;
        this.f3472u = c0307x;
        this.f3473v = f8;
        this.f3474w = interfaceC11381l;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C0957M) mo4m((InterfaceC2717d) obj2, (InterfaceC12023l0) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        C0957M c0957m = new C0957M(this.f3470s, this.f3471t, this.f3472u, this.f3473v, this.f3474w, interfaceC2717d);
        c0957m.f3469r = obj;
        return c0957m;
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        int i8;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i9 = this.f3468q;
        if (i9 == 0) {
            AbstractC4759u.m7881Y(obj);
            InterfaceC12023l0 interfaceC12023l0 = (InterfaceC12023l0) this.f3469r;
            int i10 = this.f3471t;
            this.f3470s.mo3i(interfaceC12023l0, new Integer(i10));
            C0307x c0307x = this.f3472u;
            boolean z8 = i10 > ((AbstractC0954J) c0307x.f990n).f3445d;
            int mo730g = c0307x.mo730g();
            AbstractC0954J abstractC0954J = (AbstractC0954J) c0307x.f990n;
            int i11 = (mo730g - abstractC0954J.f3445d) + 1;
            if (((z8 && i10 > c0307x.mo730g()) || (!z8 && i10 < abstractC0954J.f3445d)) && Math.abs(i10 - abstractC0954J.f3445d) >= 3) {
                if (z8) {
                    int i12 = i8;
                    c0307x.mo727c(i12, 0);
                } else {
                    int i122 = i8;
                    c0307x.mo727c(i122, 0);
                }
            }
            float mo731h = c0307x.mo731h(i10) + this.f3473v;
            C0149w c0149w = new C0149w(new C5454u(), 7, interfaceC12023l0);
            this.f3468q = 1;
            if (AbstractC11365d.m18574e(0.0f, mo731h, this.f3474w, c0149w, this, 4) == enumC2975a) {
                return enumC2975a;
            }
        } else {
            if (i9 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC4759u.m7881Y(obj);
        }
        return C0900B.f3255a;
    }
}
