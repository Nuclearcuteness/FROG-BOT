package p188W;

import java.util.ArrayList;
import p001A0.C0020b;
import p004A3.C0113E;
import p093K6.InterfaceC2717d;
import p093K6.InterfaceC2721h;
import p093K6.InterfaceC2722i;
import p093K6.InterfaceC2723j;
import p102L6.EnumC2975a;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5042c;
import p186V6.InterfaceC5044e;
import p293h7.C7691l;

/* renamed from: W.g */
/* loaded from: classes.dex */
public final class C5135g implements InterfaceC5114V {

    /* renamed from: m */
    public final C0020b f20668m;

    /* renamed from: o */
    public Throwable f20670o;

    /* renamed from: n */
    public final Object f20669n = new Object();

    /* renamed from: p */
    public ArrayList f20671p = new ArrayList();

    /* renamed from: q */
    public ArrayList f20672q = new ArrayList();

    /* renamed from: r */
    public final C5131e f20673r = new C5131e(0);

    public C5135g(C0020b c0020b) {
        this.f20668m = c0020b;
    }

    /* renamed from: a */
    public static final void m8394a(C5135g c5135g, Throwable th) {
        synchronized (c5135g.f20669n) {
            try {
                if (c5135g.f20670o != null) {
                    return;
                }
                c5135g.f20670o = th;
                ArrayList arrayList = c5135g.f20671p;
                int size = arrayList.size();
                for (int i8 = 0; i8 < size; i8++) {
                    ((C5133f) arrayList.get(i8)).f20667b.mo623k(AbstractC4759u.m7903z(th));
                }
                c5135g.f20671p.clear();
                c5135g.f20673r.set(0);
            } catch (Throwable th2) {
                throw th2;
            }
        }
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
        C5133f c5133f = new C5133f(interfaceC5042c, c7691l);
        synchronized (this.f20669n) {
            Throwable th = this.f20670o;
            if (th != null) {
                c7691l.mo623k(AbstractC4759u.m7903z(th));
            } else {
                boolean isEmpty = this.f20671p.isEmpty();
                this.f20671p.add(c5133f);
                if (isEmpty) {
                    this.f20673r.set(1);
                }
                c7691l.m13312w(new C0113E(this, 14, c5133f));
                if (isEmpty) {
                    try {
                        this.f20668m.mo15a();
                    } catch (Throwable th2) {
                        m8394a(this, th2);
                    }
                }
            }
        }
        Object m13309t = c7691l.m13309t();
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        return m13309t;
    }

    /* renamed from: d */
    public final void m8395d(long j8) {
        Object m7903z;
        synchronized (this.f20669n) {
            try {
                ArrayList arrayList = this.f20671p;
                this.f20671p = this.f20672q;
                this.f20672q = arrayList;
                this.f20673r.set(0);
                int size = arrayList.size();
                for (int i8 = 0; i8 < size; i8++) {
                    C5133f c5133f = (C5133f) arrayList.get(i8);
                    c5133f.getClass();
                    try {
                        m7903z = c5133f.f20666a.mo350c(Long.valueOf(j8));
                    } catch (Throwable th) {
                        m7903z = AbstractC4759u.m7903z(th);
                    }
                    c5133f.f20667b.mo623k(m7903z);
                }
                arrayList.clear();
            } catch (Throwable th2) {
                throw th2;
            }
        }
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
