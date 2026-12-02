package p293h7;

import java.util.ArrayList;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.Set;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import org.chromium.net.C10375b;
import p041E6.C0899A;
import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p093K6.InterfaceC2721h;
import p093K6.InterfaceC2722i;
import p093K6.InterfaceC2723j;
import p102L6.EnumC2975a;
import p111M6.AbstractC3097c;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5042c;
import p186V6.InterfaceC5044e;
import p195W6.AbstractC5433A;
import p195W6.AbstractC5444k;
import p271f3.AbstractC7166j;
import p273f5.C7200F0;
import p300i5.AbstractC7972S3;
import p340m7.AbstractC10219q;
import p340m7.C10213k;
import p340m7.C10225w;

/* renamed from: h7.x0 */
/* loaded from: classes.dex */
public class C7716x0 implements InterfaceC7692l0, InterfaceC7634E0 {

    /* renamed from: m */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f31560m = AtomicReferenceFieldUpdater.newUpdater(C7716x0.class, Object.class, "_state$volatile");

    /* renamed from: n */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f31561n = AtomicReferenceFieldUpdater.newUpdater(C7716x0.class, Object.class, "_parentHandle$volatile");
    private volatile /* synthetic */ Object _parentHandle$volatile;
    private volatile /* synthetic */ Object _state$volatile;

    public C7716x0(boolean z8) {
        this._state$volatile = z8 ? AbstractC7635F.f31457j : AbstractC7635F.f31456i;
    }

    /* renamed from: f0 */
    public static C7699p m13327f0(C10213k c10213k) {
        while (c10213k.mo13199j()) {
            C10213k m16320f = c10213k.m16320f();
            if (m16320f == null) {
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = C10213k.f43596n;
                Object obj = atomicReferenceFieldUpdater.get(c10213k);
                while (true) {
                    c10213k = (C10213k) obj;
                    if (!c10213k.mo13199j()) {
                        break;
                    }
                    obj = atomicReferenceFieldUpdater.get(c10213k);
                }
            } else {
                c10213k = m16320f;
            }
        }
        while (true) {
            c10213k = c10213k.m16323i();
            if (!c10213k.mo13199j()) {
                if (c10213k instanceof C7699p) {
                    return (C7699p) c10213k;
                }
                if (c10213k instanceof C7626A0) {
                    return null;
                }
            }
        }
    }

    /* renamed from: l0 */
    public static String m13328l0(Object obj) {
        if (!(obj instanceof C7706s0)) {
            return obj instanceof InterfaceC7680f0 ? ((InterfaceC7680f0) obj).mo13197b() ? "Active" : "New" : obj instanceof C7707t ? "Cancelled" : "Completed";
        }
        C7706s0 c7706s0 = (C7706s0) obj;
        return c7706s0.m13322d() ? "Cancelling" : c7706s0.m13323f() ? "Completing" : "Active";
    }

    @Override // p293h7.InterfaceC7692l0
    /* renamed from: B */
    public final CancellationException mo13200B() {
        CancellationException cancellationException;
        Object m13339V = m13339V();
        if (!(m13339V instanceof C7706s0)) {
            if (m13339V instanceof InterfaceC7680f0) {
                throw new IllegalStateException(("Job is still new or active: " + this).toString());
            }
            if (!(m13339V instanceof C7707t)) {
                return new C7694m0(getClass().getSimpleName().concat(" has completed normally"), null, this);
            }
            Throwable th = ((C7707t) m13339V).f31547a;
            cancellationException = th instanceof CancellationException ? (CancellationException) th : null;
            return cancellationException == null ? new C7694m0(mo13279J(), th, this) : cancellationException;
        }
        Throwable m13321c = ((C7706s0) m13339V).m13321c();
        if (m13321c == null) {
            throw new IllegalStateException(("Job is still new or active: " + this).toString());
        }
        String concat = getClass().getSimpleName().concat(" is cancelling");
        cancellationException = m13321c instanceof CancellationException ? (CancellationException) m13321c : null;
        if (cancellationException == null) {
            if (concat == null) {
                concat = mo13279J();
            }
            cancellationException = new C7694m0(concat, m13321c, this);
        }
        return cancellationException;
    }

