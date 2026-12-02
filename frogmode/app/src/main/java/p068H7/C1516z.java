package p068H7;

import java.io.IOException;
import java.io.InterruptedIOException;
import java.util.ArrayDeque;
import p016B7.AbstractC0387c;
import p188W.AbstractC5147m;
import p195W6.AbstractC5444k;
import p449z7.C12503x;

/* renamed from: H7.z */
/* loaded from: classes.dex */
public final class C1516z {

    /* renamed from: a */
    public final int f5339a;

    /* renamed from: b */
    public final C1508r f5340b;

    /* renamed from: c */
    public long f5341c;

    /* renamed from: d */
    public long f5342d;

    /* renamed from: e */
    public long f5343e;

    /* renamed from: f */
    public long f5344f;

    /* renamed from: g */
    public final ArrayDeque f5345g;

    /* renamed from: h */
    public boolean f5346h;

    /* renamed from: i */
    public final C1514x f5347i;

    /* renamed from: j */
    public final C1513w f5348j;

    /* renamed from: k */
    public final C1515y f5349k;

    /* renamed from: l */
    public final C1515y f5350l;

    /* renamed from: m */
    public int f5351m;

    /* renamed from: n */
    public IOException f5352n;

    public C1516z(int i8, C1508r c1508r, boolean z8, boolean z9, C12503x c12503x) {
        AbstractC5444k.m9028h(c1508r, "connection");
        this.f5339a = i8;
        this.f5340b = c1508r;
        this.f5344f = c1508r.f5287C.m3195a();
        ArrayDeque arrayDeque = new ArrayDeque();
        this.f5345g = arrayDeque;
        this.f5347i = new C1514x(this, c1508r.f5286B.m3195a(), z9);
        this.f5348j = new C1513w(this, z8);
        this.f5349k = new C1515y(this);
        this.f5350l = new C1515y(this);
        if (c12503x == null) {
            if (!m3257h()) {
                throw new IllegalStateException("remotely-initiated streams should have headers");
            }
        } else {
            if (m3257h()) {
                throw new IllegalStateException("locally-initiated streams shouldn't have headers yet");
            }
            arrayDeque.add(c12503x);
        }
    }

    /* renamed from: a */
    public final void m3250a() {
        boolean z8;
        boolean m3258i;
        byte[] bArr = AbstractC0387c.f1313a;
        synchronized (this) {
            try {
                C1514x c1514x = this.f5347i;
                if (!c1514x.f5333n && c1514x.f5336q) {
                    C1513w c1513w = this.f5348j;
                    if (c1513w.f5328m || c1513w.f5330o) {
                        z8 = true;
                        m3258i = m3258i();
                    }
                }
                z8 = false;
                m3258i = m3258i();
            } catch (Throwable th) {
                throw th;
            }
        }
        if (z8) {
            m3252c(9, null);
        } else {
            if (m3258i) {
                return;
            }
            this.f5340b.m3234i(this.f5339a);
        }
    }

    /* renamed from: b */
    public final void m3251b() {
        C1513w c1513w = this.f5348j;
        if (c1513w.f5330o) {
            throw new IOException("stream closed");
        }
        if (c1513w.f5328m) {
            throw new IOException("stream finished");
        }
        if (this.f5351m != 0) {
            IOException iOException = this.f5352n;
            if (iOException != null) {
                throw iOException;
            }
            int i8 = this.f5351m;
            AbstractC5147m.m8454y(i8);
            throw new C1490F(i8);
        }
    }

    /* renamed from: c */
    public final void m3252c(int i8, IOException iOException) {
        AbstractC5147m.m8455z(i8, "rstStatusCode");
        if (m3253d(i8, iOException)) {
            C1508r c1508r = this.f5340b;
            c1508r.getClass();
            AbstractC5147m.m8455z(i8, "statusCode");
            c1508r.f5293I.m3190q(this.f5339a, i8);
        }
    }

    /* renamed from: d */
    public final boolean m3253d(int i8, IOException iOException) {
        byte[] bArr = AbstractC0387c.f1313a;
        synchronized (this) {
            if (this.f5351m != 0) {
                return false;
            }
            this.f5351m = i8;
            this.f5352n = iOException;
            notifyAll();
            if (this.f5347i.f5333n) {
                if (this.f5348j.f5328m) {
                    return false;
                }
            }
            this.f5340b.m3234i(this.f5339a);
            return true;
        }
    }

    /* renamed from: e */
    public final void m3254e(int i8) {
        AbstractC5147m.m8455z(i8, "errorCode");
        if (m3253d(i8, null)) {
            this.f5340b.m3238t(this.f5339a, i8);
        }
    }

    /* renamed from: f */
    public final synchronized int m3255f() {
        return this.f5351m;
    }

    /* renamed from: g */
    public final C1513w m3256g() {
        synchronized (this) {
            if (!this.f5346h && !m3257h()) {
                throw new IllegalStateException("reply before requesting the sink");
            }
        }
        return this.f5348j;
    }

    /* renamed from: h */
    public final boolean m3257h() {
        boolean z8 = (this.f5339a & 1) == 1;
        this.f5340b.getClass();
        return true == z8;
    }

    /* renamed from: i */
    public final synchronized boolean m3258i() {
        if (this.f5351m != 0) {
            return false;
        }
        C1514x c1514x = this.f5347i;
        if (c1514x.f5333n || c1514x.f5336q) {
            C1513w c1513w = this.f5348j;
            if (c1513w.f5328m || c1513w.f5330o) {
                if (this.f5346h) {
                    return false;
                }
            }
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0021 A[Catch: all -> 0x0016, TryCatch #0 {all -> 0x0016, blocks: (B:4:0x0008, B:8:0x0010, B:10:0x0021, B:11:0x0025, B:19:0x0018), top: B:3:0x0008 }] */
    /* renamed from: j */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m3259j(C12503x c12503x, boolean z8) {
        boolean m3258i;
        AbstractC5444k.m9028h(c12503x, "headers");
        byte[] bArr = AbstractC0387c.f1313a;
        synchronized (this) {
            try {
                if (this.f5346h && z8) {
                    this.f5347i.getClass();
                    if (z8) {
                        this.f5347i.f5333n = true;
                    }
                    m3258i = m3258i();
                    notifyAll();
                }
                this.f5346h = true;
                this.f5345g.add(c12503x);
                if (z8) {
                }
                m3258i = m3258i();
                notifyAll();
            } catch (Throwable th) {
                throw th;
            }
        }
        if (m3258i) {
            return;
        }
        this.f5340b.m3234i(this.f5339a);
    }

    /* renamed from: k */
    public final synchronized void m3260k(int i8) {
        AbstractC5147m.m8455z(i8, "errorCode");
        if (this.f5351m == 0) {
            this.f5351m = i8;
            notifyAll();
        }
    }

    /* renamed from: l */
    public final void m3261l() {
        try {
            wait();
        } catch (InterruptedException unused) {
            Thread.currentThread().interrupt();
            throw new InterruptedIOException();
        }
    }
}
