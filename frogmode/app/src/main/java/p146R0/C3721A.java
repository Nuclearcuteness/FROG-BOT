package p146R0;

import android.graphics.Paint;
import android.graphics.Rect;
import android.os.Build;
import android.os.Trace;
import android.text.BoringLayout;
import android.text.Layout;
import android.text.SpannableString;
import android.text.Spanned;
import android.text.StaticLayout;
import android.text.TextDirectionHeuristic;
import android.text.TextPaint;
import android.text.TextUtils;
import java.util.NoSuchElementException;
import p007A7.C0178b;
import p064H2.C1426f;
import p129P.AbstractC3489c;
import p163T0.C4459a;
import p163T0.C4466h;
import p169T7.AbstractC4587d;
import p195W6.AbstractC5444k;

/* renamed from: R0.A */
/* loaded from: classes.dex */
public final class C3721A {

    /* renamed from: a */
    public final TextPaint f13502a;

    /* renamed from: b */
    public final boolean f13503b;

    /* renamed from: c */
    public final boolean f13504c;

    /* renamed from: d */
    public C1426f f13505d;

    /* renamed from: e */
    public final Layout f13506e;

    /* renamed from: f */
    public final int f13507f;

    /* renamed from: g */
    public final int f13508g;

    /* renamed from: h */
    public final int f13509h;

    /* renamed from: i */
    public final float f13510i;

    /* renamed from: j */
    public final float f13511j;

    /* renamed from: k */
    public final boolean f13512k;

    /* renamed from: l */
    public final Paint.FontMetricsInt f13513l;

    /* renamed from: m */
    public final int f13514m;

    /* renamed from: n */
    public final C4466h[] f13515n;

    /* renamed from: o */
    public final Rect f13516o = new Rect();

    /* renamed from: p */
    public C0178b f13517p;

