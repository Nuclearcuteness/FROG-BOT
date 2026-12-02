package p304j$.time.format;

import java.io.IOException;
import java.text.ParsePosition;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import p304j$.time.C8388b;
import p304j$.time.C8426e;
import p304j$.time.C8471p;
import p304j$.time.LocalTime;
import p304j$.time.ZoneId;
import p304j$.time.ZoneOffset;
import p304j$.time.chrono.C8416r;
import p304j$.time.chrono.ChronoLocalDate;
import p304j$.time.chrono.ChronoZonedDateTime;
import p304j$.time.chrono.InterfaceC8402d;
import p304j$.time.temporal.AbstractC8484i;
import p304j$.time.temporal.EnumC8476a;
import p304j$.time.temporal.InterfaceC8490o;
import p304j$.time.temporal.TemporalAccessor;
import p304j$.util.Objects;

/* loaded from: classes2.dex */
public final class DateTimeFormatter {
    public static final DateTimeFormatter BASIC_ISO_DATE;
    public static final DateTimeFormatter RFC_1123_DATE_TIME;

    /* renamed from: g */
    public static final DateTimeFormatter f36171g;

    /* renamed from: h */
    public static final DateTimeFormatter f36172h;

    /* renamed from: i */
    public static final DateTimeFormatter f36173i;

    /* renamed from: j */
    public static final DateTimeFormatter f36174j;

    /* renamed from: a */
    public final C8439d f36175a;

    /* renamed from: b */
    public final Locale f36176b;

    /* renamed from: c */
    public final C8431D f36177c;

    /* renamed from: d */
    public final EnumC8433F f36178d;

    /* renamed from: e */
    public final C8416r f36179e;

    /* renamed from: f */
    public final ZoneId f36180f;

    public static DateTimeFormatter ofPattern(String str) {
        C8457v c8457v = new C8457v();
        c8457v.m14318h(str);
        return c8457v.m14328r(Locale.getDefault(), EnumC8433F.SMART, null);
    }

    public static DateTimeFormatter ofPattern(String str, Locale locale) {
        C8457v c8457v = new C8457v();
        c8457v.m14318h(str);
        return c8457v.m14328r(locale, EnumC8433F.SMART, null);
    }

    public static DateTimeFormatter ofLocalizedDate(FormatStyle formatStyle) {
        Objects.m14410a(formatStyle, "dateStyle");
        C8457v c8457v = new C8457v();
        c8457v.m14313c(new C8444i(formatStyle));
        return c8457v.m14327q(EnumC8433F.SMART, C8416r.f36142c);
    }

