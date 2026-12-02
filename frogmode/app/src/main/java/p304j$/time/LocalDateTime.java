package p304j$.time;

import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import p304j$.com.android.tools.p305r8.AbstractC8385a;
import p304j$.time.chrono.ChronoLocalDate;
import p304j$.time.chrono.InterfaceC8402d;
import p304j$.time.chrono.InterfaceC8409k;
import p304j$.time.temporal.AbstractC8491p;
import p304j$.time.temporal.C8494s;
import p304j$.time.temporal.ChronoUnit;
import p304j$.time.temporal.EnumC8476a;
import p304j$.time.temporal.InterfaceC8487l;
import p304j$.time.temporal.InterfaceC8490o;
import p304j$.time.temporal.InterfaceC8492q;
import p304j$.time.temporal.Temporal;
import p304j$.util.Objects;

/* loaded from: classes2.dex */
public final class LocalDateTime implements Temporal, InterfaceC8487l, InterfaceC8402d, Serializable {

    /* renamed from: c */
    public static final LocalDateTime f36063c = m14123V(LocalDate.f36058d, LocalTime.f36067e);

    /* renamed from: d */
    public static final LocalDateTime f36064d = m14123V(LocalDate.f36059e, LocalTime.f36068f);
    private static final long serialVersionUID = 6207766400415563566L;

    /* renamed from: a */
    public final LocalDate f36065a;

    /* renamed from: b */
    public final LocalTime f36066b;

    @Override // p304j$.time.chrono.InterfaceC8402d
    /* renamed from: C */
    public final /* synthetic */ long mo14125C(ZoneOffset zoneOffset) {
        return AbstractC8385a.m14064y(this, zoneOffset);
    }

    @Override // p304j$.time.chrono.InterfaceC8402d
    /* renamed from: a */
    public final InterfaceC8409k mo14132a() {
        return ((LocalDate) mo14136c()).mo14112a();
    }

    @Override // p304j$.time.chrono.InterfaceC8402d
    /* renamed from: atZone, reason: merged with bridge method [inline-methods] */
    public ZonedDateTime mo14138p(ZoneId zoneId) {
        return ZonedDateTime.m14192U(this, zoneId, null);
    }

    /* renamed from: V */
    public static LocalDateTime m14123V(LocalDate localDate, LocalTime localTime) {
        Objects.m14410a(localDate, "date");
        Objects.m14410a(localTime, "time");
        return new LocalDateTime(localDate, localTime);
    }

    @Override // p304j$.time.temporal.InterfaceC8487l
    /* renamed from: D */
    public final Temporal mo14077D(Temporal temporal) {
        return temporal.mo14089d(mo14136c().toEpochDay(), EnumC8476a.EPOCH_DAY).mo14089d(mo14134b().m14152e0(), EnumC8476a.NANO_OF_DAY);
    }

    /* renamed from: W */
    public static LocalDateTime m14124W(long j8, int i8, ZoneOffset zoneOffset) {
        Objects.m14410a(zoneOffset, "offset");
        long j9 = i8;
        EnumC8476a.NANO_OF_SECOND.m14349S(j9);
        return new LocalDateTime(LocalDate.m14097c0(AbstractC8385a.m14034T(j8 + zoneOffset.f36090b, 86400)), LocalTime.m14142X((((int) AbstractC8385a.m14033S(r5, r7)) * 1000000000) + j9));
    }

    /* renamed from: T */
    public static LocalDateTime m14122T(Temporal temporal) {
        if (temporal instanceof LocalDateTime) {
            return (LocalDateTime) temporal;
        }
        if (!(temporal instanceof ZonedDateTime)) {
            if (!(temporal instanceof OffsetDateTime)) {
                try {
                    return new LocalDateTime(LocalDate.m14095U(temporal), LocalTime.m14140U(temporal));
                } catch (C8388b e3) {
                    throw new C8388b("Unable to obtain LocalDateTime from TemporalAccessor: " + temporal + " of type " + temporal.getClass().getName(), e3);
                }
            }
            return ((OffsetDateTime) temporal).f36078a;
        }
        return ((ZonedDateTime) temporal).f36092a;
    }

