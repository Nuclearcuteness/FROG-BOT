package p163T0;

import android.graphics.Typeface;
import android.text.TextPaint;
import android.text.style.MetricAffectingSpan;

/* renamed from: T0.b */
/* loaded from: classes3.dex */
public final class C4460b extends MetricAffectingSpan {

    /* renamed from: a */
    public final /* synthetic */ int f17264a;

    /* renamed from: b */
    public final Object f17265b;

    public /* synthetic */ C4460b(int i8, Object obj) {
        this.f17264a = i8;
        this.f17265b = obj;
    }

    @Override // android.text.style.CharacterStyle
    public final void updateDrawState(TextPaint textPaint) {
        switch (this.f17264a) {
            case 0:
                textPaint.setFontFeatureSettings((String) this.f17265b);
                break;
            default:
                textPaint.setTypeface((Typeface) this.f17265b);
                break;
        }
    }

    @Override // android.text.style.MetricAffectingSpan
    public final void updateMeasureState(TextPaint textPaint) {
        switch (this.f17264a) {
            case 0:
                textPaint.setFontFeatureSettings((String) this.f17265b);
                break;
            default:
                textPaint.setTypeface((Typeface) this.f17265b);
                break;
        }
    }
}
