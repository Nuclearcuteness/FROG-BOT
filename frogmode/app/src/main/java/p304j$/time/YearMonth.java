package p304j$.time;

import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.util.Locale;
import p304j$.com.android.tools.p305r8.AbstractC8385a;
import p304j$.time.chrono.C8416r;
import p304j$.time.format.C8457v;
import p304j$.time.format.DateTimeFormatter;
import p304j$.time.format.EnumC8433F;
import p304j$.time.format.EnumC8434G;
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
public final class YearMonth implements Temporal, InterfaceC8487l, Comparable<YearMonth>, Serializable {

    /* renamed from: c */
    public static final DateTimeFormatter f36082c;
    private static final long serialVersionUID = 4183400860270640070L;

    /* renamed from: a */
    public final int f36083a;

    /* renamed from: b */
    public final int f36084b;

    @Override // java.lang.Comparable
    public final int compareTo(YearMonth yearMonth) {
        YearMonth yearMonth2 = yearMonth;
        int i8 = this.f36083a - yearMonth2.f36083a;
        return i8 == 0 ? this.f36084b - yearMonth2.f36084b : i8;
    }

    static {
        C8457v c8457v = new C8457v();
        c8457v.m14324n(EnumC8476a.YEAR, 4, 10, EnumC8434G.EXCEEDS_PAD);
        c8457v.m14314d('-');
        c8457v.m14323m(EnumC8476a.MONTH_OF_YEAR, 2);
        f36082c = c8457v.m14328r(Locale.getDefault(), EnumC8433F.SMART, null);
    }

    /* renamed from: of */
    public static YearMonth m14168of(int i8, int i9) {
        EnumC8476a.YEAR.m14349S(i8);
        EnumC8476a.MONTH_OF_YEAR.m14349S(i9);
        return new YearMonth(i8, i9);
    }

    public static YearMonth from(TemporalAccessor temporalAccessor) {
        if (temporalAccessor instanceof YearMonth) {
            return (YearMonth) temporalAccessor;
        }
        Objects.m14410a(temporalAccessor, "temporal");
        try {
            if (!C8416r.f36142c.equals(AbstractC8385a.m14027M(temporalAccessor))) {
                temporalAccessor = LocalDate.m14095U(temporalAccessor);
            }
            return m14168of(temporalAccessor.mo14079q(EnumC8476a.YEAR), temporalAccessor.mo14079q(EnumC8476a.MONTH_OF_YEAR));
        } catch (C8388b e3) {
            throw new C8388b("Unable to obtain YearMonth from TemporalAccessor: " + temporalAccessor + " of type " + temporalAccessor.getClass().getName(), e3);
        }
    }

    public static YearMonth parse(CharSequence charSequence) {
        DateTimeFormatter dateTimeFormatter = f36082c;
        Objects.m14410a(dateTimeFormatter, "formatter");
        return (YearMonth) dateTimeFormatter.m14277a(charSequence, new C8426e(4));
    }

    public YearMonth(int i8, int i9) {
        this.f36083a = i8;
        this.f36084b = i9;
    }

    /* renamed from: V */
    public final YearMonth m14172V(int i8, int i9) {
        return (this.f36083a == i8 && this.f36084b == i9) ? this : new YearMonth(i8, i9);
    }

    @Override // p304j$.time.temporal.TemporalAccessor
    /* renamed from: g */
    public final boolean mo14078g(InterfaceC8490o interfaceC8490o) {
        return interfaceC8490o instanceof EnumC8476a ? interfaceC8490o == EnumC8476a.YEAR || interfaceC8490o == EnumC8476a.MONTH_OF_YEAR || interfaceC8490o == EnumC8476a.PROLEPTIC_MONTH || interfaceC8490o == EnumC8476a.YEAR_OF_ERA || interfaceC8490o == EnumC8476a.ERA : interfaceC8490o != null && interfaceC8490o.mo14354t(this);
    }

    @Override // p304j$.time.temporal.TemporalAccessor
    /* renamed from: t */
    public final C8494s mo14080t(InterfaceC8490o interfaceC8490o) {
        if (interfaceC8490o == EnumC8476a.YEAR_OF_ERA) {
            return C8494s.m14366f(1L, this.f36083a <= 0 ? 1000000000L : 999999999L);
        }
        return AbstractC8491p.m14364d(this, interfaceC8490o);
    }

