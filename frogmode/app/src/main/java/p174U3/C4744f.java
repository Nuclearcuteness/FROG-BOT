package p174U3;

import android.content.Context;
import android.content.SharedPreferences;
import p056G3.AbstractC1242a;
import p090K3.C1985b;

/* renamed from: U3.f */
/* loaded from: classes.dex */
public final class C4744f extends AbstractC1242a {

    /* renamed from: c */
    public final /* synthetic */ int f18781c = 1;

    /* renamed from: d */
    public final Context f18782d;

    public C4744f(Context context, int i8, int i9) {
        super(i8, i9);
        this.f18782d = context;
    }

    @Override // p056G3.AbstractC1242a
    /* renamed from: a */
    public final void mo2628a(C1985b c1985b) {
        Context context = this.f18782d;
        switch (this.f18781c) {
            case 0:
                if (this.f4304b >= 10) {
                    c1985b.m4144m(new Object[]{"reschedule_needed", 1});
                    return;
                } else {
                    context.getSharedPreferences("androidx.work.util.preferences", 0).edit().putBoolean("reschedule_needed", true).apply();
                    return;
                }
            default:
                c1985b.m4143l("CREATE TABLE IF NOT EXISTS `Preference` (`key` TEXT NOT NULL, `long_value` INTEGER, PRIMARY KEY(`key`))");
                SharedPreferences sharedPreferences = context.getSharedPreferences("androidx.work.util.preferences", 0);
                if (sharedPreferences.contains("reschedule_needed") || sharedPreferences.contains("last_cancel_all_time_ms")) {
                    long j8 = sharedPreferences.getLong("last_cancel_all_time_ms", 0L);
                    long j9 = sharedPreferences.getBoolean("reschedule_needed", false) ? 1L : 0L;
                    c1985b.m4139b();
                    try {
                        c1985b.m4144m(new Object[]{"last_cancel_all_time_ms", Long.valueOf(j8)});
                        c1985b.m4144m(new Object[]{"reschedule_needed", Long.valueOf(j9)});
                        sharedPreferences.edit().clear().apply();
                        c1985b.m4138A();
                    } finally {
                    }
                }
                SharedPreferences sharedPreferences2 = context.getSharedPreferences("androidx.work.util.id", 0);
                if (sharedPreferences2.contains("next_job_scheduler_id") || sharedPreferences2.contains("next_job_scheduler_id")) {
                    int i8 = sharedPreferences2.getInt("next_job_scheduler_id", 0);
                    int i9 = sharedPreferences2.getInt("next_alarm_manager_id", 0);
                    c1985b.m4139b();
                    try {
                        c1985b.m4144m(new Object[]{"next_job_scheduler_id", Integer.valueOf(i8)});
                        c1985b.m4144m(new Object[]{"next_alarm_manager_id", Integer.valueOf(i9)});
                        sharedPreferences2.edit().clear().apply();
                        c1985b.m4138A();
                        return;
                    } finally {
                    }
                }
                return;
        }
    }

    public C4744f(Context context) {
        super(9, 10);
        this.f18782d = context;
    }
}
