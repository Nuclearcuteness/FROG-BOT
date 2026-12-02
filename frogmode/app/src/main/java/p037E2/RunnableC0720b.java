package p037E2;

import p003A2.C0039H;
import p134P5.C3540c;
import p199X1.AbstractC5617G;
import p288h2.C7540a;
import p288h2.C7541b;
import p288h2.C7545f;
import p288h2.C7547h;
import p297i2.InterfaceC7760j;
import p301i6.AbstractC8318Q;
import p301i6.AbstractC8367u;

/* renamed from: E2.b */
/* loaded from: classes3.dex */
public final /* synthetic */ class RunnableC0720b implements Runnable {

    /* renamed from: m */
    public final /* synthetic */ int f2511m;

    /* renamed from: n */
    public final /* synthetic */ int f2512n;

    /* renamed from: o */
    public final /* synthetic */ long f2513o;

    /* renamed from: p */
    public final /* synthetic */ long f2514p;

    /* renamed from: q */
    public final /* synthetic */ Object f2515q;

    public /* synthetic */ RunnableC0720b(Object obj, int i8, long j8, long j9, int i9) {
        this.f2511m = i9;
        this.f2515q = obj;
        this.f2512n = i8;
        this.f2513o = j8;
        this.f2514p = j9;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Object obj = this.f2515q;
        switch (this.f2511m) {
            case 0:
                C7547h c7547h = ((C0721c) obj).f2517b;
                C3540c c3540c = c7547h.f31055p;
                C7540a m13069X = c7547h.m13069X(((AbstractC8318Q) c3540c.f12844n).isEmpty() ? null : (C0039H) AbstractC8367u.m13987p((AbstractC8318Q) c3540c.f12844n));
                c7547h.m13073b0(m13069X, 1006, new C7545f(m13069X, this.f2512n, this.f2513o, this.f2514p));
                break;
            default:
                C7541b c7541b = (C7541b) obj;
                c7541b.getClass();
                String str = AbstractC5617G.f22445a;
                ((InterfaceC7760j) c7541b.f31040n).mo8973U(this.f2512n, this.f2513o, this.f2514p);
                break;
        }
    }
}
