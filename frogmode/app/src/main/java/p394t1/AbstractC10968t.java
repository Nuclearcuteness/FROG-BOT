package p394t1;

import android.view.VelocityTracker;
import android.view.ViewConfiguration;
import android.widget.TextView;

/* renamed from: t1.t */
/* loaded from: classes3.dex */
public abstract class AbstractC10968t {
    /* renamed from: a */
    public static float m17888a(VelocityTracker velocityTracker, int i8) {
        return velocityTracker.getAxisVelocity(i8);
    }

    /* renamed from: b */
    public static int m17889b(ViewConfiguration viewConfiguration, int i8, int i9, int i10) {
        return viewConfiguration.getScaledMaximumFlingVelocity(i8, i9, i10);
    }

    /* renamed from: c */
    public static int m17890c(ViewConfiguration viewConfiguration, int i8, int i9, int i10) {
        return viewConfiguration.getScaledMinimumFlingVelocity(i8, i9, i10);
    }

    /* renamed from: d */
    public static void m17891d(TextView textView, int i8, float f8) {
        textView.setLineHeight(i8, f8);
    }
}
