package p071I1;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.ViewGroup;
import p195W6.AbstractC5444k;

/* renamed from: I1.g */
/* loaded from: classes3.dex */
public final class C1696g extends AnimatorListenerAdapter {

    /* renamed from: a */
    public final /* synthetic */ ViewGroup f5996a;

    /* renamed from: b */
    public final /* synthetic */ boolean f5997b;

    /* renamed from: c */
    public final /* synthetic */ C1697h f5998c;

    public C1696g(ViewGroup viewGroup, boolean z8, AbstractC1687Z abstractC1687Z, C1697h c1697h) {
        this.f5996a = viewGroup;
        this.f5997b = z8;
        this.f5998c = c1697h;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        AbstractC5444k.m9028h(animator, "anim");
        this.f5996a.endViewTransition(null);
        if (this.f5997b) {
            throw null;
        }
        C1695f c1695f = this.f5998c.f5999b;
        throw null;
    }
}
