package p293h7;

import java.util.Collection;
import java.util.concurrent.CancellationException;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import p041E6.C0900B;
import p041E6.C0907f;
import p041E6.C0914m;
import p050F6.C1157z;
import p093K6.AbstractC2714a;
import p093K6.C2718e;
import p093K6.C2724k;
import p093K6.InterfaceC2717d;
import p093K6.InterfaceC2721h;
import p093K6.InterfaceC2723j;
import p102L6.EnumC2975a;
import p111M6.AbstractC3097c;
import p111M6.AbstractC3103i;
import p111M6.InterfaceC3098d;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5044e;
import p188W.AbstractC5147m;
import p195W6.AbstractC5433A;
import p195W6.AbstractC5444k;
import p195W6.C5457x;
import p273f5.C7200F0;
import p333m0.AbstractC10102f;
import p333m0.AbstractC10108l;
import p340m7.AbstractC10203a;
import p340m7.C10207e;
import p340m7.C10210h;
import p340m7.C10222t;
import p340m7.C10225w;
import p357o7.C10363e;

/* renamed from: h7.F */
/* loaded from: classes.dex */
public abstract class AbstractC7635F {

    /* renamed from: a */
    public static final C10225w f31448a = new C10225w("RESUME_TOKEN");

    /* renamed from: b */
    public static final C10225w f31449b = new C10225w("REMOVED_TASK");

    /* renamed from: c */
    public static final C10225w f31450c = new C10225w("CLOSED_EMPTY");

    /* renamed from: d */
    public static final C10225w f31451d = new C10225w("COMPLETING_ALREADY");

    /* renamed from: e */
    public static final C10225w f31452e = new C10225w("COMPLETING_WAITING_CHILDREN");

    /* renamed from: f */
    public static final C10225w f31453f = new C10225w("COMPLETING_RETRY");

    /* renamed from: g */
    public static final C10225w f31454g = new C10225w("TOO_LATE_TO_CANCEL");

    /* renamed from: h */
    public static final C10225w f31455h = new C10225w("SEALED");

    /* renamed from: i */
    public static final C7663U f31456i = new C7663U(false);

    /* renamed from: j */
    public static final C7663U f31457j = new C7663U(true);

    /* renamed from: A */
    public static final void m13209A(C7691l c7691l, InterfaceC2717d interfaceC2717d, boolean z8) {
        Object obj = C7691l.f31522s.get(c7691l);
        Throwable mo13265d = c7691l.mo13265d(obj);
        Object m7903z = mo13265d != null ? AbstractC4759u.m7903z(mo13265d) : c7691l.mo13266e(obj);
        if (!z8) {
            interfaceC2717d.mo623k(m7903z);
            return;
        }
        AbstractC5444k.m9026f(interfaceC2717d, "null cannot be cast to non-null type kotlinx.coroutines.internal.DispatchedContinuation<T of kotlinx.coroutines.DispatchedTaskKt.resume>");
        C10210h c10210h = (C10210h) interfaceC2717d;
        AbstractC3097c abstractC3097c = c10210h.f43585q;
        InterfaceC2723j mo620h = abstractC3097c.mo620h();
        Object m16311l = AbstractC10203a.m16311l(mo620h, c10210h.f43587s);
        C7656P0 m13215G = m16311l != AbstractC10203a.f43575e ? m13215G(abstractC3097c, mo620h, m16311l) : null;
        try {
            abstractC3097c.mo623k(m7903z);
            if (m13215G == null || m13215G.m13269q0()) {
                AbstractC10203a.m16305f(mo620h, m16311l);
            }
        } catch (Throwable th) {
            if (m13215G == null || m13215G.m13269q0()) {
                AbstractC10203a.m16305f(mo620h, m16311l);
            }
            throw th;
        }
    }

    /* renamed from: B */
    public static final Object m13210B(InterfaceC2723j interfaceC2723j, InterfaceC5040a interfaceC5040a, InterfaceC2717d interfaceC2717d) {
        return m13216H(interfaceC2723j, new C7688j0(interfaceC5040a, null), interfaceC2717d);
    }

