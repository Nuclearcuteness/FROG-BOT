package p297i2;

import p199X1.AbstractC5617G;
import p288h2.C7541b;

/* renamed from: i2.f */
/* loaded from: classes3.dex */
public final /* synthetic */ class RunnableC7756f implements Runnable {

    /* renamed from: m */
    public final /* synthetic */ int f31714m;

    /* renamed from: n */
    public final /* synthetic */ C7541b f31715n;

    /* renamed from: o */
    public final /* synthetic */ Exception f31716o;

    public /* synthetic */ RunnableC7756f(C7541b c7541b, Exception exc, int i8) {
        this.f31714m = i8;
        this.f31715n = c7541b;
        this.f31716o = exc;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Exception exc = this.f31716o;
        C7541b c7541b = this.f31715n;
        int i8 = this.f31714m;
        c7541b.getClass();
        switch (i8) {
            case 0:
                String str = AbstractC5617G.f22445a;
                ((InterfaceC7760j) c7541b.f31040n).mo8964G(exc);
                break;
            default:
                String str2 = AbstractC5617G.f22445a;
                ((InterfaceC7760j) c7541b.f31040n).mo8998x(exc);
                break;
        }
    }
}
