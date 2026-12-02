package p396t3;

import p003A2.C0087p;
import p320k5.C9091K6;

/* renamed from: t3.d */
/* loaded from: classes3.dex */
public final /* synthetic */ class RunnableC11065d implements Runnable {

    /* renamed from: m */
    public final /* synthetic */ int f47056m;

    /* renamed from: n */
    public final /* synthetic */ C11008B0 f47057n;

    /* renamed from: o */
    public final /* synthetic */ C11114t0 f47058o;

    public /* synthetic */ RunnableC11065d(C11008B0 c11008b0, C11114t0 c11114t0, int i8) {
        this.f47056m = i8;
        this.f47057n = c11008b0;
        this.f47058o = c11114t0;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f47056m) {
            case 0:
                C11008B0 c11008b0 = this.f47057n;
                if (!c11008b0.m18003k()) {
                    if (c11008b0.f46784A) {
                        C11114t0 c11114t0 = this.f47058o;
                        if (!C11008B0.m17993l(c11114t0)) {
                            if (c11008b0.m18002j(c11114t0)) {
                                c11008b0.f46784A = false;
                            }
                        }
                    }
                    c11008b0.f46792e.getClass();
                    break;
                }
                break;
            case 1:
                this.f47057n.f46794g.m18246S1(this.f47058o, Integer.MIN_VALUE, 7, BinderC11082i1.m18226U1(new C9091K6(25)));
                break;
            case 2:
                this.f47057n.f46794g.m18246S1(this.f47058o, Integer.MIN_VALUE, 12, BinderC11082i1.m18226U1(new C9091K6(28)));
                break;
            case 3:
                this.f47057n.f46794g.m18246S1(this.f47058o, Integer.MIN_VALUE, 11, BinderC11082i1.m18226U1(new C9091K6(24)));
                break;
            case 4:
                this.f47057n.f46794g.m18246S1(this.f47058o, Integer.MIN_VALUE, 3, BinderC11082i1.m18226U1(new C11049W0(4)));
                break;
            case 5:
                this.f47057n.f46794g.m18246S1(this.f47058o, Integer.MIN_VALUE, 1, BinderC11082i1.m18226U1(new C9091K6(21)));
                break;
            case 6:
                BinderC11082i1 binderC11082i1 = this.f47057n.f46794g;
                C11114t0 c11114t02 = this.f47058o;
                binderC11082i1.getClass();
                binderC11082i1.m18246S1(c11114t02, Integer.MIN_VALUE, 1, BinderC11082i1.m18226U1(new C0087p(binderC11082i1, 26, c11114t02)));
                break;
            case 7:
                BinderC11082i1 binderC11082i12 = this.f47057n.f46794g;
                C11114t0 c11114t03 = this.f47058o;
                binderC11082i12.getClass();
                binderC11082i12.m18246S1(c11114t03, Integer.MIN_VALUE, 1, BinderC11082i1.m18226U1(new C0087p(binderC11082i12, 26, c11114t03)));
                break;
            case 8:
                this.f47057n.f46794g.m18246S1(this.f47058o, Integer.MIN_VALUE, 1, BinderC11082i1.m18226U1(new C9091K6(21)));
                break;
            default:
                this.f47057n.f46794g.m18246S1(this.f47058o, Integer.MIN_VALUE, 9, BinderC11082i1.m18226U1(new C9091K6(29)));
                break;
        }
    }
}
