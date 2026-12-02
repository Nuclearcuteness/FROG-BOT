package p304j$.util.stream;

import java.util.Set;
import java.util.function.BiConsumer;
import java.util.function.BinaryOperator;
import java.util.function.Function;
import java.util.function.Supplier;
import java.util.stream.Collector;

/* renamed from: j$.util.stream.i */
/* loaded from: classes2.dex */
public final /* synthetic */ class C8756i implements Collector {

    /* renamed from: a */
    public final /* synthetic */ Collector f36853a;

    public /* synthetic */ C8756i(Collector collector) {
        this.f36853a = collector;
    }

    @Override // java.util.stream.Collector
    public final /* synthetic */ BiConsumer accumulator() {
        return this.f36853a.accumulator();
    }

    @Override // java.util.stream.Collector
    public final /* synthetic */ Set characteristics() {
        return AbstractC8683T2.m14539a(this.f36853a.characteristics());
    }

    @Override // java.util.stream.Collector
    public final /* synthetic */ BinaryOperator combiner() {
        return this.f36853a.combiner();
    }

    public final /* synthetic */ boolean equals(Object obj) {
        Collector collector = this.f36853a;
        if (obj instanceof C8756i) {
            obj = ((C8756i) obj).f36853a;
        }
        return collector.equals(obj);
    }

    @Override // java.util.stream.Collector
    public final /* synthetic */ Function finisher() {
        return this.f36853a.finisher();
    }

    public final /* synthetic */ int hashCode() {
        return this.f36853a.hashCode();
    }

    @Override // java.util.stream.Collector
    public final /* synthetic */ Supplier supplier() {
        return this.f36853a.supplier();
    }
}
