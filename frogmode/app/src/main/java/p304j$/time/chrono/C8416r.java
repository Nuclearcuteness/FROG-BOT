package p304j$.time.chrono;

import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.util.List;
import java.util.Map;
import p304j$.com.android.tools.p305r8.AbstractC8385a;
import p304j$.time.C8388b;
import p304j$.time.Instant;
import p304j$.time.LocalDate;
import p304j$.time.LocalDateTime;
import p304j$.time.Month;
import p304j$.time.Year;
import p304j$.time.ZoneId;
import p304j$.time.ZonedDateTime;
import p304j$.time.format.EnumC8433F;
import p304j$.time.temporal.C8494s;
import p304j$.time.temporal.EnumC8476a;
import p304j$.time.temporal.Temporal;
import p304j$.time.temporal.TemporalAccessor;

/* renamed from: j$.time.chrono.r */
/* loaded from: classes2.dex */
public final class C8416r extends AbstractC8399a implements Serializable {

    /* renamed from: c */
    public static final C8416r f36142c = new C8416r();
    private static final long serialVersionUID = -1440403870442975015L;

    @Override // p304j$.time.chrono.InterfaceC8409k
    /* renamed from: R */
    public final InterfaceC8410l mo14218R(int i8) {
        if (i8 == 0) {
            return EnumC8417s.BCE;
        }
        if (i8 == 1) {
            return EnumC8417s.f36143CE;
        }
        throw new C8388b("Invalid era: " + i8);
    }

    @Override // p304j$.time.chrono.InterfaceC8409k
    /* renamed from: n */
    public final String mo14221n() {
        return "ISO";
    }

    @Override // p304j$.time.chrono.InterfaceC8409k
    /* renamed from: v */
    public final String mo14224v() {
        return "iso8601";
    }

    @Override // p304j$.time.chrono.InterfaceC8409k
    /* renamed from: H */
    public final ChronoLocalDate mo14212H(int i8, int i9, int i10) {
        return LocalDate.m14100of(i8, i9, i10);
    }

    @Override // p304j$.time.chrono.InterfaceC8409k
    /* renamed from: y */
    public final ChronoLocalDate mo14225y(int i8, int i9) {
        return LocalDate.m14098d0(i8, i9);
    }

    @Override // p304j$.time.chrono.InterfaceC8409k
    /* renamed from: m */
    public final ChronoLocalDate mo14220m(long j8) {
        return LocalDate.m14097c0(j8);
    }

    @Override // p304j$.time.chrono.InterfaceC8409k
    /* renamed from: r */
    public final ChronoLocalDate mo14223r(TemporalAccessor temporalAccessor) {
        return LocalDate.m14095U(temporalAccessor);
    }

    private C8416r() {
    }

    @Override // p304j$.time.chrono.AbstractC8399a, p304j$.time.chrono.InterfaceC8409k
    /* renamed from: B */
    public final InterfaceC8402d mo14233B(Temporal temporal) {
        return LocalDateTime.m14122T(temporal);
    }

    @Override // p304j$.time.chrono.AbstractC8399a, p304j$.time.chrono.InterfaceC8409k
    /* renamed from: A */
    public final ChronoZonedDateTime mo14232A(Temporal temporal) {
        return ZonedDateTime.m14190S(temporal);
    }

    @Override // p304j$.time.chrono.InterfaceC8409k
    /* renamed from: M */
    public final ChronoZonedDateTime mo14215M(Instant instant, ZoneId zoneId) {
        return ZonedDateTime.m14191T(instant, zoneId);
    }

    @Override // p304j$.time.chrono.AbstractC8399a
    /* renamed from: q */
    public final ChronoLocalDate mo14222q() {
        return LocalDate.m14095U(LocalDate.m14096b0(AbstractC8385a.m14039Y()));
    }

    @Override // p304j$.time.chrono.InterfaceC8409k
    /* renamed from: Q */
    public final boolean mo14217Q(long j8) {
        if ((3 & j8) == 0) {
            return j8 % 100 != 0 || j8 % 400 == 0;
        }
        return false;
    }

    @Override // p304j$.time.chrono.InterfaceC8409k
    /* renamed from: h */
    public final int mo14219h(InterfaceC8410l interfaceC8410l, int i8) {
        if (interfaceC8410l instanceof EnumC8417s) {
            return interfaceC8410l == EnumC8417s.f36143CE ? i8 : 1 - i8;
        }
        throw new ClassCastException("Era must be IsoEra");
    }

    @Override // p304j$.time.chrono.InterfaceC8409k
    /* renamed from: O */
    public final List mo14216O() {
        return AbstractC8385a.m14031Q(EnumC8417s.values());
    }

    @Override // p304j$.time.chrono.AbstractC8399a, p304j$.time.chrono.InterfaceC8409k
    /* renamed from: K */
    public final ChronoLocalDate mo14213K(Map map, EnumC8433F enumC8433F) {
        return (LocalDate) super.mo14213K(map, enumC8433F);
    }