    public LocalDateTime(LocalDate localDate, LocalTime localTime) {
        this.f36065a = localDate;
        this.f36066b = localTime;
    }

    /* renamed from: c0 */
    public final LocalDateTime m14137c0(LocalDate localDate, LocalTime localTime) {
        return (this.f36065a == localDate && this.f36066b == localTime) ? this : new LocalDateTime(localDate, localTime);
    }

    @Override // p304j$.time.temporal.TemporalAccessor
    /* renamed from: g */
    public final boolean mo14078g(InterfaceC8490o interfaceC8490o) {
        if (!(interfaceC8490o instanceof EnumC8476a)) {
            return interfaceC8490o != null && interfaceC8490o.mo14354t(this);
        }
        EnumC8476a enumC8476a = (EnumC8476a) interfaceC8490o;
        return enumC8476a.mo14348D() || enumC8476a.m14350T();
    }

    @Override // p304j$.time.temporal.TemporalAccessor
    /* renamed from: t */
    public final C8494s mo14080t(InterfaceC8490o interfaceC8490o) {
        if (interfaceC8490o instanceof EnumC8476a) {
            if (((EnumC8476a) interfaceC8490o).m14350T()) {
                LocalTime localTime = this.f36066b;
                localTime.getClass();
                return AbstractC8491p.m14364d(localTime, interfaceC8490o);
            }
            return this.f36065a.mo14080t(interfaceC8490o);
        }
        return interfaceC8490o.mo14356x(this);
    }

    @Override // p304j$.time.temporal.TemporalAccessor
    /* renamed from: q */
    public final int mo14079q(InterfaceC8490o interfaceC8490o) {
        if (interfaceC8490o instanceof EnumC8476a) {
            return ((EnumC8476a) interfaceC8490o).m14350T() ? this.f36066b.mo14079q(interfaceC8490o) : this.f36065a.mo14079q(interfaceC8490o);
        }
        return AbstractC8491p.m14361a(this, interfaceC8490o);
    }

    @Override // p304j$.time.temporal.TemporalAccessor
    /* renamed from: x */
    public final long mo14082x(InterfaceC8490o interfaceC8490o) {
        if (interfaceC8490o instanceof EnumC8476a) {
            return ((EnumC8476a) interfaceC8490o).m14350T() ? this.f36066b.mo14082x(interfaceC8490o) : this.f36065a.mo14082x(interfaceC8490o);
        }
        return interfaceC8490o.mo14352q(this);
    }

    /* renamed from: S */
    public final int m14127S(LocalDateTime localDateTime) {
        int m14106S = this.f36065a.m14106S(localDateTime.f36065a);
        return m14106S == 0 ? this.f36066b.compareTo(localDateTime.f36066b) : m14106S;
    }

    @Override // p304j$.time.chrono.InterfaceC8402d
    /* renamed from: c */
    public final ChronoLocalDate mo14136c() {
        return this.f36065a;
    }

    @Override // p304j$.time.chrono.InterfaceC8402d
    /* renamed from: b */
    public final LocalTime mo14134b() {
        return this.f36066b;
    }

    @Override // p304j$.time.temporal.Temporal
    /* renamed from: b0, reason: merged with bridge method [inline-methods] */
    public final LocalDateTime mo14093s(LocalDate localDate) {
        if (AbstractC8389c.m14205b(localDate)) {
            return m14137c0(localDate, this.f36066b);
        }
        localDate.getClass();
        return (LocalDateTime) AbstractC8385a.m14040a(localDate, this);
    }

    @Override // p304j$.time.temporal.Temporal
    /* renamed from: a0, reason: merged with bridge method [inline-methods] */
    public final LocalDateTime mo14089d(long j8, InterfaceC8490o interfaceC8490o) {
        if (interfaceC8490o instanceof EnumC8476a) {
            boolean m14350T = ((EnumC8476a) interfaceC8490o).m14350T();
            LocalTime localTime = this.f36066b;
            LocalDate localDate = this.f36065a;
            if (m14350T) {
                return m14137c0(localDate, localTime.mo14089d(j8, interfaceC8490o));
            }
            return m14137c0(localDate.mo14089d(j8, interfaceC8490o), localTime);
        }
        return (LocalDateTime) interfaceC8490o.mo14355w(this, j8);
    }

