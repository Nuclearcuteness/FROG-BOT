package p038E3;

import android.animation.ValueAnimator;

/* renamed from: E3.l */
/* loaded from: classes3.dex */
public final class C0783l implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: a */
    public final /* synthetic */ C0784m f2771a;

    public C0783l(C0784m c0784m) {
        this.f2771a = c0784m;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        int floatValue = (int) (((Float) valueAnimator.getAnimatedValue()).floatValue() * 255.0f);
        C0784m c0784m = this.f2771a;
        c0784m.f2778c.setAlpha(floatValue);
        c0784m.f2779d.setAlpha(floatValue);
        c0784m.f2794s.invalidate();
    }
}
