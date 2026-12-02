package com.anilili.playback;

import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import androidx.work.CoroutineWorker;
import androidx.work.WorkerParameters;
import com.anilili.MainActivity;
import com.frogmode.skeleton.R;
import java.util.List;
import p041E6.C0913l;
import p041E6.C0914m;
import p055G2.AbstractC1225j;
import p070I0.AbstractC1573U;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p109M4.C3057n0;
import p111M6.AbstractC3097c;
import p125O4.AbstractC3441r2;
import p125O4.C3355a1;
import p125O4.C3370d1;
import p125O4.C3375e1;
import p125O4.C3467y0;
import p166T3.C4511l;
import p166T3.C4516q;
import p166T3.C4517r;
import p166T3.C4518s;
import p174U3.AbstractC4759u;
import p195W6.AbstractC5444k;
import p195W6.C5456w;
import p195W6.C5457x;
import p307j1.C8899k;
import p322k7.C9528m0;

/* loaded from: classes3.dex */
public final class EpisodeExportWorker extends CoroutineWorker {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EpisodeExportWorker(Context context, WorkerParameters workerParameters) {
        super(context, workerParameters);
        AbstractC5444k.m9028h(context, "context");
        AbstractC5444k.m9028h(workerParameters, "params");
    }

    /* JADX WARN: Can't wrap try/catch for region: R(5:(2:3|(6:5|6|7|(1:(1:(5:11|12|(1:14)(1:18)|15|16)(2:19|20))(2:21|22))(2:28|(2:30|31)(2:32|(2:34|35)(2:36|(2:38|39)(2:40|(2:42|43)(1:44)))))|23|24))|7|(0)(0)|23|24) */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x00fd, code lost:
    
        if (r10 != r1) goto L46;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x00ff, code lost:
    
        return r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x00db, code lost:
    
        if (m10808f(r10, r0) == r1) goto L45;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x0048, code lost:
    
        r10 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x00de, code lost:
    
        p174U3.AbstractC4759u.m7903z(r10);
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:28:0x004b  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0029  */
    /* JADX WARN: Type inference failed for: r2v5 */
    /* JADX WARN: Type inference failed for: r2v7 */
    /* JADX WARN: Type inference failed for: r2v8 */
    @Override // androidx.work.CoroutineWorker
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo10806d(InterfaceC2717d interfaceC2717d) {
        C3370d1 c3370d1;
        String str;
        Object m5985i;
        try {
            if (interfaceC2717d instanceof C3370d1) {
                c3370d1 = (C3370d1) interfaceC2717d;
                int i8 = c3370d1.f12152s;
                if ((i8 & Integer.MIN_VALUE) != 0) {
                    c3370d1.f12152s = i8 - Integer.MIN_VALUE;
                    Object obj = c3370d1.f12150q;
                    Object obj2 = EnumC2975a.f10724m;
                    str = c3370d1.f12152s;
                    Context context = this.f17472a;
                    if (str != 0) {
                        AbstractC4759u.m7881Y(obj);
                        String m7561c = this.f17473b.f25390b.m7561c("download_id");
                        if (m7561c == null) {
                            return new C4516q();
                        }
                        if (((Boolean) ((C9528m0) AbstractC3441r2.f12433b.f40064m).getValue()).booleanValue()) {
                            C3057n0.f11008a.m5415e("Episode export deferred while playing id=".concat(m7561c));
                            return new C4517r();
                        }
                        C3355a1 c3355a1 = C3355a1.f12085a;
                        AbstractC5444k.m9027g(context, "getApplicationContext(...)");
                        C3467y0 c3467y0 = C3467y0.f12539a;
                        Context applicationContext = context.getApplicationContext();
                        AbstractC5444k.m9027g(applicationContext, "getApplicationContext(...)");
                        if (C3355a1.m5977k((List) ((C9528m0) c3467y0.m6270k(applicationContext).f40064m).getValue())) {
                            C3057n0.f11008a.m5415e("Episode export deferred behind running downloads id=".concat(m7561c));
                            return new C4517r();
                        }
                        if (!C3355a1.f12093i.tryAcquire()) {
                            C3057n0.f11008a.m5415e("Episode export deferred behind another export id=".concat(m7561c));
                            return new C4517r();
                        }
                        C4511l m11587g = m11587g(null);
                        c3370d1.f12149p = m7561c;
                        c3370d1.f12152s = 1;
                        str = m7561c;
                    } else {
                        if (str != 1) {
                            if (str != 2) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            AbstractC4759u.m7881Y(obj);
                            m5985i = ((C0914m) obj).f3271m;
                            return !(m5985i instanceof C0913l) ? new C4518s() : new C4516q();
                        }
                        String str2 = c3370d1.f12149p;
                        AbstractC4759u.m7881Y(obj);
                        str = str2;
                    }
                    C5457x c5457x = new C5457x();
                    C5456w c5456w = new C5456w();
                    C3355a1 c3355a12 = C3355a1.f12085a;
                    AbstractC5444k.m9027g(context, "getApplicationContext(...)");
                    C3375e1 c3375e1 = new C3375e1(c5457x, c5456w, this, null);
                    c3370d1.f12149p = null;
                    c3370d1.f12152s = 2;
                    m5985i = c3355a12.m5985i(context, str, c3375e1, c3370d1);
                }
            }
            if (str != 0) {
            }
            C5457x c5457x2 = new C5457x();
            C5456w c5456w2 = new C5456w();
            C3355a1 c3355a122 = C3355a1.f12085a;
            AbstractC5444k.m9027g(context, "getApplicationContext(...)");
            C3375e1 c3375e12 = new C3375e1(c5457x2, c5456w2, this, null);
            c3370d1.f12149p = null;
            c3370d1.f12152s = 2;
            m5985i = c3355a122.m5985i(context, str, c3375e12, c3370d1);
        } finally {
            C3355a1 c3355a13 = C3355a1.f12085a;
            C3355a1.f12093i.release();
        }
        c3370d1 = new C3370d1(this, (AbstractC3097c) interfaceC2717d);
        Object obj3 = c3370d1.f12150q;
        Object obj22 = EnumC2975a.f10724m;
        str = c3370d1.f12152s;
        Context context2 = this.f17472a;
    }

