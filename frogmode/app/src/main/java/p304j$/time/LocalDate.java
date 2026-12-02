package p304j$.time;

import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import org.chromium.net.UrlRequest;
import p304j$.com.android.tools.p305r8.AbstractC8385a;
import p304j$.time.chrono.C8416r;
import p304j$.time.chrono.ChronoLocalDate;
import p304j$.time.chrono.EnumC8417s;
import p304j$.time.chrono.InterfaceC8409k;
import p304j$.time.chrono.InterfaceC8410l;
import p304j$.time.format.DateTimeFormatter;
import p304j$.time.temporal.AbstractC8491p;
import p304j$.time.temporal.C8493r;
import p304j$.time.temporal.C8494s;
import p304j$.time.temporal.ChronoUnit;
import p304j$.time.temporal.EnumC8476a;
import p304j$.time.temporal.InterfaceC8487l;
import p304j$.time.temporal.InterfaceC8489n;
import p304j$.time.temporal.InterfaceC8490o;
import p304j$.time.temporal.InterfaceC8492q;
import p304j$.time.temporal.Temporal;
import p304j$.time.temporal.TemporalAccessor;
import p304j$.time.zone.C8498b;
import p304j$.util.Objects;

/* loaded from: classes2.dex */
public final class LocalDate implements Temporal, InterfaceC8487l, ChronoLocalDate, Serializable {

    /* renamed from: d */
    public static final LocalDate f36058d = m14100of(-999999999, 1, 1);

    /* renamed from: e */
    public static final LocalDate f36059e = m14100of(999999999, 12, 31);
    private static final long serialVersionUID = 2942565459149668126L;

    /* renamed from: a */
    public final int f36060a;

    /* renamed from: b */
    public final short f36061b;

    /* renamed from: c */
    public final short f36062c;

    static {
        m14100of(1970, 1, 1);
    }

    public static LocalDate now() {
        return m14096b0(AbstractC8385a.m14039Y());
    }

    public static LocalDate now(ZoneId zoneId) {
        C8387a c8387a;
        Objects.m14410a(zoneId, "zone");
        if (zoneId == ZoneOffset.UTC) {
            c8387a = C8387a.f36095b;
        } else {
            c8387a = new C8387a(zoneId);
        }
        return m14096b0(c8387a);
    }

    /* renamed from: b0 */
    public static LocalDate m14096b0(C8387a c8387a) {
        Objects.m14410a(c8387a, "clock");
        Instant ofEpochMilli = Instant.ofEpochMilli(System.currentTimeMillis());
        Objects.m14410a(ofEpochMilli, "instant");
        Objects.m14410a(c8387a.f36096a, "zone");
        return m14097c0(AbstractC8385a.m14034T(ofEpochMilli.getEpochSecond() + r4.mo14179T().m14391d(ofEpochMilli).f36090b, 86400));
    }

    /* renamed from: of */
    public static LocalDate m14100of(int i8, int i9, int i10) {
        EnumC8476a.YEAR.m14349S(i8);
        EnumC8476a.MONTH_OF_YEAR.m14349S(i9);
        EnumC8476a.DAY_OF_MONTH.m14349S(i10);
        return m14094T(i8, i9, i10);
    }

    /* renamed from: d0 */
    public static LocalDate m14098d0(int i8, int i9) {
        long j8 = i8;
        EnumC8476a.YEAR.m14349S(j8);
        EnumC8476a.DAY_OF_YEAR.m14349S(i9);
        boolean mo14217Q = C8416r.f36142c.mo14217Q(j8);
        if (i9 == 366 && !mo14217Q) {
            throw new C8388b("Invalid date 'DayOfYear 366' as '" + i8 + "' is not a leap year");
        }
        Month m14156V = Month.m14156V(((i9 - 1) / 31) + 1);
        if (i9 > (m14156V.m14158T(mo14217Q) + m14156V.m14157S(mo14217Q)) - 1) {
            m14156V = Month.f36075a[((((int) 1) + 12) + m14156V.ordinal()) % 12];
        }
        return new LocalDate(i8, m14156V.getValue(), (i9 - m14156V.m14157S(mo14217Q)) + 1);
    }

