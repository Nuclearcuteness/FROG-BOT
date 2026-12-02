package p144Q7;

import p136P7.C3570F;
import p136P7.C3588j;
import p136P7.C3604z;
import p195W6.AbstractC5444k;
import p266e7.AbstractC7034a;

/* renamed from: Q7.a */
/* loaded from: classes.dex */
public abstract class AbstractC3705a {

    /* renamed from: a */
    public static final byte[] f13431a;

    static {
        byte[] bytes = "0123456789abcdef".getBytes(AbstractC7034a.f28352a);
        AbstractC5444k.m9027g(bytes, "getBytes(...)");
        f13431a = bytes;
    }

    /* renamed from: a */
    public static final String m6870a(C3588j c3588j, long j8) {
        AbstractC5444k.m9028h(c3588j, "<this>");
        if (j8 > 0) {
            long j9 = j8 - 1;
            if (c3588j.m6669l(j9) == 13) {
                String m6649R = c3588j.m6649R(j9, AbstractC7034a.f28352a);
                c3588j.m6650S(2L);
                return m6649R;
            }
        }
        String m6649R2 = c3588j.m6649R(j8, AbstractC7034a.f28352a);
        c3588j.m6650S(1L);
        return m6649R2;
    }

    /* renamed from: b */
    public static final int m6871b(C3588j c3588j, C3604z c3604z, boolean z8) {
        int i8;
        byte[] bArr;
        int i9;
        int i10;
        C3570F c3570f;
        byte[] bArr2;
        int i11;
        AbstractC5444k.m9028h(c3588j, "<this>");
        AbstractC5444k.m9028h(c3604z, "options");
        C3570F c3570f2 = c3588j.f12990m;
        if (c3570f2 == null) {
            return z8 ? -2 : -1;
        }
        int i12 = c3570f2.f12945b;
        int i13 = c3570f2.f12946c;
        byte[] bArr3 = c3570f2.f12944a;
        C3570F c3570f3 = c3570f2;
        int i14 = 0;
        int i15 = -1;
        loop0: while (true) {
            int i16 = i14 + 1;
            int[] iArr = c3604z.f13026n;
            int i17 = iArr[i14];
            int i18 = i14 + 2;
            int i19 = iArr[i16];
            if (i19 != -1) {
                i15 = i19;
            }
            if (c3570f3 == null) {
                break;
            }
            if (i17 >= 0) {
                int i20 = i12 + 1;
                int i21 = bArr3[i12] & 255;
                int i22 = i18 + i17;
                while (i18 != i22) {
                    if (i21 == iArr[i18]) {
                        i8 = iArr[i18 + i17];
                        if (i20 == i13) {
                            c3570f3 = c3570f3.f12949f;
                            AbstractC5444k.m9025e(c3570f3);
                            i10 = c3570f3.f12945b;
                            i9 = c3570f3.f12946c;
                            bArr = c3570f3.f12944a;
                            if (c3570f3 == c3570f2) {
                                c3570f3 = null;
                            }
                        } else {
                            bArr = bArr3;
                            i9 = i13;
                            i10 = i20;
                        }
                        if (i8 >= 0) {
                            return i8;
                        }
                        byte[] bArr4 = bArr;
                        i14 = -i8;
                        i12 = i10;
                        i13 = i9;
                        bArr3 = bArr4;
                    } else {
                        i18++;
                    }
                }
                break loop0;
            }
            int i23 = (i17 * (-1)) + i18;
            while (true) {
                int i24 = i12 + 1;
                int i25 = i18 + 1;
                if ((bArr3[i12] & 255) != iArr[i18]) {
                    break loop0;
                }
                boolean z9 = i25 == i23;
                if (i24 == i13) {
                    AbstractC5444k.m9025e(c3570f3);
                    C3570F c3570f4 = c3570f3.f12949f;
                    AbstractC5444k.m9025e(c3570f4);
                    i11 = c3570f4.f12945b;
                    int i26 = c3570f4.f12946c;
                    bArr2 = c3570f4.f12944a;
                    if (c3570f4 != c3570f2) {
                        c3570f = c3570f4;
                        i13 = i26;
                    } else {
                        if (!z9) {
                            break loop0;
                        }
                        i13 = i26;
                        c3570f = null;
                    }
                } else {
                    c3570f = c3570f3;
                    bArr2 = bArr3;
                    i11 = i24;
                }
                if (z9) {
                    i8 = iArr[i25];
                    int i27 = i11;
                    i9 = i13;
                    i10 = i27;
                    byte[] bArr5 = bArr2;
                    c3570f3 = c3570f;
                    bArr = bArr5;
                    break;
                }
                i12 = i11;
                bArr3 = bArr2;
                c3570f3 = c3570f;
                i18 = i25;
            }
        }
        if (z8) {
            return -2;
        }
        return i15;
    }
}
