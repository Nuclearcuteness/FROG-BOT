package p304j$.time.format;

import java.math.BigInteger;
import p304j$.time.C8388b;
import p304j$.time.temporal.InterfaceC8490o;

/* renamed from: j$.time.format.j */
/* loaded from: classes2.dex */
public class C8445j implements InterfaceC8440e {

    /* renamed from: f */
    public static final long[] f36211f = {0, 10, 100, 1000, 10000, 100000, 1000000, 10000000, 100000000, 1000000000, 10000000000L};

    /* renamed from: a */
    public final InterfaceC8490o f36212a;

    /* renamed from: b */
    public final int f36213b;

    /* renamed from: c */
    public final int f36214c;

    /* renamed from: d */
    public final EnumC8434G f36215d;

    /* renamed from: e */
    public final int f36216e;

    /* renamed from: a */
    public long mo14296a(C8461z c8461z, long j8) {
        return j8;
    }

    public C8445j(InterfaceC8490o interfaceC8490o, int i8, int i9, EnumC8434G enumC8434G) {
        this.f36212a = interfaceC8490o;
        this.f36213b = i8;
        this.f36214c = i9;
        this.f36215d = enumC8434G;
        this.f36216e = 0;
    }

    public C8445j(InterfaceC8490o interfaceC8490o, int i8, int i9, EnumC8434G enumC8434G, int i10) {
        this.f36212a = interfaceC8490o;
        this.f36213b = i8;
        this.f36214c = i9;
        this.f36215d = enumC8434G;
        this.f36216e = i10;
    }

    /* renamed from: d */
    public C8445j mo14291d() {
        if (this.f36216e == -1) {
            return this;
        }
        return new C8445j(this.f36212a, this.f36213b, this.f36214c, this.f36215d, -1);
    }

    /* renamed from: e */
    public C8445j mo14292e(int i8) {
        int i9 = this.f36216e + i8;
        return new C8445j(this.f36212a, this.f36213b, this.f36214c, this.f36215d, i9);
    }

    @Override // p304j$.time.format.InterfaceC8440e
    /* renamed from: o */
    public boolean mo14288o(C8461z c8461z, StringBuilder sb) {
        InterfaceC8490o interfaceC8490o = this.f36212a;
        Long m14337a = c8461z.m14337a(interfaceC8490o);
        if (m14337a == null) {
            return false;
        }
        long mo14296a = mo14296a(c8461z, m14337a.longValue());
        C8431D c8431d = c8461z.f36273b.f36177c;
        String l8 = mo14296a == Long.MIN_VALUE ? "9223372036854775808" : Long.toString(Math.abs(mo14296a));
        int length = l8.length();
        int i8 = this.f36214c;
        if (length > i8) {
            throw new C8388b("Field " + interfaceC8490o + " cannot be printed as the value " + mo14296a + " exceeds the maximum print width of " + i8);
        }
        c8431d.getClass();
        int i9 = this.f36213b;
        EnumC8434G enumC8434G = this.f36215d;
        if (mo14296a >= 0) {
            int i10 = AbstractC8437b.f36202a[enumC8434G.ordinal()];
            if (i10 != 1) {
                if (i10 == 2) {
                    sb.append('+');
                }
            } else if (i9 < 19 && mo14296a >= f36211f[i9]) {
                sb.append('+');
            }
        } else {
            int i11 = AbstractC8437b.f36202a[enumC8434G.ordinal()];
            if (i11 == 1 || i11 == 2 || i11 == 3) {
                sb.append('-');
            } else if (i11 == 4) {
                throw new C8388b("Field " + interfaceC8490o + " cannot be printed as the value " + mo14296a + " cannot be negative according to the SignStyle");
            }
        }
        for (int i12 = 0; i12 < i9 - l8.length(); i12++) {
            sb.append('0');
        }
        sb.append(l8);
        return true;
    }

