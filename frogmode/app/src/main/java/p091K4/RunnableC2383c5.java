package p091K4;

import android.webkit.WebView;
import com.google.android.datatransport.runtime.scheduling.jobscheduling.AlarmManagerSchedulerBroadcastReceiver;

/* renamed from: K4.c5 */
/* loaded from: classes3.dex */
public final /* synthetic */ class RunnableC2383c5 implements Runnable {

    /* renamed from: m */
    public final /* synthetic */ int f8643m;

    /* renamed from: a */
    private final void m4578a() {
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f8643m) {
            case 0:
                WebView webView = C2481j5.f8977h;
                if (webView != null) {
                    webView.loadUrl("about:blank");
                    break;
                }
                break;
            case 1:
                break;
            default:
                int i8 = AlarmManagerSchedulerBroadcastReceiver.f26604a;
                break;
        }
    }
}
