package p068H7;

import java.net.SocketTimeoutException;
import p136P7.C3584f;
import p188W.AbstractC5147m;

/* renamed from: H7.y */
/* loaded from: classes.dex */
public final class C1515y extends C3584f {

    /* renamed from: m */
    public final /* synthetic */ C1516z f5338m;

    public C1515y(C1516z c1516z) {
        this.f5338m = c1516z;
    }

    @Override // p136P7.C3584f
    /* renamed from: k */
    public final void mo2004k() {
        this.f5338m.m3254e(9);
        C1508r c1508r = this.f5338m.f5340b;
        synchronized (c1508r) {
            long j8 = c1508r.f5309z;
            long j9 = c1508r.f5308y;
            if (j8 < j9) {
                return;
            }
            c1508r.f5308y = j9 + 1;
            c1508r.f5285A = System.nanoTime() + 1000000000;
            c1508r.f5303t.m1499c(new C1506p(AbstractC5147m.m8448s(new StringBuilder(), c1508r.f5298o, " ping"), c1508r), 0L);
        }
    }

    /* renamed from: l */
    public final void m3249l() {
        if (m6637j()) {
            throw new SocketTimeoutException("timeout");
        }
    }
}
