package p304j$.time;

import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import p304j$.com.android.tools.p305r8.AbstractC8385a;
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
public final class Instant implements Temporal, InterfaceC8487l, Comparable<Instant>, Serializable {

    /* renamed from: c */
    public static final Instant f36055c = new Instant(0, 0);
    private static final long serialVersionUID = -665713676816604388L;

    /* renamed from: a */
    public final long f36056a;

    /* renamed from: b */
    public final int f36057b;

    public static Instant now() {
        C8387a.f36095b.getClass();
        return ofEpochMilli(System.currentTimeMillis());
    }

    static {
        m14085U(-31557014167219200L, 0L);
        m14085U(31556889864403199L, 999999999L);
    }

    public static Instant ofEpochSecond(long j8) {
        return m14083S(j8, 0);
    }

    /* renamed from: U */
    public static Instant m14085U(long j8, long j9) {
        return m14083S(AbstractC8385a.m14029O(j8, AbstractC8385a.m14034T(j9, 1000000000L)), (int) AbstractC8385a.m14033S(j9, 1000000000L));
    }

    public static Instant ofEpochMilli(long j8) {
        long j9 = 1000;
        return m14083S(AbstractC8385a.m14034T(j8, j9), ((int) AbstractC8385a.m14033S(j8, j9)) * 1000000);
    }

    /* renamed from: T */
    public static Instant m14084T(TemporalAccessor temporalAccessor) {
        if (temporalAccessor instanceof Instant) {
            return (Instant) temporalAccessor;
        }
        Objects.m14410a(temporalAccessor, "temporal");
        try {
            return m14085U(temporalAccessor.mo14082x(EnumC8476a.INSTANT_SECONDS), temporalAccessor.mo14079q(EnumC8476a.NANO_OF_SECOND));
        } catch (C8388b e3) {
            throw new C8388b("Unable to obtain Instant from TemporalAccessor: " + temporalAccessor + " of type " + temporalAccessor.getClass().getName(), e3);
        }
    }

    public static Instant parse(CharSequence charSequence) {
        return (Instant) DateTimeFormatter.f36174j.m14277a(charSequence, new C8426e(0));
    }

    /* renamed from: S */
    public static Instant m14083S(long j8, int i8) {
        if ((i8 | j8) == 0) {
            return f36055c;
        }
        if (j8 < -31557014167219200L || j8 > 31556889864403199L) {
            throw new C8388b("Instant exceeds minimum or maximum instant");
        }
        return new Instant(j8, i8);
    }

    public Instant(long j8, int i8) {
        this.f36056a = j8;
        this.f36057b = i8;
    }

    @Override // p304j$.time.temporal.TemporalAccessor
    /* renamed from: g */
    public final boolean mo14078g(InterfaceC8490o interfaceC8490o) {
        return interfaceC8490o instanceof EnumC8476a ? interfaceC8490o == EnumC8476a.INSTANT_SECONDS || interfaceC8490o == EnumC8476a.NANO_OF_SECOND || interfaceC8490o == EnumC8476a.MICRO_OF_SECOND || interfaceC8490o == EnumC8476a.MILLI_OF_SECOND : interfaceC8490o != null && interfaceC8490o.mo14354t(this);
    }

    @Override // p304j$.time.temporal.TemporalAccessor
    /* renamed from: t */
    public final C8494s mo14080t(InterfaceC8490o interfaceC8490o) {
        return AbstractC8491p.m14364d(this, interfaceC8490o);
    }

    @Override // p304j$.time.temporal.TemporalAccessor
    /* renamed from: q */
    public final int mo14079q(InterfaceC8490o interfaceC8490o) {
        if (!(interfaceC8490o instanceof EnumC8476a)) {
            return AbstractC8491p.m14364d(this, interfaceC8490o).m14368a(interfaceC8490o.mo14352q(this), interfaceC8490o);
        }
        int i8 = AbstractC8427f.f36163a[((EnumC8476a) interfaceC8490o).ordinal()];
        int i9 = this.f36057b;
        if (i8 == 1) {
            return i9;
        }
        if (i8 == 2) {
            return i9 / 1000;
        }
        if (i8 == 3) {
            return i9 / 1000000;
        }
        if (i8 == 4) {
            EnumC8476a enumC8476a = EnumC8476a.INSTANT_SECONDS;
            enumC8476a.f36315b.m14368a(this.f36056a, enumC8476a);
        }
        throw new C8493r(AbstractC8389c.m14204a("Unsupported field: ", interfaceC8490o));
    }

