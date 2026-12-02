package p279g2;

import android.util.Pair;
import p003A2.C0034D;
import p003A2.C0039H;
import p288h2.C7547h;

/* renamed from: g2.Y */
/* loaded from: classes3.dex */
public final /* synthetic */ class RunnableC7422Y implements Runnable {

    /* renamed from: m */
    public final /* synthetic */ int f30532m;

    /* renamed from: n */
    public final /* synthetic */ C7429c0 f30533n;

    /* renamed from: o */
    public final /* synthetic */ Pair f30534o;

    /* renamed from: p */
    public final /* synthetic */ C0034D f30535p;

    public /* synthetic */ RunnableC7422Y(C7429c0 c7429c0, Pair pair, C0034D c0034d, int i8) {
        this.f30532m = i8;
        this.f30533n = c7429c0;
        this.f30534o = pair;
        this.f30535p = c0034d;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f30532m) {
            case 0:
                C7547h c7547h = this.f30533n.f30558n.f30602h;
                Pair pair = this.f30534o;
                int intValue = ((Integer) pair.first).intValue();
                C0039H c0039h = (C0039H) pair.second;
                c0039h.getClass();
                c7547h.mo128E(intValue, c0039h, this.f30535p);
                break;
            default:
                C7547h c7547h2 = this.f30533n.f30558n.f30602h;
                Pair pair2 = this.f30534o;
                c7547h2.mo129J(((Integer) pair2.first).intValue(), (C0039H) pair2.second, this.f30535p);
                break;
        }
    }
}
