package p163T0;

import android.graphics.Paint;
import android.text.style.LineHeightSpan;

/* renamed from: T0.h */
/* loaded from: classes.dex */
public final class C4466h implements LineHeightSpan {

    /* renamed from: a */
    public final float f17270a;

    /* renamed from: b */
    public final int f17271b;

    /* renamed from: c */
    public final boolean f17272c;

    /* renamed from: d */
    public final boolean f17273d;

    /* renamed from: e */
    public final float f17274e;

    /* renamed from: f */
    public int f17275f = Integer.MIN_VALUE;

    /* renamed from: g */
    public int f17276g = Integer.MIN_VALUE;

    /* renamed from: h */
    public int f17277h = Integer.MIN_VALUE;

    /* renamed from: i */
    public int f17278i = Integer.MIN_VALUE;

    /* renamed from: j */
    public int f17279j;

    /* renamed from: k */
    public int f17280k;

    public C4466h(float f8, int i8, boolean z8, boolean z9, float f9) {
        this.f17270a = f8;
        this.f17271b = i8;
        this.f17272c = z8;
        this.f17273d = z9;
        this.f17274e = f9;
        if ((0.0f > f9 || f9 > 1.0f) && f9 != -1.0f) {
            throw new IllegalStateException("topRatio should be in [0..1] range or -1");
        }
    }

    @Override // android.text.style.LineHeightSpan
    public final void chooseHeight(CharSequence charSequence, int i8, int i9, int i10, int i11, Paint.FontMetricsInt fontMetricsInt) {
        int i12 = fontMetricsInt.descent;
        int i13 = fontMetricsInt.ascent;
        if (i12 - i13 <= 0) {
            return;
        }
        boolean z8 = i8 == 0;
        boolean z9 = i9 == this.f17271b;
        boolean z10 = this.f17273d;
        boolean z11 = this.f17272c;
        if (z8 && z9 && z11 && z10) {
            return;
        }
        if (this.f17275f == Integer.MIN_VALUE) {
            int i14 = i12 - i13;
            int ceil = (int) Math.ceil(this.f17270a);
            int i15 = ceil - i14;
            float f8 = this.f17274e;
            if (f8 == -1.0f) {
                f8 = Math.abs(fontMetricsInt.ascent) / (fontMetricsInt.descent - fontMetricsInt.ascent);
            }
            int ceil2 = (int) (i15 <= 0 ? Math.ceil(i15 * f8) : Math.ceil((1.0f - f8) * i15));
            int i16 = fontMetricsInt.descent;
            int i17 = ceil2 + i16;
            this.f17277h = i17;
            int i18 = i17 - ceil;
            this.f17276g = i18;
            if (z11) {
                i18 = fontMetricsInt.ascent;
            }
            this.f17275f = i18;
            if (z10) {
                i17 = i16;
            }
            this.f17278i = i17;
            this.f17279j = fontMetricsInt.ascent - i18;
            this.f17280k = i17 - i16;
        }
        fontMetricsInt.ascent = z8 ? this.f17275f : this.f17276g;
        fontMetricsInt.descent = z9 ? this.f17278i : this.f17277h;
    }
}
