package p304j$.util.stream;

import java.util.function.BiConsumer;
import java.util.function.IntFunction;
import java.util.function.LongBinaryOperator;
import java.util.function.LongConsumer;
import java.util.function.LongFunction;
import java.util.function.ObjLongConsumer;
import java.util.function.Supplier;
import p304j$.time.C8426e;
import p304j$.util.C8522Q;
import p304j$.util.C8576j;
import p304j$.util.C8577k;
import p304j$.util.C8579m;
import p304j$.util.C8848v;
import p304j$.util.InterfaceC8515J;
import p304j$.util.InterfaceC8851y;
import p304j$.util.Objects;
import p304j$.util.Spliterator;
import p304j$.util.function.C8572h;

/* renamed from: j$.util.stream.g0 */
/* loaded from: classes2.dex */
public abstract class AbstractC8747g0 extends AbstractC8715a implements InterfaceC8762j0 {
    @Override // p304j$.util.stream.InterfaceC8762j0
    public final C8579m findAny() {
        return (C8579m) m14565C(C8611F.f36612d);
    }

    @Override // p304j$.util.stream.InterfaceC8762j0
    public final C8579m findFirst() {
        return (C8579m) m14565C(C8611F.f36611c);
    }

    @Override // p304j$.util.stream.InterfaceC8762j0
    public final InterfaceC8762j0 sorted() {
        return new C8594B2(this, EnumC8693V2.f36749q | EnumC8693V2.f36747o, 0);
    }

    public void forEach(LongConsumer longConsumer) {
        Objects.requireNonNull(longConsumer);
        m14565C(new C8646M(longConsumer, false));
    }

    public void forEachOrdered(LongConsumer longConsumer) {
        Objects.requireNonNull(longConsumer);
        m14565C(new C8646M(longConsumer, true));
    }

    /* renamed from: T */
    public static InterfaceC8515J m14585T(Spliterator spliterator) {
        if (spliterator instanceof InterfaceC8515J) {
            return (InterfaceC8515J) spliterator;
        }
        if (AbstractC8605D3.f36600a) {
            AbstractC8605D3.m14494a(AbstractC8715a.class, "using LongStream.adapt(Spliterator<Long> s)");
            throw null;
        }
        throw new UnsupportedOperationException("LongStream.adapt(Spliterator<Long> s)");
    }

    @Override // p304j$.util.stream.AbstractC8715a
    /* renamed from: H */
    public final EnumC8698W2 mo14559H() {
        return EnumC8698W2.LONG_VALUE;
    }

    @Override // p304j$.util.stream.AbstractC8715a
    /* renamed from: E */
    public final InterfaceC8602D0 mo14557E(AbstractC8715a abstractC8715a, Spliterator spliterator, boolean z8, IntFunction intFunction) {
        return AbstractC8808s1.m14623E(abstractC8715a, spliterator, z8);
    }

    @Override // p304j$.util.stream.AbstractC8715a
    /* renamed from: P */
    public final Spliterator mo14561P(AbstractC8715a abstractC8715a, Supplier supplier, boolean z8) {
        return new C8770k3(abstractC8715a, supplier, z8);
    }

    @Override // p304j$.util.stream.AbstractC8715a
    /* renamed from: G */
    public final boolean mo14558G(Spliterator spliterator, InterfaceC8754h2 interfaceC8754h2) {
        LongConsumer c8848v;
        boolean mo14468o;
        InterfaceC8515J m14585T = m14585T(spliterator);
        if (interfaceC8754h2 instanceof LongConsumer) {
            c8848v = (LongConsumer) interfaceC8754h2;
        } else {
            if (AbstractC8605D3.f36600a) {
                AbstractC8605D3.m14494a(AbstractC8715a.class, "using LongStream.adapt(Sink<Long> s)");
                throw null;
            }
            Objects.requireNonNull(interfaceC8754h2);
            c8848v = new C8848v(interfaceC8754h2, 1);
        }
        do {
            mo14468o = interfaceC8754h2.mo14468o();
            if (mo14468o) {
                break;
            }
        } while (m14585T.tryAdvance(c8848v));
        return mo14468o;
    }

