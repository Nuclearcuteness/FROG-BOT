package p303j;

import android.R;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.res.TypedArray;
import android.view.KeyEvent;
import android.view.View;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import androidx.appcompat.widget.ActionBarContainer;
import androidx.appcompat.widget.ActionBarContextView;
import androidx.appcompat.widget.ActionBarOverlayLayout;
import androidx.appcompat.widget.Toolbar;
import com.google.android.gms.internal.cast.AbstractC6577C;
import java.util.ArrayList;
import java.util.WeakHashMap;
import p189W0.C5179E;
import p288h2.C7541b;
import p294i.AbstractC7721a;
import p303j.C8856D;
import p341n.C10237i;
import p341n.C10238j;
import p358p.C10438c1;
import p358p.InterfaceC10436c;
import p358p.InterfaceC10461k0;
import p394t1.AbstractC10906B;
import p394t1.AbstractC10914J;
import p394t1.AbstractC10974z;
import p394t1.C10920P;

/* renamed from: j.D */
/* loaded from: classes3.dex */
public final class C8856D extends AbstractC6577C implements InterfaceC10436c {

    /* renamed from: x */
    public static final AccelerateInterpolator f37003x = new AccelerateInterpolator();

    /* renamed from: y */
    public static final DecelerateInterpolator f37004y = new DecelerateInterpolator();

    /* renamed from: a */
    public Context f37005a;

    /* renamed from: b */
    public Context f37006b;

    /* renamed from: c */
    public ActionBarOverlayLayout f37007c;

    /* renamed from: d */
    public ActionBarContainer f37008d;

    /* renamed from: e */
    public InterfaceC10461k0 f37009e;

    /* renamed from: f */
    public ActionBarContextView f37010f;

    /* renamed from: g */
    public final View f37011g;

    /* renamed from: h */
    public boolean f37012h;

    /* renamed from: i */
    public C8855C f37013i;

    /* renamed from: j */
    public C8855C f37014j;

    /* renamed from: k */
    public C7541b f37015k;

    /* renamed from: l */
    public boolean f37016l;

    /* renamed from: m */
    public final ArrayList f37017m;

    /* renamed from: n */
    public int f37018n;

    /* renamed from: o */
    public boolean f37019o;

    /* renamed from: p */
    public boolean f37020p;

    /* renamed from: q */
    public boolean f37021q;

    /* renamed from: r */
    public boolean f37022r;

    /* renamed from: s */
    public C10238j f37023s;

    /* renamed from: t */
    public boolean f37024t;

    /* renamed from: u */
    public final C8854B f37025u;

    /* renamed from: v */
    public final C8854B f37026v;

    /* renamed from: w */
    public final C5179E f37027w;

    public C8856D(Activity activity, boolean z8) {
        new ArrayList();
        this.f37017m = new ArrayList();
        this.f37018n = 0;
        this.f37019o = true;
        this.f37022r = true;
        this.f37025u = new C8854B(this, 0);
        this.f37026v = new C8854B(this, 1);
        this.f37027w = new C5179E(18, this);
        View decorView = activity.getWindow().getDecorView();
        m14693a0(decorView);
        if (z8) {
            return;
        }
        this.f37011g = decorView.findViewById(R.id.content);
    }

    /* renamed from: Z */
    public final void m14692Z(boolean z8) {
        C10920P m10127i;
        C10920P c10920p;
        if (z8) {
            if (!this.f37021q) {
                this.f37021q = true;
                ActionBarOverlayLayout actionBarOverlayLayout = this.f37007c;
                if (actionBarOverlayLayout != null) {
                    actionBarOverlayLayout.setShowingForActionMode(true);
                }
                m14695c0(false);
            }
        } else if (this.f37021q) {
            this.f37021q = false;
            ActionBarOverlayLayout actionBarOverlayLayout2 = this.f37007c;
            if (actionBarOverlayLayout2 != null) {
                actionBarOverlayLayout2.setShowingForActionMode(false);
            }
            m14695c0(false);
        }
        if (!this.f37008d.isLaidOut()) {
            if (z8) {
                ((C10438c1) this.f37009e).f44423a.setVisibility(4);
                this.f37010f.setVisibility(0);
                return;
            } else {
                ((C10438c1) this.f37009e).f44423a.setVisibility(0);
                this.f37010f.setVisibility(8);
                return;
            }
        }
        if (z8) {
            C10438c1 c10438c1 = (C10438c1) this.f37009e;
            m10127i = AbstractC10914J.m17767a(c10438c1.f44423a);
            m10127i.m17779a(0.0f);
            m10127i.m17781c(100L);
            m10127i.m17782d(new C10237i(c10438c1, 4));
            c10920p = this.f37010f.m10127i(0, 200L);
        } else {
            C10438c1 c10438c12 = (C10438c1) this.f37009e;
            C10920P m17767a = AbstractC10914J.m17767a(c10438c12.f44423a);
            m17767a.m17779a(1.0f);
            m17767a.m17781c(200L);
            m17767a.m17782d(new C10237i(c10438c12, 0));
            m10127i = this.f37010f.m10127i(8, 100L);
            c10920p = m17767a;
        }
        C10238j c10238j = new C10238j();
        ArrayList arrayList = c10238j.f43680a;
        arrayList.add(m10127i);
        View view = (View) m10127i.f46515a.get();
        long duration = view != null ? view.animate().getDuration() : 0L;
        View view2 = (View) c10920p.f46515a.get();
        if (view2 != null) {
            view2.animate().setStartDelay(duration);
        }
        arrayList.add(c10920p);
        c10238j.m16349b();
    }