    /* renamed from: c0 */
    public static LocalDate m14097c0(long j8) {
        long j9;
        EnumC8476a.EPOCH_DAY.m14349S(j8);
        long j10 = 719468 + j8;
        if (j10 < 0) {
            long j11 = ((j8 + 719469) / 146097) - 1;
            j9 = j11 * 400;
            j10 += (-j11) * 146097;
        } else {
            j9 = 0;
        }
        long j12 = ((j10 * 400) + 591) / 146097;
        long j13 = j10 - ((j12 / 400) + (((j12 / 4) + (j12 * 365)) - (j12 / 100)));
        if (j13 < 0) {
            j12--;
            j13 = j10 - ((j12 / 400) + (((j12 / 4) + (365 * j12)) - (j12 / 100)));
        }
        int i8 = (int) j13;
        int i9 = ((i8 * 5) + 2) / 153;
        int i10 = ((i9 + 2) % 12) + 1;
        int i11 = (i8 - (((i9 * 306) + 5) / 10)) + 1;
        long j14 = j12 + j9 + (i9 / 10);
        EnumC8476a enumC8476a = EnumC8476a.YEAR;
        return new LocalDate(enumC8476a.f36315b.m14368a(j14, enumC8476a), i10, i11);
    }

    /* renamed from: U */
    public static LocalDate m14095U(TemporalAccessor temporalAccessor) {
        Objects.m14410a(temporalAccessor, "temporal");
        LocalDate localDate = (LocalDate) temporalAccessor.mo14081w(AbstractC8491p.f36337f);
        if (localDate != null) {
            return localDate;
        }
        throw new C8388b("Unable to obtain LocalDate from TemporalAccessor: " + temporalAccessor + " of type " + temporalAccessor.getClass().getName());
    }

    public static LocalDate parse(CharSequence charSequence) {
        return parse(charSequence, DateTimeFormatter.f36171g);
    }

    public static LocalDate parse(CharSequence charSequence, DateTimeFormatter dateTimeFormatter) {
        Objects.m14410a(dateTimeFormatter, "formatter");
        return (LocalDate) dateTimeFormatter.m14277a(charSequence, new C8426e(1));
    }

    /* renamed from: T */
    public static LocalDate m14094T(int i8, int i9, int i10) {
        int i11 = 28;
        if (i10 > 28) {
            if (i9 != 2) {
                i11 = (i9 == 4 || i9 == 6 || i9 == 9 || i9 == 11) ? 30 : 31;
            } else if (C8416r.f36142c.mo14217Q(i8)) {
                i11 = 29;
            }
            if (i10 > i11) {
                if (i10 == 29) {
                    throw new C8388b("Invalid date 'February 29' as '" + i8 + "' is not a leap year");
                }
                throw new C8388b("Invalid date '" + Month.m14156V(i9).name() + " " + i10 + "'");
            }
        }
        return new LocalDate(i8, i9, i10);
    }

    /* renamed from: h0 */
    public static LocalDate m14099h0(int i8, int i9, int i10) {
        if (i9 == 2) {
            i10 = Math.min(i10, C8416r.f36142c.mo14217Q((long) i8) ? 29 : 28);
        } else if (i9 == 4 || i9 == 6 || i9 == 9 || i9 == 11) {
            i10 = Math.min(i10, 30);
        }
        return new LocalDate(i8, i9, i10);
    }

    public LocalDate(int i8, int i9, int i10) {
        this.f36060a = i8;
        this.f36061b = (short) i9;
        this.f36062c = (short) i10;
    }

    @Override // p304j$.time.temporal.TemporalAccessor
    /* renamed from: g */
    public final boolean mo14078g(InterfaceC8490o interfaceC8490o) {
        return AbstractC8385a.m14057r(this, interfaceC8490o);
    }

