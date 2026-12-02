package p136P7;

import java.io.InterruptedIOException;
import java.util.concurrent.TimeUnit;
import p195W6.AbstractC5444k;
import p349o.AbstractC10303E;

/* renamed from: P7.M */
/* loaded from: classes.dex */
public class C3577M {

    /* renamed from: d */
    public static final C3576L f12957d = new C3576L();

    /* renamed from: a */
    public boolean f12958a;

    /* renamed from: b */
    public long f12959b;

    /* renamed from: c */
    public long f12960c;

    /* renamed from: a */
    public C3577M mo6611a() {
        this.f12958a = false;
        return this;
    }

    /* renamed from: b */
    public C3577M mo6612b() {
        this.f12960c = 0L;
        return this;
    }

    /* renamed from: c */
    public long mo6613c() {
        if (this.f12958a) {
            return this.f12959b;
        }
        throw new IllegalStateException("No deadline");
    }

    /* renamed from: d */
    public C3577M mo6608d(long j8) {
        this.f12958a = true;
        this.f12959b = j8;
        return this;
    }

    /* renamed from: e */
    public boolean mo6614e() {
        return this.f12958a;
    }

    /* renamed from: f */
    public void mo6609f() {
        if (Thread.currentThread().isInterrupted()) {
            throw new InterruptedIOException("interrupted");
        }
        if (this.f12958a && this.f12959b - System.nanoTime() <= 0) {
            throw new InterruptedIOException("deadline reached");
        }
    }

    /* renamed from: g */
    public C3577M mo6610g(long j8, TimeUnit timeUnit) {
        AbstractC5444k.m9028h(timeUnit, "unit");
        if (j8 < 0) {
            throw new IllegalArgumentException(AbstractC10303E.m16468v(j8, "timeout < 0: ").toString());
        }
        this.f12960c = timeUnit.toNanos(j8);
        return this;
    }

    /* renamed from: h */
    public long mo6615h() {
        return this.f12960c;
    }
}
