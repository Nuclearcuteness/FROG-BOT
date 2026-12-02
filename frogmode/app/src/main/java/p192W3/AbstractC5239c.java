package p192W3;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import androidx.work.impl.background.systemalarm.SystemAlarmService;
import p166T3.C4521v;

/* renamed from: W3.c */
/* loaded from: classes3.dex */
public abstract class AbstractC5239c extends BroadcastReceiver {

    /* renamed from: a */
    public static final String f21093a = C4521v.m7576g("ConstraintProxy");

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        C4521v.m7575e().m7577a(f21093a, "onReceive : " + intent);
        String str = C5238b.f21087r;
        Intent intent2 = new Intent(context, (Class<?>) SystemAlarmService.class);
        intent2.setAction("ACTION_CONSTRAINTS_CHANGED");
        context.startService(intent2);
    }
}
