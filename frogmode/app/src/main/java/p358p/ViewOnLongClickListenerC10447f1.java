package p358p;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.Resources;
import android.graphics.Rect;
import android.os.Build;
import android.util.DisplayMetrics;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.WindowManager;
import android.view.accessibility.AccessibilityManager;
import android.widget.TextView;
import com.frogmode.skeleton.R;
import java.lang.reflect.Method;
import java.util.WeakHashMap;
import p307j1.AbstractC8902n;
import p394t1.AbstractC10914J;
import p394t1.AbstractC10915K;

/* renamed from: p.f1 */
/* loaded from: classes3.dex */
public final class ViewOnLongClickListenerC10447f1 implements View.OnLongClickListener, View.OnHoverListener, View.OnAttachStateChangeListener {

    /* renamed from: w */
    public static ViewOnLongClickListenerC10447f1 f44442w;

    /* renamed from: x */
    public static ViewOnLongClickListenerC10447f1 f44443x;

    /* renamed from: m */
    public final View f44444m;

    /* renamed from: n */
    public final CharSequence f44445n;

    /* renamed from: o */
    public final int f44446o;

    /* renamed from: p */
    public final RunnableC10444e1 f44447p;

    /* renamed from: q */
    public final RunnableC10444e1 f44448q;

    /* renamed from: r */
    public int f44449r;

    /* renamed from: s */
    public int f44450s;

    /* renamed from: t */
    public C10450g1 f44451t;

    /* renamed from: u */
    public boolean f44452u;

    /* renamed from: v */
    public boolean f44453v;

    /* JADX WARN: Type inference failed for: r0v0, types: [p.e1] */
    /* JADX WARN: Type inference failed for: r0v1, types: [p.e1] */
    public ViewOnLongClickListenerC10447f1(View view, CharSequence charSequence) {
        final int i8 = 0;
        this.f44447p = new Runnable(this) { // from class: p.e1

            /* renamed from: n */
            public final /* synthetic */ ViewOnLongClickListenerC10447f1 f44439n;

            {
                this.f44439n = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                switch (i8) {
                    case 0:
                        this.f44439n.m16736c(false);
                        break;
                    default:
                        this.f44439n.m16735a();
                        break;
                }
            }
        };
        final int i9 = 1;
        this.f44448q = new Runnable(this) { // from class: p.e1

            /* renamed from: n */
            public final /* synthetic */ ViewOnLongClickListenerC10447f1 f44439n;

            {
                this.f44439n = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                switch (i9) {
                    case 0:
                        this.f44439n.m16736c(false);
                        break;
                    default:
                        this.f44439n.m16735a();
                        break;
                }
            }
        };
        this.f44444m = view;
        this.f44445n = charSequence;
        ViewConfiguration viewConfiguration = ViewConfiguration.get(view.getContext());
        Method method = AbstractC10915K.f46505a;
        this.f44446o = Build.VERSION.SDK_INT >= 28 ? AbstractC8902n.m14842i(viewConfiguration) : viewConfiguration.getScaledTouchSlop() / 2;
        this.f44453v = true;
        view.setOnLongClickListener(this);
        view.setOnHoverListener(this);
    }

    /* renamed from: b */
    public static void m16734b(ViewOnLongClickListenerC10447f1 viewOnLongClickListenerC10447f1) {
        ViewOnLongClickListenerC10447f1 viewOnLongClickListenerC10447f12 = f44442w;
        if (viewOnLongClickListenerC10447f12 != null) {
            viewOnLongClickListenerC10447f12.f44444m.removeCallbacks(viewOnLongClickListenerC10447f12.f44447p);
        }
        f44442w = viewOnLongClickListenerC10447f1;
        if (viewOnLongClickListenerC10447f1 != null) {
            viewOnLongClickListenerC10447f1.f44444m.postDelayed(viewOnLongClickListenerC10447f1.f44447p, ViewConfiguration.getLongPressTimeout());
        }
    }

