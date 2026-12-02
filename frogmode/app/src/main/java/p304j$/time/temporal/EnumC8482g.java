package p304j$.time.temporal;

import java.util.HashMap;
import p304j$.com.android.tools.p305r8.AbstractC8385a;
import p304j$.time.C8388b;
import p304j$.time.DayOfWeek;
import p304j$.time.LocalDate;
import p304j$.time.chrono.C8416r;
import p304j$.time.format.C8432E;
import p304j$.time.format.EnumC8433F;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: j$.time.temporal.g */
/* loaded from: classes2.dex */
public abstract class EnumC8482g implements InterfaceC8490o {
    public static final EnumC8482g DAY_OF_QUARTER;
    public static final EnumC8482g QUARTER_OF_YEAR;
    public static final EnumC8482g WEEK_BASED_YEAR;
    public static final EnumC8482g WEEK_OF_WEEK_BASED_YEAR;

    /* renamed from: a */
    public static final int[] f36317a;

    /* renamed from: b */
    public static final /* synthetic */ EnumC8482g[] f36318b;

    @Override // p304j$.time.temporal.InterfaceC8490o
    /* renamed from: D */
    public final boolean mo14348D() {
        return true;
    }

    /* renamed from: s */
    public /* synthetic */ TemporalAccessor mo14353s(HashMap hashMap, C8432E c8432e, EnumC8433F enumC8433F) {
        return null;
    }

    public static EnumC8482g valueOf(String str) {
        return (EnumC8482g) Enum.valueOf(EnumC8482g.class, str);
    }

    public static EnumC8482g[] values() {
        return (EnumC8482g[]) f36318b.clone();
    }

