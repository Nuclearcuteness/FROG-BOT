package p349o;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;

/* renamed from: o.F */
/* loaded from: classes3.dex */
public final class SubMenuC10304F extends MenuC10317m implements SubMenu {

    /* renamed from: A */
    public final C10319o f43981A;

    /* renamed from: z */
    public final MenuC10317m f43982z;

    public SubMenuC10304F(Context context, MenuC10317m menuC10317m, C10319o c10319o) {
        super(context);
        this.f43982z = menuC10317m;
        this.f43981A = c10319o;
    }

    @Override // p349o.MenuC10317m
    /* renamed from: d */
    public final boolean mo16473d(C10319o c10319o) {
        return this.f43982z.mo16473d(c10319o);
    }

    @Override // p349o.MenuC10317m
    /* renamed from: e */
    public final boolean mo16474e(MenuC10317m menuC10317m, MenuItem menuItem) {
        return super.mo16474e(menuC10317m, menuItem) || this.f43982z.mo16474e(menuC10317m, menuItem);
    }

    @Override // p349o.MenuC10317m
    /* renamed from: f */
    public final boolean mo16475f(C10319o c10319o) {
        return this.f43982z.mo16475f(c10319o);
    }

    @Override // android.view.SubMenu
    public final MenuItem getItem() {
        return this.f43981A;
    }

    @Override // p349o.MenuC10317m
    /* renamed from: j */
    public final String mo16476j() {
        C10319o c10319o = this.f43981A;
        int i8 = c10319o != null ? c10319o.f44078a : 0;
        if (i8 == 0) {
            return null;
        }
        return AbstractC10303E.m16467u(i8, "android:menu:actionviewstates:");
    }

    @Override // p349o.MenuC10317m
    /* renamed from: k */
    public final MenuC10317m mo16477k() {
        return this.f43982z.mo16477k();
    }

    @Override // p349o.MenuC10317m
    /* renamed from: m */
    public final boolean mo16478m() {
        return this.f43982z.mo16478m();
    }

    @Override // p349o.MenuC10317m
    /* renamed from: n */
    public final boolean mo16479n() {
        return this.f43982z.mo16479n();
    }

    @Override // p349o.MenuC10317m
    /* renamed from: o */
    public final boolean mo16480o() {
        return this.f43982z.mo16480o();
    }

    @Override // p349o.MenuC10317m, android.view.Menu
    public final void setGroupDividerEnabled(boolean z8) {
        this.f43982z.setGroupDividerEnabled(z8);
    }

    @Override // android.view.SubMenu
    public final SubMenu setHeaderIcon(Drawable drawable) {
        m16509u(0, null, 0, drawable, null);
        return this;
    }

    @Override // android.view.SubMenu
    public final SubMenu setHeaderTitle(CharSequence charSequence) {
        m16509u(0, charSequence, 0, null, null);
        return this;
    }

    @Override // android.view.SubMenu
    public final SubMenu setHeaderView(View view) {
        m16509u(0, null, 0, null, view);
        return this;
    }

    @Override // android.view.SubMenu
    public final SubMenu setIcon(Drawable drawable) {
        this.f43981A.setIcon(drawable);
        return this;
    }

    @Override // p349o.MenuC10317m, android.view.Menu
    public final void setQwertyMode(boolean z8) {
        this.f43982z.setQwertyMode(z8);
    }

    @Override // android.view.SubMenu
    public final SubMenu setHeaderIcon(int i8) {
        m16509u(0, null, i8, null, null);
        return this;
    }

    @Override // android.view.SubMenu
    public final SubMenu setHeaderTitle(int i8) {
        m16509u(i8, null, 0, null, null);
        return this;
    }

    @Override // android.view.SubMenu
    public final SubMenu setIcon(int i8) {
        this.f43981A.setIcon(i8);
        return this;
    }
}
