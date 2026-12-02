package p304j$.time;

import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import p304j$.com.android.tools.p305r8.AbstractC8385a;
import p304j$.time.temporal.AbstractC8491p;
import p304j$.time.temporal.C8493r;
import p304j$.time.temporal.C8494s;
import p304j$.time.temporal.ChronoUnit;
import p304j$.time.temporal.EnumC8476a;
import p304j$.time.temporal.InterfaceC8487l;
import p304j$.time.temporal.InterfaceC8490o;
import p304j$.time.temporal.InterfaceC8492q;
import p304j$.time.temporal.Temporal;
import p304j$.util.Objects;

/* renamed from: j$.time.o */
/* loaded from: classes2.dex */
public final class C8470o implements Temporal, InterfaceC8487l, Comparable, Serializable {

    /* renamed from: c */
    public static final /* synthetic */ int f36287c = 0;
    private static final long serialVersionUID = 7264499704384272492L;

    /* renamed from: a */
    public final LocalTime f36288a;

    /* renamed from: b */
    public final ZoneOffset f36289b;

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        C8470o c8470o = (C8470o) obj;
        boolean equals = this.f36289b.equals(c8470o.f36289b);
        LocalTime localTime = this.f36288a;
        LocalTime localTime2 = c8470o.f36288a;
        if (equals) {
            return localTime.compareTo(localTime2);
        }
        int compare = Long.compare(m14340T(), c8470o.m14340T());
        return compare == 0 ? localTime.compareTo(localTime2) : compare;
    }

    static {
        LocalTime localTime = LocalTime.f36067e;
        ZoneOffset zoneOffset = ZoneOffset.f36089g;
        localTime.getClass();
        new C8470o(localTime, zoneOffset);
        LocalTime localTime2 = LocalTime.f36068f;
        ZoneOffset zoneOffset2 = ZoneOffset.f36088f;
        localTime2.getClass();
        new C8470o(localTime2, zoneOffset2);
    }

    @Override // p304j$.time.temporal.Temporal
    /* renamed from: f */
    public final long mo14091f(Temporal temporal, InterfaceC8492q interfaceC8492q) {
        C8470o c8470o;
        if (temporal instanceof C8470o) {
            c8470o = (C8470o) temporal;
        } else {
            try {
                c8470o = new C8470o(LocalTime.m14140U(temporal), ZoneOffset.m14182Y(temporal));
            } catch (C8388b e3) {
                throw new C8388b("Unable to obtain OffsetTime from TemporalAccessor: " + temporal + " of type " + temporal.getClass().getName(), e3);
            }
        }
        if (interfaceC8492q instanceof ChronoUnit) {
            long m14340T = c8470o.m14340T() - m14340T();
            switch (AbstractC8469n.f36286a[((ChronoUnit) interfaceC8492q).ordinal()]) {
                case 1:
                    return m14340T;
                case 2:
                    return m14340T / 1000;
                case 3:
                    return m14340T / 1000000;
                case 4:
                    return m14340T / 1000000000;
                case 5:
                    return m14340T / 60000000000L;
                case 6:
                    return m14340T / 3600000000000L;
                case 7:
                    return m14340T / 43200000000000L;
                default:
                    throw new C8493r("Unsupported unit: " + interfaceC8492q);
            }
        }
        return interfaceC8492q.between(this, c8470o);
    }

    public C8470o(LocalTime localTime, ZoneOffset zoneOffset) {
        Objects.m14410a(localTime, "time");
        this.f36288a = localTime;
        Objects.m14410a(zoneOffset, "offset");
        this.f36289b = zoneOffset;
    }

    /* renamed from: U */
    public final C8470o m14341U(LocalTime localTime, ZoneOffset zoneOffset) {
        return (this.f36288a == localTime && this.f36289b.equals(zoneOffset)) ? this : new C8470o(localTime, zoneOffset);
    }

    @Override // p304j$.time.temporal.TemporalAccessor
    /* renamed from: g */
    public final boolean mo14078g(InterfaceC8490o interfaceC8490o) {
        return interfaceC8490o instanceof EnumC8476a ? ((EnumC8476a) interfaceC8490o).m14350T() || interfaceC8490o == EnumC8476a.OFFSET_SECONDS : interfaceC8490o != null && interfaceC8490o.mo14354t(this);
    }

    @Override // p304j$.time.temporal.TemporalAccessor
    /* renamed from: t */
    public final C8494s mo14080t(InterfaceC8490o interfaceC8490o) {
        if (interfaceC8490o instanceof EnumC8476a) {
            if (interfaceC8490o != EnumC8476a.OFFSET_SECONDS) {
                LocalTime localTime = this.f36288a;
                localTime.getClass();
                return AbstractC8491p.m14364d(localTime, interfaceC8490o);
            }
            return ((EnumC8476a) interfaceC8490o).f36315b;
        }
        return interfaceC8490o.mo14356x(this);
    }

    @Override // p304j$.time.temporal.TemporalAccessor
    /* renamed from: q */
    public final int mo14079q(InterfaceC8490o interfaceC8490o) {
        return AbstractC8491p.m14361a(this, interfaceC8490o);
    }

    @Override // p304j$.time.temporal.TemporalAccessor
    /* renamed from: x */
    public final long mo14082x(InterfaceC8490o interfaceC8490o) {
        if (interfaceC8490o instanceof EnumC8476a) {
            if (interfaceC8490o == EnumC8476a.OFFSET_SECONDS) {
                return this.f36289b.f36090b;
            }
            return this.f36288a.mo14082x(interfaceC8490o);
        }
        return interfaceC8490o.mo14352q(this);
    }

    @Override // p304j$.time.temporal.Temporal
    /* renamed from: s */
    public final Temporal mo14093s(LocalDate localDate) {
        localDate.getClass();
        return (C8470o) AbstractC8385a.m14040a(localDate, this);
    }

    @Override // p304j$.time.temporal.Temporal
    /* renamed from: d */
    public final Temporal mo14089d(long j8, InterfaceC8490o interfaceC8490o) {
        if (interfaceC8490o instanceof EnumC8476a) {
            EnumC8476a enumC8476a = EnumC8476a.OFFSET_SECONDS;
            LocalTime localTime = this.f36288a;
            if (interfaceC8490o == enumC8476a) {
                EnumC8476a enumC8476a2 = (EnumC8476a) interfaceC8490o;
                return m14341U(localTime, ZoneOffset.m14185b0(enumC8476a2.f36315b.m14368a(j8, enumC8476a2)));
            }
            return m14341U(localTime.mo14089d(j8, interfaceC8490o), this.f36289b);
        }
        return (C8470o) interfaceC8490o.mo14355w(this, j8);
    }

    @Override // p304j$.time.temporal.Temporal
    /* renamed from: S, reason: merged with bridge method [inline-methods] */
    public final C8470o mo14090e(long j8, InterfaceC8492q interfaceC8492q) {
        if (interfaceC8492q instanceof ChronoUnit) {
            return m14341U(this.f36288a.mo14090e(j8, interfaceC8492q), this.f36289b);
        }
        return (C8470o) interfaceC8492q.mo14345o(this, j8);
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
            return this.f36289b;
        }
        if (((c8426e == AbstractC8491p.f36332a) || (c8426e == AbstractC8491p.f36333b)) || c8426e == AbstractC8491p.f36337f) {
            return null;
        }
        if (c8426e == AbstractC8491p.f36338g) {
            return this.f36288a;
        }
        if (c8426e == AbstractC8491p.f36334c) {
            return ChronoUnit.NANOS;
        }
        return c8426e.m14269i(this);
    }

    @Override // p304j$.time.temporal.InterfaceC8487l
    /* renamed from: D */
    public final Temporal mo14077D(Temporal temporal) {
        return temporal.mo14089d(this.f36288a.m14152e0(), EnumC8476a.NANO_OF_DAY).mo14089d(this.f36289b.f36090b, EnumC8476a.OFFSET_SECONDS);
    }

    /* renamed from: T */
    public final long m14340T() {
        return this.f36288a.m14152e0() - (this.f36289b.f36090b * 1000000000);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C8470o) {
            C8470o c8470o = (C8470o) obj;
            if (this.f36288a.equals(c8470o.f36288a) && this.f36289b.equals(c8470o.f36289b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.f36288a.hashCode() ^ this.f36289b.f36090b;
    }

    public final String toString() {
        return this.f36288a.toString() + this.f36289b.f36091c;
    }

    private Object writeReplace() {
        return new C8472q((byte) 9, this);
    }

    private void readObject(ObjectInputStream objectInputStream) {
        throw new InvalidObjectException("Deserialization via serialization delegate");
    }
}
