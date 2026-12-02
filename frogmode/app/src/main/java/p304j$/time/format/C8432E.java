package p304j$.time.format;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import p304j$.com.android.tools.p305r8.AbstractC8385a;
import p304j$.time.AbstractC8389c;
import p304j$.time.C8388b;
import p304j$.time.C8426e;
import p304j$.time.C8471p;
import p304j$.time.Instant;
import p304j$.time.LocalDate;
import p304j$.time.LocalTime;
import p304j$.time.ZoneId;
import p304j$.time.ZoneOffset;
import p304j$.time.chrono.ChronoLocalDate;
import p304j$.time.chrono.InterfaceC8409k;
import p304j$.time.temporal.AbstractC8491p;
import p304j$.time.temporal.C8493r;
import p304j$.time.temporal.C8494s;
import p304j$.time.temporal.EnumC8476a;
import p304j$.time.temporal.InterfaceC8490o;
import p304j$.time.temporal.TemporalAccessor;
import p304j$.util.Objects;

/* renamed from: j$.time.format.E */
/* loaded from: classes2.dex */
public final class C8432E implements TemporalAccessor {

    /* renamed from: b */
    public ZoneId f36182b;

    /* renamed from: c */
    public InterfaceC8409k f36183c;

    /* renamed from: d */
    public boolean f36184d;

    /* renamed from: e */
    public EnumC8433F f36185e;

    /* renamed from: f */
    public ChronoLocalDate f36186f;

    /* renamed from: g */
    public LocalTime f36187g;

    /* renamed from: a */
    public final HashMap f36181a = new HashMap();

    /* renamed from: h */
    public C8471p f36188h = C8471p.f36290d;

    @Override // p304j$.time.temporal.TemporalAccessor
    /* renamed from: q */
    public final /* synthetic */ int mo14079q(InterfaceC8490o interfaceC8490o) {
        return AbstractC8491p.m14361a(this, interfaceC8490o);
    }

    @Override // p304j$.time.temporal.TemporalAccessor
    /* renamed from: t */
    public final /* synthetic */ C8494s mo14080t(InterfaceC8490o interfaceC8490o) {
        return AbstractC8491p.m14364d(this, interfaceC8490o);
    }

    @Override // p304j$.time.temporal.TemporalAccessor
    /* renamed from: g */
    public final boolean mo14078g(InterfaceC8490o interfaceC8490o) {
        if (this.f36181a.containsKey(interfaceC8490o)) {
            return true;
        }
        ChronoLocalDate chronoLocalDate = this.f36186f;
        if (chronoLocalDate != null && chronoLocalDate.mo14078g(interfaceC8490o)) {
            return true;
        }
        LocalTime localTime = this.f36187g;
        if (localTime == null || !localTime.mo14078g(interfaceC8490o)) {
            return (interfaceC8490o == null || (interfaceC8490o instanceof EnumC8476a) || !interfaceC8490o.mo14354t(this)) ? false : true;
        }
        return true;
    }

    @Override // p304j$.time.temporal.TemporalAccessor
    /* renamed from: x */
    public final long mo14082x(InterfaceC8490o interfaceC8490o) {
        Objects.m14410a(interfaceC8490o, "field");
        Long l8 = (Long) this.f36181a.get(interfaceC8490o);
        if (l8 != null) {
            return l8.longValue();
        }
        ChronoLocalDate chronoLocalDate = this.f36186f;
        if (chronoLocalDate != null && chronoLocalDate.mo14078g(interfaceC8490o)) {
            return this.f36186f.mo14082x(interfaceC8490o);
        }
        LocalTime localTime = this.f36187g;
        if (localTime != null && localTime.mo14078g(interfaceC8490o)) {
            return this.f36187g.mo14082x(interfaceC8490o);
        }
        if (interfaceC8490o instanceof EnumC8476a) {
            throw new C8493r(AbstractC8389c.m14204a("Unsupported field: ", interfaceC8490o));
        }
        return interfaceC8490o.mo14352q(this);
    }

