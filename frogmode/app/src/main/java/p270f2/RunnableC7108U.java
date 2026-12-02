package p270f2;

import p038E3.C0767b;
import p172U1.InterfaceC4647C0;

/* renamed from: f2.U */
/* loaded from: classes3.dex */
public final /* synthetic */ class RunnableC7108U implements Runnable {

    /* renamed from: m */
    public final /* synthetic */ int f28581m;

    /* renamed from: n */
    public final /* synthetic */ int f28582n;

    /* renamed from: o */
    public final /* synthetic */ int f28583o;

    /* renamed from: p */
    public final /* synthetic */ InterfaceC4647C0 f28584p;

    public /* synthetic */ RunnableC7108U(InterfaceC4647C0 interfaceC4647C0, int i8, int i9, int i10) {
        this.f28581m = i10;
        this.f28584p = interfaceC4647C0;
        this.f28582n = i8;
        this.f28583o = i9;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f28581m) {
            case 0:
                ((C7111X) this.f28584p).f28593n.f28600e.mo2434b(this.f28582n, this.f28583o);
                break;
            default:
                ((C7127g0) ((C0767b) this.f28584p).f2694o).f28675d.mo2434b(this.f28582n, this.f28583o);
                break;
        }
    }
}
