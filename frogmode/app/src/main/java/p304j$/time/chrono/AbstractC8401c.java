package p304j$.time.chrono;

import java.io.Serializable;
import p304j$.com.android.tools.p305r8.AbstractC8385a;
import p304j$.time.AbstractC8389c;
import p304j$.time.C8426e;
import p304j$.time.LocalTime;
import p304j$.time.temporal.AbstractC8491p;
import p304j$.time.temporal.C8493r;
import p304j$.time.temporal.C8494s;
import p304j$.time.temporal.ChronoUnit;
import p304j$.time.temporal.EnumC8476a;
import p304j$.time.temporal.InterfaceC8487l;
import p304j$.time.temporal.InterfaceC8489n;
import p304j$.time.temporal.InterfaceC8490o;
import p304j$.time.temporal.InterfaceC8492q;
import p304j$.time.temporal.Temporal;
import p304j$.util.Objects;

/* renamed from: j$.time.chrono.c */
/* loaded from: classes2.dex */
public abstract class AbstractC8401c implements ChronoLocalDate, Temporal, InterfaceC8487l, Serializable {
    private static final long serialVersionUID = 6282433883239719096L;

    @Override // p304j$.time.temporal.InterfaceC8487l
    /* renamed from: D */
    public final /* synthetic */ Temporal mo14077D(Temporal temporal) {
        return AbstractC8385a.m14040a(this, temporal);
    }

    /* renamed from: U */
    public abstract ChronoLocalDate mo14206U(long j8);

    /* renamed from: V */
    public abstract ChronoLocalDate mo14207V(long j8);

    /* renamed from: W */
    public abstract ChronoLocalDate mo14208W(long j8);

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // java.lang.Comparable
    public final /* synthetic */ int compareTo(ChronoLocalDate chronoLocalDate) {
        return AbstractC8385a.m14044e(this, chronoLocalDate);
    }

    @Override // p304j$.time.chrono.ChronoLocalDate, p304j$.time.temporal.TemporalAccessor
    /* renamed from: g */
    public /* synthetic */ boolean mo14078g(InterfaceC8490o interfaceC8490o) {
        return AbstractC8385a.m14057r(this, interfaceC8490o);
    }

    @Override // p304j$.time.temporal.TemporalAccessor
    /* renamed from: q */
    public final /* synthetic */ int mo14079q(InterfaceC8490o interfaceC8490o) {
        return AbstractC8491p.m14361a(this, interfaceC8490o);
    }

    @Override // p304j$.time.temporal.TemporalAccessor
    /* renamed from: t */
    public /* synthetic */ C8494s mo14080t(InterfaceC8490o interfaceC8490o) {
        return AbstractC8491p.m14364d(this, interfaceC8490o);
    }

    @Override // p304j$.time.temporal.TemporalAccessor
    /* renamed from: w */
    public final /* synthetic */ Object mo14081w(C8426e c8426e) {
        return AbstractC8385a.m14060u(this, c8426e);
    }

    /* renamed from: S */
    public static ChronoLocalDate m14237S(InterfaceC8409k interfaceC8409k, Temporal temporal) {
        ChronoLocalDate chronoLocalDate = (ChronoLocalDate) temporal;
        if (interfaceC8409k.equals(chronoLocalDate.mo14112a())) {
            return chronoLocalDate;
        }
        throw new ClassCastException("Chronology mismatch, expected: " + interfaceC8409k.mo14221n() + ", actual: " + chronoLocalDate.mo14112a().mo14221n());
    }

    @Override // p304j$.time.chrono.ChronoLocalDate
    /* renamed from: z */
    public InterfaceC8402d mo14121z(LocalTime localTime) {
        return new C8404f(this, localTime);
    }

    @Override // p304j$.time.temporal.Temporal
    /* renamed from: e */
    public ChronoLocalDate mo14090e(long j8, InterfaceC8492q interfaceC8492q) {
        boolean z8 = interfaceC8492q instanceof ChronoUnit;
        if (!z8) {
            if (!z8) {
                return m14237S(mo14112a(), interfaceC8492q.mo14345o(this, j8));
            }
            throw new C8493r("Unsupported unit: " + interfaceC8492q);
        }
        switch (AbstractC8400b.f36110a[((ChronoUnit) interfaceC8492q).ordinal()]) {
            case 1:
                return mo14206U(j8);
            case 2:
                return mo14206U(AbstractC8385a.m14035U(j8, 7));
            case 3:
                return mo14207V(j8);
            case 4:
                return mo14208W(j8);
            case 5:
                return mo14208W(AbstractC8385a.m14035U(j8, 10));
            case 6:
                return mo14208W(AbstractC8385a.m14035U(j8, 100));
            case 7:
                return mo14208W(AbstractC8385a.m14035U(j8, 1000));
            case 8:
                EnumC8476a enumC8476a = EnumC8476a.ERA;
                return mo14089d(AbstractC8385a.m14029O(mo14082x(enumC8476a), j8), (InterfaceC8490o) enumC8476a);
            default:
                throw new C8493r("Unsupported unit: " + interfaceC8492q);
        }
    }

    @Override // p304j$.time.chrono.ChronoLocalDate
    /* renamed from: E */
    public InterfaceC8410l mo14101E() {
        return mo14112a().mo14218R(AbstractC8491p.m14361a(this, EnumC8476a.ERA));
    }

