package p304j$.util.function;

import java.util.function.Consumer;
import p304j$.util.Objects;
import p304j$.util.concurrent.C8555s;

/* renamed from: j$.util.function.Consumer$-CC, reason: invalid class name */
/* loaded from: classes2.dex */
public final /* synthetic */ class Consumer$CC {
    public static Consumer $default$andThen(Consumer consumer, Consumer consumer2) {
        Objects.requireNonNull(consumer2);
        return new C8555s(3, consumer, consumer2);
    }
}
