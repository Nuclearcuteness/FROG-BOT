package p349o;

import android.R;
import android.content.Context;
import android.content.Intent;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.view.ActionProvider;
import android.view.ContextMenu;
import android.view.KeyEvent;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;
import com.google.android.gms.internal.cast.AbstractC6689e;
import p241b7.AbstractC6437i;
import p351o1.InterfaceMenuItemC10337a;

/* renamed from: o.a */
/* loaded from: classes3.dex */
public final class C10305a implements InterfaceMenuItemC10337a {

    /* renamed from: a */
    public CharSequence f43983a;

    /* renamed from: b */
    public CharSequence f43984b;

    /* renamed from: c */
    public Intent f43985c;

    /* renamed from: d */
    public char f43986d;

    /* renamed from: e */
    public int f43987e;

    /* renamed from: f */
    public char f43988f;

    /* renamed from: g */
    public int f43989g;

    /* renamed from: h */
    public Drawable f43990h;

    /* renamed from: i */
    public Context f43991i;

    /* renamed from: j */
    public CharSequence f43992j;

    /* renamed from: k */
    public CharSequence f43993k;

    /* renamed from: l */
    public ColorStateList f43994l;

    /* renamed from: m */
    public PorterDuff.Mode f43995m;

    /* renamed from: n */
    public boolean f43996n;

    /* renamed from: o */
    public boolean f43997o;

    /* renamed from: p */
    public int f43998p;

    @Override // p351o1.InterfaceMenuItemC10337a
    /* renamed from: a */
    public final ActionProviderVisibilityListenerC10320p mo16481a() {
        return null;
    }

    @Override // p351o1.InterfaceMenuItemC10337a
    /* renamed from: b */
    public final InterfaceMenuItemC10337a mo16482b(ActionProviderVisibilityListenerC10320p actionProviderVisibilityListenerC10320p) {
        throw new UnsupportedOperationException();
    }

    /* renamed from: c */
    public final void m16483c() {
        Drawable drawable = this.f43990h;
        if (drawable != null) {
            if (this.f43996n || this.f43997o) {
                Drawable m11028R = AbstractC6437i.m11028R(drawable);
                this.f43990h = m11028R;
                Drawable mutate = m11028R.mutate();
                this.f43990h = mutate;
                if (this.f43996n) {
                    mutate.setTintList(this.f43994l);
                }
                if (this.f43997o) {
                    this.f43990h.setTintMode(this.f43995m);
                }
            }
        }
    }

    @Override // android.view.MenuItem
    public final boolean collapseActionView() {
        return false;
    }

    @Override // android.view.MenuItem
    public final boolean expandActionView() {
        return false;
    }

    @Override // android.view.MenuItem
    public final ActionProvider getActionProvider() {
        throw new UnsupportedOperationException();
    }

    @Override // android.view.MenuItem
    public final View getActionView() {
        return null;
    }

    @Override // p351o1.InterfaceMenuItemC10337a, android.view.MenuItem
    public final int getAlphabeticModifiers() {
        return this.f43989g;
    }

    @Override // android.view.MenuItem
    public final char getAlphabeticShortcut() {
        return this.f43988f;
    }

    @Override // p351o1.InterfaceMenuItemC10337a, android.view.MenuItem
    public final CharSequence getContentDescription() {
        return this.f43992j;
    }

    @Override // android.view.MenuItem
    public final int getGroupId() {
        return 0;
    }

    @Override // android.view.MenuItem
    public final Drawable getIcon() {
        return this.f43990h;
    }

    @Override // p351o1.InterfaceMenuItemC10337a, android.view.MenuItem
    public final ColorStateList getIconTintList() {
        return this.f43994l;
    }

    @Override // p351o1.InterfaceMenuItemC10337a, android.view.MenuItem
    public final PorterDuff.Mode getIconTintMode() {
        return this.f43995m;
    }

    @Override // android.view.MenuItem
    public final Intent getIntent() {
        return this.f43985c;
    }

    @Override // android.view.MenuItem
    public final int getItemId() {
        return R.id.home;
    }

    @Override // android.view.MenuItem
    public final ContextMenu.ContextMenuInfo getMenuInfo() {
        return null;
    }

    @Override // p351o1.InterfaceMenuItemC10337a, android.view.MenuItem
    public final int getNumericModifiers() {
        return this.f43987e;
    }

    @Override // android.view.MenuItem
    public final char getNumericShortcut() {
        return this.f43986d;
    }

    @Override // android.view.MenuItem
    public final int getOrder() {
        return 0;
    }

    @Override // android.view.MenuItem
    public final SubMenu getSubMenu() {
        return null;
    }

    @Override // android.view.MenuItem
    public final CharSequence getTitle() {
        return this.f43983a;
    }

    @Override // android.view.MenuItem
    public final CharSequence getTitleCondensed() {
        CharSequence charSequence = this.f43984b;
        return charSequence != null ? charSequence : this.f43983a;
    }

    @Override // p351o1.InterfaceMenuItemC10337a, android.view.MenuItem
    public final CharSequence getTooltipText() {
        return this.f43993k;
    }