    @Override // p304j$.time.temporal.TemporalAccessor
    /* renamed from: x */
    public final long mo14082x(InterfaceC8490o interfaceC8490o) {
        int i8;
        if (!(interfaceC8490o instanceof EnumC8476a)) {
            return interfaceC8490o.mo14352q(this);
        }
        int i9 = AbstractC8427f.f36163a[((EnumC8476a) interfaceC8490o).ordinal()];
        int i10 = this.f36057b;
        if (i9 == 1) {
            return i10;
        }
        if (i9 == 2) {
            i8 = i10 / 1000;
        } else {
            if (i9 != 3) {
                if (i9 == 4) {
                    return this.f36056a;
                }
                throw new C8493r(AbstractC8389c.m14204a("Unsupported field: ", interfaceC8490o));
            }
            i8 = i10 / 1000000;
        }
        return i8;
    }

    public long getEpochSecond() {
        return this.f36056a;
    }

    @Override // p304j$.time.temporal.Temporal
    /* renamed from: s */
    public final Temporal mo14093s(LocalDate localDate) {
        localDate.getClass();
        return (Instant) AbstractC8385a.m14040a(localDate, this);
    }

    @Override // p304j$.time.temporal.Temporal
    /* renamed from: d */
    public final Temporal mo14089d(long j8, InterfaceC8490o interfaceC8490o) {
        if (!(interfaceC8490o instanceof EnumC8476a)) {
            return (Instant) interfaceC8490o.mo14355w(this, j8);
        }
        EnumC8476a enumC8476a = (EnumC8476a) interfaceC8490o;
        enumC8476a.m14349S(j8);
        int i8 = AbstractC8427f.f36163a[enumC8476a.ordinal()];
        int i9 = this.f36057b;
        long j9 = this.f36056a;
        if (i8 != 1) {
            if (i8 == 2) {
                int i10 = ((int) j8) * 1000;
                if (i10 != i9) {
                    return m14083S(j9, i10);
                }
            } else if (i8 == 3) {
                int i11 = ((int) j8) * 1000000;
                if (i11 != i9) {
                    return m14083S(j9, i11);
                }
            } else {
                if (i8 != 4) {
                    throw new C8493r(AbstractC8389c.m14204a("Unsupported field: ", interfaceC8490o));
                }
                if (j8 != j9) {
                    return m14083S(j8, i9);
                }
            }
        } else if (j8 != i9) {
            return m14083S(j9, (int) j8);
        }
        return this;
    }

    @Override // p304j$.time.temporal.Temporal
    /* renamed from: W, reason: merged with bridge method [inline-methods] */
    public final Instant mo14090e(long j8, InterfaceC8492q interfaceC8492q) {
        if (!(interfaceC8492q instanceof ChronoUnit)) {
            return (Instant) interfaceC8492q.mo14345o(this, j8);
        }
        switch (AbstractC8427f.f36164b[((ChronoUnit) interfaceC8492q).ordinal()]) {
            case 1:
                return m14086V(0L, j8);
            case 2:
                return m14086V(j8 / 1000000, (j8 % 1000000) * 1000);
            case 3:
                return m14086V(j8 / 1000, (j8 % 1000) * 1000000);
            case 4:
                return m14086V(j8, 0L);
            case 5:
                return m14086V(AbstractC8385a.m14035U(j8, 60), 0L);
            case 6:
                return m14086V(AbstractC8385a.m14035U(j8, 3600), 0L);
            case 7:
                return m14086V(AbstractC8385a.m14035U(j8, 43200), 0L);
            case 8:
                return m14086V(AbstractC8385a.m14035U(j8, 86400), 0L);
            default:
                throw new C8493r("Unsupported unit: " + interfaceC8492q);
        }
    }

    /* renamed from: V */
    public final Instant m14086V(long j8, long j9) {
        if ((j8 | j9) == 0) {
            return this;
        }
        return m14085U(AbstractC8385a.m14029O(AbstractC8385a.m14029O(this.f36056a, j8), j9 / 1000000000), this.f36057b + (j9 % 1000000000));
    }

    @Override // p304j$.time.temporal.Temporal
    /* renamed from: o */
    public final Temporal mo14092o(long j8, ChronoUnit chronoUnit) {
        return j8 == Long.MIN_VALUE ? mo14090e(Long.MAX_VALUE, chronoUnit).mo14090e(1L, chronoUnit) : mo14090e(-j8, chronoUnit);
    }