    static {
        C8457v c8457v = new C8457v();
        EnumC8476a enumC8476a = EnumC8476a.YEAR;
        EnumC8434G enumC8434G = EnumC8434G.EXCEEDS_PAD;
        c8457v.m14324n(enumC8476a, 4, 10, enumC8434G);
        c8457v.m14314d('-');
        EnumC8476a enumC8476a2 = EnumC8476a.MONTH_OF_YEAR;
        c8457v.m14323m(enumC8476a2, 2);
        c8457v.m14314d('-');
        EnumC8476a enumC8476a3 = EnumC8476a.DAY_OF_MONTH;
        c8457v.m14323m(enumC8476a3, 2);
        EnumC8433F enumC8433F = EnumC8433F.STRICT;
        C8416r c8416r = C8416r.f36142c;
        DateTimeFormatter m14327q = c8457v.m14327q(enumC8433F, c8416r);
        f36171g = m14327q;
        C8457v c8457v2 = new C8457v();
        EnumC8452q enumC8452q = EnumC8452q.INSENSITIVE;
        c8457v2.m14313c(enumC8452q);
        c8457v2.m14311a(m14327q);
        C8446k c8446k = C8446k.f36218e;
        c8457v2.m14313c(c8446k);
        c8457v2.m14327q(enumC8433F, c8416r);
        C8457v c8457v3 = new C8457v();
        c8457v3.m14313c(enumC8452q);
        c8457v3.m14311a(m14327q);
        c8457v3.m14326p();
        c8457v3.m14313c(c8446k);
        c8457v3.m14327q(enumC8433F, c8416r);
        C8457v c8457v4 = new C8457v();
        EnumC8476a enumC8476a4 = EnumC8476a.HOUR_OF_DAY;
        c8457v4.m14323m(enumC8476a4, 2);
        c8457v4.m14314d(':');
        EnumC8476a enumC8476a5 = EnumC8476a.MINUTE_OF_HOUR;
        c8457v4.m14323m(enumC8476a5, 2);
        c8457v4.m14326p();
        c8457v4.m14314d(':');
        EnumC8476a enumC8476a6 = EnumC8476a.SECOND_OF_MINUTE;
        c8457v4.m14323m(enumC8476a6, 2);
        c8457v4.m14326p();
        c8457v4.m14312b(EnumC8476a.NANO_OF_SECOND, 0, 9, true);
        DateTimeFormatter m14327q2 = c8457v4.m14327q(enumC8433F, null);
        f36172h = m14327q2;
        C8457v c8457v5 = new C8457v();
        c8457v5.m14313c(enumC8452q);
        c8457v5.m14311a(m14327q2);
        c8457v5.m14313c(c8446k);
        c8457v5.m14327q(enumC8433F, null);
        C8457v c8457v6 = new C8457v();
        c8457v6.m14313c(enumC8452q);
        c8457v6.m14311a(m14327q2);
        c8457v6.m14326p();
        c8457v6.m14313c(c8446k);
        c8457v6.m14327q(enumC8433F, null);
        C8457v c8457v7 = new C8457v();
        c8457v7.m14313c(enumC8452q);
        c8457v7.m14311a(m14327q);
        c8457v7.m14314d('T');
        c8457v7.m14311a(m14327q2);
        DateTimeFormatter m14327q3 = c8457v7.m14327q(enumC8433F, c8416r);
        C8457v c8457v8 = new C8457v();
        c8457v8.m14313c(enumC8452q);
        c8457v8.m14311a(m14327q3);
        EnumC8452q enumC8452q2 = EnumC8452q.LENIENT;
        c8457v8.m14313c(enumC8452q2);
        c8457v8.m14313c(c8446k);
        EnumC8452q enumC8452q3 = EnumC8452q.STRICT;
        c8457v8.m14313c(enumC8452q3);
        DateTimeFormatter m14327q4 = c8457v8.m14327q(enumC8433F, c8416r);
        f36173i = m14327q4;
        C8457v c8457v9 = new C8457v();
        c8457v9.m14311a(m14327q4);
        c8457v9.m14326p();
        c8457v9.m14314d('[');
        EnumC8452q enumC8452q4 = EnumC8452q.SENSITIVE;
        c8457v9.m14313c(enumC8452q4);
        C8426e c8426e = C8457v.f36254h;
        c8457v9.m14313c(new C8455t(c8426e, "ZoneRegionId()"));
        c8457v9.m14314d(']');
        c8457v9.m14327q(enumC8433F, c8416r);
        C8457v c8457v10 = new C8457v();
        c8457v10.m14311a(m14327q3);
        c8457v10.m14326p();
        c8457v10.m14313c(c8446k);
        c8457v10.m14326p();
        c8457v10.m14314d('[');
        c8457v10.m14313c(enumC8452q4);
        c8457v10.m14313c(new C8455t(c8426e, "ZoneRegionId()"));
        c8457v10.m14314d(']');
        c8457v10.m14327q(enumC8433F, c8416r);
        C8457v c8457v11 = new C8457v();
        c8457v11.m14313c(enumC8452q);
        c8457v11.m14324n(enumC8476a, 4, 10, enumC8434G);
        c8457v11.m14314d('-');
        c8457v11.m14323m(EnumC8476a.DAY_OF_YEAR, 3);
        c8457v11.m14326p();
        c8457v11.m14313c(c8446k);
        c8457v11.m14327q(enumC8433F, c8416r);
        C8457v c8457v12 = new C8457v();
        c8457v12.m14313c(enumC8452q);
        c8457v12.m14324n(AbstractC8484i.f36323c, 4, 10, enumC8434G);
        c8457v12.m14315e("-W");
        c8457v12.m14323m(AbstractC8484i.f36322b, 2);
        c8457v12.m14314d('-');
        EnumC8476a enumC8476a7 = EnumC8476a.DAY_OF_WEEK;
        c8457v12.m14323m(enumC8476a7, 1);
        c8457v12.m14326p();
        c8457v12.m14313c(c8446k);
        c8457v12.m14327q(enumC8433F, c8416r);
        C8457v c8457v13 = new C8457v();
        c8457v13.m14313c(enumC8452q);
        c8457v13.m14313c(new C8442g());
        f36174j = c8457v13.m14327q(enumC8433F, null);
        C8457v c8457v14 = new C8457v();
        c8457v14.m14313c(enumC8452q);
        c8457v14.m14323m(enumC8476a, 4);
        c8457v14.m14323m(enumC8476a2, 2);
        c8457v14.m14323m(enumC8476a3, 2);
        c8457v14.m14326p();
        c8457v14.m14313c(enumC8452q2);
        c8457v14.m14317g("+HHMMss", "Z");
        c8457v14.m14313c(enumC8452q3);
        BASIC_ISO_DATE = c8457v14.m14327q(enumC8433F, c8416r);
        HashMap hashMap = new HashMap();
        hashMap.put(1L, "Mon");
        hashMap.put(2L, "Tue");
        hashMap.put(3L, "Wed");
        hashMap.put(4L, "Thu");
        hashMap.put(5L, "Fri");
        hashMap.put(6L, "Sat");
        hashMap.put(7L, "Sun");
        HashMap hashMap2 = new HashMap();
        hashMap2.put(1L, "Jan");
        hashMap2.put(2L, "Feb");
        hashMap2.put(3L, "Mar");
        hashMap2.put(4L, "Apr");
        hashMap2.put(5L, "May");
        hashMap2.put(6L, "Jun");
        hashMap2.put(7L, "Jul");
        hashMap2.put(8L, "Aug");
        hashMap2.put(9L, "Sep");
        hashMap2.put(10L, "Oct");
        hashMap2.put(11L, "Nov");
        hashMap2.put(12L, "Dec");
        C8457v c8457v15 = new C8457v();
        c8457v15.m14313c(enumC8452q);
        c8457v15.m14313c(enumC8452q2);
        c8457v15.m14326p();
        c8457v15.m14319i(enumC8476a7, hashMap);
        c8457v15.m14315e(", ");
        c8457v15.m14325o();
        c8457v15.m14324n(enumC8476a3, 1, 2, EnumC8434G.NOT_NEGATIVE);
        c8457v15.m14314d(' ');
        c8457v15.m14319i(enumC8476a2, hashMap2);
        c8457v15.m14314d(' ');
        c8457v15.m14323m(enumC8476a, 4);
        c8457v15.m14314d(' ');
        c8457v15.m14323m(enumC8476a4, 2);
        c8457v15.m14314d(':');
        c8457v15.m14323m(enumC8476a5, 2);
        c8457v15.m14326p();
        c8457v15.m14314d(':');
        c8457v15.m14323m(enumC8476a6, 2);
        c8457v15.m14325o();
        c8457v15.m14314d(' ');
        c8457v15.m14317g("+HHMM", "GMT");
        RFC_1123_DATE_TIME = c8457v15.m14327q(EnumC8433F.SMART, c8416r);
    }

