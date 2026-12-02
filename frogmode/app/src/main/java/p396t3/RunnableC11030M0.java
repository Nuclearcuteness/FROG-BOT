package p396t3;

import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import java.util.HashMap;
import org.chromium.net.C10375b;
import p133P4.RunnableC3522m;
import p199X1.AbstractC5617G;
import p225a2.C5885i;
import p317k2.C8991t;

/* renamed from: t3.M0 */
/* loaded from: classes3.dex */
public final /* synthetic */ class RunnableC11030M0 implements Runnable {

    /* renamed from: m */
    public final /* synthetic */ int f46894m;

    /* renamed from: n */
    public final /* synthetic */ AbstractServiceC11034O0 f46895n;

    /* renamed from: o */
    public final /* synthetic */ C11120v0 f46896o;

    public /* synthetic */ RunnableC11030M0(AbstractServiceC11034O0 abstractServiceC11034O0, C11120v0 c11120v0, int i8) {
        this.f46894m = i8;
        this.f46895n = abstractServiceC11034O0;
        this.f46896o = c11120v0;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f46894m) {
            case 0:
                AbstractServiceC11034O0 abstractServiceC11034O0 = this.f46895n;
                C11096n0 m18034b = abstractServiceC11034O0.m18034b(null);
                C11120v0 c11120v0 = this.f46896o;
                HashMap hashMap = m18034b.f47238s;
                boolean containsKey = hashMap.containsKey(c11120v0);
                C11008B0 c11008b0 = c11120v0.f47328a;
                if (!containsKey) {
                    AbstractServiceC11034O0 abstractServiceC11034O02 = m18034b.f47232m;
                    C11093m0 c11093m0 = new C11093m0(m18034b, abstractServiceC11034O02, c11120v0);
                    Bundle bundle = new Bundle();
                    bundle.putBoolean("androidx.media3.session.MediaNotificationManager", true);
                    C11130y1 c11130y1 = c11008b0.f46797j;
                    abstractServiceC11034O02.getClass();
                    c11130y1.getClass();
                    Bundle bundle2 = Bundle.EMPTY;
                    AbstractC5617G.m9256A();
                    Bundle bundle3 = new Bundle(bundle);
                    Looper mainLooper = Looper.getMainLooper();
                    mainLooper.getClass();
                    C11125x c11125x = new C11125x(mainLooper);
                    AbstractC5617G.m9285b0(new Handler(mainLooper), new RunnableC11113t(c11125x, new C11122w(abstractServiceC11034O02, c11130y1, bundle3, c11093m0, mainLooper, c11125x, c11130y1.f47383a.mo17983b() ? new C8991t(new C5885i(abstractServiceC11034O02)) : null), 0));
                    hashMap.put(c11120v0, new C11090l0(c11125x));
                    c11125x.mo11832c(new RunnableC3522m(m18034b, c11125x, c11093m0, c11120v0, 5), m18034b.f47236q);
                }
                c11008b0.f46810w = new C10375b(13, abstractServiceC11034O0);
                break;
            default:
                C11096n0 m18034b2 = this.f46895n.m18034b(null);
                C11120v0 c11120v02 = this.f46896o;
                C11090l0 c11090l0 = (C11090l0) m18034b2.f47238s.remove(c11120v02);
                if (c11090l0 != null) {
                    C11122w.m18385Y0(c11090l0.f47159a);
                }
                c11120v02.f47328a.f46810w = null;
                break;
        }
    }
}
