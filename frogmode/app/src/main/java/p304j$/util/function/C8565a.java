package p304j$.util.function;

import java.util.Comparator;
import java.util.function.BiFunction;
import java.util.function.BinaryOperator;
import java.util.function.Function;

/* renamed from: j$.util.function.a */
/* loaded from: classes2.dex */
public final /* synthetic */ class C8565a implements BinaryOperator {

    /* renamed from: a */
    public final /* synthetic */ int f36534a;

    /* renamed from: b */
    public final /* synthetic */ Comparator f36535b;

    public /* synthetic */ C8565a(Comparator comparator, int i8) {
        this.f36534a = i8;
        this.f36535b = comparator;
    }

    public final /* synthetic */ BiFunction andThen(Function function) {
        switch (this.f36534a) {
        }
        return BiFunction$CC.$default$andThen(this, function);
    }

    @Override // java.util.function.BiFunction
    public final Object apply(Object obj, Object obj2) {
        switch (this.f36534a) {
            case 0:
                if (this.f36535b.compare(obj, obj2) < 0) {
                    break;
                }
                break;
            default:
                if (this.f36535b.compare(obj, obj2) > 0) {
                    break;
                }
                break;
        }
        return obj2;
    }
}
