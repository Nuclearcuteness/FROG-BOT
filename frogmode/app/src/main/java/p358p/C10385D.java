package p358p;

import android.content.Context;
import android.graphics.Bitmap;
import android.util.AttributeSet;
import android.view.View;
import android.widget.RatingBar;
import com.frogmode.skeleton.R;

/* renamed from: p.D */
/* loaded from: classes3.dex */
public final class C10385D extends RatingBar {

    /* renamed from: m */
    public final C10381B f44290m;

    public C10385D(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, R.attr.ratingBarStyle);
        AbstractC10413R0.m16692a(this, getContext());
        C10381B c10381b = new C10381B(this);
        this.f44290m = c10381b;
        c10381b.mo16643b(attributeSet, R.attr.ratingBarStyle);
    }

    @Override // android.widget.RatingBar, android.widget.AbsSeekBar, android.widget.ProgressBar, android.view.View
    public final synchronized void onMeasure(int i8, int i9) {
        super.onMeasure(i8, i9);
        Bitmap bitmap = (Bitmap) this.f44290m.f44283c;
        if (bitmap != null) {
            setMeasuredDimension(View.resolveSizeAndState(bitmap.getWidth() * getNumStars(), i8, 0), getMeasuredHeight());
        }
    }
}
