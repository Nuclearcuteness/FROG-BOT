package p174U3;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.os.Build;
import android.os.Trace;
import androidx.work.impl.WorkDatabase;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;
import p001A0.C0020b;
import p004A3.C0137k;
import p013B4.C0339a;
import p017C.C0417q;
import p047F3.C1065d;
import p047F3.C1079r;
import p047F3.ExecutorC1083v;
import p129P.AbstractC3488b;
import p137Q0.C3636q;
import p166T3.AbstractC4495K;
import p166T3.C4486B;
import p166T3.C4490F;
import p166T3.C4491G;
import p166T3.C4500a;
import p166T3.C4521v;
import p195W6.AbstractC5444k;
import p210Y3.C5755l;
import p213Y6.AbstractC5779a;
import p247c4.C6503l;
import p247c4.C6507p;
import p247c4.C6516y;
import p247c4.CallableC6515x;
import p256d4.AbstractC6844k;
import p256d4.C6835b;
import p256d4.C6840g;
import p256d4.RunnableC6837d;
import p293h7.AbstractC7635F;
import p293h7.AbstractC7719z;
import p322k7.AbstractC9502Z;
import p322k7.C9525l;
import p322k7.C9534q;
import p322k7.C9536s;
import p340m7.C10207e;

/* renamed from: U3.s */
/* loaded from: classes.dex */
public final class C4757s extends AbstractC4495K {

    /* renamed from: k */
    public static C4757s f18815k;

    /* renamed from: l */
    public static C4757s f18816l;

    /* renamed from: m */
    public static final Object f18817m;

    /* renamed from: a */
    public final Context f18818a;

    /* renamed from: b */
    public final C4500a f18819b;

    /* renamed from: c */
    public final WorkDatabase f18820c;

    /* renamed from: d */
    public final C6507p f18821d;

    /* renamed from: e */
    public final List f18822e;

    /* renamed from: f */
    public final C4743e f18823f;

    /* renamed from: g */
    public final C6840g f18824g;

    /* renamed from: h */
    public boolean f18825h = false;

    /* renamed from: i */
    public BroadcastReceiver.PendingResult f18826i;

    /* renamed from: j */
    public final C3636q f18827j;

    static {
        C4521v.m7576g("WorkManagerImpl");
        f18815k = null;
        f18816l = null;
        f18817m = new Object();
    }

