package p341n;

import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.os.Build;
import android.util.Log;
import android.view.InflateException;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import p188W.AbstractC5147m;
import p307j1.AbstractC8901m;
import p349o.ActionProviderVisibilityListenerC10320p;
import p349o.C10319o;
import p349o.MenuItemC10324t;
import p351o1.InterfaceMenuItemC10337a;

/* renamed from: n.g */
/* loaded from: classes3.dex */
public final class C10235g {

    /* renamed from: A */
    public CharSequence f43639A;

    /* renamed from: B */
    public CharSequence f43640B;

    /* renamed from: E */
    public final /* synthetic */ C10236h f43643E;

    /* renamed from: a */
    public final Menu f43644a;

    /* renamed from: h */
    public boolean f43651h;

    /* renamed from: i */
    public int f43652i;

    /* renamed from: j */
    public int f43653j;

    /* renamed from: k */
    public CharSequence f43654k;

    /* renamed from: l */
    public CharSequence f43655l;

    /* renamed from: m */
    public int f43656m;

    /* renamed from: n */
    public char f43657n;

    /* renamed from: o */
    public int f43658o;

    /* renamed from: p */
    public char f43659p;

    /* renamed from: q */
    public int f43660q;

    /* renamed from: r */
    public int f43661r;

    /* renamed from: s */
    public boolean f43662s;

    /* renamed from: t */
    public boolean f43663t;

    /* renamed from: u */
    public boolean f43664u;

    /* renamed from: v */
    public int f43665v;

    /* renamed from: w */
    public int f43666w;

    /* renamed from: x */
    public String f43667x;

    /* renamed from: y */
    public String f43668y;

    /* renamed from: z */
    public ActionProviderVisibilityListenerC10320p f43669z;

    /* renamed from: C */
    public ColorStateList f43641C = null;

    /* renamed from: D */
    public PorterDuff.Mode f43642D = null;

    /* renamed from: b */
    public int f43645b = 0;

    /* renamed from: c */
    public int f43646c = 0;

    /* renamed from: d */
    public int f43647d = 0;

    /* renamed from: e */
    public int f43648e = 0;

    /* renamed from: f */
    public boolean f43649f = true;

    /* renamed from: g */
    public boolean f43650g = true;

    public C10235g(C10236h c10236h, Menu menu) {
        this.f43643E = c10236h;
        this.f43644a = menu;
    }

    /* renamed from: a */
    public final Object m16344a(String str, Class[] clsArr, Object[] objArr) {
        try {
            Constructor<?> constructor = Class.forName(str, false, this.f43643E.f43674c.getClassLoader()).getConstructor(clsArr);
            constructor.setAccessible(true);
            return constructor.newInstance(objArr);
        } catch (Exception e3) {
            Log.w("SupportMenuInflater", "Cannot instantiate class: " + str, e3);
            return null;
        }
    }

