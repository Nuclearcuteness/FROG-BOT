package p304j$.time.format;

import java.util.Locale;
import p304j$.com.android.tools.p305r8.AbstractC8385a;
import p304j$.time.LocalDate;
import p304j$.time.LocalDateTime;
import p304j$.time.LocalTime;
import p304j$.time.ZoneOffset;
import p304j$.time.temporal.EnumC8476a;
import p304j$.time.temporal.TemporalAccessor;

/* renamed from: j$.time.format.g */
/* loaded from: classes2.dex */
public final class C8442g implements InterfaceC8440e {
    @Override // p304j$.time.format.InterfaceC8440e
    /* renamed from: o */
    public final boolean mo14288o(C8461z c8461z, StringBuilder sb) {
        Long m14337a = c8461z.m14337a(EnumC8476a.INSTANT_SECONDS);
        EnumC8476a enumC8476a = EnumC8476a.NANO_OF_SECOND;
        TemporalAccessor temporalAccessor = c8461z.f36272a;
        Long valueOf = temporalAccessor.mo14078g(enumC8476a) ? Long.valueOf(temporalAccessor.mo14082x(enumC8476a)) : null;
        int i8 = 0;
        if (m14337a == null) {
            return false;
        }
        long longValue = m14337a.longValue();
        int m14368a = enumC8476a.f36315b.m14368a(valueOf != null ? valueOf.longValue() : 0L, enumC8476a);
        if (longValue >= -62167219200L) {
            long j8 = longValue - 253402300800L;
            long m14034T = AbstractC8385a.m14034T(j8, 315569520000L) + 1;
            LocalDateTime m14124W = LocalDateTime.m14124W(AbstractC8385a.m14033S(j8, 315569520000L) - 62167219200L, 0, ZoneOffset.UTC);
            if (m14034T > 0) {
                sb.append('+');
                sb.append(m14034T);
            }
            sb.append(m14124W);
            if (m14124W.f36066b.f36073c == 0) {
                sb.append(":00");
            }
        } else {
            long j9 = longValue + 62167219200L;
            long j10 = j9 / 315569520000L;
            long j11 = j9 % 315569520000L;
            LocalDateTime m14124W2 = LocalDateTime.m14124W(j11 - 62167219200L, 0, ZoneOffset.UTC);
            int length = sb.length();
            sb.append(m14124W2);
            if (m14124W2.f36066b.f36073c == 0) {
                sb.append(":00");
            }
            if (j10 < 0) {
                if (m14124W2.f36065a.getYear() == -10000) {
                    sb.replace(length, length + 2, Long.toString(j10 - 1));
                } else if (j11 == 0) {
                    sb.insert(length, j10);
                } else {
                    sb.insert(length + 1, Math.abs(j10));
                }
            }
        }
        if (m14368a > 0) {
            sb.append('.');
            int i9 = 100000000;
            while (true) {
                if (m14368a <= 0 && i8 % 3 == 0 && i8 >= -2) {
                    break;
                }
                int i10 = m14368a / i9;
                sb.append((char) (i10 + 48));
                m14368a -= i10 * i9;
                i9 /= 10;
                i8++;
            }
        }
        sb.append('Z');
        return true;
    }

    @Override // p304j$.time.format.InterfaceC8440e
    /* renamed from: q */
    public final int mo14289q(C8458w c8458w, CharSequence charSequence, int i8) {
        C8457v c8457v = new C8457v();
        c8457v.m14311a(DateTimeFormatter.f36171g);
        c8457v.m14314d('T');
        EnumC8476a enumC8476a = EnumC8476a.HOUR_OF_DAY;
        c8457v.m14323m(enumC8476a, 2);
        c8457v.m14314d(':');
        EnumC8476a enumC8476a2 = EnumC8476a.MINUTE_OF_HOUR;
        c8457v.m14323m(enumC8476a2, 2);
        c8457v.m14314d(':');
        EnumC8476a enumC8476a3 = EnumC8476a.SECOND_OF_MINUTE;
        c8457v.m14323m(enumC8476a3, 2);
        EnumC8476a enumC8476a4 = EnumC8476a.NANO_OF_SECOND;
        int i9 = 1;
        c8457v.m14312b(enumC8476a4, 0, 9, true);
        c8457v.m14314d('Z');
        C8439d m14279c = c8457v.m14328r(Locale.getDefault(), EnumC8433F.SMART, null).m14279c();
        C8458w c8458w2 = new C8458w(c8458w.f36263a);
        c8458w2.f36264b = c8458w.f36264b;
        c8458w2.f36265c = c8458w.f36265c;
        int mo14289q = m14279c.mo14289q(c8458w2, charSequence, i8);
        if (mo14289q < 0) {
            return mo14289q;
        }
        long longValue = c8458w2.m14333e(EnumC8476a.YEAR).longValue();
        int intValue = c8458w2.m14333e(EnumC8476a.MONTH_OF_YEAR).intValue();
        int intValue2 = c8458w2.m14333e(EnumC8476a.DAY_OF_MONTH).intValue();
        int intValue3 = c8458w2.m14333e(enumC8476a).intValue();
        int intValue4 = c8458w2.m14333e(enumC8476a2).intValue();
        Long m14333e = c8458w2.m14333e(enumC8476a3);
        Long m14333e2 = c8458w2.m14333e(enumC8476a4);
        int intValue5 = m14333e != null ? m14333e.intValue() : 0;
        int intValue6 = m14333e2 != null ? m14333e2.intValue() : 0;
        if (intValue3 == 24 && intValue4 == 0 && intValue5 == 0 && intValue6 == 0) {
            intValue3 = 0;
        } else {
            if (intValue3 == 23 && intValue4 == 59 && intValue5 == 60) {
                c8458w.m14331c().f36184d = true;
                intValue5 = 59;
            }
            i9 = 0;
        }
        int i10 = ((int) longValue) % 10000;
        try {
            LocalDateTime localDateTime = LocalDateTime.f36063c;
            LocalDate m14100of = LocalDate.m14100of(i10, intValue, intValue2);
            LocalTime m14141W = LocalTime.m14141W(intValue3, intValue4, intValue5, 0);
            return c8458w.m14335g(enumC8476a4, intValue6, i8, c8458w.m14335g(EnumC8476a.INSTANT_SECONDS, AbstractC8385a.m14064y(new LocalDateTime(m14100of, m14141W).m14137c0(m14100of.plusDays(i9), m14141W), ZoneOffset.UTC) + AbstractC8385a.m14035U(longValue / 10000, 315569520000L), i8, mo14289q));
        } catch (RuntimeException unused) {
            return ~i8;
        }
    }

    public final String toString() {
        return "Instant()";
    }
}
