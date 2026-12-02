package p068H7;

import java.io.Closeable;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.Socket;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import p016B7.AbstractC0387c;
import p034D7.C0641b;
import p034D7.C0643d;
import p136P7.C3567C;
import p136P7.C3569E;
import p136P7.C3588j;
import p188W.AbstractC5147m;
import p195W6.AbstractC5444k;

/* renamed from: H7.r */
/* loaded from: classes.dex */
public final class C1508r implements Closeable, AutoCloseable {

    /* renamed from: L */
    public static final C1489E f5284L;

    /* renamed from: A */
    public long f5285A;

    /* renamed from: B */
    public final C1489E f5286B;

    /* renamed from: C */
    public C1489E f5287C;

    /* renamed from: D */
    public long f5288D;

    /* renamed from: E */
    public long f5289E;

    /* renamed from: F */
    public long f5290F;

    /* renamed from: G */
    public long f5291G;

    /* renamed from: H */
    public final Socket f5292H;

    /* renamed from: I */
    public final C1485A f5293I;

    /* renamed from: J */
    public final C1503m f5294J;

    /* renamed from: K */
    public final LinkedHashSet f5295K;

    /* renamed from: m */
    public final AbstractC1499i f5296m;

    /* renamed from: n */
    public final LinkedHashMap f5297n = new LinkedHashMap();

    /* renamed from: o */
    public final String f5298o;

    /* renamed from: p */
    public int f5299p;

    /* renamed from: q */
    public int f5300q;

    /* renamed from: r */
    public boolean f5301r;

    /* renamed from: s */
    public final C0643d f5302s;

    /* renamed from: t */
    public final C0641b f5303t;

    /* renamed from: u */
    public final C0641b f5304u;

    /* renamed from: v */
    public final C0641b f5305v;

    /* renamed from: w */
    public final C1488D f5306w;

    /* renamed from: x */
    public long f5307x;

    /* renamed from: y */
    public long f5308y;

    /* renamed from: z */
    public long f5309z;

    static {
        C1489E c1489e = new C1489E();
        c1489e.m3197c(7, 65535);
        c1489e.m3197c(5, 16384);
        f5284L = c1489e;
    }

    public C1508r(C1497g c1497g) {
        this.f5296m = (AbstractC1499i) c1497g.f5259g;
        String str = (String) c1497g.f5256d;
        if (str == null) {
            AbstractC5444k.m9032l("connectionName");
            throw null;
        }
        this.f5298o = str;
        this.f5300q = 3;
        C0643d c0643d = (C0643d) c1497g.f5254b;
        this.f5302s = c0643d;
        this.f5303t = c0643d.m1509e();
        this.f5304u = c0643d.m1509e();
        this.f5305v = c0643d.m1509e();
        this.f5306w = C1488D.f5218a;
        C1489E c1489e = new C1489E();
        c1489e.m3197c(7, 16777216);
        this.f5286B = c1489e;
        this.f5287C = f5284L;
        this.f5291G = r0.m3195a();
        Socket socket = (Socket) c1497g.f5255c;
        if (socket == null) {
            AbstractC5444k.m9032l("socket");
            throw null;
        }
        this.f5292H = socket;
        C3567C c3567c = (C3567C) c1497g.f5258f;
        if (c3567c == null) {
            AbstractC5444k.m9032l("sink");
            throw null;
        }
        this.f5293I = new C1485A(c3567c);
        C3569E c3569e = (C3569E) c1497g.f5257e;
        if (c3569e == null) {
            AbstractC5444k.m9032l("source");
            throw null;
        }
        this.f5294J = new C1503m(this, new C1512v(c3569e));
        this.f5295K = new LinkedHashSet();
    }

