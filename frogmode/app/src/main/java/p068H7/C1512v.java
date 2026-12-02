package p068H7;

import java.io.Closeable;
import java.io.EOFException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import p008B.AbstractC0203L;
import p016B7.AbstractC0387c;
import p050F6.AbstractC1145n;
import p050F6.AbstractC1147p;
import p129P.AbstractC3487a;
import p136P7.C3569E;
import p136P7.C3588j;
import p136P7.C3591m;
import p188W.AbstractC5147m;
import p195W6.AbstractC5444k;
import p241b7.C6432d;
import p349o.AbstractC10303E;
import p407v.AbstractC11375i;

/* renamed from: H7.v */
/* loaded from: classes.dex */
public final class C1512v implements Closeable, AutoCloseable {

    /* renamed from: p */
    public static final Logger f5324p;

    /* renamed from: m */
    public final C3569E f5325m;

    /* renamed from: n */
    public final C1511u f5326n;

    /* renamed from: o */
    public final C1493c f5327o;

    static {
        Logger logger = Logger.getLogger(AbstractC1496f.class.getName());
        AbstractC5444k.m9027g(logger, "getLogger(Http2::class.java.name)");
        f5324p = logger;
    }

    public C1512v(C3569E c3569e) {
        AbstractC5444k.m9028h(c3569e, "source");
        this.f5325m = c3569e;
        C1511u c1511u = new C1511u(c3569e);
        this.f5326n = c1511u;
        this.f5327o = new C1493c(c1511u);
    }

