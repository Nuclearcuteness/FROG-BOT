package p349o;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Rect;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import android.widget.PopupWindow;
import android.widget.TextView;
import com.frogmode.skeleton.R;
import p358p.C10398J0;
import p358p.C10476r0;

/* renamed from: o.D */
/* loaded from: classes3.dex */
public final class ViewOnKeyListenerC10302D extends AbstractC10325u implements PopupWindow.OnDismissListener, View.OnKeyListener {

    /* renamed from: A */
    public ViewTreeObserver f43962A;

    /* renamed from: B */
    public boolean f43963B;

    /* renamed from: C */
    public boolean f43964C;

    /* renamed from: D */
    public int f43965D;

    /* renamed from: E */
    public int f43966E = 0;

    /* renamed from: F */
    public boolean f43967F;

    /* renamed from: n */
    public final Context f43968n;

    /* renamed from: o */
    public final MenuC10317m f43969o;

    /* renamed from: p */
    public final C10314j f43970p;

    /* renamed from: q */
    public final boolean f43971q;

    /* renamed from: r */
    public final int f43972r;

    /* renamed from: s */
    public final int f43973s;

    /* renamed from: t */
    public final C10398J0 f43974t;

    /* renamed from: u */
    public final ViewTreeObserverOnGlobalLayoutListenerC10308d f43975u;

    /* renamed from: v */
    public final ViewOnAttachStateChangeListenerC10309e f43976v;

    /* renamed from: w */
    public C10326v f43977w;

    /* renamed from: x */
    public View f43978x;

    /* renamed from: y */
    public View f43979y;

    /* renamed from: z */
    public InterfaceC10328x f43980z;

    public ViewOnKeyListenerC10302D(int i8, Context context, View view, MenuC10317m menuC10317m, boolean z8) {
        int i9 = 1;
        this.f43975u = new ViewTreeObserverOnGlobalLayoutListenerC10308d(i9, this);
        this.f43976v = new ViewOnAttachStateChangeListenerC10309e(this, i9);
        this.f43968n = context;
        this.f43969o = menuC10317m;
        this.f43971q = z8;
        this.f43970p = new C10314j(menuC10317m, LayoutInflater.from(context), z8, R.layout.abc_popup_menu_item_layout);
        this.f43973s = i8;
        Resources resources = context.getResources();
        this.f43972r = Math.max(resources.getDisplayMetrics().widthPixels / 2, resources.getDimensionPixelSize(R.dimen.abc_config_prefDialogWidth));
        this.f43978x = view;
        this.f43974t = new C10398J0(context, null, i8);
        menuC10317m.m16498b(this, context);
    }

    @Override // p349o.InterfaceC10301C
    /* renamed from: a */
    public final boolean mo16421a() {
        return !this.f43963B && this.f43974t.f44305K.isShowing();
    }

    @Override // p349o.InterfaceC10329y
    /* renamed from: b */
    public final void mo16424b() {
        this.f43964C = false;
        C10314j c10314j = this.f43970p;
        if (c10314j != null) {
            c10314j.notifyDataSetChanged();
        }
    }

    @Override // p349o.InterfaceC10301C
    /* renamed from: c */
    public final void mo16422c() {
        View view;
        if (mo16421a()) {
            return;
        }
        if (this.f43963B || (view = this.f43978x) == null) {
            throw new IllegalStateException("StandardMenuPopup cannot be used without an anchor");
        }
        this.f43979y = view;
        C10398J0 c10398j0 = this.f43974t;
        c10398j0.f44305K.setOnDismissListener(this);
        c10398j0.f44296B = this;
        c10398j0.f44304J = true;
        c10398j0.f44305K.setFocusable(true);
        View view2 = this.f43979y;
        boolean z8 = this.f43962A == null;
        ViewTreeObserver viewTreeObserver = view2.getViewTreeObserver();
        this.f43962A = viewTreeObserver;
        if (z8) {
            viewTreeObserver.addOnGlobalLayoutListener(this.f43975u);
        }
        view2.addOnAttachStateChangeListener(this.f43976v);
        c10398j0.f44295A = view2;
        c10398j0.f44317x = this.f43966E;
        boolean z9 = this.f43964C;
        Context context = this.f43968n;
        C10314j c10314j = this.f43970p;
        if (!z9) {
            this.f43965D = AbstractC10325u.m16516m(c10314j, context, this.f43972r);
            this.f43964C = true;
        }
        c10398j0.m16657r(this.f43965D);
        c10398j0.f44305K.setInputMethodMode(2);
        Rect rect = this.f44114m;
        c10398j0.f44303I = rect != null ? new Rect(rect) : null;
        c10398j0.mo16422c();
        C10476r0 c10476r0 = c10398j0.f44308o;
        c10476r0.setOnKeyListener(this);
        if (this.f43967F) {
            MenuC10317m menuC10317m = this.f43969o;
            if (menuC10317m.f44060m != null) {
                FrameLayout frameLayout = (FrameLayout) LayoutInflater.from(context).inflate(R.layout.abc_popup_menu_header_item_layout, (ViewGroup) c10476r0, false);
                TextView textView = (TextView) frameLayout.findViewById(android.R.id.title);
                if (textView != null) {
                    textView.setText(menuC10317m.f44060m);
                }
                frameLayout.setEnabled(false);
                c10476r0.addHeaderView(frameLayout, null, false);
            }
        }
        c10398j0.mo16655p(c10314j);
        c10398j0.mo16422c();
    }

