package androidx.mediarouter.app;

import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.Message;
import android.support.v4.media.MediaDescriptionCompat;
import android.support.v4.media.MediaMetadataCompat;
import android.support.v4.media.session.BinderC6043g;
import android.support.v4.media.session.C6041e;
import android.support.v4.media.session.HandlerC6042f;
import android.support.v4.media.session.PlaybackStateCompat;
import p095L.C2770w;
import p303j.AbstractDialogC8879w;

/* renamed from: androidx.mediarouter.app.p */
/* loaded from: classes3.dex */
public final class C6266p implements IBinder.DeathRecipient {

    /* renamed from: a */
    public final C6041e f25165a = new C6041e(this);

    /* renamed from: b */
    public HandlerC6042f f25166b;

    /* renamed from: c */
    public BinderC6043g f25167c;

    /* renamed from: d */
    public final /* synthetic */ int f25168d;

    /* renamed from: e */
    public final /* synthetic */ AbstractDialogC8879w f25169e;

    public C6266p(AbstractDialogC8879w abstractDialogC8879w, int i8) {
        this.f25168d = i8;
        this.f25169e = abstractDialogC8879w;
    }

    /* renamed from: a */
    public final void m10663a(MediaMetadataCompat mediaMetadataCompat) {
        switch (this.f25168d) {
            case 0:
                MediaDescriptionCompat m9890a = mediaMetadataCompat == null ? null : mediaMetadataCompat.m9890a();
                DialogC6269s dialogC6269s = (DialogC6269s) this.f25169e;
                dialogC6269s.f25209h0 = m9890a;
                dialogC6269s.m10679t();
                dialogC6269s.m10678s(false);
                break;
            default:
                MediaDescriptionCompat m9890a2 = mediaMetadataCompat == null ? null : mediaMetadataCompat.m9890a();
                DialogC6247N dialogC6247N = (DialogC6247N) this.f25169e;
                dialogC6247N.f25064X = m9890a2;
                dialogC6247N.m10637j();
                dialogC6247N.m10641n();
                break;
        }
    }

    /* renamed from: b */
    public void m10664b(PlaybackStateCompat playbackStateCompat) {
        switch (this.f25168d) {
            case 0:
                DialogC6269s dialogC6269s = (DialogC6269s) this.f25169e;
                dialogC6269s.f25208g0 = playbackStateCompat;
                dialogC6269s.m10678s(false);
                break;
        }
    }

    @Override // android.os.IBinder.DeathRecipient
    public final void binderDied() {
        m10667e(8, null, null);
    }

    /* renamed from: d */
    public final void m10666d() {
        switch (this.f25168d) {
            case 0:
                DialogC6269s dialogC6269s = (DialogC6269s) this.f25169e;
                C2770w c2770w = dialogC6269s.f25206e0;
                if (c2770w != null) {
                    c2770w.m5043J(dialogC6269s.f25207f0);
                    dialogC6269s.f25206e0 = null;
                    break;
                }
                break;
            default:
                DialogC6247N dialogC6247N = (DialogC6247N) this.f25169e;
                C2770w c2770w2 = dialogC6247N.f25062V;
                if (c2770w2 != null) {
                    c2770w2.m5043J(dialogC6247N.f25063W);
                    dialogC6247N.f25062V = null;
                    break;
                }
                break;
        }
    }

    /* renamed from: e */
    public final void m10667e(int i8, Object obj, Bundle bundle) {
        HandlerC6042f handlerC6042f = this.f25166b;
        if (handlerC6042f != null) {
            Message obtainMessage = handlerC6042f.obtainMessage(i8, obj);
            obtainMessage.setData(bundle);
            obtainMessage.sendToTarget();
        }
    }

    /* renamed from: f */
    public final void m10668f(Handler handler) {
        if (handler != null) {
            HandlerC6042f handlerC6042f = new HandlerC6042f(this, handler.getLooper(), 0);
            this.f25166b = handlerC6042f;
            handlerC6042f.f24087b = true;
        } else {
            HandlerC6042f handlerC6042f2 = this.f25166b;
            if (handlerC6042f2 != null) {
                handlerC6042f2.f24087b = false;
                handlerC6042f2.removeCallbacksAndMessages(null);
                this.f25166b = null;
            }
        }
    }

    /* renamed from: c */
    public final void m10665c(PlaybackStateCompat playbackStateCompat) {
    }
}
