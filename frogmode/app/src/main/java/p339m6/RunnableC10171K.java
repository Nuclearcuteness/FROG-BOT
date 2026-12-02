package p339m6;

/* renamed from: m6.K */
/* loaded from: classes3.dex */
public final class RunnableC10171K extends AbstractC10183h implements Runnable {

    /* renamed from: t */
    public final Runnable f43512t;

    public RunnableC10171K(Runnable runnable) {
        runnable.getClass();
        this.f43512t = runnable;
    }

    @Override // p339m6.AbstractC10190o
    /* renamed from: l */
    public final String mo16273l() {
        return "task=[" + this.f43512t + "]";
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            this.f43512t.run();
        } catch (Throwable th) {
            m16291o(th);
            throw th;
        }
    }
}