    @Override // p304j$.time.temporal.TemporalAccessor
    /* renamed from: t */
    public final C8494s mo14080t(InterfaceC8490o interfaceC8490o) {
        if (!(interfaceC8490o instanceof EnumC8476a)) {
            return interfaceC8490o.mo14356x(this);
        }
        EnumC8476a enumC8476a = (EnumC8476a) interfaceC8490o;
        if (!enumC8476a.mo14348D()) {
            throw new C8493r(AbstractC8389c.m14204a("Unsupported field: ", interfaceC8490o));
        }
        int i8 = AbstractC8462g.f36275a[enumC8476a.ordinal()];
        if (i8 == 1) {
            return C8494s.m14366f(1L, m14110Y());
        }
        if (i8 == 2) {
            return C8494s.m14366f(1L, mo14105P());
        }
        if (i8 != 3) {
            return i8 != 4 ? ((EnumC8476a) interfaceC8490o).f36315b : getYear() <= 0 ? C8494s.m14366f(1L, 1000000000L) : C8494s.m14366f(1L, 999999999L);
        }
        return C8494s.m14366f(1L, (getMonth() != Month.FEBRUARY || mo14103J()) ? 5L : 4L);
    }

    @Override // p304j$.time.temporal.TemporalAccessor
    /* renamed from: q */
    public final int mo14079q(InterfaceC8490o interfaceC8490o) {
        if (interfaceC8490o instanceof EnumC8476a) {
            return m14107V(interfaceC8490o);
        }
        return AbstractC8491p.m14361a(this, interfaceC8490o);
    }

    @Override // p304j$.time.temporal.TemporalAccessor
    /* renamed from: x */
    public final long mo14082x(InterfaceC8490o interfaceC8490o) {
        if (interfaceC8490o instanceof EnumC8476a) {
            if (interfaceC8490o == EnumC8476a.EPOCH_DAY) {
                return toEpochDay();
            }
            if (interfaceC8490o == EnumC8476a.PROLEPTIC_MONTH) {
                return m14109X();
            }
            return m14107V(interfaceC8490o);
        }
        return interfaceC8490o.mo14352q(this);
    }

    /* renamed from: V */
    public final int m14107V(InterfaceC8490o interfaceC8490o) {
        int i8;
        int i9 = AbstractC8462g.f36275a[((EnumC8476a) interfaceC8490o).ordinal()];
        short s7 = this.f36062c;
        int i10 = this.f36060a;
        switch (i9) {
            case 1:
                return s7;
            case 2:
                return m14108W();
            case 3:
                i8 = (s7 - 1) / 7;
                break;
            case 4:
                return i10 >= 1 ? i10 : 1 - i10;
            case 5:
                return getDayOfWeek().getValue();
            case 6:
                i8 = (s7 - 1) % 7;
                break;
            case 7:
                return ((m14108W() - 1) % 7) + 1;
            case 8:
                throw new C8493r("Invalid field 'EpochDay' for get() method, use getLong() instead");
            case 9:
                return ((m14108W() - 1) / 7) + 1;
            case 10:
                return this.f36061b;
            case 11:
                throw new C8493r("Invalid field 'ProlepticMonth' for get() method, use getLong() instead");
            case UrlRequest.Status.SENDING_REQUEST /* 12 */:
                return i10;
            case UrlRequest.Status.WAITING_FOR_RESPONSE /* 13 */:
                return i10 >= 1 ? 1 : 0;
            default:
                throw new C8493r(AbstractC8389c.m14204a("Unsupported field: ", interfaceC8490o));
        }
        return i8 + 1;
    }

    /* renamed from: X */
    public final long m14109X() {
        return ((this.f36060a * 12) + this.f36061b) - 1;
    }

    @Override // p304j$.time.chrono.ChronoLocalDate
    /* renamed from: a */
    public final InterfaceC8409k mo14112a() {
        return C8416r.f36142c;
    }

