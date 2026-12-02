package p136P7;

import java.io.EOFException;
import java.io.IOException;
import java.util.zip.DataFormatException;
import java.util.zip.Inflater;
import p195W6.AbstractC5444k;
import p349o.AbstractC10303E;

/* renamed from: P7.u */
/* loaded from: classes.dex */
public final class C3599u implements InterfaceC3575K, AutoCloseable {

    /* renamed from: m */
    public final C3569E f13016m;

    /* renamed from: n */
    public final Inflater f13017n;

    /* renamed from: o */
    public int f13018o;

    /* renamed from: p */
    public boolean f13019p;

    public C3599u(C3569E c3569e, Inflater inflater) {
        this.f13016m = c3569e;
        this.f13017n = inflater;
    }

    @Override // p136P7.InterfaceC3575K
    /* renamed from: a */
    public final C3577M mo1176a() {
        return this.f13016m.f12941m.mo1176a();
    }

    /* renamed from: b */
    public final long m6685b(C3588j c3588j, long j8) {
        Inflater inflater = this.f13017n;
        AbstractC5444k.m9028h(c3588j, "sink");
        if (j8 < 0) {
            throw new IllegalArgumentException(AbstractC10303E.m16468v(j8, "byteCount < 0: ").toString());
        }
        if (this.f13019p) {
            throw new IllegalStateException("closed");
        }
        if (j8 != 0) {
            try {
                C3570F m6652U = c3588j.m6652U(1);
                int min = (int) Math.min(j8, 8192 - m6652U.f12946c);
                boolean needsInput = inflater.needsInput();
                C3569E c3569e = this.f13016m;
                if (needsInput && !c3569e.m6569b()) {
                    C3570F c3570f = c3569e.f12942n.f12990m;
                    AbstractC5444k.m9025e(c3570f);
                    int i8 = c3570f.f12946c;
                    int i9 = c3570f.f12945b;
                    int i10 = i8 - i9;
                    this.f13018o = i10;
                    inflater.setInput(c3570f.f12944a, i9, i10);
                }
                int inflate = inflater.inflate(m6652U.f12944a, m6652U.f12946c, min);
                int i11 = this.f13018o;
                if (i11 != 0) {
                    int remaining = i11 - inflater.getRemaining();
                    this.f13018o -= remaining;
                    c3569e.m6565F(remaining);
                }
                if (inflate > 0) {
                    m6652U.f12946c += inflate;
                    long j9 = inflate;
                    c3588j.f12991n += j9;
                    return j9;
                }
                if (m6652U.f12945b == m6652U.f12946c) {
                    c3588j.f12990m = m6652U.m6585a();
                    AbstractC3571G.m6589a(m6652U);
                }
            } catch (DataFormatException e3) {
                throw new IOException(e3);
            }
        }
        return 0L;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        if (this.f13019p) {
            return;
        }
        this.f13017n.end();
        this.f13019p = true;
        this.f13016m.close();
    }

    @Override // p136P7.InterfaceC3575K
    /* renamed from: d */
    public final long mo1177d(C3588j c3588j, long j8) {
        AbstractC5444k.m9028h(c3588j, "sink");
        do {
            long m6685b = m6685b(c3588j, j8);
            if (m6685b > 0) {
                return m6685b;
            }
            Inflater inflater = this.f13017n;
            if (inflater.finished() || inflater.needsDictionary()) {
                return -1L;
            }
        } while (!this.f13016m.m6569b());
        throw new EOFException("source exhausted prematurely");
    }
}
