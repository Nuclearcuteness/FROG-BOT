package p419w3;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.ActionBarOverlayLayout;

/* renamed from: w3.v */
/* loaded from: classes3.dex */
public final class C11763v extends AnimatorListenerAdapter {

    /* renamed from: a */
    public final /* synthetic */ int f49860a;

    /* renamed from: b */
    public final /* synthetic */ Object f49861b;

    public /* synthetic */ C11763v(int i8, Object obj) {
        this.f49860a = i8;
        this.f49861b = obj;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator animator) {
        switch (this.f49860a) {
            case 6:
                ActionBarOverlayLayout actionBarOverlayLayout = (ActionBarOverlayLayout) this.f49861b;
                actionBarOverlayLayout.f24196I = null;
                actionBarOverlayLayout.f24211v = false;
                break;
            default:
                super.onAnimationCancel(animator);
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
        switch (this.f49860a) {
            case 0:
                C11765x c11765x = (C11765x) this.f49861b;
                View view = c11765x.f49869b;
                if (view != null) {
                    view.setVisibility(4);
                }
                ViewGroup viewGroup = c11765x.f49870c;
                if (viewGroup != null) {
                    viewGroup.setVisibility(4);
                }
                ViewGroup viewGroup2 = c11765x.f49872e;
                if (viewGroup2 != null) {
                    viewGroup2.setVisibility(4);
                    break;
                }
                break;
            case 1:
            default:
                super.onAnimationEnd(animator);
                break;
            case 2:
                ((C11765x) this.f49861b).m19009i(0);
                break;
            case 3:
                ((C11765x) this.f49861b).m19009i(0);
                break;
            case 4:
                ViewGroup viewGroup3 = ((C11765x) this.f49861b).f49873f;
                if (viewGroup3 != null) {
                    viewGroup3.setVisibility(4);
                    break;
                }
                break;
            case 5:
                ViewGroup viewGroup4 = ((C11765x) this.f49861b).f49875h;
                if (viewGroup4 != null) {
                    viewGroup4.setVisibility(4);
                    break;
                }
                break;
            case 6:
                ActionBarOverlayLayout actionBarOverlayLayout = (ActionBarOverlayLayout) this.f49861b;
                actionBarOverlayLayout.f24196I = null;
                actionBarOverlayLayout.f24211v = false;
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animator) {
        Object obj = this.f49861b;
        switch (this.f49860a) {
            case 0:
                C11765x c11765x = (C11765x) obj;
                View view = c11765x.f49877j;
                if ((view instanceof C11746e) && !c11765x.f49865A) {
                    C11746e c11746e = (C11746e) view;
                    ValueAnimator valueAnimator = c11746e.f49719Q;
                    if (valueAnimator.isStarted()) {
                        valueAnimator.cancel();
                    }
                    valueAnimator.setFloatValues(c11746e.f49720R, 0.0f);
                    valueAnimator.setDuration(250L);
                    valueAnimator.start();
                    break;
                }
                break;
            case 1:
                C11765x c11765x2 = (C11765x) obj;
                View view2 = c11765x2.f49869b;
                if (view2 != null) {
                    view2.setVisibility(0);
                }
                ViewGroup viewGroup = c11765x2.f49870c;
                if (viewGroup != null) {
                    viewGroup.setVisibility(0);
                }
                ViewGroup viewGroup2 = c11765x2.f49872e;
                if (viewGroup2 != null) {
                    viewGroup2.setVisibility(c11765x2.f49865A ? 0 : 4);
                }
                View view3 = c11765x2.f49877j;
                if ((view3 instanceof C11746e) && !c11765x2.f49865A) {
                    C11746e c11746e2 = (C11746e) view3;
                    ValueAnimator valueAnimator2 = c11746e2.f49719Q;
                    if (valueAnimator2.isStarted()) {
                        valueAnimator2.cancel();
                    }
                    c11746e2.f49721S = false;
                    valueAnimator2.setFloatValues(c11746e2.f49720R, 1.0f);
                    valueAnimator2.setDuration(250L);
                    valueAnimator2.start();
                    break;
                }
                break;
            case 2:
                ((C11765x) obj).m19009i(4);
                break;
            case 3:
                ((C11765x) obj).m19009i(4);
                break;
            case 4:
                C11765x c11765x3 = (C11765x) obj;
                ViewGroup viewGroup3 = c11765x3.f49875h;
                if (viewGroup3 != null) {
                    viewGroup3.setVisibility(0);
                    c11765x3.f49875h.setTranslationX(r9.getWidth());
                    ViewGroup viewGroup4 = c11765x3.f49875h;
                    viewGroup4.scrollTo(viewGroup4.getWidth(), 0);
                    break;
                }
                break;
            case 5:
                ViewGroup viewGroup5 = ((C11765x) obj).f49873f;
                if (viewGroup5 != null) {
                    viewGroup5.setVisibility(0);
                    break;
                }
                break;
            default:
                super.onAnimationStart(animator);
                break;
        }
    }
}
