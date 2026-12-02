package p304j$.time.temporal;

import java.util.HashMap;
import p304j$.com.android.tools.p305r8.AbstractC8385a;
import p304j$.time.C8388b;
import p304j$.time.chrono.ChronoLocalDate;
import p304j$.time.chrono.InterfaceC8409k;
import p304j$.time.format.C8432E;
import p304j$.time.format.EnumC8433F;

/* renamed from: j$.time.temporal.t */
/* loaded from: classes2.dex */
public final class C8495t implements InterfaceC8490o {

    /* renamed from: f */
    public static final C8494s f36343f = C8494s.m14366f(1, 7);

    /* renamed from: g */
    public static final C8494s f36344g = C8494s.m14367g(0, 4, 6);

    /* renamed from: h */
    public static final C8494s f36345h = C8494s.m14367g(0, 52, 54);

    /* renamed from: i */
    public static final C8494s f36346i = C8494s.m14367g(1, 52, 53);

    /* renamed from: a */
    public final String f36347a;

    /* renamed from: b */
    public final WeekFields f36348b;

    /* renamed from: c */
    public final Enum f36349c;

    /* renamed from: d */
    public final Enum f36350d;

    /* renamed from: e */
    public final C8494s f36351e;

    @Override // p304j$.time.temporal.InterfaceC8490o
    /* renamed from: D */
    public final boolean mo14348D() {
        return true;
    }

