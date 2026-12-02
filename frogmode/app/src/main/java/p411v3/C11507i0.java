package p411v3;

import android.content.Context;
import android.graphics.BitmapFactory;
import android.graphics.ColorSpace;
import android.media.metrics.EditingEndedEvent;
import android.media.metrics.EditingSession;
import android.media.metrics.LogSessionId;
import android.media.metrics.MediaMetricsManager;
import android.os.Build;
import android.os.Looper;
import android.os.SystemClock;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import org.chromium.net.C10375b;
import p129P.AbstractC3489c;
import p134P5.C3540c;
import p172U1.AbstractC4663N;
import p172U1.C4679c;
import p172U1.C4693j;
import p172U1.C4724y0;
import p176U5.C4803b;
import p199X1.AbstractC5617G;
import p199X1.AbstractC5622e;
import p199X1.C5612B;
import p199X1.C5614D;
import p199X1.C5637t;
import p225a2.C5885i;
import p270f2.AbstractC7128h;
import p270f2.C7154x;
import p288h2.AbstractC7550k;
import p301i6.AbstractC8318Q;
import p301i6.C8315N;
import p301i6.C8354n0;
import p335m2.RunnableC10124e;
import p339m6.C10169I;
import p339m6.InterfaceExecutorServiceC10168H;
import p339m6.ScheduledExecutorServiceC10172L;
import p358p.C10450g1;
import p362p3.C10592f;
import p379r2.AbstractC10749a;
import p388s3.InterfaceC10876a;
import p395t2.AbstractC10980c;
import p396t3.C11053Y0;
import p403u3.C11272S;

/* renamed from: v3.i0 */
/* loaded from: classes3.dex */
public final class C11507i0 {

    /* renamed from: A */
    public static final long f48920A;

    /* renamed from: a */
    public final Context f48921a;

    /* renamed from: b */
    public final C11501f0 f48922b;

    /* renamed from: c */
    public final C8354n0 f48923c;

    /* renamed from: d */
    public final boolean f48924d;

    /* renamed from: e */
    public final long f48925e;

    /* renamed from: f */
    public final int f48926f;

    /* renamed from: g */
    public final C5637t f48927g;

    /* renamed from: h */
    public final InterfaceC11492b f48928h;

    /* renamed from: i */
    public final C11498e f48929i;

    /* renamed from: j */
    public final C7154x f48930j;

    /* renamed from: k */
    public final C11528t f48931k;

    /* renamed from: l */
    public final InterfaceC10876a f48932l;

    /* renamed from: m */
    public final Looper f48933m;

    /* renamed from: n */
    public final C4693j f48934n;

    /* renamed from: o */
    public final C5612B f48935o;

    /* renamed from: p */
    public final C5614D f48936p;

    /* renamed from: r */
    public final C10592f f48938r;

    /* renamed from: s */
    public final C4803b f48939s;

    /* renamed from: t */
    public C11515m0 f48940t;

    /* renamed from: u */
    public C11487X f48941u;

    /* renamed from: v */
    public C11512l f48942v;

    /* renamed from: w */
    public String f48943w;

    /* renamed from: y */
    public C11468D f48945y;

    /* renamed from: z */
    public C11527s0 f48946z;

    /* renamed from: x */
    public int f48944x = 0;

    /* renamed from: q */
    public final C10375b f48937q = new C10375b(28, this);

    static {
        AbstractC4663N.m7716a("media3.transformer");
        f48920A = AbstractC5617G.m9273R() ? 25000L : 10000L;
    }

    public C11507i0(Context context, C11501f0 c11501f0, C8354n0 c8354n0, boolean z8, long j8, int i8, C5637t c5637t, InterfaceC11492b interfaceC11492b, C11498e c11498e, C7154x c7154x, C11528t c11528t, InterfaceC10876a interfaceC10876a, Looper looper, C4693j c4693j, C5612B c5612b, C4803b c4803b) {
        this.f48921a = context;
        this.f48922b = c11501f0;
        this.f48923c = c8354n0;
        this.f48924d = z8;
        this.f48925e = j8;
        this.f48926f = i8;
        this.f48927g = c5637t;
        this.f48928h = interfaceC11492b;
        this.f48929i = c11498e;
        this.f48930j = c7154x;
        this.f48931k = c11528t;
        this.f48932l = interfaceC10876a;
        this.f48933m = looper;
        this.f48934n = c4693j;
        this.f48935o = c5612b;
        this.f48939s = c4803b;
        this.f48936p = c5612b.m9237a(looper, null);
        C10592f c10592f = new C10592f();
        c10592f.m17115h();
        this.f48938r = c10592f;
    }

