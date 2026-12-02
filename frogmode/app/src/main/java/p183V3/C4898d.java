package p183V3;

import android.os.Handler;
import java.util.LinkedHashMap;
import java.util.concurrent.TimeUnit;
import p009B0.C0307x;
import p109M4.RunnableC3045h0;
import p174U3.C4749k;
import p195W6.AbstractC5444k;
import p247c4.C6494c;

/* renamed from: V3.d */
/* loaded from: classes.dex */
public final class C4898d {

    /* renamed from: a */
    public final C0307x f19603a;

    /* renamed from: b */
    public final C6494c f19604b;

    /* renamed from: c */
    public final long f19605c;

    /* renamed from: d */
    public final Object f19606d;

    /* renamed from: e */
    public final LinkedHashMap f19607e;

    public C4898d(C0307x c0307x, C6494c c6494c) {
        AbstractC5444k.m9028h(c0307x, "runnableScheduler");
        long millis = TimeUnit.MINUTES.toMillis(90L);
        this.f19603a = c0307x;
        this.f19604b = c6494c;
        this.f19605c = millis;
        this.f19606d = new Object();
        this.f19607e = new LinkedHashMap();
    }

    /* renamed from: a */
    public final void m8156a(C4749k c4749k) {
        Runnable runnable;
        AbstractC5444k.m9028h(c4749k, "token");
        synchronized (this.f19606d) {
            runnable = (Runnable) this.f19607e.remove(c4749k);
        }
        if (runnable != null) {
            ((Handler) this.f19603a.f990n).removeCallbacks(runnable);
        }
    }

    /* renamed from: b */
    public final void m8157b(C4749k c4749k) {
        AbstractC5444k.m9028h(c4749k, "token");
        RunnableC3045h0 runnableC3045h0 = new RunnableC3045h0(this, 1, c4749k);
        synchronized (this.f19606d) {
        }
        C0307x c0307x = this.f19603a;
        ((Handler) c0307x.f990n).postDelayed(runnableC3045h0, this.f19605c);
    }
}
