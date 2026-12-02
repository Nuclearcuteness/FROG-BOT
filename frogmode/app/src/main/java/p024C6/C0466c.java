package p024C6;

import java.lang.reflect.Array;
import java.util.Arrays;
import p407v.AbstractC11375i;

/* renamed from: C6.c */
/* loaded from: classes3.dex */
public final class C0466c {

    /* renamed from: f */
    public static final byte[][] f1626f = {new byte[]{-1, 7, 10, 15, 20, 26, 18, 20, 24, 30, 18, 20, 24, 26, 30, 22, 24, 28, 30, 28, 28, 28, 28, 30, 30, 26, 28, 30, 30, 30, 30, 30, 30, 30, 30, 30, 30, 30, 30, 30, 30}, new byte[]{-1, 10, 16, 26, 18, 24, 16, 18, 22, 22, 26, 30, 22, 22, 24, 24, 28, 28, 26, 26, 26, 26, 28, 28, 28, 28, 28, 28, 28, 28, 28, 28, 28, 28, 28, 28, 28, 28, 28, 28, 28}, new byte[]{-1, 13, 22, 18, 26, 18, 24, 18, 22, 20, 24, 28, 26, 24, 20, 30, 24, 28, 28, 26, 30, 28, 30, 30, 30, 30, 28, 30, 30, 30, 30, 30, 30, 30, 30, 30, 30, 30, 30, 30, 30}, new byte[]{-1, 17, 28, 22, 16, 22, 28, 26, 26, 24, 28, 24, 28, 22, 24, 24, 30, 28, 28, 26, 28, 30, 24, 30, 30, 30, 30, 30, 30, 30, 30, 30, 30, 30, 30, 30, 30, 30, 30, 30, 30}};

    /* renamed from: g */
    public static final byte[][] f1627g = {new byte[]{-1, 1, 1, 1, 1, 1, 2, 2, 2, 2, 4, 4, 4, 4, 4, 6, 6, 6, 6, 7, 8, 8, 9, 9, 10, 12, 12, 12, 13, 14, 15, 16, 17, 18, 19, 19, 20, 21, 22, 24, 25}, new byte[]{-1, 1, 1, 1, 2, 2, 4, 4, 4, 5, 5, 5, 8, 9, 9, 10, 10, 11, 13, 14, 16, 17, 17, 18, 20, 21, 23, 25, 26, 28, 29, 31, 33, 35, 37, 38, 40, 43, 45, 47, 49}, new byte[]{-1, 1, 1, 2, 2, 4, 4, 6, 6, 8, 8, 8, 10, 12, 16, 12, 17, 16, 18, 21, 20, 23, 23, 25, 27, 29, 34, 34, 35, 38, 40, 43, 45, 48, 51, 53, 56, 59, 62, 65, 68}, new byte[]{-1, 1, 1, 2, 4, 4, 4, 5, 6, 8, 8, 11, 11, 16, 16, 18, 16, 19, 21, 25, 25, 25, 34, 30, 32, 35, 37, 40, 42, 45, 48, 51, 54, 57, 60, 63, 66, 70, 74, 77, 81}};

    /* renamed from: a */
    public final int f1628a;

    /* renamed from: b */
    public final int f1629b;

    /* renamed from: c */
    public final int f1630c;

    /* renamed from: d */
    public final boolean[][] f1631d;

    /* renamed from: e */
    public final boolean[][] f1632e;

