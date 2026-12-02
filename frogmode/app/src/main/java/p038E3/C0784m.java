package p038E3;

import android.R;
import android.animation.ValueAnimator;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.StateListDrawable;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.WeakHashMap;
import p037E2.RunnableC0732n;
import p394t1.AbstractC10914J;

/* renamed from: E3.m */
/* loaded from: classes3.dex */
public final class C0784m {

    /* renamed from: C */
    public static final int[] f2772C = {R.attr.state_pressed};

    /* renamed from: D */
    public static final int[] f2773D = new int[0];

    /* renamed from: A */
    public int f2774A;

    /* renamed from: B */
    public final RunnableC0732n f2775B;

    /* renamed from: a */
    public final int f2776a;

    /* renamed from: b */
    public final int f2777b;

    /* renamed from: c */
    public final StateListDrawable f2778c;

    /* renamed from: d */
    public final Drawable f2779d;

    /* renamed from: e */
    public final int f2780e;

    /* renamed from: f */
    public final int f2781f;

    /* renamed from: g */
    public final StateListDrawable f2782g;

    /* renamed from: h */
    public final Drawable f2783h;

    /* renamed from: i */
    public final int f2784i;

    /* renamed from: j */
    public final int f2785j;

    /* renamed from: k */
    public int f2786k;

    /* renamed from: l */
    public int f2787l;

    /* renamed from: m */
    public float f2788m;

    /* renamed from: n */
    public int f2789n;

    /* renamed from: o */
    public int f2790o;

    /* renamed from: p */
    public float f2791p;

    /* renamed from: s */
    public final RecyclerView f2794s;

    /* renamed from: z */
    public final ValueAnimator f2801z;

    /* renamed from: q */
    public int f2792q = 0;

    /* renamed from: r */
    public int f2793r = 0;

    /* renamed from: t */
    public boolean f2795t = false;

    /* renamed from: u */
    public boolean f2796u = false;

    /* renamed from: v */
    public int f2797v = 0;

    /* renamed from: w */
    public int f2798w = 0;

    /* renamed from: x */
    public final int[] f2799x = new int[2];

    /* renamed from: y */
    public final int[] f2800y = new int[2];

    public C0784m(RecyclerView recyclerView, StateListDrawable stateListDrawable, Drawable drawable, StateListDrawable stateListDrawable2, Drawable drawable2, int i8, int i9, int i10) {
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.f2801z = ofFloat;
        this.f2774A = 0;
        RunnableC0732n runnableC0732n = new RunnableC0732n(1, this);
        this.f2775B = runnableC0732n;
        C0781j c0781j = new C0781j(this);
        this.f2778c = stateListDrawable;
        this.f2779d = drawable;
        this.f2782g = stateListDrawable2;
        this.f2783h = drawable2;
        this.f2780e = Math.max(i8, stateListDrawable.getIntrinsicWidth());
        this.f2781f = Math.max(i8, drawable.getIntrinsicWidth());
        this.f2784i = Math.max(i8, stateListDrawable2.getIntrinsicWidth());
        this.f2785j = Math.max(i8, drawable2.getIntrinsicWidth());
        this.f2776a = i9;
        this.f2777b = i10;
        stateListDrawable.setAlpha(255);
        drawable.setAlpha(255);
        ofFloat.addListener(new C0782k(this));
        ofFloat.addUpdateListener(new C0783l(this));
        RecyclerView recyclerView2 = this.f2794s;
        if (recyclerView2 == recyclerView) {
            return;
        }
        if (recyclerView2 != null) {
            AbstractC0747H abstractC0747H = recyclerView2.f25355y;
            if (abstractC0747H != null) {
                abstractC0747H.mo1650b("Cannot remove item decoration during a scroll  or layout");
            }
            ArrayList arrayList = recyclerView2.f25288A;
            arrayList.remove(this);
            if (arrayList.isEmpty()) {
                recyclerView2.setWillNotDraw(recyclerView2.getOverScrollMode() == 2);
            }
            recyclerView2.m10738J();
            recyclerView2.requestLayout();
            RecyclerView recyclerView3 = this.f2794s;
            recyclerView3.f25290B.remove(this);
            if (recyclerView3.f25292C == this) {
                recyclerView3.f25292C = null;
            }
            ArrayList arrayList2 = this.f2794s.f25342r0;
            if (arrayList2 != null) {
                arrayList2.remove(c0781j);
            }
            this.f2794s.removeCallbacks(runnableC0732n);
        }
        this.f2794s = recyclerView;
        AbstractC0747H abstractC0747H2 = recyclerView.f25355y;
        if (abstractC0747H2 != null) {
            abstractC0747H2.mo1650b("Cannot add item decoration during a scroll  or layout");
        }
        ArrayList arrayList3 = recyclerView.f25288A;
        if (arrayList3.isEmpty()) {
            recyclerView.setWillNotDraw(false);
        }
        arrayList3.add(this);
        recyclerView.m10738J();
        recyclerView.requestLayout();
        this.f2794s.f25290B.add(this);
        RecyclerView recyclerView4 = this.f2794s;
        if (recyclerView4.f25342r0 == null) {
            recyclerView4.f25342r0 = new ArrayList();
        }
        recyclerView4.f25342r0.add(c0781j);
    }