    @Override // p304j$.util.stream.AbstractC8715a
    /* renamed from: I */
    public final InterfaceC8822v0 mo14560I(long j8, IntFunction intFunction) {
        return AbstractC8808s1.m14634P(j8);
    }

    @Override // p304j$.util.stream.InterfaceC8746g
    public final InterfaceC8851y iterator() {
        InterfaceC8515J spliterator = spliterator();
        Objects.requireNonNull(spliterator);
        return new C8522Q(spliterator);
    }

    @Override // p304j$.util.stream.AbstractC8715a, p304j$.util.stream.InterfaceC8746g
    public final InterfaceC8515J spliterator() {
        return m14585T(super.spliterator());
    }

    @Override // p304j$.util.stream.InterfaceC8762j0
    public final InterfaceC8591B asDoubleStream() {
        return new C8821v(this, EnumC8693V2.f36746n, 4);
    }

    @Override // p304j$.util.stream.InterfaceC8762j0
    public final Stream boxed() {
        return new C8796q(this, 0, new C8675S(6), 2);
    }

    @Override // p304j$.util.stream.InterfaceC8762j0
    /* renamed from: e */
    public final InterfaceC8762j0 mo14590e() {
        Objects.requireNonNull(null);
        return new C8811t(this, EnumC8693V2.f36748p | EnumC8693V2.f36746n, 3);
    }

    @Override // p304j$.util.stream.InterfaceC8762j0
    public final Stream mapToObj(LongFunction longFunction) {
        Objects.requireNonNull(longFunction);
        return new C8796q(this, EnumC8693V2.f36748p | EnumC8693V2.f36746n, longFunction, 2);
    }

    @Override // p304j$.util.stream.InterfaceC8762j0
    /* renamed from: u */
    public final IntStream mo14595u() {
        Objects.requireNonNull(null);
        return new C8806s(this, EnumC8693V2.f36748p | EnumC8693V2.f36746n, 4);
    }

    @Override // p304j$.util.stream.InterfaceC8762j0
    /* renamed from: k */
    public final InterfaceC8591B mo14591k() {
        Objects.requireNonNull(null);
        return new C8821v(this, EnumC8693V2.f36748p | EnumC8693V2.f36746n, 5);
    }

    @Override // p304j$.util.stream.InterfaceC8762j0
    /* renamed from: d */
    public final InterfaceC8762j0 mo14589d(C8572h c8572h) {
        Objects.requireNonNull(c8572h);
        return new C8732d0(this, EnumC8693V2.f36748p | EnumC8693V2.f36746n | EnumC8693V2.f36752t, c8572h, 0);
    }

    @Override // p304j$.util.stream.InterfaceC8762j0
    /* renamed from: b */
    public final InterfaceC8762j0 mo14587b() {
        Objects.requireNonNull(null);
        return new C8811t(this, EnumC8693V2.f36752t, 5);
    }

    @Override // p304j$.util.stream.InterfaceC8762j0
    public final InterfaceC8762j0 peek(LongConsumer longConsumer) {
        Objects.requireNonNull(longConsumer);
        return new C8732d0(this, longConsumer);
    }

    @Override // p304j$.util.stream.InterfaceC8762j0
    public final InterfaceC8762j0 limit(long j8) {
        if (j8 < 0) {
            throw new IllegalArgumentException(Long.toString(j8));
        }
        return AbstractC8808s1.m14640V(this, 0L, j8);
    }

    @Override // p304j$.util.stream.InterfaceC8762j0
    public final InterfaceC8762j0 skip(long j8) {
        if (j8 >= 0) {
            return j8 == 0 ? this : AbstractC8808s1.m14640V(this, j8, -1L);
        }
        throw new IllegalArgumentException(Long.toString(j8));
    }

    @Override // p304j$.util.stream.InterfaceC8762j0
    /* renamed from: a */
    public final InterfaceC8762j0 mo14586a() {
        int i8 = AbstractC8720a4.f36807a;
        Objects.requireNonNull(null);
        return new C8594B2(this, AbstractC8720a4.f36807a, 1);
    }

