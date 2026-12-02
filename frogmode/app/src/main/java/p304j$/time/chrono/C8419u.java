package p304j$.time.chrono;

import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import p304j$.com.android.tools.p305r8.AbstractC8385a;
import p304j$.time.C8388b;
import p304j$.time.C8426e;
import p304j$.time.Instant;
import p304j$.time.LocalDate;
import p304j$.time.ZoneId;
import p304j$.time.format.EnumC8433F;
import p304j$.time.temporal.AbstractC8491p;
import p304j$.time.temporal.C8493r;
import p304j$.time.temporal.C8494s;
import p304j$.time.temporal.ChronoUnit;
import p304j$.time.temporal.EnumC8476a;
import p304j$.time.temporal.TemporalAccessor;

/* renamed from: j$.time.chrono.u */
/* loaded from: classes2.dex */
public final class C8419u extends AbstractC8399a implements Serializable {

    /* renamed from: c */
    public static final C8419u f36146c = new C8419u();
    private static final long serialVersionUID = 459996390165777884L;

    @Override // p304j$.time.chrono.InterfaceC8409k
    /* renamed from: n */
    public final String mo14221n() {
        return "Japanese";
    }

    @Override // p304j$.time.chrono.InterfaceC8409k
    /* renamed from: v */
    public final String mo14224v() {
        return "japanese";
    }

    @Override // p304j$.time.chrono.InterfaceC8409k
    /* renamed from: H */
    public final ChronoLocalDate mo14212H(int i8, int i9, int i10) {
        return new C8421w(LocalDate.m14100of(i8, i9, i10));
    }

    @Override // p304j$.time.chrono.InterfaceC8409k
    /* renamed from: y */
    public final ChronoLocalDate mo14225y(int i8, int i9) {
        return new C8421w(LocalDate.m14098d0(i8, i9));
    }

    @Override // p304j$.time.chrono.InterfaceC8409k
    /* renamed from: m */
    public final ChronoLocalDate mo14220m(long j8) {
        return new C8421w(LocalDate.m14097c0(j8));
    }

    @Override // p304j$.time.chrono.AbstractC8399a
    /* renamed from: q */
    public final ChronoLocalDate mo14222q() {
        return new C8421w(LocalDate.m14095U(LocalDate.m14096b0(AbstractC8385a.m14039Y())));
    }

    @Override // p304j$.time.chrono.InterfaceC8409k
    /* renamed from: r */
    public final ChronoLocalDate mo14223r(TemporalAccessor temporalAccessor) {
        if (temporalAccessor instanceof C8421w) {
            return (C8421w) temporalAccessor;
        }
        return new C8421w(LocalDate.m14095U(temporalAccessor));
    }

    @Override // p304j$.time.chrono.InterfaceC8409k
    /* renamed from: O */
    public final List mo14216O() {
        C8422x[] c8422xArr = C8422x.f36153e;
        return AbstractC8385a.m14031Q((C8422x[]) Arrays.copyOf(c8422xArr, c8422xArr.length));
    }

    @Override // p304j$.time.chrono.InterfaceC8409k
    /* renamed from: Q */
    public final boolean mo14217Q(long j8) {
        return C8416r.f36142c.mo14217Q(j8);
    }

    private C8419u() {
    }

    @Override // p304j$.time.chrono.InterfaceC8409k
    /* renamed from: h */
    public final int mo14219h(InterfaceC8410l interfaceC8410l, int i8) {
        if (!(interfaceC8410l instanceof C8422x)) {
            throw new ClassCastException("Era must be JapaneseEra");
        }
        C8422x c8422x = (C8422x) interfaceC8410l;
        int year = (c8422x.f36155b.getYear() + i8) - 1;
        if (i8 != 1 && (year < -999999999 || year > 999999999 || year < c8422x.f36155b.getYear() || interfaceC8410l != C8422x.m14265h(LocalDate.m14100of(year, 1, 1)))) {
            throw new C8388b("Invalid yearOfEra value");
        }
        return year;
    }

    @Override // p304j$.time.chrono.InterfaceC8409k
    /* renamed from: R */
    public final InterfaceC8410l mo14218R(int i8) {
        return C8422x.m14266n(i8);
    }