    /* JADX WARN: Code restructure failed: missing block: B:82:0x0140, code lost:
    
        throw new java.io.IOException(p349o.AbstractC10303E.m16467u(r8, "PROTOCOL_ERROR SETTINGS_MAX_FRAME_SIZE: "));
     */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean m3241b(boolean z8, C1503m c1503m) {
        int i8;
        int i9 = 1;
        try {
            this.f5325m.m6564E(9L);
            int m951u = AbstractC0387c.m951u(this.f5325m);
            if (m951u > 16384) {
                throw new IOException(AbstractC10303E.m16467u(m951u, "FRAME_SIZE_ERROR: "));
            }
            int m6571e = this.f5325m.m6571e() & 255;
            byte m6571e2 = this.f5325m.m6571e();
            int i10 = m6571e2 & 255;
            int m6576m = this.f5325m.m6576m();
            int i11 = m6576m & Integer.MAX_VALUE;
            Logger logger = f5324p;
            if (logger.isLoggable(Level.FINE)) {
                logger.fine(AbstractC1496f.m3214a(i11, m951u, m6571e, true, i10));
            }
            if (z8 && m6571e != 4) {
                StringBuilder sb = new StringBuilder("Expected a SETTINGS frame but was ");
                String[] strArr = AbstractC1496f.f5250b;
                sb.append(m6571e < strArr.length ? strArr[m6571e] : AbstractC0387c.m940j("0x%02x", Integer.valueOf(m6571e)));
                throw new IOException(sb.toString());
            }
            switch (m6571e) {
                case 0:
                    m3242c(c1503m, m951u, i10, i11);
                    return true;
                case 1:
                    m3245l(c1503m, m951u, i10, i11);
                    return true;
                case 2:
                    if (m951u != 5) {
                        throw new IOException(AbstractC0203L.m513n("TYPE_PRIORITY length: ", m951u, " != 5"));
                    }
                    if (i11 == 0) {
                        throw new IOException("TYPE_PRIORITY streamId == 0");
                    }
                    C3569E c3569e = this.f5325m;
                    c3569e.m6576m();
                    c3569e.m6571e();
                    return true;
                case 3:
                    if (m951u != 4) {
                        throw new IOException(AbstractC0203L.m513n("TYPE_RST_STREAM length: ", m951u, " != 4"));
                    }
                    if (i11 == 0) {
                        throw new IOException("TYPE_RST_STREAM streamId == 0");
                    }
                    int m6576m2 = this.f5325m.m6576m();
                    int[] m18603d = AbstractC11375i.m18603d(14);
                    int length = m18603d.length;
                    int i12 = 0;
                    while (true) {
                        if (i12 < length) {
                            int i13 = m18603d[i12];
                            if (AbstractC11375i.m18602c(i13) == m6576m2) {
                                i8 = i13;
                            } else {
                                i12++;
                            }
                        } else {
                            i8 = 0;
                        }
                    }
                    if (i8 == 0) {
                        throw new IOException(AbstractC10303E.m16467u(m6576m2, "TYPE_RST_STREAM unexpected error code: "));
                    }
                    C1508r c1508r = (C1508r) c1503m.f5272o;
                    c1508r.getClass();
                    if (i11 == 0 || (m6576m & 1) != 0) {
                        int i14 = i8;
                        C1516z m3234i = c1508r.m3234i(i11);
                        if (m3234i != null) {
                            m3234i.m3260k(i14);
                        }
                        return true;
                    }
                    c1508r.f5304u.m1499c(new C1502l(c1508r.f5298o + '[' + i11 + "] onReset", c1508r, i11, i8, 1), 0L);
                    return true;
                case 4:
                    if (i11 != 0) {
                        throw new IOException("TYPE_SETTINGS streamId != 0");
                    }
                    if ((m6571e2 & 1) != 0) {
                        if (m951u != 0) {
                            throw new IOException("FRAME_SIZE_ERROR ack frame should be empty!");
                        }
                        return true;
                    }
                    if (m951u % 6 != 0) {
                        throw new IOException(AbstractC10303E.m16467u(m951u, "TYPE_SETTINGS length % 6 != 0: "));
                    }
                    C1489E c1489e = new C1489E();
                    C6432d m6331f0 = AbstractC3487a.m6331f0(6, AbstractC3487a.m6345m0(0, m951u));
                    int i15 = m6331f0.f25935m;
                    int i16 = m6331f0.f25936n;
                    int i17 = m6331f0.f25937o;
                    if ((i17 > 0 && i15 <= i16) || (i17 < 0 && i16 <= i15)) {
                        while (true) {
                            C3569E c3569e2 = this.f5325m;
                            short m6582u = c3569e2.m6582u();
                            byte[] bArr = AbstractC0387c.f1313a;
                            int i18 = m6582u & 65535;
                            int m6576m3 = c3569e2.m6576m();
                            if (i18 != 2) {
                                if (i18 == 3) {
                                    i18 = 4;
                                } else if (i18 != 4) {
                                    if (i18 == 5 && (m6576m3 < 16384 || m6576m3 > 16777215)) {
                                    }
                                } else {
                                    if (m6576m3 < 0) {
                                        throw new IOException("PROTOCOL_ERROR SETTINGS_INITIAL_WINDOW_SIZE > 2^31 - 1");
                                    }
                                    i18 = 7;
                                }
                            } else if (m6576m3 != 0 && m6576m3 != 1) {
                                throw new IOException("PROTOCOL_ERROR SETTINGS_ENABLE_PUSH != 0 or 1");
                            }
                            c1489e.m3197c(i18, m6576m3);
                            if (i15 != i16) {
                                i15 += i17;
                            }
                        }
                    }
                    C1508r c1508r2 = (C1508r) c1503m.f5272o;
                    c1508r2.f5303t.m1499c(new C1500j(AbstractC5147m.m8448s(new StringBuilder(), c1508r2.f5298o, " applyAndAckSettings"), c1503m, c1489e, i9), 0L);
                    return true;
                case 5:
                    m3247q(c1503m, m951u, i10, i11);
                    return true;
                case 6:
                    m3246m(c1503m, m951u, i10, i11);
                    return true;
                case 7:
                    m3243e(c1503m, m951u, i11);
                    return true;
                case 8:
                    if (m951u != 4) {
                        throw new IOException(AbstractC10303E.m16467u(m951u, "TYPE_WINDOW_UPDATE length !=4: "));
                    }
                    long m6576m4 = this.f5325m.m6576m() & 2147483647L;
                    if (m6576m4 == 0) {
                        throw new IOException("windowSizeIncrement was 0");
                    }
                    if (i11 == 0) {
                        C1508r c1508r3 = (C1508r) c1503m.f5272o;
                        synchronized (c1508r3) {
                            c1508r3.f5291G += m6576m4;
                            c1508r3.notifyAll();
                        }
                        return true;
                    }
                    C1516z m3232c = ((C1508r) c1503m.f5272o).m3232c(i11);
                    if (m3232c != null) {
                        synchronized (m3232c) {
                            m3232c.f5344f += m6576m4;
                            if (m6576m4 > 0) {
                                m3232c.notifyAll();
                            }
                        }
                        return true;
                    }
                    return true;
                default:
                    this.f5325m.m6565F(m951u);
                    return true;
            }
        } catch (EOFException unused) {
            return false;
        }
    }

