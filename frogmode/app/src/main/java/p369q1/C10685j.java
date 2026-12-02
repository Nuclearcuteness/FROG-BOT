package p369q1;

import android.os.Process;

/* renamed from: q1.j */
/* loaded from: classes3.dex */
public final class C10685j extends Thread {

    /* renamed from: m */
    public final int f45516m;

    public C10685j(Runnable runnable) {
        super(runnable, "fonts-androidx");
        this.f45516m = 10;
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        Process.setThreadPriority(this.f45516m);
        super.run();
    }
}
