package p394t1;

import android.animation.ValueAnimator;
import android.os.Build;
import android.view.View;
import android.view.animation.PathInterpolator;
import java.util.Collections;
import p334m1.C10110b;

/* renamed from: t1.S */
/* loaded from: classes3.dex */
public final class C10922S implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: a */
    public final /* synthetic */ C10928Y f46516a;

    /* renamed from: b */
    public final /* synthetic */ C10955m0 f46517b;

    /* renamed from: c */
    public final /* synthetic */ C10955m0 f46518c;

    /* renamed from: d */
    public final /* synthetic */ int f46519d;

    /* renamed from: e */
    public final /* synthetic */ View f46520e;

    public C10922S(C10928Y c10928y, C10955m0 c10955m0, C10955m0 c10955m02, int i8, View view) {
        this.f46516a = c10928y;
        this.f46517b = c10955m0;
        this.f46518c = c10955m02;
        this.f46519d = i8;
        this.f46520e = view;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        float f8;
        int i8;
        float animatedFraction = valueAnimator.getAnimatedFraction();
        C10928Y c10928y = this.f46516a;
        c10928y.f46533a.mo17794c(animatedFraction);
        float mo17793b = c10928y.f46533a.mo17793b();
        PathInterpolator pathInterpolator = C10924U.f46523d;
        int i9 = Build.VERSION.SDK_INT;
        C10955m0 c10955m0 = this.f46517b;
        AbstractC10939e0 c10937d0 = i9 >= 30 ? new C10937d0(c10955m0) : i9 >= 29 ? new C10933b0(c10955m0) : new C10931a0(c10955m0);
        int i10 = 1;
        while (i10 <= 256) {
            int i11 = this.f46519d & i10;
            C10951k0 c10951k0 = c10955m0.f46590a;
            if (i11 == 0) {
                c10937d0.mo17833c(i10, c10951k0.mo17840f(i10));
                f8 = mo17793b;
                i8 = 1;
            } else {
                C10110b mo17840f = c10951k0.mo17840f(i10);
                C10110b mo17840f2 = this.f46518c.f46590a.mo17840f(i10);
                float f9 = 1.0f - mo17793b;
                f8 = mo17793b;
                i8 = 1;
                c10937d0.mo17833c(i10, C10955m0.m17874a(mo17840f, (int) (((mo17840f.f43290a - mo17840f2.f43290a) * f9) + 0.5d), (int) (((mo17840f.f43291b - mo17840f2.f43291b) * f9) + 0.5d), (int) (((mo17840f.f43292c - mo17840f2.f43292c) * f9) + 0.5d), (int) (((mo17840f.f43293d - mo17840f2.f43293d) * f9) + 0.5d)));
            }
            i10 <<= i8;
            mo17793b = f8;
        }
        C10955m0 mo17797b = c10937d0.mo17797b();
        Collections.singletonList(c10928y);
        C10924U.m17786f(this.f46520e, mo17797b);
    }
}
