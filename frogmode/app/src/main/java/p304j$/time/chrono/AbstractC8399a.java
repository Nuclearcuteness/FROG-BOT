package p304j$.time.chrono;

import java.util.Locale;
import java.util.Map;
import p304j$.com.android.tools.p305r8.AbstractC8385a;
import p304j$.time.C8388b;
import p304j$.time.C8426e;
import p304j$.time.DayOfWeek;
import p304j$.time.Instant;
import p304j$.time.LocalTime;
import p304j$.time.ZoneId;
import p304j$.time.format.EnumC8433F;
import p304j$.time.temporal.C8488m;
import p304j$.time.temporal.ChronoUnit;
import p304j$.time.temporal.EnumC8476a;
import p304j$.time.temporal.InterfaceC8490o;
import p304j$.time.temporal.InterfaceC8492q;
import p304j$.time.temporal.Temporal;
import p304j$.util.concurrent.ConcurrentHashMap;

/* renamed from: j$.time.chrono.a */
/* loaded from: classes2.dex */
public abstract class AbstractC8399a implements InterfaceC8409k {

    /* renamed from: a */
    public static final ConcurrentHashMap f36108a = new ConcurrentHashMap();

    /* renamed from: b */
    public static final ConcurrentHashMap f36109b = new ConcurrentHashMap();

