package p055G2;

/* renamed from: G2.u */
/* loaded from: classes3.dex */
public final /* synthetic */ class RunnableC1236u implements Runnable {

    /* renamed from: m */
    public final /* synthetic */ int f4285m;

    /* renamed from: n */
    public final /* synthetic */ InterfaceC1212T f4286n;

    public /* synthetic */ RunnableC1236u(InterfaceC1212T interfaceC1212T, int i8) {
        this.f4285m = i8;
        this.f4286n = interfaceC1212T;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f4285m) {
            case 0:
                this.f4286n.mo1079s();
                break;
            case 1:
                this.f4286n.mo1075j();
                break;
            default:
                this.f4286n.mo1071f();
                break;
        }
    }
}
