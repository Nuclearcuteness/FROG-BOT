package p270f2;

import java.util.Locale;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import p055G2.RunnableC1218c;
import p172U1.C4715u;
import p199X1.AbstractC5622e;

/* renamed from: f2.B */
/* loaded from: classes3.dex */
public final /* synthetic */ class C7090B implements InterfaceC7145p0 {

    /* renamed from: a */
    public final /* synthetic */ int f28502a;

    /* renamed from: b */
    public final /* synthetic */ C7092D f28503b;

    public /* synthetic */ C7090B(C7092D c7092d, int i8) {
        this.f28502a = i8;
        this.f28503b = c7092d;
    }

    @Override // p270f2.InterfaceC7145p0
    public final void run() {
        switch (this.f28502a) {
            case 0:
                C7092D c7092d = this.f28503b;
                if (c7092d.f28527z != c7092d.f28523v.size()) {
                    int size = c7092d.f28523v.size();
                    long j8 = C7092D.f28508K;
                    int i8 = c7092d.f28527z;
                    Locale locale = Locale.US;
                    AbstractC5622e.m9364k("ExtTexMgr", "Forcing EOS after missing " + size + " frames for " + j8 + " ms, with available frame count: " + i8);
                    c7092d.f28509A = false;
                    c7092d.f28510B = null;
                    c7092d.f28515G = true;
                    c7092d.m12424q();
                    c7092d.f28523v.clear();
                    c7092d.mo12422n();
                    break;
                }
                break;
            case 1:
                this.f28503b.f28515G = false;
                break;
            case 2:
                C7092D c7092d2 = this.f28503b;
                if (c7092d2.f28512D) {
                    c7092d2.f28515G = true;
                }
                if (!c7092d2.f28523v.isEmpty() || c7092d2.f28510B != null) {
                    c7092d2.f28509A = true;
                    ScheduledFuture scheduledFuture = c7092d2.f28513E;
                    if (scheduledFuture != null) {
                        scheduledFuture.cancel(false);
                    }
                    c7092d2.f28513E = null;
                    c7092d2.f28513E = c7092d2.f28524w.schedule(new RunnableC1218c(17, c7092d2), C7092D.f28508K, TimeUnit.MILLISECONDS);
                    break;
                } else {
                    C7136l c7136l = c7092d2.f28518q;
                    c7136l.getClass();
                    c7136l.mo12434j();
                    AbstractC7128h.m12463c();
                    ScheduledFuture scheduledFuture2 = c7092d2.f28513E;
                    if (scheduledFuture2 != null) {
                        scheduledFuture2.cancel(false);
                    }
                    c7092d2.f28513E = null;
                    break;
                }
                break;
            case 3:
                C7092D c7092d3 = this.f28503b;
                c7092d3.getClass();
                try {
                    c7092d3.m12424q();
                    break;
                } catch (RuntimeException e3) {
                    c7092d3.f28516H = e3;
                    AbstractC5622e.m9358e("ExtTexMgr", "Failed to remove texture frames", e3);
                    if (c7092d3.f28514F != null) {
                        c7092d3.f28514F.countDown();
                        return;
                    }
                    return;
                }
            case 4:
                C7092D c7092d4 = this.f28503b;
                c7092d4.getClass();
                AbstractC7128h.m12463c();
                if (c7092d4.f28512D) {
                    ConcurrentLinkedQueue concurrentLinkedQueue = c7092d4.f28523v;
                    C4715u c4715u = c7092d4.f28511C;
                    c4715u.getClass();
                    concurrentLinkedQueue.add(c4715u);
                }
                if (!c7092d4.f28515G) {
                    if (c7092d4.f28509A) {
                        ScheduledFuture scheduledFuture3 = c7092d4.f28513E;
                        if (scheduledFuture3 != null) {
                            scheduledFuture3.cancel(false);
                        }
                        c7092d4.f28513E = null;
                        c7092d4.f28513E = c7092d4.f28524w.schedule(new RunnableC1218c(17, c7092d4), C7092D.f28508K, TimeUnit.MILLISECONDS);
                    }
                    c7092d4.f28527z++;
                    c7092d4.m12423p();
                    break;
                } else {
                    c7092d4.f28521t.updateTexImage();
                    c7092d4.f28523v.poll();
                    if (c7092d4.f28514F != null && c7092d4.f28523v.isEmpty()) {
                        c7092d4.f28514F.countDown();
                        break;
                    }
                }
                break;
            case 5:
                C7092D c7092d5 = this.f28503b;
                c7092d5.f28510B = null;
                if (!c7092d5.f28509A || !c7092d5.f28523v.isEmpty()) {
                    c7092d5.m12423p();
                    break;
                } else {
                    c7092d5.f28509A = false;
                    C7136l c7136l2 = c7092d5.f28518q;
                    c7136l2.getClass();
                    c7136l2.mo12434j();
                    AbstractC7128h.m12463c();
                    ScheduledFuture scheduledFuture4 = c7092d5.f28513E;
                    if (scheduledFuture4 != null) {
                        scheduledFuture4.cancel(false);
                    }
                    c7092d5.f28513E = null;
                    break;
                }
                break;
            default:
                C7092D c7092d6 = this.f28503b;
                c7092d6.f28526y++;
                c7092d6.m12423p();
                break;
        }
    }
}
