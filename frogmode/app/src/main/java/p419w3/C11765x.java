package p419w3;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.res.Resources;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.LinearInterpolator;
import com.frogmode.skeleton.R;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p003A2.C0044M;
import p141Q4.C3679c;
import p141Q4.ViewOnClickListenerC3667H;
import p188W.C5136g0;
import p300i5.AbstractC8276x5;
import p300i5.RunnableC8295z4;
import p300i5.ViewOnLayoutChangeListenerC8045a4;

/* renamed from: w3.x */
/* loaded from: classes3.dex */
public final class C11765x {

    /* renamed from: A */
    public boolean f49865A;

    /* renamed from: B */
    public boolean f49866B;

    /* renamed from: a */
    public final C11760s f49868a;

    /* renamed from: b */
    public final View f49869b;

    /* renamed from: c */
    public final ViewGroup f49870c;

    /* renamed from: d */
    public final ViewGroup f49871d;

    /* renamed from: e */
    public final ViewGroup f49872e;

    /* renamed from: f */
    public final ViewGroup f49873f;

    /* renamed from: g */
    public final ViewGroup f49874g;

    /* renamed from: h */
    public final ViewGroup f49875h;

    /* renamed from: i */
    public final ViewGroup f49876i;

    /* renamed from: j */
    public final View f49877j;

    /* renamed from: k */
    public final View f49878k;

    /* renamed from: l */
    public final AnimatorSet f49879l;

    /* renamed from: m */
    public final AnimatorSet f49880m;

    /* renamed from: n */
    public final AnimatorSet f49881n;

    /* renamed from: o */
    public final AnimatorSet f49882o;

    /* renamed from: p */
    public final AnimatorSet f49883p;

    /* renamed from: q */
    public final ValueAnimator f49884q;

    /* renamed from: r */
    public final ValueAnimator f49885r;

    /* renamed from: s */
    public final RunnableC11761t f49886s;

    /* renamed from: w */
    public final RunnableC11761t f49890w;

    /* renamed from: x */
    public final ViewOnLayoutChangeListenerC8045a4 f49891x;

    /* renamed from: t */
    public final RunnableC11761t f49887t = new RunnableC11761t(this, 3);

    /* renamed from: u */
    public final RunnableC11761t f49888u = new RunnableC11761t(this, 4);

    /* renamed from: v */
    public final RunnableC11761t f49889v = new RunnableC11761t(this, 5);

    /* renamed from: C */
    public boolean f49867C = true;

    /* renamed from: z */
    public int f49893z = 0;

    /* renamed from: y */
    public final ArrayList f49892y = new ArrayList();

