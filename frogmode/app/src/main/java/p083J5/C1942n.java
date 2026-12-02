package p083J5;

import android.os.Looper;
import java.util.Locale;
import p037E2.RunnableC0732n;
import p101L5.C2967i;
import p134P5.AbstractC3556s;
import p220Z5.HandlerC5847e;

/* renamed from: J5.n */
/* loaded from: classes3.dex */
public final class C1942n {

    /* renamed from: i */
    public static final Object f7002i = new Object();

    /* renamed from: a */
    public final C1930b f7003a;

    /* renamed from: b */
    public final long f7004b;

    /* renamed from: c */
    public final String f7005c;

    /* renamed from: g */
    public InterfaceC1941m f7009g;

    /* renamed from: h */
    public RunnableC0732n f7010h;

    /* renamed from: e */
    public long f7007e = -1;

    /* renamed from: f */
    public long f7008f = 0;

    /* renamed from: d */
    public final HandlerC5847e f7006d = new HandlerC5847e(Looper.getMainLooper(), 3);

    public C1942n(long j8, String str) {
        this.f7004b = j8;
        this.f7005c = str;
        this.f7003a = new C1930b("RequestTracker", str);
    }

    /* renamed from: a */
    public final void m3995a(long j8, InterfaceC1941m interfaceC1941m) {
        InterfaceC1941m interfaceC1941m2;
        long j9;
        long j10;
        long currentTimeMillis = System.currentTimeMillis();
        Object obj = f7002i;
        synchronized (obj) {
            interfaceC1941m2 = this.f7009g;
            j9 = this.f7007e;
            j10 = this.f7008f;
            this.f7007e = j8;
            this.f7009g = interfaceC1941m;
            this.f7008f = currentTimeMillis;
        }
        if (interfaceC1941m2 != null) {
            interfaceC1941m2.mo1085z(this.f7005c, j9, j10, currentTimeMillis);
        }
        synchronized (obj) {
            try {
                RunnableC0732n runnableC0732n = this.f7010h;
                if (runnableC0732n != null) {
                    this.f7006d.removeCallbacks(runnableC0732n);
                }
                RunnableC0732n runnableC0732n2 = new RunnableC0732n(7, this);
                this.f7010h = runnableC0732n2;
                this.f7006d.postDelayed(runnableC0732n2, this.f7004b);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* renamed from: b */
    public final void m3996b(long j8, int i8, C2967i c2967i) {
        synchronized (f7002i) {
            try {
                if (m3997c(j8)) {
                    Locale locale = Locale.ROOT;
                    m3999e(i8, c2967i, "request " + j8 + " completed");
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* renamed from: c */
    public final boolean m3997c(long j8) {
        boolean z8;
        synchronized (f7002i) {
            long j9 = this.f7007e;
            z8 = false;
            if (j9 != -1 && j9 == j8) {
                z8 = true;
            }
        }
        return z8;
    }

    /* renamed from: d */
    public final boolean m3998d() {
        boolean z8;
        synchronized (f7002i) {
            z8 = this.f7007e != -1;
        }
        return z8;
    }

    /* renamed from: e */
    public final void m3999e(int i8, C2967i c2967i, String str) {
        this.f7003a.m3977b(str, new Object[0]);
        Object obj = f7002i;
        synchronized (obj) {
            try {
                if (this.f7009g != null) {
                    long currentTimeMillis = System.currentTimeMillis();
                    InterfaceC1941m interfaceC1941m = this.f7009g;
                    AbstractC3556s.m6544e(interfaceC1941m);
                    interfaceC1941m.mo1082v(this.f7005c, this.f7007e, i8, c2967i, this.f7008f, currentTimeMillis);
                }
                this.f7007e = -1L;
                this.f7009g = null;
                synchronized (obj) {
                    RunnableC0732n runnableC0732n = this.f7010h;
                    if (runnableC0732n != null) {
                        this.f7006d.removeCallbacks(runnableC0732n);
                        this.f7010h = null;
                    }
                }
            } catch (Throwable th) {
                throw th;
            } finally {
            }
        }
    }

    /* renamed from: f */
    public final boolean m4000f(int i8) {
        synchronized (f7002i) {
            try {
                if (!m3998d()) {
                    return false;
                }
                Locale locale = Locale.ROOT;
                m3999e(i8, null, "clearing request " + this.f7007e);
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
