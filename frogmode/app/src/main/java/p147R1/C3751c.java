package p147R1;

import android.app.Notification;
import android.os.Build;
import android.os.Bundle;
import android.support.v4.media.session.MediaSessionCompat$Token;
import p070I0.AbstractC1588b;
import p246c3.C6483m;
import p396t3.C11120v0;
import p403u3.C11266L;

/* renamed from: R1.c */
/* loaded from: classes3.dex */
public final class C3751c extends AbstractC1588b {

    /* renamed from: c */
    public final /* synthetic */ int f13562c = 0;

    /* renamed from: d */
    public int[] f13563d;

    /* renamed from: e */
    public Object f13564e;

    public /* synthetic */ C3751c() {
    }

    @Override // p070I0.AbstractC1588b
    /* renamed from: c */
    public final void mo3511c(C6483m c6483m) {
        switch (this.f13562c) {
            case 0:
                int i8 = Build.VERSION.SDK_INT;
                Notification.Builder builder = (Notification.Builder) c6483m.f26160o;
                if (i8 < 34) {
                    AbstractC3749a.m6971d(builder, AbstractC3749a.m6969b(AbstractC3749a.m6968a(), this.f13563d, (MediaSessionCompat$Token) this.f13564e));
                    break;
                } else {
                    AbstractC3749a.m6971d(builder, AbstractC3749a.m6969b(AbstractC3750b.m6973a(AbstractC3749a.m6968a(), null, 0, null, Boolean.FALSE), this.f13563d, (MediaSessionCompat$Token) this.f13564e));
                    break;
                }
            default:
                Notification.MediaStyle mediaStyle = new Notification.MediaStyle();
                C11120v0 c11120v0 = (C11120v0) this.f13564e;
                Notification.MediaStyle mediaSession = mediaStyle.setMediaSession(((C11266L) c11120v0.f47328a.f46795h.f46877l.f47926n).f47906c.f47922n);
                int[] iArr = this.f13563d;
                if (iArr != null) {
                    mediaSession.setShowActionsInCompactView(iArr);
                }
                Notification.Builder builder2 = (Notification.Builder) c6483m.f26160o;
                builder2.setStyle(mediaSession);
                Bundle bundle = new Bundle();
                bundle.putBundle("androidx.media3.session", c11120v0.f47328a.f46797j.m18395b());
                builder2.addExtras(bundle);
                break;
        }
    }

    public C3751c(C11120v0 c11120v0) {
        this.f13564e = c11120v0;
    }
}
