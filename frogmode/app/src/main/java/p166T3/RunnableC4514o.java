package p166T3;

import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: T3.o */
/* loaded from: classes3.dex */
public final /* synthetic */ class RunnableC4514o implements Runnable {

    /* renamed from: m */
    public final /* synthetic */ int f17464m;

    /* renamed from: n */
    public final /* synthetic */ AtomicBoolean f17465n;

    public /* synthetic */ RunnableC4514o(AtomicBoolean atomicBoolean, int i8) {
        this.f17464m = i8;
        this.f17465n = atomicBoolean;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f17464m) {
            case 0:
                this.f17465n.set(true);
                break;
            default:
                this.f17465n.set(true);
                break;
        }
    }
}