    public C11765x(C11760s c11760s) {
        this.f49868a = c11760s;
        int i8 = 0;
        this.f49886s = new RunnableC11761t(this, i8);
        int i9 = 6;
        this.f49890w = new RunnableC11761t(this, i9);
        int i10 = 2;
        this.f49891x = new ViewOnLayoutChangeListenerC8045a4(i10, this);
        int i11 = 1;
        this.f49869b = c11760s.findViewById(R.id.exo_controls_background);
        this.f49870c = (ViewGroup) c11760s.findViewById(R.id.exo_center_controls);
        this.f49872e = (ViewGroup) c11760s.findViewById(R.id.exo_minimal_controls);
        ViewGroup viewGroup = (ViewGroup) c11760s.findViewById(R.id.exo_bottom_bar);
        this.f49871d = viewGroup;
        this.f49876i = (ViewGroup) c11760s.findViewById(R.id.exo_time);
        View findViewById = c11760s.findViewById(R.id.exo_progress);
        this.f49877j = findViewById;
        this.f49873f = (ViewGroup) c11760s.findViewById(R.id.exo_basic_controls);
        this.f49874g = (ViewGroup) c11760s.findViewById(R.id.exo_extra_controls);
        this.f49875h = (ViewGroup) c11760s.findViewById(R.id.exo_extra_controls_scroll_view);
        View findViewById2 = c11760s.findViewById(R.id.exo_overflow_show);
        this.f49878k = findViewById2;
        View findViewById3 = c11760s.findViewById(R.id.exo_overflow_hide);
        if (findViewById2 != null && findViewById3 != null) {
            findViewById2.setOnClickListener(new ViewOnClickListenerC3667H(i9, this));
            findViewById3.setOnClickListener(new ViewOnClickListenerC3667H(i9, this));
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
        ofFloat.setInterpolator(new LinearInterpolator());
        ofFloat.addUpdateListener(new C11762u(3, this));
        ofFloat.addListener(new C11763v(0, this));
        ValueAnimator ofFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
        ofFloat2.setInterpolator(new LinearInterpolator());
        ofFloat2.addUpdateListener(new C11762u(0, this));
        ofFloat2.addListener(new C11763v(1, this));
        Resources resources = c11760s.getResources();
        float dimension = resources.getDimension(R.dimen.exo_styled_bottom_bar_height) - resources.getDimension(R.dimen.exo_styled_progress_bar_height);
        float dimension2 = resources.getDimension(R.dimen.exo_styled_bottom_bar_height);
        AnimatorSet animatorSet = new AnimatorSet();
        this.f49879l = animatorSet;
        animatorSet.setDuration(250L);
        animatorSet.addListener(new C11764w(this, c11760s, i8));
        animatorSet.play(ofFloat).with(m19001d(findViewById, 0.0f, dimension)).with(m19001d(viewGroup, 0.0f, dimension));
        AnimatorSet animatorSet2 = new AnimatorSet();
        this.f49880m = animatorSet2;
        animatorSet2.setDuration(250L);
        animatorSet2.addListener(new C11764w(this, c11760s, i11));
        animatorSet2.play(m19001d(findViewById, dimension, dimension2)).with(m19001d(viewGroup, dimension, dimension2));
        AnimatorSet animatorSet3 = new AnimatorSet();
        this.f49881n = animatorSet3;
        animatorSet3.setDuration(250L);
        animatorSet3.addListener(new C11764w(this, c11760s, i10));
        animatorSet3.play(ofFloat).with(m19001d(findViewById, 0.0f, dimension2)).with(m19001d(viewGroup, 0.0f, dimension2));
        AnimatorSet animatorSet4 = new AnimatorSet();
        this.f49882o = animatorSet4;
        animatorSet4.setDuration(250L);
        animatorSet4.addListener(new C11763v(2, this));
        animatorSet4.play(ofFloat2).with(m19001d(findViewById, dimension, 0.0f)).with(m19001d(viewGroup, dimension, 0.0f));
        AnimatorSet animatorSet5 = new AnimatorSet();
        this.f49883p = animatorSet5;
        animatorSet5.setDuration(250L);
        animatorSet5.addListener(new C11763v(3, this));
        animatorSet5.play(ofFloat2).with(m19001d(findViewById, dimension2, 0.0f)).with(m19001d(viewGroup, dimension2, 0.0f));
        ValueAnimator ofFloat3 = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.f49884q = ofFloat3;
        ofFloat3.setDuration(250L);
        ofFloat3.addUpdateListener(new C11762u(1, this));
        ofFloat3.addListener(new C11763v(4, this));
        ValueAnimator ofFloat4 = ValueAnimator.ofFloat(1.0f, 0.0f);
        this.f49885r = ofFloat4;
        ofFloat4.setDuration(250L);
        ofFloat4.addUpdateListener(new C11762u(2, this));
        ofFloat4.addListener(new C11763v(5, this));
    }

    /* renamed from: c */
    public static int m19000c(View view) {
        if (view == null) {
            return 0;
        }
        int width = view.getWidth();
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (!(layoutParams instanceof ViewGroup.MarginLayoutParams)) {
            return width;
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        return marginLayoutParams.leftMargin + marginLayoutParams.rightMargin + width;
    }

    /* renamed from: d */
    public static ObjectAnimator m19001d(View view, float f8, float f9) {
        return ObjectAnimator.ofFloat(view, "translationY", f8, f9);
    }

    /* renamed from: j */
    public static boolean m19002j(View view) {
        int id = view.getId();
        return id == R.id.exo_bottom_bar || id == R.id.exo_prev || id == R.id.exo_next || id == R.id.exo_rew || id == R.id.exo_rew_with_amount || id == R.id.exo_ffwd || id == R.id.exo_ffwd_with_amount;
    }

    /* renamed from: a */
    public final void m19003a(float f8) {
        ViewGroup viewGroup = this.f49875h;
        if (viewGroup != null) {
            viewGroup.setTranslationX((int) ((1.0f - f8) * viewGroup.getWidth()));
        }
        ViewGroup viewGroup2 = this.f49876i;
        if (viewGroup2 != null) {
            viewGroup2.setAlpha(1.0f - f8);
        }
        ViewGroup viewGroup3 = this.f49873f;
        if (viewGroup3 != null) {
            viewGroup3.setAlpha(1.0f - f8);
        }
    }

    /* renamed from: b */
    public final boolean m19004b(View view) {
        return view != null && this.f49892y.contains(view);
    }

    /* renamed from: e */
    public final void m19005e(Runnable runnable, long j8) {
        if (j8 >= 0) {
            this.f49868a.postDelayed(runnable, j8);
        }
    }

    /* renamed from: f */
    public final void m19006f() {
        RunnableC11761t runnableC11761t = this.f49890w;
        C11760s c11760s = this.f49868a;
        c11760s.removeCallbacks(runnableC11761t);
        c11760s.removeCallbacks(this.f49887t);
        c11760s.removeCallbacks(this.f49889v);
        c11760s.removeCallbacks(this.f49888u);
    }

    /* renamed from: g */
    public final void m19007g() {
        if (this.f49893z == 3) {
            return;
        }
        m19006f();
        int showTimeoutMs = this.f49868a.getShowTimeoutMs();
        if (showTimeoutMs > 0) {
            if (!this.f49867C) {
                m19005e(this.f49890w, showTimeoutMs);
            } else if (this.f49893z == 1) {
                m19005e(this.f49888u, 2000L);
            } else {
                m19005e(this.f49889v, showTimeoutMs);
            }
        }
    }

    /* renamed from: h */
    public final void m19008h(View view, boolean z8) {
        if (view == null) {
            return;
        }
        ArrayList arrayList = this.f49892y;
        if (!z8) {
            view.setVisibility(8);
            arrayList.remove(view);
            return;
        }
        if (this.f49865A && m19002j(view)) {
            view.setVisibility(4);
        } else {
            view.setVisibility(0);
        }
        arrayList.add(view);
    }

    /* renamed from: i */
    public final void m19009i(int i8) {
        int i9 = 1;
        int i10 = this.f49893z;
        this.f49893z = i8;
        int i11 = 0;
        C11760s c11760s = this.f49868a;
        if (i8 == 2) {
            c11760s.setVisibility(8);
        } else if (i10 == 2) {
            c11760s.setVisibility(0);
        }
        if (i10 != i8) {
            Iterator it = c11760s.f49846v.iterator();
            while (it.hasNext()) {
                InterfaceC11759r interfaceC11759r = (InterfaceC11759r) it.next();
                int visibility = c11760s.getVisibility();
                C11729D c11729d = ((ViewOnClickListenerC11767z) interfaceC11759r).f49897o;
                c11729d.m18950l();
                InterfaceC11726A interfaceC11726A = c11729d.f49604G;
                if (interfaceC11726A != null) {
                    C0044M c0044m = (C0044M) interfaceC11726A;
                    boolean z8 = visibility == 0;
                    List list = AbstractC8276x5.f35673a;
                    ((C5136g0) c0044m.f98p).setValue(Boolean.valueOf(z8));
                    C3679c c3679c = (C3679c) c0044m.f96n;
                    C11729D c11729d2 = (C11729D) c0044m.f97o;
                    if (visibility == 0 && c3679c.m6847i()) {
                        c11729d2.post(new RunnableC8295z4(c11729d2, i11));
                    } else if (visibility != 0 && c3679c.m6847i()) {
                        c11729d2.post(new RunnableC8295z4(c11729d2, i9));
                    }
                }
            }
        }
    }

    /* renamed from: k */
    public final void m19010k() {
        if (!this.f49867C) {
            m19009i(0);
            m19007g();
            return;
        }
        int i8 = this.f49893z;
        if (i8 == 1) {
            this.f49882o.start();
        } else if (i8 == 2) {
            this.f49883p.start();
        } else if (i8 == 3) {
            this.f49866B = true;
        } else if (i8 == 4) {
            return;
        }
        m19007g();
    }
}
