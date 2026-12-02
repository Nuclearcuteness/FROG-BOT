package p028D1;

import java.util.concurrent.ThreadPoolExecutor;
import p213Y6.AbstractC5779a;
import p247c4.C6502k;

/* renamed from: D1.n */
/* loaded from: classes.dex */
public final class C0542n extends AbstractC5779a {

    /* renamed from: g */
    public final /* synthetic */ AbstractC5779a f1911g;

    /* renamed from: h */
    public final /* synthetic */ ThreadPoolExecutor f1912h;

    public C0542n(AbstractC5779a abstractC5779a, ThreadPoolExecutor threadPoolExecutor) {
        this.f1911g = abstractC5779a;
        this.f1912h = threadPoolExecutor;
    }

    @Override // p213Y6.AbstractC5779a
    /* renamed from: G */
    public final void mo1330G(Throwable th) {
        ThreadPoolExecutor threadPoolExecutor = this.f1912h;
        try {
            this.f1911g.mo1330G(th);
        } finally {
            threadPoolExecutor.shutdown();
        }
    }

    @Override // p213Y6.AbstractC5779a
    /* renamed from: H */
    public final void mo1331H(C6502k c6502k) {
        ThreadPoolExecutor threadPoolExecutor = this.f1912h;
        try {
            this.f1911g.mo1331H(c6502k);
        } finally {
            threadPoolExecutor.shutdown();
        }
    }
}