    @Override // p304j$.time.temporal.TemporalAccessor
    /* renamed from: w */
    public final Object mo14081w(C8426e c8426e) {
        if (c8426e == AbstractC8491p.f36332a) {
            return this.f36182b;
        }
        if (c8426e == AbstractC8491p.f36333b) {
            return this.f36183c;
        }
        if (c8426e == AbstractC8491p.f36337f) {
            ChronoLocalDate chronoLocalDate = this.f36186f;
            if (chronoLocalDate != null) {
                return LocalDate.m14095U(chronoLocalDate);
            }
            return null;
        }
        if (c8426e == AbstractC8491p.f36338g) {
            return this.f36187g;
        }
        if (c8426e == AbstractC8491p.f36335d) {
            Long l8 = (Long) this.f36181a.get(EnumC8476a.OFFSET_SECONDS);
            if (l8 != null) {
                return ZoneOffset.m14185b0(l8.intValue());
            }
            ZoneId zoneId = this.f36182b;
            return zoneId instanceof ZoneOffset ? zoneId : c8426e.m14269i(this);
        }
        if (c8426e == AbstractC8491p.f36336e) {
            return c8426e.m14269i(this);
        }
        if (c8426e == AbstractC8491p.f36334c) {
            return null;
        }
        return c8426e.m14269i(this);
    }

    /* renamed from: B */
    public final void m14281B(InterfaceC8490o interfaceC8490o, EnumC8476a enumC8476a, Long l8) {
        Long l9 = (Long) this.f36181a.put(enumC8476a, l8);
        if (l9 == null || l9.longValue() == l8.longValue()) {
            return;
        }
        throw new C8388b("Conflict found: " + enumC8476a + " " + l9 + " differs from " + enumC8476a + " " + l8 + " while resolving  " + interfaceC8490o);
    }

    /* renamed from: m */
    public final void m14283m() {
        HashMap hashMap = this.f36181a;
        if (hashMap.containsKey(EnumC8476a.INSTANT_SECONDS)) {
            ZoneId zoneId = this.f36182b;
            if (zoneId != null) {
                m14284n(zoneId);
                return;
            }
            Long l8 = (Long) hashMap.get(EnumC8476a.OFFSET_SECONDS);
            if (l8 != null) {
                m14284n(ZoneOffset.m14185b0(l8.intValue()));
            }
        }
    }

    /* renamed from: n */
    public final void m14284n(ZoneId zoneId) {
        HashMap hashMap = this.f36181a;
        EnumC8476a enumC8476a = EnumC8476a.INSTANT_SECONDS;
        m14280A(this.f36183c.mo14215M(Instant.ofEpochSecond(((Long) hashMap.remove(enumC8476a)).longValue()), zoneId).mo14199c());
        m14281B(enumC8476a, EnumC8476a.SECOND_OF_DAY, Long.valueOf(r5.mo14198b().toSecondOfDay()));
    }

    /* renamed from: A */
    public final void m14280A(ChronoLocalDate chronoLocalDate) {
        ChronoLocalDate chronoLocalDate2 = this.f36186f;
        if (chronoLocalDate2 != null) {
            if (chronoLocalDate == null || chronoLocalDate2.equals(chronoLocalDate)) {
                return;
            }
            throw new C8388b("Conflict found: Fields resolved to two different dates: " + this.f36186f + " " + chronoLocalDate);
        }
        if (chronoLocalDate != null) {
            if (!this.f36183c.equals(chronoLocalDate.mo14112a())) {
                throw new C8388b("ChronoLocalDate must use the effective parsed chronology: " + this.f36183c);
            }
            this.f36186f = chronoLocalDate;
        }
    }

