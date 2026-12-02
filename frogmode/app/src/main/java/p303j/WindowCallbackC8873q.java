package p303j;

import android.content.Context;
import android.content.res.Resources;
import android.os.Build;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.ActionMode;
import android.view.KeyCharacterMap;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuItem;
import android.view.MotionEvent;
import android.view.SearchEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.view.accessibility.AccessibilityEvent;
import android.widget.PopupWindow;
import androidx.appcompat.widget.ActionBarContextView;
import androidx.appcompat.widget.ViewStubCompat;
import com.frogmode.skeleton.R;
import java.util.ArrayList;
import java.util.List;
import java.util.WeakHashMap;
import p003A2.C0064d0;
import p244c1.AbstractC6453h;
import p288h2.C7541b;
import p341n.AbstractC10229a;
import p341n.AbstractC10239k;
import p341n.AbstractC10240l;
import p341n.AbstractC10241m;
import p341n.C10231c;
import p341n.C10232d;
import p341n.C10233e;
import p349o.MenuC10317m;
import p394t1.AbstractC10914J;
import p394t1.AbstractC10974z;
import p394t1.C10920P;

/* renamed from: j.q */
/* loaded from: classes3.dex */
public final class WindowCallbackC8873q implements Window.Callback {

    /* renamed from: m */
    public final Window.Callback f37081m;

    /* renamed from: n */
    public boolean f37082n;

    /* renamed from: o */
    public boolean f37083o;

    /* renamed from: p */
    public boolean f37084p;

    /* renamed from: q */
    public final /* synthetic */ LayoutInflaterFactory2C8877u f37085q;

    public WindowCallbackC8873q(LayoutInflaterFactory2C8877u layoutInflaterFactory2C8877u, Window.Callback callback) {
        this.f37085q = layoutInflaterFactory2C8877u;
        if (callback == null) {
            throw new IllegalArgumentException("Window callback may not be null");
        }
        this.f37081m = callback;
    }

    /* renamed from: a */
    public final void m14715a(Window.Callback callback) {
        try {
            this.f37082n = true;
            callback.onContentChanged();
        } finally {
            this.f37082n = false;
        }
    }

    /* renamed from: b */
    public final boolean m14716b(int i8, Menu menu) {
        return this.f37081m.onMenuOpened(i8, menu);
    }

    /* renamed from: c */
    public final void m14717c(int i8, Menu menu) {
        this.f37081m.onPanelClosed(i8, menu);
    }

    /* renamed from: d */
    public final void m14718d(List list, Menu menu, int i8) {
        AbstractC10240l.m16352a(this.f37081m, list, menu, i8);
    }

    @Override // android.view.Window.Callback
    public final boolean dispatchGenericMotionEvent(MotionEvent motionEvent) {
        return this.f37081m.dispatchGenericMotionEvent(motionEvent);
    }

