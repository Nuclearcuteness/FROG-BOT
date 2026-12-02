package p340m7;

import java.util.Iterator;
import p093K6.InterfaceC2723j;
import p293h7.InterfaceC7627B;
import p300i5.AbstractC7972S3;

/* renamed from: m7.j */
/* loaded from: classes3.dex */
public abstract class AbstractC10212j {

    /* renamed from: a */
    public static final C10225w f43594a = new C10225w("CONDITION_FALSE");

    /* renamed from: a */
    public static final void m16319a(InterfaceC2723j interfaceC2723j, Throwable th) {
        Throwable runtimeException;
        Iterator it = AbstractC10208f.f43581a.iterator();
        while (it.hasNext()) {
            try {
                ((InterfaceC7627B) it.next()).mo8031M(th);
            } catch (Throwable th2) {
                if (th == th2) {
                    runtimeException = th;
                } else {
                    runtimeException = new RuntimeException("Exception while trying to handle coroutine exception", th2);
                    AbstractC7972S3.m13597l(runtimeException, th);
                }
                Thread currentThread = Thread.currentThread();
                currentThread.getUncaughtExceptionHandler().uncaughtException(currentThread, runtimeException);
            }
        }
        try {
            AbstractC7972S3.m13597l(th, new C10209g(interfaceC2723j));
        } catch (Throwable unused) {
        }
        Thread currentThread2 = Thread.currentThread();
        currentThread2.getUncaughtExceptionHandler().uncaughtException(currentThread2, th);
    }
}
