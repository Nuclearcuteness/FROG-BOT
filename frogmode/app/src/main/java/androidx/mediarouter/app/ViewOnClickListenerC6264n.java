package androidx.mediarouter.app;

import android.app.PendingIntent;
import android.support.v4.media.session.C6044h;
import android.support.v4.media.session.PlaybackStateCompat;
import android.util.Log;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import com.frogmode.skeleton.R;
import p095L.C2770w;
import p436y3.C12068C;

/* renamed from: androidx.mediarouter.app.n */
/* loaded from: classes3.dex */
public final class ViewOnClickListenerC6264n implements View.OnClickListener {

    /* renamed from: m */
    public final /* synthetic */ int f25158m;

    /* renamed from: n */
    public final /* synthetic */ DialogC6269s f25159n;

    public /* synthetic */ ViewOnClickListenerC6264n(DialogC6269s dialogC6269s, int i8) {
        this.f25158m = i8;
        this.f25159n = dialogC6269s;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i8;
        PlaybackStateCompat playbackStateCompat;
        PendingIntent sessionActivity;
        switch (this.f25158m) {
            case 0:
                int id = view.getId();
                DialogC6269s dialogC6269s = this.f25159n;
                if (id != 16908313 && id != 16908314) {
                    if (id != R.id.mr_control_playback_ctrl) {
                        if (id == R.id.mr_close) {
                            dialogC6269s.dismiss();
                            break;
                        }
                    } else {
                        C2770w c2770w = dialogC6269s.f25206e0;
                        if (c2770w != null && (playbackStateCompat = dialogC6269s.f25208g0) != null) {
                            int i9 = 0;
                            i8 = playbackStateCompat.f24065m != 3 ? 0 : 1;
                            if (i8 != 0 && (playbackStateCompat.f24069q & 514) != 0) {
                                c2770w.m5062x().f24095a.pause();
                                i9 = R.string.mr_controller_pause;
                            } else if (i8 != 0 && (playbackStateCompat.f24069q & 1) != 0) {
                                c2770w.m5062x().f24095a.stop();
                                i9 = R.string.mr_controller_stop;
                            } else if (i8 == 0 && (playbackStateCompat.f24069q & 516) != 0) {
                                c2770w.m5062x().f24095a.play();
                                i9 = R.string.mr_controller_play;
                            }
                            AccessibilityManager accessibilityManager = dialogC6269s.f25235z0;
                            if (accessibilityManager != null && accessibilityManager.isEnabled() && i9 != 0) {
                                AccessibilityEvent obtain = AccessibilityEvent.obtain(16384);
                                obtain.setPackageName(dialogC6269s.f25226v.getPackageName());
                                obtain.setClassName(ViewOnClickListenerC6264n.class.getName());
                                obtain.getText().add(dialogC6269s.f25226v.getString(i9));
                                accessibilityManager.sendAccessibilityEvent(obtain);
                                break;
                            }
                        }
                    }
                } else {
                    if (dialogC6269s.f25224u.m19230g()) {
                        i8 = id == 16908313 ? 2 : 1;
                        dialogC6269s.f25220s.getClass();
                        C12068C.m19251k(i8);
                    }
                    dialogC6269s.dismiss();
                    break;
                }
                break;
            case 1:
                DialogC6269s dialogC6269s2 = this.f25159n;
                boolean z8 = dialogC6269s2.f25218q0;
                dialogC6269s2.f25218q0 = !z8;
                if (!z8) {
                    dialogC6269s2.f25192Q.setVisibility(0);
                }
                dialogC6269s2.f25229w0 = dialogC6269s2.f25218q0 ? dialogC6269s2.f25231x0 : dialogC6269s2.f25233y0;
                dialogC6269s2.m10681v(true);
                break;
            case 2:
                this.f25159n.dismiss();
                break;
            default:
                DialogC6269s dialogC6269s3 = this.f25159n;
                C2770w c2770w2 = dialogC6269s3.f25206e0;
                if (c2770w2 != null && (sessionActivity = ((C6044h) c2770w2.f9798n).f24090a.getSessionActivity()) != null) {
                    try {
                        sessionActivity.send();
                        dialogC6269s3.dismiss();
                        break;
                    } catch (PendingIntent.CanceledException unused) {
                        Log.e("MediaRouteCtrlDialog", sessionActivity + " was not sent, it had been canceled.");
                    }
                }
                break;
        }
    }
}
