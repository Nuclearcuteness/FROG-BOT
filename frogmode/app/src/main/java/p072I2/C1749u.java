package p072I2;

import java.nio.ByteOrder;
import java.util.Collections;
import p095L.C2770w;
import p172U1.AbstractC4668T;
import p172U1.C4667S;
import p172U1.C4709r;
import p172U1.C4711s;
import p199X1.AbstractC5617G;

/* renamed from: I2.u */
/* loaded from: classes3.dex */
public final class C1749u {

    /* renamed from: a */
    public final int f6242a;

    /* renamed from: b */
    public final int f6243b;

    /* renamed from: c */
    public final int f6244c;

    /* renamed from: d */
    public final int f6245d;

    /* renamed from: e */
    public final int f6246e;

    /* renamed from: f */
    public final int f6247f;

    /* renamed from: g */
    public final int f6248g;

    /* renamed from: h */
    public final int f6249h;

    /* renamed from: i */
    public final int f6250i;

    /* renamed from: j */
    public final long f6251j;

    /* renamed from: k */
    public final C2770w f6252k;

    /* renamed from: l */
    public final C4667S f6253l;

    public C1749u(int i8, byte[] bArr) {
        C1726K c1726k = new C1726K(bArr.length, bArr);
        c1726k.m3784q(i8 * 8);
        this.f6242a = c1726k.m3776i(16);
        this.f6243b = c1726k.m3776i(16);
        this.f6244c = c1726k.m3776i(24);
        this.f6245d = c1726k.m3776i(24);
        int m3776i = c1726k.m3776i(20);
        this.f6246e = m3776i;
        this.f6247f = m3831d(m3776i);
        this.f6248g = c1726k.m3776i(3) + 1;
        int m3776i2 = c1726k.m3776i(5) + 1;
        this.f6249h = m3776i2;
        this.f6250i = m3830a(m3776i2);
        this.f6251j = c1726k.m3778k(36);
        this.f6252k = null;
        this.f6253l = null;
    }

    /* renamed from: a */
    public static int m3830a(int i8) {
        if (i8 == 8) {
            return 1;
        }
        if (i8 == 12) {
            return 2;
        }
        if (i8 == 16) {
            return 4;
        }
        if (i8 == 20) {
            return 5;
        }
        if (i8 != 24) {
            return i8 != 32 ? -1 : 7;
        }
        return 6;
    }

    /* renamed from: d */
    public static int m3831d(int i8) {
        switch (i8) {
            case 8000:
                return 4;
            case 16000:
                return 5;
            case 22050:
                return 6;
            case 24000:
                return 7;
            case 32000:
                return 8;
            case 44100:
                return 9;
            case 48000:
                return 10;
            case 88200:
                return 1;
            case 96000:
                return 11;
            case 176400:
                return 2;
            case 192000:
                return 3;
            default:
                return -1;
        }
    }

    /* renamed from: b */
    public final long m3832b() {
        long j8 = this.f6251j;
        if (j8 == 0) {
            return -9223372036854775807L;
        }
        return (j8 * 1000000) / this.f6246e;
    }

    /* renamed from: c */
    public final C4711s m3833c(byte[] bArr, C4667S c4667s) {
        bArr[4] = Byte.MIN_VALUE;
        int i8 = this.f6245d;
        if (i8 <= 0) {
            i8 = -1;
        }
        C4667S c4667s2 = this.f6253l;
        if (c4667s2 != null) {
            c4667s = c4667s2.m7725b(c4667s);
        }
        C4709r c4709r = new C4709r();
        c4709r.f18480m = AbstractC4668T.m7742q("audio/flac");
        c4709r.f18481n = i8;
        c4709r.f18458E = this.f6248g;
        c4709r.f18459F = this.f6246e;
        String str = AbstractC5617G.f22445a;
        c4709r.f18460G = AbstractC5617G.m9262G(this.f6249h, ByteOrder.LITTLE_ENDIAN);
        c4709r.f18483p = Collections.singletonList(bArr);
        c4709r.f18478k = c4667s;
        return new C4711s(c4709r);
    }

    public C1749u(int i8, int i9, int i10, int i11, int i12, int i13, int i14, long j8, C2770w c2770w, C4667S c4667s) {
        this.f6242a = i8;
        this.f6243b = i9;
        this.f6244c = i10;
        this.f6245d = i11;
        this.f6246e = i12;
        this.f6247f = m3831d(i12);
        this.f6248g = i13;
        this.f6249h = i14;
        this.f6250i = m3830a(i14);
        this.f6251j = j8;
        this.f6252k = c2770w;
        this.f6253l = c4667s;
    }
}