    /* renamed from: c */
    public final void m3242c(C1503m c1503m, int i8, int i9, int i10) {
        int i11;
        C1516z c1516z;
        boolean z8;
        long j8;
        boolean z9;
        if (i10 == 0) {
            throw new IOException("PROTOCOL_ERROR: TYPE_DATA streamId == 0");
        }
        boolean z10 = (i9 & 1) != 0;
        if ((i9 & 32) != 0) {
            throw new IOException("PROTOCOL_ERROR: FLAG_COMPRESSED without SETTINGS_COMPRESS_DATA");
        }
        if ((i9 & 8) != 0) {
            byte m6571e = this.f5325m.m6571e();
            byte[] bArr = AbstractC0387c.f1313a;
            i11 = m6571e & 255;
        } else {
            i11 = 0;
        }
        int m3240a = AbstractC1510t.m3240a(i8, i9, i11);
        C3569E c3569e = this.f5325m;
        AbstractC5444k.m9028h(c3569e, "source");
        ((C1508r) c1503m.f5272o).getClass();
        long j9 = 0;
        if (i10 != 0 && (i10 & 1) == 0) {
            C1508r c1508r = (C1508r) c1503m.f5272o;
            c1508r.getClass();
            C3588j c3588j = new C3588j();
            long j10 = m3240a;
            c3569e.m6564E(j10);
            c3569e.mo1177d(c3588j, j10);
            c1508r.f5304u.m1499c(new C1504n(c1508r.f5298o + '[' + i10 + "] onData", c1508r, i10, c3588j, m3240a, z10), 0L);
        } else {
            C1516z m3232c = ((C1508r) c1503m.f5272o).m3232c(i10);
            if (m3232c == null) {
                ((C1508r) c1503m.f5272o).m3238t(i10, 2);
                long j11 = m3240a;
                ((C1508r) c1503m.f5272o).m3236m(j11);
                c3569e.m6565F(j11);
            } else {
                byte[] bArr2 = AbstractC0387c.f1313a;
                C1514x c1514x = m3232c.f5347i;
                long j12 = m3240a;
                c1514x.getClass();
                long j13 = j12;
                while (true) {
                    if (j13 <= j9) {
                        c1516z = m3232c;
                        byte[] bArr3 = AbstractC0387c.f1313a;
                        c1514x.f5337r.f5340b.m3236m(j12);
                        break;
                    }
                    synchronized (c1514x.f5337r) {
                        z8 = c1514x.f5333n;
                        j8 = j9;
                        c1516z = m3232c;
                        z9 = c1514x.f5335p.f12991n + j13 > c1514x.f5332m;
                    }
                    if (z9) {
                        c3569e.m6565F(j13);
                        c1514x.f5337r.m3254e(4);
                        break;
                    }
                    if (z8) {
                        c3569e.m6565F(j13);
                        break;
                    }
                    long mo1177d = c3569e.mo1177d(c1514x.f5334o, j13);
                    if (mo1177d == -1) {
                        throw new EOFException();
                    }
                    j13 -= mo1177d;
                    C1516z c1516z2 = c1514x.f5337r;
                    synchronized (c1516z2) {
                        try {
                            if (c1514x.f5336q) {
                                c1514x.f5334o.m6659b();
                            } else {
                                C3588j c3588j2 = c1514x.f5335p;
                                boolean z11 = c3588j2.f12991n == j8;
                                c3588j2.m6656Y(c1514x.f5334o);
                                if (z11) {
                                    c1516z2.notifyAll();
                                }
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                    j9 = j8;
                    m3232c = c1516z;
                }
                if (z10) {
                    c1516z.m3259j(AbstractC0387c.f1314b, true);
                }
            }
        }
        this.f5325m.m6565F(i11);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.f5325m.close();
    }

    /* renamed from: e */
    public final void m3243e(C1503m c1503m, int i8, int i9) {
        int i10;
        Object[] array;
        if (i8 < 8) {
            throw new IOException(AbstractC10303E.m16467u(i8, "TYPE_GOAWAY length < 8: "));
        }
        if (i9 != 0) {
            throw new IOException("TYPE_GOAWAY streamId != 0");
        }
        int m6576m = this.f5325m.m6576m();
        int m6576m2 = this.f5325m.m6576m();
        int i11 = i8 - 8;
        int[] m18603d = AbstractC11375i.m18603d(14);
        int length = m18603d.length;
        int i12 = 0;
        while (true) {
            if (i12 >= length) {
                i10 = 0;
                break;
            }
            i10 = m18603d[i12];
            if (AbstractC11375i.m18602c(i10) == m6576m2) {
                break;
            } else {
                i12++;
            }
        }
        if (i10 == 0) {
            throw new IOException(AbstractC10303E.m16467u(m6576m2, "TYPE_GOAWAY unexpected error code: "));
        }
        C3591m c3591m = C3591m.f12992p;
        if (i11 > 0) {
            c3591m = this.f5325m.m6573i(i11);
        }
        AbstractC5444k.m9028h(c3591m, "debugData");
        c3591m.mo6594e();
        C1508r c1508r = (C1508r) c1503m.f5272o;
        synchronized (c1508r) {
            array = c1508r.f5297n.values().toArray(new C1516z[0]);
            c1508r.f5301r = true;
        }
        for (C1516z c1516z : (C1516z[]) array) {
            if (c1516z.f5339a > m6576m && c1516z.m3257h()) {
                c1516z.m3260k(8);
                ((C1508r) c1503m.f5272o).m3234i(c1516z.f5339a);
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:46:0x00ee, code lost:
    
        throw new java.io.IOException("Invalid dynamic table size update " + r6.f5232b);
     */
    /* renamed from: i */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final List m3244i(int i8, int i9, int i10, int i11) {
        int m3204g;
        C1511u c1511u = this.f5326n;
        c1511u.f5322q = i8;
        c1511u.f5319n = i8;
        c1511u.f5323r = i9;
        c1511u.f5320o = i10;
        c1511u.f5321p = i11;
        while (true) {
            C1493c c1493c = this.f5327o;
            C3569E c3569e = (C3569E) c1493c.f5237g;
            boolean m6569b = c3569e.m6569b();
            ArrayList arrayList = (ArrayList) c1493c.f5236f;
            if (m6569b) {
                List m2332r1 = AbstractC1147p.m2332r1(arrayList);
                arrayList.clear();
                return m2332r1;
            }
            byte m6571e = c3569e.m6571e();
            byte[] bArr = AbstractC0387c.f1313a;
            int i12 = m6571e & 255;
            if (i12 == 128) {
                throw new IOException("index == 0");
            }
            if ((m6571e & 128) == 128) {
                m3204g = c1493c.m3204g(i12, 127);
                int i13 = m3204g - 1;
                if (i13 >= 0) {
                    C1492b[] c1492bArr = AbstractC1495e.f5247a;
                    if (i13 <= c1492bArr.length - 1) {
                        arrayList.add(c1492bArr[i13]);
                    }
                }
                int length = c1493c.f5233c + 1 + (i13 - AbstractC1495e.f5247a.length);
                if (length < 0) {
                    break;
                }
                C1492b[] c1492bArr2 = (C1492b[]) c1493c.f5238h;
                if (length >= c1492bArr2.length) {
                    break;
                }
                C1492b c1492b = c1492bArr2[length];
                AbstractC5444k.m9025e(c1492b);
                arrayList.add(c1492b);
            } else if (i12 == 64) {
                C1492b[] c1492bArr3 = AbstractC1495e.f5247a;
                C3591m m3203f = c1493c.m3203f();
                AbstractC1495e.m3213a(m3203f);
                c1493c.m3201d(new C1492b(m3203f, c1493c.m3203f()));
            } else if ((m6571e & 64) == 64) {
                c1493c.m3201d(new C1492b(c1493c.m3200c(c1493c.m3204g(i12, 63) - 1), c1493c.m3203f()));
            } else if ((m6571e & 32) == 32) {
                int m3204g2 = c1493c.m3204g(i12, 31);
                c1493c.f5232b = m3204g2;
                if (m3204g2 < 0 || m3204g2 > 4096) {
                    break;
                }
                int i14 = c1493c.f5235e;
                if (m3204g2 < i14) {
                    if (m3204g2 == 0) {
                        AbstractC1145n.m2273g0(r7, null, 0, ((C1492b[]) c1493c.f5238h).length);
                        c1493c.f5233c = ((C1492b[]) c1493c.f5238h).length - 1;
                        c1493c.f5234d = 0;
                        c1493c.f5235e = 0;
                    } else {
                        c1493c.m3198a(i14 - m3204g2);
                    }
                }
            } else if (i12 == 16 || i12 == 0) {
                C1492b[] c1492bArr4 = AbstractC1495e.f5247a;
                C3591m m3203f2 = c1493c.m3203f();
                AbstractC1495e.m3213a(m3203f2);
                arrayList.add(new C1492b(m3203f2, c1493c.m3203f()));
            } else {
                arrayList.add(new C1492b(c1493c.m3200c(c1493c.m3204g(i12, 15) - 1), c1493c.m3203f()));
            }
        }
        throw new IOException(AbstractC10303E.m16467u(m3204g, "Header index too large "));
    }

    /* renamed from: l */
    public final void m3245l(C1503m c1503m, int i8, int i9, int i10) {
        int i11;
        if (i10 == 0) {
            throw new IOException("PROTOCOL_ERROR: TYPE_HEADERS streamId == 0");
        }
        boolean z8 = (i9 & 1) != 0;
        if ((i9 & 8) != 0) {
            byte m6571e = this.f5325m.m6571e();
            byte[] bArr = AbstractC0387c.f1313a;
            i11 = m6571e & 255;
        } else {
            i11 = 0;
        }
        if ((i9 & 32) != 0) {
            C3569E c3569e = this.f5325m;
            c3569e.m6576m();
            c3569e.m6571e();
            byte[] bArr2 = AbstractC0387c.f1313a;
            i8 -= 5;
        }
        List m3244i = m3244i(AbstractC1510t.m3240a(i8, i9, i11), i11, i9, i10);
        ((C1508r) c1503m.f5272o).getClass();
        if (i10 != 0 && (i10 & 1) == 0) {
            C1508r c1508r = (C1508r) c1503m.f5272o;
            c1508r.getClass();
            c1508r.f5304u.m1499c(new C1505o(c1508r.f5298o + '[' + i10 + "] onHeaders", c1508r, i10, m3244i, z8), 0L);
            return;
        }
        C1508r c1508r2 = (C1508r) c1503m.f5272o;
        synchronized (c1508r2) {
            C1516z m3232c = c1508r2.m3232c(i10);
            if (m3232c != null) {
                m3232c.m3259j(AbstractC0387c.m953w(m3244i), z8);
                return;
            }
            if (c1508r2.f5301r) {
                return;
            }
            if (i10 <= c1508r2.f5299p) {
                return;
            }
            if (i10 % 2 == c1508r2.f5300q % 2) {
                return;
            }
            C1516z c1516z = new C1516z(i10, c1508r2, false, z8, AbstractC0387c.m953w(m3244i));
            c1508r2.f5299p = i10;
            c1508r2.f5297n.put(Integer.valueOf(i10), c1516z);
            c1508r2.f5302s.m1509e().m1499c(new C1501k(c1508r2.f5298o + '[' + i10 + "] onStream", c1508r2, c1516z), 0L);
        }
    }

    /* renamed from: m */
    public final void m3246m(C1503m c1503m, int i8, int i9, int i10) {
        if (i8 != 8) {
            throw new IOException(AbstractC10303E.m16467u(i8, "TYPE_PING length != 8: "));
        }
        if (i10 != 0) {
            throw new IOException("TYPE_PING streamId != 0");
        }
        int m6576m = this.f5325m.m6576m();
        int m6576m2 = this.f5325m.m6576m();
        if ((i9 & 1) == 0) {
            ((C1508r) c1503m.f5272o).f5303t.m1499c(new C1502l(AbstractC5147m.m8448s(new StringBuilder(), ((C1508r) c1503m.f5272o).f5298o, " ping"), (C1508r) c1503m.f5272o, m6576m, m6576m2, 0), 0L);
            return;
        }
        C1508r c1508r = (C1508r) c1503m.f5272o;
        synchronized (c1508r) {
            try {
                if (m6576m == 1) {
                    c1508r.f5307x++;
                } else if (m6576m == 2) {
                    c1508r.f5309z++;
                } else if (m6576m == 3) {
                    c1508r.notifyAll();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* renamed from: q */
    public final void m3247q(C1503m c1503m, int i8, int i9, int i10) {
        int i11;
        if (i10 == 0) {
            throw new IOException("PROTOCOL_ERROR: TYPE_PUSH_PROMISE streamId == 0");
        }
        if ((i9 & 8) != 0) {
            byte m6571e = this.f5325m.m6571e();
            byte[] bArr = AbstractC0387c.f1313a;
            i11 = m6571e & 255;
        } else {
            i11 = 0;
        }
        int m6576m = this.f5325m.m6576m() & Integer.MAX_VALUE;
        List m3244i = m3244i(AbstractC1510t.m3240a(i8 - 4, i9, i11), i11, i9, i10);
        C1508r c1508r = (C1508r) c1503m.f5272o;
        c1508r.getClass();
        synchronized (c1508r) {
            if (c1508r.f5295K.contains(Integer.valueOf(m6576m))) {
                c1508r.m3238t(m6576m, 2);
                return;
            }
            c1508r.f5295K.add(Integer.valueOf(m6576m));
            c1508r.f5304u.m1499c(new C1505o(c1508r.f5298o + '[' + m6576m + "] onRequest", c1508r, m6576m, m3244i), 0L);
        }
    }
}
