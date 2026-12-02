package p351o1;

import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.view.MenuItem;
import p349o.ActionProviderVisibilityListenerC10320p;

/* renamed from: o1.a */
/* loaded from: classes3.dex */
public interface InterfaceMenuItemC10337a extends MenuItem {
    /* renamed from: a */
    ActionProviderVisibilityListenerC10320p mo16481a();

    /* renamed from: b */
    InterfaceMenuItemC10337a mo16482b(ActionProviderVisibilityListenerC10320p actionProviderVisibilityListenerC10320p);

    @Override // android.view.MenuItem
    int getAlphabeticModifiers();

    @Override // android.view.MenuItem
    CharSequence getContentDescription();

    @Override // android.view.MenuItem
    ColorStateList getIconTintList();

    @Override // android.view.MenuItem
    PorterDuff.Mode getIconTintMode();

    @Override // android.view.MenuItem
    int getNumericModifiers();

    @Override // android.view.MenuItem
    CharSequence getTooltipText();

    @Override // android.view.MenuItem
    MenuItem setAlphabeticShortcut(char c6, int i8);

    @Override // android.view.MenuItem
    InterfaceMenuItemC10337a setContentDescription(CharSequence charSequence);

    @Override // android.view.MenuItem
    MenuItem setIconTintList(ColorStateList colorStateList);

    @Override // android.view.MenuItem
    MenuItem setIconTintMode(PorterDuff.Mode mode);

    @Override // android.view.MenuItem
    MenuItem setNumericShortcut(char c6, int i8);

    @Override // android.view.MenuItem
    MenuItem setShortcut(char c6, char c8, int i8, int i9);

    @Override // android.view.MenuItem
    InterfaceMenuItemC10337a setTooltipText(CharSequence charSequence);
}
