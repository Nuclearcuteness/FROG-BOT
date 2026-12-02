package p304j$.util.stream;

import java.util.function.IntFunction;

/* renamed from: j$.util.stream.L3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class C8645L3 implements IntFunction {

    /* renamed from: a */
    public final /* synthetic */ int f36676a;

    @Override // java.util.function.IntFunction
    public final Object apply(int i8) {
        switch (this.f36676a) {
            case 0:
                return new Long[i8];
            case 1:
                return new Double[i8];
            default:
                return new Double[i8];
        }
    }
}
