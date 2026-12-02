package p349o;

import android.content.ActivityNotFoundException;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.Log;
import android.util.SparseArray;
import android.view.KeyCharacterMap;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;
import android.view.ViewConfiguration;
import com.google.android.gms.internal.cast.AbstractC6689e;
import java.lang.ref.WeakReference;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import p307j1.AbstractC8902n;
import p394t1.AbstractC10915K;

/* renamed from: o.m */
/* loaded from: classes3.dex */
public class MenuC10317m implements Menu {

    /* renamed from: y */
    public static final int[] f44047y = {1, 4, 5, 3, 2, 0};

    /* renamed from: a */
    public final Context f44048a;

    /* renamed from: b */
    public final Resources f44049b;

    /* renamed from: c */
    public boolean f44050c;

    /* renamed from: d */
    public final boolean f44051d;

    /* renamed from: e */
    public InterfaceC10315k f44052e;

    /* renamed from: f */
    public final ArrayList f44053f;

    /* renamed from: g */
    public final ArrayList f44054g;

    /* renamed from: h */
    public boolean f44055h;

    /* renamed from: i */
    public final ArrayList f44056i;

    /* renamed from: j */
    public final ArrayList f44057j;

    /* renamed from: k */
    public boolean f44058k;

    /* renamed from: m */
    public CharSequence f44060m;

    /* renamed from: n */
    public Drawable f44061n;

    /* renamed from: o */
    public View f44062o;

    /* renamed from: v */
    public C10319o f44069v;

    /* renamed from: x */
    public boolean f44071x;

    /* renamed from: l */
    public int f44059l = 0;

    /* renamed from: p */
    public boolean f44063p = false;

    /* renamed from: q */
    public boolean f44064q = false;

    /* renamed from: r */
    public boolean f44065r = false;

    /* renamed from: s */
    public boolean f44066s = false;

    /* renamed from: t */
    public final ArrayList f44067t = new ArrayList();

    /* renamed from: u */
    public final CopyOnWriteArrayList f44068u = new CopyOnWriteArrayList();

    /* renamed from: w */
    public boolean f44070w = false;

    public MenuC10317m(Context context) {
        boolean z8;
        boolean z9 = false;
        this.f44048a = context;
        Resources resources = context.getResources();
        this.f44049b = resources;
        this.f44053f = new ArrayList();
        this.f44054g = new ArrayList();
        this.f44055h = true;
        this.f44056i = new ArrayList();
        this.f44057j = new ArrayList();
        this.f44058k = true;
        if (resources.getConfiguration().keyboard != 1) {
            ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
            Method method = AbstractC10915K.f46505a;
            if (Build.VERSION.SDK_INT >= 28) {
                z8 = AbstractC8902n.m14848o(viewConfiguration);
            } else {
                Resources resources2 = context.getResources();
                int identifier = resources2.getIdentifier("config_showMenuShortcutsWhenKeyboardPresent", "bool", "android");
                z8 = identifier != 0 && resources2.getBoolean(identifier);
            }
            if (z8) {
                z9 = true;
            }
        }
        this.f44051d = z9;
    }

    /* renamed from: a */
    public final C10319o m16497a(int i8, int i9, int i10, CharSequence charSequence) {
        int i11;
        int i12 = ((-65536) & i10) >> 16;
        if (i12 < 0 || i12 >= 6) {
            throw new IllegalArgumentException("order does not contain a valid category.");
        }
        int i13 = (f44047y[i12] << 16) | (65535 & i10);
        C10319o c10319o = new C10319o(this, i8, i9, i10, i13, charSequence, this.f44059l);
        ArrayList arrayList = this.f44053f;
        int size = arrayList.size() - 1;
        while (true) {
            if (size < 0) {
                i11 = 0;
                break;
            }
            if (((C10319o) arrayList.get(size)).f44081d <= i13) {
                i11 = size + 1;
                break;
            }
            size--;
        }
        arrayList.add(i11, c10319o);
        m16504p(true);
        return c10319o;
    }

    @Override // android.view.Menu
    public final MenuItem add(CharSequence charSequence) {
        return m16497a(0, 0, 0, charSequence);
    }

