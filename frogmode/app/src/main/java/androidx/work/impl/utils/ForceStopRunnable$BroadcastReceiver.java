package androidx.work.impl.utils;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.util.Log;
import p166T3.C4521v;
import p256d4.RunnableC6837d;

/* loaded from: classes.dex */
public class ForceStopRunnable$BroadcastReceiver extends BroadcastReceiver {

    /* renamed from: a */
    public static final String f25433a = C4521v.m7576g("ForceStopRunnable$Rcvr");

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        if (intent == null || !"ACTION_FORCE_STOP_RESCHEDULE".equals(intent.getAction())) {
            return;
        }
        if (C4521v.m7575e().f17478a <= 2) {
            Log.v(f25433a, "Rescheduling alarm that keeps track of force-stops.");
        }
        RunnableC6837d.m12156c(context);
    }
}
