package p136P7;

import java.io.EOFException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import p144Q7.AbstractC3705a;
import p195W6.AbstractC5444k;
import p266e7.AbstractC7034a;
import p349o.AbstractC10303E;

/* renamed from: P7.E */
/* loaded from: classes.dex */
public final class C3569E implements InterfaceC3590l, AutoCloseable {

    /* renamed from: m */
    public final InterfaceC3575K f12941m;

    /* renamed from: n */
    public final C3588j f12942n;

    /* renamed from: o */
    public boolean f12943o;

    public C3569E(InterfaceC3575K interfaceC3575K) {
        AbstractC5444k.m9028h(interfaceC3575K, "source");
        this.f12941m = interfaceC3575K;
        this.f12942n = new C3588j();
    }

    /* renamed from: A */
    public final String m6561A(long j8) {
        m6564E(j8);
        C3588j c3588j = this.f12942n;
        c3588j.getClass();
        return c3588j.m6649R(j8, AbstractC7034a.f28352a);
    }

    /* renamed from: B */
    public final String m6562B(long j8) {
        if (j8 < 0) {
            throw new IllegalArgumentException(AbstractC10303E.m16468v(j8, "limit < 0: ").toString());
        }
        long j9 = j8 == Long.MAX_VALUE ? Long.MAX_VALUE : j8 + 1;
        long m6570c = m6570c((byte) 10, 0L, j9);
        C3588j c3588j = this.f12942n;
        if (m6570c != -1) {
            return AbstractC3705a.m6870a(c3588j, m6570c);
        }
        if (j9 < Long.MAX_VALUE && mo6574j(j9) && c3588j.m6669l(j9 - 1) == 13 && mo6574j(j9 + 1) && c3588j.m6669l(j9) == 10) {
            return AbstractC3705a.m6870a(c3588j, j9);
        }
        C3588j c3588j2 = new C3588j();
        c3588j.m6664e(c3588j2, 0L, Math.min(32, c3588j.f12991n));
        throw new EOFException("\\n not found: limit=" + Math.min(c3588j.f12991n, j8) + " content=" + c3588j2.m6641B(c3588j2.f12991n).mo6595f() + (char) 8230);
    }

    @Override // p136P7.InterfaceC3590l
    /* renamed from: D */
    public final long mo6563D(C3567C c3567c) {
        C3588j c3588j;
        long j8 = 0;
        while (true) {
            c3588j = this.f12942n;
            if (this.f12941m.mo1177d(c3588j, 8192L) == -1) {
                break;
            }
            long m6661c = c3588j.m6661c();
            if (m6661c > 0) {
                j8 += m6661c;
                c3567c.mo1208x(c3588j, m6661c);
            }
        }
        long j9 = c3588j.f12991n;
        if (j9 <= 0) {
            return j8;
        }
        long j10 = j8 + j9;
        c3567c.mo1208x(c3588j, j9);
        return j10;
    }

    /* renamed from: E */
    public final void m6564E(long j8) {
        if (!mo6574j(j8)) {
            throw new EOFException();
        }
    }

    /* renamed from: F */
    public final void m6565F(long j8) {
        if (this.f12943o) {
            throw new IllegalStateException("closed");
        }
        while (j8 > 0) {
            C3588j c3588j = this.f12942n;
            if (c3588j.f12991n == 0 && this.f12941m.mo1177d(c3588j, 8192L) == -1) {
                throw new EOFException();
            }
            long min = Math.min(j8, c3588j.f12991n);
            c3588j.m6650S(min);
            j8 -= min;
        }
    }

    @Override // p136P7.InterfaceC3590l
    /* renamed from: G */
    public final C3569E mo6566G() {
        return AbstractC3580b.m6625c(new C3566B(this));
    }

    @Override // p136P7.InterfaceC3590l
    /* renamed from: N */
    public final String mo6567N(Charset charset) {
        C3588j c3588j = this.f12942n;
        c3588j.m6656Y(this.f12941m);
        return c3588j.m6649R(c3588j.f12991n, charset);
    }

    @Override // p136P7.InterfaceC3590l
    /* renamed from: P */
    public final InputStream mo6568P() {
        return new C3568D(this);
    }

    @Override // p136P7.InterfaceC3575K
    /* renamed from: a */
    public final C3577M mo1176a() {
        return this.f12941m.mo1176a();
    }