    /* renamed from: v */
    public final void m14286v() {
        HashMap hashMap = this.f36181a;
        EnumC8476a enumC8476a = EnumC8476a.CLOCK_HOUR_OF_DAY;
        if (hashMap.containsKey(enumC8476a)) {
            long longValue = ((Long) hashMap.remove(enumC8476a)).longValue();
            EnumC8433F enumC8433F = this.f36185e;
            if (enumC8433F == EnumC8433F.STRICT || (enumC8433F == EnumC8433F.SMART && longValue != 0)) {
                enumC8476a.m14349S(longValue);
            }
            EnumC8476a enumC8476a2 = EnumC8476a.HOUR_OF_DAY;
            if (longValue == 24) {
                longValue = 0;
            }
            m14281B(enumC8476a, enumC8476a2, Long.valueOf(longValue));
        }
        EnumC8476a enumC8476a3 = EnumC8476a.CLOCK_HOUR_OF_AMPM;
        if (hashMap.containsKey(enumC8476a3)) {
            long longValue2 = ((Long) hashMap.remove(enumC8476a3)).longValue();
            EnumC8433F enumC8433F2 = this.f36185e;
            if (enumC8433F2 == EnumC8433F.STRICT || (enumC8433F2 == EnumC8433F.SMART && longValue2 != 0)) {
                enumC8476a3.m14349S(longValue2);
            }
            m14281B(enumC8476a3, EnumC8476a.HOUR_OF_AMPM, Long.valueOf(longValue2 != 12 ? longValue2 : 0L));
        }
        EnumC8476a enumC8476a4 = EnumC8476a.AMPM_OF_DAY;
        if (hashMap.containsKey(enumC8476a4)) {
            EnumC8476a enumC8476a5 = EnumC8476a.HOUR_OF_AMPM;
            if (hashMap.containsKey(enumC8476a5)) {
                long longValue3 = ((Long) hashMap.remove(enumC8476a4)).longValue();
                long longValue4 = ((Long) hashMap.remove(enumC8476a5)).longValue();
                if (this.f36185e == EnumC8433F.LENIENT) {
                    m14281B(enumC8476a4, EnumC8476a.HOUR_OF_DAY, Long.valueOf(AbstractC8385a.m14029O(AbstractC8385a.m14035U(longValue3, 12), longValue4)));
                } else {
                    enumC8476a4.m14349S(longValue3);
                    enumC8476a5.m14349S(longValue3);
                    m14281B(enumC8476a4, EnumC8476a.HOUR_OF_DAY, Long.valueOf((longValue3 * 12) + longValue4));
                }
            }
        }
        EnumC8476a enumC8476a6 = EnumC8476a.NANO_OF_DAY;
        if (hashMap.containsKey(enumC8476a6)) {
            long longValue5 = ((Long) hashMap.remove(enumC8476a6)).longValue();
            if (this.f36185e != EnumC8433F.LENIENT) {
                enumC8476a6.m14349S(longValue5);
            }
            m14281B(enumC8476a6, EnumC8476a.HOUR_OF_DAY, Long.valueOf(longValue5 / 3600000000000L));
            m14281B(enumC8476a6, EnumC8476a.MINUTE_OF_HOUR, Long.valueOf((longValue5 / 60000000000L) % 60));
            m14281B(enumC8476a6, EnumC8476a.SECOND_OF_MINUTE, Long.valueOf((longValue5 / 1000000000) % 60));
            m14281B(enumC8476a6, EnumC8476a.NANO_OF_SECOND, Long.valueOf(longValue5 % 1000000000));
        }
        EnumC8476a enumC8476a7 = EnumC8476a.MICRO_OF_DAY;
        if (hashMap.containsKey(enumC8476a7)) {
            long longValue6 = ((Long) hashMap.remove(enumC8476a7)).longValue();
            if (this.f36185e != EnumC8433F.LENIENT) {
                enumC8476a7.m14349S(longValue6);
            }
            m14281B(enumC8476a7, EnumC8476a.SECOND_OF_DAY, Long.valueOf(longValue6 / 1000000));
            m14281B(enumC8476a7, EnumC8476a.MICRO_OF_SECOND, Long.valueOf(longValue6 % 1000000));
        }
        EnumC8476a enumC8476a8 = EnumC8476a.MILLI_OF_DAY;
        if (hashMap.containsKey(enumC8476a8)) {
            long longValue7 = ((Long) hashMap.remove(enumC8476a8)).longValue();
            if (this.f36185e != EnumC8433F.LENIENT) {
                enumC8476a8.m14349S(longValue7);
            }
            m14281B(enumC8476a8, EnumC8476a.SECOND_OF_DAY, Long.valueOf(longValue7 / 1000));
            m14281B(enumC8476a8, EnumC8476a.MILLI_OF_SECOND, Long.valueOf(longValue7 % 1000));
        }
        EnumC8476a enumC8476a9 = EnumC8476a.SECOND_OF_DAY;
        if (hashMap.containsKey(enumC8476a9)) {
            long longValue8 = ((Long) hashMap.remove(enumC8476a9)).longValue();
            if (this.f36185e != EnumC8433F.LENIENT) {
                enumC8476a9.m14349S(longValue8);
            }
            m14281B(enumC8476a9, EnumC8476a.HOUR_OF_DAY, Long.valueOf(longValue8 / 3600));
            m14281B(enumC8476a9, EnumC8476a.MINUTE_OF_HOUR, Long.valueOf((longValue8 / 60) % 60));
            m14281B(enumC8476a9, EnumC8476a.SECOND_OF_MINUTE, Long.valueOf(longValue8 % 60));
        }
        EnumC8476a enumC8476a10 = EnumC8476a.MINUTE_OF_DAY;
        if (hashMap.containsKey(enumC8476a10)) {
            long longValue9 = ((Long) hashMap.remove(enumC8476a10)).longValue();
            if (this.f36185e != EnumC8433F.LENIENT) {
                enumC8476a10.m14349S(longValue9);
            }
            m14281B(enumC8476a10, EnumC8476a.HOUR_OF_DAY, Long.valueOf(longValue9 / 60));
            m14281B(enumC8476a10, EnumC8476a.MINUTE_OF_HOUR, Long.valueOf(longValue9 % 60));
        }
        EnumC8476a enumC8476a11 = EnumC8476a.NANO_OF_SECOND;
        if (hashMap.containsKey(enumC8476a11)) {
            long longValue10 = ((Long) hashMap.get(enumC8476a11)).longValue();
            EnumC8433F enumC8433F3 = this.f36185e;
            EnumC8433F enumC8433F4 = EnumC8433F.LENIENT;
            if (enumC8433F3 != enumC8433F4) {
                enumC8476a11.m14349S(longValue10);
            }
            EnumC8476a enumC8476a12 = EnumC8476a.MICRO_OF_SECOND;
            if (hashMap.containsKey(enumC8476a12)) {
                long longValue11 = ((Long) hashMap.remove(enumC8476a12)).longValue();
                if (this.f36185e != enumC8433F4) {
                    enumC8476a12.m14349S(longValue11);
                }
                longValue10 = (longValue10 % 1000) + (longValue11 * 1000);
                m14281B(enumC8476a12, enumC8476a11, Long.valueOf(longValue10));
            }
            EnumC8476a enumC8476a13 = EnumC8476a.MILLI_OF_SECOND;
            if (hashMap.containsKey(enumC8476a13)) {
                long longValue12 = ((Long) hashMap.remove(enumC8476a13)).longValue();
                if (this.f36185e != enumC8433F4) {
                    enumC8476a13.m14349S(longValue12);
                }
                m14281B(enumC8476a13, enumC8476a11, Long.valueOf((longValue10 % 1000000) + (longValue12 * 1000000)));
            }
        }
        EnumC8476a enumC8476a14 = EnumC8476a.HOUR_OF_DAY;
        if (hashMap.containsKey(enumC8476a14)) {
            EnumC8476a enumC8476a15 = EnumC8476a.MINUTE_OF_HOUR;
            if (hashMap.containsKey(enumC8476a15)) {
                EnumC8476a enumC8476a16 = EnumC8476a.SECOND_OF_MINUTE;
                if (hashMap.containsKey(enumC8476a16) && hashMap.containsKey(enumC8476a11)) {
                    m14285r(((Long) hashMap.remove(enumC8476a14)).longValue(), ((Long) hashMap.remove(enumC8476a15)).longValue(), ((Long) hashMap.remove(enumC8476a16)).longValue(), ((Long) hashMap.remove(enumC8476a11)).longValue());
                }
            }
        }
    }