    public C0466c(byte[] bArr, int i8, int i9) {
        int i10;
        int i11;
        int[] iArr;
        boolean[][] zArr;
        int i12;
        int i13;
        byte[] bArr2 = bArr;
        if (i8 < 1 || i8 > 40) {
            throw new IllegalArgumentException("Version value out of range");
        }
        this.f1628a = i8;
        int i14 = (i8 * 4) + 17;
        this.f1629b = i14;
        if (i9 == 0) {
            throw null;
        }
        this.f1630c = i9;
        int i15 = 2;
        Class cls = Boolean.TYPE;
        this.f1631d = (boolean[][]) Array.newInstance((Class<?>) cls, i14, i14);
        this.f1632e = (boolean[][]) Array.newInstance((Class<?>) cls, i14, i14);
        int i16 = 0;
        while (true) {
            i10 = this.f1629b;
            if (i16 >= i10) {
                break;
            }
            int i17 = i16 % 2;
            m1175j(6, i16, i17 == 0);
            m1175j(i16, 6, i17 == 0);
            i16++;
        }
        m1172b(3, 3);
        int i18 = i10 - 4;
        m1172b(i18, 3);
        m1172b(3, i18);
        int i19 = this.f1628a;
        if (i19 == 1) {
            iArr = new int[0];
        } else {
            int i20 = i19 / 7;
            int i21 = i20 + 2;
            if (i19 == 32) {
                i11 = 26;
            } else {
                int i22 = i21 * 2;
                i11 = ((((i19 * 4) + i22) + 1) / (i22 - 2)) * 2;
            }
            int[] iArr2 = new int[i21];
            iArr2[0] = 6;
            int i23 = i20 + 1;
            int i24 = i10 - 7;
            while (i23 >= 1) {
                iArr2[i23] = i24;
                i23--;
                i24 -= i11;
            }
            iArr = iArr2;
        }
        int length = iArr.length;
        int i25 = 0;
        while (i25 < length) {
            int i26 = 0;
            while (i26 < length) {
                if ((i25 != 0 || i26 != 0) && ((i25 != 0 || i26 != length - 1) && (i25 != length - 1 || i26 != 0))) {
                    int i27 = iArr[i25];
                    int i28 = iArr[i26];
                    int i29 = -2;
                    while (i29 <= i15) {
                        int i30 = -2;
                        while (i30 <= i15) {
                            int i31 = i29;
                            m1175j(i27 + i30, i28 + i29, Math.max(Math.abs(i30), Math.abs(i31)) != 1);
                            i30++;
                            i29 = i31;
                            i15 = 2;
                        }
                        i29++;
                        i15 = 2;
                    }
                }
                i26++;
                i15 = 2;
            }
            i25++;
            i15 = 2;
        }
        m1173c(0);
        if (i19 >= 7) {
            int i32 = i19;
            for (int i33 = 0; i33 < 12; i33++) {
                i32 = ((i32 >>> 11) * 7973) ^ (i32 << 1);
            }
            int i34 = (i19 << 12) | i32;
            for (int i35 = 0; i35 < 18; i35++) {
                boolean m1167f = m1167f(i34, i35);
                int i36 = (i35 % 3) + (i10 - 11);
                int i37 = i35 / 3;
                m1175j(i36, i37, m1167f);
                m1175j(i37, i36, m1167f);
            }
        }
        int length2 = bArr2.length;
        int i38 = this.f1628a;
        int i39 = this.f1630c;
        if (length2 != m1168g(i38, i39)) {
            throw new IllegalArgumentException();
        }
        int i40 = f1627g[AbstractC11375i.m18602c(i39)][i38];
        int i41 = f1626f[AbstractC11375i.m18602c(i39)][i38];
        int m1169h = m1169h(i38) / 8;
        int i42 = i40 - (m1169h % i40);
        int i43 = m1169h / i40;
        byte[][] bArr3 = new byte[i40][];
        if (i41 < 1 || i41 > 255) {
            throw new IllegalArgumentException("Degree out of range");
        }
        byte[] bArr4 = new byte[i41];
        int i44 = i41 - 1;
        bArr4[i44] = 1;
        int i45 = 1;
        for (int i46 = 0; i46 < i41; i46++) {
            int i47 = 0;
            while (i47 < i41) {
                byte m1170i = (byte) m1170i(bArr4[i47] & 255, i45);
                bArr4[i47] = m1170i;
                int i48 = i47 + 1;
                if (i48 < i41) {
                    bArr4[i47] = (byte) (m1170i ^ bArr4[i48]);
                }
                i47 = i48;
            }
            i45 = m1170i(i45, 2);
        }
        int i49 = 0;
        int i50 = 0;
        while (i49 < i40) {
            byte[] copyOfRange = Arrays.copyOfRange(bArr2, i50, ((i50 + i43) - i41) + (i49 < i42 ? 0 : 1));
            int length3 = i50 + copyOfRange.length;
            byte[] copyOf = Arrays.copyOf(copyOfRange, i43 + 1);
            byte[] bArr5 = new byte[i41];
            int length4 = copyOfRange.length;
            int i51 = 0;
            while (i51 < length4) {
                int i52 = i51;
                int i53 = i49;
                int i54 = length3;
                int i55 = (copyOfRange[i51] ^ bArr5[0]) & 255;
                System.arraycopy(bArr5, 1, bArr5, 0, i44);
                bArr5[i44] = 0;
                int i56 = 0;
                while (i56 < i41) {
                    int i57 = i56;
                    bArr5[i57] = (byte) (bArr5[i56] ^ m1170i(bArr4[i57] & 255, i55));
                    i56 = i57 + 1;
                }
                i51 = i52 + 1;
                length3 = i54;
                i49 = i53;
            }
            int i58 = i49;
            System.arraycopy(bArr5, 0, copyOf, copyOf.length - i41, i41);
            bArr3[i58] = copyOf;
            i49 = i58 + 1;
            i50 = length3;
            bArr2 = bArr;
        }
        byte[] bArr6 = new byte[m1169h];
        int i59 = 0;
        int i60 = 0;
        while (i59 < bArr3[0].length) {
            int i61 = i60;
            for (int i62 = 0; i62 < i40; i62++) {
                if (i59 != i43 - i41 || i62 >= i42) {
                    bArr6[i61] = bArr3[i62][i59];
                    i61++;
                }
            }
            i59++;
            i60 = i61;
        }
        if (m1169h != m1169h(this.f1628a) / 8) {
            throw new IllegalArgumentException();
        }
        int i63 = this.f1629b;
        int i64 = i63 - 1;
        int i65 = i64;
        int i66 = 0;
        while (i65 >= 1) {
            i65 = i65 == 6 ? 5 : i65;
            int i67 = i66;
            int i68 = 0;
            while (i68 < i63) {
                int i69 = i67;
                for (int i70 = 0; i70 < 2; i70++) {
                    int i71 = i65 - i70;
                    int i72 = ((i65 + 1) & 2) == 0 ? i64 - i68 : i68;
                    if (!this.f1632e[i72][i71] && i69 < m1169h * 8) {
                        this.f1631d[i72][i71] = m1167f(bArr6[i69 >>> 3], 7 - (i69 & 7));
                        i69++;
                    }
                }
                i68++;
                i67 = i69;
            }
            i65 -= 2;
            i66 = i67;
        }
        int i73 = -1;
        int i74 = Integer.MAX_VALUE;
        for (int i75 = 0; i75 < 8; i75++) {
            m1171a(i75);
            m1173c(i75);
            int i76 = 0;
            int i77 = 0;
            while (true) {
                zArr = this.f1631d;
                i12 = this.f1629b;
                if (i76 >= i12) {
                    break;
                }
                int[] iArr3 = new int[7];
                int i78 = i77;
                boolean z8 = false;
                int i79 = 0;
                for (int i80 = 0; i80 < i12; i80++) {
                    if (zArr[i76][i80] == z8) {
                        i79++;
                        if (i79 == 5) {
                            i78 += 3;
                        } else if (i79 > 5) {
                            i78++;
                        }
                    } else {
                        m1174d(iArr3, i79);
                        i78 = z8 ? i78 : i78 + (m1166e(iArr3) * 40);
                        z8 = zArr[i76][i80];
                        i79 = 1;
                    }
                }
                if (z8) {
                    m1174d(iArr3, i79);
                    i79 = 0;
                }
                m1174d(iArr3, i79 + this.f1629b);
                i77 = (m1166e(iArr3) * 40) + i78;
                i76++;
            }
            for (int i81 = 0; i81 < i12; i81++) {
                int[] iArr4 = new int[7];
                int i82 = i77;
                boolean z9 = false;
                int i83 = 0;
                for (int i84 = 0; i84 < i12; i84++) {
                    if (zArr[i84][i81] == z9) {
                        i83++;
                        if (i83 == 5) {
                            i82 += 3;
                        } else if (i83 > 5) {
                            i82++;
                        }
                    } else {
                        m1174d(iArr4, i83);
                        i82 = z9 ? i82 : i82 + (m1166e(iArr4) * 40);
                        z9 = zArr[i84][i81];
                        i83 = 1;
                    }
                }
                if (z9) {
                    m1174d(iArr4, i83);
                    i13 = 0;
                } else {
                    i13 = i83;
                }
                m1174d(iArr4, i13 + this.f1629b);
                i77 = (m1166e(iArr4) * 40) + i82;
            }
            int i85 = 0;
            while (true) {
                int i86 = i12 - 1;
                if (i85 >= i86) {
                    break;
                }
                int i87 = i77;
                int i88 = 0;
                while (i88 < i86) {
                    boolean[] zArr2 = zArr[i85];
                    boolean z10 = zArr2[i88];
                    int i89 = i88 + 1;
                    if (z10 == zArr2[i89]) {
                        boolean[] zArr3 = zArr[i85 + 1];
                        if (z10 == zArr3[i88] && z10 == zArr3[i89]) {
                            i87 += 3;
                        }
                    }
                    i88 = i89;
                }
                i85++;
                i77 = i87;
            }
            int length5 = zArr.length;
            int i90 = 0;
            int i91 = 0;
            while (i90 < length5) {
                int i92 = i91;
                for (boolean z11 : zArr[i90]) {
                    if (z11) {
                        i92++;
                    }
                }
                i90++;
                i91 = i92;
            }
            int i93 = i12 * i12;
            int abs = (((((Math.abs((i91 * 20) - (i93 * 10)) + i93) - 1) / i93) - 1) * 10) + i77;
            if (abs < i74) {
                i74 = abs;
                i73 = i75;
            }
            m1171a(i75);
        }
        m1171a(i73);
        m1173c(i73);
        this.f1632e = null;
    }

