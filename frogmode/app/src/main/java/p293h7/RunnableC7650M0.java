package p293h7;

import p111M6.AbstractC3097c;
import p159S4.AbstractC4069E1;
import p340m7.C10222t;

/* renamed from: h7.M0 */
/* loaded from: classes.dex */
public final class RunnableC7650M0 extends C10222t implements Runnable {

    /* renamed from: q */
    public final long f31469q;

    public RunnableC7650M0(long j8, AbstractC3097c abstractC3097c) {
        super(abstractC3097c, abstractC3097c.mo620h());
        this.f31469q = j8;
    }

    @Override // p293h7.C7716x0
    /* renamed from: e0 */
    public final String mo13262e0() {
        return super.mo13262e0() + "(timeMillis=" + this.f31469q + ')';
    }

    @Override // java.lang.Runnable
    public final void run() {
        AbstractC7635F.m13236q(this.f31493o);
        m13330D(new C7648L0(AbstractC4069E1.m7230p(this.f31469q, " ms", new StringBuilder("Timed out waiting for ")), this));
    }
}
