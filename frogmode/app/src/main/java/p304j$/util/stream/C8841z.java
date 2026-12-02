package p304j$.util.stream;

import java.util.Iterator;
import java.util.function.BiConsumer;
import java.util.function.DoubleBinaryOperator;
import java.util.function.DoubleConsumer;
import java.util.function.DoubleFunction;
import java.util.function.DoubleUnaryOperator;
import java.util.function.ObjDoubleConsumer;
import java.util.function.Supplier;
import java.util.stream.DoubleStream;
import p304j$.com.android.tools.p305r8.AbstractC8385a;
import p304j$.util.C8507B;
import p304j$.util.C8519N;
import p304j$.util.C8573g;
import p304j$.util.C8577k;
import p304j$.util.C8581o;
import p304j$.util.C8582p;
import p304j$.util.InterfaceC8509D;
import p304j$.util.InterfaceC8583q;
import p304j$.util.Spliterator;
import p304j$.util.function.C8572h;
import p304j$.util.stream.IntStream;

/* renamed from: j$.util.stream.z */
/* loaded from: classes2.dex */
public final /* synthetic */ class C8841z implements InterfaceC8591B, AutoCloseable {

    /* renamed from: a */
    public final /* synthetic */ DoubleStream f36986a;

    public /* synthetic */ C8841z(DoubleStream doubleStream) {
        this.f36986a = doubleStream;
    }

    /* renamed from: j */
    public static /* synthetic */ InterfaceC8591B m14675j(DoubleStream doubleStream) {
        if (doubleStream == null) {
            return null;
        }
        return doubleStream instanceof C8586A ? ((C8586A) doubleStream).f36571a : new C8841z(doubleStream);
    }

    @Override // p304j$.util.stream.InterfaceC8591B
    /* renamed from: a */
    public final /* synthetic */ InterfaceC8591B mo14473a() {
        return m14675j(this.f36986a.takeWhile(null));
    }

    @Override // p304j$.util.stream.InterfaceC8591B
    public final /* synthetic */ C8577k average() {
        return AbstractC8385a.m14020F(this.f36986a.average());
    }

    @Override // p304j$.util.stream.InterfaceC8591B
    /* renamed from: b */
    public final /* synthetic */ InterfaceC8591B mo14474b() {
        return m14675j(this.f36986a.filter(null));
    }

    @Override // p304j$.util.stream.InterfaceC8591B
    public final /* synthetic */ Stream boxed() {
        return C8678S2.m14534j(this.f36986a.boxed());
    }

    @Override // p304j$.util.stream.InterfaceC8591B
    /* renamed from: c */
    public final /* synthetic */ InterfaceC8591B mo14475c() {
        return m14675j(this.f36986a.dropWhile(null));
    }

    @Override // java.lang.AutoCloseable
    public final /* synthetic */ void close() {
        this.f36986a.close();
    }

    @Override // p304j$.util.stream.InterfaceC8591B
    public final /* synthetic */ Object collect(Supplier supplier, ObjDoubleConsumer objDoubleConsumer, BiConsumer biConsumer) {
        return this.f36986a.collect(supplier, objDoubleConsumer, biConsumer);
    }

    @Override // p304j$.util.stream.InterfaceC8591B
    public final /* synthetic */ long count() {
        return this.f36986a.count();
    }

    @Override // p304j$.util.stream.InterfaceC8591B
    public final /* synthetic */ InterfaceC8591B distinct() {
        return m14675j(this.f36986a.distinct());
    }

    public final /* synthetic */ boolean equals(Object obj) {
        DoubleStream doubleStream = this.f36986a;
        if (obj instanceof C8841z) {
            obj = ((C8841z) obj).f36986a;
        }
        return doubleStream.equals(obj);
    }

    @Override // p304j$.util.stream.InterfaceC8591B
    public final /* synthetic */ C8577k findAny() {
        return AbstractC8385a.m14020F(this.f36986a.findAny());
    }

    @Override // p304j$.util.stream.InterfaceC8591B
    public final /* synthetic */ C8577k findFirst() {
        return AbstractC8385a.m14020F(this.f36986a.findFirst());
    }

    @Override // p304j$.util.stream.InterfaceC8591B
    public final /* synthetic */ void forEach(DoubleConsumer doubleConsumer) {
        this.f36986a.forEach(doubleConsumer);
    }

    @Override // p304j$.util.stream.InterfaceC8591B
    public final /* synthetic */ void forEachOrdered(DoubleConsumer doubleConsumer) {
        this.f36986a.forEachOrdered(doubleConsumer);
    }

    @Override // p304j$.util.stream.InterfaceC8591B
    /* renamed from: h */
    public final /* synthetic */ boolean mo14477h() {
        return this.f36986a.allMatch(null);
    }

    public final /* synthetic */ int hashCode() {
        return this.f36986a.hashCode();
    }

    @Override // p304j$.util.stream.InterfaceC8591B
    /* renamed from: i */
    public final /* synthetic */ InterfaceC8762j0 mo14478i() {
        return C8752h0.m14599j(this.f36986a.mapToLong(null));
    }

    @Override // p304j$.util.stream.InterfaceC8746g
    public final /* synthetic */ boolean isParallel() {
        return this.f36986a.isParallel();
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [java.util.PrimitiveIterator$OfDouble] */
    @Override // p304j$.util.stream.InterfaceC8591B, p304j$.util.stream.InterfaceC8746g
    public final /* synthetic */ InterfaceC8583q iterator() {
        ?? it = this.f36986a.iterator();
        if (it == 0) {
            return null;
        }
        return it instanceof C8582p ? ((C8582p) it).f36567a : new C8581o(it);
    }

    @Override // p304j$.util.stream.InterfaceC8746g
    public final /* synthetic */ Iterator iterator() {
        return this.f36986a.iterator();
    }

    @Override // p304j$.util.stream.InterfaceC8591B
    public final /* synthetic */ InterfaceC8591B limit(long j8) {
        return m14675j(this.f36986a.limit(j8));
    }

    @Override // p304j$.util.stream.InterfaceC8591B
    public final /* synthetic */ InterfaceC8591B map(DoubleUnaryOperator doubleUnaryOperator) {
        return m14675j(this.f36986a.map(doubleUnaryOperator));
    }

    @Override // p304j$.util.stream.InterfaceC8591B
    public final /* synthetic */ Stream mapToObj(DoubleFunction doubleFunction) {
        return C8678S2.m14534j(this.f36986a.mapToObj(doubleFunction));
    }

    @Override // p304j$.util.stream.InterfaceC8591B
    public final /* synthetic */ C8577k max() {
        return AbstractC8385a.m14020F(this.f36986a.max());
    }

    @Override // p304j$.util.stream.InterfaceC8591B
    public final /* synthetic */ C8577k min() {
        return AbstractC8385a.m14020F(this.f36986a.min());
    }

    @Override // p304j$.util.stream.InterfaceC8591B
    /* renamed from: n */
    public final /* synthetic */ boolean mo14479n() {
        return this.f36986a.anyMatch(null);
    }

    @Override // p304j$.util.stream.InterfaceC8746g
    public final /* synthetic */ InterfaceC8746g onClose(Runnable runnable) {
        return C8736e.m14579j(this.f36986a.onClose(runnable));
    }

    @Override // p304j$.util.stream.InterfaceC8591B, p304j$.util.stream.InterfaceC8746g
    public final /* synthetic */ InterfaceC8591B parallel() {
        return m14675j(this.f36986a.parallel());
    }

    @Override // p304j$.util.stream.InterfaceC8746g
    public final /* synthetic */ InterfaceC8746g parallel() {
        return C8736e.m14579j(this.f36986a.parallel());
    }

    @Override // p304j$.util.stream.InterfaceC8591B
    public final /* synthetic */ InterfaceC8591B peek(DoubleConsumer doubleConsumer) {
        return m14675j(this.f36986a.peek(doubleConsumer));
    }

    @Override // p304j$.util.stream.InterfaceC8591B
    /* renamed from: q */
    public final /* synthetic */ IntStream mo14480q() {
        return IntStream.VivifiedWrapper.convert(this.f36986a.mapToInt(null));
    }

    @Override // p304j$.util.stream.InterfaceC8591B
    public final /* synthetic */ double reduce(double d8, DoubleBinaryOperator doubleBinaryOperator) {
        return this.f36986a.reduce(d8, doubleBinaryOperator);
    }

    @Override // p304j$.util.stream.InterfaceC8591B
    public final /* synthetic */ C8577k reduce(DoubleBinaryOperator doubleBinaryOperator) {
        return AbstractC8385a.m14020F(this.f36986a.reduce(doubleBinaryOperator));
    }

    @Override // p304j$.util.stream.InterfaceC8591B, p304j$.util.stream.InterfaceC8746g
    public final /* synthetic */ InterfaceC8591B sequential() {
        return m14675j(this.f36986a.sequential());
    }

    @Override // p304j$.util.stream.InterfaceC8746g
    public final /* synthetic */ InterfaceC8746g sequential() {
        return C8736e.m14579j(this.f36986a.sequential());
    }

    @Override // p304j$.util.stream.InterfaceC8591B
    public final /* synthetic */ InterfaceC8591B skip(long j8) {
        return m14675j(this.f36986a.skip(j8));
    }

    @Override // p304j$.util.stream.InterfaceC8591B
    public final /* synthetic */ InterfaceC8591B sorted() {
        return m14675j(this.f36986a.sorted());
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [java.util.Spliterator$OfDouble] */
    @Override // p304j$.util.stream.InterfaceC8591B, p304j$.util.stream.InterfaceC8746g
    public final /* synthetic */ InterfaceC8509D spliterator() {
        return C8507B.m14398a(this.f36986a.spliterator());
    }

    @Override // p304j$.util.stream.InterfaceC8746g
    public final /* synthetic */ Spliterator spliterator() {
        return C8519N.m14409a(this.f36986a.spliterator());
    }

    @Override // p304j$.util.stream.InterfaceC8591B
    public final /* synthetic */ double sum() {
        return this.f36986a.sum();
    }

    @Override // p304j$.util.stream.InterfaceC8591B
    public final /* synthetic */ double[] toArray() {
        return this.f36986a.toArray();
    }

    @Override // p304j$.util.stream.InterfaceC8746g
    public final /* synthetic */ InterfaceC8746g unordered() {
        return C8736e.m14579j(this.f36986a.unordered());
    }

    @Override // p304j$.util.stream.InterfaceC8591B
    /* renamed from: x */
    public final /* synthetic */ boolean mo14481x() {
        return this.f36986a.noneMatch(null);
    }

    @Override // p304j$.util.stream.InterfaceC8591B
    public final C8573g summaryStatistics() {
        this.f36986a.summaryStatistics();
        throw new Error("Java 8+ API desugaring (library desugaring) cannot convert from java.util.DoubleSummaryStatistics");
    }

    @Override // p304j$.util.stream.InterfaceC8591B
    /* renamed from: d */
    public final InterfaceC8591B mo14476d(C8572h c8572h) {
        DoubleStream doubleStream = this.f36986a;
        C8572h c8572h2 = new C8572h(3);
        c8572h2.f36552b = c8572h;
        return m14675j(doubleStream.flatMap(c8572h2));
    }
}
