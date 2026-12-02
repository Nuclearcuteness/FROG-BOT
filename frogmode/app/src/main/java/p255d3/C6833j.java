package p255d3;

import java.util.ArrayList;
import java.util.Arrays;
import p072I2.AbstractC1730b;
import p072I2.C1716A;
import p072I2.C1726K;
import p072I2.C1727L;
import p072I2.C1728M;
import p091K4.C2385c7;
import p129P.AbstractC3489c;
import p172U1.AbstractC4668T;
import p172U1.C4667S;
import p172U1.C4670V;
import p172U1.C4709r;
import p172U1.C4711s;
import p199X1.AbstractC5622e;
import p199X1.C5642y;
import p301i6.AbstractC8318Q;
import p403u3.C11272S;

/* renamed from: d3.j */
/* loaded from: classes3.dex */
public final class C6833j extends AbstractC6832i {

    /* renamed from: n */
    public C2385c7 f27358n;

    /* renamed from: o */
    public int f27359o;

    /* renamed from: p */
    public boolean f27360p;

    /* renamed from: q */
    public C1716A f27361q;

    /* renamed from: r */
    public C1727L f27362r;

    @Override // p255d3.AbstractC6832i
    /* renamed from: a */
    public final void mo12153a(long j8) {
        this.f27351g = j8;
        this.f27360p = j8 != 0;
        C1716A c1716a = this.f27361q;
        this.f27359o = c1716a != null ? c1716a.f6109e : 0;
    }

    @Override // p255d3.AbstractC6832i
    /* renamed from: b */
    public final long mo12144b(C5642y c5642y) {
        byte b8 = c5642y.f22535a[0];
        if ((b8 & 1) == 1) {
            return -1L;
        }
        C2385c7 c2385c7 = this.f27358n;
        AbstractC3489c.m6427G(c2385c7);
        boolean z8 = ((C1728M[]) c2385c7.f8651q)[(b8 >> 1) & (255 >>> (8 - c2385c7.f8647m))].f6143b;
        C1716A c1716a = (C1716A) c2385c7.f8648n;
        int i8 = !z8 ? c1716a.f6109e : c1716a.f6110f;
        long j8 = this.f27360p ? (this.f27359o + i8) / 4 : 0;
        byte[] bArr = c5642y.f22535a;
        int length = bArr.length;
        int i9 = c5642y.f22537c + 4;
        if (length < i9) {
            byte[] copyOf = Arrays.copyOf(bArr, i9);
            c5642y.m9406L(copyOf.length, copyOf);
        } else {
            c5642y.m9407M(i9);
        }
        byte[] bArr2 = c5642y.f22535a;
        int i10 = c5642y.f22537c;
        bArr2[i10 - 4] = (byte) (j8 & 255);
        bArr2[i10 - 3] = (byte) ((j8 >>> 8) & 255);
        bArr2[i10 - 2] = (byte) ((j8 >>> 16) & 255);
        bArr2[i10 - 1] = (byte) ((j8 >>> 24) & 255);
        this.f27360p = true;
        this.f27359o = i8;
        return j8;
    }

