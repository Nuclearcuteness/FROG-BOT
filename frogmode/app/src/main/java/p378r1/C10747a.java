package p378r1;

import android.os.Build;
import android.os.LocaleList;
import android.text.PrecomputedText;
import android.text.TextDirectionHeuristic;
import android.text.TextPaint;
import android.text.TextUtils;
import p028D1.AbstractC0526F;
import p304j$.util.Objects;

/* renamed from: r1.a */
/* loaded from: classes3.dex */
public final class C10747a {

    /* renamed from: a */
    public final TextPaint f45710a;

    /* renamed from: b */
    public final TextDirectionHeuristic f45711b;

    /* renamed from: c */
    public final int f45712c;

    /* renamed from: d */
    public final int f45713d;

    public C10747a(TextPaint textPaint, TextDirectionHeuristic textDirectionHeuristic, int i8, int i9) {
        PrecomputedText.Params.Builder breakStrategy;
        PrecomputedText.Params.Builder hyphenationFrequency;
        PrecomputedText.Params.Builder textDirection;
        if (Build.VERSION.SDK_INT >= 29) {
            breakStrategy = AbstractC0526F.m1296k(textPaint).setBreakStrategy(i8);
            hyphenationFrequency = breakStrategy.setHyphenationFrequency(i9);
            textDirection = hyphenationFrequency.setTextDirection(textDirectionHeuristic);
            textDirection.build();
        }
        this.f45710a = textPaint;
        this.f45711b = textDirectionHeuristic;
        this.f45712c = i8;
        this.f45713d = i9;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0020, code lost:
    
        if (r7.f45713d != r8.f45713d) goto L49;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x008a, code lost:
    
        if (r1 == false) goto L49;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x00a0, code lost:
    
        if (r3.getTypeface() != null) goto L47;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x00a6, code lost:
    
        if (r5.getTypeface() == null) goto L50;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x00b9, code lost:
    
        r1 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x00b5, code lost:
    
        if (r3.getTypeface().equals(r5.getTypeface()) != false) goto L50;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x0099, code lost:
    
        if (r3.getTextLocale().equals(r5.getTextLocale()) == false) goto L49;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean equals(Object obj) {
        boolean z8;
        LocaleList textLocales;
        LocaleList textLocales2;
        boolean equals;
        if (obj != this) {
            if (obj instanceof C10747a) {
                C10747a c10747a = (C10747a) obj;
                int i8 = Build.VERSION.SDK_INT;
                if (i8 >= 23) {
                    if (this.f45712c == c10747a.f45712c) {
                    }
                    z8 = false;
                    if (z8 && this.f45711b == c10747a.f45711b) {
                    }
                }
                TextPaint textPaint = this.f45710a;
                if (textPaint.getTextSize() == c10747a.f45710a.getTextSize()) {
                    float textScaleX = textPaint.getTextScaleX();
                    TextPaint textPaint2 = c10747a.f45710a;
                    if (textScaleX == textPaint2.getTextScaleX() && textPaint.getTextSkewX() == textPaint2.getTextSkewX() && textPaint.getLetterSpacing() == textPaint2.getLetterSpacing() && TextUtils.equals(textPaint.getFontFeatureSettings(), textPaint2.getFontFeatureSettings()) && textPaint.getFlags() == textPaint2.getFlags()) {
                        if (i8 >= 24) {
                            textLocales = textPaint.getTextLocales();
                            textLocales2 = textPaint2.getTextLocales();
                            equals = textLocales.equals(textLocales2);
                        }
                    }
                }
                z8 = false;
                if (z8) {
                }
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        LocaleList textLocales;
        TextDirectionHeuristic textDirectionHeuristic = this.f45711b;
        int i8 = Build.VERSION.SDK_INT;
        int i9 = this.f45713d;
        int i10 = this.f45712c;
        TextPaint textPaint = this.f45710a;
        if (i8 < 24) {
            return Objects.hash(Float.valueOf(textPaint.getTextSize()), Float.valueOf(textPaint.getTextScaleX()), Float.valueOf(textPaint.getTextSkewX()), Float.valueOf(textPaint.getLetterSpacing()), Integer.valueOf(textPaint.getFlags()), textPaint.getTextLocale(), textPaint.getTypeface(), Boolean.valueOf(textPaint.isElegantTextHeight()), textDirectionHeuristic, Integer.valueOf(i10), Integer.valueOf(i9));
        }
        Float valueOf = Float.valueOf(textPaint.getTextSize());
        Float valueOf2 = Float.valueOf(textPaint.getTextScaleX());
        Float valueOf3 = Float.valueOf(textPaint.getTextSkewX());
        Float valueOf4 = Float.valueOf(textPaint.getLetterSpacing());
        Integer valueOf5 = Integer.valueOf(textPaint.getFlags());
        textLocales = textPaint.getTextLocales();
        return Objects.hash(valueOf, valueOf2, valueOf3, valueOf4, valueOf5, textLocales, textPaint.getTypeface(), Boolean.valueOf(textPaint.isElegantTextHeight()), textDirectionHeuristic, Integer.valueOf(i10), Integer.valueOf(i9));
    }

    public final String toString() {
        String fontVariationSettings;
        LocaleList textLocales;
        StringBuilder sb = new StringBuilder("{");
        StringBuilder sb2 = new StringBuilder("textSize=");
        TextPaint textPaint = this.f45710a;
        sb2.append(textPaint.getTextSize());
        sb.append(sb2.toString());
        sb.append(", textScaleX=" + textPaint.getTextScaleX());
        sb.append(", textSkewX=" + textPaint.getTextSkewX());
        int i8 = Build.VERSION.SDK_INT;
        sb.append(", letterSpacing=" + textPaint.getLetterSpacing());
        sb.append(", elegantTextHeight=" + textPaint.isElegantTextHeight());
        if (i8 >= 24) {
            StringBuilder sb3 = new StringBuilder(", textLocale=");
            textLocales = textPaint.getTextLocales();
            sb3.append(textLocales);
            sb.append(sb3.toString());
        } else {
            sb.append(", textLocale=" + textPaint.getTextLocale());
        }
        sb.append(", typeface=" + textPaint.getTypeface());
        if (i8 >= 26) {
            StringBuilder sb4 = new StringBuilder(", variationSettings=");
            fontVariationSettings = textPaint.getFontVariationSettings();
            sb4.append(fontVariationSettings);
            sb.append(sb4.toString());
        }
        sb.append(", textDir=" + this.f45711b);
        sb.append(", breakStrategy=" + this.f45712c);
        sb.append(", hyphenationFrequency=" + this.f45713d);
        sb.append("}");
        return sb.toString();
    }

    public C10747a(PrecomputedText.Params params) {
        TextPaint textPaint;
        TextDirectionHeuristic textDirection;
        int breakStrategy;
        int hyphenationFrequency;
        textPaint = params.getTextPaint();
        this.f45710a = textPaint;
        textDirection = params.getTextDirection();
        this.f45711b = textDirection;
        breakStrategy = params.getBreakStrategy();
        this.f45712c = breakStrategy;
        hyphenationFrequency = params.getHyphenationFrequency();
        this.f45713d = hyphenationFrequency;
    }
}
