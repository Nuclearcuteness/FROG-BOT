package p304j$.time;

import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.util.List;
import p304j$.com.android.tools.p305r8.AbstractC8385a;
import p304j$.time.chrono.ChronoZonedDateTime;
import p304j$.time.chrono.InterfaceC8402d;
import p304j$.time.chrono.InterfaceC8409k;
import p304j$.time.format.DateTimeFormatter;
import p304j$.time.temporal.AbstractC8491p;
import p304j$.time.temporal.C8493r;
import p304j$.time.temporal.C8494s;
import p304j$.time.temporal.ChronoUnit;
import p304j$.time.temporal.EnumC8476a;
import p304j$.time.temporal.InterfaceC8490o;
import p304j$.time.temporal.InterfaceC8492q;
import p304j$.time.temporal.Temporal;
import p304j$.time.temporal.TemporalAccessor;
import p304j$.time.zone.C8498b;
import p304j$.time.zone.C8502f;
import p304j$.util.Objects;

/* loaded from: classes2.dex */
public final class ZonedDateTime implements Temporal, ChronoZonedDateTime<LocalDate>, Serializable {
    private static final long serialVersionUID = -6260982410461394882L;

    /* renamed from: a */
    public final LocalDateTime f36092a;

    /* renamed from: b */
    public final ZoneOffset f36093b;

    /* renamed from: c */
    public final ZoneId f36094c;

    @Override // p304j$.time.chrono.ChronoZonedDateTime
    public final /* synthetic */ long toEpochSecond() {
        return AbstractC8385a.m14065z(this);
    }

    @Override // java.lang.Comparable
    public final /* synthetic */ int compareTo(ChronoZonedDateTime<?> chronoZonedDateTime) {
        return AbstractC8385a.m14046g(this, chronoZonedDateTime);
    }

    public static ZonedDateTime now() {
        return m14191T(Instant.ofEpochMilli(System.currentTimeMillis()), AbstractC8385a.m14039Y().f36096a);
    }

    @Override // p304j$.time.chrono.ChronoZonedDateTime
    /* renamed from: a */
    public final InterfaceC8409k mo14197a() {
        return ((LocalDate) mo14199c()).mo14112a();
    }

    /* renamed from: U */
    public static ZonedDateTime m14192U(LocalDateTime localDateTime, ZoneId zoneId, ZoneOffset zoneOffset) {
        Objects.m14410a(localDateTime, "localDateTime");
        Objects.m14410a(zoneId, "zone");
        if (zoneId instanceof ZoneOffset) {
            return new ZonedDateTime(localDateTime, zoneId, (ZoneOffset) zoneId);
        }
        C8502f mo14179T = zoneId.mo14179T();
        List m14393f = mo14179T.m14393f(localDateTime);
        if (m14393f.size() == 1) {
            zoneOffset = (ZoneOffset) m14393f.get(0);
        } else if (m14393f.size() != 0) {
            if (zoneOffset == null || !m14393f.contains(zoneOffset)) {
                zoneOffset = (ZoneOffset) m14393f.get(0);
                Objects.m14410a(zoneOffset, "offset");
            }
        } else {
            Object m14392e = mo14179T.m14392e(localDateTime);
            C8498b c8498b = m14392e instanceof C8498b ? (C8498b) m14392e : null;
            localDateTime = localDateTime.m14130Y(C8425d.m14268q(c8498b.f36358d.f36090b - c8498b.f36357c.f36090b, 0).f36160a);
            zoneOffset = c8498b.f36358d;
        }
        return new ZonedDateTime(localDateTime, zoneId, zoneOffset);
    }

    /* renamed from: T */
    public static ZonedDateTime m14191T(Instant instant, ZoneId zoneId) {
        Objects.m14410a(instant, "instant");
        Objects.m14410a(zoneId, "zone");
        return m14189D(instant.getEpochSecond(), instant.f36057b, zoneId);
    }

    /* renamed from: W */
    public final ZonedDateTime m14195W(LocalDateTime localDateTime) {
        Objects.m14410a(localDateTime, "localDateTime");
        ZoneOffset zoneOffset = this.f36093b;
        Objects.m14410a(zoneOffset, "offset");
        ZoneId zoneId = this.f36094c;
        Objects.m14410a(zoneId, "zone");
        return zoneId.mo14179T().m14393f(localDateTime).contains(zoneOffset) ? new ZonedDateTime(localDateTime, zoneId, zoneOffset) : m14189D(AbstractC8385a.m14064y(localDateTime, zoneOffset), localDateTime.f36066b.f36074d, zoneId);
    }

