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
import p304j$.util.C8520O;
import p304j$.util.Objects;
import p304j$.util.Optional;
import p304j$.util.Spliterator;
import p304j$.util.concurrent.C8555s;
import p304j$.util.function.C8565a;
import p304j$.util.function.C8572h;
import p304j$.util.stream.Collector;

/* renamed from: j$.util.stream.Z1 */
/* loaded from: classes2.dex */
public abstract class AbstractC8712Z1 extends AbstractC8715a implements Stream {
    @Override // p304j$.util.stream.Stream
    public final Stream sorted() {
        return new C8599C2(this);
    }

    @Override // p304j$.util.stream.Stream
    public final Stream distinct() {
        return new C8776m(this, EnumC8693V2.f36745m | EnumC8693V2.f36752t, 0);
    }

    @Override // p304j$.util.stream.Stream
    public final Optional min(Comparator comparator) {
        Objects.requireNonNull(comparator);
        return reduce(new C8565a(comparator, 1));
    }

    @Override // p304j$.util.stream.Stream
    public final Optional findAny() {
        return (Optional) m14565C(C8616G.f36626d);
    }

    @Override // p304j$.util.stream.Stream
    public final Optional findFirst() {
        return (Optional) m14565C(C8616G.f36625c);
    }

    @Override // p304j$.util.stream.Stream
    public final Stream sorted(Comparator comparator) {
        return new C8599C2(this, comparator);
    }

    @Override // p304j$.util.stream.Stream
    public final Object reduce(Object obj, BiFunction biFunction, BinaryOperator binaryOperator) {
        Objects.requireNonNull(biFunction);
        Objects.requireNonNull(binaryOperator);
        return m14565C(new C8833x1(EnumC8698W2.REFERENCE, binaryOperator, biFunction, obj, 2));
    }

    @Override // p304j$.util.stream.Stream
    public final Object reduce(Object obj, BinaryOperator binaryOperator) {
        Objects.requireNonNull(binaryOperator);
        Objects.requireNonNull(binaryOperator);
        return m14565C(new C8833x1(EnumC8698W2.REFERENCE, binaryOperator, binaryOperator, obj, 2));
    }

    public void forEach(Consumer consumer) {
        Objects.requireNonNull(consumer);
        m14565C(new C8651N(consumer, false));
    }

    public void forEachOrdered(Consumer consumer) {
        Objects.requireNonNull(consumer);
        m14565C(new C8651N(consumer, true));
    }

    @Override // p304j$.util.stream.Stream
    public final Optional max(Comparator comparator) {
        Objects.requireNonNull(comparator);
        return reduce(new C8565a(comparator, 0));
    }

    @Override // p304j$.util.stream.AbstractC8715a
    /* renamed from: H */
    public final EnumC8698W2 mo14559H() {
        return EnumC8698W2.REFERENCE;
    }

    @Override // p304j$.util.stream.Stream
    public final Optional reduce(BinaryOperator binaryOperator) {
        Objects.requireNonNull(binaryOperator);
        return (Optional) m14565C(new C8823v1(EnumC8698W2.REFERENCE, binaryOperator, 2));
    }

    @Override // p304j$.util.stream.AbstractC8715a
    /* renamed from: E */
    public final InterfaceC8602D0 mo14557E(AbstractC8715a abstractC8715a, Spliterator spliterator, boolean z8, IntFunction intFunction) {
        return AbstractC8808s1.m14620B(abstractC8715a, spliterator, z8, intFunction);
    }

    @Override // p304j$.util.stream.AbstractC8715a
    /* renamed from: P */
    public final Spliterator mo14561P(AbstractC8715a abstractC8715a, Supplier supplier, boolean z8) {
        return new C8845z3(abstractC8715a, supplier, z8);
    }

    @Override // p304j$.util.stream.AbstractC8715a
    /* renamed from: G */
    public final boolean mo14558G(Spliterator spliterator, InterfaceC8754h2 interfaceC8754h2) {
        boolean mo14468o;
        do {
            mo14468o = interfaceC8754h2.mo14468o();
            if (mo14468o) {
                break;
            }
        } while (spliterator.tryAdvance(interfaceC8754h2));
        return mo14468o;
    }

    @Override // p304j$.util.stream.AbstractC8715a
    /* renamed from: I */
    public final InterfaceC8822v0 mo14560I(long j8, IntFunction intFunction) {
        return AbstractC8808s1.m14665z(j8, intFunction);
    }

    @Override // p304j$.util.stream.InterfaceC8746g
    public final Iterator iterator() {
        Spliterator spliterator = spliterator();
        Objects.requireNonNull(spliterator);
        return new C8520O(spliterator);
    }

    @Override // p304j$.util.stream.Stream
    public final Stream filter(Predicate predicate) {
        Objects.requireNonNull(predicate);
        return new C8796q(this, EnumC8693V2.f36752t, predicate, 4);
    }

    @Override // p304j$.util.stream.Stream
    public final Stream map(Function function) {
        Objects.requireNonNull(function);
        return new C8796q(this, EnumC8693V2.f36748p | EnumC8693V2.f36746n, function, 5);
    }

    @Override // p304j$.util.stream.Stream
    public final IntStream mapToInt(ToIntFunction toIntFunction) {
        Objects.requireNonNull(toIntFunction);
        return new C8685U(this, EnumC8693V2.f36748p | EnumC8693V2.f36746n, toIntFunction, 2);
    }

    @Override // p304j$.util.stream.Stream
    public final Object collect(Supplier supplier, BiConsumer biConsumer, BiConsumer biConsumer2) {
        Objects.requireNonNull(supplier);
        Objects.requireNonNull(biConsumer);
        Objects.requireNonNull(biConsumer2);
        return m14565C(new C8833x1(EnumC8698W2.REFERENCE, biConsumer2, biConsumer, supplier, 3));
    }