    /* renamed from: a */
    public static void m18764a(C11507i0 c11507i0) {
        EditingEndedEvent.Builder finalProgressPercent;
        EditingEndedEvent build;
        EditingSession editingSession;
        c11507i0.m18768e();
        C11480P m17113b = c11507i0.f48938r.m17113b();
        C11526s c11526s = new C11526s(c11507i0, 2, m17113b);
        C5637t c5637t = c11507i0.f48927g;
        c5637t.m9384c(-1, c11526s);
        c5637t.m9383b();
        if (c11507i0.m18765b()) {
            C11468D c11468d = c11507i0.f48945y;
            c11468d.getClass();
            finalProgressPercent = c11468d.m18696a(1).setFinalProgressPercent(100.0f);
            ArrayList m18694c = C11468D.m18694c(m17113b.f48775q);
            for (int i8 = 0; i8 < m18694c.size(); i8++) {
                finalProgressPercent.addInputMediaItemInfo(AbstractC10749a.m17225i(m18694c.get(i8)));
            }
            finalProgressPercent.setOutputMediaItemInfo(C11468D.m18695d(m17113b));
            build = finalProgressPercent.build();
            C11467C c11467c = c11468d.f48707c;
            if (!c11467c.f48700n && (editingSession = c11467c.f48699m) != null) {
                editingSession.reportEditingEndedEvent(build);
                c11467c.f48700n = true;
            }
            try {
                AbstractC10980c.m17937s(c11467c);
            } catch (Exception e3) {
                AbstractC5622e.m9358e("EditingMetricsCollector", "error while closing the metrics reporter", e3);
            }
        }
        c11507i0.f48944x = 0;
    }

    /* renamed from: b */
    public final boolean m18765b() {
        return Build.VERSION.SDK_INT >= 35 && this.f48924d;
    }

    /* renamed from: c */
    public final void m18766c() {
        if (Looper.myLooper() != this.f48933m) {
            throw new IllegalStateException("Transformer is accessed on the wrong thread.");
        }
        C11515m0 c11515m0 = this.f48940t;
        if (c11515m0 == null) {
            m18768e();
            return;
        }
        try {
            c11515m0.m18776a();
            m18768e();
        } finally {
            C4679c c4679c = new C4679c();
            int m18767d = m18767d(c4679c);
            this.f48940t = null;
            if (m18765b()) {
                r1 = m18767d == 2 ? c4679c.f18300a : -1;
                C11468D c11468d = this.f48945y;
                c11468d.getClass();
                c11468d.m18697e(r1);
            }
        }
    }

