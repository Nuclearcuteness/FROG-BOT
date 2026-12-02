package p304j$.util.function;

import java.util.function.BiConsumer;
import p304j$.util.Objects;
import p304j$.util.concurrent.C8555s;

/* renamed from: j$.util.function.BiConsumer$-CC, reason: invalid class name */
/* loaded from: classes2.dex */
public final /* synthetic */ class BiConsumer$CC {
    public static BiConsumer $default$andThen(BiConsumer biConsumer, BiConsumer biConsumer2) {
        Objects.requireNonNull(biConsumer2);
        return new C8555s(1, biConsumer, biConsumer2);
    }
}
