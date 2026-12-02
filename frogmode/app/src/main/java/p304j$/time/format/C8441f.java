package p304j$.time.format;

import java.math.BigDecimal;
import java.math.BigInteger;
import java.math.RoundingMode;
import p304j$.time.temporal.C8494s;
import p304j$.time.temporal.EnumC8476a;
import p304j$.time.temporal.InterfaceC8490o;
import p304j$.util.Objects;

/* renamed from: j$.time.format.f */
/* loaded from: classes2.dex */
public final class C8441f extends C8445j {

    /* renamed from: g */
    public final boolean f36206g;

    @Override // p304j$.time.format.C8445j
    /* renamed from: b */
    public final boolean mo14290b(C8458w c8458w) {
        return c8458w.f36265c && this.f36213b == this.f36214c && !this.f36206g;
    }

    @Override // p304j$.time.format.C8445j, p304j$.time.format.InterfaceC8440e
    /* renamed from: q */
    public final int mo14289q(C8458w c8458w, CharSequence charSequence, int i8) {
        int i9 = (c8458w.f36265c || mo14290b(c8458w)) ? this.f36213b : 0;
        int i10 = (c8458w.f36265c || mo14290b(c8458w)) ? this.f36214c : 9;
        int length = charSequence.length();
        if (i8 != length) {
            DateTimeFormatter dateTimeFormatter = c8458w.f36263a;
            if (this.f36206g) {
                char charAt = charSequence.charAt(i8);
                dateTimeFormatter.f36177c.getClass();
                if (charAt == '.') {
                    i8++;
                } else if (i9 > 0) {
                    return ~i8;
                }
            }
            int i11 = i8;
            int i12 = i9 + i11;
            if (i12 > length) {
                return ~i11;
            }
            int min = Math.min(i10 + i11, length);
            int i13 = i11;
            int i14 = 0;
            while (true) {
                if (i13 >= min) {
                    break;
                }
                int i15 = i13 + 1;
                char charAt2 = charSequence.charAt(i13);
                dateTimeFormatter.f36177c.getClass();
                int i16 = charAt2 - '0';
                if (i16 < 0 || i16 > 9) {
                    i16 = -1;
                }
                if (i16 >= 0) {
                    i14 = (i14 * 10) + i16;
                    i13 = i15;
                } else if (i15 < i12) {
                    return ~i11;
                }
            }
            BigDecimal movePointLeft = new BigDecimal(i14).movePointLeft(i13 - i11);
            C8494s mo14351o = this.f36212a.mo14351o();
            BigDecimal valueOf = BigDecimal.valueOf(mo14351o.f36339a);
            return c8458w.m14335g(this.f36212a, movePointLeft.multiply(BigDecimal.valueOf(mo14351o.f36342d).subtract(valueOf).add(BigDecimal.ONE)).setScale(0, RoundingMode.FLOOR).add(valueOf).longValueExact(), i11, i13);
        }
        if (i9 > 0) {
            return ~i8;
        }
        return i8;
    }

    public C8441f(EnumC8476a enumC8476a, int i8, int i9, boolean z8) {
        this(enumC8476a, i8, i9, z8, 0);
        Objects.m14410a(enumC8476a, "field");
        C8494s c8494s = enumC8476a.f36315b;
        if (c8494s.f36339a != c8494s.f36340b || c8494s.f36341c != c8494s.f36342d) {
            throw new IllegalArgumentException("Field must have a fixed set of values: " + enumC8476a);
        }
        if (i8 < 0 || i8 > 9) {
            throw new IllegalArgumentException("Minimum width must be from 0 to 9 inclusive but was " + i8);
        }
        if (i9 < 1 || i9 > 9) {
            throw new IllegalArgumentException("Maximum width must be from 1 to 9 inclusive but was " + i9);
        }
        if (i9 >= i8) {
            return;
        }
        throw new IllegalArgumentException("Maximum width must exceed or equal the minimum width but " + i9 + " < " + i8);
    }

    public C8441f(InterfaceC8490o interfaceC8490o, int i8, int i9, boolean z8, int i10) {
        super(interfaceC8490o, i8, i9, EnumC8434G.NOT_NEGATIVE, i10);
        this.f36206g = z8;
    }

    @Override // p304j$.time.format.C8445j
    /* renamed from: d */
    public final C8445j mo14291d() {
        if (this.f36216e == -1) {
            return this;
        }
        return new C8441f(this.f36212a, this.f36213b, this.f36214c, this.f36206g, -1);
    }

    @Override // p304j$.time.format.C8445j
    /* renamed from: e */
    public final C8445j mo14292e(int i8) {
        return new C8441f(this.f36212a, this.f36213b, this.f36214c, this.f36206g, this.f36216e + i8);
    }

    @Override // p304j$.time.format.C8445j, p304j$.time.format.InterfaceC8440e
    /* renamed from: o */
    public final boolean mo14288o(C8461z c8461z, StringBuilder sb) {
        InterfaceC8490o interfaceC8490o = this.f36212a;
        Long m14337a = c8461z.m14337a(interfaceC8490o);
        if (m14337a == null) {
            return false;
        }
        C8431D c8431d = c8461z.f36273b.f36177c;
        long longValue = m14337a.longValue();
        C8494s mo14351o = interfaceC8490o.mo14351o();
        mo14351o.m14369b(longValue, interfaceC8490o);
        BigDecimal valueOf = BigDecimal.valueOf(mo14351o.f36339a);
        BigDecimal add = BigDecimal.valueOf(mo14351o.f36342d).subtract(valueOf).add(BigDecimal.ONE);
        BigDecimal subtract = BigDecimal.valueOf(longValue).subtract(valueOf);
        RoundingMode roundingMode = RoundingMode.FLOOR;
        BigDecimal divide = subtract.divide(add, 9, roundingMode);
        BigDecimal bigDecimal = BigDecimal.ZERO;
        if (divide.compareTo(bigDecimal) != 0) {
            bigDecimal = divide.signum() == 0 ? new BigDecimal(BigInteger.ZERO, 0) : divide.stripTrailingZeros();
        }
        int scale = bigDecimal.scale();
        boolean z8 = this.f36206g;
        int i8 = this.f36213b;
        if (scale != 0) {
            String substring = bigDecimal.setScale(Math.min(Math.max(bigDecimal.scale(), i8), this.f36214c), roundingMode).toPlainString().substring(2);
            c8431d.getClass();
            if (z8) {
                sb.append('.');
            }
            sb.append(substring);
            return true;
        }
        if (i8 <= 0) {
            return true;
        }
        if (z8) {
            c8431d.getClass();
            sb.append('.');
        }
        for (int i9 = 0; i9 < i8; i9++) {
            c8431d.getClass();
            sb.append('0');
        }
        return true;
    }

    @Override // p304j$.time.format.C8445j
    public final String toString() {
        return "Fraction(" + this.f36212a + "," + this.f36213b + "," + this.f36214c + (this.f36206g ? ",DecimalPoint" : "") + ")";
    }
}
