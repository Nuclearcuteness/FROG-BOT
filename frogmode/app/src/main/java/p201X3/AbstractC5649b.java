package p201X3;

import android.app.job.JobInfo;
import android.app.job.JobScheduler;
import android.content.Context;
import android.os.Build;
import java.util.List;
import p166T3.C4521v;
import p195W6.AbstractC5444k;

/* renamed from: X3.b */
/* loaded from: classes.dex */
public abstract class AbstractC5649b {

    /* renamed from: a */
    public static final String f22556a;

    static {
        String m7576g = C4521v.m7576g("SystemJobScheduler");
        AbstractC5444k.m9027g(m7576g, "tagWithPrefix(\"SystemJobScheduler\")");
        f22556a = m7576g;
    }

    /* renamed from: a */
    public static final List m9437a(JobScheduler jobScheduler) {
        AbstractC5444k.m9028h(jobScheduler, "<this>");
        try {
            List<JobInfo> allPendingJobs = jobScheduler.getAllPendingJobs();
            AbstractC5444k.m9027g(allPendingJobs, "jobScheduler.allPendingJobs");
            return allPendingJobs;
        } catch (Throwable th) {
            C4521v.m7575e().m7580d(f22556a, "getAllPendingJobs() is not reliable on this device.", th);
            return null;
        }
    }

    /* renamed from: b */
    public static final JobScheduler m9438b(Context context) {
        JobScheduler forNamespace;
        AbstractC5444k.m9028h(context, "<this>");
        Object systemService = context.getSystemService("jobscheduler");
        AbstractC5444k.m9026f(systemService, "null cannot be cast to non-null type android.app.job.JobScheduler");
        JobScheduler jobScheduler = (JobScheduler) systemService;
        if (Build.VERSION.SDK_INT < 34) {
            return jobScheduler;
        }
        forNamespace = jobScheduler.forNamespace("androidx.work.systemjobscheduler");
        AbstractC5444k.m9027g(forNamespace, "jobScheduler.forNamespace(WORKMANAGER_NAMESPACE)");
        return forNamespace;
    }
}
