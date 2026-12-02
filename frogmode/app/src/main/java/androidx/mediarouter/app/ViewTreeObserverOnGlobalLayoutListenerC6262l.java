package androidx.mediarouter.app;

import android.graphics.Rect;
import android.graphics.drawable.BitmapDrawable;
import android.view.View;
import android.view.ViewTreeObserver;
import android.view.animation.AlphaAnimation;
import android.view.animation.AnimationSet;
import android.view.animation.TranslateAnimation;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import p403u3.C11272S;
import p436y3.C12066A;

/* renamed from: androidx.mediarouter.app.l */
/* loaded from: classes3.dex */
public final class ViewTreeObserverOnGlobalLayoutListenerC6262l implements ViewTreeObserver.OnGlobalLayoutListener {

    /* renamed from: m */
    public final /* synthetic */ HashMap f25153m;

    /* renamed from: n */
    public final /* synthetic */ HashMap f25154n;

    /* renamed from: o */
    public final /* synthetic */ DialogC6269s f25155o;

    public ViewTreeObserverOnGlobalLayoutListenerC6262l(DialogC6269s dialogC6269s, HashMap hashMap, HashMap hashMap2) {
        this.f25155o = dialogC6269s;
        this.f25153m = hashMap;
        this.f25154n = hashMap2;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        HashMap hashMap;
        HashMap hashMap2;
        C6248O c6248o;
        C12066A c12066a;
        DialogC6269s dialogC6269s = this.f25155o;
        dialogC6269s.f25192Q.getViewTreeObserver().removeGlobalOnLayoutListener(this);
        HashSet hashSet = dialogC6269s.f25195T;
        if (hashSet == null || dialogC6269s.f25196U == null) {
            return;
        }
        int size = hashSet.size() - dialogC6269s.f25196U.size();
        AnimationAnimationListenerC6263m animationAnimationListenerC6263m = new AnimationAnimationListenerC6263m(0, dialogC6269s);
        int firstVisiblePosition = dialogC6269s.f25192Q.getFirstVisiblePosition();
        int i8 = 0;
        boolean z8 = false;
        while (true) {
            int childCount = dialogC6269s.f25192Q.getChildCount();
            hashMap = this.f25153m;
            hashMap2 = this.f25154n;
            if (i8 >= childCount) {
                break;
            }
            View childAt = dialogC6269s.f25192Q.getChildAt(i8);
            C12066A c12066a2 = (C12066A) dialogC6269s.f25193R.getItem(firstVisiblePosition + i8);
            Rect rect = (Rect) hashMap.get(c12066a2);
            int top = childAt.getTop();
            int i9 = rect != null ? rect.top : (dialogC6269s.f25202a0 * size) + top;
            AnimationSet animationSet = new AnimationSet(true);
            HashSet hashSet2 = dialogC6269s.f25195T;
            if (hashSet2 == null || !hashSet2.contains(c12066a2)) {
                c12066a = c12066a2;
            } else {
                AlphaAnimation alphaAnimation = new AlphaAnimation(0.0f, 0.0f);
                c12066a = c12066a2;
                alphaAnimation.setDuration(dialogC6269s.f25225u0);
                animationSet.addAnimation(alphaAnimation);
                i9 = top;
            }
            TranslateAnimation translateAnimation = new TranslateAnimation(0.0f, 0.0f, i9 - top, 0.0f);
            translateAnimation.setDuration(dialogC6269s.f25223t0);
            animationSet.addAnimation(translateAnimation);
            animationSet.setFillAfter(true);
            animationSet.setFillEnabled(true);
            animationSet.setInterpolator(dialogC6269s.f25229w0);
            if (!z8) {
                animationSet.setAnimationListener(animationAnimationListenerC6263m);
                z8 = true;
            }
            childAt.clearAnimation();
            childAt.startAnimation(animationSet);
            C12066A c12066a3 = c12066a;
            hashMap.remove(c12066a3);
            hashMap2.remove(c12066a3);
            i8++;
        }
        for (Map.Entry entry : hashMap2.entrySet()) {
            C12066A c12066a4 = (C12066A) entry.getKey();
            BitmapDrawable bitmapDrawable = (BitmapDrawable) entry.getValue();
            Rect rect2 = (Rect) hashMap.get(c12066a4);
            if (dialogC6269s.f25196U.contains(c12066a4)) {
                c6248o = new C6248O(bitmapDrawable, rect2);
                c6248o.f25088h = 0.0f;
                c6248o.f25085e = dialogC6269s.f25227v0;
                c6248o.f25084d = dialogC6269s.f25229w0;
            } else {
                int i10 = dialogC6269s.f25202a0 * size;
                C6248O c6248o2 = new C6248O(bitmapDrawable, rect2);
                c6248o2.f25087g = i10;
                c6248o2.f25085e = dialogC6269s.f25223t0;
                c6248o2.f25084d = dialogC6269s.f25229w0;
                c6248o2.f25092l = new C11272S(dialogC6269s, false, c12066a4, 23);
                dialogC6269s.f25197V.add(c12066a4);
                c6248o = c6248o2;
            }
            dialogC6269s.f25192Q.f25093m.add(c6248o);
        }
    }
}
