package p095L;

import android.os.CancellationSignal;
import p078J.C1860h0;
import p112N.C3117N;
import p137Q0.C3616L;
import p293h7.C7636F0;

/* renamed from: L.s */
/* loaded from: classes3.dex */
public final /* synthetic */ class C2766s implements CancellationSignal.OnCancelListener {

    /* renamed from: a */
    public final /* synthetic */ int f9793a;

    /* renamed from: b */
    public final /* synthetic */ Object f9794b;

    public /* synthetic */ C2766s(int i8, Object obj) {
        this.f9793a = i8;
        this.f9794b = obj;
    }

    @Override // android.os.CancellationSignal.OnCancelListener
    public final void onCancel() {
        switch (this.f9793a) {
            case 0:
                C3117N c3117n = (C3117N) this.f9794b;
                if (c3117n != null) {
                    C1860h0 c1860h0 = c3117n.f11163d;
                    if (c1860h0 != null) {
                        c1860h0.m3922e(C3616L.f13119b);
                    }
                    C1860h0 c1860h02 = c3117n.f11163d;
                    if (c1860h02 != null) {
                        c1860h02.m3923f(C3616L.f13119b);
                        break;
                    }
                }
                break;
            default:
                ((C7636F0) this.f9794b).mo13203c(null);
                break;
        }
    }
}