    @Override // android.view.Menu
    public final int addIntentOptions(int i8, int i9, int i10, ComponentName componentName, Intent[] intentArr, Intent intent, int i11, MenuItem[] menuItemArr) {
        int i12;
        PackageManager packageManager = this.f44048a.getPackageManager();
        List<ResolveInfo> queryIntentActivityOptions = packageManager.queryIntentActivityOptions(componentName, intentArr, intent, 0);
        int size = queryIntentActivityOptions != null ? queryIntentActivityOptions.size() : 0;
        if ((i11 & 1) == 0) {
            removeGroup(i8);
        }
        for (int i13 = 0; i13 < size; i13++) {
            ResolveInfo resolveInfo = queryIntentActivityOptions.get(i13);
            int i14 = resolveInfo.specificIndex;
            Intent intent2 = new Intent(i14 < 0 ? intent : intentArr[i14]);
            ActivityInfo activityInfo = resolveInfo.activityInfo;
            intent2.setComponent(new ComponentName(activityInfo.applicationInfo.packageName, activityInfo.name));
            C10319o m16497a = m16497a(i8, i9, i10, resolveInfo.loadLabel(packageManager));
            m16497a.setIcon(resolveInfo.loadIcon(packageManager));
            m16497a.f44084g = intent2;
            if (menuItemArr != null && (i12 = resolveInfo.specificIndex) >= 0) {
                menuItemArr[i12] = m16497a;
            }
        }
        return size;
    }

    @Override // android.view.Menu
    public final SubMenu addSubMenu(CharSequence charSequence) {
        return addSubMenu(0, 0, 0, charSequence);
    }

    /* renamed from: b */
    public final void m16498b(InterfaceC10329y interfaceC10329y, Context context) {
        this.f44068u.add(new WeakReference(interfaceC10329y));
        interfaceC10329y.mo16493h(context, this);
        this.f44058k = true;
    }

    /* renamed from: c */
    public final void m16499c(boolean z8) {
        if (this.f44066s) {
            return;
        }
        this.f44066s = true;
        CopyOnWriteArrayList copyOnWriteArrayList = this.f44068u;
        Iterator it = copyOnWriteArrayList.iterator();
        while (it.hasNext()) {
            WeakReference weakReference = (WeakReference) it.next();
            InterfaceC10329y interfaceC10329y = (InterfaceC10329y) weakReference.get();
            if (interfaceC10329y == null) {
                copyOnWriteArrayList.remove(weakReference);
            } else {
                interfaceC10329y.mo16425e(this, z8);
            }
        }
        this.f44066s = false;
    }

    @Override // android.view.Menu
    public final void clear() {
        C10319o c10319o = this.f44069v;
        if (c10319o != null) {
            mo16473d(c10319o);
        }
        this.f44053f.clear();
        m16504p(true);
    }

    public final void clearHeader() {
        this.f44061n = null;
        this.f44060m = null;
        this.f44062o = null;
        m16504p(false);
    }

    @Override // android.view.Menu
    public final void close() {
        m16499c(true);
    }

    /* renamed from: d */
    public boolean mo16473d(C10319o c10319o) {
        CopyOnWriteArrayList copyOnWriteArrayList = this.f44068u;
        boolean z8 = false;
        if (!copyOnWriteArrayList.isEmpty() && this.f44069v == c10319o) {
            m16511w();
            Iterator it = copyOnWriteArrayList.iterator();
            while (it.hasNext()) {
                WeakReference weakReference = (WeakReference) it.next();
                InterfaceC10329y interfaceC10329y = (InterfaceC10329y) weakReference.get();
                if (interfaceC10329y == null) {
                    copyOnWriteArrayList.remove(weakReference);
                } else {
                    z8 = interfaceC10329y.mo16494k(c10319o);
                    if (z8) {
                        break;
                    }
                }
            }
            m16510v();
            if (z8) {
                this.f44069v = null;
            }
        }
        return z8;
    }