    /* renamed from: a */
    public final void m16735a() {
        ViewOnLongClickListenerC10447f1 viewOnLongClickListenerC10447f1 = f44443x;
        View view = this.f44444m;
        if (viewOnLongClickListenerC10447f1 == this) {
            f44443x = null;
            C10450g1 c10450g1 = this.f44451t;
            if (c10450g1 != null) {
                View view2 = (View) c10450g1.f44469n;
                if (view2.getParent() != null) {
                    ((WindowManager) ((Context) c10450g1.f44468m).getSystemService("window")).removeView(view2);
                }
                this.f44451t = null;
                this.f44453v = true;
                view.removeOnAttachStateChangeListener(this);
            } else {
                Log.e("TooltipCompatHandler", "sActiveHandler.mPopup == null");
            }
        }
        if (f44442w == this) {
            m16734b(null);
        }
        view.removeCallbacks(this.f44448q);
    }

    /* renamed from: c */
    public final void m16736c(boolean z8) {
        int height;
        int i8;
        int i9;
        int i10;
        int i11;
        char c6;
        long longPressTimeout;
        long j8;
        long j9;
        View view = this.f44444m;
        if (view.isAttachedToWindow()) {
            m16734b(null);
            ViewOnLongClickListenerC10447f1 viewOnLongClickListenerC10447f1 = f44443x;
            if (viewOnLongClickListenerC10447f1 != null) {
                viewOnLongClickListenerC10447f1.m16735a();
            }
            f44443x = this;
            this.f44452u = z8;
            Context context = view.getContext();
            C10450g1 c10450g1 = new C10450g1();
            WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
            c10450g1.f44471p = layoutParams;
            c10450g1.f44472q = new Rect();
            c10450g1.f44473r = new int[2];
            c10450g1.f44474s = new int[2];
            c10450g1.f44468m = context;
            View inflate = LayoutInflater.from(context).inflate(R.layout.abc_tooltip, (ViewGroup) null);
            c10450g1.f44469n = inflate;
            c10450g1.f44470o = (TextView) inflate.findViewById(R.id.message);
            layoutParams.setTitle(C10450g1.class.getSimpleName());
            layoutParams.packageName = context.getPackageName();
            layoutParams.type = 1002;
            layoutParams.width = -2;
            layoutParams.height = -2;
            layoutParams.format = -3;
            layoutParams.windowAnimations = R.style.Animation_AppCompat_Tooltip;
            layoutParams.flags = 24;
            this.f44451t = c10450g1;
            int i12 = this.f44449r;
            int i13 = this.f44450s;
            boolean z9 = this.f44452u;
            View view2 = (View) c10450g1.f44469n;
            ViewParent parent = view2.getParent();
            Context context2 = (Context) c10450g1.f44468m;
            if (parent != null && view2.getParent() != null) {
                ((WindowManager) context2.getSystemService("window")).removeView(view2);
            }
            ((TextView) c10450g1.f44470o).setText(this.f44445n);
            WindowManager.LayoutParams layoutParams2 = (WindowManager.LayoutParams) c10450g1.f44471p;
            layoutParams2.token = view.getApplicationWindowToken();
            int dimensionPixelOffset = context2.getResources().getDimensionPixelOffset(R.dimen.tooltip_precise_anchor_threshold);
            if (view.getWidth() < dimensionPixelOffset) {
                i12 = view.getWidth() / 2;
            }
            if (view.getHeight() >= dimensionPixelOffset) {
                int dimensionPixelOffset2 = context2.getResources().getDimensionPixelOffset(R.dimen.tooltip_precise_anchor_extra_offset);
                height = i13 + dimensionPixelOffset2;
                i8 = i13 - dimensionPixelOffset2;
            } else {
                height = view.getHeight();
                i8 = 0;
            }
            layoutParams2.gravity = 49;
            int dimensionPixelOffset3 = context2.getResources().getDimensionPixelOffset(z9 ? R.dimen.tooltip_y_offset_touch : R.dimen.tooltip_y_offset_non_touch);
            View rootView = view.getRootView();
            ViewGroup.LayoutParams layoutParams3 = rootView.getLayoutParams();
            if (!(layoutParams3 instanceof WindowManager.LayoutParams) || ((WindowManager.LayoutParams) layoutParams3).type != 2) {
                Context context3 = view.getContext();
                while (true) {
                    if (!(context3 instanceof ContextWrapper)) {
                        break;
                    }
                    if (context3 instanceof Activity) {
                        rootView = ((Activity) context3).getWindow().getDecorView();
                        break;
                    }
                    context3 = ((ContextWrapper) context3).getBaseContext();
                }
            }
            if (rootView == null) {
                Log.e("TooltipPopup", "Cannot find app view");
            } else {
                Rect rect = (Rect) c10450g1.f44472q;
                rootView.getWindowVisibleDisplayFrame(rect);
                if (rect.left >= 0 || rect.top >= 0) {
                    i9 = i12;
                    i10 = i8;
                    i11 = 0;
                    c6 = 1;
                } else {
                    Resources resources = context2.getResources();
                    c6 = 1;
                    i9 = i12;
                    i10 = i8;
                    int identifier = resources.getIdentifier("status_bar_height", "dimen", "android");
                    int dimensionPixelSize = identifier != 0 ? resources.getDimensionPixelSize(identifier) : 0;
                    DisplayMetrics displayMetrics = resources.getDisplayMetrics();
                    i11 = 0;
                    rect.set(0, dimensionPixelSize, displayMetrics.widthPixels, displayMetrics.heightPixels);
                }
                int[] iArr = (int[]) c10450g1.f44474s;
                rootView.getLocationOnScreen(iArr);
                int[] iArr2 = (int[]) c10450g1.f44473r;
                view.getLocationOnScreen(iArr2);
                int i14 = iArr2[i11] - iArr[i11];
                iArr2[i11] = i14;
                iArr2[c6] = iArr2[c6] - iArr[c6];
                layoutParams2.x = (i14 + i9) - (rootView.getWidth() / 2);
                int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i11, i11);
                view2.measure(makeMeasureSpec, makeMeasureSpec);
                int measuredHeight = view2.getMeasuredHeight();
                int i15 = iArr2[c6];
                int i16 = ((i15 + i10) - dimensionPixelOffset3) - measuredHeight;
                int i17 = i15 + height + dimensionPixelOffset3;
                if (z9) {
                    if (i16 >= 0) {
                        layoutParams2.y = i16;
                    } else {
                        layoutParams2.y = i17;
                    }
                } else if (measuredHeight + i17 <= rect.height()) {
                    layoutParams2.y = i17;
                } else {
                    layoutParams2.y = i16;
                }
            }
            ((WindowManager) context2.getSystemService("window")).addView(view2, layoutParams2);
            view.addOnAttachStateChangeListener(this);
            if (this.f44452u) {
                j9 = 2500;
            } else {
                WeakHashMap weakHashMap = AbstractC10914J.f46500a;
                if ((view.getWindowSystemUiVisibility() & 1) == 1) {
                    longPressTimeout = ViewConfiguration.getLongPressTimeout();
                    j8 = 3000;
                } else {
                    longPressTimeout = ViewConfiguration.getLongPressTimeout();
                    j8 = 15000;
                }
                j9 = j8 - longPressTimeout;
            }
            RunnableC10444e1 runnableC10444e1 = this.f44448q;
            view.removeCallbacks(runnableC10444e1);
            view.postDelayed(runnableC10444e1, j9);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:26:0x0064, code lost:
    
        if (java.lang.Math.abs(r5 - r3.f44450s) <= r2) goto L30;
     */
    @Override // android.view.View.OnHoverListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean onHover(View view, MotionEvent motionEvent) {
        if (this.f44451t == null || !this.f44452u) {
            View view2 = this.f44444m;
            AccessibilityManager accessibilityManager = (AccessibilityManager) view2.getContext().getSystemService("accessibility");
            if (!accessibilityManager.isEnabled() || !accessibilityManager.isTouchExplorationEnabled()) {
                int action = motionEvent.getAction();
                if (action != 7) {
                    if (action == 10) {
                        this.f44453v = true;
                        m16735a();
                        return false;
                    }
                } else if (view2.isEnabled() && this.f44451t == null) {
                    int x4 = (int) motionEvent.getX();
                    int y8 = (int) motionEvent.getY();
                    if (!this.f44453v) {
                        int abs = Math.abs(x4 - this.f44449r);
                        int i8 = this.f44446o;
                        if (abs <= i8) {
                        }
                    }
                    this.f44449r = x4;
                    this.f44450s = y8;
                    this.f44453v = false;
                    m16734b(this);
                }
            }
        }
        return false;
    }

    @Override // android.view.View.OnLongClickListener
    public final boolean onLongClick(View view) {
        this.f44449r = view.getWidth() / 2;
        this.f44450s = view.getHeight() / 2;
        m16736c(true);
        return true;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        m16735a();
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
    }
}
