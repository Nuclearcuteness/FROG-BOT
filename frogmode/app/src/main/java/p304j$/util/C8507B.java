package p304j$.util;

import java.util.Comparator;
import java.util.Spliterator;
import java.util.function.Consumer;
import java.util.function.DoubleConsumer;

/* renamed from: j$.util.B */
/* loaded from: classes2.dex */
public final /* synthetic */ class C8507B implements InterfaceC8509D {

    /* renamed from: a */
    public final /* synthetic */ Spliterator.OfDouble f36388a;

    public /* synthetic */ C8507B(Spliterator.OfDouble ofDouble) {
        this.f36388a = ofDouble;
    }

    /* renamed from: a */
    public static /* synthetic */ InterfaceC8509D m14398a(Spliterator.OfDouble ofDouble) {
        if (ofDouble == null) {
            return null;
        }
        return ofDouble instanceof C8508C ? ((C8508C) ofDouble).f36389a : new C8507B(ofDouble);
    }

    @Override // p304j$.util.Spliterator
    public final /* synthetic */ int characteristics() {
        return this.f36388a.characteristics();
    }

    public final /* synthetic */ boolean equals(Object obj) {
        Spliterator.OfDouble ofDouble = this.f36388a;
        if (obj instanceof C8507B) {
            obj = ((C8507B) obj).f36388a;
        }
        return ofDouble.equals(obj);
    }

    @Override // p304j$.util.Spliterator
    public final /* synthetic */ long estimateSize() {
        return this.f36388a.estimateSize();
    }

    @Override // p304j$.util.InterfaceC8518M
    public final /* synthetic */ void forEachRemaining(Object obj) {
        this.f36388a.forEachRemaining((Spliterator.OfDouble) obj);
    }

    @Override // p304j$.util.Spliterator
    public final /* synthetic */ void forEachRemaining(Consumer consumer) {
        this.f36388a.forEachRemaining((Consumer<? super Double>) consumer);
    }

    @Override // p304j$.util.InterfaceC8509D
    public final /* synthetic */ void forEachRemaining(DoubleConsumer doubleConsumer) {
        this.f36388a.forEachRemaining(doubleConsumer);
    }

    @Override // p304j$.util.Spliterator
    public final /* synthetic */ Comparator getComparator() {
        return this.f36388a.getComparator();
    }

    @Override // p304j$.util.Spliterator
    public final /* synthetic */ long getExactSizeIfKnown() {
        return this.f36388a.getExactSizeIfKnown();
    }

    @Override // p304j$.util.Spliterator
    public final /* synthetic */ boolean hasCharacteristics(int i8) {
        return this.f36388a.hasCharacteristics(i8);
    }

    public final /* synthetic */ int hashCode() {
        return this.f36388a.hashCode();
    }

    @Override // p304j$.util.InterfaceC8518M
    public final /* synthetic */ boolean tryAdvance(Object obj) {
        return this.f36388a.tryAdvance((Spliterator.OfDouble) obj);
    }

    @Override // p304j$.util.Spliterator
    public final /* synthetic */ boolean tryAdvance(Consumer consumer) {
        return this.f36388a.tryAdvance((Consumer<? super Double>) consumer);
    }

    @Override // p304j$.util.InterfaceC8509D
    public final /* synthetic */ boolean tryAdvance(DoubleConsumer doubleConsumer) {
        return this.f36388a.tryAdvance(doubleConsumer);
    }

    @Override // p304j$.util.InterfaceC8509D, p304j$.util.InterfaceC8518M, p304j$.util.Spliterator
    public final /* synthetic */ InterfaceC8509D trySplit() {
        return m14398a(this.f36388a.trySplit());
    }

    @Override // p304j$.util.InterfaceC8518M, p304j$.util.Spliterator
    public final /* synthetic */ InterfaceC8518M trySplit() {
        return C8516K.m14407a(this.f36388a.trySplit());
    }

    @Override // p304j$.util.Spliterator
    public final /* synthetic */ Spliterator trySplit() {
        return C8519N.m14409a(this.f36388a.trySplit());
    }
}
