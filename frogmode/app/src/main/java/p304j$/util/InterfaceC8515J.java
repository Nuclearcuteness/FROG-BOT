package p304j$.util;

import java.util.function.LongConsumer;

/* renamed from: j$.util.J */
/* loaded from: classes2.dex */
public interface InterfaceC8515J extends InterfaceC8518M {
    void forEachRemaining(LongConsumer longConsumer);

    boolean tryAdvance(LongConsumer longConsumer);

    @Override // p304j$.util.InterfaceC8518M, p304j$.util.Spliterator
    InterfaceC8515J trySplit();
}
