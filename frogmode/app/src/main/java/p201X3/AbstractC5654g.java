package p201X3;

import android.app.job.JobParameters;
import androidx.work.impl.background.systemjob.SystemJobService;
import org.chromium.net.UrlRequest;
import p442z0.AbstractC12295c;

/* renamed from: X3.g */
/* loaded from: classes.dex */
public abstract class AbstractC5654g {
    /* renamed from: a */
    public static int m9450a(JobParameters jobParameters) {
        int stopReason = jobParameters.getStopReason();
        String str = SystemJobService.f25423q;
        switch (stopReason) {
            case 0:
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
            case UrlRequest.Status.SENDING_REQUEST /* 12 */:
            case UrlRequest.Status.WAITING_FOR_RESPONSE /* 13 */:
            case UrlRequest.Status.READING_RESPONSE /* 14 */:
            case AbstractC12295c.f51960e /* 15 */:
                return stopReason;
            default:
                return -512;
        }
    }
}
