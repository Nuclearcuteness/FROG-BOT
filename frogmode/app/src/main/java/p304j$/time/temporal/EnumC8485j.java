package p304j$.time.temporal;

import java.util.HashMap;
import p304j$.com.android.tools.p305r8.AbstractC8385a;
import p304j$.time.C8388b;
import p304j$.time.chrono.InterfaceC8409k;
import p304j$.time.format.C8432E;
import p304j$.time.format.EnumC8433F;

/* renamed from: j$.time.temporal.j */
/* loaded from: classes2.dex */
public enum EnumC8485j implements InterfaceC8490o {
    JULIAN_DAY("JulianDay", 2440588),
    MODIFIED_JULIAN_DAY("ModifiedJulianDay", 40587),
    RATA_DIE("RataDie", 719163);

    private static final long serialVersionUID = -7501623920830201812L;

    /* renamed from: a */
    public final transient String f36326a;

    /* renamed from: b */
    public final transient C8494s f36327b;

    /* renamed from: c */
    public final transient long f36328c;

    @Override // p304j$.time.temporal.InterfaceC8490o
    /* renamed from: D */
    public final boolean mo14348D() {
        return true;
    }

    static {
        ChronoUnit chronoUnit = ChronoUnit.NANOS;
    }

    EnumC8485j(String str, long j8) {
        this.f36326a = str;
        this.f36327b = C8494s.m14366f((-365243219162L) + j8, 365241780471L + j8);
        this.f36328c = j8;
    }

    @Override // p304j$.time.temporal.InterfaceC8490o
    /* renamed from: o */
    public final C8494s mo14351o() {
        return this.f36327b;
    }

    @Override // p304j$.time.temporal.InterfaceC8490o
    /* renamed from: t */
    public final boolean mo14354t(TemporalAccessor temporalAccessor) {
        return temporalAccessor.mo14078g(EnumC8476a.EPOCH_DAY);
    }

    @Override // p304j$.time.temporal.InterfaceC8490o
    /* renamed from: x */
    public final C8494s mo14356x(TemporalAccessor temporalAccessor) {
        if (temporalAccessor.mo14078g(EnumC8476a.EPOCH_DAY)) {
            return this.f36327b;
        }
        throw new C8388b("Unsupported field: " + this);
    }

    @Override // p304j$.time.temporal.InterfaceC8490o
    /* renamed from: q */
    public final long mo14352q(TemporalAccessor temporalAccessor) {
        return temporalAccessor.mo14082x(EnumC8476a.EPOCH_DAY) + this.f36328c;
    }

    @Override // p304j$.time.temporal.InterfaceC8490o
    /* renamed from: w */
    public final Temporal mo14355w(Temporal temporal, long j8) {
        if (!this.f36327b.m14372e(j8)) {
            throw new C8388b("Invalid value: " + this.f36326a + " " + j8);
        }
        return temporal.mo14089d(AbstractC8385a.m14036V(j8, this.f36328c), EnumC8476a.EPOCH_DAY);
    }

    @Override // p304j$.time.temporal.InterfaceC8490o
    /* renamed from: s */
    public final TemporalAccessor mo14353s(HashMap hashMap, C8432E c8432e, EnumC8433F enumC8433F) {
        long longValue = ((Long) hashMap.remove(this)).longValue();
        InterfaceC8409k m14027M = AbstractC8385a.m14027M(c8432e);
        EnumC8433F enumC8433F2 = EnumC8433F.LENIENT;
        long j8 = this.f36328c;
        if (enumC8433F == enumC8433F2) {
            return m14027M.mo14220m(AbstractC8385a.m14036V(longValue, j8));
        }
        this.f36327b.m14369b(longValue, this);
        return m14027M.mo14220m(longValue - j8);
    }

    @Override // java.lang.Enum
    public final String toString() {
        return this.f36326a;
    }
}