    @Override // p304j$.time.chrono.ChronoLocalDate
    /* renamed from: E */
    public final InterfaceC8410l mo14101E() {
        return getYear() >= 1 ? EnumC8417s.f36143CE : EnumC8417s.BCE;
    }

    public int getYear() {
        return this.f36060a;
    }

    public int getMonthValue() {
        return this.f36061b;
    }

    public Month getMonth() {
        return Month.m14156V(this.f36061b);
    }

    public int getDayOfMonth() {
        return this.f36062c;
    }

    /* renamed from: W */
    public final int m14108W() {
        return (getMonth().m14157S(mo14103J()) + this.f36062c) - 1;
    }

    public DayOfWeek getDayOfWeek() {
        return DayOfWeek.m14076S(((int) AbstractC8385a.m14033S(toEpochDay() + 3, 7)) + 1);
    }

    @Override // p304j$.time.chrono.ChronoLocalDate
    /* renamed from: J */
    public final boolean mo14103J() {
        return C8416r.f36142c.mo14217Q(this.f36060a);
    }

    /* renamed from: Y */
    public final int m14110Y() {
        short s7 = this.f36061b;
        return s7 != 2 ? (s7 == 4 || s7 == 6 || s7 == 9 || s7 == 11) ? 30 : 31 : mo14103J() ? 29 : 28;
    }

    @Override // p304j$.time.chrono.ChronoLocalDate
    /* renamed from: P */
    public final int mo14105P() {
        return mo14103J() ? 366 : 365;
    }

    @Override // p304j$.time.temporal.Temporal
    /* renamed from: j0, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public final LocalDate mo14093s(InterfaceC8487l interfaceC8487l) {
        if (interfaceC8487l instanceof LocalDate) {
            return (LocalDate) interfaceC8487l;
        }
        return (LocalDate) interfaceC8487l.mo14077D(this);
    }

    @Override // p304j$.time.temporal.Temporal
    /* renamed from: i0, reason: merged with bridge method [inline-methods] */
    public final LocalDate mo14089d(long j8, InterfaceC8490o interfaceC8490o) {
        if (!(interfaceC8490o instanceof EnumC8476a)) {
            return (LocalDate) interfaceC8490o.mo14355w(this, j8);
        }
        EnumC8476a enumC8476a = (EnumC8476a) interfaceC8490o;
        enumC8476a.m14349S(j8);
        int i8 = AbstractC8462g.f36275a[enumC8476a.ordinal()];
        int i9 = this.f36060a;
        short s7 = this.f36062c;
        short s8 = this.f36061b;
        switch (i8) {
            case 1:
                int i10 = (int) j8;
                if (s7 != i10) {
                    return m14100of(i9, s8, i10);
                }
                return this;
            case 2:
                int i11 = (int) j8;
                if (m14108W() != i11) {
                    return m14098d0(i9, i11);
                }
                return this;
            case 3:
                return plusWeeks(j8 - mo14082x(EnumC8476a.ALIGNED_WEEK_OF_MONTH));
            case 4:
                if (i9 < 1) {
                    j8 = 1 - j8;
                }
                return m14119k0((int) j8);
            case 5:
                return plusDays(j8 - getDayOfWeek().getValue());
            case 6:
                return plusDays(j8 - mo14082x(EnumC8476a.ALIGNED_DAY_OF_WEEK_IN_MONTH));
            case 7:
                return plusDays(j8 - mo14082x(EnumC8476a.ALIGNED_DAY_OF_WEEK_IN_YEAR));
            case 8:
                return m14097c0(j8);
            case 9:
                return plusWeeks(j8 - mo14082x(EnumC8476a.ALIGNED_WEEK_OF_YEAR));
            case 10:
                int i12 = (int) j8;
                if (s8 != i12) {
                    EnumC8476a.MONTH_OF_YEAR.m14349S(i12);
                    return m14099h0(i9, i12, s7);
                }
                return this;
            case 11:
                return m14115f0(j8 - m14109X());
            case UrlRequest.Status.SENDING_REQUEST /* 12 */:
                return m14119k0((int) j8);
            case UrlRequest.Status.WAITING_FOR_RESPONSE /* 13 */:
                if (mo14082x(EnumC8476a.ERA) != j8) {
                    return m14119k0(1 - i9);
                }
                return this;
            default:
                throw new C8493r(AbstractC8389c.m14204a("Unsupported field: ", interfaceC8490o));
        }
    }

