package p304j$.util;

import java.util.function.IntConsumer;
import java.util.function.LongConsumer;
import p304j$.com.android.tools.p305r8.AbstractC8385a;

/* renamed from: j$.util.j */
/* loaded from: classes2.dex */
public final class C8576j implements LongConsumer, IntConsumer {
    private long count;
    private long sum;
    private long min = Long.MAX_VALUE;
    private long max = Long.MIN_VALUE;

    public final /* synthetic */ IntConsumer andThen(IntConsumer intConsumer) {
        return AbstractC8385a.m14042c(this, intConsumer);
    }

    public final /* synthetic */ LongConsumer andThen(LongConsumer longConsumer) {
        return AbstractC8385a.m14043d(this, longConsumer);
    }

    @Override // java.util.function.IntConsumer
    public final void accept(int i8) {
        accept(i8);
    }

    @Override // java.util.function.LongConsumer
    public final void accept(long j8) {
        this.count++;
        this.sum += j8;
        this.min = Math.min(this.min, j8);
        this.max = Math.max(this.max, j8);
    }

    /* renamed from: b */
    public final void m14462b(C8576j c8576j) {
        this.count += c8576j.count;
        this.sum += c8576j.sum;
        this.min = Math.min(this.min, c8576j.min);
        this.max = Math.max(this.max, c8576j.max);
    }

    public final String toString() {
        String simpleName = C8576j.class.getSimpleName();
        Long valueOf = Long.valueOf(this.count);
        Long valueOf2 = Long.valueOf(this.sum);
        Long valueOf3 = Long.valueOf(this.min);
        long j8 = this.count;
        return String.format("%s{count=%d, sum=%d, min=%d, average=%f, max=%d}", simpleName, valueOf, valueOf2, valueOf3, Double.valueOf(j8 > 0 ? this.sum / j8 : 0.0d), Long.valueOf(this.max));
    }
}
