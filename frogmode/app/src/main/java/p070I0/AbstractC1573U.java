package p070I0;

import android.app.NotificationChannel;
import android.view.autofill.AutofillManager;

/* renamed from: I0.U */
/* loaded from: classes.dex */
public abstract /* synthetic */ class AbstractC1573U {
    /* renamed from: C */
    public static /* synthetic */ NotificationChannel m3451C() {
        return new NotificationChannel("airing_reminders", "New episode reminders", 3);
    }

    /* renamed from: b */
    public static /* synthetic */ NotificationChannel m3454b() {
        return new NotificationChannel("anilist_account_notifications", "Episodes & updates", 3);
    }

    /* renamed from: i */
    public static /* bridge */ /* synthetic */ AutofillManager m3461i(Object obj) {
        return (AutofillManager) obj;
    }

    /* renamed from: j */
    public static /* bridge */ /* synthetic */ Class m3462j() {
        return AutofillManager.class;
    }

    /* renamed from: l */
    public static /* synthetic */ void m3464l() {
    }

    /* renamed from: x */
    public static /* synthetic */ NotificationChannel m3476x() {
        return new NotificationChannel("automatic_episode_releases", "New episode releases", 3);
    }
}
