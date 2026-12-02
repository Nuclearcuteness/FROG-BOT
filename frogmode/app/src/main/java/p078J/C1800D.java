package p078J;

import p041E6.C0900B;
import p052G.C1168c;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p137Q0.C3613I;
import p137Q0.C3616L;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p189W0.C5176B;
import p189W0.InterfaceC5207u;
import p293h7.InterfaceC7631D;
import p350o0.C10334d;

/* renamed from: J.D */
/* loaded from: classes3.dex */
public final class C1800D extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f6424q;

    /* renamed from: r */
    public final /* synthetic */ C1168c f6425r;

    /* renamed from: s */
    public final /* synthetic */ C5176B f6426s;

    /* renamed from: t */
    public final /* synthetic */ C1860h0 f6427t;

    /* renamed from: u */
    public final /* synthetic */ C1825P0 f6428u;

    /* renamed from: v */
    public final /* synthetic */ InterfaceC5207u f6429v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1800D(C1168c c1168c, C5176B c5176b, C1860h0 c1860h0, C1825P0 c1825p0, InterfaceC5207u interfaceC5207u, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f6425r = c1168c;
        this.f6426s = c5176b;
        this.f6427t = c1860h0;
        this.f6428u = c1825p0;
        this.f6429v = interfaceC5207u;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C1800D) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C1800D(this.f6425r, this.f6426s, this.f6427t, this.f6428u, this.f6429v, interfaceC2717d);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        long m3932a;
        C10334d c10334d;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f6424q;
        C0900B c0900b = C0900B.f3255a;
        if (i8 != 0) {
            if (i8 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC4759u.m7881Y(obj);
            return c0900b;
        }
        AbstractC4759u.m7881Y(obj);
        C1884t0 c1884t0 = this.f6427t.f6642a;
        C3613I c3613i = this.f6428u.f6542a;
        this.f6424q = 1;
        int mo3886e = this.f6429v.mo3886e(C3616L.m6719d(this.f6426s.f20868b));
        if (mo3886e < c3613i.f13105a.f13095a.f13147m.length()) {
            c10334d = c3613i.m6699b(mo3886e);
        } else if (mo3886e != 0) {
            c10334d = c3613i.m6699b(mo3886e - 1);
        } else {
            m3932a = AbstractC1896z0.m3932a(c1884t0.f6787b, c1884t0.f6792g, c1884t0.f6793h, AbstractC1896z0.f6849a, 1);
            c10334d = new C10334d(0.0f, 0.0f, 1.0f, (int) (m3932a & 4294967295L));
        }
        Object m2386a = this.f6425r.m2386a(c10334d, this);
        if (m2386a != enumC2975a) {
            m2386a = c0900b;
        }
        return m2386a == enumC2975a ? enumC2975a : c0900b;
    }
}