    @Override // p304j$.time.chrono.InterfaceC8409k
    /* renamed from: L */
    public final C8494s mo14214L(EnumC8476a enumC8476a) {
        switch (AbstractC8418t.f36145a[enumC8476a.ordinal()]) {
            case 1:
            case 2:
            case 3:
            case 4:
                throw new C8493r("Unsupported field: " + enumC8476a);
            case 5:
                C8422x[] c8422xArr = C8422x.f36153e;
                int year = c8422xArr[c8422xArr.length - 1].f36155b.getYear();
                int year2 = 1000000000 - c8422xArr[c8422xArr.length - 1].f36155b.getYear();
                int year3 = c8422xArr[0].f36155b.getYear();
                for (int i8 = 1; i8 < c8422xArr.length; i8++) {
                    C8422x c8422x = c8422xArr[i8];
                    year2 = Math.min(year2, (c8422x.f36155b.getYear() - year3) + 1);
                    year3 = c8422x.f36155b.getYear();
                }
                return C8494s.m14367g(1L, year2, 999999999 - year);
            case 6:
                C8422x c8422x2 = C8422x.f36152d;
                C8494s c8494s = EnumC8476a.DAY_OF_YEAR.f36315b;
                C8422x[] c8422xArr2 = C8422x.f36153e;
                long j8 = c8494s.f36341c;
                for (C8422x c8422x3 : c8422xArr2) {
                    long min = Math.min(j8, (c8422x3.f36155b.mo14105P() - c8422x3.f36155b.m14108W()) + 1);
                    if (c8422x3.m14267m() != null) {
                        min = Math.min(min, c8422x3.m14267m().f36155b.m14108W() - 1);
                    }
                    j8 = min;
                }
                return C8494s.m14367g(1L, j8, EnumC8476a.DAY_OF_YEAR.f36315b.f36342d);
            case 7:
                return C8494s.m14366f(C8421w.f36148d.getYear(), 999999999L);
            case 8:
                long j9 = C8422x.f36152d.f36154a;
                C8422x[] c8422xArr3 = C8422x.f36153e;
                return C8494s.m14366f(j9, c8422xArr3[c8422xArr3.length - 1].f36154a);
            default:
                return enumC8476a.f36315b;
        }
    }

    @Override // p304j$.time.chrono.AbstractC8399a, p304j$.time.chrono.InterfaceC8409k
    /* renamed from: K */
    public final ChronoLocalDate mo14213K(Map map, EnumC8433F enumC8433F) {
        return (C8421w) super.mo14213K(map, enumC8433F);
    }