    static {
        EnumC8482g enumC8482g = new EnumC8482g() { // from class: j$.time.temporal.c
            @Override // p304j$.time.temporal.InterfaceC8490o
            /* renamed from: o */
            public final C8494s mo14351o() {
                return C8494s.m14367g(1L, 90L, 92L);
            }

            @Override // p304j$.time.temporal.InterfaceC8490o
            /* renamed from: t */
            public final boolean mo14354t(TemporalAccessor temporalAccessor) {
                if (!temporalAccessor.mo14078g(EnumC8476a.DAY_OF_YEAR) || !temporalAccessor.mo14078g(EnumC8476a.MONTH_OF_YEAR) || !temporalAccessor.mo14078g(EnumC8476a.YEAR)) {
                    return false;
                }
                EnumC8482g enumC8482g2 = AbstractC8484i.f36321a;
                return AbstractC8385a.m14027M(temporalAccessor).equals(C8416r.f36142c);
            }

            @Override // p304j$.time.temporal.InterfaceC8490o
            /* renamed from: x */
            public final C8494s mo14356x(TemporalAccessor temporalAccessor) {
                if (!mo14354t(temporalAccessor)) {
                    throw new C8493r("Unsupported field: DayOfQuarter");
                }
                long mo14082x = temporalAccessor.mo14082x(EnumC8482g.QUARTER_OF_YEAR);
                if (mo14082x == 1) {
                    return C8416r.f36142c.mo14217Q(temporalAccessor.mo14082x(EnumC8476a.YEAR)) ? C8494s.m14366f(1L, 91L) : C8494s.m14366f(1L, 90L);
                }
                if (mo14082x == 2) {
                    return C8494s.m14366f(1L, 91L);
                }
                if (mo14082x == 3 || mo14082x == 4) {
                    return C8494s.m14366f(1L, 92L);
                }
                return mo14351o();
            }

            @Override // p304j$.time.temporal.InterfaceC8490o
            /* renamed from: q */
            public final long mo14352q(TemporalAccessor temporalAccessor) {
                if (!mo14354t(temporalAccessor)) {
                    throw new C8493r("Unsupported field: DayOfQuarter");
                }
                return temporalAccessor.mo14079q(EnumC8476a.DAY_OF_YEAR) - EnumC8482g.f36317a[((temporalAccessor.mo14079q(EnumC8476a.MONTH_OF_YEAR) - 1) / 3) + (C8416r.f36142c.mo14217Q(temporalAccessor.mo14082x(EnumC8476a.YEAR)) ? 4 : 0)];
            }

            @Override // p304j$.time.temporal.InterfaceC8490o
            /* renamed from: w */
            public final Temporal mo14355w(Temporal temporal, long j8) {
                long mo14352q = mo14352q(temporal);
                mo14351o().m14369b(j8, this);
                EnumC8476a enumC8476a = EnumC8476a.DAY_OF_YEAR;
                return temporal.mo14089d((j8 - mo14352q) + temporal.mo14082x(enumC8476a), enumC8476a);
            }

            @Override // p304j$.time.temporal.EnumC8482g, p304j$.time.temporal.InterfaceC8490o
            /* renamed from: s */
            public final TemporalAccessor mo14353s(HashMap hashMap, C8432E c8432e, EnumC8433F enumC8433F) {
                LocalDate localDate;
                long j8;
                EnumC8476a enumC8476a = EnumC8476a.YEAR;
                Long l8 = (Long) hashMap.get(enumC8476a);
                InterfaceC8490o interfaceC8490o = EnumC8482g.QUARTER_OF_YEAR;
                Long l9 = (Long) hashMap.get(interfaceC8490o);
                if (l8 == null || l9 == null) {
                    return null;
                }
                int m14368a = enumC8476a.f36315b.m14368a(l8.longValue(), enumC8476a);
                long longValue = ((Long) hashMap.get(EnumC8482g.DAY_OF_QUARTER)).longValue();
                EnumC8482g enumC8482g2 = AbstractC8484i.f36321a;
                if (!AbstractC8385a.m14027M(c8432e).equals(C8416r.f36142c)) {
                    throw new C8388b("Resolve requires IsoChronology");
                }
                if (enumC8433F == EnumC8433F.LENIENT) {
                    localDate = LocalDate.m14100of(m14368a, 1, 1).m14115f0(AbstractC8385a.m14035U(AbstractC8385a.m14036V(l9.longValue(), 1L), 3));
                    j8 = AbstractC8385a.m14036V(longValue, 1L);
                } else {
                    LocalDate m14100of = LocalDate.m14100of(m14368a, ((interfaceC8490o.mo14351o().m14368a(l9.longValue(), interfaceC8490o) - 1) * 3) + 1, 1);
                    if (longValue < 1 || longValue > 90) {
                        if (enumC8433F == EnumC8433F.STRICT) {
                            mo14356x(m14100of).m14369b(longValue, this);
                        } else {
                            mo14351o().m14369b(longValue, this);
                        }
                    }
                    localDate = m14100of;
                    j8 = longValue - 1;
                }
                hashMap.remove(this);
                hashMap.remove(enumC8476a);
                hashMap.remove(interfaceC8490o);
                return localDate.plusDays(j8);
            }

            @Override // java.lang.Enum
            public final String toString() {
                return "DayOfQuarter";
            }
        };
        DAY_OF_QUARTER = enumC8482g;
        EnumC8482g enumC8482g2 = new EnumC8482g() { // from class: j$.time.temporal.d
            @Override // p304j$.time.temporal.InterfaceC8490o
            /* renamed from: o */
            public final C8494s mo14351o() {
                return C8494s.m14366f(1L, 4L);
            }

            @Override // p304j$.time.temporal.InterfaceC8490o
            /* renamed from: t */
            public final boolean mo14354t(TemporalAccessor temporalAccessor) {
                if (!temporalAccessor.mo14078g(EnumC8476a.MONTH_OF_YEAR)) {
                    return false;
                }
                EnumC8482g enumC8482g3 = AbstractC8484i.f36321a;
                return AbstractC8385a.m14027M(temporalAccessor).equals(C8416r.f36142c);
            }

            @Override // p304j$.time.temporal.InterfaceC8490o
            /* renamed from: q */
            public final long mo14352q(TemporalAccessor temporalAccessor) {
                if (!mo14354t(temporalAccessor)) {
                    throw new C8493r("Unsupported field: QuarterOfYear");
                }
                return (temporalAccessor.mo14082x(EnumC8476a.MONTH_OF_YEAR) + 2) / 3;
            }

            @Override // p304j$.time.temporal.InterfaceC8490o
            /* renamed from: x */
            public final C8494s mo14356x(TemporalAccessor temporalAccessor) {
                if (!mo14354t(temporalAccessor)) {
                    throw new C8493r("Unsupported field: QuarterOfYear");
                }
                return mo14351o();
            }

            @Override // p304j$.time.temporal.InterfaceC8490o
            /* renamed from: w */
            public final Temporal mo14355w(Temporal temporal, long j8) {
                long mo14352q = mo14352q(temporal);
                mo14351o().m14369b(j8, this);
                EnumC8476a enumC8476a = EnumC8476a.MONTH_OF_YEAR;
                return temporal.mo14089d(((j8 - mo14352q) * 3) + temporal.mo14082x(enumC8476a), enumC8476a);
            }

            @Override // java.lang.Enum
            public final String toString() {
                return "QuarterOfYear";
            }
        };
        QUARTER_OF_YEAR = enumC8482g2;
        EnumC8482g enumC8482g3 = new EnumC8482g() { // from class: j$.time.temporal.e
            @Override // p304j$.time.temporal.InterfaceC8490o
            /* renamed from: o */
            public final C8494s mo14351o() {
                return C8494s.m14367g(1L, 52L, 53L);
            }

            @Override // p304j$.time.temporal.InterfaceC8490o
            /* renamed from: t */
            public final boolean mo14354t(TemporalAccessor temporalAccessor) {
                if (!temporalAccessor.mo14078g(EnumC8476a.EPOCH_DAY)) {
                    return false;
                }
                EnumC8482g enumC8482g4 = AbstractC8484i.f36321a;
                return AbstractC8385a.m14027M(temporalAccessor).equals(C8416r.f36142c);
            }

            @Override // p304j$.time.temporal.InterfaceC8490o
            /* renamed from: x */
            public final C8494s mo14356x(TemporalAccessor temporalAccessor) {
                if (mo14354t(temporalAccessor)) {
                    return EnumC8482g.m14360V(LocalDate.m14095U(temporalAccessor));
                }
                throw new C8493r("Unsupported field: WeekOfWeekBasedYear");
            }

            @Override // p304j$.time.temporal.InterfaceC8490o
            /* renamed from: q */
            public final long mo14352q(TemporalAccessor temporalAccessor) {
                if (!mo14354t(temporalAccessor)) {
                    throw new C8493r("Unsupported field: WeekOfWeekBasedYear");
                }
                return EnumC8482g.m14357S(LocalDate.m14095U(temporalAccessor));
            }

            @Override // p304j$.time.temporal.InterfaceC8490o
            /* renamed from: w */
            public final Temporal mo14355w(Temporal temporal, long j8) {
                mo14351o().m14369b(j8, this);
                return temporal.mo14090e(AbstractC8385a.m14036V(j8, mo14352q(temporal)), ChronoUnit.WEEKS);
            }

            @Override // p304j$.time.temporal.EnumC8482g, p304j$.time.temporal.InterfaceC8490o
            /* renamed from: s */
            public final TemporalAccessor mo14353s(HashMap hashMap, C8432E c8432e, EnumC8433F enumC8433F) {
                LocalDate mo14089d;
                long j8;
                long j9;
                InterfaceC8490o interfaceC8490o = EnumC8482g.WEEK_BASED_YEAR;
                Long l8 = (Long) hashMap.get(interfaceC8490o);
                EnumC8476a enumC8476a = EnumC8476a.DAY_OF_WEEK;
                Long l9 = (Long) hashMap.get(enumC8476a);
                if (l8 == null || l9 == null) {
                    return null;
                }
                int m14368a = interfaceC8490o.mo14351o().m14368a(l8.longValue(), interfaceC8490o);
                long longValue = ((Long) hashMap.get(EnumC8482g.WEEK_OF_WEEK_BASED_YEAR)).longValue();
                EnumC8482g enumC8482g4 = AbstractC8484i.f36321a;
                if (!AbstractC8385a.m14027M(c8432e).equals(C8416r.f36142c)) {
                    throw new C8388b("Resolve requires IsoChronology");
                }
                LocalDate m14100of = LocalDate.m14100of(m14368a, 1, 4);
                if (enumC8433F == EnumC8433F.LENIENT) {
                    long longValue2 = l9.longValue();
                    if (longValue2 > 7) {
                        long j10 = longValue2 - 1;
                        j8 = 1;
                        m14100of = m14100of.plusWeeks(j10 / 7);
                        j9 = j10 % 7;
                    } else {
                        j8 = 1;
                        if (longValue2 < 1) {
                            m14100of = m14100of.plusWeeks(AbstractC8385a.m14036V(longValue2, 7L) / 7);
                            j9 = (longValue2 + 6) % 7;
                        }
                        mo14089d = m14100of.plusWeeks(AbstractC8385a.m14036V(longValue, j8)).mo14089d(longValue2, enumC8476a);
                    }
                    longValue2 = j9 + j8;
                    mo14089d = m14100of.plusWeeks(AbstractC8385a.m14036V(longValue, j8)).mo14089d(longValue2, enumC8476a);
                } else {
                    int m14368a2 = enumC8476a.f36315b.m14368a(l9.longValue(), enumC8476a);
                    if (longValue < 1 || longValue > 52) {
                        if (enumC8433F == EnumC8433F.STRICT) {
                            EnumC8482g.m14360V(m14100of).m14369b(longValue, this);
                        } else {
                            mo14351o().m14369b(longValue, this);
                        }
                    }
                    mo14089d = m14100of.plusWeeks(longValue - 1).mo14089d(m14368a2, enumC8476a);
                }
                hashMap.remove(this);
                hashMap.remove(interfaceC8490o);
                hashMap.remove(enumC8476a);
                return mo14089d;
            }

            @Override // java.lang.Enum
            public final String toString() {
                return "WeekOfWeekBasedYear";
            }
        };
        WEEK_OF_WEEK_BASED_YEAR = enumC8482g3;
        EnumC8482g enumC8482g4 = new EnumC8482g() { // from class: j$.time.temporal.f
            @Override // p304j$.time.temporal.InterfaceC8490o
            /* renamed from: o */
            public final C8494s mo14351o() {
                return EnumC8476a.YEAR.f36315b;
            }

            @Override // p304j$.time.temporal.InterfaceC8490o
            /* renamed from: t */
            public final boolean mo14354t(TemporalAccessor temporalAccessor) {
                if (!temporalAccessor.mo14078g(EnumC8476a.EPOCH_DAY)) {
                    return false;
                }
                EnumC8482g enumC8482g5 = AbstractC8484i.f36321a;
                return AbstractC8385a.m14027M(temporalAccessor).equals(C8416r.f36142c);
            }

            @Override // p304j$.time.temporal.InterfaceC8490o
            /* renamed from: q */
            public final long mo14352q(TemporalAccessor temporalAccessor) {
                if (mo14354t(temporalAccessor)) {
                    return EnumC8482g.m14358T(LocalDate.m14095U(temporalAccessor));
                }
                throw new C8493r("Unsupported field: WeekBasedYear");
            }

            @Override // p304j$.time.temporal.InterfaceC8490o
            /* renamed from: x */
            public final C8494s mo14356x(TemporalAccessor temporalAccessor) {
                if (!mo14354t(temporalAccessor)) {
                    throw new C8493r("Unsupported field: WeekBasedYear");
                }
                return mo14351o();
            }

            @Override // p304j$.time.temporal.InterfaceC8490o
            /* renamed from: w */
            public final Temporal mo14355w(Temporal temporal, long j8) {
                if (!mo14354t(temporal)) {
                    throw new C8493r("Unsupported field: WeekBasedYear");
                }
                int m14368a = EnumC8476a.YEAR.f36315b.m14368a(j8, EnumC8482g.WEEK_BASED_YEAR);
                LocalDate m14095U = LocalDate.m14095U(temporal);
                int mo14079q = m14095U.mo14079q(EnumC8476a.DAY_OF_WEEK);
                int m14357S = EnumC8482g.m14357S(m14095U);
                if (m14357S == 53 && EnumC8482g.m14359U(m14368a) == 52) {
                    m14357S = 52;
                }
                return temporal.mo14093s(LocalDate.m14100of(m14368a, 1, 4).plusDays(((m14357S - 1) * 7) + (mo14079q - r6.mo14079q(r0))));
            }

            @Override // java.lang.Enum
            public final String toString() {
                return "WeekBasedYear";
            }
        };
        WEEK_BASED_YEAR = enumC8482g4;
        f36318b = new EnumC8482g[]{enumC8482g, enumC8482g2, enumC8482g3, enumC8482g4};
        f36317a = new int[]{0, 90, 181, 273, 0, 91, 182, 274};
    }

