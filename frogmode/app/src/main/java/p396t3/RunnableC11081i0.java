package p396t3;

import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.PorterDuff;
import android.os.Build;
import android.os.Handler;
import androidx.core.graphics.drawable.IconCompat;
import com.frogmode.skeleton.R;
import com.google.android.gms.internal.cast.AbstractC6577C;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import org.chromium.net.C10375b;
import p026D.C0482E;
import p055G2.ExecutorC1233r;
import p112N.C3113J;
import p129P.AbstractC3489c;
import p147R1.C3751c;
import p172U1.C4665P;
import p172U1.C4676a0;
import p172U1.InterfaceC4684e0;
import p199X1.AbstractC5617G;
import p199X1.AbstractC5622e;
import p246c3.C6483m;
import p279g2.C7472y;
import p279g2.RunnableC7474z;
import p301i6.AbstractC8312K;
import p301i6.AbstractC8318Q;
import p301i6.AbstractC8367u;
import p301i6.C8315N;
import p301i6.C8354n0;
import p304j$.util.Objects;
import p307j1.C8897i;
import p307j1.C8899k;
import p330l6.C10059a;
import p339m6.InterfaceFutureC10167G;
import p339m6.RunnableC10201z;
import p359p0.AbstractC10496D;
import p403u3.C11274U;

