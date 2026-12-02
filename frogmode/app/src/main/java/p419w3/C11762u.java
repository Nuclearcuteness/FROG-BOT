package p419w3;

import android.animation.ValueAnimator;
import android.view.View;
import android.view.ViewGroup;

/* renamed from: w3.u */
/* loaded from: classes3.dex */
public final /* synthetic */ class C11762u implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: a */
    public final /* synthetic */ int f49858a;

    /* renamed from: b */
    public final /* synthetic */ Object f49859b;

    public /* synthetic */ C11762u(int i8, Object obj) {
        this.f49858a = i8;
        this.f49859b = obj;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        switch (this.f49858a) {
            case 0:
                C11765x c11765x = (C11765x) this.f49859b;
                c11765x.getClass();
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                View view = c11765x.f49869b;
                if (view != null) {
                    view.setAlpha(floatValue);
                }
                ViewGroup viewGroup = c11765x.f49870c;
                if (viewGroup != null) {
                    viewGroup.setAlpha(floatValue);
                }
                ViewGroup viewGroup2 = c11765x.f49872e;
                if (viewGroup2 != null) {
                    viewGroup2.setAlpha(floatValue);
                    break;
                }
                break;
            case 1:
                C11765x c11765x2 = (C11765x) this.f49859b;
                c11765x2.getClass();
                c11765x2.m19003a(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            case 2:
                C11765x c11765x3 = (C11765x) this.f49859b;
                c11765x3.getClass();
                c11765x3.m19003a(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            case 3:
                C11765x c11765x4 = (C11765x) this.f49859b;
                c11765x4.getClass();
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                View view2 = c11765x4.f49869b;
                if (view2 != null) {
                    view2.setAlpha(floatValue2);
                }
                ViewGroup viewGroup3 = c11765x4.f49870c;
                if (viewGroup3 != null) {
                    viewGroup3.setAlpha(floatValue2);
                }
                ViewGroup viewGroup4 = c11765x4.f49872e;
                if (viewGroup4 != null) {
                    viewGroup4.setAlpha(floatValue2);
                    break;
                }
                break;
            default:
                C11746e c11746e = (C11746e) this.f49859b;
                c11746e.getClass();
                c11746e.f49720R = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                c11746e.invalidate(c11746e.f49730m);
                break;
        }
    }
}
