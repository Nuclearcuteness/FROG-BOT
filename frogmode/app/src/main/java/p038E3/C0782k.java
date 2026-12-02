package p038E3;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* renamed from: E3.k */
/* loaded from: classes3.dex */
public final class C0782k extends AnimatorListenerAdapter {

    /* renamed from: a */
    public boolean f2769a = false;

    /* renamed from: b */
    public final /* synthetic */ C0784m f2770b;

    public C0782k(C0784m c0784m) {
        this.f2770b = c0784m;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        this.f2769a = true;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        if (this.f2769a) {
            this.f2769a = false;
            return;
        }
        C0784m c0784m = this.f2770b;
        if (((Float) c0784m.f2801z.getAnimatedValue()).floatValue() == 0.0f) {
            c0784m.f2774A = 0;
            c0784m.m1787d(0);
        } else {
            c0784m.f2774A = 2;
            c0784m.f2794s.invalidate();
        }
    }
}
