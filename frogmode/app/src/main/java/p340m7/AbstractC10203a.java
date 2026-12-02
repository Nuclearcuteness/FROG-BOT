package p340m7;

import java.util.ArrayList;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import p008B.AbstractC0203L;
import p041E6.C0914m;
import p093K6.InterfaceC2717d;
import p093K6.InterfaceC2723j;
import p111M6.AbstractC3097c;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p195W6.AbstractC5444k;
import p266e7.AbstractC7056w;
import p293h7.AbstractC7635F;
import p293h7.AbstractC7644J0;
import p293h7.AbstractC7670a0;
import p293h7.AbstractC7719z;
import p293h7.C7625A;
import p293h7.C7656P0;
import p293h7.C7707t;
import p293h7.InterfaceC7692l0;
import p349o.AbstractC10303E;

/* renamed from: m7.a */
/* loaded from: classes.dex */
public abstract class AbstractC10203a {

    /* renamed from: a */
    public static final C10225w f43571a = new C10225w("NO_DECISION");

    /* renamed from: b */
    public static final C10225w f43572b = new C10225w("CLOSED");

    /* renamed from: c */
    public static final C10225w f43573c = new C10225w("UNDEFINED");

    /* renamed from: d */
    public static final C10225w f43574d = new C10225w("REUSABLE_CLAIMED");

    /* renamed from: e */
    public static final C10225w f43575e = new C10225w("NO_THREAD_ELEMENTS");

    /* renamed from: a */
    public static final void m16300a(int i8) {
        if (i8 < 1) {
            throw new IllegalArgumentException(AbstractC10303E.m16467u(i8, "Expected positive parallelism level, but got ").toString());
        }
    }

