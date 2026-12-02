package p418w2;

import p060G7.C1340h;

/* renamed from: w2.d */
/* loaded from: classes.dex */
public final /* synthetic */ class RunnableC11724d implements Runnable {

    /* renamed from: m */
    public final /* synthetic */ int f49591m;

    /* renamed from: n */
    public final /* synthetic */ C11725e f49592n;

    public /* synthetic */ RunnableC11724d(C11725e c11725e, int i8) {
        this.f49591m = i8;
        this.f49592n = c11725e;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f49591m) {
            case 0:
                C1340h c1340h = this.f49592n.f49595c;
                if (((C11725e) c1340h.f4624g) != null) {
                    c1340h.m2818i();
                    break;
                }
                break;
            default:
                C1340h c1340h2 = this.f49592n.f49595c;
                if (((C11725e) c1340h2.f4624g) != null && (c1340h2.f4618a & 3) != 0) {
                    c1340h2.m2818i();
                    break;
                }
                break;
        }
    }
}
