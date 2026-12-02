package p192W3;

import android.content.Context;
import android.content.Intent;
import android.os.Looper;
import android.os.PowerManager;
import android.text.TextUtils;
import androidx.work.impl.background.systemalarm.SystemAlarmService;
import java.util.ArrayList;
import p047F3.C1077p;
import p166T3.C4500a;
import p166T3.C4521v;
import p174U3.C4743e;
import p174U3.C4757s;
import p174U3.InterfaceC4740b;
import p247c4.C6494c;
import p247c4.C6503l;
import p247c4.C6505n;
import p247c4.C6507p;
import p256d4.AbstractC6846m;
import p256d4.C6854u;
import p263e4.ExecutorC6943a;

/* renamed from: W3.i */
/* loaded from: classes3.dex */
public final class C5245i implements InterfaceC4740b {

    /* renamed from: w */
    public static final String f21122w = C4521v.m7576g("SystemAlarmDispatcher");

    /* renamed from: m */
    public final Context f21123m;

    /* renamed from: n */
    public final C6507p f21124n;

    /* renamed from: o */
    public final C6854u f21125o;

    /* renamed from: p */
    public final C4743e f21126p;

    /* renamed from: q */
    public final C4757s f21127q;

    /* renamed from: r */
    public final C5238b f21128r;

    /* renamed from: s */
    public final ArrayList f21129s;

    /* renamed from: t */
    public Intent f21130t;

    /* renamed from: u */
    public SystemAlarmService f21131u;

    /* renamed from: v */
    public final C6494c f21132v;

    public C5245i(SystemAlarmService systemAlarmService) {
        Context applicationContext = systemAlarmService.getApplicationContext();
        this.f21123m = applicationContext;
        C6505n c6505n = new C6505n(new C1077p(1));
        C4757s m7851g = C4757s.m7851g(systemAlarmService);
        this.f21127q = m7851g;
        C4500a c4500a = m7851g.f18819b;
        this.f21128r = new C5238b(applicationContext, c4500a.f17421d, c6505n);
        this.f21125o = new C6854u(c4500a.f17424g);
        C4743e c4743e = m7851g.f18823f;
        this.f21126p = c4743e;
        C6507p c6507p = m7851g.f18821d;
        this.f21124n = c6507p;
        this.f21132v = new C6494c(c4743e, c6507p);
        c4743e.m7833a(this);
        this.f21129s = new ArrayList();
        this.f21130t = null;
    }

    /* renamed from: b */
    public static void m8738b() {
        if (Looper.getMainLooper().getThread() != Thread.currentThread()) {
            throw new IllegalStateException("Needs to be invoked on the main thread.");
        }
    }

    /* renamed from: a */
    public final void m8739a(Intent intent, int i8) {
        C4521v m7575e = C4521v.m7575e();
        String str = f21122w;
        m7575e.m7577a(str, "Adding command " + intent + " (" + i8 + ")");
        m8738b();
        String action = intent.getAction();
        if (TextUtils.isEmpty(action)) {
            C4521v.m7575e().m7582h(str, "Unknown command. Ignoring");
            return;
        }
        if ("ACTION_CONSTRAINTS_CHANGED".equals(action) && m8740d()) {
            return;
        }
        intent.putExtra("KEY_START_ID", i8);
        synchronized (this.f21129s) {
            try {
                boolean isEmpty = this.f21129s.isEmpty();
                this.f21129s.add(intent);
                if (isEmpty) {
                    m8741e();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // p174U3.InterfaceC4740b
    /* renamed from: c */
    public final void mo7831c(C6503l c6503l, boolean z8) {
        int i8 = 0;
        ExecutorC6943a executorC6943a = (ExecutorC6943a) this.f21124n.f26252d;
        String str = C5238b.f21087r;
        Intent intent = new Intent(this.f21123m, (Class<?>) SystemAlarmService.class);
        intent.setAction("ACTION_EXECUTION_COMPLETED");
        intent.putExtra("KEY_NEEDS_RESCHEDULE", z8);
        C5238b.m8729f(intent, c6503l);
        executorC6943a.execute(new RunnableC5244h(this, intent, i8, i8));
    }

    /* renamed from: d */
    public final boolean m8740d() {
        m8738b();
        synchronized (this.f21129s) {
            try {
                ArrayList arrayList = this.f21129s;
                int size = arrayList.size();
                int i8 = 0;
                while (i8 < size) {
                    Object obj = arrayList.get(i8);
                    i8++;
                    if ("ACTION_CONSTRAINTS_CHANGED".equals(((Intent) obj).getAction())) {
                        return true;
                    }
                }
                return false;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* renamed from: e */
    public final void m8741e() {
        m8738b();
        PowerManager.WakeLock m12166a = AbstractC6846m.m12166a(this.f21123m, "ProcessCommand");
        try {
            m12166a.acquire();
            this.f21127q.f18821d.m11375g(new RunnableC5243g(this, 0));
        } finally {
            m12166a.release();
        }
    }
}
