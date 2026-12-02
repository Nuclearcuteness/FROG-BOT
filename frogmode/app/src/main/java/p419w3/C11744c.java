package p419w3;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Rect;
import android.text.Layout;
import android.text.SpannableStringBuilder;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.BackgroundColorSpan;
import android.text.style.ForegroundColorSpan;
import android.view.View;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import p190W1.C5213a;
import p190W1.C5214b;
import p199X1.AbstractC5622e;
import p247c4.AbstractC6513v;
import p304j$.util.Objects;

/* renamed from: w3.c */
/* loaded from: classes3.dex */
public final class C11744c extends View implements InterfaceC11735J {

    /* renamed from: m */
    public final ArrayList f49690m;

    /* renamed from: n */
    public List f49691n;

    /* renamed from: o */
    public int f49692o;

    /* renamed from: p */
    public float f49693p;

    /* renamed from: q */
    public C11745d f49694q;

    /* renamed from: r */
    public float f49695r;

    public C11744c(Context context) {
        super(context, null);
        this.f49690m = new ArrayList();
        this.f49691n = Collections.EMPTY_LIST;
        this.f49692o = 0;
        this.f49693p = 0.0533f;
        this.f49694q = C11745d.f49696g;
        this.f49695r = 0.08f;
    }

    @Override // p419w3.InterfaceC11735J
    /* renamed from: a */
    public final void mo18957a(List list, C11745d c11745d, float f8, int i8, float f9) {
        this.f49691n = list;
        this.f49694q = c11745d;
        this.f49693p = f8;
        this.f49692o = i8;
        this.f49695r = f9;
        while (true) {
            ArrayList arrayList = this.f49690m;
            if (arrayList.size() >= list.size()) {
                invalidate();
                return;
            }
            arrayList.add(new C11734I(getContext()));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:135:0x0478  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x047b  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void dispatchDraw(Canvas canvas) {
        float f8;
        int i8;
        int i9;
        int i10;
        float f9;
        int i11;
        int i12;
        int i13;
        float f10;
        int i14;
        float f11;
        TextPaint textPaint;
        int i15;
        int i16;
        int i17;
        int i18;
        C11744c c11744c = this;
        List list = c11744c.f49691n;
        if (list.isEmpty()) {
            return;
        }
        int height = c11744c.getHeight();
        int paddingLeft = c11744c.getPaddingLeft();
        int paddingTop = c11744c.getPaddingTop();
        int width = c11744c.getWidth() - c11744c.getPaddingRight();
        int paddingBottom = height - c11744c.getPaddingBottom();
        if (paddingBottom <= paddingTop || width <= paddingLeft) {
            return;
        }
        int i19 = paddingBottom - paddingTop;
        float m11405J = AbstractC6513v.m11405J(c11744c.f49692o, c11744c.f49693p, height, i19);
        if (m11405J <= 0.0f) {
            return;
        }
        int size = list.size();
        int i20 = 0;
        while (i20 < size) {
            C5214b c5214b = (C5214b) list.get(i20);
            if (c5214b.f21016p != Integer.MIN_VALUE) {
                C5213a m8697a = c5214b.m8697a();
                m8697a.f20970h = -3.4028235E38f;
                m8697a.f20971i = Integer.MIN_VALUE;
                m8697a.f20965c = null;
                int i21 = c5214b.f21006f;
                f8 = -3.4028235E38f;
                float f12 = c5214b.f21005e;
                if (i21 == 0) {
                    m8697a.f20967e = 1.0f - f12;
                    m8697a.f20968f = 0;
                } else {
                    m8697a.f20967e = (-f12) - 1.0f;
                    m8697a.f20968f = 1;
                }
                int i22 = c5214b.f21007g;
                if (i22 == 0) {
                    m8697a.f20969g = 2;
                } else if (i22 == 2) {
                    m8697a.f20969g = 0;
                }
                c5214b = m8697a.m8695a();
            } else {
                f8 = -3.4028235E38f;
            }
            float m11405J2 = AbstractC6513v.m11405J(c5214b.f21014n, c5214b.f21015o, height, i19);
            C11734I c11734i = (C11734I) c11744c.f49690m.get(i20);
            C11745d c11745d = c11744c.f49694q;
            List list2 = list;
            float f13 = c11744c.f49695r;
            c11734i.getClass();
            Bitmap bitmap = c5214b.f21004d;
            int i23 = height;
            boolean z8 = bitmap == null;
            int i24 = i19;
            CharSequence charSequence = c5214b.f21001a;
            if (!z8) {
                i8 = size;
                i9 = -16777216;
            } else if (TextUtils.isEmpty(charSequence)) {
                i12 = paddingLeft;
                i13 = paddingTop;
                f9 = m11405J;
                i8 = size;
                i10 = i20;
                i20 = i10 + 1;
                c11744c = this;
                list = list2;
                height = i23;
                i19 = i24;
                size = i8;
                m11405J = f9;
                paddingLeft = i12;
                paddingTop = i13;
            } else {
                i8 = size;
                i9 = c5214b.f21012l ? c5214b.f21013m : c11745d.f49699c;
            }
            i10 = i20;
            CharSequence charSequence2 = c11734i.f49660i;
            TextPaint textPaint2 = c11734i.f49657f;
            float f14 = c5214b.f21011k;
            f9 = m11405J;
            float f15 = c5214b.f21010j;
            int i25 = c5214b.f21009i;
            float f16 = c5214b.f21008h;
            int i26 = c5214b.f21007g;
            int i27 = c5214b.f21006f;
            float f17 = c5214b.f21005e;
            Layout.Alignment alignment = c5214b.f21002b;
            if ((charSequence2 == charSequence || (charSequence2 != null && charSequence2.equals(charSequence))) && Objects.equals(c11734i.f49661j, alignment) && c11734i.f49662k == bitmap && c11734i.f49663l == f17 && c11734i.f49664m == i27) {
                i11 = i26;
                if (Integer.valueOf(c11734i.f49665n).equals(Integer.valueOf(i11)) && c11734i.f49666o == f16 && Integer.valueOf(c11734i.f49667p).equals(Integer.valueOf(i25)) && c11734i.f49668q == f15 && c11734i.f49669r == f14 && c11734i.f49670s == c11745d.f49697a && c11734i.f49671t == c11745d.f49698b && c11734i.f49672u == i9 && c11734i.f49674w == c11745d.f49700d && c11734i.f49673v == c11745d.f49701e && Objects.equals(textPaint2.getTypeface(), c11745d.f49702f) && c11734i.f49675x == f9 && c11734i.f49676y == m11405J2 && c11734i.f49677z == f13 && c11734i.f49642A == paddingLeft && c11734i.f49643B == paddingTop && c11734i.f49644C == width && c11734i.f49645D == paddingBottom) {
                    c11734i.m18956a(canvas, z8);
                    i12 = paddingLeft;
                    i13 = paddingTop;
                    i20 = i10 + 1;
                    c11744c = this;
                    list = list2;
                    height = i23;
                    i19 = i24;
                    size = i8;
                    m11405J = f9;
                    paddingLeft = i12;
                    paddingTop = i13;
                }
            } else {
                i11 = i26;
            }
            c11734i.f49660i = charSequence;
            c11734i.f49661j = alignment;
            c11734i.f49662k = bitmap;
            c11734i.f49663l = f17;
            c11734i.f49664m = i27;
            c11734i.f49665n = i11;
            c11734i.f49666o = f16;
            c11734i.f49667p = i25;
            c11734i.f49668q = f15;
            c11734i.f49669r = f14;
            c11734i.f49670s = c11745d.f49697a;
            c11734i.f49671t = c11745d.f49698b;
            c11734i.f49672u = i9;
            c11734i.f49674w = c11745d.f49700d;
            c11734i.f49673v = c11745d.f49701e;
            textPaint2.setTypeface(c11745d.f49702f);
            c11734i.f49675x = f9;
            c11734i.f49676y = m11405J2;
            c11734i.f49677z = f13;
            c11734i.f49642A = paddingLeft;
            c11734i.f49643B = paddingTop;
            c11734i.f49644C = width;
            c11734i.f49645D = paddingBottom;
            if (z8) {
                c11734i.f49660i.getClass();
                CharSequence charSequence3 = c11734i.f49660i;
                SpannableStringBuilder spannableStringBuilder = charSequence3 instanceof SpannableStringBuilder ? (SpannableStringBuilder) charSequence3 : new SpannableStringBuilder(c11734i.f49660i);
                int i28 = c11734i.f49644C - c11734i.f49642A;
                int i29 = c11734i.f49645D - c11734i.f49643B;
                textPaint2.setTextSize(c11734i.f49675x);
                int i30 = (int) ((c11734i.f49675x * 0.125f) + 0.5f);
                int i31 = i30 * 2;
                int i32 = i28 - i31;
                float f18 = c11734i.f49668q;
                if (f18 != f8) {
                    i32 = (int) (i32 * f18);
                }
                int i33 = i32;
                if (i33 <= 0) {
                    AbstractC5622e.m9364k("SubtitlePainter", "Skipped drawing subtitle cue (insufficient space)");
                    f9 = f9;
                    i12 = paddingLeft;
                    i13 = paddingTop;
                } else {
                    f9 = f9;
                    if (c11734i.f49676y > 0.0f) {
                        textPaint = textPaint2;
                        i12 = paddingLeft;
                        i15 = 0;
                        spannableStringBuilder.setSpan(new AbsoluteSizeSpan((int) c11734i.f49676y), 0, spannableStringBuilder.length(), 16711680);
                    } else {
                        textPaint = textPaint2;
                        i12 = paddingLeft;
                        i15 = 0;
                    }
                    SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(spannableStringBuilder);
                    if (c11734i.f49674w == 1) {
                        ForegroundColorSpan[] foregroundColorSpanArr = (ForegroundColorSpan[]) spannableStringBuilder2.getSpans(i15, spannableStringBuilder2.length(), ForegroundColorSpan.class);
                        int i34 = 0;
                        for (int length = foregroundColorSpanArr.length; i34 < length; length = length) {
                            spannableStringBuilder2.removeSpan(foregroundColorSpanArr[i34]);
                            i34++;
                        }
                    }
                    if (Color.alpha(c11734i.f49671t) > 0) {
                        int i35 = c11734i.f49674w;
                        if (i35 == 0 || i35 == 2) {
                            i13 = paddingTop;
                            spannableStringBuilder.setSpan(new BackgroundColorSpan(c11734i.f49671t), 0, spannableStringBuilder.length(), 16711680);
                        } else {
                            i13 = paddingTop;
                            spannableStringBuilder2.setSpan(new BackgroundColorSpan(c11734i.f49671t), 0, spannableStringBuilder2.length(), 16711680);
                        }
                    } else {
                        i13 = paddingTop;
                    }
                    Layout.Alignment alignment2 = c11734i.f49661j;
                    if (alignment2 == null) {
                        alignment2 = Layout.Alignment.ALIGN_CENTER;
                    }
                    Layout.Alignment alignment3 = alignment2;
                    SpannableStringBuilder spannableStringBuilder3 = spannableStringBuilder;
                    StaticLayout staticLayout = new StaticLayout(spannableStringBuilder3, textPaint, i33, alignment3, c11734i.f49655d, c11734i.f49656e, true);
                    c11734i.f49646E = staticLayout;
                    int height2 = staticLayout.getHeight();
                    int lineCount = c11734i.f49646E.getLineCount();
                    int i36 = 0;
                    int i37 = 0;
                    while (i36 < lineCount) {
                        i37 = Math.max((int) Math.ceil(c11734i.f49646E.getLineWidth(i36)), i37);
                        i36++;
                        height2 = height2;
                        lineCount = lineCount;
                        spannableStringBuilder2 = spannableStringBuilder2;
                    }
                    SpannableStringBuilder spannableStringBuilder4 = spannableStringBuilder2;
                    int i38 = height2;
                    int i39 = ((c11734i.f49668q == f8 || i37 >= i33) ? i37 : i33) + i31;
                    float f19 = c11734i.f49666o;
                    if (f19 != f8) {
                        int round = Math.round(i28 * f19);
                        int i40 = c11734i.f49642A;
                        int i41 = round + i40;
                        int i42 = c11734i.f49667p;
                        if (i42 == 1) {
                            i41 = ((i41 * 2) - i39) / 2;
                        } else if (i42 == 2) {
                            i41 -= i39;
                        }
                        i16 = Math.max(i41, i40);
                        i17 = Math.min(i16 + i39, c11734i.f49644C);
                    } else {
                        i16 = c11734i.f49642A + ((i28 - i39) / 2);
                        i17 = i16 + i39;
                    }
                    int i43 = i17 - i16;
                    if (i43 <= 0) {
                        AbstractC5622e.m9364k("SubtitlePainter", "Skipped drawing subtitle cue (invalid horizontal positioning)");
                    } else {
                        float f20 = c11734i.f49663l;
                        if (f20 != f8) {
                            if (c11734i.f49664m == 0) {
                                i18 = Math.round(i29 * f20) + c11734i.f49643B;
                                int i44 = c11734i.f49665n;
                                if (i44 == 2) {
                                    i18 -= i38;
                                } else if (i44 == 1) {
                                    i18 = ((i18 * 2) - i38) / 2;
                                }
                            } else {
                                int lineBottom = c11734i.f49646E.getLineBottom(0) - c11734i.f49646E.getLineTop(0);
                                float f21 = c11734i.f49663l;
                                i18 = f21 >= 0.0f ? Math.round(f21 * lineBottom) + c11734i.f49643B : (Math.round((f21 + 1.0f) * lineBottom) + c11734i.f49645D) - i38;
                            }
                            int i45 = i18 + i38;
                            int i46 = c11734i.f49645D;
                            if (i45 > i46) {
                                i18 = i46 - i38;
                            } else {
                                int i47 = c11734i.f49643B;
                                if (i18 < i47) {
                                    i18 = i47;
                                }
                            }
                        } else {
                            i18 = (c11734i.f49645D - i38) - ((int) (i29 * c11734i.f49677z));
                        }
                        c11734i.f49646E = new StaticLayout(spannableStringBuilder3, textPaint, i43, alignment3, c11734i.f49655d, c11734i.f49656e, true);
                        c11734i.f49647F = new StaticLayout(spannableStringBuilder4, textPaint, i43, alignment3, c11734i.f49655d, c11734i.f49656e, true);
                        c11734i.f49648G = i16;
                        c11734i.f49649H = i18;
                        c11734i.f49650I = i30;
                    }
                }
            } else {
                f9 = f9;
                i12 = paddingLeft;
                i13 = paddingTop;
                c11734i.f49662k.getClass();
                Bitmap bitmap2 = c11734i.f49662k;
                int i48 = c11734i.f49644C;
                int i49 = c11734i.f49642A;
                int i50 = c11734i.f49645D;
                int i51 = c11734i.f49643B;
                float f22 = i48 - i49;
                float f23 = (c11734i.f49666o * f22) + i49;
                float f24 = i50 - i51;
                float f25 = (c11734i.f49663l * f24) + i51;
                int round2 = Math.round(f22 * c11734i.f49668q);
                float f26 = c11734i.f49669r;
                int round3 = f26 != f8 ? Math.round(f24 * f26) : Math.round((bitmap2.getHeight() / bitmap2.getWidth()) * round2);
                int i52 = c11734i.f49667p;
                if (i52 == 2) {
                    f10 = round2;
                } else {
                    if (i52 == 1) {
                        f10 = round2 / 2;
                    }
                    int round4 = Math.round(f23);
                    i14 = c11734i.f49665n;
                    if (i14 != 2) {
                        f11 = round3;
                    } else {
                        if (i14 == 1) {
                            f11 = round3 / 2;
                        }
                        int round5 = Math.round(f25);
                        c11734i.f49651J = new Rect(round4, round5, round2 + round4, round3 + round5);
                    }
                    f25 -= f11;
                    int round52 = Math.round(f25);
                    c11734i.f49651J = new Rect(round4, round52, round2 + round4, round3 + round52);
                }
                f23 -= f10;
                int round42 = Math.round(f23);
                i14 = c11734i.f49665n;
                if (i14 != 2) {
                }
                f25 -= f11;
                int round522 = Math.round(f25);
                c11734i.f49651J = new Rect(round42, round522, round2 + round42, round3 + round522);
            }
            c11734i.m18956a(canvas, z8);
            i20 = i10 + 1;
            c11744c = this;
            list = list2;
            height = i23;
            i19 = i24;
            size = i8;
            m11405J = f9;
            paddingLeft = i12;
            paddingTop = i13;
        }
    }
}
