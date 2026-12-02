package p304j$.util;

import java.util.Comparator;
import java.util.Spliterator;
import java.util.function.Consumer;

/* renamed from: j$.util.K */
/* loaded from: classes2.dex */
public final /* synthetic */ class C8516K implements InterfaceC8518M {

    /* renamed from: a */
    public final /* synthetic */ Spliterator.OfPrimitive f36399a;

    public /* synthetic */ C8516K(Spliterator.OfPrimitive ofPrimitive) {
        this.f36399a = ofPrimitive;
    }

    /* renamed from: a */
    public static /* synthetic */ InterfaceC8518M m14407a(Spliterator.OfPrimitive ofPrimitive) {
        if (ofPrimitive == null) {
            return null;
        }
        return ofPrimitive instanceof C8517L ? ((C8517L) ofPrimitive).f36400a : ofPrimitive instanceof Spliterator.OfDouble ? C8507B.m14398a((Spliterator.OfDouble) ofPrimitive) : ofPrimitive instanceof Spliterator.OfInt ? C8510E.m14403a((Spliterator.OfInt) ofPrimitive) : ofPrimitive instanceof Spliterator.OfLong ? C8513H.m14405a((Spliterator.OfLong) ofPrimitive) : new C8516K(ofPrimitive);
    }

    @Override // p304j$.util.Spliterator
    public final /* synthetic */ int characteristics() {
        return this.f36399a.characteristics();
    }

    public final /* synthetic */ boolean equals(Object obj) {
        Spliterator.OfPrimitive ofPrimitive = this.f36399a;
        if (obj instanceof C8516K) {
            obj = ((C8516K) obj).f36399a;
        }
        return ofPrimitive.equals(obj);
    }

    @Override // p304j$.util.Spliterator
    public final /* synthetic */ long estimateSize() {
        return this.f36399a.estimateSize();
    }

    @Override // p304j$.util.InterfaceC8518M
    public final /* synthetic */ void forEachRemaining(Object obj) {
        this.f36399a.forEachRemaining((Spliterator.OfPrimitive) obj);
    }

    @Override // p304j$.util.Spliterator
    public final /* synthetic */ void forEachRemaining(Consumer consumer) {
        this.f36399a.forEachRemaining(consumer);
    }

    @Override // p304j$.util.Spliterator
    public final /* synthetic */ Comparator getComparator() {
        return this.f36399a.getComparator();
    }

    @Override // p304j$.util.Spliterator
    public final /* synthetic */ long getExactSizeIfKnown() {
        return this.f36399a.getExactSizeIfKnown();
    }

    @Override // p304j$.util.Spliterator
    public final /* synthetic */ boolean hasCharacteristics(int i8) {
        return this.f36399a.hasCharacteristics(i8);
    }

    public final /* synthetic */ int hashCode() {
        return this.f36399a.hashCode();
    }

    @Override // p304j$.util.InterfaceC8518M
    public final /* synthetic */ boolean tryAdvance(Object obj) {
        return this.f36399a.tryAdvance((Spliterator.OfPrimitive) obj);
    }

    @Override // p304j$.util.Spliterator
    public final /* synthetic */ boolean tryAdvance(Consumer consumer) {
        return this.f36399a.tryAdvance(consumer);
    }

    @Override // p304j$.util.InterfaceC8518M, p304j$.util.Spliterator
    public final /* synthetic */ InterfaceC8518M trySplit() {
        return m14407a(this.f36399a.trySplit());
    }

    @Override // p304j$.util.Spliterator
    public final /* synthetic */ Spliterator trySplit() {
        return C8519N.m14409a(this.f36399a.trySplit());
    }
}
