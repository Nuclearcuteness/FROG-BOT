package p304j$.util.stream;

import java.util.Comparator;
import java.util.Iterator;
import java.util.function.BiConsumer;
import java.util.function.BiFunction;
import java.util.function.BinaryOperator;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.IntFunction;
import java.util.function.Predicate;
import java.util.function.Supplier;
import java.util.function.ToDoubleFunction;
import java.util.function.ToIntFunction;
import java.util.function.ToLongFunction;
import java.util.stream.Stream;
import p304j$.com.android.tools.p305r8.AbstractC8385a;
import p304j$.util.C8519N;
import p304j$.util.Optional;
import p304j$.util.Spliterator;
import p304j$.util.function.C8572h;
import p304j$.util.stream.IntStream;
import p304j$.util.stream.Stream;

/* renamed from: j$.util.stream.S2 */
/* loaded from: classes2.dex */
public final /* synthetic */ class C8678S2 implements Stream, AutoCloseable {

    /* renamed from: a */
    public final /* synthetic */ Stream f36712a;

    public /* synthetic */ C8678S2(Stream stream) {
        this.f36712a = stream;
    }

    /* renamed from: j */
    public static /* synthetic */ Stream m14534j(Stream stream) {
        if (stream == null) {
            return null;
        }
        return stream instanceof Stream.Wrapper ? Stream.this : new C8678S2(stream);
    }

    @Override // p304j$.util.stream.Stream
    public final /* synthetic */ boolean allMatch(Predicate predicate) {
        return this.f36712a.allMatch(predicate);
    }

    @Override // p304j$.util.stream.Stream
    public final /* synthetic */ boolean anyMatch(Predicate predicate) {
        return this.f36712a.anyMatch(predicate);
    }

    @Override // java.lang.AutoCloseable
    public final /* synthetic */ void close() {
        this.f36712a.close();
    }

    @Override // p304j$.util.stream.Stream
    public final /* synthetic */ Object collect(Collector collector) {
        return this.f36712a.collect(collector == null ? null : collector instanceof C8751h ? ((C8751h) collector).f36847a : new C8756i(collector));
    }

    @Override // p304j$.util.stream.Stream
    public final /* synthetic */ Object collect(Supplier supplier, BiConsumer biConsumer, BiConsumer biConsumer2) {
        return this.f36712a.collect(supplier, biConsumer, biConsumer2);
    }

    @Override // p304j$.util.stream.Stream
    public final /* synthetic */ long count() {
        return this.f36712a.count();
    }

    @Override // p304j$.util.stream.Stream
    /* renamed from: d */
    public final /* synthetic */ Stream mo14535d(C8572h c8572h) {
        return m14534j(this.f36712a.flatMap(AbstractC8808s1.m14632N(c8572h)));
    }

    @Override // p304j$.util.stream.Stream
    public final /* synthetic */ Stream distinct() {
        return m14534j(this.f36712a.distinct());
    }

    @Override // p304j$.util.stream.Stream
    public final /* synthetic */ Stream dropWhile(Predicate predicate) {
        return m14534j(this.f36712a.dropWhile(predicate));
    }

    public final /* synthetic */ boolean equals(Object obj) {
        java.util.stream.Stream stream = this.f36712a;
        if (obj instanceof C8678S2) {
            obj = ((C8678S2) obj).f36712a;
        }
        return stream.equals(obj);
    }

    @Override // p304j$.util.stream.Stream
    public final /* synthetic */ Stream filter(Predicate predicate) {
        return m14534j(this.f36712a.filter(predicate));
    }

    @Override // p304j$.util.stream.Stream
    public final /* synthetic */ Optional findAny() {
        return AbstractC8385a.m14019E(this.f36712a.findAny());
    }

    @Override // p304j$.util.stream.Stream
    public final /* synthetic */ Optional findFirst() {
        return AbstractC8385a.m14019E(this.f36712a.findFirst());
    }

    @Override // p304j$.util.stream.Stream
    public final /* synthetic */ void forEach(Consumer consumer) {
        this.f36712a.forEach(consumer);
    }

    @Override // p304j$.util.stream.Stream
    public final /* synthetic */ void forEachOrdered(Consumer consumer) {
        this.f36712a.forEachOrdered(consumer);
    }

    public final /* synthetic */ int hashCode() {
        return this.f36712a.hashCode();
    }

    @Override // p304j$.util.stream.InterfaceC8746g
    public final /* synthetic */ boolean isParallel() {
        return this.f36712a.isParallel();
    }

    @Override // p304j$.util.stream.InterfaceC8746g
    public final /* synthetic */ Iterator iterator() {
        return this.f36712a.iterator();
    }

    @Override // p304j$.util.stream.Stream
    public final /* synthetic */ Stream limit(long j8) {
        return m14534j(this.f36712a.limit(j8));
    }

    @Override // p304j$.util.stream.Stream
    public final /* synthetic */ Stream map(Function function) {
        return m14534j(this.f36712a.map(function));
    }

    @Override // p304j$.util.stream.Stream
    public final /* synthetic */ InterfaceC8591B mapToDouble(ToDoubleFunction toDoubleFunction) {
        return C8841z.m14675j(this.f36712a.mapToDouble(toDoubleFunction));
    }

    @Override // p304j$.util.stream.Stream
    public final /* synthetic */ IntStream mapToInt(ToIntFunction toIntFunction) {
        return IntStream.VivifiedWrapper.convert(this.f36712a.mapToInt(toIntFunction));
    }

    @Override // p304j$.util.stream.Stream
    public final /* synthetic */ InterfaceC8762j0 mapToLong(ToLongFunction toLongFunction) {
        return C8752h0.m14599j(this.f36712a.mapToLong(toLongFunction));
    }

    @Override // p304j$.util.stream.Stream
    public final /* synthetic */ Optional max(Comparator comparator) {
        return AbstractC8385a.m14019E(this.f36712a.max(comparator));
    }

    @Override // p304j$.util.stream.Stream
    public final /* synthetic */ Optional min(Comparator comparator) {
        return AbstractC8385a.m14019E(this.f36712a.min(comparator));
    }

    @Override // p304j$.util.stream.Stream
    public final /* synthetic */ boolean noneMatch(Predicate predicate) {
        return this.f36712a.noneMatch(predicate);
    }

    @Override // p304j$.util.stream.InterfaceC8746g
    public final /* synthetic */ InterfaceC8746g onClose(Runnable runnable) {
        return C8736e.m14579j(this.f36712a.onClose(runnable));
    }

    @Override // p304j$.util.stream.InterfaceC8746g
    public final /* synthetic */ InterfaceC8746g parallel() {
        return C8736e.m14579j(this.f36712a.parallel());
    }

    @Override // p304j$.util.stream.Stream
    public final /* synthetic */ Stream peek(Consumer consumer) {
        return m14534j(this.f36712a.peek(consumer));
    }

    @Override // p304j$.util.stream.Stream
    public final /* synthetic */ Optional reduce(BinaryOperator binaryOperator) {
        return AbstractC8385a.m14019E(this.f36712a.reduce(binaryOperator));
    }

    @Override // p304j$.util.stream.Stream
    public final /* synthetic */ Object reduce(Object obj, BiFunction biFunction, BinaryOperator binaryOperator) {
        return this.f36712a.reduce(obj, biFunction, binaryOperator);
    }

    @Override // p304j$.util.stream.Stream
    public final /* synthetic */ Object reduce(Object obj, BinaryOperator binaryOperator) {
        return this.f36712a.reduce(obj, binaryOperator);
    }

    @Override // p304j$.util.stream.Stream
    /* renamed from: s */
    public final /* synthetic */ InterfaceC8591B mo14536s(C8572h c8572h) {
        return C8841z.m14675j(this.f36712a.flatMapToDouble(AbstractC8808s1.m14632N(c8572h)));
    }

    @Override // p304j$.util.stream.InterfaceC8746g
    public final /* synthetic */ InterfaceC8746g sequential() {
        return C8736e.m14579j(this.f36712a.sequential());
    }

    @Override // p304j$.util.stream.Stream
    public final /* synthetic */ Stream skip(long j8) {
        return m14534j(this.f36712a.skip(j8));
    }

    @Override // p304j$.util.stream.Stream
    public final /* synthetic */ Stream sorted() {
        return m14534j(this.f36712a.sorted());
    }

    @Override // p304j$.util.stream.Stream
    public final /* synthetic */ Stream sorted(Comparator comparator) {
        return m14534j(this.f36712a.sorted(comparator));
    }

    @Override // p304j$.util.stream.InterfaceC8746g
    public final /* synthetic */ Spliterator spliterator() {
        return C8519N.m14409a(this.f36712a.spliterator());
    }

    @Override // p304j$.util.stream.Stream
    public final /* synthetic */ Stream takeWhile(Predicate predicate) {
        return m14534j(this.f36712a.takeWhile(predicate));
    }

    @Override // p304j$.util.stream.Stream
    public final /* synthetic */ Object[] toArray() {
        return this.f36712a.toArray();
    }

    @Override // p304j$.util.stream.Stream
    public final /* synthetic */ Object[] toArray(IntFunction intFunction) {
        return this.f36712a.toArray(intFunction);
    }

    @Override // p304j$.util.stream.InterfaceC8746g
    public final /* synthetic */ InterfaceC8746g unordered() {
        return C8736e.m14579j(this.f36712a.unordered());
    }

    @Override // p304j$.util.stream.Stream
    /* renamed from: w */
    public final /* synthetic */ InterfaceC8762j0 mo14537w(C8572h c8572h) {
        return C8752h0.m14599j(this.f36712a.flatMapToLong(AbstractC8808s1.m14632N(c8572h)));
    }

    @Override // p304j$.util.stream.Stream
    /* renamed from: y */
    public final /* synthetic */ IntStream mo14538y(C8572h c8572h) {
        return IntStream.VivifiedWrapper.convert(this.f36712a.flatMapToInt(AbstractC8808s1.m14632N(c8572h)));
    }
}