    /* renamed from: C */
    public final Object m13329C(InterfaceC2717d interfaceC2717d) {
        Object m13339V;
        do {
            m13339V = m13339V();
            if (!(m13339V instanceof InterfaceC7680f0)) {
                if (m13339V instanceof C7707t) {
                    throw ((C7707t) m13339V).f31547a;
                }
                return AbstractC7635F.m13214F(m13339V);
            }
        } while (m13349k0(m13339V) < 0);
        C7702q0 c7702q0 = new C7702q0(AbstractC4759u.m7870L(interfaceC2717d), this);
        c7702q0.m13310u();
        c7702q0.m13313y(new C7685i(1, AbstractC7635F.m13240u(this, false, new C7662T(2, c7702q0), 3)));
        Object m13309t = c7702q0.m13309t();
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        return m13309t;
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x0036, code lost:
    
        if (r0 == p293h7.AbstractC7635F.f31452e) goto L75;
     */
    /* renamed from: D */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean m13330D(Object obj) {
        C10225w c10225w;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        Object obj2 = AbstractC7635F.f31451d;
        if (mo13316T()) {
            do {
                Object m13339V = m13339V();
                if (!(m13339V instanceof InterfaceC7680f0) || ((m13339V instanceof C7706s0) && ((C7706s0) m13339V).m13323f())) {
                    obj2 = AbstractC7635F.f31451d;
                    break;
                }
                obj2 = m13350m0(m13339V, new C7707t(m13334N(obj), false));
            } while (obj2 == AbstractC7635F.f31453f);
        }
        if (obj2 == AbstractC7635F.f31451d) {
            Throwable th = null;
            loop1: while (true) {
                Object m13339V2 = m13339V();
                if (!(m13339V2 instanceof C7706s0)) {
                    if (!(m13339V2 instanceof InterfaceC7680f0)) {
                        c10225w = AbstractC7635F.f31454g;
                        break;
                    }
                    if (th == null) {
                        th = m13334N(obj);
                    }
                    InterfaceC7680f0 interfaceC7680f0 = (InterfaceC7680f0) m13339V2;
                    if (interfaceC7680f0.mo13197b()) {
                        C7626A0 m13338U = m13338U(interfaceC7680f0);
                        if (m13338U == null) {
                            continue;
                        } else {
                            C7706s0 c7706s0 = new C7706s0(m13338U, th);
                            do {
                                atomicReferenceFieldUpdater = f31560m;
                                if (atomicReferenceFieldUpdater.compareAndSet(this, interfaceC7680f0, c7706s0)) {
                                    m13346g0(m13338U, th);
                                    c10225w = AbstractC7635F.f31451d;
                                    break loop1;
                                }
                            } while (atomicReferenceFieldUpdater.get(this) == interfaceC7680f0);
                        }
                    } else {
                        Object m13350m0 = m13350m0(m13339V2, new C7707t(th, false));
                        if (m13350m0 == AbstractC7635F.f31451d) {
                            throw new IllegalStateException(("Cannot happen in " + m13339V2).toString());
                        }
                        if (m13350m0 != AbstractC7635F.f31453f) {
                            obj2 = m13350m0;
                            break;
                        }
                    }
                } else {
                    synchronized (m13339V2) {
                        try {
                            C7706s0 c7706s02 = (C7706s0) m13339V2;
                            c7706s02.getClass();
                            if (C7706s0.f31544p.get(c7706s02) == AbstractC7635F.f31455h) {
                                c10225w = AbstractC7635F.f31454g;
                            } else {
                                boolean m13322d = ((C7706s0) m13339V2).m13322d();
                                if (th == null) {
                                    th = m13334N(obj);
                                }
                                ((C7706s0) m13339V2).m13320a(th);
                                Throwable m13321c = m13322d ? null : ((C7706s0) m13339V2).m13321c();
                                if (m13321c != null) {
                                    m13346g0(((C7706s0) m13339V2).f31545m, m13321c);
                                }
                                c10225w = AbstractC7635F.f31451d;
                            }
                        } catch (Throwable th2) {
                            throw th2;
                        }
                    }
                }
            }
            obj2 = c10225w;
        }
        if (obj2 != AbstractC7635F.f31451d && obj2 != AbstractC7635F.f31452e) {
            if (obj2 == AbstractC7635F.f31454g) {
                return false;
            }
            mo13260w(obj2);
            return true;
        }
        return true;
    }

    @Override // p093K6.InterfaceC2723j
    /* renamed from: E */
    public final InterfaceC2723j mo3359E(InterfaceC2722i interfaceC2722i) {
        return AbstractC4759u.m7872N(this, interfaceC2722i);
    }

    @Override // p293h7.InterfaceC7692l0
    /* renamed from: F */
    public final Object mo13201F(AbstractC3097c abstractC3097c) {
        Object m13339V;
        C0900B c0900b;
        do {
            m13339V = m13339V();
            boolean z8 = m13339V instanceof InterfaceC7680f0;
            c0900b = C0900B.f3255a;
            if (!z8) {
                AbstractC7635F.m13232m(abstractC3097c.mo620h());
                return c0900b;
            }
        } while (m13349k0(m13339V) < 0);
        C7691l c7691l = new C7691l(1, AbstractC4759u.m7870L(abstractC3097c));
        c7691l.m13310u();
        c7691l.m13313y(new C7685i(1, AbstractC7635F.m13240u(this, false, new C7662T(3, c7691l), 3)));
        Object m13309t = c7691l.m13309t();
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        if (m13309t != enumC2975a) {
            m13309t = c0900b;
        }
        return m13309t == enumC2975a ? m13309t : c0900b;
    }

    /* renamed from: G */
    public void mo13331G(CancellationException cancellationException) {
        m13330D(cancellationException);
    }

    /* renamed from: I */
    public final boolean m13332I(Throwable th) {
        if (mo13343b0()) {
            return true;
        }
        boolean z8 = th instanceof CancellationException;
        InterfaceC7697o interfaceC7697o = (InterfaceC7697o) f31561n.get(this);
        return (interfaceC7697o == null || interfaceC7697o == C7630C0.f31442m) ? z8 : interfaceC7697o.mo13208d(th) || z8;
    }

    /* renamed from: J */
    public String mo13279J() {
        return "Job was cancelled";
    }

    /* renamed from: K */
    public boolean mo13252K(Throwable th) {
        if (th instanceof CancellationException) {
            return true;
        }
        return m13330D(th) && mo13315R();
    }

    /* renamed from: L */
    public final void m13333L(InterfaceC7680f0 interfaceC7680f0, Object obj) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f31561n;
        InterfaceC7697o interfaceC7697o = (InterfaceC7697o) atomicReferenceFieldUpdater.get(this);
        if (interfaceC7697o != null) {
            interfaceC7697o.mo13207a();
            atomicReferenceFieldUpdater.set(this, C7630C0.f31442m);
        }
        C0899A c0899a = null;
        C7707t c7707t = obj instanceof C7707t ? (C7707t) obj : null;
        Throwable th = c7707t != null ? c7707t.f31547a : null;
        if (interfaceC7680f0 instanceof AbstractC7700p0) {
            try {
                ((AbstractC7700p0) interfaceC7680f0).mo13259c(th);
                return;
            } catch (Throwable th2) {
                mo13280X(new C0899A("Exception in completion handler " + interfaceC7680f0 + " for " + this, th2));
                return;
            }
        }
        C7626A0 mo13198e = interfaceC7680f0.mo13198e();
        if (mo13198e != null) {
            Object m16322h = mo13198e.m16322h();
            AbstractC5444k.m9026f(m16322h, "null cannot be cast to non-null type kotlinx.coroutines.internal.LockFreeLinkedListNode{ kotlinx.coroutines.internal.LockFreeLinkedListKt.Node }");
            for (C10213k c10213k = (C10213k) m16322h; !c10213k.equals(mo13198e); c10213k = c10213k.m16323i()) {
                if (c10213k instanceof AbstractC7700p0) {
                    AbstractC7700p0 abstractC7700p0 = (AbstractC7700p0) c10213k;
                    try {
                        abstractC7700p0.mo13259c(th);
                    } catch (Throwable th3) {
                        if (c0899a != null) {
                            AbstractC7972S3.m13597l(c0899a, th3);
                        } else {
                            c0899a = new C0899A("Exception in completion handler " + abstractC7700p0 + " for " + this, th3);
                        }
                    }
                }
            }
            if (c0899a != null) {
                mo13280X(c0899a);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v11, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r1v7, types: [java.lang.Throwable] */
    /* renamed from: N */
    public final Throwable m13334N(Object obj) {
        CancellationException cancellationException;
        if (obj instanceof Throwable) {
            return (Throwable) obj;
        }
        C7716x0 c7716x0 = (C7716x0) ((InterfaceC7634E0) obj);
        Object m13339V = c7716x0.m13339V();
        if (m13339V instanceof C7706s0) {
            cancellationException = ((C7706s0) m13339V).m13321c();
        } else if (m13339V instanceof C7707t) {
            cancellationException = ((C7707t) m13339V).f31547a;
        } else {
            if (m13339V instanceof InterfaceC7680f0) {
                throw new IllegalStateException(("Cannot be cancelling child in this state: " + m13339V).toString());
            }
            cancellationException = null;
        }
        CancellationException cancellationException2 = cancellationException instanceof CancellationException ? cancellationException : null;
        return cancellationException2 == null ? new C7694m0("Parent job is ".concat(m13328l0(m13339V)), cancellationException, c7716x0) : cancellationException2;
    }

    /* renamed from: P */
    public final Object m13335P(C7706s0 c7706s0, Object obj) {
        Throwable m13336Q;
        C7707t c7707t = obj instanceof C7707t ? (C7707t) obj : null;
        Throwable th = c7707t != null ? c7707t.f31547a : null;
        synchronized (c7706s0) {
            c7706s0.m13322d();
            ArrayList m13324g = c7706s0.m13324g(th);
            m13336Q = m13336Q(c7706s0, m13324g);
            if (m13336Q != null && m13324g.size() > 1) {
                Set newSetFromMap = Collections.newSetFromMap(new IdentityHashMap(m13324g.size()));
                int size = m13324g.size();
                int i8 = 0;
                while (i8 < size) {
                    Object obj2 = m13324g.get(i8);
                    i8++;
                    Throwable th2 = (Throwable) obj2;
                    if (th2 != m13336Q && th2 != m13336Q && !(th2 instanceof CancellationException) && newSetFromMap.add(th2)) {
                        AbstractC7972S3.m13597l(m13336Q, th2);
                    }
                }
            }
        }
        if (m13336Q != null && m13336Q != th) {
            obj = new C7707t(m13336Q, false);
        }
        if (m13336Q != null && (m13332I(m13336Q) || mo13246W(m13336Q))) {
            AbstractC5444k.m9026f(obj, "null cannot be cast to non-null type kotlinx.coroutines.CompletedExceptionally");
            C7707t.f31546b.compareAndSet((C7707t) obj, 0, 1);
        }
        mo13281h0(obj);
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f31560m;
        Object c7682g0 = obj instanceof InterfaceC7680f0 ? new C7682g0((InterfaceC7680f0) obj) : obj;
        while (!atomicReferenceFieldUpdater.compareAndSet(this, c7706s0, c7682g0) && atomicReferenceFieldUpdater.get(this) == c7706s0) {
        }
        m13333L(c7706s0, obj);
        return obj;
    }

    /* renamed from: Q */
    public final Throwable m13336Q(C7706s0 c7706s0, ArrayList arrayList) {
        Object obj;
        Object obj2 = null;
        if (arrayList.isEmpty()) {
            if (c7706s0.m13322d()) {
                return new C7694m0(mo13279J(), null, this);
            }
            return null;
        }
        int size = arrayList.size();
        int i8 = 0;
        int i9 = 0;
        while (true) {
            if (i9 >= size) {
                obj = null;
                break;
            }
            obj = arrayList.get(i9);
            i9++;
            if (!(((Throwable) obj) instanceof CancellationException)) {
                break;
            }
        }
        Throwable th = (Throwable) obj;
        if (th != null) {
            return th;
        }
        Throwable th2 = (Throwable) arrayList.get(0);
        if (th2 instanceof C7648L0) {
            int size2 = arrayList.size();
            while (true) {
                if (i8 >= size2) {
                    break;
                }
                Object obj3 = arrayList.get(i8);
                i8++;
                Throwable th3 = (Throwable) obj3;
                if (th3 != th2 && (th3 instanceof C7648L0)) {
                    obj2 = obj3;
                    break;
                }
            }
            Throwable th4 = (Throwable) obj2;
            if (th4 != null) {
                return th4;
            }
        }
        return th2;
    }

    /* renamed from: R */
    public boolean mo13315R() {
        return true;
    }

    /* renamed from: S */
    public final C10375b m13337S() {
        AbstractC5433A.m9010d(3, C7712v0.f31556u);
        AbstractC5433A.m9010d(3, C7714w0.f31558u);
        return new C10375b(this);
    }

    /* renamed from: T */
    public boolean mo13316T() {
        return this instanceof C7703r;
    }

    /* renamed from: U */
    public final C7626A0 m13338U(InterfaceC7680f0 interfaceC7680f0) {
        C7626A0 mo13198e = interfaceC7680f0.mo13198e();
        if (mo13198e != null) {
            return mo13198e;
        }
        if (interfaceC7680f0 instanceof C7663U) {
            return new C7626A0();
        }
        if (interfaceC7680f0 instanceof AbstractC7700p0) {
            m13348j0((AbstractC7700p0) interfaceC7680f0);
            return null;
        }
        throw new IllegalStateException(("State should have list: " + interfaceC7680f0).toString());
    }

    /* renamed from: V */
    public final Object m13339V() {
        while (true) {
            Object obj = f31560m.get(this);
            if (!(obj instanceof AbstractC10219q)) {
                return obj;
            }
            ((AbstractC10219q) obj).mo16312a(this);
        }
    }

    /* renamed from: W */
    public boolean mo13246W(Throwable th) {
        return false;
    }

    /* renamed from: Y */
    public final void m13340Y(InterfaceC7692l0 interfaceC7692l0) {
        C7630C0 c7630c0 = C7630C0.f31442m;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f31561n;
        if (interfaceC7692l0 == null) {
            atomicReferenceFieldUpdater.set(this, c7630c0);
            return;
        }
        interfaceC7692l0.start();
        InterfaceC7697o mo13204i = interfaceC7692l0.mo13204i(this);
        atomicReferenceFieldUpdater.set(this, mo13204i);
        if (m13342a0()) {
            mo13204i.mo13207a();
            atomicReferenceFieldUpdater.set(this, c7630c0);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:36:0x00b8, code lost:
    
        return r1;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v3, types: [h7.e0] */
    /* renamed from: Z */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final InterfaceC7660S m13341Z(boolean z8, boolean z9, InterfaceC7686i0 interfaceC7686i0) {
        AbstractC7700p0 abstractC7700p0;
        Throwable th;
        if (z8) {
            abstractC7700p0 = interfaceC7686i0 instanceof AbstractC7696n0 ? (AbstractC7696n0) interfaceC7686i0 : null;
            if (abstractC7700p0 == null) {
                abstractC7700p0 = new C7690k0(interfaceC7686i0);
            }
        } else {
            abstractC7700p0 = interfaceC7686i0 instanceof AbstractC7700p0 ? (AbstractC7700p0) interfaceC7686i0 : null;
            if (abstractC7700p0 == null) {
                abstractC7700p0 = new C7662T(1, interfaceC7686i0);
            }
        }
        abstractC7700p0.f31531p = this;
        while (true) {
            Object m13339V = m13339V();
            if (m13339V instanceof C7663U) {
                C7663U c7663u = (C7663U) m13339V;
                if (!c7663u.f31483m) {
                    C7626A0 c7626a0 = new C7626A0();
                    if (!c7663u.f31483m) {
                        c7626a0 = new C7678e0(c7626a0);
                    }
                    AbstractC7166j.m12524r(f31560m, this, c7663u, c7626a0);
                } else if (AbstractC7166j.m12532z(f31560m, this, (C7663U) m13339V, abstractC7700p0)) {
                    break;
                }
            } else {
                if (!(m13339V instanceof InterfaceC7680f0)) {
                    if (z9) {
                        C7707t c7707t = m13339V instanceof C7707t ? (C7707t) m13339V : null;
                        interfaceC7686i0.mo13259c(c7707t != null ? c7707t.f31547a : null);
                    }
                    return C7630C0.f31442m;
                }
                C7626A0 mo13198e = ((InterfaceC7680f0) m13339V).mo13198e();
                if (mo13198e == null) {
                    AbstractC5444k.m9026f(m13339V, "null cannot be cast to non-null type kotlinx.coroutines.JobNode");
                    m13348j0((AbstractC7700p0) m13339V);
                } else {
                    InterfaceC7660S interfaceC7660S = C7630C0.f31442m;
                    if (z8 && (m13339V instanceof C7706s0)) {
                        synchronized (m13339V) {
                            try {
                                th = ((C7706s0) m13339V).m13321c();
                                if (th != null) {
                                    if ((interfaceC7686i0 instanceof C7699p) && !((C7706s0) m13339V).m13323f()) {
                                    }
                                }
                                if (m13351v((InterfaceC7680f0) m13339V, mo13198e, abstractC7700p0)) {
                                    if (th == null) {
                                        return abstractC7700p0;
                                    }
                                    interfaceC7660S = abstractC7700p0;
                                }
                            } catch (Throwable th2) {
                                throw th2;
                            }
                        }
                    } else {
                        th = null;
                    }
                    if (th != null) {
                        if (z9) {
                            interfaceC7686i0.mo13259c(th);
                        }
                        return interfaceC7660S;
                    }
                    if (m13351v((InterfaceC7680f0) m13339V, mo13198e, abstractC7700p0)) {
                        break;
                    }
                }
            }
        }
    }

    /* renamed from: a0 */
    public final boolean m13342a0() {
        return !(m13339V() instanceof InterfaceC7680f0);
    }

    @Override // p293h7.InterfaceC7692l0
    /* renamed from: b */
    public boolean mo13202b() {
        Object m13339V = m13339V();
        return (m13339V instanceof InterfaceC7680f0) && ((InterfaceC7680f0) m13339V).mo13197b();
    }

    /* renamed from: b0 */
    public boolean mo13343b0() {
        return this instanceof C7679f;
    }

    @Override // p293h7.InterfaceC7692l0
    /* renamed from: c */
    public void mo13203c(CancellationException cancellationException) {
        if (cancellationException == null) {
            cancellationException = new C7694m0(mo13279J(), null, this);
        }
        mo13331G(cancellationException);
    }

    /* renamed from: c0 */
    public final boolean m13344c0(Object obj) {
        Object m13350m0;
        do {
            m13350m0 = m13350m0(m13339V(), obj);
            if (m13350m0 == AbstractC7635F.f31451d) {
                return false;
            }
            if (m13350m0 == AbstractC7635F.f31452e) {
                return true;
            }
        } while (m13350m0 == AbstractC7635F.f31453f);
        mo13260w(m13350m0);
        return true;
    }

    /* renamed from: d0 */
    public final Object m13345d0(Object obj) {
        Object m13350m0;
        do {
            m13350m0 = m13350m0(m13339V(), obj);
            if (m13350m0 == AbstractC7635F.f31451d) {
                String str = "Job " + this + " is already complete or completing, but is being completed with " + obj;
                C7707t c7707t = obj instanceof C7707t ? (C7707t) obj : null;
                throw new IllegalStateException(str, c7707t != null ? c7707t.f31547a : null);
            }
        } while (m13350m0 == AbstractC7635F.f31453f);
        return m13350m0;
    }

    /* renamed from: e0 */
    public String mo13262e0() {
        return getClass().getSimpleName();
    }

    /* renamed from: g0 */
    public final void m13346g0(C7626A0 c7626a0, Throwable th) {
        Object m16322h = c7626a0.m16322h();
        AbstractC5444k.m9026f(m16322h, "null cannot be cast to non-null type kotlinx.coroutines.internal.LockFreeLinkedListNode{ kotlinx.coroutines.internal.LockFreeLinkedListKt.Node }");
        C0899A c0899a = null;
        for (C10213k c10213k = (C10213k) m16322h; !c10213k.equals(c7626a0); c10213k = c10213k.m16323i()) {
            if (c10213k instanceof AbstractC7696n0) {
                AbstractC7700p0 abstractC7700p0 = (AbstractC7700p0) c10213k;
                try {
                    abstractC7700p0.mo13259c(th);
                } catch (Throwable th2) {
                    if (c0899a != null) {
                        AbstractC7972S3.m13597l(c0899a, th2);
                    } else {
                        c0899a = new C0899A("Exception in completion handler " + abstractC7700p0 + " for " + this, th2);
                    }
                }
            }
        }
        if (c0899a != null) {
            mo13280X(c0899a);
        }
        m13332I(th);
    }

    @Override // p093K6.InterfaceC2721h
    public final InterfaceC2722i getKey() {
        return C7625A.f31439n;
    }

    @Override // p293h7.InterfaceC7692l0
    public final InterfaceC7692l0 getParent() {
        InterfaceC7697o interfaceC7697o = (InterfaceC7697o) f31561n.get(this);
        if (interfaceC7697o != null) {
            return interfaceC7697o.getParent();
        }
        return null;
    }

    @Override // p293h7.InterfaceC7692l0
    /* renamed from: i */
    public final InterfaceC7697o mo13204i(C7716x0 c7716x0) {
        return (InterfaceC7697o) AbstractC7635F.m13240u(this, true, new C7699p(c7716x0), 2);
    }

    @Override // p293h7.InterfaceC7692l0
    public final boolean isCancelled() {
        Object m13339V = m13339V();
        if (m13339V instanceof C7707t) {
            return true;
        }
        return (m13339V instanceof C7706s0) && ((C7706s0) m13339V).m13322d();
    }

    /* renamed from: j0 */
    public final void m13348j0(AbstractC7700p0 abstractC7700p0) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        C7626A0 c7626a0 = new C7626A0();
        abstractC7700p0.getClass();
        C10213k.f43596n.set(c7626a0, abstractC7700p0);
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = C10213k.f43595m;
        atomicReferenceFieldUpdater2.set(c7626a0, abstractC7700p0);
        loop0: while (true) {
            if (abstractC7700p0.m16322h() == abstractC7700p0) {
                while (!atomicReferenceFieldUpdater2.compareAndSet(abstractC7700p0, abstractC7700p0, c7626a0)) {
                    if (atomicReferenceFieldUpdater2.get(abstractC7700p0) != abstractC7700p0) {
                        break;
                    }
                }
                c7626a0.m16321g(abstractC7700p0);
                break loop0;
            }
            break;
        }
        C10213k m16323i = abstractC7700p0.m16323i();
        do {
            atomicReferenceFieldUpdater = f31560m;
            if (atomicReferenceFieldUpdater.compareAndSet(this, abstractC7700p0, m16323i)) {
                return;
            }
        } while (atomicReferenceFieldUpdater.get(this) == abstractC7700p0);
    }

    /* renamed from: k0 */
    public final int m13349k0(Object obj) {
        boolean z8 = obj instanceof C7663U;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f31560m;
        if (z8) {
            if (((C7663U) obj).f31483m) {
                return 0;
            }
            C7663U c7663u = AbstractC7635F.f31457j;
            while (!atomicReferenceFieldUpdater.compareAndSet(this, obj, c7663u)) {
                if (atomicReferenceFieldUpdater.get(this) != obj) {
                    return -1;
                }
            }
            mo13347i0();
            return 1;
        }
        if (!(obj instanceof C7678e0)) {
            return 0;
        }
        C7626A0 c7626a0 = ((C7678e0) obj).f31508m;
        while (!atomicReferenceFieldUpdater.compareAndSet(this, obj, c7626a0)) {
            if (atomicReferenceFieldUpdater.get(this) != obj) {
                return -1;
            }
        }
        mo13347i0();
        return 1;
    }

    @Override // p093K6.InterfaceC2723j
    /* renamed from: m */
    public final Object mo3361m(Object obj, InterfaceC5044e interfaceC5044e) {
        return interfaceC5044e.mo3i(obj, this);
    }

    /* renamed from: m0 */
    public final Object m13350m0(Object obj, Object obj2) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        if (!(obj instanceof InterfaceC7680f0)) {
            return AbstractC7635F.f31451d;
        }
        if (((obj instanceof C7663U) || (obj instanceof AbstractC7700p0)) && !(obj instanceof C7699p) && !(obj2 instanceof C7707t)) {
            InterfaceC7680f0 interfaceC7680f0 = (InterfaceC7680f0) obj;
            Object c7682g0 = obj2 instanceof InterfaceC7680f0 ? new C7682g0((InterfaceC7680f0) obj2) : obj2;
            do {
                atomicReferenceFieldUpdater = f31560m;
                if (atomicReferenceFieldUpdater.compareAndSet(this, interfaceC7680f0, c7682g0)) {
                    mo13281h0(obj2);
                    m13333L(interfaceC7680f0, obj2);
                    return obj2;
                }
            } while (atomicReferenceFieldUpdater.get(this) == interfaceC7680f0);
            return AbstractC7635F.f31453f;
        }
        InterfaceC7680f0 interfaceC7680f02 = (InterfaceC7680f0) obj;
        C7626A0 m13338U = m13338U(interfaceC7680f02);
        if (m13338U == null) {
            return AbstractC7635F.f31453f;
        }
        C7699p c7699p = null;
        C7706s0 c7706s0 = interfaceC7680f02 instanceof C7706s0 ? (C7706s0) interfaceC7680f02 : null;
        if (c7706s0 == null) {
            c7706s0 = new C7706s0(m13338U, null);
        }
        synchronized (c7706s0) {
            try {
                if (c7706s0.m13323f()) {
                    return AbstractC7635F.f31451d;
                }
                C7706s0.f31542n.set(c7706s0, 1);
                if (c7706s0 != interfaceC7680f02) {
                    AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = f31560m;
                    while (!atomicReferenceFieldUpdater2.compareAndSet(this, interfaceC7680f02, c7706s0)) {
                        if (atomicReferenceFieldUpdater2.get(this) != interfaceC7680f02) {
                            return AbstractC7635F.f31453f;
                        }
                    }
                }
                boolean m13322d = c7706s0.m13322d();
                C7707t c7707t = obj2 instanceof C7707t ? (C7707t) obj2 : null;
                if (c7707t != null) {
                    c7706s0.m13320a(c7707t.f31547a);
                }
                Throwable m13321c = c7706s0.m13321c();
                if (m13322d) {
                    m13321c = null;
                }
                if (m13321c != null) {
                    m13346g0(m13338U, m13321c);
                }
                C7699p c7699p2 = interfaceC7680f02 instanceof C7699p ? (C7699p) interfaceC7680f02 : null;
                if (c7699p2 == null) {
                    C7626A0 mo13198e = interfaceC7680f02.mo13198e();
                    if (mo13198e != null) {
                        c7699p = m13327f0(mo13198e);
                    }
                } else {
                    c7699p = c7699p2;
                }
                if (c7699p != null) {
                    while (AbstractC7635F.m13240u(c7699p.f31530q, false, new C7704r0(this, c7706s0, c7699p, obj2), 1) == C7630C0.f31442m) {
                        c7699p = m13327f0(c7699p);
                        if (c7699p == null) {
                        }
                    }
                    return AbstractC7635F.f31452e;
                }
                return m13335P(c7706s0, obj2);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // p293h7.InterfaceC7692l0
    /* renamed from: q */
    public final InterfaceC7660S mo13205q(InterfaceC5042c interfaceC5042c) {
        return m13341Z(false, true, new C7684h0(interfaceC5042c));
    }

    @Override // p293h7.InterfaceC7692l0
    public final boolean start() {
        int m13349k0;
        do {
            m13349k0 = m13349k0(m13339V());
            if (m13349k0 == 0) {
                return false;
            }
        } while (m13349k0 != 1);
        return true;
    }

    @Override // p093K6.InterfaceC2723j
    /* renamed from: t */
    public final InterfaceC2723j mo3362t(InterfaceC2723j interfaceC2723j) {
        return AbstractC4759u.m7874R(this, interfaceC2723j);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(mo13262e0() + '{' + m13328l0(m13339V()) + '}');
        sb.append('@');
        sb.append(AbstractC7635F.m13237r(this));
        return sb.toString();
    }

    @Override // p293h7.InterfaceC7692l0
    /* renamed from: u */
    public final InterfaceC7660S mo13206u(boolean z8, boolean z9, C7200F0 c7200f0) {
        return m13341Z(z8, z9, new C7684h0(c7200f0));
    }

    /* renamed from: v */
    public final boolean m13351v(InterfaceC7680f0 interfaceC7680f0, C7626A0 c7626a0, AbstractC7700p0 abstractC7700p0) {
        char c6;
        C7710u0 c7710u0 = new C7710u0(abstractC7700p0, this, interfaceC7680f0);
        do {
            C10213k m16320f = c7626a0.m16320f();
            if (m16320f == null) {
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = C10213k.f43596n;
                Object obj = atomicReferenceFieldUpdater.get(c7626a0);
                while (true) {
                    m16320f = (C10213k) obj;
                    if (!m16320f.mo13199j()) {
                        break;
                    }
                    obj = atomicReferenceFieldUpdater.get(m16320f);
                }
            }
            C10213k.f43596n.set(abstractC7700p0, m16320f);
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = C10213k.f43595m;
            atomicReferenceFieldUpdater2.set(abstractC7700p0, c7626a0);
            c7710u0.f31551c = c7626a0;
            while (true) {
                if (atomicReferenceFieldUpdater2.compareAndSet(m16320f, c7626a0, c7710u0)) {
                    c6 = c7710u0.mo16312a(m16320f) == null ? (char) 1 : (char) 2;
                } else if (atomicReferenceFieldUpdater2.get(m16320f) != c7626a0) {
                    c6 = 0;
                    break;
                }
            }
            if (c6 == 1) {
                return true;
            }
        } while (c6 != 2);
        return false;
    }

    /* renamed from: y */
    public void mo13261y(Object obj) {
        mo13260w(obj);
    }

    @Override // p093K6.InterfaceC2723j
    /* renamed from: z */
    public final InterfaceC2721h mo3363z(InterfaceC2722i interfaceC2722i) {
        return AbstractC4759u.m7866H(this, interfaceC2722i);
    }

    /* renamed from: i0 */
    public void mo13347i0() {
    }

    /* renamed from: X */
    public void mo13280X(C0899A c0899a) {
        throw c0899a;
    }

    /* renamed from: h0 */
    public void mo13281h0(Object obj) {
    }

    /* renamed from: w */
    public void mo13260w(Object obj) {
    }
}