    /* renamed from: V */
    public static C8494s m14360V(LocalDate localDate) {
        return C8494s.m14366f(1L, m14359U(m14358T(localDate)));
    }

    /* renamed from: U */
    public static int m14359U(int i8) {
        LocalDate m14100of = LocalDate.m14100of(i8, 1, 1);
        if (m14100of.getDayOfWeek() != DayOfWeek.THURSDAY) {
            return (m14100of.getDayOfWeek() == DayOfWeek.WEDNESDAY && m14100of.mo14103J()) ? 53 : 52;
        }
        return 53;
    }

    /* renamed from: S */
    public static int m14357S(LocalDate localDate) {
        int ordinal = localDate.getDayOfWeek().ordinal();
        int m14108W = localDate.m14108W() - 1;
        int i8 = (3 - ordinal) + m14108W;
        int i9 = i8 - ((i8 / 7) * 7);
        int i10 = i9 - 3;
        if (i10 < -3) {
            i10 = i9 + 4;
        }
        if (m14108W >= i10) {
            int i11 = ((m14108W - i10) / 7) + 1;
            if (i11 != 53 || i10 == -3 || (i10 == -2 && localDate.mo14103J())) {
                return i11;
            }
            return 1;
        }
        if (localDate.m14108W() != 180) {
            localDate = LocalDate.m14098d0(localDate.f36060a, 180);
        }
        return (int) m14360V(localDate.m14116g0(-1L)).f36342d;
    }

    /* renamed from: T */
    public static int m14358T(LocalDate localDate) {
        int year = localDate.getYear();
        int m14108W = localDate.m14108W();
        if (m14108W <= 3) {
            return m14108W - localDate.getDayOfWeek().ordinal() < -2 ? year - 1 : year;
        }
        if (m14108W >= 363) {
            return ((m14108W - 363) - (localDate.mo14103J() ? 1 : 0)) - localDate.getDayOfWeek().ordinal() >= 0 ? year + 1 : year;
        }
        return year;
    }
}
