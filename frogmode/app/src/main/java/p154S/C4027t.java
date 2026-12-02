package p154S;

import android.R;
import android.content.res.ColorStateList;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.os.Build;
import android.view.View;
import android.view.animation.AnimationUtils;
import java.lang.reflect.Method;
import p000A.C0015p;
import p028D1.RunnableC0550v;
import p186V6.InterfaceC5040a;
import p195W6.AbstractC5444k;
import p195W6.AbstractC5445l;
import p213Y6.AbstractC5779a;
import p350o0.C10333c;
import p350o0.C10336f;
import p359p0.AbstractC10513V;
import p359p0.C10548x;

/* renamed from: S.t */
/* loaded from: classes.dex */
public final class C4027t extends View {

    /* renamed from: r */
    public static final int[] f14784r = {R.attr.state_pressed, R.attr.state_enabled};

    /* renamed from: s */
    public static final int[] f14785s = new int[0];

    /* renamed from: m */
    public C4007E f14786m;

    /* renamed from: n */
    public Boolean f14787n;

    /* renamed from: o */
    public Long f14788o;

    /* renamed from: p */
    public RunnableC0550v f14789p;

    /* renamed from: q */
    public AbstractC5445l f14790q;

    private final void setRippleState(boolean z8) {
        long currentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
        Runnable runnable = this.f14789p;
        if (runnable != null) {
            removeCallbacks(runnable);
            runnable.run();
        }
        Long l8 = this.f14788o;
        long longValue = currentAnimationTimeMillis - (l8 != null ? l8.longValue() : 0L);
        if (z8 || longValue >= 5) {
            int[] iArr = z8 ? f14784r : f14785s;
            C4007E c4007e = this.f14786m;
            if (c4007e != null) {
                c4007e.setState(iArr);
            }
        } else {
            RunnableC0550v runnableC0550v = new RunnableC0550v(7, this);
            this.f14789p = runnableC0550v;
            postDelayed(runnableC0550v, 50L);
        }
        this.f14788o = Long.valueOf(currentAnimationTimeMillis);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setRippleState$lambda$2(C4027t c4027t) {
        C4007E c4007e = c4027t.f14786m;
        if (c4007e != null) {
            c4007e.setState(f14785s);
        }
        c4027t.f14789p = null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: b */
    public final void m7201b(C0015p c0015p, boolean z8, long j8, int i8, long j9, float f8, InterfaceC5040a interfaceC5040a) {
        if (this.f14786m == null || !Boolean.valueOf(z8).equals(this.f14787n)) {
            C4007E c4007e = new C4007E(z8);
            setBackground(c4007e);
            this.f14786m = c4007e;
            this.f14787n = Boolean.valueOf(z8);
        }
        C4007E c4007e2 = this.f14786m;
        AbstractC5444k.m9025e(c4007e2);
        this.f14790q = (AbstractC5445l) interfaceC5040a;
        Integer num = c4007e2.f14717o;
        if (num == null || num.intValue() != i8) {
            c4007e2.f14717o = Integer.valueOf(i8);
            if (Build.VERSION.SDK_INT < 23) {
                try {
                    if (!C4007E.f14714r) {
                        C4007E.f14714r = true;
                        C4007E.f14713q = RippleDrawable.class.getDeclaredMethod("setMaxRadius", Integer.TYPE);
                    }
                    Method method = C4007E.f14713q;
                    if (method != null) {
                        method.invoke(c4007e2, Integer.valueOf(i8));
                    }
                } catch (Exception unused) {
                }
            } else {
                C4006D.f14712a.m7188a(c4007e2, i8);
            }
        }
        m7204e(j8, j9, f8);
        if (z8) {
            c4007e2.setHotspot(C10333c.m16533f(c0015p.f18a), C10333c.m16534g(c0015p.f18a));
        } else {
            c4007e2.setHotspot(c4007e2.getBounds().centerX(), c4007e2.getBounds().centerY());
        }
        setRippleState(true);
    }

    /* renamed from: c */
    public final void m7202c() {
        this.f14790q = null;
        RunnableC0550v runnableC0550v = this.f14789p;
        if (runnableC0550v != null) {
            removeCallbacks(runnableC0550v);
            RunnableC0550v runnableC0550v2 = this.f14789p;
            AbstractC5444k.m9025e(runnableC0550v2);
            runnableC0550v2.run();
        } else {
            C4007E c4007e = this.f14786m;
            if (c4007e != null) {
                c4007e.setState(f14785s);
            }
        }
        C4007E c4007e2 = this.f14786m;
        if (c4007e2 == null) {
            return;
        }
        c4007e2.setVisible(false, false);
        unscheduleDrawable(c4007e2);
    }

    /* renamed from: d */
    public final void m7203d() {
        setRippleState(false);
    }

    /* renamed from: e */
    public final void m7204e(long j8, long j9, float f8) {
        C4007E c4007e = this.f14786m;
        if (c4007e == null) {
            return;
        }
        if (Build.VERSION.SDK_INT < 28) {
            f8 *= 2;
        }
        if (f8 > 1.0f) {
            f8 = 1.0f;
        }
        long m17061c = C10548x.m17061c(f8, j9);
        C10548x c10548x = c4007e.f14716n;
        if (!(c10548x == null ? false : C10548x.m17062d(c10548x.f44723a, m17061c))) {
            c4007e.f14716n = new C10548x(m17061c);
            c4007e.setColor(ColorStateList.valueOf(AbstractC10513V.m16884E(m17061c)));
        }
        Rect rect = new Rect(0, 0, AbstractC5779a.m9570M(C10336f.m16555e(j8)), AbstractC5779a.m9570M(C10336f.m16552b(j8)));
        setLeft(rect.left);
        setTop(rect.top);
        setRight(rect.right);
        setBottom(rect.bottom);
        c4007e.setBounds(rect);
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [V6.a, W6.l] */
    @Override // android.view.View, android.graphics.drawable.Drawable.Callback
    public final void invalidateDrawable(Drawable drawable) {
        ?? r12 = this.f14790q;
        if (r12 != 0) {
            r12.mo15a();
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i8, int i9) {
        setMeasuredDimension(0, 0);
    }

    @Override // android.view.View
    public final void refreshDrawableState() {
    }

    @Override // android.view.View
    public final void onLayout(boolean z8, int i8, int i9, int i10, int i11) {
    }
}
