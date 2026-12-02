package p304j$.util.stream;

import p304j$.util.Objects;
import p304j$.util.Spliterator;

/* loaded from: classes2.dex */
public final class StreamSupport {
    public static <T> Stream<T> stream(Spliterator<T> spliterator, boolean z8) {
        Objects.requireNonNull(spliterator);
        return new C8702X1(spliterator, EnumC8693V2.m14543s(spliterator), z8);
    }
}
