package com.google.android.datatransport.runtime.scheduling.jobscheduling;

import android.app.job.JobParameters;
import android.app.job.JobService;
import android.util.Base64;
import p014B5.AbstractC0362a;
import p335m2.C10127h;
import p373q5.C10712i;
import p373q5.C10717n;
import p396t3.RunnableC11039R0;
import p396t3.RunnableC11087k0;
import p429x5.C11897g;

/* loaded from: classes3.dex */
public class JobInfoSchedulerService extends JobService {

    /* renamed from: m */
    public static final /* synthetic */ int f26605m = 0;

    @Override // android.app.job.JobService
    public final boolean onStartJob(JobParameters jobParameters) {
        String string = jobParameters.getExtras().getString("backendName");
        String string2 = jobParameters.getExtras().getString("extras");
        int i8 = jobParameters.getExtras().getInt("priority");
        int i9 = jobParameters.getExtras().getInt("attemptNumber");
        C10717n.m17194b(getApplicationContext());
        C10127h m17192a = C10712i.m17192a();
        m17192a.m16226G(string);
        m17192a.f43376p = AbstractC0362a.m866b(i8);
        if (string2 != null) {
            m17192a.f43375o = Base64.decode(string2, 0);
        }
        C11897g c11897g = C10717n.m17193a().f45643d;
        C10712i m16238p = m17192a.m16238p();
        RunnableC11039R0 runnableC11039R0 = new RunnableC11039R0(this, 8, jobParameters);
        c11897g.getClass();
        c11897g.f50292e.execute(new RunnableC11087k0(c11897g, m16238p, i9, runnableC11039R0));
        return true;
    }

    @Override // android.app.job.JobService
    public final boolean onStopJob(JobParameters jobParameters) {
        return true;
    }
}
