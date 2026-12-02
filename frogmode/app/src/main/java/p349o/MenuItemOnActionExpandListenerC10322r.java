package p349o;

import android.view.MenuItem;

/* renamed from: o.r */
/* loaded from: classes3.dex */
public final class MenuItemOnActionExpandListenerC10322r implements MenuItem.OnActionExpandListener {

    /* renamed from: a */
    public final MenuItem.OnActionExpandListener f44108a;

    /* renamed from: b */
    public final /* synthetic */ MenuItemC10324t f44109b;

    public MenuItemOnActionExpandListenerC10322r(MenuItemC10324t menuItemC10324t, MenuItem.OnActionExpandListener onActionExpandListener) {
        this.f44109b = menuItemC10324t;
        this.f44108a = onActionExpandListener;
    }

    @Override // android.view.MenuItem.OnActionExpandListener
    public final boolean onMenuItemActionCollapse(MenuItem menuItem) {
        return this.f44108a.onMenuItemActionCollapse(this.f44109b.m3517i(menuItem));
    }

    @Override // android.view.MenuItem.OnActionExpandListener
    public final boolean onMenuItemActionExpand(MenuItem menuItem) {
        return this.f44108a.onMenuItemActionExpand(this.f44109b.m3517i(menuItem));
    }
}
