package p266e7;

import p195W6.AbstractC5444k;
import p213Y6.AbstractC5779a;
import p349o.AbstractC10303E;

/* renamed from: e7.e */
/* loaded from: classes3.dex */
public abstract class AbstractC7038e {

    /* renamed from: a */
    public static final int[] f28366a;

    /* renamed from: b */
    public static final long[] f28367b;

    static {
        int[] iArr = new int[256];
        int i8 = 0;
        for (int i9 = 0; i9 < 256; i9++) {
            iArr[i9] = "0123456789abcdef".charAt(i9 & 15) | ("0123456789abcdef".charAt(i9 >> 4) << '\b');
        }
        f28366a = iArr;
        int[] iArr2 = new int[256];
        for (int i10 = 0; i10 < 256; i10++) {
            iArr2[i10] = "0123456789ABCDEF".charAt(i10 & 15) | ("0123456789ABCDEF".charAt(i10 >> 4) << '\b');
        }
        int[] iArr3 = new int[256];
        for (int i11 = 0; i11 < 256; i11++) {
            iArr3[i11] = -1;
        }
        int i12 = 0;
        int i13 = 0;
        while (i12 < "0123456789abcdef".length()) {
            iArr3["0123456789abcdef".charAt(i12)] = i13;
            i12++;
            i13++;
        }
        int i14 = 0;
        int i15 = 0;
        while (i14 < "0123456789ABCDEF".length()) {
            iArr3["0123456789ABCDEF".charAt(i14)] = i15;
            i14++;
            i15++;
        }
        long[] jArr = new long[256];
        for (int i16 = 0; i16 < 256; i16++) {
            jArr[i16] = -1;
        }
        int i17 = 0;
        int i18 = 0;
        while (i17 < "0123456789abcdef".length()) {
            jArr["0123456789abcdef".charAt(i17)] = i18;
            i17++;
            i18++;
        }
        int i19 = 0;
        while (i8 < "0123456789ABCDEF".length()) {
            jArr["0123456789ABCDEF".charAt(i8)] = i19;
            i8++;
            i19++;
        }
        f28367b = jArr;
    }

    /* renamed from: a */
    public static final void m12311a(int i8, int i9, String str) {
        int i10 = i9 - i8;
        if (i10 < 1) {
            String substring = str.substring(i8, i9);
            AbstractC5444k.m9027g(substring, "substring(...)");
            throw new NumberFormatException("Expected at least 1 hexadecimal digits at index " + i8 + ", but was \"" + substring + "\" of length " + i10);
        }
        if (i10 > 16) {
            int i11 = (i10 + i8) - 16;
            while (i8 < i11) {
                if (str.charAt(i8) != '0') {
                    StringBuilder m16470x = AbstractC10303E.m16470x("Expected the hexadecimal digit '0' at index ", i8, ", but was '");
                    m16470x.append(str.charAt(i8));
                    m16470x.append("'.\nThe result won't fit the type being parsed.");
                    throw new NumberFormatException(m16470x.toString());
                }
                i8++;
            }
        }
    }

    /* renamed from: b */
    public static long m12312b(int i8, int i9, String str) {
        C7041h c7041h = C7041h.f28371d;
        AbstractC5444k.m9028h(c7041h, "format");
        AbstractC5779a.m9593k(i8, i9, str.length());
        if (c7041h.f28374c.f28370a) {
            m12311a(i8, i9, str);
            return m12313c(i8, i9, str);
        }
        if (i9 - i8 > 0) {
            m12311a(i8, i9, str);
            return m12313c(i8, i9, str);
        }
        String substring = str.substring(i8, i9);
        AbstractC5444k.m9027g(substring, "substring(...)");
        throw new NumberFormatException("Expected a hexadecimal number with prefix \"\" and suffix \"\", but was ".concat(substring));
    }

    /* renamed from: c */
    public static final long m12313c(int i8, int i9, String str) {
        long j8 = 0;
        while (i8 < i9) {
            long j9 = j8 << 4;
            char charAt = str.charAt(i8);
            if ((charAt >>> '\b') == 0) {
                long j10 = f28367b[charAt];
                if (j10 >= 0) {
                    j8 = j9 | j10;
                    i8++;
                }
            }
            StringBuilder m16470x = AbstractC10303E.m16470x("Expected a hexadecimal digit at index ", i8, ", but was ");
            m16470x.append(str.charAt(i8));
            throw new NumberFormatException(m16470x.toString());
        }
        return j8;
    }
}
