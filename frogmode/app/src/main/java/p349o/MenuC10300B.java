package p349o;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.MenuItem;
import android.view.SubMenu;
import p070I0.AbstractC1588b;
import p351o1.InterfaceMenuItemC10337a;
import p384s.C10817H;

/* renamed from: o.B */
/* loaded from: classes3.dex */
public class MenuC10300B extends AbstractC1588b implements Menu {

    /* renamed from: c */
    public final MenuC10317m f43961c;

    public MenuC10300B(Context context, MenuC10317m menuC10317m) {
        super(context);
        if (menuC10317m == null) {
            throw new IllegalArgumentException("Wrapped Object can not be null.");
        }
        this.f43961c = menuC10317m;
    }

    @Override // android.view.Menu
    public final MenuItem add(CharSequence charSequence) {
        return m3517i(this.f43961c.m16497a(0, 0, 0, charSequence));
    }

    @Override // android.view.Menu
    public final int addIntentOptions(int i8, int i9, int i10, ComponentName componentName, Intent[] intentArr, Intent intent, int i11, MenuItem[] menuItemArr) {
        MenuItem[] menuItemArr2 = menuItemArr != null ? new MenuItem[menuItemArr.length] : null;
        int addIntentOptions = this.f43961c.addIntentOptions(i8, i9, i10, componentName, intentArr, intent, i11, menuItemArr2);
        if (menuItemArr2 != null) {
            int length = menuItemArr2.length;
            for (int i12 = 0; i12 < length; i12++) {
                menuItemArr[i12] = m3517i(menuItemArr2[i12]);
            }
        }
        return addIntentOptions;
    }

    @Override // android.view.Menu
    public final SubMenu addSubMenu(CharSequence charSequence) {
        return this.f43961c.addSubMenu(0, 0, 0, charSequence);
    }

    @Override // android.view.Menu
    public final void clear() {
        C10817H c10817h = (C10817H) this.f5601b;
        if (c10817h != null) {
            c10817h.clear();
        }
        this.f43961c.clear();
    }

    @Override // android.view.Menu
    public final void close() {
        this.f43961c.close();
    }

    @Override // android.view.Menu
    public final MenuItem findItem(int i8) {
        return m3517i(this.f43961c.findItem(i8));
    }

    @Override // android.view.Menu
    public final MenuItem getItem(int i8) {
        return m3517i(this.f43961c.getItem(i8));
    }

    @Override // android.view.Menu
    public final boolean hasVisibleItems() {
        return this.f43961c.hasVisibleItems();
    }

    @Override // android.view.Menu
    public final boolean isShortcutKey(int i8, KeyEvent keyEvent) {
        return this.f43961c.isShortcutKey(i8, keyEvent);
    }

    @Override // android.view.Menu
    public final boolean performIdentifierAction(int i8, int i9) {
        return this.f43961c.performIdentifierAction(i8, i9);
    }

    @Override // android.view.Menu
    public final boolean performShortcut(int i8, KeyEvent keyEvent, int i9) {
        return this.f43961c.performShortcut(i8, keyEvent, i9);
    }

    @Override // android.view.Menu
    public final void removeGroup(int i8) {
        if (((C10817H) this.f5601b) != null) {
            int i9 = 0;
            while (true) {
                C10817H c10817h = (C10817H) this.f5601b;
                if (i9 >= c10817h.f46025o) {
                    break;
                }
                if (((InterfaceMenuItemC10337a) c10817h.m17372f(i9)).getGroupId() == i8) {
                    ((C10817H) this.f5601b).m17373g(i9);
                    i9--;
                }
                i9++;
            }
        }
        this.f43961c.removeGroup(i8);
    }

    @Override // android.view.Menu
    public final void removeItem(int i8) {
        if (((C10817H) this.f5601b) != null) {
            int i9 = 0;
            while (true) {
                C10817H c10817h = (C10817H) this.f5601b;
                if (i9 >= c10817h.f46025o) {
                    break;
                }
                if (((InterfaceMenuItemC10337a) c10817h.m17372f(i9)).getItemId() == i8) {
                    ((C10817H) this.f5601b).m17373g(i9);
                    break;
                }
                i9++;
            }
        }
        this.f43961c.removeItem(i8);
    }

    @Override // android.view.Menu
    public final void setGroupCheckable(int i8, boolean z8, boolean z9) {
        this.f43961c.setGroupCheckable(i8, z8, z9);
    }

    @Override // android.view.Menu
    public final void setGroupEnabled(int i8, boolean z8) {
        this.f43961c.setGroupEnabled(i8, z8);
    }

    @Override // android.view.Menu
    public final void setGroupVisible(int i8, boolean z8) {
        this.f43961c.setGroupVisible(i8, z8);
    }

    @Override // android.view.Menu
    public final void setQwertyMode(boolean z8) {
        this.f43961c.setQwertyMode(z8);
    }

    @Override // android.view.Menu
    public final int size() {
        return this.f43961c.size();
    }

    @Override // android.view.Menu
    public final SubMenu addSubMenu(int i8) {
        return this.f43961c.addSubMenu(i8);
    }

    @Override // android.view.Menu
    public final MenuItem add(int i8) {
        return m3517i(this.f43961c.add(i8));
    }

    @Override // android.view.Menu
    public final SubMenu addSubMenu(int i8, int i9, int i10, CharSequence charSequence) {
        return this.f43961c.addSubMenu(i8, i9, i10, charSequence);
    }

    @Override // android.view.Menu
    public final MenuItem add(int i8, int i9, int i10, CharSequence charSequence) {
        return m3517i(this.f43961c.m16497a(i8, i9, i10, charSequence));
    }

    @Override // android.view.Menu
    public final SubMenu addSubMenu(int i8, int i9, int i10, int i11) {
        return this.f43961c.addSubMenu(i8, i9, i10, i11);
    }

    @Override // android.view.Menu
    public final MenuItem add(int i8, int i9, int i10, int i11) {
        return m3517i(this.f43961c.add(i8, i9, i10, i11));
    }
}
