package p060G7;

import java.io.IOException;
import java.util.zip.Deflater;
import p016B7.AbstractC0387c;
import p136P7.AbstractC3571G;
import p136P7.AbstractC3580b;
import p136P7.C3567C;
import p136P7.C3570F;
import p136P7.C3577M;
import p136P7.C3588j;
import p136P7.C3597s;
import p136P7.InterfaceC3573I;
import p195W6.AbstractC5444k;

/* renamed from: G7.f */
/* loaded from: classes3.dex */
public final class C1338f implements InterfaceC3573I, AutoCloseable {

    /* renamed from: m */
    public final /* synthetic */ int f4613m = 0;

    /* renamed from: n */
    public boolean f4614n;

    /* renamed from: o */
    public final Object f4615o;

    /* renamed from: p */
    public final Object f4616p;

    public C1338f(C3588j c3588j, Deflater deflater) {
        this.f4615o = AbstractC3580b.m6624b(c3588j);
        this.f4616p = deflater;
    }

    @Override // p136P7.InterfaceC3573I
    /* renamed from: a */
    public final C3577M mo2816a() {
        switch (this.f4613m) {
            case 0:
                return (C3597s) this.f4615o;
            default:
                return ((C3567C) this.f4615o).f12937m.mo2816a();
        }
    }

    /* renamed from: b */
    public void m2817b(boolean z8) {
        C3570F m6652U;
        int deflate;
        C3567C c3567c = (C3567C) this.f4615o;
        C3588j c3588j = c3567c.f12938n;
        while (true) {
            m6652U = c3588j.m6652U(1);
            Deflater deflater = (Deflater) this.f4616p;
            byte[] bArr = m6652U.f12944a;
            if (z8) {
                try {
                    int i8 = m6652U.f12946c;
                    deflate = deflater.deflate(bArr, i8, 8192 - i8, 2);
                } catch (NullPointerException e3) {
                    throw new IOException("Deflater already closed", e3);
                }
            } else {
                int i9 = m6652U.f12946c;
                deflate = deflater.deflate(bArr, i9, 8192 - i9);
            }
            if (deflate > 0) {
                m6652U.f12946c += deflate;
                c3588j.f12991n += deflate;
                c3567c.m6558b();
            } else if (deflater.needsInput()) {
                break;
            }
        }
        if (m6652U.f12945b == m6652U.f12946c) {
            c3588j.f12990m = m6652U.m6585a();
            AbstractC3571G.m6589a(m6652U);
        }
    }

    @Override // p136P7.InterfaceC3573I, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        switch (this.f4613m) {
            case 0:
                if (this.f4614n) {
                    return;
                }
                this.f4614n = true;
                C1340h c1340h = (C1340h) this.f4616p;
                c1340h.getClass();
                C3597s c3597s = (C3597s) this.f4615o;
                C3577M c3577m = c3597s.f13010e;
                c3597s.f13010e = C3577M.f12957d;
                c3577m.mo6611a();
                c3577m.mo6612b();
                c1340h.f4618a = 3;
                return;
            default:
                Deflater deflater = (Deflater) this.f4616p;
                if (this.f4614n) {
                    return;
                }
                try {
                    deflater.finish();
                    m2817b(false);
                    th = null;
                } catch (Throwable th) {
                    th = th;
                }
                try {
                    deflater.end();
                } catch (Throwable th2) {
                    if (th == null) {
                        th = th2;
                    }
                }
                try {
                    ((C3567C) this.f4615o).close();
                } catch (Throwable th3) {
                    if (th == null) {
                        th = th3;
                    }
                }
                this.f4614n = true;
                if (th != null) {
                    throw th;
                }
                return;
        }
    }

    @Override // p136P7.InterfaceC3573I, java.io.Flushable
    public final void flush() {
        switch (this.f4613m) {
            case 0:
                if (!this.f4614n) {
                    ((C3567C) ((C1340h) this.f4616p).f4622e).flush();
                    break;
                }
                break;
            default:
                m2817b(true);
                ((C3567C) this.f4615o).flush();
                break;
        }
    }

    public String toString() {
        switch (this.f4613m) {
            case 1:
                return "DeflaterSink(" + ((C3567C) this.f4615o) + ')';
            default:
                return super.toString();
        }
    }

    @Override // p136P7.InterfaceC3573I
    /* renamed from: x */
    public final void mo1208x(C3588j c3588j, long j8) {
        switch (this.f4613m) {
            case 0:
                AbstractC5444k.m9028h(c3588j, "source");
                if (this.f4614n) {
                    throw new IllegalStateException("closed");
                }
                AbstractC0387c.m933c(c3588j.f12991n, 0L, j8);
                ((C3567C) ((C1340h) this.f4616p).f4622e).mo1208x(c3588j, j8);
                return;
            default:
                AbstractC5444k.m9028h(c3588j, "source");
                AbstractC3580b.m6627e(c3588j.f12991n, 0L, j8);
                while (j8 > 0) {
                    C3570F c3570f = c3588j.f12990m;
                    AbstractC5444k.m9025e(c3570f);
                    int min = (int) Math.min(j8, c3570f.f12946c - c3570f.f12945b);
                    ((Deflater) this.f4616p).setInput(c3570f.f12944a, c3570f.f12945b, min);
                    m2817b(false);
                    long j9 = min;
                    c3588j.f12991n -= j9;
                    int i8 = c3570f.f12945b + min;
                    c3570f.f12945b = i8;
                    if (i8 == c3570f.f12946c) {
                        c3588j.f12990m = c3570f.m6585a();
                        AbstractC3571G.m6589a(c3570f);
                    }
                    j8 -= j9;
                }
                return;
        }
    }

    public C1338f(C1340h c1340h) {
        this.f4616p = c1340h;
        this.f4615o = new C3597s(((C3567C) c1340h.f4622e).f12937m.mo2816a());
    }
}
