package p087K0;

import android.view.ActionMode;
import android.view.Menu;
import android.view.MenuItem;
import p001A0.C0020b;
import p068H7.C1497g;

/* renamed from: K0.b */
/* loaded from: classes3.dex */
public final class ActionModeCallbackC1974b implements ActionMode.Callback {

    /* renamed from: a */
    public final C1497g f7123a;

    public ActionModeCallbackC1974b(C1497g c1497g) {
        this.f7123a = c1497g;
    }

    @Override // android.view.ActionMode.Callback
    public final boolean onActionItemClicked(ActionMode actionMode, MenuItem menuItem) {
        return this.f7123a.m3226l(actionMode, menuItem);
    }

    @Override // android.view.ActionMode.Callback
    public final boolean onCreateActionMode(ActionMode actionMode, Menu menu) {
        this.f7123a.m3227m(actionMode, menu);
        return true;
    }

    @Override // android.view.ActionMode.Callback
    public final void onDestroyActionMode(ActionMode actionMode) {
        ((C0020b) this.f7123a.f5254b).mo15a();
    }

    @Override // android.view.ActionMode.Callback
    public final boolean onPrepareActionMode(ActionMode actionMode, Menu menu) {
        return this.f7123a.m3228n(actionMode, menu);
    }
}
