package p038E3;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewPropertyAnimator;

/* renamed from: E3.d */
/* loaded from: classes3.dex */
public final class C0771d extends AnimatorListenerAdapter {

    /* renamed from: a */
    public final /* synthetic */ int f2703a = 1;

    /* renamed from: b */
    public final /* synthetic */ AbstractC0762X f2704b;

    /* renamed from: c */
    public final /* synthetic */ View f2705c;

    /* renamed from: d */
    public final /* synthetic */ ViewPropertyAnimator f2706d;

    /* renamed from: e */
    public final /* synthetic */ C0780i f2707e;

    public C0771d(C0780i c0780i, AbstractC0762X abstractC0762X, ViewPropertyAnimator viewPropertyAnimator, View view) {
        this.f2707e = c0780i;
        this.f2704b = abstractC0762X;
        this.f2706d = viewPropertyAnimator;
        this.f2705c = view;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator animator) {
        switch (this.f2703a) {
            case 1:
                this.f2705c.setAlpha(1.0f);
                break;
            default:
                super.onAnimationCancel(animator);
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        switch (this.f2703a) {
            case 0:
                this.f2706d.setListener(null);
                this.f2705c.setAlpha(1.0f);
                C0780i c0780i = this.f2707e;
                AbstractC0762X abstractC0762X = this.f2704b;
                c0780i.m1611c(abstractC0762X);
                c0780i.f2766q.remove(abstractC0762X);
                c0780i.m1780i();
                break;
            default:
                this.f2706d.setListener(null);
                C0780i c0780i2 = this.f2707e;
                AbstractC0762X abstractC0762X2 = this.f2704b;
                c0780i2.m1611c(abstractC0762X2);
                c0780i2.f2764o.remove(abstractC0762X2);
                c0780i2.m1780i();
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        switch (this.f2703a) {
            case 0:
                this.f2707e.getClass();
                break;
            default:
                this.f2707e.getClass();
                break;
        }
    }

    public C0771d(C0780i c0780i, AbstractC0762X abstractC0762X, View view, ViewPropertyAnimator viewPropertyAnimator) {
        this.f2707e = c0780i;
        this.f2704b = abstractC0762X;
        this.f2705c = view;
        this.f2706d = viewPropertyAnimator;
    }
}
