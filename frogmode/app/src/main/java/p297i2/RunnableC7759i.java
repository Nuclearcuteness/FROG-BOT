package p297i2;

import p199X1.AbstractC5617G;
import p279g2.C7436g;
import p288h2.C7541b;

/* renamed from: i2.i */
/* loaded from: classes3.dex */
public final /* synthetic */ class RunnableC7759i implements Runnable {

    /* renamed from: m */
    public final /* synthetic */ int f31723m;

    /* renamed from: n */
    public final /* synthetic */ C7541b f31724n;

    /* renamed from: o */
    public final /* synthetic */ C7436g f31725o;

    public /* synthetic */ RunnableC7759i(C7541b c7541b, C7436g c7436g, int i8) {
        this.f31723m = i8;
        this.f31724n = c7541b;
        this.f31725o = c7436g;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f31723m) {
            case 0:
                C7541b c7541b = this.f31724n;
                c7541b.getClass();
                String str = AbstractC5617G.f22445a;
                ((InterfaceC7760j) c7541b.f31040n).mo8995t(this.f31725o);
                break;
            default:
                C7541b c7541b2 = this.f31724n;
                C7436g c7436g = this.f31725o;
                c7541b2.getClass();
                synchronized (c7436g) {
                }
                InterfaceC7760j interfaceC7760j = (InterfaceC7760j) c7541b2.f31040n;
                String str2 = AbstractC5617G.f22445a;
                interfaceC7760j.mo8960B(c7436g);
                break;
        }
    }
}
