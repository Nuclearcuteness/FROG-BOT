package p313j7;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceArray;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import p008B.AbstractC0203L;
import p041E6.C0900B;
import p050F6.AbstractC1148q;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3097c;
import p172U1.C4723y;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5042c;
import p195W6.AbstractC5433A;
import p195W6.AbstractC5444k;
import p266e7.AbstractC7049p;
import p271f3.AbstractC7166j;
import p293h7.AbstractC7635F;
import p293h7.C7691l;
import p293h7.InterfaceC7659R0;
import p293h7.InterfaceC7689k;
import p331l7.C10088t;
import p340m7.AbstractC10203a;
import p340m7.AbstractC10206d;
import p340m7.AbstractC10223u;
import p340m7.AbstractC10224v;
import p340m7.C10225w;
import p349o.AbstractC10303E;
import p366p7.C10649c;
import p366p7.EnumC10652f;
import p366p7.InterfaceC10650d;

/* renamed from: j7.e */
/* loaded from: classes.dex */
public class C8947e implements InterfaceC8951i {

    /* renamed from: n */
    public static final /* synthetic */ AtomicLongFieldUpdater f37481n = AtomicLongFieldUpdater.newUpdater(C8947e.class, "sendersAndCloseStatus$volatile");

    /* renamed from: o */
    public static final /* synthetic */ AtomicLongFieldUpdater f37482o = AtomicLongFieldUpdater.newUpdater(C8947e.class, "receivers$volatile");

    /* renamed from: p */
    public static final /* synthetic */ AtomicLongFieldUpdater f37483p = AtomicLongFieldUpdater.newUpdater(C8947e.class, "bufferEnd$volatile");

    /* renamed from: q */
    public static final /* synthetic */ AtomicLongFieldUpdater f37484q = AtomicLongFieldUpdater.newUpdater(C8947e.class, "completedExpandBuffersAndPauseFlag$volatile");

    /* renamed from: r */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f37485r = AtomicReferenceFieldUpdater.newUpdater(C8947e.class, Object.class, "sendSegment$volatile");

    /* renamed from: s */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f37486s = AtomicReferenceFieldUpdater.newUpdater(C8947e.class, Object.class, "receiveSegment$volatile");

    /* renamed from: t */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f37487t = AtomicReferenceFieldUpdater.newUpdater(C8947e.class, Object.class, "bufferEndSegment$volatile");

    /* renamed from: u */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f37488u = AtomicReferenceFieldUpdater.newUpdater(C8947e.class, Object.class, "_closeCause$volatile");

    /* renamed from: v */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f37489v = AtomicReferenceFieldUpdater.newUpdater(C8947e.class, Object.class, "closeHandler$volatile");
    private volatile /* synthetic */ Object _closeCause$volatile;
    private volatile /* synthetic */ long bufferEnd$volatile;
    private volatile /* synthetic */ Object bufferEndSegment$volatile;
    private volatile /* synthetic */ Object closeHandler$volatile;
    private volatile /* synthetic */ long completedExpandBuffersAndPauseFlag$volatile;

    /* renamed from: m */
    public final int f37490m;
    private volatile /* synthetic */ Object receiveSegment$volatile;
    private volatile /* synthetic */ long receivers$volatile;
    private volatile /* synthetic */ Object sendSegment$volatile;
    private volatile /* synthetic */ long sendersAndCloseStatus$volatile;

