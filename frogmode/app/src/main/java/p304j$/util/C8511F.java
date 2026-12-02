package p304j$.util;

import java.util.Comparator;
import java.util.Spliterator;
import java.util.function.Consumer;
import java.util.function.IntConsumer;
import p304j$.util.Spliterator;

/* renamed from: j$.util.F */
/* loaded from: classes2.dex */
public final /* synthetic */ class C8511F implements Spliterator.OfInt {

    /* renamed from: a */
    public final /* synthetic */ InterfaceC8512G f36396a;

    public /* synthetic */ C8511F(InterfaceC8512G interfaceC8512G) {
        this.f36396a = interfaceC8512G;
    }

    /* renamed from: a */
    public static /* synthetic */ Spliterator.OfInt m14404a(InterfaceC8512G interfaceC8512G) {
        if (interfaceC8512G == null) {
            return null;
        }
        return interfaceC8512G instanceof C8510E ? ((C8510E) interfaceC8512G).f36395a : new C8511F(interfaceC8512G);
    }

    @Override // java.util.Spliterator
    public final /* synthetic */ int characteristics() {
        return this.f36396a.characteristics();
    }

    public final /* synthetic */ boolean equals(Object obj) {
        InterfaceC8512G interfaceC8512G = this.f36396a;
        if (obj instanceof C8511F) {
            obj = ((C8511F) obj).f36396a;
        }
        return interfaceC8512G.equals(obj);
    }

    @Override // java.util.Spliterator
    public final /* synthetic */ long estimateSize() {
        return this.f36396a.estimateSize();
    }

    @Override // java.util.Spliterator.OfPrimitive
    public final /* synthetic */ void forEachRemaining(IntConsumer intConsumer) {
        this.f36396a.forEachRemaining((Object) intConsumer);
    }

    @Override // java.util.Spliterator.OfInt, java.util.Spliterator
    public final /* synthetic */ void forEachRemaining(Consumer consumer) {
        this.f36396a.forEachRemaining(consumer);
    }

    @Override // java.util.Spliterator.OfInt
    /* renamed from: forEachRemaining, reason: avoid collision after fix types in other method */
    public final /* synthetic */ void forEachRemaining2(IntConsumer intConsumer) {
        this.f36396a.forEachRemaining(intConsumer);
    }

    @Override // java.util.Spliterator
    public final /* synthetic */ Comparator getComparator() {
        return this.f36396a.getComparator();
    }

    @Override // java.util.Spliterator
    public final /* synthetic */ long getExactSizeIfKnown() {
        return this.f36396a.getExactSizeIfKnown();
    }

    @Override // java.util.Spliterator
    public final /* synthetic */ boolean hasCharacteristics(int i8) {
        return this.f36396a.hasCharacteristics(i8);
    }

    public final /* synthetic */ int hashCode() {
        return this.f36396a.hashCode();
    }

    @Override // java.util.Spliterator.OfPrimitive
    public final /* synthetic */ boolean tryAdvance(IntConsumer intConsumer) {
        return this.f36396a.tryAdvance((Object) intConsumer);
    }

    @Override // java.util.Spliterator.OfInt, java.util.Spliterator
    public final /* synthetic */ boolean tryAdvance(Consumer consumer) {
        return this.f36396a.tryAdvance(consumer);
    }

    @Override // java.util.Spliterator.OfInt
    /* renamed from: tryAdvance, reason: avoid collision after fix types in other method */
    public final /* synthetic */ boolean tryAdvance2(IntConsumer intConsumer) {
        return this.f36396a.tryAdvance(intConsumer);
    }

    @Override // java.util.Spliterator.OfInt, java.util.Spliterator.OfPrimitive, java.util.Spliterator
    public final /* synthetic */ Spliterator.OfInt trySplit() {
        return m14404a(this.f36396a.trySplit());
    }

    @Override // java.util.Spliterator.OfInt, java.util.Spliterator.OfPrimitive, java.util.Spliterator
    public final /* synthetic */ Spliterator.OfPrimitive trySplit() {
        return C8517L.m14408a(this.f36396a.trySplit());
    }

    @Override // java.util.Spliterator.OfInt, java.util.Spliterator.OfPrimitive, java.util.Spliterator
    public final /* synthetic */ Spliterator trySplit() {
        return Spliterator.Wrapper.convert(this.f36396a.trySplit());
    }
}
