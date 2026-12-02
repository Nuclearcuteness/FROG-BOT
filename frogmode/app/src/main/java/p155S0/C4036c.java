package p155S0;

import android.text.TextPaint;
import p058G5.AbstractC1302e;

/* renamed from: S0.c */
/* loaded from: classes3.dex */
public final class C4036c extends AbstractC1302e {

    /* renamed from: w */
    public final CharSequence f14811w;

    /* renamed from: x */
    public final TextPaint f14812x;

    public C4036c(CharSequence charSequence, TextPaint textPaint) {
        this.f14811w = charSequence;
        this.f14812x = textPaint;
    }

    @Override // p058G5.AbstractC1302e
    /* renamed from: O */
    public final int mo2745O(int i8) {
        int textRunCursor;
        CharSequence charSequence = this.f14811w;
        textRunCursor = this.f14812x.getTextRunCursor(charSequence, 0, charSequence.length(), false, i8, 0);
        return textRunCursor;
    }

    @Override // p058G5.AbstractC1302e
    /* renamed from: Q */
    public final int mo2746Q(int i8) {
        int textRunCursor;
        CharSequence charSequence = this.f14811w;
        textRunCursor = this.f14812x.getTextRunCursor(charSequence, 0, charSequence.length(), false, i8, 2);
        return textRunCursor;
    }
}