    public C8947e(int i8) {
        this.f37490m = i8;
        if (i8 < 0) {
            throw new IllegalArgumentException(AbstractC0203L.m513n("Invalid channel capacity: ", i8, ", should be >=0").toString());
        }
        C8955m c8955m = AbstractC8949g.f37492a;
        this.bufferEnd$volatile = i8 != 0 ? i8 != Integer.MAX_VALUE ? i8 : Long.MAX_VALUE : 0L;
        this.completedExpandBuffersAndPauseFlag$volatile = f37483p.get(this);
        C8955m c8955m2 = new C8955m(0L, null, this, 3);
        this.sendSegment$volatile = c8955m2;
        this.receiveSegment$volatile = c8955m2;
        if (m14949z()) {
            c8955m2 = AbstractC8949g.f37492a;
            AbstractC5444k.m9026f(c8955m2, "null cannot be cast to non-null type kotlinx.coroutines.channels.ChannelSegment<E of kotlinx.coroutines.channels.BufferedChannel>");
        }
        this.bufferEndSegment$volatile = c8955m2;
        this._closeCause$volatile = AbstractC8949g.f37510s;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0035  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0023  */
    /* renamed from: C */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Object m14914C(C8947e c8947e, AbstractC3097c abstractC3097c) {
        C8945c c8945c;
        int i8;
        C8955m c8955m;
        if (abstractC3097c instanceof C8945c) {
            c8945c = (C8945c) abstractC3097c;
            int i9 = c8945c.f37477r;
            if ((i9 & Integer.MIN_VALUE) != 0) {
                c8945c.f37477r = i9 - Integer.MIN_VALUE;
                C8945c c8945c2 = c8945c;
                Object obj = c8945c2.f37475p;
                EnumC2975a enumC2975a = EnumC2975a.f10724m;
                i8 = c8945c2.f37477r;
                if (i8 == 0) {
                    if (i8 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    AbstractC4759u.m7881Y(obj);
                    return ((C8954l) obj).f37516a;
                }
                AbstractC4759u.m7881Y(obj);
                C8955m c8955m2 = (C8955m) f37486s.get(c8947e);
                while (!c8947e.m14946w()) {
                    long andIncrement = f37482o.getAndIncrement(c8947e);
                    long j8 = AbstractC8949g.f37493b;
                    long j9 = andIncrement / j8;
                    int i10 = (int) (andIncrement % j8);
                    if (c8955m2.f43611o != j9) {
                        C8955m m14937m = c8947e.m14937m(j9, c8955m2);
                        if (m14937m == null) {
                            continue;
                        } else {
                            c8955m = m14937m;
                        }
                    } else {
                        c8955m = c8955m2;
                    }
                    C8947e c8947e2 = c8947e;
                    Object m14925H = c8947e2.m14925H(c8955m, i10, andIncrement, null);
                    if (m14925H == AbstractC8949g.f37504m) {
                        throw new IllegalStateException("unexpected");
                    }
                    if (m14925H != AbstractC8949g.f37506o) {
                        if (m14925H != AbstractC8949g.f37505n) {
                            c8955m.m16313a();
                            return m14925H;
                        }
                        c8945c2.f37477r = 1;
                        Object m14921D = c8947e2.m14921D(c8955m, i10, andIncrement, c8945c2);
                        return m14921D == enumC2975a ? enumC2975a : m14921D;
                    }
                    if (andIncrement < c8947e2.m14944t()) {
                        c8955m.m16313a();
                    }
                    c8947e = c8947e2;
                    c8955m2 = c8955m;
                }
                return new C8952j(c8947e.m14939o());
            }
        }
        c8945c = new C8945c(c8947e, abstractC3097c);
        C8945c c8945c22 = c8945c;
        Object obj2 = c8945c22.f37475p;
        EnumC2975a enumC2975a2 = EnumC2975a.f10724m;
        i8 = c8945c22.f37477r;
        if (i8 == 0) {
        }
    }

    /* renamed from: b */
    public static final C8955m m14915b(C8947e c8947e, long j8, C8955m c8955m) {
        Object m16301b;
        C8947e c8947e2;
        c8947e.getClass();
        C8955m c8955m2 = AbstractC8949g.f37492a;
        C8948f c8948f = C8948f.f37491u;
        loop0: while (true) {
            m16301b = AbstractC10203a.m16301b(c8955m, j8, c8948f);
            if (!AbstractC10203a.m16303d(m16301b)) {
                AbstractC10223u m16302c = AbstractC10203a.m16302c(m16301b);
                while (true) {
                    AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f37485r;
                    AbstractC10223u abstractC10223u = (AbstractC10223u) atomicReferenceFieldUpdater.get(c8947e);
                    if (abstractC10223u.f43611o >= m16302c.f43611o) {
                        break loop0;
                    }
                    if (!m16302c.m16336j()) {
                        break;
                    }
                    while (!atomicReferenceFieldUpdater.compareAndSet(c8947e, abstractC10223u, m16302c)) {
                        if (atomicReferenceFieldUpdater.get(c8947e) != abstractC10223u) {
                            if (m16302c.m16334f()) {
                                m16302c.m16316e();
                            }
                        }
                    }
                    if (abstractC10223u.m16334f()) {
                        abstractC10223u.m16316e();
                    }
                }
            } else {
                break;
            }
        }
        boolean m16303d = AbstractC10203a.m16303d(m16301b);
        AtomicLongFieldUpdater atomicLongFieldUpdater = f37482o;
        if (m16303d) {
            c8947e.m14947x();
            if (c8955m.f43611o * AbstractC8949g.f37493b < atomicLongFieldUpdater.get(c8947e)) {
                c8955m.m16313a();
                return null;
            }
        } else {
            C8955m c8955m3 = (C8955m) AbstractC10203a.m16302c(m16301b);
            long j9 = c8955m3.f43611o;
            if (j9 <= j8) {
                return c8955m3;
            }
            long j10 = AbstractC8949g.f37493b * j9;
            while (true) {
                AtomicLongFieldUpdater atomicLongFieldUpdater2 = f37481n;
                long j11 = atomicLongFieldUpdater2.get(c8947e);
                long j12 = 1152921504606846975L & j11;
                if (j12 >= j10) {
                    c8947e2 = c8947e;
                    break;
                }
                c8947e2 = c8947e;
                if (atomicLongFieldUpdater2.compareAndSet(c8947e2, j11, j12 + (((int) (j11 >> 60)) << 60))) {
                    break;
                }
                c8947e = c8947e2;
            }
            if (j9 * AbstractC8949g.f37493b < atomicLongFieldUpdater.get(c8947e2)) {
                c8955m3.m16313a();
            }
        }
        return null;
    }

    /* renamed from: e */
    public static final void m14916e(C8947e c8947e, Object obj, C7691l c7691l) {
        c8947e.getClass();
        c7691l.mo623k(AbstractC4759u.m7903z(c8947e.m14942r()));
    }

    /* renamed from: f */
    public static final int m14917f(C8947e c8947e, C8955m c8955m, int i8, Object obj, long j8, Object obj2, boolean z8) {
        c8947e.getClass();
        c8955m.m14957n(i8, obj);
        if (z8) {
            return c8947e.m14926I(c8955m, i8, obj, j8, obj2, z8);
        }
        Object m14955l = c8955m.m14955l(i8);
        if (m14955l == null) {
            if (c8947e.m14931g(j8)) {
                if (c8955m.m14954k(null, i8, AbstractC8949g.f37495d)) {
                    return 1;
                }
            } else {
                if (obj2 == null) {
                    return 3;
                }
                if (c8955m.m14954k(null, i8, obj2)) {
                    return 2;
                }
            }
        } else if (m14955l instanceof InterfaceC7659R0) {
            c8955m.m14957n(i8, null);
            if (c8947e.m14923F(m14955l, obj)) {
                c8955m.m14958o(i8, AbstractC8949g.f37500i);
                return 0;
            }
            C10225w c10225w = AbstractC8949g.f37502k;
            if (c8955m.f37518r.getAndSet((i8 * 2) + 1, c10225w) == c10225w) {
                return 5;
            }
            c8955m.m14956m(i8, true);
            return 5;
        }
        return c8947e.m14926I(c8955m, i8, obj, j8, obj2, z8);
    }

    /* renamed from: u */
    public static void m14918u(C8947e c8947e) {
        c8947e.getClass();
        AtomicLongFieldUpdater atomicLongFieldUpdater = f37484q;
        if ((atomicLongFieldUpdater.addAndGet(c8947e, 1L) & 4611686018427387904L) != 0) {
            while ((atomicLongFieldUpdater.get(c8947e) & 4611686018427387904L) != 0) {
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:34:0x0011, code lost:
    
        continue;
     */
    /* renamed from: A */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m14919A(long j8, C8955m c8955m) {
        C8955m c8955m2;
        C8955m c8955m3;
        while (c8955m.f43611o < j8 && (c8955m3 = (C8955m) c8955m.m16314b()) != null) {
            c8955m = c8955m3;
        }
        while (true) {
            if (!c8955m.mo16315d() || (c8955m2 = (C8955m) c8955m.m16314b()) == null) {
                while (true) {
                    AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f37487t;
                    AbstractC10223u abstractC10223u = (AbstractC10223u) atomicReferenceFieldUpdater.get(this);
                    if (abstractC10223u.f43611o >= c8955m.f43611o) {
                        return;
                    }
                    if (!c8955m.m16336j()) {
                        break;
                    }
                    if (AbstractC7166j.m12501B(atomicReferenceFieldUpdater, this, abstractC10223u, c8955m)) {
                        if (abstractC10223u.m16334f()) {
                            abstractC10223u.m16316e();
                            return;
                        }
                        return;
                    } else if (c8955m.m16334f()) {
                        c8955m.m16316e();
                    }
                }
            } else {
                c8955m = c8955m2;
            }
        }
    }

    /* renamed from: B */
    public final Object m14920B(InterfaceC2717d interfaceC2717d, Object obj) {
        C7691l c7691l = new C7691l(1, AbstractC4759u.m7870L(interfaceC2717d));
        c7691l.m13310u();
        c7691l.mo623k(AbstractC4759u.m7903z(m14942r()));
        Object m13309t = c7691l.m13309t();
        return m13309t == EnumC2975a.f10724m ? m13309t : C0900B.f3255a;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
    /* renamed from: D */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m14921D(C8955m c8955m, int i8, long j8, AbstractC3097c abstractC3097c) {
        C8946d c8946d;
        int i9;
        C8955m c8955m2;
        if (abstractC3097c instanceof C8946d) {
            c8946d = (C8946d) abstractC3097c;
            int i10 = c8946d.f37480r;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c8946d.f37480r = i10 - Integer.MIN_VALUE;
                Object obj = c8946d.f37478p;
                EnumC2975a enumC2975a = EnumC2975a.f10724m;
                i9 = c8946d.f37480r;
                if (i9 != 0) {
                    AbstractC4759u.m7881Y(obj);
                    c8946d.f37480r = 1;
                    C7691l m13239t = AbstractC7635F.m13239t(AbstractC4759u.m7870L(c8946d));
                    try {
                        C8961s c8961s = new C8961s(m13239t);
                        Object m14925H = m14925H(c8955m, i8, j8, c8961s);
                        if (m14925H == AbstractC8949g.f37504m) {
                            c8961s.mo13271a(c8955m, i8);
                        } else if (m14925H == AbstractC8949g.f37506o) {
                            if (j8 < m14944t()) {
                                c8955m.m16313a();
                            }
                            C8955m c8955m3 = (C8955m) f37486s.get(this);
                            while (true) {
                                if (m14946w()) {
                                    m13239t.mo623k(new C8954l(new C8952j(m14939o())));
                                    break;
                                }
                                long andIncrement = f37482o.getAndIncrement(this);
                                long j9 = AbstractC8949g.f37493b;
                                long j10 = andIncrement / j9;
                                int i11 = (int) (andIncrement % j9);
                                if (c8955m3.f43611o != j10) {
                                    C8955m m14937m = m14937m(j10, c8955m3);
                                    if (m14937m != null) {
                                        c8955m2 = m14937m;
                                    }
                                } else {
                                    c8955m2 = c8955m3;
                                }
                                Object m14925H2 = m14925H(c8955m2, i11, andIncrement, c8961s);
                                C8955m c8955m4 = c8955m2;
                                if (m14925H2 == AbstractC8949g.f37504m) {
                                    c8961s.mo13271a(c8955m4, i11);
                                    break;
                                }
                                if (m14925H2 == AbstractC8949g.f37506o) {
                                    if (andIncrement < m14944t()) {
                                        c8955m4.m16313a();
                                    }
                                    c8955m3 = c8955m4;
                                } else {
                                    if (m14925H2 == AbstractC8949g.f37505n) {
                                        throw new IllegalStateException("unexpected");
                                    }
                                    c8955m4.m16313a();
                                    m13239t.mo13291g(new C8954l(m14925H2), null);
                                }
                            }
                        } else {
                            c8955m.m16313a();
                            m13239t.mo13291g(new C8954l(m14925H), null);
                        }
                        obj = m13239t.m13309t();
                        EnumC2975a enumC2975a2 = EnumC2975a.f10724m;
                        if (obj == enumC2975a) {
                            return enumC2975a;
                        }
                    } catch (Throwable th) {
                        m13239t.m13299D();
                        throw th;
                    }
                } else {
                    if (i9 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    AbstractC4759u.m7881Y(obj);
                }
                return ((C8954l) obj).f37516a;
            }
        }
        c8946d = new C8946d(this, abstractC3097c);
        Object obj2 = c8946d.f37478p;
        EnumC2975a enumC2975a3 = EnumC2975a.f10724m;
        i9 = c8946d.f37480r;
        if (i9 != 0) {
        }
        return ((C8954l) obj2).f37516a;
    }

    /* renamed from: E */
    public final void m14922E(InterfaceC7659R0 interfaceC7659R0, boolean z8) {
        if (interfaceC7659R0 instanceof InterfaceC7689k) {
            ((InterfaceC2717d) interfaceC7659R0).mo623k(AbstractC4759u.m7903z(z8 ? m14941q() : m14942r()));
            return;
        }
        if (interfaceC7659R0 instanceof C8961s) {
            ((C8961s) interfaceC7659R0).f37524m.mo623k(new C8954l(new C8952j(m14939o())));
            return;
        }
        if (!(interfaceC7659R0 instanceof C8944b)) {
            if (interfaceC7659R0 instanceof InterfaceC10650d) {
                ((C10649c) ((InterfaceC10650d) interfaceC7659R0)).m17144i(this, AbstractC8949g.f37503l);
                return;
            } else {
                throw new IllegalStateException(("Unexpected waiter: " + interfaceC7659R0).toString());
            }
        }
        C8944b c8944b = (C8944b) interfaceC7659R0;
        C7691l c7691l = c8944b.f37473n;
        AbstractC5444k.m9025e(c7691l);
        c8944b.f37473n = null;
        c8944b.f37472m = AbstractC8949g.f37503l;
        Throwable m14939o = c8944b.f37474o.m14939o();
        if (m14939o == null) {
            c7691l.mo623k(Boolean.FALSE);
        } else {
            c7691l.mo623k(AbstractC4759u.m7903z(m14939o));
        }
    }

    /* renamed from: F */
    public final boolean m14923F(Object obj, Object obj2) {
        if (obj instanceof InterfaceC10650d) {
            return ((C10649c) ((InterfaceC10650d) obj)).m17144i(this, obj2);
        }
        if (obj instanceof C8961s) {
            AbstractC5444k.m9026f(obj, "null cannot be cast to non-null type kotlinx.coroutines.channels.ReceiveCatching<E of kotlinx.coroutines.channels.BufferedChannel>");
            return AbstractC8949g.m14950a(((C8961s) obj).f37524m, new C8954l(obj2), null);
        }
        if (!(obj instanceof C8944b)) {
            if (obj instanceof InterfaceC7689k) {
                AbstractC5444k.m9026f(obj, "null cannot be cast to non-null type kotlinx.coroutines.CancellableContinuation<E of kotlinx.coroutines.channels.BufferedChannel>");
                return AbstractC8949g.m14950a((InterfaceC7689k) obj, obj2, null);
            }
            throw new IllegalStateException(("Unexpected receiver type: " + obj).toString());
        }
        AbstractC5444k.m9026f(obj, "null cannot be cast to non-null type kotlinx.coroutines.channels.BufferedChannel.BufferedChannelIterator<E of kotlinx.coroutines.channels.BufferedChannel>");
        C8944b c8944b = (C8944b) obj;
        C7691l c7691l = c8944b.f37473n;
        AbstractC5444k.m9025e(c7691l);
        c8944b.f37473n = null;
        c8944b.f37472m = obj2;
        Boolean bool = Boolean.TRUE;
        c8944b.f37474o.getClass();
        return AbstractC8949g.m14950a(c7691l, bool, null);
    }

    /* renamed from: G */
    public final boolean m14924G(Object obj, C8955m c8955m, int i8) {
        if (obj instanceof InterfaceC7689k) {
            AbstractC5444k.m9026f(obj, "null cannot be cast to non-null type kotlinx.coroutines.CancellableContinuation<kotlin.Unit>");
            return AbstractC8949g.m14950a((InterfaceC7689k) obj, C0900B.f3255a, null);
        }
        if (!(obj instanceof InterfaceC10650d)) {
            throw new IllegalStateException(("Unexpected waiter: " + obj).toString());
        }
        AbstractC5444k.m9026f(obj, "null cannot be cast to non-null type kotlinx.coroutines.selects.SelectImplementation<*>");
        EnumC10652f m17145j = ((C10649c) obj).m17145j(this);
        if (m17145j == EnumC10652f.f45395n) {
            c8955m.m14957n(i8, null);
        }
        return m17145j == EnumC10652f.f45394m;
    }

    /* renamed from: H */
    public final Object m14925H(C8955m c8955m, int i8, long j8, Object obj) {
        Object m14955l = c8955m.m14955l(i8);
        AtomicReferenceArray atomicReferenceArray = c8955m.f37518r;
        AtomicLongFieldUpdater atomicLongFieldUpdater = f37481n;
        if (m14955l == null) {
            if (j8 >= (atomicLongFieldUpdater.get(this) & 1152921504606846975L)) {
                if (obj == null) {
                    return AbstractC8949g.f37505n;
                }
                if (c8955m.m14954k(m14955l, i8, obj)) {
                    m14936l();
                    return AbstractC8949g.f37504m;
                }
            }
        } else if (m14955l == AbstractC8949g.f37495d && c8955m.m14954k(m14955l, i8, AbstractC8949g.f37500i)) {
            m14936l();
            Object obj2 = atomicReferenceArray.get(i8 * 2);
            c8955m.m14957n(i8, null);
            return obj2;
        }
        while (true) {
            Object m14955l2 = c8955m.m14955l(i8);
            if (m14955l2 == null || m14955l2 == AbstractC8949g.f37496e) {
                if (j8 < (atomicLongFieldUpdater.get(this) & 1152921504606846975L)) {
                    if (c8955m.m14954k(m14955l2, i8, AbstractC8949g.f37499h)) {
                        m14936l();
                        return AbstractC8949g.f37506o;
                    }
                } else {
                    if (obj == null) {
                        return AbstractC8949g.f37505n;
                    }
                    if (c8955m.m14954k(m14955l2, i8, obj)) {
                        m14936l();
                        return AbstractC8949g.f37504m;
                    }
                }
            } else if (m14955l2 != AbstractC8949g.f37495d) {
                C10225w c10225w = AbstractC8949g.f37501j;
                if (m14955l2 == c10225w) {
                    return AbstractC8949g.f37506o;
                }
                if (m14955l2 == AbstractC8949g.f37499h) {
                    return AbstractC8949g.f37506o;
                }
                if (m14955l2 == AbstractC8949g.f37503l) {
                    m14936l();
                    return AbstractC8949g.f37506o;
                }
                if (m14955l2 != AbstractC8949g.f37498g && c8955m.m14954k(m14955l2, i8, AbstractC8949g.f37497f)) {
                    boolean z8 = m14955l2 instanceof C8964v;
                    if (z8) {
                        m14955l2 = ((C8964v) m14955l2).f37525a;
                    }
                    if (m14924G(m14955l2, c8955m, i8)) {
                        c8955m.m14958o(i8, AbstractC8949g.f37500i);
                        m14936l();
                        Object obj3 = atomicReferenceArray.get(i8 * 2);
                        c8955m.m14957n(i8, null);
                        return obj3;
                    }
                    c8955m.m14958o(i8, c10225w);
                    c8955m.m16335i();
                    if (z8) {
                        m14936l();
                    }
                    return AbstractC8949g.f37506o;
                }
            } else if (c8955m.m14954k(m14955l2, i8, AbstractC8949g.f37500i)) {
                m14936l();
                Object obj4 = atomicReferenceArray.get(i8 * 2);
                c8955m.m14957n(i8, null);
                return obj4;
            }
        }
    }

    /* renamed from: I */
    public final int m14926I(C8955m c8955m, int i8, Object obj, long j8, Object obj2, boolean z8) {
        while (true) {
            Object m14955l = c8955m.m14955l(i8);
            if (m14955l == null) {
                if (!m14931g(j8) || z8) {
                    if (z8) {
                        if (c8955m.m14954k(null, i8, AbstractC8949g.f37501j)) {
                            c8955m.m16335i();
                            return 4;
                        }
                    } else {
                        if (obj2 == null) {
                            return 3;
                        }
                        if (c8955m.m14954k(null, i8, obj2)) {
                            return 2;
                        }
                    }
                } else if (c8955m.m14954k(null, i8, AbstractC8949g.f37495d)) {
                    break;
                }
            } else {
                if (m14955l != AbstractC8949g.f37496e) {
                    C10225w c10225w = AbstractC8949g.f37502k;
                    if (m14955l == c10225w) {
                        c8955m.m14957n(i8, null);
                        return 5;
                    }
                    if (m14955l == AbstractC8949g.f37499h) {
                        c8955m.m14957n(i8, null);
                        return 5;
                    }
                    if (m14955l == AbstractC8949g.f37503l) {
                        c8955m.m14957n(i8, null);
                        m14947x();
                        return 4;
                    }
                    c8955m.m14957n(i8, null);
                    if (m14955l instanceof C8964v) {
                        m14955l = ((C8964v) m14955l).f37525a;
                    }
                    if (m14923F(m14955l, obj)) {
                        c8955m.m14958o(i8, AbstractC8949g.f37500i);
                        return 0;
                    }
                    if (c8955m.f37518r.getAndSet((i8 * 2) + 1, c10225w) != c10225w) {
                        c8955m.m14956m(i8, true);
                    }
                    return 5;
                }
                if (c8955m.m14954k(m14955l, i8, AbstractC8949g.f37495d)) {
                    break;
                }
            }
        }
        return 1;
    }

    /* renamed from: J */
    public final void m14927J(long j8) {
        AtomicLongFieldUpdater atomicLongFieldUpdater;
        C8947e c8947e = this;
        if (c8947e.m14949z()) {
            return;
        }
        while (true) {
            atomicLongFieldUpdater = f37483p;
            if (atomicLongFieldUpdater.get(c8947e) > j8) {
                break;
            } else {
                c8947e = this;
            }
        }
        int i8 = AbstractC8949g.f37494c;
        int i9 = 0;
        while (true) {
            AtomicLongFieldUpdater atomicLongFieldUpdater2 = f37484q;
            if (i9 < i8) {
                long j9 = atomicLongFieldUpdater.get(c8947e);
                if (j9 == (4611686018427387903L & atomicLongFieldUpdater2.get(c8947e)) && j9 == atomicLongFieldUpdater.get(c8947e)) {
                    return;
                } else {
                    i9++;
                }
            } else {
                while (true) {
                    long j10 = atomicLongFieldUpdater2.get(c8947e);
                    if (atomicLongFieldUpdater2.compareAndSet(c8947e, j10, (j10 & 4611686018427387903L) + 4611686018427387904L)) {
                        break;
                    } else {
                        c8947e = this;
                    }
                }
                while (true) {
                    long j11 = atomicLongFieldUpdater.get(c8947e);
                    long j12 = atomicLongFieldUpdater2.get(c8947e);
                    long j13 = j12 & 4611686018427387903L;
                    boolean z8 = (j12 & 4611686018427387904L) != 0;
                    if (j11 == j13 && j11 == atomicLongFieldUpdater.get(c8947e)) {
                        break;
                    }
                    if (!z8) {
                        atomicLongFieldUpdater2.compareAndSet(this, j12, 4611686018427387904L + j13);
                    }
                    c8947e = this;
                }
                while (true) {
                    long j14 = atomicLongFieldUpdater2.get(c8947e);
                    if (atomicLongFieldUpdater2.compareAndSet(c8947e, j14, j14 & 4611686018427387903L)) {
                        return;
                    } else {
                        c8947e = this;
                    }
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:52:0x0153  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0156 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:55:? A[RETURN, SYNTHETIC] */
    @Override // p313j7.InterfaceC8963u
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object mo14928a(InterfaceC2717d interfaceC2717d, Object obj) {
        Object m13309t;
        EnumC2975a enumC2975a;
        int i8;
        int i9;
        boolean z8;
        C8955m c8955m;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f37485r;
        C8955m c8955m2 = (C8955m) atomicReferenceFieldUpdater.get(this);
        while (true) {
            AtomicLongFieldUpdater atomicLongFieldUpdater = f37481n;
            long andIncrement = atomicLongFieldUpdater.getAndIncrement(this);
            long j8 = andIncrement & 1152921504606846975L;
            boolean m14945v = m14945v(andIncrement, false);
            int i10 = AbstractC8949g.f37493b;
            long j9 = i10;
            long j10 = j8 / j9;
            int i11 = (int) (j8 % j9);
            long j11 = c8955m2.f43611o;
            C0900B c0900b = C0900B.f3255a;
            if (j11 != j10) {
                C8955m m14915b = m14915b(this, j10, c8955m2);
                if (m14915b != null) {
                    c8955m2 = m14915b;
                } else if (m14945v) {
                    Object m14920B = m14920B(interfaceC2717d, obj);
                    return m14920B == EnumC2975a.f10724m ? m14920B : c0900b;
                }
            }
            int m14917f = m14917f(this, c8955m2, i11, obj, j8, null, m14945v);
            if (m14917f == 0) {
                c8955m2.m16313a();
                return c0900b;
            }
            if (m14917f == 1) {
                return c0900b;
            }
            if (m14917f == 2) {
                if (!m14945v) {
                    return c0900b;
                }
                c8955m2.m16335i();
                Object m14920B2 = m14920B(interfaceC2717d, obj);
                return m14920B2 == EnumC2975a.f10724m ? m14920B2 : c0900b;
            }
            AtomicLongFieldUpdater atomicLongFieldUpdater2 = f37482o;
            if (m14917f == 3) {
                C7691l m13239t = AbstractC7635F.m13239t(AbstractC4759u.m7870L(interfaceC2717d));
                try {
                    int m14917f2 = m14917f(this, c8955m2, i11, obj, j8, m13239t, false);
                    if (m14917f2 == 0) {
                        c8955m2.m16313a();
                    } else if (m14917f2 != 1) {
                        if (m14917f2 != 2) {
                            if (m14917f2 != 4) {
                                String str = "unexpected";
                                if (m14917f2 != 5) {
                                    throw new IllegalStateException("unexpected");
                                }
                                c8955m2.m16313a();
                                C8955m c8955m3 = (C8955m) atomicReferenceFieldUpdater.get(this);
                                while (true) {
                                    long andIncrement2 = atomicLongFieldUpdater.getAndIncrement(this);
                                    long j12 = andIncrement2 & 1152921504606846975L;
                                    boolean m14945v2 = m14945v(andIncrement2, false);
                                    int i12 = AbstractC8949g.f37493b;
                                    AtomicLongFieldUpdater atomicLongFieldUpdater3 = atomicLongFieldUpdater;
                                    long j13 = i12;
                                    String str2 = str;
                                    long j14 = j12 / j13;
                                    int i13 = (int) (j12 % j13);
                                    AtomicLongFieldUpdater atomicLongFieldUpdater4 = atomicLongFieldUpdater2;
                                    if (c8955m3.f43611o != j14) {
                                        C8955m m14915b2 = m14915b(this, j14, c8955m3);
                                        if (m14915b2 != null) {
                                            z8 = m14945v2;
                                            c8955m = m14915b2;
                                            i8 = i12;
                                            i9 = i13;
                                        } else {
                                            if (m14945v2) {
                                                break;
                                            }
                                            atomicLongFieldUpdater = atomicLongFieldUpdater3;
                                            str = str2;
                                            atomicLongFieldUpdater2 = atomicLongFieldUpdater4;
                                        }
                                    } else {
                                        i8 = i12;
                                        i9 = i13;
                                        z8 = m14945v2;
                                        c8955m = c8955m3;
                                    }
                                    int m14917f3 = m14917f(this, c8955m, i9, obj, j12, m13239t, z8);
                                    boolean z9 = z8;
                                    C8955m c8955m4 = c8955m;
                                    if (m14917f3 == 0) {
                                        c8955m4.m16313a();
                                        break;
                                    }
                                    if (m14917f3 == 1) {
                                        break;
                                    }
                                    if (m14917f3 != 2) {
                                        if (m14917f3 == 3) {
                                            throw new IllegalStateException(str2);
                                        }
                                        if (m14917f3 != 4) {
                                            if (m14917f3 == 5) {
                                                c8955m4.m16313a();
                                            }
                                            c8955m3 = c8955m4;
                                            atomicLongFieldUpdater = atomicLongFieldUpdater3;
                                            str = str2;
                                            atomicLongFieldUpdater2 = atomicLongFieldUpdater4;
                                        } else if (j12 < atomicLongFieldUpdater4.get(this)) {
                                            c8955m4.m16313a();
                                        }
                                    } else if (z9) {
                                        c8955m4.m16335i();
                                    } else {
                                        m13239t.mo13271a(c8955m4, i8 + i9);
                                    }
                                }
                            } else if (j8 < atomicLongFieldUpdater2.get(this)) {
                                c8955m2.m16313a();
                            }
                            m14916e(this, obj, m13239t);
                        } else {
                            m13239t.mo13271a(c8955m2, i11 + i10);
                        }
                        m13309t = m13239t.m13309t();
                        enumC2975a = EnumC2975a.f10724m;
                        if (m13309t != enumC2975a) {
                            m13309t = c0900b;
                        }
                        return m13309t != enumC2975a ? m13309t : c0900b;
                    }
                    m13239t.mo623k(c0900b);
                    m13309t = m13239t.m13309t();
                    enumC2975a = EnumC2975a.f10724m;
                    if (m13309t != enumC2975a) {
                    }
                    if (m13309t != enumC2975a) {
                    }
                } catch (Throwable th) {
                    m13239t.m13299D();
                    throw th;
                }
            } else {
                if (m14917f == 4) {
                    if (j8 < atomicLongFieldUpdater2.get(this)) {
                        c8955m2.m16313a();
                    }
                    Object m14920B3 = m14920B(interfaceC2717d, obj);
                    return m14920B3 == EnumC2975a.f10724m ? m14920B3 : c0900b;
                }
                if (m14917f == 5) {
                    c8955m2.m16313a();
                }
            }
        }
    }

    @Override // p313j7.InterfaceC8962t
    /* renamed from: c */
    public final void mo14929c(CancellationException cancellationException) {
        if (cancellationException == null) {
            cancellationException = new CancellationException("Channel was cancelled");
        }
        m14932h(cancellationException, true);
    }

    @Override // p313j7.InterfaceC8962t
    /* renamed from: d */
    public final Object mo14930d(InterfaceC2717d interfaceC2717d) {
        C8955m c8955m;
        Throwable th;
        C8955m c8955m2;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f37486s;
        C8955m c8955m3 = (C8955m) atomicReferenceFieldUpdater.get(this);
        while (!m14946w()) {
            AtomicLongFieldUpdater atomicLongFieldUpdater = f37482o;
            long andIncrement = atomicLongFieldUpdater.getAndIncrement(this);
            long j8 = AbstractC8949g.f37493b;
            long j9 = andIncrement / j8;
            int i8 = (int) (andIncrement % j8);
            if (c8955m3.f43611o != j9) {
                C8955m m14937m = m14937m(j9, c8955m3);
                if (m14937m == null) {
                    continue;
                } else {
                    c8955m = m14937m;
                }
            } else {
                c8955m = c8955m3;
            }
            Object m14925H = m14925H(c8955m, i8, andIncrement, null);
            C10225w c10225w = AbstractC8949g.f37504m;
            if (m14925H == c10225w) {
                throw new IllegalStateException("unexpected");
            }
            C10225w c10225w2 = AbstractC8949g.f37506o;
            if (m14925H == c10225w2) {
                if (andIncrement < m14944t()) {
                    c8955m.m16313a();
                }
                c8955m3 = c8955m;
            } else {
                if (m14925H != AbstractC8949g.f37505n) {
                    c8955m.m16313a();
                    return m14925H;
                }
                C7691l m13239t = AbstractC7635F.m13239t(AbstractC4759u.m7870L(interfaceC2717d));
                C8947e c8947e = this;
                try {
                    Object m14925H2 = c8947e.m14925H(c8955m, i8, andIncrement, m13239t);
                    if (m14925H2 == c10225w) {
                        m13239t.mo13271a(c8955m, i8);
                    } else {
                        if (m14925H2 == c10225w2) {
                            if (andIncrement < m14944t()) {
                                c8955m.m16313a();
                            }
                            C8955m c8955m4 = (C8955m) atomicReferenceFieldUpdater.get(this);
                            while (true) {
                                if (m14946w()) {
                                    m13239t.mo623k(AbstractC4759u.m7903z(m14941q()));
                                    break;
                                }
                                C7691l c7691l = m13239t;
                                try {
                                    long andIncrement2 = atomicLongFieldUpdater.getAndIncrement(this);
                                    long j10 = AbstractC8949g.f37493b;
                                    long j11 = andIncrement2 / j10;
                                    int i9 = (int) (andIncrement2 % j10);
                                    if (c8955m4.f43611o != j11) {
                                        try {
                                            C8955m m14937m2 = m14937m(j11, c8955m4);
                                            if (m14937m2 == null) {
                                                m13239t = c7691l;
                                            } else {
                                                c8955m2 = m14937m2;
                                            }
                                        } catch (Throwable th2) {
                                            th = th2;
                                            m13239t = c7691l;
                                            m13239t.m13299D();
                                            throw th;
                                        }
                                    } else {
                                        c8955m2 = c8955m4;
                                    }
                                    m14925H2 = c8947e.m14925H(c8955m2, i9, andIncrement2, c7691l);
                                    C8955m c8955m5 = c8955m2;
                                    m13239t = c7691l;
                                    if (m14925H2 == AbstractC8949g.f37504m) {
                                        m13239t.mo13271a(c8955m5, i9);
                                        break;
                                    }
                                    if (m14925H2 == AbstractC8949g.f37506o) {
                                        if (andIncrement2 < m14944t()) {
                                            c8955m5.m16313a();
                                        }
                                        c8947e = this;
                                        c8955m4 = c8955m5;
                                    } else {
                                        if (m14925H2 == AbstractC8949g.f37505n) {
                                            throw new IllegalStateException("unexpected");
                                        }
                                        c8955m5.m16313a();
                                    }
                                } catch (Throwable th3) {
                                    th = th3;
                                    m13239t = c7691l;
                                    th = th;
                                    m13239t.m13299D();
                                    throw th;
                                }
                            }
                        } else {
                            c8955m.m16313a();
                        }
                        m13239t.mo13291g(m14925H2, null);
                    }
                    Object m13309t = m13239t.m13309t();
                    EnumC2975a enumC2975a = EnumC2975a.f10724m;
                    return m13309t;
                } catch (Throwable th4) {
                    th = th4;
                }
            }
        }
        Throwable m14941q = m14941q();
        int i10 = AbstractC10224v.f43612a;
        throw m14941q;
    }

    /* renamed from: g */
    public final boolean m14931g(long j8) {
        return j8 < f37483p.get(this) || j8 < f37482o.get(this) + ((long) this.f37490m);
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0031  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x003c A[LOOP:2: B:17:0x003c->B:39:?, LOOP_START] */
    /* JADX WARN: Removed duplicated region for block: B:22:0x006e A[LOOP:3: B:22:0x006e->B:30:?, LOOP_LABEL: LOOP:3: B:22:0x006e->B:30:?, LOOP_START] */
    /* JADX WARN: Removed duplicated region for block: B:40:0x004c A[LOOP:5: B:40:0x004c->B:48:?, LOOP_START] */
    /* JADX WARN: Removed duplicated region for block: B:52:0x002f A[SYNTHETIC] */
    /* renamed from: h */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean m14932h(Throwable th, boolean z8) {
        C8947e c8947e;
        C10225w c10225w;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        boolean z9;
        long j8;
        long j9;
        long j10;
        Object obj;
        long j11;
        long j12;
        AtomicLongFieldUpdater atomicLongFieldUpdater = f37481n;
        if (z8) {
            do {
                j12 = atomicLongFieldUpdater.get(this);
                if (((int) (j12 >> 60)) == 0) {
                    C8955m c8955m = AbstractC8949g.f37492a;
                    c8947e = this;
                }
            } while (!atomicLongFieldUpdater.compareAndSet(c8947e, j12, (j12 & 1152921504606846975L) + (1 << 60)));
            c10225w = AbstractC8949g.f37510s;
            while (true) {
                atomicReferenceFieldUpdater = f37488u;
                if (!atomicReferenceFieldUpdater.compareAndSet(this, c10225w, th)) {
                    z9 = true;
                    break;
                }
                if (atomicReferenceFieldUpdater.get(this) != c10225w) {
                    z9 = false;
                    break;
                }
            }
            if (z8) {
                do {
                    j8 = atomicLongFieldUpdater.get(this);
                    int i8 = (int) (j8 >> 60);
                    if (i8 == 0) {
                        j9 = j8 & 1152921504606846975L;
                        j10 = 2;
                    } else {
                        if (i8 != 1) {
                            break;
                        }
                        j9 = j8 & 1152921504606846975L;
                        j10 = 3;
                    }
                } while (!atomicLongFieldUpdater.compareAndSet(c8947e, j8, (j10 << 60) + j9));
            } else {
                do {
                    j11 = atomicLongFieldUpdater.get(this);
                } while (!atomicLongFieldUpdater.compareAndSet(c8947e, j11, (3 << 60) + (j11 & 1152921504606846975L)));
            }
            m14947x();
            if (z9) {
                loop3: while (true) {
                    AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = f37489v;
                    obj = atomicReferenceFieldUpdater2.get(this);
                    C10225w c10225w2 = obj == null ? AbstractC8949g.f37508q : AbstractC8949g.f37509r;
                    while (!atomicReferenceFieldUpdater2.compareAndSet(this, obj, c10225w2)) {
                        if (atomicReferenceFieldUpdater2.get(this) != obj) {
                            break;
                        }
                    }
                }
                if (obj != null) {
                    AbstractC5433A.m9010d(1, obj);
                    ((InterfaceC5042c) obj).mo350c(m14939o());
                    return z9;
                }
            }
            return z9;
        }
        c8947e = this;
        c10225w = AbstractC8949g.f37510s;
        while (true) {
            atomicReferenceFieldUpdater = f37488u;
            if (!atomicReferenceFieldUpdater.compareAndSet(this, c10225w, th)) {
            }
        }
        if (z8) {
        }
        m14947x();
        if (z9) {
        }
        return z9;
    }

    /* JADX WARN: Code restructure failed: missing block: B:54:0x0090, code lost:
    
        r1 = (p313j7.C8955m) ((p340m7.AbstractC10206d) p340m7.AbstractC10206d.f43579n.get(r1));
     */
    /* renamed from: i */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final C8955m m14933i(long j8) {
        Object obj;
        long j9;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        Object obj2 = f37487t.get(this);
        C8955m c8955m = (C8955m) f37485r.get(this);
        if (c8955m.f43611o > ((C8955m) obj2).f43611o) {
            obj2 = c8955m;
        }
        C8955m c8955m2 = (C8955m) f37486s.get(this);
        if (c8955m2.f43611o > ((C8955m) obj2).f43611o) {
            obj2 = c8955m2;
        }
        AbstractC10206d abstractC10206d = (AbstractC10206d) obj2;
        loop0: while (true) {
            abstractC10206d.getClass();
            Object obj3 = AbstractC10206d.f43578m.get(abstractC10206d);
            C10225w c10225w = AbstractC10203a.f43572b;
            obj = null;
            if (obj3 == c10225w) {
                break;
            }
            AbstractC10206d abstractC10206d2 = (AbstractC10206d) obj3;
            if (abstractC10206d2 == null) {
                do {
                    atomicReferenceFieldUpdater = AbstractC10206d.f43578m;
                    if (atomicReferenceFieldUpdater.compareAndSet(abstractC10206d, null, c10225w)) {
                        break loop0;
                    }
                } while (atomicReferenceFieldUpdater.get(abstractC10206d) == null);
            } else {
                abstractC10206d = abstractC10206d2;
            }
        }
        C8955m c8955m3 = (C8955m) abstractC10206d;
        if (mo14948y()) {
            C8955m c8955m4 = c8955m3;
            loop2: do {
                int i8 = AbstractC8949g.f37493b - 1;
                while (true) {
                    if (-1 >= i8) {
                        break;
                    }
                    j9 = (c8955m4.f43611o * AbstractC8949g.f37493b) + i8;
                    if (j9 < f37482o.get(this)) {
                        break loop2;
                    }
                    while (true) {
                        Object m14955l = c8955m4.m14955l(i8);
                        if (m14955l != null && m14955l != AbstractC8949g.f37496e) {
                            if (m14955l == AbstractC8949g.f37495d) {
                                break loop2;
                            }
                        } else {
                            if (c8955m4.m14954k(m14955l, i8, AbstractC8949g.f37503l)) {
                                c8955m4.m16335i();
                                break;
                            }
                        }
                    }
                    i8--;
                }
            } while (c8955m4 != null);
            j9 = -1;
            if (j9 != -1) {
                m14935k(j9);
            }
        }
        loop5: for (C8955m c8955m5 = c8955m3; c8955m5 != null; c8955m5 = (C8955m) ((AbstractC10206d) AbstractC10206d.f43579n.get(c8955m5))) {
            for (int i9 = AbstractC8949g.f37493b - 1; -1 < i9; i9--) {
                if ((c8955m5.f43611o * AbstractC8949g.f37493b) + i9 < j8) {
                    break loop5;
                }
                while (true) {
                    Object m14955l2 = c8955m5.m14955l(i9);
                    if (m14955l2 != null && m14955l2 != AbstractC8949g.f37496e) {
                        if (!(m14955l2 instanceof C8964v)) {
                            if (!(m14955l2 instanceof InterfaceC7659R0)) {
                                break;
                            }
                            if (c8955m5.m14954k(m14955l2, i9, AbstractC8949g.f37503l)) {
                                obj = AbstractC10203a.m16304e(obj, m14955l2);
                                c8955m5.m14956m(i9, true);
                                break;
                            }
                        } else {
                            if (c8955m5.m14954k(m14955l2, i9, AbstractC8949g.f37503l)) {
                                obj = AbstractC10203a.m16304e(obj, ((C8964v) m14955l2).f37525a);
                                c8955m5.m14956m(i9, true);
                                break;
                            }
                        }
                    } else {
                        if (c8955m5.m14954k(m14955l2, i9, AbstractC8949g.f37503l)) {
                            c8955m5.m16335i();
                            break;
                        }
                    }
                }
            }
        }
        if (obj != null) {
            if (!(obj instanceof ArrayList)) {
                m14922E((InterfaceC7659R0) obj, true);
                return c8955m3;
            }
            ArrayList arrayList = (ArrayList) obj;
            for (int size = arrayList.size() - 1; -1 < size; size--) {
                m14922E((InterfaceC7659R0) arrayList.get(size), true);
            }
        }
        return c8955m3;
    }

    @Override // p313j7.InterfaceC8962t
    public final C8944b iterator() {
        return new C8944b(this);
    }

    @Override // p313j7.InterfaceC8963u
    /* renamed from: j */
    public final boolean mo14934j(Throwable th) {
        return m14932h(th, false);
    }

    /* renamed from: k */
    public final void m14935k(long j8) {
        C8955m c8955m = (C8955m) f37486s.get(this);
        while (true) {
            AtomicLongFieldUpdater atomicLongFieldUpdater = f37482o;
            long j9 = atomicLongFieldUpdater.get(this);
            if (j8 < Math.max(this.f37490m + j9, f37483p.get(this))) {
                return;
            }
            if (atomicLongFieldUpdater.compareAndSet(this, j9, 1 + j9)) {
                long j10 = AbstractC8949g.f37493b;
                long j11 = j9 / j10;
                int i8 = (int) (j9 % j10);
                if (c8955m.f43611o != j11) {
                    C8955m m14937m = m14937m(j11, c8955m);
                    if (m14937m != null) {
                        c8955m = m14937m;
                    }
                }
                C8955m c8955m2 = c8955m;
                if (m14925H(c8955m2, i8, j9, null) != AbstractC8949g.f37506o) {
                    c8955m2.m16313a();
                } else if (j9 < m14944t()) {
                    c8955m2.m16313a();
                }
                c8955m = c8955m2;
            }
        }
    }

    /* renamed from: l */
    public final void m14936l() {
        Object m16301b;
        if (m14949z()) {
            return;
        }
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f37487t;
        C8955m c8955m = (C8955m) atomicReferenceFieldUpdater.get(this);
        loop0: while (true) {
            long andIncrement = f37483p.getAndIncrement(this);
            long j8 = andIncrement / AbstractC8949g.f37493b;
            if (m14944t() <= andIncrement) {
                if (c8955m.f43611o < j8 && c8955m.m16314b() != null) {
                    m14919A(j8, c8955m);
                }
                m14918u(this);
                return;
            }
            if (c8955m.f43611o != j8) {
                C8948f c8948f = C8948f.f37491u;
                while (true) {
                    m16301b = AbstractC10203a.m16301b(c8955m, j8, c8948f);
                    if (!AbstractC10203a.m16303d(m16301b)) {
                        AbstractC10223u m16302c = AbstractC10203a.m16302c(m16301b);
                        while (true) {
                            AbstractC10223u abstractC10223u = (AbstractC10223u) atomicReferenceFieldUpdater.get(this);
                            if (abstractC10223u.f43611o >= m16302c.f43611o) {
                                break;
                            }
                            if (!m16302c.m16336j()) {
                                break;
                            }
                            if (AbstractC7166j.m12502C(atomicReferenceFieldUpdater, this, abstractC10223u, m16302c)) {
                                if (abstractC10223u.m16334f()) {
                                    abstractC10223u.m16316e();
                                }
                            } else if (m16302c.m16334f()) {
                                m16302c.m16316e();
                            }
                        }
                    } else {
                        break;
                    }
                }
                C8955m c8955m2 = null;
                if (AbstractC10203a.m16303d(m16301b)) {
                    m14947x();
                    m14919A(j8, c8955m);
                    m14918u(this);
                } else {
                    C8955m c8955m3 = (C8955m) AbstractC10203a.m16302c(m16301b);
                    long j9 = c8955m3.f43611o;
                    if (j9 > j8) {
                        long j10 = j9 * AbstractC8949g.f37493b;
                        if (f37483p.compareAndSet(this, 1 + andIncrement, j10)) {
                            AtomicLongFieldUpdater atomicLongFieldUpdater = f37484q;
                            if ((atomicLongFieldUpdater.addAndGet(this, j10 - andIncrement) & 4611686018427387904L) != 0) {
                                while ((atomicLongFieldUpdater.get(this) & 4611686018427387904L) != 0) {
                                }
                            }
                        } else {
                            m14918u(this);
                        }
                    } else {
                        c8955m2 = c8955m3;
                    }
                }
                if (c8955m2 == null) {
                    continue;
                } else {
                    c8955m = c8955m2;
                }
            }
            int i8 = (int) (andIncrement % AbstractC8949g.f37493b);
            Object m14955l = c8955m.m14955l(i8);
            boolean z8 = m14955l instanceof InterfaceC7659R0;
            AtomicLongFieldUpdater atomicLongFieldUpdater2 = f37482o;
            if (!z8 || andIncrement < atomicLongFieldUpdater2.get(this) || !c8955m.m14954k(m14955l, i8, AbstractC8949g.f37498g)) {
                while (true) {
                    Object m14955l2 = c8955m.m14955l(i8);
                    if (!(m14955l2 instanceof InterfaceC7659R0)) {
                        if (m14955l2 != AbstractC8949g.f37501j) {
                            if (m14955l2 != null) {
                                if (m14955l2 == AbstractC8949g.f37495d || m14955l2 == AbstractC8949g.f37499h || m14955l2 == AbstractC8949g.f37500i || m14955l2 == AbstractC8949g.f37502k || m14955l2 == AbstractC8949g.f37503l) {
                                    break loop0;
                                }
                                if (m14955l2 != AbstractC8949g.f37497f) {
                                    throw new IllegalStateException(("Unexpected cell state: " + m14955l2).toString());
                                }
                            } else if (c8955m.m14954k(m14955l2, i8, AbstractC8949g.f37496e)) {
                                break loop0;
                            }
                        } else {
                            break;
                        }
                    } else if (andIncrement < atomicLongFieldUpdater2.get(this)) {
                        if (c8955m.m14954k(m14955l2, i8, new C8964v((InterfaceC7659R0) m14955l2))) {
                            break loop0;
                        }
                    } else if (c8955m.m14954k(m14955l2, i8, AbstractC8949g.f37498g)) {
                        if (m14924G(m14955l2, c8955m, i8)) {
                            c8955m.m14958o(i8, AbstractC8949g.f37495d);
                            break;
                        } else {
                            c8955m.m14958o(i8, AbstractC8949g.f37501j);
                            c8955m.m16335i();
                        }
                    }
                }
            } else if (m14924G(m14955l, c8955m, i8)) {
                c8955m.m14958o(i8, AbstractC8949g.f37495d);
                break;
            } else {
                c8955m.m14958o(i8, AbstractC8949g.f37501j);
                c8955m.m16335i();
                m14918u(this);
            }
        }
        m14918u(this);
    }

    /* renamed from: m */
    public final C8955m m14937m(long j8, C8955m c8955m) {
        Object m16301b;
        AtomicLongFieldUpdater atomicLongFieldUpdater;
        long j9;
        C8955m c8955m2 = AbstractC8949g.f37492a;
        C8948f c8948f = C8948f.f37491u;
        loop0: while (true) {
            m16301b = AbstractC10203a.m16301b(c8955m, j8, c8948f);
            if (!AbstractC10203a.m16303d(m16301b)) {
                AbstractC10223u m16302c = AbstractC10203a.m16302c(m16301b);
                while (true) {
                    AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f37486s;
                    AbstractC10223u abstractC10223u = (AbstractC10223u) atomicReferenceFieldUpdater.get(this);
                    if (abstractC10223u.f43611o >= m16302c.f43611o) {
                        break loop0;
                    }
                    if (!m16302c.m16336j()) {
                        break;
                    }
                    while (!atomicReferenceFieldUpdater.compareAndSet(this, abstractC10223u, m16302c)) {
                        if (atomicReferenceFieldUpdater.get(this) != abstractC10223u) {
                            if (m16302c.m16334f()) {
                                m16302c.m16316e();
                            }
                        }
                    }
                    if (abstractC10223u.m16334f()) {
                        abstractC10223u.m16316e();
                    }
                }
            } else {
                break;
            }
        }
        if (AbstractC10203a.m16303d(m16301b)) {
            m14947x();
            if (c8955m.f43611o * AbstractC8949g.f37493b < m14944t()) {
                c8955m.m16313a();
                return null;
            }
        } else {
            C8955m c8955m3 = (C8955m) AbstractC10203a.m16302c(m16301b);
            boolean m14949z = m14949z();
            long j10 = c8955m3.f43611o;
            if (!m14949z && j8 <= f37483p.get(this) / AbstractC8949g.f37493b) {
                while (true) {
                    AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = f37487t;
                    AbstractC10223u abstractC10223u2 = (AbstractC10223u) atomicReferenceFieldUpdater2.get(this);
                    if (abstractC10223u2.f43611o >= j10 || !c8955m3.m16336j()) {
                        break;
                    }
                    while (!atomicReferenceFieldUpdater2.compareAndSet(this, abstractC10223u2, c8955m3)) {
                        if (atomicReferenceFieldUpdater2.get(this) != abstractC10223u2) {
                            if (c8955m3.m16334f()) {
                                c8955m3.m16316e();
                            }
                        }
                    }
                    if (abstractC10223u2.m16334f()) {
                        abstractC10223u2.m16316e();
                    }
                }
            }
            if (j10 <= j8) {
                return c8955m3;
            }
            long j11 = j10 * AbstractC8949g.f37493b;
            do {
                atomicLongFieldUpdater = f37482o;
                j9 = atomicLongFieldUpdater.get(this);
                if (j9 >= j11) {
                    break;
                }
            } while (!atomicLongFieldUpdater.compareAndSet(this, j9, j11));
            if (j10 * AbstractC8949g.f37493b < m14944t()) {
                c8955m3.m16313a();
            }
        }
        return null;
    }

    @Override // p313j7.InterfaceC8962t
    /* renamed from: n */
    public final Object mo14938n(C10088t c10088t) {
        return m14914C(this, c10088t);
    }

    /* renamed from: o */
    public final Throwable m14939o() {
        return (Throwable) f37488u.get(this);
    }

    @Override // p313j7.InterfaceC8962t
    /* renamed from: p */
    public final Object mo14940p() {
        C8955m c8955m;
        AtomicLongFieldUpdater atomicLongFieldUpdater = f37482o;
        long j8 = atomicLongFieldUpdater.get(this);
        long j9 = f37481n.get(this);
        if (m14945v(j9, true)) {
            return new C8952j(m14939o());
        }
        long j10 = j9 & 1152921504606846975L;
        C8953k c8953k = C8954l.f37515b;
        if (j8 >= j10) {
            return c8953k;
        }
        Object obj = AbstractC8949g.f37502k;
        C8955m c8955m2 = (C8955m) f37486s.get(this);
        while (!m14946w()) {
            long andIncrement = atomicLongFieldUpdater.getAndIncrement(this);
            long j11 = AbstractC8949g.f37493b;
            long j12 = andIncrement / j11;
            int i8 = (int) (andIncrement % j11);
            if (c8955m2.f43611o != j12) {
                C8955m m14937m = m14937m(j12, c8955m2);
                if (m14937m == null) {
                    continue;
                } else {
                    c8955m = m14937m;
                }
            } else {
                c8955m = c8955m2;
            }
            Object m14925H = m14925H(c8955m, i8, andIncrement, obj);
            C8955m c8955m3 = c8955m;
            if (m14925H == AbstractC8949g.f37504m) {
                InterfaceC7659R0 interfaceC7659R0 = obj instanceof InterfaceC7659R0 ? (InterfaceC7659R0) obj : null;
                if (interfaceC7659R0 != null) {
                    interfaceC7659R0.mo13271a(c8955m3, i8);
                }
                m14927J(andIncrement);
                c8955m3.m16335i();
                return c8953k;
            }
            if (m14925H != AbstractC8949g.f37506o) {
                if (m14925H == AbstractC8949g.f37505n) {
                    throw new IllegalStateException("unexpected");
                }
                c8955m3.m16313a();
                return m14925H;
            }
            if (andIncrement < m14944t()) {
                c8955m3.m16313a();
            }
            c8955m2 = c8955m3;
        }
        return new C8952j(m14939o());
    }

    /* renamed from: q */
    public final Throwable m14941q() {
        Throwable m14939o = m14939o();
        return m14939o == null ? new C8956n() : m14939o;
    }

    /* renamed from: r */
    public final Throwable m14942r() {
        Throwable m14939o = m14939o();
        return m14939o == null ? new C4723y("Channel was closed") : m14939o;
    }

    @Override // p313j7.InterfaceC8963u
    /* renamed from: s */
    public Object mo14943s(Object obj) {
        AtomicLongFieldUpdater atomicLongFieldUpdater = f37481n;
        boolean z8 = false;
        long j8 = 1152921504606846975L;
        boolean z9 = m14945v(atomicLongFieldUpdater.get(this), false) ? false : !m14931g(r1 & 1152921504606846975L);
        C8953k c8953k = C8954l.f37515b;
        if (z9) {
            return c8953k;
        }
        Object obj2 = AbstractC8949g.f37501j;
        C8955m c8955m = (C8955m) f37485r.get(this);
        while (true) {
            long andIncrement = atomicLongFieldUpdater.getAndIncrement(this);
            long j9 = andIncrement & j8;
            boolean m14945v = m14945v(andIncrement, z8);
            int i8 = AbstractC8949g.f37493b;
            long j10 = i8;
            long j11 = j9 / j10;
            int i9 = (int) (j9 % j10);
            if (c8955m.f43611o != j11) {
                C8955m m14915b = m14915b(this, j11, c8955m);
                if (m14915b != null) {
                    c8955m = m14915b;
                } else {
                    if (m14945v) {
                        return new C8952j(m14942r());
                    }
                    z8 = false;
                    j8 = 1152921504606846975L;
                }
            }
            int m14917f = m14917f(this, c8955m, i9, obj, j9, obj2, m14945v);
            C0900B c0900b = C0900B.f3255a;
            if (m14917f == 0) {
                c8955m.m16313a();
                return c0900b;
            }
            if (m14917f == 1) {
                return c0900b;
            }
            if (m14917f == 2) {
                if (m14945v) {
                    c8955m.m16335i();
                    return new C8952j(m14942r());
                }
                InterfaceC7659R0 interfaceC7659R0 = obj2 instanceof InterfaceC7659R0 ? (InterfaceC7659R0) obj2 : null;
                if (interfaceC7659R0 != null) {
                    interfaceC7659R0.mo13271a(c8955m, i9 + i8);
                }
                c8955m.m16335i();
                return c8953k;
            }
            if (m14917f == 3) {
                throw new IllegalStateException("unexpected");
            }
            if (m14917f == 4) {
                if (j9 < f37482o.get(this)) {
                    c8955m.m16313a();
                }
                return new C8952j(m14942r());
            }
            if (m14917f == 5) {
                c8955m.m16313a();
            }
            z8 = false;
            j8 = 1152921504606846975L;
        }
    }

    /* renamed from: t */
    public final long m14944t() {
        return f37481n.get(this) & 1152921504606846975L;
    }

    /* JADX WARN: Code restructure failed: missing block: B:103:0x01c6, code lost:
    
        r3 = (p313j7.C8955m) r3.m16314b();
     */
    /* JADX WARN: Multi-variable type inference failed */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final String toString() {
        String obj;
        StringBuilder sb = new StringBuilder();
        int i8 = (int) (f37481n.get(this) >> 60);
        if (i8 == 2) {
            sb.append("closed,");
        } else if (i8 == 3) {
            sb.append("cancelled,");
        }
        sb.append("capacity=" + this.f37490m + ',');
        sb.append("data=[");
        List m2345h0 = AbstractC1148q.m2345h0(f37486s.get(this), f37485r.get(this), f37487t.get(this));
        ArrayList arrayList = new ArrayList();
        for (Object obj2 : m2345h0) {
            if (((C8955m) obj2) != AbstractC8949g.f37492a) {
                arrayList.add(obj2);
            }
        }
        Iterator it = arrayList.iterator();
        if (!it.hasNext()) {
            throw new NoSuchElementException();
        }
        Object next = it.next();
        if (it.hasNext()) {
            long j8 = ((C8955m) next).f43611o;
            do {
                Object next2 = it.next();
                long j9 = ((C8955m) next2).f43611o;
                if (j8 > j9) {
                    next = next2;
                    j8 = j9;
                }
            } while (it.hasNext());
        }
        C8955m c8955m = (C8955m) next;
        long j10 = f37482o.get(this);
        long m14944t = m14944t();
        loop2: do {
            int i9 = AbstractC8949g.f37493b;
            int i10 = 0;
            while (true) {
                if (i10 >= i9) {
                    break;
                }
                long j11 = (c8955m.f43611o * AbstractC8949g.f37493b) + i10;
                if (j11 >= m14944t && j11 >= j10) {
                    break loop2;
                }
                Object m14955l = c8955m.m14955l(i10);
                Object obj3 = c8955m.f37518r.get(i10 * 2);
                if (m14955l instanceof InterfaceC7689k) {
                    obj = (j11 >= j10 || j11 < m14944t) ? (j11 >= m14944t || j11 < j10) ? "cont" : "send" : "receive";
                } else if (m14955l instanceof InterfaceC10650d) {
                    obj = (j11 >= j10 || j11 < m14944t) ? (j11 >= m14944t || j11 < j10) ? "select" : "onSend" : "onReceive";
                } else if (m14955l instanceof C8961s) {
                    obj = "receiveCatching";
                } else if (m14955l instanceof C8964v) {
                    obj = "EB(" + m14955l + ')';
                } else if (AbstractC5444k.m9023c(m14955l, AbstractC8949g.f37497f) ? true : AbstractC5444k.m9023c(m14955l, AbstractC8949g.f37498g)) {
                    obj = "resuming_sender";
                } else if (m14955l == null ? true : m14955l.equals(AbstractC8949g.f37496e) ? true : AbstractC5444k.m9023c(m14955l, AbstractC8949g.f37500i) ? true : AbstractC5444k.m9023c(m14955l, AbstractC8949g.f37499h) ? true : AbstractC5444k.m9023c(m14955l, AbstractC8949g.f37502k) ? true : AbstractC5444k.m9023c(m14955l, AbstractC8949g.f37501j) ? true : AbstractC5444k.m9023c(m14955l, AbstractC8949g.f37503l)) {
                    i10++;
                } else {
                    obj = m14955l.toString();
                }
                if (obj3 != null) {
                    sb.append("(" + obj + ',' + obj3 + "),");
                } else {
                    sb.append(obj + ',');
                }
                i10++;
            }
        } while (c8955m != null);
        if (AbstractC7049p.m12355d1(sb) == ',') {
            AbstractC5444k.m9027g(sb.deleteCharAt(sb.length() - 1), "deleteCharAt(...)");
        }
        sb.append("]");
        return sb.toString();
    }

    /* JADX WARN: Code restructure failed: missing block: B:84:0x00a4, code lost:
    
        r1 = (p313j7.C8955m) ((p340m7.AbstractC10206d) p340m7.AbstractC10206d.f43579n.get(r1));
     */
    /* renamed from: v */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean m14945v(long j8, boolean z8) {
        int i8 = (int) (j8 >> 60);
        if (i8 != 0 && i8 != 1) {
            AtomicLongFieldUpdater atomicLongFieldUpdater = f37482o;
            if (i8 == 2) {
                m14933i(1152921504606846975L & j8);
                if (z8) {
                    while (true) {
                        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f37486s;
                        C8955m c8955m = (C8955m) atomicReferenceFieldUpdater.get(this);
                        long j9 = atomicLongFieldUpdater.get(this);
                        if (m14944t() <= j9) {
                            break;
                        }
                        long j10 = AbstractC8949g.f37493b;
                        long j11 = j9 / j10;
                        if (c8955m.f43611o != j11 && (c8955m = m14937m(j11, c8955m)) == null) {
                            if (((C8955m) atomicReferenceFieldUpdater.get(this)).f43611o < j11) {
                                break;
                            }
                        } else {
                            c8955m.m16313a();
                            int i9 = (int) (j9 % j10);
                            while (true) {
                                Object m14955l = c8955m.m14955l(i9);
                                if (m14955l == null || m14955l == AbstractC8949g.f37496e) {
                                    if (c8955m.m14954k(m14955l, i9, AbstractC8949g.f37499h)) {
                                        m14936l();
                                        break;
                                    }
                                } else {
                                    if (m14955l == AbstractC8949g.f37495d) {
                                        break;
                                    }
                                    if (m14955l != AbstractC8949g.f37501j) {
                                        if (m14955l != AbstractC8949g.f37503l) {
                                            if (m14955l != AbstractC8949g.f37500i) {
                                                if (m14955l != AbstractC8949g.f37499h) {
                                                    if (m14955l == AbstractC8949g.f37498g) {
                                                        break;
                                                    }
                                                    if (m14955l != AbstractC8949g.f37497f && j9 == atomicLongFieldUpdater.get(this)) {
                                                        break;
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                            f37482o.compareAndSet(this, j9, j9 + 1);
                        }
                    }
                }
            } else {
                if (i8 != 3) {
                    throw new IllegalStateException(AbstractC10303E.m16467u(i8, "unexpected close status: ").toString());
                }
                C8955m m14933i = m14933i(1152921504606846975L & j8);
                Object obj = null;
                loop0: do {
                    int i10 = AbstractC8949g.f37493b - 1;
                    while (true) {
                        if (-1 >= i10) {
                            break;
                        }
                        long j12 = (m14933i.f43611o * AbstractC8949g.f37493b) + i10;
                        while (true) {
                            Object m14955l2 = m14933i.m14955l(i10);
                            if (m14955l2 == AbstractC8949g.f37500i) {
                                break loop0;
                            }
                            if (m14955l2 == AbstractC8949g.f37495d) {
                                if (j12 < atomicLongFieldUpdater.get(this)) {
                                    break loop0;
                                }
                                if (m14933i.m14954k(m14955l2, i10, AbstractC8949g.f37503l)) {
                                    m14933i.m14957n(i10, null);
                                    m14933i.m16335i();
                                    break;
                                }
                            } else if (m14955l2 != AbstractC8949g.f37496e && m14955l2 != null) {
                                if (!(m14955l2 instanceof InterfaceC7659R0) && !(m14955l2 instanceof C8964v)) {
                                    C10225w c10225w = AbstractC8949g.f37498g;
                                    if (m14955l2 == c10225w || m14955l2 == AbstractC8949g.f37497f) {
                                        break loop0;
                                    }
                                    if (m14955l2 != c10225w) {
                                        break;
                                    }
                                } else {
                                    if (j12 < atomicLongFieldUpdater.get(this)) {
                                        break loop0;
                                    }
                                    InterfaceC7659R0 interfaceC7659R0 = m14955l2 instanceof C8964v ? ((C8964v) m14955l2).f37525a : (InterfaceC7659R0) m14955l2;
                                    if (m14933i.m14954k(m14955l2, i10, AbstractC8949g.f37503l)) {
                                        obj = AbstractC10203a.m16304e(obj, interfaceC7659R0);
                                        m14933i.m14957n(i10, null);
                                        m14933i.m16335i();
                                        break;
                                    }
                                }
                            } else if (m14933i.m14954k(m14955l2, i10, AbstractC8949g.f37503l)) {
                                m14933i.m16335i();
                                break;
                            }
                        }
                        i10--;
                    }
                } while (m14933i != null);
                if (obj != null) {
                    if (obj instanceof ArrayList) {
                        ArrayList arrayList = (ArrayList) obj;
                        for (int size = arrayList.size() - 1; -1 < size; size--) {
                            m14922E((InterfaceC7659R0) arrayList.get(size), false);
                        }
                    } else {
                        m14922E((InterfaceC7659R0) obj, false);
                    }
                }
            }
            return true;
        }
        return false;
    }

    /* renamed from: w */
    public final boolean m14946w() {
        return m14945v(f37481n.get(this), true);
    }

    /* renamed from: x */
    public final boolean m14947x() {
        return m14945v(f37481n.get(this), false);
    }

    /* renamed from: y */
    public boolean mo14948y() {
        return false;
    }

    /* renamed from: z */
    public final boolean m14949z() {
        long j8 = f37483p.get(this);
        return j8 == 0 || j8 == Long.MAX_VALUE;
    }
}
