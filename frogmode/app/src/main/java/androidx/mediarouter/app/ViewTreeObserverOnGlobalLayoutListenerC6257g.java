package androidx.mediarouter.app;

import android.view.View;
import android.view.ViewTreeObserver;
import android.view.animation.AlphaAnimation;
import java.util.HashSet;
import p436y3.C12066A;

/* renamed from: androidx.mediarouter.app.g */
/* loaded from: classes3.dex */
public final class ViewTreeObserverOnGlobalLayoutListenerC6257g implements ViewTreeObserver.OnGlobalLayoutListener {

    /* renamed from: m */
    public final /* synthetic */ DialogC6269s f25144m;

    public ViewTreeObserverOnGlobalLayoutListenerC6257g(DialogC6269s dialogC6269s) {
        this.f25144m = dialogC6269s;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        DialogC6269s dialogC6269s = this.f25144m;
        dialogC6269s.f25192Q.getViewTreeObserver().removeGlobalOnLayoutListener(this);
        HashSet hashSet = dialogC6269s.f25195T;
        if (hashSet == null || hashSet.size() == 0) {
            dialogC6269s.m10673m(true);
            return;
        }
        AnimationAnimationListenerC6263m animationAnimationListenerC6263m = new AnimationAnimationListenerC6263m(1, dialogC6269s);
        int firstVisiblePosition = dialogC6269s.f25192Q.getFirstVisiblePosition();
        boolean z8 = false;
        for (int i8 = 0; i8 < dialogC6269s.f25192Q.getChildCount(); i8++) {
            View childAt = dialogC6269s.f25192Q.getChildAt(i8);
            if (dialogC6269s.f25195T.contains((C12066A) dialogC6269s.f25193R.getItem(firstVisiblePosition + i8))) {
                AlphaAnimation alphaAnimation = new AlphaAnimation(0.0f, 1.0f);
                alphaAnimation.setDuration(dialogC6269s.f25225u0);
                alphaAnimation.setFillEnabled(true);
                alphaAnimation.setFillAfter(true);
                if (!z8) {
                    alphaAnimation.setAnimationListener(animationAnimationListenerC6263m);
                    z8 = true;
                }
                childAt.clearAnimation();
                childAt.startAnimation(alphaAnimation);
            }
        }
    }
}