    @Override // p304j$.time.temporal.TemporalAccessor
    /* renamed from: w */
    public final Object mo14081w(C8426e c8426e) {
        if (c8426e == AbstractC8491p.f36334c) {
            return ChronoUnit.NANOS;
        }
        if (c8426e == AbstractC8491p.f36333b || c8426e == AbstractC8491p.f36332a || c8426e == AbstractC8491p.f36336e || c8426e == AbstractC8491p.f36335d || c8426e == AbstractC8491p.f36337f || c8426e == AbstractC8491p.f36338g) {
            return null;
        }
        return c8426e.m14269i(this);
    }

    @Override // p304j$.time.temporal.InterfaceC8487l
    /* renamed from: D */
    public final Temporal mo14077D(Temporal temporal) {
        return temporal.mo14089d(this.f36056a, EnumC8476a.INSTANT_SECONDS).mo14089d(this.f36057b, EnumC8476a.NANO_OF_SECOND);
    }

    @Override // p304j$.time.temporal.Temporal
    /* renamed from: f */
    public final long mo14091f(Temporal temporal, InterfaceC8492q interfaceC8492q) {
        Instant m14084T = m14084T(temporal);
        if (interfaceC8492q instanceof ChronoUnit) {
            int i8 = AbstractC8427f.f36164b[((ChronoUnit) interfaceC8492q).ordinal()];
            int i9 = this.f36057b;
            long j8 = this.f36056a;
            switch (i8) {
                case 1:
                    return AbstractC8385a.m14029O(AbstractC8385a.m14035U(AbstractC8385a.m14036V(m14084T.f36056a, j8), 1000000000L), m14084T.f36057b - i9);
                case 2:
                    return AbstractC8385a.m14029O(AbstractC8385a.m14035U(AbstractC8385a.m14036V(m14084T.f36056a, j8), 1000000000L), m14084T.f36057b - i9) / 1000;
                case 3:
                    return AbstractC8385a.m14036V(m14084T.toEpochMilli(), toEpochMilli());
                case 4:
                    return m14088X(m14084T);
                case 5:
                    return m14088X(m14084T) / 60;
                case 6:
                    return m14088X(m14084T) / 3600;
                case 7:
                    return m14088X(m14084T) / 43200;
                case 8:
                    return m14088X(m14084T) / 86400;
                default:
                    throw new C8493r("Unsupported unit: " + interfaceC8492q);
            }
        }
        return interfaceC8492q.between(this, m14084T);
    }

    /* renamed from: X */
    public final long m14088X(Instant instant) {
        long m14036V = AbstractC8385a.m14036V(instant.f36056a, this.f36056a);
        long j8 = instant.f36057b - this.f36057b;
        return (m14036V <= 0 || j8 >= 0) ? (m14036V >= 0 || j8 <= 0) ? m14036V : m14036V + 1 : m14036V - 1;
    }

    public ZonedDateTime atZone(ZoneId zoneId) {
        return ZonedDateTime.m14191T(this, zoneId);
    }

    public long toEpochMilli() {
        int i8 = this.f36057b;
        long j8 = this.f36056a;
        return (j8 >= 0 || i8 <= 0) ? AbstractC8385a.m14029O(AbstractC8385a.m14035U(j8, 1000), i8 / 1000000) : AbstractC8385a.m14029O(AbstractC8385a.m14035U(j8 + 1, 1000), (i8 / 1000000) - 1000);
    }

    @Override // java.lang.Comparable
    public int compareTo(Instant instant) {
        int compare = Long.compare(this.f36056a, instant.f36056a);
        return compare != 0 ? compare : this.f36057b - instant.f36057b;
    }

    public boolean isAfter(Instant instant) {
        return compareTo(instant) > 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof Instant) {
            Instant instant = (Instant) obj;
            if (this.f36056a == instant.f36056a && this.f36057b == instant.f36057b) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        long j8 = this.f36056a;
        return (this.f36057b * 51) + ((int) (j8 ^ (j8 >>> 32)));
    }

    public final String toString() {
        return DateTimeFormatter.f36174j.format(this);
    }

    private Object writeReplace() {
        return new C8472q((byte) 2, this);
    }

    private void readObject(ObjectInputStream objectInputStream) {
        throw new InvalidObjectException("Deserialization via serialization delegate");
    }
}
