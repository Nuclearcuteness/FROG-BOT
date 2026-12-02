package p174U3;

import android.content.Context;
import android.os.PowerManager;
import androidx.work.impl.WorkDatabase;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Set;
import java.util.concurrent.Callable;
import p003A2.RunnableC0045N;
import p028D1.RunnableC0541m;
import p129P.AbstractC3489c;
import p166T3.C4491G;
import p166T3.C4500a;
import p166T3.C4521v;
import p238b4.C6346a;
import p247c4.C6491A;
import p247c4.C6503l;
import p247c4.C6507p;
import p247c4.C6510s;
import p263e4.ExecutorC6943a;
import p287h1.C7537k;
import p293h7.AbstractC7635F;
import p293h7.AbstractC7719z;
import p293h7.C7698o0;

/* renamed from: U3.e */
/* loaded from: classes.dex */
public final class C4743e {

    /* renamed from: l */
    public static final String f18769l = C4521v.m7576g("Processor");

    /* renamed from: b */
    public final Context f18771b;

    /* renamed from: c */
    public final C4500a f18772c;

    /* renamed from: d */
    public final C6507p f18773d;

    /* renamed from: e */
    public final WorkDatabase f18774e;

    /* renamed from: g */
    public final HashMap f18776g = new HashMap();

    /* renamed from: f */
    public final HashMap f18775f = new HashMap();

    /* renamed from: i */
    public final HashSet f18778i = new HashSet();

    /* renamed from: j */
    public final ArrayList f18779j = new ArrayList();

    /* renamed from: a */
    public PowerManager.WakeLock f18770a = null;

    /* renamed from: k */
    public final Object f18780k = new Object();

    /* renamed from: h */
    public final HashMap f18777h = new HashMap();

    public C4743e(Context context, C4500a c4500a, C6507p c6507p, WorkDatabase workDatabase) {
        this.f18771b = context;
        this.f18772c = c4500a;
        this.f18773d = c6507p;
        this.f18774e = workDatabase;
    }

    /* renamed from: e */
    public static boolean m7832e(String str, C4737J c4737j, int i8) {
        String str2 = f18769l;
        if (c4737j == null) {
            C4521v.m7575e().m7577a(str2, "WorkerWrapper could not be found for " + str);
            return false;
        }
        c4737j.f18752m.mo13331G(new C4760v(i8));
        C4521v.m7575e().m7577a(str2, "WorkerWrapper interrupted for " + str);
        return true;
    }

    /* renamed from: a */
    public final void m7833a(InterfaceC4740b interfaceC4740b) {
        synchronized (this.f18780k) {
            this.f18779j.add(interfaceC4740b);
        }
    }

    /* renamed from: b */
    public final C4737J m7834b(String str) {
        C4737J c4737j = (C4737J) this.f18775f.remove(str);
        boolean z8 = c4737j != null;
        if (!z8) {
            c4737j = (C4737J) this.f18776g.remove(str);
        }
        this.f18777h.remove(str);
        if (z8) {
            synchronized (this.f18780k) {
                try {
                    if (this.f18775f.isEmpty()) {
                        try {
                            this.f18771b.startService(C6346a.m10945d(this.f18771b));
                        } catch (Throwable th) {
                            C4521v.m7575e().m7580d(f18769l, "Unable to stop foreground service", th);
                        }
                        PowerManager.WakeLock wakeLock = this.f18770a;
                        if (wakeLock != null) {
                            wakeLock.release();
                            this.f18770a = null;
                        }
                    }
                } finally {
                }
            }
        }
        return c4737j;
    }