    public DateTimeFormatter(C8439d c8439d, Locale locale, C8431D c8431d, EnumC8433F enumC8433F, C8416r c8416r, ZoneId zoneId) {
        Objects.m14410a(c8439d, "printerParser");
        this.f36175a = c8439d;
        Objects.m14410a(locale, "locale");
        this.f36176b = locale;
        Objects.m14410a(c8431d, "decimalStyle");
        this.f36177c = c8431d;
        Objects.m14410a(enumC8433F, "resolverStyle");
        this.f36178d = enumC8433F;
        this.f36179e = c8416r;
        this.f36180f = zoneId;
    }

    public DateTimeFormatter withZone(ZoneId zoneId) {
        if (Objects.equals(this.f36180f, zoneId)) {
            return this;
        }
        return new DateTimeFormatter(this.f36175a, this.f36176b, this.f36177c, this.f36178d, this.f36179e, zoneId);
    }

    public String format(TemporalAccessor temporalAccessor) {
        StringBuilder sb = new StringBuilder(32);
        Objects.m14410a(temporalAccessor, "temporal");
        try {
            this.f36175a.mo14288o(new C8461z(temporalAccessor, this), sb);
            return sb.toString();
        } catch (IOException e3) {
            throw new C8388b(e3.getMessage(), e3);
        }
    }

