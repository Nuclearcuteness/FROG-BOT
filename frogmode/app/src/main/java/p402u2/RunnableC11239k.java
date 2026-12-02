package p402u2;

import android.os.Handler;
import java.io.Closeable;
import p003A2.C0047P;
import p199X1.AbstractC5617G;
import p301i6.C8364s0;

/* renamed from: u2.k */
/* loaded from: classes3.dex */
public final class RunnableC11239k implements Runnable, Closeable, AutoCloseable {

    /* renamed from: m */
    public final Handler f47779m = AbstractC5617G.m9308n(null);

    /* renamed from: n */
    public final long f47780n;

    /* renamed from: o */
    public boolean f47781o;

    /* renamed from: p */
    public final /* synthetic */ C11240l f47782p;

    public RunnableC11239k(C11240l c11240l, long j8) {
        this.f47782p = c11240l;
        this.f47780n = j8;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.f47781o = false;
        this.f47779m.removeCallbacks(this);
    }

    @Override // java.lang.Runnable
    public final void run() {
        C11240l c11240l = this.f47782p;
        C0047P c0047p = c11240l.f47794s;
        c0047p.m99F(c0047p.m113k(4, c11240l.f47798w, C8364s0.f35999s, c11240l.f47795t));
        this.f47779m.postDelayed(this, this.f47780n);
    }
}
