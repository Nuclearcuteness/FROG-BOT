package p091K4;

import java.util.function.Function;
import p125O4.C3312P1;
import p125O4.C3323S1;
import p187V7.AbstractC5065q;
import p304j$.util.function.Function$CC;
import p320k5.C9124O3;
import p320k5.C9256c8;
import p320k5.C9443w5;

/* renamed from: K4.G3 */
/* loaded from: classes.dex */
public final /* synthetic */ class C2081G3 implements Function {

    /* renamed from: a */
    public final /* synthetic */ int f7568a;

    /* renamed from: b */
    public final /* synthetic */ Object f7569b;

    public /* synthetic */ C2081G3(int i8, Object obj) {
        this.f7568a = i8;
        this.f7569b = obj;
    }

    @Override // java.util.function.Function
    /* renamed from: andThen */
    public final /* synthetic */ Function mo19803andThen(Function function) {
        int i8 = this.f7568a;
        return Function$CC.$default$andThen(this, function);
    }

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        switch (this.f7568a) {
            case 0:
                return C2207P3.m4354t((C2067F3) this.f7569b, obj);
            case 1:
                return C2207P3.m4353s((C2095H3) this.f7569b, obj);
            case 2:
                return C2399d7.m4589a((C2394d2) this.f7569b, obj);
            case 3:
                return C3323S1.m5889a((C3312P1) this.f7569b, obj);
            case 4:
                return ((Class) this.f7569b).cast((AbstractC5065q) obj);
            case 5:
                return C9443w5.m15661a((C9124O3) this.f7569b, obj);
            case 6:
                return C9256c8.m15395b((C9124O3) this.f7569b, obj);
            default:
                return C9256c8.m15394a((C9124O3) this.f7569b, obj);
        }
    }

    public final /* synthetic */ Function compose(Function function) {
        int i8 = this.f7568a;
        return Function$CC.$default$compose(this, function);
    }
}