    /* JADX WARN: Type inference failed for: r1v45, types: [byte[], java.io.Serializable] */
    /* JADX WARN: Type inference failed for: r8v1, types: [byte[], java.io.Serializable, java.lang.Object] */
    @Override // p255d3.AbstractC6832i
    /* renamed from: c */
    public final boolean mo12145c(C5642y c5642y, long j8, C11272S c11272s) {
        C2385c7 c2385c7;
        C1716A c1716a;
        C1716A c1716a2;
        long j9;
        if (this.f27358n != null) {
            ((C4711s) c11272s.f47926n).getClass();
            return false;
        }
        C1716A c1716a3 = this.f27361q;
        int i8 = 1;
        int i9 = 4;
        if (c1716a3 == null) {
            AbstractC1730b.m3790A(1, c5642y, false);
            c5642y.m9426t();
            int m9396B = c5642y.m9396B();
            int m9426t = c5642y.m9426t();
            int m9422p = c5642y.m9422p();
            if (m9422p <= 0) {
                m9422p = -1;
            }
            int m9422p2 = c5642y.m9422p();
            int i10 = m9422p2 > 0 ? m9422p2 : -1;
            c5642y.m9422p();
            int m9396B2 = c5642y.m9396B();
            int pow = (int) Math.pow(2.0d, m9396B2 & 15);
            int pow2 = (int) Math.pow(2.0d, (m9396B2 & 240) >> 4);
            c5642y.m9396B();
            ?? copyOf = Arrays.copyOf(c5642y.f22535a, c5642y.f22537c);
            C1716A c1716a4 = new C1716A();
            c1716a4.f6105a = m9396B;
            c1716a4.f6106b = m9426t;
            c1716a4.f6107c = m9422p;
            c1716a4.f6108d = i10;
            c1716a4.f6109e = pow;
            c1716a4.f6110f = pow2;
            c1716a4.f6111g = copyOf;
            this.f27361q = c1716a4;
        } else {
            C1727L c1727l = this.f27362r;
            if (c1727l == null) {
                this.f27362r = AbstractC1730b.m3815y(c5642y, true, true);
            } else {
                int i11 = c5642y.f22537c;
                ?? r8 = new byte[i11];
                System.arraycopy(c5642y.f22535a, 0, r8, 0, i11);
                int i12 = 5;
                AbstractC1730b.m3790A(5, c5642y, false);
                int m9396B3 = c5642y.m9396B() + 1;
                C1726K c1726k = new C1726K(c5642y.f22535a);
                c1726k.m3787t(c5642y.f22536b * 8);
                int i13 = 0;
                while (true) {
                    int i14 = 2;
                    int i15 = 16;
                    if (i13 >= m9396B3) {
                        C1716A c1716a5 = c1716a3;
                        int i16 = 6;
                        int m3776i = c1726k.m3776i(6) + 1;
                        for (int i17 = 0; i17 < m3776i; i17++) {
                            if (c1726k.m3776i(16) != 0) {
                                throw C4670V.m7743a(null, "placeholder of time domain transforms not zeroed out");
                            }
                        }
                        int m3776i2 = c1726k.m3776i(6) + 1;
                        int i18 = 0;
                        while (true) {
                            int i19 = 3;
                            if (i18 < m3776i2) {
                                int m3776i3 = c1726k.m3776i(i15);
                                if (m3776i3 == 0) {
                                    int i20 = 8;
                                    c1726k.m3787t(8);
                                    c1726k.m3787t(16);
                                    c1726k.m3787t(16);
                                    c1726k.m3787t(6);
                                    c1726k.m3787t(8);
                                    int m3776i4 = c1726k.m3776i(4) + 1;
                                    int i21 = 0;
                                    while (i21 < m3776i4) {
                                        c1726k.m3787t(i20);
                                        i21++;
                                        i20 = 8;
                                    }
                                } else {
                                    if (m3776i3 != i8) {
                                        throw C4670V.m7743a(null, "floor type greater than 1 not decodable: " + m3776i3);
                                    }
                                    int m3776i5 = c1726k.m3776i(5);
                                    int[] iArr = new int[m3776i5];
                                    int i22 = -1;
                                    for (int i23 = 0; i23 < m3776i5; i23++) {
                                        int m3776i6 = c1726k.m3776i(4);
                                        iArr[i23] = m3776i6;
                                        if (m3776i6 > i22) {
                                            i22 = m3776i6;
                                        }
                                    }
                                    int i24 = i22 + 1;
                                    int[] iArr2 = new int[i24];
                                    int i25 = 0;
                                    while (i25 < i24) {
                                        iArr2[i25] = c1726k.m3776i(i19) + 1;
                                        int m3776i7 = c1726k.m3776i(i14);
                                        int i26 = 8;
                                        if (m3776i7 > 0) {
                                            c1726k.m3787t(8);
                                        }
                                        int i27 = 0;
                                        while (i27 < (1 << m3776i7)) {
                                            c1726k.m3787t(i26);
                                            i27++;
                                            i26 = 8;
                                        }
                                        i25++;
                                        i19 = 3;
                                        i14 = 2;
                                    }
                                    c1726k.m3787t(2);
                                    int m3776i8 = c1726k.m3776i(4);
                                    int i28 = 0;
                                    int i29 = 0;
                                    for (int i30 = 0; i30 < m3776i5; i30++) {
                                        i28 += iArr2[iArr[i30]];
                                        while (i29 < i28) {
                                            c1726k.m3787t(m3776i8);
                                            i29++;
                                        }
                                    }
                                }
                                i18++;
                                i16 = 6;
                                i8 = 1;
                                i15 = 16;
                                i14 = 2;
                            } else {
                                int m3776i9 = c1726k.m3776i(i16) + 1;
                                int i31 = 0;
                                while (i31 < m3776i9) {
                                    if (c1726k.m3776i(16) > 2) {
                                        throw C4670V.m7743a(null, "residueType greater than 2 is not decodable");
                                    }
                                    c1726k.m3787t(24);
                                    c1726k.m3787t(24);
                                    c1726k.m3787t(24);
                                    int m3776i10 = c1726k.m3776i(i16) + 1;
                                    int i32 = 8;
                                    c1726k.m3787t(8);
                                    int[] iArr3 = new int[m3776i10];
                                    for (int i33 = 0; i33 < m3776i10; i33++) {
                                        iArr3[i33] = ((c1726k.m3775h() ? c1726k.m3776i(5) : 0) * 8) + c1726k.m3776i(3);
                                    }
                                    int i34 = 0;
                                    while (i34 < m3776i10) {
                                        int i35 = 0;
                                        while (i35 < i32) {
                                            if ((iArr3[i34] & (1 << i35)) != 0) {
                                                c1726k.m3787t(i32);
                                            }
                                            i35++;
                                            i32 = 8;
                                        }
                                        i34++;
                                        i32 = 8;
                                    }
                                    i31++;
                                    i16 = 6;
                                }
                                int m3776i11 = c1726k.m3776i(i16) + 1;
                                int i36 = 0;
                                while (i36 < m3776i11) {
                                    int m3776i12 = c1726k.m3776i(16);
                                    if (m3776i12 != 0) {
                                        AbstractC5622e.m9357d("VorbisUtil", "mapping type other than 0 not supported: " + m3776i12);
                                        c1716a = c1716a5;
                                    } else {
                                        int m3776i13 = c1726k.m3775h() ? c1726k.m3776i(4) + 1 : 1;
                                        boolean m3775h = c1726k.m3775h();
                                        c1716a = c1716a5;
                                        int i37 = c1716a.f6105a;
                                        if (m3775h) {
                                            int m3776i14 = c1726k.m3776i(8) + 1;
                                            for (int i38 = 0; i38 < m3776i14; i38++) {
                                                int i39 = i37 - 1;
                                                c1726k.m3787t(AbstractC1730b.m3805o(i39));
                                                c1726k.m3787t(AbstractC1730b.m3805o(i39));
                                            }
                                        }
                                        if (c1726k.m3776i(2) != 0) {
                                            throw C4670V.m7743a(null, "to reserved bits must be zero after mapping coupling steps");
                                        }
                                        if (m3776i13 > 1) {
                                            for (int i40 = 0; i40 < i37; i40++) {
                                                c1726k.m3787t(4);
                                            }
                                        }
                                        for (int i41 = 0; i41 < m3776i13; i41++) {
                                            c1726k.m3787t(8);
                                            c1726k.m3787t(8);
                                            c1726k.m3787t(8);
                                        }
                                    }
                                    i36++;
                                    c1716a5 = c1716a;
                                }
                                C1716A c1716a6 = c1716a5;
                                int m3776i15 = c1726k.m3776i(6);
                                int i42 = m3776i15 + 1;
                                C1728M[] c1728mArr = new C1728M[i42];
                                for (int i43 = 0; i43 < i42; i43++) {
                                    boolean m3775h2 = c1726k.m3775h();
                                    c1726k.m3776i(16);
                                    c1726k.m3776i(16);
                                    c1726k.m3776i(8);
                                    c1728mArr[i43] = new C1728M(m3775h2);
                                }
                                if (!c1726k.m3775h()) {
                                    throw C4670V.m7743a(null, "framing bit after modes not set as expected");
                                }
                                c2385c7 = new C2385c7(c1716a6, c1727l, r8, c1728mArr, AbstractC1730b.m3805o(m3776i15));
                            }
                        }
                    } else {
                        if (c1726k.m3776i(24) != 5653314) {
                            throw C4670V.m7743a(null, "expected code book to start with [0x56, 0x43, 0x42] at " + ((c1726k.f6138d * 8) + c1726k.f6139e));
                        }
                        int m3776i16 = c1726k.m3776i(16);
                        int m3776i17 = c1726k.m3776i(24);
                        if (c1726k.m3775h()) {
                            c1726k.m3787t(i12);
                            for (int i44 = 0; i44 < m3776i17; i44 += c1726k.m3776i(AbstractC1730b.m3805o(m3776i17 - i44))) {
                            }
                        } else {
                            boolean m3775h3 = c1726k.m3775h();
                            for (int i45 = 0; i45 < m3776i17; i45++) {
                                if (!m3775h3) {
                                    c1726k.m3787t(i12);
                                } else if (c1726k.m3775h()) {
                                    c1726k.m3787t(i12);
                                }
                            }
                        }
                        int m3776i18 = c1726k.m3776i(i9);
                        if (m3776i18 > 2) {
                            throw C4670V.m7743a(null, "lookup type greater than 2 not decodable: " + m3776i18);
                        }
                        if (m3776i18 == 1 || m3776i18 == 2) {
                            c1726k.m3787t(32);
                            c1726k.m3787t(32);
                            int m3776i19 = c1726k.m3776i(i9) + 1;
                            c1726k.m3787t(1);
                            if (m3776i18 != 1) {
                                c1716a2 = c1716a3;
                                j9 = m3776i17 * m3776i16;
                            } else if (m3776i16 != 0) {
                                c1716a2 = c1716a3;
                                j9 = (long) Math.floor(Math.pow(m3776i17, 1.0d / m3776i16));
                            } else {
                                c1716a2 = c1716a3;
                                j9 = 0;
                            }
                            c1726k.m3787t((int) (j9 * m3776i19));
                        } else {
                            c1716a2 = c1716a3;
                        }
                        i13++;
                        c1716a3 = c1716a2;
                        i9 = 4;
                        i12 = 5;
                    }
                }
            }
        }
        c2385c7 = null;
        this.f27358n = c2385c7;
        if (c2385c7 == null) {
            return true;
        }
        ArrayList arrayList = new ArrayList();
        C1716A c1716a7 = (C1716A) c2385c7.f8648n;
        arrayList.add((byte[]) c1716a7.f6111g);
        arrayList.add((byte[]) c2385c7.f8650p);
        C4667S m3812v = AbstractC1730b.m3812v(AbstractC8318Q.m13923q(((C1727L) c2385c7.f8649o).f6141n));
        C4709r c4709r = new C4709r();
        c4709r.f18479l = AbstractC4668T.m7742q("audio/ogg");
        c4709r.f18480m = AbstractC4668T.m7742q("audio/vorbis");
        c4709r.f18475h = c1716a7.f6108d;
        c4709r.f18476i = c1716a7.f6107c;
        c4709r.f18458E = c1716a7.f6105a;
        c4709r.f18459F = c1716a7.f6106b;
        c4709r.f18483p = arrayList;
        c4709r.f18478k = m3812v;
        c11272s.f47926n = new C4711s(c4709r);
        return true;
    }

    @Override // p255d3.AbstractC6832i
    /* renamed from: d */
    public final void mo12146d(boolean z8) {
        super.mo12146d(z8);
        if (z8) {
            this.f27358n = null;
            this.f27361q = null;
            this.f27362r = null;
        }
        this.f27359o = 0;
        this.f27360p = false;
    }
}
