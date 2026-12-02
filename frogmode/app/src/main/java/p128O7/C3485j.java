package p128O7;

import java.io.Closeable;
import java.io.EOFException;
import java.io.IOException;
import java.net.ProtocolException;
import java.util.concurrent.TimeUnit;
import p008B.AbstractC0203L;
import p016B7.AbstractC0387c;
import p136P7.C3569E;
import p136P7.C3588j;
import p136P7.C3591m;
import p136P7.InterfaceC3575K;
import p195W6.AbstractC5444k;
import p349o.AbstractC10303E;

/* renamed from: O7.j */
/* loaded from: classes.dex */
public final class C3485j implements Closeable, AutoCloseable {

    /* renamed from: m */
    public final C3569E f12635m;

    /* renamed from: n */
    public final C3483h f12636n;

    /* renamed from: o */
    public final boolean f12637o;

    /* renamed from: p */
    public final boolean f12638p;

    /* renamed from: q */
    public boolean f12639q;

    /* renamed from: r */
    public int f12640r;

    /* renamed from: s */
    public long f12641s;

    /* renamed from: t */
    public boolean f12642t;

    /* renamed from: u */
    public boolean f12643u;

    /* renamed from: v */
    public boolean f12644v;

    /* renamed from: w */
    public final C3588j f12645w;

    /* renamed from: x */
    public final C3588j f12646x;

    /* renamed from: y */
    public C3478c f12647y;

    /* renamed from: z */
    public final byte[] f12648z;

    public C3485j(C3569E c3569e, C3483h c3483h, boolean z8, boolean z9) {
        AbstractC5444k.m9028h(c3569e, "source");
        this.f12635m = c3569e;
        this.f12636n = c3483h;
        this.f12637o = z8;
        this.f12638p = z9;
        this.f12645w = new C3588j();
        this.f12646x = new C3588j();
        this.f12648z = null;
    }

    /* renamed from: b */
    public final void m6293b() {
        String str;
        short s7;
        long j8 = this.f12641s;
        if (j8 > 0) {
            this.f12635m.m6575l(this.f12645w, j8);
        }
        switch (this.f12640r) {
            case 8:
                C3588j c3588j = this.f12645w;
                long j9 = c3588j.f12991n;
                if (j9 == 1) {
                    throw new ProtocolException("Malformed close payload length of 1.");
                }
                if (j9 != 0) {
                    s7 = c3588j.m6647O();
                    str = this.f12645w.mo6583v();
                    String m16467u = (s7 < 1000 || s7 >= 5000) ? AbstractC10303E.m16467u(s7, "Code must be in range [1000,5000): ") : ((1004 > s7 || s7 >= 1007) && (1015 > s7 || s7 >= 3000)) ? null : AbstractC0203L.m513n("Code ", s7, " is reserved and may not be used.");
                    if (m16467u != null) {
                        throw new ProtocolException(m16467u);
                    }
                } else {
                    str = "";
                    s7 = 1005;
                }
                this.f12636n.m6288f(s7, str);
                this.f12639q = true;
                return;
            case 9:
                C3483h c3483h = this.f12636n;
                C3588j c3588j2 = this.f12645w;
                c3483h.m6289g(c3588j2.m6641B(c3588j2.f12991n));
                return;
            case 10:
                C3483h c3483h2 = this.f12636n;
                C3588j c3588j3 = this.f12645w;
                C3591m m6641B = c3588j3.m6641B(c3588j3.f12991n);
                synchronized (c3483h2) {
                    AbstractC5444k.m9028h(m6641B, "payload");
                    c3483h2.f12628v = false;
                }
                return;
            default:
                int i8 = this.f12640r;
                byte[] bArr = AbstractC0387c.f1313a;
                String hexString = Integer.toHexString(i8);
                AbstractC5444k.m9027g(hexString, "toHexString(this)");
                throw new ProtocolException("Unknown control opcode: ".concat(hexString));
        }
    }

    /* renamed from: c */
    public final void m6294c() {
        boolean z8;
        if (this.f12639q) {
            throw new IOException("closed");
        }
        C3569E c3569e = this.f12635m;
        long mo6615h = c3569e.f12941m.mo1176a().mo6615h();
        InterfaceC3575K interfaceC3575K = c3569e.f12941m;
        interfaceC3575K.mo1176a().mo6612b();
        try {
            byte m6571e = c3569e.m6571e();
            byte[] bArr = AbstractC0387c.f1313a;
            interfaceC3575K.mo1176a().mo6610g(mo6615h, TimeUnit.NANOSECONDS);
            int i8 = m6571e & 15;
            this.f12640r = i8;
            int i9 = 0;
            boolean z9 = (m6571e & 128) != 0;
            this.f12642t = z9;
            boolean z10 = (m6571e & 8) != 0;
            this.f12643u = z10;
            if (z10 && !z9) {
                throw new ProtocolException("Control frames must be final.");
            }
            boolean z11 = (m6571e & 64) != 0;
            if (i8 == 1 || i8 == 2) {
                if (!z11) {
                    z8 = false;
                } else {
                    if (!this.f12637o) {
                        throw new ProtocolException("Unexpected rsv1 flag");
                    }
                    z8 = true;
                }
                this.f12644v = z8;
            } else if (z11) {
                throw new ProtocolException("Unexpected rsv1 flag");
            }
            if ((m6571e & 32) != 0) {
                throw new ProtocolException("Unexpected rsv2 flag");
            }
            if ((m6571e & 16) != 0) {
                throw new ProtocolException("Unexpected rsv3 flag");
            }
            byte m6571e2 = c3569e.m6571e();
            boolean z12 = (m6571e2 & 128) != 0;
            if (z12) {
                throw new ProtocolException("Server-sent frames must not be masked.");
            }
            long j8 = m6571e2 & Byte.MAX_VALUE;
            this.f12641s = j8;
            C3588j c3588j = c3569e.f12942n;
            if (j8 == 126) {
                this.f12641s = c3569e.m6582u() & 65535;
            } else if (j8 == 127) {
                c3569e.m6564E(8L);
                long m6646M = c3588j.m6646M();
                this.f12641s = m6646M;
                if (m6646M < 0) {
                    StringBuilder sb = new StringBuilder("Frame length 0x");
                    String hexString = Long.toHexString(this.f12641s);
                    AbstractC5444k.m9027g(hexString, "toHexString(this)");
                    sb.append(hexString);
                    sb.append(" > 0x7FFFFFFFFFFFFFFF");
                    throw new ProtocolException(sb.toString());
                }
            }
            if (this.f12643u && this.f12641s > 125) {
                throw new ProtocolException("Control frame must be less than 125B.");
            }
            if (!z12) {
                return;
            }
            byte[] bArr2 = this.f12648z;
            AbstractC5444k.m9025e(bArr2);
            try {
                c3569e.m6564E(bArr2.length);
                c3588j.m6643F(bArr2);
            } catch (EOFException e3) {
                while (true) {
                    long j9 = c3588j.f12991n;
                    if (j9 <= 0) {
                        throw e3;
                    }
                    int m6672t = c3588j.m6672t(bArr2, i9, (int) j9);
                    if (m6672t == -1) {
                        throw new AssertionError();
                    }
                    i9 += m6672t;
                }
            }
        } catch (Throwable th) {
            interfaceC3575K.mo1176a().mo6610g(mo6615h, TimeUnit.NANOSECONDS);
            throw th;
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        C3478c c3478c = this.f12647y;
        if (c3478c != null) {
            c3478c.close();
        }
    }
}
