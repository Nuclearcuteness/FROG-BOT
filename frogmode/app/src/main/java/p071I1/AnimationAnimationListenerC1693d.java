package p071I1;

import android.util.Log;
import android.view.ViewGroup;
import android.view.animation.Animation;
import p003A2.RunnableC0045N;
import p195W6.AbstractC5444k;

/* renamed from: I1.d */
/* loaded from: classes3.dex */
public final class AnimationAnimationListenerC1693d implements Animation.AnimationListener {

    /* renamed from: a */
    public final /* synthetic */ ViewGroup f5990a;

    /* renamed from: b */
    public final /* synthetic */ C1694e f5991b;

    public AnimationAnimationListenerC1693d(AbstractC1687Z abstractC1687Z, ViewGroup viewGroup, C1694e c1694e) {
        this.f5990a = viewGroup;
        this.f5991b = c1694e;
    }

    @Override // android.view.animation.Animation.AnimationListener
    public final void onAnimationEnd(Animation animation) {
        AbstractC5444k.m9028h(animation, "animation");
        C1694e c1694e = this.f5991b;
        ViewGroup viewGroup = this.f5990a;
        viewGroup.post(new RunnableC0045N(viewGroup, 9, c1694e));
        if (AbstractC1675M.m3610J(2)) {
            Log.v("FragmentManager", "Animation from operation " + ((Object) null) + " has ended.");
        }
    }

    @Override // android.view.animation.Animation.AnimationListener
    public final void onAnimationRepeat(Animation animation) {
        AbstractC5444k.m9028h(animation, "animation");
    }

    @Override // android.view.animation.Animation.AnimationListener
    public final void onAnimationStart(Animation animation) {
        AbstractC5444k.m9028h(animation, "animation");
        if (AbstractC1675M.m3610J(2)) {
            Log.v("FragmentManager", "Animation from operation " + ((Object) null) + " has reached onAnimationStart.");
        }
    }
}
