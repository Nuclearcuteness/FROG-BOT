package p248c5;

import com.anilili.data.model.Media;
import p009B0.C0283N;
import p018C0.C0430d;
import p041E6.C0900B;
import p066H4.C1471x;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p133P4.C3510a;
import p174U3.AbstractC4759u;
import p184V4.C4989k;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5042c;
import p186V6.InterfaceC5044e;
import p340m7.C10207e;
import p425x0.InterfaceC11884a;
import p432y.AbstractC11956J;

/* renamed from: c5.y */
/* loaded from: classes3.dex */
public final class C6560y extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f26511q;

    /* renamed from: r */
    public /* synthetic */ Object f26512r;

    /* renamed from: s */
    public final /* synthetic */ C6535S f26513s;

    /* renamed from: t */
    public final /* synthetic */ C10207e f26514t;

    /* renamed from: u */
    public final /* synthetic */ InterfaceC5040a f26515u;

    /* renamed from: v */
    public final /* synthetic */ InterfaceC5042c f26516v;

    /* renamed from: w */
    public final /* synthetic */ Media f26517w;

    /* renamed from: x */
    public final /* synthetic */ InterfaceC11884a f26518x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6560y(C6535S c6535s, C10207e c10207e, InterfaceC5040a interfaceC5040a, InterfaceC5042c interfaceC5042c, Media media, InterfaceC11884a interfaceC11884a, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f26513s = c6535s;
        this.f26514t = c10207e;
        this.f26515u = interfaceC5040a;
        this.f26516v = interfaceC5042c;
        this.f26517w = media;
        this.f26518x = interfaceC11884a;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C6560y) mo4m((InterfaceC2717d) obj2, (C0283N) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        C6560y c6560y = new C6560y(this.f26513s, this.f26514t, this.f26515u, this.f26516v, this.f26517w, this.f26518x, interfaceC2717d);
        c6560y.f26512r = obj;
        return c6560y;
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f26511q;
        if (i8 == 0) {
            AbstractC4759u.m7881Y(obj);
            C0283N c0283n = (C0283N) this.f26512r;
            C0430d c0430d = new C0430d();
            C6535S c6535s = this.f26513s;
            C3510a c3510a = new C3510a(c0430d, c6535s, c0283n, 19);
            C10207e c10207e = this.f26514t;
            C6556u c6556u = new C6556u(c0430d, c10207e, c6535s, this.f26515u, this.f26516v, this.f26517w, 0);
            C1471x c1471x = new C1471x(c10207e, 26, c6535s);
            C4989k c4989k = new C4989k(c6535s, c0430d, this.f26518x, c10207e, 6);
            this.f26511q = 1;
            if (AbstractC11956J.m19185e(c0283n, c3510a, c6556u, c1471x, c4989k, this) == enumC2975a) {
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