/* renamed from: t3.i0 */
/* loaded from: classes3.dex */
public final /* synthetic */ class RunnableC11081i0 implements Runnable {

    /* renamed from: m */
    public final /* synthetic */ int f47101m;

    /* renamed from: n */
    public final /* synthetic */ boolean f47102n;

    /* renamed from: o */
    public final /* synthetic */ Object f47103o;

    /* renamed from: p */
    public final /* synthetic */ Object f47104p;

    /* renamed from: q */
    public final /* synthetic */ Object f47105q;

    /* renamed from: r */
    public final /* synthetic */ Object f47106r;

    public /* synthetic */ RunnableC11081i0(int i8, Object obj, Object obj2, Object obj3, Object obj4, boolean z8) {
        this.f47101m = i8;
        this.f47103o = obj;
        this.f47104p = obj2;
        this.f47105q = obj3;
        this.f47106r = obj4;
        this.f47102n = z8;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i8;
        Notification notification;
        C6483m c6483m;
        C11008B0 c11008b0;
        C7472y c7472y;
        C6483m c6483m2;
        int[] iArr;
        C11008B0 c11008b02;
        int i9;
        NotificationChannel notificationChannel;
        Object obj = this.f47104p;
        Object obj2 = this.f47103o;
        Object obj3 = this.f47106r;
        Object obj4 = this.f47105q;
        switch (this.f47101m) {
            case 0:
                C11096n0 c11096n0 = (C11096n0) obj2;
                C6483m c6483m3 = c11096n0.f47239t;
                C7472y c7472y2 = (C7472y) obj3;
                C11120v0 c11120v0 = (C11120v0) obj;
                AbstractC8318Q abstractC8318Q = (AbstractC8318Q) obj4;
                C0482E c0482e = c11096n0.f47233n;
                int i10 = Build.VERSION.SDK_INT;
                Context context = (Context) c6483m3.f26160o;
                if (i10 >= 26) {
                    NotificationManager notificationManager = (NotificationManager) c6483m3.f26161p;
                    notificationChannel = notificationManager.getNotificationChannel("default_channel_id");
                    if (notificationChannel == null) {
                        NotificationChannel m16845f = AbstractC10496D.m16845f(context.getString(R.string.default_notification_channel_name));
                        if (i10 <= 27) {
                            m16845f.setShowBadge(false);
                        }
                        notificationManager.createNotificationChannel(m16845f);
                    }
                }
                AbstractC8367u.m13979g(4, "initialCapacity");
                Object[] objArr = new Object[4];
                int i11 = 0;
                for (int i12 = 0; i12 < abstractC8318Q.size(); i12++) {
                    C11059b c11059b = (C11059b) abstractC8318Q.get(i12);
                    C11112s1 c11112s1 = c11059b.f47021a;
                    if (c11112s1 != null && c11112s1.f47302a == 0 && c11059b.f47029i) {
                        C11059b c11059b2 = (C11059b) abstractC8318Q.get(i12);
                        c11059b2.getClass();
                        int i13 = i11 + 1;
                        int m13903g = AbstractC8312K.m13903g(objArr.length, i13);
                        if (m13903g > objArr.length) {
                            objArr = Arrays.copyOf(objArr, m13903g);
                        }
                        objArr[i11] = c11059b2;
                        i11 = i13;
                    }
                }
                InterfaceC4684e0 m18377d = c11120v0.m18377d();
                C8899k c8899k = new C8899k(context, "default_channel_id");
                ArrayList arrayList = c8899k.f37211b;
                Notification notification2 = c8899k.f37235z;
                C3751c c3751c = new C3751c(c11120v0);
                C4676a0 mo6092B = m18377d.mo6092B();
                C8354n0 m13920n = AbstractC8318Q.m13920n(i11, objArr);
                C11008B0 c11008b03 = c11120v0.f47328a;
                boolean m9297h0 = AbstractC5617G.m9297h0(m18377d, c11008b03.f46803p);
                C8354n0 m18189e = C11059b.m18189e(m13920n, true, true);
                boolean m18186a = C11059b.m18186a(2, m18189e);
                boolean m18186a2 = C11059b.m18186a(3, m18189e);
                C8315N c8315n = new C8315N(4);
                if (m18186a) {
                    c8315n.m13904a(((C11059b) m18189e.get(0)).m18191b(C10059a.m16018b(2)));
                    i8 = 1;
                } else {
                    if (mo6092B.f18287a.m7798a(7, 6)) {
                        C11056a c11056a = new C11056a(57413);
                        c11056a.m18174d(6);
                        c11056a.f46997f = context.getString(R.string.media3_controls_seek_to_previous_description);
                        c8315n.m13904a(c11056a.m18171a());
                    }
                    i8 = 0;
                }
                if (!mo6092B.m7755a(1)) {
                    notification = notification2;
                } else if (m9297h0) {
                    notification = notification2;
                    C11056a c11056a2 = new C11056a(57399);
                    c11056a2.m18174d(1);
                    c11056a2.f46997f = context.getString(R.string.media3_controls_play_description);
                    c8315n.m13904a(c11056a2.m18171a());
                } else {
                    notification = notification2;
                    C11056a c11056a3 = new C11056a(57396);
                    c11056a3.m18174d(1);
                    c11056a3.f46997f = context.getString(R.string.media3_controls_pause_description);
                    c8315n.m13904a(c11056a3.m18171a());
                }
                if (m18186a2) {
                    c8315n.m13904a(((C11059b) m18189e.get(i8)).m18191b(C10059a.m16018b(3)));
                    i8++;
                } else if (mo6092B.f18287a.m7798a(9, 8)) {
                    C11056a c11056a4 = new C11056a(57412);
                    c11056a4.m18174d(8);
                    c11056a4.f46997f = context.getString(R.string.media3_controls_seek_to_next_description);
                    c8315n.m13904a(c11056a4.m18171a());
                }
                while (i8 < m18189e.f35982p) {
                    c8315n.m13904a(((C11059b) m18189e.get(i8)).m18191b(C10059a.m16018b(6)));
                    i8++;
                }
                C8354n0 m13918i = c8315n.m13918i();
                int[] iArr2 = new int[3];
                int[] iArr3 = new int[3];
                Arrays.fill(iArr2, -1);
                Arrays.fill(iArr3, -1);
                int i14 = 0;
                boolean z8 = false;
                while (true) {
                    if (i14 >= m13918i.f35982p) {
                        C7472y c7472y3 = c7472y2;
                        C6483m c6483m4 = c6483m3;
                        int[] iArr4 = iArr3;
                        C11008B0 c11008b04 = c11008b03;
                        if (!z8) {
                            int i15 = 0;
                            int i16 = 0;
                            for (int i17 = 3; i15 < i17; i17 = 3) {
                                int i18 = iArr4[i15];
                                if (i18 != -1) {
                                    iArr2[i16] = i18;
                                    i16++;
                                }
                                i15++;
                            }
                        }
                        int i19 = 0;
                        while (true) {
                            if (i19 < 3) {
                                if (iArr2[i19] == -1) {
                                    iArr2 = Arrays.copyOf(iArr2, i19);
                                } else {
                                    i19++;
                                }
                            }
                        }
                        c3751c.f13563d = iArr2;
                        if (m18377d.mo5680Q0(18)) {
                            C4665P mo5664I0 = m18377d.mo5664I0();
                            c8899k.f37214e = C8899k.m14789c(mo5664I0.f18209a);
                            c8899k.m14795g(mo5664I0.f18210b);
                            c11008b0 = c11008b04;
                            InterfaceFutureC10167G mo1253z = c11008b0.f46800m.mo1253z(mo5664I0);
                            c6483m = c6483m4;
                            if (mo1253z != null) {
                                C3113J c3113j = (C3113J) c6483m.f26162q;
                                if (c3113j != null) {
                                    c3113j.f11144n = true;
                                }
                                if (mo1253z.isDone()) {
                                    try {
                                        c8899k.m14800l((Bitmap) AbstractC6577C.m11691D(mo1253z));
                                    } catch (CancellationException | ExecutionException e3) {
                                        AbstractC5622e.m9364k("NotificationProvider", "Failed to load bitmap: " + e3.getMessage());
                                    }
                                } else {
                                    C3113J c3113j2 = new C3113J(c8899k, c7472y3);
                                    c6483m.f26162q = c3113j2;
                                    Handler handler = c11008b0.f46799l;
                                    Objects.requireNonNull(handler);
                                    mo1253z.mo11832c(new RunnableC10201z(mo1253z, 0, c3113j2), new ExecutorC1233r(1, handler));
                                }
                            }
                        } else {
                            c6483m = c6483m4;
                            c11008b0 = c11008b04;
                        }
                        long currentTimeMillis = (!m18377d.mo5673N() || m18377d.mo5732r() || m18377d.mo5682R0() || m18377d.mo5718k().f18258a != 1.0f) ? -9223372036854775807L : System.currentTimeMillis() - m18377d.mo5744x();
                        boolean z9 = currentTimeMillis != -9223372036854775807L;
                        if (!z9) {
                            currentTimeMillis = 0;
                        }
                        Notification notification3 = notification;
                        notification3.when = currentTimeMillis;
                        c8899k.f37220k = z9;
                        c8899k.f37221l = z9;
                        int i20 = Build.VERSION.SDK_INT;
                        if (i20 >= 31) {
                            c8899k.f37233x = 1;
                        }
                        c8899k.f37216g = c11008b0.f46808u;
                        notification3.deleteIntent = PendingIntent.getService((AbstractServiceC11034O0) c0482e.f1711o, 86, c0482e.m1223A(c11120v0, 86).putExtra("androidx.media3.session.NOTIFICATION_DISMISSED_EVENT_KEY", true), i20 >= 23 ? 67108864 : 0);
                        c8899k.m14797i(8, true);
                        notification3.icon = c6483m.f26159n;
                        c8899k.m14807s(c3751c);
                        c8899k.f37231v = 1;
                        c8899k.m14797i(2, false);
                        c8899k.f37226q = "media3_group_key";
                        c11096n0.f47236q.execute(new RunnableC7474z(c11096n0, c11120v0, new C10375b(c8899k.m14791b()), this.f47102n));
                        return;
                    }
                    C11059b c11059b3 = (C11059b) m13918i.get(i14);
                    C11112s1 c11112s12 = c11059b3.f47021a;
                    C8354n0 c8354n0 = m13918i;
                    CharSequence charSequence = c11059b3.f47026f;
                    Context context2 = context;
                    int i21 = c11059b3.f47024d;
                    if (c11112s12 != null) {
                        c0482e.getClass();
                        iArr = iArr3;
                        AbstractC3489c.m6489z(c11112s12.f47302a == 0);
                        i9 = i14;
                        AbstractServiceC11034O0 abstractServiceC11034O0 = (AbstractServiceC11034O0) c0482e.f1711o;
                        PorterDuff.Mode mode = IconCompat.f24572k;
                        c7472y = c7472y2;
                        c6483m2 = c6483m3;
                        IconCompat m10289b = IconCompat.m10289b(abstractServiceC11034O0.getResources(), abstractServiceC11034O0.getPackageName(), i21);
                        Intent intent = new Intent("androidx.media3.session.CUSTOM_NOTIFICATION_ACTION");
                        intent.setData(c11008b03.f46789b);
                        c11008b02 = c11008b03;
                        intent.setComponent(new ComponentName(abstractServiceC11034O0, abstractServiceC11034O0.getClass()));
                        intent.putExtra("androidx.media3.session.EXTRAS_KEY_CUSTOM_NOTIFICATION_ACTION", c11112s12.f47303b);
                        intent.putExtra("androidx.media3.session.EXTRAS_KEY_CUSTOM_NOTIFICATION_ACTION_EXTRAS", c11112s12.f47304c);
                        int i22 = c0482e.f1710n + 1;
                        c0482e.f1710n = i22;
                        arrayList.add(new C8897i(m10289b, charSequence, PendingIntent.getService(abstractServiceC11034O0, i22, intent, (Build.VERSION.SDK_INT < 23 ? 0 : 67108864) | 134217728)));
                    } else {
                        c7472y = c7472y2;
                        c6483m2 = c6483m3;
                        iArr = iArr3;
                        c11008b02 = c11008b03;
                        i9 = i14;
                        int i23 = c11059b3.f47022b;
                        AbstractC3489c.m6426F(i23 != -1);
                        PorterDuff.Mode mode2 = IconCompat.f24572k;
                        context2.getClass();
                        IconCompat m10289b2 = IconCompat.m10289b(context2.getResources(), context2.getPackageName(), i21);
                        c0482e.getClass();
                        long j8 = i23;
                        int i24 = (j8 == 8 || j8 == 9) ? 87 : (j8 == 6 || j8 == 7) ? 88 : j8 == 3 ? 86 : j8 == 12 ? 90 : j8 == 11 ? 89 : j8 == 1 ? 85 : 0;
                        Intent m1223A = c0482e.m1223A(c11120v0, i24);
                        int i25 = Build.VERSION.SDK_INT;
                        AbstractServiceC11034O0 abstractServiceC11034O02 = (AbstractServiceC11034O0) c0482e.f1711o;
                        arrayList.add(new C8897i(m10289b2, charSequence, (i25 < 26 || j8 != 1 || c11120v0.m18377d().mo5653D()) ? PendingIntent.getService(abstractServiceC11034O02, i24, m1223A, i25 >= 23 ? 67108864 : 0) : PendingIntent.getForegroundService(abstractServiceC11034O02, i24, m1223A, 67108864)));
                    }
                    int i26 = c11059b3.f47027g.getInt("androidx.media3.session.command.COMPACT_VIEW_INDEX", -1);
                    if (i26 < 0 || i26 >= 3) {
                        C10059a c10059a = c11059b3.f47028h;
                        if (c10059a.m16019a(0) == 2) {
                            iArr[0] = i9;
                        } else if (c10059a.m16019a(0) == 1) {
                            iArr[1] = i9;
                        } else if (c10059a.m16019a(0) == 3) {
                            iArr[2] = i9;
                        }
                    } else {
                        iArr2[i26] = i9;
                        z8 = true;
                    }
                    i14 = i9 + 1;
                    m13918i = c8354n0;
                    context = context2;
                    iArr3 = iArr;
                    c7472y2 = c7472y;
                    c6483m3 = c6483m2;
                    c11008b03 = c11008b02;
                }
                break;
            default:
                C11274U c11274u = (C11274U) obj4;
                C11077h c11077h = (C11077h) obj3;
                boolean z10 = this.f47102n;
                BinderC11032N0 binderC11032N0 = (BinderC11032N0) obj2;
                InterfaceC11089l interfaceC11089l = (InterfaceC11089l) obj;
                binderC11032N0.f46901g.remove(interfaceC11089l);
                try {
                    try {
                        AbstractServiceC11034O0 abstractServiceC11034O03 = (AbstractServiceC11034O0) binderC11032N0.f46899e.get();
                        if (abstractServiceC11034O03 != null) {
                            int i27 = c11077h.f47086a;
                            int i28 = c11077h.f47087b;
                            C11114t0 c11114t0 = new C11114t0(c11274u, i27, i28, z10, new C11070e1(interfaceC11089l, i28), c11077h.f47090e);
                            C11120v0 mo11589e = abstractServiceC11034O03.mo11589e(c11114t0);
                            if (mo11589e != null) {
                                abstractServiceC11034O03.m18033a(mo11589e);
                                mo11589e.f47328a.f46794g.m18251W(interfaceC11089l, c11114t0);
                                return;
                            }
                        }
                    } catch (Exception e8) {
                        AbstractC5622e.m9365l("MSessionService", "Failed to add a session to session service", e8);
                    }
                    return;
                } finally {
                    AbstractC11085j1.m18292g(interfaceC11089l);
                }
        }
    }
}