    /* renamed from: D */
    public static ZonedDateTime m14189D(long j8, int i8, ZoneId zoneId) {
        ZoneOffset m14391d = zoneId.mo14179T().m14391d(Instant.m14085U(j8, i8));
        return new ZonedDateTime(LocalDateTime.m14124W(j8, i8, m14391d), zoneId, m14391d);
    }

    @Override // p304j$.time.chrono.ChronoZonedDateTime
    public final Instant toInstant() {
        return Instant.m14085U(toEpochSecond(), mo14198b().f36074d);
    }

    /* renamed from: S */
    public static ZonedDateTime m14190S(TemporalAccessor temporalAccessor) {
        if (temporalAccessor instanceof ZonedDateTime) {
            return (ZonedDateTime) temporalAccessor;
        }
        try {
            ZoneId m14174S = ZoneId.m14174S(temporalAccessor);
            EnumC8476a enumC8476a = EnumC8476a.INSTANT_SECONDS;
            if (!temporalAccessor.mo14078g(enumC8476a)) {
                return m14192U(LocalDateTime.m14123V(LocalDate.m14095U(temporalAccessor), LocalTime.m14140U(temporalAccessor)), m14174S, null);
            }
            return m14189D(temporalAccessor.mo14082x(enumC8476a), temporalAccessor.mo14079q(EnumC8476a.NANO_OF_SECOND), m14174S);
        } catch (C8388b e3) {
            throw new C8388b("Unable to obtain ZonedDateTime from TemporalAccessor: " + temporalAccessor + " of type " + temporalAccessor.getClass().getName(), e3);
        }
    }

    public static ZonedDateTime parse(CharSequence charSequence, DateTimeFormatter dateTimeFormatter) {
        Objects.m14410a(dateTimeFormatter, "formatter");
        return (ZonedDateTime) dateTimeFormatter.m14277a(charSequence, new C8426e(5));
    }

    public ZonedDateTime(LocalDateTime localDateTime, ZoneId zoneId, ZoneOffset zoneOffset) {
        this.f36092a = localDateTime;
        this.f36093b = zoneOffset;
        this.f36094c = zoneId;
    }

    @Override // p304j$.time.temporal.TemporalAccessor
    /* renamed from: g */
    public final boolean mo14078g(InterfaceC8490o interfaceC8490o) {
        if (interfaceC8490o instanceof EnumC8476a) {
            return true;
        }
        return interfaceC8490o != null && interfaceC8490o.mo14354t(this);
    }

    @Override // p304j$.time.chrono.ChronoZonedDateTime
    /* renamed from: toLocalDate, reason: merged with bridge method [inline-methods] */
    public LocalDate mo14199c() {
        return this.f36092a.f36065a;
    }

    public int getYear() {
        return this.f36092a.f36065a.getYear();
    }

    @Override // p304j$.time.temporal.TemporalAccessor
    /* renamed from: t */
    public final C8494s mo14080t(InterfaceC8490o interfaceC8490o) {
        if (interfaceC8490o instanceof EnumC8476a) {
            if (interfaceC8490o == EnumC8476a.INSTANT_SECONDS || interfaceC8490o == EnumC8476a.OFFSET_SECONDS) {
                return ((EnumC8476a) interfaceC8490o).f36315b;
            }
            return this.f36092a.mo14080t(interfaceC8490o);
        }
        return interfaceC8490o.mo14356x(this);
    }

    @Override // p304j$.time.temporal.TemporalAccessor
    /* renamed from: q */
    public final int mo14079q(InterfaceC8490o interfaceC8490o) {
        if (interfaceC8490o instanceof EnumC8476a) {
            int i8 = AbstractC8496u.f36352a[((EnumC8476a) interfaceC8490o).ordinal()];
            if (i8 == 1) {
                throw new C8493r("Invalid field 'InstantSeconds' for get() method, use getLong() instead");
            }
            if (i8 == 2) {
                return this.f36093b.f36090b;
            }
            return this.f36092a.mo14079q(interfaceC8490o);
        }
        return AbstractC8385a.m14052m(this, interfaceC8490o);
    }

