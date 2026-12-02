package p266e7;

import p008B.AbstractC0203L;
import p129P.AbstractC3487a;
import p195W6.AbstractC5444k;
import p213Y6.AbstractC5779a;

/* renamed from: e7.w */
/* loaded from: classes.dex */
public abstract class AbstractC7056w extends AbstractC7055v {
    /* renamed from: A0 */
    public static boolean m12383A0(String str, String str2, boolean z8) {
        AbstractC5444k.m9028h(str, "<this>");
        AbstractC5444k.m9028h(str2, "suffix");
        return !z8 ? str.endsWith(str2) : m12386D0(str.length() - str2.length(), 0, str2.length(), str, str2, true);
    }

    /* renamed from: B0 */
    public static boolean m12384B0(String str, String str2, boolean z8) {
        return str == null ? str2 == null : !z8 ? str.equals(str2) : str.equalsIgnoreCase(str2);
    }

    /* renamed from: C0 */
    public static final void m12385C0(String str) {
        throw new NumberFormatException(AbstractC0203L.m508i('\'', "Invalid number format: '", str));
    }

    /* renamed from: D0 */
    public static boolean m12386D0(int i8, int i9, int i10, String str, String str2, boolean z8) {
        AbstractC5444k.m9028h(str, "<this>");
        AbstractC5444k.m9028h(str2, "other");
        return !z8 ? str.regionMatches(i8, str2, i9, i10) : str.regionMatches(z8, i8, str2, i9, i10);
    }

    /* renamed from: E0 */
    public static String m12387E0(int i8, String str) {
        AbstractC5444k.m9028h(str, "<this>");
        if (i8 < 0) {
            throw new IllegalArgumentException(("Count 'n' must be non-negative, but was " + i8 + '.').toString());
        }
        if (i8 == 0) {
            return "";
        }
        int i9 = 1;
        if (i8 == 1) {
            return str.toString();
        }
        int length = str.length();
        if (length == 0) {
            return "";
        }
        if (length == 1) {
            char charAt = str.charAt(0);
            char[] cArr = new char[i8];
            for (int i10 = 0; i10 < i8; i10++) {
                cArr[i10] = charAt;
            }
            return new String(cArr);
        }
        StringBuilder sb = new StringBuilder(str.length() * i8);
        if (1 <= i8) {
            while (true) {
                sb.append((CharSequence) str);
                if (i9 == i8) {
                    break;
                }
                i9++;
            }
        }
        String sb2 = sb.toString();
        AbstractC5444k.m9025e(sb2);
        return sb2;
    }

    /* renamed from: F0 */
    public static String m12388F0(String str, String str2, String str3, boolean z8) {
        AbstractC5444k.m9028h(str, "<this>");
        AbstractC5444k.m9028h(str2, "oldValue");
        AbstractC5444k.m9028h(str3, "newValue");
        int i8 = 0;
        int m12349X0 = AbstractC7049p.m12349X0(str, str2, 0, z8);
        if (m12349X0 < 0) {
            return str;
        }
        int length = str2.length();
        int i9 = length >= 1 ? length : 1;
        int length2 = str3.length() + (str.length() - length);
        if (length2 < 0) {
            throw new OutOfMemoryError();
        }
        StringBuilder sb = new StringBuilder(length2);
        do {
            sb.append((CharSequence) str, i8, m12349X0);
            sb.append(str3);
            i8 = m12349X0 + length;
            if (m12349X0 >= str.length()) {
                break;
            }
            m12349X0 = AbstractC7049p.m12349X0(str, str2, m12349X0 + i9, z8);
        } while (m12349X0 > 0);
        sb.append((CharSequence) str, i8, str.length());
        String sb2 = sb.toString();
        AbstractC5444k.m9027g(sb2, "toString(...)");
        return sb2;
    }

    /* renamed from: G0 */
    public static String m12389G0(String str, char c6, char c8) {
        AbstractC5444k.m9028h(str, "<this>");
        String replace = str.replace(c6, c8);
        AbstractC5444k.m9027g(replace, "replace(...)");
        return replace;
    }

