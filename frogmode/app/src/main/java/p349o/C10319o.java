package p349o;

import android.content.Context;
import android.content.Intent;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.view.ActionProvider;
import android.view.ContextMenu;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import java.util.ArrayList;
import p189W0.C5179E;
import p241b7.AbstractC6437i;
import p248c5.AbstractC6537b;
import p351o1.InterfaceMenuItemC10337a;

/* renamed from: o.o */
/* loaded from: classes3.dex */
public final class C10319o implements InterfaceMenuItemC10337a {

    /* renamed from: A */
    public ActionProviderVisibilityListenerC10320p f44075A;

    /* renamed from: B */
    public MenuItem.OnActionExpandListener f44076B;

    /* renamed from: a */
    public final int f44078a;

    /* renamed from: b */
    public final int f44079b;

    /* renamed from: c */
    public final int f44080c;

    /* renamed from: d */
    public final int f44081d;

    /* renamed from: e */
    public CharSequence f44082e;

    /* renamed from: f */
    public CharSequence f44083f;

    /* renamed from: g */
    public Intent f44084g;

    /* renamed from: h */
    public char f44085h;

    /* renamed from: j */
    public char f44087j;

    /* renamed from: l */
    public Drawable f44089l;

    /* renamed from: n */
    public final MenuC10317m f44091n;

    /* renamed from: o */
    public SubMenuC10304F f44092o;

    /* renamed from: p */
    public MenuItem.OnMenuItemClickListener f44093p;

    /* renamed from: q */
    public CharSequence f44094q;

    /* renamed from: r */
    public CharSequence f44095r;

    /* renamed from: y */
    public int f44102y;

    /* renamed from: z */
    public View f44103z;

    /* renamed from: i */
    public int f44086i = 4096;

    /* renamed from: k */
    public int f44088k = 4096;

    /* renamed from: m */
    public int f44090m = 0;

    /* renamed from: s */
    public ColorStateList f44096s = null;

    /* renamed from: t */
    public PorterDuff.Mode f44097t = null;

    /* renamed from: u */
    public boolean f44098u = false;

    /* renamed from: v */
    public boolean f44099v = false;

    /* renamed from: w */
    public boolean f44100w = false;

    /* renamed from: x */
    public int f44101x = 16;

    /* renamed from: C */
    public boolean f44077C = false;

    public C10319o(MenuC10317m menuC10317m, int i8, int i9, int i10, int i11, CharSequence charSequence, int i12) {
        this.f44091n = menuC10317m;
        this.f44078a = i9;
        this.f44079b = i8;
        this.f44080c = i10;
        this.f44081d = i11;
        this.f44082e = charSequence;
        this.f44102y = i12;
    }

    /* renamed from: c */
    public static void m16512c(StringBuilder sb, int i8, int i9, String str) {
        if ((i8 & i9) == i9) {
            sb.append(str);
        }
    }

    @Override // p351o1.InterfaceMenuItemC10337a
    /* renamed from: a */
    public final ActionProviderVisibilityListenerC10320p mo16481a() {
        return this.f44075A;
    }

    @Override // p351o1.InterfaceMenuItemC10337a
    /* renamed from: b */
    public final InterfaceMenuItemC10337a mo16482b(ActionProviderVisibilityListenerC10320p actionProviderVisibilityListenerC10320p) {
        this.f44103z = null;
        this.f44075A = actionProviderVisibilityListenerC10320p;
        this.f44091n.m16504p(true);
        ActionProviderVisibilityListenerC10320p actionProviderVisibilityListenerC10320p2 = this.f44075A;
        if (actionProviderVisibilityListenerC10320p2 != null) {
            actionProviderVisibilityListenerC10320p2.f44104a = new C5179E(28, this);
            actionProviderVisibilityListenerC10320p2.f44105b.setVisibilityListener(actionProviderVisibilityListenerC10320p2);
        }
        return this;
    }

    @Override // android.view.MenuItem
    public final boolean collapseActionView() {
        if ((this.f44102y & 8) == 0) {
            return false;
        }
        if (this.f44103z == null) {
            return true;
        }
        MenuItem.OnActionExpandListener onActionExpandListener = this.f44076B;
        if (onActionExpandListener == null || onActionExpandListener.onMenuItemActionCollapse(this)) {
            return this.f44091n.mo16473d(this);
        }
        return false;
    }

    /* renamed from: d */
    public final Drawable m16513d(Drawable drawable) {
        if (drawable != null && this.f44100w && (this.f44098u || this.f44099v)) {
            drawable = AbstractC6437i.m11028R(drawable).mutate();
            if (this.f44098u) {
                drawable.setTintList(this.f44096s);
            }
            if (this.f44099v) {
                drawable.setTintMode(this.f44097t);
            }
            this.f44100w = false;
        }
        return drawable;
    }

