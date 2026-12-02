package p132P3;

import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.AttributeSet;
import java.util.ArrayDeque;
import org.chromium.net.UrlRequest;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import p241b7.AbstractC6437i;
import p248c5.AbstractC6537b;
import p325l1.AbstractC9554b;
import p384s.C10825e;
import p442z0.AbstractC12295c;

/* renamed from: P3.q */
/* loaded from: classes3.dex */
public final class C3509q extends AbstractC3500h {

    /* renamed from: v */
    public static final PorterDuff.Mode f12755v = PorterDuff.Mode.SRC_IN;

    /* renamed from: n */
    public C3507o f12756n;

    /* renamed from: o */
    public PorterDuffColorFilter f12757o;

    /* renamed from: p */
    public ColorFilter f12758p;

    /* renamed from: q */
    public boolean f12759q;

    /* renamed from: r */
    public boolean f12760r;

    /* renamed from: s */
    public final float[] f12761s;

    /* renamed from: t */
    public final Matrix f12762t;

    /* renamed from: u */
    public final Rect f12763u;

    public C3509q() {
        this.f12760r = true;
        this.f12761s = new float[9];
        this.f12762t = new Matrix();
        this.f12763u = new Rect();
        C3507o c3507o = new C3507o();
        c3507o.f12744c = null;
        c3507o.f12745d = f12755v;
        c3507o.f12743b = new C3506n();
        this.f12756n = c3507o;
    }

    /* renamed from: a */
    public static C3509q m6502a(Resources resources, XmlResourceParser xmlResourceParser, AttributeSet attributeSet, Resources.Theme theme) {
        C3509q c3509q = new C3509q();
        c3509q.inflate(resources, xmlResourceParser, attributeSet, theme);
        return c3509q;
    }

