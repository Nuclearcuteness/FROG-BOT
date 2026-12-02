package androidx.work.impl.background.systemalarm;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import p166T3.C4521v;
import p174U3.C4757s;
import p192W3.C5238b;

/* loaded from: classes.dex */
public class RescheduleReceiver extends BroadcastReceiver {

    /* renamed from: a */
    public static final String f25419a = C4521v.m7576g("RescheduleReceiver");

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        C4521v.m7575e().m7577a(f25419a, "Received intent " + intent);
        if (Build.VERSION.SDK_INT < 23) {
            context.startService(C5238b.m8727a(context));
            return;
        }
        try {
            C4757s m7851g = C4757s.m7851g(context);
            BroadcastReceiver.PendingResult goAsync = goAsync();
            synchronized (C4757s.f18817m) {
                try {
                    BroadcastReceiver.PendingResult pendingResult = m7851g.f18826i;
                    if (pendingResult != null) {
                        pendingResult.finish();
                    }
                    m7851g.f18826i = goAsync;
                    if (m7851g.f18825h) {
                        goAsync.finish();
                        m7851g.f18826i = null;
                    }
                } finally {
                }
            }
        } catch (IllegalStateException e3) {
            C4521v.m7575e().m7580d(f25419a, "Cannot reschedule jobs. WorkManager needs to be initialized via a ContentProvider#onCreate() or an Application#onCreate().", e3);
        }
    }
}
