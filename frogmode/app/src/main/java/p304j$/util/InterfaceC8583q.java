package p304j$.util;

import java.util.function.Consumer;
import java.util.function.DoubleConsumer;

/* renamed from: j$.util.q */
/* loaded from: classes2.dex */
public interface InterfaceC8583q extends InterfaceC8852z {
    @Override // java.util.Iterator, p304j$.util.InterfaceC8575i
    void forEachRemaining(Consumer consumer);

    void forEachRemaining(DoubleConsumer doubleConsumer);

    @Override // java.util.Iterator
    Double next();

    double nextDouble();
}
