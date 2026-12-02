package p321k6;

import com.google.android.gms.internal.cast.AbstractC6569A;
import java.math.RoundingMode;

/* renamed from: k6.c */
/* loaded from: classes3.dex */
public abstract class AbstractC9475c {

    /* renamed from: a */
    public static final /* synthetic */ int f40000a = 0;

    static {
        Math.log(2.0d);
    }

    /* renamed from: a */
    public static boolean m15725a(double d8) {
        if (AbstractC6569A.m11637P(d8)) {
            return d8 == 0.0d || 52 - Long.numberOfTrailingZeros(AbstractC6569A.m11636O(d8)) <= Math.getExponent(d8);
        }
        return false;
    }

    /* renamed from: b */
    public static boolean m15726b(double d8) {
        if (d8 > 0.0d && AbstractC6569A.m11637P(d8)) {
            long m11636O = AbstractC6569A.m11636O(d8);
            if ((m11636O & (m11636O - 1)) == 0) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:30:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:32:? A[RETURN, SYNTHETIC] */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static int m15727c(double d8) {
        boolean m15726b;
        RoundingMode roundingMode = RoundingMode.CEILING;
        if (!(d8 > 0.0d && AbstractC6569A.m11637P(d8))) {
            throw new IllegalArgumentException("x must be positive and finite");
        }
        int exponent = Math.getExponent(d8);
        if (Math.getExponent(d8) < -1022) {
            return m15727c(d8 * 4.503599627370496E15d) - 52;
        }
        switch (AbstractC9474b.f39999a[roundingMode.ordinal()]) {
            case 1:
                if (!m15726b(d8)) {
                    throw new ArithmeticException("mode was UNNECESSARY, but rounding was necessary");
                }
                return !r3 ? exponent + 1 : exponent;
            case 2:
                if (!r3) {
                }
                break;
            case 3:
                r3 = !m15726b(d8);
                if (!r3) {
                }
                break;
            case 4:
                r3 = exponent < 0;
                m15726b = m15726b(d8);
                r3 &= !m15726b;
                if (!r3) {
                }
                break;
            case 5:
                r3 = exponent >= 0;
                m15726b = m15726b(d8);
                r3 &= !m15726b;
                if (!r3) {
                }
                break;
            case 6:
            case 7:
            case 8:
                double longBitsToDouble = Double.longBitsToDouble((Double.doubleToRawLongBits(d8) & 4503599627370495L) | 4607182418800017408L);
                if (longBitsToDouble * longBitsToDouble > 2.0d) {
                    r3 = true;
                }
                if (!r3) {
                }
                break;
            default:
                throw new AssertionError();
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x002a, code lost:
    
        if (java.lang.Math.abs(r9 - r2) == 0.5d) goto L36;
     */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0089  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x008b  */
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static long m15728d(double d8, RoundingMode roundingMode) {
        double d9;
        long j8;
        if (!AbstractC6569A.m11637P(d8)) {
            throw new ArithmeticException("input is infinite or NaN");
        }
        switch (AbstractC9474b.f39999a[roundingMode.ordinal()]) {
            case 1:
                if (!m15725a(d8)) {
                    throw new ArithmeticException("mode was UNNECESSARY, but rounding was necessary");
                }
                d9 = d8;
                if (!((-9.223372036854776E18d) - d9 >= 1.0d) || !(d9 < 9.223372036854776E18d)) {
                    return (long) d9;
                }
                throw new ArithmeticException("rounded value is out of range for input " + d8 + " and rounding mode " + roundingMode);
            case 2:
                if (d8 < 0.0d && !m15725a(d8)) {
                    j8 = ((long) d8) - 1;
                    d9 = j8;
                    if (!(((-9.223372036854776E18d) - d9 >= 1.0d) & (d9 < 9.223372036854776E18d))) {
                    }
                }
                d9 = d8;
                if (!(((-9.223372036854776E18d) - d9 >= 1.0d) & (d9 < 9.223372036854776E18d))) {
                }
                break;
            case 3:
                if (d8 > 0.0d && !m15725a(d8)) {
                    j8 = ((long) d8) + 1;
                    d9 = j8;
                    if (!(((-9.223372036854776E18d) - d9 >= 1.0d) & (d9 < 9.223372036854776E18d))) {
                    }
                }
                d9 = d8;
                if (!(((-9.223372036854776E18d) - d9 >= 1.0d) & (d9 < 9.223372036854776E18d))) {
                }
                break;
            case 4:
                d9 = d8;
                if (!(((-9.223372036854776E18d) - d9 >= 1.0d) & (d9 < 9.223372036854776E18d))) {
                }
                break;
            case 5:
                if (!m15725a(d8)) {
                    d9 = ((long) d8) + (d8 > 0.0d ? 1 : -1);
                    if (!(((-9.223372036854776E18d) - d9 >= 1.0d) & (d9 < 9.223372036854776E18d))) {
                    }
                }
                d9 = d8;
                if (!(((-9.223372036854776E18d) - d9 >= 1.0d) & (d9 < 9.223372036854776E18d))) {
                }
                break;
            case 6:
                d9 = Math.rint(d8);
                if (!(((-9.223372036854776E18d) - d9 >= 1.0d) & (d9 < 9.223372036854776E18d))) {
                }
                break;
            case 7:
                d9 = Math.rint(d8);
                if (Math.abs(d8 - d9) == 0.5d) {
                    d9 = Math.copySign(0.5d, d8) + d8;
                }
                if (!(((-9.223372036854776E18d) - d9 >= 1.0d) & (d9 < 9.223372036854776E18d))) {
                }
                break;
            case 8:
                d9 = Math.rint(d8);
                break;
            default:
                throw new AssertionError();
        }
    }
}
