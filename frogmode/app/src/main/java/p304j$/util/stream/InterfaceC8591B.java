package p304j$.util.stream;

import java.util.function.BiConsumer;
import java.util.function.DoubleBinaryOperator;
import java.util.function.DoubleConsumer;
import java.util.function.DoubleFunction;
import java.util.function.DoubleUnaryOperator;
import java.util.function.ObjDoubleConsumer;
import java.util.function.Supplier;
import p304j$.util.C8573g;
import p304j$.util.C8577k;
import p304j$.util.InterfaceC8509D;
import p304j$.util.InterfaceC8583q;
import p304j$.util.function.C8572h;

/* renamed from: j$.util.stream.B */
/* loaded from: classes2.dex */
public interface InterfaceC8591B extends InterfaceC8746g {
    /* renamed from: a */
    InterfaceC8591B mo14473a();

    C8577k average();

    /* renamed from: b */
    InterfaceC8591B mo14474b();

    Stream boxed();

    /* renamed from: c */
    InterfaceC8591B mo14475c();

    Object collect(Supplier supplier, ObjDoubleConsumer objDoubleConsumer, BiConsumer biConsumer);

    long count();

    /* renamed from: d */
    InterfaceC8591B mo14476d(C8572h c8572h);

    InterfaceC8591B distinct();

    C8577k findAny();

    C8577k findFirst();

    void forEach(DoubleConsumer doubleConsumer);

    void forEachOrdered(DoubleConsumer doubleConsumer);

    /* renamed from: h */
    boolean mo14477h();

    /* renamed from: i */
    InterfaceC8762j0 mo14478i();

    @Override // p304j$.util.stream.InterfaceC8746g
    InterfaceC8583q iterator();

    InterfaceC8591B limit(long j8);

    InterfaceC8591B map(DoubleUnaryOperator doubleUnaryOperator);

    Stream mapToObj(DoubleFunction doubleFunction);

    C8577k max();

    C8577k min();

    /* renamed from: n */
    boolean mo14479n();

    @Override // p304j$.util.stream.InterfaceC8746g
    InterfaceC8591B parallel();

    InterfaceC8591B peek(DoubleConsumer doubleConsumer);

    /* renamed from: q */
    IntStream mo14480q();

    double reduce(double d8, DoubleBinaryOperator doubleBinaryOperator);

    C8577k reduce(DoubleBinaryOperator doubleBinaryOperator);

    @Override // p304j$.util.stream.InterfaceC8746g
    InterfaceC8591B sequential();

    InterfaceC8591B skip(long j8);

    InterfaceC8591B sorted();

    @Override // p304j$.util.stream.InterfaceC8746g
    InterfaceC8509D spliterator();

    double sum();

    C8573g summaryStatistics();

    double[] toArray();

    /* renamed from: x */
    boolean mo14481x();
}
