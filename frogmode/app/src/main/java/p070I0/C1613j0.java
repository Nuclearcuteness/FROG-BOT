package p070I0;

import android.view.Choreographer;
import java.util.ArrayList;
import p004A3.C0113E;
import p025C7.C0471c;
import p026D.C0513u;
import p041E6.C0900B;
import p093K6.C2718e;
import p093K6.InterfaceC2717d;
import p093K6.InterfaceC2721h;
import p093K6.InterfaceC2722i;
import p093K6.InterfaceC2723j;
import p102L6.EnumC2975a;
import p174U3.AbstractC4759u;
import p184V4.C5000n1;
import p186V6.InterfaceC5042c;
import p186V6.InterfaceC5044e;
import p188W.C5112U;
import p188W.C5138h0;
import p188W.InterfaceC5114V;
import p195W6.AbstractC5444k;
import p293h7.C7691l;

/* renamed from: I0.j0 */
/* loaded from: classes.dex */
public final class C1613j0 implements InterfaceC5114V {

    /* renamed from: m */
    public final /* synthetic */ int f5653m;

    /* renamed from: n */
    public final Object f5654n;

    /* renamed from: o */
    public final Object f5655o;

    public C1613j0(Choreographer choreographer, C1607h0 c1607h0) {
        this.f5653m = 0;
        this.f5654n = choreographer;
        this.f5655o = c1607h0;
    }

    /* renamed from: a */
    private final Object m3547a(InterfaceC5042c interfaceC5042c, InterfaceC2717d interfaceC2717d) {
        C1607h0 c1607h0 = (C1607h0) this.f5655o;
        if (c1607h0 == null) {
            InterfaceC2721h mo3363z = interfaceC2717d.mo620h().mo3363z(C2718e.f9704m);
            c1607h0 = mo3363z instanceof C1607h0 ? (C1607h0) mo3363z : null;
        }
        C7691l c7691l = new C7691l(1, AbstractC4759u.m7870L(interfaceC2717d));
        c7691l.m13310u();
        ChoreographerFrameCallbackC1610i0 choreographerFrameCallbackC1610i0 = new ChoreographerFrameCallbackC1610i0(c7691l, this, interfaceC5042c);
        if (c1607h0 == null || !AbstractC5444k.m9023c(c1607h0.f5639o, (Choreographer) this.f5654n)) {
            ((Choreographer) this.f5654n).postFrameCallback(choreographerFrameCallbackC1610i0);
            c7691l.m13312w(new C0513u(this, 4, choreographerFrameCallbackC1610i0));
        } else {
            synchronized (c1607h0.f5641q) {
                c1607h0.f5643s.add(choreographerFrameCallbackC1610i0);
                if (!c1607h0.f5646v) {
                    c1607h0.f5646v = true;
                    c1607h0.f5639o.postFrameCallback(c1607h0.f5647w);
                }
            }
            c7691l.m13312w(new C0113E(c1607h0, 8, choreographerFrameCallbackC1610i0));
        }
        Object m13309t = c7691l.m13309t();
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        return m13309t;
    }

