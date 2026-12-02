package p270f2;

/* renamed from: f2.m0 */
/* loaded from: classes3.dex */
public final /* synthetic */ class RunnableC7139m0 implements Runnable {

    /* renamed from: m */
    public final /* synthetic */ C7147q0 f28733m;

    /* renamed from: n */
    public final /* synthetic */ boolean f28734n;

    /* renamed from: o */
    public final /* synthetic */ InterfaceC7145p0 f28735o;

    public /* synthetic */ RunnableC7139m0(C7147q0 c7147q0, boolean z8, InterfaceC7145p0 interfaceC7145p0) {
        this.f28733m = c7147q0;
        this.f28734n = z8;
        this.f28735o = interfaceC7145p0;
    }

    @Override // java.lang.Runnable
    public final void run() {
        InterfaceC7145p0 interfaceC7145p0;
        C7147q0 c7147q0 = this.f28733m;
        boolean z8 = this.f28734n;
        InterfaceC7145p0 interfaceC7145p02 = this.f28735o;
        c7147q0.getClass();
        try {
            synchronized (c7147q0.f28747e) {
                try {
                    if (c7147q0.f28749g && z8) {
                        return;
                    }
                    while (true) {
                        synchronized (c7147q0.f28747e) {
                            interfaceC7145p0 = (InterfaceC7145p0) c7147q0.f28748f.poll();
                        }
                        if (interfaceC7145p0 == null) {
                            interfaceC7145p02.run();
                            return;
                        }
                        interfaceC7145p0.run();
                    }
                } finally {
                }
            }
        } catch (Exception e3) {
            c7147q0.m12476b(e3);
        }
    }
}
