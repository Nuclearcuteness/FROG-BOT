package p038E3;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewPropertyAnimator;

/* renamed from: E3.f */
/* loaded from: classes3.dex */
public final class C0775f extends AnimatorListenerAdapter {

    /* renamed from: a */
    public final /* synthetic */ int f2730a;

    /* renamed from: b */
    public final /* synthetic */ C0777g f2731b;

    /* renamed from: c */
    public final /* synthetic */ ViewPropertyAnimator f2732c;

    /* renamed from: d */
    public final /* synthetic */ View f2733d;

    /* renamed from: e */
    public final /* synthetic */ C0780i f2734e;

    public /* synthetic */ C0775f(C0780i c0780i, C0777g c0777g, ViewPropertyAnimator viewPropertyAnimator, View view, int i8) {
        this.f2730a = i8;
        this.f2734e = c0780i;
        this.f2731b = c0777g;
        this.f2732c = viewPropertyAnimator;
        this.f2733d = view;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        switch (this.f2730a) {
            case 0:
                this.f2732c.setListener(null);
                View view = this.f2733d;
                view.setAlpha(1.0f);
                view.setTranslationX(0.0f);
                view.setTranslationY(0.0f);
                C0777g c0777g = this.f2731b;
                AbstractC0762X abstractC0762X = c0777g.f2740a;
                C0780i c0780i = this.f2734e;
                c0780i.m1611c(abstractC0762X);
                c0780i.f2767r.remove(c0777g.f2740a);
                c0780i.m1780i();
                break;
            default:
                this.f2732c.setListener(null);
                View view2 = this.f2733d;
                view2.setAlpha(1.0f);
                view2.setTranslationX(0.0f);
                view2.setTranslationY(0.0f);
                C0777g c0777g2 = this.f2731b;
                AbstractC0762X abstractC0762X2 = c0777g2.f2741b;
                C0780i c0780i2 = this.f2734e;
                c0780i2.m1611c(abstractC0762X2);
                c0780i2.f2767r.remove(c0777g2.f2741b);
                c0780i2.m1780i();
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        switch (this.f2730a) {
            case 0:
                AbstractC0762X abstractC0762X = this.f2731b.f2740a;
                this.f2734e.getClass();
                break;
            default:
                AbstractC0762X abstractC0762X2 = this.f2731b.f2741b;
                this.f2734e.getClass();
                break;
        }
    }
}
