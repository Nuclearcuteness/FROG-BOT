package p304j$.util;

import java.util.function.DoubleConsumer;

/* renamed from: j$.util.D */
/* loaded from: classes2.dex */
public interface InterfaceC8509D extends InterfaceC8518M {
    void forEachRemaining(DoubleConsumer doubleConsumer);

    boolean tryAdvance(DoubleConsumer doubleConsumer);

    @Override // p304j$.util.InterfaceC8518M, p304j$.util.Spliterator
    InterfaceC8509D trySplit();
}