    /* renamed from: c */
    public final C6510s m7835c(String str) {
        synchronized (this.f18780k) {
            try {
                C4737J m7836d = m7836d(str);
                if (m7836d == null) {
                    return null;
                }
                return m7836d.f18740a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* renamed from: d */
    public final C4737J m7836d(String str) {
        C4737J c4737j = (C4737J) this.f18775f.get(str);
        return c4737j == null ? (C4737J) this.f18776g.get(str) : c4737j;
    }

    /* renamed from: f */
    public final boolean m7837f(String str) {
        boolean z8;
        synchronized (this.f18780k) {
            z8 = m7836d(str) != null;
        }
        return z8;
    }

    /* renamed from: g */
    public final void m7838g(InterfaceC4740b interfaceC4740b) {
        synchronized (this.f18780k) {
            this.f18779j.remove(interfaceC4740b);
        }
    }

    /* renamed from: h */
    public final boolean m7839h(C4749k c4749k, C4491G c4491g) {
        Throwable th;
        C6503l c6503l = c4749k.f18792a;
        final String str = c6503l.f26241a;
        final ArrayList arrayList = new ArrayList();
        C6510s c6510s = (C6510s) this.f18774e.m10825o(new Callable() { // from class: U3.d
            @Override // java.util.concurrent.Callable
            public final Object call() {
                WorkDatabase workDatabase = C4743e.this.f18774e;
                C6491A mo10832w = workDatabase.mo10832w();
                String str2 = str;
                arrayList.addAll(mo10832w.m11271C(str2));
                return workDatabase.mo10831v().m11448j(str2);
            }
        });
        if (c6510s == null) {
            C4521v.m7575e().m7582h(f18769l, "Didn't find WorkSpec for id " + c6503l);
            ((ExecutorC6943a) this.f18773d.f26252d).execute(new RunnableC0045N(this, 14, c6503l));
            return false;
        }
        synchronized (this.f18780k) {
            try {
                try {
                    try {
                        if (m7837f(str)) {
                            Set set = (Set) this.f18777h.get(str);
                            if (((C4749k) set.iterator().next()).f18792a.f26242b == c6503l.f26242b) {
                                set.add(c4749k);
                                C4521v.m7575e().m7577a(f18769l, "Work " + c6503l + " is already enqueued for processing");
                            } else {
                                ((ExecutorC6943a) this.f18773d.f26252d).execute(new RunnableC0045N(this, 14, c6503l));
                            }
                            return false;
                        }
                        if (c6510s.f26293t != c6503l.f26242b) {
                            ((ExecutorC6943a) this.f18773d.f26252d).execute(new RunnableC0045N(this, 14, c6503l));
                            return false;
                        }
                        C4737J c4737j = new C4737J(new C4764z(this.f18771b, this.f18772c, this.f18773d, this, this.f18774e, c6510s, arrayList));
                        AbstractC7719z abstractC7719z = (AbstractC7719z) c4737j.f18743d.f26250b;
                        C7698o0 m13222c = AbstractC7635F.m13222c();
                        abstractC7719z.getClass();
                        C7537k m6456e0 = AbstractC3489c.m6456e0(AbstractC4759u.m7874R(abstractC7719z, m13222c), new C4734G(c4737j, null));
                        m6456e0.f31026n.mo11832c(new RunnableC0541m(this, m6456e0, c4737j, 1), (ExecutorC6943a) this.f18773d.f26252d);
                        this.f18776g.put(str, c4737j);
                        HashSet hashSet = new HashSet();
                        hashSet.add(c4749k);
                        this.f18777h.put(str, hashSet);
                        C4521v.m7575e().m7577a(f18769l, C4743e.class.getSimpleName() + ": processing " + c6503l);
                        return true;
                    } catch (Throwable th2) {
                        th = th2;
                        throw th;
                    }
                } catch (Throwable th3) {
                    th = th3;
                    th = th;
                    throw th;
                }
            } catch (Throwable th4) {
                th = th4;
                th = th;
                throw th;
            }
        }
    }

    /* renamed from: i */
    public final boolean m7840i(C4749k c4749k, int i8) {
        String str = c4749k.f18792a.f26241a;
        synchronized (this.f18780k) {
            try {
                if (this.f18775f.get(str) == null) {
                    Set set = (Set) this.f18777h.get(str);
                    if (set != null && set.contains(c4749k)) {
                        return m7832e(str, m7834b(str), i8);
                    }
                    return false;
                }
                C4521v.m7575e().m7577a(f18769l, "Ignored stopWork. WorkerWrapper " + str + " is in foreground");
                return false;
            } finally {
            }
        }
    }
}
