package p304j$.util;

import java.util.Comparator;
import java.util.Spliterator;
import java.util.function.Consumer;
import p304j$.util.Spliterator;

/* renamed from: j$.util.N */
/* loaded from: classes2.dex */
public final /* synthetic */ class C8519N implements Spliterator {

    /* renamed from: a */
    public final /* synthetic */ Spliterator f36401a;

    public /* synthetic */ C8519N(Spliterator spliterator) {
        this.f36401a = spliterator;
    }

    /* renamed from: a */
    public static /* synthetic */ Spliterator m14409a(Spliterator spliterator) {
        if (spliterator == null) {
            return null;
        }
        return spliterator instanceof Spliterator.Wrapper ? Spliterator.this : spliterator instanceof Spliterator.OfPrimitive ? C8516K.m14407a((Spliterator.OfPrimitive) spliterator) : new C8519N(spliterator);
    }

    @Override // p304j$.util.Spliterator
    public final /* synthetic */ int characteristics() {
        return this.f36401a.characteristics();
    }

    public final /* synthetic */ boolean equals(Object obj) {
        java.util.Spliterator spliterator = this.f36401a;
        if (obj instanceof C8519N) {
            obj = ((C8519N) obj).f36401a;
        }
        return spliterator.equals(obj);
    }

    @Override // p304j$.util.Spliterator
    public final /* synthetic */ long estimateSize() {
        return this.f36401a.estimateSize();
    }

    @Override // p304j$.util.Spliterator
    public final /* synthetic */ void forEachRemaining(Consumer consumer) {
        this.f36401a.forEachRemaining(consumer);
    }

    @Override // p304j$.util.Spliterator
    public final /* synthetic */ Comparator getComparator() {
        return this.f36401a.getComparator();
    }

    @Override // p304j$.util.Spliterator
    public final /* synthetic */ long getExactSizeIfKnown() {
        return this.f36401a.getExactSizeIfKnown();
    }

    @Override // p304j$.util.Spliterator
    public final /* synthetic */ boolean hasCharacteristics(int i8) {
        return this.f36401a.hasCharacteristics(i8);
    }

    public final /* synthetic */ int hashCode() {
        return this.f36401a.hashCode();
    }

    @Override // p304j$.util.Spliterator
    public final /* synthetic */ boolean tryAdvance(Consumer consumer) {
        return this.f36401a.tryAdvance(consumer);
    }

    @Override // p304j$.util.Spliterator
    public final /* synthetic */ Spliterator trySplit() {
        return m14409a(this.f36401a.trySplit());
    }
}
