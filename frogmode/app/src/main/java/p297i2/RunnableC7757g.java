package p297i2;

import java.util.Set;
import p186V6.InterfaceC5042c;
import p188W.InterfaceC5122Z;
import p199X1.AbstractC5617G;
import p288h2.C7541b;
import p300i5.AbstractC7979T1;

/* renamed from: i2.g */
/* loaded from: classes3.dex */
public final /* synthetic */ class RunnableC7757g implements Runnable {

    /* renamed from: m */
    public final /* synthetic */ int f31717m = 0;

    /* renamed from: n */
    public final /* synthetic */ boolean f31718n;

    /* renamed from: o */
    public final /* synthetic */ Object f31719o;

    public /* synthetic */ RunnableC7757g(C7541b c7541b, boolean z8) {
        this.f31719o = c7541b;
        this.f31718n = z8;
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean z8 = this.f31718n;
        Object obj = this.f31719o;
        switch (this.f31717m) {
            case 0:
                C7541b c7541b = (C7541b) obj;
                c7541b.getClass();
                String str = AbstractC5617G.f22445a;
                ((InterfaceC7760j) c7541b.f31040n).mo8990l(z8);
                break;
            default:
                Set set = AbstractC7979T1.f33363a;
                ((InterfaceC5042c) ((InterfaceC5122Z) obj).getValue()).mo350c(Boolean.valueOf(z8));
                break;
        }
    }

    public /* synthetic */ RunnableC7757g(boolean z8, InterfaceC5122Z interfaceC5122Z) {
        this.f31718n = z8;
        this.f31719o = interfaceC5122Z;
    }
}