    @Override // p304j$.time.chrono.AbstractC8399a
    /* renamed from: D */
    public final ChronoLocalDate mo14234D(Map map, EnumC8433F enumC8433F) {
        C8421w m14263Z;
        EnumC8476a enumC8476a = EnumC8476a.ERA;
        Long l8 = (Long) map.get(enumC8476a);
        C8422x m14266n = l8 != null ? C8422x.m14266n(mo14214L(enumC8476a).m14368a(l8.longValue(), enumC8476a)) : null;
        EnumC8476a enumC8476a2 = EnumC8476a.YEAR_OF_ERA;
        Long l9 = (Long) map.get(enumC8476a2);
        int m14368a = l9 != null ? mo14214L(enumC8476a2).m14368a(l9.longValue(), enumC8476a2) : 0;
        if (m14266n == null && l9 != null && !map.containsKey(EnumC8476a.YEAR) && enumC8433F != EnumC8433F.STRICT) {
            C8422x[] c8422xArr = C8422x.f36153e;
            m14266n = ((C8422x[]) Arrays.copyOf(c8422xArr, c8422xArr.length))[((C8422x[]) Arrays.copyOf(c8422xArr, c8422xArr.length)).length - 1];
        }
        if (l9 != null && m14266n != null) {
            EnumC8476a enumC8476a3 = EnumC8476a.MONTH_OF_YEAR;
            boolean containsKey = map.containsKey(enumC8476a3);
            LocalDate localDate = m14266n.f36155b;
            if (containsKey) {
                EnumC8476a enumC8476a4 = EnumC8476a.DAY_OF_MONTH;
                if (map.containsKey(enumC8476a4)) {
                    map.remove(enumC8476a);
                    map.remove(enumC8476a2);
                    if (enumC8433F == EnumC8433F.LENIENT) {
                        return new C8421w(LocalDate.m14100of((localDate.getYear() + m14368a) - 1, 1, 1)).m14261X(AbstractC8385a.m14036V(((Long) map.remove(enumC8476a3)).longValue(), 1L), ChronoUnit.MONTHS).m14261X(AbstractC8385a.m14036V(((Long) map.remove(enumC8476a4)).longValue(), 1L), ChronoUnit.DAYS);
                    }
                    int m14368a2 = mo14214L(enumC8476a3).m14368a(((Long) map.remove(enumC8476a3)).longValue(), enumC8476a3);
                    int m14368a3 = mo14214L(enumC8476a4).m14368a(((Long) map.remove(enumC8476a4)).longValue(), enumC8476a4);
                    if (enumC8433F != EnumC8433F.SMART) {
                        LocalDate localDate2 = C8421w.f36148d;
                        LocalDate m14100of = LocalDate.m14100of((localDate.getYear() + m14368a) - 1, m14368a2, m14368a3);
                        if (m14100of.isBefore(localDate) || m14266n != C8422x.m14265h(m14100of)) {
                            throw new C8388b("year, month, and day not valid for Era");
                        }
                        return new C8421w(m14266n, m14368a, m14100of);
                    }
                    if (m14368a < 1) {
                        throw new C8388b("Invalid YearOfEra: " + m14368a);
                    }
                    int year = (localDate.getYear() + m14368a) - 1;
                    try {
                        m14263Z = new C8421w(LocalDate.m14100of(year, m14368a2, m14368a3));
                    } catch (C8388b unused) {
                        m14263Z = new C8421w(LocalDate.m14100of(year, m14368a2, 1)).m14263Z(new C8426e(7));
                    }
                    if (m14263Z.f36150b == m14266n || AbstractC8491p.m14361a(m14263Z, EnumC8476a.YEAR_OF_ERA) <= 1 || m14368a <= 1) {
                        return m14263Z;
                    }
                    throw new C8388b("Invalid YearOfEra for Era: " + m14266n + " " + m14368a);
                }
            }
            EnumC8476a enumC8476a5 = EnumC8476a.DAY_OF_YEAR;
            if (map.containsKey(enumC8476a5)) {
                map.remove(enumC8476a);
                map.remove(enumC8476a2);
                if (enumC8433F == EnumC8433F.LENIENT) {
                    return new C8421w(LocalDate.m14098d0((localDate.getYear() + m14368a) - 1, 1)).m14261X(AbstractC8385a.m14036V(((Long) map.remove(enumC8476a5)).longValue(), 1L), ChronoUnit.DAYS);
                }
                int m14368a4 = mo14214L(enumC8476a5).m14368a(((Long) map.remove(enumC8476a5)).longValue(), enumC8476a5);
                LocalDate localDate3 = C8421w.f36148d;
                LocalDate m14098d0 = m14368a == 1 ? LocalDate.m14098d0(localDate.getYear(), (localDate.m14108W() + m14368a4) - 1) : LocalDate.m14098d0((localDate.getYear() + m14368a) - 1, m14368a4);
                if (m14098d0.isBefore(localDate) || m14266n != C8422x.m14265h(m14098d0)) {
                    throw new C8388b("Invalid parameters");
                }
                return new C8421w(m14266n, m14368a, m14098d0);
            }
        }
        return null;
    }

    @Override // p304j$.time.chrono.InterfaceC8409k
    /* renamed from: M */
    public final ChronoZonedDateTime mo14215M(Instant instant, ZoneId zoneId) {
        return C8408j.m14247T(this, instant, zoneId);
    }

    private void readObject(ObjectInputStream objectInputStream) {
        throw new InvalidObjectException("Deserialization via serialization delegate");
    }

    public Object writeReplace() {
        return new C8393D((byte) 1, this);
    }
}