    @Override // p093K6.InterfaceC2723j
    /* renamed from: E */
    public final InterfaceC2723j mo3359E(InterfaceC2722i interfaceC2722i) {
        switch (this.f5653m) {
        }
        return AbstractC4759u.m7872N(this, interfaceC2722i);
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0027  */
    /* JADX WARN: Removed duplicated region for block: B:22:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x003f  */
    @Override // p188W.InterfaceC5114V
    /* renamed from: O */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo3548O(InterfaceC5042c interfaceC5042c, InterfaceC2717d interfaceC2717d) {
        C5138h0 c5138h0;
        EnumC2975a enumC2975a;
        int i8;
        Object m13309t;
        C1613j0 c1613j0;
        Object mo3548O;
        switch (this.f5653m) {
            case 0:
                return m3547a(interfaceC5042c, interfaceC2717d);
            default:
                if (interfaceC2717d instanceof C5138h0) {
                    c5138h0 = (C5138h0) interfaceC2717d;
                    int i9 = c5138h0.f20683t;
                    if ((i9 & Integer.MIN_VALUE) != 0) {
                        c5138h0.f20683t = i9 - Integer.MIN_VALUE;
                        Object obj = c5138h0.f20681r;
                        enumC2975a = EnumC2975a.f10724m;
                        i8 = c5138h0.f20683t;
                        if (i8 != 0) {
                            AbstractC4759u.m7881Y(obj);
                            C0471c c0471c = (C0471c) this.f5655o;
                            c5138h0.f20679p = this;
                            c5138h0.f20680q = interfaceC5042c;
                            c5138h0.f20683t = 1;
                            if (c0471c.m1185g()) {
                                m13309t = C0900B.f3255a;
                            } else {
                                C7691l c7691l = new C7691l(1, AbstractC4759u.m7870L(c5138h0));
                                c7691l.m13310u();
                                synchronized (c0471c.f1651c) {
                                    ((ArrayList) c0471c.f1649a).add(c7691l);
                                }
                                c7691l.m13312w(new C5000n1(c0471c, 2, c7691l));
                                m13309t = c7691l.m13309t();
                                if (m13309t != enumC2975a) {
                                    m13309t = C0900B.f3255a;
                                }
                            }
                            if (m13309t != enumC2975a) {
                                c1613j0 = this;
                            }
                            return enumC2975a;
                        }
                        if (i8 != 1) {
                            if (i8 != 2) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            AbstractC4759u.m7881Y(obj);
                            return obj;
                        }
                        interfaceC5042c = c5138h0.f20680q;
                        c1613j0 = c5138h0.f20679p;
                        AbstractC4759u.m7881Y(obj);
                        InterfaceC5114V interfaceC5114V = (InterfaceC5114V) c1613j0.f5654n;
                        c5138h0.f20679p = null;
                        c5138h0.f20680q = null;
                        c5138h0.f20683t = 2;
                        mo3548O = interfaceC5114V.mo3548O(interfaceC5042c, c5138h0);
                        if (mo3548O != enumC2975a) {
                            return mo3548O;
                        }
                        return enumC2975a;
                    }
                }
                c5138h0 = new C5138h0(this, interfaceC2717d);
                Object obj2 = c5138h0.f20681r;
                enumC2975a = EnumC2975a.f10724m;
                i8 = c5138h0.f20683t;
                if (i8 != 0) {
                }
                InterfaceC5114V interfaceC5114V2 = (InterfaceC5114V) c1613j0.f5654n;
                c5138h0.f20679p = null;
                c5138h0.f20680q = null;
                c5138h0.f20683t = 2;
                mo3548O = interfaceC5114V2.mo3548O(interfaceC5042c, c5138h0);
                if (mo3548O != enumC2975a) {
                }
                return enumC2975a;
        }
    }

    @Override // p093K6.InterfaceC2721h
    public final InterfaceC2722i getKey() {
        switch (this.f5653m) {
        }
        return C5112U.f20647n;
    }

    @Override // p093K6.InterfaceC2723j
    /* renamed from: m */
    public final Object mo3361m(Object obj, InterfaceC5044e interfaceC5044e) {
        switch (this.f5653m) {
        }
        return interfaceC5044e.mo3i(obj, this);
    }

    @Override // p093K6.InterfaceC2723j
    /* renamed from: t */
    public final InterfaceC2723j mo3362t(InterfaceC2723j interfaceC2723j) {
        switch (this.f5653m) {
        }
        return AbstractC4759u.m7874R(this, interfaceC2723j);
    }

    @Override // p093K6.InterfaceC2723j
    /* renamed from: z */
    public final InterfaceC2721h mo3363z(InterfaceC2722i interfaceC2722i) {
        switch (this.f5653m) {
        }
        return AbstractC4759u.m7866H(this, interfaceC2722i);
    }

    public C1613j0(InterfaceC5114V interfaceC5114V) {
        this.f5653m = 1;
        this.f5654n = interfaceC5114V;
        this.f5655o = new C0471c();
    }
}
