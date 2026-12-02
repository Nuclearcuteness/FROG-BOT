package p181V1;

import android.app.NotificationChannel;
import android.media.AudioFocusRequest;
import android.view.autofill.AutofillValue;

/* renamed from: V1.a */
/* loaded from: classes3.dex */
public abstract /* synthetic */ class AbstractC4878a {
    /* renamed from: A */
    public static /* synthetic */ NotificationChannel m8037A() {
        return new NotificationChannel("frog-offline-media", "Offline downloads", 2);
    }

    /* renamed from: b */
    public static /* synthetic */ NotificationChannel m8042b() {
        return new NotificationChannel("manga_chapter_reminders", "Manga chapter reminders", 3);
    }

    /* renamed from: c */
    public static /* synthetic */ NotificationChannel m8043c(String str, String str2) {
        return new NotificationChannel(str, str2, 2);
    }

    /* renamed from: h */
    public static /* synthetic */ AudioFocusRequest.Builder m8048h() {
        return new AudioFocusRequest.Builder(1);
    }

    /* renamed from: n */
    public static /* bridge */ /* synthetic */ AudioFocusRequest m8054n(Object obj) {
        return (AudioFocusRequest) obj;
    }

    /* renamed from: q */
    public static /* bridge */ /* synthetic */ AutofillValue m8057q(Object obj) {
        return (AutofillValue) obj;
    }
}
