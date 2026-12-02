package p163T0;

import android.text.TextPaint;
import android.text.style.MetricAffectingSpan;

/* renamed from: T0.k */
/* loaded from: classes3.dex */
public final class C4469k extends MetricAffectingSpan {

    /* renamed from: a */
    public final float f17289a;

    public C4469k(float f8) {
        this.f17289a = f8;
    }

    @Override // android.text.style.CharacterStyle
    public final void updateDrawState(TextPaint textPaint) {
        textPaint.setTextSkewX(textPaint.getTextSkewX() + this.f17289a);
    }

    @Override // android.text.style.MetricAffectingSpan
    public final void updateMeasureState(TextPaint textPaint) {
        textPaint.setTextSkewX(textPaint.getTextSkewX() + this.f17289a);
    }
}
