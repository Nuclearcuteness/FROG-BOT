package p304j$.util;

import java.util.Comparator;
import java.util.function.Consumer;
import java.util.function.DoubleConsumer;
import p304j$.com.android.tools.p305r8.AbstractC8385a;

/* renamed from: j$.util.V */
/* loaded from: classes2.dex */
public final class C8526V extends AbstractC8385a implements InterfaceC8509D {
    @Override // p304j$.util.Spliterator
    public final /* synthetic */ void forEachRemaining(Consumer consumer) {
        AbstractC8385a.m14049j(this, consumer);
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
        return AbstractC8385a.m14016B(this, consumer);
    }

    @Override // p304j$.com.android.tools.p305r8.AbstractC8385a, p304j$.util.InterfaceC8509D, p304j$.util.InterfaceC8518M, p304j$.util.Spliterator
    public final /* bridge */ /* synthetic */ InterfaceC8509D trySplit() {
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

    @Override // p304j$.util.InterfaceC8509D
    public final boolean tryAdvance(DoubleConsumer doubleConsumer) {
        Objects.requireNonNull(doubleConsumer);
        return false;
    }

    @Override // p304j$.util.InterfaceC8509D
    public final void forEachRemaining(DoubleConsumer doubleConsumer) {
        Objects.requireNonNull(doubleConsumer);
    }
}
