package p420w4;

import android.app.ActivityManager;
import android.app.ApplicationExitInfo;
import android.os.Build;
import com.anilili.MiruroApp;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.List;
import p041E6.C0900B;
import p041E6.C0911j;
import p041E6.C0914m;
import p050F6.AbstractC1125G;
import p050F6.AbstractC1148q;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p109M4.AbstractC3035c0;
import p109M4.AbstractC3080z;
import p109M4.C3057n0;
import p109M4.C3069t0;
import p111M6.AbstractC3103i;
import p125O4.C3467y0;
import p166T3.C4485A;
import p174U3.AbstractC4759u;
import p174U3.C4757s;
import p186V6.InterfaceC5044e;
import p195W6.AbstractC5444k;
import p287h1.C7537k;
import p293h7.InterfaceC7631D;

/* renamed from: w4.j0 */
/* loaded from: classes3.dex */
public final class C11812j0 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public /* synthetic */ Object f50044q;

    /* renamed from: r */
    public final /* synthetic */ MiruroApp f50045r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C11812j0(MiruroApp miruroApp, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f50045r = miruroApp;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        C11812j0 c11812j0 = (C11812j0) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj);
        C0900B c0900b = C0900B.f3255a;
        c11812j0.mo5p(c0900b);
        return c0900b;
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        C11812j0 c11812j0 = new C11812j0(this.f50045r, interfaceC2717d);
        c11812j0.f50044q = obj;
        return c11812j0;
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        Object m7903z;
        Object m7903z2;
        Throwable th;
        ActivityManager activityManager;
        List historicalProcessExitReasons;
        byte[] processStateSummary;
        Object obj2;
        int reason;
        int status;
        int importance;
        long pss;
        long rss;
        long timestamp;
        String processName;
        int pid;
        String description;
        Object m7903z3;
        Object m7903z4;
        Object m7903z5;
        C0900B c0900b = C0900B.f3255a;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        AbstractC4759u.m7881Y(obj);
        C3057n0 c3057n0 = C3057n0.f11008a;
        MiruroApp miruroApp = this.f50045r;
        try {
            C3057n0.m5402f(c3057n0, "system", "device.profile", AbstractC1125G.m2229h0(C3057n0.m5400c(miruroApp), C3057n0.m5407l(miruroApp)), 8);
            m7903z = c0900b;
        } catch (Throwable th2) {
            m7903z = AbstractC4759u.m7903z(th2);
        }
        Throwable m1988a = C0914m.m1988a(m7903z);
        if (m1988a != null) {
            C3057n0.f11008a.m5419t("device profile unavailable", m1988a);
        }
        C3057n0 c3057n02 = C3057n0.f11008a;
        int i8 = Build.VERSION.SDK_INT;
        if (i8 < 30) {
            C3057n0.m5402f(c3057n02, "process", "exit_history.unavailable", AbstractC1125G.m2225d0(new C0911j("sdk", Integer.valueOf(i8))), 8);
        } else {
            try {
                Object systemService = miruroApp.getSystemService("activity");
                th = null;
                activityManager = systemService instanceof ActivityManager ? (ActivityManager) systemService : null;
            } catch (Throwable th3) {
                m7903z2 = AbstractC4759u.m7903z(th3);
            }
            if (activityManager != null) {
                historicalProcessExitReasons = activityManager.getHistoricalProcessExitReasons(miruroApp.getPackageName(), 0, 5);
                AbstractC5444k.m9027g(historicalProcessExitReasons, "getHistoricalProcessExitReasons(...)");
                if (historicalProcessExitReasons.isEmpty()) {
                    C3057n0.m5402f(c3057n02, "process", "exit_history.empty", null, 12);
                } else {
                    int i9 = 0;
                    for (Object obj3 : historicalProcessExitReasons) {
                        int i10 = i9 + 1;
                        if (i9 < 0) {
                            Throwable th4 = th;
                            AbstractC1148q.m2353p0();
                            throw th4;
                        }
                        ApplicationExitInfo m5338d = AbstractC3035c0.m5338d(obj3);
                        processStateSummary = m5338d.getProcessStateSummary();
                        if (processStateSummary != null) {
                            Charset charset = StandardCharsets.UTF_8;
                            AbstractC5444k.m9027g(charset, "UTF_8");
                            obj2 = AbstractC3080z.m5458b(new String(processStateSummary, charset));
                        } else {
                            obj2 = th;
                        }
                        String m5411q = C3057n0.m5411q(miruroApp, i9, m5338d);
                        reason = m5338d.getReason();
                        C0911j c0911j = new C0911j("reason", C3057n0.m5403g(reason));
                        status = m5338d.getStatus();
                        Throwable th5 = th;
                        C0911j c0911j2 = new C0911j("status", Integer.valueOf(status));
                        importance = m5338d.getImportance();
                        C0911j c0911j3 = new C0911j("importance", Integer.valueOf(importance));
                        pss = m5338d.getPss();
                        C0911j c0911j4 = new C0911j("pssKb", Long.valueOf(pss));
                        rss = m5338d.getRss();
                        C0911j c0911j5 = new C0911j("rssKb", Long.valueOf(rss));
                        timestamp = m5338d.getTimestamp();
                        C0911j c0911j6 = new C0911j("timestampMs", Long.valueOf(timestamp));
                        processName = m5338d.getProcessName();
                        C0911j c0911j7 = new C0911j("process", processName);
                        pid = m5338d.getPid();
                        C0911j c0911j8 = new C0911j("pid", Integer.valueOf(pid));
                        description = m5338d.getDescription();
                        if (description == null) {
                            description = "none";
                        }
                        C0911j c0911j9 = new C0911j("description", description);
                        if (obj2 == null) {
                            obj2 = "none";
                        }
                        C0911j c0911j10 = new C0911j("processState", obj2);
                        if (m5411q == null) {
                            m5411q = "none";
                        }
                        C3057n0.m5402f(c3057n02, "process", "process.previous_exit", AbstractC1125G.m2226e0(c0911j, c0911j2, c0911j3, c0911j4, c0911j5, c0911j6, c0911j7, c0911j8, c0911j9, c0911j10, new C0911j("traceFile", m5411q)), 8);
                        th = th5;
                        i9 = i10;
                    }
                    m7903z2 = c0900b;
                    Throwable m1988a2 = C0914m.m1988a(m7903z2);
                    if (m1988a2 != null) {
                        C3057n0.f11008a.m5419t("previous exit reasons unavailable", m1988a2);
                    }
                }
            }
        }
        try {
            m7903z3 = (C4485A) ((C7537k) C4757s.m7851g(miruroApp).m7852b("diagnostics-upload").f17374a).f31026n.get();
        } catch (Throwable th6) {
            m7903z3 = AbstractC4759u.m7903z(th6);
        }
        Throwable m1988a3 = C0914m.m1988a(m7903z3);
        if (m1988a3 != null) {
            C3057n0.f11008a.m5419t("Legacy diagnostics work cancellation failed", m1988a3);
        }
        C3069t0 c3069t0 = C3069t0.f11055a;
        C3069t0.m5425b(miruroApp);
        try {
            C3467y0.f12539a.m6273p(miruroApp);
            m7903z4 = c0900b;
        } catch (Throwable th7) {
            m7903z4 = AbstractC4759u.m7903z(th7);
        }
        Throwable m1988a4 = C0914m.m1988a(m7903z4);
        if (m1988a4 != null) {
            C3057n0.f11008a.m5419t("EpisodeDownloads initialization failed", m1988a4);
        }
        try {
            m7903z5 = C4757s.m7851g(miruroApp).m7857i();
        } catch (Throwable th8) {
            m7903z5 = AbstractC4759u.m7903z(th8);
        }
        Throwable m1988a5 = C0914m.m1988a(m7903z5);
        if (m1988a5 != null) {
            C3057n0.f11008a.m5419t("WorkManager prune failed", m1988a5);
        }
        return c0900b;
    }
}