    @Override // p349o.InterfaceC10301C
    public final void dismiss() {
        if (mo16421a()) {
            this.f43974t.dismiss();
        }
    }

    @Override // p349o.InterfaceC10329y
    /* renamed from: e */
    public final void mo16425e(MenuC10317m menuC10317m, boolean z8) {
        if (menuC10317m != this.f43969o) {
            return;
        }
        dismiss();
        InterfaceC10328x interfaceC10328x = this.f43980z;
        if (interfaceC10328x != null) {
            interfaceC10328x.mo14704e(menuC10317m, z8);
        }
    }

    @Override // p349o.InterfaceC10301C
    /* renamed from: f */
    public final C10476r0 mo16423f() {
        return this.f43974t.f44308o;
    }

    @Override // p349o.InterfaceC10329y
    /* renamed from: g */
    public final void mo16426g(InterfaceC10328x interfaceC10328x) {
        this.f43980z = interfaceC10328x;
    }

    @Override // p349o.InterfaceC10329y
    /* renamed from: i */
    public final boolean mo16427i() {
        return false;
    }

    @Override // p349o.InterfaceC10329y
    /* renamed from: j */
    public final boolean mo16428j(SubMenuC10304F subMenuC10304F) {
        if (subMenuC10304F.hasVisibleItems()) {
            View view = this.f43979y;
            C10327w c10327w = new C10327w(this.f43973s, this.f43968n, view, subMenuC10304F, this.f43971q);
            InterfaceC10328x interfaceC10328x = this.f43980z;
            c10327w.f44123h = interfaceC10328x;
            AbstractC10325u abstractC10325u = c10327w.f44124i;
            if (abstractC10325u != null) {
                abstractC10325u.mo16426g(interfaceC10328x);
            }
            boolean m16517u = AbstractC10325u.m16517u(subMenuC10304F);
            c10327w.f44122g = m16517u;
            AbstractC10325u abstractC10325u2 = c10327w.f44124i;
            if (abstractC10325u2 != null) {
                abstractC10325u2.mo16431o(m16517u);
            }
            c10327w.f44125j = this.f43977w;
            this.f43977w = null;
            this.f43969o.m16499c(false);
            C10398J0 c10398j0 = this.f43974t;
            int i8 = c10398j0.f44311r;
            int m16654m = c10398j0.m16654m();
            if ((Gravity.getAbsoluteGravity(this.f43966E, this.f43978x.getLayoutDirection()) & 7) == 5) {
                i8 += this.f43978x.getWidth();
            }
            if (!c10327w.m16519b()) {
                if (c10327w.f44120e != null) {
                    c10327w.m16521d(i8, m16654m, true, true);
                }
            }
            InterfaceC10328x interfaceC10328x2 = this.f43980z;
            if (interfaceC10328x2 != null) {
                interfaceC10328x2.mo14705v(subMenuC10304F);
            }
            return true;
        }
        return false;
    }

    @Override // p349o.AbstractC10325u
    /* renamed from: n */
    public final void mo16430n(View view) {
        this.f43978x = view;
    }

    @Override // p349o.AbstractC10325u
    /* renamed from: o */
    public final void mo16431o(boolean z8) {
        this.f43970p.f44043o = z8;
    }

    @Override // android.widget.PopupWindow.OnDismissListener
    public final void onDismiss() {
        this.f43963B = true;
        this.f43969o.m16499c(true);
        ViewTreeObserver viewTreeObserver = this.f43962A;
        if (viewTreeObserver != null) {
            if (!viewTreeObserver.isAlive()) {
                this.f43962A = this.f43979y.getViewTreeObserver();
            }
            this.f43962A.removeGlobalOnLayoutListener(this.f43975u);
            this.f43962A = null;
        }
        this.f43979y.removeOnAttachStateChangeListener(this.f43976v);
        C10326v c10326v = this.f43977w;
        if (c10326v != null) {
            c10326v.onDismiss();
        }
    }

    @Override // android.view.View.OnKeyListener
    public final boolean onKey(View view, int i8, KeyEvent keyEvent) {
        if (keyEvent.getAction() != 1 || i8 != 82) {
            return false;
        }
        dismiss();
        return true;
    }

    @Override // p349o.AbstractC10325u
    /* renamed from: p */
    public final void mo16432p(int i8) {
        this.f43966E = i8;
    }

    @Override // p349o.AbstractC10325u
    /* renamed from: q */
    public final void mo16433q(int i8) {
        this.f43974t.f44311r = i8;
    }

    @Override // p349o.AbstractC10325u
    /* renamed from: r */
    public final void mo16434r(PopupWindow.OnDismissListener onDismissListener) {
        this.f43977w = (C10326v) onDismissListener;
    }

    @Override // p349o.AbstractC10325u
    /* renamed from: s */
    public final void mo16435s(boolean z8) {
        this.f43967F = z8;
    }

    @Override // p349o.AbstractC10325u
    /* renamed from: t */
    public final void mo16436t(int i8) {
        this.f43974t.m16652i(i8);
    }

    @Override // p349o.AbstractC10325u
    /* renamed from: l */
    public final void mo16429l(MenuC10317m menuC10317m) {
    }
}
