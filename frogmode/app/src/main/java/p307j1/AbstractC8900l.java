package p307j1;

import android.app.Notification;
import android.app.NotificationManager;
import android.app.Service;
import android.content.Context;
import android.content.res.Configuration;
import android.icu.text.DecimalFormatSymbols;
import android.os.LocaleList;
import android.os.UserManager;
import android.text.Html;
import android.text.Spanned;
import java.util.Locale;

/* renamed from: j1.l */
/* loaded from: classes3.dex */
public abstract class AbstractC8900l {
    /* renamed from: a */
    public static boolean m14808a(NotificationManager notificationManager) {
        return notificationManager.areNotificationsEnabled();
    }

    /* renamed from: b */
    public static LocaleList m14809b(Locale... localeArr) {
        return new LocaleList(localeArr);
    }

    /* renamed from: c */
    public static Spanned m14810c(String str) {
        return Html.fromHtml(str, 0);
    }

    /* renamed from: d */
    public static DecimalFormatSymbols m14811d(Locale locale) {
        return DecimalFormatSymbols.getInstance(locale);
    }

    /* renamed from: e */
    public static LocaleList m14812e(Configuration configuration) {
        return configuration.getLocales();
    }

    /* renamed from: f */
    public static boolean m14813f(Context context) {
        return ((UserManager) context.getSystemService(UserManager.class)).isUserUnlocked();
    }

    /* renamed from: g */
    public static void m14814g(Notification.Action.Builder builder, boolean z8) {
        builder.setAllowGeneratedReplies(z8);
    }

    /* renamed from: h */
    public static void m14815h(Notification.Builder builder) {
        builder.setRemoteInputHistory(null);
    }

    /* renamed from: i */
    public static void m14816i(Service service) {
        service.stopForeground(1);
    }
}
