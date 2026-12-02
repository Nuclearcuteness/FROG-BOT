package p304j$.time.chrono;

import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import p304j$.com.android.tools.p305r8.AbstractC8385a;
import p304j$.time.AbstractC8389c;
import p304j$.time.C8426e;
import p304j$.time.LocalDate;
import p304j$.time.LocalTime;
import p304j$.time.ZoneId;
import p304j$.time.ZoneOffset;
import p304j$.time.temporal.AbstractC8491p;
import p304j$.time.temporal.C8494s;
import p304j$.time.temporal.ChronoUnit;
import p304j$.time.temporal.EnumC8476a;
import p304j$.time.temporal.InterfaceC8487l;
import p304j$.time.temporal.InterfaceC8490o;
import p304j$.time.temporal.InterfaceC8492q;
import p304j$.time.temporal.Temporal;
import p304j$.util.Objects;

/* renamed from: j$.time.chrono.f */
/* loaded from: classes2.dex */
public final class C8404f implements InterfaceC8402d, Temporal, InterfaceC8487l, Serializable {
    private static final long serialVersionUID = 4556003607393004514L;

    /* renamed from: a */
    public final transient ChronoLocalDate f36112a;

    /* renamed from: b */
    public final transient LocalTime f36113b;

    @Override // p304j$.time.chrono.InterfaceC8402d
    /* renamed from: C */
    public final /* synthetic */ long mo14125C(ZoneOffset zoneOffset) {
        return AbstractC8385a.m14064y(this, zoneOffset);
    }

    @Override // java.lang.Comparable
    /* renamed from: F */
    public final /* synthetic */ int compareTo(InterfaceC8402d interfaceC8402d) {
        return AbstractC8385a.m14045f(this, interfaceC8402d);
    }

    @Override // p304j$.time.temporal.TemporalAccessor
    /* renamed from: w */
    public final /* synthetic */ Object mo14081w(C8426e c8426e) {
        return AbstractC8385a.m14061v(this, c8426e);
    }

    /* renamed from: S */
    public static C8404f m14239S(InterfaceC8409k interfaceC8409k, Temporal temporal) {
        C8404f c8404f = (C8404f) temporal;
        if (interfaceC8409k.equals(c8404f.f36112a.mo14112a())) {
            return c8404f;
        }
        throw new ClassCastException("Chronology mismatch, required: " + interfaceC8409k.mo14221n() + ", actual: " + c8404f.f36112a.mo14112a().mo14221n());
    }

    @Override // p304j$.time.chrono.InterfaceC8402d
    /* renamed from: a */
    public final InterfaceC8409k mo14132a() {
        return this.f36112a.mo14112a();
    }

    @Override // p304j$.time.temporal.Temporal
    /* renamed from: o */
    public final Temporal mo14092o(long j8, ChronoUnit chronoUnit) {
        return m14239S(this.f36112a.mo14112a(), AbstractC8491p.m14362b(this, j8, chronoUnit));
    }

    public C8404f(ChronoLocalDate chronoLocalDate, LocalTime localTime) {
        Objects.m14410a(localTime, "time");
        this.f36112a = chronoLocalDate;
        this.f36113b = localTime;
    }

    /* renamed from: W */
    public final C8404f m14243W(Temporal temporal, LocalTime localTime) {
        ChronoLocalDate chronoLocalDate = this.f36112a;
        return (chronoLocalDate == temporal && this.f36113b == localTime) ? this : new C8404f(AbstractC8401c.m14237S(chronoLocalDate.mo14112a(), temporal), localTime);
    }

    @Override // p304j$.time.chrono.InterfaceC8402d
    /* renamed from: c */
    public final ChronoLocalDate mo14136c() {
        return this.f36112a;
    }

    @Override // p304j$.time.chrono.InterfaceC8402d
    /* renamed from: b */
    public final LocalTime mo14134b() {
        return this.f36113b;
    }

    @Override // p304j$.time.temporal.TemporalAccessor
    /* renamed from: g */
    public final boolean mo14078g(InterfaceC8490o interfaceC8490o) {
        if (!(interfaceC8490o instanceof EnumC8476a)) {
            return interfaceC8490o != null && interfaceC8490o.mo14354t(this);
        }
        EnumC8476a enumC8476a = (EnumC8476a) interfaceC8490o;
        return enumC8476a.mo14348D() || enumC8476a.m14350T();
    }

    @Override // p304j$.time.temporal.TemporalAccessor
    /* renamed from: t */
    public final C8494s mo14080t(InterfaceC8490o interfaceC8490o) {
        if (interfaceC8490o instanceof EnumC8476a) {
            if (!((EnumC8476a) interfaceC8490o).m14350T()) {
                return this.f36112a.mo14080t(interfaceC8490o);
            }
            LocalTime localTime = this.f36113b;
            localTime.getClass();
            return AbstractC8491p.m14364d(localTime, interfaceC8490o);
        }
        return interfaceC8490o.mo14356x(this);
    }

