package p304j$.time;

import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import p304j$.com.android.tools.p305r8.AbstractC8385a;
import p304j$.time.chrono.C8416r;
import p304j$.time.format.DateTimeFormatter;
import p304j$.time.temporal.AbstractC8491p;
import p304j$.time.temporal.C8493r;
import p304j$.time.temporal.C8494s;
import p304j$.time.temporal.ChronoUnit;
import p304j$.time.temporal.EnumC8476a;
import p304j$.time.temporal.InterfaceC8487l;
import p304j$.time.temporal.InterfaceC8490o;
import p304j$.time.temporal.InterfaceC8492q;
import p304j$.time.temporal.Temporal;
import p304j$.time.temporal.TemporalAccessor;
import p304j$.util.Objects;

/* loaded from: classes2.dex */
public final class OffsetDateTime implements Temporal, InterfaceC8487l, Comparable<OffsetDateTime>, Serializable {

    /* renamed from: c */
    public static final /* synthetic */ int f36077c = 0;
    private static final long serialVersionUID = 2287754244819255394L;

    /* renamed from: a */
    public final LocalDateTime f36078a;

    /* renamed from: b */
    public final ZoneOffset f36079b;

    @Override // java.lang.Comparable
    public final int compareTo(OffsetDateTime offsetDateTime) {
        int compare;
        OffsetDateTime offsetDateTime2 = offsetDateTime;
        boolean equals = this.f36079b.equals(offsetDateTime2.f36079b);
        LocalDateTime localDateTime = this.f36078a;
        LocalDateTime localDateTime2 = offsetDateTime2.f36078a;
        if (equals) {
            compare = localDateTime.compareTo(localDateTime2);
        } else {
            compare = Long.compare(toEpochSecond(), offsetDateTime2.toEpochSecond());
            if (compare == 0) {
                compare = localDateTime.f36066b.f36074d - localDateTime2.f36066b.f36074d;
            }
        }
        return compare == 0 ? localDateTime.compareTo(localDateTime2) : compare;
    }

    static {
        LocalDateTime localDateTime = LocalDateTime.f36063c;
        ZoneOffset zoneOffset = ZoneOffset.f36089g;
        localDateTime.getClass();
        new OffsetDateTime(localDateTime, zoneOffset);
        LocalDateTime localDateTime2 = LocalDateTime.f36064d;
        ZoneOffset zoneOffset2 = ZoneOffset.f36088f;
        localDateTime2.getClass();
        new OffsetDateTime(localDateTime2, zoneOffset2);
    }

    /* renamed from: T */
    public static OffsetDateTime m14161T(Instant instant, ZoneId zoneId) {
        Objects.m14410a(instant, "instant");
        Objects.m14410a(zoneId, "zone");
        ZoneOffset m14391d = zoneId.mo14179T().m14391d(instant);
        return new OffsetDateTime(LocalDateTime.m14124W(instant.getEpochSecond(), instant.f36057b, m14391d), m14391d);
    }

    /* renamed from: S */
    public static OffsetDateTime m14160S(TemporalAccessor temporalAccessor) {
        if (temporalAccessor instanceof OffsetDateTime) {
            return (OffsetDateTime) temporalAccessor;
        }
        try {
            ZoneOffset m14182Y = ZoneOffset.m14182Y(temporalAccessor);
            LocalDate localDate = (LocalDate) temporalAccessor.mo14081w(AbstractC8491p.f36337f);
            LocalTime localTime = (LocalTime) temporalAccessor.mo14081w(AbstractC8491p.f36338g);
            if (localDate != null && localTime != null) {
                return new OffsetDateTime(LocalDateTime.m14123V(localDate, localTime), m14182Y);
            }
            return m14161T(Instant.m14084T(temporalAccessor), m14182Y);
        } catch (C8388b e3) {
            throw new C8388b("Unable to obtain OffsetDateTime from TemporalAccessor: " + temporalAccessor + " of type " + temporalAccessor.getClass().getName(), e3);
        }
    }

    public static OffsetDateTime parse(CharSequence charSequence) {
        DateTimeFormatter dateTimeFormatter = DateTimeFormatter.f36173i;
        Objects.m14410a(dateTimeFormatter, "formatter");
        return (OffsetDateTime) dateTimeFormatter.m14277a(charSequence, new C8426e(3));
    }

