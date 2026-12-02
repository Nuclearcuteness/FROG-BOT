package p402u2;

import android.os.HandlerThread;

/* renamed from: u2.v */
/* loaded from: classes3.dex */
public final /* synthetic */ class RunnableC11250v implements Runnable {

    /* renamed from: m */
    public final /* synthetic */ int f47852m;

    /* renamed from: n */
    public final /* synthetic */ HandlerThread f47853n;

    public /* synthetic */ RunnableC11250v(HandlerThread handlerThread, int i8) {
        this.f47852m = i8;
        this.f47853n = handlerThread;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f47852m) {
            case 0:
                this.f47853n.quit();
                break;
            default:
                this.f47853n.quitSafely();
                break;
        }
    }
}
