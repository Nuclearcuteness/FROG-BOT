package p304j$.time.chrono;

import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.util.List;
import p304j$.com.android.tools.p305r8.AbstractC8385a;
import p304j$.time.C8425d;
import p304j$.time.C8426e;
import p304j$.time.Instant;
import p304j$.time.LocalDate;
import p304j$.time.LocalDateTime;
import p304j$.time.LocalTime;
import p304j$.time.ZoneId;
import p304j$.time.ZoneOffset;
import p304j$.time.temporal.AbstractC8491p;
import p304j$.time.temporal.C8494s;
import p304j$.time.temporal.ChronoUnit;
import p304j$.time.temporal.EnumC8476a;
import p304j$.time.temporal.InterfaceC8490o;
import p304j$.time.temporal.InterfaceC8492q;
import p304j$.time.temporal.Temporal;
import p304j$.time.zone.C8498b;
import p304j$.time.zone.C8502f;
import p304j$.util.Objects;

/* renamed from: j$.time.chrono.j */
/* loaded from: classes2.dex */
public final class C8408j implements ChronoZonedDateTime, Serializable {
    private static final long serialVersionUID = -5261813987200935591L;

    /* renamed from: a */
    public final transient C8404f f36121a;

    /* renamed from: b */
    public final transient ZoneOffset f36122b;

    /* renamed from: c */
    public final transient ZoneId f36123c;

    @Override // p304j$.time.temporal.TemporalAccessor
    /* renamed from: q */
    public final /* synthetic */ int mo14079q(InterfaceC8490o interfaceC8490o) {
        return AbstractC8385a.m14052m(this, interfaceC8490o);
    }

    @Override // p304j$.time.chrono.ChronoZonedDateTime
    public final /* synthetic */ long toEpochSecond() {
        return AbstractC8385a.m14065z(this);
    }

    @Override // p304j$.time.temporal.TemporalAccessor
    /* renamed from: w */
    public final /* synthetic */ Object mo14081w(C8426e c8426e) {
        return AbstractC8385a.m14062w(this, c8426e);
    }

    @Override // java.lang.Comparable
    public final /* synthetic */ int compareTo(ChronoZonedDateTime<?> chronoZonedDateTime) {
        return AbstractC8385a.m14046g(this, chronoZonedDateTime);
    }

    /* renamed from: S */
    public static C8408j m14246S(ZoneId zoneId, ZoneOffset zoneOffset, C8404f c8404f) {
        Objects.m14410a(c8404f, "localDateTime");
        Objects.m14410a(zoneId, "zone");
        if (zoneId instanceof ZoneOffset) {
            return new C8408j(zoneId, (ZoneOffset) zoneId, c8404f);
        }
        C8502f mo14179T = zoneId.mo14179T();
        LocalDateTime m14122T = LocalDateTime.m14122T(c8404f);
        List m14393f = mo14179T.m14393f(m14122T);
        if (m14393f.size() == 1) {
            zoneOffset = (ZoneOffset) m14393f.get(0);
        } else if (m14393f.size() != 0) {
            if (zoneOffset == null || !m14393f.contains(zoneOffset)) {
                zoneOffset = (ZoneOffset) m14393f.get(0);
            }
            c8404f = c8404f;
        } else {
            Object m14392e = mo14179T.m14392e(m14122T);
            C8498b c8498b = m14392e instanceof C8498b ? (C8498b) m14392e : null;
            c8404f = c8404f.m14241U(c8404f.f36112a, 0L, 0L, C8425d.m14268q(c8498b.f36358d.f36090b - c8498b.f36357c.f36090b, 0).f36160a, 0L);
            zoneOffset = c8498b.f36358d;
        }
        Objects.m14410a(zoneOffset, "offset");
        return new C8408j(zoneId, zoneOffset, c8404f);
    }

    /* renamed from: T */
    public static C8408j m14247T(InterfaceC8409k interfaceC8409k, Instant instant, ZoneId zoneId) {
        ZoneOffset m14391d = zoneId.mo14179T().m14391d(instant);
        Objects.m14410a(m14391d, "offset");
        return new C8408j(zoneId, m14391d, (C8404f) interfaceC8409k.mo14233B(LocalDateTime.m14124W(instant.getEpochSecond(), instant.f36057b, m14391d)));
    }