    public OffsetDateTime(LocalDateTime localDateTime, ZoneOffset zoneOffset) {
        Objects.m14410a(localDateTime, "dateTime");
        this.f36078a = localDateTime;
        Objects.m14410a(zoneOffset, "offset");
        this.f36079b = zoneOffset;
    }

    /* renamed from: V */
    public final OffsetDateTime m14163V(LocalDateTime localDateTime, ZoneOffset zoneOffset) {
        return (this.f36078a == localDateTime && this.f36079b.equals(zoneOffset)) ? this : new OffsetDateTime(localDateTime, zoneOffset);
    }

    @Override // p304j$.time.temporal.TemporalAccessor
    /* renamed from: g */
    public final boolean mo14078g(InterfaceC8490o interfaceC8490o) {
        if (interfaceC8490o instanceof EnumC8476a) {
            return true;
        }
        return interfaceC8490o != null && interfaceC8490o.mo14354t(this);
    }

    @Override // p304j$.time.temporal.TemporalAccessor
    /* renamed from: t */
    public final C8494s mo14080t(InterfaceC8490o interfaceC8490o) {
        if (interfaceC8490o instanceof EnumC8476a) {
            if (interfaceC8490o != EnumC8476a.INSTANT_SECONDS && interfaceC8490o != EnumC8476a.OFFSET_SECONDS) {
                return this.f36078a.mo14080t(interfaceC8490o);
            }
            return ((EnumC8476a) interfaceC8490o).f36315b;
        }
        return interfaceC8490o.mo14356x(this);
    }

    @Override // p304j$.time.temporal.TemporalAccessor
    /* renamed from: q */
    public final int mo14079q(InterfaceC8490o interfaceC8490o) {
        if (interfaceC8490o instanceof EnumC8476a) {
            int i8 = AbstractC8468m.f36285a[((EnumC8476a) interfaceC8490o).ordinal()];
            if (i8 == 1) {
                throw new C8493r("Invalid field 'InstantSeconds' for get() method, use getLong() instead");
            }
            if (i8 == 2) {
                return this.f36079b.f36090b;
            }
            return this.f36078a.mo14079q(interfaceC8490o);
        }
        return AbstractC8491p.m14361a(this, interfaceC8490o);
    }

    @Override // p304j$.time.temporal.TemporalAccessor
    /* renamed from: x */
    public final long mo14082x(InterfaceC8490o interfaceC8490o) {
        if (interfaceC8490o instanceof EnumC8476a) {
            int i8 = AbstractC8468m.f36285a[((EnumC8476a) interfaceC8490o).ordinal()];
            if (i8 == 1) {
                return toEpochSecond();
            }
            if (i8 == 2) {
                return this.f36079b.f36090b;
            }
            return this.f36078a.mo14082x(interfaceC8490o);
        }
        return interfaceC8490o.mo14352q(this);
    }

    public int getYear() {
        return this.f36078a.f36065a.getYear();
    }

    @Override // p304j$.time.temporal.Temporal
    /* renamed from: s */
    public final Temporal mo14093s(LocalDate localDate) {
        boolean m14205b = AbstractC8389c.m14205b(localDate);
        LocalDateTime localDateTime = this.f36078a;
        ZoneOffset zoneOffset = this.f36079b;
        if (m14205b) {
            return m14163V(localDateTime.mo14093s(localDate), zoneOffset);
        }
        localDate.getClass();
        return (OffsetDateTime) AbstractC8385a.m14040a(localDate, this);
    }

    @Override // p304j$.time.temporal.Temporal
    /* renamed from: d */
    public final Temporal mo14089d(long j8, InterfaceC8490o interfaceC8490o) {
        if (interfaceC8490o instanceof EnumC8476a) {
            EnumC8476a enumC8476a = (EnumC8476a) interfaceC8490o;
            int i8 = AbstractC8468m.f36285a[enumC8476a.ordinal()];
            ZoneOffset zoneOffset = this.f36079b;
            LocalDateTime localDateTime = this.f36078a;
            if (i8 == 1) {
                return m14161T(Instant.m14085U(j8, localDateTime.f36066b.f36074d), zoneOffset);
            }
            if (i8 == 2) {
                return m14163V(localDateTime, ZoneOffset.m14185b0(enumC8476a.f36315b.m14368a(j8, enumC8476a)));
            }
            return m14163V(localDateTime.mo14089d(j8, interfaceC8490o), zoneOffset);
        }
        return (OffsetDateTime) interfaceC8490o.mo14355w(this, j8);
    }