    /* renamed from: q */
    public abstract /* synthetic */ ChronoLocalDate mo14222q();

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        return mo14221n().compareTo(((InterfaceC8409k) obj).mo14221n());
    }

    static {
        new Locale("ja", "JP", "JP");
    }

    /* renamed from: s */
    public static InterfaceC8409k m14230s(AbstractC8399a abstractC8399a, String str) {
        String mo14224v;
        InterfaceC8409k interfaceC8409k = (InterfaceC8409k) f36108a.putIfAbsent(str, abstractC8399a);
        if (interfaceC8409k == null && (mo14224v = abstractC8399a.mo14224v()) != null) {
            f36109b.putIfAbsent(mo14224v, abstractC8399a);
        }
        return interfaceC8409k;
    }

    @Override // p304j$.time.chrono.InterfaceC8409k
    /* renamed from: K */
    public ChronoLocalDate mo14213K(Map map, EnumC8433F enumC8433F) {
        EnumC8476a enumC8476a = EnumC8476a.EPOCH_DAY;
        if (map.containsKey(enumC8476a)) {
            return mo14220m(((Long) map.remove(enumC8476a)).longValue());
        }
        mo14235w(map, enumC8433F);
        ChronoLocalDate mo14234D = mo14234D(map, enumC8433F);
        if (mo14234D != null) {
            return mo14234D;
        }
        EnumC8476a enumC8476a2 = EnumC8476a.YEAR;
        if (!map.containsKey(enumC8476a2)) {
            return null;
        }
        EnumC8476a enumC8476a3 = EnumC8476a.MONTH_OF_YEAR;
        if (map.containsKey(enumC8476a3)) {
            if (map.containsKey(EnumC8476a.DAY_OF_MONTH)) {
                return mo14236x(map, enumC8433F);
            }
            EnumC8476a enumC8476a4 = EnumC8476a.ALIGNED_WEEK_OF_MONTH;
            if (map.containsKey(enumC8476a4)) {
                EnumC8476a enumC8476a5 = EnumC8476a.ALIGNED_DAY_OF_WEEK_IN_MONTH;
                if (map.containsKey(enumC8476a5)) {
                    int m14368a = mo14214L(enumC8476a2).m14368a(((Long) map.remove(enumC8476a2)).longValue(), enumC8476a2);
                    if (enumC8433F == EnumC8433F.LENIENT) {
                        long m14036V = AbstractC8385a.m14036V(((Long) map.remove(enumC8476a3)).longValue(), 1L);
                        return mo14212H(m14368a, 1, 1).mo14090e(m14036V, (InterfaceC8492q) ChronoUnit.MONTHS).mo14090e(AbstractC8385a.m14036V(((Long) map.remove(enumC8476a4)).longValue(), 1L), (InterfaceC8492q) ChronoUnit.WEEKS).mo14090e(AbstractC8385a.m14036V(((Long) map.remove(enumC8476a5)).longValue(), 1L), (InterfaceC8492q) ChronoUnit.DAYS);
                    }
                    int m14368a2 = mo14214L(enumC8476a3).m14368a(((Long) map.remove(enumC8476a3)).longValue(), enumC8476a3);
                    int m14368a3 = mo14214L(enumC8476a4).m14368a(((Long) map.remove(enumC8476a4)).longValue(), enumC8476a4);
                    ChronoLocalDate mo14090e = mo14212H(m14368a, m14368a2, 1).mo14090e((mo14214L(enumC8476a5).m14368a(((Long) map.remove(enumC8476a5)).longValue(), enumC8476a5) - 1) + ((m14368a3 - 1) * 7), (InterfaceC8492q) ChronoUnit.DAYS);
                    if (enumC8433F != EnumC8433F.STRICT || mo14090e.mo14079q(enumC8476a3) == m14368a2) {
                        return mo14090e;
                    }
                    throw new C8388b("Strict mode rejected resolved date as it is in a different month");
                }
                EnumC8476a enumC8476a6 = EnumC8476a.DAY_OF_WEEK;
                if (map.containsKey(enumC8476a6)) {
                    int m14368a4 = mo14214L(enumC8476a2).m14368a(((Long) map.remove(enumC8476a2)).longValue(), enumC8476a2);
                    if (enumC8433F == EnumC8433F.LENIENT) {
                        return m14231t(mo14212H(m14368a4, 1, 1), AbstractC8385a.m14036V(((Long) map.remove(enumC8476a3)).longValue(), 1L), AbstractC8385a.m14036V(((Long) map.remove(enumC8476a4)).longValue(), 1L), AbstractC8385a.m14036V(((Long) map.remove(enumC8476a6)).longValue(), 1L));
                    }
                    int m14368a5 = mo14214L(enumC8476a3).m14368a(((Long) map.remove(enumC8476a3)).longValue(), enumC8476a3);
                    ChronoLocalDate mo14093s = mo14212H(m14368a4, m14368a5, 1).mo14090e((mo14214L(enumC8476a4).m14368a(((Long) map.remove(enumC8476a4)).longValue(), enumC8476a4) - 1) * 7, (InterfaceC8492q) ChronoUnit.DAYS).mo14093s(new C8488m(DayOfWeek.m14076S(mo14214L(enumC8476a6).m14368a(((Long) map.remove(enumC8476a6)).longValue(), enumC8476a6)).getValue(), 0));
                    if (enumC8433F != EnumC8433F.STRICT || mo14093s.mo14079q(enumC8476a3) == m14368a5) {
                        return mo14093s;
                    }
                    throw new C8388b("Strict mode rejected resolved date as it is in a different month");
                }
            }
        }
        EnumC8476a enumC8476a7 = EnumC8476a.DAY_OF_YEAR;
        if (map.containsKey(enumC8476a7)) {
            int m14368a6 = mo14214L(enumC8476a2).m14368a(((Long) map.remove(enumC8476a2)).longValue(), enumC8476a2);
            if (enumC8433F != EnumC8433F.LENIENT) {
                return mo14225y(m14368a6, mo14214L(enumC8476a7).m14368a(((Long) map.remove(enumC8476a7)).longValue(), enumC8476a7));
            }
            return mo14225y(m14368a6, 1).mo14090e(AbstractC8385a.m14036V(((Long) map.remove(enumC8476a7)).longValue(), 1L), (InterfaceC8492q) ChronoUnit.DAYS);
        }
        EnumC8476a enumC8476a8 = EnumC8476a.ALIGNED_WEEK_OF_YEAR;
        if (!map.containsKey(enumC8476a8)) {
            return null;
        }
        EnumC8476a enumC8476a9 = EnumC8476a.ALIGNED_DAY_OF_WEEK_IN_YEAR;
        if (map.containsKey(enumC8476a9)) {
            int m14368a7 = mo14214L(enumC8476a2).m14368a(((Long) map.remove(enumC8476a2)).longValue(), enumC8476a2);
            if (enumC8433F == EnumC8433F.LENIENT) {
                return mo14225y(m14368a7, 1).mo14090e(AbstractC8385a.m14036V(((Long) map.remove(enumC8476a8)).longValue(), 1L), (InterfaceC8492q) ChronoUnit.WEEKS).mo14090e(AbstractC8385a.m14036V(((Long) map.remove(enumC8476a9)).longValue(), 1L), (InterfaceC8492q) ChronoUnit.DAYS);
            }
            int m14368a8 = mo14214L(enumC8476a8).m14368a(((Long) map.remove(enumC8476a8)).longValue(), enumC8476a8);
            ChronoLocalDate mo14090e2 = mo14225y(m14368a7, 1).mo14090e((mo14214L(enumC8476a9).m14368a(((Long) map.remove(enumC8476a9)).longValue(), enumC8476a9) - 1) + ((m14368a8 - 1) * 7), (InterfaceC8492q) ChronoUnit.DAYS);
            if (enumC8433F != EnumC8433F.STRICT || mo14090e2.mo14079q(enumC8476a2) == m14368a7) {
                return mo14090e2;
            }
            throw new C8388b("Strict mode rejected resolved date as it is in a different year");
        }
        EnumC8476a enumC8476a10 = EnumC8476a.DAY_OF_WEEK;
        if (!map.containsKey(enumC8476a10)) {
            return null;
        }
        int m14368a9 = mo14214L(enumC8476a2).m14368a(((Long) map.remove(enumC8476a2)).longValue(), enumC8476a2);
        if (enumC8433F == EnumC8433F.LENIENT) {
            return m14231t(mo14225y(m14368a9, 1), 0L, AbstractC8385a.m14036V(((Long) map.remove(enumC8476a8)).longValue(), 1L), AbstractC8385a.m14036V(((Long) map.remove(enumC8476a10)).longValue(), 1L));
        }
        ChronoLocalDate mo14093s2 = mo14225y(m14368a9, 1).mo14090e((mo14214L(enumC8476a8).m14368a(((Long) map.remove(enumC8476a8)).longValue(), enumC8476a8) - 1) * 7, (InterfaceC8492q) ChronoUnit.DAYS).mo14093s(new C8488m(DayOfWeek.m14076S(mo14214L(enumC8476a10).m14368a(((Long) map.remove(enumC8476a10)).longValue(), enumC8476a10)).getValue(), 0));
        if (enumC8433F != EnumC8433F.STRICT || mo14093s2.mo14079q(enumC8476a2) == m14368a9) {
            return mo14093s2;
        }
        throw new C8388b("Strict mode rejected resolved date as it is in a different year");
    }

    @Override // p304j$.time.chrono.InterfaceC8409k
    /* renamed from: B */
    public InterfaceC8402d mo14233B(Temporal temporal) {
        try {
            return mo14223r(temporal).mo14121z(LocalTime.m14140U(temporal));
        } catch (C8388b e3) {
            throw new C8388b("Unable to obtain ChronoLocalDateTime from TemporalAccessor: " + temporal.getClass(), e3);
        }
    }

    /* renamed from: w */
    public void mo14235w(Map map, EnumC8433F enumC8433F) {
        EnumC8476a enumC8476a = EnumC8476a.PROLEPTIC_MONTH;
        Long l8 = (Long) map.remove(enumC8476a);
        if (l8 != null) {
            if (enumC8433F != EnumC8433F.LENIENT) {
                enumC8476a.m14349S(l8.longValue());
            }
            ChronoLocalDate mo14089d = mo14222q().mo14089d(1L, (InterfaceC8490o) EnumC8476a.DAY_OF_MONTH).mo14089d(l8.longValue(), (InterfaceC8490o) enumC8476a);
            m14229o(map, EnumC8476a.MONTH_OF_YEAR, mo14089d.mo14079q(r0));
            m14229o(map, EnumC8476a.YEAR, mo14089d.mo14079q(r0));
        }
    }

    /* renamed from: D */
    public ChronoLocalDate mo14234D(Map map, EnumC8433F enumC8433F) {
        int m14028N;
        EnumC8476a enumC8476a = EnumC8476a.YEAR_OF_ERA;
        Long l8 = (Long) map.remove(enumC8476a);
        if (l8 != null) {
            Long l9 = (Long) map.remove(EnumC8476a.ERA);
            if (enumC8433F != EnumC8433F.LENIENT) {
                m14028N = mo14214L(enumC8476a).m14368a(l8.longValue(), enumC8476a);
            } else {
                m14028N = AbstractC8385a.m14028N(l8.longValue());
            }
            if (l9 != null) {
                m14229o(map, EnumC8476a.YEAR, mo14219h(mo14218R(mo14214L(r2).m14368a(l9.longValue(), r2)), m14028N));
                return null;
            }
            EnumC8476a enumC8476a2 = EnumC8476a.YEAR;
            if (map.containsKey(enumC8476a2)) {
                m14229o(map, enumC8476a2, mo14219h(mo14225y(mo14214L(enumC8476a2).m14368a(((Long) map.get(enumC8476a2)).longValue(), enumC8476a2), 1).mo14101E(), m14028N));
                return null;
            }
            if (enumC8433F == EnumC8433F.STRICT) {
                map.put(enumC8476a, l8);
                return null;
            }
            if (mo14216O().isEmpty()) {
                m14229o(map, enumC8476a2, m14028N);
                return null;
            }
            m14229o(map, enumC8476a2, mo14219h((InterfaceC8410l) r9.get(r9.size() - 1), m14028N));
            return null;
        }
        EnumC8476a enumC8476a3 = EnumC8476a.ERA;
        if (!map.containsKey(enumC8476a3)) {
            return null;
        }
        mo14214L(enumC8476a3).m14369b(((Long) map.get(enumC8476a3)).longValue(), enumC8476a3);
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v6, types: [j$.time.chrono.ChronoZonedDateTime] */
    @Override // p304j$.time.chrono.InterfaceC8409k
    /* renamed from: A */
    public ChronoZonedDateTime mo14232A(Temporal temporal) {
        try {
            ZoneId m14174S = ZoneId.m14174S(temporal);
            try {
                temporal = mo14215M(Instant.m14084T(temporal), m14174S);
                return temporal;
            } catch (C8388b unused) {
                return C8408j.m14246S(m14174S, null, C8404f.m14239S(this, mo14233B(temporal)));
            }
        } catch (C8388b e3) {
            throw new C8388b("Unable to obtain ChronoZonedDateTime from TemporalAccessor: " + temporal.getClass(), e3);
        }
    }

    /* renamed from: x */
    public ChronoLocalDate mo14236x(Map map, EnumC8433F enumC8433F) {
        EnumC8476a enumC8476a = EnumC8476a.YEAR;
        int m14368a = mo14214L(enumC8476a).m14368a(((Long) map.remove(enumC8476a)).longValue(), enumC8476a);
        if (enumC8433F == EnumC8433F.LENIENT) {
            long m14036V = AbstractC8385a.m14036V(((Long) map.remove(EnumC8476a.MONTH_OF_YEAR)).longValue(), 1L);
            return mo14212H(m14368a, 1, 1).mo14090e(m14036V, (InterfaceC8492q) ChronoUnit.MONTHS).mo14090e(AbstractC8385a.m14036V(((Long) map.remove(EnumC8476a.DAY_OF_MONTH)).longValue(), 1L), (InterfaceC8492q) ChronoUnit.DAYS);
        }
        EnumC8476a enumC8476a2 = EnumC8476a.MONTH_OF_YEAR;
        int m14368a2 = mo14214L(enumC8476a2).m14368a(((Long) map.remove(enumC8476a2)).longValue(), enumC8476a2);
        EnumC8476a enumC8476a3 = EnumC8476a.DAY_OF_MONTH;
        int m14368a3 = mo14214L(enumC8476a3).m14368a(((Long) map.remove(enumC8476a3)).longValue(), enumC8476a3);
        if (enumC8433F != EnumC8433F.SMART) {
            return mo14212H(m14368a, m14368a2, m14368a3);
        }
        try {
            return mo14212H(m14368a, m14368a2, m14368a3);
        } catch (C8388b unused) {
            return mo14212H(m14368a, m14368a2, 1).mo14093s(new C8426e(7));
        }
    }

    /* renamed from: t */
    public static ChronoLocalDate m14231t(ChronoLocalDate chronoLocalDate, long j8, long j9, long j10) {
        long j11;
        ChronoLocalDate mo14090e = chronoLocalDate.mo14090e(j8, (InterfaceC8492q) ChronoUnit.MONTHS);
        ChronoUnit chronoUnit = ChronoUnit.WEEKS;
        ChronoLocalDate mo14090e2 = mo14090e.mo14090e(j9, (InterfaceC8492q) chronoUnit);
        if (j10 > 7) {
            long j12 = j10 - 1;
            mo14090e2 = mo14090e2.mo14090e(j12 / 7, (InterfaceC8492q) chronoUnit);
            j11 = j12 % 7;
        } else {
            if (j10 < 1) {
                mo14090e2 = mo14090e2.mo14090e(AbstractC8385a.m14036V(j10, 7L) / 7, (InterfaceC8492q) chronoUnit);
                j11 = (j10 + 6) % 7;
            }
            return mo14090e2.mo14093s(new C8488m(DayOfWeek.m14076S((int) j10).getValue(), 0));
        }
        j10 = j11 + 1;
        return mo14090e2.mo14093s(new C8488m(DayOfWeek.m14076S((int) j10).getValue(), 0));
    }

    /* renamed from: o */
    public static void m14229o(Map map, EnumC8476a enumC8476a, long j8) {
        Long l8 = (Long) map.get(enumC8476a);
        if (l8 != null && l8.longValue() != j8) {
            throw new C8388b("Conflict found: " + enumC8476a + " " + l8 + " differs from " + enumC8476a + " " + j8);
        }
        map.put(enumC8476a, Long.valueOf(j8));
    }

    @Override // p304j$.time.chrono.InterfaceC8409k
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof AbstractC8399a) && mo14221n().compareTo(((AbstractC8399a) obj).mo14221n()) == 0;
    }

    @Override // p304j$.time.chrono.InterfaceC8409k
    public final int hashCode() {
        return getClass().hashCode() ^ mo14221n().hashCode();
    }

    @Override // p304j$.time.chrono.InterfaceC8409k
    public final String toString() {
        return mo14221n();
    }
}