    /* renamed from: C */
    public static final Object m13211C(RunnableC7650M0 runnableC7650M0, InterfaceC5044e interfaceC5044e) {
        Object c7707t;
        Object m13345d0;
        m13240u(runnableC7650M0, false, new C7662T(0, m13236q(runnableC7650M0.f43609p.mo620h()).mo13251l(runnableC7650M0.f31469q, runnableC7650M0, runnableC7650M0.f31493o)), 3);
        try {
            if (AbstractC5147m.m8426E(interfaceC5044e)) {
                AbstractC5433A.m9010d(2, interfaceC5044e);
                c7707t = interfaceC5044e.mo3i(runnableC7650M0, runnableC7650M0);
            } else {
                c7707t = AbstractC4759u.m7885c0(interfaceC5044e, runnableC7650M0, runnableC7650M0);
            }
        } catch (Throwable th) {
            c7707t = new C7707t(th, false);
        }
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        if (c7707t == enumC2975a || (m13345d0 = runnableC7650M0.m13345d0(c7707t)) == f31452e) {
            return enumC2975a;
        }
        if (m13345d0 instanceof C7707t) {
            Throwable th2 = ((C7707t) m13345d0).f31547a;
            if (!(th2 instanceof C7648L0)) {
                throw th2;
            }
            if (((C7648L0) th2).f31467m != runnableC7650M0) {
                throw th2;
            }
            if (c7707t instanceof C7707t) {
                throw ((C7707t) c7707t).f31547a;
            }
        } else {
            c7707t = m13214F(m13345d0);
        }
        return c7707t;
    }

    /* renamed from: D */
    public static final Object m13212D(InterfaceC5044e interfaceC5044e, AbstractC3097c abstractC3097c) {
        C7638G0 c7638g0 = new C7638G0(abstractC3097c.mo620h(), abstractC3097c);
        Object m16143v0 = AbstractC10108l.m16143v0(c7638g0, c7638g0, interfaceC5044e);
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        return m16143v0;
    }

    /* renamed from: E */
    public static final String m13213E(InterfaceC2717d interfaceC2717d) {
        Object m7903z;
        if (interfaceC2717d instanceof C10210h) {
            return interfaceC2717d.toString();
        }
        try {
            m7903z = interfaceC2717d + '@' + m13237r(interfaceC2717d);
        } catch (Throwable th) {
            m7903z = AbstractC4759u.m7903z(th);
        }
        if (C0914m.m1988a(m7903z) != null) {
            m7903z = interfaceC2717d.getClass().getName() + '@' + m13237r(interfaceC2717d);
        }
        return (String) m7903z;
    }

    /* renamed from: F */
    public static final Object m13214F(Object obj) {
        InterfaceC7680f0 interfaceC7680f0;
        C7682g0 c7682g0 = obj instanceof C7682g0 ? (C7682g0) obj : null;
        return (c7682g0 == null || (interfaceC7680f0 = c7682g0.f31512a) == null) ? obj : interfaceC7680f0;
    }

    /* renamed from: G */
    public static final C7656P0 m13215G(InterfaceC2717d interfaceC2717d, InterfaceC2723j interfaceC2723j, Object obj) {
        C7656P0 c7656p0 = null;
        if ((interfaceC2717d instanceof InterfaceC3098d) && interfaceC2723j.mo3363z(C7658Q0.f31479m) != null) {
            InterfaceC3098d interfaceC3098d = (InterfaceC3098d) interfaceC2717d;
            while (true) {
                if ((interfaceC3098d instanceof C7649M) || (interfaceC3098d = interfaceC3098d.mo4915f()) == null) {
                    break;
                }
                if (interfaceC3098d instanceof C7656P0) {
                    c7656p0 = (C7656P0) interfaceC3098d;
                    break;
                }
            }
            if (c7656p0 != null) {
                c7656p0.m13270r0(interfaceC2723j, obj);
            }
        }
        return c7656p0;
    }

