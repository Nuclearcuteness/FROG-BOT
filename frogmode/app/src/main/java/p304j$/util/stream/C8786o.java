package p304j$.util.stream;

import java.util.function.BiConsumer;
import java.util.function.BiFunction;
import java.util.function.BinaryOperator;
import java.util.function.Function;
import p304j$.util.function.BiFunction$CC;

/* renamed from: j$.util.stream.o */
/* loaded from: classes2.dex */
public final /* synthetic */ class C8786o implements BinaryOperator {

    /* renamed from: a */
    public final /* synthetic */ int f36891a;

    /* renamed from: b */
    public final /* synthetic */ BiConsumer f36892b;

    public /* synthetic */ C8786o(BiConsumer biConsumer, int i8) {
        this.f36891a = i8;
        this.f36892b = biConsumer;
    }

    public final /* synthetic */ BiFunction andThen(Function function) {
        switch (this.f36891a) {
        }
        return BiFunction$CC.$default$andThen(this, function);
    }

    @Override // java.util.function.BiFunction
    public final Object apply(Object obj, Object obj2) {
        switch (this.f36891a) {
            case 0:
                this.f36892b.accept(obj, obj2);
                break;
            case 1:
                this.f36892b.accept(obj, obj2);
                break;
            default:
                this.f36892b.accept(obj, obj2);
                break;
        }
        return obj;
    }
}