    @Override // android.view.Window.Callback
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        boolean z8 = this.f37083o;
        Window.Callback callback = this.f37081m;
        return z8 ? callback.dispatchKeyEvent(keyEvent) : this.f37085q.m14725i(keyEvent) || callback.dispatchKeyEvent(keyEvent);
    }

    /* JADX WARN: Code restructure failed: missing block: B:30:0x0066, code lost:
    
        if (r7 != false) goto L17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0038, code lost:
    
        if (r0 != false) goto L17;
     */
    /* JADX WARN: Removed duplicated region for block: B:11:0x006d A[RETURN] */
    @Override // android.view.Window.Callback
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean dispatchKeyShortcutEvent(KeyEvent keyEvent) {
        boolean z8;
        MenuC10317m menuC10317m;
        boolean performShortcut;
        if (!this.f37081m.dispatchKeyShortcutEvent(keyEvent)) {
            int keyCode = keyEvent.getKeyCode();
            LayoutInflaterFactory2C8877u layoutInflaterFactory2C8877u = this.f37085q;
            C8856D m14732p = layoutInflaterFactory2C8877u.m14732p();
            if (m14732p != null) {
                C8855C c8855c = m14732p.f37013i;
                if (c8855c == null || (menuC10317m = c8855c.f36999p) == null) {
                    performShortcut = false;
                } else {
                    menuC10317m.setQwertyMode(KeyCharacterMap.load(keyEvent.getDeviceId()).getKeyboardType() != 1);
                    performShortcut = menuC10317m.performShortcut(keyCode, keyEvent, 0);
                }
            }
            C8876t c8876t = layoutInflaterFactory2C8877u.f37126R;
            if (c8876t == null || !layoutInflaterFactory2C8877u.m14736u(c8876t, keyEvent.getKeyCode(), keyEvent)) {
                if (layoutInflaterFactory2C8877u.f37126R == null) {
                    C8876t m14731o = layoutInflaterFactory2C8877u.m14731o(0);
                    layoutInflaterFactory2C8877u.m14737v(m14731o, keyEvent);
                    boolean m14736u = layoutInflaterFactory2C8877u.m14736u(m14731o, keyEvent.getKeyCode(), keyEvent);
                    m14731o.f37100k = false;
                }
                z8 = false;
                if (z8) {
                    return false;
                }
            } else {
                C8876t c8876t2 = layoutInflaterFactory2C8877u.f37126R;
                if (c8876t2 != null) {
                    c8876t2.f37101l = true;
                }
            }
            z8 = true;
            if (z8) {
            }
        }
        return true;
    }

    @Override // android.view.Window.Callback
    public final boolean dispatchPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        return this.f37081m.dispatchPopulateAccessibilityEvent(accessibilityEvent);
    }

    @Override // android.view.Window.Callback
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        return this.f37081m.dispatchTouchEvent(motionEvent);
    }

    @Override // android.view.Window.Callback
    public final boolean dispatchTrackballEvent(MotionEvent motionEvent) {
        return this.f37081m.dispatchTrackballEvent(motionEvent);
    }

    /* renamed from: e */
    public final C10233e m14719e(ActionMode.Callback callback) {
        ViewGroup viewGroup;
        LayoutInflaterFactory2C8877u layoutInflaterFactory2C8877u = this.f37085q;
        C0064d0 c0064d0 = new C0064d0(layoutInflaterFactory2C8877u.f37148q, callback);
        AbstractC10229a abstractC10229a = layoutInflaterFactory2C8877u.f37156y;
        if (abstractC10229a != null) {
            abstractC10229a.mo14677a();
        }
        C7541b c7541b = new C7541b(layoutInflaterFactory2C8877u, c0064d0);
        C8856D m14732p = layoutInflaterFactory2C8877u.m14732p();
        if (m14732p != null) {
            C8855C c8855c = m14732p.f37013i;
            if (c8855c != null) {
                c8855c.mo14677a();
            }
            m14732p.f37007c.setHideOnContentScrollEnabled(false);
            m14732p.f37010f.m10125e();
            C8855C c8855c2 = new C8855C(m14732p, m14732p.f37010f.getContext(), c7541b);
            MenuC10317m menuC10317m = c8855c2.f36999p;
            menuC10317m.m16511w();
            try {
                if (((C0064d0) c8855c2.f37000q.f31039m).m199D(c8855c2, menuC10317m)) {
                    m14732p.f37013i = c8855c2;
                    c8855c2.mo14683g();
                    m14732p.f37010f.m10123c(c8855c2);
                    m14732p.m14692Z(true);
                } else {
                    c8855c2 = null;
                }
                layoutInflaterFactory2C8877u.f37156y = c8855c2;
            } finally {
                menuC10317m.m16510v();
            }
        }
        if (layoutInflaterFactory2C8877u.f37156y == null) {
            C10920P c10920p = layoutInflaterFactory2C8877u.f37111C;
            if (c10920p != null) {
                c10920p.m17780b();
            }
            AbstractC10229a abstractC10229a2 = layoutInflaterFactory2C8877u.f37156y;
            if (abstractC10229a2 != null) {
                abstractC10229a2.mo14677a();
            }
            if (layoutInflaterFactory2C8877u.f37157z == null) {
                if (layoutInflaterFactory2C8877u.f37122N) {
                    TypedValue typedValue = new TypedValue();
                    Context context = layoutInflaterFactory2C8877u.f37148q;
                    Resources.Theme theme = context.getTheme();
                    theme.resolveAttribute(R.attr.actionBarTheme, typedValue, true);
                    if (typedValue.resourceId != 0) {
                        Resources.Theme newTheme = context.getResources().newTheme();
                        newTheme.setTo(theme);
                        newTheme.applyStyle(typedValue.resourceId, true);
                        C10231c c10231c = new C10231c(context, 0);
                        c10231c.getTheme().setTo(newTheme);
                        context = c10231c;
                    }
                    layoutInflaterFactory2C8877u.f37157z = new ActionBarContextView(context, null);
                    PopupWindow popupWindow = new PopupWindow(context, (AttributeSet) null, R.attr.actionModePopupWindowStyle);
                    layoutInflaterFactory2C8877u.f37109A = popupWindow;
                    AbstractC6453h.m11076E(popupWindow, 2);
                    layoutInflaterFactory2C8877u.f37109A.setContentView(layoutInflaterFactory2C8877u.f37157z);
                    layoutInflaterFactory2C8877u.f37109A.setWidth(-1);
                    context.getTheme().resolveAttribute(R.attr.actionBarSize, typedValue, true);
                    layoutInflaterFactory2C8877u.f37157z.setContentHeight(TypedValue.complexToDimensionPixelSize(typedValue.data, context.getResources().getDisplayMetrics()));
                    layoutInflaterFactory2C8877u.f37109A.setHeight(-2);
                    layoutInflaterFactory2C8877u.f37110B = new RunnableC8866j(layoutInflaterFactory2C8877u, 1);
                } else {
                    ViewStubCompat viewStubCompat = (ViewStubCompat) layoutInflaterFactory2C8877u.f37114F.findViewById(R.id.action_mode_bar_stub);
                    if (viewStubCompat != null) {
                        viewStubCompat.setLayoutInflater(LayoutInflater.from(layoutInflaterFactory2C8877u.m14729m()));
                        layoutInflaterFactory2C8877u.f37157z = (ActionBarContextView) viewStubCompat.m10167a();
                    }
                }
            }
            if (layoutInflaterFactory2C8877u.f37157z != null) {
                C10920P c10920p2 = layoutInflaterFactory2C8877u.f37111C;
                if (c10920p2 != null) {
                    c10920p2.m17780b();
                }
                layoutInflaterFactory2C8877u.f37157z.m10125e();
                Context context2 = layoutInflaterFactory2C8877u.f37157z.getContext();
                ActionBarContextView actionBarContextView = layoutInflaterFactory2C8877u.f37157z;
                C10232d c10232d = new C10232d();
                c10232d.f43628o = context2;
                c10232d.f43629p = actionBarContextView;
                c10232d.f43630q = c7541b;
                MenuC10317m menuC10317m2 = new MenuC10317m(actionBarContextView.getContext());
                menuC10317m2.f44059l = 1;
                c10232d.f43633t = menuC10317m2;
                menuC10317m2.f44052e = c10232d;
                if (c0064d0.m199D(c10232d, menuC10317m2)) {
                    c10232d.mo14683g();
                    layoutInflaterFactory2C8877u.f37157z.m10123c(c10232d);
                    layoutInflaterFactory2C8877u.f37156y = c10232d;
                    if (layoutInflaterFactory2C8877u.f37113E && (viewGroup = layoutInflaterFactory2C8877u.f37114F) != null && viewGroup.isLaidOut()) {
                        layoutInflaterFactory2C8877u.f37157z.setAlpha(0.0f);
                        C10920P m17767a = AbstractC10914J.m17767a(layoutInflaterFactory2C8877u.f37157z);
                        m17767a.m17779a(1.0f);
                        layoutInflaterFactory2C8877u.f37111C = m17767a;
                        m17767a.m17782d(new C8868l(1, layoutInflaterFactory2C8877u));
                    } else {
                        layoutInflaterFactory2C8877u.f37157z.setAlpha(1.0f);
                        layoutInflaterFactory2C8877u.f37157z.setVisibility(0);
                        if (layoutInflaterFactory2C8877u.f37157z.getParent() instanceof View) {
                            View view = (View) layoutInflaterFactory2C8877u.f37157z.getParent();
                            WeakHashMap weakHashMap = AbstractC10914J.f46500a;
                            AbstractC10974z.m17896c(view);
                        }
                    }
                    if (layoutInflaterFactory2C8877u.f37109A != null) {
                        layoutInflaterFactory2C8877u.f37149r.getDecorView().post(layoutInflaterFactory2C8877u.f37110B);
                    }
                } else {
                    layoutInflaterFactory2C8877u.f37156y = null;
                }
            }
            layoutInflaterFactory2C8877u.m14739x();
            layoutInflaterFactory2C8877u.f37156y = layoutInflaterFactory2C8877u.f37156y;
        }
        layoutInflaterFactory2C8877u.m14739x();
        AbstractC10229a abstractC10229a3 = layoutInflaterFactory2C8877u.f37156y;
        if (abstractC10229a3 != null) {
            return c0064d0.m215k(abstractC10229a3);
        }
        return null;
    }

    @Override // android.view.Window.Callback
    public final void onActionModeFinished(ActionMode actionMode) {
        this.f37081m.onActionModeFinished(actionMode);
    }

    @Override // android.view.Window.Callback
    public final void onActionModeStarted(ActionMode actionMode) {
        this.f37081m.onActionModeStarted(actionMode);
    }

    @Override // android.view.Window.Callback
    public final void onAttachedToWindow() {
        this.f37081m.onAttachedToWindow();
    }

    @Override // android.view.Window.Callback
    public final void onContentChanged() {
        if (this.f37082n) {
            this.f37081m.onContentChanged();
        }
    }

    @Override // android.view.Window.Callback
    public final boolean onCreatePanelMenu(int i8, Menu menu) {
        if (i8 != 0 || (menu instanceof MenuC10317m)) {
            return this.f37081m.onCreatePanelMenu(i8, menu);
        }
        return false;
    }

    @Override // android.view.Window.Callback
    public final View onCreatePanelView(int i8) {
        return this.f37081m.onCreatePanelView(i8);
    }

    @Override // android.view.Window.Callback
    public final void onDetachedFromWindow() {
        this.f37081m.onDetachedFromWindow();
    }

    @Override // android.view.Window.Callback
    public final boolean onMenuItemSelected(int i8, MenuItem menuItem) {
        return this.f37081m.onMenuItemSelected(i8, menuItem);
    }

    @Override // android.view.Window.Callback
    public final boolean onMenuOpened(int i8, Menu menu) {
        m14716b(i8, menu);
        LayoutInflaterFactory2C8877u layoutInflaterFactory2C8877u = this.f37085q;
        if (i8 != 108) {
            layoutInflaterFactory2C8877u.getClass();
            return true;
        }
        C8856D m14732p = layoutInflaterFactory2C8877u.m14732p();
        if (m14732p != null && true != m14732p.f37016l) {
            m14732p.f37016l = true;
            ArrayList arrayList = m14732p.f37017m;
            if (arrayList.size() > 0) {
                arrayList.get(0).getClass();
                throw new ClassCastException();
            }
        }
        return true;
    }

    @Override // android.view.Window.Callback
    public final void onPanelClosed(int i8, Menu menu) {
        if (this.f37084p) {
            this.f37081m.onPanelClosed(i8, menu);
            return;
        }
        m14717c(i8, menu);
        LayoutInflaterFactory2C8877u layoutInflaterFactory2C8877u = this.f37085q;
        if (i8 != 108) {
            if (i8 != 0) {
                layoutInflaterFactory2C8877u.getClass();
                return;
            }
            C8876t m14731o = layoutInflaterFactory2C8877u.m14731o(i8);
            if (m14731o.f37102m) {
                layoutInflaterFactory2C8877u.m14724h(m14731o, false);
                return;
            }
            return;
        }
        C8856D m14732p = layoutInflaterFactory2C8877u.m14732p();
        if (m14732p == null || !m14732p.f37016l) {
            return;
        }
        m14732p.f37016l = false;
        ArrayList arrayList = m14732p.f37017m;
        if (arrayList.size() <= 0) {
            return;
        }
        arrayList.get(0).getClass();
        throw new ClassCastException();
    }

    @Override // android.view.Window.Callback
    public final void onPointerCaptureChanged(boolean z8) {
        AbstractC10241m.m16353a(this.f37081m, z8);
    }

    @Override // android.view.Window.Callback
    public final boolean onPreparePanel(int i8, View view, Menu menu) {
        MenuC10317m menuC10317m = menu instanceof MenuC10317m ? (MenuC10317m) menu : null;
        if (i8 == 0 && menuC10317m == null) {
            return false;
        }
        if (menuC10317m != null) {
            menuC10317m.f44071x = true;
        }
        boolean onPreparePanel = this.f37081m.onPreparePanel(i8, view, menu);
        if (menuC10317m != null) {
            menuC10317m.f44071x = false;
        }
        return onPreparePanel;
    }

    @Override // android.view.Window.Callback
    public final void onProvideKeyboardShortcuts(List list, Menu menu, int i8) {
        MenuC10317m menuC10317m = this.f37085q.m14731o(0).f37097h;
        if (menuC10317m != null) {
            m14718d(list, menuC10317m, i8);
        } else {
            m14718d(list, menu, i8);
        }
    }

    @Override // android.view.Window.Callback
    public final boolean onSearchRequested(SearchEvent searchEvent) {
        return AbstractC10239k.m16350a(this.f37081m, searchEvent);
    }

    @Override // android.view.Window.Callback
    public final void onWindowAttributesChanged(WindowManager.LayoutParams layoutParams) {
        this.f37081m.onWindowAttributesChanged(layoutParams);
    }

    @Override // android.view.Window.Callback
    public final void onWindowFocusChanged(boolean z8) {
        this.f37081m.onWindowFocusChanged(z8);
    }

    @Override // android.view.Window.Callback
    public final ActionMode onWindowStartingActionMode(ActionMode.Callback callback, int i8) {
        return (this.f37085q.f37112D && i8 == 0) ? m14719e(callback) : AbstractC10239k.m16351b(this.f37081m, callback, i8);
    }

    @Override // android.view.Window.Callback
    public final boolean onSearchRequested() {
        return this.f37081m.onSearchRequested();
    }

    @Override // android.view.Window.Callback
    public final ActionMode onWindowStartingActionMode(ActionMode.Callback callback) {
        if (Build.VERSION.SDK_INT >= 23) {
            return null;
        }
        if (this.f37085q.f37112D) {
            return m14719e(callback);
        }
        return this.f37081m.onWindowStartingActionMode(callback);
    }
}
