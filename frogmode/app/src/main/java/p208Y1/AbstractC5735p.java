package p208Y1;

import java.lang.reflect.Array;
import java.math.RoundingMode;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import p003A2.C0064d0;
import p055G2.C1228m;
import p072I2.C1726K;
import p129P.AbstractC3489c;
import p159S4.AbstractC4069E1;
import p172U1.AbstractC4668T;
import p172U1.C4679c;
import p172U1.C4689h;
import p172U1.C4711s;
import p301i6.AbstractC8312K;
import p301i6.AbstractC8318Q;
import p301i6.AbstractC8367u;
import p301i6.C8315N;
import p301i6.C8354n0;
import p304j$.util.Objects;
import p321k6.AbstractC9475c;
import p403u3.C11272S;

/* renamed from: Y1.p */
/* loaded from: classes3.dex */
public abstract class AbstractC5735p {

    /* renamed from: a */
    public static final byte[] f22740a = {0, 0, 0, 1};

    /* renamed from: b */
    public static final float[] f22741b = {1.0f, 1.0f, 1.0909091f, 0.90909094f, 1.4545455f, 1.2121212f, 2.1818182f, 1.8181819f, 2.909091f, 2.4242425f, 1.6363636f, 1.3636364f, 1.939394f, 1.6161616f, 1.3333334f, 1.5f, 2.0f};

    /* renamed from: c */
    public static final Object f22742c = new Object();

    /* renamed from: d */
    public static int[] f22743d = new int[10];

    /* renamed from: a */
    public static void m9533a(boolean[] zArr) {
        zArr[0] = false;
        zArr[1] = false;
        zArr[2] = false;
    }

    /* renamed from: b */
    public static int m9534b(byte[] bArr, int i8, int i9, boolean[] zArr) {
        int i10 = i9 - i8;
        AbstractC3489c.m6426F(i10 >= 0);
        if (i10 == 0) {
            return i9;
        }
        if (zArr[0]) {
            m9533a(zArr);
            return i8 - 3;
        }
        if (i10 > 1 && zArr[1] && bArr[i8] == 1) {
            m9533a(zArr);
            return i8 - 2;
        }
        if (i10 > 2 && zArr[2] && bArr[i8] == 0 && bArr[i8 + 1] == 1) {
            m9533a(zArr);
            return i8 - 1;
        }
        int i11 = i9 - 1;
        int i12 = i8 + 2;
        while (i12 < i11) {
            byte b8 = bArr[i12];
            if ((b8 & 254) == 0) {
                int i13 = i12 - 2;
                if (bArr[i13] == 0 && bArr[i12 - 1] == 0 && b8 == 1) {
                    m9533a(zArr);
                    return i13;
                }
                i12 -= 2;
            }
            i12 += 3;
        }
        zArr[0] = i10 <= 2 ? !(i10 != 2 ? !(zArr[1] && bArr[i11] == 1) : !(zArr[2] && bArr[i9 + (-2)] == 0 && bArr[i11] == 1)) : bArr[i9 + (-3)] == 0 && bArr[i9 + (-2)] == 0 && bArr[i11] == 1;
        zArr[1] = i10 <= 1 ? zArr[2] && bArr[i11] == 0 : bArr[i9 + (-2)] == 0 && bArr[i11] == 0;
        zArr[2] = bArr[i11] == 0;
        return i9;
    }

    /* renamed from: c */
    public static boolean m9535c(byte[] bArr, int i8, C4711s c4711s) {
        int i9;
        if (Objects.equals(c4711s.f18564n, "video/avc")) {
            byte b8 = bArr[4];
            if (((b8 & 96) >> 5) == 0 && ((i9 = b8 & 31) == 1 || i9 == 9 || i9 == 14)) {
                return false;
            }
        } else if (Objects.equals(c4711s.f18564n, "video/hevc")) {
            C1228m m9537e = m9537e(new C1726K(bArr, 4, i8 + 4));
            int i10 = m9537e.f4216a;
            if (i10 == 35) {
                return false;
            }
            if (i10 <= 14 && i10 % 2 == 0) {
                if (m9537e.f4218c == c4711s.f18539E - 1) {
                    return false;
                }
            }
        }
        return true;
    }

    /* renamed from: d */
    public static int m9536d(C4711s c4711s) {
        if (Objects.equals(c4711s.f18564n, "video/avc")) {
            return 1;
        }
        return (Objects.equals(c4711s.f18564n, "video/hevc") || AbstractC4668T.m7728c(c4711s.f18561k, "video/hevc") != null) ? 2 : 0;
    }

