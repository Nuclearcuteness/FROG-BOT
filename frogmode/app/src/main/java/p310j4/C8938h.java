package p310j4;

import p136P7.C3565A;
import p136P7.C3601w;
import p357o7.ExecutorC10362d;

/* renamed from: j4.h */
/* loaded from: classes.dex */
public final class C8938h {

    /* renamed from: a */
    public final C3601w f37463a;

    /* renamed from: b */
    public final C8936f f37464b;

    public C8938h(long j8, C3601w c3601w, C3565A c3565a, ExecutorC10362d executorC10362d) {
        this.f37463a = c3601w;
        this.f37464b = new C8936f(j8, c3601w, c3565a, executorC10362d);
    }

    /* renamed from: a */
    public final void m14906a() {
        C8936f c8936f = this.f37464b;
        synchronized (c8936f) {
            try {
                c8936f.m14899i();
                for (C8932b c8932b : (C8932b[]) c8936f.f37452r.values().toArray(new C8932b[0])) {
                    c8936f.m14905z(c8932b);
                }
                c8936f.f37460z = false;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
