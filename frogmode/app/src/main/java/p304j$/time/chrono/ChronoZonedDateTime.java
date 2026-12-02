package p304j$.time.chrono;

import p304j$.time.Instant;
import p304j$.time.LocalTime;
import p304j$.time.ZoneId;
import p304j$.time.ZoneOffset;
import p304j$.time.chrono.ChronoLocalDate;
import p304j$.time.temporal.Temporal;

/* loaded from: classes2.dex */
public interface ChronoZonedDateTime<D extends ChronoLocalDate> extends Temporal, Comparable<ChronoZonedDateTime<?>> {
    /* renamed from: G */
    InterfaceC8402d mo14193G();

    /* renamed from: a */
    InterfaceC8409k mo14197a();

    /* renamed from: b */
    LocalTime mo14198b();

    /* renamed from: c */
    ChronoLocalDate mo14199c();

    /* renamed from: i */
    ZoneOffset mo14200i();

    /* renamed from: j */
    ChronoZonedDateTime mo14201j(ZoneId zoneId);

    /* renamed from: k */
    ChronoZonedDateTime mo14202k(ZoneId zoneId);

    long toEpochSecond();

    Instant toInstant();

    /* renamed from: u */
    ZoneId mo14203u();
}