    /* renamed from: e */
    public static int m1166e(int[] iArr) {
        int i8 = iArr[1];
        boolean z8 = i8 > 0 && iArr[2] == i8 && iArr[3] == i8 * 3 && iArr[4] == i8 && iArr[5] == i8;
        return ((!z8 || iArr[0] < i8 * 4 || iArr[6] < i8) ? 0 : 1) + ((!z8 || iArr[6] < i8 * 4 || iArr[0] < i8) ? 0 : 1);
    }

    /* renamed from: f */
    public static boolean m1167f(int i8, int i9) {
        return ((i8 >>> i9) & 1) != 0;
    }

    /* renamed from: g */
    public static int m1168g(int i8, int i9) {
        return (m1169h(i8) / 8) - (f1626f[AbstractC11375i.m18602c(i9)][i8] * f1627g[AbstractC11375i.m18602c(i9)][i8]);
    }

    /* renamed from: h */
    public static int m1169h(int i8) {
        if (i8 < 1 || i8 > 40) {
            throw new IllegalArgumentException("Version number out of range");
        }
        int i9 = i8 * 4;
        int i10 = i9 + 17;
        int i11 = ((i10 * i10) - 223) - ((i9 + 1) * 2);
        if (i8 < 2) {
            return i11;
        }
        int i12 = i8 / 7;
        int i13 = i12 + 1;
        int i14 = (i11 - ((i13 * i13) * 25)) - (i12 * 40);
        return i8 >= 7 ? i14 - 36 : i14;
    }