    /* renamed from: r */
    public final void m14285r(long j8, long j9, long j10, long j11) {
        if (this.f36185e == EnumC8433F.LENIENT) {
            long m14029O = AbstractC8385a.m14029O(AbstractC8385a.m14029O(AbstractC8385a.m14029O(AbstractC8385a.m14035U(j8, 3600000000000L), AbstractC8385a.m14035U(j9, 60000000000L)), AbstractC8385a.m14035U(j10, 1000000000L)), j11);
            m14287y(LocalTime.m14142X(AbstractC8385a.m14033S(m14029O, 86400000000000L)), C8471p.m14342a(0, 0, (int) AbstractC8385a.m14034T(m14029O, 86400000000000L)));
            return;
        }
        EnumC8476a enumC8476a = EnumC8476a.MINUTE_OF_HOUR;
        int m14368a = enumC8476a.f36315b.m14368a(j9, enumC8476a);
        EnumC8476a enumC8476a2 = EnumC8476a.NANO_OF_SECOND;
        int m14368a2 = enumC8476a2.f36315b.m14368a(j11, enumC8476a2);
        if (this.f36185e == EnumC8433F.SMART && j8 == 24 && m14368a == 0 && j10 == 0 && m14368a2 == 0) {
            m14287y(LocalTime.f36069g, C8471p.m14342a(0, 0, 1));
            return;
        }
        EnumC8476a enumC8476a3 = EnumC8476a.HOUR_OF_DAY;
        int m14368a3 = enumC8476a3.f36315b.m14368a(j8, enumC8476a3);
        EnumC8476a enumC8476a4 = EnumC8476a.SECOND_OF_MINUTE;
        m14287y(LocalTime.m14141W(m14368a3, m14368a, enumC8476a4.f36315b.m14368a(j10, enumC8476a4), m14368a2), C8471p.f36290d);
    }

