package p339m6;

import java.util.concurrent.locks.AbstractOwnableSynchronizer;

/* renamed from: m6.C */
/* loaded from: classes3.dex */
public final class RunnableC10163C extends AbstractOwnableSynchronizer implements Runnable {

    /* renamed from: m */
    public final AbstractRunnableC10165E f43503m;

    public RunnableC10163C(AbstractRunnableC10165E abstractRunnableC10165E) {
        this.f43503m = abstractRunnableC10165E;
    }

    /* renamed from: a */
    public static void m16262a(RunnableC10163C runnableC10163C, Thread thread) {
        runnableC10163C.setExclusiveOwnerThread(thread);
    }

    public final String toString() {
        return this.f43503m.toString();
    }

    @Override // java.lang.Runnable
    public final void run() {
    }
}
