package androidx.work.impl.background.systemjob;

import android.app.Application;
import android.app.job.JobParameters;
import android.app.job.JobService;
import android.os.Build;
import android.os.Looper;
import android.os.PersistableBundle;
import java.util.Arrays;
import java.util.HashMap;
import p028D1.RunnableC0541m;
import p047F3.C1077p;
import p166T3.C4491G;
import p166T3.C4521v;
import p174U3.C4743e;
import p174U3.C4749k;
import p174U3.C4757s;
import p174U3.InterfaceC4740b;
import p188W.AbstractC5147m;
import p201X3.AbstractC5652e;
import p201X3.AbstractC5653f;
import p201X3.AbstractC5654g;
import p247c4.C6494c;
import p247c4.C6503l;
import p247c4.C6507p;

/* loaded from: classes.dex */
public class SystemJobService extends JobService implements InterfaceC4740b {

    /* renamed from: q */
    public static final String f25423q = C4521v.m7576g("SystemJobService");

    /* renamed from: m */
    public C4757s f25424m;

    /* renamed from: n */
    public final HashMap f25425n = new HashMap();

    /* renamed from: o */
    public final C1077p f25426o = new C1077p(1);

    /* renamed from: p */
    public C6494c f25427p;

    /* renamed from: a */
    public static void m10834a(String str) {
        if (Looper.getMainLooper().getThread() != Thread.currentThread()) {
            throw new IllegalStateException(AbstractC5147m.m8443n("Cannot invoke ", str, " on a background thread"));
        }
    }

    /* renamed from: b */
    public static C6503l m10835b(JobParameters jobParameters) {
        try {
            PersistableBundle extras = jobParameters.getExtras();
            if (extras == null || !extras.containsKey("EXTRA_WORK_SPEC_ID")) {
                return null;
            }
            return new C6503l(extras.getString("EXTRA_WORK_SPEC_ID"), extras.getInt("EXTRA_WORK_SPEC_GENERATION"));
        } catch (NullPointerException unused) {
            return null;
        }
    }

    @Override // p174U3.InterfaceC4740b
    /* renamed from: c */
    public final void mo7831c(C6503l c6503l, boolean z8) {
        m10834a("onExecuted");
        C4521v.m7575e().m7577a(f25423q, AbstractC5147m.m8448s(new StringBuilder(), c6503l.f26241a, " executed on JobScheduler"));
        JobParameters jobParameters = (JobParameters) this.f25425n.remove(c6503l);
        this.f25426o.m2158b(c6503l);
        if (jobParameters != null) {
            jobFinished(jobParameters, z8);
        }
    }

    @Override // android.app.Service
    public final void onCreate() {
        super.onCreate();
        try {
            C4757s m7851g = C4757s.m7851g(getApplicationContext());
            this.f25424m = m7851g;
            C4743e c4743e = m7851g.f18823f;
            this.f25427p = new C6494c(c4743e, m7851g.f18821d);
            c4743e.m7833a(this);
        } catch (IllegalStateException e3) {
            if (!Application.class.equals(getApplication().getClass())) {
                throw new IllegalStateException("WorkManager needs to be initialized via a ContentProvider#onCreate() or an Application#onCreate().", e3);
            }
            C4521v.m7575e().m7582h(f25423q, "Could not find WorkManager instance; this may be because an auto-backup is in progress. Ignoring JobScheduler commands for now. Please make sure that you are initializing WorkManager if you have manually disabled WorkManagerInitializer.");
        }
    }

    @Override // android.app.Service
    public final void onDestroy() {
        super.onDestroy();
        C4757s c4757s = this.f25424m;
        if (c4757s != null) {
            c4757s.f18823f.m7838g(this);
        }
    }

    @Override // android.app.job.JobService
    public final boolean onStartJob(JobParameters jobParameters) {
        C4491G c4491g;
        m10834a("onStartJob");
        C4757s c4757s = this.f25424m;
        String str = f25423q;
        if (c4757s == null) {
            C4521v.m7575e().m7577a(str, "WorkManager is not initialized; requesting retry.");
            jobFinished(jobParameters, true);
            return false;
        }
        C6503l m10835b = m10835b(jobParameters);
        if (m10835b == null) {
            C4521v.m7575e().m7579c(str, "WorkSpec id not found!");
            return false;
        }
        HashMap hashMap = this.f25425n;
        if (hashMap.containsKey(m10835b)) {
            C4521v.m7575e().m7577a(str, "Job is already being executed by SystemJobService: " + m10835b);
            return false;
        }
        C4521v.m7575e().m7577a(str, "onStartJob for " + m10835b);
        hashMap.put(m10835b, jobParameters);
        int i8 = Build.VERSION.SDK_INT;
        if (i8 >= 24) {
            c4491g = new C4491G();
            if (AbstractC5652e.m9445b(jobParameters) != null) {
                Arrays.asList(AbstractC5652e.m9445b(jobParameters));
            }
            if (AbstractC5652e.m9444a(jobParameters) != null) {
                Arrays.asList(AbstractC5652e.m9444a(jobParameters));
            }
            if (i8 >= 28) {
                AbstractC5653f.m9448c(jobParameters);
            }
        } else {
            c4491g = null;
        }
        C6494c c6494c = this.f25427p;
        C4749k m2160d = this.f25426o.m2160d(m10835b);
        c6494c.getClass();
        ((C6507p) c6494c.f26221n).m11375g(new RunnableC0541m(c6494c, m2160d, c4491g, 2));
        return true;
    }

    @Override // android.app.job.JobService
    public final boolean onStopJob(JobParameters jobParameters) {
        boolean contains;
        m10834a("onStopJob");
        if (this.f25424m == null) {
            C4521v.m7575e().m7577a(f25423q, "WorkManager is not initialized; requesting retry.");
            return true;
        }
        C6503l m10835b = m10835b(jobParameters);
        if (m10835b == null) {
            C4521v.m7575e().m7579c(f25423q, "WorkSpec id not found!");
            return false;
        }
        C4521v.m7575e().m7577a(f25423q, "onStopJob for " + m10835b);
        this.f25425n.remove(m10835b);
        C4749k m2158b = this.f25426o.m2158b(m10835b);
        if (m2158b != null) {
            int m9450a = Build.VERSION.SDK_INT >= 31 ? AbstractC5654g.m9450a(jobParameters) : -512;
            C6494c c6494c = this.f25427p;
            c6494c.getClass();
            c6494c.m11329s(m2158b, m9450a);
        }
        C4743e c4743e = this.f25424m.f18823f;
        String str = m10835b.f26241a;
        synchronized (c4743e.f18780k) {
            contains = c4743e.f18778i.contains(str);
        }
        return !contains;
    }
}
