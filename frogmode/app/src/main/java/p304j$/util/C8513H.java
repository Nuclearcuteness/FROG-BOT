package p304j$.util;

import java.util.Comparator;
import java.util.Spliterator;
import java.util.function.Consumer;
import java.util.function.LongConsumer;

/* renamed from: j$.util.H */
/* loaded from: classes2.dex */
public final /* synthetic */ class C8513H implements InterfaceC8515J {

    /* renamed from: a */
    public final /* synthetic */ Spliterator.OfLong f36397a;

    public /* synthetic */ C8513H(Spliterator.OfLong ofLong) {
        this.f36397a = ofLong;
    }

    /* renamed from: a */
    public static /* synthetic */ InterfaceC8515J m14405a(Spliterator.OfLong ofLong) {
        if (ofLong == null) {
            return null;
        }
        return ofLong instanceof C8514I ? ((C8514I) ofLong).f36398a : new C8513H(ofLong);
    }

    @Override // p304j$.util.Spliterator
    public final /* synthetic */ int characteristics() {
        return this.f36397a.characteristics();
    }

    public final /* synthetic */ boolean equals(Object obj) {
        Spliterator.OfLong ofLong = this.f36397a;
        if (obj instanceof C8513H) {
            obj = ((C8513H) obj).f36397a;
        }
        return ofLong.equals(obj);
    }

    @Override // p304j$.util.Spliterator
    public final /* synthetic */ long estimateSize() {
        return this.f36397a.estimateSize();
    }

    @Override // p304j$.util.InterfaceC8518M
    public final /* synthetic */ void forEachRemaining(Object obj) {
        this.f36397a.forEachRemaining((Spliterator.OfLong) obj);
    }

    @Override // p304j$.util.Spliterator
    public final /* synthetic */ void forEachRemaining(Consumer consumer) {
        this.f36397a.forEachRemaining((Consumer<? super Long>) consumer);
    }

    @Override // p304j$.util.InterfaceC8515J
    public final /* synthetic */ void forEachRemaining(LongConsumer longConsumer) {
        this.f36397a.forEachRemaining(longConsumer);
    }

    @Override // p304j$.util.Spliterator
    public final /* synthetic */ Comparator getComparator() {
        return this.f36397a.getComparator();
    }

    @Override // p304j$.util.Spliterator
    public final /* synthetic */ long getExactSizeIfKnown() {
        return this.f36397a.getExactSizeIfKnown();
    }

    @Override // p304j$.util.Spliterator
    public final /* synthetic */ boolean hasCharacteristics(int i8) {
        return this.f36397a.hasCharacteristics(i8);
    }

    public final /* synthetic */ int hashCode() {
        return this.f36397a.hashCode();
    }

    @Override // p304j$.util.InterfaceC8518M
    public final /* synthetic */ boolean tryAdvance(Object obj) {
        return this.f36397a.tryAdvance((Spliterator.OfLong) obj);
    }

    @Override // p304j$.util.Spliterator
    public final /* synthetic */ boolean tryAdvance(Consumer consumer) {
        return this.f36397a.tryAdvance((Consumer<? super Long>) consumer);
    }

    @Override // p304j$.util.InterfaceC8515J
    public final /* synthetic */ boolean tryAdvance(LongConsumer longConsumer) {
        return this.f36397a.tryAdvance(longConsumer);
    }

    @Override // p304j$.util.InterfaceC8515J, p304j$.util.InterfaceC8518M, p304j$.util.Spliterator
    public final /* synthetic */ InterfaceC8515J trySplit() {
        return m14405a(this.f36397a.trySplit());
    }

    @Override // p304j$.util.InterfaceC8518M, p304j$.util.Spliterator
    public final /* synthetic */ InterfaceC8518M trySplit() {
        return C8516K.m14407a(this.f36397a.trySplit());
    }

    @Override // p304j$.util.Spliterator
    public final /* synthetic */ Spliterator trySplit() {
        return C8519N.m14409a(this.f36397a.trySplit());
    }
}
