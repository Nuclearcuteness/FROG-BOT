package p270f2;

import p199X1.AbstractC5617G;
import p288h2.C7541b;
import p297i2.InterfaceC7760j;

/* renamed from: f2.E */
/* loaded from: classes3.dex */
public final /* synthetic */ class RunnableC7093E implements Runnable {

    /* renamed from: m */
    public final /* synthetic */ int f28528m;

    /* renamed from: n */
    public final /* synthetic */ Object f28529n;

    /* renamed from: o */
    public final /* synthetic */ long f28530o;

    public /* synthetic */ RunnableC7093E(Object obj, long j8, int i8) {
        this.f28528m = i8;
        this.f28529n = obj;
        this.f28530o = j8;
    }

    @Override // java.lang.Runnable
    public final void run() {
        long j8 = this.f28530o;
        Object obj = this.f28529n;
        switch (this.f28528m) {
            case 0:
                ((C7094F) obj).f28542j.mo1236d(j8, false);
                break;
            case 1:
                ((C7094F) obj).f28542j.mo1236d(j8, true);
                break;
            default:
                C7541b c7541b = (C7541b) obj;
                c7541b.getClass();
                String str = AbstractC5617G.f22445a;
                ((InterfaceC7760j) c7541b.f31040n).mo8961C(j8);
                break;
        }
    }
}
