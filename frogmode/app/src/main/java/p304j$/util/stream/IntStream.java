package p304j$.util.stream;

import java.util.IntSummaryStatistics;
import java.util.Iterator;
import java.util.OptionalDouble;
import java.util.OptionalInt;
import java.util.Spliterator;
import java.util.function.BiConsumer;
import java.util.function.IntBinaryOperator;
import java.util.function.IntConsumer;
import java.util.function.IntFunction;
import java.util.function.IntPredicate;
import java.util.function.IntToDoubleFunction;
import java.util.function.IntToLongFunction;
import java.util.function.IntUnaryOperator;
import java.util.function.ObjIntConsumer;
import java.util.function.Supplier;
import java.util.stream.DoubleStream;
import java.util.stream.LongStream;
import java.util.stream.Stream;
import p304j$.com.android.tools.p305r8.AbstractC8385a;
import p304j$.util.C8510E;
import p304j$.util.C8511F;
import p304j$.util.C8519N;
import p304j$.util.C8574h;
import p304j$.util.C8577k;
import p304j$.util.C8578l;
import p304j$.util.C8585s;
import p304j$.util.C8846t;
import p304j$.util.InterfaceC8512G;
import p304j$.util.InterfaceC8847u;
import p304j$.util.Spliterator;
import p304j$.util.stream.Stream;

/* loaded from: classes2.dex */
public interface IntStream extends InterfaceC8746g {
    /* renamed from: a */
    IntStream mo14504a();

    InterfaceC8591B asDoubleStream();

    InterfaceC8762j0 asLongStream();

    C8577k average();

    /* renamed from: b */
    IntStream mo14505b();

    Stream boxed();

    /* renamed from: c */
    IntStream mo14506c();

    Object collect(Supplier supplier, ObjIntConsumer objIntConsumer, BiConsumer biConsumer);

    long count();

    IntStream distinct();

    /* renamed from: e */
    IntStream mo14507e();

    /* renamed from: f */
    InterfaceC8591B mo14508f();

    C8578l findAny();

    C8578l findFirst();

    void forEach(IntConsumer intConsumer);

    void forEachOrdered(IntConsumer intConsumer);

    /* renamed from: g */
    boolean mo14509g();

    @Override // p304j$.util.stream.InterfaceC8746g
    InterfaceC8847u iterator();

    /* renamed from: l */
    InterfaceC8762j0 mo14510l();

    IntStream limit(long j8);

    Stream mapToObj(IntFunction intFunction);

    C8578l max();

    C8578l min();

    /* renamed from: p */
    boolean mo14511p();

    @Override // p304j$.util.stream.InterfaceC8746g
    IntStream parallel();

    IntStream peek(IntConsumer intConsumer);

    /* renamed from: r */
    boolean mo14512r();

    int reduce(int i8, IntBinaryOperator intBinaryOperator);

    C8578l reduce(IntBinaryOperator intBinaryOperator);

    @Override // p304j$.util.stream.InterfaceC8746g
    IntStream sequential();

    IntStream skip(long j8);

    IntStream sorted();

    @Override // p304j$.util.stream.InterfaceC8746g
    InterfaceC8512G spliterator();

    int sum();

    C8574h summaryStatistics();

    int[] toArray();

    /* renamed from: v */
    IntStream mo14513v(C8631J c8631j);

