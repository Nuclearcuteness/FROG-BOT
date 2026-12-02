package p417w1;

import android.content.res.Resources;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.AnimationUtils;
import android.widget.ListView;
import java.util.WeakHashMap;
import p037E2.RunnableC0732n;
import p358p.C10476r0;
import p394t1.AbstractC10914J;

/* renamed from: w1.d */
/* loaded from: classes3.dex */
public final class ViewOnTouchListenerC11713d implements View.OnTouchListener {

    /* renamed from: D */
    public static final int f49561D = ViewConfiguration.getTapTimeout();

    /* renamed from: A */
    public boolean f49562A;

    /* renamed from: B */
    public boolean f49563B;

    /* renamed from: C */
    public final C10476r0 f49564C;

    /* renamed from: m */
    public final C11710a f49565m;

    /* renamed from: n */
    public final AccelerateInterpolator f49566n;

    /* renamed from: o */
    public final ListView f49567o;

    /* renamed from: p */
    public RunnableC0732n f49568p;

    /* renamed from: q */
    public final float[] f49569q;

    /* renamed from: r */
    public final float[] f49570r;

    /* renamed from: s */
    public final int f49571s;

    /* renamed from: t */
    public final int f49572t;

    /* renamed from: u */
    public final float[] f49573u;

    /* renamed from: v */
    public final float[] f49574v;

    /* renamed from: w */
    public final float[] f49575w;

    /* renamed from: x */
    public boolean f49576x;

    /* renamed from: y */
    public boolean f49577y;

    /* renamed from: z */
    public boolean f49578z;

    public ViewOnTouchListenerC11713d(C10476r0 c10476r0) {
        C11710a c11710a = new C11710a();
        c11710a.f49556e = Long.MIN_VALUE;
        c11710a.f49558g = -1L;
        c11710a.f49557f = 0L;
        this.f49565m = c11710a;
        this.f49566n = new AccelerateInterpolator();
        float[] fArr = {0.0f, 0.0f};
        this.f49569q = fArr;
        float[] fArr2 = {Float.MAX_VALUE, Float.MAX_VALUE};
        this.f49570r = fArr2;
        float[] fArr3 = {0.0f, 0.0f};
        this.f49573u = fArr3;
        float[] fArr4 = {0.0f, 0.0f};
        this.f49574v = fArr4;
        float[] fArr5 = {Float.MAX_VALUE, Float.MAX_VALUE};
        this.f49575w = fArr5;
        this.f49567o = c10476r0;
        float f8 = Resources.getSystem().getDisplayMetrics().density;
        float f9 = ((int) ((1575.0f * f8) + 0.5f)) / 1000.0f;
        fArr5[0] = f9;
        fArr5[1] = f9;
        float f10 = ((int) ((f8 * 315.0f) + 0.5f)) / 1000.0f;
        fArr4[0] = f10;
        fArr4[1] = f10;
        this.f49571s = 1;
        fArr2[0] = Float.MAX_VALUE;
        fArr2[1] = Float.MAX_VALUE;
        fArr[0] = 0.2f;
        fArr[1] = 0.2f;
        fArr3[0] = 0.001f;
        fArr3[1] = 0.001f;
        this.f49572t = f49561D;
        c11710a.f49552a = 500;
        c11710a.f49553b = 500;
        this.f49564C = c10476r0;
    }

