package p304j$.time.temporal;

import p304j$.com.android.tools.p305r8.AbstractC8385a;
import p304j$.time.C8425d;

/* renamed from: j$.time.temporal.h */
/* loaded from: classes2.dex */
public enum EnumC8483h implements InterfaceC8492q {
    WEEK_BASED_YEARS("WeekBasedYears"),
    QUARTER_YEARS("QuarterYears");


    /* renamed from: a */
    public final String f36320a;

    static {
        C8425d c8425d = C8425d.f36159c;
    }

    EnumC8483h(String str) {
        this.f36320a = str;
    }

    @Override // p304j$.time.temporal.InterfaceC8492q
    /* renamed from: o */
    public final Temporal mo14345o(Temporal temporal, long j8) {
        int i8 = AbstractC8477b.f36316a[ordinal()];
        if (i8 == 1) {
            return temporal.mo14089d(AbstractC8385a.m14029O(temporal.mo14079q(r0), j8), AbstractC8484i.f36323c);
        }
        if (i8 == 2) {
            return temporal.mo14090e(j8 / 4, ChronoUnit.YEARS).mo14090e((j8 % 4) * 3, ChronoUnit.MONTHS);
        }
        throw new IllegalStateException("Unreachable");
    }

    @Override // p304j$.time.temporal.InterfaceC8492q
    public final long between(Temporal temporal, Temporal temporal2) {
        if (temporal.getClass() != temporal2.getClass()) {
            return temporal.mo14091f(temporal2, this);
        }
        int i8 = AbstractC8477b.f36316a[ordinal()];
        if (i8 == 1) {
            EnumC8482g enumC8482g = AbstractC8484i.f36323c;
            return AbstractC8385a.m14036V(temporal2.mo14082x(enumC8482g), temporal.mo14082x(enumC8482g));
        }
        if (i8 == 2) {
            return temporal.mo14091f(temporal2, ChronoUnit.MONTHS) / 3;
        }
        throw new IllegalStateException("Unreachable");
    }

    @Override // java.lang.Enum
    public final String toString() {
        return this.f36320a;
    }
}
