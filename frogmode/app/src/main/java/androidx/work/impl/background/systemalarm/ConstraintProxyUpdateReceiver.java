package androidx.work.impl.background.systemalarm;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import p040E5.RunnableC0870F;
import p166T3.C4521v;
import p174U3.C4757s;
import p188W.AbstractC5147m;

/* loaded from: classes3.dex */
public class ConstraintProxyUpdateReceiver extends BroadcastReceiver {

    /* renamed from: a */
    public static final String f25418a = C4521v.m7576g("ConstrntProxyUpdtRecvr");

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        String action = intent != null ? intent.getAction() : null;
        if (!"androidx.work.impl.background.systemalarm.UpdateProxies".equals(action)) {
            C4521v.m7575e().m7577a(f25418a, AbstractC5147m.m8427F("Ignoring unknown action ", action));
            return;
        }
        BroadcastReceiver.PendingResult goAsync = goAsync();
        C4757s.m7851g(context).f18821d.m11375g(new RunnableC0870F(intent, context, goAsync, 2));
    }
}
