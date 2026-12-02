package p394t1;

import android.view.animation.Interpolator;

/* renamed from: t1.X */
/* loaded from: classes.dex */
public abstract class AbstractC10927X {

    /* renamed from: a */
    public float f46530a;

    /* renamed from: b */
    public final Interpolator f46531b;

    /* renamed from: c */
    public final long f46532c;

    public AbstractC10927X(Interpolator interpolator, long j8) {
        this.f46531b = interpolator;
        this.f46532c = j8;
    }

    /* renamed from: a */
    public long mo17792a() {
        return this.f46532c;
    }

    /* renamed from: b */
    public float mo17793b() {
        Interpolator interpolator = this.f46531b;
        return interpolator != null ? interpolator.getInterpolation(this.f46530a) : this.f46530a;
    }

    /* renamed from: c */
    public void mo17794c(float f8) {
        this.f46530a = f8;
    }
}