    /* renamed from: e */
    public final ChronoLocalDate m14377e(InterfaceC8409k interfaceC8409k, int i8, int i9, int i10) {
        ChronoLocalDate mo14212H = interfaceC8409k.mo14212H(i8, 1, 1);
        int m14380h = m14380h(1, m14374b(mo14212H));
        int i11 = i10 - 1;
        return mo14212H.mo14090e(((Math.min(i9, m14373a(m14380h, mo14212H.mo14105P() + this.f36348b.f36308b) - 1) - 1) * 7) + i11 + (-m14380h), (InterfaceC8492q) ChronoUnit.DAYS);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C8495t(String str, WeekFields weekFields, InterfaceC8492q interfaceC8492q, InterfaceC8492q interfaceC8492q2, C8494s c8494s) {
        this.f36347a = str;
        this.f36348b = weekFields;
        this.f36349c = (Enum) interfaceC8492q;
        this.f36350d = (Enum) interfaceC8492q2;
        this.f36351e = c8494s;
    }

    @Override // p304j$.time.temporal.InterfaceC8490o
    /* renamed from: q */
    public final long mo14352q(TemporalAccessor temporalAccessor) {
        int m14375c;
        ChronoUnit chronoUnit = ChronoUnit.WEEKS;
        Enum r12 = this.f36350d;
        if (r12 == chronoUnit) {
            m14375c = m14374b(temporalAccessor);
        } else if (r12 != ChronoUnit.MONTHS) {
            if (r12 != ChronoUnit.YEARS) {
                if (r12 == WeekFields.f36306h) {
                    m14375c = m14376d(temporalAccessor);
                } else if (r12 == ChronoUnit.FOREVER) {
                    m14375c = m14375c(temporalAccessor);
                } else {
                    throw new IllegalStateException("unreachable, rangeUnit: " + r12 + ", this: " + this);
                }
            } else {
                int m14374b = m14374b(temporalAccessor);
                int mo14079q = temporalAccessor.mo14079q(EnumC8476a.DAY_OF_YEAR);
                m14375c = m14373a(m14380h(mo14079q, m14374b), mo14079q);
            }
        } else {
            int m14374b2 = m14374b(temporalAccessor);
            int mo14079q2 = temporalAccessor.mo14079q(EnumC8476a.DAY_OF_MONTH);
            m14375c = m14373a(m14380h(mo14079q2, m14374b2), mo14079q2);
        }
        return m14375c;
    }

    /* renamed from: b */
    public final int m14374b(TemporalAccessor temporalAccessor) {
        return AbstractC8491p.m14365e(temporalAccessor.mo14079q(EnumC8476a.DAY_OF_WEEK) - this.f36348b.getFirstDayOfWeek().getValue()) + 1;
    }

    /* renamed from: c */
    public final int m14375c(TemporalAccessor temporalAccessor) {
        int m14374b = m14374b(temporalAccessor);
        int mo14079q = temporalAccessor.mo14079q(EnumC8476a.YEAR);
        EnumC8476a enumC8476a = EnumC8476a.DAY_OF_YEAR;
        int mo14079q2 = temporalAccessor.mo14079q(enumC8476a);
        int m14380h = m14380h(mo14079q2, m14374b);
        int m14373a = m14373a(m14380h, mo14079q2);
        return m14373a == 0 ? mo14079q - 1 : m14373a >= m14373a(m14380h, ((int) temporalAccessor.mo14080t(enumC8476a).f36342d) + this.f36348b.f36308b) ? mo14079q + 1 : mo14079q;
    }

    /* renamed from: d */
    public final int m14376d(TemporalAccessor temporalAccessor) {
        int m14373a;
        int m14374b = m14374b(temporalAccessor);
        EnumC8476a enumC8476a = EnumC8476a.DAY_OF_YEAR;
        int mo14079q = temporalAccessor.mo14079q(enumC8476a);
        int m14380h = m14380h(mo14079q, m14374b);
        int m14373a2 = m14373a(m14380h, mo14079q);
        if (m14373a2 == 0) {
            return m14376d(AbstractC8385a.m14027M(temporalAccessor).mo14223r(temporalAccessor).mo14092o(mo14079q, ChronoUnit.DAYS));
        }
        return (m14373a2 <= 50 || m14373a2 < (m14373a = m14373a(m14380h, ((int) temporalAccessor.mo14080t(enumC8476a).f36342d) + this.f36348b.f36308b))) ? m14373a2 : (m14373a2 - m14373a) + 1;
    }

    /* renamed from: h */
    public final int m14380h(int i8, int i9) {
        int m14365e = AbstractC8491p.m14365e(i8 - i9);
        return m14365e + 1 > this.f36348b.f36308b ? 7 - m14365e : -m14365e;
    }

    /* renamed from: a */
    public static int m14373a(int i8, int i9) {
        return ((i9 - 1) + (i8 + 7)) / 7;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v3, types: [j$.time.temporal.q, java.lang.Enum] */
    @Override // p304j$.time.temporal.InterfaceC8490o
    /* renamed from: w */
    public final Temporal mo14355w(Temporal temporal, long j8) {
        if (this.f36351e.m14368a(j8, this) == temporal.mo14079q(this)) {
            return temporal;
        }
        if (this.f36350d != ChronoUnit.FOREVER) {
            return temporal.mo14090e(r0 - r1, this.f36349c);
        }
        WeekFields weekFields = this.f36348b;
        return m14377e(AbstractC8385a.m14027M(temporal), (int) j8, temporal.mo14079q(weekFields.f36311e), temporal.mo14079q(weekFields.f36309c));
    }

    @Override // p304j$.time.temporal.InterfaceC8490o
    /* renamed from: s */
    public final TemporalAccessor mo14353s(HashMap hashMap, C8432E c8432e, EnumC8433F enumC8433F) {
        ChronoLocalDate chronoLocalDate;
        ChronoLocalDate chronoLocalDate2;
        EnumC8476a enumC8476a;
        ChronoLocalDate chronoLocalDate3;
        long longValue = ((Long) hashMap.get(this)).longValue();
        int m14028N = AbstractC8385a.m14028N(longValue);
        ChronoUnit chronoUnit = ChronoUnit.WEEKS;
        Enum r72 = this.f36350d;
        C8494s c8494s = this.f36351e;
        WeekFields weekFields = this.f36348b;
        if (r72 == chronoUnit) {
            long m14365e = AbstractC8491p.m14365e((c8494s.m14368a(longValue, this) - 1) + (weekFields.getFirstDayOfWeek().getValue() - 1)) + 1;
            hashMap.remove(this);
            hashMap.put(EnumC8476a.DAY_OF_WEEK, Long.valueOf(m14365e));
            return null;
        }
        EnumC8476a enumC8476a2 = EnumC8476a.DAY_OF_WEEK;
        if (!hashMap.containsKey(enumC8476a2)) {
            return null;
        }
        int m14365e2 = AbstractC8491p.m14365e(enumC8476a2.f36315b.m14368a(((Long) hashMap.get(enumC8476a2)).longValue(), enumC8476a2) - weekFields.getFirstDayOfWeek().getValue()) + 1;
        InterfaceC8409k m14027M = AbstractC8385a.m14027M(c8432e);
        EnumC8476a enumC8476a3 = EnumC8476a.YEAR;
        if (!hashMap.containsKey(enumC8476a3)) {
            if (r72 != WeekFields.f36306h && r72 != ChronoUnit.FOREVER) {
                return null;
            }
            C8495t c8495t = weekFields.f36312f;
            if (!hashMap.containsKey(c8495t)) {
                return null;
            }
            C8495t c8495t2 = weekFields.f36311e;
            if (!hashMap.containsKey(c8495t2)) {
                return null;
            }
            int m14368a = c8495t.f36351e.m14368a(((Long) hashMap.get(c8495t)).longValue(), c8495t);
            if (enumC8433F == EnumC8433F.LENIENT) {
                chronoLocalDate = m14377e(m14027M, m14368a, 1, m14365e2).mo14090e(AbstractC8385a.m14036V(((Long) hashMap.get(c8495t2)).longValue(), 1L), (InterfaceC8492q) chronoUnit);
            } else {
                ChronoLocalDate m14377e = m14377e(m14027M, m14368a, c8495t2.f36351e.m14368a(((Long) hashMap.get(c8495t2)).longValue(), c8495t2), m14365e2);
                if (enumC8433F == EnumC8433F.STRICT && m14375c(m14377e) != m14368a) {
                    throw new C8388b("Strict mode rejected resolved date as it is in a different week-based-year");
                }
                chronoLocalDate = m14377e;
            }
            hashMap.remove(this);
            hashMap.remove(c8495t);
            hashMap.remove(c8495t2);
            hashMap.remove(enumC8476a2);
            return chronoLocalDate;
        }
        int m14368a2 = enumC8476a3.f36315b.m14368a(((Long) hashMap.get(enumC8476a3)).longValue(), enumC8476a3);
        ChronoUnit chronoUnit2 = ChronoUnit.MONTHS;
        if (r72 == chronoUnit2) {
            EnumC8476a enumC8476a4 = EnumC8476a.MONTH_OF_YEAR;
            if (hashMap.containsKey(enumC8476a4)) {
                long longValue2 = ((Long) hashMap.get(enumC8476a4)).longValue();
                long j8 = m14028N;
                if (enumC8433F == EnumC8433F.LENIENT) {
                    ChronoLocalDate mo14090e = m14027M.mo14212H(m14368a2, 1, 1).mo14090e(AbstractC8385a.m14036V(longValue2, 1L), (InterfaceC8492q) chronoUnit2);
                    int m14374b = m14374b(mo14090e);
                    int mo14079q = mo14090e.mo14079q(EnumC8476a.DAY_OF_MONTH);
                    chronoLocalDate3 = mo14090e.mo14090e(AbstractC8385a.m14029O(AbstractC8385a.m14035U(AbstractC8385a.m14036V(j8, m14373a(m14380h(mo14079q, m14374b), mo14079q)), 7), m14365e2 - m14374b(mo14090e)), (InterfaceC8492q) ChronoUnit.DAYS);
                    enumC8476a = enumC8476a4;
                } else {
                    enumC8476a = enumC8476a4;
                    ChronoLocalDate mo14212H = m14027M.mo14212H(m14368a2, enumC8476a.f36315b.m14368a(longValue2, enumC8476a), 1);
                    long m14368a3 = c8494s.m14368a(j8, this);
                    int m14374b2 = m14374b(mo14212H);
                    int mo14079q2 = mo14212H.mo14079q(EnumC8476a.DAY_OF_MONTH);
                    ChronoLocalDate mo14090e2 = mo14212H.mo14090e((((int) (m14368a3 - m14373a(m14380h(mo14079q2, m14374b2), mo14079q2))) * 7) + (m14365e2 - m14374b(mo14212H)), (InterfaceC8492q) ChronoUnit.DAYS);
                    if (enumC8433F == EnumC8433F.STRICT && mo14090e2.mo14082x(enumC8476a) != longValue2) {
                        throw new C8388b("Strict mode rejected resolved date as it is in a different month");
                    }
                    chronoLocalDate3 = mo14090e2;
                }
                hashMap.remove(this);
                hashMap.remove(enumC8476a3);
                hashMap.remove(enumC8476a);
                hashMap.remove(enumC8476a2);
                return chronoLocalDate3;
            }
        }
        if (r72 != ChronoUnit.YEARS) {
            return null;
        }
        long j9 = m14028N;
        ChronoLocalDate mo14212H2 = m14027M.mo14212H(m14368a2, 1, 1);
        if (enumC8433F == EnumC8433F.LENIENT) {
            int m14374b3 = m14374b(mo14212H2);
            int mo14079q3 = mo14212H2.mo14079q(EnumC8476a.DAY_OF_YEAR);
            chronoLocalDate2 = mo14212H2.mo14090e(AbstractC8385a.m14029O(AbstractC8385a.m14035U(AbstractC8385a.m14036V(j9, m14373a(m14380h(mo14079q3, m14374b3), mo14079q3)), 7), m14365e2 - m14374b(mo14212H2)), (InterfaceC8492q) ChronoUnit.DAYS);
        } else {
            long m14368a4 = c8494s.m14368a(j9, this);
            int m14374b4 = m14374b(mo14212H2);
            int mo14079q4 = mo14212H2.mo14079q(EnumC8476a.DAY_OF_YEAR);
            ChronoLocalDate mo14090e3 = mo14212H2.mo14090e((((int) (m14368a4 - m14373a(m14380h(mo14079q4, m14374b4), mo14079q4))) * 7) + (m14365e2 - m14374b(mo14212H2)), (InterfaceC8492q) ChronoUnit.DAYS);
            if (enumC8433F == EnumC8433F.STRICT && mo14090e3.mo14082x(enumC8476a3) != m14368a2) {
                throw new C8388b("Strict mode rejected resolved date as it is in a different year");
            }
            chronoLocalDate2 = mo14090e3;
        }
        hashMap.remove(this);
        hashMap.remove(enumC8476a3);
        hashMap.remove(enumC8476a2);
        return chronoLocalDate2;
    }

    @Override // p304j$.time.temporal.InterfaceC8490o
    /* renamed from: o */
    public final C8494s mo14351o() {
        return this.f36351e;
    }

    @Override // p304j$.time.temporal.InterfaceC8490o
    /* renamed from: t */
    public final boolean mo14354t(TemporalAccessor temporalAccessor) {
        if (!temporalAccessor.mo14078g(EnumC8476a.DAY_OF_WEEK)) {
            return false;
        }
        ChronoUnit chronoUnit = ChronoUnit.WEEKS;
        Enum r12 = this.f36350d;
        if (r12 == chronoUnit) {
            return true;
        }
        if (r12 == ChronoUnit.MONTHS) {
            return temporalAccessor.mo14078g(EnumC8476a.DAY_OF_MONTH);
        }
        if (r12 == ChronoUnit.YEARS) {
            return temporalAccessor.mo14078g(EnumC8476a.DAY_OF_YEAR);
        }
        if (r12 == WeekFields.f36306h) {
            return temporalAccessor.mo14078g(EnumC8476a.DAY_OF_YEAR);
        }
        if (r12 == ChronoUnit.FOREVER) {
            return temporalAccessor.mo14078g(EnumC8476a.YEAR);
        }
        return false;
    }

    @Override // p304j$.time.temporal.InterfaceC8490o
    /* renamed from: x */
    public final C8494s mo14356x(TemporalAccessor temporalAccessor) {
        ChronoUnit chronoUnit = ChronoUnit.WEEKS;
        Enum r12 = this.f36350d;
        if (r12 == chronoUnit) {
            return this.f36351e;
        }
        if (r12 == ChronoUnit.MONTHS) {
            return m14378f(temporalAccessor, EnumC8476a.DAY_OF_MONTH);
        }
        if (r12 == ChronoUnit.YEARS) {
            return m14378f(temporalAccessor, EnumC8476a.DAY_OF_YEAR);
        }
        if (r12 == WeekFields.f36306h) {
            return m14379g(temporalAccessor);
        }
        if (r12 == ChronoUnit.FOREVER) {
            return EnumC8476a.YEAR.f36315b;
        }
        throw new IllegalStateException("unreachable, rangeUnit: " + r12 + ", this: " + this);
    }

    /* renamed from: f */
    public final C8494s m14378f(TemporalAccessor temporalAccessor, EnumC8476a enumC8476a) {
        int m14380h = m14380h(temporalAccessor.mo14079q(enumC8476a), m14374b(temporalAccessor));
        C8494s mo14080t = temporalAccessor.mo14080t(enumC8476a);
        return C8494s.m14366f(m14373a(m14380h, (int) mo14080t.f36339a), m14373a(m14380h, (int) mo14080t.f36342d));
    }

    /* renamed from: g */
    public final C8494s m14379g(TemporalAccessor temporalAccessor) {
        EnumC8476a enumC8476a = EnumC8476a.DAY_OF_YEAR;
        if (!temporalAccessor.mo14078g(enumC8476a)) {
            return f36345h;
        }
        int m14374b = m14374b(temporalAccessor);
        int mo14079q = temporalAccessor.mo14079q(enumC8476a);
        int m14380h = m14380h(mo14079q, m14374b);
        int m14373a = m14373a(m14380h, mo14079q);
        if (m14373a != 0) {
            if (m14373a >= m14373a(m14380h, this.f36348b.f36308b + ((int) temporalAccessor.mo14080t(enumC8476a).f36342d))) {
                return m14379g(AbstractC8385a.m14027M(temporalAccessor).mo14223r(temporalAccessor).mo14090e((r0 - mo14079q) + 8, (InterfaceC8492q) ChronoUnit.DAYS));
            }
            return C8494s.m14366f(1L, r1 - 1);
        }
        return m14379g(AbstractC8385a.m14027M(temporalAccessor).mo14223r(temporalAccessor).mo14092o(mo14079q + 7, ChronoUnit.DAYS));
    }

    public final String toString() {
        return this.f36347a + "[" + this.f36348b.toString() + "]";
    }
}
