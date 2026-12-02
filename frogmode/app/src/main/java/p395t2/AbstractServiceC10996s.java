package p395t2;

import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.Service;
import android.content.Context;
import android.content.Intent;
import android.net.ConnectivityManager;
import android.os.Build;
import android.os.Handler;
import android.os.IBinder;
import com.anilili.playback.EpisodeDownloadService;
import com.frogmode.skeleton.R;
import java.util.HashMap;
import java.util.List;
import p060G7.C1340h;
import p070I0.AbstractC1573U;
import p125O4.C3467y0;
import p129P.AbstractC3489c;
import p181V1.AbstractC4878a;
import p195W6.AbstractC5444k;
import p199X1.AbstractC5617G;
import p199X1.AbstractC5622e;
import p227a4.C5911d;
import p270f2.RunnableC7125f0;
import p300i5.C8213r2;
import p418w2.C11722b;
import p418w2.C11723c;
import p418w2.C11725e;

/* renamed from: t2.s */
/* loaded from: classes3.dex */
public abstract class AbstractServiceC10996s extends Service {

    /* renamed from: v */
    public static final HashMap f46736v = new HashMap();

    /* renamed from: m */
    public final C8213r2 f46737m = new C8213r2(this);

    /* renamed from: n */
    public final String f46738n = "episode_downloads";

    /* renamed from: o */
    public final int f46739o = R.string.download_notification_channel_name;

    /* renamed from: p */
    public final int f46740p = R.string.download_notification_channel_description;

    /* renamed from: q */
    public C10995r f46741q;

    /* renamed from: r */
    public int f46742r;

    /* renamed from: s */
    public boolean f46743s;

    /* renamed from: t */
    public boolean f46744t;

    /* renamed from: u */
    public boolean f46745u;

    /* renamed from: a */
    public static void m17976a(AbstractServiceC10996s abstractServiceC10996s, List list) {
        C8213r2 c8213r2 = abstractServiceC10996s.f46737m;
        if (c8213r2 != null) {
            for (int i8 = 0; i8 < list.size(); i8++) {
                int i9 = ((C10979b) list.get(i8)).f46638b;
                if (i9 == 2 || i9 == 5 || i9 == 7) {
                    c8213r2.f35177b = true;
                    c8213r2.m13792a();
                    return;
                }
            }
        }
    }

    /* renamed from: c */
    public static void m17977c(Context context, C10994q c10994q) {
        context.startService(new Intent(context, (Class<?>) EpisodeDownloadService.class).setAction("androidx.media3.exoplayer.downloadService.action.ADD_DOWNLOAD").putExtra("foreground", false).putExtra("download_request", c10994q).putExtra("stop_reason", 0));
    }

    /* renamed from: d */
    public static void m17978d(Context context, String str) {
        context.startService(new Intent(context, (Class<?>) EpisodeDownloadService.class).setAction("androidx.media3.exoplayer.downloadService.action.REMOVE_DOWNLOAD").putExtra("foreground", false).putExtra("content_id", str));
    }

    /* renamed from: e */
    public static void m17979e(int i8, Context context, String str) {
        context.startService(new Intent(context, (Class<?>) EpisodeDownloadService.class).setAction("androidx.media3.exoplayer.downloadService.action.SET_STOP_REASON").putExtra("foreground", false).putExtra("content_id", str).putExtra("stop_reason", i8));
    }

    /* renamed from: b */
    public final void m17980b() {
        C8213r2 c8213r2 = this.f46737m;
        if (c8213r2 != null) {
            c8213r2.f35177b = false;
            ((Handler) c8213r2.f35179d).removeCallbacksAndMessages(null);
        }
        C10995r c10995r = this.f46741q;
        c10995r.getClass();
        if (c10995r.m17975i()) {
            if (Build.VERSION.SDK_INT >= 28 || !this.f46744t) {
                this.f46745u |= stopSelfResult(this.f46742r);
            } else {
                stopSelf();
                this.f46745u = true;
            }
        }
    }

    @Override // android.app.Service
    public final IBinder onBind(Intent intent) {
        throw new UnsupportedOperationException();
    }

    @Override // android.app.Service
    public void onCreate() {
        String str = this.f46738n;
        if (str != null && Build.VERSION.SDK_INT >= 26) {
            NotificationManager notificationManager = (NotificationManager) getSystemService("notification");
            notificationManager.getClass();
            AbstractC1573U.m3464l();
            NotificationChannel m8043c = AbstractC4878a.m8043c(str, getString(this.f46739o));
            int i8 = this.f46740p;
            if (i8 != 0) {
                m8043c.setDescription(getString(i8));
            }
            notificationManager.createNotificationChannel(m8043c);
        }
        Class<?> cls = getClass();
        HashMap hashMap = f46736v;
        C10995r c10995r = (C10995r) hashMap.get(cls);
        if (c10995r == null) {
            boolean z8 = this.f46737m != null;
            C11722b c11722b = (z8 && (Build.VERSION.SDK_INT < 31)) ? new C11722b((EpisodeDownloadService) this) : null;
            C3467y0.f12539a.m6273p((EpisodeDownloadService) this);
            C10989l c10989l = C3467y0.f12562x;
            if (c10989l == null) {
                AbstractC5444k.m9032l("manager");
                throw null;
            }
            c10989l.m17965c(false);
            C10995r c10995r2 = new C10995r(getApplicationContext(), c10989l, z8, c11722b, cls);
            hashMap.put(cls, c10995r2);
            c10995r = c10995r2;
        }
        this.f46741q = c10995r;
        AbstractC3489c.m6426F(c10995r.f46734f == null);
        c10995r.f46734f = this;
        if (c10995r.f46730b.f46706h) {
            AbstractC5617G.m9309o(null).postAtFrontOfQueue(new RunnableC7125f0(c10995r, 20, this));
        }
    }

