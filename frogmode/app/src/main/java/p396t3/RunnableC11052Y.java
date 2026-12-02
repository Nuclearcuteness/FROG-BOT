package p396t3;

import android.util.Log;
import p335m2.C10127h;
import p403u3.C11256B;
import p403u3.C11295n;

/* renamed from: t3.Y */
/* loaded from: classes3.dex */
public final /* synthetic */ class RunnableC11052Y implements Runnable {

    /* renamed from: m */
    public final /* synthetic */ int f46979m;

    /* renamed from: n */
    public final /* synthetic */ C11060b0 f46980n;

    public /* synthetic */ RunnableC11052Y(C11060b0 c11060b0, int i8) {
        this.f46979m = i8;
        this.f46980n = c11060b0;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f46979m) {
            case 0:
                C11060b0 c11060b0 = this.f46980n;
                c11060b0.getClass();
                C11295n c11295n = new C11295n(c11060b0.f47030a, c11060b0.f47032c.f47383a.mo17984c(), new C10127h(c11060b0), c11060b0.f47031b.f47353o.mo18082P0());
                c11060b0.f47039j = c11295n;
                Log.d("MediaBrowserCompat", "Connecting to a MediaBrowserService.");
                c11295n.f47981a.f47971b.connect();
                break;
            default:
                C11060b0 c11060b02 = this.f46980n;
                if (!c11060b02.f47040k && ((C11256B) c11060b02.f47038i.f31039m).f47883e.m18492a() == null) {
                    c11060b02.m18200b1();
                    break;
                }
                break;
        }
    }
}
