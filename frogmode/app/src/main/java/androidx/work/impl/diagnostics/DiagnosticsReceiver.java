package androidx.work.impl.diagnostics;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import androidx.work.impl.workers.DiagnosticsWorker;
import java.util.List;
import p166T3.C4521v;
import p166T3.C4522w;
import p166T3.C4523x;
import p174U3.AbstractC4759u;
import p174U3.C4754p;
import p174U3.C4757s;
import p195W6.AbstractC5444k;

/* loaded from: classes3.dex */
public class DiagnosticsReceiver extends BroadcastReceiver {

    /* renamed from: a */
    public static final String f25428a = C4521v.m7576g("DiagnosticsRcvr");

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        if (intent == null) {
            return;
        }
        C4521v m7575e = C4521v.m7575e();
        String str = f25428a;
        m7575e.m7577a(str, "Requesting diagnostics");
        try {
            AbstractC5444k.m9028h(context, "context");
            C4757s m7851g = C4757s.m7851g(context);
            List m7871M = AbstractC4759u.m7871M((C4523x) new C4522w(DiagnosticsWorker.class).m7551b());
            if (m7871M.isEmpty()) {
                throw new IllegalArgumentException("enqueue needs at least one WorkRequest.");
            }
            new C4754p(m7851g, null, 2, m7871M).m7847t0();
        } catch (IllegalStateException e3) {
            C4521v.m7575e().m7580d(str, "WorkManager is not initialized", e3);
        }
    }
}
