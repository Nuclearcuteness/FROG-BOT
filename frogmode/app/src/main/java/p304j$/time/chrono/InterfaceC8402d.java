package p304j$.time.chrono;

import p304j$.time.LocalTime;
import p304j$.time.ZoneId;
import p304j$.time.ZoneOffset;
import p304j$.time.temporal.InterfaceC8487l;
import p304j$.time.temporal.Temporal;

/* renamed from: j$.time.chrono.d */
/* loaded from: classes2.dex */
public interface InterfaceC8402d extends Temporal, InterfaceC8487l, Comparable {
    /* renamed from: C */
    long mo14125C(ZoneOffset zoneOffset);

    /* renamed from: F */
    int compareTo(InterfaceC8402d interfaceC8402d);

    /* renamed from: a */
    InterfaceC8409k mo14132a();

    /* renamed from: b */
    LocalTime mo14134b();

    /* renamed from: c */
    ChronoLocalDate mo14136c();

    /* renamed from: p */
    ChronoZonedDateTime mo14138p(ZoneId zoneId);
}
