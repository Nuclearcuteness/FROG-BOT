package p304j$.util;

import java.util.function.Consumer;
import java.util.function.LongConsumer;

/* renamed from: j$.util.y */
/* loaded from: classes2.dex */
public interface InterfaceC8851y extends InterfaceC8852z {
    @Override // java.util.Iterator, p304j$.util.InterfaceC8575i
    void forEachRemaining(Consumer consumer);

    void forEachRemaining(LongConsumer longConsumer);

    @Override // java.util.Iterator
    Long next();

    long nextLong();
}
