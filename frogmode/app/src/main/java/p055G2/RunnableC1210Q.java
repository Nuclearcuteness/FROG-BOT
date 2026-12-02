package p055G2;

import p199X1.AbstractC5617G;
import p279g2.C7436g;
import p403u3.C11272S;

/* renamed from: G2.Q */
/* loaded from: classes3.dex */
public final /* synthetic */ class RunnableC1210Q implements Runnable {

    /* renamed from: m */
    public final /* synthetic */ int f4174m;

    /* renamed from: n */
    public final /* synthetic */ C11272S f4175n;

    /* renamed from: o */
    public final /* synthetic */ C7436g f4176o;

    public /* synthetic */ RunnableC1210Q(C11272S c11272s, C7436g c7436g, int i8) {
        this.f4174m = i8;
        this.f4175n = c11272s;
        this.f4176o = c7436g;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f4174m) {
            case 0:
                C11272S c11272s = this.f4175n;
                c11272s.getClass();
                String str = AbstractC5617G.f22445a;
                ((InterfaceC1211S) c11272s.f47927o).mo2487L(this.f4176o);
                break;
            default:
                C11272S c11272s2 = this.f4175n;
                C7436g c7436g = this.f4176o;
                c11272s2.getClass();
                synchronized (c7436g) {
                }
                InterfaceC1211S interfaceC1211S = (InterfaceC1211S) c11272s2.f47927o;
                String str2 = AbstractC5617G.f22445a;
                interfaceC1211S.mo2492e(c7436g);
                break;
        }
    }
}