    public final /* synthetic */ class Wrapper implements java.util.stream.IntStream {
        public /* synthetic */ Wrapper() {
        }

        public static /* synthetic */ java.util.stream.IntStream convert(IntStream intStream) {
            if (intStream == null) {
                return null;
            }
            return intStream instanceof VivifiedWrapper ? ((VivifiedWrapper) intStream).f36656a : intStream.new Wrapper();
        }

        @Override // java.util.stream.IntStream
        public final /* synthetic */ boolean allMatch(IntPredicate intPredicate) {
            return IntStream.this.mo14512r();
        }

        @Override // java.util.stream.IntStream
        public final /* synthetic */ boolean anyMatch(IntPredicate intPredicate) {
            return IntStream.this.mo14511p();
        }

        @Override // java.util.stream.IntStream
        public final /* synthetic */ DoubleStream asDoubleStream() {
            return C8586A.m14463j(IntStream.this.asDoubleStream());
        }

        @Override // java.util.stream.IntStream
        public final /* synthetic */ LongStream asLongStream() {
            return C8757i0.m14604j(IntStream.this.asLongStream());
        }

        @Override // java.util.stream.IntStream
        public final /* synthetic */ OptionalDouble average() {
            return AbstractC8385a.m14024J(IntStream.this.average());
        }

        @Override // java.util.stream.IntStream
        public final /* synthetic */ Stream boxed() {
            return Stream.Wrapper.convert(IntStream.this.boxed());
        }

        @Override // java.util.stream.BaseStream, java.lang.AutoCloseable
        public final /* synthetic */ void close() {
            IntStream.this.close();
        }

        @Override // java.util.stream.IntStream
        public final /* synthetic */ Object collect(Supplier supplier, ObjIntConsumer objIntConsumer, BiConsumer biConsumer) {
            return IntStream.this.collect(supplier, objIntConsumer, biConsumer);
        }

        @Override // java.util.stream.IntStream
        public final /* synthetic */ long count() {
            return IntStream.this.count();
        }

        @Override // java.util.stream.IntStream
        public final /* synthetic */ java.util.stream.IntStream distinct() {
            return convert(IntStream.this.distinct());
        }

        public final /* synthetic */ java.util.stream.IntStream dropWhile(IntPredicate intPredicate) {
            return convert(IntStream.this.mo14506c());
        }

        public final /* synthetic */ boolean equals(Object obj) {
            IntStream intStream = IntStream.this;
            if (obj instanceof Wrapper) {
                obj = IntStream.this;
            }
            return intStream.equals(obj);
        }

        @Override // java.util.stream.IntStream
        public final /* synthetic */ java.util.stream.IntStream filter(IntPredicate intPredicate) {
            return convert(IntStream.this.mo14505b());
        }

        @Override // java.util.stream.IntStream
        public final /* synthetic */ OptionalInt findAny() {
            return AbstractC8385a.m14025K(IntStream.this.findAny());
        }

        @Override // java.util.stream.IntStream
        public final /* synthetic */ OptionalInt findFirst() {
            return AbstractC8385a.m14025K(IntStream.this.findFirst());
        }

        @Override // java.util.stream.IntStream
        public final /* synthetic */ void forEach(IntConsumer intConsumer) {
            IntStream.this.forEach(intConsumer);
        }

        @Override // java.util.stream.IntStream
        public final /* synthetic */ void forEachOrdered(IntConsumer intConsumer) {
            IntStream.this.forEachOrdered(intConsumer);
        }

        public final /* synthetic */ int hashCode() {
            return IntStream.this.hashCode();
        }

        @Override // java.util.stream.BaseStream
        public final /* synthetic */ boolean isParallel() {
            return IntStream.this.isParallel();
        }

        @Override // java.util.stream.IntStream, java.util.stream.BaseStream
        public final /* synthetic */ Iterator<Integer> iterator() {
            return IntStream.this.iterator();
        }

        @Override // java.util.stream.IntStream, java.util.stream.BaseStream
        /* renamed from: iterator, reason: avoid collision after fix types in other method */
        public final /* synthetic */ Iterator<Integer> iterator2() {
            InterfaceC8847u it = IntStream.this.iterator();
            if (it == null) {
                return null;
            }
            return it instanceof C8585s ? ((C8585s) it).f36570a : new C8846t(it);
        }

        @Override // java.util.stream.IntStream
        public final /* synthetic */ java.util.stream.IntStream limit(long j8) {
            return convert(IntStream.this.limit(j8));
        }

        @Override // java.util.stream.IntStream
        public final /* synthetic */ java.util.stream.IntStream map(IntUnaryOperator intUnaryOperator) {
            return convert(IntStream.this.mo14507e());
        }

        @Override // java.util.stream.IntStream
        public final /* synthetic */ DoubleStream mapToDouble(IntToDoubleFunction intToDoubleFunction) {
            return C8586A.m14463j(IntStream.this.mo14508f());
        }

        @Override // java.util.stream.IntStream
        public final /* synthetic */ LongStream mapToLong(IntToLongFunction intToLongFunction) {
            return C8757i0.m14604j(IntStream.this.mo14510l());
        }

        @Override // java.util.stream.IntStream
        public final /* synthetic */ java.util.stream.Stream mapToObj(IntFunction intFunction) {
            return Stream.Wrapper.convert(IntStream.this.mapToObj(intFunction));
        }

        @Override // java.util.stream.IntStream
        public final /* synthetic */ OptionalInt max() {
            return AbstractC8385a.m14025K(IntStream.this.max());
        }

        @Override // java.util.stream.IntStream
        public final /* synthetic */ OptionalInt min() {
            return AbstractC8385a.m14025K(IntStream.this.min());
        }

        @Override // java.util.stream.IntStream
        public final /* synthetic */ boolean noneMatch(IntPredicate intPredicate) {
            return IntStream.this.mo14509g();
        }

        /* JADX WARN: Type inference failed for: r2v2, types: [java.util.stream.BaseStream, java.util.stream.IntStream] */
        @Override // java.util.stream.BaseStream
        public final /* synthetic */ java.util.stream.IntStream onClose(Runnable runnable) {
            return C8741f.m14580j(IntStream.this.onClose(runnable));
        }

        /* JADX WARN: Type inference failed for: r0v2, types: [java.util.stream.BaseStream, java.util.stream.IntStream] */
        @Override // java.util.stream.IntStream, java.util.stream.BaseStream
        public final /* synthetic */ java.util.stream.IntStream parallel() {
            return C8741f.m14580j(IntStream.this.parallel());
        }

        @Override // java.util.stream.IntStream, java.util.stream.BaseStream
        /* renamed from: parallel, reason: avoid collision after fix types in other method */
        public final /* synthetic */ java.util.stream.IntStream parallel2() {
            return convert(IntStream.this.parallel());
        }

        @Override // java.util.stream.IntStream
        public final /* synthetic */ java.util.stream.IntStream peek(IntConsumer intConsumer) {
            return convert(IntStream.this.peek(intConsumer));
        }

        @Override // java.util.stream.IntStream
        public final /* synthetic */ int reduce(int i8, IntBinaryOperator intBinaryOperator) {
            return IntStream.this.reduce(i8, intBinaryOperator);
        }

        @Override // java.util.stream.IntStream
        public final /* synthetic */ OptionalInt reduce(IntBinaryOperator intBinaryOperator) {
            return AbstractC8385a.m14025K(IntStream.this.reduce(intBinaryOperator));
        }

        /* JADX WARN: Type inference failed for: r0v2, types: [java.util.stream.BaseStream, java.util.stream.IntStream] */
        @Override // java.util.stream.IntStream, java.util.stream.BaseStream
        public final /* synthetic */ java.util.stream.IntStream sequential() {
            return C8741f.m14580j(IntStream.this.sequential());
        }

        @Override // java.util.stream.IntStream, java.util.stream.BaseStream
        /* renamed from: sequential, reason: avoid collision after fix types in other method */
        public final /* synthetic */ java.util.stream.IntStream sequential2() {
            return convert(IntStream.this.sequential());
        }

        @Override // java.util.stream.IntStream
        public final /* synthetic */ java.util.stream.IntStream skip(long j8) {
            return convert(IntStream.this.skip(j8));
        }

        @Override // java.util.stream.IntStream
        public final /* synthetic */ java.util.stream.IntStream sorted() {
            return convert(IntStream.this.sorted());
        }

        @Override // java.util.stream.IntStream, java.util.stream.BaseStream
        public final /* synthetic */ Spliterator<Integer> spliterator() {
            return C8511F.m14404a(IntStream.this.spliterator());
        }

        @Override // java.util.stream.IntStream, java.util.stream.BaseStream
        /* renamed from: spliterator, reason: avoid collision after fix types in other method */
        public final /* synthetic */ Spliterator<Integer> spliterator2() {
            return Spliterator.Wrapper.convert(IntStream.this.spliterator());
        }

        @Override // java.util.stream.IntStream
        public final /* synthetic */ int sum() {
            return IntStream.this.sum();
        }

        public final /* synthetic */ java.util.stream.IntStream takeWhile(IntPredicate intPredicate) {
            return convert(IntStream.this.mo14504a());
        }

        @Override // java.util.stream.IntStream
        public final /* synthetic */ int[] toArray() {
            return IntStream.this.toArray();
        }

        /* JADX WARN: Type inference failed for: r0v2, types: [java.util.stream.BaseStream, java.util.stream.IntStream] */
        @Override // java.util.stream.BaseStream
        public final /* synthetic */ java.util.stream.IntStream unordered() {
            return C8741f.m14580j(IntStream.this.unordered());
        }

        @Override // java.util.stream.IntStream
        public final IntSummaryStatistics summaryStatistics() {
            IntStream.this.summaryStatistics();
            throw new Error("Java 8+ API desugaring (library desugaring) cannot convert to java.util.IntSummaryStatistics");
        }

        @Override // java.util.stream.IntStream
        public final java.util.stream.IntStream flatMap(IntFunction intFunction) {
            IntStream intStream = IntStream.this;
            C8631J c8631j = new C8631J();
            c8631j.f36658a = intFunction;
            return convert(intStream.mo14513v(c8631j));
        }
    }

