package p396t3;

import p055G2.ExecutorC1233r;
import p339m6.C10176a;

/* renamed from: t3.t */
/* loaded from: classes3.dex */
public final /* synthetic */ class RunnableC11113t implements Runnable {

    /* renamed from: m */
    public final /* synthetic */ int f47305m;

    /* renamed from: n */
    public final /* synthetic */ C11125x f47306n;

    /* renamed from: o */
    public final /* synthetic */ C11122w f47307o;

    public /* synthetic */ RunnableC11113t(C11125x c11125x, C11122w c11122w, int i8) {
        this.f47305m = i8;
        this.f47306n = c11125x;
        this.f47307o = c11122w;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f47305m) {
            case 0:
                C11125x c11125x = this.f47306n;
                C11122w c11122w = this.f47307o;
                c11125x.f47370u = c11122w;
                if (c11125x.f47371v) {
                    c11125x.m16290n(c11122w);
                }
                c11125x.mo11832c(new RunnableC11113t(c11125x, c11122w, 1), new ExecutorC1233r(2, c11125x));
                break;
            default:
                C11125x c11125x2 = this.f47306n;
                C11122w c11122w2 = this.f47307o;
                if (c11125x2.f43547m instanceof C10176a) {
                    c11122w2.m18387X0();
                    break;
                }
                break;
        }
    }
}