    @Override // p304j$.time.chrono.ChronoZonedDateTime
    /* renamed from: b */
    public final LocalTime mo14198b() {
        return this.f36092a.f36066b;
    }

    @Override // p304j$.time.temporal.TemporalAccessor
    /* renamed from: x */
    public final long mo14082x(InterfaceC8490o interfaceC8490o) {
        if (!(interfaceC8490o instanceof EnumC8476a)) {
            return interfaceC8490o.mo14352q(this);
        }
        int i8 = AbstractC8496u.f36352a[((EnumC8476a) interfaceC8490o).ordinal()];
        return i8 != 1 ? i8 != 2 ? this.f36092a.mo14082x(interfaceC8490o) : this.f36093b.f36090b : AbstractC8385a.m14065z(this);
    }

    @Override // p304j$.time.chrono.ChronoZonedDateTime
    /* renamed from: i */
    public final ZoneOffset mo14200i() {
        return this.f36093b;
    }

    @Override // p304j$.time.chrono.ChronoZonedDateTime
    /* renamed from: u */
    public final ZoneId mo14203u() {
        return this.f36094c;
    }

    @Override // p304j$.time.chrono.ChronoZonedDateTime
    /* renamed from: k */
    public final ChronoZonedDateTime mo14202k(ZoneId zoneId) {
        Objects.m14410a(zoneId, "zone");
        return this.f36094c.equals(zoneId) ? this : m14192U(this.f36092a, zoneId, this.f36093b);
    }

    @Override // p304j$.time.chrono.ChronoZonedDateTime
    /* renamed from: X, reason: merged with bridge method [inline-methods] */
    public final ZonedDateTime mo14201j(ZoneId zoneId) {
        Objects.m14410a(zoneId, "zone");
        if (this.f36094c.equals(zoneId)) {
            return this;
        }
        LocalDateTime localDateTime = this.f36092a;
        localDateTime.getClass();
        return m14189D(AbstractC8385a.m14064y(localDateTime, this.f36093b), localDateTime.f36066b.f36074d, zoneId);
    }

    @Override // p304j$.time.chrono.ChronoZonedDateTime
    /* renamed from: G */
    public final InterfaceC8402d mo14193G() {
        return this.f36092a;
    }

    @Override // p304j$.time.temporal.Temporal
    /* renamed from: s */
    public final Temporal mo14093s(LocalDate localDate) {
        boolean m14205b = AbstractC8389c.m14205b(localDate);
        ZoneOffset zoneOffset = this.f36093b;
        LocalDateTime localDateTime = this.f36092a;
        ZoneId zoneId = this.f36094c;
        if (m14205b) {
            return m14192U(LocalDateTime.m14123V(localDate, localDateTime.f36066b), zoneId, zoneOffset);
        }
        localDate.getClass();
        return (ZonedDateTime) AbstractC8385a.m14040a(localDate, this);
    }

    public ZonedDateTime plusHours(long j8) {
        LocalDateTime localDateTime = this.f36092a;
        return m14195W(localDateTime.m14131Z(localDateTime.f36065a, j8, 0L, 0L, 0L));
    }

    @Override // p304j$.time.temporal.Temporal
    /* renamed from: d */
    public final Temporal mo14089d(long j8, InterfaceC8490o interfaceC8490o) {
        if (interfaceC8490o instanceof EnumC8476a) {
            EnumC8476a enumC8476a = (EnumC8476a) interfaceC8490o;
            int i8 = AbstractC8496u.f36352a[enumC8476a.ordinal()];
            LocalDateTime localDateTime = this.f36092a;
            ZoneId zoneId = this.f36094c;
            if (i8 == 1) {
                return m14189D(j8, localDateTime.f36066b.f36074d, zoneId);
            }
            ZoneOffset zoneOffset = this.f36093b;
            if (i8 != 2) {
                return m14192U(localDateTime.mo14089d(j8, interfaceC8490o), zoneId, zoneOffset);
            }
            ZoneOffset m14185b0 = ZoneOffset.m14185b0(enumC8476a.f36315b.m14368a(j8, enumC8476a));
            return (m14185b0.equals(zoneOffset) || !zoneId.mo14179T().m14393f(localDateTime).contains(m14185b0)) ? this : new ZonedDateTime(localDateTime, zoneId, m14185b0);
        }
        return (ZonedDateTime) interfaceC8490o.mo14355w(this, j8);
    }