    /* renamed from: c */
    public static int m1784c(float f8, float f9, int[] iArr, int i8, int i9, int i10) {
        int i11 = iArr[1] - iArr[0];
        if (i11 != 0) {
            int i12 = i8 - i10;
            int i13 = (int) (((f9 - f8) / i11) * i12);
            int i14 = i9 + i13;
            if (i14 < i12 && i14 >= 0) {
                return i13;
            }
        }
        return 0;
    }

    /* renamed from: a */
    public final boolean m1785a(float f8, float f9) {
        if (f9 < this.f2793r - this.f2784i) {
            return false;
        }
        int i8 = this.f2790o;
        int i9 = this.f2789n;
        return f8 >= ((float) (i8 - (i9 / 2))) && f8 <= ((float) ((i9 / 2) + i8));
    }

    /* renamed from: b */
    public final boolean m1786b(float f8, float f9) {
        RecyclerView recyclerView = this.f2794s;
        WeakHashMap weakHashMap = AbstractC10914J.f46500a;
        boolean z8 = recyclerView.getLayoutDirection() == 1;
        int i8 = this.f2780e;
        if (!z8 ? f8 >= this.f2792q - i8 : f8 <= i8) {
            int i9 = this.f2787l;
            int i10 = this.f2786k / 2;
            if (f9 >= i9 - i10 && f9 <= i10 + i9) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: d */
    public final void m1787d(int i8) {
        RunnableC0732n runnableC0732n = this.f2775B;
        StateListDrawable stateListDrawable = this.f2778c;
        if (i8 == 2 && this.f2797v != 2) {
            stateListDrawable.setState(f2772C);
            this.f2794s.removeCallbacks(runnableC0732n);
        }
        if (i8 == 0) {
            this.f2794s.invalidate();
        } else {
            m1788e();
        }
        if (this.f2797v == 2 && i8 != 2) {
            stateListDrawable.setState(f2773D);
            this.f2794s.removeCallbacks(runnableC0732n);
            this.f2794s.postDelayed(runnableC0732n, 1200);
        } else if (i8 == 1) {
            this.f2794s.removeCallbacks(runnableC0732n);
            this.f2794s.postDelayed(runnableC0732n, 1500);
        }
        this.f2797v = i8;
    }

    /* renamed from: e */
    public final void m1788e() {
        int i8 = this.f2774A;
        ValueAnimator valueAnimator = this.f2801z;
        if (i8 != 0) {
            if (i8 != 3) {
                return;
            } else {
                valueAnimator.cancel();
            }
        }
        this.f2774A = 1;
        valueAnimator.setFloatValues(((Float) valueAnimator.getAnimatedValue()).floatValue(), 1.0f);
        valueAnimator.setDuration(500L);
        valueAnimator.setStartDelay(0L);
        valueAnimator.start();
    }
}