    @Override // p304j$.time.temporal.Temporal
    /* renamed from: X, reason: merged with bridge method [inline-methods] */
    public final LocalDateTime mo14090e(long j8, InterfaceC8492q interfaceC8492q) {
        if (interfaceC8492q instanceof ChronoUnit) {
            int i8 = AbstractC8463h.f36277a[((ChronoUnit) interfaceC8492q).ordinal()];
            LocalTime localTime = this.f36066b;
            LocalDate localDate = this.f36065a;
            switch (i8) {
                case 1:
                    return m14131Z(this.f36065a, 0L, 0L, 0L, j8);
                case 2:
                    LocalDateTime m14137c0 = m14137c0(localDate.plusDays(j8 / 86400000000L), localTime);
                    return m14137c0.m14131Z(m14137c0.f36065a, 0L, 0L, 0L, (j8 % 86400000000L) * 1000);
                case 3:
                    LocalDateTime m14137c02 = m14137c0(localDate.plusDays(j8 / 86400000), localTime);
                    return m14137c02.m14131Z(m14137c02.f36065a, 0L, 0L, 0L, (j8 % 86400000) * 1000000);
                case 4:
                    return m14130Y(j8);
                case 5:
                    return m14131Z(this.f36065a, 0L, j8, 0L, 0L);
                case 6:
                    return m14131Z(this.f36065a, j8, 0L, 0L, 0L);
                case 7:
                    LocalDateTime m14137c03 = m14137c0(localDate.plusDays(j8 / 256), localTime);
                    return m14137c03.m14131Z(m14137c03.f36065a, (j8 % 256) * 12, 0L, 0L, 0L);
                default:
                    return m14137c0(localDate.mo14090e(j8, interfaceC8492q), localTime);
            }
        }
        return (LocalDateTime) interfaceC8492q.mo14345o(this, j8);
    }

    /* renamed from: Y */
    public final LocalDateTime m14130Y(long j8) {
        return m14131Z(this.f36065a, 0L, 0L, j8, 0L);
    }

    @Override // p304j$.time.temporal.Temporal
    /* renamed from: o */
    public final Temporal mo14092o(long j8, ChronoUnit chronoUnit) {
        return j8 == Long.MIN_VALUE ? mo14090e(Long.MAX_VALUE, chronoUnit).mo14090e(1L, chronoUnit) : mo14090e(-j8, chronoUnit);
    }

    /* renamed from: Z */
    public final LocalDateTime m14131Z(LocalDate localDate, long j8, long j9, long j10, long j11) {
        long j12 = j8 | j9 | j10 | j11;
        LocalTime localTime = this.f36066b;
        if (j12 == 0) {
            return m14137c0(localDate, localTime);
        }
        long j13 = j8 / 24;
        long j14 = j13 + (j9 / 1440) + (j10 / 86400) + (j11 / 86400000000000L);
        long j15 = 1;
        long j16 = ((j8 % 24) * 3600000000000L) + ((j9 % 1440) * 60000000000L) + ((j10 % 86400) * 1000000000) + (j11 % 86400000000000L);
        long m14152e0 = localTime.m14152e0();
        long j17 = (j16 * j15) + m14152e0;
        long m14034T = AbstractC8385a.m14034T(j17, 86400000000000L) + (j14 * j15);
        long m14033S = AbstractC8385a.m14033S(j17, 86400000000000L);
        if (m14033S != m14152e0) {
            localTime = LocalTime.m14142X(m14033S);
        }
        return m14137c0(localDate.plusDays(m14034T), localTime);
    }

    @Override // p304j$.time.temporal.TemporalAccessor
    /* renamed from: w */
    public final Object mo14081w(C8426e c8426e) {
        if (c8426e == AbstractC8491p.f36337f) {
            return this.f36065a;
        }
        return AbstractC8385a.m14061v(this, c8426e);
    }

