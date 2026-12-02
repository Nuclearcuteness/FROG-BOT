package androidx.mediarouter.app;

import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.Transformation;

/* renamed from: androidx.mediarouter.app.k */
/* loaded from: classes3.dex */
public final class C6261k extends Animation {

    /* renamed from: m */
    public final /* synthetic */ int f25149m;

    /* renamed from: n */
    public final /* synthetic */ int f25150n;

    /* renamed from: o */
    public final /* synthetic */ int f25151o;

    /* renamed from: p */
    public final /* synthetic */ View f25152p;

    public /* synthetic */ C6261k(int i8, int i9, View view, int i10) {
        this.f25149m = i10;
        this.f25150n = i8;
        this.f25151o = i9;
        this.f25152p = view;
    }

    @Override // android.view.animation.Animation
    public final void applyTransformation(float f8, Transformation transformation) {
        View view = this.f25152p;
        int i8 = this.f25151o;
        int i9 = this.f25150n;
        switch (this.f25149m) {
            case 0:
                DialogC6269s.m10669q(view, i9 - ((int) ((i9 - i8) * f8)));
                break;
            default:
                int i10 = i8 + ((int) ((i9 - i8) * f8));
                int i11 = DialogC6247N.f25040f0;
                ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                layoutParams.height = i10;
                view.setLayoutParams(layoutParams);
                break;
        }
    }
}
