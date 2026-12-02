package p335m2;

/* renamed from: m2.k */
/* loaded from: classes3.dex */
public final /* synthetic */ class RunnableC10130k implements Runnable {

    /* renamed from: m */
    public final /* synthetic */ int f43378m;

    /* renamed from: n */
    public final /* synthetic */ C10132m f43379n;

    /* renamed from: o */
    public final /* synthetic */ Object f43380o;

    public /* synthetic */ RunnableC10130k(C10132m c10132m, InterfaceC10133n interfaceC10133n, int i8) {
        this.f43378m = i8;
        this.f43379n = c10132m;
        this.f43380o = interfaceC10133n;
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [java.lang.Object, m2.n] */
    /* JADX WARN: Type inference failed for: r2v1, types: [java.lang.Object, m2.n] */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.lang.Object, m2.n] */
    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f43378m) {
            case 0:
                C10132m c10132m = this.f43379n;
                this.f43380o.mo274w(c10132m.f43383a, c10132m.f43384b);
                break;
            case 1:
                C10132m c10132m2 = this.f43379n;
                this.f43380o.mo273j(c10132m2.f43383a, c10132m2.f43384b);
                break;
            default:
                C10132m c10132m3 = this.f43379n;
                this.f43380o.mo269a(c10132m3.f43383a, c10132m3.f43384b);
                break;
        }
    }
}
