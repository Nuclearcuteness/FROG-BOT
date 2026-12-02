package p192W3;

import android.content.Intent;
import android.os.PowerManager;
import androidx.work.impl.background.systemalarm.SystemAlarmService;
import p047F3.ExecutorC1083v;
import p166T3.C4521v;
import p256d4.AbstractC6846m;
import p263e4.ExecutorC6943a;

/* renamed from: W3.g */
/* loaded from: classes3.dex */
public final class RunnableC5243g implements Runnable {

    /* renamed from: m */
    public final /* synthetic */ int f21116m;

    /* renamed from: n */
    public final C5245i f21117n;

    public /* synthetic */ RunnableC5243g(C5245i c5245i, int i8) {
        this.f21116m = i8;
        this.f21117n = c5245i;
    }

    /* renamed from: a */
    private final void m8737a() {
        synchronized (this.f21117n.f21129s) {
            C5245i c5245i = this.f21117n;
            c5245i.f21130t = (Intent) c5245i.f21129s.get(0);
        }
        Intent intent = this.f21117n.f21130t;
        if (intent != null) {
            String action = intent.getAction();
            int intExtra = this.f21117n.f21130t.getIntExtra("KEY_START_ID", 0);
            C4521v m7575e = C4521v.m7575e();
            String str = C5245i.f21122w;
            m7575e.m7577a(str, "Processing command " + this.f21117n.f21130t + ", " + intExtra);
            PowerManager.WakeLock m12166a = AbstractC6846m.m12166a(this.f21117n.f21123m, action + " (" + intExtra + ")");
            try {
                C4521v.m7575e().m7577a(str, "Acquiring operation wake lock (" + action + ") " + m12166a);
                m12166a.acquire();
                C5245i c5245i2 = this.f21117n;
                c5245i2.f21128r.m8731d(c5245i2.f21130t, intExtra, c5245i2);
                C4521v.m7575e().m7577a(str, "Releasing operation wake lock (" + action + ") " + m12166a);
                m12166a.release();
                C5245i c5245i3 = this.f21117n;
                ((ExecutorC6943a) c5245i3.f21124n.f26252d).execute(new RunnableC5243g(c5245i3, 1));
            } catch (Throwable th) {
                try {
                    C4521v m7575e2 = C4521v.m7575e();
                    String str2 = C5245i.f21122w;
                    m7575e2.m7580d(str2, "Unexpected error in onHandleIntent", th);
                    C4521v.m7575e().m7577a(str2, "Releasing operation wake lock (" + action + ") " + m12166a);
                    m12166a.release();
                    C5245i c5245i4 = this.f21117n;
                    ((ExecutorC6943a) c5245i4.f21124n.f26252d).execute(new RunnableC5243g(c5245i4, 1));
                } catch (Throwable th2) {
                    C4521v.m7575e().m7577a(C5245i.f21122w, "Releasing operation wake lock (" + action + ") " + m12166a);
                    m12166a.release();
                    C5245i c5245i5 = this.f21117n;
                    ((ExecutorC6943a) c5245i5.f21124n.f26252d).execute(new RunnableC5243g(c5245i5, 1));
                    throw th2;
                }
            }
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f21116m) {
            case 0:
                m8737a();
                return;
            default:
                C5245i c5245i = this.f21117n;
                c5245i.getClass();
                C4521v m7575e = C4521v.m7575e();
                String str = C5245i.f21122w;
                m7575e.m7577a(str, "Checking if commands are complete.");
                C5245i.m8738b();
                synchronized (c5245i.f21129s) {
                    try {
                        if (c5245i.f21130t != null) {
                            C4521v.m7575e().m7577a(str, "Removing command " + c5245i.f21130t);
                            if (!((Intent) c5245i.f21129s.remove(0)).equals(c5245i.f21130t)) {
                                throw new IllegalStateException("Dequeue-d command is not the first.");
                            }
                            c5245i.f21130t = null;
                        }
                        ExecutorC1083v executorC1083v = (ExecutorC1083v) c5245i.f21124n.f26249a;
                        if (!c5245i.f21128r.m8730b() && c5245i.f21129s.isEmpty() && !executorC1083v.m2175b()) {
                            C4521v.m7575e().m7577a(str, "No more commands & intents.");
                            SystemAlarmService systemAlarmService = c5245i.f21131u;
                            if (systemAlarmService != null) {
                                systemAlarmService.m10833c();
                            }
                        } else if (!c5245i.f21129s.isEmpty()) {
                            c5245i.m8741e();
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                return;
        }
    }
}
