package p417w1;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.text.Editable;
import android.view.ActionMode;
import android.view.Menu;
import android.view.MenuItem;
import android.widget.TextView;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;

/* renamed from: w1.i */
/* loaded from: classes3.dex */
public final class ActionModeCallbackC11718i implements ActionMode.Callback {

    /* renamed from: a */
    public final ActionMode.Callback f49580a;

    /* renamed from: b */
    public final TextView f49581b;

    /* renamed from: c */
    public Class f49582c;

    /* renamed from: d */
    public Method f49583d;

    /* renamed from: e */
    public boolean f49584e;

    /* renamed from: f */
    public boolean f49585f = false;

    public ActionModeCallbackC11718i(ActionMode.Callback callback, TextView textView) {
        this.f49580a = callback;
        this.f49581b = textView;
    }

    @Override // android.view.ActionMode.Callback
    public final boolean onActionItemClicked(ActionMode actionMode, MenuItem menuItem) {
        return this.f49580a.onActionItemClicked(actionMode, menuItem);
    }

    @Override // android.view.ActionMode.Callback
    public final boolean onCreateActionMode(ActionMode actionMode, Menu menu) {
        return this.f49580a.onCreateActionMode(actionMode, menu);
    }

    @Override // android.view.ActionMode.Callback
    public final void onDestroyActionMode(ActionMode actionMode) {
        this.f49580a.onDestroyActionMode(actionMode);
    }

    @Override // android.view.ActionMode.Callback
    public final boolean onPrepareActionMode(ActionMode actionMode, Menu menu) {
        int checkSelfPermission;
        TextView textView = this.f49581b;
        Context context = textView.getContext();
        PackageManager packageManager = context.getPackageManager();
        boolean z8 = this.f49585f;
        Class<?> cls = Integer.TYPE;
        if (!z8) {
            this.f49585f = true;
            try {
                Class<?> cls2 = Class.forName("com.android.internal.view.menu.MenuBuilder");
                this.f49582c = cls2;
                this.f49583d = cls2.getDeclaredMethod("removeItemAt", cls);
                this.f49584e = true;
            } catch (ClassNotFoundException | NoSuchMethodException unused) {
                this.f49582c = null;
                this.f49583d = null;
                this.f49584e = false;
            }
        }
        try {
            Method declaredMethod = (this.f49584e && this.f49582c.isInstance(menu)) ? this.f49583d : menu.getClass().getDeclaredMethod("removeItemAt", cls);
            for (int size = menu.size() - 1; size >= 0; size--) {
                MenuItem item = menu.getItem(size);
                if (item.getIntent() != null && "android.intent.action.PROCESS_TEXT".equals(item.getIntent().getAction())) {
                    declaredMethod.invoke(menu, Integer.valueOf(size));
                }
            }
            ArrayList arrayList = new ArrayList();
            if (context instanceof Activity) {
                for (ResolveInfo resolveInfo : packageManager.queryIntentActivities(new Intent().setAction("android.intent.action.PROCESS_TEXT").setType("text/plain"), 0)) {
                    if (!context.getPackageName().equals(resolveInfo.activityInfo.packageName)) {
                        ActivityInfo activityInfo = resolveInfo.activityInfo;
                        if (activityInfo.exported) {
                            String str = activityInfo.permission;
                            if (str != null) {
                                checkSelfPermission = context.checkSelfPermission(str);
                                if (checkSelfPermission == 0) {
                                }
                            }
                        }
                    }
                    arrayList.add(resolveInfo);
                }
            }
            for (int i8 = 0; i8 < arrayList.size(); i8++) {
                ResolveInfo resolveInfo2 = (ResolveInfo) arrayList.get(i8);
                MenuItem add = menu.add(0, 0, i8 + 100, resolveInfo2.loadLabel(packageManager));
                Intent putExtra = new Intent().setAction("android.intent.action.PROCESS_TEXT").setType("text/plain").putExtra("android.intent.extra.PROCESS_TEXT_READONLY", !((textView instanceof Editable) && textView.onCheckIsTextEditor() && textView.isEnabled()));
                ActivityInfo activityInfo2 = resolveInfo2.activityInfo;
                add.setIntent(putExtra.setClassName(activityInfo2.packageName, activityInfo2.name)).setShowAsAction(1);
            }
        } catch (IllegalAccessException | NoSuchMethodException | InvocationTargetException unused2) {
        }
        return this.f49580a.onPrepareActionMode(actionMode, menu);
    }
}
