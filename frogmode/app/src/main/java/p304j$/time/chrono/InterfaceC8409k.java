package p304j$.time.chrono;

import java.util.List;
import java.util.Map;
import p304j$.time.Instant;
import p304j$.time.ZoneId;
import p304j$.time.format.EnumC8433F;
import p304j$.time.temporal.C8494s;
import p304j$.time.temporal.EnumC8476a;
import p304j$.time.temporal.Temporal;
import p304j$.time.temporal.TemporalAccessor;

/* renamed from: j$.time.chrono.k */
/* loaded from: classes2.dex */
public interface InterfaceC8409k extends Comparable {
    /* renamed from: A */
    ChronoZonedDateTime mo14232A(Temporal temporal);

    /* renamed from: B */
    InterfaceC8402d mo14233B(Temporal temporal);

    /* renamed from: H */
    ChronoLocalDate mo14212H(int i8, int i9, int i10);

    /* renamed from: K */
    ChronoLocalDate mo14213K(Map map, EnumC8433F enumC8433F);

    /* renamed from: L */
    C8494s mo14214L(EnumC8476a enumC8476a);

    /* renamed from: M */
    ChronoZonedDateTime mo14215M(Instant instant, ZoneId zoneId);

    /* renamed from: O */
    List mo14216O();

    /* renamed from: Q */
    boolean mo14217Q(long j8);

    /* renamed from: R */
    InterfaceC8410l mo14218R(int i8);

    boolean equals(Object obj);

    /* renamed from: h */
    int mo14219h(InterfaceC8410l interfaceC8410l, int i8);

    int hashCode();

    /* renamed from: m */
    ChronoLocalDate mo14220m(long j8);

    /* renamed from: n */
    String mo14221n();

    /* renamed from: r */
    ChronoLocalDate mo14223r(TemporalAccessor temporalAccessor);

    String toString();

    /* renamed from: v */
    String mo14224v();

    /* renamed from: y */
    ChronoLocalDate mo14225y(int i8, int i9);
}