    /* renamed from: a0 */
    public final void m14693a0(View view) {
        InterfaceC10461k0 wrapper;
        ActionBarOverlayLayout actionBarOverlayLayout = (ActionBarOverlayLayout) view.findViewById(com.frogmode.skeleton.R.id.decor_content_parent);
        this.f37007c = actionBarOverlayLayout;
        if (actionBarOverlayLayout != null) {
            actionBarOverlayLayout.setActionBarVisibilityCallback(this);
        }
        KeyEvent.Callback findViewById = view.findViewById(com.frogmode.skeleton.R.id.action_bar);
        if (findViewById instanceof InterfaceC10461k0) {
            wrapper = (InterfaceC10461k0) findViewById;
        } else {
            if (!(findViewById instanceof Toolbar)) {
                throw new IllegalStateException("Can't make a decor toolbar out of ".concat(findViewById != null ? findViewById.getClass().getSimpleName() : "null"));
            }
            wrapper = ((Toolbar) findViewById).getWrapper();
        }
        this.f37009e = wrapper;
        this.f37010f = (ActionBarContextView) view.findViewById(com.frogmode.skeleton.R.id.action_context_bar);
        ActionBarContainer actionBarContainer = (ActionBarContainer) view.findViewById(com.frogmode.skeleton.R.id.action_bar_container);
        this.f37008d = actionBarContainer;
        InterfaceC10461k0 interfaceC10461k0 = this.f37009e;
        if (interfaceC10461k0 == null || this.f37010f == null || actionBarContainer == null) {
            throw new IllegalStateException(C8856D.class.getSimpleName().concat(" can only be used with a compatible window decor layout"));
        }
        Context context = ((C10438c1) interfaceC10461k0).f44423a.getContext();
        this.f37005a = context;
        if ((((C10438c1) this.f37009e).f44424b & 4) != 0) {
            this.f37012h = true;
        }
        int i8 = context.getApplicationInfo().targetSdkVersion;
        this.f37009e.getClass();
        if (context.getResources().getBoolean(com.frogmode.skeleton.R.bool.abc_action_bar_embed_tabs)) {
            this.f37008d.setTabContainer(null);
            ((C10438c1) this.f37009e).getClass();
        } else {
            ((C10438c1) this.f37009e).getClass();
            this.f37008d.setTabContainer(null);
        }
        this.f37009e.getClass();
        ((C10438c1) this.f37009e).f44423a.setCollapsible(false);
        this.f37007c.setHasNonEmbeddedTabs(false);
        TypedArray obtainStyledAttributes = this.f37005a.obtainStyledAttributes(null, AbstractC7721a.f31567a, com.frogmode.skeleton.R.attr.actionBarStyle, 0);
        if (obtainStyledAttributes.getBoolean(14, false)) {
            ActionBarOverlayLayout actionBarOverlayLayout2 = this.f37007c;
            if (!actionBarOverlayLayout2.f24208s) {
                throw new IllegalStateException("Action bar must be in overlay mode (Window.FEATURE_OVERLAY_ACTION_BAR) to enable hide on content scroll");
            }
            this.f37024t = true;
            actionBarOverlayLayout2.setHideOnContentScrollEnabled(true);
        }
        int dimensionPixelSize = obtainStyledAttributes.getDimensionPixelSize(12, 0);
        if (dimensionPixelSize != 0) {
            ActionBarContainer actionBarContainer2 = this.f37008d;
            WeakHashMap weakHashMap = AbstractC10914J.f46500a;
            AbstractC10906B.m17744h(actionBarContainer2, dimensionPixelSize);
        }
        obtainStyledAttributes.recycle();
    }

    /* renamed from: b0 */
    public final void m14694b0(boolean z8) {
        if (this.f37012h) {
            return;
        }
        int i8 = z8 ? 4 : 0;
        C10438c1 c10438c1 = (C10438c1) this.f37009e;
        int i9 = c10438c1.f44424b;
        this.f37012h = true;
        c10438c1.m16728a((i8 & 4) | (i9 & (-5)));
    }