    /* renamed from: k0 */
    public final LocalDate m14119k0(int i8) {
        if (this.f36060a == i8) {
            return this;
        }
        EnumC8476a.YEAR.m14349S(i8);
        return m14099h0(i8, this.f36061b, this.f36062c);
    }

    @Override // p304j$.time.chrono.ChronoLocalDate
    /* renamed from: I */
    public final ChronoLocalDate mo14102I(InterfaceC8489n interfaceC8489n) {
        if (AbstractC8389c.m14205b(interfaceC8489n)) {
            C8471p c8471p = (C8471p) interfaceC8489n;
            return m14115f0((c8471p.f36291a * 12) + c8471p.f36292b).plusDays(c8471p.f36293c);
        }
        Objects.m14410a(interfaceC8489n, "amountToAdd");
        return (LocalDate) ((C8471p) interfaceC8489n).mo14244o(this);
    }

    @Override // p304j$.time.temporal.Temporal
    /* renamed from: e0, reason: merged with bridge method [inline-methods] */
    public final LocalDate mo14090e(long j8, InterfaceC8492q interfaceC8492q) {
        if (!(interfaceC8492q instanceof ChronoUnit)) {
            return (LocalDate) interfaceC8492q.mo14345o(this, j8);
        }
        switch (AbstractC8462g.f36276b[((ChronoUnit) interfaceC8492q).ordinal()]) {
            case 1:
                return plusDays(j8);
            case 2:
                return plusWeeks(j8);
            case 3:
                return m14115f0(j8);
            case 4:
                return m14116g0(j8);
            case 5:
                return m14116g0(AbstractC8385a.m14035U(j8, 10));
            case 6:
                return m14116g0(AbstractC8385a.m14035U(j8, 100));
            case 7:
                return m14116g0(AbstractC8385a.m14035U(j8, 1000));
            case 8:
                EnumC8476a enumC8476a = EnumC8476a.ERA;
                return mo14089d(AbstractC8385a.m14029O(mo14082x(enumC8476a), j8), enumC8476a);
            default:
                throw new C8493r("Unsupported unit: " + interfaceC8492q);
        }
    }

    /* renamed from: g0 */
    public final LocalDate m14116g0(long j8) {
        if (j8 == 0) {
            return this;
        }
        EnumC8476a enumC8476a = EnumC8476a.YEAR;
        return m14099h0(enumC8476a.f36315b.m14368a(this.f36060a + j8, enumC8476a), this.f36061b, this.f36062c);
    }

    /* renamed from: f0 */
    public final LocalDate m14115f0(long j8) {
        if (j8 == 0) {
            return this;
        }
        long j9 = (this.f36060a * 12) + (this.f36061b - 1) + j8;
        EnumC8476a enumC8476a = EnumC8476a.YEAR;
        long j10 = 12;
        return m14099h0(enumC8476a.f36315b.m14368a(AbstractC8385a.m14034T(j9, j10), enumC8476a), ((int) AbstractC8385a.m14033S(j9, j10)) + 1, this.f36062c);
    }

    public LocalDate plusWeeks(long j8) {
        return plusDays(AbstractC8385a.m14035U(j8, 7));
    }