    @Override // android.view.MenuItem
    public final boolean hasSubMenu() {
        return false;
    }

    @Override // android.view.MenuItem
    public final boolean isActionViewExpanded() {
        return false;
    }

    @Override // android.view.MenuItem
    public final boolean isCheckable() {
        return (this.f43998p & 1) != 0;
    }

    @Override // android.view.MenuItem
    public final boolean isChecked() {
        return (this.f43998p & 2) != 0;
    }

    @Override // android.view.MenuItem
    public final boolean isEnabled() {
        return (this.f43998p & 16) != 0;
    }

    @Override // android.view.MenuItem
    public final boolean isVisible() {
        return (this.f43998p & 8) == 0;
    }

    @Override // android.view.MenuItem
    public final MenuItem setActionProvider(ActionProvider actionProvider) {
        throw new UnsupportedOperationException();
    }

    @Override // android.view.MenuItem
    public final MenuItem setActionView(View view) {
        throw new UnsupportedOperationException();
    }

    @Override // android.view.MenuItem
    public final MenuItem setAlphabeticShortcut(char c6) {
        this.f43988f = Character.toLowerCase(c6);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setCheckable(boolean z8) {
        this.f43998p = (z8 ? 1 : 0) | (this.f43998p & (-2));
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setChecked(boolean z8) {
        this.f43998p = (z8 ? 2 : 0) | (this.f43998p & (-3));
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setContentDescription(CharSequence charSequence) {
        this.f43992j = charSequence;
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setEnabled(boolean z8) {
        this.f43998p = (z8 ? 16 : 0) | (this.f43998p & (-17));
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setIcon(Drawable drawable) {
        this.f43990h = drawable;
        m16483c();
        return this;
    }

    @Override // p351o1.InterfaceMenuItemC10337a, android.view.MenuItem
    public final MenuItem setIconTintList(ColorStateList colorStateList) {
        this.f43994l = colorStateList;
        this.f43996n = true;
        m16483c();
        return this;
    }

    @Override // p351o1.InterfaceMenuItemC10337a, android.view.MenuItem
    public final MenuItem setIconTintMode(PorterDuff.Mode mode) {
        this.f43995m = mode;
        this.f43997o = true;
        m16483c();
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setIntent(Intent intent) {
        this.f43985c = intent;
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setNumericShortcut(char c6) {
        this.f43986d = c6;
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setOnActionExpandListener(MenuItem.OnActionExpandListener onActionExpandListener) {
        throw new UnsupportedOperationException();
    }

    @Override // android.view.MenuItem
    public final MenuItem setShortcut(char c6, char c8) {
        this.f43986d = c6;
        this.f43988f = Character.toLowerCase(c8);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setTitle(CharSequence charSequence) {
        this.f43983a = charSequence;
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setTitleCondensed(CharSequence charSequence) {
        this.f43984b = charSequence;
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setTooltipText(CharSequence charSequence) {
        this.f43993k = charSequence;
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setVisible(boolean z8) {
        this.f43998p = (this.f43998p & 8) | (z8 ? 0 : 8);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setActionView(int i8) {
        throw new UnsupportedOperationException();
    }

    @Override // p351o1.InterfaceMenuItemC10337a, android.view.MenuItem
    public final MenuItem setAlphabeticShortcut(char c6, int i8) {
        this.f43988f = Character.toLowerCase(c6);
        this.f43989g = KeyEvent.normalizeMetaState(i8);
        return this;
    }

    @Override // p351o1.InterfaceMenuItemC10337a, android.view.MenuItem
    public final InterfaceMenuItemC10337a setContentDescription(CharSequence charSequence) {
        this.f43992j = charSequence;
        return this;
    }

    @Override // p351o1.InterfaceMenuItemC10337a, android.view.MenuItem
    public final MenuItem setNumericShortcut(char c6, int i8) {
        this.f43986d = c6;
        this.f43987e = KeyEvent.normalizeMetaState(i8);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setTitle(int i8) {
        this.f43983a = this.f43991i.getResources().getString(i8);
        return this;
    }

    @Override // p351o1.InterfaceMenuItemC10337a, android.view.MenuItem
    public final InterfaceMenuItemC10337a setTooltipText(CharSequence charSequence) {
        this.f43993k = charSequence;
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setIcon(int i8) {
        this.f43990h = AbstractC6689e.m11945N(this.f43991i, i8);
        m16483c();
        return this;
    }

    @Override // p351o1.InterfaceMenuItemC10337a, android.view.MenuItem
    public final MenuItem setShortcut(char c6, char c8, int i8, int i9) {
        this.f43986d = c6;
        this.f43987e = KeyEvent.normalizeMetaState(i8);
        this.f43988f = Character.toLowerCase(c8);
        this.f43989g = KeyEvent.normalizeMetaState(i9);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setOnMenuItemClickListener(MenuItem.OnMenuItemClickListener onMenuItemClickListener) {
        return this;
    }

    @Override // android.view.MenuItem
    public final void setShowAsAction(int i8) {
    }

    @Override // android.view.MenuItem
    public final MenuItem setShowAsActionFlags(int i8) {
        return this;
    }
}
