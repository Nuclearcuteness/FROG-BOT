package p293h7;

import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import p041E6.C0899A;
import p041E6.C0914m;
import p093K6.InterfaceC2717d;
import p093K6.InterfaceC2723j;
import p102L6.EnumC2975a;
import p111M6.InterfaceC3098d;
import p186V6.InterfaceC5042c;
import p195W6.AbstractC5444k;
import p248c5.AbstractC6537b;
import p340m7.AbstractC10203a;
import p340m7.AbstractC10223u;
import p340m7.C10210h;
import p340m7.C10225w;

/* renamed from: h7.l */
/* loaded from: classes.dex */
public class C7691l extends AbstractC7651N implements InterfaceC7689k, InterfaceC3098d, InterfaceC7659R0 {

    /* renamed from: r */
    public static final /* synthetic */ AtomicIntegerFieldUpdater f31521r = AtomicIntegerFieldUpdater.newUpdater(C7691l.class, "_decisionAndIndex$volatile");

    /* renamed from: s */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f31522s = AtomicReferenceFieldUpdater.newUpdater(C7691l.class, Object.class, "_state$volatile");

    /* renamed from: t */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f31523t = AtomicReferenceFieldUpdater.newUpdater(C7691l.class, Object.class, "_parentHandle$volatile");
    private volatile /* synthetic */ int _decisionAndIndex$volatile;
    private volatile /* synthetic */ Object _parentHandle$volatile;
    private volatile /* synthetic */ Object _state$volatile;

    /* renamed from: p */
    public final InterfaceC2717d f31524p;

    /* renamed from: q */
    public final InterfaceC2723j f31525q;

    public C7691l(int i8, InterfaceC2717d interfaceC2717d) {
        super(i8);
        this.f31524p = interfaceC2717d;
        this.f31525q = interfaceC2717d.mo620h();
        this._decisionAndIndex$volatile = 536870911;
        this._state$volatile = C7671b.f31498m;
    }

    /* renamed from: B */
    public static void m13295B(InterfaceC7632D0 interfaceC7632D0, Object obj) {
        throw new IllegalStateException(("It's prohibited to register multiple handlers, tried to register " + interfaceC7632D0 + ", already has " + obj).toString());
    }

    /* renamed from: G */
    public static Object m13296G(InterfaceC7632D0 interfaceC7632D0, Object obj, int i8, InterfaceC5042c interfaceC5042c) {
        if (obj instanceof C7707t) {
            return obj;
        }
        if (i8 != 1 && i8 != 2) {
            return obj;
        }
        if (interfaceC5042c != null || (interfaceC7632D0 instanceof InterfaceC7687j)) {
            return new C7705s(obj, interfaceC7632D0 instanceof InterfaceC7687j ? (InterfaceC7687j) interfaceC7632D0 : null, interfaceC5042c, (CancellationException) null, 16);
        }
        return obj;
    }

    /* renamed from: A */
    public final boolean m13297A() {
        if (this.f31470o != 2) {
            return false;
        }
        InterfaceC2717d interfaceC2717d = this.f31524p;
        AbstractC5444k.m9026f(interfaceC2717d, "null cannot be cast to non-null type kotlinx.coroutines.internal.DispatchedContinuation<*>");
        return C10210h.f43583t.get((C10210h) interfaceC2717d) != null;
    }

    /* renamed from: C */
    public String mo13298C() {
        return "CancellableContinuation";
    }

    /* renamed from: D */
    public final void m13299D() {
        InterfaceC2717d interfaceC2717d = this.f31524p;
        Throwable th = null;
        C10210h c10210h = interfaceC2717d instanceof C10210h ? (C10210h) interfaceC2717d : null;
        if (c10210h != null) {
            loop0: while (true) {
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = C10210h.f43583t;
                Object obj = atomicReferenceFieldUpdater.get(c10210h);
                C10225w c10225w = AbstractC10203a.f43574d;
                if (obj == c10225w) {
                    while (!atomicReferenceFieldUpdater.compareAndSet(c10210h, c10225w, this)) {
                        if (atomicReferenceFieldUpdater.get(c10210h) != c10225w) {
                            break;
                        }
                    }
                    break loop0;
                } else {
                    if (!(obj instanceof Throwable)) {
                        throw new IllegalStateException(("Inconsistent state " + obj).toString());
                    }
                    while (!atomicReferenceFieldUpdater.compareAndSet(c10210h, obj, null)) {
                        if (atomicReferenceFieldUpdater.get(c10210h) != obj) {
                            throw new IllegalArgumentException("Failed requirement.");
                        }
                    }
                    th = (Throwable) obj;
                }
            }
            if (th == null) {
                return;
            }
            m13306p();
            mo13292o(th);
        }
    }