    public final /* synthetic */ class VivifiedWrapper implements IntStream, AutoCloseable {

        /* renamed from: a */
        public final /* synthetic */ java.util.stream.IntStream f36656a;

        public /* synthetic */ VivifiedWrapper(java.util.stream.IntStream intStream) {
            this.f36656a = intStream;
        }

        public static /* synthetic */ IntStream convert(java.util.stream.IntStream intStream) {
            if (intStream == null) {
                return null;
            }
            return intStream instanceof Wrapper ? IntStream.this : new VivifiedWrapper(intStream);
        }

        @Override // p304j$.util.stream.IntStream
        /* renamed from: a */
        public final /* synthetic */ IntStream mo14504a() {
            return convert(this.f36656a.takeWhile(null));
        }

        @Override // p304j$.util.stream.IntStream
        public final /* synthetic */ InterfaceC8591B asDoubleStream() {
            return C8841z.m14675j(this.f36656a.asDoubleStream());
        }

        @Override // p304j$.util.stream.IntStream
        public final /* synthetic */ InterfaceC8762j0 asLongStream() {
            return C8752h0.m14599j(this.f36656a.asLongStream());
        }

        @Override // p304j$.util.stream.IntStream
        public final /* synthetic */ C8577k average() {
            return AbstractC8385a.m14020F(this.f36656a.average());
        }

        @Override // p304j$.util.stream.IntStream
        /* renamed from: b */
        public final /* synthetic */ IntStream mo14505b() {
            return convert(this.f36656a.filter(null));
        }

        @Override // p304j$.util.stream.IntStream
        public final /* synthetic */ Stream boxed() {
            return C8678S2.m14534j(this.f36656a.boxed());
        }

        @Override // p304j$.util.stream.IntStream
        /* renamed from: c */
        public final /* synthetic */ IntStream mo14506c() {
            return convert(this.f36656a.dropWhile(null));
        }

        @Override // java.lang.AutoCloseable
        public final /* synthetic */ void close() {
            this.f36656a.close();
        }

        @Override // p304j$.util.stream.IntStream
        public final /* synthetic */ Object collect(Supplier supplier, ObjIntConsumer objIntConsumer, BiConsumer biConsumer) {
            return this.f36656a.collect(supplier, objIntConsumer, biConsumer);
        }

        @Override // p304j$.util.stream.IntStream
        public final /* synthetic */ long count() {
            return this.f36656a.count();
        }

        @Override // p304j$.util.stream.IntStream
        public final /* synthetic */ IntStream distinct() {
            return convert(this.f36656a.distinct());
        }

        @Override // p304j$.util.stream.IntStream
        /* renamed from: e */
        public final /* synthetic */ IntStream mo14507e() {
            return convert(this.f36656a.map(null));
        }

        public final /* synthetic */ boolean equals(Object obj) {
            java.util.stream.IntStream intStream = this.f36656a;
            if (obj instanceof VivifiedWrapper) {
                obj = ((VivifiedWrapper) obj).f36656a;
            }
            return intStream.equals(obj);
        }

        @Override // p304j$.util.stream.IntStream
        /* renamed from: f */
        public final /* synthetic */ InterfaceC8591B mo14508f() {
            return C8841z.m14675j(this.f36656a.mapToDouble(null));
        }

        @Override // p304j$.util.stream.IntStream
        public final /* synthetic */ C8578l findAny() {
            return AbstractC8385a.m14021G(this.f36656a.findAny());
        }

        @Override // p304j$.util.stream.IntStream
        public final /* synthetic */ C8578l findFirst() {
            return AbstractC8385a.m14021G(this.f36656a.findFirst());
        }

        @Override // p304j$.util.stream.IntStream
        public final /* synthetic */ void forEach(IntConsumer intConsumer) {
            this.f36656a.forEach(intConsumer);
        }

        @Override // p304j$.util.stream.IntStream
        public final /* synthetic */ void forEachOrdered(IntConsumer intConsumer) {
            this.f36656a.forEachOrdered(intConsumer);
        }

        @Override // p304j$.util.stream.IntStream
        /* renamed from: g */
        public final /* synthetic */ boolean mo14509g() {
            return this.f36656a.noneMatch(null);
        }

        public final /* synthetic */ int hashCode() {
            return this.f36656a.hashCode();
        }

        @Override // p304j$.util.stream.InterfaceC8746g
        public final /* synthetic */ boolean isParallel() {
            return this.f36656a.isParallel();
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [java.util.PrimitiveIterator$OfInt] */
        @Override // p304j$.util.stream.IntStream, p304j$.util.stream.InterfaceC8746g
        public final /* synthetic */ InterfaceC8847u iterator() {
            ?? it = this.f36656a.iterator();
            if (it == 0) {
                return null;
            }
            return it instanceof C8846t ? ((C8846t) it).f36989a : new C8585s(it);
        }

        @Override // p304j$.util.stream.InterfaceC8746g
        public final /* synthetic */ Iterator iterator() {
            return this.f36656a.iterator();
        }

        @Override // p304j$.util.stream.IntStream
        /* renamed from: l */
        public final /* synthetic */ InterfaceC8762j0 mo14510l() {
            return C8752h0.m14599j(this.f36656a.mapToLong(null));
        }

        @Override // p304j$.util.stream.IntStream
        public final /* synthetic */ IntStream limit(long j8) {
            return convert(this.f36656a.limit(j8));
        }

        @Override // p304j$.util.stream.IntStream
        public final /* synthetic */ Stream mapToObj(IntFunction intFunction) {
            return C8678S2.m14534j(this.f36656a.mapToObj(intFunction));
        }

        @Override // p304j$.util.stream.IntStream
        public final /* synthetic */ C8578l max() {
            return AbstractC8385a.m14021G(this.f36656a.max());
        }

        @Override // p304j$.util.stream.IntStream
        public final /* synthetic */ C8578l min() {
            return AbstractC8385a.m14021G(this.f36656a.min());
        }

        @Override // p304j$.util.stream.InterfaceC8746g
        public final /* synthetic */ InterfaceC8746g onClose(Runnable runnable) {
            return C8736e.m14579j(this.f36656a.onClose(runnable));
        }

        @Override // p304j$.util.stream.IntStream
        /* renamed from: p */
        public final /* synthetic */ boolean mo14511p() {
            return this.f36656a.anyMatch(null);
        }

        @Override // p304j$.util.stream.IntStream, p304j$.util.stream.InterfaceC8746g
        public final /* synthetic */ IntStream parallel() {
            return convert(this.f36656a.parallel());
        }

        @Override // p304j$.util.stream.InterfaceC8746g
        public final /* synthetic */ InterfaceC8746g parallel() {
            return C8736e.m14579j(this.f36656a.parallel());
        }

        @Override // p304j$.util.stream.IntStream
        public final /* synthetic */ IntStream peek(IntConsumer intConsumer) {
            return convert(this.f36656a.peek(intConsumer));
        }

        @Override // p304j$.util.stream.IntStream
        /* renamed from: r */
        public final /* synthetic */ boolean mo14512r() {
            return this.f36656a.allMatch(null);
        }

        @Override // p304j$.util.stream.IntStream
        public final /* synthetic */ int reduce(int i8, IntBinaryOperator intBinaryOperator) {
            return this.f36656a.reduce(i8, intBinaryOperator);
        }

        @Override // p304j$.util.stream.IntStream
        public final /* synthetic */ C8578l reduce(IntBinaryOperator intBinaryOperator) {
            return AbstractC8385a.m14021G(this.f36656a.reduce(intBinaryOperator));
        }

        @Override // p304j$.util.stream.IntStream, p304j$.util.stream.InterfaceC8746g
        public final /* synthetic */ IntStream sequential() {
            return convert(this.f36656a.sequential());
        }

        @Override // p304j$.util.stream.InterfaceC8746g
        public final /* synthetic */ InterfaceC8746g sequential() {
            return C8736e.m14579j(this.f36656a.sequential());
        }

        @Override // p304j$.util.stream.IntStream
        public final /* synthetic */ IntStream skip(long j8) {
            return convert(this.f36656a.skip(j8));
        }

        @Override // p304j$.util.stream.IntStream
        public final /* synthetic */ IntStream sorted() {
            return convert(this.f36656a.sorted());
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [java.util.Spliterator$OfInt] */
        @Override // p304j$.util.stream.IntStream, p304j$.util.stream.InterfaceC8746g
        public final /* synthetic */ InterfaceC8512G spliterator() {
            return C8510E.m14403a(this.f36656a.spliterator());
        }

        @Override // p304j$.util.stream.InterfaceC8746g
        public final /* synthetic */ p304j$.util.Spliterator spliterator() {
            return C8519N.m14409a(this.f36656a.spliterator());
        }

        @Override // p304j$.util.stream.IntStream
        public final /* synthetic */ int sum() {
            return this.f36656a.sum();
        }

        @Override // p304j$.util.stream.IntStream
        public final /* synthetic */ int[] toArray() {
            return this.f36656a.toArray();
        }

        @Override // p304j$.util.stream.InterfaceC8746g
        public final /* synthetic */ InterfaceC8746g unordered() {
            return C8736e.m14579j(this.f36656a.unordered());
        }

        @Override // p304j$.util.stream.IntStream
        public final C8574h summaryStatistics() {
            this.f36656a.summaryStatistics();
            throw new Error("Java 8+ API desugaring (library desugaring) cannot convert from java.util.IntSummaryStatistics");
        }

        @Override // p304j$.util.stream.IntStream
        /* renamed from: v */
        public final IntStream mo14513v(C8631J c8631j) {
            java.util.stream.IntStream intStream = this.f36656a;
            C8631J c8631j2 = new C8631J();
            c8631j2.f36658a = c8631j;
            return convert(intStream.flatMap(c8631j2));
        }
    }
}