    /* renamed from: b */
    public boolean mo14290b(C8458w c8458w) {
        int i8 = this.f36216e;
        if (i8 != -1) {
            return i8 > 0 && this.f36213b == this.f36214c && this.f36215d == EnumC8434G.NOT_NEGATIVE;
        }
        return true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:59:0x0135, code lost:
    
        r5 = r8;
        r2 = r20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:89:0x0175, code lost:
    
        if (r6 <= r11) goto L99;
     */
    /* JADX WARN: Removed duplicated region for block: B:71:0x017e  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0199  */
    @Override // p304j$.time.format.InterfaceC8440e
    /* renamed from: q */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public int mo14289q(C8458w c8458w, CharSequence charSequence, int i8) {
        int i9;
        boolean z8;
        boolean z9;
        BigInteger bigInteger;
        boolean z10;
        boolean z11;
        int i10;
        long j8;
        DateTimeFormatter dateTimeFormatter;
        boolean z12;
        int length = charSequence.length();
        if (i8 == length) {
            return ~i8;
        }
        char charAt = charSequence.charAt(i8);
        c8458w.f36263a.f36177c.getClass();
        DateTimeFormatter dateTimeFormatter2 = c8458w.f36263a;
        int i11 = this.f36214c;
        EnumC8434G enumC8434G = this.f36215d;
        int i12 = this.f36213b;
        int i13 = 0;
        if (charAt == '+') {
            boolean z13 = c8458w.f36265c;
            boolean z14 = i12 == i11;
            int ordinal = enumC8434G.ordinal();
            if (ordinal == 0 ? z13 : !(ordinal == 1 || ordinal == 4 || (!z13 && !z14))) {
                return ~i8;
            }
            i9 = i8 + 1;
            z8 = false;
            z9 = true;
        } else {
            dateTimeFormatter2.f36177c.getClass();
            if (charAt == '-') {
                boolean z15 = c8458w.f36265c;
                boolean z16 = i12 == i11;
                int ordinal2 = enumC8434G.ordinal();
                if (ordinal2 != 0 && ordinal2 != 1 && ordinal2 != 4 && (z15 || z16)) {
                    return ~i8;
                }
                i9 = i8 + 1;
                z8 = true;
            } else {
                if (enumC8434G == EnumC8434G.ALWAYS && c8458w.f36265c) {
                    return ~i8;
                }
                i9 = i8;
                z8 = false;
            }
            z9 = false;
        }
        int i14 = (c8458w.f36265c || mo14290b(c8458w)) ? i12 : 1;
        int i15 = i9 + i14;
        if (i15 > length) {
            return ~i9;
        }
        if (!c8458w.f36265c && !mo14290b(c8458w)) {
            i11 = 9;
        }
        int i16 = this.f36216e;
        int max = Math.max(i16, 0) + i11;
        while (true) {
            bigInteger = null;
            if (i13 >= 2) {
                z10 = z8;
                z11 = z9;
                i10 = i9;
                j8 = 0;
                break;
            }
            int min = Math.min(i9 + max, length);
            int i17 = i9;
            long j9 = 0;
            while (true) {
                if (i17 >= min) {
                    z10 = z8;
                    break;
                }
                int i18 = i17 + 1;
                char charAt2 = charSequence.charAt(i17);
                dateTimeFormatter2.f36177c.getClass();
                int i19 = charAt2 - '0';
                z10 = z8;
                if (i19 < 0 || i19 > 9) {
                    i19 = -1;
                }
                if (i19 >= 0) {
                    if (i18 - i9 > 18) {
                        if (bigInteger == null) {
                            bigInteger = BigInteger.valueOf(j9);
                        }
                        dateTimeFormatter = dateTimeFormatter2;
                        z12 = z9;
                        bigInteger = bigInteger.multiply(BigInteger.TEN).add(BigInteger.valueOf(i19));
                    } else {
                        dateTimeFormatter = dateTimeFormatter2;
                        z12 = z9;
                        j9 = (j9 * 10) + i19;
                    }
                    i17 = i18;
                    z8 = z10;
                    dateTimeFormatter2 = dateTimeFormatter;
                    z9 = z12;
                } else if (i17 < i15) {
                    return ~i9;
                }
            }
            DateTimeFormatter dateTimeFormatter3 = dateTimeFormatter2;
            z11 = z9;
            if (i16 <= 0 || i13 != 0) {
                break;
            }
            i13++;
            max = Math.max(i14, (i17 - i9) - i16);
            z8 = z10;
            dateTimeFormatter2 = dateTimeFormatter3;
            z9 = z11;
        }
        BigInteger bigInteger2 = bigInteger;
        if (z10) {
            if (bigInteger2 == null) {
                if (j8 != 0 || !c8458w.f36265c) {
                    j8 = -j8;
                    if (bigInteger2 == null) {
                    }
                }
                return ~(i9 - 1);
            }
            if (!bigInteger2.equals(BigInteger.ZERO) || !c8458w.f36265c) {
                bigInteger2 = bigInteger2.negate();
                if (bigInteger2 == null) {
                    return mo14297c(c8458w, j8, i9, i10);
                }
                if (bigInteger2.bitLength() > 63) {
                    bigInteger2 = bigInteger2.divide(BigInteger.TEN);
                    i10--;
                }
                return mo14297c(c8458w, bigInteger2.longValue(), i9, i10);
            }
            return ~(i9 - 1);
        }
        if (enumC8434G == EnumC8434G.EXCEEDS_PAD && c8458w.f36265c) {
            int i20 = i10 - i9;
            if (!z11) {
                if (i20 > i12) {
                    return ~i9;
                }
            }
        }
        if (bigInteger2 == null) {
        }
    }

    /* renamed from: c */
    public int mo14297c(C8458w c8458w, long j8, int i8, int i9) {
        return c8458w.m14335g(this.f36212a, j8, i8, i9);
    }

    public String toString() {
        int i8 = this.f36214c;
        InterfaceC8490o interfaceC8490o = this.f36212a;
        EnumC8434G enumC8434G = this.f36215d;
        int i9 = this.f36213b;
        if (i9 == 1 && i8 == 19 && enumC8434G == EnumC8434G.NORMAL) {
            return "Value(" + interfaceC8490o + ")";
        }
        if (i9 == i8 && enumC8434G == EnumC8434G.NOT_NEGATIVE) {
            return "Value(" + interfaceC8490o + "," + i9 + ")";
        }
        return "Value(" + interfaceC8490o + "," + i9 + "," + i8 + "," + enumC8434G + ")";
    }
}
