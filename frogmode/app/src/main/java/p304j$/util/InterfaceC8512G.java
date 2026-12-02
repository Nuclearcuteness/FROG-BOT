package p304j$.util;

import java.util.function.IntConsumer;

/* renamed from: j$.util.G */
/* loaded from: classes2.dex */
public interface InterfaceC8512G extends InterfaceC8518M {
    void forEachRemaining(IntConsumer intConsumer);

    boolean tryAdvance(IntConsumer intConsumer);

    @Override // p304j$.util.InterfaceC8518M, p304j$.util.Spliterator
    InterfaceC8512G trySplit();
}
