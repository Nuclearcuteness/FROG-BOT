package p391s6;

import java.util.Collections;
import java.util.HashMap;
import p026D.C0482E;
import p041E6.C0899A;
import p091K4.C2343Z6;
import p196W7.C5466D;
import p288h2.C7541b;
import p407v.AbstractC11375i;
import p442z0.AbstractC12295c;

/* renamed from: s6.f */
/* loaded from: classes3.dex */
public final class C10895f {

    /* renamed from: g */
    public static final int[][] f46318g = {new int[]{0, 1114111, 1}};

    /* renamed from: a */
    public final String f46319a;

    /* renamed from: b */
    public int f46320b;

    /* renamed from: d */
    public C10898i f46322d;

    /* renamed from: c */
    public final C5466D f46321c = new C5466D();

    /* renamed from: e */
    public int f46323e = 0;

    /* renamed from: f */
    public final HashMap f46324f = new HashMap();

    public C10895f(String str, int i8) {
        this.f46319a = str;
        this.f46320b = i8;
    }

    /* renamed from: b */
    public static void m17571b(C10898i c10898i) {
        if (c10898i.f46336a == 4) {
            int[] iArr = c10898i.f46339d;
            int length = iArr.length;
            if (length >= 4) {
                C0482E.m1220I(0, length - 2, iArr);
                int i8 = 2;
                for (int i9 = 2; i9 < length; i9 += 2) {
                    int i10 = iArr[i9];
                    int i11 = iArr[i9 + 1];
                    int i12 = i8 - 1;
                    int i13 = iArr[i12];
                    if (i10 > i13 + 1) {
                        iArr[i8] = i10;
                        iArr[i8 + 1] = i11;
                        i8 += 2;
                    } else if (i11 > i13) {
                        iArr[i12] = i11;
                    }
                }
                length = i8;
            }
            if (length != iArr.length) {
                int[] iArr2 = new int[length];
                System.arraycopy(iArr, 0, iArr2, 0, length);
                iArr = iArr2;
            }
            c10898i.f46339d = iArr;
            if (iArr.length == 2 && iArr[0] == 0 && iArr[1] == 1114111) {
                c10898i.f46339d = null;
                c10898i.f46336a = 6;
            } else if (iArr.length == 4 && iArr[0] == 0 && iArr[1] == 9 && iArr[2] == 11 && iArr[3] == 1114111) {
                c10898i.f46339d = null;
                c10898i.f46336a = 5;
            }
        }
    }

    /* renamed from: e */
    public static boolean m17572e(C10898i c10898i) {
        int i8 = c10898i.f46336a;
        return (i8 == 3 && c10898i.f46339d.length == 1) || i8 == 4 || i8 == 5 || i8 == 6;
    }

    /* renamed from: h */
    public static void m17573h(C10898i c10898i, C10898i c10898i2) {
        int m18602c = AbstractC11375i.m18602c(c10898i.f46336a);
        int i8 = 0;
        if (m18602c == 2) {
            int i9 = c10898i2.f46339d[0];
            int i10 = c10898i.f46339d[0];
            if (i9 == i10 && c10898i2.f46337b == c10898i.f46337b) {
                return;
            }
            c10898i.f46336a = 4;
            C0482E c0482e = new C0482E(10, (byte) 0);
            if ((c10898i.f46337b & 1) != 0) {
                c0482e.m1240j(i10, i10);
            } else {
                c0482e.m1244n(i10, i10);
            }
            int i11 = c10898i2.f46339d[0];
            if ((c10898i2.f46337b & 1) != 0) {
                c0482e.m1240j(i11, i11);
            } else {
                c0482e.m1244n(i11, i11);
            }
            c10898i.f46339d = c0482e.m1233N();
            return;
        }
        if (m18602c == 3) {
            if (c10898i2.f46336a == 3) {
                C0482E c0482e2 = new C0482E(c10898i.f46339d);
                int i12 = c10898i2.f46339d[0];
                if ((c10898i2.f46337b & 1) != 0) {
                    c0482e2.m1240j(i12, i12);
                } else {
                    c0482e2.m1244n(i12, i12);
                }
                c10898i.f46339d = c0482e2.m1233N();
                return;
            }
            C0482E c0482e3 = new C0482E(c10898i.f46339d);
            int[] iArr = c10898i2.f46339d;
            while (i8 < iArr.length) {
                c0482e3.m1244n(iArr[i8], iArr[i8 + 1]);
                i8 += 2;
            }
            c10898i.f46339d = c0482e3.m1233N();
            return;
        }
        if (m18602c != 4) {
            return;
        }
        int m18602c2 = AbstractC11375i.m18602c(c10898i2.f46336a);
        if (m18602c2 == 2) {
            int[] iArr2 = c10898i2.f46339d;
            if (iArr2.length != 1 || iArr2[0] != 10) {
                return;
            }
        } else if (m18602c2 == 3) {
            while (true) {
                int[] iArr3 = c10898i2.f46339d;
                if (i8 >= iArr3.length) {
                    return;
                }
                if (iArr3[i8] <= 10 && 10 <= iArr3[i8 + 1]) {
                    break;
                } else {
                    i8 += 2;
                }
            }
        } else if (m18602c2 == 4 || m18602c2 != 5) {
            return;
        }
        c10898i.f46336a = 6;
    }

