package p293h7;

/* renamed from: h7.W */
/* loaded from: classes3.dex */
public final class C7665W extends AbstractRunnableC7666X {

    /* renamed from: o */
    public final RunnableC7650M0 f31486o;

    public C7665W(long j8, RunnableC7650M0 runnableC7650M0) {
        super(j8);
        this.f31486o = runnableC7650M0;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f31486o.run();
    }

    @Override // p293h7.AbstractRunnableC7666X
    public final String toString() {
        return super.toString() + this.f31486o;
    }
}
