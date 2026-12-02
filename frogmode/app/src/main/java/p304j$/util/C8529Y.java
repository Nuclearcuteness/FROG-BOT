package p304j$.util;

import java.util.Comparator;
import java.util.function.Consumer;
import p304j$.com.android.tools.p305r8.AbstractC8385a;

/* renamed from: j$.util.Y */
/* loaded from: classes2.dex */
public final class C8529Y extends AbstractC8385a implements Spliterator {
    @Override // p304j$.util.Spliterator
    public final /* synthetic */ long getExactSizeIfKnown() {
        return AbstractC8385a.m14054o(this);
    }

    @Override // p304j$.util.Spliterator
    public final /* synthetic */ boolean hasCharacteristics(int i8) {
        return AbstractC8385a.m14056q(this, i8);
    }

    @Override // p304j$.util.Spliterator
    public final Comparator getComparator() {
        throw new IllegalStateException();
    }

    @Override // p304j$.util.Spliterator
    public final boolean tryAdvance(Consumer consumer) {
        Objects.requireNonNull(consumer);
        return false;
    }

    @Override // p304j$.util.Spliterator
    public final void forEachRemaining(Consumer consumer) {
        Objects.requireNonNull(consumer);
    }
}