    /* renamed from: b */
    public static final Object m16301b(AbstractC10223u abstractC10223u, long j8, InterfaceC5044e interfaceC5044e) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        while (true) {
            if (abstractC10223u.f43611o >= j8 && !abstractC10223u.mo16315d()) {
                return abstractC10223u;
            }
            Object obj = AbstractC10206d.f43578m.get(abstractC10223u);
            C10225w c10225w = f43572b;
            if (obj == c10225w) {
                return c10225w;
            }
            AbstractC10223u abstractC10223u2 = (AbstractC10223u) ((AbstractC10206d) obj);
            if (abstractC10223u2 == null) {
                abstractC10223u2 = (AbstractC10223u) interfaceC5044e.mo3i(Long.valueOf(abstractC10223u.f43611o + 1), abstractC10223u);
                do {
                    atomicReferenceFieldUpdater = AbstractC10206d.f43578m;
                    if (atomicReferenceFieldUpdater.compareAndSet(abstractC10223u, null, abstractC10223u2)) {
                        if (abstractC10223u.mo16315d()) {
                            abstractC10223u.m16316e();
                        }
                    }
                } while (atomicReferenceFieldUpdater.get(abstractC10223u) == null);
            }
            abstractC10223u = abstractC10223u2;
        }
    }

    /* renamed from: c */
    public static final AbstractC10223u m16302c(Object obj) {
        if (obj != f43572b) {
            return (AbstractC10223u) obj;
        }
        throw new IllegalStateException("Does not contain segment");
    }

    /* renamed from: d */
    public static final boolean m16303d(Object obj) {
        return obj == f43572b;
    }

    /* renamed from: e */
    public static final Object m16304e(Object obj, Object obj2) {
        if (obj == null) {
            return obj2;
        }
        if (obj instanceof ArrayList) {
            ((ArrayList) obj).add(obj2);
            return obj;
        }
        ArrayList arrayList = new ArrayList(4);
        arrayList.add(obj);
        arrayList.add(obj2);
        return arrayList;
    }

    /* renamed from: f */
    public static final void m16305f(InterfaceC2723j interfaceC2723j, Object obj) {
        if (obj == f43575e) {
            return;
        }
        if (obj instanceof C10202A) {
            ((C10202A) obj).m16299a(interfaceC2723j);
            return;
        }
        Object mo3361m = interfaceC2723j.mo3361m(null, C10227y.f43617p);
        AbstractC5444k.m9026f(mo3361m, "null cannot be cast to non-null type kotlinx.coroutines.ThreadContextElement<kotlin.Any?>");
        AbstractC0203L.m524y(mo3361m);
        throw null;
    }

    /* renamed from: g */
    public static final void m16306g(InterfaceC2717d interfaceC2717d, Object obj) {
        if (!(interfaceC2717d instanceof C10210h)) {
            interfaceC2717d.mo623k(obj);
            return;
        }
        C10210h c10210h = (C10210h) interfaceC2717d;
        Throwable m1988a = C0914m.m1988a(obj);
        Object c7707t = m1988a == null ? obj : new C7707t(m1988a, false);
        AbstractC3097c abstractC3097c = c10210h.f43585q;
        InterfaceC2723j mo620h = abstractC3097c.mo620h();
        AbstractC7719z abstractC7719z = c10210h.f43584p;
        if (abstractC7719z.mo7558S(mo620h)) {
            c10210h.f43586r = c7707t;
            c10210h.f31470o = 1;
            abstractC7719z.mo3539Q(abstractC3097c.mo620h(), c10210h);
            return;
        }
        AbstractC7670a0 m13255a = AbstractC7644J0.m13255a();
        if (m13255a.f31495o >= 4294967296L) {
            c10210h.f43586r = c7707t;
            c10210h.f31470o = 1;
            m13255a.m13286V(c10210h);
            return;
        }
        m13255a.m13287X(true);
        try {
            InterfaceC7692l0 interfaceC7692l0 = (InterfaceC7692l0) abstractC3097c.mo620h().mo3363z(C7625A.f31439n);
            if (interfaceC7692l0 == null || interfaceC7692l0.mo13202b()) {
                Object obj2 = c10210h.f43587s;
                InterfaceC2723j mo620h2 = abstractC3097c.mo620h();
                Object m16311l = m16311l(mo620h2, obj2);
                C7656P0 m13215G = m16311l != f43575e ? AbstractC7635F.m13215G(abstractC3097c, mo620h2, m16311l) : null;
                try {
                    abstractC3097c.mo623k(obj);
                } finally {
                    if (m13215G == null || m13215G.m13269q0()) {
                        m16305f(mo620h2, m16311l);
                    }
                }
            } else {
                CancellationException mo13200B = interfaceC7692l0.mo13200B();
                c10210h.mo13263b(c7707t, mo13200B);
                c10210h.mo623k(AbstractC4759u.m7903z(mo13200B));
            }
            while (m13255a.m13288Z()) {
            }
        } finally {
            try {
            } finally {
            }
        }
    }

    /* renamed from: i */
    public static final long m16308i(String str, long j8, long j9, long j10) {
        String str2;
        int i8 = AbstractC10226x.f43615a;
        try {
            str2 = System.getProperty(str);
        } catch (SecurityException unused) {
            str2 = null;
        }
        if (str2 == null) {
            return j8;
        }
        Long m12395M0 = AbstractC7056w.m12395M0(str2);
        if (m12395M0 == null) {
            throw new IllegalStateException(("System property '" + str + "' has unrecognized value '" + str2 + '\'').toString());
        }
        long longValue = m12395M0.longValue();
        if (j9 <= longValue && longValue <= j10) {
            return longValue;
        }
        throw new IllegalStateException(("System property '" + str + "' should be in range " + j9 + ".." + j10 + ", but is '" + longValue + '\'').toString());
    }

    /* renamed from: j */
    public static int m16309j(int i8, int i9, String str) {
        return (int) m16308i(str, i8, 1, (i9 & 8) != 0 ? Integer.MAX_VALUE : 2097150);
    }

    /* renamed from: k */
    public static final Object m16310k(InterfaceC2723j interfaceC2723j) {
        Object mo3361m = interfaceC2723j.mo3361m(0, C10227y.f43616o);
        AbstractC5444k.m9025e(mo3361m);
        return mo3361m;
    }

    /* renamed from: l */
    public static final Object m16311l(InterfaceC2723j interfaceC2723j, Object obj) {
        if (obj == null) {
            obj = m16310k(interfaceC2723j);
        }
        if (obj == 0) {
            return f43575e;
        }
        if (obj instanceof Integer) {
            return interfaceC2723j.mo3361m(new C10202A(((Number) obj).intValue(), interfaceC2723j), C10227y.f43618q);
        }
        AbstractC0203L.m524y(obj);
        throw null;
    }
}
