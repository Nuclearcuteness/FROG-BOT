package p192W3;

import android.content.Context;
import android.content.Intent;
import android.os.Handler;
import android.os.PowerManager;
import androidx.work.impl.background.systemalarm.SystemAlarmService;
import p008B.AbstractC0203L;
import p047F3.ExecutorC1083v;
import p137Q0.C3636q;
import p166T3.C4521v;
import p174U3.C4749k;
import p188W.C5144k0;
import p210Y3.AbstractC5746c;
import p210Y3.AbstractC5757n;
import p210Y3.C5744a;
import p210Y3.InterfaceC5752i;
import p247c4.C6503l;
import p247c4.C6507p;
import p247c4.C6510s;
import p256d4.AbstractC6846m;
import p256d4.C6854u;
import p256d4.InterfaceC6852s;
import p256d4.RunnableC6853t;
import p263e4.ExecutorC6943a;
import p293h7.AbstractC7719z;
import p293h7.C7636F0;

/* renamed from: W3.f */
/* loaded from: classes3.dex */
public final class C5242f implements InterfaceC5752i, InterfaceC6852s {

    /* renamed from: A */
    public static final String f21101A = C4521v.m7576g("DelayMetCommandHandler");

    /* renamed from: m */
    public final Context f21102m;

    /* renamed from: n */
    public final int f21103n;

    /* renamed from: o */
    public final C6503l f21104o;

    /* renamed from: p */
    public final C5245i f21105p;

    /* renamed from: q */
    public final C5144k0 f21106q;

    /* renamed from: r */
    public final Object f21107r;

    /* renamed from: s */
    public int f21108s;

    /* renamed from: t */
    public final ExecutorC1083v f21109t;

    /* renamed from: u */
    public final ExecutorC6943a f21110u;

    /* renamed from: v */
    public PowerManager.WakeLock f21111v;

    /* renamed from: w */
    public boolean f21112w;

    /* renamed from: x */
    public final C4749k f21113x;

    /* renamed from: y */
    public final AbstractC7719z f21114y;

    /* renamed from: z */
    public volatile C7636F0 f21115z;

    public C5242f(Context context, int i8, C5245i c5245i, C4749k c4749k) {
        this.f21102m = context;
        this.f21103n = i8;
        this.f21105p = c5245i;
        this.f21104o = c4749k.f18792a;
        this.f21113x = c4749k;
        C3636q c3636q = c5245i.f21127q.f18827j;
        C6507p c6507p = c5245i.f21124n;
        this.f21109t = (ExecutorC1083v) c6507p.f26249a;
        this.f21110u = (ExecutorC6943a) c6507p.f26252d;
        this.f21114y = (AbstractC7719z) c6507p.f26250b;
        this.f21106q = new C5144k0(c3636q);
        this.f21112w = false;
        this.f21108s = 0;
        this.f21107r = new Object();
    }

    /* renamed from: b */
    public static void m8732b(C5242f c5242f) {
        C6503l c6503l = c5242f.f21104o;
        String str = c6503l.f26241a;
        int i8 = c5242f.f21108s;
        String str2 = f21101A;
        if (i8 >= 2) {
            C4521v.m7575e().m7577a(str2, "Already stopped work for " + str);
            return;
        }
        c5242f.f21108s = 2;
        C4521v.m7575e().m7577a(str2, "Stopping work for WorkSpec " + str);
        Context context = c5242f.f21102m;
        Intent intent = new Intent(context, (Class<?>) SystemAlarmService.class);
        intent.setAction("ACTION_STOP_WORK");
        C5238b.m8729f(intent, c6503l);
        C5245i c5245i = c5242f.f21105p;
        int i9 = c5242f.f21103n;
        RunnableC5244h runnableC5244h = new RunnableC5244h(c5245i, intent, i9, 0);
        ExecutorC6943a executorC6943a = c5242f.f21110u;
        executorC6943a.execute(runnableC5244h);
        if (!c5245i.f21126p.m7837f(c6503l.f26241a)) {
            C4521v.m7575e().m7577a(str2, "Processor does not have WorkSpec " + str + ". No need to reschedule");
            return;
        }
        C4521v.m7575e().m7577a(str2, "WorkSpec " + str + " needs to be rescheduled");
        Intent intent2 = new Intent(context, (Class<?>) SystemAlarmService.class);
        intent2.setAction("ACTION_SCHEDULE_WORK");
        C5238b.m8729f(intent2, c6503l);
        executorC6943a.execute(new RunnableC5244h(c5245i, intent2, i9, 0));
    }

