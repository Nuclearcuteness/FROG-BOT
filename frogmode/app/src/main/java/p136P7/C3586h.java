package p136P7;

import java.io.Closeable;
import java.util.Arrays;
import p188W.AbstractC5147m;
import p195W6.AbstractC5444k;
import p349o.AbstractC10303E;

/* renamed from: P7.h */
/* loaded from: classes.dex */
public final class C3586h implements Closeable, AutoCloseable {

    /* renamed from: m */
    public C3588j f12982m;

    /* renamed from: n */
    public boolean f12983n;

    /* renamed from: o */
    public C3570F f12984o;

    /* renamed from: q */
    public byte[] f12986q;

    /* renamed from: p */
    public long f12985p = -1;

    /* renamed from: r */
    public int f12987r = -1;

    /* renamed from: s */
    public int f12988s = -1;

    /* renamed from: b */
    public final void m6638b(long j8) {
        C3588j c3588j = this.f12982m;
        if (c3588j == null) {
            throw new IllegalStateException("not attached to a buffer");
        }
        if (!this.f12983n) {
            throw new IllegalStateException("resizeBuffer() only permitted for read/write buffers");
        }
        long j9 = c3588j.f12991n;
        if (j8 <= j9) {
            if (j8 < 0) {
                throw new IllegalArgumentException(AbstractC10303E.m16468v(j8, "newSize < 0: ").toString());
            }
            long j10 = j9 - j8;
            while (true) {
                if (j10 <= 0) {
                    break;
                }
                C3570F c3570f = c3588j.f12990m;
                AbstractC5444k.m9025e(c3570f);
                C3570F c3570f2 = c3570f.f12950g;
                AbstractC5444k.m9025e(c3570f2);
                int i8 = c3570f2.f12946c;
                long j11 = i8 - c3570f2.f12945b;
                if (j11 > j10) {
                    c3570f2.f12946c = i8 - ((int) j10);
                    break;
                } else {
                    c3588j.f12990m = c3570f2.m6585a();
                    AbstractC3571G.m6589a(c3570f2);
                    j10 -= j11;
                }
            }
            this.f12984o = null;
            this.f12985p = j8;
            this.f12986q = null;
            this.f12987r = -1;
            this.f12988s = -1;
        } else if (j8 > j9) {
            long j12 = j8 - j9;
            boolean z8 = true;
            for (long j13 = 0; j12 > j13; j13 = 0) {
                C3570F m6652U = c3588j.m6652U(1);
                int min = (int) Math.min(j12, 8192 - m6652U.f12946c);
                int i9 = m6652U.f12946c + min;
                m6652U.f12946c = i9;
                j12 -= min;
                if (z8) {
                    this.f12984o = m6652U;
                    this.f12985p = j9;
                    this.f12986q = m6652U.f12944a;
                    this.f12987r = i9 - min;
                    this.f12988s = i9;
                    z8 = false;
                }
            }
        }
        c3588j.f12991n = j8;
    }

    /* renamed from: c */
    public final int m6639c(long j8) {
        C3588j c3588j = this.f12982m;
        if (c3588j == null) {
            throw new IllegalStateException("not attached to a buffer");
        }
        if (j8 >= -1) {
            long j9 = c3588j.f12991n;
            if (j8 <= j9) {
                if (j8 == -1 || j8 == j9) {
                    this.f12984o = null;
                    this.f12985p = j8;
                    this.f12986q = null;
                    this.f12987r = -1;
                    this.f12988s = -1;
                    return -1;
                }
                C3570F c3570f = c3588j.f12990m;
                C3570F c3570f2 = this.f12984o;
                long j10 = 0;
                if (c3570f2 != null) {
                    long j11 = this.f12985p - (this.f12987r - c3570f2.f12945b);
                    if (j11 > j8) {
                        c3570f2 = c3570f;
                        c3570f = c3570f2;
                        j9 = j11;
                    } else {
                        j10 = j11;
                    }
                } else {
                    c3570f2 = c3570f;
                }
                if (j9 - j8 > j8 - j10) {
                    while (true) {
                        AbstractC5444k.m9025e(c3570f2);
                        long j12 = (c3570f2.f12946c - c3570f2.f12945b) + j10;
                        if (j8 < j12) {
                            break;
                        }
                        c3570f2 = c3570f2.f12949f;
                        j10 = j12;
                    }
                } else {
                    while (j9 > j8) {
                        AbstractC5444k.m9025e(c3570f);
                        c3570f = c3570f.f12950g;
                        AbstractC5444k.m9025e(c3570f);
                        j9 -= c3570f.f12946c - c3570f.f12945b;
                    }
                    j10 = j9;
                    c3570f2 = c3570f;
                }
                if (this.f12983n) {
                    AbstractC5444k.m9025e(c3570f2);
                    if (c3570f2.f12947d) {
                        byte[] bArr = c3570f2.f12944a;
                        byte[] copyOf = Arrays.copyOf(bArr, bArr.length);
                        AbstractC5444k.m9027g(copyOf, "copyOf(...)");
                        C3570F c3570f3 = new C3570F(copyOf, c3570f2.f12945b, c3570f2.f12946c, false, true);
                        if (c3588j.f12990m == c3570f2) {
                            c3588j.f12990m = c3570f3;
                        }
                        c3570f2.m6586b(c3570f3);
                        C3570F c3570f4 = c3570f3.f12950g;
                        AbstractC5444k.m9025e(c3570f4);
                        c3570f4.m6585a();
                        c3570f2 = c3570f3;
                    }
                }
                this.f12984o = c3570f2;
                this.f12985p = j8;
                AbstractC5444k.m9025e(c3570f2);
                this.f12986q = c3570f2.f12944a;
                int i8 = c3570f2.f12945b + ((int) (j8 - j10));
                this.f12987r = i8;
                int i9 = c3570f2.f12946c;
                this.f12988s = i9;
                return i9 - i8;
            }
        }
        StringBuilder m8449t = AbstractC5147m.m8449t(j8, "offset=", " > size=");
        m8449t.append(c3588j.f12991n);
        throw new ArrayIndexOutOfBoundsException(m8449t.toString());
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        if (this.f12982m == null) {
            throw new IllegalStateException("not attached to a buffer");
        }
        this.f12982m = null;
        this.f12984o = null;
        this.f12985p = -1L;
        this.f12986q = null;
        this.f12987r = -1;
        this.f12988s = -1;
    }
}
