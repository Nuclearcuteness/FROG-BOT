package p128O7;

import java.io.Closeable;
import java.io.IOException;
import java.util.Random;
import p136P7.C3567C;
import p136P7.C3570F;
import p136P7.C3586h;
import p136P7.C3588j;
import p136P7.C3591m;
import p195W6.AbstractC5444k;
import p442z0.AbstractC12295c;

/* renamed from: O7.k */
/* loaded from: classes.dex */
public final class C3486k implements Closeable, AutoCloseable {

    /* renamed from: m */
    public final C3567C f12649m;

    /* renamed from: n */
    public final Random f12650n;

    /* renamed from: o */
    public final boolean f12651o;

    /* renamed from: p */
    public final boolean f12652p;

    /* renamed from: q */
    public final long f12653q;

    /* renamed from: r */
    public final C3588j f12654r;

    /* renamed from: s */
    public final C3588j f12655s;

    /* renamed from: t */
    public boolean f12656t;

    /* renamed from: u */
    public C3476a f12657u;

    /* renamed from: v */
    public final byte[] f12658v;

    /* renamed from: w */
    public final C3586h f12659w;

    public C3486k(C3567C c3567c, Random random, boolean z8, boolean z9, long j8) {
        AbstractC5444k.m9028h(c3567c, "sink");
        this.f12649m = c3567c;
        this.f12650n = random;
        this.f12651o = z8;
        this.f12652p = z9;
        this.f12653q = j8;
        this.f12654r = new C3588j();
        this.f12655s = c3567c.f12938n;
        this.f12658v = new byte[4];
        this.f12659w = new C3586h();
    }

    /* renamed from: b */
    public final void m6295b(int i8, C3591m c3591m) {
        if (this.f12656t) {
            throw new IOException("closed");
        }
        int mo6594e = c3591m.mo6594e();
        if (mo6594e > 125) {
            throw new IllegalArgumentException("Payload size must be less than or equal to 125");
        }
        C3588j c3588j = this.f12655s;
        c3588j.m6657Z(i8 | 128);
        c3588j.m6657Z(mo6594e | 128);
        byte[] bArr = this.f12658v;
        AbstractC5444k.m9025e(bArr);
        this.f12650n.nextBytes(bArr);
        c3588j.m6655X(bArr);
        if (mo6594e > 0) {
            long j8 = c3588j.f12991n;
            c3588j.m6654W(c3591m);
            C3586h c3586h = this.f12659w;
            AbstractC5444k.m9025e(c3586h);
            c3588j.m6673u(c3586h);
            c3586h.m6639c(j8);
            AbstractC12295c.m19519N(c3586h, bArr);
            c3586h.close();
        }
        this.f12649m.flush();
    }

    /* renamed from: c */
    public final void m6296c(C3591m c3591m) {
        int i8;
        if (this.f12656t) {
            throw new IOException("closed");
        }
        C3588j c3588j = this.f12654r;
        c3588j.m6654W(c3591m);
        if (!this.f12651o || c3591m.f12993m.length < this.f12653q) {
            i8 = 129;
        } else {
            C3476a c3476a = this.f12657u;
            if (c3476a == null) {
                c3476a = new C3476a(this.f12652p);
                this.f12657u = c3476a;
            }
            c3476a.m6282b(c3588j);
            i8 = 193;
        }
        long j8 = c3588j.f12991n;
        C3588j c3588j2 = this.f12655s;
        c3588j2.m6657Z(i8);
        if (j8 <= 125) {
            c3588j2.m6657Z(((int) j8) | 128);
        } else if (j8 <= 65535) {
            c3588j2.m6657Z(254);
            c3588j2.m6663d0((int) j8);
        } else {
            c3588j2.m6657Z(255);
            C3570F m6652U = c3588j2.m6652U(8);
            int i9 = m6652U.f12946c;
            byte[] bArr = m6652U.f12944a;
            bArr[i9] = (byte) ((j8 >>> 56) & 255);
            bArr[i9 + 1] = (byte) ((j8 >>> 48) & 255);
            bArr[i9 + 2] = (byte) ((j8 >>> 40) & 255);
            bArr[i9 + 3] = (byte) ((j8 >>> 32) & 255);
            bArr[i9 + 4] = (byte) ((j8 >>> 24) & 255);
            bArr[i9 + 5] = (byte) ((j8 >>> 16) & 255);
            bArr[i9 + 6] = (byte) ((j8 >>> 8) & 255);
            bArr[i9 + 7] = (byte) (255 & j8);
            m6652U.f12946c = i9 + 8;
            c3588j2.f12991n += 8;
        }
        byte[] bArr2 = this.f12658v;
        AbstractC5444k.m9025e(bArr2);
        this.f12650n.nextBytes(bArr2);
        c3588j2.m6655X(bArr2);
        if (j8 > 0) {
            C3586h c3586h = this.f12659w;
            AbstractC5444k.m9025e(c3586h);
            c3588j.m6673u(c3586h);
            c3586h.m6639c(0L);
            AbstractC12295c.m19519N(c3586h, bArr2);
            c3586h.close();
        }
        c3588j2.mo1208x(c3588j, j8);
        C3567C c3567c = this.f12649m;
        if (c3567c.f12939o) {
            throw new IllegalStateException("closed");
        }
        C3588j c3588j3 = c3567c.f12938n;
        long j9 = c3588j3.f12991n;
        if (j9 > 0) {
            c3567c.f12937m.mo1208x(c3588j3, j9);
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        C3476a c3476a = this.f12657u;
        if (c3476a != null) {
            c3476a.close();
        }
    }
}