    public LocalDate plusDays(long j8) {
        if (j8 == 0) {
            return this;
        }
        long j9 = this.f36062c + j8;
        if (j9 > 0) {
            short s7 = this.f36061b;
            int i8 = this.f36060a;
            if (j9 <= 28) {
                return new LocalDate(i8, s7, (int) j9);
            }
            if (j9 <= 59) {
                long m14110Y = m14110Y();
                if (j9 <= m14110Y) {
                    return new LocalDate(i8, s7, (int) j9);
                }
                if (s7 < 12) {
                    return new LocalDate(i8, s7 + 1, (int) (j9 - m14110Y));
                }
                int i9 = i8 + 1;
                EnumC8476a.YEAR.m14349S(i9);
                return new LocalDate(i9, 1, (int) (j9 - m14110Y));
            }
        }
        return m14097c0(AbstractC8385a.m14029O(toEpochDay(), j8));
    }

    @Override // p304j$.time.temporal.Temporal
    /* renamed from: Z, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public final LocalDate mo14092o(long j8, ChronoUnit chronoUnit) {
        return j8 == Long.MIN_VALUE ? mo14090e(Long.MAX_VALUE, chronoUnit).mo14090e(1L, chronoUnit) : mo14090e(-j8, chronoUnit);
    }

    public LocalDate minusWeeks(long j8) {
        return j8 == Long.MIN_VALUE ? plusWeeks(Long.MAX_VALUE).plusWeeks(1L) : plusWeeks(-j8);
    }

    public LocalDate minusDays(long j8) {
        return j8 == Long.MIN_VALUE ? plusDays(Long.MAX_VALUE).plusDays(1L) : plusDays(-j8);
    }

    @Override // p304j$.time.temporal.TemporalAccessor
    /* renamed from: w */
    public final Object mo14081w(C8426e c8426e) {
        return c8426e == AbstractC8491p.f36337f ? this : AbstractC8385a.m14060u(this, c8426e);
    }

    @Override // p304j$.time.temporal.InterfaceC8487l
    /* renamed from: D */
    public final Temporal mo14077D(Temporal temporal) {
        return AbstractC8385a.m14040a(this, temporal);
    }

    @Override // p304j$.time.temporal.Temporal
    /* renamed from: f */
    public final long mo14091f(Temporal temporal, InterfaceC8492q interfaceC8492q) {
        LocalDate m14095U = m14095U(temporal);
        if (!(interfaceC8492q instanceof ChronoUnit)) {
            return interfaceC8492q.between(this, m14095U);
        }
        switch (AbstractC8462g.f36276b[((ChronoUnit) interfaceC8492q).ordinal()]) {
            case 1:
                return m14095U.toEpochDay() - toEpochDay();
            case 2:
                return (m14095U.toEpochDay() - toEpochDay()) / 7;
            case 3:
                return m14113a0(m14095U);
            case 4:
                return m14113a0(m14095U) / 12;
            case 5:
                return m14113a0(m14095U) / 120;
            case 6:
                return m14113a0(m14095U) / 1200;
            case 7:
                return m14113a0(m14095U) / 12000;
            case 8:
                EnumC8476a enumC8476a = EnumC8476a.ERA;
                return m14095U.mo14082x(enumC8476a) - mo14082x(enumC8476a);
            default:
                throw new C8493r("Unsupported unit: " + interfaceC8492q);
        }
    }

    /* renamed from: a0 */
    public final long m14113a0(LocalDate localDate) {
        return (((localDate.m14109X() * 32) + localDate.getDayOfMonth()) - ((m14109X() * 32) + getDayOfMonth())) / 32;
    }

    public String format(DateTimeFormatter dateTimeFormatter) {
        Objects.m14410a(dateTimeFormatter, "formatter");
        return dateTimeFormatter.format(this);
    }

    @Override // p304j$.time.chrono.ChronoLocalDate
    /* renamed from: atTime, reason: merged with bridge method [inline-methods] */
    public LocalDateTime mo14121z(LocalTime localTime) {
        return LocalDateTime.m14123V(this, localTime);
    }