    @Override // p304j$.time.temporal.TemporalAccessor
    /* renamed from: q */
    public final int mo14079q(InterfaceC8490o interfaceC8490o) {
        if (interfaceC8490o instanceof EnumC8476a) {
            return ((EnumC8476a) interfaceC8490o).m14350T() ? this.f36113b.mo14079q(interfaceC8490o) : this.f36112a.mo14079q(interfaceC8490o);
        }
        return mo14080t(interfaceC8490o).m14368a(mo14082x(interfaceC8490o), interfaceC8490o);
    }

    @Override // p304j$.time.temporal.TemporalAccessor
    /* renamed from: x */
    public final long mo14082x(InterfaceC8490o interfaceC8490o) {
        if (interfaceC8490o instanceof EnumC8476a) {
            return ((EnumC8476a) interfaceC8490o).m14350T() ? this.f36113b.mo14082x(interfaceC8490o) : this.f36112a.mo14082x(interfaceC8490o);
        }
        return interfaceC8490o.mo14352q(this);
    }

    @Override // p304j$.time.temporal.Temporal
    /* renamed from: s */
    public final Temporal mo14093s(LocalDate localDate) {
        if (AbstractC8389c.m14205b(localDate)) {
            return m14243W(localDate, this.f36113b);
        }
        InterfaceC8409k mo14112a = this.f36112a.mo14112a();
        localDate.getClass();
        return m14239S(mo14112a, (C8404f) AbstractC8385a.m14040a(localDate, this));
    }

    @Override // p304j$.time.temporal.Temporal
    /* renamed from: V, reason: merged with bridge method [inline-methods] */
    public final C8404f mo14089d(long j8, InterfaceC8490o interfaceC8490o) {
        boolean z8 = interfaceC8490o instanceof EnumC8476a;
        ChronoLocalDate chronoLocalDate = this.f36112a;
        if (z8) {
            boolean m14350T = ((EnumC8476a) interfaceC8490o).m14350T();
            LocalTime localTime = this.f36113b;
            if (m14350T) {
                return m14243W(chronoLocalDate, localTime.mo14089d(j8, interfaceC8490o));
            }
            return m14243W(chronoLocalDate.mo14089d(j8, interfaceC8490o), localTime);
        }
        return m14239S(chronoLocalDate.mo14112a(), interfaceC8490o.mo14355w(this, j8));
    }

    @Override // p304j$.time.temporal.Temporal
    /* renamed from: T, reason: merged with bridge method [inline-methods] */
    public final C8404f mo14090e(long j8, InterfaceC8492q interfaceC8492q) {
        boolean z8 = interfaceC8492q instanceof ChronoUnit;
        ChronoLocalDate chronoLocalDate = this.f36112a;
        if (z8) {
            int i8 = AbstractC8403e.f36111a[((ChronoUnit) interfaceC8492q).ordinal()];
            LocalTime localTime = this.f36113b;
            switch (i8) {
                case 1:
                    return m14241U(this.f36112a, 0L, 0L, 0L, j8);
                case 2:
                    C8404f m14243W = m14243W(chronoLocalDate.mo14090e(j8 / 86400000000L, (InterfaceC8492q) ChronoUnit.DAYS), localTime);
                    return m14243W.m14241U(m14243W.f36112a, 0L, 0L, 0L, (j8 % 86400000000L) * 1000);
                case 3:
                    C8404f m14243W2 = m14243W(chronoLocalDate.mo14090e(j8 / 86400000, (InterfaceC8492q) ChronoUnit.DAYS), localTime);
                    return m14243W2.m14241U(m14243W2.f36112a, 0L, 0L, 0L, (j8 % 86400000) * 1000000);
                case 4:
                    return m14241U(this.f36112a, 0L, 0L, j8, 0L);
                case 5:
                    return m14241U(this.f36112a, 0L, j8, 0L, 0L);
                case 6:
                    return m14241U(this.f36112a, j8, 0L, 0L, 0L);
                case 7:
                    C8404f m14243W3 = m14243W(chronoLocalDate.mo14090e(j8 / 256, (InterfaceC8492q) ChronoUnit.DAYS), localTime);
                    return m14243W3.m14241U(m14243W3.f36112a, (j8 % 256) * 12, 0L, 0L, 0L);
                default:
                    return m14243W(chronoLocalDate.mo14090e(j8, interfaceC8492q), localTime);
            }
        }
        return m14239S(chronoLocalDate.mo14112a(), interfaceC8492q.mo14345o(this, j8));
    }

