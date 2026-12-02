package p358p;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Handler;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ListAdapter;
import android.widget.PopupWindow;
import java.lang.reflect.Method;
import p244c1.AbstractC6453h;
import p248c5.AbstractC6537b;
import p294i.AbstractC7721a;
import p349o.InterfaceC10301C;

/* renamed from: p.E0 */
/* loaded from: classes3.dex */
public abstract class AbstractC10388E0 implements InterfaceC10301C {

    /* renamed from: L */
    public static final Method f44292L;

    /* renamed from: M */
    public static final Method f44293M;

    /* renamed from: N */
    public static final Method f44294N;

    /* renamed from: A */
    public View f44295A;

    /* renamed from: B */
    public AdapterView.OnItemClickListener f44296B;

    /* renamed from: G */
    public final Handler f44301G;

    /* renamed from: I */
    public Rect f44303I;

    /* renamed from: J */
    public boolean f44304J;

    /* renamed from: K */
    public final C10379A f44305K;

    /* renamed from: m */
    public final Context f44306m;

    /* renamed from: n */
    public ListAdapter f44307n;

    /* renamed from: o */
    public C10476r0 f44308o;

    /* renamed from: r */
    public int f44311r;

    /* renamed from: s */
    public int f44312s;

    /* renamed from: u */
    public boolean f44314u;

    /* renamed from: v */
    public boolean f44315v;

    /* renamed from: w */
    public boolean f44316w;

    /* renamed from: z */
    public C10382B0 f44319z;

    /* renamed from: p */
    public final int f44309p = -2;

    /* renamed from: q */
    public int f44310q = -2;

    /* renamed from: t */
    public final int f44313t = 1002;

    /* renamed from: x */
    public int f44317x = 0;

    /* renamed from: y */
    public final int f44318y = Integer.MAX_VALUE;

    /* renamed from: C */
    public final RunnableC10380A0 f44297C = new RunnableC10380A0(this, 1);

    /* renamed from: D */
    public final ViewOnTouchListenerC10386D0 f44298D = new ViewOnTouchListenerC10386D0(this);

    /* renamed from: E */
    public final C10384C0 f44299E = new C10384C0(this);

    /* renamed from: F */
    public final RunnableC10380A0 f44300F = new RunnableC10380A0(this, 0);

    /* renamed from: H */
    public final Rect f44302H = new Rect();

    static {
        int i8 = Build.VERSION.SDK_INT;
        Class cls = Boolean.TYPE;
        if (i8 <= 28) {
            try {
                f44292L = PopupWindow.class.getDeclaredMethod("setClipToScreenEnabled", cls);
            } catch (NoSuchMethodException unused) {
                Log.i("ListPopupWindow", "Could not find method setClipToScreenEnabled() on PopupWindow. Oh well.");
            }
            try {
                f44294N = PopupWindow.class.getDeclaredMethod("setEpicenterBounds", Rect.class);
            } catch (NoSuchMethodException unused2) {
                Log.i("ListPopupWindow", "Could not find method setEpicenterBounds(Rect) on PopupWindow. Oh well.");
            }
        }
        if (Build.VERSION.SDK_INT <= 23) {
            try {
                f44293M = PopupWindow.class.getDeclaredMethod("getMaxAvailableHeight", View.class, Integer.TYPE, cls);
            } catch (NoSuchMethodException unused3) {
                Log.i("ListPopupWindow", "Could not find method getMaxAvailableHeight(View, int, boolean) on PopupWindow. Oh well.");
            }
        }
    }

