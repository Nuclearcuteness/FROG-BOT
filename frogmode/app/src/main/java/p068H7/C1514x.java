package p068H7;

import java.io.IOException;
import p016B7.AbstractC0387c;
import p136P7.C3577M;
import p136P7.C3588j;
import p136P7.InterfaceC3575K;
import p188W.AbstractC5147m;
import p195W6.AbstractC5444k;
import p349o.AbstractC10303E;

/* renamed from: H7.x */
/* loaded from: classes.dex */
public final class C1514x implements InterfaceC3575K, AutoCloseable {

    /* renamed from: m */
    public final long f5332m;

    /* renamed from: n */
    public boolean f5333n;

    /* renamed from: o */
    public final C3588j f5334o = new C3588j();

    /* renamed from: p */
    public final C3588j f5335p = new C3588j();

    /* renamed from: q */
    public boolean f5336q;

    /* renamed from: r */
    public final /* synthetic */ C1516z f5337r;

    public C1514x(C1516z c1516z, long j8, boolean z8) {
        this.f5337r = c1516z;
        this.f5332m = j8;
        this.f5333n = z8;
    }

    @Override // p136P7.InterfaceC3575K
    /* renamed from: a */
    public final C3577M mo1176a() {
        return this.f5337r.f5349k;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        long j8;
        C1516z c1516z = this.f5337r;
        synchronized (c1516z) {
            this.f5336q = true;
            C3588j c3588j = this.f5335p;
            j8 = c3588j.f12991n;
            c3588j.m6659b();
            c1516z.notifyAll();
        }
        if (j8 > 0) {
            byte[] bArr = AbstractC0387c.f1313a;
            this.f5337r.f5340b.m3236m(j8);
        }
        this.f5337r.m3250a();
    }

    @Override // p136P7.InterfaceC3575K
    /* renamed from: d */
    public final long mo1177d(C3588j c3588j, long j8) {
        Throwable th;
        boolean z8;
        long j9;
        AbstractC5444k.m9028h(c3588j, "sink");
        long j10 = 0;
        if (j8 < 0) {
            throw new IllegalArgumentException(AbstractC10303E.m16468v(j8, "byteCount < 0: ").toString());
        }
        while (true) {
            C1516z c1516z = this.f5337r;
            synchronized (c1516z) {
                c1516z.f5349k.m6636i();
                try {
                    if (c1516z.m3255f() == 0 || this.f5333n) {
                        th = null;
                    } else {
                        th = c1516z.f5352n;
                        if (th == null) {
                            int m3255f = c1516z.m3255f();
                            AbstractC5147m.m8454y(m3255f);
                            th = new C1490F(m3255f);
                        }
                    }
                    if (this.f5336q) {
                        throw new IOException("stream closed");
                    }
                    C3588j c3588j2 = this.f5335p;
                    long j11 = c3588j2.f12991n;
                    z8 = false;
                    if (j11 > j10) {
                        j9 = c3588j2.mo1177d(c3588j, Math.min(j8, j11));
                        long j12 = c1516z.f5341c + j9;
                        c1516z.f5341c = j12;
                        long j13 = j12 - c1516z.f5342d;
                        if (th == null && j13 >= c1516z.f5340b.f5286B.m3195a() / 2) {
                            c1516z.f5340b.m3239u(c1516z.f5339a, j13);
                            c1516z.f5342d = c1516z.f5341c;
                        }
                    } else {
                        if (!this.f5333n && th == null) {
                            c1516z.m3261l();
                            z8 = true;
                        }
                        j9 = -1;
                    }
                    c1516z.f5349k.m3249l();
                } catch (Throwable th2) {
                    c1516z.f5349k.m3249l();
                    throw th2;
                }
            }
            if (!z8) {
                if (j9 != -1) {
                    return j9;
                }
                if (th == null) {
                    return -1L;
                }
                throw th;
            }
            j10 = 0;
        }
    }
}