    /* renamed from: b */
    public final void m3231b(int i8, int i9, IOException iOException) {
        int i10;
        Object[] objArr;
        AbstractC5147m.m8455z(i8, "connectionCode");
        AbstractC5147m.m8455z(i9, "streamCode");
        byte[] bArr = AbstractC0387c.f1313a;
        try {
            m3235l(i8);
        } catch (IOException unused) {
        }
        synchronized (this) {
            if (this.f5297n.isEmpty()) {
                objArr = null;
            } else {
                objArr = this.f5297n.values().toArray(new C1516z[0]);
                this.f5297n.clear();
            }
        }
        C1516z[] c1516zArr = (C1516z[]) objArr;
        if (c1516zArr != null) {
            for (C1516z c1516z : c1516zArr) {
                try {
                    c1516z.m3252c(i9, iOException);
                } catch (IOException unused2) {
                }
            }
        }
        try {
            this.f5293I.close();
        } catch (IOException unused3) {
        }
        try {
            this.f5292H.close();
        } catch (IOException unused4) {
        }
        this.f5303t.m1501f();
        this.f5304u.m1501f();
        this.f5305v.m1501f();
    }

    /* renamed from: c */
    public final synchronized C1516z m3232c(int i8) {
        return (C1516z) this.f5297n.get(Integer.valueOf(i8));
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        m3231b(1, 9, null);
    }

    /* renamed from: e */
    public final synchronized boolean m3233e(long j8) {
        if (this.f5301r) {
            return false;
        }
        if (this.f5309z < this.f5308y) {
            if (j8 >= this.f5285A) {
                return false;
            }
        }
        return true;
    }

    public final void flush() {
        this.f5293I.flush();
    }

    /* renamed from: i */
    public final synchronized C1516z m3234i(int i8) {
        C1516z c1516z;
        c1516z = (C1516z) this.f5297n.remove(Integer.valueOf(i8));
        notifyAll();
        return c1516z;
    }

    /* renamed from: l */
    public final void m3235l(int i8) {
        AbstractC5147m.m8455z(i8, "statusCode");
        synchronized (this.f5293I) {
            synchronized (this) {
                if (this.f5301r) {
                    return;
                }
                this.f5301r = true;
                this.f5293I.m3187i(AbstractC0387c.f1313a, this.f5299p, i8);
            }
        }
    }

    /* renamed from: m */
    public final synchronized void m3236m(long j8) {
        long j9 = this.f5288D + j8;
        this.f5288D = j9;
        long j10 = j9 - this.f5289E;
        if (j10 >= this.f5286B.m3195a() / 2) {
            m3239u(0, j10);
            this.f5289E += j10;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x0035, code lost:
    
        r3 = java.lang.Math.min((int) java.lang.Math.min(r12, r5 - r3), r8.f5293I.f5209o);
        r6 = r3;
        r8.f5290F += r6;
     */
    /* renamed from: q */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m3237q(int i8, boolean z8, C3588j c3588j, long j8) {
        int min;
        long j9;
        if (j8 == 0) {
            this.f5293I.m3185c(z8, i8, c3588j, 0);
            return;
        }
        while (j8 > 0) {
            synchronized (this) {
                while (true) {
                    try {
                        try {
                            long j10 = this.f5290F;
                            long j11 = this.f5291G;
                            if (j10 < j11) {
                                break;
                            } else {
                                if (!this.f5297n.containsKey(Integer.valueOf(i8))) {
                                    throw new IOException("stream closed");
                                }
                                wait();
                            }
                        } catch (InterruptedException unused) {
                            Thread.currentThread().interrupt();
                            throw new InterruptedIOException();
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
            j8 -= j9;
            this.f5293I.m3185c(z8 && j8 == 0, i8, c3588j, min);
        }
    }

    /* renamed from: t */
    public final void m3238t(int i8, int i9) {
        AbstractC5147m.m8455z(i9, "errorCode");
        this.f5303t.m1499c(new C1502l(this.f5298o + '[' + i8 + "] writeSynReset", this, i8, i9, 2), 0L);
    }

    /* renamed from: u */
    public final void m3239u(int i8, long j8) {
        this.f5303t.m1499c(new C1507q(this.f5298o + '[' + i8 + "] windowUpdate", this, i8, j8), 0L);
    }
}
