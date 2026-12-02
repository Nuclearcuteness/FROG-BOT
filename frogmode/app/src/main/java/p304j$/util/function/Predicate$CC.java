package p304j$.util.function;

import java.util.function.Predicate;
import p304j$.util.Objects;

/* renamed from: j$.util.function.Predicate$-CC, reason: invalid class name */
/* loaded from: classes2.dex */
public final /* synthetic */ class Predicate$CC {
    public static Predicate $default$and(Predicate predicate, Predicate predicate2) {
        Objects.requireNonNull(predicate2);
        return new C8571g(predicate, predicate2, 0);
    }

    public static Predicate $default$negate(Predicate predicate) {
        return new C8572h(predicate, 0);
    }

    public static Predicate $default$or(Predicate predicate, Predicate predicate2) {
        Objects.requireNonNull(predicate2);
        return new C8571g(predicate, predicate2, 1);
    }
}
