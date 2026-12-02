package p304j$.util.stream;

/* renamed from: j$.util.stream.A3 */
/* loaded from: classes2.dex */
public final class RunnableC8590A3 implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ Runnable f36577a;

    /* renamed from: b */
    public final /* synthetic */ Runnable f36578b;

    public RunnableC8590A3(Runnable runnable, Runnable runnable2) {
        this.f36577a = runnable;
        this.f36578b = runnable2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Runnable runnable = this.f36578b;
        try {
            this.f36577a.run();
            runnable.run();
        } catch (Throwable th) {
            try {
                runnable.run();
            } catch (Throwable th2) {
                try {
                    th.addSuppressed(th2);
                } catch (Throwable unused) {
                }
            }
            throw th;
        }
    }
}
