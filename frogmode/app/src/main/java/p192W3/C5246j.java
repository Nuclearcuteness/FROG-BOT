package p192W3;

import android.content.Context;
import android.content.Intent;
import androidx.work.impl.background.systemalarm.SystemAlarmService;
import p129P.AbstractC3487a;
import p166T3.C4521v;
import p174U3.InterfaceC4745g;
import p247c4.C6503l;
import p247c4.C6510s;

/* renamed from: W3.j */
/* loaded from: classes3.dex */
public final class C5246j implements InterfaceC4745g {

    /* renamed from: n */
    public static final String f21133n = C4521v.m7576g("SystemAlarmScheduler");

    /* renamed from: m */
    public final Context f21134m;

    public C5246j(Context context) {
        this.f21134m = context.getApplicationContext();
    }

    @Override // p174U3.InterfaceC4745g
    /* renamed from: b */
    public final void mo7841b(String str) {
        String str2 = C5238b.f21087r;
        Context context = this.f21134m;
        Intent intent = new Intent(context, (Class<?>) SystemAlarmService.class);
        intent.setAction("ACTION_STOP_WORK");
        intent.putExtra("KEY_WORKSPEC_ID", str);
        context.startService(intent);
    }

    @Override // p174U3.InterfaceC4745g
    /* renamed from: d */
    public final void mo7842d(C6510s... c6510sArr) {
        for (C6510s c6510s : c6510sArr) {
            C4521v.m7575e().m7577a(f21133n, "Scheduling work with workSpecId " + c6510s.f26274a);
            C6503l m6309N = AbstractC3487a.m6309N(c6510s);
            String str = C5238b.f21087r;
            Context context = this.f21134m;
            Intent intent = new Intent(context, (Class<?>) SystemAlarmService.class);
            intent.setAction("ACTION_SCHEDULE_WORK");
            C5238b.m8729f(intent, m6309N);
            context.startService(intent);
        }
    }

    @Override // p174U3.InterfaceC4745g
    /* renamed from: e */
    public final boolean mo7843e() {
        return true;
    }
}
