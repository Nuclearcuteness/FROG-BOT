package p395t2;

import android.app.Notification;
import android.app.PendingIntent;
import android.content.Context;
import android.os.Build;
import com.frogmode.skeleton.R;
import p307j1.C8898j;
import p307j1.C8899k;

/* renamed from: t2.m */
/* loaded from: classes3.dex */
public final class C10990m {

    /* renamed from: a */
    public final C8899k f46713a;

    public C10990m(Context context) {
        this.f46713a = new C8899k(context.getApplicationContext(), "episode_downloads");
    }

    /* renamed from: a */
    public final Notification m17968a(Context context, PendingIntent pendingIntent, String str) {
        return m17970c(context, pendingIntent, str, R.string.exo_download_completed, 0, 0, false, false, true);
    }

    /* renamed from: b */
    public final Notification m17969b(Context context, PendingIntent pendingIntent, String str) {
        return m17970c(context, pendingIntent, str, R.string.exo_download_failed, 0, 0, false, false, true);
    }

    /* renamed from: c */
    public final Notification m17970c(Context context, PendingIntent pendingIntent, String str, int i8, int i9, int i10, boolean z8, boolean z9, boolean z10) {
        C8899k c8899k = this.f46713a;
        c8899k.f37235z.icon = R.drawable.ic_notification;
        C8898j c8898j = null;
        c8899k.m14796h(i8 == 0 ? null : context.getResources().getString(i8));
        c8899k.f37216g = pendingIntent;
        if (str != null) {
            c8898j = new C8898j(false);
            c8898j.f37207d = C8899k.m14789c(str);
        }
        c8899k.m14807s(c8898j);
        c8899k.f37223n = i9;
        c8899k.f37224o = i10;
        c8899k.f37225p = z8;
        c8899k.m14797i(2, z9);
        c8899k.f37220k = z10;
        if (Build.VERSION.SDK_INT >= 31) {
            c8899k.f37233x = 1;
        }
        return c8899k.m14791b();
    }
}
