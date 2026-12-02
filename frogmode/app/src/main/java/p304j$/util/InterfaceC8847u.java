package p304j$.util;

import java.util.function.Consumer;
import java.util.function.IntConsumer;

/* renamed from: j$.util.u */
/* loaded from: classes2.dex */
public interface InterfaceC8847u extends InterfaceC8852z {
    @Override // java.util.Iterator, p304j$.util.InterfaceC8575i
    void forEachRemaining(Consumer consumer);

    void forEachRemaining(IntConsumer intConsumer);

    @Override // java.util.Iterator
    Integer next();

    int nextInt();
}
