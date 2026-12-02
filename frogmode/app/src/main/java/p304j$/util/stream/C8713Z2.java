package p304j$.util.stream;

import java.util.function.IntConsumer;
import p304j$.com.android.tools.p305r8.AbstractC8385a;

/* renamed from: j$.util.stream.Z2 */
/* loaded from: classes2.dex */
public final class C8713Z2 extends AbstractC8725b3 implements IntConsumer {

    /* renamed from: c */
    public final int[] f36787c;

    public final /* synthetic */ IntConsumer andThen(IntConsumer intConsumer) {
        return AbstractC8385a.m14042c(this, intConsumer);
    }

    public C8713Z2(int i8) {
        this.f36787c = new int[i8];
    }

    @Override // p304j$.util.stream.AbstractC8725b3
    /* renamed from: b */
    public final void mo14555b(Object obj, long j8) {
        IntConsumer intConsumer = (IntConsumer) obj;
        for (int i8 = 0; i8 < j8; i8++) {
            intConsumer.accept(this.f36787c[i8]);
        }
    }

    @Override // java.util.function.IntConsumer
    public final void accept(int i8) {
        int i9 = this.f36812b;
        this.f36812b = i9 + 1;
        this.f36787c[i9] = i8;
    }
}
