package p083J5;

import p064H2.C1426f;
import p118N5.C3196p;
import p189W0.C5179E;

/* renamed from: J5.t */
/* loaded from: classes3.dex */
public final class RunnableC1948t implements Runnable {

    /* renamed from: m */
    public final /* synthetic */ int f7023m;

    /* renamed from: n */
    public final /* synthetic */ int f7024n;

    /* renamed from: o */
    public final /* synthetic */ Object f7025o;

    public /* synthetic */ RunnableC1948t(Object obj, int i8, int i9) {
        this.f7023m = i9;
        this.f7025o = obj;
        this.f7024n = i8;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f7023m) {
            case 0:
                C1950v c1950v = (C1950v) this.f7025o;
                c1950v.f7033N.m2195c(this.f7024n);
                break;
            case 1:
                ((C3196p) this.f7025o).m5591g(this.f7024n);
                break;
            default:
                C1426f c1426f = (C1426f) ((C5179E) this.f7025o).f20878n;
                if (c1426f != null) {
                    c1426f.m3121n(this.f7024n);
                    break;
                }
                break;
        }
    }
}
