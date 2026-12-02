package p304j$.util.stream;

import java.util.Set;
import java.util.function.BiConsumer;
import java.util.function.BinaryOperator;
import java.util.function.Function;
import java.util.function.Supplier;
import p304j$.time.C8426e;

/* renamed from: j$.util.stream.j */
/* loaded from: classes2.dex */
public final class C8761j implements Collector {

    /* renamed from: a */
    public final Supplier f36858a;

    /* renamed from: b */
    public final BiConsumer f36859b;

    /* renamed from: c */
    public final BinaryOperator f36860c;

    /* renamed from: d */
    public final Function f36861d;

    /* renamed from: e */
    public final Set f36862e;

    public C8761j(Supplier supplier, BiConsumer biConsumer, BinaryOperator binaryOperator, Function function, Set set) {
        this.f36858a = supplier;
        this.f36859b = biConsumer;
        this.f36860c = binaryOperator;
        this.f36861d = function;
        this.f36862e = set;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C8761j(Supplier supplier, BiConsumer biConsumer, BinaryOperator binaryOperator, Set set) {
        this(supplier, biConsumer, binaryOperator, new C8426e(24), set);
        Set set2 = Collectors.f36592a;
    }

    @Override // p304j$.util.stream.Collector
    public final BiConsumer accumulator() {
        return this.f36859b;
    }

    @Override // p304j$.util.stream.Collector
    public final Supplier supplier() {
        return this.f36858a;
    }

    @Override // p304j$.util.stream.Collector
    public final BinaryOperator combiner() {
        return this.f36860c;
    }

    @Override // p304j$.util.stream.Collector
    public final Function finisher() {
        return this.f36861d;
    }

    @Override // p304j$.util.stream.Collector
    public final Set characteristics() {
        return this.f36862e;
    }
}