    @Override // p304j$.time.temporal.TemporalAccessor
    /* renamed from: q */
    public final int mo14079q(InterfaceC8490o interfaceC8490o) {
        return mo14080t(interfaceC8490o).m14368a(mo14082x(interfaceC8490o), interfaceC8490o);
    }

    @Override // p304j$.time.temporal.TemporalAccessor
    /* renamed from: x */
    public final long mo14082x(InterfaceC8490o interfaceC8490o) {
        if (!(interfaceC8490o instanceof EnumC8476a)) {
            return interfaceC8490o.mo14352q(this);
        }
        int i8 = AbstractC8474s.f36298a[((EnumC8476a) interfaceC8490o).ordinal()];
        if (i8 == 1) {
            return this.f36084b;
        }
        if (i8 == 2) {
            return m14169S();
        }
        int i9 = this.f36083a;
        if (i8 == 3) {
            if (i9 < 1) {
                i9 = 1 - i9;
            }
            return i9;
        }
        if (i8 == 4) {
            return i9;
        }
        if (i8 == 5) {
            return i9 < 1 ? 0 : 1;
        }
        throw new C8493r(AbstractC8389c.m14204a("Unsupported field: ", interfaceC8490o));
    }

    /* renamed from: S */
    public final long m14169S() {
        return ((this.f36083a * 12) + this.f36084b) - 1;
    }

    public int lengthOfMonth() {
        return Month.m14156V(this.f36084b).m14158T(C8416r.f36142c.mo14217Q(this.f36083a));
    }

    @Override // p304j$.time.temporal.Temporal
    /* renamed from: s */
    public final Temporal mo14093s(LocalDate localDate) {
        localDate.getClass();
        return (YearMonth) AbstractC8385a.m14040a(localDate, this);
    }

    @Override // p304j$.time.temporal.Temporal
    /* renamed from: W, reason: merged with bridge method [inline-methods] */
    public final YearMonth mo14089d(long j8, InterfaceC8490o interfaceC8490o) {
        if (!(interfaceC8490o instanceof EnumC8476a)) {
            return (YearMonth) interfaceC8490o.mo14355w(this, j8);
        }
        EnumC8476a enumC8476a = (EnumC8476a) interfaceC8490o;
        enumC8476a.m14349S(j8);
        int i8 = AbstractC8474s.f36298a[enumC8476a.ordinal()];
        int i9 = this.f36083a;
        if (i8 == 1) {
            int i10 = (int) j8;
            EnumC8476a.MONTH_OF_YEAR.m14349S(i10);
            return m14172V(i9, i10);
        }
        if (i8 == 2) {
            return plusMonths(j8 - m14169S());
        }
        int i11 = this.f36084b;
        if (i8 == 3) {
            if (i9 < 1) {
                j8 = 1 - j8;
            }
            int i12 = (int) j8;
            EnumC8476a.YEAR.m14349S(i12);
            return m14172V(i12, i11);
        }
        if (i8 == 4) {
            int i13 = (int) j8;
            EnumC8476a.YEAR.m14349S(i13);
            return m14172V(i13, i11);
        }
        if (i8 != 5) {
            throw new C8493r(AbstractC8389c.m14204a("Unsupported field: ", interfaceC8490o));
        }
        if (mo14082x(EnumC8476a.ERA) == j8) {
            return this;
        }
        int i14 = 1 - i9;
        EnumC8476a.YEAR.m14349S(i14);
        return m14172V(i14, i11);
    }

    @Override // p304j$.time.temporal.Temporal
    /* renamed from: T, reason: merged with bridge method [inline-methods] */
    public final YearMonth mo14090e(long j8, InterfaceC8492q interfaceC8492q) {
        if (!(interfaceC8492q instanceof ChronoUnit)) {
            return (YearMonth) interfaceC8492q.mo14345o(this, j8);
        }
        switch (AbstractC8474s.f36299b[((ChronoUnit) interfaceC8492q).ordinal()]) {
            case 1:
                return plusMonths(j8);
            case 2:
                return m14171U(j8);
            case 3:
                return m14171U(AbstractC8385a.m14035U(j8, 10));
            case 4:
                return m14171U(AbstractC8385a.m14035U(j8, 100));
            case 5:
                return m14171U(AbstractC8385a.m14035U(j8, 1000));
            case 6:
                EnumC8476a enumC8476a = EnumC8476a.ERA;
                return mo14089d(AbstractC8385a.m14029O(mo14082x(enumC8476a), j8), enumC8476a);
            default:
                throw new C8493r("Unsupported unit: " + interfaceC8492q);
        }
    }