    @Override // p304j$.util.stream.InterfaceC8762j0
    /* renamed from: c */
    public final InterfaceC8762j0 mo14588c() {
        int i8 = AbstractC8720a4.f36807a;
        Objects.requireNonNull(null);
        return new C8655N3(this, AbstractC8720a4.f36808b, 0);
    }

    @Override // p304j$.util.stream.InterfaceC8762j0
    public final InterfaceC8762j0 distinct() {
        return ((AbstractC8712Z1) boxed()).distinct().mapToLong(new C8675S(3));
    }

    @Override // p304j$.util.stream.InterfaceC8762j0
    public final long sum() {
        return reduce(0L, new C8675S(11));
    }

    @Override // p304j$.util.stream.InterfaceC8762j0
    public final C8579m min() {
        return reduce(new C8675S(2));
    }

    @Override // p304j$.util.stream.InterfaceC8762j0
    public final C8579m max() {
        return reduce(new C8675S(10));
    }

    @Override // p304j$.util.stream.InterfaceC8762j0
    public final C8577k average() {
        long j8 = ((long[]) collect(new C8675S(7), new C8675S(8), new C8675S(9)))[0];
        return j8 > 0 ? new C8577k(r0[1] / j8) : C8577k.f36555c;
    }

    @Override // p304j$.util.stream.InterfaceC8762j0
    public final long reduce(long j8, LongBinaryOperator longBinaryOperator) {
        Objects.requireNonNull(longBinaryOperator);
        return ((Long) m14565C(new C8813t1(EnumC8698W2.LONG_VALUE, longBinaryOperator, j8))).longValue();
    }

    @Override // p304j$.util.stream.InterfaceC8762j0
    public final C8576j summaryStatistics() {
        return (C8576j) collect(new C8426e(22), new C8675S(1), new C8675S(4));
    }

    @Override // p304j$.util.stream.InterfaceC8762j0
    public final Object collect(Supplier supplier, ObjLongConsumer objLongConsumer, BiConsumer biConsumer) {
        Objects.requireNonNull(biConsumer);
        C8786o c8786o = new C8786o(biConsumer, 2);
        Objects.requireNonNull(supplier);
        Objects.requireNonNull(objLongConsumer);
        Objects.requireNonNull(c8786o);
        return m14565C(new C8833x1(EnumC8698W2.LONG_VALUE, c8786o, objLongConsumer, supplier, 0));
    }

    @Override // p304j$.util.stream.InterfaceC8762j0
    /* renamed from: t */
    public final boolean mo14594t() {
        return ((Boolean) m14565C(AbstractC8808s1.m14639U(EnumC8797q0.ANY))).booleanValue();
    }

    @Override // p304j$.util.stream.InterfaceC8762j0
    /* renamed from: o */
    public final boolean mo14593o() {
        return ((Boolean) m14565C(AbstractC8808s1.m14639U(EnumC8797q0.ALL))).booleanValue();
    }

    @Override // p304j$.util.stream.InterfaceC8762j0
    public final C8579m reduce(LongBinaryOperator longBinaryOperator) {
        Objects.requireNonNull(longBinaryOperator);
        return (C8579m) m14565C(new C8823v1(EnumC8698W2.LONG_VALUE, longBinaryOperator, 0));
    }

    @Override // p304j$.util.stream.InterfaceC8762j0
    /* renamed from: m */
    public final boolean mo14592m() {
        return ((Boolean) m14565C(AbstractC8808s1.m14639U(EnumC8797q0.NONE))).booleanValue();
    }

    @Override // p304j$.util.stream.InterfaceC8762j0
    public final long[] toArray() {
        return (long[]) AbstractC8808s1.m14631M((InterfaceC8592B0) m14566D(new C8675S(5))).mo14486e();
    }

    @Override // p304j$.util.stream.InterfaceC8762j0
    public final long count() {
        return ((Long) m14565C(new C8843z1(0))).longValue();
    }
}
