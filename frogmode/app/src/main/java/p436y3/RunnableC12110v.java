package p436y3;

import p012B3.C0335e;
import p335m2.C10127h;

/* renamed from: y3.v */
/* loaded from: classes3.dex */
public final class RunnableC12110v implements Runnable {

    /* renamed from: m */
    public final /* synthetic */ int f51071m;

    /* renamed from: n */
    public final /* synthetic */ int f51072n;

    /* renamed from: o */
    public final /* synthetic */ C0335e f51073o;

    public /* synthetic */ RunnableC12110v(C0335e c0335e, int i8, int i9) {
        this.f51071m = i9;
        this.f51073o = c0335e;
        this.f51072n = i8;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f51071m) {
            case 0:
                C12066A c12066a = ((C12112x) ((C10127h) this.f51073o.f1111f).f43376p).f51099t;
                if (c12066a != null) {
                    c12066a.m19233j(this.f51072n);
                    break;
                }
                break;
            default:
                C12066A c12066a2 = ((C12112x) ((C10127h) this.f51073o.f1111f).f43376p).f51099t;
                if (c12066a2 != null) {
                    c12066a2.m19234k(this.f51072n);
                    break;
                }
                break;
        }
    }
}
