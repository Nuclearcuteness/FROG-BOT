package p304j$.util.function;

import java.util.function.DoubleUnaryOperator;

/* renamed from: j$.util.function.c */
/* loaded from: classes2.dex */
public final /* synthetic */ class C8567c implements DoubleUnaryOperator {

    /* renamed from: a */
    public final /* synthetic */ int f36538a;

    /* renamed from: b */
    public final /* synthetic */ DoubleUnaryOperator f36539b;

    /* renamed from: c */
    public final /* synthetic */ DoubleUnaryOperator f36540c;

    public /* synthetic */ C8567c(DoubleUnaryOperator doubleUnaryOperator, DoubleUnaryOperator doubleUnaryOperator2, int i8) {
        this.f36538a = i8;
        this.f36539b = doubleUnaryOperator;
        this.f36540c = doubleUnaryOperator2;
    }

    public final /* synthetic */ DoubleUnaryOperator andThen(DoubleUnaryOperator doubleUnaryOperator) {
        switch (this.f36538a) {
        }
        return DoubleUnaryOperator$CC.$default$andThen(this, doubleUnaryOperator);
    }

    public final /* synthetic */ DoubleUnaryOperator compose(DoubleUnaryOperator doubleUnaryOperator) {
        switch (this.f36538a) {
        }
        return DoubleUnaryOperator$CC.$default$compose(this, doubleUnaryOperator);
    }

    @Override // java.util.function.DoubleUnaryOperator
    public final double applyAsDouble(double d8) {
        switch (this.f36538a) {
            case 0:
                return this.f36539b.applyAsDouble(this.f36540c.applyAsDouble(d8));
            default:
                return this.f36540c.applyAsDouble(this.f36539b.applyAsDouble(d8));
        }
    }
}
