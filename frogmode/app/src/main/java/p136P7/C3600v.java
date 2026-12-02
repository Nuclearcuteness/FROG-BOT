package p136P7;

import java.io.Closeable;
import java.io.RandomAccessFile;
import java.util.concurrent.locks.ReentrantLock;

/* renamed from: P7.v */
/* loaded from: classes3.dex */
public final class C3600v implements Closeable, AutoCloseable {

    /* renamed from: m */
    public boolean f13020m;

    /* renamed from: n */
    public int f13021n;

    /* renamed from: o */
    public final ReentrantLock f13022o = new ReentrantLock();

    /* renamed from: p */
    public final RandomAccessFile f13023p;

    public C3600v(RandomAccessFile randomAccessFile) {
        this.f13023p = randomAccessFile;
    }

    /* renamed from: b */
    public final long m6686b() {
        long length;
        ReentrantLock reentrantLock = this.f13022o;
        reentrantLock.lock();
        try {
            if (this.f13020m) {
                throw new IllegalStateException("closed");
            }
            synchronized (this) {
                length = this.f13023p.length();
            }
            return length;
        } finally {
            reentrantLock.unlock();
        }
    }

    /* renamed from: c */
    public final C3592n m6687c(long j8) {
        ReentrantLock reentrantLock = this.f13022o;
        reentrantLock.lock();
        try {
            if (this.f13020m) {
                throw new IllegalStateException("closed");
            }
            this.f13021n++;
            reentrantLock.unlock();
            return new C3592n(this, j8);
        } catch (Throwable th) {
            reentrantLock.unlock();
            throw th;
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        ReentrantLock reentrantLock = this.f13022o;
        reentrantLock.lock();
        try {
            if (this.f13020m) {
                return;
            }
            this.f13020m = true;
            if (this.f13021n != 0) {
                return;
            }
            synchronized (this) {
                this.f13023p.close();
            }
        } finally {
            reentrantLock.unlock();
        }
    }
}
