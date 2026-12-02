package p163T0;

import android.text.TextPaint;
import android.text.style.MetricAffectingSpan;

/* renamed from: T0.e */
/* loaded from: classes.dex */
public final class C4463e extends MetricAffectingSpan {

    /* renamed from: a */
    public final float f17267a;

    public C4463e(float f8) {
        this.f17267a = f8;
    }

    @Override // android.text.style.CharacterStyle
    public final void updateDrawState(TextPaint textPaint) {
        textPaint.setLetterSpacing(this.f17267a);
    }

    @Override // android.text.style.MetricAffectingSpan
    public final void updateMeasureState(TextPaint textPaint) {
        textPaint.setLetterSpacing(this.f17267a);
    }
}
