package p304j$.util.stream;

import java.util.function.BiConsumer;
import java.util.function.IntBinaryOperator;
import java.util.function.IntConsumer;
import java.util.function.IntFunction;
import java.util.function.ObjIntConsumer;
import java.util.function.Supplier;
import p304j$.time.C8426e;
import p304j$.util.C8521P;
import p304j$.util.C8574h;
import p304j$.util.C8577k;
import p304j$.util.C8578l;
import p304j$.util.C8584r;
import p304j$.util.InterfaceC8512G;
import p304j$.util.InterfaceC8847u;
import p304j$.util.Objects;
import p304j$.util.Spliterator;

/* renamed from: j$.util.stream.Z */
/* loaded from: classes2.dex */
public abstract class AbstractC8710Z extends AbstractC8715a implements IntStream {
    @Override // p304j$.util.stream.IntStream
    public final C8578l findAny() {
        return (C8578l) m14565C(C8606E.f36602d);
    }

    @Override // p304j$.util.stream.IntStream
    public final C8578l findFirst() {
        return (C8578l) m14565C(C8606E.f36601c);
    }

    @Override // p304j$.util.stream.IntStream
    public final IntStream sorted() {
        return new C8589A2(this, EnumC8693V2.f36749q | EnumC8693V2.f36747o, 0);
    }

    public void forEach(IntConsumer intConsumer) {
        Objects.requireNonNull(intConsumer);
        m14565C(new C8641L(intConsumer, false));
    }

    public void forEachOrdered(IntConsumer intConsumer) {
        Objects.requireNonNull(intConsumer);
        m14565C(new C8641L(intConsumer, true));
    }

    /* renamed from: T */
    public static InterfaceC8512G m14556T(Spliterator spliterator) {
        if (spliterator instanceof InterfaceC8512G) {
            return (InterfaceC8512G) spliterator;
        }
        if (AbstractC8605D3.f36600a) {
            AbstractC8605D3.m14494a(AbstractC8715a.class, "using IntStream.adapt(Spliterator<Integer> s)");
            throw null;
        }
        throw new UnsupportedOperationException("IntStream.adapt(Spliterator<Integer> s)");
    }

    @Override // p304j$.util.stream.AbstractC8715a
    /* renamed from: H */
    public final EnumC8698W2 mo14559H() {
        return EnumC8698W2.INT_VALUE;
    }

    @Override // p304j$.util.stream.AbstractC8715a
    /* renamed from: E */
    public final InterfaceC8602D0 mo14557E(AbstractC8715a abstractC8715a, Spliterator spliterator, boolean z8, IntFunction intFunction) {
        return AbstractC8808s1.m14622D(abstractC8715a, spliterator, z8);
    }

    @Override // p304j$.util.stream.AbstractC8715a
    /* renamed from: P */
    public final Spliterator mo14561P(AbstractC8715a abstractC8715a, Supplier supplier, boolean z8) {
        return new C8760i3(abstractC8715a, supplier, z8);
    }

    @Override // p304j$.util.stream.AbstractC8715a
    /* renamed from: G */
    public final boolean mo14558G(Spliterator spliterator, InterfaceC8754h2 interfaceC8754h2) {
        IntConsumer c8584r;
        boolean mo14468o;
        InterfaceC8512G m14556T = m14556T(spliterator);
        if (interfaceC8754h2 instanceof IntConsumer) {
            c8584r = (IntConsumer) interfaceC8754h2;
        } else {
            if (AbstractC8605D3.f36600a) {
                AbstractC8605D3.m14494a(AbstractC8715a.class, "using IntStream.adapt(Sink<Integer> s)");
                throw null;
            }
            Objects.requireNonNull(interfaceC8754h2);
            c8584r = new C8584r(interfaceC8754h2, 1);
        }
        do {
            mo14468o = interfaceC8754h2.mo14468o();
            if (mo14468o) {
                break;
            }
        } while (m14556T.tryAdvance(c8584r));
        return mo14468o;
    }

    @Override // p304j$.util.stream.AbstractC8715a
    /* renamed from: I */
    public final InterfaceC8822v0 mo14560I(long j8, IntFunction intFunction) {
        return AbstractC8808s1.m14633O(j8);
    }

    @Override // p304j$.util.stream.InterfaceC8746g
    public final InterfaceC8847u iterator() {
        InterfaceC8512G spliterator = spliterator();
        Objects.requireNonNull(spliterator);
        return new C8521P(spliterator);
    }

    @Override // p304j$.util.stream.AbstractC8715a, p304j$.util.stream.InterfaceC8746g
    public final InterfaceC8512G spliterator() {
        return m14556T(super.spliterator());
    }

    @Override // p304j$.util.stream.IntStream
    public final InterfaceC8762j0 asLongStream() {
        return new C8811t(this, 0, 1);
    }

    @Override // p304j$.util.stream.IntStream
    public final InterfaceC8591B asDoubleStream() {
        return new C8821v(this, 0, 2);
    }

    @Override // p304j$.util.stream.IntStream
    public final Stream boxed() {
        return new C8796q(this, 0, new C8781n(22), 1);
    }

    @Override // p304j$.util.stream.IntStream
    /* renamed from: e */
    public final IntStream mo14507e() {
        Objects.requireNonNull(null);
        return new C8806s(this, EnumC8693V2.f36748p | EnumC8693V2.f36746n, 1);
    }

    @Override // p304j$.util.stream.IntStream
    public final Stream mapToObj(IntFunction intFunction) {
        Objects.requireNonNull(intFunction);
        return new C8796q(this, EnumC8693V2.f36748p | EnumC8693V2.f36746n, intFunction, 1);
    }

