package p304j$.util;

import java.util.Comparator;
import java.util.Spliterator;
import java.util.function.Consumer;
import java.util.function.IntConsumer;

/* renamed from: j$.util.E */
/* loaded from: classes2.dex */
public final /* synthetic */ class C8510E implements InterfaceC8512G {

    /* renamed from: a */
    public final /* synthetic */ Spliterator.OfInt f36395a;

    public /* synthetic */ C8510E(Spliterator.OfInt ofInt) {
        this.f36395a = ofInt;
    }

    /* renamed from: a */
    public static /* synthetic */ InterfaceC8512G m14403a(Spliterator.OfInt ofInt) {
        if (ofInt == null) {
            return null;
        }
        return ofInt instanceof C8511F ? ((C8511F) ofInt).f36396a : new C8510E(ofInt);
    }

    @Override // p304j$.util.Spliterator
    public final /* synthetic */ int characteristics() {
        return this.f36395a.characteristics();
    }

    public final /* synthetic */ boolean equals(Object obj) {
        Spliterator.OfInt ofInt = this.f36395a;
        if (obj instanceof C8510E) {
            obj = ((C8510E) obj).f36395a;
        }
        return ofInt.equals(obj);
    }

    @Override // p304j$.util.Spliterator
    public final /* synthetic */ long estimateSize() {
        return this.f36395a.estimateSize();
    }

    @Override // p304j$.util.InterfaceC8518M
    public final /* synthetic */ void forEachRemaining(Object obj) {
        this.f36395a.forEachRemaining((Spliterator.OfInt) obj);
    }

    @Override // p304j$.util.Spliterator
    public final /* synthetic */ void forEachRemaining(Consumer consumer) {
        this.f36395a.forEachRemaining((Consumer<? super Integer>) consumer);
    }

    @Override // p304j$.util.InterfaceC8512G
    public final /* synthetic */ void forEachRemaining(IntConsumer intConsumer) {
        this.f36395a.forEachRemaining(intConsumer);
    }

    @Override // p304j$.util.Spliterator
    public final /* synthetic */ Comparator getComparator() {
        return this.f36395a.getComparator();
    }

    @Override // p304j$.util.Spliterator
    public final /* synthetic */ long getExactSizeIfKnown() {
        return this.f36395a.getExactSizeIfKnown();
    }

    @Override // p304j$.util.Spliterator
    public final /* synthetic */ boolean hasCharacteristics(int i8) {
        return this.f36395a.hasCharacteristics(i8);
    }

    public final /* synthetic */ int hashCode() {
        return this.f36395a.hashCode();
    }

    @Override // p304j$.util.InterfaceC8518M
    public final /* synthetic */ boolean tryAdvance(Object obj) {
        return this.f36395a.tryAdvance((Spliterator.OfInt) obj);
    }

    @Override // p304j$.util.Spliterator
    public final /* synthetic */ boolean tryAdvance(Consumer consumer) {
        return this.f36395a.tryAdvance((Consumer<? super Integer>) consumer);
    }

    @Override // p304j$.util.InterfaceC8512G
    public final /* synthetic */ boolean tryAdvance(IntConsumer intConsumer) {
        return this.f36395a.tryAdvance(intConsumer);
    }

    @Override // p304j$.util.InterfaceC8512G, p304j$.util.InterfaceC8518M, p304j$.util.Spliterator
    public final /* synthetic */ InterfaceC8512G trySplit() {
        return m14403a(this.f36395a.trySplit());
    }

    @Override // p304j$.util.InterfaceC8518M, p304j$.util.Spliterator
    public final /* synthetic */ InterfaceC8518M trySplit() {
        return C8516K.m14407a(this.f36395a.trySplit());
    }

    @Override // p304j$.util.Spliterator
    public final /* synthetic */ Spliterator trySplit() {
        return C8519N.m14409a(this.f36395a.trySplit());
    }
}
