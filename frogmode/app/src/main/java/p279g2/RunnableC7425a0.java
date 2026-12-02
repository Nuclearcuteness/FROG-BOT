package p279g2;

import android.util.Pair;
import p003A2.C0034D;
import p003A2.C0039H;
import p003A2.C0105y;
import p288h2.C7547h;

/* renamed from: g2.a0 */
/* loaded from: classes3.dex */
public final /* synthetic */ class RunnableC7425a0 implements Runnable {

    /* renamed from: m */
    public final /* synthetic */ int f30541m;

    /* renamed from: n */
    public final /* synthetic */ C7429c0 f30542n;

    /* renamed from: o */
    public final /* synthetic */ Pair f30543o;

    /* renamed from: p */
    public final /* synthetic */ C0105y f30544p;

    /* renamed from: q */
    public final /* synthetic */ C0034D f30545q;

    public /* synthetic */ RunnableC7425a0(C7429c0 c7429c0, Pair pair, C0105y c0105y, C0034D c0034d, int i8) {
        this.f30541m = i8;
        this.f30542n = c7429c0;
        this.f30543o = pair;
        this.f30544p = c0105y;
        this.f30545q = c0034d;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f30541m) {
            case 0:
                C7547h c7547h = this.f30542n.f30558n.f30602h;
                Pair pair = this.f30543o;
                c7547h.mo132h(((Integer) pair.first).intValue(), (C0039H) pair.second, this.f30544p, this.f30545q);
                break;
            default:
                C7547h c7547h2 = this.f30542n.f30558n.f30602h;
                Pair pair2 = this.f30543o;
                c7547h2.mo133i(((Integer) pair2.first).intValue(), (C0039H) pair2.second, this.f30544p, this.f30545q);
                break;
        }
    }
}
