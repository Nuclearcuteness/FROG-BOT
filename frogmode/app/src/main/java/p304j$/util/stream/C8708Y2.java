package p304j$.util.stream;

import java.util.function.DoubleConsumer;
import p304j$.com.android.tools.p305r8.AbstractC8385a;

/* renamed from: j$.util.stream.Y2 */
/* loaded from: classes2.dex */
public final class C8708Y2 extends AbstractC8725b3 implements DoubleConsumer {

    /* renamed from: c */
    public final double[] f36783c;

    public final /* synthetic */ DoubleConsumer andThen(DoubleConsumer doubleConsumer) {
        return AbstractC8385a.m14041b(this, doubleConsumer);
    }

    public C8708Y2(int i8) {
        this.f36783c = new double[i8];
    }

    @Override // p304j$.util.stream.AbstractC8725b3
    /* renamed from: b */
    public final void mo14555b(Object obj, long j8) {
        DoubleConsumer doubleConsumer = (DoubleConsumer) obj;
        for (int i8 = 0; i8 < j8; i8++) {
            doubleConsumer.accept(this.f36783c[i8]);
        }
    }

    @Override // java.util.function.DoubleConsumer
    public final void accept(double d8) {
        int i8 = this.f36812b;
        this.f36812b = i8 + 1;
        this.f36783c[i8] = d8;
    }
}