    @Override // p304j$.time.temporal.TemporalAccessor
    /* renamed from: t */
    public final C8494s mo14080t(InterfaceC8490o interfaceC8490o) {
        if (interfaceC8490o instanceof EnumC8476a) {
            if (interfaceC8490o != EnumC8476a.INSTANT_SECONDS && interfaceC8490o != EnumC8476a.OFFSET_SECONDS) {
                return ((C8404f) mo14193G()).mo14080t(interfaceC8490o);
            }
            return ((EnumC8476a) interfaceC8490o).f36315b;
        }
        return interfaceC8490o.mo14356x(this);
    }

    /* renamed from: D */
    public static C8408j m14245D(InterfaceC8409k interfaceC8409k, Temporal temporal) {
        C8408j c8408j = (C8408j) temporal;
        if (interfaceC8409k.equals(c8408j.mo14197a())) {
            return c8408j;
        }
        throw new ClassCastException("Chronology mismatch, required: " + interfaceC8409k.mo14221n() + ", actual: " + c8408j.mo14197a().mo14221n());
    }

    @Override // p304j$.time.temporal.TemporalAccessor
    /* renamed from: x */
    public final long mo14082x(InterfaceC8490o interfaceC8490o) {
        if (interfaceC8490o instanceof EnumC8476a) {
            int i8 = AbstractC8406h.f36119a[((EnumC8476a) interfaceC8490o).ordinal()];
            if (i8 == 1) {
                return toEpochSecond();
            }
            if (i8 != 2) {
                return ((C8404f) mo14193G()).mo14082x(interfaceC8490o);
            }
            return mo14200i().f36090b;
        }
        return interfaceC8490o.mo14352q(this);
    }

    public C8408j(ZoneId zoneId, ZoneOffset zoneOffset, C8404f c8404f) {
        Objects.m14410a(c8404f, "dateTime");
        this.f36121a = c8404f;
        Objects.m14410a(zoneOffset, "offset");
        this.f36122b = zoneOffset;
        Objects.m14410a(zoneId, "zone");
        this.f36123c = zoneId;
    }

    @Override // p304j$.time.chrono.ChronoZonedDateTime
    /* renamed from: i */
    public final ZoneOffset mo14200i() {
        return this.f36122b;
    }

    @Override // p304j$.time.chrono.ChronoZonedDateTime
    /* renamed from: c */
    public final ChronoLocalDate mo14199c() {
        return ((C8404f) mo14193G()).mo14136c();
    }

    @Override // p304j$.time.chrono.ChronoZonedDateTime
    /* renamed from: b */
    public final LocalTime mo14198b() {
        return ((C8404f) mo14193G()).mo14134b();
    }

    @Override // p304j$.time.chrono.ChronoZonedDateTime
    /* renamed from: G */
    public final InterfaceC8402d mo14193G() {
        return this.f36121a;
    }

    @Override // p304j$.time.chrono.ChronoZonedDateTime
    /* renamed from: u */
    public final ZoneId mo14203u() {
        return this.f36123c;
    }

    @Override // p304j$.time.chrono.ChronoZonedDateTime
    /* renamed from: a */
    public final InterfaceC8409k mo14197a() {
        return mo14199c().mo14112a();
    }

    @Override // p304j$.time.chrono.ChronoZonedDateTime
    /* renamed from: k */
    public final ChronoZonedDateTime mo14202k(ZoneId zoneId) {
        return m14246S(zoneId, this.f36122b, this.f36121a);
    }

    @Override // p304j$.time.chrono.ChronoZonedDateTime
    /* renamed from: j */
    public final ChronoZonedDateTime mo14201j(ZoneId zoneId) {
        Objects.m14410a(zoneId, "zone");
        if (this.f36123c.equals(zoneId)) {
            return this;
        }
        C8404f c8404f = this.f36121a;
        c8404f.getClass();
        return m14247T(mo14197a(), AbstractC8385a.m14015A(c8404f, this.f36122b), zoneId);
    }

