package p192W3;

import android.app.AlarmManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.background.systemalarm.SystemAlarmService;
import java.util.concurrent.Callable;
import p166T3.C4521v;
import p195W6.AbstractC5444k;
import p247c4.C6495d;
import p247c4.C6500i;
import p247c4.C6502k;
import p247c4.C6503l;
import p256d4.C6840g;

/* renamed from: W3.a */
/* loaded from: classes3.dex */
public abstract class AbstractC5237a {

    /* renamed from: a */
    public static final String f21086a = C4521v.m7576g("Alarms");

    /* renamed from: a */
    public static void m8724a(Context context, C6503l c6503l, int i8) {
        AlarmManager alarmManager = (AlarmManager) context.getSystemService("alarm");
        String str = C5238b.f21087r;
        Intent intent = new Intent(context, (Class<?>) SystemAlarmService.class);
        intent.setAction("ACTION_DELAY_MET");
        C5238b.m8729f(intent, c6503l);
        PendingIntent service = PendingIntent.getService(context, i8, intent, Build.VERSION.SDK_INT >= 23 ? 603979776 : 536870912);
        if (service == null || alarmManager == null) {
            return;
        }
        C4521v.m7575e().m7577a(f21086a, "Cancelling existing alarm with (workSpecId, systemId) (" + c6503l + ", " + i8 + ")");
        alarmManager.cancel(service);
    }

    /* renamed from: b */
    public static void m8725b(Context context, WorkDatabase workDatabase, C6503l c6503l, long j8) {
        C6502k mo10828r = workDatabase.mo10828r();
        C6500i m11351a = mo10828r.m11351a(c6503l);
        if (m11351a != null) {
            int i8 = m11351a.f26235c;
            m8724a(context, c6503l, i8);
            m8726c(context, c6503l, i8, j8);
            return;
        }
        final C6840g c6840g = new C6840g(workDatabase, 0);
        Object m10825o = workDatabase.m10825o(new Callable() { // from class: d4.f
            @Override // java.util.concurrent.Callable
            public final Object call() {
                WorkDatabase workDatabase2 = C6840g.this.f27380a;
                Long m11341q = workDatabase2.mo10822l().m11341q("next_alarm_manager_id");
                int longValue = m11341q != null ? (int) m11341q.longValue() : 0;
                workDatabase2.mo10822l().m11342r(new C6495d("next_alarm_manager_id", Long.valueOf(longValue != Integer.MAX_VALUE ? longValue + 1 : 0)));
                return Integer.valueOf(longValue);
            }
        });
        AbstractC5444k.m9027g(m10825o, "workDatabase.runInTransa…NAGER_ID_KEY) }\n        )");
        int intValue = ((Number) m10825o).intValue();
        mo10828r.m11352c(new C6500i(c6503l.f26242b, intValue, c6503l.f26241a));
        m8726c(context, c6503l, intValue, j8);
    }

    /* renamed from: c */
    public static void m8726c(Context context, C6503l c6503l, int i8, long j8) {
        AlarmManager alarmManager = (AlarmManager) context.getSystemService("alarm");
        int i9 = Build.VERSION.SDK_INT >= 23 ? 201326592 : 134217728;
        String str = C5238b.f21087r;
        Intent intent = new Intent(context, (Class<?>) SystemAlarmService.class);
        intent.setAction("ACTION_DELAY_MET");
        C5238b.m8729f(intent, c6503l);
        PendingIntent service = PendingIntent.getService(context, i8, intent, i9);
        if (alarmManager != null) {
            alarmManager.setExact(0, j8, service);
        }
    }
}
