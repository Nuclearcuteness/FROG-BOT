package p307j1;

import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.content.Context;
import android.content.Intent;
import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.PorterDuff;
import android.graphics.drawable.Icon;
import android.view.MenuItem;
import android.view.ViewConfiguration;

/* renamed from: j1.m */
/* loaded from: classes3.dex */
public abstract class AbstractC8901m {
    /* renamed from: a */
    public static Notification.Builder m14817a(Context context, String str) {
        return new Notification.Builder(context, str);
    }

    /* renamed from: b */
    public static void m14818b(NotificationManager notificationManager, NotificationChannel notificationChannel) {
        notificationManager.createNotificationChannel(notificationChannel);
    }

    /* renamed from: c */
    public static Icon m14819c(Bitmap bitmap) {
        return Icon.createWithAdaptiveBitmap(bitmap);
    }

    /* renamed from: d */
    public static float m14820d(ViewConfiguration viewConfiguration) {
        return viewConfiguration.getScaledHorizontalScrollFactor();
    }

    /* renamed from: e */
    public static float m14821e(ViewConfiguration viewConfiguration) {
        return viewConfiguration.getScaledVerticalScrollFactor();
    }

    /* renamed from: f */
    public static void m14822f(MenuItem menuItem, char c6, int i8) {
        menuItem.setAlphabeticShortcut(c6, i8);
    }

    /* renamed from: g */
    public static void m14823g(Notification.Builder builder) {
        builder.setBadgeIconType(0);
    }

    /* renamed from: h */
    public static void m14824h(MenuItem menuItem, CharSequence charSequence) {
        menuItem.setContentDescription(charSequence);
    }

    /* renamed from: i */
    public static void m14825i(Notification.Builder builder, int i8) {
        builder.setGroupAlertBehavior(i8);
    }

    /* renamed from: j */
    public static void m14826j(MenuItem menuItem, ColorStateList colorStateList) {
        menuItem.setIconTintList(colorStateList);
    }

    /* renamed from: k */
    public static void m14827k(MenuItem menuItem, PorterDuff.Mode mode) {
        menuItem.setIconTintMode(mode);
    }

    /* renamed from: l */
    public static void m14828l(MenuItem menuItem, char c6, int i8) {
        menuItem.setNumericShortcut(c6, i8);
    }

    /* renamed from: m */
    public static void m14829m(Notification.Builder builder) {
        builder.setSettingsText(null);
    }

    /* renamed from: n */
    public static void m14830n(Notification.Builder builder) {
        builder.setShortcutId(null);
    }

    /* renamed from: o */
    public static void m14831o(Notification.Builder builder) {
        builder.setTimeoutAfter(0L);
    }

    /* renamed from: p */
    public static void m14832p(MenuItem menuItem, CharSequence charSequence) {
        menuItem.setTooltipText(charSequence);
    }

    /* renamed from: q */
    public static void m14833q(Context context, Intent intent) {
        context.startForegroundService(intent);
    }
}
