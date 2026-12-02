package p166T3;

import android.app.Notification;

/* renamed from: T3.l */
/* loaded from: classes3.dex */
public final class C4511l {

    /* renamed from: a */
    public final int f17457a;

    /* renamed from: b */
    public final int f17458b;

    /* renamed from: c */
    public final Notification f17459c;

    public C4511l(int i8, Notification notification, int i9) {
        this.f17457a = i8;
        this.f17459c = notification;
        this.f17458b = i9;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C4511l.class != obj.getClass()) {
            return false;
        }
        C4511l c4511l = (C4511l) obj;
        if (this.f17457a == c4511l.f17457a && this.f17458b == c4511l.f17458b) {
            return this.f17459c.equals(c4511l.f17459c);
        }
        return false;
    }

    public final int hashCode() {
        return this.f17459c.hashCode() + (((this.f17457a * 31) + this.f17458b) * 31);
    }

    public final String toString() {
        return "ForegroundInfo{mNotificationId=" + this.f17457a + ", mForegroundServiceType=" + this.f17458b + ", mNotification=" + this.f17459c + '}';
    }
}
