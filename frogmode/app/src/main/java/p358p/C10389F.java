package p358p;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.widget.SeekBar;
import com.frogmode.skeleton.R;

/* renamed from: p.F */
/* loaded from: classes3.dex */
public class C10389F extends SeekBar {

    /* renamed from: m */
    public final C10391G f44320m;

    public C10389F(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, R.attr.seekBarStyle);
        AbstractC10413R0.m16692a(this, getContext());
        C10391G c10391g = new C10391G(this);
        this.f44320m = c10391g;
        c10391g.mo16643b(attributeSet, R.attr.seekBarStyle);
    }

    @Override // android.widget.AbsSeekBar, android.widget.ProgressBar, android.view.View
    public void drawableStateChanged() {
        super.drawableStateChanged();
        C10391G c10391g = this.f44320m;
        Drawable drawable = c10391g.f44322f;
        if (drawable == null || !drawable.isStateful()) {
            return;
        }
        C10389F c10389f = c10391g.f44321e;
        if (drawable.setState(c10389f.getDrawableState())) {
            c10389f.invalidateDrawable(drawable);
        }
    }

    @Override // android.widget.AbsSeekBar, android.widget.ProgressBar, android.view.View
    public final void jumpDrawablesToCurrentState() {
        super.jumpDrawablesToCurrentState();
        Drawable drawable = this.f44320m.f44322f;
        if (drawable != null) {
            drawable.jumpToCurrentState();
        }
    }

    @Override // android.widget.AbsSeekBar, android.widget.ProgressBar, android.view.View
    public final synchronized void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        this.f44320m.m16659g(canvas);
    }
}