    public ZonedDateTime atStartOfDay(ZoneId zoneId) {
        Objects.m14410a(zoneId, "zone");
        LocalDateTime mo14121z = mo14121z(LocalTime.f36069g);
        if (!(zoneId instanceof ZoneOffset)) {
            Object m14392e = zoneId.mo14179T().m14392e(mo14121z);
            C8498b c8498b = m14392e instanceof C8498b ? (C8498b) m14392e : null;
            if (c8498b != null && c8498b.m14385o()) {
                mo14121z = c8498b.f36356b.m14130Y(c8498b.f36358d.f36090b - c8498b.f36357c.f36090b);
            }
        }
        return ZonedDateTime.m14192U(mo14121z, zoneId, null);
    }

    @Override // p304j$.time.chrono.ChronoLocalDate
    public long toEpochDay() {
        long j8 = this.f36060a;
        long j9 = this.f36061b;
        long j10 = 365 * j8;
        long j11 = (((367 * j9) - 362) / 12) + (j8 >= 0 ? ((j8 + 399) / 400) + (((3 + j8) / 4) - ((99 + j8) / 100)) + j10 : j10 - ((j8 / (-400)) + ((j8 / (-4)) - (j8 / (-100))))) + (this.f36062c - 1);
        if (j9 > 2) {
            j11 = !mo14103J() ? j11 - 2 : j11 - 1;
        }
        return j11 - 719528;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // java.lang.Comparable
    public int compareTo(ChronoLocalDate chronoLocalDate) {
        if (chronoLocalDate instanceof LocalDate) {
            return m14106S((LocalDate) chronoLocalDate);
        }
        return AbstractC8385a.m14044e(this, chronoLocalDate);
    }

    /* renamed from: S */
    public final int m14106S(LocalDate localDate) {
        int i8 = this.f36060a - localDate.f36060a;
        if (i8 != 0) {
            return i8;
        }
        int i9 = this.f36061b - localDate.f36061b;
        return i9 == 0 ? this.f36062c - localDate.f36062c : i9;
    }

    public boolean isAfter(ChronoLocalDate chronoLocalDate) {
        return chronoLocalDate instanceof LocalDate ? m14106S((LocalDate) chronoLocalDate) > 0 : toEpochDay() > chronoLocalDate.toEpochDay();
    }

    public boolean isBefore(ChronoLocalDate chronoLocalDate) {
        return chronoLocalDate instanceof LocalDate ? m14106S((LocalDate) chronoLocalDate) < 0 : toEpochDay() < chronoLocalDate.toEpochDay();
    }

    @Override // p304j$.time.chrono.ChronoLocalDate
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof LocalDate) && m14106S((LocalDate) obj) == 0;
    }

    @Override // p304j$.time.chrono.ChronoLocalDate
    public int hashCode() {
        int i8 = this.f36060a;
        return (((i8 << 11) + (this.f36061b << 6)) + this.f36062c) ^ (i8 & (-2048));
    }

    @Override // p304j$.time.chrono.ChronoLocalDate
    public String toString() {
        int i8 = this.f36060a;
        int abs = Math.abs(i8);
        StringBuilder sb = new StringBuilder(10);
        if (abs >= 1000) {
            if (i8 > 9999) {
                sb.append('+');
            }
            sb.append(i8);
        } else if (i8 < 0) {
            sb.append(i8 - 10000);
            sb.deleteCharAt(1);
        } else {
            sb.append(i8 + 10000);
            sb.deleteCharAt(0);
        }
        short s7 = this.f36061b;
        sb.append(s7 < 10 ? "-0" : "-");
        sb.append((int) s7);
        short s8 = this.f36062c;
        sb.append(s8 < 10 ? "-0" : "-");
        sb.append((int) s8);
        return sb.toString();
    }

    private Object writeReplace() {
        return new C8472q((byte) 3, this);
    }

    private void readObject(ObjectInputStream objectInputStream) {
        throw new InvalidObjectException("Deserialization via serialization delegate");
    }
}
