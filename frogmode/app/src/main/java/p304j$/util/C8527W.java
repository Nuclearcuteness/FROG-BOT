package p304j$.util;

import java.util.Comparator;
import java.util.function.Consumer;
import java.util.function.IntConsumer;
import p304j$.com.android.tools.p305r8.AbstractC8385a;

/* renamed from: j$.util.W */
/* loaded from: classes2.dex */
public final class C8527W extends AbstractC8385a implements InterfaceC8512G {
    @Override // p304j$.util.Spliterator
    public final /* synthetic */ void forEachRemaining(Consumer consumer) {
        AbstractC8385a.m14050k(this, consumer);
    }

    @Override // p304j$.util.Spliterator
    public final /* synthetic */ long getExactSizeIfKnown() {
        return AbstractC8385a.m14054o(this);
    }

    @Override // p304j$.util.Spliterator
    public final /* synthetic */ boolean hasCharacteristics(int i8) {
        return AbstractC8385a.m14056q(this, i8);
    }

    @Override // p304j$.util.Spliterator
    public final /* synthetic */ boolean tryAdvance(Consumer consumer) {
        return AbstractC8385a.m14017C(this, consumer);
    }

    @Override // p304j$.com.android.tools.p305r8.AbstractC8385a, p304j$.util.InterfaceC8509D, p304j$.util.InterfaceC8518M, p304j$.util.Spliterator
    public final /* bridge */ /* synthetic */ InterfaceC8512G trySplit() {
        return null;
    }

    @Override // p304j$.com.android.tools.p305r8.AbstractC8385a, p304j$.util.InterfaceC8509D, p304j$.util.InterfaceC8518M, p304j$.util.Spliterator
    public final /* bridge */ /* synthetic */ InterfaceC8518M trySplit() {
        return null;
    }

    @Override // p304j$.util.Spliterator
    public final Comparator getComparator() {
        throw new IllegalStateException();
    }

    @Override // p304j$.util.InterfaceC8512G
    public final boolean tryAdvance(IntConsumer intConsumer) {
        Objects.requireNonNull(intConsumer);
        return false;
    }

    @Override // p304j$.util.InterfaceC8512G
    public final void forEachRemaining(IntConsumer intConsumer) {
        Objects.requireNonNull(intConsumer);
    }
}