    @Override // p304j$.time.temporal.Temporal
    /* renamed from: f */
    public final long mo14091f(Temporal temporal, InterfaceC8492q interfaceC8492q) {
        long j8;
        long j9;
        LocalDateTime m14122T = m14122T(temporal);
        if (!(interfaceC8492q instanceof ChronoUnit)) {
            return interfaceC8492q.between(this, m14122T);
        }
        boolean z8 = ((ChronoUnit) interfaceC8492q).compareTo(ChronoUnit.DAYS) < 0;
        LocalTime localTime = this.f36066b;
        ChronoLocalDate chronoLocalDate = this.f36065a;
        if (!z8) {
            LocalDate localDate = m14122T.f36065a;
            boolean isAfter = localDate.isAfter(chronoLocalDate);
            LocalTime localTime2 = m14122T.f36066b;
            if (isAfter && localTime2.compareTo(localTime) < 0) {
                localDate = localDate.minusDays(1L);
            } else if (localDate.isBefore(chronoLocalDate) && localTime2.compareTo(localTime) > 0) {
                localDate = localDate.plusDays(1L);
            }
            return chronoLocalDate.mo14091f(localDate, interfaceC8492q);
        }
        LocalDate localDate2 = m14122T.f36065a;
        chronoLocalDate.getClass();
        long epochDay = localDate2.toEpochDay() - chronoLocalDate.toEpochDay();
        LocalTime localTime3 = m14122T.f36066b;
        if (epochDay == 0) {
            return localTime.mo14091f(localTime3, interfaceC8492q);
        }
        long m14152e0 = localTime3.m14152e0() - localTime.m14152e0();
        if (epochDay > 0) {
            j8 = epochDay - 1;
            j9 = m14152e0 + 86400000000000L;
        } else {
            j8 = epochDay + 1;
            j9 = m14152e0 - 86400000000000L;
        }
        switch (AbstractC8463h.f36277a[((ChronoUnit) interfaceC8492q).ordinal()]) {
            case 1:
                j8 = AbstractC8385a.m14035U(j8, 86400000000000L);
                break;
            case 2:
                j8 = AbstractC8385a.m14035U(j8, 86400000000L);
                j9 /= 1000;
                break;
            case 3:
                j8 = AbstractC8385a.m14035U(j8, 86400000L);
                j9 /= 1000000;
                break;
            case 4:
                j8 = AbstractC8385a.m14035U(j8, 86400);
                j9 /= 1000000000;
                break;
            case 5:
                j8 = AbstractC8385a.m14035U(j8, 1440);
                j9 /= 60000000000L;
                break;
            case 6:
                j8 = AbstractC8385a.m14035U(j8, 24);
                j9 /= 3600000000000L;
                break;
            case 7:
                j8 = AbstractC8385a.m14035U(j8, 2);
                j9 /= 43200000000000L;
                break;
        }
        return AbstractC8385a.m14029O(j8, j9);
    }

    @Override // java.lang.Comparable
    /* renamed from: F, reason: merged with bridge method [inline-methods] */
    public final int compareTo(InterfaceC8402d interfaceC8402d) {
        if (interfaceC8402d instanceof LocalDateTime) {
            return m14127S((LocalDateTime) interfaceC8402d);
        }
        return AbstractC8385a.m14045f(this, interfaceC8402d);
    }

    /* renamed from: U */
    public final boolean m14128U(InterfaceC8402d interfaceC8402d) {
        if (interfaceC8402d instanceof LocalDateTime) {
            return m14127S((LocalDateTime) interfaceC8402d) < 0;
        }
        long epochDay = this.f36065a.toEpochDay();
        long epochDay2 = interfaceC8402d.mo14136c().toEpochDay();
        if (epochDay >= epochDay2) {
            return epochDay == epochDay2 && this.f36066b.m14152e0() < interfaceC8402d.mo14134b().m14152e0();
        }
        return true;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof LocalDateTime) {
            LocalDateTime localDateTime = (LocalDateTime) obj;
            if (this.f36065a.equals(localDateTime.f36065a) && this.f36066b.equals(localDateTime.f36066b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.f36065a.hashCode() ^ this.f36066b.hashCode();
    }

    public final String toString() {
        return this.f36065a.toString() + "T" + this.f36066b.toString();
    }

    private Object writeReplace() {
        return new C8472q((byte) 5, this);
    }

    private void readObject(ObjectInputStream objectInputStream) {
        throw new InvalidObjectException("Deserialization via serialization delegate");
    }
}
