package p087K0;

import android.graphics.Rect;
import android.view.ActionMode;
import android.view.ActionMode$Callback2;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import p001A0.C0020b;
import p068H7.C1497g;
import p350o0.C10334d;

/* renamed from: K0.a */
/* loaded from: classes3.dex */
public final class C1973a extends ActionMode$Callback2 {

    /* renamed from: a */
    public final C1497g f7122a;

    public C1973a(C1497g c1497g) {
        this.f7122a = c1497g;
    }

    @Override // android.view.ActionMode.Callback
    public final boolean onActionItemClicked(ActionMode actionMode, MenuItem menuItem) {
        return this.f7122a.m3226l(actionMode, menuItem);
    }

    @Override // android.view.ActionMode.Callback
    public final boolean onCreateActionMode(ActionMode actionMode, Menu menu) {
        this.f7122a.m3227m(actionMode, menu);
        return true;
    }

    @Override // android.view.ActionMode.Callback
    public final void onDestroyActionMode(ActionMode actionMode) {
        ((C0020b) this.f7122a.f5254b).mo15a();
    }

    public final void onGetContentRect(ActionMode actionMode, View view, Rect rect) {
        C10334d c10334d = (C10334d) this.f7122a.f5255c;
        if (rect != null) {
            rect.set((int) c10334d.f44135a, (int) c10334d.f44136b, (int) c10334d.f44137c, (int) c10334d.f44138d);
        }
    }

    @Override // android.view.ActionMode.Callback
    public final boolean onPrepareActionMode(ActionMode actionMode, Menu menu) {
        return this.f7122a.m3228n(actionMode, menu);
    }
}