    @Override // androidx.work.CoroutineWorker
    /* renamed from: e */
    public final Object mo10807e() {
        return m11587g(null);
    }

    /* renamed from: g */
    public final C4511l m11587g(Integer num) {
        String string;
        Object systemService;
        NotificationChannel notificationChannel;
        Context context = this.f17472a;
        AbstractC5444k.m9027g(context, "getApplicationContext(...)");
        int i8 = Build.VERSION.SDK_INT;
        if (i8 >= 26) {
            systemService = context.getSystemService((Class<Object>) NotificationManager.class);
            NotificationManager notificationManager = (NotificationManager) systemService;
            if (notificationManager != null) {
                notificationChannel = notificationManager.getNotificationChannel("episode_exports");
                if (notificationChannel == null) {
                    AbstractC1573U.m3464l();
                    NotificationChannel m2527B = AbstractC1225j.m2527B(context.getString(R.string.export_notification_channel_name));
                    m2527B.setDescription(context.getString(R.string.export_notification_channel_description));
                    notificationManager.createNotificationChannel(m2527B);
                }
            }
        }
        C8899k c8899k = new C8899k(context, "episode_exports");
        c8899k.f37235z.icon = R.drawable.ic_notification;
        c8899k.f37214e = C8899k.m14789c(context.getString(R.string.export_notification_title));
        if (num == null || (string = context.getString(R.string.export_notification_progress, Integer.valueOf(num.intValue()))) == null) {
            string = context.getString(R.string.export_notification_preparing);
            AbstractC5444k.m9027g(string, "getString(...)");
        }
        c8899k.f37215f = C8899k.m14789c(string);
        int intValue = num != null ? num.intValue() : 0;
        boolean z8 = num == null;
        c8899k.f37223n = 100;
        c8899k.f37224o = intValue;
        c8899k.f37225p = z8;
        c8899k.m14797i(2, true);
        Intent intent = new Intent(context, (Class<?>) MainActivity.class);
        intent.setFlags(603979776);
        intent.putExtra("com.miruronative.extra.ROUTE", "downloads");
        PendingIntent activity = PendingIntent.getActivity(context, 7301, intent, 201326592);
        AbstractC5444k.m9027g(activity, "getActivity(...)");
        c8899k.f37216g = activity;
        c8899k.f37233x = 1;
        Notification m14791b = c8899k.m14791b();
        AbstractC5444k.m9027g(m14791b, "build(...)");
        return i8 >= 29 ? new C4511l(7301, m14791b, 1) : new C4511l(7301, m14791b, 0);
    }
}