    public C4757s(Context context, final C4500a c4500a, C6507p c6507p, final WorkDatabase workDatabase, final List list, C4743e c4743e, C3636q c3636q) {
        boolean isDeviceProtectedStorage;
        int i8 = 1;
        Context applicationContext = context.getApplicationContext();
        if (Build.VERSION.SDK_INT >= 24) {
            isDeviceProtectedStorage = applicationContext.isDeviceProtectedStorage();
            if (isDeviceProtectedStorage) {
                throw new IllegalStateException("Cannot initialize WorkManager in direct boot mode");
            }
        }
        C4521v c4521v = new C4521v(c4500a.f17425h);
        synchronized (C4521v.f17476b) {
            try {
                if (C4521v.f17477c == null) {
                    C4521v.f17477c = c4521v;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        this.f18818a = applicationContext;
        this.f18821d = c6507p;
        this.f18820c = workDatabase;
        this.f18823f = c4743e;
        this.f18827j = c3636q;
        this.f18819b = c4500a;
        this.f18822e = list;
        AbstractC7719z abstractC7719z = (AbstractC7719z) c6507p.f26250b;
        AbstractC5444k.m9027g(abstractC7719z, "taskExecutor.taskCoroutineDispatcher");
        C10207e m13221b = AbstractC7635F.m13221b(abstractC7719z);
        this.f18824g = new C6840g(workDatabase, 1);
        final ExecutorC1083v executorC1083v = (ExecutorC1083v) c6507p.f26249a;
        String str = AbstractC4748j.f18791a;
        c4743e.m7833a(new InterfaceC4740b() { // from class: U3.h
            @Override // p174U3.InterfaceC4740b
            /* renamed from: c */
            public final void mo7831c(final C6503l c6503l, boolean z8) {
                final C4500a c4500a2 = c4500a;
                final WorkDatabase workDatabase2 = workDatabase;
                final List list2 = list;
                executorC1083v.execute(new Runnable() { // from class: U3.i
                    @Override // java.lang.Runnable
                    public final void run() {
                        List list3 = list2;
                        Iterator it = list3.iterator();
                        while (it.hasNext()) {
                            ((InterfaceC4745g) it.next()).mo7841b(c6503l.f26241a);
                        }
                        AbstractC4748j.m7845b(c4500a2, workDatabase2, list3);
                    }
                });
            }
        });
        c6507p.m11375g(new RunnableC6837d(applicationContext, this));
        String str2 = AbstractC4753o.f18801a;
        if (AbstractC6844k.m12165a(applicationContext, c4500a)) {
            C6516y mo10831v = workDatabase.mo10831v();
            mo10831v.getClass();
            CallableC6515x callableC6515x = new CallableC6515x(mo10831v, C1079r.m2161c(0, "SELECT COUNT(*) > 0 FROM workspec WHERE state NOT IN (2, 3, 5) LIMIT 1"));
            AbstractC7635F.m13243x(m13221b, null, null, new C9525l(new C9536s(AbstractC9502Z.m15754h(AbstractC9502Z.m15751e(new C9534q(new C5755l(new C1065d(false, mo10831v.f26307a, new String[]{"workspec"}, callableC6515x, null)), i8, new C4751m(4, null)), -1)), new C4752n(applicationContext, null), 2), null), 3);
        }
    }

    /* renamed from: f */
    public static C4757s m7850f() {
        synchronized (f18817m) {
            try {
                C4757s c4757s = f18815k;
                if (c4757s != null) {
                    return c4757s;
                }
                return f18816l;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* renamed from: g */
    public static C4757s m7851g(Context context) {
        C4757s m7850f;
        synchronized (f18817m) {
            try {
                m7850f = m7850f();
                if (m7850f == null) {
                    context.getApplicationContext();
                    throw new IllegalStateException("WorkManager is not initialized properly.  You have explicitly disabled WorkManagerInitializer in your manifest, have not manually called WorkManager#initialize at this point, and your Application does not implement Configuration.Provider.");
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return m7850f;
    }

    /* renamed from: b */
    public final C4486B m7852b(String str) {
        C4491G c4491g = this.f18819b.f17430m;
        String concat = "CancelWorkByTag_".concat(str);
        ExecutorC1083v executorC1083v = (ExecutorC1083v) this.f18821d.f26249a;
        AbstractC5444k.m9027g(executorC1083v, "workManagerImpl.workTask…ecutor.serialTaskExecutor");
        return AbstractC3488b.m6376Q(c4491g, concat, executorC1083v, new C6835b(this, str));
    }

    /* renamed from: c */
    public final C4486B m7853c(String str) {
        AbstractC5444k.m9028h(str, "name");
        C4491G c4491g = this.f18819b.f17430m;
        String concat = "CancelWorkByName_".concat(str);
        ExecutorC1083v executorC1083v = (ExecutorC1083v) this.f18821d.f26249a;
        AbstractC5444k.m9027g(executorC1083v, "workManagerImpl.workTask…ecutor.serialTaskExecutor");
        return AbstractC3488b.m6376Q(c4491g, concat, executorC1083v, new C6835b(str, this));
    }

    /* renamed from: d */
    public final C4486B m7854d(UUID uuid) {
        AbstractC5444k.m9028h(uuid, "id");
        C4491G c4491g = this.f18819b.f17430m;
        ExecutorC1083v executorC1083v = (ExecutorC1083v) this.f18821d.f26249a;
        AbstractC5444k.m9027g(executorC1083v, "workManagerImpl.workTask…ecutor.serialTaskExecutor");
        return AbstractC3488b.m6376Q(c4491g, "CancelWorkById", executorC1083v, new C0137k(this, 12, uuid));
    }

    /* renamed from: e */
    public final C4486B m7855e(String str, int i8, C4490F c4490f) {
        if (i8 != 3) {
            return new C4754p(this, str, i8 != 2 ? 1 : 2, Collections.singletonList(c4490f)).m7847t0();
        }
        AbstractC5444k.m9028h(c4490f, "workRequest");
        C4491G c4491g = this.f18819b.f17430m;
        String concat = "enqueueUniquePeriodic_".concat(str);
        ExecutorC1083v executorC1083v = (ExecutorC1083v) this.f18821d.f26249a;
        AbstractC5444k.m9027g(executorC1083v, "workTaskExecutor.serialTaskExecutor");
        return AbstractC3488b.m6376Q(c4491g, concat, executorC1083v, new C0417q(this, str, c4490f, 6));
    }

    /* renamed from: h */
    public final void m7856h() {
        synchronized (f18817m) {
            try {
                this.f18825h = true;
                BroadcastReceiver.PendingResult pendingResult = this.f18826i;
                if (pendingResult != null) {
                    pendingResult.finish();
                    this.f18826i = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* renamed from: i */
    public final C4486B m7857i() {
        WorkDatabase workDatabase = this.f18820c;
        AbstractC5444k.m9028h(workDatabase, "<this>");
        C4500a c4500a = this.f18819b;
        AbstractC5444k.m9028h(c4500a, "configuration");
        C6507p c6507p = this.f18821d;
        AbstractC5444k.m9028h(c6507p, "executor");
        ExecutorC1083v executorC1083v = (ExecutorC1083v) c6507p.f26249a;
        AbstractC5444k.m9027g(executorC1083v, "executor.serialTaskExecutor");
        return AbstractC3488b.m6376Q(c4500a.f17430m, "PruneWork", executorC1083v, new C0020b(27, workDatabase));
    }

    /* renamed from: j */
    public final void m7858j() {
        C4491G c4491g = this.f18819b.f17430m;
        C0339a c0339a = new C0339a(7, this);
        AbstractC5444k.m9028h(c4491g, "<this>");
        boolean m9563D = AbstractC5779a.m9563D();
        if (m9563D) {
            try {
                Trace.beginSection(AbstractC5779a.m9581Y("ReschedulingWork"));
            } finally {
                if (m9563D) {
                    Trace.endSection();
                }
            }
        }
        c0339a.mo15a();
    }
}