    /* renamed from: H */
    public static final Object m13216H(InterfaceC2723j interfaceC2723j, InterfaceC5044e interfaceC5044e, InterfaceC2717d interfaceC2717d) {
        Object m13214F;
        InterfaceC2723j mo620h = interfaceC2717d.mo620h();
        InterfaceC2723j mo3362t = !((Boolean) interfaceC2723j.mo3361m(Boolean.FALSE, C7713w.f31557n)).booleanValue() ? mo620h.mo3362t(interfaceC2723j) : m13234o(mo620h, interfaceC2723j, false);
        m13232m(mo3362t);
        if (mo3362t == mo620h) {
            C10222t c10222t = new C10222t(interfaceC2717d, mo3362t);
            m13214F = AbstractC10108l.m16143v0(c10222t, c10222t, interfaceC5044e);
        } else {
            C2718e c2718e = C2718e.f9704m;
            if (AbstractC5444k.m9023c(mo3362t.mo3363z(c2718e), mo620h.mo3363z(c2718e))) {
                C7656P0 c7656p0 = new C7656P0(interfaceC2717d, mo3362t);
                InterfaceC2723j interfaceC2723j2 = c7656p0.f31493o;
                Object m16311l = AbstractC10203a.m16311l(interfaceC2723j2, null);
                try {
                    Object m16143v0 = AbstractC10108l.m16143v0(c7656p0, c7656p0, interfaceC5044e);
                    AbstractC10203a.m16305f(interfaceC2723j2, m16311l);
                    m13214F = m16143v0;
                } catch (Throwable th) {
                    AbstractC10203a.m16305f(interfaceC2723j2, m16311l);
                    throw th;
                }
            } else {
                C7649M c7649m = new C7649M(interfaceC2717d, mo3362t);
                AbstractC10102f.m16034B0(interfaceC5044e, c7649m, c7649m);
                while (true) {
                    AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = C7649M.f31468q;
                    int i8 = atomicIntegerFieldUpdater.get(c7649m);
                    if (i8 != 0) {
                        if (i8 != 2) {
                            throw new IllegalStateException("Already suspended");
                        }
                        m13214F = m13214F(c7649m.m13339V());
                        if (m13214F instanceof C7707t) {
                            throw ((C7707t) m13214F).f31547a;
                        }
                    } else if (atomicIntegerFieldUpdater.compareAndSet(c7649m, 0, 1)) {
                        m13214F = EnumC2975a.f10724m;
                        break;
                    }
                }
            }
        }
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        return m13214F;
    }

