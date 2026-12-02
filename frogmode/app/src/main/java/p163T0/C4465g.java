package p163T0;

import android.graphics.Paint;
import android.text.style.LineHeightSpan;

/* renamed from: T0.g */
/* loaded from: classes3.dex */
public final class C4465g implements LineHeightSpan {

    /* renamed from: a */
    public final float f17269a;

    public C4465g(float f8) {
        this.f17269a = f8;
    }

    @Override // android.text.style.LineHeightSpan
    public final void chooseHeight(CharSequence charSequence, int i8, int i9, int i10, int i11, Paint.FontMetricsInt fontMetricsInt) {
        if (fontMetricsInt.descent - fontMetricsInt.ascent <= 0) {
            return;
        }
        int ceil = (int) Math.ceil(fontMetricsInt.descent * ((r4 * 1.0f) / r3));
        fontMetricsInt.descent = ceil;
        fontMetricsInt.ascent = ceil - ((int) Math.ceil(this.f17269a));
    }
}
