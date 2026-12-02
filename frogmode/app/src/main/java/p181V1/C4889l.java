package p181V1;

import java.util.Arrays;
import p129P.AbstractC3489c;

/* renamed from: V1.l */
/* loaded from: classes3.dex */
public final class C4889l {

    /* renamed from: a */
    public final int f19530a;

    /* renamed from: b */
    public final int f19531b;

    /* renamed from: c */
    public final float f19532c;

    /* renamed from: d */
    public final float f19533d;

    /* renamed from: e */
    public final float f19534e;

    /* renamed from: f */
    public final int f19535f;

    /* renamed from: g */
    public final int f19536g;

    /* renamed from: h */
    public final int f19537h;

    /* renamed from: i */
    public final short[] f19538i;

    /* renamed from: j */
    public short[] f19539j;

    /* renamed from: k */
    public int f19540k;

    /* renamed from: l */
    public short[] f19541l;

    /* renamed from: m */
    public int f19542m;

    /* renamed from: n */
    public short[] f19543n;

    /* renamed from: o */
    public int f19544o;

    /* renamed from: p */
    public int f19545p;

    /* renamed from: q */
    public int f19546q;

    /* renamed from: r */
    public int f19547r;

    /* renamed from: s */
    public int f19548s;

    /* renamed from: t */
    public int f19549t;

    /* renamed from: u */
    public int f19550u;

    /* renamed from: v */
    public int f19551v;

    /* renamed from: w */
    public double f19552w;

    public C4889l(float f8, float f9, int i8, int i9, int i10) {
        this.f19530a = i8;
        this.f19531b = i9;
        this.f19532c = f8;
        this.f19533d = f9;
        this.f19534e = i8 / i10;
        this.f19535f = i8 / 400;
        int i11 = i8 / 65;
        this.f19536g = i11;
        int i12 = i11 * 2;
        this.f19537h = i12;
        this.f19538i = new short[i12];
        this.f19539j = new short[i12 * i9];
        this.f19541l = new short[i12 * i9];
        this.f19543n = new short[i12 * i9];
    }

    /* renamed from: e */
    public static void m8146e(int i8, int i9, short[] sArr, int i10, short[] sArr2, int i11, short[] sArr3, int i12) {
        for (int i13 = 0; i13 < i9; i13++) {
            int i14 = (i10 * i9) + i13;
            int i15 = (i12 * i9) + i13;
            int i16 = (i11 * i9) + i13;
            for (int i17 = 0; i17 < i8; i17++) {
                sArr[i14] = (short) (((sArr3[i15] * i17) + ((i8 - i17) * sArr2[i16])) / i8);
                i14 += i9;
                i16 += i9;
                i15 += i9;
            }
        }
    }

    /* renamed from: a */
    public final void m8147a(short[] sArr, int i8, int i9) {
        short[] m8149c = m8149c(this.f19541l, this.f19542m, i9);
        this.f19541l = m8149c;
        int i10 = this.f19531b;
        System.arraycopy(sArr, i8 * i10, m8149c, this.f19542m * i10, i10 * i9);
        this.f19542m += i9;
    }

    /* renamed from: b */
    public final void m8148b(short[] sArr, int i8, int i9) {
        int i10 = this.f19537h / i9;
        int i11 = this.f19531b;
        int i12 = i9 * i11;
        int i13 = i8 * i11;
        for (int i14 = 0; i14 < i10; i14++) {
            int i15 = 0;
            for (int i16 = 0; i16 < i12; i16++) {
                i15 += sArr[(i14 * i12) + i13 + i16];
            }
            this.f19538i[i14] = (short) (i15 / i12);
        }
    }

    /* renamed from: c */
    public final short[] m8149c(short[] sArr, int i8, int i9) {
        int length = sArr.length;
        int i10 = this.f19531b;
        int i11 = length / i10;
        return i8 + i9 <= i11 ? sArr : Arrays.copyOf(sArr, (((i11 * 3) / 2) + i9) * i10);
    }

