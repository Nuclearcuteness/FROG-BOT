package p201X3;

import android.app.Application;
import android.app.job.JobParameters;
import android.os.Handler;
import android.os.Looper;
import p195W6.AbstractC5444k;

/* renamed from: X3.f */
/* loaded from: classes.dex */
public abstract class AbstractC5653f {
    /* renamed from: a */
    public static Handler m9446a(Looper looper) {
        return Handler.createAsync(looper);
    }

    /* renamed from: b */
    public static Handler m9447b(Looper looper) {
        return Handler.createAsync(looper);
    }

    /* renamed from: c */
    public static void m9448c(JobParameters jobParameters) {
        jobParameters.getNetwork();
    }

    /* renamed from: d */
    public static String m9449d() {
        String processName = Application.getProcessName();
        AbstractC5444k.m9027g(processName, "getProcessName()");
        return processName;
    }
}
