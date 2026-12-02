package p068H7;

import java.io.Closeable;
import java.io.IOException;
import java.util.ArrayList;
import java.util.logging.Level;
import java.util.logging.Logger;
import p016B7.AbstractC0387c;
import p050F6.AbstractC1145n;
import p136P7.C3567C;
import p136P7.C3588j;
import p188W.AbstractC5147m;
import p195W6.AbstractC5444k;
import p349o.AbstractC10303E;
import p407v.AbstractC11375i;

/* renamed from: H7.A */
/* loaded from: classes.dex */
public final class C1485A implements Closeable, AutoCloseable {

    /* renamed from: r */
    public static final Logger f5206r = Logger.getLogger(AbstractC1496f.class.getName());

    /* renamed from: m */
    public final C3567C f5207m;

    /* renamed from: n */
    public final C3588j f5208n;

    /* renamed from: o */
    public int f5209o;

    /* renamed from: p */
    public boolean f5210p;

    /* renamed from: q */
    public final C1494d f5211q;

    public C1485A(C3567C c3567c) {
        AbstractC5444k.m9028h(c3567c, "sink");
        this.f5207m = c3567c;
        C3588j c3588j = new C3588j();
        this.f5208n = c3588j;
        this.f5209o = 16384;
        this.f5211q = new C1494d(c3588j);
    }

    /* renamed from: b */
    public final synchronized void m3184b(C1489E c1489e) {
        try {
            AbstractC5444k.m9028h(c1489e, "peerSettings");
            if (this.f5210p) {
                throw new IOException("closed");
            }
            int i8 = this.f5209o;
            int i9 = c1489e.f5219a;
            if ((i9 & 32) != 0) {
                i8 = c1489e.f5220b[5];
            }
            this.f5209o = i8;
            if (((i9 & 2) != 0 ? c1489e.f5220b[1] : -1) != -1) {
                C1494d c1494d = this.f5211q;
                int i10 = (i9 & 2) != 0 ? c1489e.f5220b[1] : -1;
                c1494d.getClass();
                int min = Math.min(i10, 16384);
                int i11 = c1494d.f5242d;
                if (i11 != min) {
                    if (min < i11) {
                        c1494d.f5240b = Math.min(c1494d.f5240b, min);
                    }
                    c1494d.f5241c = true;
                    c1494d.f5242d = min;
                    int i12 = c1494d.f5246h;
                    if (min < i12) {
                        if (min == 0) {
                            C1492b[] c1492bArr = c1494d.f5243e;
                            AbstractC1145n.m2273g0(c1492bArr, null, 0, c1492bArr.length);
                            c1494d.f5244f = c1494d.f5243e.length - 1;
                            c1494d.f5245g = 0;
                            c1494d.f5246h = 0;
                        } else {
                            c1494d.m3208a(i12 - min);
                        }
                    }
                }
            }
            m3186e(0, 0, 4, 1);
            this.f5207m.flush();
        } catch (Throwable th) {
            throw th;
        }
    }

