package p136P7;

import java.io.IOException;
import java.io.OutputStream;
import p195W6.AbstractC5444k;

/* renamed from: P7.d */
/* loaded from: classes.dex */
public final class C3582d implements InterfaceC3573I, AutoCloseable {

    /* renamed from: m */
    public final /* synthetic */ int f12968m;

    /* renamed from: n */
    public final Object f12969n;

    /* renamed from: o */
    public final Object f12970o;

    public /* synthetic */ C3582d(Object obj, int i8, Object obj2) {
        this.f12968m = i8;
        this.f12969n = obj;
        this.f12970o = obj2;
    }

    @Override // p136P7.InterfaceC3573I
    /* renamed from: a */
    public final C3577M mo2816a() {
        switch (this.f12968m) {
            case 0:
                return (C3574J) this.f12969n;
            default:
                return (C3577M) this.f12970o;
        }
    }

    @Override // p136P7.InterfaceC3573I, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        switch (this.f12968m) {
            case 0:
                C3582d c3582d = (C3582d) this.f12970o;
                C3574J c3574j = (C3574J) this.f12969n;
                c3574j.m6636i();
                try {
                    c3582d.close();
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
                ((OutputStream) this.f12969n).close();
                return;
        }
    }

    @Override // p136P7.InterfaceC3573I, java.io.Flushable
    public final void flush() {
        switch (this.f12968m) {
            case 0:
                C3582d c3582d = (C3582d) this.f12970o;
                C3574J c3574j = (C3574J) this.f12969n;
                c3574j.m6636i();
                try {
                    c3582d.flush();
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
                ((OutputStream) this.f12969n).flush();
                return;
        }
    }

    public final String toString() {
        switch (this.f12968m) {
            case 0:
                return "AsyncTimeout.sink(" + ((C3582d) this.f12970o) + ')';
            default:
                return "sink(" + ((OutputStream) this.f12969n) + ')';
        }
    }

    @Override // p136P7.InterfaceC3573I
    /* renamed from: x */
    public final void mo1208x(C3588j c3588j, long j8) {
        switch (this.f12968m) {
            case 0:
                AbstractC5444k.m9028h(c3588j, "source");
                AbstractC3580b.m6627e(c3588j.f12991n, 0L, j8);
                long j9 = j8;
                while (true) {
                    long j10 = 0;
                    if (j9 <= 0) {
                        return;
                    }
                    C3570F c3570f = c3588j.f12990m;
                    AbstractC5444k.m9025e(c3570f);
                    while (true) {
                        if (j10 < 65536) {
                            j10 += c3570f.f12946c - c3570f.f12945b;
                            if (j10 >= j9) {
                                j10 = j9;
                            } else {
                                c3570f = c3570f.f12949f;
                                AbstractC5444k.m9025e(c3570f);
                            }
                        }
                    }
                    C3582d c3582d = (C3582d) this.f12970o;
                    C3574J c3574j = (C3574J) this.f12969n;
                    c3574j.m6636i();
                    try {
                        try {
                            c3582d.mo1208x(c3588j, j10);
                            if (c3574j.m6637j()) {
                                throw c3574j.m6607l(null);
                            }
                            j9 -= j10;
                        } catch (IOException e3) {
                            if (!c3574j.m6637j()) {
                                throw e3;
                            }
                            throw c3574j.m6607l(e3);
                        }
                    } catch (Throwable th) {
                        c3574j.m6637j();
                        throw th;
                    }
                }
            default:
                AbstractC5444k.m9028h(c3588j, "source");
                AbstractC3580b.m6627e(c3588j.f12991n, 0L, j8);
                while (j8 > 0) {
                    ((C3577M) this.f12970o).mo6609f();
                    C3570F c3570f2 = c3588j.f12990m;
                    AbstractC5444k.m9025e(c3570f2);
                    int min = (int) Math.min(j8, c3570f2.f12946c - c3570f2.f12945b);
                    ((OutputStream) this.f12969n).write(c3570f2.f12944a, c3570f2.f12945b, min);
                    int i8 = c3570f2.f12945b + min;
                    c3570f2.f12945b = i8;
                    long j11 = min;
                    j8 -= j11;
                    c3588j.f12991n -= j11;
                    if (i8 == c3570f2.f12946c) {
                        c3588j.f12990m = c3570f2.m6585a();
                        AbstractC3571G.m6589a(c3570f2);
                    }
                }
                return;
        }
    }
}