    /* JADX WARN: Removed duplicated region for block: B:102:0x02ef  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x0219  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x01a1  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x01e9  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0245 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0256  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x02d6  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x02e0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C3721A(CharSequence charSequence, float f8, TextPaint textPaint, int i8, TextUtils.TruncateAt truncateAt, int i9, boolean z8, int i10, int i11, int i12, int i13, int i14, int i15, C3736n c3736n) {
        int i16;
        int i17;
        Layout mo6962a;
        long j8;
        C4466h[] c4466hArr;
        long j9;
        C4466h[] c4466hArr2;
        int i18;
        Layout layout;
        boolean mo6963b;
        this.f13502a = textPaint;
        this.f13503b = z8;
        int length = charSequence.length();
        TextDirectionHeuristic m6891a = AbstractC3722B.m6891a(i9);
        Layout.Alignment alignment = AbstractC3747y.f13559a;
        Layout.Alignment alignment2 = i8 != 0 ? i8 != 1 ? i8 != 2 ? i8 != 3 ? i8 != 4 ? Layout.Alignment.ALIGN_NORMAL : AbstractC3747y.f13560b : AbstractC3747y.f13559a : Layout.Alignment.ALIGN_CENTER : Layout.Alignment.ALIGN_OPPOSITE : Layout.Alignment.ALIGN_NORMAL;
        boolean z9 = (charSequence instanceof Spanned) && ((Spanned) charSequence).nextSpanTransition(-1, length, C4459a.class) < length;
        Trace.beginSection("TextLayout:initLayout");
        try {
            BoringLayout.Metrics m6929a = c3736n.m6929a();
            double d8 = f8;
            int ceil = (int) Math.ceil(d8);
            if (m6929a == null || c3736n.m6930b() > f8 || z9) {
                this.f13512k = false;
                InterfaceC3745w interfaceC3745w = AbstractC3743u.f13541a;
                i16 = i10;
                i17 = 0;
                C3746x c3746x = new C3746x(charSequence, charSequence.length(), textPaint, ceil, m6891a, alignment2, i16, truncateAt, (int) Math.ceil(d8), i15, z8, i11, i12, i13, i14);
                m6891a = m6891a;
                mo6962a = AbstractC3743u.f13541a.mo6962a(c3746x);
            } else {
                this.f13512k = true;
                if (ceil < 0) {
                    throw new IllegalArgumentException("negative width");
                }
                if (ceil < 0) {
                    throw new IllegalArgumentException("negative ellipsized width");
                }
                mo6962a = Build.VERSION.SDK_INT >= 33 ? AbstractC3726d.m6901a(charSequence, textPaint, ceil, alignment2, 1.0f, 0.0f, m6929a, z8, true, truncateAt, ceil) : AbstractC3727e.m6904a(charSequence, textPaint, ceil, alignment2, 1.0f, 0.0f, m6929a, z8, truncateAt, ceil);
                i16 = i10;
                i17 = 0;
            }
            this.f13506e = mo6962a;
            Trace.endSection();
            int min = Math.min(mo6962a.getLineCount(), i16);
            this.f13507f = min;
            int i19 = min - 1;
            this.f13504c = min >= i16 && (mo6962a.getEllipsisCount(i19) > 0 || mo6962a.getLineEnd(i19) != charSequence.length());
            if (!z8) {
                if (this.f13512k) {
                    mo6963b = Build.VERSION.SDK_INT >= 33 ? AbstractC3726d.m6903c((BoringLayout) mo6962a) : false;
                } else {
                    InterfaceC3745w interfaceC3745w2 = AbstractC3743u.f13541a;
                    mo6963b = AbstractC3743u.f13541a.mo6963b((StaticLayout) mo6962a);
                }
                if (!mo6963b) {
                    TextPaint paint = mo6962a.getPaint();
                    CharSequence text = mo6962a.getText();
                    Rect m7653o = AbstractC4587d.m7653o(mo6962a.getLineStart(i17), mo6962a.getLineEnd(i17), paint, text);
                    int lineAscent = mo6962a.getLineAscent(i17);
                    int i20 = m7653o.top;
                    int topPadding = i20 < lineAscent ? lineAscent - i20 : mo6962a.getTopPadding();
                    m7653o = min != 1 ? AbstractC4587d.m7653o(mo6962a.getLineStart(i19), mo6962a.getLineEnd(i19), paint, text) : m7653o;
                    int lineDescent = mo6962a.getLineDescent(i19);
                    int i21 = m7653o.bottom;
                    int bottomPadding = i21 > lineDescent ? i21 - lineDescent : mo6962a.getBottomPadding();
                    if (topPadding != 0 || bottomPadding != 0) {
                        j8 = (topPadding << 32) | (bottomPadding & 4294967295L);
                        Paint.FontMetricsInt fontMetricsInt = null;
                        if (mo6962a.getText() instanceof Spanned) {
                            CharSequence text2 = mo6962a.getText();
                            AbstractC5444k.m9026f(text2, "null cannot be cast to non-null type android.text.Spanned");
                            Spanned spanned = (Spanned) text2;
                            if ((spanned.nextSpanTransition(-1, spanned.length(), C4466h.class) != spanned.length()) || mo6962a.getText().length() <= 0) {
                                CharSequence text3 = mo6962a.getText();
                                AbstractC5444k.m9026f(text3, "null cannot be cast to non-null type android.text.Spanned");
                                c4466hArr = (C4466h[]) ((Spanned) text3).getSpans(i17, mo6962a.getText().length(), C4466h.class);
                                this.f13515n = c4466hArr;
                                if (c4466hArr != null) {
                                    int i22 = 0;
                                    int i23 = 0;
                                    for (C4466h c4466h : c4466hArr) {
                                        int i24 = c4466h.f17279j;
                                        i22 = i24 < 0 ? Math.max(i22, Math.abs(i24)) : i22;
                                        int i25 = c4466h.f17280k;
                                        if (i25 < 0) {
                                            i23 = Math.max(i22, Math.abs(i25));
                                        }
                                    }
                                    j9 = (i22 == 0 && i23 == 0) ? AbstractC3722B.f13519b : (i22 << 32) | (i23 & 4294967295L);
                                } else {
                                    j9 = AbstractC3722B.f13519b;
                                }
                                this.f13508g = Math.max((int) (j8 >> 32), (int) (j9 >> 32));
                                this.f13509h = Math.max((int) (j8 & 4294967295L), (int) (j9 & 4294967295L));
                                TextPaint textPaint2 = this.f13502a;
                                c4466hArr2 = this.f13515n;
                                i18 = this.f13507f - 1;
                                layout = this.f13506e;
                                if (layout.getLineStart(i18) == layout.getLineEnd(i18) && c4466hArr2 != null && c4466hArr2.length != 0) {
                                    SpannableString spannableString = new SpannableString("\u200b");
                                    if (c4466hArr2.length != 0) {
                                        throw new NoSuchElementException("Array is empty.");
                                    }
                                    C4466h c4466h2 = c4466hArr2[i17];
                                    spannableString.setSpan(new C4466h(c4466h2.f17270a, spannableString.length(), (i18 == 0 || !c4466h2.f17273d) ? c4466h2.f17273d : false, c4466h2.f17273d, c4466h2.f17274e), i17, spannableString.length(), 33);
                                    InterfaceC3745w interfaceC3745w3 = AbstractC3743u.f13541a;
                                    StaticLayout mo6962a2 = AbstractC3743u.f13541a.mo6962a(new C3746x(spannableString, spannableString.length(), textPaint2, Integer.MAX_VALUE, m6891a, AbstractC3734l.m6928a(), Integer.MAX_VALUE, null, Integer.MAX_VALUE, 0, this.f13503b, 0, 0, 0, 0));
                                    fontMetricsInt = new Paint.FontMetricsInt();
                                    fontMetricsInt.ascent = mo6962a2.getLineAscent(i17);
                                    fontMetricsInt.descent = mo6962a2.getLineDescent(i17);
                                    fontMetricsInt.top = mo6962a2.getLineTop(i17);
                                    fontMetricsInt.bottom = mo6962a2.getLineBottom(i17);
                                }
                                this.f13514m = fontMetricsInt != null ? fontMetricsInt.bottom - ((int) (m6885e(i19) - m6887g(i19))) : 0;
                                this.f13513l = fontMetricsInt;
                                Layout layout2 = this.f13506e;
                                this.f13510i = AbstractC3489c.m6440T(layout2, i19, layout2.getPaint());
                                Layout layout3 = this.f13506e;
                                this.f13511j = AbstractC3489c.m6441U(layout3, i19, layout3.getPaint());
                            }
                        }
                        c4466hArr = null;
                        this.f13515n = c4466hArr;
                        if (c4466hArr != null) {
                        }
                        this.f13508g = Math.max((int) (j8 >> 32), (int) (j9 >> 32));
                        this.f13509h = Math.max((int) (j8 & 4294967295L), (int) (j9 & 4294967295L));
                        TextPaint textPaint22 = this.f13502a;
                        c4466hArr2 = this.f13515n;
                        i18 = this.f13507f - 1;
                        layout = this.f13506e;
                        if (layout.getLineStart(i18) == layout.getLineEnd(i18)) {
                            SpannableString spannableString2 = new SpannableString("\u200b");
                            if (c4466hArr2.length != 0) {
                            }
                        }
                        this.f13514m = fontMetricsInt != null ? fontMetricsInt.bottom - ((int) (m6885e(i19) - m6887g(i19))) : 0;
                        this.f13513l = fontMetricsInt;
                        Layout layout22 = this.f13506e;
                        this.f13510i = AbstractC3489c.m6440T(layout22, i19, layout22.getPaint());
                        Layout layout32 = this.f13506e;
                        this.f13511j = AbstractC3489c.m6441U(layout32, i19, layout32.getPaint());
                    }
                }
            }
            j8 = AbstractC3722B.f13519b;
            Paint.FontMetricsInt fontMetricsInt2 = null;
            if (mo6962a.getText() instanceof Spanned) {
            }
            c4466hArr = null;
            this.f13515n = c4466hArr;
            if (c4466hArr != null) {
            }
            this.f13508g = Math.max((int) (j8 >> 32), (int) (j9 >> 32));
            this.f13509h = Math.max((int) (j8 & 4294967295L), (int) (j9 & 4294967295L));
            TextPaint textPaint222 = this.f13502a;
            c4466hArr2 = this.f13515n;
            i18 = this.f13507f - 1;
            layout = this.f13506e;
            if (layout.getLineStart(i18) == layout.getLineEnd(i18)) {
            }
            this.f13514m = fontMetricsInt2 != null ? fontMetricsInt2.bottom - ((int) (m6885e(i19) - m6887g(i19))) : 0;
            this.f13513l = fontMetricsInt2;
            Layout layout222 = this.f13506e;
            this.f13510i = AbstractC3489c.m6440T(layout222, i19, layout222.getPaint());
            Layout layout322 = this.f13506e;
            this.f13511j = AbstractC3489c.m6441U(layout322, i19, layout322.getPaint());
        } catch (Throwable th) {
            Trace.endSection();
            throw th;
        }
    }

    /* renamed from: a */
    public final int m6881a() {
        boolean z8 = this.f13504c;
        Layout layout = this.f13506e;
        return (z8 ? layout.getLineBottom(this.f13507f - 1) : layout.getHeight()) + this.f13508g + this.f13509h + this.f13514m;
    }

