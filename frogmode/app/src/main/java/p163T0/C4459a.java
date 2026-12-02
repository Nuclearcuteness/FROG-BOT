package p163T0;

import android.text.TextPaint;
import android.text.style.MetricAffectingSpan;

/* renamed from: T0.a */
/* loaded from: classes.dex */
public final class C4459a extends MetricAffectingSpan {

    /* renamed from: a */
    public final float f17263a;

    public C4459a(float f8) {
        this.f17263a = f8;
    }

    @Override // android.text.style.CharacterStyle
    public final void updateDrawState(TextPaint textPaint) {
        textPaint.baselineShift += (int) Math.ceil(textPaint.ascent() * this.f17263a);
    }

    @Override // android.text.style.MetricAffectingSpan
    public final void updateMeasureState(TextPaint textPaint) {
        textPaint.baselineShift += (int) Math.ceil(textPaint.ascent() * this.f17263a);
    }
}
