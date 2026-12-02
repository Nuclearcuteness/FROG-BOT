package p304j$.util;

import java.util.Comparator;
import java.util.Spliterator;
import java.util.function.Consumer;
import java.util.function.DoubleConsumer;
import p304j$.util.Spliterator;

/* renamed from: j$.util.C */
/* loaded from: classes2.dex */
public final /* synthetic */ class C8508C implements Spliterator.OfDouble {

    /* renamed from: a */
    public final /* synthetic */ InterfaceC8509D f36389a;

    public /* synthetic */ C8508C(InterfaceC8509D interfaceC8509D) {
        this.f36389a = interfaceC8509D;
    }

    /* renamed from: a */
    public static /* synthetic */ Spliterator.OfDouble m14399a(InterfaceC8509D interfaceC8509D) {
        if (interfaceC8509D == null) {
            return null;
        }
        return interfaceC8509D instanceof C8507B ? ((C8507B) interfaceC8509D).f36388a : new C8508C(interfaceC8509D);
    }

    @Override // java.util.Spliterator
    public final /* synthetic */ int characteristics() {
        return this.f36389a.characteristics();
    }

    public final /* synthetic */ boolean equals(Object obj) {
        InterfaceC8509D interfaceC8509D = this.f36389a;
        if (obj instanceof C8508C) {
            obj = ((C8508C) obj).f36389a;
        }
        return interfaceC8509D.equals(obj);
    }

    @Override // java.util.Spliterator
    public final /* synthetic */ long estimateSize() {
        return this.f36389a.estimateSize();
    }

    @Override // java.util.Spliterator.OfPrimitive
    public final /* synthetic */ void forEachRemaining(DoubleConsumer doubleConsumer) {
        this.f36389a.forEachRemaining((Object) doubleConsumer);
    }

    @Override // java.util.Spliterator.OfDouble, java.util.Spliterator
    public final /* synthetic */ void forEachRemaining(Consumer consumer) {
        this.f36389a.forEachRemaining(consumer);
    }

    @Override // java.util.Spliterator.OfDouble
    /* renamed from: forEachRemaining, reason: avoid collision after fix types in other method */
    public final /* synthetic */ void forEachRemaining2(DoubleConsumer doubleConsumer) {
        this.f36389a.forEachRemaining(doubleConsumer);
    }

    @Override // java.util.Spliterator
    public final /* synthetic */ Comparator getComparator() {
        return this.f36389a.getComparator();
    }

    @Override // java.util.Spliterator
    public final /* synthetic */ long getExactSizeIfKnown() {
        return this.f36389a.getExactSizeIfKnown();
    }

    @Override // java.util.Spliterator
    public final /* synthetic */ boolean hasCharacteristics(int i8) {
        return this.f36389a.hasCharacteristics(i8);
    }

    public final /* synthetic */ int hashCode() {
        return this.f36389a.hashCode();
    }

    @Override // java.util.Spliterator.OfPrimitive
    public final /* synthetic */ boolean tryAdvance(DoubleConsumer doubleConsumer) {
        return this.f36389a.tryAdvance((Object) doubleConsumer);
    }

    @Override // java.util.Spliterator.OfDouble, java.util.Spliterator
    public final /* synthetic */ boolean tryAdvance(Consumer consumer) {
        return this.f36389a.tryAdvance(consumer);
    }

    @Override // java.util.Spliterator.OfDouble
    /* renamed from: tryAdvance, reason: avoid collision after fix types in other method */
    public final /* synthetic */ boolean tryAdvance2(DoubleConsumer doubleConsumer) {
        return this.f36389a.tryAdvance(doubleConsumer);
    }

    @Override // java.util.Spliterator.OfDouble, java.util.Spliterator.OfPrimitive, java.util.Spliterator
    public final /* synthetic */ Spliterator.OfDouble trySplit() {
        return m14399a(this.f36389a.trySplit());
    }

    @Override // java.util.Spliterator.OfDouble, java.util.Spliterator.OfPrimitive, java.util.Spliterator
    public final /* synthetic */ Spliterator.OfPrimitive trySplit() {
        return C8517L.m14408a(this.f36389a.trySplit());
    }

    @Override // java.util.Spliterator.OfDouble, java.util.Spliterator.OfPrimitive, java.util.Spliterator
    public final /* synthetic */ Spliterator trySplit() {
        return Spliterator.Wrapper.convert(this.f36389a.trySplit());
    }
}
