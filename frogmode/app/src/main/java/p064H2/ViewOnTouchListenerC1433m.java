package p064H2;

import android.content.Context;
import android.graphics.PointF;
import android.opengl.Matrix;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;

/* renamed from: H2.m */
/* loaded from: classes3.dex */
public final class ViewOnTouchListenerC1433m extends GestureDetector.SimpleOnGestureListener implements View.OnTouchListener, InterfaceC1423c {

    /* renamed from: o */
    public final C1431k f5012o;

    /* renamed from: q */
    public final GestureDetector f5014q;

    /* renamed from: m */
    public final PointF f5010m = new PointF();

    /* renamed from: n */
    public final PointF f5011n = new PointF();

    /* renamed from: p */
    public final float f5013p = 25.0f;

    /* renamed from: r */
    public volatile float f5015r = 3.1415927f;

    public ViewOnTouchListenerC1433m(Context context, C1431k c1431k) {
        this.f5012o = c1431k;
        this.f5014q = new GestureDetector(context, this);
    }

    @Override // p064H2.InterfaceC1423c
    /* renamed from: a */
    public final void mo3107a(float f8, float[] fArr) {
        this.f5015r = -f8;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public final boolean onDown(MotionEvent motionEvent) {
        this.f5010m.set(motionEvent.getX(), motionEvent.getY());
        return true;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public final boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f8, float f9) {
        float x4 = (motionEvent2.getX() - this.f5010m.x) / this.f5013p;
        float y8 = motionEvent2.getY();
        PointF pointF = this.f5010m;
        float f10 = (y8 - pointF.y) / this.f5013p;
        pointF.set(motionEvent2.getX(), motionEvent2.getY());
        double d8 = this.f5015r;
        float cos = (float) Math.cos(d8);
        float sin = (float) Math.sin(d8);
        PointF pointF2 = this.f5011n;
        pointF2.x -= (cos * x4) - (sin * f10);
        float f11 = (cos * f10) + (sin * x4) + pointF2.y;
        pointF2.y = f11;
        pointF2.y = Math.max(-45.0f, Math.min(45.0f, f11));
        C1431k c1431k = this.f5012o;
        PointF pointF3 = this.f5011n;
        synchronized (c1431k) {
            float f12 = pointF3.y;
            c1431k.f4994s = f12;
            Matrix.setRotateM(c1431k.f4992q, 0, -f12, (float) Math.cos(c1431k.f4995t), (float) Math.sin(c1431k.f4995t), 0.0f);
            Matrix.setRotateM(c1431k.f4993r, 0, -pointF3.x, 0.0f, 1.0f, 0.0f);
        }
        return true;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public final boolean onSingleTapUp(MotionEvent motionEvent) {
        return this.f5012o.f4998w.performClick();
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        return this.f5014q.onTouchEvent(motionEvent);
    }
}
