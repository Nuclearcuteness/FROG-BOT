package p304j$.util;

import java.util.Comparator;
import java.util.Spliterator;
import java.util.function.Consumer;
import java.util.function.LongConsumer;
import p304j$.util.Spliterator;

/* renamed from: j$.util.I */
/* loaded from: classes2.dex */
public final /* synthetic */ class C8514I implements Spliterator.OfLong {

    /* renamed from: a */
    public final /* synthetic */ InterfaceC8515J f36398a;

    public /* synthetic */ C8514I(InterfaceC8515J interfaceC8515J) {
        this.f36398a = interfaceC8515J;
    }

    /* renamed from: a */
    public static /* synthetic */ Spliterator.OfLong m14406a(InterfaceC8515J interfaceC8515J) {
        if (interfaceC8515J == null) {
            return null;
        }
        return interfaceC8515J instanceof C8513H ? ((C8513H) interfaceC8515J).f36397a : new C8514I(interfaceC8515J);
    }

    @Override // java.util.Spliterator
    public final /* synthetic */ int characteristics() {
        return this.f36398a.characteristics();
    }

    public final /* synthetic */ boolean equals(Object obj) {
        InterfaceC8515J interfaceC8515J = this.f36398a;
        if (obj instanceof C8514I) {
            obj = ((C8514I) obj).f36398a;
        }
        return interfaceC8515J.equals(obj);
    }

    @Override // java.util.Spliterator
    public final /* synthetic */ long estimateSize() {
        return this.f36398a.estimateSize();
    }

    @Override // java.util.Spliterator.OfPrimitive
    public final /* synthetic */ void forEachRemaining(LongConsumer longConsumer) {
        this.f36398a.forEachRemaining((Object) longConsumer);
    }

    @Override // java.util.Spliterator.OfLong, java.util.Spliterator
    public final /* synthetic */ void forEachRemaining(Consumer consumer) {
        this.f36398a.forEachRemaining(consumer);
    }

    @Override // java.util.Spliterator.OfLong
    /* renamed from: forEachRemaining, reason: avoid collision after fix types in other method */
    public final /* synthetic */ void forEachRemaining2(LongConsumer longConsumer) {
        this.f36398a.forEachRemaining(longConsumer);
    }

    @Override // java.util.Spliterator
    public final /* synthetic */ Comparator getComparator() {
        return this.f36398a.getComparator();
    }

    @Override // java.util.Spliterator
    public final /* synthetic */ long getExactSizeIfKnown() {
        return this.f36398a.getExactSizeIfKnown();
    }

    @Override // java.util.Spliterator
    public final /* synthetic */ boolean hasCharacteristics(int i8) {
        return this.f36398a.hasCharacteristics(i8);
    }

    public final /* synthetic */ int hashCode() {
        return this.f36398a.hashCode();
    }

    @Override // java.util.Spliterator.OfPrimitive
    public final /* synthetic */ boolean tryAdvance(LongConsumer longConsumer) {
        return this.f36398a.tryAdvance((Object) longConsumer);
    }

    @Override // java.util.Spliterator.OfLong, java.util.Spliterator
    public final /* synthetic */ boolean tryAdvance(Consumer consumer) {
        return this.f36398a.tryAdvance(consumer);
    }

    @Override // java.util.Spliterator.OfLong
    /* renamed from: tryAdvance, reason: avoid collision after fix types in other method */
    public final /* synthetic */ boolean tryAdvance2(LongConsumer longConsumer) {
        return this.f36398a.tryAdvance(longConsumer);
    }

    @Override // java.util.Spliterator.OfLong, java.util.Spliterator.OfPrimitive, java.util.Spliterator
    public final /* synthetic */ Spliterator.OfLong trySplit() {
        return m14406a(this.f36398a.trySplit());
    }

    @Override // java.util.Spliterator.OfLong, java.util.Spliterator.OfPrimitive, java.util.Spliterator
    public final /* synthetic */ Spliterator.OfPrimitive trySplit() {
        return C8517L.m14408a(this.f36398a.trySplit());
    }

    @Override // java.util.Spliterator.OfLong, java.util.Spliterator.OfPrimitive, java.util.Spliterator
    public final /* synthetic */ Spliterator trySplit() {
        return Spliterator.Wrapper.convert(this.f36398a.trySplit());
    }
}
