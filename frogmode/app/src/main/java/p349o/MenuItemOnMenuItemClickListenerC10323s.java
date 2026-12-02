package p349o;

import android.view.MenuItem;

/* renamed from: o.s */
/* loaded from: classes3.dex */
public final class MenuItemOnMenuItemClickListenerC10323s implements MenuItem.OnMenuItemClickListener {

    /* renamed from: a */
    public final MenuItem.OnMenuItemClickListener f44110a;

    /* renamed from: b */
    public final /* synthetic */ MenuItemC10324t f44111b;

    public MenuItemOnMenuItemClickListenerC10323s(MenuItemC10324t menuItemC10324t, MenuItem.OnMenuItemClickListener onMenuItemClickListener) {
        this.f44111b = menuItemC10324t;
        this.f44110a = onMenuItemClickListener;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public final boolean onMenuItemClick(MenuItem menuItem) {
        return this.f44110a.onMenuItemClick(this.f44111b.m3517i(menuItem));
    }
}
