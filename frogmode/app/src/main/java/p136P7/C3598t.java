package p136P7;

import java.io.EOFException;
import java.io.IOException;
import java.util.zip.CRC32;
import java.util.zip.Inflater;
import p008B.AbstractC0203L;
import p195W6.AbstractC5444k;
import p266e7.AbstractC7049p;
import p349o.AbstractC10303E;

/* renamed from: P7.t */
/* loaded from: classes.dex */
public final class C3598t implements InterfaceC3575K, AutoCloseable {

    /* renamed from: m */
    public byte f13011m;

    /* renamed from: n */
    public final C3569E f13012n;

    /* renamed from: o */
    public final Inflater f13013o;

    /* renamed from: p */
    public final C3599u f13014p;

    /* renamed from: q */
    public final CRC32 f13015q;

    public C3598t(InterfaceC3575K interfaceC3575K) {
        AbstractC5444k.m9028h(interfaceC3575K, "source");
        C3569E c3569e = new C3569E(interfaceC3575K);
        this.f13012n = c3569e;
        Inflater inflater = new Inflater(true);
        this.f13013o = inflater;
        this.f13014p = new C3599u(c3569e, inflater);
        this.f13015q = new CRC32();
    }

    /* renamed from: b */
    public static void m6683b(int i8, int i9, String str) {
        if (i9 == i8) {
            return;
        }
        StringBuilder m518s = AbstractC0203L.m518s(str, ": actual 0x");
        m518s.append(AbstractC7049p.m12361j1(8, AbstractC3580b.m6635m(i9)));
        m518s.append(" != expected 0x");
        m518s.append(AbstractC7049p.m12361j1(8, AbstractC3580b.m6635m(i8)));
        throw new IOException(m518s.toString());
    }

    @Override // p136P7.InterfaceC3575K
    /* renamed from: a */
    public final C3577M mo1176a() {
        return this.f13012n.f12941m.mo1176a();
    }

    /* renamed from: c */
    public final void m6684c(C3588j c3588j, long j8, long j9) {
        C3570F c3570f = c3588j.f12990m;
        AbstractC5444k.m9025e(c3570f);
        while (true) {
            int i8 = c3570f.f12946c;
            int i9 = c3570f.f12945b;
            if (j8 < i8 - i9) {
                break;
            }
            j8 -= i8 - i9;
            c3570f = c3570f.f12949f;
            AbstractC5444k.m9025e(c3570f);
        }
        while (j9 > 0) {
            int min = (int) Math.min(c3570f.f12946c - r7, j9);
            this.f13015q.update(c3570f.f12944a, (int) (c3570f.f12945b + j8), min);
            j9 -= min;
            c3570f = c3570f.f12949f;
            AbstractC5444k.m9025e(c3570f);
            j8 = 0;
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.f13014p.close();
    }

    @Override // p136P7.InterfaceC3575K
    /* renamed from: d */
    public final long mo1177d(C3588j c3588j, long j8) {
        C3598t c3598t = this;
        AbstractC5444k.m9028h(c3588j, "sink");
        if (j8 < 0) {
            throw new IllegalArgumentException(AbstractC10303E.m16468v(j8, "byteCount < 0: ").toString());
        }
        if (j8 == 0) {
            return 0L;
        }
        byte b8 = c3598t.f13011m;
        CRC32 crc32 = c3598t.f13015q;
        C3569E c3569e = c3598t.f13012n;
        if (b8 == 0) {
            c3569e.m6564E(10L);
            C3588j c3588j2 = c3569e.f12942n;
            byte m6669l = c3588j2.m6669l(3L);
            boolean z8 = ((m6669l >> 1) & 1) == 1;
            if (z8) {
                c3598t.m6684c(c3588j2, 0L, 10L);
            }
            m6683b(8075, c3569e.m6582u(), "ID1ID2");
            c3569e.m6565F(8L);
            if (((m6669l >> 2) & 1) == 1) {
                c3569e.m6564E(2L);
                if (z8) {
                    m6684c(c3588j2, 0L, 2L);
                }
                long m6648Q = c3588j2.m6648Q() & 65535;
                c3569e.m6564E(m6648Q);
                if (z8) {
                    m6684c(c3588j2, 0L, m6648Q);
                }
                c3569e.m6565F(m6648Q);
            }
            if (((m6669l >> 3) & 1) == 1) {
                long m6570c = c3569e.m6570c((byte) 0, 0L, Long.MAX_VALUE);
                if (m6570c == -1) {
                    throw new EOFException();
                }
                if (z8) {
                    m6684c(c3588j2, 0L, m6570c + 1);
                }
                c3569e.m6565F(m6570c + 1);
            }
            if (((m6669l >> 4) & 1) == 1) {
                long m6570c2 = c3569e.m6570c((byte) 0, 0L, Long.MAX_VALUE);
                if (m6570c2 == -1) {
                    throw new EOFException();
                }
                if (z8) {
                    c3598t = this;
                    c3598t.m6684c(c3588j2, 0L, m6570c2 + 1);
                } else {
                    c3598t = this;
                }
                c3569e.m6565F(m6570c2 + 1);
            } else {
                c3598t = this;
            }
            if (z8) {
                m6683b(c3569e.m6584z(), (short) crc32.getValue(), "FHCRC");
                crc32.reset();
            }
            c3598t.f13011m = (byte) 1;
        }
        if (c3598t.f13011m == 1) {
            long j9 = c3588j.f12991n;
            long mo1177d = c3598t.f13014p.mo1177d(c3588j, j8);
            if (mo1177d != -1) {
                c3598t.m6684c(c3588j, j9, mo1177d);
                return mo1177d;
            }
            c3598t.f13011m = (byte) 2;
        }
        if (c3598t.f13011m == 2) {
            m6683b(c3569e.m6579q(), (int) crc32.getValue(), "CRC");
            m6683b(c3569e.m6579q(), (int) c3598t.f13013o.getBytesWritten(), "ISIZE");
            c3598t.f13011m = (byte) 3;
            if (!c3569e.m6569b()) {
                throw new IOException("gzip finished without exhausting source");
            }
        }
        return -1L;
    }
}
