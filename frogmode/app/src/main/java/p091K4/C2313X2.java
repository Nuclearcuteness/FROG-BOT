package p091K4;

import java.util.function.BiFunction;
import java.util.function.Function;
import p159S4.AbstractC4153h1;
import p159S4.C4150g1;
import p193W4.C5257D0;
import p193W4.C5409v0;
import p300i5.AbstractC7979T1;
import p300i5.C7970S1;
import p304j$.util.function.BiFunction$CC;

/* renamed from: K4.X2 */
/* loaded from: classes.dex */
public final /* synthetic */ class C2313X2 implements BiFunction {

    /* renamed from: a */
    public final /* synthetic */ int f8369a;

    public /* synthetic */ C2313X2(int i8) {
        this.f8369a = i8;
    }

    public final /* synthetic */ BiFunction andThen(Function function) {
        int i8 = this.f8369a;
        return BiFunction$CC.$default$andThen(this, function);
    }

    @Override // java.util.function.BiFunction
    public final Object apply(Object obj, Object obj2) {
        switch (this.f8369a) {
            case 0:
                C2326Y2 c2326y2 = C2326Y2.f8398u;
                return C2353a3.m4494s(obj, obj2);
            case 1:
                C4150g1 c4150g1 = C4150g1.f15407u;
                return AbstractC4153h1.m7339a(obj, obj2);
            case 2:
                C5409v0 c5409v0 = C5409v0.f22008u;
                return C5257D0.m8754a(obj, obj2);
            default:
                C7970S1 c7970s1 = C7970S1.f33308u;
                return AbstractC7979T1.m13621a(obj, obj2);
        }
    }
}
