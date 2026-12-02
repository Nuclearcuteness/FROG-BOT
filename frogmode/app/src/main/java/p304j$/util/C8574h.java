package p304j$.util;

import java.util.function.IntConsumer;
import p304j$.com.android.tools.p305r8.AbstractC8385a;

/* renamed from: j$.util.h */
/* loaded from: classes2.dex */
public final class C8574h implements IntConsumer {
    private long count;
    private long sum;
    private int min = Integer.MAX_VALUE;
    private int max = Integer.MIN_VALUE;

    public final /* synthetic */ IntConsumer andThen(IntConsumer intConsumer) {
        return AbstractC8385a.m14042c(this, intConsumer);
    }

    @Override // java.util.function.IntConsumer
    public final void accept(int i8) {
        this.count++;
        this.sum += i8;
        this.min = Math.min(this.min, i8);
        this.max = Math.max(this.max, i8);
    }

    /* renamed from: b */
    public final void m14461b(C8574h c8574h) {
        this.count += c8574h.count;
        this.sum += c8574h.sum;
        this.min = Math.min(this.min, c8574h.min);
        this.max = Math.max(this.max, c8574h.max);
    }

    public final String toString() {
        String simpleName = C8574h.class.getSimpleName();
        Long valueOf = Long.valueOf(this.count);
        Long valueOf2 = Long.valueOf(this.sum);
        Integer valueOf3 = Integer.valueOf(this.min);
        long j8 = this.count;
        return String.format("%s{count=%d, sum=%d, min=%d, average=%f, max=%d}", simpleName, valueOf, valueOf2, valueOf3, Double.valueOf(j8 > 0 ? this.sum / j8 : 0.0d), Integer.valueOf(this.max));
    }
}