    public AbstractC10388E0(Context context, AttributeSet attributeSet, int i8) {
        int resourceId;
        this.f44306m = context;
        this.f44301G = new Handler(context.getMainLooper());
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC7721a.f31581o, i8, 0);
        this.f44311r = obtainStyledAttributes.getDimensionPixelOffset(0, 0);
        int dimensionPixelOffset = obtainStyledAttributes.getDimensionPixelOffset(1, 0);
        this.f44312s = dimensionPixelOffset;
        if (dimensionPixelOffset != 0) {
            this.f44314u = true;
        }
        obtainStyledAttributes.recycle();
        C10379A c10379a = new C10379A(context, attributeSet, i8, 0);
        TypedArray obtainStyledAttributes2 = context.obtainStyledAttributes(attributeSet, AbstractC7721a.f31585s, i8, 0);
        if (obtainStyledAttributes2.hasValue(2)) {
            AbstractC6453h.m11075D(c10379a, obtainStyledAttributes2.getBoolean(2, false));
        }
        c10379a.setBackgroundDrawable((!obtainStyledAttributes2.hasValue(0) || (resourceId = obtainStyledAttributes2.getResourceId(0, 0)) == 0) ? obtainStyledAttributes2.getDrawable(0) : AbstractC6537b.m11485D(context, resourceId));
        obtainStyledAttributes2.recycle();
        this.f44305K = c10379a;
        c10379a.setInputMethodMode(1);
    }

    @Override // p349o.InterfaceC10301C
    /* renamed from: a */
    public final boolean mo16421a() {
        return this.f44305K.isShowing();
    }

    /* renamed from: b */
    public final int m16649b() {
        return this.f44311r;
    }

    @Override // p349o.InterfaceC10301C
    /* renamed from: c */
    public final void mo16422c() {
        int i8;
        int m16802a;
        int paddingBottom;
        C10476r0 c10476r0;
        C10476r0 c10476r02 = this.f44308o;
        C10379A c10379a = this.f44305K;
        Context context = this.f44306m;
        if (c10476r02 == null) {
            C10476r0 mo16656q = mo16656q(context, !this.f44304J);
            this.f44308o = mo16656q;
            mo16656q.setAdapter(this.f44307n);
            this.f44308o.setOnItemClickListener(this.f44296B);
            this.f44308o.setFocusable(true);
            this.f44308o.setFocusableInTouchMode(true);
            this.f44308o.setOnItemSelectedListener(new C10488x0(this));
            this.f44308o.setOnScrollListener(this.f44299E);
            c10379a.setContentView(this.f44308o);
        }
        Drawable background = c10379a.getBackground();
        Rect rect = this.f44302H;
        if (background != null) {
            background.getPadding(rect);
            int i9 = rect.top;
            i8 = rect.bottom + i9;
            if (!this.f44314u) {
                this.f44312s = -i9;
            }
        } else {
            rect.setEmpty();
            i8 = 0;
        }
        boolean z8 = c10379a.getInputMethodMode() == 2;
        View view = this.f44295A;
        int i10 = this.f44312s;
        if (Build.VERSION.SDK_INT <= 23) {
            Method method = f44293M;
            if (method != null) {
                try {
                    m16802a = ((Integer) method.invoke(c10379a, view, Integer.valueOf(i10), Boolean.valueOf(z8))).intValue();
                } catch (Exception unused) {
                    Log.i("ListPopupWindow", "Could not call getMaxAvailableHeightMethod(View, int, boolean) on PopupWindow. Using the public version.");
                }
            }
            m16802a = c10379a.getMaxAvailableHeight(view, i10);
        } else {
            m16802a = AbstractC10490y0.m16802a(c10379a, view, i10, z8);
        }
        int i11 = this.f44309p;
        if (i11 == -1) {
            paddingBottom = m16802a + i8;
        } else {
            int i12 = this.f44310q;
            int m16785a = this.f44308o.m16785a(i12 != -2 ? i12 != -1 ? View.MeasureSpec.makeMeasureSpec(i12, 1073741824) : View.MeasureSpec.makeMeasureSpec(context.getResources().getDisplayMetrics().widthPixels - (rect.left + rect.right), 1073741824) : View.MeasureSpec.makeMeasureSpec(context.getResources().getDisplayMetrics().widthPixels - (rect.left + rect.right), Integer.MIN_VALUE), m16802a);
            paddingBottom = m16785a + (m16785a > 0 ? this.f44308o.getPaddingBottom() + this.f44308o.getPaddingTop() + i8 : 0);
        }
        boolean z9 = this.f44305K.getInputMethodMode() == 2;
        AbstractC6453h.m11076E(c10379a, this.f44313t);
        if (c10379a.isShowing()) {
            if (this.f44295A.isAttachedToWindow()) {
                int i13 = this.f44310q;
                if (i13 == -1) {
                    i13 = -1;
                } else if (i13 == -2) {
                    i13 = this.f44295A.getWidth();
                }
                if (i11 == -1) {
                    i11 = z9 ? paddingBottom : -1;
                    if (z9) {
                        c10379a.setWidth(this.f44310q == -1 ? -1 : 0);
                        c10379a.setHeight(0);
                    } else {
                        c10379a.setWidth(this.f44310q == -1 ? -1 : 0);
                        c10379a.setHeight(-1);
                    }
                } else if (i11 == -2) {
                    i11 = paddingBottom;
                }
                c10379a.setOutsideTouchable(true);
                int i14 = i13;
                View view2 = this.f44295A;
                int i15 = this.f44311r;
                int i16 = this.f44312s;
                if (i14 < 0) {
                    i14 = -1;
                }
                c10379a.update(view2, i15, i16, i14, i11 < 0 ? -1 : i11);
                return;
            }
            return;
        }
        int i17 = this.f44310q;
        if (i17 == -1) {
            i17 = -1;
        } else if (i17 == -2) {
            i17 = this.f44295A.getWidth();
        }
        if (i11 == -1) {
            i11 = -1;
        } else if (i11 == -2) {
            i11 = paddingBottom;
        }
        c10379a.setWidth(i17);
        c10379a.setHeight(i11);
        if (Build.VERSION.SDK_INT <= 28) {
            Method method2 = f44292L;
            if (method2 != null) {
                try {
                    method2.invoke(c10379a, Boolean.TRUE);
                } catch (Exception unused2) {
                    Log.i("ListPopupWindow", "Could not call setClipToScreenEnabled() on PopupWindow. Oh well.");
                }
            }
        } else {
            AbstractC10492z0.m16804b(c10379a, true);
        }
        c10379a.setOutsideTouchable(true);
        c10379a.setTouchInterceptor(this.f44298D);
        if (this.f44316w) {
            AbstractC6453h.m11075D(c10379a, this.f44315v);
        }
        if (Build.VERSION.SDK_INT <= 28) {
            Method method3 = f44294N;
            if (method3 != null) {
                try {
                    method3.invoke(c10379a, this.f44303I);
                } catch (Exception e3) {
                    Log.e("ListPopupWindow", "Could not invoke setEpicenterBounds on PopupWindow", e3);
                }
            }
        } else {
            AbstractC10492z0.m16803a(c10379a, this.f44303I);
        }
        c10379a.showAsDropDown(this.f44295A, this.f44311r, this.f44312s, this.f44317x);
        this.f44308o.setSelection(-1);
        if ((!this.f44304J || this.f44308o.isInTouchMode()) && (c10476r0 = this.f44308o) != null) {
            c10476r0.setListSelectionHidden(true);
            c10476r0.requestLayout();
        }
        if (this.f44304J) {
            return;
        }
        this.f44301G.post(this.f44300F);
    }

    @Override // p349o.InterfaceC10301C
    public final void dismiss() {
        C10379A c10379a = this.f44305K;
        c10379a.dismiss();
        c10379a.setContentView(null);
        this.f44308o = null;
        this.f44301G.removeCallbacks(this.f44297C);
    }

    /* renamed from: e */
    public final Drawable m16650e() {
        return this.f44305K.getBackground();
    }

    @Override // p349o.InterfaceC10301C
    /* renamed from: f */
    public final C10476r0 mo16423f() {
        return this.f44308o;
    }

    /* renamed from: h */
    public final void m16651h(Drawable drawable) {
        this.f44305K.setBackgroundDrawable(drawable);
    }

    /* renamed from: i */
    public final void m16652i(int i8) {
        this.f44312s = i8;
        this.f44314u = true;
    }

    /* renamed from: k */
    public final void m16653k(int i8) {
        this.f44311r = i8;
    }

    /* renamed from: m */
    public final int m16654m() {
        if (this.f44314u) {
            return this.f44312s;
        }
        return 0;
    }

    /* renamed from: p */
    public void mo16655p(ListAdapter listAdapter) {
        C10382B0 c10382b0 = this.f44319z;
        if (c10382b0 == null) {
            this.f44319z = new C10382B0(this);
        } else {
            ListAdapter listAdapter2 = this.f44307n;
            if (listAdapter2 != null) {
                listAdapter2.unregisterDataSetObserver(c10382b0);
            }
        }
        this.f44307n = listAdapter;
        if (listAdapter != null) {
            listAdapter.registerDataSetObserver(this.f44319z);
        }
        C10476r0 c10476r0 = this.f44308o;
        if (c10476r0 != null) {
            c10476r0.setAdapter(this.f44307n);
        }
    }

    /* renamed from: q */
    public C10476r0 mo16656q(Context context, boolean z8) {
        return new C10476r0(context, z8);
    }

    /* renamed from: r */
    public final void m16657r(int i8) {
        Drawable background = this.f44305K.getBackground();
        if (background == null) {
            this.f44310q = i8;
            return;
        }
        Rect rect = this.f44302H;
        background.getPadding(rect);
        this.f44310q = rect.left + rect.right + i8;
    }
}
