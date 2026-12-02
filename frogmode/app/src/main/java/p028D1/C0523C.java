package p028D1;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Typeface;
import android.text.Spanned;
import android.text.TextPaint;
import android.text.style.CharacterStyle;
import android.text.style.ReplacementSpan;
import java.nio.ByteBuffer;
import p036E1.C0716a;
import p247c4.C6502k;
import p316k1.AbstractC8970b;

/* renamed from: D1.C */
/* loaded from: classes3.dex */
public final class C0523C extends ReplacementSpan {

    /* renamed from: b */
    public final C0522B f1878b;

    /* renamed from: e */
    public TextPaint f1881e;

    /* renamed from: a */
    public final Paint.FontMetricsInt f1877a = new Paint.FontMetricsInt();

    /* renamed from: c */
    public short f1879c = -1;

    /* renamed from: d */
    public float f1880d = 1.0f;

    public C0523C(C0522B c0522b) {
        AbstractC8970b.m15024i(c0522b, "rasterizer cannot be null");
        this.f1878b = c0522b;
    }

    @Override // android.text.style.ReplacementSpan
    public final void draw(Canvas canvas, CharSequence charSequence, int i8, int i9, float f8, int i10, int i11, int i12, Paint paint) {
        TextPaint textPaint = null;
        if (charSequence instanceof Spanned) {
            CharacterStyle[] characterStyleArr = (CharacterStyle[]) ((Spanned) charSequence).getSpans(i8, i9, CharacterStyle.class);
            if (characterStyleArr.length != 0) {
                if (characterStyleArr.length != 1 || characterStyleArr[0] != this) {
                    TextPaint textPaint2 = this.f1881e;
                    if (textPaint2 == null) {
                        textPaint2 = new TextPaint();
                        this.f1881e = textPaint2;
                    }
                    textPaint = textPaint2;
                    textPaint.set(paint);
                    for (CharacterStyle characterStyle : characterStyleArr) {
                        characterStyle.updateDrawState(textPaint);
                    }
                }
            }
            if (paint instanceof TextPaint) {
                textPaint = (TextPaint) paint;
            }
        } else if (paint instanceof TextPaint) {
            textPaint = (TextPaint) paint;
        }
        TextPaint textPaint3 = textPaint;
        if (textPaint3 != null && textPaint3.bgColor != 0) {
            int color = textPaint3.getColor();
            Paint.Style style = textPaint3.getStyle();
            textPaint3.setColor(textPaint3.bgColor);
            textPaint3.setStyle(Paint.Style.FILL);
            canvas.drawRect(f8, i10, f8 + this.f1879c, i12, textPaint3);
            textPaint3.setStyle(style);
            textPaint3.setColor(color);
        }
        C0539k.m1335a().getClass();
        float f9 = i11;
        Paint paint2 = textPaint3;
        if (textPaint3 == null) {
            paint2 = paint;
        }
        C0522B c0522b = this.f1878b;
        C6502k c6502k = c0522b.f1875b;
        Typeface typeface = (Typeface) c6502k.f26240p;
        Typeface typeface2 = paint2.getTypeface();
        paint2.setTypeface(typeface);
        canvas.drawText((char[]) c6502k.f26238n, c0522b.f1874a * 2, 2, f8, f9, paint2);
        paint2.setTypeface(typeface2);
    }

    @Override // android.text.style.ReplacementSpan
    public final int getSize(Paint paint, CharSequence charSequence, int i8, int i9, Paint.FontMetricsInt fontMetricsInt) {
        Paint.FontMetricsInt fontMetricsInt2 = this.f1877a;
        paint.getFontMetricsInt(fontMetricsInt2);
        float abs = Math.abs(fontMetricsInt2.descent - fontMetricsInt2.ascent) * 1.0f;
        C0522B c0522b = this.f1878b;
        this.f1880d = abs / (c0522b.m1279b().m1578a(14) != 0 ? ((ByteBuffer) r8.f2508p).getShort(r1 + r8.f2505m) : (short) 0);
        C0716a m1279b = c0522b.m1279b();
        int m1578a = m1279b.m1578a(14);
        if (m1578a != 0) {
            ((ByteBuffer) m1279b.f2508p).getShort(m1578a + m1279b.f2505m);
        }
        short s7 = (short) ((c0522b.m1279b().m1578a(12) != 0 ? ((ByteBuffer) r5.f2508p).getShort(r7 + r5.f2505m) : (short) 0) * this.f1880d);
        this.f1879c = s7;
        if (fontMetricsInt != null) {
            fontMetricsInt.ascent = fontMetricsInt2.ascent;
            fontMetricsInt.descent = fontMetricsInt2.descent;
            fontMetricsInt.top = fontMetricsInt2.top;
            fontMetricsInt.bottom = fontMetricsInt2.bottom;
        }
        return s7;
    }
}
