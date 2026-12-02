package p304j$.util.stream;

import java.util.function.LongConsumer;
import p304j$.com.android.tools.p305r8.AbstractC8385a;

/* renamed from: j$.util.stream.a3 */
/* loaded from: classes2.dex */
public final class C8719a3 extends AbstractC8725b3 implements LongConsumer {

    /* renamed from: c */
    public final long[] f36806c;

    public final /* synthetic */ LongConsumer andThen(LongConsumer longConsumer) {
        return AbstractC8385a.m14043d(this, longConsumer);
    }

    public C8719a3(int i8) {
        this.f36806c = new long[i8];
    }

    @Override // p304j$.util.stream.AbstractC8725b3
    /* renamed from: b */
    public final void mo14555b(Object obj, long j8) {
        LongConsumer longConsumer = (LongConsumer) obj;
        for (int i8 = 0; i8 < j8; i8++) {
            longConsumer.accept(this.f36806c[i8]);
        }
    }

    @Override // java.util.function.LongConsumer
    public final void accept(long j8) {
        int i8 = this.f36812b;
        this.f36812b = i8 + 1;
        this.f36806c[i8] = j8;
    }
}
