package p003A2;

/* renamed from: A2.Y */
/* loaded from: classes3.dex */
public final /* synthetic */ class RunnableC0055Y implements Runnable {

    /* renamed from: m */
    public final /* synthetic */ int f131m;

    /* renamed from: n */
    public final /* synthetic */ C0066e0 f132n;

    public /* synthetic */ RunnableC0055Y(C0066e0 c0066e0, int i8) {
        this.f131m = i8;
        this.f132n = c0066e0;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f131m) {
            case 0:
                this.f132n.f197V = true;
                break;
            case 1:
                this.f132n.m251z();
                break;
            default:
                C0066e0 c0066e0 = this.f132n;
                if (!c0066e0.f203b0) {
                    InterfaceC0036E interfaceC0036E = c0066e0.f180E;
                    interfaceC0036E.getClass();
                    interfaceC0036E.mo161v(c0066e0);
                    break;
                }
                break;
        }
    }
}
