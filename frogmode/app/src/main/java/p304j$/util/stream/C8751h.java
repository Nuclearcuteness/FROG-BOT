package p304j$.util.stream;

import java.util.Set;
import java.util.function.BiConsumer;
import java.util.function.BinaryOperator;
import java.util.function.Function;
import java.util.function.Supplier;
import java.util.stream.Collector;

/* renamed from: j$.util.stream.h */
/* loaded from: classes2.dex */
public final /* synthetic */ class C8751h implements Collector {

    /* renamed from: a */
    public final /* synthetic */ Collector f36847a;

    public /* synthetic */ C8751h(Collector collector) {
        this.f36847a = collector;
    }

    @Override // p304j$.util.stream.Collector
    public final /* synthetic */ BiConsumer accumulator() {
        return this.f36847a.accumulator();
    }

    @Override // p304j$.util.stream.Collector
    public final /* synthetic */ Set characteristics() {
        return AbstractC8683T2.m14539a(this.f36847a.characteristics());
    }

    @Override // p304j$.util.stream.Collector
    public final /* synthetic */ BinaryOperator combiner() {
        return this.f36847a.combiner();
    }

    public final /* synthetic */ boolean equals(Object obj) {
        Collector collector = this.f36847a;
        if (obj instanceof C8751h) {
            obj = ((C8751h) obj).f36847a;
        }
        return collector.equals(obj);
    }

    @Override // p304j$.util.stream.Collector
    public final /* synthetic */ Function finisher() {
        return this.f36847a.finisher();
    }

    public final /* synthetic */ int hashCode() {
        return this.f36847a.hashCode();
    }

    @Override // p304j$.util.stream.Collector
    public final /* synthetic */ Supplier supplier() {
        return this.f36847a.supplier();
    }
}