    /* renamed from: U */
    public final YearMonth m14171U(long j8) {
        if (j8 == 0) {
            return this;
        }
        EnumC8476a enumC8476a = EnumC8476a.YEAR;
        return m14172V(enumC8476a.f36315b.m14368a(this.f36083a + j8, enumC8476a), this.f36084b);
    }

    public YearMonth plusMonths(long j8) {
        if (j8 == 0) {
            return this;
        }
        long j9 = (this.f36083a * 12) + (this.f36084b - 1) + j8;
        EnumC8476a enumC8476a = EnumC8476a.YEAR;
        long j10 = 12;
        return m14172V(enumC8476a.f36315b.m14368a(AbstractC8385a.m14034T(j9, j10), enumC8476a), ((int) AbstractC8385a.m14033S(j9, j10)) + 1);
    }

    @Override // p304j$.time.temporal.Temporal
    /* renamed from: o */
    public final Temporal mo14092o(long j8, ChronoUnit chronoUnit) {
        return j8 == Long.MIN_VALUE ? mo14090e(Long.MAX_VALUE, chronoUnit).mo14090e(1L, chronoUnit) : mo14090e(-j8, chronoUnit);
    }

    @Override // p304j$.time.temporal.TemporalAccessor
    /* renamed from: w */
    public final Object mo14081w(C8426e c8426e) {
        if (c8426e == AbstractC8491p.f36333b) {
            return C8416r.f36142c;
        }
        if (c8426e == AbstractC8491p.f36334c) {
            return ChronoUnit.MONTHS;
        }
        return AbstractC8491p.m14363c(this, c8426e);
    }

    @Override // p304j$.time.temporal.InterfaceC8487l
    /* renamed from: D */
    public final Temporal mo14077D(Temporal temporal) {
        if (!AbstractC8385a.m14027M(temporal).equals(C8416r.f36142c)) {
            throw new C8388b("Adjustment only supported on ISO date-time");
        }
        return temporal.mo14089d(m14169S(), EnumC8476a.PROLEPTIC_MONTH);
    }

    @Override // p304j$.time.temporal.Temporal
    /* renamed from: f */
    public final long mo14091f(Temporal temporal, InterfaceC8492q interfaceC8492q) {
        YearMonth from = from(temporal);
        if (interfaceC8492q instanceof ChronoUnit) {
            long m14169S = from.m14169S() - m14169S();
            switch (AbstractC8474s.f36299b[((ChronoUnit) interfaceC8492q).ordinal()]) {
                case 1:
                    return m14169S;
                case 2:
                    return m14169S / 12;
                case 3:
                    return m14169S / 120;
                case 4:
                    return m14169S / 1200;
                case 5:
                    return m14169S / 12000;
                case 6:
                    EnumC8476a enumC8476a = EnumC8476a.ERA;
                    return from.mo14082x(enumC8476a) - mo14082x(enumC8476a);
                default:
                    throw new C8493r("Unsupported unit: " + interfaceC8492q);
            }
        }
        return interfaceC8492q.between(this, from);
    }

    public String format(DateTimeFormatter dateTimeFormatter) {
        Objects.m14410a(dateTimeFormatter, "formatter");
        return dateTimeFormatter.format(this);
    }

    public LocalDate atDay(int i8) {
        return LocalDate.m14100of(this.f36083a, this.f36084b, i8);
    }

    public LocalDate atEndOfMonth() {
        return LocalDate.m14100of(this.f36083a, this.f36084b, lengthOfMonth());
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof YearMonth) {
            YearMonth yearMonth = (YearMonth) obj;
            if (this.f36083a == yearMonth.f36083a && this.f36084b == yearMonth.f36084b) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return (this.f36084b << 27) ^ this.f36083a;
    }

    public String toString() {
        int i8 = this.f36083a;
        int abs = Math.abs(i8);
        StringBuilder sb = new StringBuilder(9);
        if (abs >= 1000) {
            sb.append(i8);
        } else if (i8 < 0) {
            sb.append(i8 - 10000);
            sb.deleteCharAt(1);
        } else {
            sb.append(i8 + 10000);
            sb.deleteCharAt(0);
        }
        int i9 = this.f36084b;
        sb.append(i9 < 10 ? "-0" : "-");
        sb.append(i9);
        return sb.toString();
    }

    private Object writeReplace() {
        return new C8472q((byte) 12, this);
    }

    private void readObject(ObjectInputStream objectInputStream) {
        throw new InvalidObjectException("Deserialization via serialization delegate");
    }
}
