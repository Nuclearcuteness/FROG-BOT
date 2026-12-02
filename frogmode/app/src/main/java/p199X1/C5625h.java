package p199X1;

import android.os.SystemClock;

/* renamed from: X1.h */
/* loaded from: classes3.dex */
public final class C5625h {

    /* renamed from: a */
    public final C5612B f22477a;

    /* renamed from: b */
    public boolean f22478b;

    public C5625h() {
        this(C5612B.f22435a);
    }

    /* renamed from: a */
    public final synchronized void m9371a() {
        while (!this.f22478b) {
            this.f22477a.getClass();
            wait();
        }
    }

    /* renamed from: b */
    public final synchronized boolean m9372b(long j8) {
        if (j8 <= 0) {
            return this.f22478b;
        }
        this.f22477a.getClass();
        long elapsedRealtime = SystemClock.elapsedRealtime();
        long j9 = j8 + elapsedRealtime;
        if (j9 < elapsedRealtime) {
            m9371a();
        } else {
            while (!this.f22478b && elapsedRealtime < j9) {
                this.f22477a.getClass();
                wait(j9 - elapsedRealtime);
                this.f22477a.getClass();
                elapsedRealtime = SystemClock.elapsedRealtime();
            }
        }
        return this.f22478b;
    }

    /* renamed from: c */
    public final synchronized void m9373c() {
        boolean z8 = false;
        while (!this.f22478b) {
            try {
                this.f22477a.getClass();
                wait();
            } catch (InterruptedException unused) {
                z8 = true;
            }
        }
        if (z8) {
            Thread.currentThread().interrupt();
        }
    }

    /* renamed from: d */
    public final synchronized boolean m9374d(long j8) {
        if (j8 <= 0) {
            return this.f22478b;
        }
        this.f22477a.getClass();
        long elapsedRealtime = SystemClock.elapsedRealtime();
        long j9 = j8 + elapsedRealtime;
        if (j9 < elapsedRealtime) {
            m9373c();
        } else {
            boolean z8 = false;
            while (!this.f22478b && elapsedRealtime < j9) {
                try {
                    this.f22477a.getClass();
                    wait(j9 - elapsedRealtime);
                } catch (InterruptedException unused) {
                    z8 = true;
                }
                this.f22477a.getClass();
                elapsedRealtime = SystemClock.elapsedRealtime();
            }
            if (z8) {
                Thread.currentThread().interrupt();
            }
        }
        return this.f22478b;
    }

    /* renamed from: e */
    public final synchronized void m9375e() {
        this.f22478b = false;
    }

    /* renamed from: f */
    public final synchronized boolean m9376f() {
        return this.f22478b;
    }

    /* renamed from: g */
    public final synchronized boolean m9377g() {
        if (this.f22478b) {
            return false;
        }
        this.f22478b = true;
        notifyAll();
        return true;
    }

    public C5625h(C5612B c5612b) {
        this.f22477a = c5612b;
    }
}