    @Override // p304j$.util.stream.Stream
    public final InterfaceC8762j0 mapToLong(ToLongFunction toLongFunction) {
        Objects.requireNonNull(toLongFunction);
        return new C8732d0(this, EnumC8693V2.f36748p | EnumC8693V2.f36746n, toLongFunction, 3);
    }

    @Override // p304j$.util.stream.Stream
    public final InterfaceC8591B mapToDouble(ToDoubleFunction toDoubleFunction) {
        Objects.requireNonNull(toDoubleFunction);
        return new C8801r(this, EnumC8693V2.f36748p | EnumC8693V2.f36746n, toDoubleFunction, 3);
    }

    @Override // p304j$.util.stream.Stream
    public final long count() {
        return ((Long) m14565C(new C8843z1(2))).longValue();
    }

    @Override // p304j$.util.stream.Stream
    /* renamed from: d */
    public final Stream mo14535d(C8572h c8572h) {
        Objects.requireNonNull(c8572h);
        return new C8796q(this, EnumC8693V2.f36748p | EnumC8693V2.f36746n | EnumC8693V2.f36752t, c8572h, 6);
    }

    @Override // p304j$.util.stream.Stream
    /* renamed from: y */
    public final IntStream mo14538y(C8572h c8572h) {
        Objects.requireNonNull(c8572h);
        return new C8685U(this, EnumC8693V2.f36748p | EnumC8693V2.f36746n | EnumC8693V2.f36752t, c8572h, 3);
    }

    @Override // p304j$.util.stream.Stream
    /* renamed from: s */
    public final InterfaceC8591B mo14536s(C8572h c8572h) {
        Objects.requireNonNull(c8572h);
        return new C8801r(this, EnumC8693V2.f36748p | EnumC8693V2.f36746n | EnumC8693V2.f36752t, c8572h, 4);
    }

    @Override // p304j$.util.stream.Stream
    public final Object collect(Collector collector) {
        Collector collector2;
        Object m14565C;
        if (!this.f36792a.f36802k || !collector.characteristics().contains(Collector.Characteristics.CONCURRENT) || (EnumC8693V2.ORDERED.m14545t(this.f36797f) && !collector.characteristics().contains(Collector.Characteristics.UNORDERED))) {
            Supplier supplier = ((Collector) Objects.requireNonNull(collector)).supplier();
            collector2 = collector;
            m14565C = m14565C(new C8608E1(EnumC8698W2.REFERENCE, collector.combiner(), collector.accumulator(), supplier, collector2));
        } else {
            m14565C = collector.supplier().get();
            forEach(new C8555s(7, collector.accumulator(), m14565C));
            collector2 = collector;
        }
        return collector2.characteristics().contains(Collector.Characteristics.IDENTITY_FINISH) ? m14565C : collector2.finisher().apply(m14565C);
    }

    @Override // p304j$.util.stream.Stream
    /* renamed from: w */
    public final InterfaceC8762j0 mo14537w(C8572h c8572h) {
        Objects.requireNonNull(c8572h);
        return new C8732d0(this, EnumC8693V2.f36748p | EnumC8693V2.f36746n | EnumC8693V2.f36752t, c8572h, 2);
    }

    @Override // p304j$.util.stream.Stream
    public final Stream peek(Consumer consumer) {
        Objects.requireNonNull(consumer);
        return new C8796q(this, consumer);
    }

    @Override // p304j$.util.stream.Stream
    public final Stream limit(long j8) {
        if (j8 < 0) {
            throw new IllegalArgumentException(Long.toString(j8));
        }
        return AbstractC8808s1.m14642X(this, 0L, j8);
    }

    @Override // p304j$.util.stream.Stream
    public final Stream skip(long j8) {
        if (j8 >= 0) {
            return j8 == 0 ? this : AbstractC8808s1.m14642X(this, j8, -1L);
        }
        throw new IllegalArgumentException(Long.toString(j8));
    }

    @Override // p304j$.util.stream.Stream
    public final Stream takeWhile(Predicate predicate) {
        int i8 = AbstractC8720a4.f36807a;
        Objects.requireNonNull(predicate);
        return new C8610E3(this, AbstractC8720a4.f36807a, predicate);
    }

    @Override // p304j$.util.stream.Stream
    public final Stream dropWhile(Predicate predicate) {
        int i8 = AbstractC8720a4.f36807a;
        Objects.requireNonNull(predicate);
        return new C8620G3(this, AbstractC8720a4.f36808b, predicate);
    }

    @Override // p304j$.util.stream.Stream
    public final Object[] toArray(IntFunction intFunction) {
        return AbstractC8808s1.m14628J(m14566D(intFunction), intFunction).mo14492p(intFunction);
    }

    @Override // p304j$.util.stream.Stream
    public final Object[] toArray() {
        return toArray(new C8675S(21));
    }

    @Override // p304j$.util.stream.Stream
    public final boolean anyMatch(Predicate predicate) {
        return ((Boolean) m14565C(AbstractC8808s1.m14641W(EnumC8797q0.ANY, predicate))).booleanValue();
    }

    @Override // p304j$.util.stream.Stream
    public final boolean allMatch(Predicate predicate) {
        return ((Boolean) m14565C(AbstractC8808s1.m14641W(EnumC8797q0.ALL, predicate))).booleanValue();
    }

    @Override // p304j$.util.stream.Stream
    public final boolean noneMatch(Predicate predicate) {
        return ((Boolean) m14565C(AbstractC8808s1.m14641W(EnumC8797q0.NONE, predicate))).booleanValue();
    }
}