    /* renamed from: e */
    public boolean mo16474e(MenuC10317m menuC10317m, MenuItem menuItem) {
        InterfaceC10315k interfaceC10315k = this.f44052e;
        return interfaceC10315k != null && interfaceC10315k.mo14691r(menuC10317m, menuItem);
    }

    /* renamed from: f */
    public boolean mo16475f(C10319o c10319o) {
        CopyOnWriteArrayList copyOnWriteArrayList = this.f44068u;
        boolean z8 = false;
        if (copyOnWriteArrayList.isEmpty()) {
            return false;
        }
        m16511w();
        Iterator it = copyOnWriteArrayList.iterator();
        while (it.hasNext()) {
            WeakReference weakReference = (WeakReference) it.next();
            InterfaceC10329y interfaceC10329y = (InterfaceC10329y) weakReference.get();
            if (interfaceC10329y == null) {
                copyOnWriteArrayList.remove(weakReference);
            } else {
                z8 = interfaceC10329y.mo16492d(c10319o);
                if (z8) {
                    break;
                }
            }
        }
        m16510v();
        if (z8) {
            this.f44069v = c10319o;
        }
        return z8;
    }

    @Override // android.view.Menu
    public final MenuItem findItem(int i8) {
        MenuItem findItem;
        ArrayList arrayList = this.f44053f;
        int size = arrayList.size();
        for (int i9 = 0; i9 < size; i9++) {
            C10319o c10319o = (C10319o) arrayList.get(i9);
            if (c10319o.f44078a == i8) {
                return c10319o;
            }
            if (c10319o.hasSubMenu() && (findItem = c10319o.f44092o.findItem(i8)) != null) {
                return findItem;
            }
        }
        return null;
    }

    /* renamed from: g */
    public final C10319o m16500g(int i8, KeyEvent keyEvent) {
        ArrayList arrayList = this.f44067t;
        arrayList.clear();
        m16501h(arrayList, i8, keyEvent);
        if (arrayList.isEmpty()) {
            return null;
        }
        int metaState = keyEvent.getMetaState();
        KeyCharacterMap.KeyData keyData = new KeyCharacterMap.KeyData();
        keyEvent.getKeyData(keyData);
        int size = arrayList.size();
        if (size == 1) {
            return (C10319o) arrayList.get(0);
        }
        boolean mo16479n = mo16479n();
        for (int i9 = 0; i9 < size; i9++) {
            C10319o c10319o = (C10319o) arrayList.get(i9);
            char c6 = mo16479n ? c10319o.f44087j : c10319o.f44085h;
            char[] cArr = keyData.meta;
            if ((c6 == cArr[0] && (metaState & 2) == 0) || ((c6 == cArr[2] && (metaState & 2) != 0) || (mo16479n && c6 == '\b' && i8 == 67))) {
                return c10319o;
            }
        }
        return null;
    }

    @Override // android.view.Menu
    public final MenuItem getItem(int i8) {
        return (MenuItem) this.f44053f.get(i8);
    }

    /* renamed from: h */
    public final void m16501h(ArrayList arrayList, int i8, KeyEvent keyEvent) {
        boolean mo16479n = mo16479n();
        int modifiers = keyEvent.getModifiers();
        KeyCharacterMap.KeyData keyData = new KeyCharacterMap.KeyData();
        if (keyEvent.getKeyData(keyData) || i8 == 67) {
            ArrayList arrayList2 = this.f44053f;
            int size = arrayList2.size();
            for (int i9 = 0; i9 < size; i9++) {
                C10319o c10319o = (C10319o) arrayList2.get(i9);
                if (c10319o.hasSubMenu()) {
                    c10319o.f44092o.m16501h(arrayList, i8, keyEvent);
                }
                char c6 = mo16479n ? c10319o.f44087j : c10319o.f44085h;
                if ((modifiers & 69647) == ((mo16479n ? c10319o.f44088k : c10319o.f44086i) & 69647) && c6 != 0) {
                    char[] cArr = keyData.meta;
                    if ((c6 == cArr[0] || c6 == cArr[2] || (mo16479n && c6 == '\b' && i8 == 67)) && c10319o.isEnabled()) {
                        arrayList.add(c10319o);
                    }
                }
            }
        }
    }