    @Override // p304j$.time.chrono.AbstractC8399a
    /* renamed from: w */
    public final void mo14235w(Map map, EnumC8433F enumC8433F) {
        EnumC8476a enumC8476a = EnumC8476a.PROLEPTIC_MONTH;
        Long l8 = (Long) map.remove(enumC8476a);
        if (l8 != null) {
            if (enumC8433F != EnumC8433F.LENIENT) {
                enumC8476a.m14349S(l8.longValue());
            }
            AbstractC8399a.m14229o(map, EnumC8476a.MONTH_OF_YEAR, ((int) AbstractC8385a.m14033S(l8.longValue(), r4)) + 1);
            AbstractC8399a.m14229o(map, EnumC8476a.YEAR, AbstractC8385a.m14034T(l8.longValue(), 12));
        }
    }

    @Override // p304j$.time.chrono.AbstractC8399a
    /* renamed from: D */
    public final ChronoLocalDate mo14234D(Map map, EnumC8433F enumC8433F) {
        EnumC8476a enumC8476a = EnumC8476a.YEAR_OF_ERA;
        Long l8 = (Long) map.remove(enumC8476a);
        if (l8 != null) {
            if (enumC8433F != EnumC8433F.LENIENT) {
                enumC8476a.m14349S(l8.longValue());
            }
            Long l9 = (Long) map.remove(EnumC8476a.ERA);
            if (l9 != null) {
                if (l9.longValue() == 1) {
                    AbstractC8399a.m14229o(map, EnumC8476a.YEAR, l8.longValue());
                    return null;
                }
                if (l9.longValue() == 0) {
                    AbstractC8399a.m14229o(map, EnumC8476a.YEAR, AbstractC8385a.m14036V(1L, l8.longValue()));
                    return null;
                }
                throw new C8388b("Invalid value for era: " + l9);
            }
            EnumC8476a enumC8476a2 = EnumC8476a.YEAR;
            Long l10 = (Long) map.get(enumC8476a2);
            if (enumC8433F != EnumC8433F.STRICT) {
                AbstractC8399a.m14229o(map, enumC8476a2, (l10 == null || l10.longValue() > 0) ? l8.longValue() : AbstractC8385a.m14036V(1L, l8.longValue()));
                return null;
            }
            if (l10 != null) {
                long longValue = l10.longValue();
                long longValue2 = l8.longValue();
                if (longValue <= 0) {
                    longValue2 = AbstractC8385a.m14036V(1L, longValue2);
                }
                AbstractC8399a.m14229o(map, enumC8476a2, longValue2);
                return null;
            }
            map.put(enumC8476a, l8);
            return null;
        }
        EnumC8476a enumC8476a3 = EnumC8476a.ERA;
        if (!map.containsKey(enumC8476a3)) {
            return null;
        }
        enumC8476a3.m14349S(((Long) map.get(enumC8476a3)).longValue());
        return null;
    }

    @Override // p304j$.time.chrono.AbstractC8399a
    /* renamed from: x */
    public final ChronoLocalDate mo14236x(Map map, EnumC8433F enumC8433F) {
        EnumC8476a enumC8476a = EnumC8476a.YEAR;
        int m14368a = enumC8476a.f36315b.m14368a(((Long) map.remove(enumC8476a)).longValue(), enumC8476a);
        boolean z8 = true;
        if (enumC8433F == EnumC8433F.LENIENT) {
            return LocalDate.m14100of(m14368a, 1, 1).m14115f0(AbstractC8385a.m14036V(((Long) map.remove(EnumC8476a.MONTH_OF_YEAR)).longValue(), 1L)).plusDays(AbstractC8385a.m14036V(((Long) map.remove(EnumC8476a.DAY_OF_MONTH)).longValue(), 1L));
        }
        EnumC8476a enumC8476a2 = EnumC8476a.MONTH_OF_YEAR;
        int m14368a2 = enumC8476a2.f36315b.m14368a(((Long) map.remove(enumC8476a2)).longValue(), enumC8476a2);
        EnumC8476a enumC8476a3 = EnumC8476a.DAY_OF_MONTH;
        int m14368a3 = enumC8476a3.f36315b.m14368a(((Long) map.remove(enumC8476a3)).longValue(), enumC8476a3);
        if (enumC8433F == EnumC8433F.SMART) {
            if (m14368a2 == 4 || m14368a2 == 6 || m14368a2 == 9 || m14368a2 == 11) {
                m14368a3 = Math.min(m14368a3, 30);
            } else if (m14368a2 == 2) {
                Month month = Month.FEBRUARY;
                long j8 = m14368a;
                int i8 = Year.f36080b;
                if ((3 & j8) != 0 || (j8 % 100 == 0 && j8 % 400 != 0)) {
                    z8 = false;
                }
                m14368a3 = Math.min(m14368a3, month.m14158T(z8));
            }
        }
        return LocalDate.m14100of(m14368a, m14368a2, m14368a3);
    }

    @Override // p304j$.time.chrono.InterfaceC8409k
    /* renamed from: L */
    public final C8494s mo14214L(EnumC8476a enumC8476a) {
        return enumC8476a.f36315b;
    }

    private void readObject(ObjectInputStream objectInputStream) {
        throw new InvalidObjectException("Deserialization via serialization delegate");
    }

    public Object writeReplace() {
        return new C8393D((byte) 1, this);
    }
}
