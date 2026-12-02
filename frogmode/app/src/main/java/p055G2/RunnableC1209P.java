package p055G2;

import p199X1.AbstractC5617G;
import p403u3.C11272S;

/* renamed from: G2.P */
/* loaded from: classes3.dex */
public final /* synthetic */ class RunnableC1209P implements Runnable {

    /* renamed from: m */
    public final /* synthetic */ int f4170m = 0;

    /* renamed from: n */
    public final /* synthetic */ C11272S f4171n;

    /* renamed from: o */
    public final /* synthetic */ long f4172o;

    /* renamed from: p */
    public final /* synthetic */ int f4173p;

    public /* synthetic */ RunnableC1209P(C11272S c11272s, int i8, long j8) {
        this.f4171n = c11272s;
        this.f4173p = i8;
        this.f4172o = j8;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i8 = this.f4173p;
        long j8 = this.f4172o;
        C11272S c11272s = this.f4171n;
        int i9 = this.f4170m;
        c11272s.getClass();
        switch (i9) {
            case 0:
                String str = AbstractC5617G.f22445a;
                ((InterfaceC1211S) c11272s.f47927o).mo2490V(i8, j8);
                break;
            default:
                String str2 = AbstractC5617G.f22445a;
                ((InterfaceC1211S) c11272s.f47927o).mo2494p(i8, j8);
                break;
        }
    }

    public /* synthetic */ RunnableC1209P(C11272S c11272s, long j8, int i8) {
        this.f4171n = c11272s;
        this.f4172o = j8;
        this.f4173p = i8;
    }
}