    public ZonedDateTime plusMinutes(long j8) {
        LocalDateTime localDateTime = this.f36092a;
        return m14195W(localDateTime.m14131Z(localDateTime.f36065a, 0L, j8, 0L, 0L));
    }

    @Override // p304j$.time.temporal.Temporal
    /* renamed from: V, reason: merged with bridge method [inline-methods] */
    public final ZonedDateTime mo14090e(long j8, InterfaceC8492q interfaceC8492q) {
        if (interfaceC8492q instanceof ChronoUnit) {
            ChronoUnit chronoUnit = (ChronoUnit) interfaceC8492q;
            boolean z8 = chronoUnit.compareTo(ChronoUnit.DAYS) >= 0 && chronoUnit != ChronoUnit.FOREVER;
            LocalDateTime localDateTime = this.f36092a;
            if (z8) {
                return m14192U(localDateTime.mo14090e(j8, interfaceC8492q), this.f36094c, this.f36093b);
            }
            return m14195W(localDateTime.mo14090e(j8, interfaceC8492q));
        }
        return (ZonedDateTime) interfaceC8492q.mo14345o(this, j8);
    }

    @Override // p304j$.time.temporal.Temporal
    /* renamed from: o */
    public final Temporal mo14092o(long j8, ChronoUnit chronoUnit) {
        return j8 == Long.MIN_VALUE ? mo14090e(Long.MAX_VALUE, chronoUnit).mo14090e(1L, chronoUnit) : mo14090e(-j8, chronoUnit);
    }

    @Override // p304j$.time.temporal.TemporalAccessor
    /* renamed from: w */
    public final Object mo14081w(C8426e c8426e) {
        if (c8426e == AbstractC8491p.f36337f) {
            return mo14199c();
        }
        return AbstractC8385a.m14062w(this, c8426e);
    }

    @Override // p304j$.time.temporal.Temporal
    /* renamed from: f */
    public final long mo14091f(Temporal temporal, InterfaceC8492q interfaceC8492q) {
        ZonedDateTime m14190S = m14190S(temporal);
        if (interfaceC8492q instanceof ChronoUnit) {
            ZonedDateTime mo14201j = m14190S.mo14201j(this.f36094c);
            ChronoUnit chronoUnit = (ChronoUnit) interfaceC8492q;
            int compareTo = chronoUnit.compareTo(ChronoUnit.DAYS);
            LocalDateTime localDateTime = this.f36092a;
            LocalDateTime localDateTime2 = mo14201j.f36092a;
            if (compareTo >= 0 && chronoUnit != ChronoUnit.FOREVER) {
                return localDateTime.mo14091f(localDateTime2, interfaceC8492q);
            }
            return new OffsetDateTime(localDateTime, this.f36093b).mo14091f(new OffsetDateTime(localDateTime2, mo14201j.f36093b), interfaceC8492q);
        }
        return interfaceC8492q.between(this, m14190S);
    }

    public String format(DateTimeFormatter dateTimeFormatter) {
        Objects.m14410a(dateTimeFormatter, "formatter");
        return dateTimeFormatter.format(this);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof ZonedDateTime) {
            ZonedDateTime zonedDateTime = (ZonedDateTime) obj;
            if (this.f36092a.equals(zonedDateTime.f36092a) && this.f36093b.equals(zonedDateTime.f36093b) && this.f36094c.equals(zonedDateTime.f36094c)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return (this.f36092a.hashCode() ^ this.f36093b.f36090b) ^ Integer.rotateLeft(this.f36094c.hashCode(), 3);
    }

    public final String toString() {
        String localDateTime = this.f36092a.toString();
        ZoneOffset zoneOffset = this.f36093b;
        String str = localDateTime + zoneOffset.f36091c;
        ZoneId zoneId = this.f36094c;
        if (zoneOffset == zoneId) {
            return str;
        }
        return str + "[" + zoneId.toString() + "]";
    }

    private Object writeReplace() {
        return new C8472q((byte) 6, this);
    }

    private void readObject(ObjectInputStream objectInputStream) {
        throw new InvalidObjectException("Deserialization via serialization delegate");
    }
}