    /* renamed from: a */
    public final Object m14277a(CharSequence charSequence, C8426e c8426e) {
        String charSequence2;
        Objects.m14410a(charSequence, "text");
        try {
            return m14278b(charSequence).mo14081w(c8426e);
        } catch (C8459x e3) {
            throw e3;
        } catch (RuntimeException e8) {
            if (charSequence.length() > 64) {
                charSequence2 = charSequence.subSequence(0, 64).toString() + "...";
            } else {
                charSequence2 = charSequence.toString();
            }
            C8459x c8459x = new C8459x("Text '" + charSequence2 + "' could not be parsed: " + e8.getMessage(), e8);
            charSequence.toString();
            throw c8459x;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x02b6  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x02d7  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x02f4  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0302  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x0324  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x0228  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0255  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x025c  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0278  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0286  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0296  */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final C8432E m14278b(CharSequence charSequence) {
        String charSequence2;
        long j8;
        long j9;
        TemporalAccessor temporalAccessor;
        TemporalAccessor temporalAccessor2;
        Long l8;
        EnumC8476a enumC8476a;
        C8471p c8471p;
        C8471p c8471p2;
        int i8 = 0;
        ParsePosition parsePosition = new ParsePosition(0);
        Objects.m14410a(charSequence, "text");
        C8458w c8458w = new C8458w(this);
        int mo14289q = this.f36175a.mo14289q(c8458w, charSequence, parsePosition.getIndex());
        if (mo14289q < 0) {
            parsePosition.setErrorIndex(~mo14289q);
            c8458w = null;
        } else {
            parsePosition.setIndex(mo14289q);
        }
        if (c8458w != null && parsePosition.getErrorIndex() < 0 && parsePosition.getIndex() >= charSequence.length()) {
            C8432E m14331c = c8458w.m14331c();
            m14331c.f36183c = c8458w.m14332d();
            ZoneId zoneId = m14331c.f36182b;
            if (zoneId == null) {
                zoneId = c8458w.f36263a.f36180f;
            }
            m14331c.f36182b = zoneId;
            HashMap hashMap = m14331c.f36181a;
            m14331c.f36185e = this.f36178d;
            m14331c.m14283m();
            m14331c.m14280A(m14331c.f36183c.mo14213K(hashMap, m14331c.f36185e));
            m14331c.m14286v();
            if (hashMap.size() > 0) {
                loop0: while (i8 < 50) {
                    Iterator it = hashMap.entrySet().iterator();
                    while (it.hasNext()) {
                        InterfaceC8490o interfaceC8490o = (InterfaceC8490o) ((Map.Entry) it.next()).getKey();
                        TemporalAccessor mo14353s = interfaceC8490o.mo14353s(hashMap, m14331c, m14331c.f36185e);
                        if (mo14353s != null) {
                            if (mo14353s instanceof ChronoZonedDateTime) {
                                ChronoZonedDateTime chronoZonedDateTime = (ChronoZonedDateTime) mo14353s;
                                ZoneId zoneId2 = m14331c.f36182b;
                                if (zoneId2 == null) {
                                    m14331c.f36182b = chronoZonedDateTime.mo14203u();
                                } else if (!zoneId2.equals(chronoZonedDateTime.mo14203u())) {
                                    throw new C8388b("ChronoZonedDateTime must use the effective parsed zone: " + m14331c.f36182b);
                                }
                                mo14353s = chronoZonedDateTime.mo14193G();
                            }
                            if (mo14353s instanceof InterfaceC8402d) {
                                InterfaceC8402d interfaceC8402d = (InterfaceC8402d) mo14353s;
                                m14331c.m14287y(interfaceC8402d.mo14134b(), C8471p.f36290d);
                                m14331c.m14280A(interfaceC8402d.mo14136c());
                            } else if (mo14353s instanceof ChronoLocalDate) {
                                m14331c.m14280A((ChronoLocalDate) mo14353s);
                            } else if (mo14353s instanceof LocalTime) {
                                m14331c.m14287y((LocalTime) mo14353s, C8471p.f36290d);
                            } else {
                                throw new C8388b("Method resolve() can only return ChronoZonedDateTime, ChronoLocalDateTime, ChronoLocalDate or LocalTime");
                            }
                        } else if (!hashMap.containsKey(interfaceC8490o)) {
                            break;
                        }
                        i8++;
                    }
                }
                if (i8 == 50) {
                    throw new C8388b("One of the parsed fields has an incorrectly implemented resolve method");
                }
                if (i8 > 0) {
                    m14331c.m14283m();
                    m14331c.m14280A(m14331c.f36183c.mo14213K(hashMap, m14331c.f36185e));
                    m14331c.m14286v();
                }
            }
            if (m14331c.f36187g == null) {
                InterfaceC8490o interfaceC8490o2 = EnumC8476a.MILLI_OF_SECOND;
                if (hashMap.containsKey(interfaceC8490o2)) {
                    long longValue = ((Long) hashMap.remove(interfaceC8490o2)).longValue();
                    EnumC8476a enumC8476a2 = EnumC8476a.MICRO_OF_SECOND;
                    if (hashMap.containsKey(enumC8476a2)) {
                        long longValue2 = (((Long) hashMap.get(enumC8476a2)).longValue() % 1000) + (longValue * 1000);
                        m14331c.m14281B(interfaceC8490o2, enumC8476a2, Long.valueOf(longValue2));
                        hashMap.remove(enumC8476a2);
                        hashMap.put(EnumC8476a.NANO_OF_SECOND, Long.valueOf(longValue2 * 1000));
                    } else {
                        hashMap.put(EnumC8476a.NANO_OF_SECOND, Long.valueOf(longValue * 1000000));
                    }
                } else {
                    Object obj = EnumC8476a.MICRO_OF_SECOND;
                    if (hashMap.containsKey(obj)) {
                        hashMap.put(EnumC8476a.NANO_OF_SECOND, Long.valueOf(((Long) hashMap.remove(obj)).longValue() * 1000));
                    }
                }
                Object obj2 = EnumC8476a.HOUR_OF_DAY;
                Long l9 = (Long) hashMap.get(obj2);
                if (l9 != null) {
                    Object obj3 = EnumC8476a.MINUTE_OF_HOUR;
                    Long l10 = (Long) hashMap.get(obj3);
                    Object obj4 = EnumC8476a.SECOND_OF_MINUTE;
                    Long l11 = (Long) hashMap.get(obj4);
                    Object obj5 = EnumC8476a.NANO_OF_SECOND;
                    Long l12 = (Long) hashMap.get(obj5);
                    if ((l10 != null || (l11 == null && l12 == null)) && (l10 == null || l11 != null || l12 == null)) {
                        j9 = 0;
                        j8 = 1000000;
                        m14331c.m14285r(l9.longValue(), l10 != null ? l10.longValue() : 0L, l11 != null ? l11.longValue() : 0L, l12 != null ? l12.longValue() : 0L);
                        hashMap.remove(obj2);
                        hashMap.remove(obj3);
                        hashMap.remove(obj4);
                        hashMap.remove(obj5);
                        if (m14331c.f36185e != EnumC8433F.LENIENT && hashMap.size() > 0) {
                            for (Map.Entry entry : hashMap.entrySet()) {
                                InterfaceC8490o interfaceC8490o3 = (InterfaceC8490o) entry.getKey();
                                if ((interfaceC8490o3 instanceof EnumC8476a) && ((EnumC8476a) interfaceC8490o3).m14350T()) {
                                    ((EnumC8476a) interfaceC8490o3).m14349S(((Long) entry.getValue()).longValue());
                                }
                            }
                        }
                        temporalAccessor = m14331c.f36186f;
                        if (temporalAccessor != null) {
                            m14331c.m14282h(temporalAccessor);
                        }
                        temporalAccessor2 = m14331c.f36187g;
                        if (temporalAccessor2 != null) {
                            m14331c.m14282h(temporalAccessor2);
                            if (m14331c.f36186f != null && hashMap.size() > 0) {
                                m14331c.m14282h(m14331c.f36186f.mo14121z(m14331c.f36187g));
                            }
                        }
                        if (m14331c.f36186f != null && m14331c.f36187g != null) {
                            c8471p = m14331c.f36188h;
                            c8471p.getClass();
                            c8471p2 = C8471p.f36290d;
                            if (c8471p != c8471p2) {
                                m14331c.f36186f = m14331c.f36186f.mo14102I(m14331c.f36188h);
                                m14331c.f36188h = c8471p2;
                            }
                        }
                        if (m14331c.f36187g == null && (hashMap.containsKey(EnumC8476a.INSTANT_SECONDS) || hashMap.containsKey(EnumC8476a.SECOND_OF_DAY) || hashMap.containsKey(EnumC8476a.SECOND_OF_MINUTE))) {
                            enumC8476a = EnumC8476a.NANO_OF_SECOND;
                            if (!hashMap.containsKey(enumC8476a)) {
                                long longValue3 = ((Long) hashMap.get(enumC8476a)).longValue();
                                hashMap.put(EnumC8476a.MICRO_OF_SECOND, Long.valueOf(longValue3 / 1000));
                                hashMap.put(EnumC8476a.MILLI_OF_SECOND, Long.valueOf(longValue3 / j8));
                            } else {
                                hashMap.put(enumC8476a, Long.valueOf(j9));
                                hashMap.put(EnumC8476a.MICRO_OF_SECOND, Long.valueOf(j9));
                                hashMap.put(EnumC8476a.MILLI_OF_SECOND, Long.valueOf(j9));
                            }
                        }
                        if (m14331c.f36186f != null && m14331c.f36187g != null) {
                            l8 = (Long) hashMap.get(EnumC8476a.OFFSET_SECONDS);
                            if (l8 == null) {
                                hashMap.put(EnumC8476a.INSTANT_SECONDS, Long.valueOf(m14331c.f36186f.mo14121z(m14331c.f36187g).mo14138p(ZoneOffset.m14185b0(l8.intValue())).toEpochSecond()));
                                return m14331c;
                            }
                            if (m14331c.f36182b != null) {
                                hashMap.put(EnumC8476a.INSTANT_SECONDS, Long.valueOf(m14331c.f36186f.mo14121z(m14331c.f36187g).mo14138p(m14331c.f36182b).toEpochSecond()));
                            }
                        }
                        return m14331c;
                    }
                    j8 = 1000000;
                    j9 = 0;
                    temporalAccessor = m14331c.f36186f;
                    if (temporalAccessor != null) {
                    }
                    temporalAccessor2 = m14331c.f36187g;
                    if (temporalAccessor2 != null) {
                    }
                    if (m14331c.f36186f != null) {
                        c8471p = m14331c.f36188h;
                        c8471p.getClass();
                        c8471p2 = C8471p.f36290d;
                        if (c8471p != c8471p2) {
                        }
                    }
                    if (m14331c.f36187g == null) {
                        enumC8476a = EnumC8476a.NANO_OF_SECOND;
                        if (!hashMap.containsKey(enumC8476a)) {
                        }
                    }
                    if (m14331c.f36186f != null) {
                        l8 = (Long) hashMap.get(EnumC8476a.OFFSET_SECONDS);
                        if (l8 == null) {
                        }
                    }
                    return m14331c;
                }
            }
            j8 = 1000000;
            j9 = 0;
            if (m14331c.f36185e != EnumC8433F.LENIENT) {
                while (r2.hasNext()) {
                }
            }
            temporalAccessor = m14331c.f36186f;
            if (temporalAccessor != null) {
            }
            temporalAccessor2 = m14331c.f36187g;
            if (temporalAccessor2 != null) {
            }
            if (m14331c.f36186f != null) {
            }
            if (m14331c.f36187g == null) {
            }
            if (m14331c.f36186f != null) {
            }
            return m14331c;
        }
        if (charSequence.length() > 64) {
            charSequence2 = charSequence.subSequence(0, 64).toString() + "...";
        } else {
            charSequence2 = charSequence.toString();
        }
        if (parsePosition.getErrorIndex() >= 0) {
            String str = "Text '" + charSequence2 + "' could not be parsed at index " + parsePosition.getErrorIndex();
            parsePosition.getErrorIndex();
            throw new C8459x(str, charSequence);
        }
        String str2 = "Text '" + charSequence2 + "' could not be parsed, unparsed text found at index " + parsePosition.getIndex();
        parsePosition.getIndex();
        throw new C8459x(str2, charSequence);
    }

    public final String toString() {
        String c8439d = this.f36175a.toString();
        return c8439d.startsWith("[") ? c8439d : c8439d.substring(1, c8439d.length() - 1);
    }

    /* renamed from: c */
    public final C8439d m14279c() {
        C8439d c8439d = this.f36175a;
        return !c8439d.f36205b ? c8439d : new C8439d(c8439d.f36204a, false);
    }
}