    /* renamed from: y */
    public final void m14287y(LocalTime localTime, C8471p c8471p) {
        LocalTime localTime2 = this.f36187g;
        if (localTime2 != null) {
            if (!localTime2.equals(localTime)) {
                throw new C8388b("Conflict found: Fields resolved to different times: " + this.f36187g + " " + localTime);
            }
            C8471p c8471p2 = this.f36188h;
            c8471p2.getClass();
            C8471p c8471p3 = C8471p.f36290d;
            if (c8471p2 != c8471p3 && c8471p != c8471p3 && !this.f36188h.equals(c8471p)) {
                throw new C8388b("Conflict found: Fields resolved to different excess periods: " + this.f36188h + " " + c8471p);
            }
            this.f36188h = c8471p;
            return;
        }
        this.f36187g = localTime;
        this.f36188h = c8471p;
    }

    /* renamed from: h */
    public final void m14282h(TemporalAccessor temporalAccessor) {
        Iterator it = this.f36181a.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            InterfaceC8490o interfaceC8490o = (InterfaceC8490o) entry.getKey();
            if (temporalAccessor.mo14078g(interfaceC8490o)) {
                try {
                    long mo14082x = temporalAccessor.mo14082x(interfaceC8490o);
                    long longValue = ((Long) entry.getValue()).longValue();
                    if (mo14082x != longValue) {
                        throw new C8388b("Conflict found: Field " + interfaceC8490o + " " + mo14082x + " differs from " + interfaceC8490o + " " + longValue + " derived from " + temporalAccessor);
                    }
                    it.remove();
                } catch (RuntimeException unused) {
                }
            }
        }
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder(64);
        sb.append(this.f36181a);
        sb.append(',');
        sb.append(this.f36183c);
        if (this.f36182b != null) {
            sb.append(',');
            sb.append(this.f36182b);
        }
        if (this.f36186f != null || this.f36187g != null) {
            sb.append(" resolved to ");
            ChronoLocalDate chronoLocalDate = this.f36186f;
            if (chronoLocalDate != null) {
                sb.append(chronoLocalDate);
                if (this.f36187g != null) {
                    sb.append('T');
                    sb.append(this.f36187g);
                }
            } else {
                sb.append(this.f36187g);
            }
        }
        return sb.toString();
    }
}
