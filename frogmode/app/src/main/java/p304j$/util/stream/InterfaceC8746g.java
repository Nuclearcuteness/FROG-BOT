package p304j$.util.stream;

import java.util.Iterator;
import p304j$.util.Spliterator;

/* renamed from: j$.util.stream.g */
/* loaded from: classes2.dex */
public interface InterfaceC8746g extends AutoCloseable {
    boolean isParallel();

    Iterator iterator();

    InterfaceC8746g onClose(Runnable runnable);

    InterfaceC8746g parallel();

    InterfaceC8746g sequential();

    Spliterator spliterator();

    InterfaceC8746g unordered();
}
