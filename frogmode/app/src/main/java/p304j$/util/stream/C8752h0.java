package p304j$.util.stream;

import java.util.Iterator;
import java.util.function.BiConsumer;
import java.util.function.LongBinaryOperator;
import java.util.function.LongConsumer;
import java.util.function.LongFunction;
import java.util.function.ObjLongConsumer;
import java.util.function.Supplier;
import java.util.stream.LongStream;
import p304j$.com.android.tools.p305r8.AbstractC8385a;
import p304j$.util.C8513H;
import p304j$.util.C8519N;
import p304j$.util.C8576j;
import p304j$.util.C8577k;
import p304j$.util.C8579m;
import p304j$.util.C8849w;
import p304j$.util.C8850x;
import p304j$.util.InterfaceC8515J;
import p304j$.util.InterfaceC8851y;
import p304j$.util.Spliterator;
import p304j$.util.function.C8572h;
import p304j$.util.stream.IntStream;

/* renamed from: j$.util.stream.h0 */
/* loaded from: classes2.dex */
public final /* synthetic */ class C8752h0 implements InterfaceC8762j0, AutoCloseable {

    /* renamed from: a */
    public final /* synthetic */ LongStream f36848a;

    public /* synthetic */ C8752h0(LongStream longStream) {
        this.f36848a = longStream;
    }

    /* renamed from: j */
    public static /* synthetic */ InterfaceC8762j0 m14599j(LongStream longStream) {
        if (longStream == null) {
            return null;
        }
        return longStream instanceof C8757i0 ? ((C8757i0) longStream).f36854a : new C8752h0(longStream);
    }

    @Override // p304j$.util.stream.InterfaceC8762j0
    /* renamed from: a */
    public final /* synthetic */ InterfaceC8762j0 mo14586a() {
        return m14599j(this.f36848a.takeWhile(null));
    }

    @Override // p304j$.util.stream.InterfaceC8762j0
    public final /* synthetic */ InterfaceC8591B asDoubleStream() {
        return C8841z.m14675j(this.f36848a.asDoubleStream());
    }

    @Override // p304j$.util.stream.InterfaceC8762j0
    public final /* synthetic */ C8577k average() {
        return AbstractC8385a.m14020F(this.f36848a.average());
    }

    @Override // p304j$.util.stream.InterfaceC8762j0
    /* renamed from: b */
    public final /* synthetic */ InterfaceC8762j0 mo14587b() {
        return m14599j(this.f36848a.filter(null));
    }

    @Override // p304j$.util.stream.InterfaceC8762j0
    public final /* synthetic */ Stream boxed() {
        return C8678S2.m14534j(this.f36848a.boxed());
    }

    @Override // p304j$.util.stream.InterfaceC8762j0
    /* renamed from: c */
    public final /* synthetic */ InterfaceC8762j0 mo14588c() {
        return m14599j(this.f36848a.dropWhile(null));
    }

    @Override // java.lang.AutoCloseable
    public final /* synthetic */ void close() {
        this.f36848a.close();
    }

    @Override // p304j$.util.stream.InterfaceC8762j0
    public final /* synthetic */ Object collect(Supplier supplier, ObjLongConsumer objLongConsumer, BiConsumer biConsumer) {
        return this.f36848a.collect(supplier, objLongConsumer, biConsumer);
    }

    @Override // p304j$.util.stream.InterfaceC8762j0
    public final /* synthetic */ long count() {
        return this.f36848a.count();
    }

    @Override // p304j$.util.stream.InterfaceC8762j0
    public final /* synthetic */ InterfaceC8762j0 distinct() {
        return m14599j(this.f36848a.distinct());
    }

    @Override // p304j$.util.stream.InterfaceC8762j0
    /* renamed from: e */
    public final /* synthetic */ InterfaceC8762j0 mo14590e() {
        return m14599j(this.f36848a.map(null));
    }

    public final /* synthetic */ boolean equals(Object obj) {
        LongStream longStream = this.f36848a;
        if (obj instanceof C8752h0) {
            obj = ((C8752h0) obj).f36848a;
        }
        return longStream.equals(obj);
    }

    @Override // p304j$.util.stream.InterfaceC8762j0
    public final /* synthetic */ C8579m findAny() {
        return AbstractC8385a.m14022H(this.f36848a.findAny());
    }

    @Override // p304j$.util.stream.InterfaceC8762j0
    public final /* synthetic */ C8579m findFirst() {
        return AbstractC8385a.m14022H(this.f36848a.findFirst());
    }

    @Override // p304j$.util.stream.InterfaceC8762j0
    public final /* synthetic */ void forEach(LongConsumer longConsumer) {
        this.f36848a.forEach(longConsumer);
    }

    @Override // p304j$.util.stream.InterfaceC8762j0
    public final /* synthetic */ void forEachOrdered(LongConsumer longConsumer) {
        this.f36848a.forEachOrdered(longConsumer);
    }

    public final /* synthetic */ int hashCode() {
        return this.f36848a.hashCode();
    }

    @Override // p304j$.util.stream.InterfaceC8746g
    public final /* synthetic */ boolean isParallel() {
        return this.f36848a.isParallel();
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [java.util.PrimitiveIterator$OfLong] */
    @Override // p304j$.util.stream.InterfaceC8762j0, p304j$.util.stream.InterfaceC8746g
    public final /* synthetic */ InterfaceC8851y iterator() {
        ?? it = this.f36848a.iterator();
        if (it == 0) {
            return null;
        }
        return it instanceof C8850x ? ((C8850x) it).f36993a : new C8849w(it);
    }

    @Override // p304j$.util.stream.InterfaceC8746g
    public final /* synthetic */ Iterator iterator() {
        return this.f36848a.iterator();
    }

    @Override // p304j$.util.stream.InterfaceC8762j0
    /* renamed from: k */
    public final /* synthetic */ InterfaceC8591B mo14591k() {
        return C8841z.m14675j(this.f36848a.mapToDouble(null));
    }

    @Override // p304j$.util.stream.InterfaceC8762j0
    public final /* synthetic */ InterfaceC8762j0 limit(long j8) {
        return m14599j(this.f36848a.limit(j8));
    }

    @Override // p304j$.util.stream.InterfaceC8762j0
    /* renamed from: m */
    public final /* synthetic */ boolean mo14592m() {
        return this.f36848a.noneMatch(null);
    }

    @Override // p304j$.util.stream.InterfaceC8762j0
    public final /* synthetic */ Stream mapToObj(LongFunction longFunction) {
        return C8678S2.m14534j(this.f36848a.mapToObj(longFunction));
    }

    @Override // p304j$.util.stream.InterfaceC8762j0
    public final /* synthetic */ C8579m max() {
        return AbstractC8385a.m14022H(this.f36848a.max());
    }

    @Override // p304j$.util.stream.InterfaceC8762j0
    public final /* synthetic */ C8579m min() {
        return AbstractC8385a.m14022H(this.f36848a.min());
    }

    @Override // p304j$.util.stream.InterfaceC8762j0
    /* renamed from: o */
    public final /* synthetic */ boolean mo14593o() {
        return this.f36848a.allMatch(null);
    }

    @Override // p304j$.util.stream.InterfaceC8746g
    public final /* synthetic */ InterfaceC8746g onClose(Runnable runnable) {
        return C8736e.m14579j(this.f36848a.onClose(runnable));
    }

    @Override // p304j$.util.stream.InterfaceC8746g
    public final /* synthetic */ InterfaceC8746g parallel() {
        return C8736e.m14579j(this.f36848a.parallel());
    }

    @Override // p304j$.util.stream.InterfaceC8762j0, p304j$.util.stream.InterfaceC8746g
    public final /* synthetic */ InterfaceC8762j0 parallel() {
        return m14599j(this.f36848a.parallel());
    }

    @Override // p304j$.util.stream.InterfaceC8762j0
    public final /* synthetic */ InterfaceC8762j0 peek(LongConsumer longConsumer) {
        return m14599j(this.f36848a.peek(longConsumer));
    }

    @Override // p304j$.util.stream.InterfaceC8762j0
    public final /* synthetic */ long reduce(long j8, LongBinaryOperator longBinaryOperator) {
        return this.f36848a.reduce(j8, longBinaryOperator);
    }

    @Override // p304j$.util.stream.InterfaceC8762j0
    public final /* synthetic */ C8579m reduce(LongBinaryOperator longBinaryOperator) {
        return AbstractC8385a.m14022H(this.f36848a.reduce(longBinaryOperator));
    }

    @Override // p304j$.util.stream.InterfaceC8746g
    public final /* synthetic */ InterfaceC8746g sequential() {
        return C8736e.m14579j(this.f36848a.sequential());
    }

    @Override // p304j$.util.stream.InterfaceC8762j0, p304j$.util.stream.InterfaceC8746g
    public final /* synthetic */ InterfaceC8762j0 sequential() {
        return m14599j(this.f36848a.sequential());
    }

    @Override // p304j$.util.stream.InterfaceC8762j0
    public final /* synthetic */ InterfaceC8762j0 skip(long j8) {
        return m14599j(this.f36848a.skip(j8));
    }

    @Override // p304j$.util.stream.InterfaceC8762j0
    public final /* synthetic */ InterfaceC8762j0 sorted() {
        return m14599j(this.f36848a.sorted());
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [java.util.Spliterator$OfLong] */
    @Override // p304j$.util.stream.InterfaceC8762j0, p304j$.util.stream.InterfaceC8746g
    public final /* synthetic */ InterfaceC8515J spliterator() {
        return C8513H.m14405a(this.f36848a.spliterator());
    }

    @Override // p304j$.util.stream.InterfaceC8746g
    public final /* synthetic */ Spliterator spliterator() {
        return C8519N.m14409a(this.f36848a.spliterator());
    }

    @Override // p304j$.util.stream.InterfaceC8762j0
    public final /* synthetic */ long sum() {
        return this.f36848a.sum();
    }

    @Override // p304j$.util.stream.InterfaceC8762j0
    /* renamed from: t */
    public final /* synthetic */ boolean mo14594t() {
        return this.f36848a.anyMatch(null);
    }

    @Override // p304j$.util.stream.InterfaceC8762j0
    public final /* synthetic */ long[] toArray() {
        return this.f36848a.toArray();
    }

    @Override // p304j$.util.stream.InterfaceC8762j0
    /* renamed from: u */
    public final /* synthetic */ IntStream mo14595u() {
        return IntStream.VivifiedWrapper.convert(this.f36848a.mapToInt(null));
    }

    @Override // p304j$.util.stream.InterfaceC8746g
    public final /* synthetic */ InterfaceC8746g unordered() {
        return C8736e.m14579j(this.f36848a.unordered());
    }

    @Override // p304j$.util.stream.InterfaceC8762j0
    public final C8576j summaryStatistics() {
        this.f36848a.summaryStatistics();
        throw new Error("Java 8+ API desugaring (library desugaring) cannot convert from java.util.LongSummaryStatistics");
    }

    @Override // p304j$.util.stream.InterfaceC8762j0
    /* renamed from: d */
    public final InterfaceC8762j0 mo14589d(C8572h c8572h) {
        LongStream longStream = this.f36848a;
        C8572h c8572h2 = new C8572h(5);
        c8572h2.f36552b = c8572h;
        return m14599j(longStream.flatMap(c8572h2));
    }
}
