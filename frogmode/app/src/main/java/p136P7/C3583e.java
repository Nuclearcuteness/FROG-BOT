package p136P7;

import java.io.IOException;
import java.io.InputStream;
import p195W6.AbstractC5444k;
import p349o.AbstractC10303E;

/* renamed from: P7.e */
/* loaded from: classes.dex */
public final class C3583e implements InterfaceC3575K, AutoCloseable {

    /* renamed from: m */
    public final /* synthetic */ int f12971m = 0;

    /* renamed from: n */
    public final Object f12972n;

    /* renamed from: o */
    public final Object f12973o;

    public C3583e(InputStream inputStream, C3577M c3577m) {
        AbstractC5444k.m9028h(inputStream, "input");
        this.f12972n = inputStream;
        this.f12973o = c3577m;
    }

    @Override // p136P7.InterfaceC3575K
    /* renamed from: a */
    public final C3577M mo1176a() {
        switch (this.f12971m) {
            case 0:
                return (C3574J) this.f12972n;
            default:
                return (C3577M) this.f12973o;
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        switch (this.f12971m) {
            case 0:
                C3583e c3583e = (C3583e) this.f12973o;
                C3574J c3574j = (C3574J) this.f12972n;
                c3574j.m6636i();
                try {
                    c3583e.close();
                    if (c3574j.m6637j()) {
                        throw c3574j.m6607l(null);
                    }
                    return;
                } catch (IOException e3) {
                    if (!c3574j.m6637j()) {
                        throw e3;
                    }
                    throw c3574j.m6607l(e3);
                } finally {
                    c3574j.m6637j();
                }
            default:
                ((InputStream) this.f12972n).close();
                return;
        }
    }

    @Override // p136P7.InterfaceC3575K
    /* renamed from: d */
    public final long mo1177d(C3588j c3588j, long j8) {
        switch (this.f12971m) {
            case 0:
                AbstractC5444k.m9028h(c3588j, "sink");
                C3583e c3583e = (C3583e) this.f12973o;
                C3574J c3574j = (C3574J) this.f12972n;
                c3574j.m6636i();
                try {
                    long mo1177d = c3583e.mo1177d(c3588j, j8);
                    if (c3574j.m6637j()) {
                        throw c3574j.m6607l(null);
                    }
                    return mo1177d;
                } catch (IOException e3) {
                    if (c3574j.m6637j()) {
                        throw c3574j.m6607l(e3);
                    }
                    throw e3;
                } finally {
                    c3574j.m6637j();
                }
            default:
                AbstractC5444k.m9028h(c3588j, "sink");
                if (j8 == 0) {
                    return 0L;
                }
                if (j8 < 0) {
                    throw new IllegalArgumentException(AbstractC10303E.m16468v(j8, "byteCount < 0: ").toString());
                }
                try {
                    ((C3577M) this.f12973o).mo6609f();
                    C3570F m6652U = c3588j.m6652U(1);
                    int read = ((InputStream) this.f12972n).read(m6652U.f12944a, m6652U.f12946c, (int) Math.min(j8, 8192 - m6652U.f12946c));
                    if (read == -1) {
                        if (m6652U.f12945b == m6652U.f12946c) {
                            c3588j.f12990m = m6652U.m6585a();
                            AbstractC3571G.m6589a(m6652U);
                        }
                        return -1L;
                    }
                    m6652U.f12946c += read;
                    long j9 = read;
                    c3588j.f12991n += j9;
                    return j9;
                } catch (AssertionError e8) {
                    if (AbstractC3580b.m6628f(e8)) {
                        throw new IOException(e8);
                    }
                    throw e8;
                }
        }
    }

    public final String toString() {
        switch (this.f12971m) {
            case 0:
                return "AsyncTimeout.source(" + ((C3583e) this.f12973o) + ')';
            default:
                return "source(" + ((InputStream) this.f12972n) + ')';
        }
    }

    public C3583e(C3574J c3574j, C3583e c3583e) {
        this.f12972n = c3574j;
        this.f12973o = c3583e;
    }
}
