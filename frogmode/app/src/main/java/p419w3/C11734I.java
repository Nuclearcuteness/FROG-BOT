package p419w3;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Rect;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;

/* renamed from: w3.I */
/* loaded from: classes3.dex */
public final class C11734I {

    /* renamed from: A */
    public int f49642A;

    /* renamed from: B */
    public int f49643B;

    /* renamed from: C */
    public int f49644C;

    /* renamed from: D */
    public int f49645D;

    /* renamed from: E */
    public StaticLayout f49646E;

    /* renamed from: F */
    public StaticLayout f49647F;

    /* renamed from: G */
    public int f49648G;

    /* renamed from: H */
    public int f49649H;

    /* renamed from: I */
    public int f49650I;

    /* renamed from: J */
    public Rect f49651J;

    /* renamed from: a */
    public final float f49652a;

    /* renamed from: b */
    public final float f49653b;

    /* renamed from: c */
    public final float f49654c;

    /* renamed from: d */
    public final float f49655d;

    /* renamed from: e */
    public final float f49656e;

    /* renamed from: f */
    public final TextPaint f49657f;

    /* renamed from: g */
    public final Paint f49658g;

    /* renamed from: h */
    public final Paint f49659h;

    /* renamed from: i */
    public CharSequence f49660i;

    /* renamed from: j */
    public Layout.Alignment f49661j;

    /* renamed from: k */
    public Bitmap f49662k;

    /* renamed from: l */
    public float f49663l;

    /* renamed from: m */
    public int f49664m;

    /* renamed from: n */
    public int f49665n;

    /* renamed from: o */
    public float f49666o;

    /* renamed from: p */
    public int f49667p;

    /* renamed from: q */
    public float f49668q;

    /* renamed from: r */
    public float f49669r;

    /* renamed from: s */
    public int f49670s;

    /* renamed from: t */
    public int f49671t;

    /* renamed from: u */
    public int f49672u;

    /* renamed from: v */
    public int f49673v;

    /* renamed from: w */
    public int f49674w;

    /* renamed from: x */
    public float f49675x;

    /* renamed from: y */
    public float f49676y;

    /* renamed from: z */
    public float f49677z;

    public C11734I(Context context) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(null, new int[]{R.attr.lineSpacingExtra, R.attr.lineSpacingMultiplier}, 0, 0);
        this.f49656e = obtainStyledAttributes.getDimensionPixelSize(0, 0);
        this.f49655d = obtainStyledAttributes.getFloat(1, 1.0f);
        obtainStyledAttributes.recycle();
        float round = Math.round((context.getResources().getDisplayMetrics().densityDpi * 2.0f) / 160.0f);
        this.f49652a = round;
        this.f49653b = round;
        this.f49654c = round;
        TextPaint textPaint = new TextPaint();
        this.f49657f = textPaint;
        textPaint.setAntiAlias(true);
        textPaint.setSubpixelText(true);
        Paint paint = new Paint();
        this.f49658g = paint;
        paint.setAntiAlias(true);
        paint.setStyle(Paint.Style.FILL);
        Paint paint2 = new Paint();
        this.f49659h = paint2;
        paint2.setAntiAlias(true);
        paint2.setFilterBitmap(true);
    }

    /* renamed from: a */
    public final void m18956a(Canvas canvas, boolean z8) {
        Canvas canvas2;
        if (!z8) {
            this.f49651J.getClass();
            this.f49662k.getClass();
            canvas.drawBitmap(this.f49662k, (Rect) null, this.f49651J, this.f49659h);
            return;
        }
        StaticLayout staticLayout = this.f49646E;
        StaticLayout staticLayout2 = this.f49647F;
        if (staticLayout == null || staticLayout2 == null) {
            return;
        }
        int save = canvas.save();
        canvas.translate(this.f49648G, this.f49649H);
        if (Color.alpha(this.f49672u) > 0) {
            Paint paint = this.f49658g;
            paint.setColor(this.f49672u);
            canvas2 = canvas;
            canvas2.drawRect(-this.f49650I, 0.0f, staticLayout.getWidth() + this.f49650I, staticLayout.getHeight(), paint);
        } else {
            canvas2 = canvas;
        }
        int i8 = this.f49674w;
        TextPaint textPaint = this.f49657f;
        if (i8 == 1) {
            textPaint.setStrokeJoin(Paint.Join.ROUND);
            textPaint.setStrokeWidth(this.f49652a);
            textPaint.setColor(this.f49673v);
            textPaint.setStyle(Paint.Style.FILL_AND_STROKE);
            staticLayout2.draw(canvas2);
        } else {
            float f8 = this.f49653b;
            if (i8 == 2) {
                float f9 = this.f49654c;
                textPaint.setShadowLayer(f8, f9, f9, this.f49673v);
            } else if (i8 == 3 || i8 == 4) {
                boolean z9 = i8 == 3;
                int i9 = z9 ? -1 : this.f49673v;
                int i10 = z9 ? this.f49673v : -1;
                float f10 = f8 / 2.0f;
                textPaint.setColor(this.f49670s);
                textPaint.setStyle(Paint.Style.FILL);
                float f11 = -f10;
                textPaint.setShadowLayer(f8, f11, f11, i9);
                staticLayout2.draw(canvas2);
                textPaint.setShadowLayer(f8, f10, f10, i10);
            }
        }
        textPaint.setColor(this.f49670s);
        textPaint.setStyle(Paint.Style.FILL);
        staticLayout.draw(canvas2);
        textPaint.setShadowLayer(0.0f, 0.0f, 0.0f, 0);
        canvas2.restoreToCount(save);
    }
}