    /* renamed from: c */
    public static void m8733c(C5242f c5242f) {
        if (c5242f.f21108s != 0) {
            C4521v.m7575e().m7577a(f21101A, "Already started work for " + c5242f.f21104o);
            return;
        }
        c5242f.f21108s = 1;
        C4521v.m7575e().m7577a(f21101A, "onAllConstraintsMet for " + c5242f.f21104o);
        if (!c5242f.f21105p.f21126p.m7839h(c5242f.f21113x, null)) {
            c5242f.m8734d();
            return;
        }
        C6854u c6854u = c5242f.f21105p.f21125o;
        C6503l c6503l = c5242f.f21104o;
        synchronized (c6854u.f27411d) {
            C4521v.m7575e().m7577a(C6854u.f27407e, "Starting timer for " + c6503l);
            c6854u.m12167a(c6503l);
            RunnableC6853t runnableC6853t = new RunnableC6853t(c6854u, c6503l);
            c6854u.f27409b.put(c6503l, runnableC6853t);
            c6854u.f27410c.put(c6503l, c5242f);
            ((Handler) c6854u.f27408a.f990n).postDelayed(runnableC6853t, 600000L);
        }
    }

    @Override // p210Y3.InterfaceC5752i
    /* renamed from: a */
    public final void mo8153a(C6510s c6510s, AbstractC5746c abstractC5746c) {
        boolean z8 = abstractC5746c instanceof C5744a;
        ExecutorC1083v executorC1083v = this.f21109t;
        if (z8) {
            executorC1083v.execute(new RunnableC5241e(this, 1));
        } else {
            executorC1083v.execute(new RunnableC5241e(this, 0));
        }
    }

    /* renamed from: d */
    public final void m8734d() {
        synchronized (this.f21107r) {
            try {
                if (this.f21115z != null) {
                    this.f21115z.mo13203c(null);
                }
                this.f21105p.f21125o.m12167a(this.f21104o);
                PowerManager.WakeLock wakeLock = this.f21111v;
                if (wakeLock != null && wakeLock.isHeld()) {
                    C4521v.m7575e().m7577a(f21101A, "Releasing wakelock " + this.f21111v + "for WorkSpec " + this.f21104o);
                    this.f21111v.release();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* renamed from: e */
    public final void m8735e() {
        String str = this.f21104o.f26241a;
        Context context = this.f21102m;
        StringBuilder m518s = AbstractC0203L.m518s(str, " (");
        m518s.append(this.f21103n);
        m518s.append(")");
        this.f21111v = AbstractC6846m.m12166a(context, m518s.toString());
        C4521v m7575e = C4521v.m7575e();
        String str2 = f21101A;
        m7575e.m7577a(str2, "Acquiring wakelock " + this.f21111v + "for WorkSpec " + str);
        this.f21111v.acquire();
        C6510s m11448j = this.f21105p.f21127q.f18820c.mo10831v().m11448j(str);
        if (m11448j == null) {
            this.f21109t.execute(new RunnableC5241e(this, 0));
            return;
        }
        boolean m11394c = m11448j.m11394c();
        this.f21112w = m11394c;
        if (m11394c) {
            this.f21115z = AbstractC5757n.m9552a(this.f21106q, m11448j, this.f21114y, this);
        } else {
            C4521v.m7575e().m7577a(str2, "No constraints for ".concat(str));
            this.f21109t.execute(new RunnableC5241e(this, 1));
        }
    }

    /* renamed from: f */
    public final void m8736f(boolean z8) {
        C4521v m7575e = C4521v.m7575e();
        StringBuilder sb = new StringBuilder("onExecuted ");
        C6503l c6503l = this.f21104o;
        sb.append(c6503l);
        sb.append(", ");
        sb.append(z8);
        m7575e.m7577a(f21101A, sb.toString());
        m8734d();
        int i8 = this.f21103n;
        C5245i c5245i = this.f21105p;
        ExecutorC6943a executorC6943a = this.f21110u;
        Context context = this.f21102m;
        if (z8) {
            Intent intent = new Intent(context, (Class<?>) SystemAlarmService.class);
            intent.setAction("ACTION_SCHEDULE_WORK");
            C5238b.m8729f(intent, c6503l);
            executorC6943a.execute(new RunnableC5244h(c5245i, intent, i8, 0));
        }
        if (this.f21112w) {
            Intent intent2 = new Intent(context, (Class<?>) SystemAlarmService.class);
            intent2.setAction("ACTION_CONSTRAINTS_CHANGED");
            executorC6943a.execute(new RunnableC5244h(c5245i, intent2, i8, 0));
        }
    }
}
