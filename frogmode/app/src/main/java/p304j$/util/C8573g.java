package p304j$.util;

import java.util.function.DoubleConsumer;
import p304j$.com.android.tools.p305r8.AbstractC8385a;

/* renamed from: j$.util.g */
/* loaded from: classes2.dex */
public final class C8573g implements DoubleConsumer {

    /* renamed from: a */
    public double f36553a;

    /* renamed from: b */
    public double f36554b;
    private long count;
    private double sum;
    private double min = Double.POSITIVE_INFINITY;
    private double max = Double.NEGATIVE_INFINITY;

    public final /* synthetic */ DoubleConsumer andThen(DoubleConsumer doubleConsumer) {
        return AbstractC8385a.m14041b(this, doubleConsumer);
    }

    @Override // java.util.function.DoubleConsumer
    public final void accept(double d8) {
        this.count++;
        this.f36554b += d8;
        m14460c(d8);
        this.min = Math.min(this.min, d8);
        this.max = Math.max(this.max, d8);
    }

    /* renamed from: b */
    public final void m14459b(C8573g c8573g) {
        this.count += c8573g.count;
        this.f36554b += c8573g.f36554b;
        m14460c(c8573g.sum);
        m14460c(c8573g.f36553a);
        this.min = Math.min(this.min, c8573g.min);
        this.max = Math.max(this.max, c8573g.max);
    }

    /* renamed from: c */
    public final void m14460c(double d8) {
        double d9 = d8 - this.f36553a;
        double d10 = this.sum;
        double d11 = d10 + d9;
        this.f36553a = (d11 - d10) - d9;
        this.sum = d11;
    }

    public final String toString() {
        double d8;
        String simpleName = C8573g.class.getSimpleName();
        Long valueOf = Long.valueOf(this.count);
        double d9 = this.sum + this.f36553a;
        if (Double.isNaN(d9) && Double.isInfinite(this.f36554b)) {
            d9 = this.f36554b;
        }
        Double valueOf2 = Double.valueOf(d9);
        Double valueOf3 = Double.valueOf(this.min);
        if (this.count > 0) {
            double d10 = this.sum + this.f36553a;
            if (Double.isNaN(d10) && Double.isInfinite(this.f36554b)) {
                d10 = this.f36554b;
            }
            d8 = d10 / this.count;
        } else {
            d8 = 0.0d;
        }
        return String.format("%s{count=%d, sum=%f, min=%f, average=%f, max=%f}", simpleName, valueOf, valueOf2, valueOf3, Double.valueOf(d8), Double.valueOf(this.max));
    }
}
