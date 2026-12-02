package p270f2;

import p038E3.C0767b;
import p172U1.InterfaceC4647C0;

/* renamed from: f2.V */
/* loaded from: classes3.dex */
public final /* synthetic */ class RunnableC7109V implements Runnable {

    /* renamed from: m */
    public final /* synthetic */ int f28585m;

    /* renamed from: n */
    public final /* synthetic */ long f28586n;

    /* renamed from: o */
    public final /* synthetic */ boolean f28587o;

    /* renamed from: p */
    public final /* synthetic */ InterfaceC4647C0 f28588p;

    public /* synthetic */ RunnableC7109V(InterfaceC4647C0 interfaceC4647C0, long j8, boolean z8, int i8) {
        this.f28585m = i8;
        this.f28588p = interfaceC4647C0;
        this.f28586n = j8;
        this.f28587o = z8;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f28585m) {
            case 0:
                ((C7111X) this.f28588p).f28593n.f28600e.mo2436d(this.f28586n, this.f28587o);
                break;
            default:
                ((C7127g0) ((C0767b) this.f28588p).f2694o).f28675d.mo2436d(this.f28586n, this.f28587o);
                break;
        }
    }
}