    /* renamed from: c */
    public final synchronized void m3185c(boolean z8, int i8, C3588j c3588j, int i9) {
        if (this.f5210p) {
            throw new IOException("closed");
        }
        m3186e(i8, i9, 0, z8 ? 1 : 0);
        if (i9 > 0) {
            AbstractC5444k.m9025e(c3588j);
            this.f5207m.mo1208x(c3588j, i9);
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final synchronized void close() {
        this.f5210p = true;
        this.f5207m.close();
    }

    /* renamed from: e */
    public final void m3186e(int i8, int i9, int i10, int i11) {
        Level level = Level.FINE;
        Logger logger = f5206r;
        if (logger.isLoggable(level)) {
            logger.fine(AbstractC1496f.m3214a(i8, i9, i10, false, i11));
        }
        if (i9 > this.f5209o) {
            throw new IllegalArgumentException(("FRAME_SIZE_ERROR length > " + this.f5209o + ": " + i9).toString());
        }
        if ((Integer.MIN_VALUE & i8) != 0) {
            throw new IllegalArgumentException(AbstractC10303E.m16467u(i8, "reserved bit set: ").toString());
        }
        byte[] bArr = AbstractC0387c.f1313a;
        C3567C c3567c = this.f5207m;
        AbstractC5444k.m9028h(c3567c, "<this>");
        c3567c.mo6560s((i9 >>> 16) & 255);
        c3567c.mo6560s((i9 >>> 8) & 255);
        c3567c.mo6560s(i9 & 255);
        c3567c.mo6560s(i10 & 255);
        c3567c.mo6560s(i11 & 255);
        c3567c.m6559c(i8 & Integer.MAX_VALUE);
    }

    public final synchronized void flush() {
        if (this.f5210p) {
            throw new IOException("closed");
        }
        this.f5207m.flush();
    }

    /* renamed from: i */
    public final synchronized void m3187i(byte[] bArr, int i8, int i9) {
        AbstractC5147m.m8455z(i9, "errorCode");
        if (this.f5210p) {
            throw new IOException("closed");
        }
        if (AbstractC11375i.m18602c(i9) == -1) {
            throw new IllegalArgumentException("errorCode.httpCode == -1");
        }
        m3186e(0, bArr.length + 8, 7, 0);
        this.f5207m.m6559c(i8);
        this.f5207m.m6559c(AbstractC11375i.m18602c(i9));
        if (bArr.length != 0) {
            C3567C c3567c = this.f5207m;
            if (c3567c.f12939o) {
                throw new IllegalStateException("closed");
            }
            c3567c.f12938n.m6655X(bArr);
            c3567c.m6558b();
        }
        this.f5207m.flush();
    }

    /* renamed from: l */
    public final synchronized void m3188l(int i8, ArrayList arrayList, boolean z8) {
        if (this.f5210p) {
            throw new IOException("closed");
        }
        this.f5211q.m3211d(arrayList);
        long j8 = this.f5208n.f12991n;
        long min = Math.min(this.f5209o, j8);
        int i9 = j8 == min ? 4 : 0;
        if (z8) {
            i9 |= 1;
        }
        m3186e(i8, (int) min, 1, i9);
        this.f5207m.mo1208x(this.f5208n, min);
        if (j8 > min) {
            long j9 = j8 - min;
            while (j9 > 0) {
                long min2 = Math.min(this.f5209o, j9);
                j9 -= min2;
                m3186e(i8, (int) min2, 9, j9 == 0 ? 4 : 0);
                this.f5207m.mo1208x(this.f5208n, min2);
            }
        }
    }

    /* renamed from: m */
    public final synchronized void m3189m(int i8, int i9, boolean z8) {
        if (this.f5210p) {
            throw new IOException("closed");
        }
        m3186e(0, 8, 6, z8 ? 1 : 0);
        this.f5207m.m6559c(i8);
        this.f5207m.m6559c(i9);
        this.f5207m.flush();
    }

    /* renamed from: q */
    public final synchronized void m3190q(int i8, int i9) {
        AbstractC5147m.m8455z(i9, "errorCode");
        if (this.f5210p) {
            throw new IOException("closed");
        }
        if (AbstractC11375i.m18602c(i9) == -1) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        m3186e(i8, 4, 3, 0);
        this.f5207m.m6559c(AbstractC11375i.m18602c(i9));
        this.f5207m.flush();
    }

    /* renamed from: t */
    public final synchronized void m3191t(C1489E c1489e) {
        try {
            AbstractC5444k.m9028h(c1489e, "settings");
            if (this.f5210p) {
                throw new IOException("closed");
            }
            m3186e(0, Integer.bitCount(c1489e.f5219a) * 6, 4, 0);
            int i8 = 0;
            while (i8 < 10) {
                boolean z8 = true;
                if (((1 << i8) & c1489e.f5219a) == 0) {
                    z8 = false;
                }
                if (z8) {
                    int i9 = i8 != 4 ? i8 != 7 ? i8 : 4 : 3;
                    C3567C c3567c = this.f5207m;
                    if (c3567c.f12939o) {
                        throw new IllegalStateException("closed");
                    }
                    c3567c.f12938n.m6663d0(i9);
                    c3567c.m6558b();
                    this.f5207m.m6559c(c1489e.f5220b[i8]);
                }
                i8++;
            }
            this.f5207m.flush();
        } catch (Throwable th) {
            throw th;
        }
    }

    /* renamed from: u */
    public final synchronized void m3192u(int i8, long j8) {
        if (this.f5210p) {
            throw new IOException("closed");
        }
        if (j8 == 0 || j8 > 2147483647L) {
            throw new IllegalArgumentException(("windowSizeIncrement == 0 || windowSizeIncrement > 0x7fffffffL: " + j8).toString());
        }
        m3186e(i8, 4, 8, 0);
        this.f5207m.m6559c((int) j8);
        this.f5207m.flush();
    }
}