    @Override // p304j$.util.stream.IntStream
    /* renamed from: l */
    public final InterfaceC8762j0 mo14510l() {
        Objects.requireNonNull(null);
        return new C8811t(this, EnumC8693V2.f36748p | EnumC8693V2.f36746n, 2);
    }

    @Override // p304j$.util.stream.IntStream
    /* renamed from: f */
    public final InterfaceC8591B mo14508f() {
        Objects.requireNonNull(null);
        return new C8821v(this, EnumC8693V2.f36748p | EnumC8693V2.f36746n, 3);
    }

    @Override // p304j$.util.stream.IntStream
    public final int reduce(int i8, IntBinaryOperator intBinaryOperator) {
        Objects.requireNonNull(intBinaryOperator);
        return ((Integer) m14565C(new C8628I1(EnumC8698W2.INT_VALUE, intBinaryOperator, i8))).intValue();
    }

    @Override // p304j$.util.stream.IntStream
    /* renamed from: v */
    public final IntStream mo14513v(C8631J c8631j) {
        Objects.requireNonNull(c8631j);
        return new C8685U(this, EnumC8693V2.f36748p | EnumC8693V2.f36746n | EnumC8693V2.f36752t, c8631j, 1);
    }

    @Override // p304j$.util.stream.IntStream
    public final C8578l reduce(IntBinaryOperator intBinaryOperator) {
        Objects.requireNonNull(intBinaryOperator);
        return (C8578l) m14565C(new C8823v1(EnumC8698W2.INT_VALUE, intBinaryOperator, 3));
    }

    @Override // p304j$.util.stream.IntStream
    /* renamed from: b */
    public final IntStream mo14505b() {
        Objects.requireNonNull(null);
        return new C8806s(this, EnumC8693V2.f36752t, 3);
    }

    @Override // p304j$.util.stream.IntStream
    public final IntStream peek(IntConsumer intConsumer) {
        Objects.requireNonNull(intConsumer);
        return new C8685U(this, intConsumer);
    }

    @Override // p304j$.util.stream.IntStream
    public final IntStream limit(long j8) {
        if (j8 < 0) {
            throw new IllegalArgumentException(Long.toString(j8));
        }
        return AbstractC8808s1.m14638T(this, 0L, j8);
    }

    @Override // p304j$.util.stream.IntStream
    public final IntStream skip(long j8) {
        if (j8 >= 0) {
            return j8 == 0 ? this : AbstractC8808s1.m14638T(this, j8, -1L);
        }
        throw new IllegalArgumentException(Long.toString(j8));
    }

    @Override // p304j$.util.stream.IntStream
    /* renamed from: a */
    public final IntStream mo14504a() {
        int i8 = AbstractC8720a4.f36807a;
        Objects.requireNonNull(null);
        return new C8589A2(this, AbstractC8720a4.f36807a, 1);
    }

    @Override // p304j$.util.stream.IntStream
    /* renamed from: c */
    public final IntStream mo14506c() {
        int i8 = AbstractC8720a4.f36807a;
        Objects.requireNonNull(null);
        return new C8635J3(this, AbstractC8720a4.f36808b, 0);
    }

    @Override // p304j$.util.stream.IntStream
    public final long count() {
        return ((Long) m14565C(new C8843z1(3))).longValue();
    }

    @Override // p304j$.util.stream.IntStream
    public final IntStream distinct() {
        return ((AbstractC8712Z1) boxed()).distinct().mapToInt(new C8781n(21));
    }

    @Override // p304j$.util.stream.IntStream
    public final int sum() {
        return reduce(0, new C8781n(26));
    }

    @Override // p304j$.util.stream.IntStream
    public final C8578l min() {
        return reduce(new C8781n(23));
    }

    @Override // p304j$.util.stream.IntStream
    public final C8578l max() {
        return reduce(new C8781n(27));
    }

    @Override // p304j$.util.stream.IntStream
    public final C8577k average() {
        long j8 = ((long[]) collect(new C8781n(28), new C8781n(29), new C8675S(0)))[0];
        return j8 > 0 ? new C8577k(r0[1] / j8) : C8577k.f36555c;
    }

    @Override // p304j$.util.stream.IntStream
    public final C8574h summaryStatistics() {
        return (C8574h) collect(new C8426e(21), new C8781n(24), new C8781n(25));
    }

    @Override // p304j$.util.stream.IntStream
    public final Object collect(Supplier supplier, ObjIntConsumer objIntConsumer, BiConsumer biConsumer) {
        Objects.requireNonNull(biConsumer);
        C8786o c8786o = new C8786o(biConsumer, 1);
        Objects.requireNonNull(supplier);
        Objects.requireNonNull(objIntConsumer);
        Objects.requireNonNull(c8786o);
        return m14565C(new C8833x1(EnumC8698W2.INT_VALUE, c8786o, objIntConsumer, supplier, 4));
    }

    @Override // p304j$.util.stream.IntStream
    /* renamed from: p */
    public final boolean mo14511p() {
        return ((Boolean) m14565C(AbstractC8808s1.m14637S(EnumC8797q0.ANY))).booleanValue();
    }

    @Override // p304j$.util.stream.IntStream
    /* renamed from: r */
    public final boolean mo14512r() {
        return ((Boolean) m14565C(AbstractC8808s1.m14637S(EnumC8797q0.ALL))).booleanValue();
    }

    @Override // p304j$.util.stream.IntStream
    /* renamed from: g */
    public final boolean mo14509g() {
        return ((Boolean) m14565C(AbstractC8808s1.m14637S(EnumC8797q0.NONE))).booleanValue();
    }

    @Override // p304j$.util.stream.IntStream
    public final int[] toArray() {
        return (int[]) AbstractC8808s1.m14630L((InterfaceC8842z0) m14566D(new C8781n(20))).mo14486e();
    }
}