    @Override // p304j$.time.temporal.TemporalAccessor
    /* renamed from: g */
    public final boolean mo14078g(InterfaceC8490o interfaceC8490o) {
        if (interfaceC8490o instanceof EnumC8476a) {
            return true;
        }
        return interfaceC8490o != null && interfaceC8490o.mo14354t(this);
    }

    @Override // p304j$.time.temporal.Temporal
    /* renamed from: d */
    public final Temporal mo14089d(long j8, InterfaceC8490o interfaceC8490o) {
        if (!(interfaceC8490o instanceof EnumC8476a)) {
            return m14245D(mo14197a(), interfaceC8490o.mo14355w(this, j8));
        }
        EnumC8476a enumC8476a = (EnumC8476a) interfaceC8490o;
        int i8 = AbstractC8407i.f36120a[enumC8476a.ordinal()];
        if (i8 == 1) {
            return mo14090e(j8 - AbstractC8385a.m14065z(this), ChronoUnit.SECONDS);
        }
        ZoneId zoneId = this.f36123c;
        C8404f c8404f = this.f36121a;
        if (i8 != 2) {
            return m14246S(zoneId, this.f36122b, c8404f.mo14089d(j8, interfaceC8490o));
        }
        ZoneOffset m14185b0 = ZoneOffset.m14185b0(enumC8476a.f36315b.m14368a(j8, enumC8476a));
        c8404f.getClass();
        return m14247T(mo14197a(), AbstractC8385a.m14015A(c8404f, m14185b0), zoneId);
    }

    @Override // p304j$.time.temporal.Temporal
    /* renamed from: U, reason: merged with bridge method [inline-methods] */
    public final C8408j mo14090e(long j8, InterfaceC8492q interfaceC8492q) {
        if (interfaceC8492q instanceof ChronoUnit) {
            return m14245D(mo14197a(), this.f36121a.mo14090e(j8, interfaceC8492q).mo14077D(this));
        }
        return m14245D(mo14197a(), interfaceC8492q.mo14345o(this, j8));
    }

    @Override // p304j$.time.temporal.Temporal
    /* renamed from: f */
    public final long mo14091f(Temporal temporal, InterfaceC8492q interfaceC8492q) {
        Objects.m14410a(temporal, "endExclusive");
        ChronoZonedDateTime mo14232A = mo14197a().mo14232A(temporal);
        if (interfaceC8492q instanceof ChronoUnit) {
            return this.f36121a.mo14091f(mo14232A.mo14201j(this.f36122b).mo14193G(), interfaceC8492q);
        }
        Objects.m14410a(interfaceC8492q, "unit");
        return interfaceC8492q.between(this, mo14232A);
    }

    private Object writeReplace() {
        return new C8393D((byte) 3, this);
    }

    private void readObject(ObjectInputStream objectInputStream) {
        throw new InvalidObjectException("Deserialization via serialization delegate");
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof ChronoZonedDateTime) && AbstractC8385a.m14046g(this, (ChronoZonedDateTime) obj) == 0;
    }

    public final int hashCode() {
        return (this.f36121a.hashCode() ^ this.f36122b.f36090b) ^ Integer.rotateLeft(this.f36123c.hashCode(), 3);
    }

    public final String toString() {
        String c8404f = this.f36121a.toString();
        ZoneOffset zoneOffset = this.f36122b;
        String str = c8404f + zoneOffset.f36091c;
        ZoneId zoneId = this.f36123c;
        if (zoneOffset == zoneId) {
            return str;
        }
        return str + "[" + zoneId.toString() + "]";
    }

    @Override // p304j$.time.temporal.Temporal
    /* renamed from: s */
    public final Temporal mo14093s(LocalDate localDate) {
        return m14245D(mo14197a(), localDate.mo14077D(this));
    }

    @Override // p304j$.time.temporal.Temporal
    /* renamed from: o */
    public final Temporal mo14092o(long j8, ChronoUnit chronoUnit) {
        return m14245D(mo14197a(), AbstractC8491p.m14362b(this, j8, chronoUnit));
    }

    @Override // p304j$.time.chrono.ChronoZonedDateTime
    public final Instant toInstant() {
        return Instant.m14085U(toEpochSecond(), mo14198b().f36074d);
    }
}
