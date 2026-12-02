package p304j$.util.stream;

import java.util.function.BiConsumer;
import java.util.function.LongBinaryOperator;
import java.util.function.LongConsumer;
import java.util.function.LongFunction;
import java.util.function.ObjLongConsumer;
import java.util.function.Supplier;
import p304j$.util.C8576j;
import p304j$.util.C8577k;
import p304j$.util.C8579m;
import p304j$.util.InterfaceC8515J;
import p304j$.util.InterfaceC8851y;
import p304j$.util.function.C8572h;

/* renamed from: j$.util.stream.j0 */
/* loaded from: classes2.dex */
public interface InterfaceC8762j0 extends InterfaceC8746g {
    /* renamed from: a */
    InterfaceC8762j0 mo14586a();

    InterfaceC8591B asDoubleStream();

    C8577k average();

    /* renamed from: b */
    InterfaceC8762j0 mo14587b();

    Stream boxed();

    /* renamed from: c */
    InterfaceC8762j0 mo14588c();

    Object collect(Supplier supplier, ObjLongConsumer objLongConsumer, BiConsumer biConsumer);

    long count();

    /* renamed from: d */
    InterfaceC8762j0 mo14589d(C8572h c8572h);

    InterfaceC8762j0 distinct();

    /* renamed from: e */
    InterfaceC8762j0 mo14590e();

    C8579m findAny();

    C8579m findFirst();

    void forEach(LongConsumer longConsumer);

    void forEachOrdered(LongConsumer longConsumer);

    @Override // p304j$.util.stream.InterfaceC8746g
    InterfaceC8851y iterator();

    /* renamed from: k */
    InterfaceC8591B mo14591k();

    InterfaceC8762j0 limit(long j8);

    /* renamed from: m */
    boolean mo14592m();

    Stream mapToObj(LongFunction longFunction);

    C8579m max();

    C8579m min();

    /* renamed from: o */
    boolean mo14593o();

    @Override // p304j$.util.stream.InterfaceC8746g
    InterfaceC8762j0 parallel();

    InterfaceC8762j0 peek(LongConsumer longConsumer);

    long reduce(long j8, LongBinaryOperator longBinaryOperator);

    C8579m reduce(LongBinaryOperator longBinaryOperator);

    @Override // p304j$.util.stream.InterfaceC8746g
    InterfaceC8762j0 sequential();

    InterfaceC8762j0 skip(long j8);

    InterfaceC8762j0 sorted();

    @Override // p304j$.util.stream.InterfaceC8746g
    InterfaceC8515J spliterator();

    long sum();

    C8576j summaryStatistics();

    /* renamed from: t */
    boolean mo14594t();

    long[] toArray();

    /* renamed from: u */
    IntStream mo14595u();
}