    @Override // p304j$.time.temporal.Temporal
    /* renamed from: U, reason: merged with bridge method [inline-methods] */
    public final OffsetDateTime mo14090e(long j8, InterfaceC8492q interfaceC8492q) {
        if (interfaceC8492q instanceof ChronoUnit) {
            return m14163V(this.f36078a.mo14090e(j8, interfaceC8492q), this.f36079b);
        }
        return (OffsetDateTime) interfaceC8492q.mo14345o(this, j8);
    }

    @Override // p304j$.time.temporal.Temporal
    /* renamed from: o */
    public final Temporal mo14092o(long j8, ChronoUnit chronoUnit) {
        return j8 == Long.MIN_VALUE ? mo14090e(Long.MAX_VALUE, chronoUnit).mo14090e(1L, chronoUnit) : mo14090e(-j8, chronoUnit);
    }

    @Override // p304j$.time.temporal.TemporalAccessor
    /* renamed from: w */
    public final Object mo14081w(C8426e c8426e) {
        if (c8426e == AbstractC8491p.f36335d || c8426e == AbstractC8491p.f36336e) {
            return this.f36079b;
        }
        if (c8426e == AbstractC8491p.f36332a) {
            return null;
        }
        C8426e c8426e2 = AbstractC8491p.f36337f;
        LocalDateTime localDateTime = this.f36078a;
        if (c8426e == c8426e2) {
            return localDateTime.f36065a;
        }
        if (c8426e == AbstractC8491p.f36338g) {
            return localDateTime.f36066b;
        }
        if (c8426e == AbstractC8491p.f36333b) {
            return C8416r.f36142c;
        }
        if (c8426e == AbstractC8491p.f36334c) {
            return ChronoUnit.NANOS;
        }
        return c8426e.m14269i(this);
    }

    @Override // p304j$.time.temporal.InterfaceC8487l
    /* renamed from: D */
    public final Temporal mo14077D(Temporal temporal) {
        EnumC8476a enumC8476a = EnumC8476a.EPOCH_DAY;
        LocalDateTime localDateTime = this.f36078a;
        return temporal.mo14089d(localDateTime.f36065a.toEpochDay(), enumC8476a).mo14089d(localDateTime.f36066b.m14152e0(), EnumC8476a.NANO_OF_DAY).mo14089d(this.f36079b.f36090b, EnumC8476a.OFFSET_SECONDS);
    }

    @Override // p304j$.time.temporal.Temporal
    /* renamed from: f */
    public final long mo14091f(Temporal temporal, InterfaceC8492q interfaceC8492q) {
        OffsetDateTime m14160S = m14160S(temporal);
        if (interfaceC8492q instanceof ChronoUnit) {
            ZoneOffset zoneOffset = m14160S.f36079b;
            ZoneOffset zoneOffset2 = this.f36079b;
            if (!zoneOffset2.equals(zoneOffset)) {
                m14160S = new OffsetDateTime(m14160S.f36078a.m14130Y(zoneOffset2.f36090b - zoneOffset.f36090b), zoneOffset2);
            }
            return this.f36078a.mo14091f(m14160S.f36078a, interfaceC8492q);
        }
        return interfaceC8492q.between(this, m14160S);
    }

    public Instant toInstant() {
        LocalDateTime localDateTime = this.f36078a;
        localDateTime.getClass();
        return AbstractC8385a.m14015A(localDateTime, this.f36079b);
    }

    public long toEpochSecond() {
        LocalDateTime localDateTime = this.f36078a;
        localDateTime.getClass();
        return AbstractC8385a.m14064y(localDateTime, this.f36079b);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof OffsetDateTime) {
            OffsetDateTime offsetDateTime = (OffsetDateTime) obj;
            if (this.f36078a.equals(offsetDateTime.f36078a) && this.f36079b.equals(offsetDateTime.f36079b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.f36078a.hashCode() ^ this.f36079b.f36090b;
    }

    public final String toString() {
        return this.f36078a.toString() + this.f36079b.f36091c;
    }

    private Object writeReplace() {
        return new C8472q((byte) 10, this);
    }

    private void readObject(ObjectInputStream objectInputStream) {
        throw new InvalidObjectException("Deserialization via serialization delegate");
    }
}
