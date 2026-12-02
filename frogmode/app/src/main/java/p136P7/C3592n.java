package p136P7;

import java.util.concurrent.locks.ReentrantLock;
import p195W6.AbstractC5444k;
import p349o.AbstractC10303E;

/* renamed from: P7.n */
/* loaded from: classes3.dex */
public final class C3592n implements InterfaceC3575K, AutoCloseable {

    /* renamed from: m */
    public final C3600v f12996m;

    /* renamed from: n */
    public long f12997n;

    /* renamed from: o */
    public boolean f12998o;

    public C3592n(C3600v c3600v, long j8) {
        AbstractC5444k.m9028h(c3600v, "fileHandle");
        this.f12996m = c3600v;
        this.f12997n = j8;
    }

    @Override // p136P7.InterfaceC3575K
    /* renamed from: a */
    public final C3577M mo1176a() {
        return C3577M.f12957d;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        if (this.f12998o) {
            return;
        }
        this.f12998o = true;
        C3600v c3600v = this.f12996m;
        ReentrantLock reentrantLock = c3600v.f13022o;
        reentrantLock.lock();
        try {
            int i8 = c3600v.f13021n - 1;
            c3600v.f13021n = i8;
            if (i8 == 0) {
                if (c3600v.f13020m) {
                    synchronized (c3600v) {
                        c3600v.f13023p.close();
                    }
                }
            }
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override // p136P7.InterfaceC3575K
    /* renamed from: d */
    public final long mo1177d(C3588j c3588j, long j8) {
        long j9;
        long j10;
        int i8;
        AbstractC5444k.m9028h(c3588j, "sink");
        if (this.f12998o) {
            throw new IllegalStateException("closed");
        }
        C3600v c3600v = this.f12996m;
        long j11 = this.f12997n;
        c3600v.getClass();
        if (j8 < 0) {
            throw new IllegalArgumentException(AbstractC10303E.m16468v(j8, "byteCount < 0: ").toString());
        }
        long j12 = j8 + j11;
        long j13 = j11;
        while (true) {
            if (j13 >= j12) {
                j9 = -1;
                break;
            }
            C3570F m6652U = c3588j.m6652U(1);
            byte[] bArr = m6652U.f12944a;
            int i9 = m6652U.f12946c;
            j9 = -1;
            int min = (int) Math.min(j12 - j13, 8192 - i9);
            synchronized (c3600v) {
                AbstractC5444k.m9028h(bArr, "array");
                c3600v.f13023p.seek(j13);
                i8 = 0;
                while (true) {
                    if (i8 >= min) {
                        break;
                    }
                    int read = c3600v.f13023p.read(bArr, i9, min - i8);
                    if (read != -1) {
                        i8 += read;
                    } else if (i8 == 0) {
                        i8 = -1;
                    }
                }
            }
            if (i8 == -1) {
                if (m6652U.f12945b == m6652U.f12946c) {
                    c3588j.f12990m = m6652U.m6585a();
                    AbstractC3571G.m6589a(m6652U);
                }
                if (j11 == j13) {
                    j10 = -1;
                }
            } else {
                m6652U.f12946c += i8;
                long j14 = i8;
                j13 += j14;
                c3588j.f12991n += j14;
            }
        }
        j10 = j13 - j11;
        if (j10 != j9) {
            this.f12997n += j10;
        }
        return j10;
    }
}