    /* renamed from: k */
    public static int m17574k(C2343Z6 c2343z6, int i8) {
        if (c2343z6.m4486e()) {
            return c2343z6.m4484c('\\') ? m17575l(c2343z6) : c2343z6.m4488g();
        }
        throw new C0899A("missing closing ]", c2343z6.m4483b(i8));
    }

    /* JADX WARN: Code restructure failed: missing block: B:30:0x004a, code lost:
    
        if (r6.m4487f() <= 55) goto L29;
     */
    /* renamed from: l */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static int m17575l(C2343Z6 c2343z6) {
        int i8 = c2343z6.f8442c;
        c2343z6.m4490i(1);
        if (!c2343z6.m4486e()) {
            throw new C0899A("error parsing regexp: trailing backslash at end of expression");
        }
        int m4488g = c2343z6.m4488g();
        if (m4488g == 97) {
            return 7;
        }
        if (m4488g == 102) {
            return 12;
        }
        if (m4488g == 110) {
            return 10;
        }
        if (m4488g == 114) {
            return 13;
        }
        if (m4488g == 116) {
            return 9;
        }
        if (m4488g == 118) {
            return 11;
        }
        if (m4488g != 120) {
            switch (m4488g) {
                case 49:
                case 50:
                case 51:
                case 52:
                case 53:
                case 54:
                case 55:
                    if (c2343z6.m4486e()) {
                        if (c2343z6.m4487f() >= 48) {
                            break;
                        }
                    }
                    break;
                case AbstractC12295c.f51961f /* 48 */:
                    int i9 = m4488g - 48;
                    for (int i10 = 1; i10 < 3 && c2343z6.m4486e() && c2343z6.m4487f() >= 48 && c2343z6.m4487f() <= 55; i10++) {
                        i9 = (c2343z6.m4487f() + (i9 * 8)) - 48;
                        c2343z6.m4490i(1);
                    }
                    return i9;
                default:
                    if (!AbstractC10900k.m17729e(m4488g)) {
                        return m4488g;
                    }
                    break;
            }
        } else if (c2343z6.m4486e()) {
            int m4488g2 = c2343z6.m4488g();
            if (m4488g2 == 123) {
                int i11 = 0;
                int i12 = 0;
                while (true) {
                    if (!c2343z6.m4486e()) {
                        break;
                    }
                    int m4488g3 = c2343z6.m4488g();
                    if (m4488g3 != 125) {
                        int m17733i = AbstractC10900k.m17733i(m4488g3);
                        if (m17733i < 0 || (i11 = (i11 * 16) + m17733i) > 1114111) {
                            break;
                        }
                        i12++;
                    } else if (i12 != 0) {
                        return i11;
                    }
                }
            } else {
                int m17733i2 = AbstractC10900k.m17733i(m4488g2);
                if (c2343z6.m4486e()) {
                    int m17733i3 = AbstractC10900k.m17733i(c2343z6.m4488g());
                    if (m17733i2 >= 0 && m17733i3 >= 0) {
                        return (m17733i2 * 16) + m17733i3;
                    }
                }
            }
        }
        throw new C0899A("invalid escape sequence", c2343z6.m4483b(i8));
    }

