package p201X3;

import android.app.job.JobParameters;
import android.net.Uri;

/* renamed from: X3.e */
/* loaded from: classes.dex */
public abstract class AbstractC5652e {
    /* renamed from: a */
    public static String[] m9444a(JobParameters jobParameters) {
        return jobParameters.getTriggeredContentAuthorities();
    }

    /* renamed from: b */
    public static Uri[] m9445b(JobParameters jobParameters) {
        return jobParameters.getTriggeredContentUris();
    }
}
