package p304j$.util.stream;

import java.util.Set;
import java.util.function.BiConsumer;
import java.util.function.DoubleBinaryOperator;
import java.util.function.DoubleConsumer;
import java.util.function.DoubleFunction;
import java.util.function.DoubleUnaryOperator;
import java.util.function.IntFunction;
import java.util.function.ObjDoubleConsumer;
import java.util.function.Supplier;
import p304j$.time.C8426e;
import p304j$.util.C8523S;
import p304j$.util.C8573g;
import p304j$.util.C8577k;
import p304j$.util.C8580n;
import p304j$.util.InterfaceC8509D;
import p304j$.util.InterfaceC8583q;
import p304j$.util.Objects;
import p304j$.util.Spliterator;
import p304j$.util.function.C8572h;

/* renamed from: j$.util.stream.y */
/* loaded from: classes2.dex */
public abstract class AbstractC8836y extends AbstractC8715a implements InterfaceC8591B {
    @Override // p304j$.util.stream.InterfaceC8591B
    public final C8577k findAny() {
        return (C8577k) m14565C(C8601D.f36595d);
    }

    @Override // p304j$.util.stream.InterfaceC8591B
    public final C8577k findFirst() {
        return (C8577k) m14565C(C8601D.f36594c);
    }

    @Override // p304j$.util.stream.InterfaceC8591B
    public final InterfaceC8591B sorted() {
        return new C8844z2(this, EnumC8693V2.f36749q | EnumC8693V2.f36747o, 0);
    }

    /* renamed from: T */
    public static InterfaceC8509D m14669T(Spliterator spliterator) {
        if (spliterator instanceof InterfaceC8509D) {
            return (InterfaceC8509D) spliterator;
        }
        if (AbstractC8605D3.f36600a) {
            AbstractC8605D3.m14494a(AbstractC8715a.class, "using DoubleStream.adapt(Spliterator<Double> s)");
            throw null;
        }
        throw new UnsupportedOperationException("DoubleStream.adapt(Spliterator<Double> s)");
    }

    public void forEach(DoubleConsumer doubleConsumer) {
        Objects.requireNonNull(doubleConsumer);
        m14565C(new C8636K(doubleConsumer, false));
    }

    public void forEachOrdered(DoubleConsumer doubleConsumer) {
        Objects.requireNonNull(doubleConsumer);
        m14565C(new C8636K(doubleConsumer, true));
    }

    @Override // p304j$.util.stream.AbstractC8715a
    /* renamed from: H */
    public final EnumC8698W2 mo14559H() {
        return EnumC8698W2.DOUBLE_VALUE;
    }

    @Override // p304j$.util.stream.AbstractC8715a
    /* renamed from: E */
    public final InterfaceC8602D0 mo14557E(AbstractC8715a abstractC8715a, Spliterator spliterator, boolean z8, IntFunction intFunction) {
        return AbstractC8808s1.m14621C(abstractC8715a, spliterator, z8);
    }

    @Override // p304j$.util.stream.AbstractC8715a
    /* renamed from: P */
    public final Spliterator mo14561P(AbstractC8715a abstractC8715a, Supplier supplier, boolean z8) {
        return new C8750g3(abstractC8715a, supplier, z8);
    }

    @Override // p304j$.util.stream.AbstractC8715a
    /* renamed from: G */
    public final boolean mo14558G(Spliterator spliterator, InterfaceC8754h2 interfaceC8754h2) {
        DoubleConsumer c8580n;
        boolean mo14468o;
        InterfaceC8509D m14669T = m14669T(spliterator);
        if (interfaceC8754h2 instanceof DoubleConsumer) {
            c8580n = (DoubleConsumer) interfaceC8754h2;
        } else {
            if (AbstractC8605D3.f36600a) {
                AbstractC8605D3.m14494a(AbstractC8715a.class, "using DoubleStream.adapt(Sink<Double> s)");
                throw null;
            }
            Objects.requireNonNull(interfaceC8754h2);
            c8580n = new C8580n(interfaceC8754h2, 1);
        }
        do {
            mo14468o = interfaceC8754h2.mo14468o();
            if (mo14468o) {
                break;
            }
        } while (m14669T.tryAdvance(c8580n));
        return mo14468o;
    }