    /* renamed from: U */
    public final C8404f m14241U(ChronoLocalDate chronoLocalDate, long j8, long j9, long j10, long j11) {
        long j12 = j8 | j9 | j10 | j11;
        LocalTime localTime = this.f36113b;
        if (j12 == 0) {
            return m14243W(chronoLocalDate, localTime);
        }
        long j13 = j9 / 1440;
        long j14 = j8 / 24;
        long j15 = (j9 % 1440) * 60000000000L;
        long j16 = ((j8 % 24) * 3600000000000L) + j15 + ((j10 % 86400) * 1000000000) + (j11 % 86400000000000L);
        long m14152e0 = localTime.m14152e0();
        long j17 = j16 + m14152e0;
        long m14034T = AbstractC8385a.m14034T(j17, 86400000000000L) + j14 + j13 + (j10 / 86400) + (j11 / 86400000000000L);
        long m14033S = AbstractC8385a.m14033S(j17, 86400000000000L);
        if (m14033S != m14152e0) {
            localTime = LocalTime.m14142X(m14033S);
        }
        return m14243W(chronoLocalDate.mo14090e(m14034T, (InterfaceC8492q) ChronoUnit.DAYS), localTime);
    }

    @Override // p304j$.time.chrono.InterfaceC8402d
    /* renamed from: p */
    public final ChronoZonedDateTime mo14138p(ZoneId zoneId) {
        return C8408j.m14246S(zoneId, null, this);
    }

    @Override // p304j$.time.temporal.Temporal
    /* renamed from: f */
    public final long mo14091f(Temporal temporal, InterfaceC8492q interfaceC8492q) {
        Objects.m14410a(temporal, "endExclusive");
        ChronoLocalDate chronoLocalDate = this.f36112a;
        InterfaceC8402d mo14233B = chronoLocalDate.mo14112a().mo14233B(temporal);
        if (!(interfaceC8492q instanceof ChronoUnit)) {
            Objects.m14410a(interfaceC8492q, "unit");
            return interfaceC8492q.between(this, mo14233B);
        }
        ChronoUnit chronoUnit = ChronoUnit.DAYS;
        boolean z8 = ((ChronoUnit) interfaceC8492q).compareTo(chronoUnit) < 0;
        LocalTime localTime = this.f36113b;
        if (!z8) {
            ChronoLocalDate mo14136c = mo14233B.mo14136c();
            if (mo14233B.mo14134b().compareTo(localTime) < 0) {
                mo14136c = mo14136c.mo14092o(1L, chronoUnit);
            }
            return chronoLocalDate.mo14091f(mo14136c, interfaceC8492q);
        }
        EnumC8476a enumC8476a = EnumC8476a.EPOCH_DAY;
        long mo14082x = mo14233B.mo14082x(enumC8476a) - chronoLocalDate.mo14082x(enumC8476a);
        switch (AbstractC8403e.f36111a[((ChronoUnit) interfaceC8492q).ordinal()]) {
            case 1:
                mo14082x = AbstractC8385a.m14035U(mo14082x, 86400000000000L);
                break;
            case 2:
                mo14082x = AbstractC8385a.m14035U(mo14082x, 86400000000L);
                break;
            case 3:
                mo14082x = AbstractC8385a.m14035U(mo14082x, 86400000L);
                break;
            case 4:
                mo14082x = AbstractC8385a.m14035U(mo14082x, 86400);
                break;
            case 5:
                mo14082x = AbstractC8385a.m14035U(mo14082x, 1440);
                break;
            case 6:
                mo14082x = AbstractC8385a.m14035U(mo14082x, 24);
                break;
            case 7:
                mo14082x = AbstractC8385a.m14035U(mo14082x, 2);
                break;
        }
        return AbstractC8385a.m14029O(mo14082x, localTime.mo14091f(mo14233B.mo14134b(), interfaceC8492q));
    }

    @Override // p304j$.time.temporal.InterfaceC8487l
    /* renamed from: D */
    public final Temporal mo14077D(Temporal temporal) {
        return temporal.mo14089d(mo14136c().toEpochDay(), EnumC8476a.EPOCH_DAY).mo14089d(mo14134b().m14152e0(), EnumC8476a.NANO_OF_DAY);
    }

    private Object writeReplace() {
        return new C8393D((byte) 2, this);
    }

    private void readObject(ObjectInputStream objectInputStream) {
        throw new InvalidObjectException("Deserialization via serialization delegate");
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof InterfaceC8402d) && AbstractC8385a.m14045f(this, (InterfaceC8402d) obj) == 0;
    }

    public final int hashCode() {
        return this.f36112a.hashCode() ^ this.f36113b.hashCode();
    }

    public final String toString() {
        return this.f36112a.toString() + "T" + this.f36113b.toString();
    }
}
