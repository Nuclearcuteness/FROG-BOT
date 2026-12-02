package p070I0;

import android.view.ActionMode;
import android.view.View;

/* renamed from: I0.g1 */
/* loaded from: classes3.dex */
public final class C1605g1 {

    /* renamed from: a */
    public static final C1605g1 f5635a = new C1605g1();

    /* renamed from: a */
    public final void m3536a(ActionMode actionMode) {
        actionMode.invalidateContentRect();
    }

    /* renamed from: b */
    public final ActionMode m3537b(View view, ActionMode.Callback callback, int i8) {
        ActionMode startActionMode;
        startActionMode = view.startActionMode(callback, i8);
        return startActionMode;
    }
}