    /* renamed from: d */
    public final int m18767d(C4679c c4679c) {
        int i8;
        if (Looper.myLooper() != this.f48933m) {
            throw new IllegalStateException("Transformer is accessed on the wrong thread.");
        }
        int i9 = this.f48944x;
        if (i9 == 1 || i9 == 2 || i9 == 3 || i9 == 4) {
            return 3;
        }
        if (i9 == 5 || i9 == 6) {
            return 1;
        }
        C11515m0 c11515m0 = this.f48940t;
        if (c11515m0 == null) {
            return 0;
        }
        synchronized (c11515m0.f48999r) {
            try {
                i8 = c11515m0.f48979B;
                if (i8 == 2) {
                    c4679c.f18300a = c11515m0.f48980C;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return i8;
    }

    /* renamed from: e */
    public final void m18768e() {
        C11527s0 c11527s0 = this.f48946z;
        if (c11527s0 != null) {
            ScheduledFuture scheduledFuture = c11527s0.f49094d;
            scheduledFuture.getClass();
            scheduledFuture.cancel(false);
            c11527s0.f49093c.shutdownNow();
            this.f48946z = null;
        }
    }

    /* renamed from: f */
    public final void m18769f(C11534z c11534z, String str) {
        C11465A c11465a = new C11465A(new C10375b(new C11534z[]{c11534z}));
        C8315N c8315n = new C8315N(4);
        c8315n.m13904a(c11465a);
        c8315n.m13905b(new C11465A[0]);
        C8354n0 m13918i = c8315n.m13918i();
        C11512l c11512l = new C11512l();
        AbstractC3489c.m6488y("The composition must contain at least one EditedMediaItemSequence.", !m13918i.isEmpty());
        c11512l.f48961a = AbstractC8318Q.m13922p(m13918i);
        c11512l.f48962b = C4724y0.f18710d;
        c11512l.f48963c = C11469E.f48708c;
        C11512l m18771a = c11512l.m18771a();
        if (Looper.myLooper() != this.f48933m) {
            throw new IllegalStateException("Transformer is accessed on the wrong thread.");
        }
        long j8 = this.f48925e;
        if (j8 != -9223372036854775807L) {
            C11053Y0 c11053y0 = new C11053Y0(5, this);
            C11527s0 c11527s0 = new C11527s0(j8, c11053y0);
            this.f48946z = c11527s0;
            c11527s0.f49094d = c11527s0.f49093c.schedule(new RunnableC10124e(13, c11053y0), j8, TimeUnit.MILLISECONDS);
        }
        this.f48942v = m18771a;
        this.f48943w = str;
        this.f48938r.m17115h();
        m18770g(m18771a, new C11487X(str, this.f48932l, this.f48937q, 0, null, false), this.f48937q, 0L);
    }

    /* renamed from: g */
    public final void m18770g(C11512l c11512l, C11487X c11487x, C10375b c10375b, long j8) {
        LogSessionId logSessionId;
        InterfaceExecutorServiceC10168H scheduledExecutorServiceC10172L;
        ColorSpace colorSpace;
        EditingSession createEditingSession;
        ColorSpace.Named unused;
        BitmapFactory.Options options = null;
        AbstractC3489c.m6425E("There is already an export in progress.", this.f48940t == null);
        C11501f0 c11501f0 = this.f48922b;
        c11512l.getClass();
        if (m18765b()) {
            String str = this.f48932l instanceof C11531w ? C11532x.f49103n : null;
            C4803b c4803b = this.f48939s;
            c4803b.getClass();
            C11467C c11467c = new C11467C();
            MediaMetricsManager m13093b = AbstractC7550k.m13093b(c4803b.f19059m.getSystemService("media_metrics"));
            if (m13093b != null) {
                createEditingSession = m13093b.createEditingSession();
                c11467c.f48699m = createEditingSession;
            }
            EditingSession editingSession = c11467c.f48699m;
            logSessionId = editingSession != null ? editingSession.getSessionId() : null;
            this.f48945y = new C11468D(c11467c, str);
        } else {
            logSessionId = null;
        }
        C5637t c5637t = this.f48927g;
        C5614D c5614d = this.f48936p;
        C3540c c3540c = new C3540c();
        c3540c.f12843m = c11512l;
        c3540c.f12844n = c5637t;
        c3540c.f12845o = c5614d;
        c3540c.f12846p = c11501f0;
        c3540c.f12848r = c11501f0;
        c3540c.f12847q = new AtomicInteger();
        InterfaceC11492b interfaceC11492b = this.f48928h;
        InterfaceC11492b interfaceC11492b2 = interfaceC11492b;
        if (interfaceC11492b == null) {
            Context context = this.f48921a;
            C11522q c11522q = new C11522q(new C11522q(context));
            C5612B c5612b = this.f48935o;
            C10450g1 c10450g1 = new C10450g1();
            c10450g1.f44468m = context.getApplicationContext();
            c10450g1.f44469n = c11522q;
            c10450g1.f44470o = c5612b;
            c10450g1.f44472q = logSessionId;
            if (Build.VERSION.SDK_INT >= 26) {
                options = new BitmapFactory.Options();
                unused = ColorSpace.Named.SRGB;
                colorSpace = ColorSpace.get(ColorSpace.Named.SRGB);
                options.inPreferredColorSpace = colorSpace;
            }
            ExecutorService newSingleThreadExecutor = Executors.newSingleThreadExecutor();
            if (newSingleThreadExecutor instanceof InterfaceExecutorServiceC10168H) {
                scheduledExecutorServiceC10172L = (InterfaceExecutorServiceC10168H) newSingleThreadExecutor;
            } else {
                scheduledExecutorServiceC10172L = newSingleThreadExecutor instanceof ScheduledExecutorService ? new ScheduledExecutorServiceC10172L((ScheduledExecutorService) newSingleThreadExecutor) : new C10169I(newSingleThreadExecutor);
            }
            c10450g1.f44471p = new C5885i(scheduledExecutorServiceC10172L, new C11272S(context, 22), options, 4096);
            interfaceC11492b2 = c10450g1;
        }
        InterfaceC11492b interfaceC11492b3 = interfaceC11492b2;
        LinkedHashMap linkedHashMap = AbstractC7128h.f28685a;
        synchronized (AbstractC7128h.class) {
            AbstractC7128h.f28685a.clear();
            SystemClock.elapsedRealtime();
        }
        C11515m0 c11515m0 = new C11515m0(this.f48921a, c11512l, c11501f0, interfaceC11492b3, this.f48929i, this.f48930j, this.f48931k, this.f48923c, this.f48926f, c11487x, c10375b, c3540c, this.f48936p, this.f48934n, this.f48935o, j8, logSessionId, false);
        this.f48940t = c11515m0;
        c11515m0.m18780e();
    }
}