    /* renamed from: e */
    public final boolean m16514e() {
        ActionProviderVisibilityListenerC10320p actionProviderVisibilityListenerC10320p;
        if ((this.f44102y & 8) != 0) {
            if (this.f44103z == null && (actionProviderVisibilityListenerC10320p = this.f44075A) != null) {
                this.f44103z = actionProviderVisibilityListenerC10320p.f44105b.onCreateActionView(this);
            }
            if (this.f44103z != null) {
                return true;
            }
        }
        return false;
    }

    @Override // android.view.MenuItem
    public final boolean expandActionView() {
        if (!m16514e()) {
            return false;
        }
        MenuItem.OnActionExpandListener onActionExpandListener = this.f44076B;
        if (onActionExpandListener == null || onActionExpandListener.onMenuItemActionExpand(this)) {
            return this.f44091n.mo16475f(this);
        }
        return false;
    }

    /* renamed from: f */
    public final void m16515f(boolean z8) {
        if (z8) {
            this.f44101x |= 32;
        } else {
            this.f44101x &= -33;
        }
    }

    @Override // android.view.MenuItem
    public final ActionProvider getActionProvider() {
        throw new UnsupportedOperationException("This is not supported, use MenuItemCompat.getActionProvider()");
    }

    @Override // android.view.MenuItem
    public final View getActionView() {
        View view = this.f44103z;
        if (view != null) {
            return view;
        }
        ActionProviderVisibilityListenerC10320p actionProviderVisibilityListenerC10320p = this.f44075A;
        if (actionProviderVisibilityListenerC10320p == null) {
            return null;
        }
        View onCreateActionView = actionProviderVisibilityListenerC10320p.f44105b.onCreateActionView(this);
        this.f44103z = onCreateActionView;
        return onCreateActionView;
    }

    @Override // p351o1.InterfaceMenuItemC10337a, android.view.MenuItem
    public final int getAlphabeticModifiers() {
        return this.f44088k;
    }

    @Override // android.view.MenuItem
    public final char getAlphabeticShortcut() {
        return this.f44087j;
    }

    @Override // p351o1.InterfaceMenuItemC10337a, android.view.MenuItem
    public final CharSequence getContentDescription() {
        return this.f44094q;
    }

    @Override // android.view.MenuItem
    public final int getGroupId() {
        return this.f44079b;
    }

    @Override // android.view.MenuItem
    public final Drawable getIcon() {
        Drawable drawable = this.f44089l;
        if (drawable != null) {
            return m16513d(drawable);
        }
        int i8 = this.f44090m;
        if (i8 == 0) {
            return null;
        }
        Drawable m11485D = AbstractC6537b.m11485D(this.f44091n.f44048a, i8);
        this.f44090m = 0;
        this.f44089l = m11485D;
        return m16513d(m11485D);
    }

    @Override // p351o1.InterfaceMenuItemC10337a, android.view.MenuItem
    public final ColorStateList getIconTintList() {
        return this.f44096s;
    }

    @Override // p351o1.InterfaceMenuItemC10337a, android.view.MenuItem
    public final PorterDuff.Mode getIconTintMode() {
        return this.f44097t;
    }

    @Override // android.view.MenuItem
    public final Intent getIntent() {
        return this.f44084g;
    }

    @Override // android.view.MenuItem
    public final int getItemId() {
        return this.f44078a;
    }

    @Override // android.view.MenuItem
    public final ContextMenu.ContextMenuInfo getMenuInfo() {
        return null;
    }

    @Override // p351o1.InterfaceMenuItemC10337a, android.view.MenuItem
    public final int getNumericModifiers() {
        return this.f44086i;
    }

    @Override // android.view.MenuItem
    public final char getNumericShortcut() {
        return this.f44085h;
    }

    @Override // android.view.MenuItem
    public final int getOrder() {
        return this.f44080c;
    }

    @Override // android.view.MenuItem
    public final SubMenu getSubMenu() {
        return this.f44092o;
    }

    @Override // android.view.MenuItem
    public final CharSequence getTitle() {
        return this.f44082e;
    }

    @Override // android.view.MenuItem
    public final CharSequence getTitleCondensed() {
        CharSequence charSequence = this.f44083f;
        return charSequence != null ? charSequence : this.f44082e;
    }

    @Override // p351o1.InterfaceMenuItemC10337a, android.view.MenuItem
    public final CharSequence getTooltipText() {
        return this.f44095r;
    }

    @Override // android.view.MenuItem
    public final boolean hasSubMenu() {
        return this.f44092o != null;
    }

    @Override // android.view.MenuItem
    public final boolean isActionViewExpanded() {
        return this.f44077C;
    }