    @Override // p304j$.util.stream.AbstractC8715a
    /* renamed from: I */
    public final InterfaceC8822v0 mo14560I(long j8, IntFunction intFunction) {
        return AbstractC8808s1.m14625G(j8);
    }

    @Override // p304j$.util.stream.InterfaceC8746g
    public final InterfaceC8583q iterator() {
        InterfaceC8509D spliterator = spliterator();
        Objects.requireNonNull(spliterator);
        return new C8523S(spliterator);
    }

    @Override // p304j$.util.stream.AbstractC8715a, p304j$.util.stream.InterfaceC8746g
    public final InterfaceC8509D spliterator() {
        return m14669T(super.spliterator());
    }

    @Override // p304j$.util.stream.InterfaceC8591B
    public final Stream boxed() {
        return new C8796q(this, 0, new C8781n(5), 0);
    }

    @Override // p304j$.util.stream.InterfaceC8591B
    public final InterfaceC8591B map(DoubleUnaryOperator doubleUnaryOperator) {
        Objects.requireNonNull(doubleUnaryOperator);
        return new C8801r(this, EnumC8693V2.f36748p | EnumC8693V2.f36746n, doubleUnaryOperator, 0);
    }

    @Override // p304j$.util.stream.InterfaceC8591B
    public final Stream mapToObj(DoubleFunction doubleFunction) {
        Objects.requireNonNull(doubleFunction);
        return new C8796q(this, EnumC8693V2.f36748p | EnumC8693V2.f36746n, doubleFunction, 0);
    }

    @Override // p304j$.util.stream.InterfaceC8591B
    /* renamed from: q */
    public final IntStream mo14480q() {
        Objects.requireNonNull(null);
        return new C8806s(this, EnumC8693V2.f36748p | EnumC8693V2.f36746n, 0);
    }

    @Override // p304j$.util.stream.InterfaceC8591B
    /* renamed from: i */
    public final InterfaceC8762j0 mo14478i() {
        Objects.requireNonNull(null);
        return new C8811t(this, EnumC8693V2.f36748p | EnumC8693V2.f36746n, 0);
    }

    @Override // p304j$.util.stream.InterfaceC8591B
    /* renamed from: d */
    public final InterfaceC8591B mo14476d(C8572h c8572h) {
        Objects.requireNonNull(c8572h);
        return new C8801r(this, EnumC8693V2.f36748p | EnumC8693V2.f36746n | EnumC8693V2.f36752t, c8572h, 1);
    }

    @Override // p304j$.util.stream.InterfaceC8591B
    /* renamed from: b */
    public final InterfaceC8591B mo14474b() {
        Objects.requireNonNull(null);
        return new C8821v(this, EnumC8693V2.f36752t, 1);
    }

    @Override // p304j$.util.stream.InterfaceC8591B
    public final InterfaceC8591B peek(DoubleConsumer doubleConsumer) {
        Objects.requireNonNull(doubleConsumer);
        return new C8801r(this, doubleConsumer);
    }

    @Override // p304j$.util.stream.InterfaceC8591B
    public final InterfaceC8591B limit(long j8) {
        if (j8 < 0) {
            throw new IllegalArgumentException(Long.toString(j8));
        }
        return AbstractC8808s1.m14636R(this, 0L, j8);
    }

    @Override // p304j$.util.stream.InterfaceC8591B
    public final InterfaceC8591B skip(long j8) {
        if (j8 >= 0) {
            return j8 == 0 ? this : AbstractC8808s1.m14636R(this, j8, -1L);
        }
        throw new IllegalArgumentException(Long.toString(j8));
    }

    @Override // p304j$.util.stream.InterfaceC8591B
    /* renamed from: a */
    public final InterfaceC8591B mo14473a() {
        int i8 = AbstractC8720a4.f36807a;
        Objects.requireNonNull(null);
        return new C8844z2(this, AbstractC8720a4.f36807a, 1);
    }

    @Override // p304j$.util.stream.InterfaceC8591B
    /* renamed from: c */
    public final InterfaceC8591B mo14475c() {
        int i8 = AbstractC8720a4.f36807a;
        Objects.requireNonNull(null);
        return new C8670Q3(this, AbstractC8720a4.f36808b, 0);
    }