    /* renamed from: b */
    public final boolean m6569b() {
        if (this.f12943o) {
            throw new IllegalStateException("closed");
        }
        C3588j c3588j = this.f12942n;
        return c3588j.m6668i() && this.f12941m.mo1177d(c3588j, 8192L) == -1;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x00e2  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00e1 A[SYNTHETIC] */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final long m6570c(byte b8, long j8, long j9) {
        C3570F c3570f;
        long j10;
        long j11;
        if (this.f12943o) {
            throw new IllegalStateException("closed");
        }
        long j12 = 0;
        if (0 > j9) {
            throw new IllegalArgumentException(AbstractC10303E.m16468v(j9, "fromIndex=0 toIndex=").toString());
        }
        while (j12 < j9) {
            C3588j c3588j = this.f12942n;
            c3588j.getClass();
            long j13 = 0;
            if (0 > j12 || j12 > j9) {
                throw new IllegalArgumentException(("size=" + c3588j.f12991n + " fromIndex=" + j12 + " toIndex=" + j9).toString());
            }
            long j14 = c3588j.f12991n;
            long j15 = j9 > j14 ? j14 : j9;
            if (j12 != j15 && (c3570f = c3588j.f12990m) != null) {
                if (j14 - j12 < j12) {
                    while (j14 > j12) {
                        c3570f = c3570f.f12950g;
                        AbstractC5444k.m9025e(c3570f);
                        j14 -= c3570f.f12946c - c3570f.f12945b;
                    }
                    long j16 = j12;
                    while (j14 < j15) {
                        j10 = -1;
                        int min = (int) Math.min(c3570f.f12946c, (c3570f.f12945b + j15) - j14);
                        for (int i8 = (int) ((c3570f.f12945b + j16) - j14); i8 < min; i8++) {
                            if (c3570f.f12944a[i8] == b8) {
                                j11 = (i8 - c3570f.f12945b) + j14;
                                break;
                            }
                        }
                        j16 = j14 + (c3570f.f12946c - c3570f.f12945b);
                        c3570f = c3570f.f12949f;
                        AbstractC5444k.m9025e(c3570f);
                        j14 = j16;
                    }
                } else {
                    j10 = -1;
                    while (true) {
                        long j17 = (c3570f.f12946c - c3570f.f12945b) + j13;
                        if (j17 > j12) {
                            break;
                        }
                        c3570f = c3570f.f12949f;
                        AbstractC5444k.m9025e(c3570f);
                        j13 = j17;
                    }
                    long j18 = j12;
                    while (j13 < j15) {
                        int min2 = (int) Math.min(c3570f.f12946c, (c3570f.f12945b + j15) - j13);
                        for (int i9 = (int) ((c3570f.f12945b + j18) - j13); i9 < min2; i9++) {
                            if (c3570f.f12944a[i9] == b8) {
                                j11 = (i9 - c3570f.f12945b) + j13;
                                break;
                            }
                        }
                        j18 = (c3570f.f12946c - c3570f.f12945b) + j13;
                        c3570f = c3570f.f12949f;
                        AbstractC5444k.m9025e(c3570f);
                        j13 = j18;
                    }
                    j11 = -1;
                }
                if (j11 == j10) {
                    return j11;
                }
                long j19 = c3588j.f12991n;
                if (j19 >= j9 || this.f12941m.mo1177d(c3588j, 8192L) == j10) {
                    return j10;
                }
                j12 = Math.max(j12, j19);
            }
            j10 = -1;
            j11 = -1;
            if (j11 == j10) {
            }
        }
        return -1L;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable, java.nio.channels.Channel
    public final void close() {
        if (this.f12943o) {
            return;
        }
        this.f12943o = true;
        this.f12941m.close();
        this.f12942n.m6659b();
    }

    @Override // p136P7.InterfaceC3575K
    /* renamed from: d */
    public final long mo1177d(C3588j c3588j, long j8) {
        AbstractC5444k.m9028h(c3588j, "sink");
        if (j8 < 0) {
            throw new IllegalArgumentException(AbstractC10303E.m16468v(j8, "byteCount < 0: ").toString());
        }
        if (this.f12943o) {
            throw new IllegalStateException("closed");
        }
        C3588j c3588j2 = this.f12942n;
        if (c3588j2.f12991n == 0) {
            if (j8 == 0) {
                return 0L;
            }
            if (this.f12941m.mo1177d(c3588j2, 8192L) == -1) {
                return -1L;
            }
        }
        return c3588j2.mo1177d(c3588j, Math.min(j8, c3588j2.f12991n));
    }

    /* renamed from: e */
    public final byte m6571e() {
        m6564E(1L);
        return this.f12942n.m6674z();
    }

    @Override // p136P7.InterfaceC3590l
    /* renamed from: g */
    public final C3591m mo6572g() {
        C3588j c3588j = this.f12942n;
        c3588j.m6656Y(this.f12941m);
        return c3588j.m6641B(c3588j.f12991n);
    }

    /* renamed from: i */
    public final C3591m m6573i(long j8) {
        m6564E(j8);
        return this.f12942n.m6641B(j8);
    }

    @Override // java.nio.channels.Channel
    public final boolean isOpen() {
        return !this.f12943o;
    }

    @Override // p136P7.InterfaceC3590l
    /* renamed from: j */
    public final boolean mo6574j(long j8) {
        C3588j c3588j;
        if (j8 < 0) {
            throw new IllegalArgumentException(AbstractC10303E.m16468v(j8, "byteCount < 0: ").toString());
        }
        if (this.f12943o) {
            throw new IllegalStateException("closed");
        }
        do {
            c3588j = this.f12942n;
            if (c3588j.f12991n >= j8) {
                return true;
            }
        } while (this.f12941m.mo1177d(c3588j, 8192L) != -1);
        return false;
    }

    /* renamed from: l */
    public final void m6575l(C3588j c3588j, long j8) {
        C3588j c3588j2 = this.f12942n;
        try {
            m6564E(j8);
            long j9 = c3588j2.f12991n;
            if (j9 >= j8) {
                c3588j.mo1208x(c3588j2, j8);
            } else {
                c3588j.mo1208x(c3588j2, j9);
                throw new EOFException();
            }
        } catch (EOFException e3) {
            c3588j.m6656Y(c3588j2);
            throw e3;
        }
    }

    /* renamed from: m */
    public final int m6576m() {
        m6564E(4L);
        return this.f12942n.m6645J();
    }

    @Override // p136P7.InterfaceC3590l
    /* renamed from: o */
    public final byte[] mo6577o() {
        C3588j c3588j = this.f12942n;
        c3588j.m6656Y(this.f12941m);
        return c3588j.m6640A(c3588j.f12991n);
    }

    @Override // p136P7.InterfaceC3590l
    /* renamed from: p */
    public final int mo6578p(C3604z c3604z) {
        AbstractC5444k.m9028h(c3604z, "options");
        if (this.f12943o) {
            throw new IllegalStateException("closed");
        }
        while (true) {
            C3588j c3588j = this.f12942n;
            int m6871b = AbstractC3705a.m6871b(c3588j, c3604z, true);
            if (m6871b != -2) {
                if (m6871b != -1) {
                    c3588j.m6650S(c3604z.f13025m[m6871b].mo6594e());
                    return m6871b;
                }
            } else if (this.f12941m.mo1177d(c3588j, 8192L) == -1) {
                break;
            }
        }
        return -1;
    }

    /* renamed from: q */
    public final int m6579q() {
        m6564E(4L);
        int m6645J = this.f12942n.m6645J();
        return ((m6645J & 255) << 24) | (((-16777216) & m6645J) >>> 24) | ((16711680 & m6645J) >>> 8) | ((65280 & m6645J) << 8);
    }

    @Override // p136P7.InterfaceC3590l
    /* renamed from: r */
    public final C3588j mo6580r() {
        return this.f12942n;
    }

    @Override // java.nio.channels.ReadableByteChannel
    public final int read(ByteBuffer byteBuffer) {
        AbstractC5444k.m9028h(byteBuffer, "sink");
        C3588j c3588j = this.f12942n;
        if (c3588j.f12991n == 0 && this.f12941m.mo1177d(c3588j, 8192L) == -1) {
            return -1;
        }
        return c3588j.read(byteBuffer);
    }

    /* renamed from: t */
    public final long m6581t() {
        m6564E(8L);
        long m6646M = this.f12942n.m6646M();
        return ((m6646M & 255) << 56) | (((-72057594037927936L) & m6646M) >>> 56) | ((71776119061217280L & m6646M) >>> 40) | ((280375465082880L & m6646M) >>> 24) | ((1095216660480L & m6646M) >>> 8) | ((4278190080L & m6646M) << 8) | ((16711680 & m6646M) << 24) | ((65280 & m6646M) << 40);
    }

    public final String toString() {
        return "buffer(" + this.f12941m + ')';
    }

    /* renamed from: u */
    public final short m6582u() {
        m6564E(2L);
        return this.f12942n.m6647O();
    }

    @Override // p136P7.InterfaceC3590l
    /* renamed from: v */
    public final String mo6583v() {
        C3588j c3588j = this.f12942n;
        c3588j.m6656Y(this.f12941m);
        return c3588j.mo6583v();
    }

    /* renamed from: z */
    public final short m6584z() {
        m6564E(2L);
        return this.f12942n.m6648Q();
    }
}
