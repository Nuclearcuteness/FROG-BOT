package p394t1;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;

/* renamed from: t1.O */
/* loaded from: classes3.dex */
public final class C10919O extends AnimatorListenerAdapter {

    /* renamed from: a */
    public final /* synthetic */ int f46512a;

    /* renamed from: b */
    public final /* synthetic */ View f46513b;

    /* renamed from: c */
    public final /* synthetic */ Object f46514c;

    public /* synthetic */ C10919O(Object obj, View view, int i8) {
        this.f46512a = i8;
        this.f46514c = obj;
        this.f46513b = view;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator animator) {
        switch (this.f46512a) {
            case 0:
                ((InterfaceC10921Q) this.f46514c).mo1265b();
                break;
            default:
                super.onAnimationCancel(animator);
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        switch (this.f46512a) {
            case 0:
                ((InterfaceC10921Q) this.f46514c).mo1264a();
                break;
            default:
                C10928Y c10928y = (C10928Y) this.f46514c;
                c10928y.f46533a.mo17794c(1.0f);
                C10924U.m17784d(this.f46513b, c10928y);
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animator) {
        switch (this.f46512a) {
            case 0:
                ((InterfaceC10921Q) this.f46514c).mo1266d();
                break;
            default:
                super.onAnimationStart(animator);
                break;
        }
    }
}
