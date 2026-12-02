package p071I1;

import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationSet;
import android.view.animation.Transformation;
import p394t1.ViewTreeObserverOnPreDrawListenerC10960p;

/* renamed from: I1.y */
/* loaded from: classes3.dex */
public final class RunnableC1714y extends AnimationSet implements Runnable {

    /* renamed from: m */
    public final ViewGroup f6097m;

    /* renamed from: n */
    public boolean f6098n;

    /* renamed from: o */
    public boolean f6099o;

    /* renamed from: p */
    public boolean f6100p;

    public RunnableC1714y(Animation animation, ViewGroup viewGroup) {
        super(false);
        this.f6100p = true;
        this.f6097m = viewGroup;
        addAnimation(animation);
        viewGroup.post(this);
    }

    @Override // android.view.animation.AnimationSet, android.view.animation.Animation
    public final boolean getTransformation(long j8, Transformation transformation) {
        this.f6100p = true;
        if (this.f6098n) {
            return !this.f6099o;
        }
        if (!super.getTransformation(j8, transformation)) {
            this.f6098n = true;
            ViewTreeObserverOnPreDrawListenerC10960p.m17879a(this.f6097m, this);
        }
        return true;
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean z8 = this.f6098n;
        ViewGroup viewGroup = this.f6097m;
        if (z8 || !this.f6100p) {
            viewGroup.endViewTransition(null);
            this.f6099o = true;
        } else {
            this.f6100p = false;
            viewGroup.post(this);
        }
    }

    @Override // android.view.animation.Animation
    public final boolean getTransformation(long j8, Transformation transformation, float f8) {
        this.f6100p = true;
        if (this.f6098n) {
            return !this.f6099o;
        }
        if (!super.getTransformation(j8, transformation, f8)) {
            this.f6098n = true;
            ViewTreeObserverOnPreDrawListenerC10960p.m17879a(this.f6097m, this);
        }
        return true;
    }
}