    @Override // android.view.MenuItem
    public final boolean isCheckable() {
        return (this.f44101x & 1) == 1;
    }

    @Override // android.view.MenuItem
    public final boolean isChecked() {
        return (this.f44101x & 2) == 2;
    }

    @Override // android.view.MenuItem
    public final boolean isEnabled() {
        return (this.f44101x & 16) != 0;
    }

    @Override // android.view.MenuItem
    public final boolean isVisible() {
        ActionProviderVisibilityListenerC10320p actionProviderVisibilityListenerC10320p = this.f44075A;
        return (actionProviderVisibilityListenerC10320p == null || !actionProviderVisibilityListenerC10320p.f44105b.overridesItemVisibility()) ? (this.f44101x & 8) == 0 : (this.f44101x & 8) == 0 && this.f44075A.f44105b.isVisible();
    }

    @Override // android.view.MenuItem
    public final MenuItem setActionProvider(ActionProvider actionProvider) {
        throw new UnsupportedOperationException("This is not supported, use MenuItemCompat.setActionProvider()");
    }

    @Override // android.view.MenuItem
    public final MenuItem setActionView(View view) {
        int i8;
        this.f44103z = view;
        this.f44075A = null;
        if (view != null && view.getId() == -1 && (i8 = this.f44078a) > 0) {
            view.setId(i8);
        }
        MenuC10317m menuC10317m = this.f44091n;
        menuC10317m.f44058k = true;
        menuC10317m.m16504p(true);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setAlphabeticShortcut(char c6) {
        if (this.f44087j == c6) {
            return this;
        }
        this.f44087j = Character.toLowerCase(c6);
        this.f44091n.m16504p(false);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setCheckable(boolean z8) {
        int i8 = this.f44101x;
        int i9 = (z8 ? 1 : 0) | (i8 & (-2));
        this.f44101x = i9;
        if (i8 != i9) {
            this.f44091n.m16504p(false);
        }
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setChecked(boolean z8) {
        int i8 = this.f44101x;
        if ((i8 & 4) == 0) {
            int i9 = (i8 & (-3)) | (z8 ? 2 : 0);
            this.f44101x = i9;
            if (i8 != i9) {
                this.f44091n.m16504p(false);
            }
            return this;
        }
        MenuC10317m menuC10317m = this.f44091n;
        menuC10317m.getClass();
        ArrayList arrayList = menuC10317m.f44053f;
        int size = arrayList.size();
        menuC10317m.m16511w();
        for (int i10 = 0; i10 < size; i10++) {
            C10319o c10319o = (C10319o) arrayList.get(i10);
            if (c10319o.f44079b == this.f44079b && (c10319o.f44101x & 4) != 0 && c10319o.isCheckable()) {
                boolean z9 = c10319o == this;
                int i11 = c10319o.f44101x;
                int i12 = (z9 ? 2 : 0) | (i11 & (-3));
                c10319o.f44101x = i12;
                if (i11 != i12) {
                    c10319o.f44091n.m16504p(false);
                }
            }
        }
        menuC10317m.m16510v();
        return this;
    }

    @Override // android.view.MenuItem
    public final /* bridge */ /* synthetic */ MenuItem setContentDescription(CharSequence charSequence) {
        setContentDescription(charSequence);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setEnabled(boolean z8) {
        if (z8) {
            this.f44101x |= 16;
        } else {
            this.f44101x &= -17;
        }
        this.f44091n.m16504p(false);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setIcon(Drawable drawable) {
        this.f44090m = 0;
        this.f44089l = drawable;
        this.f44100w = true;
        this.f44091n.m16504p(false);
        return this;
    }

    @Override // p351o1.InterfaceMenuItemC10337a, android.view.MenuItem
    public final MenuItem setIconTintList(ColorStateList colorStateList) {
        this.f44096s = colorStateList;
        this.f44098u = true;
        this.f44100w = true;
        this.f44091n.m16504p(false);
        return this;
    }

    @Override // p351o1.InterfaceMenuItemC10337a, android.view.MenuItem
    public final MenuItem setIconTintMode(PorterDuff.Mode mode) {
        this.f44097t = mode;
        this.f44099v = true;
        this.f44100w = true;
        this.f44091n.m16504p(false);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setIntent(Intent intent) {
        this.f44084g = intent;
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setNumericShortcut(char c6) {
        if (this.f44085h == c6) {
            return this;
        }
        this.f44085h = c6;
        this.f44091n.m16504p(false);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setOnActionExpandListener(MenuItem.OnActionExpandListener onActionExpandListener) {
        this.f44076B = onActionExpandListener;
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setOnMenuItemClickListener(MenuItem.OnMenuItemClickListener onMenuItemClickListener) {
        this.f44093p = onMenuItemClickListener;
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setShortcut(char c6, char c8) {
        this.f44085h = c6;
        this.f44087j = Character.toLowerCase(c8);
        this.f44091n.m16504p(false);
        return this;
    }

    @Override // android.view.MenuItem
    public final void setShowAsAction(int i8) {
        int i9 = i8 & 3;
        if (i9 != 0 && i9 != 1 && i9 != 2) {
            throw new IllegalArgumentException("SHOW_AS_ACTION_ALWAYS, SHOW_AS_ACTION_IF_ROOM, and SHOW_AS_ACTION_NEVER are mutually exclusive.");
        }
        this.f44102y = i8;
        MenuC10317m menuC10317m = this.f44091n;
        menuC10317m.f44058k = true;
        menuC10317m.m16504p(true);
    }

    @Override // android.view.MenuItem
    public final MenuItem setShowAsActionFlags(int i8) {
        setShowAsAction(i8);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setTitle(CharSequence charSequence) {
        this.f44082e = charSequence;
        this.f44091n.m16504p(false);
        SubMenuC10304F subMenuC10304F = this.f44092o;
        if (subMenuC10304F != null) {
            subMenuC10304F.setHeaderTitle(charSequence);
        }
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setTitleCondensed(CharSequence charSequence) {
        this.f44083f = charSequence;
        this.f44091n.m16504p(false);
        return this;
    }

    @Override // android.view.MenuItem
    public final /* bridge */ /* synthetic */ MenuItem setTooltipText(CharSequence charSequence) {
        setTooltipText(charSequence);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setVisible(boolean z8) {
        int i8 = this.f44101x;
        int i9 = (z8 ? 0 : 8) | (i8 & (-9));
        this.f44101x = i9;
        if (i8 != i9) {
            MenuC10317m menuC10317m = this.f44091n;
            menuC10317m.f44055h = true;
            menuC10317m.m16504p(true);
        }
        return this;
    }

    public final String toString() {
        CharSequence charSequence = this.f44082e;
        if (charSequence != null) {
            return charSequence.toString();
        }
        return null;
    }

    @Override // p351o1.InterfaceMenuItemC10337a, android.view.MenuItem
    public final InterfaceMenuItemC10337a setContentDescription(CharSequence charSequence) {
        this.f44094q = charSequence;
        this.f44091n.m16504p(false);
        return this;
    }

    @Override // p351o1.InterfaceMenuItemC10337a, android.view.MenuItem
    public final InterfaceMenuItemC10337a setTooltipText(CharSequence charSequence) {
        this.f44095r = charSequence;
        this.f44091n.m16504p(false);
        return this;
    }

    @Override // p351o1.InterfaceMenuItemC10337a, android.view.MenuItem
    public final MenuItem setAlphabeticShortcut(char c6, int i8) {
        if (this.f44087j == c6 && this.f44088k == i8) {
            return this;
        }
        this.f44087j = Character.toLowerCase(c6);
        this.f44088k = KeyEvent.normalizeMetaState(i8);
        this.f44091n.m16504p(false);
        return this;
    }

    @Override // p351o1.InterfaceMenuItemC10337a, android.view.MenuItem
    public final MenuItem setNumericShortcut(char c6, int i8) {
        if (this.f44085h == c6 && this.f44086i == i8) {
            return this;
        }
        this.f44085h = c6;
        this.f44086i = KeyEvent.normalizeMetaState(i8);
        this.f44091n.m16504p(false);
        return this;
    }

    @Override // p351o1.InterfaceMenuItemC10337a, android.view.MenuItem
    public final MenuItem setShortcut(char c6, char c8, int i8, int i9) {
        this.f44085h = c6;
        this.f44086i = KeyEvent.normalizeMetaState(i8);
        this.f44087j = Character.toLowerCase(c8);
        this.f44088k = KeyEvent.normalizeMetaState(i9);
        this.f44091n.m16504p(false);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setIcon(int i8) {
        this.f44089l = null;
        this.f44090m = i8;
        this.f44100w = true;
        this.f44091n.m16504p(false);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setTitle(int i8) {
        setTitle(this.f44091n.f44048a.getString(i8));
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setActionView(int i8) {
        int i9;
        Context context = this.f44091n.f44048a;
        View inflate = LayoutInflater.from(context).inflate(i8, (ViewGroup) new LinearLayout(context), false);
        this.f44103z = inflate;
        this.f44075A = null;
        if (inflate != null && inflate.getId() == -1 && (i9 = this.f44078a) > 0) {
            inflate.setId(i9);
        }
        MenuC10317m menuC10317m = this.f44091n;
        menuC10317m.f44058k = true;
        menuC10317m.m16504p(true);
        return this;
    }
}
