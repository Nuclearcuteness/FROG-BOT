package p194W5;

import android.os.Process;

/* renamed from: W5.d */
/* loaded from: classes3.dex */
public final class C5426d extends Thread {
    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        Process.setThreadPriority(19);
        synchronized (this) {
            while (true) {
                try {
                    wait();
                } catch (InterruptedException unused) {
                    return;
                }
            }
        }
    }
}