    @Override // android.app.Service
    public void onDestroy() {
        C10995r c10995r = this.f46741q;
        c10995r.getClass();
        AbstractC3489c.m6426F(c10995r.f46734f == this);
        c10995r.f46734f = null;
        C8213r2 c8213r2 = this.f46737m;
        if (c8213r2 != null) {
            c8213r2.f35177b = false;
            ((Handler) c8213r2.f35179d).removeCallbacksAndMessages(null);
        }
    }

    @Override // android.app.Service
    public final int onStartCommand(Intent intent, int i8, int i9) {
        String str;
        String str2;
        C10989l c10989l;
        HandlerC10986i handlerC10986i;
        C8213r2 c8213r2;
        this.f46742r = i9;
        this.f46744t = false;
        if (intent != null) {
            str = intent.getAction();
            str2 = intent.getStringExtra("content_id");
            this.f46743s |= intent.getBooleanExtra("foreground", false) || "androidx.media3.exoplayer.downloadService.action.RESTART".equals(str);
        } else {
            str = null;
            str2 = null;
        }
        if (str == null) {
            str = "androidx.media3.exoplayer.downloadService.action.INIT";
        }
        C10995r c10995r = this.f46741q;
        c10995r.getClass();
        c10989l = c10995r.f46730b;
        handlerC10986i = c10989l.f46701c;
        switch (str) {
            case "androidx.media3.exoplayer.downloadService.action.SET_STOP_REASON":
                intent.getClass();
                if (!intent.hasExtra("stop_reason")) {
                    AbstractC5622e.m9357d("DownloadService", "Ignored SET_STOP_REASON: Missing stop_reason extra");
                    break;
                } else {
                    c10989l.m17966d(intent.getIntExtra("stop_reason", 0), str2);
                    break;
                }
            case "androidx.media3.exoplayer.downloadService.action.REMOVE_DOWNLOAD":
                if (str2 != null) {
                    c10989l.f46704f++;
                    handlerC10986i.obtainMessage(8, str2).sendToTarget();
                    break;
                } else {
                    AbstractC5622e.m9357d("DownloadService", "Ignored REMOVE_DOWNLOAD: Missing content_id extra");
                    break;
                }
            case "androidx.media3.exoplayer.downloadService.action.RESTART":
            case "androidx.media3.exoplayer.downloadService.action.INIT":
                break;
            case "androidx.media3.exoplayer.downloadService.action.RESUME_DOWNLOADS":
                c10989l.m17965c(false);
                break;
            case "androidx.media3.exoplayer.downloadService.action.REMOVE_ALL_DOWNLOADS":
                c10989l.f46704f++;
                handlerC10986i.obtainMessage(9).sendToTarget();
                break;
            case "androidx.media3.exoplayer.downloadService.action.ADD_DOWNLOAD":
                intent.getClass();
                C10994q c10994q = (C10994q) intent.getParcelableExtra("download_request");
                if (c10994q != null) {
                    int intExtra = intent.getIntExtra("stop_reason", 0);
                    c10989l.f46704f++;
                    handlerC10986i.obtainMessage(7, intExtra, 0, c10994q).sendToTarget();
                    break;
                } else {
                    AbstractC5622e.m9357d("DownloadService", "Ignored ADD_DOWNLOAD: Missing download_request extra");
                    break;
                }
            case "androidx.media3.exoplayer.downloadService.action.SET_REQUIREMENTS":
                intent.getClass();
                C11723c c11723c = (C11723c) intent.getParcelableExtra("requirements");
                if (c11723c != null) {
                    if (!c11723c.equals((C11723c) c10989l.f46712n.f4621d)) {
                        C1340h c1340h = c10989l.f46712n;
                        C5911d c5911d = (C5911d) c1340h.f4623f;
                        c5911d.getClass();
                        Context context = (Context) c1340h.f4619b;
                        context.unregisterReceiver(c5911d);
                        c1340h.f4623f = null;
                        if (Build.VERSION.SDK_INT >= 24 && ((C11725e) c1340h.f4624g) != null) {
                            ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
                            connectivityManager.getClass();
                            C11725e c11725e = (C11725e) c1340h.f4624g;
                            c11725e.getClass();
                            connectivityManager.unregisterNetworkCallback(c11725e);
                            c1340h.f4624g = null;
                        }
                        C1340h c1340h2 = new C1340h(c10989l.f46699a, c10989l.f46702d, c11723c);
                        c10989l.f46712n = c1340h2;
                        c10989l.m17964b(c10989l.f46712n, c1340h2.m2820k());
                        break;
                    }
                } else {
                    AbstractC5622e.m9357d("DownloadService", "Ignored SET_REQUIREMENTS: Missing requirements extra");
                    break;
                }
                break;
            case "androidx.media3.exoplayer.downloadService.action.PAUSE_DOWNLOADS":
                c10989l.m17965c(true);
                break;
            default:
                AbstractC5622e.m9357d("DownloadService", "Ignored unrecognized action: ".concat(str));
                break;
        }
        if (Build.VERSION.SDK_INT >= 26 && this.f46743s && (c8213r2 = this.f46737m) != null && !c8213r2.f35178c) {
            c8213r2.m13792a();
        }
        this.f46745u = false;
        if (c10989l.f46705g == 0 && c10989l.f46704f == 0) {
            m17980b();
        }
        return 1;
    }

    @Override // android.app.Service
    public final void onTaskRemoved(Intent intent) {
        this.f46744t = true;
    }
}
