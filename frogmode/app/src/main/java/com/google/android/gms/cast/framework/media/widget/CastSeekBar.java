package com.google.android.gms.cast.framework.media.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import com.frogmode.skeleton.R;
import java.util.ArrayList;
import p049F5.AbstractC1098f;
import p075I5.C1788a;
import p075I5.C1789b;

/* loaded from: classes3.dex */
public class CastSeekBar extends View {

    /* renamed from: v */
    public static final /* synthetic */ int f26680v = 0;

    /* renamed from: m */
    public final C1788a f26681m;

    /* renamed from: n */
    public final ArrayList f26682n;

    /* renamed from: o */
    public final float f26683o;

    /* renamed from: p */
    public final float f26684p;

    /* renamed from: q */
    public final float f26685q;

    /* renamed from: r */
    public final Paint f26686r;

    /* renamed from: s */
    public final int f26687s;

    /* renamed from: t */
    public final int f26688t;

    /* renamed from: u */
    public final int f26689u;

    public CastSeekBar(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        this.f26682n = new ArrayList();
        setAccessibilityDelegate(new C1789b(this));
        Paint paint = new Paint(1);
        this.f26686r = paint;
        paint.setStyle(Paint.Style.FILL);
        this.f26683o = context.getResources().getDimension(R.dimen.cast_seek_bar_minimum_width);
        this.f26684p = context.getResources().getDimension(R.dimen.cast_seek_bar_minimum_height);
        this.f26685q = context.getResources().getDimension(R.dimen.cast_seek_bar_progress_height) / 2.0f;
        context.getResources().getDimension(R.dimen.cast_seek_bar_thumb_size);
        context.getResources().getDimension(R.dimen.cast_seek_bar_ad_break_minimum_width);
        this.f26681m = new C1788a();
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(null, AbstractC1098f.f3899a, R.attr.castExpandedControllerStyle, R.style.CastExpandedController);
        int resourceId = obtainStyledAttributes.getResourceId(18, 0);
        int resourceId2 = obtainStyledAttributes.getResourceId(20, 0);
        int resourceId3 = obtainStyledAttributes.getResourceId(23, 0);
        int resourceId4 = obtainStyledAttributes.getResourceId(0, 0);
        this.f26687s = context.getResources().getColor(resourceId);
        context.getResources().getColor(resourceId2);
        this.f26688t = context.getResources().getColor(resourceId3);
        this.f26689u = context.getResources().getColor(resourceId4);
        obtainStyledAttributes.recycle();
    }

    /* renamed from: a */
    public final void m11609a(Canvas canvas, int i8, int i9, int i10, int i11) {
        Paint paint = this.f26686r;
        paint.setColor(i11);
        float f8 = 1;
        float f9 = i10;
        float f10 = this.f26685q;
        canvas.drawRect((i8 / f8) * f9, -f10, (i9 / f8) * f9, f10, paint);
    }

    public int getMaxProgress() {
        this.f26681m.getClass();
        return 1;
    }

    public int getProgress() {
        this.f26681m.getClass();
        return 0;
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        CastSeekBar castSeekBar;
        Canvas canvas2;
        int i8;
        int i9;
        int save = canvas.save();
        canvas.translate(getPaddingLeft(), getPaddingTop());
        int measuredWidth = (getMeasuredWidth() - getPaddingLeft()) - getPaddingRight();
        int measuredHeight = (getMeasuredHeight() - getPaddingTop()) - getPaddingBottom();
        int progress = getProgress();
        int save2 = canvas.save();
        canvas.translate(0.0f, measuredHeight / 2);
        this.f26681m.getClass();
        int i10 = 0;
        int max = Math.max(0, 0);
        if (max > 0) {
            i8 = max;
            castSeekBar = this;
            canvas2 = canvas;
            castSeekBar.m11609a(canvas2, 0, i8, measuredWidth, this.f26688t);
        } else {
            castSeekBar = this;
            canvas2 = canvas;
            i8 = max;
        }
        if (progress > i8) {
            castSeekBar.m11609a(canvas2, i8, progress, measuredWidth, castSeekBar.f26687s);
            i9 = progress;
        } else {
            i9 = progress;
        }
        if (1 > i9) {
            castSeekBar.m11609a(canvas2, i9, 1, measuredWidth, castSeekBar.f26688t);
        }
        canvas2.restoreToCount(save2);
        ArrayList arrayList = castSeekBar.f26682n;
        if (arrayList != null && !arrayList.isEmpty()) {
            castSeekBar.f26686r.setColor(castSeekBar.f26689u);
            getMeasuredWidth();
            getPaddingLeft();
            getPaddingRight();
            int measuredHeight2 = (getMeasuredHeight() - getPaddingTop()) - getPaddingBottom();
            int save3 = canvas2.save();
            canvas2.translate(0.0f, measuredHeight2 / 2);
            int size = arrayList.size();
            while (i10 < size) {
                Object obj = arrayList.get(i10);
                i10++;
                if (obj != null) {
                    throw new ClassCastException();
                }
            }
            canvas2.restoreToCount(save3);
        }
        isEnabled();
        canvas2.restoreToCount(save);
    }

    @Override // android.view.View
    public final synchronized void onMeasure(int i8, int i9) {
        float paddingLeft = getPaddingLeft();
        setMeasuredDimension(View.resolveSizeAndState((int) (this.f26683o + paddingLeft + getPaddingRight()), i8, 0), View.resolveSizeAndState((int) (this.f26684p + getPaddingTop() + getPaddingBottom()), i9, 0));
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (!isEnabled()) {
            return false;
        }
        this.f26681m.getClass();
        return false;
    }
}