    /* renamed from: e */
    public static C1228m m9537e(C1726K c1726k) {
        c1726k.m3786s();
        return new C1228m(c1726k.m3776i(6), c1726k.m3776i(6), c1726k.m3776i(3) - 1);
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x005e  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0076  */
    /* renamed from: f */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static C5728i m9538f(C1726K c1726k, boolean z8, int i8, C5728i c5728i) {
        int[] iArr;
        int i9;
        int i10;
        int i11;
        boolean z9;
        boolean z10;
        int i12;
        int i13;
        int[] iArr2 = new int[6];
        if (z8) {
            int m3776i = c1726k.m3776i(2);
            z10 = c1726k.m3775h();
            i12 = c1726k.m3776i(5);
            i13 = 0;
            for (int i14 = 0; i14 < 32; i14++) {
                if (c1726k.m3775h()) {
                    i13 |= 1 << i14;
                }
            }
            for (int i15 = 0; i15 < 6; i15++) {
                iArr2[i15] = c1726k.m3776i(8);
            }
            i9 = m3776i;
        } else {
            if (c5728i == null) {
                iArr = iArr2;
                i9 = 0;
                i10 = 0;
                i11 = 0;
                z9 = false;
                int m3776i2 = c1726k.m3776i(8);
                int i16 = 0;
                for (int i17 = 0; i17 < i8; i17++) {
                    if (c1726k.m3775h()) {
                        i16 += 88;
                    }
                    if (c1726k.m3775h()) {
                        i16 += 8;
                    }
                }
                c1726k.m3787t(i16);
                if (i8 > 0) {
                    c1726k.m3787t((8 - i8) * 2);
                }
                return new C5728i(i9, i10, i11, m3776i2, z9, iArr);
            }
            int i18 = c5728i.f22690a;
            z10 = c5728i.f22691b;
            i12 = c5728i.f22692c;
            i13 = c5728i.f22693d;
            iArr2 = c5728i.f22694e;
            i9 = i18;
        }
        iArr = iArr2;
        z9 = z10;
        i10 = i12;
        i11 = i13;
        int m3776i22 = c1726k.m3776i(8);
        int i162 = 0;
        while (i17 < i8) {
        }
        c1726k.m3787t(i162);
        if (i8 > 0) {
        }
        return new C5728i(i9, i10, i11, m3776i22, z9, iArr);
    }

    /* renamed from: g */
    public static C4679c m9539g(byte[] bArr, int i8, int i9) {
        byte b8;
        int i10 = i8 + 2;
        do {
            i9--;
            b8 = bArr[i9];
            if (b8 != 0) {
                break;
            }
        } while (i9 > i10);
        if (b8 == 0 || i9 <= i10) {
            return null;
        }
        C1726K c1726k = new C1726K(bArr, i10, i9 + 1);
        while (c1726k.m3771d(16)) {
            int m3776i = c1726k.m3776i(8);
            int i11 = 0;
            while (m3776i == 255) {
                i11 += 255;
                m3776i = c1726k.m3776i(8);
            }
            int i12 = i11 + m3776i;
            int m3776i2 = c1726k.m3776i(8);
            int i13 = 0;
            while (m3776i2 == 255) {
                i13 += 255;
                m3776i2 = c1726k.m3776i(8);
            }
            int i14 = i13 + m3776i2;
            if (i14 == 0 || !c1726k.m3771d(i14)) {
                return null;
            }
            if (i12 == 176) {
                int m3780m = c1726k.m3780m();
                boolean m3775h = c1726k.m3775h();
                int m3780m2 = m3775h ? c1726k.m3780m() : 0;
                int m3780m3 = c1726k.m3780m();
                int i15 = -1;
                for (int i16 = 0; i16 <= m3780m3; i16++) {
                    i15 = c1726k.m3780m();
                    c1726k.m3780m();
                    int m3776i3 = c1726k.m3776i(6);
                    if (m3776i3 == 63) {
                        return null;
                    }
                    c1726k.m3776i(m3776i3 == 0 ? Math.max(0, m3780m - 30) : Math.max(0, (m3776i3 + m3780m) - 31));
                    if (m3775h) {
                        int m3776i4 = c1726k.m3776i(6);
                        if (m3776i4 == 63) {
                            return null;
                        }
                        c1726k.m3776i(m3776i4 == 0 ? Math.max(0, m3780m2 - 30) : Math.max(0, (m3776i4 + m3780m2) - 31));
                    }
                    if (c1726k.m3775h()) {
                        c1726k.m3787t(10);
                    }
                }
                return new C4679c(i15);
            }
            c1726k.m3787t(i14 * 8);
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x004e  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:170:0x02fc  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x0317  */
    /* JADX WARN: Removed duplicated region for block: B:218:0x03d1  */
    /* JADX WARN: Removed duplicated region for block: B:220:0x0142  */
    /* JADX WARN: Removed duplicated region for block: B:223:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:240:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0120  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x015b  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x01b2  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x01d0  */
    /* renamed from: h */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static C5731l m9540h(byte[] bArr, int i8, int i9, C0064d0 c0064d0) {
        int i10;
        int i11;
        int i12;
        int i13;
        int m3780m;
        int i14;
        int m3780m2;
        int i15;
        int i16;
        int i17;
        int m3780m3;
        int i18;
        C5728i c5728i;
        int i19;
        int i20;
        int i21;
        float f8;
        int i22;
        int i23;
        int i24;
        int i25;
        int i26;
        int i27;
        C5729j c5729j;
        int i28;
        int i29;
        int i30;
        C11272S c11272s;
        C1228m m9537e = m9537e(new C1726K(bArr, i8, i9));
        C1726K c1726k = new C1726K(bArr, i8 + 2, i9);
        int i31 = 4;
        c1726k.m3787t(4);
        int m3776i = c1726k.m3776i(3);
        int i32 = m9537e.f4217b;
        boolean z8 = i32 != 0 && m3776i == 7;
        if (c0064d0 != null) {
            AbstractC8318Q abstractC8318Q = (AbstractC8318Q) c0064d0.f163n;
            if (!abstractC8318Q.isEmpty()) {
                i10 = ((C5727h) abstractC8318Q.get(Math.min(i32, abstractC8318Q.size() - 1))).f22688a;
                C5728i c5728i2 = null;
                if (z8) {
                    c1726k.m3786s();
                    c5728i2 = m9538f(c1726k, true, m3776i, null);
                } else if (c0064d0 != null) {
                    C5729j c5729j2 = (C5729j) c0064d0.f164o;
                    int i33 = c5729j2.f22697b[i10];
                    AbstractC8318Q abstractC8318Q2 = c5729j2.f22696a;
                    if (abstractC8318Q2.size() > i33) {
                        c5728i2 = (C5728i) abstractC8318Q2.get(i33);
                    }
                }
                c1726k.m3780m();
                if (z8) {
                    int m3780m4 = c1726k.m3780m();
                    if (m3780m4 == 3) {
                        c1726k.m3786s();
                    }
                    int m3780m5 = c1726k.m3780m();
                    int m3780m6 = c1726k.m3780m();
                    if (c1726k.m3775h()) {
                        int m3780m7 = c1726k.m3780m();
                        int m3780m8 = c1726k.m3780m();
                        int m3780m9 = c1726k.m3780m();
                        int m3780m10 = c1726k.m3780m();
                        i11 = m3780m5 - ((m3780m7 + m3780m8) * ((m3780m4 == 1 || m3780m4 == 2) ? 2 : 1));
                        i12 = m3780m6 - ((m3780m9 + m3780m10) * (m3780m4 == 1 ? 2 : 1));
                    } else {
                        i11 = m3780m5;
                        i12 = m3780m6;
                    }
                    i13 = i12;
                    m3780m = c1726k.m3780m();
                    i14 = i11;
                    m3780m2 = c1726k.m3780m();
                    i15 = m3780m6;
                    i16 = m3780m5;
                } else {
                    int m3776i2 = c1726k.m3775h() ? c1726k.m3776i(8) : -1;
                    if (c0064d0 != null && (c11272s = (C11272S) c0064d0.f165p) != null) {
                        if (m3776i2 == -1) {
                            m3776i2 = ((int[]) c11272s.f47927o)[i10];
                        }
                        if (m3776i2 != -1) {
                            AbstractC8318Q abstractC8318Q3 = (AbstractC8318Q) c11272s.f47926n;
                            if (abstractC8318Q3.size() > m3776i2) {
                                C5730k c5730k = (C5730k) abstractC8318Q3.get(m3776i2);
                                int i34 = c5730k.f22698a;
                                i14 = c5730k.f22701d;
                                int i35 = c5730k.f22702e;
                                m3780m = c5730k.f22699b;
                                m3780m2 = c5730k.f22700c;
                                i13 = i35;
                                i15 = i13;
                                i16 = i14;
                            }
                        }
                    }
                    m3780m = 0;
                    m3780m2 = 0;
                    i14 = 0;
                    i16 = 0;
                    i13 = 0;
                    i15 = 0;
                }
                int m3780m11 = c1726k.m3780m();
                if (z8) {
                    i17 = -1;
                    for (int i36 = c1726k.m3775h() ? 0 : m3776i; i36 <= m3776i; i36++) {
                        c1726k.m3780m();
                        i17 = Math.max(c1726k.m3780m(), i17);
                        c1726k.m3780m();
                    }
                } else {
                    i17 = -1;
                }
                c1726k.m3780m();
                c1726k.m3780m();
                c1726k.m3780m();
                c1726k.m3780m();
                c1726k.m3780m();
                c1726k.m3780m();
                if (c1726k.m3775h()) {
                    int i37 = 6;
                    if (z8 ? c1726k.m3775h() : false) {
                        c1726k.m3787t(6);
                    } else if (c1726k.m3775h()) {
                        int i38 = 0;
                        while (i38 < i31) {
                            int i39 = 0;
                            while (i39 < i37) {
                                if (c1726k.m3775h()) {
                                    int min = Math.min(64, 1 << ((i38 << 1) + 4));
                                    if (i38 > 1) {
                                        c1726k.m3781n();
                                    }
                                    for (int i40 = 0; i40 < min; i40++) {
                                        c1726k.m3781n();
                                    }
                                } else {
                                    c1726k.m3780m();
                                }
                                i39 += i38 == 3 ? 3 : 1;
                                i37 = 6;
                            }
                            i38++;
                            i31 = 4;
                            i37 = 6;
                        }
                    }
                }
                c1726k.m3787t(2);
                if (c1726k.m3775h()) {
                    c1726k.m3787t(8);
                    c1726k.m3780m();
                    c1726k.m3780m();
                    c1726k.m3786s();
                }
                m3780m3 = c1726k.m3780m();
                int[] iArr = new int[0];
                int[] iArr2 = new int[0];
                int i41 = -1;
                i18 = 0;
                int i42 = -1;
                while (i18 < m3780m3) {
                    if (i18 == 0 || !c1726k.m3775h()) {
                        i28 = m3780m3;
                        i29 = i18;
                        i30 = i10;
                        int m3780m12 = c1726k.m3780m();
                        i41 = c1726k.m3780m();
                        int[] iArr3 = new int[m3780m12];
                        int i43 = 0;
                        while (i43 < m3780m12) {
                            iArr3[i43] = (i43 > 0 ? iArr3[i43 - 1] : 0) - (c1726k.m3780m() + 1);
                            c1726k.m3786s();
                            i43++;
                        }
                        int[] iArr4 = new int[i41];
                        int i44 = 0;
                        while (i44 < i41) {
                            iArr4[i44] = c1726k.m3780m() + 1 + (i44 > 0 ? iArr4[i44 - 1] : 0);
                            c1726k.m3786s();
                            i44++;
                        }
                        i42 = m3780m12;
                        iArr = iArr3;
                        iArr2 = iArr4;
                    } else {
                        i28 = m3780m3;
                        int i45 = i42 + i41;
                        int m3780m13 = (1 - ((c1726k.m3775h() ? 1 : 0) * 2)) * (c1726k.m3780m() + 1);
                        i29 = i18;
                        int i46 = i45 + 1;
                        i30 = i10;
                        boolean[] zArr = new boolean[i46];
                        for (int i47 = 0; i47 <= i45; i47++) {
                            if (c1726k.m3775h()) {
                                zArr[i47] = true;
                            } else {
                                zArr[i47] = c1726k.m3775h();
                            }
                        }
                        int[] iArr5 = new int[i46];
                        int[] iArr6 = new int[i46];
                        int i48 = 0;
                        for (int i49 = i41 - 1; i49 >= 0; i49--) {
                            int i50 = iArr2[i49] + m3780m13;
                            if (i50 < 0 && zArr[i42 + i49]) {
                                iArr5[i48] = i50;
                                i48++;
                            }
                        }
                        if (m3780m13 < 0 && zArr[i45]) {
                            iArr5[i48] = m3780m13;
                            i48++;
                        }
                        int i51 = i48;
                        int[] iArr7 = iArr;
                        for (int i52 = 0; i52 < i42; i52++) {
                            int i53 = iArr7[i52] + m3780m13;
                            if (i53 < 0 && zArr[i52]) {
                                iArr5[i51] = i53;
                                i51++;
                            }
                        }
                        int[] copyOf = Arrays.copyOf(iArr5, i51);
                        int i54 = 0;
                        for (int i55 = i42 - 1; i55 >= 0; i55--) {
                            int i56 = iArr7[i55] + m3780m13;
                            if (i56 > 0 && zArr[i55]) {
                                iArr6[i54] = i56;
                                i54++;
                            }
                        }
                        if (m3780m13 > 0 && zArr[i45]) {
                            iArr6[i54] = m3780m13;
                            i54++;
                        }
                        int i57 = i51;
                        int i58 = i54;
                        for (int i59 = 0; i59 < i41; i59++) {
                            int i60 = iArr2[i59] + m3780m13;
                            if (i60 > 0 && zArr[i42 + i59]) {
                                iArr6[i58] = i60;
                                i58++;
                            }
                        }
                        iArr2 = Arrays.copyOf(iArr6, i58);
                        i41 = i58;
                        i42 = i57;
                        iArr = copyOf;
                    }
                    i18 = i29 + 1;
                    m3780m3 = i28;
                    i10 = i30;
                }
                int i61 = i10;
                if (c1726k.m3775h()) {
                    int m3780m14 = c1726k.m3780m();
                    for (int i62 = 0; i62 < m3780m14; i62++) {
                        c1726k.m3787t(m3780m11 + 5);
                    }
                }
                c1726k.m3787t(2);
                float f9 = 1.0f;
                if (c1726k.m3775h()) {
                    c5728i = c5728i2;
                    i19 = m3780m;
                    i20 = m3780m2;
                    i21 = i13;
                    f8 = 1.0f;
                    i22 = -1;
                    i23 = -1;
                    i24 = -1;
                } else {
                    if (c1726k.m3775h()) {
                        int m3776i3 = c1726k.m3776i(8);
                        if (m3776i3 == 255) {
                            int m3776i4 = c1726k.m3776i(16);
                            int m3776i5 = c1726k.m3776i(16);
                            if (m3776i4 != 0 && m3776i5 != 0) {
                                f9 = m3776i4 / m3776i5;
                            }
                        } else if (m3776i3 < 17) {
                            f9 = f22741b[m3776i3];
                        } else {
                            AbstractC4069E1.m7235u("Unexpected aspect_ratio_idc value: ", m3776i3, "NalUnitUtil");
                        }
                    }
                    if (c1726k.m3775h()) {
                        c1726k.m3786s();
                    }
                    if (c1726k.m3775h()) {
                        c1726k.m3787t(3);
                        i27 = c1726k.m3775h() ? 1 : 2;
                        if (c1726k.m3775h()) {
                            int m3776i6 = c1726k.m3776i(8);
                            int m3776i7 = c1726k.m3776i(8);
                            c1726k.m3787t(8);
                            i25 = C4689h.m7774h(m3776i6);
                            i26 = C4689h.m7775i(m3776i7);
                        } else {
                            i25 = -1;
                            i26 = -1;
                        }
                    } else {
                        if (c0064d0 != null && (c5729j = (C5729j) c0064d0.f166q) != null) {
                            int i63 = c5729j.f22697b[i61];
                            AbstractC8318Q abstractC8318Q4 = c5729j.f22696a;
                            if (abstractC8318Q4.size() > i63) {
                                C5732m c5732m = (C5732m) abstractC8318Q4.get(i63);
                                int i64 = c5732m.f22716a;
                                int i65 = c5732m.f22717b;
                                i26 = c5732m.f22718c;
                                i25 = i64;
                                i27 = i65;
                            }
                        }
                        i25 = -1;
                        i26 = -1;
                        i27 = -1;
                    }
                    if (c1726k.m3775h()) {
                        c1726k.m3780m();
                        c1726k.m3780m();
                    }
                    c1726k.m3786s();
                    if (c1726k.m3775h()) {
                        i13 *= 2;
                    }
                    i22 = i25;
                    i24 = i26;
                    i23 = i27;
                    c5728i = c5728i2;
                    i19 = m3780m;
                    i20 = m3780m2;
                    i21 = i13;
                    f8 = f9;
                }
                return new C5731l(m3776i, c5728i, i19, i20, i14, i21, i16, i15, f8, i17, i22, i23, i24);
            }
        }
        i10 = 0;
        C5728i c5728i22 = null;
        if (z8) {
        }
        c1726k.m3780m();
        if (z8) {
        }
        int m3780m112 = c1726k.m3780m();
        if (z8) {
        }
        c1726k.m3780m();
        c1726k.m3780m();
        c1726k.m3780m();
        c1726k.m3780m();
        c1726k.m3780m();
        c1726k.m3780m();
        if (c1726k.m3775h()) {
        }
        c1726k.m3787t(2);
        if (c1726k.m3775h()) {
        }
        m3780m3 = c1726k.m3780m();
        int[] iArr8 = new int[0];
        int[] iArr22 = new int[0];
        int i412 = -1;
        i18 = 0;
        int i422 = -1;
        while (i18 < m3780m3) {
        }
        int i612 = i10;
        if (c1726k.m3775h()) {
        }
        c1726k.m3787t(2);
        float f92 = 1.0f;
        if (c1726k.m3775h()) {
        }
        return new C5731l(m3776i, c5728i, i19, i20, i14, i21, i16, i15, f8, i17, i22, i23, i24);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0114  */
    /* renamed from: i */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static C0064d0 m9541i(byte[] bArr, int i8, int i9) {
        int[] iArr;
        int[] iArr2;
        C5729j c5729j;
        int i10;
        int i11;
        int i12;
        boolean z8;
        int[] iArr3;
        boolean[][] zArr;
        int i13;
        int i14;
        C8354n0 c8354n0;
        int i15;
        boolean[][] zArr2;
        int[] iArr4;
        int i16;
        boolean z9;
        int i17;
        boolean m3775h;
        int i18;
        int i19;
        int i20;
        boolean m3775h2;
        int i21;
        int i22;
        boolean z10;
        boolean z11;
        C1726K c1726k = new C1726K(bArr, i8, i9);
        m9537e(c1726k);
        c1726k.m3787t(4);
        boolean m3775h3 = c1726k.m3775h();
        boolean m3775h4 = c1726k.m3775h();
        int m3776i = c1726k.m3776i(6);
        int i23 = m3776i + 1;
        int m3776i2 = c1726k.m3776i(3);
        c1726k.m3787t(17);
        C5728i m9538f = m9538f(c1726k, true, m3776i2, null);
        for (int i24 = c1726k.m3775h() ? 0 : m3776i2; i24 <= m3776i2; i24++) {
            c1726k.m3780m();
            c1726k.m3780m();
            c1726k.m3780m();
        }
        int m3776i3 = c1726k.m3776i(6);
        int m3780m = c1726k.m3780m() + 1;
        C5729j c5729j2 = new C5729j(AbstractC8318Q.m13924t(m9538f), new int[1], 0);
        boolean z12 = i23 >= 2 && m3780m >= 2;
        boolean z13 = m3775h3 && m3775h4;
        int i25 = m3776i3 + 1;
        boolean z14 = i25 >= i23;
        if (!z12 || !z13 || !z14) {
            return new C0064d0((C8354n0) null, c5729j2, (C11272S) null, (C5729j) null);
        }
        Class cls = Integer.TYPE;
        int[][] iArr5 = (int[][]) Array.newInstance((Class<?>) cls, m3780m, i25);
        int[] iArr6 = new int[m3780m];
        int[] iArr7 = new int[m3780m];
        iArr5[0][0] = 0;
        iArr6[0] = 1;
        iArr7[0] = 0;
        for (int i26 = 1; i26 < m3780m; i26++) {
            int i27 = 0;
            for (int i28 = 0; i28 <= m3776i3; i28++) {
                if (c1726k.m3775h()) {
                    iArr5[i26][i27] = i28;
                    iArr7[i26] = i28;
                    i27++;
                }
                iArr6[i26] = i27;
            }
        }
        if (c1726k.m3775h()) {
            c1726k.m3787t(64);
            if (c1726k.m3775h()) {
                c1726k.m3780m();
            }
            int m3780m2 = c1726k.m3780m();
            int i29 = 0;
            while (i29 < m3780m2) {
                c1726k.m3780m();
                if (i29 == 0 || c1726k.m3775h()) {
                    boolean m3775h5 = c1726k.m3775h();
                    boolean m3775h6 = c1726k.m3775h();
                    z11 = m3775h5;
                    z10 = m3775h6;
                    if (m3775h5 || m3775h6) {
                        m3775h = c1726k.m3775h();
                        if (m3775h) {
                            c1726k.m3787t(19);
                        }
                        c1726k.m3787t(8);
                        if (m3775h) {
                            c1726k.m3787t(4);
                        }
                        c1726k.m3787t(15);
                        i19 = m3775h5;
                        i18 = m3775h6;
                        i20 = 0;
                        while (i20 <= m3776i2) {
                            boolean m3775h7 = c1726k.m3775h();
                            if (!m3775h7) {
                                m3775h7 = c1726k.m3775h();
                            }
                            if (m3775h7) {
                                c1726k.m3780m();
                                m3775h2 = false;
                            } else {
                                m3775h2 = c1726k.m3775h();
                            }
                            if (m3775h2) {
                                i21 = i29;
                                i22 = 0;
                            } else {
                                i21 = i29;
                                i22 = c1726k.m3780m();
                            }
                            int[][] iArr8 = iArr5;
                            int i30 = i19 + i18;
                            int[] iArr9 = iArr7;
                            int i31 = 0;
                            while (i31 < i30) {
                                int i32 = i30;
                                for (int i33 = 0; i33 <= i22; i33++) {
                                    c1726k.m3780m();
                                    c1726k.m3780m();
                                    if (m3775h) {
                                        c1726k.m3780m();
                                        c1726k.m3780m();
                                    }
                                    c1726k.m3786s();
                                }
                                i31++;
                                i30 = i32;
                            }
                            i20++;
                            i29 = i21;
                            iArr5 = iArr8;
                            iArr7 = iArr9;
                        }
                        i29++;
                    }
                } else {
                    z11 = false;
                    z10 = false;
                }
                m3775h = false;
                i19 = z11;
                i18 = z10;
                i20 = 0;
                while (i20 <= m3776i2) {
                }
                i29++;
            }
        }
        int[][] iArr10 = iArr5;
        int[] iArr11 = iArr7;
        if (!c1726k.m3775h()) {
            return new C0064d0((C8354n0) null, c5729j2, (C11272S) null, (C5729j) null);
        }
        int i34 = c1726k.f6139e;
        if (i34 > 0) {
            c1726k.m3787t(8 - i34);
        }
        C5728i m9538f2 = m9538f(c1726k, false, m3776i2, m9538f);
        boolean m3775h8 = c1726k.m3775h();
        boolean[] zArr3 = new boolean[16];
        int i35 = 0;
        for (int i36 = 0; i36 < 16; i36++) {
            boolean m3775h9 = c1726k.m3775h();
            zArr3[i36] = m3775h9;
            if (m3775h9) {
                i35++;
            }
        }
        if (i35 == 0 || !zArr3[1]) {
            return new C0064d0((C8354n0) null, c5729j2, (C11272S) null, (C5729j) null);
        }
        int[] iArr12 = new int[i35];
        for (int i37 = 0; i37 < i35 - (m3775h8 ? 1 : 0); i37++) {
            iArr12[i37] = c1726k.m3776i(3);
        }
        int[] iArr13 = new int[i35 + 1];
        if (m3775h8) {
            int i38 = 1;
            while (i38 < i35) {
                int[] iArr14 = iArr13;
                for (int i39 = 0; i39 < i38; i39++) {
                    iArr14[i38] = iArr12[i39] + 1 + iArr14[i38];
                }
                i38++;
                iArr13 = iArr14;
            }
            iArr = iArr13;
            iArr[i35] = 6;
        } else {
            iArr = iArr13;
        }
        int[][] iArr15 = (int[][]) Array.newInstance((Class<?>) cls, i23, i35);
        int[] iArr16 = new int[i23];
        iArr16[0] = 0;
        boolean m3775h10 = c1726k.m3775h();
        int i40 = 1;
        while (i40 < i23) {
            if (m3775h10) {
                i17 = i40;
                iArr16[i17] = c1726k.m3776i(6);
            } else {
                i17 = i40;
                iArr16[i17] = i17;
            }
            if (m3775h8) {
                for (int i41 = 0; i41 < i35; i41++) {
                    iArr15[i17][i41] = (iArr16[i17] & ((1 << iArr[r31]) - 1)) >> iArr[i41];
                }
            } else {
                int i42 = 0;
                while (i42 < i35) {
                    int i43 = i42;
                    iArr15[i17][i43] = c1726k.m3776i(iArr12[i42] + 1);
                    i42 = i43 + 1;
                }
            }
            i40 = i17 + 1;
        }
        int[] iArr17 = new int[i25];
        int i44 = 1;
        int i45 = 0;
        while (i45 < i23) {
            iArr17[iArr16[i45]] = -1;
            int[] iArr18 = iArr17;
            int i46 = 0;
            for (int i47 = 0; i47 < 16; i47++) {
                if (zArr3[i47]) {
                    if (i47 == 1) {
                        iArr18[iArr16[i45]] = iArr15[i45][i46];
                    }
                    i46++;
                }
            }
            if (i45 > 0) {
                int i48 = 0;
                while (true) {
                    if (i48 >= i45) {
                        z9 = true;
                        break;
                    }
                    int i49 = i48;
                    if (iArr18[iArr16[i45]] == iArr18[iArr16[i48]]) {
                        z9 = false;
                        break;
                    }
                    i48 = i49 + 1;
                }
                if (z9) {
                    i44++;
                }
            }
            i45++;
            iArr17 = iArr18;
        }
        int[] iArr19 = iArr17;
        int m3776i4 = c1726k.m3776i(4);
        if (i44 < 2 || m3776i4 == 0) {
            return new C0064d0((C8354n0) null, c5729j2, (C11272S) null, (C5729j) null);
        }
        int[] iArr20 = new int[i44];
        for (int i50 = 0; i50 < i44; i50++) {
            iArr20[i50] = c1726k.m3776i(m3776i4);
        }
        int[] iArr21 = new int[i25];
        int i51 = 0;
        while (i51 < i23) {
            iArr21[Math.min(iArr16[i51], m3776i3)] = i51;
            i51++;
            iArr20 = iArr20;
        }
        int[] iArr22 = iArr20;
        AbstractC8367u.m13979g(4, "initialCapacity");
        int i52 = i44;
        Object[] objArr = new Object[4];
        int i53 = 0;
        int i54 = 0;
        while (i54 <= m3776i3) {
            int[] iArr23 = iArr21;
            int i55 = i54;
            int min = Math.min(iArr19[i54], i52 - 1);
            int[] iArr24 = iArr6;
            C5727h c5727h = new C5727h(iArr23[i55], min >= 0 ? iArr22[min] : -1);
            int i56 = i53 + 1;
            int m13903g = AbstractC8312K.m13903g(objArr.length, i56);
            if (m13903g > objArr.length) {
                objArr = Arrays.copyOf(objArr, m13903g);
            }
            objArr[i53] = c5727h;
            i54 = i55 + 1;
            i53 = i56;
            iArr21 = iArr23;
            iArr6 = iArr24;
        }
        int[] iArr25 = iArr6;
        C8354n0 m13920n = AbstractC8318Q.m13920n(i53, objArr);
        if (((C5727h) m13920n.get(0)).f22689b == -1) {
            return new C0064d0((C8354n0) null, c5729j2, (C11272S) null, (C5729j) null);
        }
        int i57 = 1;
        while (true) {
            if (i57 > m3776i3) {
                i57 = -1;
                break;
            }
            if (((C5727h) m13920n.get(i57)).f22689b != -1) {
                break;
            }
            i57++;
        }
        if (i57 == -1) {
            return new C0064d0((C8354n0) null, c5729j2, (C11272S) null, (C5729j) null);
        }
        Class cls2 = Boolean.TYPE;
        boolean[][] zArr4 = (boolean[][]) Array.newInstance((Class<?>) cls2, i23, i23);
        boolean[][] zArr5 = (boolean[][]) Array.newInstance((Class<?>) cls2, i23, i23);
        int i58 = 1;
        while (i58 < i23) {
            boolean[][] zArr6 = zArr5;
            for (int i59 = 0; i59 < i58; i59++) {
                boolean[] zArr7 = zArr4[i58];
                boolean[] zArr8 = zArr6[i58];
                boolean m3775h11 = c1726k.m3775h();
                zArr8[i59] = m3775h11;
                zArr7[i59] = m3775h11;
            }
            i58++;
            zArr5 = zArr6;
        }
        boolean[][] zArr9 = zArr5;
        for (int i60 = 1; i60 < i23; i60++) {
            int i61 = 0;
            while (i61 < m3776i) {
                boolean[][] zArr10 = zArr4;
                int i62 = 0;
                while (true) {
                    if (i62 < i60) {
                        boolean[] zArr11 = zArr9[i60];
                        if (zArr11[i62] && zArr9[i62][i61]) {
                            zArr11[i61] = true;
                            break;
                        }
                        i62++;
                    }
                }
                i61++;
                zArr4 = zArr10;
            }
        }
        boolean[][] zArr12 = zArr4;
        int[] iArr26 = new int[i25];
        for (int i63 = 0; i63 < i23; i63++) {
            int i64 = 0;
            for (int i65 = 0; i65 < i63; i65++) {
                i64 += zArr12[i63][i65] ? 1 : 0;
            }
            iArr26[iArr16[i63]] = i64;
        }
        int i66 = 0;
        for (int i67 = 0; i67 < i23; i67++) {
            if (iArr26[iArr16[i67]] == 0) {
                i66++;
            }
        }
        if (i66 > 1) {
            return new C0064d0((C8354n0) null, c5729j2, (C11272S) null, (C5729j) null);
        }
        int[] iArr27 = new int[i23];
        int[] iArr28 = new int[m3780m];
        if (c1726k.m3775h()) {
            iArr2 = iArr26;
            int i68 = 0;
            while (i68 < i23) {
                int i69 = i68;
                iArr27[i69] = c1726k.m3776i(3);
                i68 = i69 + 1;
            }
        } else {
            iArr2 = iArr26;
            Arrays.fill(iArr27, 0, i23, m3776i2);
        }
        int i70 = 0;
        while (i70 < m3780m) {
            int i71 = i70;
            int[] iArr29 = iArr27;
            int[] iArr30 = iArr28;
            int i72 = 0;
            for (int i73 = 0; i73 < iArr25[i71]; i73++) {
                i72 = Math.max(i72, iArr29[((C5727h) m13920n.get(iArr10[i71][i73])).f22688a]);
            }
            iArr30[i71] = i72 + 1;
            i70 = i71 + 1;
            iArr27 = iArr29;
            iArr28 = iArr30;
        }
        int[] iArr31 = iArr28;
        if (c1726k.m3775h()) {
            int i74 = 0;
            while (i74 < m3776i) {
                int i75 = i74 + 1;
                int i76 = i75;
                while (i76 < i23) {
                    if (zArr12[i76][i74]) {
                        i16 = m3776i;
                        c1726k.m3787t(3);
                    } else {
                        i16 = m3776i;
                    }
                    i76++;
                    m3776i = i16;
                }
                i74 = i75;
            }
        }
        c1726k.m3786s();
        int m3780m3 = c1726k.m3780m() + 1;
        C8315N c8315n = new C8315N(4);
        c8315n.m13904a(m9538f);
        if (m3780m3 > 1) {
            c8315n.m13904a(m9538f2);
            for (int i77 = 2; i77 < m3780m3; i77++) {
                m9538f2 = m9538f(c1726k, c1726k.m3775h(), m3776i2, m9538f2);
                c8315n.m13904a(m9538f2);
            }
        }
        C8354n0 m13918i = c8315n.m13918i();
        int m3780m4 = c1726k.m3780m() + m3780m;
        if (m3780m4 > m3780m) {
            return new C0064d0((C8354n0) null, c5729j2, (C11272S) null, (C5729j) null);
        }
        int m3776i5 = c1726k.m3776i(2);
        boolean[][] zArr13 = (boolean[][]) Array.newInstance((Class<?>) cls2, m3780m4, i25);
        int[] iArr32 = new int[m3780m4];
        int i78 = 0;
        int[] iArr33 = new int[m3780m4];
        int i79 = 0;
        while (i79 < m3780m) {
            iArr32[i79] = i78;
            iArr33[i79] = iArr11[i79];
            if (m3776i5 == 0) {
                i15 = i79;
                zArr2 = zArr13;
                c8354n0 = m13918i;
                iArr4 = iArr32;
                Arrays.fill(zArr13[i15], 0, iArr25[i15], true);
                iArr4[i15] = iArr25[i15];
            } else {
                c8354n0 = m13918i;
                i15 = i79;
                zArr2 = zArr13;
                iArr4 = iArr32;
                if (m3776i5 == 1) {
                    int i80 = iArr11[i15];
                    for (int i81 = 0; i81 < iArr25[i15]; i81++) {
                        zArr2[i15][i81] = iArr10[i15][i81] == i80;
                    }
                    iArr4[i15] = 1;
                } else {
                    i78 = 0;
                    zArr2[0][0] = true;
                    iArr4[0] = 1;
                    i79 = i15 + 1;
                    zArr13 = zArr2;
                    iArr32 = iArr4;
                    m13918i = c8354n0;
                }
            }
            i78 = 0;
            i79 = i15 + 1;
            zArr13 = zArr2;
            iArr32 = iArr4;
            m13918i = c8354n0;
        }
        C8354n0 c8354n02 = m13918i;
        boolean[][] zArr14 = zArr13;
        int[] iArr34 = iArr32;
        int[] iArr35 = new int[i25];
        int i82 = 2;
        int[] iArr36 = new int[2];
        iArr36[1] = i25;
        iArr36[i78] = m3780m4;
        boolean[][] zArr15 = (boolean[][]) Array.newInstance((Class<?>) cls2, iArr36);
        int i83 = 1;
        int i84 = 0;
        while (i83 < m3780m4) {
            if (m3776i5 == i82) {
                for (int i85 = 0; i85 < iArr25[i83]; i85++) {
                    zArr14[i83][i85] = c1726k.m3775h();
                    int i86 = iArr34[i83];
                    boolean z15 = zArr14[i83][i85];
                    iArr34[i83] = i86 + (z15 ? 1 : 0);
                    if (z15) {
                        iArr33[i83] = iArr10[i83][i85];
                    }
                }
            }
            if (i84 == 0 && iArr10[i83][0] == 0 && zArr14[i83][0]) {
                for (int i87 = 1; i87 < iArr25[i83]; i87++) {
                    if (iArr10[i83][i87] == i57 && zArr14[i83][i57]) {
                        i84 = i83;
                    }
                }
            }
            int i88 = 0;
            while (i88 < iArr25[i83]) {
                if (m3780m3 > 1) {
                    zArr15[i83][i88] = zArr14[i83][i88];
                    iArr3 = iArr35;
                    zArr = zArr15;
                    RoundingMode roundingMode = RoundingMode.CEILING;
                    int m15727c = AbstractC9475c.m15727c(m3780m3);
                    if (zArr[i83][i88]) {
                        i13 = m3780m3;
                    } else {
                        C5727h c5727h2 = (C5727h) m13920n.get(iArr10[i83][i88]);
                        i13 = m3780m3;
                        int i89 = 0;
                        while (i89 < i88) {
                            int i90 = i89;
                            i14 = i57;
                            if (zArr9[c5727h2.f22688a][((C5727h) m13920n.get(iArr10[i83][i90])).f22688a]) {
                                zArr[i83][i88] = true;
                                break;
                            }
                            i89 = i90 + 1;
                            i57 = i14;
                        }
                    }
                    i14 = i57;
                    if (zArr[i83][i88]) {
                        if (i84 <= 0 || i83 != i84) {
                            c1726k.m3787t(m15727c);
                        } else {
                            iArr3[i88] = c1726k.m3776i(m15727c);
                        }
                    }
                } else {
                    iArr3 = iArr35;
                    zArr = zArr15;
                    i13 = m3780m3;
                    i14 = i57;
                }
                i88++;
                iArr35 = iArr3;
                zArr15 = zArr;
                m3780m3 = i13;
                i57 = i14;
            }
            int[] iArr37 = iArr35;
            boolean[][] zArr16 = zArr15;
            int i91 = m3780m3;
            int i92 = i57;
            if (iArr34[i83] == 1 && iArr2[iArr33[i83]] > 0) {
                c1726k.m3786s();
            }
            i83++;
            iArr35 = iArr37;
            zArr15 = zArr16;
            m3780m3 = i91;
            i57 = i92;
            i82 = 2;
        }
        int[] iArr38 = iArr35;
        boolean[][] zArr17 = zArr15;
        if (i84 == 0) {
            return new C0064d0((C8354n0) null, c5729j2, (C11272S) null, (C5729j) null);
        }
        int m3780m5 = c1726k.m3780m();
        int i93 = m3780m5 + 1;
        AbstractC8367u.m13979g(i93, "expectedSize");
        AbstractC8367u.m13979g(i93, "initialCapacity");
        int[] iArr39 = new int[i23];
        Object[] objArr2 = new Object[i93];
        int i94 = 0;
        int i95 = 0;
        boolean z16 = false;
        while (i94 < i93) {
            int m3776i6 = c1726k.m3776i(16);
            int m3776i7 = c1726k.m3776i(16);
            int i96 = i94;
            if (c1726k.m3775h()) {
                i10 = c1726k.m3776i(2);
                if (i10 == 3) {
                    c1726k.m3786s();
                }
                i11 = c1726k.m3776i(4);
                i12 = c1726k.m3776i(4);
            } else {
                i10 = 0;
                i11 = 0;
                i12 = 0;
            }
            if (c1726k.m3775h()) {
                int m3780m6 = c1726k.m3780m();
                int m3780m7 = c1726k.m3780m();
                int m3780m8 = c1726k.m3780m();
                int m3780m9 = c1726k.m3780m();
                z8 = z16;
                m3776i6 -= (m3780m6 + m3780m7) * ((i10 == 1 || i10 == 2) ? 2 : 1);
                m3776i7 -= (m3780m8 + m3780m9) * (i10 == 1 ? 2 : 1);
            } else {
                z8 = z16;
            }
            C5730k c5730k = new C5730k(i10, i11, i12, m3776i6, m3776i7);
            int m13903g2 = AbstractC8312K.m13903g(objArr2.length, i95 + 1);
            if (m13903g2 > objArr2.length || z8) {
                objArr2 = Arrays.copyOf(objArr2, m13903g2);
                z16 = false;
            } else {
                z16 = z8;
            }
            objArr2[i95] = c5730k;
            i95++;
            i94 = i96 + 1;
        }
        if (i93 <= 1 || !c1726k.m3775h()) {
            for (int i97 = 1; i97 < i23; i97++) {
                iArr39[i97] = Math.min(i97, m3780m5);
            }
        } else {
            RoundingMode roundingMode2 = RoundingMode.CEILING;
            int m15727c2 = AbstractC9475c.m15727c(i93);
            for (int i98 = 1; i98 < i23; i98++) {
                iArr39[i98] = c1726k.m3776i(m15727c2);
            }
        }
        C11272S c11272s = new C11272S(AbstractC8318Q.m13920n(i95, objArr2), iArr39);
        c1726k.m3787t(2);
        for (int i99 = 1; i99 < i23; i99++) {
            if (iArr2[iArr16[i99]] == 0) {
                c1726k.m3786s();
            }
        }
        for (int i100 = 1; i100 < m3780m4; i100++) {
            boolean m3775h12 = c1726k.m3775h();
            int i101 = 0;
            while (i101 < iArr31[i100]) {
                if ((i101 <= 0 || !m3775h12) ? i101 == 0 : c1726k.m3775h()) {
                    for (int i102 = 0; i102 < iArr25[i100]; i102++) {
                        if (zArr17[i100][i102]) {
                            c1726k.m3780m();
                        }
                    }
                    c1726k.m3780m();
                    c1726k.m3780m();
                }
                i101++;
            }
        }
        int m3780m10 = c1726k.m3780m() + 2;
        if (c1726k.m3775h()) {
            c1726k.m3787t(m3780m10);
        } else {
            for (int i103 = 1; i103 < i23; i103++) {
                for (int i104 = 0; i104 < i103; i104++) {
                    if (zArr12[i103][i104]) {
                        c1726k.m3787t(m3780m10);
                    }
                }
            }
        }
        int m3780m11 = c1726k.m3780m();
        for (int i105 = 1; i105 <= m3780m11; i105++) {
            c1726k.m3787t(8);
        }
        if (c1726k.m3775h()) {
            int i106 = c1726k.f6139e;
            if (i106 > 0) {
                c1726k.m3787t(8 - i106);
            }
            if (!c1726k.m3775h() ? c1726k.m3775h() : true) {
                c1726k.m3786s();
            }
            boolean m3775h13 = c1726k.m3775h();
            boolean m3775h14 = c1726k.m3775h();
            if (m3775h13 || m3775h14) {
                for (int i107 = 0; i107 < m3780m; i107++) {
                    for (int i108 = 0; i108 < iArr31[i107]; i108++) {
                        boolean m3775h15 = m3775h13 ? c1726k.m3775h() : false;
                        boolean m3775h16 = m3775h14 ? c1726k.m3775h() : false;
                        if (m3775h15) {
                            c1726k.m3787t(32);
                        }
                        if (m3775h16) {
                            c1726k.m3787t(18);
                        }
                    }
                }
            }
            boolean m3775h17 = c1726k.m3775h();
            int m3776i8 = m3775h17 ? c1726k.m3776i(4) + 1 : i23;
            AbstractC8367u.m13979g(m3776i8, "expectedSize");
            AbstractC8367u.m13979g(m3776i8, "initialCapacity");
            int[] iArr40 = new int[i23];
            Object[] objArr3 = new Object[m3776i8];
            int i109 = 0;
            int i110 = 0;
            boolean z17 = false;
            while (i109 < m3776i8) {
                c1726k.m3787t(3);
                int i111 = c1726k.m3775h() ? 1 : 2;
                int m7774h = C4689h.m7774h(c1726k.m3776i(8));
                int m7775i = C4689h.m7775i(c1726k.m3776i(8));
                c1726k.m3787t(8);
                C5732m c5732m = new C5732m(m7774h, i111, m7775i);
                int m13903g3 = AbstractC8312K.m13903g(objArr3.length, i110 + 1);
                if (m13903g3 > objArr3.length || z17) {
                    objArr3 = Arrays.copyOf(objArr3, m13903g3);
                    z17 = false;
                }
                objArr3[i110] = c5732m;
                i109++;
                i110++;
            }
            if (m3775h17 && m3776i8 > 1) {
                for (int i112 = 0; i112 < i23; i112++) {
                    iArr40[i112] = c1726k.m3776i(4);
                }
            }
            c5729j = new C5729j(AbstractC8318Q.m13920n(i110, objArr3), iArr40, 1);
        } else {
            c5729j = null;
        }
        return new C0064d0(m13920n, new C5729j(c8354n02, iArr38, 0), c11272s, c5729j);
    }

    /* JADX WARN: Removed duplicated region for block: B:69:0x020c  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0218  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0223  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x022c  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x023f  */
    /* renamed from: j */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static C5734o m9542j(byte[] bArr, int i8, int i9) {
        int m3780m;
        boolean m3775h;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        boolean z8;
        int i15;
        boolean z9;
        int i16;
        boolean z10;
        float f8;
        int i17;
        int i18;
        int i19;
        int i20;
        int i21;
        boolean m3775h2;
        boolean m3775h3;
        C1726K c1726k = new C1726K(bArr, i8 + 1, i9);
        int m3776i = c1726k.m3776i(8);
        int m3776i2 = c1726k.m3776i(8);
        int m3776i3 = c1726k.m3776i(8);
        int m3780m2 = c1726k.m3780m();
        if (m3776i == 100 || m3776i == 110 || m3776i == 122 || m3776i == 244 || m3776i == 44 || m3776i == 83 || m3776i == 86 || m3776i == 118 || m3776i == 128 || m3776i == 138) {
            m3780m = c1726k.m3780m();
            m3775h = m3780m == 3 ? c1726k.m3775h() : false;
            int m3780m3 = c1726k.m3780m();
            int m3780m4 = c1726k.m3780m();
            c1726k.m3786s();
            if (c1726k.m3775h()) {
                int i22 = m3780m != 3 ? 8 : 12;
                int i23 = 0;
                while (i23 < i22) {
                    if (c1726k.m3775h()) {
                        int i24 = i23 < 6 ? 16 : 64;
                        int i25 = 8;
                        int i26 = 8;
                        for (int i27 = 0; i27 < i24; i27++) {
                            if (i25 != 0) {
                                i25 = ((c1726k.m3781n() + i26) + 256) % 256;
                            }
                            if (i25 != 0) {
                                i26 = i25;
                            }
                        }
                    }
                    i23++;
                }
            }
            i10 = m3780m3;
            i11 = m3780m4;
        } else {
            i10 = 0;
            i11 = 0;
            m3780m = 1;
            m3775h = false;
        }
        int m3780m5 = c1726k.m3780m() + 4;
        int m3780m6 = c1726k.m3780m();
        if (m3780m6 == 0) {
            i14 = c1726k.m3780m() + 4;
            i12 = m3780m5;
            z8 = false;
            i13 = 1;
        } else if (m3780m6 == 1) {
            boolean m3775h4 = c1726k.m3775h();
            c1726k.m3781n();
            c1726k.m3781n();
            long m3780m7 = c1726k.m3780m();
            i12 = m3780m5;
            i13 = 1;
            for (int i28 = 0; i28 < m3780m7; i28++) {
                c1726k.m3780m();
            }
            z8 = m3775h4;
            i14 = 0;
        } else {
            i12 = m3780m5;
            i13 = 1;
            i14 = 0;
            z8 = false;
        }
        c1726k.m3780m();
        c1726k.m3786s();
        int m3780m8 = c1726k.m3780m() + 1;
        int m3780m9 = c1726k.m3780m() + 1;
        boolean m3775h5 = c1726k.m3775h();
        int i29 = 2 - (m3775h5 ? 1 : 0);
        int i30 = m3780m9 * i29;
        if (!m3775h5) {
            c1726k.m3786s();
        }
        c1726k.m3786s();
        int i31 = m3780m8 * 16;
        int i32 = i30 * 16;
        if (c1726k.m3775h()) {
            int m3780m10 = c1726k.m3780m();
            int m3780m11 = c1726k.m3780m();
            int m3780m12 = c1726k.m3780m();
            int m3780m13 = c1726k.m3780m();
            if (m3780m != 0) {
                if (m3780m != 3) {
                    i13 = 2;
                }
                i29 *= m3780m == 1 ? 2 : 1;
            }
            i31 -= (m3780m10 + m3780m11) * i13;
            i32 -= (m3780m12 + m3780m13) * i29;
        }
        int i33 = i32;
        int i34 = i31;
        int i35 = ((m3776i == 44 || m3776i == 86 || m3776i == 100 || m3776i == 110 || m3776i == 122 || m3776i == 244) && (m3776i2 & 16) != 0) ? 0 : 16;
        int i36 = -1;
        float f9 = 1.0f;
        if (c1726k.m3775h()) {
            if (c1726k.m3775h()) {
                int m3776i4 = c1726k.m3776i(8);
                if (m3776i4 == 255) {
                    int m3776i5 = c1726k.m3776i(16);
                    int m3776i6 = c1726k.m3776i(16);
                    if (m3776i5 != 0 && m3776i6 != 0) {
                        f9 = m3776i5 / m3776i6;
                    }
                } else if (m3776i4 < 17) {
                    f9 = f22741b[m3776i4];
                } else {
                    AbstractC4069E1.m7235u("Unexpected aspect_ratio_idc value: ", m3776i4, "NalUnitUtil");
                }
            }
            if (c1726k.m3775h()) {
                c1726k.m3786s();
            }
            if (c1726k.m3775h()) {
                c1726k.m3787t(3);
                i20 = c1726k.m3775h() ? 1 : 2;
                if (c1726k.m3775h()) {
                    int m3776i7 = c1726k.m3776i(8);
                    int m3776i8 = c1726k.m3776i(8);
                    c1726k.m3787t(8);
                    int m7774h = C4689h.m7774h(m3776i7);
                    int m7775i = C4689h.m7775i(m3776i8);
                    i36 = m7774h;
                    i21 = m7775i;
                    if (c1726k.m3775h()) {
                        c1726k.m3780m();
                        c1726k.m3780m();
                    }
                    if (c1726k.m3775h()) {
                        c1726k.m3787t(65);
                    }
                    m3775h2 = c1726k.m3775h();
                    if (m3775h2) {
                        m9543k(c1726k);
                    }
                    m3775h3 = c1726k.m3775h();
                    if (m3775h3) {
                        m9543k(c1726k);
                    }
                    if (!m3775h2 || m3775h3) {
                        c1726k.m3786s();
                    }
                    c1726k.m3786s();
                    if (c1726k.m3775h()) {
                        c1726k.m3786s();
                        c1726k.m3780m();
                        c1726k.m3780m();
                        c1726k.m3780m();
                        c1726k.m3780m();
                        i35 = c1726k.m3780m();
                        c1726k.m3780m();
                    }
                    int i37 = i36;
                    i15 = i14;
                    f8 = f9;
                    i17 = i37;
                    i18 = i20;
                    i19 = i21;
                    z9 = m3775h5 ? 1 : 0;
                    i16 = i35;
                    z10 = m3775h;
                }
            } else {
                i20 = -1;
            }
            i21 = -1;
            if (c1726k.m3775h()) {
            }
            if (c1726k.m3775h()) {
            }
            m3775h2 = c1726k.m3775h();
            if (m3775h2) {
            }
            m3775h3 = c1726k.m3775h();
            if (m3775h3) {
            }
            if (!m3775h2) {
            }
            c1726k.m3786s();
            c1726k.m3786s();
            if (c1726k.m3775h()) {
            }
            int i372 = i36;
            i15 = i14;
            f8 = f9;
            i17 = i372;
            i18 = i20;
            i19 = i21;
            z9 = m3775h5 ? 1 : 0;
            i16 = i35;
            z10 = m3775h;
        } else {
            i15 = i14;
            z9 = m3775h5 ? 1 : 0;
            i16 = i35;
            z10 = m3775h;
            f8 = 1.0f;
            i17 = -1;
            i18 = -1;
            i19 = -1;
        }
        return new C5734o(m3776i, m3776i2, m3776i3, m3780m2, i34, i33, f8, i10, i11, z10, z9, i12, m3780m6, i15, z8, i17, i18, i19, i16);
    }

    /* renamed from: k */
    public static void m9543k(C1726K c1726k) {
        int m3780m = c1726k.m3780m() + 1;
        c1726k.m3787t(8);
        for (int i8 = 0; i8 < m3780m; i8++) {
            c1726k.m3780m();
            c1726k.m3780m();
            c1726k.m3786s();
        }
        c1726k.m3787t(20);
    }

    /* renamed from: l */
    public static ArrayList m9544l(ByteBuffer byteBuffer) {
        int remaining;
        ByteBuffer asReadOnlyBuffer = byteBuffer.asReadOnlyBuffer();
        ArrayList arrayList = new ArrayList();
        while (asReadOnlyBuffer.hasRemaining()) {
            byte b8 = asReadOnlyBuffer.get();
            int i8 = (b8 >> 3) & 15;
            if (((b8 >> 2) & 1) != 0) {
                asReadOnlyBuffer.get();
            }
            if (((b8 >> 1) & 1) != 0) {
                remaining = 0;
                for (int i9 = 0; i9 < 8; i9++) {
                    byte b9 = asReadOnlyBuffer.get();
                    remaining |= (b9 & Byte.MAX_VALUE) << (i9 * 7);
                    if ((b9 & 128) == 0) {
                        break;
                    }
                }
            } else {
                remaining = asReadOnlyBuffer.remaining();
            }
            ByteBuffer duplicate = asReadOnlyBuffer.duplicate();
            duplicate.limit(asReadOnlyBuffer.position() + remaining);
            arrayList.add(new C5737r(i8, duplicate));
            asReadOnlyBuffer.position(asReadOnlyBuffer.position() + remaining);
        }
        return arrayList;
    }

    /* renamed from: m */
    public static int m9545m(int i8, byte[] bArr) {
        int i9;
        synchronized (f22742c) {
            int i10 = 0;
            int i11 = 0;
            while (i10 < i8) {
                while (true) {
                    if (i10 >= i8 - 2) {
                        i10 = i8;
                        break;
                    }
                    try {
                        if (bArr[i10] == 0 && bArr[i10 + 1] == 0 && bArr[i10 + 2] == 3) {
                            break;
                        }
                        i10++;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                if (i10 < i8) {
                    int[] iArr = f22743d;
                    if (iArr.length <= i11) {
                        f22743d = Arrays.copyOf(iArr, iArr.length * 2);
                    }
                    f22743d[i11] = i10;
                    i10 += 3;
                    i11++;
                }
            }
            i9 = i8 - i11;
            int i12 = 0;
            int i13 = 0;
            for (int i14 = 0; i14 < i11; i14++) {
                int i15 = f22743d[i14] - i13;
                System.arraycopy(bArr, i13, bArr, i12, i15);
                int i16 = i12 + i15;
                int i17 = i16 + 1;
                bArr[i16] = 0;
                i12 = i16 + 2;
                bArr[i17] = 0;
                i13 += i15 + 3;
            }
            System.arraycopy(bArr, i13, bArr, i12, i9 - i12);
        }
        return i9;
    }
}
