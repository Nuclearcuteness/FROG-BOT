package p396t3;

/* renamed from: t3.J */
/* loaded from: classes3.dex */
public final /* synthetic */ class RunnableC11023J implements Runnable {

    /* renamed from: m */
    public final /* synthetic */ int f46861m;

    /* renamed from: n */
    public final /* synthetic */ C11046V f46862n;

    public /* synthetic */ RunnableC11023J(C11046V c11046v, int i8) {
        this.f46861m = i8;
        this.f46862n = c11046v;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f46861m) {
            case 0:
                C11046V c11046v = this.f46862n;
                ServiceConnectionC11040S serviceConnectionC11040S = c11046v.f46958n;
                if (serviceConnectionC11040S != null) {
                    c11046v.f46948d.unbindService(serviceConnectionC11040S);
                    c11046v.f46958n = null;
                }
                c11046v.f46947c.f47079e.clear();
                break;
            default:
                C11046V c11046v2 = this.f46862n;
                C11094m1 c11094m1 = c11046v2.f46943H;
                if (c11094m1 != null) {
                    c11046v2.m18140o1(c11094m1, C11088k1.f47154c);
                    break;
                }
                break;
        }
    }
}
