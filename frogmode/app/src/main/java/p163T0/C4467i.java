package p163T0;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.text.style.ReplacementSpan;
import p176U5.AbstractC4802a;
import p195W6.AbstractC5444k;

/* renamed from: T0.i */
/* loaded from: classes.dex */
public final class C4467i extends ReplacementSpan {

    /* renamed from: a */
    public Paint.FontMetricsInt f17281a;

    /* renamed from: b */
    public int f17282b;

    /* renamed from: c */
    public int f17283c;

    /* renamed from: d */
    public boolean f17284d;

    /* renamed from: a */
    public final Paint.FontMetricsInt m7522a() {
        Paint.FontMetricsInt fontMetricsInt = this.f17281a;
        if (fontMetricsInt != null) {
            return fontMetricsInt;
        }
        AbstractC5444k.m9032l("fontMetrics");
        throw null;
    }

    /* renamed from: b */
    public final int m7523b() {
        if (this.f17284d) {
            return this.f17283c;
        }
        throw new IllegalStateException("PlaceholderSpan is not laid out yet.");
    }

    @Override // android.text.style.ReplacementSpan
    public final int getSize(Paint paint, CharSequence charSequence, int i8, int i9, Paint.FontMetricsInt fontMetricsInt) {
        this.f17284d = true;
        paint.getTextSize();
        this.f17281a = paint.getFontMetricsInt();
        if (m7522a().descent <= m7522a().ascent) {
            throw new IllegalArgumentException("Invalid fontMetrics: line height can not be negative.");
        }
        this.f17282b = AbstractC4802a.m7934e(0.0f);
        this.f17283c = AbstractC4802a.m7934e(0.0f);
        if (fontMetricsInt != null) {
            fontMetricsInt.ascent = m7522a().ascent;
            fontMetricsInt.descent = m7522a().descent;
            fontMetricsInt.leading = m7522a().leading;
            if (fontMetricsInt.ascent > (-m7523b())) {
                fontMetricsInt.ascent = -m7523b();
            }
            fontMetricsInt.top = Math.min(m7522a().top, fontMetricsInt.ascent);
            fontMetricsInt.bottom = Math.max(m7522a().bottom, fontMetricsInt.descent);
        }
        if (this.f17284d) {
            return this.f17282b;
        }
        throw new IllegalStateException("PlaceholderSpan is not laid out yet.");
    }

    @Override // android.text.style.ReplacementSpan
    public final void draw(Canvas canvas, CharSequence charSequence, int i8, int i9, float f8, int i10, int i11, int i12, Paint paint) {
    }
}
