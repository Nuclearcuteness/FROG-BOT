package p037E2;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import android.os.Trace;
import java.io.IOException;
import p046F2.ExecutorC1060a;
import p129P.AbstractC3489c;
import p199X1.AbstractC5622e;

/* renamed from: E2.k */
/* loaded from: classes3.dex */
public final class HandlerC0729k extends Handler implements Runnable {

    /* renamed from: m */
    public final int f2554m;

    /* renamed from: n */
    public final InterfaceC0730l f2555n;

    /* renamed from: o */
    public final long f2556o;

    /* renamed from: p */
    public InterfaceC0728j f2557p;

    /* renamed from: q */
    public IOException f2558q;

    /* renamed from: r */
    public int f2559r;

    /* renamed from: s */
    public Thread f2560s;

    /* renamed from: t */
    public boolean f2561t;

    /* renamed from: u */
    public volatile boolean f2562u;

    /* renamed from: v */
    public final /* synthetic */ C0734p f2563v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HandlerC0729k(C0734p c0734p, Looper looper, InterfaceC0730l interfaceC0730l, InterfaceC0728j interfaceC0728j, int i8, long j8) {
        super(looper);
        this.f2563v = c0734p;
        this.f2555n = interfaceC0730l;
        this.f2557p = interfaceC0728j;
        this.f2554m = i8;
        this.f2556o = j8;
    }

    /* renamed from: a */
    public final void m1592a(boolean z8) {
        this.f2562u = z8;
        this.f2558q = null;
        if (hasMessages(1)) {
            this.f2561t = true;
            removeMessages(1);
            if (!z8) {
                sendEmptyMessage(2);
            }
        } else {
            synchronized (this) {
                try {
                    this.f2561t = true;
                    this.f2555n.mo176k();
                    Thread thread = this.f2560s;
                    if (thread != null) {
                        thread.interrupt();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        if (z8) {
            this.f2563v.f2570n = null;
            long elapsedRealtime = SystemClock.elapsedRealtime();
            InterfaceC0728j interfaceC0728j = this.f2557p;
            interfaceC0728j.getClass();
            interfaceC0728j.mo250y(this.f2555n, elapsedRealtime, elapsedRealtime - this.f2556o, true);
            this.f2557p = null;
        }
    }

    /* renamed from: b */
    public final void m1593b() {
        long elapsedRealtime = SystemClock.elapsedRealtime();
        long j8 = elapsedRealtime - this.f2556o;
        InterfaceC0728j interfaceC0728j = this.f2557p;
        interfaceC0728j.getClass();
        interfaceC0728j.mo246q(this.f2555n, elapsedRealtime, j8, this.f2559r);
        this.f2558q = null;
        C0734p c0734p = this.f2563v;
        ExecutorC1060a executorC1060a = c0734p.f2569m;
        HandlerC0729k handlerC0729k = c0734p.f2570n;
        handlerC0729k.getClass();
        executorC1060a.execute(handlerC0729k);
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        if (this.f2562u) {
            return;
        }
        int i8 = message.what;
        if (i8 == 1) {
            m1593b();
            return;
        }
        if (i8 == 4) {
            throw ((Error) message.obj);
        }
        this.f2563v.f2570n = null;
        long elapsedRealtime = SystemClock.elapsedRealtime();
        long j8 = elapsedRealtime - this.f2556o;
        InterfaceC0728j interfaceC0728j = this.f2557p;
        interfaceC0728j.getClass();
        if (this.f2561t) {
            interfaceC0728j.mo250y(this.f2555n, elapsedRealtime, j8, false);
            return;
        }
        int i9 = message.what;
        if (i9 == 2) {
            try {
                interfaceC0728j.mo245n(this.f2555n, elapsedRealtime, j8);
                return;
            } catch (RuntimeException e3) {
                AbstractC5622e.m9358e("LoadTask", "Unexpected exception handling load completed", e3);
                this.f2563v.f2571o = new C0733o(e3);
                return;
            }
        }
        if (i9 != 3) {
            return;
        }
        IOException iOException = (IOException) message.obj;
        this.f2558q = iOException;
        int i10 = this.f2559r + 1;
        this.f2559r = i10;
        C0727i mo244k = interfaceC0728j.mo244k(this.f2555n, elapsedRealtime, j8, iOException, i10);
        int i11 = mo244k.f2552a;
        if (i11 == 3) {
            this.f2563v.f2571o = this.f2558q;
            return;
        }
        if (i11 != 2) {
            if (i11 == 1) {
                this.f2559r = 1;
            }
            long j9 = mo244k.f2553b;
            if (j9 == -9223372036854775807L) {
                j9 = Math.min((this.f2559r - 1) * 1000, 5000);
            }
            C0734p c0734p = this.f2563v;
            AbstractC3489c.m6426F(c0734p.f2570n == null);
            c0734p.f2570n = this;
            if (j9 > 0) {
                sendEmptyMessageDelayed(1, j9);
            } else {
                m1593b();
            }
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean z8;
        try {
            synchronized (this) {
                z8 = this.f2561t;
                this.f2560s = Thread.currentThread();
            }
            if (!z8) {
                Trace.beginSection("load:".concat(this.f2555n.getClass().getSimpleName()));
                try {
                    this.f2555n.mo175d();
                    Trace.endSection();
                } catch (Throwable th) {
                    Trace.endSection();
                    throw th;
                }
            }
            synchronized (this) {
                this.f2560s = null;
                Thread.interrupted();
            }
            if (this.f2562u) {
                return;
            }
            sendEmptyMessage(2);
        } catch (IOException e3) {
            if (this.f2562u) {
                return;
            }
            obtainMessage(3, e3).sendToTarget();
        } catch (Exception e8) {
            if (this.f2562u) {
                return;
            }
            AbstractC5622e.m9358e("LoadTask", "Unexpected exception loading stream", e8);
            obtainMessage(3, new C0733o(e8)).sendToTarget();
        } catch (OutOfMemoryError e9) {
            if (this.f2562u) {
                return;
            }
            AbstractC5622e.m9358e("LoadTask", "OutOfMemory error loading stream", e9);
            obtainMessage(3, new C0733o(e9)).sendToTarget();
        } catch (Error e10) {
            if (!this.f2562u) {
                AbstractC5622e.m9358e("LoadTask", "Unexpected error loading stream", e10);
                obtainMessage(4, e10).sendToTarget();
            }
            throw e10;
        }
    }
}