    /* renamed from: i */
    public static int m1170i(int i8, int i9) {
        int i10 = 0;
        for (int i11 = 7; i11 >= 0; i11--) {
            i10 = (((i10 >>> 7) * 285) ^ (i10 << 1)) ^ (((i9 >>> i11) & 1) * i8);
        }
        return i10;
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x0023, code lost:
    
        if (((((r3 * r1) % 3) + ((r3 + r1) % 2)) % 2) == 0) goto L16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0025, code lost:
    
        r5 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0061, code lost:
    
        r6 = r9.f1631d[r1];
        r6[r3] = ((true ^ r9.f1632e[r1][r3]) & r5) ^ r6[r3];
        r3 = r3 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0027, code lost:
    
        r5 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0032, code lost:
    
        if ((((r5 % 3) + (r5 % 2)) % 2) == 0) goto L16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x003c, code lost:
    
        if (((r5 % 3) + (r5 % 2)) == 0) goto L16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0046, code lost:
    
        if ((((r1 / 2) + (r3 / 3)) % 2) == 0) goto L16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x004d, code lost:
    
        if (((r3 + r1) % 3) == 0) goto L16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0052, code lost:
    
        if ((r3 % 3) == 0) goto L16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0057, code lost:
    
        if ((r1 % 2) == 0) goto L16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x005e, code lost:
    
        if (((r3 + r1) % 2) == 0) goto L16;
     */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m1171a(int i8) {
        if (i8 < 0 || i8 > 7) {
            throw new IllegalArgumentException("Mask value out of range");
        }
        int i9 = 0;
        while (true) {
            int i10 = this.f1629b;
            if (i9 >= i10) {
                return;
            }
            int i11 = 0;
            while (i11 < i10) {
                switch (i8) {
                    case 0:
                        break;
                    case 1:
                        break;
                    case 2:
                        break;
                    case 3:
                        break;
                    case 4:
                        break;
                    case 5:
                        int i12 = i11 * i9;
                        break;
                    case 6:
                        int i13 = i11 * i9;
                        break;
                    case 7:
                        break;
                    default:
                        throw new AssertionError();
                }
            }
            i9++;
        }
    }

    /* renamed from: b */
    public final void m1172b(int i8, int i9) {
        int i10;
        for (int i11 = -4; i11 <= 4; i11++) {
            for (int i12 = -4; i12 <= 4; i12++) {
                int max = Math.max(Math.abs(i12), Math.abs(i11));
                int i13 = i8 + i12;
                int i14 = i9 + i11;
                if (i13 >= 0 && i13 < (i10 = this.f1629b) && i14 >= 0 && i14 < i10) {
                    m1175j(i13, i14, (max == 2 || max == 4) ? false : true);
                }
            }
        }
    }

    /* renamed from: c */
    public final void m1173c(int i8) {
        int i9;
        int i10 = this.f1630c;
        int i11 = 1;
        if (i10 != 1) {
            i11 = 2;
            if (i10 == 2) {
                i11 = 0;
            } else if (i10 == 3) {
                i11 = 3;
            } else if (i10 != 4) {
                throw null;
            }
        }
        int i12 = i8 | (i11 << 3);
        int i13 = 0;
        int i14 = i12;
        for (int i15 = 0; i15 < 10; i15++) {
            i14 = ((i14 >>> 9) * 1335) ^ (i14 << 1);
        }
        int i16 = ((i12 << 10) | i14) ^ 21522;
        for (int i17 = 0; i17 <= 5; i17++) {
            m1175j(8, i17, m1167f(i16, i17));
        }
        m1175j(8, 7, m1167f(i16, 6));
        m1175j(8, 8, m1167f(i16, 7));
        m1175j(7, 8, m1167f(i16, 8));
        for (int i18 = 9; i18 < 15; i18++) {
            m1175j(14 - i18, 8, m1167f(i16, i18));
        }
        while (true) {
            i9 = this.f1629b;
            if (i13 >= 8) {
                break;
            }
            m1175j((i9 - 1) - i13, 8, m1167f(i16, i13));
            i13++;
        }
        for (int i19 = 8; i19 < 15; i19++) {
            m1175j(8, (i9 - 15) + i19, m1167f(i16, i19));
        }
        m1175j(8, i9 - 8, true);
    }

    /* renamed from: d */
    public final void m1174d(int[] iArr, int i8) {
        if (iArr[0] == 0) {
            i8 += this.f1629b;
        }
        System.arraycopy(iArr, 0, iArr, 1, iArr.length - 1);
        iArr[0] = i8;
    }

    /* renamed from: j */
    public final void m1175j(int i8, int i9, boolean z8) {
        this.f1631d[i9][i8] = z8;
        this.f1632e[i9][i8] = true;
    }
}