    /* renamed from: m */
    public static int m17576m(C2343Z6 c2343z6) {
        int m4487f;
        int i8 = c2343z6.f8442c;
        while (c2343z6.m4486e() && (m4487f = c2343z6.m4487f()) >= 48 && m4487f <= 57) {
            c2343z6.m4490i(1);
        }
        String m4483b = c2343z6.m4483b(i8);
        if (m4483b.isEmpty()) {
            return -1;
        }
        if (m4483b.length() > 1 && m4483b.charAt(0) == '0') {
            return -1;
        }
        if (m4483b.length() > 8) {
            return -2;
        }
        return Integer.valueOf(m4483b, 10).intValue();
    }

    /* renamed from: v */
    public static C10898i[] m17577v(C10898i[] c10898iArr, int i8, int i9) {
        C10898i[] c10898iArr2 = new C10898i[i9 - i8];
        for (int i10 = i8; i10 < i9; i10++) {
            c10898iArr2[i10 - i8] = c10898iArr[i10];
        }
        return c10898iArr2;
    }

    /* renamed from: a */
    public final void m17578a() {
        C10898i[] m17588q = m17588q();
        if (m17588q.length > 0) {
            m17571b(m17588q[m17588q.length - 1]);
        }
        if (m17588q.length == 0) {
            m17589r(m17583i(1));
        } else {
            m17589r(m17579c(m17588q, 19));
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:140:0x011c, code lost:
    
        if (r7.f46336a == 2) goto L69;
     */
    /* JADX WARN: Code restructure failed: missing block: B:172:0x0220, code lost:
    
        if (r10 < (r11 != null ? r11.length : 0)) goto L148;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x0096, code lost:
    
        r13 = r15;
     */
    /* JADX WARN: Removed duplicated region for block: B:154:0x0256  */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final C10898i m17579c(C10898i[] c10898iArr, int i8) {
        int i9;
        int i10;
        char c6;
        int i11;
        C10898i c10898i;
        char c8;
        int[] iArr;
        int i12;
        int i13;
        int i14;
        if (c10898iArr.length == 1) {
            return c10898iArr[0];
        }
        int i15 = 0;
        for (C10898i c10898i2 : c10898iArr) {
            i15 += c10898i2.f46336a == i8 ? c10898i2.f46338c.length : 1;
        }
        C10898i[] c10898iArr2 = new C10898i[i15];
        int i16 = 0;
        for (C10898i c10898i3 : c10898iArr) {
            if (c10898i3.f46336a == i8) {
                C10898i[] c10898iArr3 = c10898i3.f46338c;
                System.arraycopy(c10898iArr3, 0, c10898iArr2, i16, c10898iArr3.length);
                i16 += c10898i3.f46338c.length;
                m17592u(c10898i3);
            } else {
                c10898iArr2[i16] = c10898i3;
                i16++;
            }
        }
        C10898i m17583i = m17583i(i8);
        m17583i.f46338c = c10898iArr2;
        if (i8 == 19) {
            if (i15 < 2) {
                c6 = 0;
                i11 = 1;
            } else {
                int i17 = 0;
                int i18 = 0;
                int[] iArr2 = null;
                int i19 = 0;
                int i20 = 0;
                for (int i21 = 0; i21 <= i15; i21++) {
                    if (i21 < i15) {
                        C10898i c10898i4 = c10898iArr2[i21];
                        c8 = 1;
                        if (c10898i4.f46336a == 18) {
                            C10898i[] c10898iArr4 = c10898i4.f46338c;
                            if (c10898iArr4.length > 0) {
                                c10898i4 = c10898iArr4[0];
                            }
                        }
                        if (c10898i4.f46336a == 3) {
                            iArr = c10898i4.f46339d;
                            i13 = iArr.length;
                            i12 = c10898i4.f46337b & 1;
                        } else {
                            iArr = null;
                            i12 = 0;
                            i13 = 0;
                        }
                        if (i12 == i18) {
                            int i22 = 0;
                            while (i22 < i19 && i22 < i13 && iArr2[i22] == iArr[i22]) {
                                i22++;
                            }
                        }
                    } else {
                        c8 = 1;
                        iArr = null;
                        i12 = 0;
                        i13 = 0;
                    }
                    if (i21 != i20) {
                        if (i21 == i20 + 1) {
                            i14 = i17 + 1;
                            c10898iArr2[i17] = c10898iArr2[i20];
                        } else {
                            C10898i m17583i2 = m17583i(3);
                            m17583i2.f46337b = i18;
                            int[] iArr3 = new int[i19];
                            for (int i23 = 0; i23 < i19; i23++) {
                                iArr3[i23] = iArr2[i23];
                            }
                            m17583i2.f46339d = iArr3;
                            for (int i24 = i20; i24 < i21; i24++) {
                                c10898iArr2[i24] = m17590s(c10898iArr2[i24], i19);
                            }
                            C10898i m17579c = m17579c(m17577v(c10898iArr2, i20, i21), 19);
                            C10898i m17583i3 = m17583i(18);
                            C10898i[] c10898iArr5 = new C10898i[2];
                            c10898iArr5[0] = m17583i2;
                            c10898iArr5[c8] = m17579c;
                            m17583i3.f46338c = c10898iArr5;
                            i14 = i17 + 1;
                            c10898iArr2[i17] = m17583i3;
                        }
                        i17 = i14;
                    }
                    iArr2 = iArr;
                    i18 = i12;
                    i19 = i13;
                    i20 = i21;
                }
                int i25 = 0;
                C10898i c10898i5 = null;
                int i26 = 0;
                while (true) {
                    char c9 = 1;
                    if (i9 > i17) {
                        break;
                    }
                    if (i9 < i17) {
                        c10898i = c10898iArr2[i9];
                        int i27 = c10898i.f46336a;
                        if (i27 != 2) {
                            if (i27 == 18) {
                                C10898i[] c10898iArr6 = c10898i.f46338c;
                                if (c10898iArr6.length > 0) {
                                    c10898i = c10898iArr6[0];
                                }
                            }
                            i9 = (c10898i5 != null && c10898i5.equals(c10898i) && (m17572e(c10898i5) || (c10898i5.f46336a == 17 && c10898i5.f46340e == c10898i5.f46341f && m17572e(c10898i5.f46338c[0])))) ? i9 + 1 : 0;
                        }
                        c10898i = null;
                        if (c10898i5 != null) {
                        }
                    } else {
                        c10898i = null;
                    }
                    if (i9 != i26) {
                        if (i9 == i26 + 1) {
                            c10898iArr2[i25] = c10898iArr2[i26];
                            i25++;
                        } else {
                            int i28 = i26;
                            while (i28 < i9) {
                                boolean z8 = i28 != i26;
                                C10898i c10898i6 = c10898iArr2[i28];
                                if (c10898i6.f46336a == 18) {
                                    C10898i[] c10898iArr7 = c10898i6.f46338c;
                                    if (c10898iArr7.length > 0) {
                                        if (z8) {
                                            m17592u(c10898iArr7[0]);
                                        }
                                        C10898i[] c10898iArr8 = c10898i6.f46338c;
                                        C10898i[] m17577v = m17577v(c10898iArr8, 1, c10898iArr8.length);
                                        c10898i6.f46338c = m17577v;
                                        int length = m17577v.length;
                                        if (length == 0) {
                                            c10898i6.f46336a = 2;
                                            c10898i6.f46338c = C10898i.f46335j;
                                        } else if (length == 1) {
                                            C10898i c10898i7 = m17577v[0];
                                            m17592u(c10898i6);
                                            c10898i6 = c10898i7;
                                        }
                                        c10898iArr2[i28] = c10898i6;
                                        c9 = 1;
                                        i28++;
                                    }
                                }
                                if (z8) {
                                    m17592u(c10898i6);
                                }
                                c10898i6 = m17583i(2);
                                c10898iArr2[i28] = c10898i6;
                                c9 = 1;
                                i28++;
                            }
                            C10898i m17579c2 = m17579c(m17577v(c10898iArr2, i26, i9), 19);
                            C10898i m17583i4 = m17583i(18);
                            C10898i[] c10898iArr9 = new C10898i[2];
                            c10898iArr9[0] = c10898i5;
                            c10898iArr9[c9] = m17579c2;
                            m17583i4.f46338c = c10898iArr9;
                            c10898iArr2[i25] = m17583i4;
                            i25++;
                            i26 = i9;
                            c10898i5 = c10898i;
                        }
                    }
                    i26 = i9;
                    c10898i5 = c10898i;
                }
                int i29 = 0;
                int i30 = 0;
                for (int i31 = 0; i31 <= i25; i31++) {
                    if (i31 >= i25 || !m17572e(c10898iArr2[i31])) {
                        if (i31 != i30) {
                            int i32 = i30 + 1;
                            if (i31 == i32) {
                                c10898iArr2[i29] = c10898iArr2[i30];
                                i29++;
                            } else {
                                int i33 = i30;
                                for (int i34 = i32; i34 < i31; i34++) {
                                    C10898i c10898i8 = c10898iArr2[i33];
                                    C10898i c10898i9 = c10898iArr2[i34];
                                    if (AbstractC11375i.m18602c(c10898i8.f46336a) >= AbstractC11375i.m18602c(c10898i9.f46336a)) {
                                        if (c10898i8.f46336a == c10898i9.f46336a) {
                                            int[] iArr4 = c10898i8.f46339d;
                                            int length2 = iArr4 != null ? iArr4.length : 0;
                                            int[] iArr5 = c10898i9.f46339d;
                                        }
                                    }
                                    i33 = i34;
                                }
                                C10898i c10898i10 = c10898iArr2[i30];
                                c10898iArr2[i30] = c10898iArr2[i33];
                                c10898iArr2[i33] = c10898i10;
                                while (i32 < i31) {
                                    m17573h(c10898iArr2[i30], c10898iArr2[i32]);
                                    m17592u(c10898iArr2[i32]);
                                    i32++;
                                }
                                m17571b(c10898iArr2[i30]);
                                c10898iArr2[i29] = c10898iArr2[i30];
                                i29++;
                                if (i31 < i25) {
                                    c10898iArr2[i29] = c10898iArr2[i31];
                                    i29++;
                                }
                                i30 = i31 + 1;
                            }
                        }
                        if (i31 < i25) {
                        }
                        i30 = i31 + 1;
                    }
                }
                int i35 = 0;
                while (i10 < i29) {
                    int i36 = i10 + 1;
                    i10 = (i36 < i29 && c10898iArr2[i10].f46336a == 2 && c10898iArr2[i36].f46336a == 2) ? i36 : 0;
                    c10898iArr2[i35] = c10898iArr2[i10];
                    i35++;
                }
                c6 = 0;
                i11 = 1;
                c10898iArr2 = m17577v(c10898iArr2, 0, i35);
            }
            m17583i.f46338c = c10898iArr2;
            if (c10898iArr2.length == i11) {
                C10898i c10898i11 = c10898iArr2[c6];
                m17592u(m17583i);
                return c10898i11;
            }
        }
        return m17583i;
    }

    /* renamed from: d */
    public final void m17580d() {
        m17582g(-1, 0);
        C10898i[] m17588q = m17588q();
        if (m17588q.length == 0) {
            m17589r(m17583i(2));
        } else {
            m17589r(m17579c(m17588q, 18));
        }
    }

    /* renamed from: f */
    public final void m17581f(int i8) {
        int i9 = this.f46320b;
        C10898i m17583i = m17583i(3);
        m17583i.f46337b = i9;
        if ((i9 & 1) != 0 && i8 >= 65 && i8 <= 66639) {
            int i10 = i8;
            for (int m17730f = AbstractC10900k.m17730f(i8); m17730f != i8; m17730f = AbstractC10900k.m17730f(m17730f)) {
                if (i10 > m17730f) {
                    i10 = m17730f;
                }
            }
            i8 = i10;
        }
        m17583i.f46339d = new int[]{i8};
        m17589r(m17583i);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: g */
    public final boolean m17582g(int i8, int i9) {
        C5466D c5466d = this.f46321c;
        int size = c5466d.size();
        if (size >= 2) {
            C10898i c10898i = (C10898i) c5466d.get(size - 1);
            C10898i c10898i2 = (C10898i) c5466d.get(size - 2);
            if (c10898i.f46336a == 3 && c10898i2.f46336a == 3 && (c10898i.f46337b & 1) == (c10898i2.f46337b & 1)) {
                int[] iArr = c10898i2.f46339d;
                int[] iArr2 = c10898i.f46339d;
                int[] iArr3 = new int[iArr.length + iArr2.length];
                System.arraycopy(iArr, 0, iArr3, 0, iArr.length);
                System.arraycopy(iArr2, 0, iArr3, iArr.length, iArr2.length);
                c10898i2.f46339d = iArr3;
                if (i8 >= 0) {
                    c10898i.f46339d = new int[]{i8};
                    c10898i.f46337b = i9;
                    return true;
                }
                m17587p();
                m17592u(c10898i);
            }
        }
        return false;
    }

    /* renamed from: i */
    public final C10898i m17583i(int i8) {
        C10898i[] c10898iArr;
        C10898i c10898i = this.f46322d;
        if (c10898i == null || (c10898iArr = c10898i.f46338c) == null || c10898iArr.length <= 0) {
            return new C10898i(i8);
        }
        this.f46322d = c10898iArr[0];
        c10898i.f46337b = 0;
        c10898i.f46338c = C10898i.f46335j;
        c10898i.f46339d = null;
        c10898i.f46341f = 0;
        c10898i.f46340e = 0;
        c10898i.f46342g = 0;
        c10898i.f46343h = null;
        c10898i.f46344i = Collections.EMPTY_MAP;
        c10898i.f46336a = i8;
        return c10898i;
    }

    /* renamed from: j */
    public final C10898i m17584j(int i8) {
        C10898i m17583i = m17583i(i8);
        m17583i.f46337b = this.f46320b;
        return m17589r(m17583i);
    }

    /* renamed from: n */
    public final boolean m17585n(C2343Z6 c2343z6, C0482E c0482e) {
        int i8 = c2343z6.f8442c;
        if ((this.f46320b & 64) != 0 && c2343z6.m4486e() && c2343z6.m4488g() == 92 && c2343z6.m4486e()) {
            c2343z6.m4488g();
            C10890a c10890a = (C10890a) C10890a.f46295c.get(c2343z6.m4483b(i8));
            if (c10890a != null) {
                c0482e.m1243m(c10890a, (this.f46320b & 1) != 0);
                return true;
            }
        }
        return false;
    }

    /* renamed from: o */
    public final boolean m17586o(C2343Z6 c2343z6, C0482E c0482e) {
        String substring;
        C7541b c7541b;
        C7541b c7541b2;
        int i8 = c2343z6.f8442c;
        if ((this.f46320b & 128) == 0 || !(c2343z6.m4485d("\\p") || c2343z6.m4485d("\\P"))) {
            return false;
        }
        c2343z6.m4490i(1);
        int i9 = c2343z6.m4488g() == 80 ? -1 : 1;
        if (!c2343z6.m4486e()) {
            c2343z6.f8442c = i8;
            throw new C0899A("invalid character class range", c2343z6.m4489h());
        }
        int m4488g = c2343z6.m4488g();
        if (m4488g != 123) {
            char c6 = (char) m4488g;
            substring = m4488g == c6 ? String.valueOf(c6) : new String(Character.toChars(c6));
        } else {
            String m4489h = c2343z6.m4489h();
            int indexOf = m4489h.indexOf(125);
            if (indexOf < 0) {
                c2343z6.f8442c = i8;
                throw new C0899A("invalid character class range", c2343z6.m4489h());
            }
            substring = m4489h.substring(0, indexOf);
            c2343z6.f8442c = substring.length() + c2343z6.f8442c;
            c2343z6.m4490i(1);
        }
        if (!substring.isEmpty() && substring.charAt(0) == '^') {
            i9 = -i9;
            substring = substring.substring(1);
        }
        if (substring.equals("Any")) {
            int[][] iArr = f46318g;
            c7541b = new C7541b(iArr, iArr);
        } else {
            int[][] iArr2 = (int[][]) AbstractC10899j.f46356D1.get(substring);
            if (iArr2 != null) {
                c7541b2 = new C7541b(iArr2, AbstractC10899j.f46386N1.get(substring));
            } else {
                int[][] iArr3 = (int[][]) AbstractC10899j.f46359E1.get(substring);
                if (iArr3 != null) {
                    c7541b2 = new C7541b(iArr3, AbstractC10899j.f46371I1.get(substring));
                } else {
                    c7541b = null;
                }
            }
            c7541b = c7541b2;
        }
        if (c7541b == null) {
            throw new C0899A("invalid character class range", c2343z6.m4483b(i8));
        }
        int[][] iArr4 = (int[][]) c7541b.f31039m;
        int[][] iArr5 = (int[][]) c7541b.f31040n;
        if ((this.f46320b & 1) != 0 && iArr5 != null) {
            C0482E c0482e2 = new C0482E(10, (byte) 0);
            c0482e2.m1245o(iArr4);
            c0482e2.m1245o(iArr5);
            c0482e2.m1246p();
            c0482e.m1239h(c0482e2.m1233N(), i9);
            return true;
        }
        if (i9 >= 0) {
            c0482e.m1245o(iArr4);
            return true;
        }
        int i10 = 0;
        for (int[] iArr6 : iArr4) {
            int i11 = iArr6[0];
            int i12 = iArr6[1];
            int i13 = iArr6[2];
            if (i13 == 1) {
                int i14 = i11 - 1;
                if (i10 <= i14) {
                    c0482e.m1244n(i10, i14);
                }
                i10 = i12 + 1;
            } else {
                while (i11 <= i12) {
                    int i15 = i11 - 1;
                    if (i10 <= i15) {
                        c0482e.m1244n(i10, i15);
                    }
                    i10 = i11 + 1;
                    i11 += i13;
                }
            }
        }
        if (i10 <= 1114111) {
            c0482e.m1244n(i10, 1114111);
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: p */
    public final C10898i m17587p() {
        return (C10898i) this.f46321c.remove(r0.size() - 1);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: q */
    public final C10898i[] m17588q() {
        C5466D c5466d = this.f46321c;
        int size = c5466d.size();
        int i8 = size;
        while (i8 > 0 && AbstractC11375i.m18602c(((C10898i) c5466d.get(i8 - 1)).f46336a) < 19) {
            i8--;
        }
        C10898i[] c10898iArr = (C10898i[]) c5466d.subList(i8, size).toArray(new C10898i[size - i8]);
        c5466d.removeRange(i8, size);
        return c10898iArr;
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x0058, code lost:
    
        if (p391s6.AbstractC10900k.m17730f(r6) == r9.f46339d[0]) goto L33;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x008a, code lost:
    
        if (m17582g(r9.f46339d[0], r8.f46320b | 1) == false) goto L37;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x008c, code lost:
    
        return null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x008e, code lost:
    
        r9.f46336a = 3;
        r9.f46339d = new int[]{r9.f46339d[0]};
        r9.f46337b = r8.f46320b | 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x007d, code lost:
    
        if (p391s6.AbstractC10900k.m17730f(r1) == r9.f46339d[0]) goto L33;
     */
    /* renamed from: r */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final C10898i m17589r(C10898i c10898i) {
        int i8;
        int i9;
        int i10 = c10898i.f46336a;
        if (i10 == 4) {
            int[] iArr = c10898i.f46339d;
            if (iArr.length == 2 && (i9 = iArr[0]) == iArr[1]) {
                if (m17582g(i9, this.f46320b & (-2))) {
                    return null;
                }
                c10898i.f46336a = 3;
                c10898i.f46339d = new int[]{c10898i.f46339d[0]};
                c10898i.f46337b = this.f46320b & (-2);
                this.f46321c.add(c10898i);
                return c10898i;
            }
        }
        if (i10 == 4) {
            int[] iArr2 = c10898i.f46339d;
            if (iArr2.length == 4 && (i8 = iArr2[0]) == iArr2[1] && iArr2[2] == iArr2[3]) {
                int m17730f = AbstractC10900k.m17730f(i8);
                int i11 = c10898i.f46339d[2];
                if (m17730f == i11) {
                }
            }
        }
        if (c10898i.f46336a == 4) {
            int[] iArr3 = c10898i.f46339d;
            if (iArr3.length == 2) {
                int i12 = iArr3[0];
                if (i12 + 1 == iArr3[1]) {
                    int m17730f2 = AbstractC10900k.m17730f(i12);
                    int i13 = c10898i.f46339d[1];
                    if (m17730f2 == i13) {
                    }
                }
            }
        }
        m17582g(-1, 0);
        this.f46321c.add(c10898i);
        return c10898i;
    }

    /* renamed from: s */
    public final C10898i m17590s(C10898i c10898i, int i8) {
        int i9 = c10898i.f46336a;
        if (i9 == 18) {
            C10898i[] c10898iArr = c10898i.f46338c;
            if (c10898iArr.length > 0) {
                C10898i m17590s = m17590s(c10898iArr[0], i8);
                c10898i.f46338c[0] = m17590s;
                if (m17590s.f46336a == 2) {
                    m17592u(m17590s);
                    C10898i[] c10898iArr2 = c10898i.f46338c;
                    int length = c10898iArr2.length;
                    if (length == 0 || length == 1) {
                        c10898i.f46336a = 2;
                        c10898i.f46338c = null;
                        return c10898i;
                    }
                    if (length != 2) {
                        c10898i.f46338c = m17577v(c10898iArr2, 1, c10898iArr2.length);
                        return c10898i;
                    }
                    C10898i c10898i2 = c10898iArr2[1];
                    m17592u(c10898i);
                    return c10898i2;
                }
                return c10898i;
            }
        }
        if (i9 == 3) {
            int[] iArr = c10898i.f46339d;
            int length2 = iArr.length;
            int i10 = length2 - i8;
            int[] iArr2 = new int[i10];
            for (int i11 = i8; i11 < length2; i11++) {
                iArr2[i11 - i8] = iArr[i11];
            }
            c10898i.f46339d = iArr2;
            if (i10 == 0) {
                c10898i.f46336a = 2;
            }
        }
        return c10898i;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: t */
    public final void m17591t(int i8, int i9, int i10, int i11, C2343Z6 c2343z6, int i12) {
        int i13 = this.f46320b;
        if ((i13 & 64) != 0) {
            if (c2343z6.m4486e() && c2343z6.m4484c('?')) {
                c2343z6.m4490i(1);
                i13 ^= 32;
            }
            if (i12 != -1) {
                throw new C0899A("invalid nested repetition operator", c2343z6.m4483b(i12));
            }
        }
        C5466D c5466d = this.f46321c;
        int size = c5466d.size();
        if (size == 0) {
            throw new C0899A("missing argument to repetition operator", c2343z6.m4483b(i11));
        }
        int i14 = size - 1;
        C10898i c10898i = (C10898i) c5466d.get(i14);
        if (AbstractC11375i.m18602c(c10898i.f46336a) >= 19) {
            throw new C0899A("missing argument to repetition operator", c2343z6.m4483b(i11));
        }
        C10898i m17583i = m17583i(i8);
        m17583i.f46340e = i9;
        m17583i.f46341f = i10;
        m17583i.f46337b = i13;
        m17583i.f46338c = new C10898i[]{c10898i};
        c5466d.set(i14, m17583i);
    }

    /* renamed from: u */
    public final void m17592u(C10898i c10898i) {
        C10898i[] c10898iArr = c10898i.f46338c;
        if (c10898iArr != null && c10898iArr.length > 0) {
            c10898iArr[0] = this.f46322d;
        }
        this.f46322d = c10898i;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: w */
    public final boolean m17593w() {
        C5466D c5466d = this.f46321c;
        int size = c5466d.size();
        if (size >= 3 && ((C10898i) c5466d.get(size - 2)).f46336a == 21) {
            int i8 = size - 1;
            if (m17572e((C10898i) c5466d.get(i8))) {
                int i9 = size - 3;
                if (m17572e((C10898i) c5466d.get(i9))) {
                    C10898i c10898i = (C10898i) c5466d.get(i8);
                    C10898i c10898i2 = (C10898i) c5466d.get(i9);
                    if (AbstractC11375i.m18602c(c10898i.f46336a) > AbstractC11375i.m18602c(c10898i2.f46336a)) {
                        c5466d.set(i9, c10898i);
                    } else {
                        c10898i2 = c10898i;
                        c10898i = c10898i2;
                    }
                    m17573h(c10898i, c10898i2);
                    m17592u(c10898i2);
                    m17587p();
                    return true;
                }
            }
        }
        if (size < 2) {
            return false;
        }
        int i10 = size - 1;
        C10898i c10898i3 = (C10898i) c5466d.get(i10);
        int i11 = size - 2;
        C10898i c10898i4 = (C10898i) c5466d.get(i11);
        if (c10898i4.f46336a != 21) {
            return false;
        }
        if (size >= 3) {
            m17571b((C10898i) c5466d.get(size - 3));
        }
        c5466d.set(i11, c10898i3);
        c5466d.set(i10, c10898i4);
        return true;
    }
}