    /* renamed from: b */
    public final PorterDuffColorFilter m6503b(ColorStateList colorStateList, PorterDuff.Mode mode) {
        if (colorStateList == null || mode == null) {
            return null;
        }
        return new PorterDuffColorFilter(colorStateList.getColorForState(getState(), 0), mode);
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean canApplyTheme() {
        Drawable drawable = this.f12700m;
        if (drawable == null) {
            return false;
        }
        drawable.canApplyTheme();
        return false;
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        Paint paint;
        Drawable drawable = this.f12700m;
        if (drawable != null) {
            drawable.draw(canvas);
            return;
        }
        Rect rect = this.f12763u;
        copyBounds(rect);
        if (rect.width() <= 0 || rect.height() <= 0) {
            return;
        }
        ColorFilter colorFilter = this.f12758p;
        if (colorFilter == null) {
            colorFilter = this.f12757o;
        }
        Matrix matrix = this.f12762t;
        canvas.getMatrix(matrix);
        float[] fArr = this.f12761s;
        matrix.getValues(fArr);
        float abs = Math.abs(fArr[0]);
        float abs2 = Math.abs(fArr[4]);
        float abs3 = Math.abs(fArr[1]);
        float abs4 = Math.abs(fArr[3]);
        if (abs3 != 0.0f || abs4 != 0.0f) {
            abs = 1.0f;
            abs2 = 1.0f;
        }
        int width = (int) (rect.width() * abs);
        int min = Math.min(2048, width);
        int min2 = Math.min(2048, (int) (rect.height() * abs2));
        if (min <= 0 || min2 <= 0) {
            return;
        }
        int save = canvas.save();
        canvas.translate(rect.left, rect.top);
        if (isAutoMirrored() && AbstractC6437i.m11017G(this) == 1) {
            canvas.translate(rect.width(), 0.0f);
            canvas.scale(-1.0f, 1.0f);
        }
        rect.offsetTo(0, 0);
        C3507o c3507o = this.f12756n;
        Bitmap bitmap = c3507o.f12747f;
        if (bitmap == null || min != bitmap.getWidth() || min2 != c3507o.f12747f.getHeight()) {
            c3507o.f12747f = Bitmap.createBitmap(min, min2, Bitmap.Config.ARGB_8888);
            c3507o.f12752k = true;
        }
        if (this.f12760r) {
            C3507o c3507o2 = this.f12756n;
            if (c3507o2.f12752k || c3507o2.f12748g != c3507o2.f12744c || c3507o2.f12749h != c3507o2.f12745d || c3507o2.f12751j != c3507o2.f12746e || c3507o2.f12750i != c3507o2.f12743b.getRootAlpha()) {
                C3507o c3507o3 = this.f12756n;
                c3507o3.f12747f.eraseColor(0);
                Canvas canvas2 = new Canvas(c3507o3.f12747f);
                C3506n c3506n = c3507o3.f12743b;
                c3506n.m6501a(c3506n.f12733g, C3506n.f12726p, canvas2, min, min2);
                C3507o c3507o4 = this.f12756n;
                c3507o4.f12748g = c3507o4.f12744c;
                c3507o4.f12749h = c3507o4.f12745d;
                c3507o4.f12750i = c3507o4.f12743b.getRootAlpha();
                c3507o4.f12751j = c3507o4.f12746e;
                c3507o4.f12752k = false;
            }
        } else {
            C3507o c3507o5 = this.f12756n;
            c3507o5.f12747f.eraseColor(0);
            Canvas canvas3 = new Canvas(c3507o5.f12747f);
            C3506n c3506n2 = c3507o5.f12743b;
            c3506n2.m6501a(c3506n2.f12733g, C3506n.f12726p, canvas3, min, min2);
        }
        C3507o c3507o6 = this.f12756n;
        if (c3507o6.f12743b.getRootAlpha() >= 255 && colorFilter == null) {
            paint = null;
        } else {
            if (c3507o6.f12753l == null) {
                Paint paint2 = new Paint();
                c3507o6.f12753l = paint2;
                paint2.setFilterBitmap(true);
            }
            c3507o6.f12753l.setAlpha(c3507o6.f12743b.getRootAlpha());
            c3507o6.f12753l.setColorFilter(colorFilter);
            paint = c3507o6.f12753l;
        }
        canvas.drawBitmap(c3507o6.f12747f, (Rect) null, rect, paint);
        canvas.restoreToCount(save);
    }

    @Override // android.graphics.drawable.Drawable
    public final int getAlpha() {
        Drawable drawable = this.f12700m;
        return drawable != null ? drawable.getAlpha() : this.f12756n.f12743b.getRootAlpha();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getChangingConfigurations() {
        Drawable drawable = this.f12700m;
        return drawable != null ? drawable.getChangingConfigurations() : super.getChangingConfigurations() | this.f12756n.getChangingConfigurations();
    }

    @Override // android.graphics.drawable.Drawable
    public final ColorFilter getColorFilter() {
        Drawable drawable = this.f12700m;
        return drawable != null ? drawable.getColorFilter() : this.f12758p;
    }

    @Override // android.graphics.drawable.Drawable
    public final Drawable.ConstantState getConstantState() {
        if (this.f12700m != null && Build.VERSION.SDK_INT >= 24) {
            return new C3508p(this.f12700m.getConstantState());
        }
        this.f12756n.f12742a = getChangingConfigurations();
        return this.f12756n;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicHeight() {
        Drawable drawable = this.f12700m;
        return drawable != null ? drawable.getIntrinsicHeight() : (int) this.f12756n.f12743b.f12735i;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicWidth() {
        Drawable drawable = this.f12700m;
        return drawable != null ? drawable.getIntrinsicWidth() : (int) this.f12756n.f12743b.f12734h;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        Drawable drawable = this.f12700m;
        if (drawable != null) {
            return drawable.getOpacity();
        }
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public final void inflate(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet) {
        Drawable drawable = this.f12700m;
        if (drawable != null) {
            drawable.inflate(resources, xmlPullParser, attributeSet);
        } else {
            inflate(resources, xmlPullParser, attributeSet, null);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void invalidateSelf() {
        Drawable drawable = this.f12700m;
        if (drawable != null) {
            drawable.invalidateSelf();
        } else {
            super.invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean isAutoMirrored() {
        Drawable drawable = this.f12700m;
        return drawable != null ? drawable.isAutoMirrored() : this.f12756n.f12746e;
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean isStateful() {
        Drawable drawable = this.f12700m;
        if (drawable != null) {
            return drawable.isStateful();
        }
        if (super.isStateful()) {
            return true;
        }
        C3507o c3507o = this.f12756n;
        if (c3507o == null) {
            return false;
        }
        C3506n c3506n = c3507o.f12743b;
        if (c3506n.f12740n == null) {
            c3506n.f12740n = Boolean.valueOf(c3506n.f12733g.mo6498a());
        }
        if (c3506n.f12740n.booleanValue()) {
            return true;
        }
        ColorStateList colorStateList = this.f12756n.f12744c;
        return colorStateList != null && colorStateList.isStateful();
    }

    @Override // android.graphics.drawable.Drawable
    public final Drawable mutate() {
        Drawable drawable = this.f12700m;
        if (drawable != null) {
            drawable.mutate();
            return this;
        }
        if (!this.f12759q && super.mutate() == this) {
            C3507o c3507o = this.f12756n;
            C3507o c3507o2 = new C3507o();
            c3507o2.f12744c = null;
            c3507o2.f12745d = f12755v;
            if (c3507o != null) {
                c3507o2.f12742a = c3507o.f12742a;
                C3506n c3506n = new C3506n(c3507o.f12743b);
                c3507o2.f12743b = c3506n;
                if (c3507o.f12743b.f12731e != null) {
                    c3506n.f12731e = new Paint(c3507o.f12743b.f12731e);
                }
                if (c3507o.f12743b.f12730d != null) {
                    c3507o2.f12743b.f12730d = new Paint(c3507o.f12743b.f12730d);
                }
                c3507o2.f12744c = c3507o.f12744c;
                c3507o2.f12745d = c3507o.f12745d;
                c3507o2.f12746e = c3507o.f12746e;
            }
            this.f12756n = c3507o2;
            this.f12759q = true;
        }
        return this;
    }

    @Override // android.graphics.drawable.Drawable
    public final void onBoundsChange(Rect rect) {
        Drawable drawable = this.f12700m;
        if (drawable != null) {
            drawable.setBounds(rect);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean onStateChange(int[] iArr) {
        boolean z8;
        PorterDuff.Mode mode;
        Drawable drawable = this.f12700m;
        if (drawable != null) {
            return drawable.setState(iArr);
        }
        C3507o c3507o = this.f12756n;
        ColorStateList colorStateList = c3507o.f12744c;
        if (colorStateList == null || (mode = c3507o.f12745d) == null) {
            z8 = false;
        } else {
            this.f12757o = m6503b(colorStateList, mode);
            invalidateSelf();
            z8 = true;
        }
        C3506n c3506n = c3507o.f12743b;
        if (c3506n.f12740n == null) {
            c3506n.f12740n = Boolean.valueOf(c3506n.f12733g.mo6498a());
        }
        if (c3506n.f12740n.booleanValue()) {
            boolean mo6499b = c3507o.f12743b.f12733g.mo6499b(iArr);
            c3507o.f12752k |= mo6499b;
            if (mo6499b) {
                invalidateSelf();
                return true;
            }
        }
        return z8;
    }

    @Override // android.graphics.drawable.Drawable
    public final void scheduleSelf(Runnable runnable, long j8) {
        Drawable drawable = this.f12700m;
        if (drawable != null) {
            drawable.scheduleSelf(runnable, j8);
        } else {
            super.scheduleSelf(runnable, j8);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i8) {
        Drawable drawable = this.f12700m;
        if (drawable != null) {
            drawable.setAlpha(i8);
        } else if (this.f12756n.f12743b.getRootAlpha() != i8) {
            this.f12756n.f12743b.setRootAlpha(i8);
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAutoMirrored(boolean z8) {
        Drawable drawable = this.f12700m;
        if (drawable != null) {
            drawable.setAutoMirrored(z8);
        } else {
            this.f12756n.f12746e = z8;
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        Drawable drawable = this.f12700m;
        if (drawable != null) {
            drawable.setColorFilter(colorFilter);
        } else {
            this.f12758p = colorFilter;
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setTint(int i8) {
        Drawable drawable = this.f12700m;
        if (drawable != null) {
            AbstractC6437i.m11025O(drawable, i8);
        } else {
            setTintList(ColorStateList.valueOf(i8));
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setTintList(ColorStateList colorStateList) {
        Drawable drawable = this.f12700m;
        if (drawable != null) {
            drawable.setTintList(colorStateList);
            return;
        }
        C3507o c3507o = this.f12756n;
        if (c3507o.f12744c != colorStateList) {
            c3507o.f12744c = colorStateList;
            this.f12757o = m6503b(colorStateList, c3507o.f12745d);
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setTintMode(PorterDuff.Mode mode) {
        Drawable drawable = this.f12700m;
        if (drawable != null) {
            drawable.setTintMode(mode);
            return;
        }
        C3507o c3507o = this.f12756n;
        if (c3507o.f12745d != mode) {
            c3507o.f12745d = mode;
            this.f12757o = m6503b(c3507o.f12744c, mode);
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean setVisible(boolean z8, boolean z9) {
        Drawable drawable = this.f12700m;
        return drawable != null ? drawable.setVisible(z8, z9) : super.setVisible(z8, z9);
    }

    @Override // android.graphics.drawable.Drawable
    public final void unscheduleSelf(Runnable runnable) {
        Drawable drawable = this.f12700m;
        if (drawable != null) {
            drawable.unscheduleSelf(runnable);
        } else {
            super.unscheduleSelf(runnable);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void inflate(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) {
        C3506n c3506n;
        int i8;
        Paint.Cap cap;
        Paint.Join join;
        Resources resources2 = resources;
        Drawable drawable = this.f12700m;
        if (drawable != null) {
            drawable.inflate(resources2, xmlPullParser, attributeSet, theme);
            return;
        }
        C3507o c3507o = this.f12756n;
        c3507o.f12743b = new C3506n();
        TypedArray m15841g = AbstractC9554b.m15841g(resources2, theme, attributeSet, AbstractC3493a.f12677a);
        C3507o c3507o2 = this.f12756n;
        C3506n c3506n2 = c3507o2.f12743b;
        int i9 = !AbstractC9554b.m15838d(xmlPullParser, "tintMode") ? -1 : m15841g.getInt(6, -1);
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        int i10 = 3;
        if (i9 == 3) {
            mode = PorterDuff.Mode.SRC_OVER;
        } else if (i9 != 5) {
            if (i9 != 9) {
                switch (i9) {
                    case UrlRequest.Status.READING_RESPONSE /* 14 */:
                        mode = PorterDuff.Mode.MULTIPLY;
                        break;
                    case AbstractC12295c.f51960e /* 15 */:
                        mode = PorterDuff.Mode.SCREEN;
                        break;
                    case 16:
                        mode = PorterDuff.Mode.ADD;
                        break;
                }
            } else {
                mode = PorterDuff.Mode.SRC_ATOP;
            }
        }
        c3507o2.f12745d = mode;
        ColorStateList m15835a = AbstractC9554b.m15835a(m15841g, xmlPullParser, theme);
        if (m15835a != null) {
            c3507o2.f12744c = m15835a;
        }
        boolean z8 = c3507o2.f12746e;
        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "autoMirrored") != null) {
            z8 = m15841g.getBoolean(5, z8);
        }
        c3507o2.f12746e = z8;
        float f8 = c3506n2.f12736j;
        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "viewportWidth") != null) {
            f8 = m15841g.getFloat(7, f8);
        }
        c3506n2.f12736j = f8;
        float f9 = c3506n2.f12737k;
        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "viewportHeight") != null) {
            f9 = m15841g.getFloat(8, f9);
        }
        c3506n2.f12737k = f9;
        if (c3506n2.f12736j <= 0.0f) {
            throw new XmlPullParserException(m15841g.getPositionDescription() + "<vector> tag requires viewportWidth > 0");
        }
        if (f9 > 0.0f) {
            c3506n2.f12734h = m15841g.getDimension(3, c3506n2.f12734h);
            int i11 = 2;
            float dimension = m15841g.getDimension(2, c3506n2.f12735i);
            c3506n2.f12735i = dimension;
            if (c3506n2.f12734h <= 0.0f) {
                throw new XmlPullParserException(m15841g.getPositionDescription() + "<vector> tag requires width > 0");
            }
            if (dimension > 0.0f) {
                float alpha = c3506n2.getAlpha();
                if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "alpha") != null) {
                    alpha = m15841g.getFloat(4, alpha);
                }
                c3506n2.setAlpha(alpha);
                String string = m15841g.getString(0);
                if (string != null) {
                    c3506n2.f12739m = string;
                    c3506n2.f12741o.put(string, c3506n2);
                }
                m15841g.recycle();
                c3507o.f12742a = getChangingConfigurations();
                c3507o.f12752k = true;
                C3507o c3507o3 = this.f12756n;
                C3506n c3506n3 = c3507o3.f12743b;
                ArrayDeque arrayDeque = new ArrayDeque();
                arrayDeque.push(c3506n3.f12733g);
                int eventType = xmlPullParser.getEventType();
                int depth = xmlPullParser.getDepth() + 1;
                boolean z9 = true;
                for (int i12 = 1; eventType != i12 && (xmlPullParser.getDepth() >= depth || eventType != i10); i12 = 1) {
                    if (eventType == i11) {
                        String name = xmlPullParser.getName();
                        C3503k c3503k = (C3503k) arrayDeque.peek();
                        boolean equals = "path".equals(name);
                        i8 = depth;
                        C10825e c10825e = c3506n3.f12741o;
                        if (equals) {
                            C3502j c3502j = new C3502j();
                            c3502j.f12702e = 0.0f;
                            c3502j.f12704g = 1.0f;
                            c3502j.f12705h = 1.0f;
                            c3506n = c3506n3;
                            c3502j.f12706i = 0.0f;
                            c3502j.f12707j = 1.0f;
                            c3502j.f12708k = 0.0f;
                            Paint.Cap cap2 = Paint.Cap.BUTT;
                            c3502j.f12709l = cap2;
                            Paint.Join join2 = Paint.Join.MITER;
                            c3502j.f12710m = join2;
                            c3502j.f12711n = 4.0f;
                            TypedArray m15841g2 = AbstractC9554b.m15841g(resources2, theme, attributeSet, AbstractC3493a.f12679c);
                            if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "pathData") != null) {
                                String string2 = m15841g2.getString(0);
                                if (string2 != null) {
                                    c3502j.f12724b = string2;
                                }
                                String string3 = m15841g2.getString(2);
                                if (string3 != null) {
                                    c3502j.f12723a = AbstractC6537b.m11519x(string3);
                                }
                                c3502j.f12703f = AbstractC9554b.m15836b(m15841g2, xmlPullParser, theme, "fillColor", 1);
                                float f10 = c3502j.f12705h;
                                if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "fillAlpha") != null) {
                                    f10 = m15841g2.getFloat(12, f10);
                                }
                                c3502j.f12705h = f10;
                                int i13 = xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "strokeLineCap") != null ? m15841g2.getInt(8, -1) : -1;
                                Paint.Cap cap3 = c3502j.f12709l;
                                if (i13 == 0) {
                                    cap = cap2;
                                } else if (i13 != 1) {
                                    cap = i13 != 2 ? cap3 : Paint.Cap.SQUARE;
                                } else {
                                    cap = Paint.Cap.ROUND;
                                }
                                c3502j.f12709l = cap;
                                int i14 = xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "strokeLineJoin") != null ? m15841g2.getInt(9, -1) : -1;
                                Paint.Join join3 = c3502j.f12710m;
                                if (i14 == 0) {
                                    join = join2;
                                } else if (i14 != 1) {
                                    join = i14 != 2 ? join3 : Paint.Join.BEVEL;
                                } else {
                                    join = Paint.Join.ROUND;
                                }
                                c3502j.f12710m = join;
                                float f11 = c3502j.f12711n;
                                if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "strokeMiterLimit") != null) {
                                    f11 = m15841g2.getFloat(10, f11);
                                }
                                c3502j.f12711n = f11;
                                c3502j.f12701d = AbstractC9554b.m15836b(m15841g2, xmlPullParser, theme, "strokeColor", 3);
                                float f12 = c3502j.f12704g;
                                if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "strokeAlpha") != null) {
                                    f12 = m15841g2.getFloat(11, f12);
                                }
                                c3502j.f12704g = f12;
                                float f13 = c3502j.f12702e;
                                if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "strokeWidth") != null) {
                                    f13 = m15841g2.getFloat(4, f13);
                                }
                                c3502j.f12702e = f13;
                                float f14 = c3502j.f12707j;
                                if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "trimPathEnd") != null) {
                                    f14 = m15841g2.getFloat(6, f14);
                                }
                                c3502j.f12707j = f14;
                                float f15 = c3502j.f12708k;
                                if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "trimPathOffset") != null) {
                                    f15 = m15841g2.getFloat(7, f15);
                                }
                                c3502j.f12708k = f15;
                                float f16 = c3502j.f12706i;
                                if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "trimPathStart") != null) {
                                    f16 = m15841g2.getFloat(5, f16);
                                }
                                c3502j.f12706i = f16;
                                int i15 = c3502j.f12725c;
                                if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "fillType") != null) {
                                    i15 = m15841g2.getInt(13, i15);
                                }
                                c3502j.f12725c = i15;
                            }
                            m15841g2.recycle();
                            c3503k.f12713b.add(c3502j);
                            if (c3502j.getPathName() != null) {
                                c10825e.put(c3502j.getPathName(), c3502j);
                            }
                            c3507o3.f12742a = c3507o3.f12742a;
                            z9 = false;
                        } else {
                            c3506n = c3506n3;
                            if ("clip-path".equals(name)) {
                                C3501i c3501i = new C3501i();
                                if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "pathData") != null) {
                                    TypedArray m15841g3 = AbstractC9554b.m15841g(resources2, theme, attributeSet, AbstractC3493a.f12680d);
                                    String string4 = m15841g3.getString(0);
                                    if (string4 != null) {
                                        c3501i.f12724b = string4;
                                    }
                                    String string5 = m15841g3.getString(1);
                                    if (string5 != null) {
                                        c3501i.f12723a = AbstractC6537b.m11519x(string5);
                                    }
                                    c3501i.f12725c = !AbstractC9554b.m15838d(xmlPullParser, "fillType") ? 0 : m15841g3.getInt(2, 0);
                                    m15841g3.recycle();
                                }
                                c3503k.f12713b.add(c3501i);
                                if (c3501i.getPathName() != null) {
                                    c10825e.put(c3501i.getPathName(), c3501i);
                                }
                                c3507o3.f12742a = c3507o3.f12742a;
                            } else if ("group".equals(name)) {
                                C3503k c3503k2 = new C3503k();
                                TypedArray m15841g4 = AbstractC9554b.m15841g(resources2, theme, attributeSet, AbstractC3493a.f12678b);
                                float f17 = c3503k2.f12714c;
                                if (AbstractC9554b.m15838d(xmlPullParser, "rotation")) {
                                    f17 = m15841g4.getFloat(5, f17);
                                }
                                c3503k2.f12714c = f17;
                                c3503k2.f12715d = m15841g4.getFloat(1, c3503k2.f12715d);
                                c3503k2.f12716e = m15841g4.getFloat(2, c3503k2.f12716e);
                                float f18 = c3503k2.f12717f;
                                if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "scaleX") != null) {
                                    f18 = m15841g4.getFloat(3, f18);
                                }
                                c3503k2.f12717f = f18;
                                float f19 = c3503k2.f12718g;
                                if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "scaleY") != null) {
                                    f19 = m15841g4.getFloat(4, f19);
                                }
                                c3503k2.f12718g = f19;
                                float f20 = c3503k2.f12719h;
                                if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "translateX") != null) {
                                    f20 = m15841g4.getFloat(6, f20);
                                }
                                c3503k2.f12719h = f20;
                                float f21 = c3503k2.f12720i;
                                if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "translateY") != null) {
                                    f21 = m15841g4.getFloat(7, f21);
                                }
                                c3503k2.f12720i = f21;
                                String string6 = m15841g4.getString(0);
                                if (string6 != null) {
                                    c3503k2.f12722k = string6;
                                }
                                c3503k2.m6500c();
                                m15841g4.recycle();
                                c3503k.f12713b.add(c3503k2);
                                arrayDeque.push(c3503k2);
                                if (c3503k2.getGroupName() != null) {
                                    c10825e.put(c3503k2.getGroupName(), c3503k2);
                                }
                                c3507o3.f12742a = c3507o3.f12742a;
                            }
                        }
                    } else {
                        c3506n = c3506n3;
                        i8 = depth;
                        if (eventType == 3 && "group".equals(xmlPullParser.getName())) {
                            arrayDeque.pop();
                        }
                    }
                    eventType = xmlPullParser.next();
                    resources2 = resources;
                    c3506n3 = c3506n;
                    depth = i8;
                    i11 = 2;
                    i10 = 3;
                }
                if (!z9) {
                    this.f12757o = m6503b(c3507o.f12744c, c3507o.f12745d);
                    return;
                }
                throw new XmlPullParserException("no path defined");
            }
            throw new XmlPullParserException(m15841g.getPositionDescription() + "<vector> tag requires height > 0");
        }
        throw new XmlPullParserException(m15841g.getPositionDescription() + "<vector> tag requires viewportHeight > 0");
    }

    public C3509q(C3507o c3507o) {
        this.f12760r = true;
        this.f12761s = new float[9];
        this.f12762t = new Matrix();
        this.f12763u = new Rect();
        this.f12756n = c3507o;
        this.f12757o = m6503b(c3507o.f12744c, c3507o.f12745d);
    }
}
