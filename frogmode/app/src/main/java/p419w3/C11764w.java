package p419w3;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* renamed from: w3.w */
/* loaded from: classes3.dex */
public final class C11764w extends AnimatorListenerAdapter {

    /* renamed from: a */
    public final /* synthetic */ int f49862a;

    /* renamed from: b */
    public final /* synthetic */ C11760s f49863b;

    /* renamed from: c */
    public final /* synthetic */ C11765x f49864c;

    public /* synthetic */ C11764w(C11765x c11765x, C11760s c11760s, int i8) {
        this.f49862a = i8;
        this.f49864c = c11765x;
        this.f49863b = c11760s;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        switch (this.f49862a) {
            case 0:
                C11765x c11765x = this.f49864c;
                c11765x.m19009i(1);
                if (c11765x.f49866B) {
                    this.f49863b.post(c11765x.f49886s);
                    c11765x.f49866B = false;
                    break;
                }
                break;
            case 1:
                C11765x c11765x2 = this.f49864c;
                c11765x2.m19009i(2);
                if (c11765x2.f49866B) {
                    this.f49863b.post(c11765x2.f49886s);
                    c11765x2.f49866B = false;
                    break;
                }
                break;
            default:
                C11765x c11765x3 = this.f49864c;
                c11765x3.m19009i(2);
                if (c11765x3.f49866B) {
                    this.f49863b.post(c11765x3.f49886s);
                    c11765x3.f49866B = false;
                    break;
                }
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        switch (this.f49862a) {
            case 0:
                this.f49864c.m19009i(3);
                break;
            case 1:
                this.f49864c.m19009i(3);
                break;
            default:
                this.f49864c.m19009i(3);
                break;
        }
    }
}