    /* renamed from: d */
    public final int m8150d(short[] sArr, int i8, int i9, int i10) {
        int i11 = i8 * this.f19531b;
        int i12 = 255;
        int i13 = 1;
        int i14 = 0;
        int i15 = 0;
        while (i9 <= i10) {
            int i16 = 0;
            for (int i17 = 0; i17 < i9; i17++) {
                i16 += Math.abs(sArr[i11 + i17] - sArr[(i11 + i9) + i17]);
            }
            if (i16 * i14 < i13 * i9) {
                i14 = i9;
                i13 = i16;
            }
            if (i16 * i12 > i15 * i9) {
                i12 = i9;
                i15 = i16;
            }
            i9++;
        }
        this.f19550u = i13 / i14;
        this.f19551v = i15 / i12;
        return i14;
    }

    /* renamed from: f */
    public final void m8151f() {
        float f8;
        double d8;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        long j8;
        long j9;
        int i15 = this.f19542m;
        float f9 = this.f19532c;
        float f10 = this.f19533d;
        double d9 = f9 / f10;
        float f11 = this.f19534e * f10;
        int i16 = this.f19530a;
        int i17 = this.f19531b;
        int i18 = 0;
        int i19 = 1;
        if (d9 > 1.0000100135803223d || d9 < 0.9999899864196777d) {
            int i20 = this.f19540k;
            int i21 = this.f19537h;
            if (i20 >= i21) {
                int i22 = 0;
                while (true) {
                    int i23 = this.f19547r;
                    if (i23 > 0) {
                        int min = Math.min(i21, i23);
                        m8147a(this.f19539j, i22, min);
                        this.f19547r -= min;
                        i22 += min;
                        f8 = f11;
                        d8 = d9;
                    } else {
                        short[] sArr = this.f19539j;
                        int i24 = i16 > 4000 ? i16 / 4000 : 1;
                        int i25 = this.f19536g;
                        int i26 = this.f19535f;
                        if (i17 == i19 && i24 == i19) {
                            i8 = m8150d(sArr, i22, i26, i25);
                            f8 = f11;
                            d8 = d9;
                        } else {
                            m8148b(sArr, i22, i24);
                            f8 = f11;
                            d8 = d9;
                            short[] sArr2 = this.f19538i;
                            int m8150d = m8150d(sArr2, i18, i26 / i24, i25 / i24);
                            if (i24 != 1) {
                                int i27 = m8150d * i24;
                                int i28 = i24 * 4;
                                int i29 = i27 - i28;
                                int i30 = i27 + i28;
                                if (i29 >= i26) {
                                    i26 = i29;
                                }
                                if (i30 <= i25) {
                                    i25 = i30;
                                }
                                if (i17 == 1) {
                                    i8 = m8150d(sArr, i22, i26, i25);
                                } else {
                                    m8148b(sArr, i22, 1);
                                    i8 = m8150d(sArr2, i18, i26, i25);
                                }
                            } else {
                                i8 = m8150d;
                            }
                        }
                        int i31 = this.f19550u;
                        int i32 = this.f19551v;
                        if (i31 == 0 || (i9 = this.f19548s) == 0 || i32 > i31 * 3 || i31 * 2 <= this.f19549t * 3) {
                            i9 = i8;
                        }
                        this.f19549t = i31;
                        this.f19548s = i8;
                        if (d8 > 1.0d) {
                            short[] sArr3 = this.f19539j;
                            if (d8 >= 2.0d) {
                                double d10 = (i9 / (d8 - 1.0d)) + this.f19552w;
                                i11 = (int) Math.round(d10);
                                this.f19552w = d10 - i11;
                            } else {
                                double d11 = (((2.0d - d8) * i9) / (d8 - 1.0d)) + this.f19552w;
                                int round = (int) Math.round(d11);
                                this.f19547r = round;
                                this.f19552w = d11 - round;
                                i11 = i9;
                            }
                            short[] m8149c = m8149c(this.f19541l, this.f19542m, i11);
                            this.f19541l = m8149c;
                            int i33 = i22 + i9;
                            int i34 = i22;
                            int i35 = i11;
                            m8146e(i35, this.f19531b, m8149c, this.f19542m, sArr3, i34, sArr3, i33);
                            this.f19542m += i35;
                            i22 = i9 + i35 + i34;
                        } else {
                            int i36 = i22;
                            short[] sArr4 = this.f19539j;
                            if (d8 < 0.5d) {
                                double d12 = ((i9 * d8) / (1.0d - d8)) + this.f19552w;
                                int round2 = (int) Math.round(d12);
                                this.f19552w = d12 - round2;
                                i10 = round2;
                            } else {
                                double d13 = ((((d8 * 2.0d) - 1.0d) * i9) / (1.0d - d8)) + this.f19552w;
                                int round3 = (int) Math.round(d13);
                                this.f19547r = round3;
                                this.f19552w = d13 - round3;
                                i10 = i9;
                            }
                            int i37 = i9 + i10;
                            short[] m8149c2 = m8149c(this.f19541l, this.f19542m, i37);
                            this.f19541l = m8149c2;
                            System.arraycopy(sArr4, i36 * i17, m8149c2, this.f19542m * i17, i9 * i17);
                            m8146e(i10, this.f19531b, this.f19541l, this.f19542m + i9, sArr4, i36 + i9, sArr4, i36);
                            this.f19542m += i37;
                            i22 = i36 + i10;
                        }
                    }
                    if (i22 + i21 > i20) {
                        break;
                    }
                    f11 = f8;
                    d9 = d8;
                    i18 = 0;
                    i19 = 1;
                }
                int i38 = this.f19540k - i22;
                short[] sArr5 = this.f19539j;
                System.arraycopy(sArr5, i22 * i17, sArr5, 0, i38 * i17);
                this.f19540k = i38;
                if (f8 != 1.0f || this.f19542m == i15) {
                }
                long j10 = (long) (i16 / f8);
                long j11 = i16;
                while (j10 != 0 && j11 != 0 && j10 % 2 == 0 && j11 % 2 == 0) {
                    j10 /= 2;
                    j11 /= 2;
                }
                int i39 = this.f19542m - i15;
                short[] m8149c3 = m8149c(this.f19543n, this.f19544o, i39);
                this.f19543n = m8149c3;
                System.arraycopy(this.f19541l, i15 * i17, m8149c3, this.f19544o * i17, i39 * i17);
                this.f19542m = i15;
                this.f19544o += i39;
                int i40 = 0;
                while (true) {
                    i12 = this.f19544o;
                    i13 = i12 - 1;
                    if (i40 >= i13) {
                        break;
                    }
                    while (true) {
                        i14 = this.f19545p + 1;
                        j8 = i14;
                        long j12 = j8 * j10;
                        j9 = this.f19546q;
                        if (j12 <= j9 * j11) {
                            break;
                        }
                        this.f19541l = m8149c(this.f19541l, this.f19542m, 1);
                        int i41 = 0;
                        while (i41 < i17) {
                            short[] sArr6 = this.f19541l;
                            int i42 = (this.f19542m * i17) + i41;
                            short[] sArr7 = this.f19543n;
                            int i43 = (i40 * i17) + i41;
                            short s7 = sArr7[i43];
                            short s8 = sArr7[i43 + i17];
                            int i44 = i40;
                            long j13 = (r12 + 1) * j10;
                            long j14 = j13 - (this.f19546q * j11);
                            long j15 = j13 - (this.f19545p * j10);
                            sArr6[i42] = (short) ((((j15 - j14) * s8) + (s7 * j14)) / j15);
                            i41++;
                            i40 = i44;
                        }
                        this.f19546q++;
                        this.f19542m++;
                        i40 = i40;
                    }
                    int i45 = i40;
                    this.f19545p = i14;
                    if (j8 == j11) {
                        this.f19545p = 0;
                        AbstractC3489c.m6426F(j9 == j10);
                        this.f19546q = 0;
                    }
                    i40 = i45 + 1;
                }
                if (i13 == 0) {
                    return;
                }
                short[] sArr8 = this.f19543n;
                System.arraycopy(sArr8, i13 * i17, sArr8, 0, (i12 - i13) * i17);
                this.f19544o -= i13;
                return;
            }
        } else {
            m8147a(this.f19539j, 0, this.f19540k);
            this.f19540k = 0;
        }
        f8 = f11;
        if (f8 != 1.0f) {
        }
    }
}
