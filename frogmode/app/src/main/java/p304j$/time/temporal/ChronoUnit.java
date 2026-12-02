package p304j$.time.temporal;

import p304j$.com.android.tools.p305r8.AbstractC8385a;
import p304j$.time.C8425d;

/* loaded from: classes2.dex */
public enum ChronoUnit implements InterfaceC8492q {
    NANOS("Nanos"),
    MICROS("Micros"),
    MILLIS("Millis"),
    SECONDS("Seconds"),
    MINUTES("Minutes"),
    HOURS("Hours"),
    HALF_DAYS("HalfDays"),
    DAYS("Days"),
    WEEKS("Weeks"),
    MONTHS("Months"),
    YEARS("Years"),
    DECADES("Decades"),
    CENTURIES("Centuries"),
    MILLENNIA("Millennia"),
    ERAS("Eras"),
    FOREVER("Forever");


    /* renamed from: a */
    public final String f36304a;

    static {
        C8425d c8425d = C8425d.f36159c;
        C8425d.m14268q(AbstractC8385a.m14029O(Long.MAX_VALUE, AbstractC8385a.m14034T(999999999L, 1000000000L)), (int) AbstractC8385a.m14033S(999999999L, 1000000000L));
    }

    ChronoUnit(String str) {
        this.f36304a = str;
    }

    @Override // p304j$.time.temporal.InterfaceC8492q
    /* renamed from: o */
    public final Temporal mo14345o(Temporal temporal, long j8) {
        return temporal.mo14090e(j8, this);
    }

    @Override // p304j$.time.temporal.InterfaceC8492q
    public long between(Temporal temporal, Temporal temporal2) {
        return temporal.mo14091f(temporal2, this);
    }

    @Override // java.lang.Enum
    public final String toString() {
        return this.f36304a;
    }
}