    /* renamed from: E */
    public final void m13300E(Object obj, int i8, InterfaceC5042c interfaceC5042c) {
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f31522s;
            Object obj2 = atomicReferenceFieldUpdater.get(this);
            if (obj2 instanceof InterfaceC7632D0) {
                Object m13296G = m13296G((InterfaceC7632D0) obj2, obj, i8, interfaceC5042c);
                while (!atomicReferenceFieldUpdater.compareAndSet(this, obj2, m13296G)) {
                    if (atomicReferenceFieldUpdater.get(this) != obj2) {
                        break;
                    }
                }
                if (!m13297A()) {
                    m13306p();
                }
                m13307q(i8);
                return;
            }
            if (obj2 instanceof C7693m) {
                C7693m c7693m = (C7693m) obj2;
                c7693m.getClass();
                if (C7693m.f31526c.compareAndSet(c7693m, 0, 1)) {
                    if (interfaceC5042c != null) {
                        m13304m(interfaceC5042c, c7693m.f31547a);
                        return;
                    }
                    return;
                }
            }
            throw new IllegalStateException(("Already resumed, but proposed with update " + obj).toString());
        }
    }

    /* renamed from: F */
    public final void m13301F(AbstractC7719z abstractC7719z, Object obj) {
        InterfaceC2717d interfaceC2717d = this.f31524p;
        C10210h c10210h = interfaceC2717d instanceof C10210h ? (C10210h) interfaceC2717d : null;
        m13300E(obj, (c10210h != null ? c10210h.f43584p : null) == abstractC7719z ? 4 : this.f31470o, null);
    }

    /* renamed from: H */
    public final C10225w m13302H(Object obj, InterfaceC5042c interfaceC5042c) {
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f31522s;
            Object obj2 = atomicReferenceFieldUpdater.get(this);
            boolean z8 = obj2 instanceof InterfaceC7632D0;
            C10225w c10225w = AbstractC7635F.f31448a;
            if (!z8) {
                boolean z9 = obj2 instanceof C7705s;
                return null;
            }
            Object m13296G = m13296G((InterfaceC7632D0) obj2, obj, this.f31470o, interfaceC5042c);
            while (!atomicReferenceFieldUpdater.compareAndSet(this, obj2, m13296G)) {
                if (atomicReferenceFieldUpdater.get(this) != obj2) {
                    break;
                }
            }
            if (!m13297A()) {
                m13306p();
            }
            return c10225w;
        }
    }

    @Override // p293h7.InterfaceC7659R0
    /* renamed from: a */
    public final void mo13271a(AbstractC10223u abstractC10223u, int i8) {
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater;
        int i9;
        do {
            atomicIntegerFieldUpdater = f31521r;
            i9 = atomicIntegerFieldUpdater.get(this);
            if ((i9 & 536870911) != 536870911) {
                throw new IllegalStateException("invokeOnCancellation should be called at most once");
            }
        } while (!atomicIntegerFieldUpdater.compareAndSet(this, i9, ((i9 >> 29) << 29) + i8));
        m13313y(abstractC10223u);
    }

    @Override // p293h7.AbstractC7651N
    /* renamed from: b */
    public final void mo13263b(Object obj, CancellationException cancellationException) {
        CancellationException cancellationException2;
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f31522s;
            Object obj2 = atomicReferenceFieldUpdater.get(this);
            if (obj2 instanceof InterfaceC7632D0) {
                throw new IllegalStateException("Not completed");
            }
            if (obj2 instanceof C7707t) {
                return;
            }
            if (!(obj2 instanceof C7705s)) {
                cancellationException2 = cancellationException;
                C7705s c7705s = new C7705s(obj2, (InterfaceC7687j) null, (InterfaceC5042c) null, cancellationException2, 14);
                while (!atomicReferenceFieldUpdater.compareAndSet(this, obj2, c7705s)) {
                    if (atomicReferenceFieldUpdater.get(this) != obj2) {
                        break;
                    }
                }
                return;
            }
            C7705s c7705s2 = (C7705s) obj2;
            if (c7705s2.f31541e != null) {
                throw new IllegalStateException("Must be called at most once");
            }
            C7705s m13319a = C7705s.m13319a(c7705s2, null, cancellationException, 15);
            while (!atomicReferenceFieldUpdater.compareAndSet(this, obj2, m13319a)) {
                if (atomicReferenceFieldUpdater.get(this) != obj2) {
                    cancellationException2 = cancellationException;
                }
            }
            InterfaceC7687j interfaceC7687j = c7705s2.f31538b;
            if (interfaceC7687j != null) {
                m13303l(interfaceC7687j, cancellationException);
            }
            InterfaceC5042c interfaceC5042c = c7705s2.f31539c;
            if (interfaceC5042c != null) {
                m13304m(interfaceC5042c, cancellationException);
                return;
            }
            return;
            cancellationException = cancellationException2;
        }
    }

    @Override // p293h7.AbstractC7651N
    /* renamed from: c */
    public final InterfaceC2717d mo13264c() {
        return this.f31524p;
    }

    @Override // p293h7.AbstractC7651N
    /* renamed from: d */
    public final Throwable mo13265d(Object obj) {
        Throwable mo13265d = super.mo13265d(obj);
        if (mo13265d != null) {
            return mo13265d;
        }
        return null;
    }

    @Override // p293h7.AbstractC7651N
    /* renamed from: e */
    public final Object mo13266e(Object obj) {
        return obj instanceof C7705s ? ((C7705s) obj).f31537a : obj;
    }

    @Override // p111M6.InterfaceC3098d
    /* renamed from: f */
    public final InterfaceC3098d mo4915f() {
        InterfaceC2717d interfaceC2717d = this.f31524p;
        if (interfaceC2717d instanceof InterfaceC3098d) {
            return (InterfaceC3098d) interfaceC2717d;
        }
        return null;
    }

    @Override // p293h7.InterfaceC7689k
    /* renamed from: g */
    public final void mo13291g(Object obj, InterfaceC5042c interfaceC5042c) {
        m13300E(obj, this.f31470o, interfaceC5042c);
    }

    @Override // p093K6.InterfaceC2717d
    /* renamed from: h */
    public final InterfaceC2723j mo620h() {
        return this.f31525q;
    }

    @Override // p293h7.AbstractC7651N
    /* renamed from: j */
    public final Object mo13268j() {
        return f31522s.get(this);
    }

    @Override // p093K6.InterfaceC2717d
    /* renamed from: k */
    public final void mo623k(Object obj) {
        Throwable m1988a = C0914m.m1988a(obj);
        if (m1988a != null) {
            obj = new C7707t(m1988a, false);
        }
        m13300E(obj, this.f31470o, null);
    }

    /* renamed from: l */
    public final void m13303l(InterfaceC7687j interfaceC7687j, Throwable th) {
        try {
            interfaceC7687j.mo13290c(th);
        } catch (Throwable th2) {
            AbstractC6537b.m11487F(this.f31525q, new C0899A("Exception in invokeOnCancellation handler for " + this, th2));
        }
    }

    /* renamed from: m */
    public final void m13304m(InterfaceC5042c interfaceC5042c, Throwable th) {
        try {
            interfaceC5042c.mo350c(th);
        } catch (Throwable th2) {
            AbstractC6537b.m11487F(this.f31525q, new C0899A("Exception in resume onCancellation handler for " + this, th2));
        }
    }

    /* renamed from: n */
    public final void m13305n(AbstractC10223u abstractC10223u, Throwable th) {
        InterfaceC2723j interfaceC2723j = this.f31525q;
        int i8 = f31521r.get(this) & 536870911;
        if (i8 == 536870911) {
            throw new IllegalStateException("The index for Segment.onCancellation(..) is broken");
        }
        try {
            abstractC10223u.mo14953h(i8, interfaceC2723j);
        } catch (Throwable th2) {
            AbstractC6537b.m11487F(interfaceC2723j, new C0899A("Exception in invokeOnCancellation handler for " + this, th2));
        }
    }

    @Override // p293h7.InterfaceC7689k
    /* renamed from: o */
    public final boolean mo13292o(Throwable th) {
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f31522s;
            Object obj = atomicReferenceFieldUpdater.get(this);
            if (!(obj instanceof InterfaceC7632D0)) {
                return false;
            }
            C7693m c7693m = new C7693m(this, th, (obj instanceof InterfaceC7687j) || (obj instanceof AbstractC10223u));
            while (!atomicReferenceFieldUpdater.compareAndSet(this, obj, c7693m)) {
                if (atomicReferenceFieldUpdater.get(this) != obj) {
                    break;
                }
            }
            InterfaceC7632D0 interfaceC7632D0 = (InterfaceC7632D0) obj;
            if (interfaceC7632D0 instanceof InterfaceC7687j) {
                m13303l((InterfaceC7687j) obj, th);
            } else if (interfaceC7632D0 instanceof AbstractC10223u) {
                m13305n((AbstractC10223u) obj, th);
            }
            if (!m13297A()) {
                m13306p();
            }
            m13307q(this.f31470o);
            return true;
        }
    }

    /* renamed from: p */
    public final void m13306p() {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f31523t;
        InterfaceC7660S interfaceC7660S = (InterfaceC7660S) atomicReferenceFieldUpdater.get(this);
        if (interfaceC7660S == null) {
            return;
        }
        interfaceC7660S.mo13207a();
        atomicReferenceFieldUpdater.set(this, C7630C0.f31442m);
    }

    /* renamed from: q */
    public final void m13307q(int i8) {
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater;
        int i9;
        do {
            atomicIntegerFieldUpdater = f31521r;
            i9 = atomicIntegerFieldUpdater.get(this);
            int i10 = i9 >> 29;
            if (i10 != 0) {
                if (i10 != 1) {
                    throw new IllegalStateException("Already resumed");
                }
                boolean z8 = i8 == 4;
                InterfaceC2717d interfaceC2717d = this.f31524p;
                if (!z8 && (interfaceC2717d instanceof C10210h)) {
                    boolean z9 = i8 == 1 || i8 == 2;
                    int i11 = this.f31470o;
                    if (z9 == (i11 == 1 || i11 == 2)) {
                        AbstractC7719z abstractC7719z = ((C10210h) interfaceC2717d).f43584p;
                        InterfaceC2723j mo620h = ((C10210h) interfaceC2717d).f43585q.mo620h();
                        if (abstractC7719z.mo7558S(mo620h)) {
                            abstractC7719z.mo3539Q(mo620h, this);
                            return;
                        }
                        AbstractC7670a0 m13255a = AbstractC7644J0.m13255a();
                        if (m13255a.f31495o >= 4294967296L) {
                            m13255a.m13286V(this);
                            return;
                        }
                        m13255a.m13287X(true);
                        try {
                            AbstractC7635F.m13209A(this, interfaceC2717d, true);
                            do {
                            } while (m13255a.m13288Z());
                        } finally {
                            try {
                                return;
                            } finally {
                            }
                        }
                        return;
                    }
                }
                AbstractC7635F.m13209A(this, interfaceC2717d, z8);
                return;
            }
        } while (!atomicIntegerFieldUpdater.compareAndSet(this, i9, 1073741824 + (536870911 & i9)));
    }

    @Override // p293h7.InterfaceC7689k
    /* renamed from: r */
    public final C10225w mo13293r(Object obj, InterfaceC5042c interfaceC5042c) {
        return m13302H(obj, interfaceC5042c);
    }

    /* renamed from: s */
    public Throwable mo13308s(C7716x0 c7716x0) {
        return c7716x0.mo13200B();
    }

    /* renamed from: t */
    public final Object m13309t() {
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater;
        int i8;
        boolean m13297A = m13297A();
        do {
            atomicIntegerFieldUpdater = f31521r;
            i8 = atomicIntegerFieldUpdater.get(this);
            int i9 = i8 >> 29;
            if (i9 != 0) {
                if (i9 != 2) {
                    throw new IllegalStateException("Already suspended");
                }
                if (m13297A) {
                    m13299D();
                }
                Object obj = f31522s.get(this);
                if (obj instanceof C7707t) {
                    throw ((C7707t) obj).f31547a;
                }
                int i10 = this.f31470o;
                if (i10 == 1 || i10 == 2) {
                    InterfaceC7692l0 interfaceC7692l0 = (InterfaceC7692l0) this.f31525q.mo3363z(C7625A.f31439n);
                    if (interfaceC7692l0 != null && !interfaceC7692l0.mo13202b()) {
                        CancellationException mo13200B = interfaceC7692l0.mo13200B();
                        mo13263b(obj, mo13200B);
                        throw mo13200B;
                    }
                }
                return mo13266e(obj);
            }
        } while (!atomicIntegerFieldUpdater.compareAndSet(this, i8, 536870912 + (536870911 & i8)));
        if (((InterfaceC7660S) f31523t.get(this)) == null) {
            m13311v();
        }
        if (m13297A) {
            m13299D();
        }
        return EnumC2975a.f10724m;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(mo13298C());
        sb.append('(');
        sb.append(AbstractC7635F.m13213E(this.f31524p));
        sb.append("){");
        Object obj = f31522s.get(this);
        sb.append(obj instanceof InterfaceC7632D0 ? "Active" : obj instanceof C7693m ? "Cancelled" : "Completed");
        sb.append("}@");
        sb.append(AbstractC7635F.m13237r(this));
        return sb.toString();
    }

    /* renamed from: u */
    public final void m13310u() {
        InterfaceC7660S m13311v = m13311v();
        if (m13311v == null || (f31522s.get(this) instanceof InterfaceC7632D0)) {
            return;
        }
        m13311v.mo13207a();
        f31523t.set(this, C7630C0.f31442m);
    }

    /* renamed from: v */
    public final InterfaceC7660S m13311v() {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        InterfaceC7692l0 interfaceC7692l0 = (InterfaceC7692l0) this.f31525q.mo3363z(C7625A.f31439n);
        if (interfaceC7692l0 == null) {
            return null;
        }
        InterfaceC7660S m13240u = AbstractC7635F.m13240u(interfaceC7692l0, true, new C7695n(this), 2);
        do {
            atomicReferenceFieldUpdater = f31523t;
            if (atomicReferenceFieldUpdater.compareAndSet(this, null, m13240u)) {
                break;
            }
        } while (atomicReferenceFieldUpdater.get(this) == null);
        return m13240u;
    }

    /* renamed from: w */
    public final void m13312w(InterfaceC5042c interfaceC5042c) {
        m13313y(new C7685i(0, interfaceC5042c));
    }

    @Override // p293h7.InterfaceC7689k
    /* renamed from: x */
    public final void mo13294x(Object obj) {
        m13307q(this.f31470o);
    }

    /* renamed from: y */
    public final void m13313y(InterfaceC7632D0 interfaceC7632D0) {
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f31522s;
            Object obj = atomicReferenceFieldUpdater.get(this);
            if (obj instanceof C7671b) {
                while (!atomicReferenceFieldUpdater.compareAndSet(this, obj, interfaceC7632D0)) {
                    if (atomicReferenceFieldUpdater.get(this) != obj) {
                        break;
                    }
                }
                return;
            }
            if (obj instanceof InterfaceC7687j ? true : obj instanceof AbstractC10223u) {
                m13295B(interfaceC7632D0, obj);
                throw null;
            }
            if (obj instanceof C7707t) {
                C7707t c7707t = (C7707t) obj;
                c7707t.getClass();
                if (!C7707t.f31546b.compareAndSet(c7707t, 0, 1)) {
                    m13295B(interfaceC7632D0, obj);
                    throw null;
                }
                if (obj instanceof C7693m) {
                    if (((C7707t) obj) == null) {
                        c7707t = null;
                    }
                    Throwable th = c7707t != null ? c7707t.f31547a : null;
                    if (interfaceC7632D0 instanceof InterfaceC7687j) {
                        m13303l((InterfaceC7687j) interfaceC7632D0, th);
                        return;
                    } else {
                        AbstractC5444k.m9026f(interfaceC7632D0, "null cannot be cast to non-null type kotlinx.coroutines.internal.Segment<*>");
                        m13305n((AbstractC10223u) interfaceC7632D0, th);
                        return;
                    }
                }
                return;
            }
            if (!(obj instanceof C7705s)) {
                if (interfaceC7632D0 instanceof AbstractC10223u) {
                    return;
                }
                AbstractC5444k.m9026f(interfaceC7632D0, "null cannot be cast to non-null type kotlinx.coroutines.CancelHandler");
                C7705s c7705s = new C7705s(obj, (InterfaceC7687j) interfaceC7632D0, (InterfaceC5042c) null, (CancellationException) null, 28);
                while (!atomicReferenceFieldUpdater.compareAndSet(this, obj, c7705s)) {
                    if (atomicReferenceFieldUpdater.get(this) != obj) {
                        break;
                    }
                }
                return;
            }
            C7705s c7705s2 = (C7705s) obj;
            if (c7705s2.f31538b != null) {
                m13295B(interfaceC7632D0, obj);
                throw null;
            }
            if (interfaceC7632D0 instanceof AbstractC10223u) {
                return;
            }
            AbstractC5444k.m9026f(interfaceC7632D0, "null cannot be cast to non-null type kotlinx.coroutines.CancelHandler");
            InterfaceC7687j interfaceC7687j = (InterfaceC7687j) interfaceC7632D0;
            Throwable th2 = c7705s2.f31541e;
            if (th2 != null) {
                m13303l(interfaceC7687j, th2);
                return;
            }
            C7705s m13319a = C7705s.m13319a(c7705s2, interfaceC7687j, null, 29);
            while (!atomicReferenceFieldUpdater.compareAndSet(this, obj, m13319a)) {
                if (atomicReferenceFieldUpdater.get(this) != obj) {
                    break;
                }
            }
            return;
        }
    }

    /* renamed from: z */
    public final boolean m13314z() {
        return f31522s.get(this) instanceof InterfaceC7632D0;
    }
}