    @Override // android.view.Menu
    public final boolean hasVisibleItems() {
        if (this.f44071x) {
            return true;
        }
        ArrayList arrayList = this.f44053f;
        int size = arrayList.size();
        for (int i8 = 0; i8 < size; i8++) {
            if (((C10319o) arrayList.get(i8)).isVisible()) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: i */
    public final void m16502i() {
        ArrayList m16503l = m16503l();
        if (this.f44058k) {
            CopyOnWriteArrayList copyOnWriteArrayList = this.f44068u;
            Iterator it = copyOnWriteArrayList.iterator();
            boolean z8 = false;
            while (it.hasNext()) {
                WeakReference weakReference = (WeakReference) it.next();
                InterfaceC10329y interfaceC10329y = (InterfaceC10329y) weakReference.get();
                if (interfaceC10329y == null) {
                    copyOnWriteArrayList.remove(weakReference);
                } else {
                    z8 |= interfaceC10329y.mo16427i();
                }
            }
            ArrayList arrayList = this.f44056i;
            ArrayList arrayList2 = this.f44057j;
            if (z8) {
                arrayList.clear();
                arrayList2.clear();
                int size = m16503l.size();
                for (int i8 = 0; i8 < size; i8++) {
                    C10319o c10319o = (C10319o) m16503l.get(i8);
                    if ((c10319o.f44101x & 32) == 32) {
                        arrayList.add(c10319o);
                    } else {
                        arrayList2.add(c10319o);
                    }
                }
            } else {
                arrayList.clear();
                arrayList2.clear();
                arrayList2.addAll(m16503l());
            }
            this.f44058k = false;
        }
    }

    @Override // android.view.Menu
    public final boolean isShortcutKey(int i8, KeyEvent keyEvent) {
        return m16500g(i8, keyEvent) != null;
    }

    /* renamed from: j */
    public String mo16476j() {
        return "android:menu:actionviewstates";
    }

    /* renamed from: l */
    public final ArrayList m16503l() {
        boolean z8 = this.f44055h;
        ArrayList arrayList = this.f44054g;
        if (!z8) {
            return arrayList;
        }
        arrayList.clear();
        ArrayList arrayList2 = this.f44053f;
        int size = arrayList2.size();
        for (int i8 = 0; i8 < size; i8++) {
            C10319o c10319o = (C10319o) arrayList2.get(i8);
            if (c10319o.isVisible()) {
                arrayList.add(c10319o);
            }
        }
        this.f44055h = false;
        this.f44058k = true;
        return arrayList;
    }

    /* renamed from: m */
    public boolean mo16478m() {
        return this.f44070w;
    }

    /* renamed from: n */
    public boolean mo16479n() {
        return this.f44050c;
    }

    /* renamed from: o */
    public boolean mo16480o() {
        return this.f44051d;
    }

    /* renamed from: p */
    public final void m16504p(boolean z8) {
        if (this.f44063p) {
            this.f44064q = true;
            if (z8) {
                this.f44065r = true;
                return;
            }
            return;
        }
        if (z8) {
            this.f44055h = true;
            this.f44058k = true;
        }
        CopyOnWriteArrayList copyOnWriteArrayList = this.f44068u;
        if (copyOnWriteArrayList.isEmpty()) {
            return;
        }
        m16511w();
        Iterator it = copyOnWriteArrayList.iterator();
        while (it.hasNext()) {
            WeakReference weakReference = (WeakReference) it.next();
            InterfaceC10329y interfaceC10329y = (InterfaceC10329y) weakReference.get();
            if (interfaceC10329y == null) {
                copyOnWriteArrayList.remove(weakReference);
            } else {
                interfaceC10329y.mo16424b();
            }
        }
        m16510v();
    }

    @Override // android.view.Menu
    public final boolean performIdentifierAction(int i8, int i9) {
        return m16505q(findItem(i8), null, i9);
    }

    @Override // android.view.Menu
    public final boolean performShortcut(int i8, KeyEvent keyEvent, int i9) {
        C10319o m16500g = m16500g(i8, keyEvent);
        boolean m16505q = m16500g != null ? m16505q(m16500g, null, i9) : false;
        if ((i9 & 2) != 0) {
            m16499c(true);
        }
        return m16505q;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0058  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0064  */
    /* renamed from: q */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean m16505q(MenuItem menuItem, InterfaceC10329y interfaceC10329y, int i8) {
        boolean z8;
        C10319o c10319o = (C10319o) menuItem;
        if (c10319o == null || !c10319o.isEnabled()) {
            return false;
        }
        MenuItem.OnMenuItemClickListener onMenuItemClickListener = c10319o.f44093p;
        if (onMenuItemClickListener == null || !onMenuItemClickListener.onMenuItemClick(c10319o)) {
            MenuC10317m menuC10317m = c10319o.f44091n;
            if (!menuC10317m.mo16474e(menuC10317m, c10319o)) {
                Intent intent = c10319o.f44084g;
                if (intent != null) {
                    try {
                        menuC10317m.f44048a.startActivity(intent);
                    } catch (ActivityNotFoundException e3) {
                        Log.e("MenuItemImpl", "Can't find activity to handle intent; ignoring", e3);
                    }
                }
                ActionProviderVisibilityListenerC10320p actionProviderVisibilityListenerC10320p = c10319o.f44075A;
                if (actionProviderVisibilityListenerC10320p == null || !actionProviderVisibilityListenerC10320p.f44105b.onPerformDefaultAction()) {
                    z8 = false;
                    ActionProviderVisibilityListenerC10320p actionProviderVisibilityListenerC10320p2 = c10319o.f44075A;
                    boolean z9 = actionProviderVisibilityListenerC10320p2 == null && actionProviderVisibilityListenerC10320p2.f44105b.hasSubMenu();
                    if (!c10319o.m16514e()) {
                        z8 |= c10319o.expandActionView();
                        if (z8) {
                            m16499c(true);
                        }
                    } else if (c10319o.hasSubMenu() || z9) {
                        if ((i8 & 4) == 0) {
                            m16499c(false);
                        }
                        if (!c10319o.hasSubMenu()) {
                            SubMenuC10304F subMenuC10304F = new SubMenuC10304F(this.f44048a, this, c10319o);
                            c10319o.f44092o = subMenuC10304F;
                            subMenuC10304F.setHeaderTitle(c10319o.f44082e);
                        }
                        SubMenuC10304F subMenuC10304F2 = c10319o.f44092o;
                        if (z9) {
                            MenuItemC10324t menuItemC10324t = actionProviderVisibilityListenerC10320p2.f44106c;
                            actionProviderVisibilityListenerC10320p2.f44105b.onPrepareSubMenu(subMenuC10304F2);
                        }
                        CopyOnWriteArrayList copyOnWriteArrayList = this.f44068u;
                        if (!copyOnWriteArrayList.isEmpty()) {
                            r0 = interfaceC10329y != null ? interfaceC10329y.mo16428j(subMenuC10304F2) : false;
                            Iterator it = copyOnWriteArrayList.iterator();
                            while (it.hasNext()) {
                                WeakReference weakReference = (WeakReference) it.next();
                                InterfaceC10329y interfaceC10329y2 = (InterfaceC10329y) weakReference.get();
                                if (interfaceC10329y2 == null) {
                                    copyOnWriteArrayList.remove(weakReference);
                                } else if (!r0) {
                                    r0 = interfaceC10329y2.mo16428j(subMenuC10304F2);
                                }
                            }
                        }
                        z8 |= r0;
                        if (!z8) {
                            m16499c(true);
                        }
                    } else if ((i8 & 1) == 0) {
                        m16499c(true);
                    }
                    return z8;
                }
            }
        }
        z8 = true;
        ActionProviderVisibilityListenerC10320p actionProviderVisibilityListenerC10320p22 = c10319o.f44075A;
        if (actionProviderVisibilityListenerC10320p22 == null) {
        }
        if (!c10319o.m16514e()) {
        }
        return z8;
    }

    /* renamed from: r */
    public final void m16506r(InterfaceC10329y interfaceC10329y) {
        CopyOnWriteArrayList copyOnWriteArrayList = this.f44068u;
        Iterator it = copyOnWriteArrayList.iterator();
        while (it.hasNext()) {
            WeakReference weakReference = (WeakReference) it.next();
            InterfaceC10329y interfaceC10329y2 = (InterfaceC10329y) weakReference.get();
            if (interfaceC10329y2 == null || interfaceC10329y2 == interfaceC10329y) {
                copyOnWriteArrayList.remove(weakReference);
            }
        }
    }

    @Override // android.view.Menu
    public final void removeGroup(int i8) {
        ArrayList arrayList = this.f44053f;
        int size = arrayList.size();
        int i9 = 0;
        int i10 = 0;
        while (true) {
            if (i10 >= size) {
                i10 = -1;
                break;
            } else if (((C10319o) arrayList.get(i10)).f44079b == i8) {
                break;
            } else {
                i10++;
            }
        }
        if (i10 >= 0) {
            int size2 = arrayList.size() - i10;
            while (true) {
                int i11 = i9 + 1;
                if (i9 >= size2 || ((C10319o) arrayList.get(i10)).f44079b != i8) {
                    break;
                }
                if (i10 >= 0) {
                    ArrayList arrayList2 = this.f44053f;
                    if (i10 < arrayList2.size()) {
                        arrayList2.remove(i10);
                    }
                }
                i9 = i11;
            }
            m16504p(true);
        }
    }

    @Override // android.view.Menu
    public final void removeItem(int i8) {
        ArrayList arrayList = this.f44053f;
        int size = arrayList.size();
        int i9 = 0;
        while (true) {
            if (i9 >= size) {
                i9 = -1;
                break;
            } else if (((C10319o) arrayList.get(i9)).f44078a == i8) {
                break;
            } else {
                i9++;
            }
        }
        if (i9 >= 0) {
            ArrayList arrayList2 = this.f44053f;
            if (i9 >= arrayList2.size()) {
                return;
            }
            arrayList2.remove(i9);
            m16504p(true);
        }
    }

    /* renamed from: s */
    public final void m16507s(Bundle bundle) {
        MenuItem findItem;
        if (bundle == null) {
            return;
        }
        SparseArray<Parcelable> sparseParcelableArray = bundle.getSparseParcelableArray(mo16476j());
        int size = this.f44053f.size();
        for (int i8 = 0; i8 < size; i8++) {
            MenuItem item = getItem(i8);
            View actionView = item.getActionView();
            if (actionView != null && actionView.getId() != -1) {
                actionView.restoreHierarchyState(sparseParcelableArray);
            }
            if (item.hasSubMenu()) {
                ((SubMenuC10304F) item.getSubMenu()).m16507s(bundle);
            }
        }
        int i9 = bundle.getInt("android:menu:expandedactionview");
        if (i9 <= 0 || (findItem = findItem(i9)) == null) {
            return;
        }
        findItem.expandActionView();
    }

    @Override // android.view.Menu
    public final void setGroupCheckable(int i8, boolean z8, boolean z9) {
        ArrayList arrayList = this.f44053f;
        int size = arrayList.size();
        for (int i9 = 0; i9 < size; i9++) {
            C10319o c10319o = (C10319o) arrayList.get(i9);
            if (c10319o.f44079b == i8) {
                c10319o.f44101x = (c10319o.f44101x & (-5)) | (z9 ? 4 : 0);
                c10319o.setCheckable(z8);
            }
        }
    }

    @Override // android.view.Menu
    public void setGroupDividerEnabled(boolean z8) {
        this.f44070w = z8;
    }

    @Override // android.view.Menu
    public final void setGroupEnabled(int i8, boolean z8) {
        ArrayList arrayList = this.f44053f;
        int size = arrayList.size();
        for (int i9 = 0; i9 < size; i9++) {
            C10319o c10319o = (C10319o) arrayList.get(i9);
            if (c10319o.f44079b == i8) {
                c10319o.setEnabled(z8);
            }
        }
    }

    @Override // android.view.Menu
    public final void setGroupVisible(int i8, boolean z8) {
        ArrayList arrayList = this.f44053f;
        int size = arrayList.size();
        boolean z9 = false;
        for (int i9 = 0; i9 < size; i9++) {
            C10319o c10319o = (C10319o) arrayList.get(i9);
            if (c10319o.f44079b == i8) {
                int i10 = c10319o.f44101x;
                int i11 = (i10 & (-9)) | (z8 ? 0 : 8);
                c10319o.f44101x = i11;
                if (i10 != i11) {
                    z9 = true;
                }
            }
        }
        if (z9) {
            m16504p(true);
        }
    }

    @Override // android.view.Menu
    public void setQwertyMode(boolean z8) {
        this.f44050c = z8;
        m16504p(false);
    }

    @Override // android.view.Menu
    public final int size() {
        return this.f44053f.size();
    }

    /* renamed from: t */
    public final void m16508t(Bundle bundle) {
        int size = this.f44053f.size();
        SparseArray<? extends Parcelable> sparseArray = null;
        for (int i8 = 0; i8 < size; i8++) {
            MenuItem item = getItem(i8);
            View actionView = item.getActionView();
            if (actionView != null && actionView.getId() != -1) {
                if (sparseArray == null) {
                    sparseArray = new SparseArray<>();
                }
                actionView.saveHierarchyState(sparseArray);
                if (item.isActionViewExpanded()) {
                    bundle.putInt("android:menu:expandedactionview", item.getItemId());
                }
            }
            if (item.hasSubMenu()) {
                ((SubMenuC10304F) item.getSubMenu()).m16508t(bundle);
            }
        }
        if (sparseArray != null) {
            bundle.putSparseParcelableArray(mo16476j(), sparseArray);
        }
    }

    /* renamed from: u */
    public final void m16509u(int i8, CharSequence charSequence, int i9, Drawable drawable, View view) {
        if (view != null) {
            this.f44062o = view;
            this.f44060m = null;
            this.f44061n = null;
        } else {
            if (i8 > 0) {
                this.f44060m = this.f44049b.getText(i8);
            } else if (charSequence != null) {
                this.f44060m = charSequence;
            }
            if (i9 > 0) {
                this.f44061n = AbstractC6689e.m11945N(this.f44048a, i9);
            } else if (drawable != null) {
                this.f44061n = drawable;
            }
            this.f44062o = null;
        }
        m16504p(false);
    }

    /* renamed from: v */
    public final void m16510v() {
        this.f44063p = false;
        if (this.f44064q) {
            this.f44064q = false;
            m16504p(this.f44065r);
        }
    }

    /* renamed from: w */
    public final void m16511w() {
        if (this.f44063p) {
            return;
        }
        this.f44063p = true;
        this.f44064q = false;
        this.f44065r = false;
    }

    @Override // android.view.Menu
    public final MenuItem add(int i8) {
        return m16497a(0, 0, 0, this.f44049b.getString(i8));
    }

    @Override // android.view.Menu
    public final SubMenu addSubMenu(int i8) {
        return addSubMenu(0, 0, 0, this.f44049b.getString(i8));
    }

    @Override // android.view.Menu
    public final MenuItem add(int i8, int i9, int i10, CharSequence charSequence) {
        return m16497a(i8, i9, i10, charSequence);
    }

    @Override // android.view.Menu
    public final SubMenu addSubMenu(int i8, int i9, int i10, CharSequence charSequence) {
        C10319o m16497a = m16497a(i8, i9, i10, charSequence);
        SubMenuC10304F subMenuC10304F = new SubMenuC10304F(this.f44048a, this, m16497a);
        m16497a.f44092o = subMenuC10304F;
        subMenuC10304F.setHeaderTitle(m16497a.f44082e);
        return subMenuC10304F;
    }

    @Override // android.view.Menu
    public final MenuItem add(int i8, int i9, int i10, int i11) {
        return m16497a(i8, i9, i10, this.f44049b.getString(i11));
    }

    @Override // android.view.Menu
    public final SubMenu addSubMenu(int i8, int i9, int i10, int i11) {
        return addSubMenu(i8, i9, i10, this.f44049b.getString(i11));
    }

    /* renamed from: k */
    public MenuC10317m mo16477k() {
        return this;
    }
}