    /* renamed from: I */
    public static final Object m13217I(long j8, InterfaceC5044e interfaceC5044e, AbstractC3097c abstractC3097c) {
        if (j8 <= 0) {
            throw new C7648L0("Timed out immediately", null);
        }
        Object m13211C = m13211C(new RunnableC7650M0(j8, abstractC3097c), interfaceC5044e);
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        return m13211C;
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x005d A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:19:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0033  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    /* renamed from: J */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object m13218J(long j8, InterfaceC5044e interfaceC5044e, InterfaceC2717d interfaceC2717d) {
        C7652N0 c7652n0;
        int i8;
        C5457x c5457x;
        if (interfaceC2717d instanceof C7652N0) {
            c7652n0 = (C7652N0) interfaceC2717d;
            int i9 = c7652n0.f31473r;
            if ((i9 & Integer.MIN_VALUE) != 0) {
                c7652n0.f31473r = i9 - Integer.MIN_VALUE;
                Object obj = c7652n0.f31472q;
                EnumC2975a enumC2975a = EnumC2975a.f10724m;
                i8 = c7652n0.f31473r;
                if (i8 != 0) {
                    AbstractC4759u.m7881Y(obj);
                    if (j8 <= 0) {
                        return null;
                    }
                    C5457x c5457x2 = new C5457x();
                    try {
                        c7652n0.f31471p = c5457x2;
                        c7652n0.f31473r = 1;
                        RunnableC7650M0 runnableC7650M0 = new RunnableC7650M0(j8, c7652n0);
                        c5457x2.f22113m = runnableC7650M0;
                        Object m13211C = m13211C(runnableC7650M0, interfaceC5044e);
                        return m13211C == enumC2975a ? enumC2975a : m13211C;
                    } catch (C7648L0 e3) {
                        e = e3;
                        c5457x = c5457x2;
                    }
                } else {
                    if (i8 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    c5457x = c7652n0.f31471p;
                    try {
                        AbstractC4759u.m7881Y(obj);
                        return obj;
                    } catch (C7648L0 e8) {
                        e = e8;
                    }
                }
                if (e.f31467m != c5457x.f22113m) {
                    return null;
                }
                throw e;
            }
        }
        c7652n0 = new C7652N0(interfaceC2717d);
        Object obj2 = c7652n0.f31472q;
        EnumC2975a enumC2975a2 = EnumC2975a.f10724m;
        i8 = c7652n0.f31473r;
        if (i8 != 0) {
        }
        if (e.f31467m != c5457x.f22113m) {
        }
    }

    /* renamed from: K */
    public static final Object m13219K(AbstractC3097c abstractC3097c) {
        Object obj;
        InterfaceC2723j mo620h = abstractC3097c.mo620h();
        m13232m(mo620h);
        InterfaceC2717d m7870L = AbstractC4759u.m7870L(abstractC3097c);
        C10210h c10210h = m7870L instanceof C10210h ? (C10210h) m7870L : null;
        C0900B c0900b = C0900B.f3255a;
        if (c10210h == null) {
            obj = c0900b;
        } else {
            AbstractC7719z abstractC7719z = c10210h.f43584p;
            if (abstractC7719z.mo7558S(mo620h)) {
                c10210h.f43586r = c0900b;
                c10210h.f31470o = 1;
                abstractC7719z.mo13352R(mo620h, c10210h);
            } else {
                InterfaceC2723j mo3362t = mo620h.mo3362t(new C7661S0());
                c10210h.f43586r = c0900b;
                c10210h.f31470o = 1;
                abstractC7719z.mo13352R(mo3362t, c10210h);
            }
            obj = EnumC2975a.f10724m;
        }
        return obj == EnumC2975a.f10724m ? obj : c0900b;
    }

    /* renamed from: a */
    public static C7703r m13220a() {
        C7703r c7703r = new C7703r(true);
        c7703r.m13340Y(null);
        return c7703r;
    }

    /* renamed from: b */
    public static final C10207e m13221b(InterfaceC2723j interfaceC2723j) {
        if (interfaceC2723j.mo3363z(C7625A.f31439n) == null) {
            interfaceC2723j = interfaceC2723j.mo3362t(m13222c());
        }
        return new C10207e(interfaceC2723j);
    }

    /* renamed from: c */
    public static C7698o0 m13222c() {
        return new C7698o0(null);
    }

    /* renamed from: d */
    public static C7640H0 m13223d() {
        return new C7640H0(null);
    }

    /* renamed from: e */
    public static C7643J m13224e(InterfaceC7631D interfaceC7631D, AbstractC7719z abstractC7719z, EnumC7633E enumC7633E, InterfaceC5044e interfaceC5044e, int i8) {
        InterfaceC2723j interfaceC2723j = abstractC7719z;
        if ((i8 & 1) != 0) {
            interfaceC2723j = C2724k.f9706m;
        }
        if ((i8 & 2) != 0) {
            enumC7633E = EnumC7633E.f31443m;
        }
        InterfaceC2723j m13244y = m13244y(interfaceC7631D, interfaceC2723j);
        C7643J c7718y0 = enumC7633E == EnumC7633E.f31444n ? new C7718y0(m13244y, interfaceC5044e) : new C7643J(m13244y, true);
        c7718y0.m13284p0(enumC7633E, c7718y0, interfaceC5044e);
        return c7718y0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: f */
    public static final Object m13225f(Collection collection, InterfaceC2717d interfaceC2717d) {
        if (collection.isEmpty()) {
            return C1157z.f3959m;
        }
        InterfaceC7641I[] interfaceC7641IArr = (InterfaceC7641I[]) collection.toArray(new InterfaceC7641I[0]);
        C7677e c7677e = new C7677e(interfaceC7641IArr);
        C7691l c7691l = new C7691l(1, AbstractC4759u.m7870L(interfaceC2717d));
        c7691l.m13310u();
        int length = interfaceC7641IArr.length;
        C7673c[] c7673cArr = new C7673c[length];
        for (int i8 = 0; i8 < length; i8++) {
            C7656P0 c7656p0 = interfaceC7641IArr[i8];
            c7656p0.start();
            C7673c c7673c = new C7673c(c7677e, c7691l);
            c7673c.f31501r = m13240u(c7656p0, false, c7673c, 3);
            c7673cArr[i8] = c7673c;
        }
        C7675d c7675d = new C7675d(c7673cArr);
        for (int i9 = 0; i9 < length; i9++) {
            C7673c c7673c2 = c7673cArr[i9];
            c7673c2.getClass();
            C7673c.f31499t.set(c7673c2, c7675d);
        }
        if (C7691l.f31522s.get(c7691l) instanceof InterfaceC7632D0) {
            c7691l.m13313y(c7675d);
        } else {
            c7675d.m13289a();
        }
        Object m13309t = c7691l.m13309t();
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        return m13309t;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x002f  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    /* renamed from: g */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void m13226g(AbstractC3097c abstractC3097c) {
        C7647L c7647l;
        int i8;
        if (abstractC3097c instanceof C7647L) {
            c7647l = (C7647L) abstractC3097c;
            int i9 = c7647l.f31466q;
            if ((i9 & Integer.MIN_VALUE) != 0) {
                c7647l.f31466q = i9 - Integer.MIN_VALUE;
                Object obj = c7647l.f31465p;
                EnumC2975a enumC2975a = EnumC2975a.f10724m;
                i8 = c7647l.f31466q;
                if (i8 != 0) {
                    AbstractC4759u.m7881Y(obj);
                    c7647l.f31466q = 1;
                    C7691l c7691l = new C7691l(1, AbstractC4759u.m7870L(c7647l));
                    c7691l.m13310u();
                    if (c7691l.m13309t() == enumC2975a) {
                        return;
                    }
                } else {
                    if (i8 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    AbstractC4759u.m7881Y(obj);
                }
                throw new C0907f();
            }
        }
        c7647l = new C7647L(abstractC3097c);
        Object obj2 = c7647l.f31465p;
        EnumC2975a enumC2975a2 = EnumC2975a.f10724m;
        i8 = c7647l.f31466q;
        if (i8 != 0) {
        }
        throw new C0907f();
    }

    /* renamed from: h */
    public static final void m13227h(InterfaceC2723j interfaceC2723j, CancellationException cancellationException) {
        InterfaceC7692l0 interfaceC7692l0 = (InterfaceC7692l0) interfaceC2723j.mo3363z(C7625A.f31439n);
        if (interfaceC7692l0 != null) {
            interfaceC7692l0.mo13203c(cancellationException);
        }
    }

    /* renamed from: i */
    public static final void m13228i(InterfaceC7631D interfaceC7631D, CancellationException cancellationException) {
        InterfaceC7692l0 interfaceC7692l0 = (InterfaceC7692l0) interfaceC7631D.mo3532l().mo3363z(C7625A.f31439n);
        if (interfaceC7692l0 != null) {
            interfaceC7692l0.mo13203c(cancellationException);
        } else {
            throw new IllegalStateException(("Scope cannot be cancelled because it does not have a job: " + interfaceC7631D).toString());
        }
    }

    /* renamed from: j */
    public static final Object m13229j(InterfaceC7692l0 interfaceC7692l0, AbstractC3103i abstractC3103i) {
        interfaceC7692l0.mo13203c(null);
        Object mo13201F = interfaceC7692l0.mo13201F(abstractC3103i);
        return mo13201F == EnumC2975a.f10724m ? mo13201F : C0900B.f3255a;
    }

    /* renamed from: k */
    public static final Object m13230k(InterfaceC5044e interfaceC5044e, InterfaceC2717d interfaceC2717d) {
        C10222t c10222t = new C10222t(interfaceC2717d, interfaceC2717d.mo620h());
        Object m16143v0 = AbstractC10108l.m16143v0(c10222t, c10222t, interfaceC5044e);
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        return m16143v0;
    }

    /* renamed from: l */
    public static final Object m13231l(long j8, InterfaceC2717d interfaceC2717d) {
        C0900B c0900b = C0900B.f3255a;
        if (j8 > 0) {
            C7691l c7691l = new C7691l(1, AbstractC4759u.m7870L(interfaceC2717d));
            c7691l.m13310u();
            if (j8 < Long.MAX_VALUE) {
                m13236q(c7691l.f31525q).mo13256J(j8, c7691l);
            }
            Object m13309t = c7691l.m13309t();
            if (m13309t == EnumC2975a.f10724m) {
                return m13309t;
            }
        }
        return c0900b;
    }

    /* renamed from: m */
    public static final void m13232m(InterfaceC2723j interfaceC2723j) {
        InterfaceC7692l0 interfaceC7692l0 = (InterfaceC7692l0) interfaceC2723j.mo3363z(C7625A.f31439n);
        if (interfaceC7692l0 != null && !interfaceC7692l0.mo13202b()) {
            throw interfaceC7692l0.mo13200B();
        }
    }

    /* renamed from: n */
    public static final void m13233n(InterfaceC7631D interfaceC7631D) {
        m13232m(interfaceC7631D.mo3532l());
    }

    /* renamed from: o */
    public static final InterfaceC2723j m13234o(InterfaceC2723j interfaceC2723j, InterfaceC2723j interfaceC2723j2, boolean z8) {
        Boolean bool = Boolean.FALSE;
        C7713w c7713w = C7713w.f31557n;
        boolean booleanValue = ((Boolean) interfaceC2723j.mo3361m(bool, c7713w)).booleanValue();
        boolean booleanValue2 = ((Boolean) interfaceC2723j2.mo3361m(bool, c7713w)).booleanValue();
        if (!booleanValue && !booleanValue2) {
            return interfaceC2723j.mo3362t(interfaceC2723j2);
        }
        C5457x c5457x = new C5457x();
        c5457x.f22113m = interfaceC2723j2;
        C2724k c2724k = C2724k.f9706m;
        InterfaceC2723j interfaceC2723j3 = (InterfaceC2723j) interfaceC2723j.mo3361m(c2724k, new C7711v(c5457x, z8));
        if (booleanValue2) {
            c5457x.f22113m = ((InterfaceC2723j) c5457x.f22113m).mo3361m(c2724k, C7711v.f31554o);
        }
        return interfaceC2723j3.mo3362t((InterfaceC2723j) c5457x.f22113m);
    }

    /* renamed from: p */
    public static final AbstractC7719z m13235p(Executor executor) {
        if (executor instanceof AbstractExecutorC7653O) {
        }
        return new C7674c0(executor);
    }

    /* renamed from: q */
    public static final InterfaceC7645K m13236q(InterfaceC2723j interfaceC2723j) {
        InterfaceC2721h mo3363z = interfaceC2723j.mo3363z(C2718e.f9704m);
        InterfaceC7645K interfaceC7645K = mo3363z instanceof InterfaceC7645K ? (InterfaceC7645K) mo3363z : null;
        return interfaceC7645K == null ? AbstractC7639H.f31460a : interfaceC7645K;
    }

    /* renamed from: r */
    public static final String m13237r(Object obj) {
        return Integer.toHexString(System.identityHashCode(obj));
    }

    /* renamed from: s */
    public static final InterfaceC7692l0 m13238s(InterfaceC2723j interfaceC2723j) {
        InterfaceC7692l0 interfaceC7692l0 = (InterfaceC7692l0) interfaceC2723j.mo3363z(C7625A.f31439n);
        if (interfaceC7692l0 != null) {
            return interfaceC7692l0;
        }
        throw new IllegalStateException(("Current context doesn't contain Job in it: " + interfaceC2723j).toString());
    }

    /* renamed from: t */
    public static final C7691l m13239t(InterfaceC2717d interfaceC2717d) {
        C7691l c7691l;
        C7691l c7691l2;
        if (!(interfaceC2717d instanceof C10210h)) {
            return new C7691l(1, interfaceC2717d);
        }
        C10210h c10210h = (C10210h) interfaceC2717d;
        loop0: while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = C10210h.f43583t;
            Object obj = atomicReferenceFieldUpdater.get(c10210h);
            C10225w c10225w = AbstractC10203a.f43574d;
            c7691l = null;
            if (obj == null) {
                atomicReferenceFieldUpdater.set(c10210h, c10225w);
                c7691l2 = null;
                break;
            }
            if (obj instanceof C7691l) {
                while (!atomicReferenceFieldUpdater.compareAndSet(c10210h, obj, c10225w)) {
                    if (atomicReferenceFieldUpdater.get(c10210h) != obj) {
                        break;
                    }
                }
                c7691l2 = (C7691l) obj;
                break loop0;
            }
            if (obj != c10225w && !(obj instanceof Throwable)) {
                throw new IllegalStateException(("Inconsistent state " + obj).toString());
            }
        }
        if (c7691l2 != null) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = C7691l.f31522s;
            Object obj2 = atomicReferenceFieldUpdater2.get(c7691l2);
            if (!(obj2 instanceof C7705s) || ((C7705s) obj2).f31540d == null) {
                C7691l.f31521r.set(c7691l2, 536870911);
                atomicReferenceFieldUpdater2.set(c7691l2, C7671b.f31498m);
                c7691l = c7691l2;
            } else {
                c7691l2.m13306p();
            }
            if (c7691l != null) {
                return c7691l;
            }
        }
        return new C7691l(2, interfaceC2717d);
    }

    /* renamed from: u */
    public static InterfaceC7660S m13240u(InterfaceC7692l0 interfaceC7692l0, boolean z8, AbstractC7700p0 abstractC7700p0, int i8) {
        if ((i8 & 1) != 0) {
            z8 = false;
        }
        boolean z9 = (i8 & 2) != 0;
        return interfaceC7692l0 instanceof C7716x0 ? ((C7716x0) interfaceC7692l0).m13341Z(z8, z9, abstractC7700p0) : interfaceC7692l0.mo13206u(z8, z9, new C7200F0(abstractC7700p0));
    }

    /* renamed from: v */
    public static final boolean m13241v(InterfaceC2723j interfaceC2723j) {
        InterfaceC7692l0 interfaceC7692l0 = (InterfaceC7692l0) interfaceC2723j.mo3363z(C7625A.f31439n);
        if (interfaceC7692l0 != null) {
            return interfaceC7692l0.mo13202b();
        }
        return true;
    }

    /* renamed from: w */
    public static final boolean m13242w(InterfaceC7631D interfaceC7631D) {
        InterfaceC7692l0 interfaceC7692l0 = (InterfaceC7692l0) interfaceC7631D.mo3532l().mo3363z(C7625A.f31439n);
        if (interfaceC7692l0 != null) {
            return interfaceC7692l0.mo13202b();
        }
        return true;
    }

    /* renamed from: x */
    public static C7636F0 m13243x(InterfaceC7631D interfaceC7631D, AbstractC2714a abstractC2714a, EnumC7633E enumC7633E, InterfaceC5044e interfaceC5044e, int i8) {
        InterfaceC2723j interfaceC2723j = abstractC2714a;
        if ((i8 & 1) != 0) {
            interfaceC2723j = C2724k.f9706m;
        }
        if ((i8 & 2) != 0) {
            enumC7633E = EnumC7633E.f31443m;
        }
        InterfaceC2723j m13244y = m13244y(interfaceC7631D, interfaceC2723j);
        C7636F0 c7720z0 = enumC7633E == EnumC7633E.f31444n ? new C7720z0(m13244y, interfaceC5044e) : new C7636F0(m13244y, true);
        c7720z0.m13284p0(enumC7633E, c7720z0, interfaceC5044e);
        return c7720z0;
    }

    /* renamed from: y */
    public static final InterfaceC2723j m13244y(InterfaceC7631D interfaceC7631D, InterfaceC2723j interfaceC2723j) {
        InterfaceC2723j m13234o = m13234o(interfaceC7631D.mo3532l(), interfaceC2723j, true);
        C10363e c10363e = AbstractC7655P.f31475a;
        return (m13234o == c10363e || m13234o.mo3363z(C2718e.f9704m) != null) ? m13234o : m13234o.mo3362t(c10363e);
    }

    /* renamed from: z */
    public static final Object m13245z(Object obj) {
        return obj instanceof C7707t ? AbstractC4759u.m7903z(((C7707t) obj).f31547a) : obj;
    }
}