    /* renamed from: b */
    public static float m18927b(float f8, float f9, float f10) {
        return f8 > f10 ? f10 : f8 < f9 ? f9 : f8;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x003c A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:9:0x003d  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final float m18928a(float f8, float f9, float f10, int i8) {
        float f11;
        float interpolation;
        float m18927b = m18927b(this.f49569q[i8] * f9, 0.0f, this.f49570r[i8]);
        float m18929c = m18929c(f9 - f8, m18927b) - m18929c(f8, m18927b);
        AccelerateInterpolator accelerateInterpolator = this.f49566n;
        if (m18929c < 0.0f) {
            interpolation = -accelerateInterpolator.getInterpolation(-m18929c);
        } else {
            if (m18929c <= 0.0f) {
                f11 = 0.0f;
                if (f11 != 0.0f) {
                    return 0.0f;
                }
                float f12 = this.f49573u[i8];
                float f13 = this.f49574v[i8];
                float f14 = this.f49575w[i8];
                float f15 = f12 * f10;
                return f11 > 0.0f ? m18927b(f11 * f15, f13, f14) : -m18927b((-f11) * f15, f13, f14);
            }
            interpolation = accelerateInterpolator.getInterpolation(m18929c);
        }
        f11 = m18927b(interpolation, -1.0f, 1.0f);
        if (f11 != 0.0f) {
        }
    }

    /* renamed from: c */
    public final float m18929c(float f8, float f9) {
        if (f9 != 0.0f) {
            int i8 = this.f49571s;
            if (i8 == 0 || i8 == 1) {
                if (f8 < f9) {
                    if (f8 >= 0.0f) {
                        return 1.0f - (f8 / f9);
                    }
                    if (this.f49562A && i8 == 1) {
                        return 1.0f;
                    }
                }
            } else if (i8 == 2 && f8 < 0.0f) {
                return f8 / (-f9);
            }
        }
        return 0.0f;
    }

    /* renamed from: d */
    public final void m18930d() {
        int i8 = 0;
        if (this.f49577y) {
            this.f49562A = false;
            return;
        }
        C11710a c11710a = this.f49565m;
        long currentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
        int i9 = (int) (currentAnimationTimeMillis - c11710a.f49556e);
        int i10 = c11710a.f49553b;
        if (i9 > i10) {
            i8 = i10;
        } else if (i9 >= 0) {
            i8 = i9;
        }
        c11710a.f49560i = i8;
        c11710a.f49559h = c11710a.m18922a(currentAnimationTimeMillis);
        c11710a.f49558g = currentAnimationTimeMillis;
    }

    /* renamed from: e */
    public final boolean m18931e() {
        C10476r0 c10476r0;
        int count;
        C11710a c11710a = this.f49565m;
        float f8 = c11710a.f49555d;
        int abs = (int) (f8 / Math.abs(f8));
        Math.abs(c11710a.f49554c);
        if (abs != 0 && (count = (c10476r0 = this.f49564C).getCount()) != 0) {
            int childCount = c10476r0.getChildCount();
            int firstVisiblePosition = c10476r0.getFirstVisiblePosition();
            int i8 = firstVisiblePosition + childCount;
            if (abs <= 0 ? !(abs >= 0 || (firstVisiblePosition <= 0 && c10476r0.getChildAt(0).getTop() >= 0)) : !(i8 >= count && c10476r0.getChildAt(childCount - 1).getBottom() <= c10476r0.getHeight())) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:9:0x0014, code lost:
    
        if (r0 != 3) goto L30;
     */
    @Override // android.view.View.OnTouchListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        int i8;
        if (this.f49563B) {
            int actionMasked = motionEvent.getActionMasked();
            if (actionMasked != 0) {
                if (actionMasked != 1) {
                    if (actionMasked != 2) {
                    }
                }
                m18930d();
                return false;
            }
            this.f49578z = true;
            this.f49576x = false;
            float x4 = motionEvent.getX();
            float width = view.getWidth();
            ListView listView = this.f49567o;
            float m18928a = m18928a(x4, width, listView.getWidth(), 0);
            float m18928a2 = m18928a(motionEvent.getY(), view.getHeight(), listView.getHeight(), 1);
            C11710a c11710a = this.f49565m;
            c11710a.f49554c = m18928a;
            c11710a.f49555d = m18928a2;
            if (!this.f49562A && m18931e()) {
                if (this.f49568p == null) {
                    this.f49568p = new RunnableC0732n(21, this);
                }
                this.f49562A = true;
                this.f49577y = true;
                if (this.f49576x || (i8 = this.f49572t) <= 0) {
                    this.f49568p.run();
                } else {
                    RunnableC0732n runnableC0732n = this.f49568p;
                    long j8 = i8;
                    WeakHashMap weakHashMap = AbstractC10914J.f46500a;
                    listView.postOnAnimationDelayed(runnableC0732n, j8);
                }
                this.f49576x = true;
            }
        }
        return false;
    }
}
