package p067H5;

import android.content.Intent;
import android.support.v4.media.session.AbstractC6055s;
import android.view.KeyEvent;
import com.google.android.gms.cast.framework.media.MediaIntentReceiver;
import p040E5.C0889q;
import p049F5.C1100h;
import p058G5.C1305h;
import p058G5.C1306i;
import p058G5.C1307j;
import p134P5.AbstractC3556s;

/* renamed from: H5.i */
/* loaded from: classes3.dex */
public final class C1482i extends AbstractC6055s {

    /* renamed from: g */
    public final /* synthetic */ C1483j f5182g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1482i(C1483j c1483j) {
        super(0);
        this.f5182g = c1483j;
    }

    @Override // android.support.v4.media.session.AbstractC6055s
    /* renamed from: H */
    public final void mo3165H() {
        C1483j.f5183v.m3977b("onSkipToNext", new Object[0]);
        C1305h c1305h = this.f5182g.f5197n;
        if (c1305h != null) {
            AbstractC3556s.m6541b();
            if (c1305h.m2776x()) {
                C1305h.m2753y(new C1306i(c1305h, 2));
            } else {
                C1305h.m2752s();
            }
        }
    }

    @Override // android.support.v4.media.session.AbstractC6055s
    /* renamed from: K */
    public final void mo3166K() {
        C1483j.f5183v.m3977b("onSkipToPrevious", new Object[0]);
        C1305h c1305h = this.f5182g.f5197n;
        if (c1305h != null) {
            AbstractC3556s.m6541b();
            if (c1305h.m2776x()) {
                C1305h.m2753y(new C1306i(c1305h, 1));
            } else {
                C1305h.m2752s();
            }
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // android.support.v4.media.session.AbstractC6055s
    /* renamed from: f */
    public final void mo3167f(String str) {
        char c6;
        C1483j.f5183v.m3977b("onCustomAction with action = %s", str);
        switch (str.hashCode()) {
            case -1699820260:
                if (str.equals(MediaIntentReceiver.ACTION_REWIND)) {
                    c6 = 1;
                    break;
                }
                c6 = 65535;
                break;
            case -668151673:
                if (str.equals(MediaIntentReceiver.ACTION_STOP_CASTING)) {
                    c6 = 2;
                    break;
                }
                c6 = 65535;
                break;
            case -124479363:
                if (str.equals(MediaIntentReceiver.ACTION_DISCONNECT)) {
                    c6 = 3;
                    break;
                }
                c6 = 65535;
                break;
            case 1362116196:
                if (str.equals(MediaIntentReceiver.ACTION_FORWARD)) {
                    c6 = 0;
                    break;
                }
                c6 = 65535;
                break;
            default:
                c6 = 65535;
                break;
        }
        C1483j c1483j = this.f5182g;
        if (c6 == 0) {
            long j8 = c1483j.f5188e.f4494o;
            C1305h c1305h = c1483j.f5197n;
            if (c1305h == null) {
                return;
            }
            long min = Math.min(c1305h.m2759f(), Math.max(0L, c1305h.m2754a() + j8));
            C1305h c1305h2 = c1483j.f5197n;
            if (c1305h2 == null) {
                return;
            }
            C0889q c0889q = new C0889q(min);
            AbstractC3556s.m6541b();
            if (c1305h2.m2776x()) {
                C1305h.m2753y(new C1307j(c1305h2, c0889q, 2));
                return;
            } else {
                C1305h.m2752s();
                return;
            }
        }
        if (c6 == 1) {
            long j9 = -c1483j.f5188e.f4494o;
            C1305h c1305h3 = c1483j.f5197n;
            if (c1305h3 == null) {
                return;
            }
            long min2 = Math.min(c1305h3.m2759f(), Math.max(0L, c1305h3.m2754a() + j9));
            C1305h c1305h4 = c1483j.f5197n;
            if (c1305h4 == null) {
                return;
            }
            C0889q c0889q2 = new C0889q(min2);
            AbstractC3556s.m6541b();
            if (c1305h4.m2776x()) {
                C1305h.m2753y(new C1307j(c1305h4, c0889q2, 2));
                return;
            } else {
                C1305h.m2752s();
                return;
            }
        }
        if (c6 == 2) {
            C1100h c1100h = c1483j.f5187d;
            if (c1100h != null) {
                c1100h.m2216b(true);
                return;
            }
            return;
        }
        if (c6 != 3) {
            Intent intent = new Intent(str);
            intent.setComponent(c1483j.f5190g);
            c1483j.f5184a.sendBroadcast(intent);
        } else {
            C1100h c1100h2 = c1483j.f5187d;
            if (c1100h2 != null) {
                c1100h2.m2216b(false);
            }
        }
    }

    @Override // android.support.v4.media.session.AbstractC6055s
    /* renamed from: i */
    public final boolean mo3168i(Intent intent) {
        C1305h c1305h;
        C1483j.f5183v.m3977b("onMediaButtonEvent", new Object[0]);
        KeyEvent keyEvent = (KeyEvent) intent.getParcelableExtra("android.intent.extra.KEY_EVENT");
        if (keyEvent == null) {
            return true;
        }
        if ((keyEvent.getKeyCode() != 127 && keyEvent.getKeyCode() != 126) || (c1305h = this.f5182g.f5197n) == null) {
            return true;
        }
        c1305h.m2769p();
        return true;
    }

    @Override // android.support.v4.media.session.AbstractC6055s
    /* renamed from: k */
    public final void mo3169k() {
        C1483j.f5183v.m3977b("onPause", new Object[0]);
        C1305h c1305h = this.f5182g.f5197n;
        if (c1305h != null) {
            c1305h.m2769p();
        }
    }

    @Override // android.support.v4.media.session.AbstractC6055s
    /* renamed from: n */
    public final void mo3170n() {
        C1483j.f5183v.m3977b("onPlay", new Object[0]);
        C1305h c1305h = this.f5182g.f5197n;
        if (c1305h != null) {
            c1305h.m2769p();
        }
    }

    @Override // android.support.v4.media.session.AbstractC6055s
    /* renamed from: z */
    public final void mo3171z(long j8) {
        C1483j.f5183v.m3977b("onSeekTo %d", Long.valueOf(j8));
        C1305h c1305h = this.f5182g.f5197n;
        if (c1305h == null) {
            return;
        }
        C0889q c0889q = new C0889q(j8);
        AbstractC3556s.m6541b();
        if (c1305h.m2776x()) {
            C1305h.m2753y(new C1307j(c1305h, c0889q, 2));
        } else {
            C1305h.m2752s();
        }
    }
}
