package p394t1;

import android.view.WindowInsetsAnimation;

/* renamed from: t1.W */
/* loaded from: classes.dex */
public final class C10926W extends AbstractC10927X {

    /* renamed from: d */
    public final WindowInsetsAnimation f46529d;

    public C10926W(WindowInsetsAnimation windowInsetsAnimation) {
        super(null, 0L);
        this.f46529d = windowInsetsAnimation;
    }

    @Override // p394t1.AbstractC10927X
    /* renamed from: a */
    public final long mo17792a() {
        long durationMillis;
        durationMillis = this.f46529d.getDurationMillis();
        return durationMillis;
    }

    @Override // p394t1.AbstractC10927X
    /* renamed from: b */
    public final float mo17793b() {
        float interpolatedFraction;
        interpolatedFraction = this.f46529d.getInterpolatedFraction();
        return interpolatedFraction;
    }

    @Override // p394t1.AbstractC10927X
    /* renamed from: c */
    public final void mo17794c(float f8) {
        this.f46529d.setFraction(f8);
    }
}