    /* renamed from: c0 */
    public final void m14695c0(boolean z8) {
        boolean z9 = this.f37021q || !this.f37020p;
        View view = this.f37011g;
        final C5179E c5179e = this.f37027w;
        if (!z9) {
            if (this.f37022r) {
                this.f37022r = false;
                C10238j c10238j = this.f37023s;
                if (c10238j != null) {
                    c10238j.m16348a();
                }
                int i8 = this.f37018n;
                C8854B c8854b = this.f37025u;
                if (i8 != 0 || !z8) {
                    c8854b.mo1264a();
                    return;
                }
                this.f37008d.setAlpha(1.0f);
                this.f37008d.setTransitioning(true);
                C10238j c10238j2 = new C10238j();
                float f8 = -this.f37008d.getHeight();
                if (z8) {
                    this.f37008d.getLocationInWindow(new int[]{0, 0});
                    f8 -= r12[1];
                }
                C10920P m17767a = AbstractC10914J.m17767a(this.f37008d);
                m17767a.m17783e(f8);
                final View view2 = (View) m17767a.f46515a.get();
                if (view2 != null) {
                    view2.animate().setUpdateListener(c5179e != null ? new ValueAnimator.AnimatorUpdateListener() { // from class: t1.N
                        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                        public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                            ((View) ((C8856D) C5179E.this.f20878n).f37008d.getParent()).invalidate();
                        }
                    } : null);
                }
                boolean z10 = c10238j2.f43684e;
                ArrayList arrayList = c10238j2.f43680a;
                if (!z10) {
                    arrayList.add(m17767a);
                }
                if (this.f37019o && view != null) {
                    C10920P m17767a2 = AbstractC10914J.m17767a(view);
                    m17767a2.m17783e(f8);
                    if (!c10238j2.f43684e) {
                        arrayList.add(m17767a2);
                    }
                }
                AccelerateInterpolator accelerateInterpolator = f37003x;
                boolean z11 = c10238j2.f43684e;
                if (!z11) {
                    c10238j2.f43682c = accelerateInterpolator;
                }
                if (!z11) {
                    c10238j2.f43681b = 250L;
                }
                if (!z11) {
                    c10238j2.f43683d = c8854b;
                }
                this.f37023s = c10238j2;
                c10238j2.m16349b();
                return;
            }
            return;
        }
        if (this.f37022r) {
            return;
        }
        this.f37022r = true;
        C10238j c10238j3 = this.f37023s;
        if (c10238j3 != null) {
            c10238j3.m16348a();
        }
        this.f37008d.setVisibility(0);
        int i9 = this.f37018n;
        C8854B c8854b2 = this.f37026v;
        if (i9 == 0 && z8) {
            this.f37008d.setTranslationY(0.0f);
            float f9 = -this.f37008d.getHeight();
            if (z8) {
                this.f37008d.getLocationInWindow(new int[]{0, 0});
                f9 -= r12[1];
            }
            this.f37008d.setTranslationY(f9);
            C10238j c10238j4 = new C10238j();
            C10920P m17767a3 = AbstractC10914J.m17767a(this.f37008d);
            m17767a3.m17783e(0.0f);
            final View view3 = (View) m17767a3.f46515a.get();
            if (view3 != null) {
                view3.animate().setUpdateListener(c5179e != null ? new ValueAnimator.AnimatorUpdateListener() { // from class: t1.N
                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                        ((View) ((C8856D) C5179E.this.f20878n).f37008d.getParent()).invalidate();
                    }
                } : null);
            }
            boolean z12 = c10238j4.f43684e;
            ArrayList arrayList2 = c10238j4.f43680a;
            if (!z12) {
                arrayList2.add(m17767a3);
            }
            if (this.f37019o && view != null) {
                view.setTranslationY(f9);
                C10920P m17767a4 = AbstractC10914J.m17767a(view);
                m17767a4.m17783e(0.0f);
                if (!c10238j4.f43684e) {
                    arrayList2.add(m17767a4);
                }
            }
            DecelerateInterpolator decelerateInterpolator = f37004y;
            boolean z13 = c10238j4.f43684e;
            if (!z13) {
                c10238j4.f43682c = decelerateInterpolator;
            }
            if (!z13) {
                c10238j4.f43681b = 250L;
            }
            if (!z13) {
                c10238j4.f43683d = c8854b2;
            }
            this.f37023s = c10238j4;
            c10238j4.m16349b();
        } else {
            this.f37008d.setAlpha(1.0f);
            this.f37008d.setTranslationY(0.0f);
            if (this.f37019o && view != null) {
                view.setTranslationY(0.0f);
            }
            c8854b2.mo1264a();
        }
        ActionBarOverlayLayout actionBarOverlayLayout = this.f37007c;
        if (actionBarOverlayLayout != null) {
            WeakHashMap weakHashMap = AbstractC10914J.f46500a;
            AbstractC10974z.m17896c(actionBarOverlayLayout);
        }
    }

    public C8856D(Dialog dialog) {
        new ArrayList();
        this.f37017m = new ArrayList();
        this.f37018n = 0;
        this.f37019o = true;
        this.f37022r = true;
        this.f37025u = new C8854B(this, 0);
        this.f37026v = new C8854B(this, 1);
        this.f37027w = new C5179E(18, this);
        m14693a0(dialog.getWindow().getDecorView());
    }
}
