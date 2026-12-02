package p266e7;

import p195W6.AbstractC5444k;

/* renamed from: e7.v */
/* loaded from: classes.dex */
public abstract class AbstractC7055v extends AbstractC7054u {
    /* JADX WARN: Removed duplicated region for block: B:100:0x0142  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x0130  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00c9  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x012d  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0138  */
    /* renamed from: v0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final boolean m12380v0(String str) {
        boolean z8;
        boolean z9;
        int charAt;
        int i8;
        boolean z10;
        boolean z11;
        int length = str.length() - 1;
        int i9 = 0;
        while (i9 <= length && str.charAt(i9) <= ' ') {
            i9++;
        }
        if (i9 > length) {
            return false;
        }
        while (length > i9 && str.charAt(length) <= ' ') {
            length--;
        }
        if (str.charAt(i9) == '+' || str.charAt(i9) == '-') {
            i9++;
        }
        if (i9 > length) {
            return false;
        }
        if (str.charAt(i9) == '0') {
            int i10 = i9 + 1;
            if (i10 > length) {
                return true;
            }
            if ((str.charAt(i10) | ' ') == 120) {
                int i11 = i9 + 2;
                int i12 = i11;
                while (true) {
                    if (i12 > length) {
                        z8 = true;
                        break;
                    }
                    z8 = true;
                    if (((str.charAt(i12) - '0') & 65535) >= 10 && (((r15 | ' ') - 97) & 65535) >= 6) {
                        break;
                    }
                    i12++;
                }
                boolean z12 = i11 != i12;
                if (i12 > length) {
                    i9 = -1;
                } else {
                    if (str.charAt(i12) == '.') {
                        int i13 = i12 + 1;
                        int i14 = i13;
                        while (i14 <= length) {
                            if (((str.charAt(i14) - '0') & 65535) >= 10 && (((r15 | ' ') - 97) & 65535) >= 6) {
                                break;
                            }
                            i14++;
                        }
                        z11 = i13 != i14;
                        i12 = i14;
                    } else {
                        z11 = false;
                    }
                    i9 = (z12 || z11) ? i12 : -1;
                }
                if (i9 == -1 || i9 > length) {
                    return false;
                }
                z9 = true;
                if (!z9) {
                    int i15 = i9;
                    while (i15 <= length && ((str.charAt(i15) - '0') & 65535) < 10) {
                        i15++;
                    }
                    boolean z13 = i9 != i15;
                    if (i15 > length) {
                        i9 = i15;
                    } else {
                        if (str.charAt(i15) == '.') {
                            int i16 = i15 + 1;
                            i8 = i16;
                            while (i8 <= length && ((str.charAt(i8) - '0') & 65535) < 10) {
                                i8++;
                            }
                            if (i16 != i8) {
                                z10 = true;
                                if (!z13 || z10) {
                                    i9 = i8;
                                } else {
                                    String str2 = length == i8 + 2 ? "NaN" : length == i8 + 7 ? "Infinity" : null;
                                    i9 = (str2 != null && AbstractC7049p.m12349X0(str, str2, i8, false) == i8) ? length + 1 : -1;
                                }
                            }
                        } else {
                            i8 = i15;
                        }
                        z10 = false;
                        if (z13) {
                        }
                        i9 = i8;
                    }
                    if (i9 == -1) {
                        return false;
                    }
                    if (i9 > length) {
                        return z8;
                    }
                }
                int i17 = i9 + 1;
                charAt = str.charAt(i9) | ' ';
                if (charAt == (!z9 ? 112 : 101)) {
                    if (z9 || (!(charAt == 102 || charAt == 100) || i17 <= length)) {
                        return false;
                    }
                    return z8;
                }
                if (i17 > length) {
                    return false;
                }
                if ((str.charAt(i17) == '+' || str.charAt(i17) == '-') && (i17 = i9 + 2) > length) {
                    return false;
                }
                while (i17 <= length && ((str.charAt(i17) - '0') & 65535) < 10) {
                    i17++;
                }
                if (i17 > length) {
                    return z8;
                }
                if (i17 != length) {
                    return false;
                }
                int charAt2 = str.charAt(i17) | ' ';
                if (charAt2 == 102 || charAt2 == 100) {
                    return z8;
                }
                return false;
            }
        }
        z8 = true;
        z9 = false;
        if (!z9) {
        }
        int i172 = i9 + 1;
        charAt = str.charAt(i9) | ' ';
        if (charAt == (!z9 ? 112 : 101)) {
        }
    }

    /* renamed from: w0 */
    public static Double m12381w0(String str) {
        AbstractC5444k.m9028h(str, "<this>");
        try {
            if (m12380v0(str)) {
                return Double.valueOf(Double.parseDouble(str));
            }
        } catch (NumberFormatException unused) {
        }
        return null;
    }

    /* renamed from: x0 */
    public static Float m12382x0(String str) {
        AbstractC5444k.m9028h(str, "<this>");
        try {
            if (m12380v0(str)) {
                return Float.valueOf(Float.parseFloat(str));
            }
        } catch (NumberFormatException unused) {
        }
        return null;
    }
}