    @Override // p304j$.util.stream.InterfaceC8591B
    public final InterfaceC8591B distinct() {
        return ((AbstractC8712Z1) boxed()).distinct().mapToDouble(new C8781n(6));
    }

    @Override // p304j$.util.stream.InterfaceC8591B
    public final double sum() {
        double[] dArr = (double[]) collect(new C8781n(9), new C8781n(10), new C8426e(28));
        Set set = Collectors.f36592a;
        double d8 = dArr[0] + dArr[1];
        double d9 = dArr[dArr.length - 1];
        return (Double.isNaN(d8) && Double.isInfinite(d9)) ? d9 : d8;
    }

    @Override // p304j$.util.stream.InterfaceC8591B
    public final C8577k min() {
        return reduce(new C8426e(29));
    }

    @Override // p304j$.util.stream.InterfaceC8591B
    public final C8577k max() {
        return reduce(new C8781n(8));
    }

    @Override // p304j$.util.stream.InterfaceC8591B
    public final C8577k average() {
        double[] dArr = (double[]) collect(new C8781n(0), new C8781n(1), new C8781n(2));
        if (dArr[2] <= 0.0d) {
            return C8577k.f36555c;
        }
        Set set = Collectors.f36592a;
        double d8 = dArr[0] + dArr[1];
        double d9 = dArr[dArr.length - 1];
        if (Double.isNaN(d8) && Double.isInfinite(d9)) {
            d8 = d9;
        }
        return new C8577k(d8 / dArr[2]);
    }

    @Override // p304j$.util.stream.InterfaceC8591B
    public final C8573g summaryStatistics() {
        return (C8573g) collect(new C8426e(16), new C8781n(3), new C8781n(4));
    }

    @Override // p304j$.util.stream.InterfaceC8591B
    public final Object collect(Supplier supplier, ObjDoubleConsumer objDoubleConsumer, BiConsumer biConsumer) {
        Objects.requireNonNull(biConsumer);
        C8786o c8786o = new C8786o(biConsumer, 0);
        Objects.requireNonNull(supplier);
        Objects.requireNonNull(objDoubleConsumer);
        Objects.requireNonNull(c8786o);
        return m14565C(new C8833x1(EnumC8698W2.DOUBLE_VALUE, c8786o, objDoubleConsumer, supplier, 1));
    }

    @Override // p304j$.util.stream.InterfaceC8591B
    /* renamed from: n */
    public final boolean mo14479n() {
        return ((Boolean) m14565C(AbstractC8808s1.m14635Q(EnumC8797q0.ANY))).booleanValue();
    }

    @Override // p304j$.util.stream.InterfaceC8591B
    /* renamed from: h */
    public final boolean mo14477h() {
        return ((Boolean) m14565C(AbstractC8808s1.m14635Q(EnumC8797q0.ALL))).booleanValue();
    }

    @Override // p304j$.util.stream.InterfaceC8591B
    /* renamed from: x */
    public final boolean mo14481x() {
        return ((Boolean) m14565C(AbstractC8808s1.m14635Q(EnumC8797q0.NONE))).booleanValue();
    }

    @Override // p304j$.util.stream.InterfaceC8591B
    public final double[] toArray() {
        return (double[]) AbstractC8808s1.m14629K((InterfaceC8832x0) m14566D(new C8781n(7))).mo14486e();
    }

    @Override // p304j$.util.stream.InterfaceC8591B
    public final double reduce(double d8, DoubleBinaryOperator doubleBinaryOperator) {
        Objects.requireNonNull(doubleBinaryOperator);
        return ((Double) m14565C(new C8593B1(EnumC8698W2.DOUBLE_VALUE, doubleBinaryOperator, d8))).doubleValue();
    }

    @Override // p304j$.util.stream.InterfaceC8591B
    public final C8577k reduce(DoubleBinaryOperator doubleBinaryOperator) {
        Objects.requireNonNull(doubleBinaryOperator);
        return (C8577k) m14565C(new C8823v1(EnumC8698W2.DOUBLE_VALUE, doubleBinaryOperator, 1));
    }

    @Override // p304j$.util.stream.InterfaceC8591B
    public final long count() {
        return ((Long) m14565C(new C8843z1(1))).longValue();
    }
}
