package p070I0;

import android.view.Choreographer;
import java.util.ArrayList;

/* renamed from: I0.g0 */
/* loaded from: classes.dex */
public final class ChoreographerFrameCallbackC1604g0 implements Choreographer.FrameCallback, Runnable {

    /* renamed from: m */
    public final /* synthetic */ C1607h0 f5634m;

    public ChoreographerFrameCallbackC1604g0(C1607h0 c1607h0) {
        this.f5634m = c1607h0;
    }

    @Override // android.view.Choreographer.FrameCallback
    public final void doFrame(long j8) {
        this.f5634m.f5640p.removeCallbacks(this);
        C1607h0.m3538U(this.f5634m);
        C1607h0 c1607h0 = this.f5634m;
        synchronized (c1607h0.f5641q) {
            if (c1607h0.f5646v) {
                c1607h0.f5646v = false;
                ArrayList arrayList = c1607h0.f5643s;
                c1607h0.f5643s = c1607h0.f5644t;
                c1607h0.f5644t = arrayList;
                int size = arrayList.size();
                for (int i8 = 0; i8 < size; i8++) {
                    ((Choreographer.FrameCallback) arrayList.get(i8)).doFrame(j8);
                }
                arrayList.clear();
            }
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        C1607h0.m3538U(this.f5634m);
        C1607h0 c1607h0 = this.f5634m;
        synchronized (c1607h0.f5641q) {
            if (c1607h0.f5643s.isEmpty()) {
                c1607h0.f5639o.removeFrameCallback(this);
                c1607h0.f5646v = false;
            }
        }
    }
}
