package p304j$.util.function;

import java.util.function.BiFunction;
import java.util.function.Function;
import p304j$.util.Objects;
import p304j$.util.concurrent.C8555s;

/* renamed from: j$.util.function.BiFunction$-CC, reason: invalid class name */
/* loaded from: classes2.dex */
public final /* synthetic */ class BiFunction$CC {
    public static BiFunction $default$andThen(BiFunction biFunction, Function function) {
        Objects.requireNonNull(function);
        return new C8555s(biFunction, function);
    }
}
