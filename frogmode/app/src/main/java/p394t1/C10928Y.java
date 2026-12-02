package p394t1;

import android.os.Build;
import android.view.animation.Interpolator;
import p055G2.AbstractC1202I;

/* renamed from: t1.Y */
/* loaded from: classes.dex */
public final class C10928Y {

    /* renamed from: a */
    public AbstractC10927X f46533a;

    public C10928Y(int i8, Interpolator interpolator, long j8) {
        if (Build.VERSION.SDK_INT >= 30) {
            this.f46533a = new C10926W(AbstractC1202I.m2465k(i8, interpolator, j8));
        } else {
            this.f46533a = new C10924U(interpolator, j8);
        }
    }
}
