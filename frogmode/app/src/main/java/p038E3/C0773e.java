package p038E3;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewPropertyAnimator;

/* renamed from: E3.e */
/* loaded from: classes3.dex */
public final class C0773e extends AnimatorListenerAdapter {

    /* renamed from: a */
    public final /* synthetic */ AbstractC0762X f2718a;

    /* renamed from: b */
    public final /* synthetic */ int f2719b;

    /* renamed from: c */
    public final /* synthetic */ View f2720c;

    /* renamed from: d */
    public final /* synthetic */ int f2721d;

    /* renamed from: e */
    public final /* synthetic */ ViewPropertyAnimator f2722e;

    /* renamed from: f */
    public final /* synthetic */ C0780i f2723f;

    public C0773e(C0780i c0780i, AbstractC0762X abstractC0762X, int i8, View view, int i9, ViewPropertyAnimator viewPropertyAnimator) {
        this.f2723f = c0780i;
        this.f2718a = abstractC0762X;
        this.f2719b = i8;
        this.f2720c = view;
        this.f2721d = i9;
        this.f2722e = viewPropertyAnimator;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        int i8 = this.f2719b;
        View view = this.f2720c;
        if (i8 != 0) {
            view.setTranslationX(0.0f);
        }
        if (this.f2721d != 0) {
            view.setTranslationY(0.0f);
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        this.f2722e.setListener(null);
        C0780i c0780i = this.f2723f;
        AbstractC0762X abstractC0762X = this.f2718a;
        c0780i.m1611c(abstractC0762X);
        c0780i.f2765p.remove(abstractC0762X);
        c0780i.m1780i();
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        this.f2723f.getClass();
    }
}
