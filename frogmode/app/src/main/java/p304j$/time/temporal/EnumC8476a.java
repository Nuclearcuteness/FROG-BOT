package p304j$.time.temporal;

import java.util.HashMap;
import p304j$.time.format.C8432E;
import p304j$.time.format.EnumC8433F;

/* renamed from: j$.time.temporal.a */
/* loaded from: classes2.dex */
public enum EnumC8476a implements InterfaceC8490o {
    NANO_OF_SECOND("NanoOfSecond", C8494s.m14366f(0, 999999999)),
    NANO_OF_DAY("NanoOfDay", C8494s.m14366f(0, 86399999999999L)),
    MICRO_OF_SECOND("MicroOfSecond", C8494s.m14366f(0, 999999)),
    MICRO_OF_DAY("MicroOfDay", C8494s.m14366f(0, 86399999999L)),
    MILLI_OF_SECOND("MilliOfSecond", C8494s.m14366f(0, 999)),
    MILLI_OF_DAY("MilliOfDay", C8494s.m14366f(0, 86399999)),
    SECOND_OF_MINUTE("SecondOfMinute", C8494s.m14366f(0, 59), 0),
    SECOND_OF_DAY("SecondOfDay", C8494s.m14366f(0, 86399)),
    MINUTE_OF_HOUR("MinuteOfHour", C8494s.m14366f(0, 59), 0),
    MINUTE_OF_DAY("MinuteOfDay", C8494s.m14366f(0, 1439)),
    HOUR_OF_AMPM("HourOfAmPm", C8494s.m14366f(0, 11)),
    CLOCK_HOUR_OF_AMPM("ClockHourOfAmPm", C8494s.m14366f(1, 12)),
    HOUR_OF_DAY("HourOfDay", C8494s.m14366f(0, 23), 0),
    CLOCK_HOUR_OF_DAY("ClockHourOfDay", C8494s.m14366f(1, 24)),
    AMPM_OF_DAY("AmPmOfDay", C8494s.m14366f(0, 1), 0),
    DAY_OF_WEEK("DayOfWeek", C8494s.m14366f(1, 7), 0),
    ALIGNED_DAY_OF_WEEK_IN_MONTH("AlignedDayOfWeekInMonth", C8494s.m14366f(1, 7)),
    ALIGNED_DAY_OF_WEEK_IN_YEAR("AlignedDayOfWeekInYear", C8494s.m14366f(1, 7)),
    DAY_OF_MONTH("DayOfMonth", C8494s.m14367g(1, 28, 31), 0),
    DAY_OF_YEAR("DayOfYear", C8494s.m14367g(1, 365, 366)),
    EPOCH_DAY("EpochDay", C8494s.m14366f(-365243219162L, 365241780471L)),
    ALIGNED_WEEK_OF_MONTH("AlignedWeekOfMonth", C8494s.m14367g(1, 4, 5)),
    ALIGNED_WEEK_OF_YEAR("AlignedWeekOfYear", C8494s.m14366f(1, 53)),
    MONTH_OF_YEAR("MonthOfYear", C8494s.m14366f(1, 12), 0),
    PROLEPTIC_MONTH("ProlepticMonth", C8494s.m14366f(-11999999988L, 11999999999L)),
    YEAR_OF_ERA("YearOfEra", C8494s.m14367g(1, 999999999, 1000000000)),
    YEAR("Year", C8494s.m14366f(-999999999, 999999999), 0),
    ERA("Era", C8494s.m14366f(0, 1), 0),
    INSTANT_SECONDS("InstantSeconds", C8494s.m14366f(Long.MIN_VALUE, Long.MAX_VALUE)),
    OFFSET_SECONDS("OffsetSeconds", C8494s.m14366f(-64800, 64800));


    /* renamed from: a */
    public final String f36314a;

    /* renamed from: b */
    public final C8494s f36315b;

    @Override // p304j$.time.temporal.InterfaceC8490o
    /* renamed from: s */
    public final /* synthetic */ TemporalAccessor mo14353s(HashMap hashMap, C8432E c8432e, EnumC8433F enumC8433F) {
        return null;
    }

    static {
        ChronoUnit chronoUnit = ChronoUnit.NANOS;
    }

    EnumC8476a(String str, C8494s c8494s) {
        this.f36314a = str;
        this.f36315b = c8494s;
    }

    EnumC8476a(String str, C8494s c8494s, int i8) {
        this.f36314a = str;
        this.f36315b = c8494s;
    }

    @Override // p304j$.time.temporal.InterfaceC8490o
    /* renamed from: o */
    public final C8494s mo14351o() {
        return this.f36315b;
    }

    @Override // p304j$.time.temporal.InterfaceC8490o
    /* renamed from: D */
    public final boolean mo14348D() {
        return ordinal() >= DAY_OF_WEEK.ordinal() && ordinal() <= ERA.ordinal();
    }

    /* renamed from: T */
    public final boolean m14350T() {
        return ordinal() < DAY_OF_WEEK.ordinal();
    }

    /* renamed from: S */
    public final void m14349S(long j8) {
        this.f36315b.m14369b(j8, this);
    }

    @Override // p304j$.time.temporal.InterfaceC8490o
    /* renamed from: t */
    public final boolean mo14354t(TemporalAccessor temporalAccessor) {
        return temporalAccessor.mo14078g(this);
    }

    @Override // p304j$.time.temporal.InterfaceC8490o
    /* renamed from: x */
    public final C8494s mo14356x(TemporalAccessor temporalAccessor) {
        return temporalAccessor.mo14080t(this);
    }

    @Override // p304j$.time.temporal.InterfaceC8490o
    /* renamed from: q */
    public final long mo14352q(TemporalAccessor temporalAccessor) {
        return temporalAccessor.mo14082x(this);
    }

    @Override // p304j$.time.temporal.InterfaceC8490o
    /* renamed from: w */
    public final Temporal mo14355w(Temporal temporal, long j8) {
        return temporal.mo14089d(j8, this);
    }

    @Override // java.lang.Enum
    public final String toString() {
        return this.f36314a;
    }
}
