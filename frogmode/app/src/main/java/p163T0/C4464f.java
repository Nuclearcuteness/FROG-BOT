package p163T0;

import android.text.TextPaint;
import android.text.style.MetricAffectingSpan;

/* renamed from: T0.f */
/* loaded from: classes.dex */
public final class C4464f extends MetricAffectingSpan {

    /* renamed from: a */
    public final float f17268a;

    public C4464f(float f8) {
        this.f17268a = f8;
    }

    @Override // android.text.style.CharacterStyle
    public final void updateDrawState(TextPaint textPaint) {
        float textScaleX = textPaint.getTextScaleX() * textPaint.getTextSize();
        if (textScaleX == 0.0f) {
            return;
        }
        textPaint.setLetterSpacing(this.f17268a / textScaleX);
    }

    @Override // android.text.style.MetricAffectingSpan
    public final void updateMeasureState(TextPaint textPaint) {
        float textScaleX = textPaint.getTextScaleX() * textPaint.getTextSize();
        if (textScaleX == 0.0f) {
            return;
        }
        textPaint.setLetterSpacing(this.f17268a / textScaleX);
    }
}
