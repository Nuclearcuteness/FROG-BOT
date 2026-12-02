package p304j$.time.chrono;

import p304j$.time.LocalTime;
import p304j$.time.temporal.InterfaceC8487l;
import p304j$.time.temporal.InterfaceC8489n;
import p304j$.time.temporal.InterfaceC8490o;
import p304j$.time.temporal.InterfaceC8492q;
import p304j$.time.temporal.Temporal;

/* loaded from: classes2.dex */
public interface ChronoLocalDate extends Temporal, InterfaceC8487l, Comparable<ChronoLocalDate> {
    /* renamed from: E */
    InterfaceC8410l mo14101E();

    /* renamed from: I */
    ChronoLocalDate mo14102I(InterfaceC8489n interfaceC8489n);

    /* renamed from: J */
    boolean mo14103J();

    /* renamed from: N */
    ChronoLocalDate mo14092o(long j8, InterfaceC8492q interfaceC8492q);

    /* renamed from: P */
    int mo14105P();

    /* renamed from: a */
    InterfaceC8409k mo14112a();

    int compareTo(ChronoLocalDate chronoLocalDate);

    @Override // p304j$.time.temporal.Temporal
    /* renamed from: d */
    ChronoLocalDate mo14089d(long j8, InterfaceC8490o interfaceC8490o);

    @Override // p304j$.time.temporal.Temporal
    /* renamed from: e */
    ChronoLocalDate mo14090e(long j8, InterfaceC8492q interfaceC8492q);

    boolean equals(Object obj);

    @Override // p304j$.time.temporal.Temporal
    /* renamed from: f */
    long mo14091f(Temporal temporal, InterfaceC8492q interfaceC8492q);

    @Override // p304j$.time.temporal.TemporalAccessor
    /* renamed from: g */
    boolean mo14078g(InterfaceC8490o interfaceC8490o);

    int hashCode();

    /* renamed from: l */
    ChronoLocalDate mo14093s(InterfaceC8487l interfaceC8487l);

    long toEpochDay();

    String toString();

    /* renamed from: z */
    InterfaceC8402d mo14121z(LocalTime localTime);
}
