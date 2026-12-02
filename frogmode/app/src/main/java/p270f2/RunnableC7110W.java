package p270f2;

import p038E3.C0767b;
import p172U1.InterfaceC4647C0;

/* renamed from: f2.W */
/* loaded from: classes3.dex */
public final /* synthetic */ class RunnableC7110W implements Runnable {

    /* renamed from: m */
    public final /* synthetic */ int f28589m;

    /* renamed from: n */
    public final /* synthetic */ float f28590n;

    /* renamed from: o */
    public final /* synthetic */ InterfaceC4647C0 f28591o;

    public /* synthetic */ RunnableC7110W(InterfaceC4647C0 interfaceC4647C0, float f8, int i8) {
        this.f28589m = i8;
        this.f28591o = interfaceC4647C0;
        this.f28590n = f8;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f28589m) {
            case 0:
                ((C7111X) this.f28591o).f28593n.f28600e.mo2437f(this.f28590n);
                break;
            default:
                ((C7127g0) ((C0767b) this.f28591o).f2694o).f28675d.mo2437f(this.f28590n);
                break;
        }
    }
}
