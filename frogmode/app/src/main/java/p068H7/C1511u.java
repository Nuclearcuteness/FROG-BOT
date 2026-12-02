package p068H7;

import java.io.IOException;
import java.util.logging.Level;
import java.util.logging.Logger;
import p008B.AbstractC0203L;
import p016B7.AbstractC0387c;
import p136P7.C3569E;
import p136P7.C3577M;
import p136P7.C3588j;
import p136P7.C3591m;
import p136P7.InterfaceC3575K;
import p195W6.AbstractC5444k;

/* renamed from: H7.u */
/* loaded from: classes.dex */
public final class C1511u implements InterfaceC3575K, AutoCloseable {

    /* renamed from: m */
    public final C3569E f5318m;

    /* renamed from: n */
    public int f5319n;

    /* renamed from: o */
    public int f5320o;

    /* renamed from: p */
    public int f5321p;

    /* renamed from: q */
    public int f5322q;

    /* renamed from: r */
    public int f5323r;

    public C1511u(C3569E c3569e) {
        AbstractC5444k.m9028h(c3569e, "source");
        this.f5318m = c3569e;
    }

    @Override // p136P7.InterfaceC3575K
    /* renamed from: a */
    public final C3577M mo1176a() {
        return this.f5318m.f12941m.mo1176a();
    }

    @Override // p136P7.InterfaceC3575K
    /* renamed from: d */
    public final long mo1177d(C3588j c3588j, long j8) {
        int i8;
        int m6576m;
        AbstractC5444k.m9028h(c3588j, "sink");
        do {
            int i9 = this.f5322q;
            C3569E c3569e = this.f5318m;
            if (i9 == 0) {
                c3569e.m6565F(this.f5323r);
                this.f5323r = 0;
                if ((this.f5320o & 4) == 0) {
                    i8 = this.f5321p;
                    int m951u = AbstractC0387c.m951u(c3569e);
                    this.f5322q = m951u;
                    this.f5319n = m951u;
                    int m6571e = c3569e.m6571e() & 255;
                    this.f5320o = c3569e.m6571e() & 255;
                    Logger logger = C1512v.f5324p;
                    if (logger.isLoggable(Level.FINE)) {
                        C3591m c3591m = AbstractC1496f.f5249a;
                        logger.fine(AbstractC1496f.m3214a(this.f5321p, this.f5319n, m6571e, true, this.f5320o));
                    }
                    m6576m = c3569e.m6576m() & Integer.MAX_VALUE;
                    this.f5321p = m6576m;
                    if (m6571e != 9) {
                        throw new IOException(AbstractC0203L.m511l(m6571e, " != TYPE_CONTINUATION"));
                    }
                }
            } else {
                long mo1177d = c3569e.mo1177d(c3588j, Math.min(j8, i9));
                if (mo1177d != -1) {
                    this.f5322q -= (int) mo1177d;
                    return mo1177d;
                }
            }
            return -1L;
        } while (m6576m == i8);
        throw new IOException("TYPE_CONTINUATION streamId changed");
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
    }
}