    /* renamed from: H0 */
    public static boolean m12390H0(int i8, String str, String str2, boolean z8) {
        AbstractC5444k.m9028h(str, "<this>");
        return !z8 ? str.startsWith(str2, i8) : m12386D0(i8, 0, str2.length(), str, str2, z8);
    }

    /* renamed from: I0 */
    public static boolean m12391I0(String str, String str2, boolean z8) {
        AbstractC5444k.m9028h(str, "<this>");
        AbstractC5444k.m9028h(str2, "prefix");
        return !z8 ? str.startsWith(str2) : m12386D0(0, 0, str2.length(), str, str2, z8);
    }

    /* renamed from: K0 */
    public static Integer m12393K0(int i8, String str) {
        boolean z8;
        int i9;
        int i10;
        AbstractC5444k.m9028h(str, "<this>");
        AbstractC3487a.m6356w(i8);
        int length = str.length();
        if (length == 0) {
            return null;
        }
        int i11 = 0;
        char charAt = str.charAt(0);
        int i12 = -2147483647;
        if (AbstractC5444k.m9029i(charAt, 48) < 0) {
            i9 = 1;
            if (length == 1) {
                return null;
            }
            if (charAt == '+') {
                z8 = false;
            } else {
                if (charAt != '-') {
                    return null;
                }
                i12 = Integer.MIN_VALUE;
                z8 = true;
            }
        } else {
            z8 = false;
            i9 = 0;
        }
        int i13 = -59652323;
        while (i9 < length) {
            int digit = Character.digit((int) str.charAt(i9), i8);
            if (digit < 0) {
                return null;
            }
            if ((i11 < i13 && (i13 != -59652323 || i11 < (i13 = i12 / i8))) || (i10 = i11 * i8) < i12 + digit) {
                return null;
            }
            i11 = i10 - digit;
            i9++;
        }
        return z8 ? Integer.valueOf(i11) : Integer.valueOf(-i11);
    }

    /* renamed from: L0 */
    public static Integer m12394L0(String str) {
        AbstractC5444k.m9028h(str, "<this>");
        return m12393K0(10, str);
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0042  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0074  */
    /* renamed from: M0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Long m12395M0(String str) {
        boolean z8;
        AbstractC5444k.m9028h(str, "<this>");
        AbstractC3487a.m6356w(10);
        int length = str.length();
        if (length == 0) {
            return null;
        }
        int i8 = 0;
        char charAt = str.charAt(0);
        long j8 = -9223372036854775807L;
        if (AbstractC5444k.m9029i(charAt, 48) < 0) {
            z8 = true;
            if (length == 1) {
                return null;
            }
            if (charAt != '+') {
                if (charAt != '-') {
                    return null;
                }
                j8 = Long.MIN_VALUE;
                i8 = 1;
                long j9 = 0;
                long j10 = -256204778801521550L;
                while (i8 < length) {
                    int digit = Character.digit((int) str.charAt(i8), 10);
                    if (digit < 0) {
                        return null;
                    }
                    if (j9 < j10) {
                        if (j10 != -256204778801521550L) {
                            return null;
                        }
                        j10 = j8 / 10;
                        if (j9 < j10) {
                            return null;
                        }
                    }
                    long j11 = j9 * 10;
                    long j12 = digit;
                    if (j11 < j8 + j12) {
                        return null;
                    }
                    j9 = j11 - j12;
                    i8++;
                }
                return !z8 ? Long.valueOf(j9) : Long.valueOf(-j9);
            }
            i8 = 1;
        }
        z8 = false;
        long j92 = 0;
        long j102 = -256204778801521550L;
        while (i8 < length) {
        }
        if (!z8) {
        }
    }

    /* renamed from: y0 */
    public static String m12396y0(char[] cArr, int i8, int i9) {
        AbstractC5779a.m9593k(i8, i9, cArr.length);
        return new String(cArr, i8, i9 - i8);
    }

    /* renamed from: z0 */
    public static String m12397z0(byte[] bArr) {
        AbstractC5444k.m9028h(bArr, "<this>");
        return new String(bArr, AbstractC7034a.f28352a);
    }
}
