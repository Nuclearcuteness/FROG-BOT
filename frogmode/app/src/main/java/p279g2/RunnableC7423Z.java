package p279g2;

import android.util.Pair;
import p003A2.C0039H;
import p288h2.C7547h;

/* renamed from: g2.Z */
/* loaded from: classes3.dex */
public final /* synthetic */ class RunnableC7423Z implements Runnable {

    /* renamed from: m */
    public final /* synthetic */ int f30536m;

    /* renamed from: n */
    public final /* synthetic */ C7429c0 f30537n;

    /* renamed from: o */
    public final /* synthetic */ Pair f30538o;

    public /* synthetic */ RunnableC7423Z(C7429c0 c7429c0, Pair pair, int i8) {
        this.f30536m = i8;
        this.f30537n = c7429c0;
        this.f30538o = pair;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f30536m) {
            case 0:
                C7547h c7547h = this.f30537n.f30558n.f30602h;
                Pair pair = this.f30538o;
                c7547h.mo269a(((Integer) pair.first).intValue(), (C0039H) pair.second);
                break;
            case 1:
                C7547h c7547h2 = this.f30537n.f30558n.f30602h;
                Pair pair2 = this.f30538o;
                c7547h2.mo274w(((Integer) pair2.first).intValue(), (C0039H) pair2.second);
                break;
            default:
                C7547h c7547h3 = this.f30537n.f30558n.f30602h;
                Pair pair3 = this.f30538o;
                c7547h3.mo273j(((Integer) pair3.first).intValue(), (C0039H) pair3.second);
                break;
        }
    }
}