    @Override // p304j$.time.chrono.ChronoLocalDate
    /* renamed from: J */
    public boolean mo14103J() {
        return mo14112a().mo14217Q(mo14082x(EnumC8476a.YEAR));
    }

    @Override // p304j$.time.chrono.ChronoLocalDate
    /* renamed from: P */
    public int mo14105P() {
        return mo14103J() ? 366 : 365;
    }

    @Override // p304j$.time.chrono.ChronoLocalDate, p304j$.time.temporal.Temporal
    /* renamed from: f */
    public final long mo14091f(Temporal temporal, InterfaceC8492q interfaceC8492q) {
        Objects.m14410a(temporal, "endExclusive");
        ChronoLocalDate mo14223r = mo14112a().mo14223r(temporal);
        if (!(interfaceC8492q instanceof ChronoUnit)) {
            Objects.m14410a(interfaceC8492q, "unit");
            return interfaceC8492q.between(this, mo14223r);
        }
        switch (AbstractC8400b.f36110a[((ChronoUnit) interfaceC8492q).ordinal()]) {
            case 1:
                return mo14223r.toEpochDay() - toEpochDay();
            case 2:
                return (mo14223r.toEpochDay() - toEpochDay()) / 7;
            case 3:
                return m14238T(mo14223r);
            case 4:
                return m14238T(mo14223r) / 12;
            case 5:
                return m14238T(mo14223r) / 120;
            case 6:
                return m14238T(mo14223r) / 1200;
            case 7:
                return m14238T(mo14223r) / 12000;
            case 8:
                EnumC8476a enumC8476a = EnumC8476a.ERA;
                return mo14223r.mo14082x(enumC8476a) - mo14082x(enumC8476a);
            default:
                throw new C8493r("Unsupported unit: " + interfaceC8492q);
        }
    }

    /* renamed from: T */
    public final long m14238T(ChronoLocalDate chronoLocalDate) {
        if (mo14112a().mo14214L(EnumC8476a.MONTH_OF_YEAR).f36342d != 12) {
            throw new IllegalStateException("ChronoLocalDateImpl only supports Chronologies with 12 months per year");
        }
        EnumC8476a enumC8476a = EnumC8476a.PROLEPTIC_MONTH;
        long mo14082x = mo14082x(enumC8476a) * 32;
        EnumC8476a enumC8476a2 = EnumC8476a.DAY_OF_MONTH;
        return (((chronoLocalDate.mo14082x(enumC8476a) * 32) + chronoLocalDate.mo14079q(enumC8476a2)) - (mo14082x + AbstractC8491p.m14361a(this, enumC8476a2))) / 32;
    }

    @Override // p304j$.time.chrono.ChronoLocalDate
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof ChronoLocalDate) && AbstractC8385a.m14044e(this, (ChronoLocalDate) obj) == 0;
    }

    @Override // p304j$.time.chrono.ChronoLocalDate
    public int hashCode() {
        long epochDay = toEpochDay();
        return mo14112a().hashCode() ^ ((int) (epochDay ^ (epochDay >>> 32)));
    }

    @Override // p304j$.time.temporal.Temporal
    /* renamed from: l */
    public ChronoLocalDate mo14093s(InterfaceC8487l interfaceC8487l) {
        return m14237S(mo14112a(), interfaceC8487l.mo14077D(this));
    }

    @Override // p304j$.time.chrono.ChronoLocalDate
    public final String toString() {
        long mo14082x = mo14082x(EnumC8476a.YEAR_OF_ERA);
        long mo14082x2 = mo14082x(EnumC8476a.MONTH_OF_YEAR);
        long mo14082x3 = mo14082x(EnumC8476a.DAY_OF_MONTH);
        StringBuilder sb = new StringBuilder(30);
        sb.append(mo14112a().toString());
        sb.append(" ");
        sb.append(mo14101E());
        sb.append(" ");
        sb.append(mo14082x);
        sb.append(mo14082x2 < 10 ? "-0" : "-");
        sb.append(mo14082x2);
        sb.append(mo14082x3 < 10 ? "-0" : "-");
        sb.append(mo14082x3);
        return sb.toString();
    }

    @Override // p304j$.time.temporal.Temporal
    /* renamed from: d */
    public ChronoLocalDate mo14089d(long j8, InterfaceC8490o interfaceC8490o) {
        if (interfaceC8490o instanceof EnumC8476a) {
            throw new C8493r(AbstractC8389c.m14204a("Unsupported field: ", interfaceC8490o));
        }
        return m14237S(mo14112a(), interfaceC8490o.mo14355w(this, j8));
    }

    @Override // p304j$.time.chrono.ChronoLocalDate
    /* renamed from: I */
    public ChronoLocalDate mo14102I(InterfaceC8489n interfaceC8489n) {
        return m14237S(mo14112a(), interfaceC8489n.mo14244o(this));
    }

    @Override // p304j$.time.temporal.Temporal
    /* renamed from: N */
    public ChronoLocalDate mo14092o(long j8, InterfaceC8492q interfaceC8492q) {
        return m14237S(mo14112a(), AbstractC8491p.m14362b(this, j8, interfaceC8492q));
    }

    @Override // p304j$.time.chrono.ChronoLocalDate
    public long toEpochDay() {
        return mo14082x(EnumC8476a.EPOCH_DAY);
    }
}
