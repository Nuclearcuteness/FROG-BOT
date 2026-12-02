package p042E7;

import java.io.IOException;
import java.util.concurrent.atomic.AtomicInteger;
import p085J7.C1967n;
import p247c4.C6507p;
import p300i5.AbstractC7972S3;
import p449z7.C12505z;
import p449z7.InterfaceC12489j;

/* renamed from: E7.g */
/* loaded from: classes.dex */
public final class RunnableC0934g implements Runnable {

    /* renamed from: m */
    public final InterfaceC12489j f3325m;

    /* renamed from: n */
    public volatile AtomicInteger f3326n = new AtomicInteger(0);

    /* renamed from: o */
    public final /* synthetic */ C0937j f3327o;

    public RunnableC0934g(C0937j c0937j, InterfaceC12489j interfaceC12489j) {
        this.f3327o = c0937j;
        this.f3325m = interfaceC12489j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C6507p c6507p;
        String concat = "OkHttp ".concat(((C12505z) this.f3327o.f3335n.f5254b).m19795j());
        C0937j c0937j = this.f3327o;
        Thread currentThread = Thread.currentThread();
        String name = currentThread.getName();
        currentThread.setName(concat);
        try {
            c0937j.f3339r.m6636i();
            boolean z8 = false;
            try {
                try {
                } catch (Throwable th) {
                    c0937j.f3334m.f52557m.m11380l(this);
                    throw th;
                }
            } catch (IOException e3) {
                e = e3;
            } catch (Throwable th2) {
                th = th2;
            }
            try {
                this.f3325m.mo445p(c0937j, c0937j.m2012h());
                c6507p = c0937j.f3334m.f52557m;
            } catch (IOException e8) {
                e = e8;
                z8 = true;
                if (z8) {
                    C1967n c1967n = C1967n.f7104a;
                    C1967n c1967n2 = C1967n.f7104a;
                    String str = "Callback failure for " + C0937j.m2005a(c0937j);
                    c1967n2.getClass();
                    C1967n.m4131i(4, str, e);
                } else {
                    this.f3325m.mo435f(c0937j, e);
                }
                c6507p = c0937j.f3334m.f52557m;
                c6507p.m11380l(this);
            } catch (Throwable th3) {
                th = th3;
                z8 = true;
                c0937j.m2008d();
                if (!z8) {
                    IOException iOException = new IOException("canceled due to " + th);
                    AbstractC7972S3.m13597l(iOException, th);
                    this.f3325m.mo435f(c0937j, iOException);
                }
                throw th;
            }
            c6507p.m11380l(this);
        } finally {
            currentThread.setName(name);
        }
    }
}
