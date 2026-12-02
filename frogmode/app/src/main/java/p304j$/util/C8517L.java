package p304j$.util;

import java.util.Comparator;
import java.util.Spliterator;
import java.util.function.Consumer;
import p304j$.util.Spliterator;

/* renamed from: j$.util.L */
/* loaded from: classes2.dex */
public final /* synthetic */ class C8517L implements Spliterator.OfPrimitive {

    /* renamed from: a */
    public final /* synthetic */ InterfaceC8518M f36400a;

    public /* synthetic */ C8517L(InterfaceC8518M interfaceC8518M) {
        this.f36400a = interfaceC8518M;
    }

    /* renamed from: a */
    public static /* synthetic */ Spliterator.OfPrimitive m14408a(InterfaceC8518M interfaceC8518M) {
        if (interfaceC8518M == null) {
            return null;
        }
        return interfaceC8518M instanceof C8516K ? ((C8516K) interfaceC8518M).f36399a : interfaceC8518M instanceof InterfaceC8509D ? C8508C.m14399a((InterfaceC8509D) interfaceC8518M) : interfaceC8518M instanceof InterfaceC8512G ? C8511F.m14404a((InterfaceC8512G) interfaceC8518M) : interfaceC8518M instanceof InterfaceC8515J ? C8514I.m14406a((InterfaceC8515J) interfaceC8518M) : new C8517L(interfaceC8518M);
    }

    @Override // java.util.Spliterator
    public final /* synthetic */ int characteristics() {
        return this.f36400a.characteristics();
    }

    public final /* synthetic */ boolean equals(Object obj) {
        InterfaceC8518M interfaceC8518M = this.f36400a;
        if (obj instanceof C8517L) {
            obj = ((C8517L) obj).f36400a;
        }
        return interfaceC8518M.equals(obj);
    }

    @Override // java.util.Spliterator
    public final /* synthetic */ long estimateSize() {
        return this.f36400a.estimateSize();
    }

    @Override // java.util.Spliterator.OfPrimitive
    public final /* synthetic */ void forEachRemaining(Object obj) {
        this.f36400a.forEachRemaining(obj);
    }

    @Override // java.util.Spliterator
    public final /* synthetic */ void forEachRemaining(Consumer consumer) {
        this.f36400a.forEachRemaining(consumer);
    }

    @Override // java.util.Spliterator
    public final /* synthetic */ Comparator getComparator() {
        return this.f36400a.getComparator();
    }

    @Override // java.util.Spliterator
    public final /* synthetic */ long getExactSizeIfKnown() {
        return this.f36400a.getExactSizeIfKnown();
    }

    @Override // java.util.Spliterator
    public final /* synthetic */ boolean hasCharacteristics(int i8) {
        return this.f36400a.hasCharacteristics(i8);
    }

    public final /* synthetic */ int hashCode() {
        return this.f36400a.hashCode();
    }

    @Override // java.util.Spliterator.OfPrimitive
    public final /* synthetic */ boolean tryAdvance(Object obj) {
        return this.f36400a.tryAdvance(obj);
    }

    @Override // java.util.Spliterator
    public final /* synthetic */ boolean tryAdvance(Consumer consumer) {
        return this.f36400a.tryAdvance(consumer);
    }

    @Override // java.util.Spliterator.OfPrimitive, java.util.Spliterator
    public final /* synthetic */ Spliterator.OfPrimitive trySplit() {
        return m14408a(this.f36400a.trySplit());
    }

    @Override // java.util.Spliterator.OfPrimitive, java.util.Spliterator
    public final /* synthetic */ Spliterator trySplit() {
        return Spliterator.Wrapper.convert(this.f36400a.trySplit());
    }
}
