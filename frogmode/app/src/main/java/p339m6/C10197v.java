package p339m6;

import com.google.android.gms.internal.cast.AbstractC6581D;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import java.util.concurrent.RejectedExecutionException;
import java.util.logging.Level;
import p129P.AbstractC3487a;
import p212Y5.CallableC5778b;
import p270f2.RunnableC7125f0;
import p301i6.AbstractC8303B0;
import p301i6.AbstractC8313L;
import p301i6.AbstractC8318Q;
import p301i6.C8316O;
import p304j$.util.Objects;

/* renamed from: m6.v */
/* loaded from: classes3.dex */
public final class C10197v extends AbstractC10194s {

    /* renamed from: z */
    public static final C10166F f43561z = new C10166F(C10197v.class);

    /* renamed from: x */
    public AbstractC8318Q f43562x;

    /* renamed from: y */
    public C10196u f43563y;

    public C10197v(AbstractC8318Q abstractC8318Q, CallableC5778b callableC5778b) {
        int size = abstractC8318Q.size();
        Object obj = null;
        this.f43555t = null;
        this.f43556u = size;
        this.f43562x = abstractC8318Q;
        this.f43563y = new C10196u(this, callableC5778b);
        Objects.requireNonNull(this.f43562x);
        if (this.f43562x.isEmpty()) {
            C10196u c10196u = this.f43563y;
            if (c10196u != null) {
                try {
                    c10196u.f43557o.getClass();
                    c10196u.run();
                    return;
                } catch (RejectedExecutionException e3) {
                    c10196u.f43558p.m16291o(e3);
                    return;
                }
            }
            return;
        }
        EnumC10198w enumC10198w = EnumC10198w.f43564m;
        RunnableC7125f0 runnableC7125f0 = new RunnableC7125f0(this, 15, obj);
        C8316O listIterator = this.f43562x.listIterator(0);
        while (listIterator.hasNext()) {
            InterfaceFutureC10167G interfaceFutureC10167G = (InterfaceFutureC10167G) listIterator.next();
            if (interfaceFutureC10167G.isDone()) {
                m16294r(null);
            } else {
                interfaceFutureC10167G.mo11832c(runnableC7125f0, enumC10198w);
            }
        }
    }

    @Override // p339m6.AbstractC10190o
    /* renamed from: d */
    public final void mo16275d() {
        AbstractC8318Q abstractC8318Q = this.f43562x;
        this.f43562x = null;
        this.f43563y = null;
        if ((this.f43547m instanceof C10176a) && (abstractC8318Q != null)) {
            boolean m16293q = m16293q();
            C8316O listIterator = abstractC8318Q.listIterator(0);
            while (listIterator.hasNext()) {
                ((Future) listIterator.next()).cancel(m16293q);
            }
        }
    }

    @Override // p339m6.AbstractC10190o
    /* renamed from: k */
    public final void mo16288k() {
        C10196u c10196u = this.f43563y;
        if (c10196u != null) {
            c10196u.m16265c();
        }
    }

    @Override // p339m6.AbstractC10190o
    /* renamed from: l */
    public final String mo16273l() {
        AbstractC8318Q abstractC8318Q = this.f43562x;
        if (abstractC8318Q == null) {
            return super.mo16273l();
        }
        return "futures=" + abstractC8318Q;
    }

    /* renamed from: r */
    public final void m16294r(AbstractC8313L abstractC8313L) {
        int mo11676K = AbstractC10194s.f43553v.mo11676K(this);
        AbstractC3487a.m6358y("Less than 0 remaining futures", mo11676K >= 0);
        if (mo11676K == 0) {
            if (abstractC8313L != null) {
                AbstractC8303B0 it = abstractC8313L.iterator();
                while (it.hasNext()) {
                    Future future = (Future) it.next();
                    if (!future.isCancelled()) {
                        try {
                            AbstractC6581D.m11794s(future);
                        } catch (ExecutionException e3) {
                            m16295s(e3.getCause());
                        } catch (Throwable th) {
                            m16295s(th);
                        }
                    }
                }
            }
            this.f43555t = null;
            C10196u c10196u = this.f43563y;
            if (c10196u != null) {
                try {
                    c10196u.f43557o.getClass();
                    c10196u.run();
                } catch (RejectedExecutionException e8) {
                    c10196u.f43558p.m16291o(e8);
                }
            }
            this.f43562x = null;
        }
    }

    /* renamed from: s */
    public final void m16295s(Throwable th) {
        th.getClass();
        boolean z8 = th instanceof Error;
        if (z8) {
            f43561z.m16270a().log(Level.SEVERE, z8 ? "Input Future failed with Error" : "Got more than one input Future failure. Logging failures after the first", th);
        }
    }
}
