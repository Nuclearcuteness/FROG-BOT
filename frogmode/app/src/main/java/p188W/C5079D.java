package p188W;

import android.view.Choreographer;
import p008B.C0208P;
import p093K6.InterfaceC2717d;
import p093K6.InterfaceC2721h;
import p093K6.InterfaceC2722i;
import p093K6.InterfaceC2723j;
import p102L6.EnumC2975a;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5042c;
import p186V6.InterfaceC5044e;
import p244c1.AbstractC6463r;
import p293h7.AbstractC7655P;
import p293h7.C7691l;
import p340m7.AbstractC10217o;
import p357o7.C10363e;

/* renamed from: W.D */
/* loaded from: classes3.dex */
public final class C5079D implements InterfaceC5114V {

    /* renamed from: m */
    public static final C5079D f20533m = new C5079D();

    /* renamed from: n */
    public static final Choreographer f20534n;

    static {
        C10363e c10363e = AbstractC7655P.f31475a;
        f20534n = (Choreographer) AbstractC6463r.m11170D(AbstractC10217o.f43607a.f36049r, new C5075B(2, null));
    }

    @Override // p093K6.InterfaceC2723j
    /* renamed from: E */
    public final InterfaceC2723j mo3359E(InterfaceC2722i interfaceC2722i) {
        return AbstractC4759u.m7872N(this, interfaceC2722i);
    }

    @Override // p188W.InterfaceC5114V
    /* renamed from: O */
    public final Object mo3548O(InterfaceC5042c interfaceC5042c, InterfaceC2717d interfaceC2717d) {
        C7691l c7691l = new C7691l(1, AbstractC4759u.m7870L(interfaceC2717d));
        c7691l.m13310u();
        ChoreographerFrameCallbackC5077C choreographerFrameCallbackC5077C = new ChoreographerFrameCallbackC5077C(interfaceC5042c, c7691l);
        f20534n.postFrameCallback(choreographerFrameCallbackC5077C);
        c7691l.m13312w(new C0208P(18, choreographerFrameCallbackC5077C));
        Object m13309t = c7691l.m13309t();
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        return m13309t;
    }

    @Override // p093K6.InterfaceC2721h
    public final InterfaceC2722i getKey() {
        return C5112U.f20647n;
    }

    @Override // p093K6.InterfaceC2723j
    /* renamed from: m */
    public final Object mo3361m(Object obj, InterfaceC5044e interfaceC5044e) {
        return interfaceC5044e.mo3i(obj, this);
    }

    @Override // p093K6.InterfaceC2723j
    /* renamed from: t */
    public final InterfaceC2723j mo3362t(InterfaceC2723j interfaceC2723j) {
        return AbstractC4759u.m7874R(this, interfaceC2723j);
    }

    @Override // p093K6.InterfaceC2723j
    /* renamed from: z */
    public final InterfaceC2721h mo3363z(InterfaceC2722i interfaceC2722i) {
        return AbstractC4759u.m7866H(this, interfaceC2722i);
    }
}