    /* renamed from: b */
    public final void m16345b(MenuItem menuItem) {
        boolean z8 = false;
        menuItem.setChecked(this.f43662s).setVisible(this.f43663t).setEnabled(this.f43664u).setCheckable(this.f43661r >= 1).setTitleCondensed(this.f43655l).setIcon(this.f43656m);
        int i8 = this.f43665v;
        if (i8 >= 0) {
            menuItem.setShowAsAction(i8);
        }
        String str = this.f43668y;
        C10236h c10236h = this.f43643E;
        if (str != null) {
            if (c10236h.f43674c.isRestricted()) {
                throw new IllegalStateException("The android:onClick attribute cannot be used within a restricted context");
            }
            if (c10236h.f43675d == null) {
                c10236h.f43675d = C10236h.m16346a(c10236h.f43674c);
            }
            Object obj = c10236h.f43675d;
            String str2 = this.f43668y;
            MenuItemOnMenuItemClickListenerC10234f menuItemOnMenuItemClickListenerC10234f = new MenuItemOnMenuItemClickListenerC10234f();
            menuItemOnMenuItemClickListenerC10234f.f43637a = obj;
            Class<?> cls = obj.getClass();
            try {
                menuItemOnMenuItemClickListenerC10234f.f43638b = cls.getMethod(str2, MenuItemOnMenuItemClickListenerC10234f.f43636c);
                menuItem.setOnMenuItemClickListener(menuItemOnMenuItemClickListenerC10234f);
            } catch (Exception e3) {
                StringBuilder m8452w = AbstractC5147m.m8452w("Couldn't resolve menu item onClick handler ", str2, " in class ");
                m8452w.append(cls.getName());
                InflateException inflateException = new InflateException(m8452w.toString());
                inflateException.initCause(e3);
                throw inflateException;
            }
        }
        if (this.f43661r >= 2) {
            if (menuItem instanceof C10319o) {
                C10319o c10319o = (C10319o) menuItem;
                c10319o.f44101x = (c10319o.f44101x & (-5)) | 4;
            } else if (menuItem instanceof MenuItemC10324t) {
                MenuItemC10324t menuItemC10324t = (MenuItemC10324t) menuItem;
                try {
                    Method method = menuItemC10324t.f44113d;
                    InterfaceMenuItemC10337a interfaceMenuItemC10337a = menuItemC10324t.f44112c;
                    if (method == null) {
                        menuItemC10324t.f44113d = interfaceMenuItemC10337a.getClass().getDeclaredMethod("setExclusiveCheckable", Boolean.TYPE);
                    }
                    menuItemC10324t.f44113d.invoke(interfaceMenuItemC10337a, Boolean.TRUE);
                } catch (Exception e8) {
                    Log.w("MenuItemWrapper", "Error while calling setExclusiveCheckable", e8);
                }
            }
        }
        String str3 = this.f43667x;
        if (str3 != null) {
            menuItem.setActionView((View) m16344a(str3, C10236h.f43670e, c10236h.f43672a));
            z8 = true;
        }
        int i9 = this.f43666w;
        if (i9 > 0) {
            if (z8) {
                Log.w("SupportMenuInflater", "Ignoring attribute 'itemActionViewLayout'. Action view already specified.");
            } else {
                menuItem.setActionView(i9);
            }
        }
        ActionProviderVisibilityListenerC10320p actionProviderVisibilityListenerC10320p = this.f43669z;
        if (actionProviderVisibilityListenerC10320p != null) {
            if (menuItem instanceof InterfaceMenuItemC10337a) {
                ((InterfaceMenuItemC10337a) menuItem).mo16482b(actionProviderVisibilityListenerC10320p);
            } else {
                Log.w("MenuItemCompat", "setActionProvider: item does not implement SupportMenuItem; ignoring");
            }
        }
        CharSequence charSequence = this.f43639A;
        boolean z9 = menuItem instanceof InterfaceMenuItemC10337a;
        if (z9) {
            ((InterfaceMenuItemC10337a) menuItem).setContentDescription(charSequence);
        } else if (Build.VERSION.SDK_INT >= 26) {
            AbstractC8901m.m14824h(menuItem, charSequence);
        }
        CharSequence charSequence2 = this.f43640B;
        if (z9) {
            ((InterfaceMenuItemC10337a) menuItem).setTooltipText(charSequence2);
        } else if (Build.VERSION.SDK_INT >= 26) {
            AbstractC8901m.m14832p(menuItem, charSequence2);
        }
        char c6 = this.f43657n;
        int i10 = this.f43658o;
        if (z9) {
            ((InterfaceMenuItemC10337a) menuItem).setAlphabeticShortcut(c6, i10);
        } else if (Build.VERSION.SDK_INT >= 26) {
            AbstractC8901m.m14822f(menuItem, c6, i10);
        }
        char c8 = this.f43659p;
        int i11 = this.f43660q;
        if (z9) {
            ((InterfaceMenuItemC10337a) menuItem).setNumericShortcut(c8, i11);
        } else if (Build.VERSION.SDK_INT >= 26) {
            AbstractC8901m.m14828l(menuItem, c8, i11);
        }
        PorterDuff.Mode mode = this.f43642D;
        if (mode != null) {
            if (z9) {
                ((InterfaceMenuItemC10337a) menuItem).setIconTintMode(mode);
            } else if (Build.VERSION.SDK_INT >= 26) {
                AbstractC8901m.m14827k(menuItem, mode);
            }
        }
        ColorStateList colorStateList = this.f43641C;
        if (colorStateList != null) {
            if (z9) {
                ((InterfaceMenuItemC10337a) menuItem).setIconTintList(colorStateList);
            } else if (Build.VERSION.SDK_INT >= 26) {
                AbstractC8901m.m14826j(menuItem, colorStateList);
            }
        }
    }
}