    /* renamed from: b */
    public final float m6882b(int i8) {
        if (i8 == this.f13507f - 1) {
            return this.f13510i + this.f13511j;
        }
        return 0.0f;
    }

    /* renamed from: c */
    public final C0178b m6883c() {
        C0178b c0178b = this.f13517p;
        if (c0178b != null) {
            return c0178b;
        }
        C0178b c0178b2 = new C0178b(this.f13506e);
        this.f13517p = c0178b2;
        return c0178b2;
    }

    /* renamed from: d */
    public final float m6884d(int i8) {
        Paint.FontMetricsInt fontMetricsInt;
        return this.f13508g + ((i8 != this.f13507f + (-1) || (fontMetricsInt = this.f13513l) == null) ? this.f13506e.getLineBaseline(i8) : m6887g(i8) - fontMetricsInt.ascent);
    }

    /* renamed from: e */
    public final float m6885e(int i8) {
        Paint.FontMetricsInt fontMetricsInt;
        int i9 = this.f13507f;
        int i10 = i9 - 1;
        Layout layout = this.f13506e;
        if (i8 != i10 || (fontMetricsInt = this.f13513l) == null) {
            return this.f13508g + layout.getLineBottom(i8) + (i8 == i9 + (-1) ? this.f13509h : 0);
        }
        return layout.getLineBottom(i8 - 1) + fontMetricsInt.bottom;
    }

    /* renamed from: f */
    public final int m6886f(int i8) {
        Layout layout = this.f13506e;
        return layout.getEllipsisStart(i8) == 0 ? layout.getLineEnd(i8) : layout.getText().length();
    }

    /* renamed from: g */
    public final float m6887g(int i8) {
        return this.f13506e.getLineTop(i8) + (i8 == 0 ? 0 : this.f13508g);
    }

    /* renamed from: h */
    public final float m6888h(int i8, boolean z8) {
        return m6882b(this.f13506e.getLineForOffset(i8)) + m6883c().m440k(i8, true, z8);
    }

    /* renamed from: i */
    public final float m6889i(int i8, boolean z8) {
        return m6882b(this.f13506e.getLineForOffset(i8)) + m6883c().m440k(i8, false, z8);
    }

    /* renamed from: j */
    public final C1426f m6890j() {
        C1426f c1426f = this.f13505d;
        if (c1426f != null) {
            return c1426f;
        }
        Layout layout = this.f13506e;
        C1426f c1426f2 = new C1426f(layout.getText(), layout.getText().length(), this.f13502a.getTextLocale());
        this.f13505d = c1426f2;
        return c1426f2;
    }
}
