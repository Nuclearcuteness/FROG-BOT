package p136P7;

import java.util.concurrent.locks.ReentrantLock;
import p100L4.C2792A;

/* renamed from: P7.c */
/* loaded from: classes.dex */
public final class C3581c extends Thread {
    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        ReentrantLock reentrantLock;
        C3584f m5103g;
        while (true) {
            try {
                ReentrantLock reentrantLock2 = C3584f.f12974h;
                reentrantLock = C3584f.f12974h;
                reentrantLock.lock();
                try {
                    m5103g = C2792A.m5103g();
                } catch (Throwable th) {
                    reentrantLock.unlock();
                    throw th;
                }
            } catch (InterruptedException unused) {
                continue;
            }
            if (m5103g == C3584f.f12978l) {
                C3584f.f12978l = null;
                reentrantLock.unlock();
                return;
            } else {
                reentrantLock.unlock();
                if (m5103g != null) {
                    m5103g.mo2004k();
                }
            }
        }
    }
}
